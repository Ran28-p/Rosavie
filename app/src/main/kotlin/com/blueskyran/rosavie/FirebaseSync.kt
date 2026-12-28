package com.blueskyran.rosavie

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.net.URLEncoder
import java.nio.charset.StandardCharsets
import java.nio.file.Files
import java.nio.file.Path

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
        if (response.status.value !in 200..299) {
            val detail = runCatching { response.body<String>().trim() }.getOrDefault("").take(200)
            error("Cloud sync gagal: HTTP ${response.status.value}${if (detail.isNotBlank()) " ($detail)" else ""}")
        }
        val serialized = response.body<String>().trim().takeIf { it != "null" } ?: return activeUser to null
        return activeUser to decodeStateFromCloud(json.decodeFromString(SessionLibraryState.serializer(), serialized))
    }

    suspend fun push(user: RosavieUser, state: SessionLibraryState): RosavieUser {
        requireConfigured()
        var activeUser = user
        val payload = json.encodeToString(encodeStateForCloud(state))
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
        if (response.status.value !in 200..299) {
            val detail = runCatching { response.body<String>().trim() }.getOrDefault("").take(200)
            error("Cloud sync gagal: HTTP ${response.status.value}${if (detail.isNotBlank()) " ($detail)" else ""}")
        }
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

    private fun requireConfigured() {
        check(configured) { "Firebase belum dikonfigurasi. Salin firebase-config.example.json ke %APPDATA%\\Rosavie\\firebase-config.json dan isi API key serta project ID." }
    }

    @Serializable private data class IdpSignInRequest(val postBody: String, val requestUri: String, val returnIdpCredential: Boolean, val returnSecureToken: Boolean)
    @Serializable private data class RefreshTokenResponse(val id_token: String, val refresh_token: String = "")
    @Serializable private data class AuthResponse(val localId: String, val email: String? = null, val idToken: String, val displayName: String? = null, val refreshToken: String? = null)

    private fun urlEncode(value: String): String = URLEncoder.encode(value, StandardCharsets.UTF_8)

    internal fun encodeStateForCloud(state: SessionLibraryState): SessionLibraryState = state.copy(
        settings = state.settings.entries
            .filter { (key, _) -> key.isNotEmpty() }
            .associate { (key, value) -> encodeFirebaseKey(key) to value },
        playCounts = state.playCounts.entries
            .filter { (key, _) -> key.isNotEmpty() }
            .associate { (key, value) -> encodeFirebaseKey(key) to value },
        lyricOffsetsMs = state.lyricOffsetsMs.entries
            .filter { (key, _) -> key.isNotEmpty() }
            .associate { (key, value) -> encodeFirebaseKey(key) to value },
    )

    internal fun decodeStateFromCloud(state: SessionLibraryState): SessionLibraryState = state.copy(
        settings = state.settings.entries.associate { (key, value) -> decodeFirebaseKey(key) to value },
        playCounts = state.playCounts.entries.associate { (key, value) -> decodeFirebaseKey(key) to value },
        lyricOffsetsMs = state.lyricOffsetsMs.entries.associate { (key, value) -> decodeFirebaseKey(key) to value },
    )

    private fun encodeFirebaseKey(key: String): String = buildString(key.length) {
        for (ch in key) {
            when (ch) {
                '%' -> append("%25")
                '.' -> append("%2E")
                '$' -> append("%24")
                '#' -> append("%23")
                '[' -> append("%5B")
                ']' -> append("%5D")
                '/' -> append("%2F")
                else -> append(ch)
            }
        }
    }

    private fun decodeFirebaseKey(key: String): String = key
        .replace("%2F", "/")
        .replace("%5D", "]")
        .replace("%5B", "[")
        .replace("%23", "#")
        .replace("%24", "$")
        .replace("%2E", ".")
        .replace("%25", "%")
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
