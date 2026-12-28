package com.blueskyran.rosavie

import com.sun.net.httpserver.HttpServer
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.header
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.awt.Desktop
import java.net.InetSocketAddress
import java.net.URI
import java.net.URLDecoder
import java.net.URLEncoder
import java.nio.charset.StandardCharsets
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.StandardCopyOption
import java.security.MessageDigest
import java.security.SecureRandom
import java.util.Base64

@Serializable
internal data class FirebaseConfig(
    val apiKey: String = "",
    val projectId: String = "",
    @SerialName("databaseURL")
    val databaseUrl: String = "",
    val googleClientId: String = "",
    val clientSecret: String = "",
)

@Serializable
internal data class RosavieUser(
    val uid: String,
    val email: String,
    val displayName: String = "",
    val idToken: String,
    val refreshToken: String = "",
)

internal class FirebaseSync(private val config: FirebaseConfig) {
    private val json = Json { ignoreUnknownKeys = true; encodeDefaults = true }
    private val client = HttpClient(OkHttp) {
        install(ContentNegotiation) {
            json(json)
        }
    }

    val configured: Boolean
        get() = listOf(config.apiKey, config.projectId, config.databaseUrl, config.googleClientId)
            .all { value -> value.isNotBlank() && !value.startsWith("YOUR_") }

    suspend fun signIn(email: String, password: String): RosavieUser = authenticate("accounts:signInWithPassword", email, password)

    suspend fun register(email: String, password: String, displayName: String): RosavieUser {
        val user = authenticate("accounts:signUp", email, password)
        return user.copy(displayName = displayName.ifBlank { email.substringBefore('@') })
    }

    suspend fun signInWithGoogle(): RosavieUser = withContext(Dispatchers.IO) {
        requireConfigured()
        check(config.googleClientId.isNotBlank()) {
            "Google OAuth belum dikonfigurasi. Tambahkan googleClientId di firebase-config.json pada folder project atau %APPDATA%\\Rosavie."
        }
        val codeVerifier = randomUrlSafe(64)
        val codeChallenge = sha256Base64Url(codeVerifier)
        val expectedState = randomUrlSafe(24)
        val codeDeferred = CompletableDeferred<Result<String>>()
        val server = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0)
        val port = server.address.port
        val redirectUri = "http://127.0.0.1:$port/callback"

        server.createContext("/callback") { exchange ->
            val params = parseQueryParams(exchange.requestURI.rawQuery.orEmpty())
            val errorParam = params["error"]
            val stateParam = params["state"]
            val codeParam = params["code"]
            val success = errorParam == null && stateParam == expectedState && !codeParam.isNullOrBlank()
            val html = if (success) {
                "<html><body style='background:#241A2B;color:#F5E9E5;font-family:sans-serif;text-align:center;padding-top:64px;'><h2>Login Google berhasil</h2><p>Anda dapat menutup tab ini dan kembali ke ${RosavieBranding.DISPLAY_NAME}.</p></body></html>"
            } else {
                "<html><body style='background:#241A2B;color:#E98D87;font-family:sans-serif;text-align:center;padding-top:64px;'><h2>Login Google dibatalkan atau gagal</h2><p>Silakan kembali ke ${RosavieBranding.DISPLAY_NAME} dan coba lagi.</p></body></html>"
            }
            val bytes = html.toByteArray(StandardCharsets.UTF_8)
            exchange.responseHeaders.add("Content-Type", "text/html; charset=utf-8")
            exchange.sendResponseHeaders(if (success) 200 else 400, bytes.size.toLong())
            exchange.responseBody.use { it.write(bytes) }
            if (success) {
                codeDeferred.complete(Result.success(codeParam))
            } else {
                codeDeferred.complete(Result.failure(IllegalStateException(errorParam ?: "OAuth dibatalkan atau state tidak valid.")))
            }
        }
        server.start()
        try {
            val authUrl = buildString {
                append("https://accounts.google.com/o/oauth2/v2/auth")
                append("?client_id=").append(urlEncode(config.googleClientId))
                append("&redirect_uri=").append(urlEncode(redirectUri))
                append("&response_type=code")
                append("&scope=").append(urlEncode("openid email profile"))
                append("&code_challenge=").append(urlEncode(codeChallenge))
                append("&code_challenge_method=S256")
                append("&state=").append(urlEncode(expectedState))
                append("&prompt=select_account")
            }
            check(Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                "Browser sistem tidak dapat dibuka untuk login Google."
            }
            Desktop.getDesktop().browse(URI(authUrl))
            val authCode = withTimeout(120_000L) { codeDeferred.await() }.getOrThrow()

            val formBody = buildList {
                add("client_id=${urlEncode(config.googleClientId)}")
                if (config.clientSecret.isNotBlank()) add("client_secret=${urlEncode(config.clientSecret.trim())}")
                add("code=${urlEncode(authCode)}")
                add("code_verifier=${urlEncode(codeVerifier)}")
                add("redirect_uri=${urlEncode(redirectUri)}")
                add("grant_type=authorization_code")
            }.joinToString("&")

            val tokenResponse = client.post("https://oauth2.googleapis.com/token") {
                header("Content-Type", ContentType.Application.FormUrlEncoded.toString())
                setBody(formBody)
            }
            if (tokenResponse.status.value !in 200..299) {
                error("Gagal menukar token Google OAuth (HTTP ${tokenResponse.status.value}).")
            }
            val googleTokens = tokenResponse.body<GoogleTokenResponse>()
            val idToken = googleTokens.id_token?.takeIf(String::isNotBlank)
                ?: error("Token ID Google tidak tersedia.")
            signInWithGoogleIdToken(idToken)
        } finally {
            server.stop(0)
        }
    }

    suspend fun signInWithGoogleIdToken(idToken: String): RosavieUser = withContext(Dispatchers.IO) {
        requireConfigured()
        val idpResponse = client.post("https://identitytoolkit.googleapis.com/v1/accounts:signInWithIdp?key=${config.apiKey}") {
            header("Content-Type", ContentType.Application.Json.toString())
            setBody(
                IdpSignInRequest(
                    postBody = "id_token=${urlEncode(idToken)}&providerId=google.com",
                    requestUri = "http://localhost",
                    returnIdpCredential = true,
                    returnSecureToken = true,
                ),
            )
        }
        if (idpResponse.status.value !in 200..299) {
            error("Login Firebase Google gagal (HTTP ${idpResponse.status.value}).")
        }
        val body = idpResponse.body<AuthResponse>()
        val resolvedEmail = body.email.orEmpty()
        RosavieUser(
            uid = body.localId,
            email = resolvedEmail,
            displayName = body.displayName?.takeIf(String::isNotBlank)
                ?: resolvedEmail.substringBefore('@').takeIf(String::isNotBlank)
                ?: "Google User",
            idToken = body.idToken,
            refreshToken = body.refreshToken.orEmpty(),
        )
    }

    suspend fun pull(user: RosavieUser): Pair<RosavieUser, SessionLibraryState?> {
        requireConfigured()
        var activeUser = user
        var response = client.get(databaseUrl(activeUser.uid, activeUser.idToken))
        if (response.status.value == 401 && activeUser.refreshToken.isNotBlank()) {
            activeUser = refreshIdToken(activeUser)
            response = client.get(databaseUrl(activeUser.uid, activeUser.idToken))
        }
        if (response.status.value == 404) return activeUser to null
        if (response.status.value !in 200..299) error("Cloud sync gagal: HTTP ${response.status.value}")
        val serialized = response.body<String>().trim().takeIf { it != "null" } ?: return activeUser to null
        return activeUser to json.decodeFromString(SessionLibraryState.serializer(), serialized)
    }

    suspend fun push(user: RosavieUser, state: SessionLibraryState): RosavieUser {
        requireConfigured()
        var activeUser = user
        val payload = json.encodeToString(state)
        var response = client.put(databaseUrl(activeUser.uid, activeUser.idToken)) {
            header("Content-Type", ContentType.Application.Json.toString())
            setBody(payload)
        }
        if (response.status.value == 401 && activeUser.refreshToken.isNotBlank()) {
            activeUser = refreshIdToken(activeUser)
            response = client.put(databaseUrl(activeUser.uid, activeUser.idToken)) {
                header("Content-Type", ContentType.Application.Json.toString())
                setBody(payload)
            }
        }
        if (response.status.value !in 200..299) error("Cloud sync gagal: HTTP ${response.status.value}")
        return activeUser
    }

    private suspend fun refreshIdToken(user: RosavieUser): RosavieUser {
        val formBody = "grant_type=refresh_token&refresh_token=${urlEncode(user.refreshToken)}"
        val response = client.post("https://securetoken.googleapis.com/v1/token?key=${config.apiKey}") {
            header("Content-Type", ContentType.Application.FormUrlEncoded.toString())
            setBody(formBody)
        }
        if (response.status.value !in 200..299) {
            error("Sesi Firebase kedaluwarsa. Silakan login ulang.")
        }
        val body = response.body<RefreshTokenResponse>()
        return user.copy(
            idToken = body.id_token,
            refreshToken = body.refresh_token.ifBlank { user.refreshToken },
        )
    }

    fun close() = client.close()

    internal fun databaseUrl(uid: String, idToken: String): String =
        "${config.databaseUrl.trimEnd('/')}/users/$uid/library/state.json?auth=${urlEncode(idToken)}"

    private suspend fun authenticate(endpoint: String, email: String, password: String): RosavieUser {
        requireConfigured()
        val response = client.post("https://identitytoolkit.googleapis.com/v1/$endpoint?key=${config.apiKey}") {
            header("Content-Type", ContentType.Application.Json.toString())
            setBody(AuthRequest(email, password, returnSecureToken = true))
        }
        if (response.status.value !in 200..299) error("Login Firebase gagal. Periksa email, kata sandi, dan konfigurasi.")
        val body = response.body<AuthResponse>()
        val resolvedEmail = body.email.orEmpty()
        return RosavieUser(
            uid = body.localId,
            email = resolvedEmail,
            displayName = body.displayName ?: resolvedEmail.substringBefore('@'),
            idToken = body.idToken,
            refreshToken = body.refreshToken.orEmpty(),
        )
    }

    private fun requireConfigured() {
        check(configured) { "Firebase belum dikonfigurasi. Salin firebase-config.example.json ke %APPDATA%\\Rosavie\\firebase-config.json dan isi API key serta project ID." }
    }

    @Serializable private data class AuthRequest(val email: String, val password: String, val returnSecureToken: Boolean)
    @Serializable private data class IdpSignInRequest(val postBody: String, val requestUri: String, val returnIdpCredential: Boolean, val returnSecureToken: Boolean)
    @Serializable private data class GoogleTokenResponse(val id_token: String? = null)
    @Serializable private data class RefreshTokenResponse(val id_token: String, val refresh_token: String = "")
    @Serializable private data class AuthResponse(val localId: String, val email: String? = null, val idToken: String, val displayName: String? = null, val refreshToken: String? = null)

    private fun randomUrlSafe(byteCount: Int): String {
        val bytes = ByteArray(byteCount)
        SecureRandom().nextBytes(bytes)
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes)
    }

    private fun sha256Base64Url(input: String): String {
        val digest = MessageDigest.getInstance("SHA-256").digest(input.toByteArray(StandardCharsets.UTF_8))
        return Base64.getUrlEncoder().withoutPadding().encodeToString(digest)
    }

    private fun urlEncode(value: String): String = URLEncoder.encode(value, StandardCharsets.UTF_8)

    private fun parseQueryParams(rawQuery: String): Map<String, String> =
        rawQuery.split('&')
            .filter { it.isNotBlank() }
            .mapNotNull { pair ->
                val idx = pair.indexOf('=')
                if (idx <= 0) null
                else URLDecoder.decode(pair.substring(0, idx), StandardCharsets.UTF_8) to URLDecoder.decode(pair.substring(idx + 1), StandardCharsets.UTF_8)
            }
            .toMap()
    companion object {
        private val configJson = Json { ignoreUnknownKeys = true }

        fun loadConfig(path: Path = configPath()): FirebaseConfig = try {
            if (Files.isRegularFile(path)) {
                val raw = Files.readString(path, StandardCharsets.UTF_8).removePrefix("\uFEFF")
                configJson.decodeFromString(FirebaseConfig.serializer(), raw)
            } else {
                FirebaseConfig()
            }
        } catch (_: Exception) {
            FirebaseConfig()
        }

        internal fun configPath(
            projectRoot: Path = Path.of(System.getProperty("user.dir")),
            appDataRoot: Path = Path.of(System.getenv("APPDATA")?.takeIf(String::isNotBlank) ?: System.getProperty("user.home")),
        ): Path {
            var current = projectRoot.toAbsolutePath().normalize()
            while (true) {
                val projectConfig = current.resolve("firebase-config.json")
                if (Files.isRegularFile(projectConfig)) return projectConfig
                val parent = current.parent ?: break
                current = parent
            }
            return appDataRoot.resolve("Rosavie").resolve("firebase-config.json")
        }
    }
}

internal fun mergeLibraryStates(local: SessionLibraryState, cloud: SessionLibraryState): SessionLibraryState {
    fun mergeTracks(first: List<MusicTrack>, second: List<MusicTrack>) = (first + second).distinctBy(MusicTrack::videoId)
    val mergedPlaylists = (local.playlists + cloud.playlists)
        .groupBy(LocalMusicPlaylist::id)
        .values
        .map { versions ->
            versions.maxWithOrNull(compareBy<LocalMusicPlaylist> { it.updatedAtEpochMs }.thenBy { it.createdAtEpochMs })
                ?: versions.first()
        }
    return SessionLibraryState(
        likedTracks = mergeTracks(local.likedTracks, cloud.likedTracks),
        recentTracks = mergeTracks(local.recentTracks, cloud.recentTracks),
        playlists = mergedPlaylists,
        settings = cloud.settings + local.settings,
        playCounts = (cloud.playCounts.keys + local.playCounts.keys).associateWith { id -> maxOf(cloud.playCounts[id] ?: 0, local.playCounts[id] ?: 0) },
    )
}
