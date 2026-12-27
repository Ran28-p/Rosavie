package com.blueskyran.rosavie

import com.sun.net.httpserver.HttpServer
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.formUrlEncode
import io.ktor.http.parameters
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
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
import java.security.MessageDigest
import java.security.SecureRandom
import java.util.Base64

@Serializable
internal data class GoogleYouTubeSession(
    val email: String = "",
    val displayName: String = "",
    val accessToken: String,
    val refreshToken: String = "",
    val expiresAtEpochMs: Long = 0L,
)

internal data class UnifiedGoogleAuthResult(
    val idToken: String,
    val youtubeSession: GoogleYouTubeSession,
)

internal data class GoogleYouTubeData(
    val likedTracks: List<MusicTrack> = emptyList(),
    val playlists: List<MusicSearchResult> = emptyList(),
)

internal class GoogleYouTubeClient {
    private val client = HttpClient(OkHttp)
    private val json = Json { ignoreUnknownKeys = true; encodeDefaults = true }

    suspend fun signIn(clientId: String, clientSecret: String): UnifiedGoogleAuthResult = withContext(Dispatchers.IO) {
        val trimmedId = clientId.trim()
        val trimmedSecret = clientSecret.trim()
        require(trimmedId.isNotBlank()) {
            "Google Client ID belum diisi. Masukkan Client ID OAuth Desktop di dialog login atau %APPDATA%\\Rosavie\\firebase-config.json."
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
                "<html><body style='background:#1C0F20;color:#F5E9E5;font-family:sans-serif;text-align:center;padding-top:64px;'><h2>Login Google berhasil</h2><p>Data YouTube siap dimuat. Anda dapat menutup tab ini dan kembali ke ${RosavieBranding.DISPLAY_NAME}.</p></body></html>"
            } else {
                "<html><body style='background:#1C0F20;color:#E98D97;font-family:sans-serif;text-align:center;padding-top:64px;'><h2>Login Google dibatalkan atau gagal</h2><p>Silakan kembali ke ${RosavieBranding.DISPLAY_NAME} dan coba lagi.</p></body></html>"
            }
            val bytes = html.toByteArray(StandardCharsets.UTF_8)
            exchange.responseHeaders.add("Content-Type", "text/html; charset=utf-8")
            exchange.sendResponseHeaders(if (success) 200 else 400, bytes.size.toLong())
            exchange.responseBody.use { it.write(bytes) }
            if (success) {
                // The authorization code is single-use. Ignore duplicate browser callbacks.
                codeDeferred.complete(Result.success(codeParam))
            } else {
                codeDeferred.complete(Result.failure(IllegalStateException(errorParam ?: "OAuth dibatalkan atau state tidak valid.")))
            }
        }
        server.start()
        try {
            val scope = OAUTH_SCOPE
            val authUrl = buildString {
                append("https://accounts.google.com/o/oauth2/v2/auth")
                append("?client_id=").append(urlEncode(trimmedId))
                append("&redirect_uri=").append(urlEncode(redirectUri))
                append("&response_type=code")
                append("&scope=").append(urlEncode(scope))
                append("&access_type=offline")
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

            val formBody = authorizationCodeForm(
                clientId = trimmedId,
                clientSecret = trimmedSecret.takeIf(String::isNotBlank),
                code = authCode,
                codeVerifier = codeVerifier,
                redirectUri = redirectUri,
            )

            val tokenResponse = client.post("https://oauth2.googleapis.com/token") {
                header("Content-Type", ContentType.Application.FormUrlEncoded.toString())
                setBody(formBody)
            }
            if (tokenResponse.status.value !in 200..299) {
                val responseBody = tokenResponse.body<String>()
                val details = parseOAuthErrorDetails(responseBody)
                System.err.println(
                    "Google OAuth token exchange failed: HTTP ${tokenResponse.status.value}; " +
                        "error=${details?.error ?: "unknown"}; " +
                        "error_description=${details?.description ?: "unavailable"}",
                )
                error("Gagal menukar token Google OAuth (HTTP ${tokenResponse.status.value}).")
            }
            val rawTokenJson: String = tokenResponse.body()
            val tokenBody = json.decodeFromString(OAuthTokenResponse.serializer(), rawTokenJson)
            val accessToken = tokenBody.access_token?.takeIf(String::isNotBlank)
                ?: error("Access token Google tidak tersedia.")
            val channelTitle = runCatching { fetchChannelTitle(accessToken) }.getOrDefault("")
            parseTokenResponseJson(
                rawJson = rawTokenJson,
                email = "",
                displayName = channelTitle,
            )
        } finally {
            server.stop(0)
        }
    }

    internal data class OAuthErrorDetails(val error: String, val description: String?)

    internal fun parseOAuthErrorDetails(rawJson: String): OAuthErrorDetails? = runCatching {
        val objectJson = json.parseToJsonElement(rawJson).jsonObject
        val error = objectJson["error"]?.jsonPrimitive?.contentOrNull?.takeIf(String::isNotBlank) ?: return null
        OAuthErrorDetails(error, objectJson["error_description"]?.jsonPrimitive?.contentOrNull)
    }.getOrNull()

    internal fun parseTokenResponseJson(
        rawJson: String,
        email: String = "",
        displayName: String = "",
        nowEpochMs: Long = System.currentTimeMillis(),
    ): UnifiedGoogleAuthResult {
        val tokenBody = json.decodeFromString(OAuthTokenResponse.serializer(), rawJson)
        val accessToken = tokenBody.access_token?.takeIf(String::isNotBlank)
            ?: error("Access token Google tidak tersedia.")
        val idToken = tokenBody.id_token?.takeIf(String::isNotBlank)
            ?: error("Token ID Google tidak tersedia.")
        val expiresAt = nowEpochMs + (tokenBody.expires_in ?: 3600L) * 1000L
        val resolvedName = displayName.takeIf(String::isNotBlank)
            ?: email.substringBefore('@').takeIf(String::isNotBlank)
            ?: "YouTube User"
        return UnifiedGoogleAuthResult(
            idToken = idToken,
            youtubeSession = GoogleYouTubeSession(
                email = email,
                displayName = resolvedName,
                accessToken = accessToken,
                refreshToken = tokenBody.refresh_token.orEmpty(),
                expiresAtEpochMs = expiresAt,
            ),
        )
    }

    suspend fun fetchYouTubeData(
        session: GoogleYouTubeSession,
        clientId: String,
        clientSecret: String,
    ): Pair<GoogleYouTubeSession, GoogleYouTubeData> = withContext(Dispatchers.IO) {
        val active = ensureValidToken(session, clientId, clientSecret)
        val likedRes = client.get("https://www.googleapis.com/youtube/v3/videos?part=snippet&myRating=like&maxResults=25") {
            header("Authorization", "Bearer ${active.accessToken}")
        }
        val likedTracks = if (likedRes.status.value in 200..299) {
            parseLikedVideosJson(likedRes.body())
        } else if (likedRes.status.value == 401) {
            error("Sesi Google kedaluwarsa. Silakan login ulang.")
        } else {
            emptyList()
        }

        val playlistsRes = client.get("https://www.googleapis.com/youtube/v3/playlists?part=snippet,contentDetails&mine=true&maxResults=25") {
            header("Authorization", "Bearer ${active.accessToken}")
        }
        val playlists = if (playlistsRes.status.value in 200..299) {
            parsePlaylistsJson(playlistsRes.body())
        } else {
            emptyList()
        }

        active to GoogleYouTubeData(likedTracks = likedTracks, playlists = playlists)
    }

    private suspend fun ensureValidToken(
        session: GoogleYouTubeSession,
        clientId: String,
        clientSecret: String,
    ): GoogleYouTubeSession {
        val nearExpiry = session.expiresAtEpochMs > 0L && System.currentTimeMillis() >= session.expiresAtEpochMs - 60_000L
        if (!nearExpiry || session.refreshToken.isBlank() || clientId.isBlank()) return session

        val formBody = refreshTokenForm(clientId.trim(), clientSecret.trim().takeIf(String::isNotBlank), session.refreshToken)
        val response = client.post("https://oauth2.googleapis.com/token") {
            header("Content-Type", ContentType.Application.FormUrlEncoded.toString())
            setBody(formBody)
        }
        if (response.status.value !in 200..299) {
            error("Sesi Google kedaluwarsa. Silakan login ulang.")
        }
        val body = json.decodeFromString(OAuthTokenResponse.serializer(), response.body())
        val nextAccess = body.access_token?.takeIf(String::isNotBlank)
            ?: error("Sesi Google tidak valid. Silakan login ulang.")
        return session.copy(
            accessToken = nextAccess,
            // Google may omit refresh_token on refresh; preserve the existing one.
            refreshToken = session.refreshToken,
            expiresAtEpochMs = System.currentTimeMillis() + (body.expires_in ?: 3600L) * 1000L,
        )
    }

    private suspend fun fetchChannelTitle(accessToken: String): String {
        val response = client.get("https://www.googleapis.com/youtube/v3/channels?part=snippet&mine=true") {
            header("Authorization", "Bearer $accessToken")
        }
        if (response.status.value !in 200..299) return ""
        return parseChannelTitleJson(response.body())
    }

    internal fun parseChannelTitleJson(rawJson: String): String {
        val decoded = json.decodeFromString(YouTubeChannelListResponse.serializer(), rawJson)
        return decoded.items.firstOrNull()?.snippet?.title?.takeIf(String::isNotBlank).orEmpty()
    }

    fun close() = client.close()

    internal fun parseLikedVideosJson(rawJson: String): List<MusicTrack> {
        val decoded = json.decodeFromString(YouTubeVideoListResponse.serializer(), rawJson)
        return decoded.items.mapNotNull { item ->
            val title = item.snippet?.title?.takeIf(String::isNotBlank) ?: return@mapNotNull null
            val artist = item.snippet.channelTitle.orEmpty().ifBlank { "YouTube" }
            val thumb = item.snippet.thumbnails?.bestUrl()
            MusicTrack(
                videoId = item.id,
                title = title,
                artist = artist,
                durationSeconds = null,
                thumbnailUrl = thumb,
            )
        }
    }

    internal fun parsePlaylistsJson(rawJson: String): List<MusicSearchResult> {
        val decoded = json.decodeFromString(YouTubePlaylistListResponse.serializer(), rawJson)
        return decoded.items.mapNotNull { item ->
            val title = item.snippet?.title?.takeIf(String::isNotBlank) ?: return@mapNotNull null
            val count = item.contentDetails?.itemCount ?: 0
            val thumb = item.snippet.thumbnails?.bestUrl()
            MusicSearchResult(
                id = item.id,
                title = title,
                subtitle = "YouTube · $count items",
                thumbnailUrl = thumb,
                category = MusicSearchCategory.PLAYLISTS,
                browseId = if (item.id.startsWith("VL")) item.id else "VL${item.id}",
            )
        }
    }

    @Serializable private data class OAuthTokenResponse(
        val access_token: String? = null,
        val refresh_token: String? = null,
        val expires_in: Long? = null,
        val id_token: String? = null,
    )
    @Serializable private data class YouTubeChannelListResponse(val items: List<YouTubeChannelItem> = emptyList())
    @Serializable private data class YouTubeChannelItem(val snippet: YouTubeSnippet? = null)
    @Serializable private data class YouTubeVideoListResponse(val items: List<YouTubeVideoItem> = emptyList())
    @Serializable private data class YouTubeVideoItem(val id: String = "", val snippet: YouTubeSnippet? = null)
    @Serializable private data class YouTubePlaylistListResponse(val items: List<YouTubePlaylistItem> = emptyList())
    @Serializable private data class YouTubePlaylistItem(
        val id: String = "",
        val snippet: YouTubeSnippet? = null,
        val contentDetails: YouTubePlaylistContentDetails? = null,
    )
    @Serializable private data class YouTubePlaylistContentDetails(val itemCount: Int = 0)
    @Serializable private data class YouTubeSnippet(
        val title: String? = null,
        val channelTitle: String? = null,
        val thumbnails: YouTubeThumbnails? = null,
    )
    @Serializable private data class YouTubeThumbnails(
        val maxres: YouTubeThumbnail? = null,
        val high: YouTubeThumbnail? = null,
        val medium: YouTubeThumbnail? = null,
        val default: YouTubeThumbnail? = null,
    ) {
        fun bestUrl(): String? = high?.url ?: medium?.url ?: default?.url ?: maxres?.url
    }
    @Serializable private data class YouTubeThumbnail(val url: String? = null)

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
        const val SESSION_SETTING_KEY = "google.youtubeSession"
        const val CLIENT_ID_SETTING_KEY = "google.clientId"
        const val CLIENT_SECRET_ENVIRONMENT_KEY = "GOOGLE_OAUTH_CLIENT_SECRET"
        const val OAUTH_SCOPE = "openid email profile https://www.googleapis.com/auth/youtube.readonly"
        const val DEFAULT_CLIENT_ID = "229773709353-da0dsfj8sefdb5nmvc8933btmn424ca6.apps.googleusercontent.com"

        fun resolveClientId(configuredClientId: String): String =
            configuredClientId.trim().ifBlank { DEFAULT_CLIENT_ID }

        fun resolveClientSecret(configuredClientSecret: String, environmentSecret: String? = System.getenv(CLIENT_SECRET_ENVIRONMENT_KEY)): String? =
            environmentSecret?.trim()?.takeIf(String::isNotBlank)
                ?: configuredClientSecret.trim().takeIf(String::isNotBlank)

        fun authorizationCodeForm(clientId: String, clientSecret: String?, code: String, codeVerifier: String, redirectUri: String): String =
            parameters {
                append("client_id", clientId)
                clientSecret?.takeIf(String::isNotBlank)?.let { append("client_secret", it) }
                append("code", code)
                append("code_verifier", codeVerifier)
                append("redirect_uri", redirectUri)
                append("grant_type", "authorization_code")
            }.formUrlEncode()

        fun refreshTokenForm(clientId: String, clientSecret: String?, refreshToken: String): String =
            parameters {
                append("client_id", clientId)
                clientSecret?.takeIf(String::isNotBlank)?.let { append("client_secret", it) }
                append("refresh_token", refreshToken)
                append("grant_type", "refresh_token")
            }.formUrlEncode()

        private val sessionJson = Json { ignoreUnknownKeys = true; encodeDefaults = true }

        fun loadSession(settings: Map<String, String>): GoogleYouTubeSession? {
            val raw = settings[SESSION_SETTING_KEY]?.takeIf(String::isNotBlank) ?: return null
            return runCatching {
                sessionJson.decodeFromString(GoogleYouTubeSession.serializer(), raw)
                    .takeIf { it.accessToken.isNotBlank() }
            }.getOrNull()
        }

        fun encodeSession(session: GoogleYouTubeSession?): String =
            if (session == null) "" else sessionJson.encodeToString(session)
    }
}
