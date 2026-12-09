package com.blueskyran.rosavie

import com.sun.net.httpserver.HttpServer
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.request.header
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import kotlinx.serialization.Serializable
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
    val databaseUrl: String = "https://bluesky-a9bf5-default-rtdb.asia-southeast1.firebasedatabase.app",
    val googleClientId: String = "",
    val googleClientSecret: String = "",
)

@Serializable
internal data class RosavieUser(
    val uid: String,
    val email: String,
    val displayName: String = "",
    val idToken: String,
)

internal class FirebaseSync(private val config: FirebaseConfig) {
    private val client = HttpClient(OkHttp)
    private val json = Json { ignoreUnknownKeys = true; encodeDefaults = true }

    val configured: Boolean get() = config.apiKey.isNotBlank() && config.projectId.isNotBlank()

    suspend fun signIn(email: String, password: String): RosavieUser = authenticate("accounts:signInWithPassword", email, password)

    suspend fun register(email: String, password: String, displayName: String): RosavieUser {
        val user = authenticate("accounts:signUp", email, password)
        return user.copy(displayName = displayName.ifBlank { email.substringBefore('@') })
    }

    suspend fun signInWithGoogle(): RosavieUser = withContext(Dispatchers.IO) {
        requireConfigured()
        check(config.googleClientId.isNotBlank()) {
            "Google OAuth belum dikonfigurasi. Tambahkan googleClientId di %APPDATA%\\Rosavie\\firebase-config.json."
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
                if (config.googleClientSecret.isNotBlank()) {
                    add("client_secret=${urlEncode(config.googleClientSecret)}")
                }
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
            RosavieUser(
                uid = body.localId,
                email = body.email,
                displayName = body.displayName?.takeIf(String::isNotBlank) ?: body.email.substringBefore('@'),
                idToken = body.idToken,
            )
        } finally {
            server.stop(0)
        }
    }

    suspend fun pull(user: RosavieUser): SessionLibraryState? {
        requireConfigured()
        val url = databaseUrl(user.uid)
        val response = client.get(url) { header("Authorization", "Bearer ${user.idToken}") }
        if (response.status.value == 404) return null
        if (response.status.value !in 200..299) error("Cloud sync gagal: HTTP ${response.status.value}")
        val serialized = response.body<String>().trim().takeIf { it != "null" } ?: return null
        return json.decodeFromString(SessionLibraryState.serializer(), serialized)
    }

    suspend fun push(user: RosavieUser, state: SessionLibraryState) {
        requireConfigured()
        val url = databaseUrl(user.uid)
        val response = client.put(url) {
            header("Authorization", "Bearer ${user.idToken}")
            header("Content-Type", ContentType.Application.Json.toString())
            setBody(json.encodeToString(state))
        }
        if (response.status.value !in 200..299) error("Cloud sync gagal: HTTP ${response.status.value}")
    }

    fun close() = client.close()

    private fun databaseUrl(uid: String): String = "${config.databaseUrl.trimEnd('/')}/users/$uid/library/state.json"

    private suspend fun authenticate(endpoint: String, email: String, password: String): RosavieUser {
        requireConfigured()
        val response = client.post("https://identitytoolkit.googleapis.com/v1/$endpoint?key=${config.apiKey}") {
            header("Content-Type", ContentType.Application.Json.toString())
            setBody(AuthRequest(email, password, returnSecureToken = true))
        }
        if (response.status.value !in 200..299) error("Login Firebase gagal. Periksa email, kata sandi, dan konfigurasi.")
        val body = response.body<AuthResponse>()
        return RosavieUser(body.localId, body.email, body.displayName ?: body.email.substringBefore('@'), body.idToken)
    }

    private fun requireConfigured() {
        check(configured) { "Firebase belum dikonfigurasi. Salin firebase-config.example.json ke %APPDATA%\\Rosavie\\firebase-config.json dan isi API key serta project ID." }
    }

    @Serializable private data class AuthRequest(val email: String, val password: String, val returnSecureToken: Boolean)
    @Serializable private data class IdpSignInRequest(val postBody: String, val requestUri: String, val returnIdpCredential: Boolean, val returnSecureToken: Boolean)
    @Serializable private data class GoogleTokenResponse(val id_token: String? = null)
    @Serializable private data class AuthResponse(val localId: String, val email: String, val idToken: String, val displayName: String? = null)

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
        fun loadConfig(path: Path = configPath()): FirebaseConfig = try {
            if (Files.isRegularFile(path)) Json.decodeFromString(FirebaseConfig.serializer(), Files.readString(path, StandardCharsets.UTF_8)) else FirebaseConfig()
        } catch (_: Exception) {
            FirebaseConfig()
        }

        private fun configPath(): Path {
            val root = Path.of(System.getenv("APPDATA")?.takeIf(String::isNotBlank) ?: System.getProperty("user.home"))
            return root.resolve("Rosavie").resolve("firebase-config.json")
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
