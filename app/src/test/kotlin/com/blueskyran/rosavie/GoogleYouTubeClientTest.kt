package com.blueskyran.rosavie

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class GoogleYouTubeClientTest {
    @Test
    fun `oauth scope requests identity and YouTube read access`() {
        assertEquals(
            "openid email profile https://www.googleapis.com/auth/youtube.readonly",
            GoogleYouTubeClient.OAUTH_SCOPE,
        )
    }

    @Test
    fun `configured client id wins over default desktop client id`() {
        assertEquals("configured-client", GoogleYouTubeClient.resolveClientId("configured-client"))
        assertEquals(GoogleYouTubeClient.DEFAULT_CLIENT_ID, GoogleYouTubeClient.resolveClientId(""))
    }

    @Test
    fun `environment client secret overrides local config and blank values are rejected`() {
        assertEquals("env-secret", GoogleYouTubeClient.resolveClientSecret("json-secret", "env-secret"))
        assertEquals("json-secret", GoogleYouTubeClient.resolveClientSecret("json-secret", " "))
        assertNull(GoogleYouTubeClient.resolveClientSecret(" ", " "))
    }

    @Test
    fun `authorization code form includes encoded client secret`() {
        val body = GoogleYouTubeClient.authorizationCodeForm(
            clientId = "client id",
            clientSecret = "secret&value",
            code = "code=one",
            codeVerifier = "verifier",
            redirectUri = "http://127.0.0.1:1234/callback",
        )
        assertEquals(
            "client_id=client+id&client_secret=secret%26value&code=code%3Done&code_verifier=verifier&redirect_uri=http%3A%2F%2F127.0.0.1%3A1234%2Fcallback&grant_type=authorization_code",
            body,
        )
    }

    @Test
    fun `authorization code form omits blank client secret for PKCE desktop OAuth`() {
        val body = GoogleYouTubeClient.authorizationCodeForm(
            clientId = "client id",
            clientSecret = null,
            code = "code=one",
            codeVerifier = "verifier",
            redirectUri = "http://127.0.0.1:1234/callback",
        )
        assertEquals(
            "client_id=client+id&code=code%3Done&code_verifier=verifier&redirect_uri=http%3A%2F%2F127.0.0.1%3A1234%2Fcallback&grant_type=authorization_code",
            body,
        )
    }

    @Test
    fun `refresh token form includes encoded client secret`() {
        val body = GoogleYouTubeClient.refreshTokenForm("client id", "secret&value", "refresh token")
        assertEquals(
            "client_id=client+id&client_secret=secret%26value&refresh_token=refresh+token&grant_type=refresh_token",
            body,
        )
    }

    @Test
    fun `refresh token form omits blank client secret for PKCE desktop OAuth`() {
        val body = GoogleYouTubeClient.refreshTokenForm("client id", null, "refresh token")
        assertEquals(
            "client_id=client+id&refresh_token=refresh+token&grant_type=refresh_token",
            body,
        )
    }

    @Test
    fun `unified auth result keeps id token and youtube session`() {
        val client = GoogleYouTubeClient()
        try {
            val parsed = client.parseTokenResponseJson(
                rawJson = """
                    {
                      "access_token": "ya29.access",
                      "refresh_token": "1//refresh",
                      "expires_in": 3600,
                      "id_token": "eyJ.google.idtoken"
                    }
                """.trimIndent(),
                email = "user@gmail.com",
                displayName = "User",
                nowEpochMs = 1_000_000L,
            )
            assertEquals("eyJ.google.idtoken", parsed.idToken)
            assertEquals("ya29.access", parsed.youtubeSession.accessToken)
            assertEquals("1//refresh", parsed.youtubeSession.refreshToken)
            assertEquals(1_000_000L + 3_600_000L, parsed.youtubeSession.expiresAtEpochMs)
            assertEquals("user@gmail.com", parsed.youtubeSession.email)
            assertEquals("User", parsed.youtubeSession.displayName)
        } finally {
            client.close()
        }
    }

    @Test
    fun `session encodes and decodes cleanly`() {
        val session = GoogleYouTubeSession(
            email = "user@gmail.com",
            displayName = "User",
            accessToken = "ya29.token",
            refreshToken = "1//refresh",
            expiresAtEpochMs = 1_900_000_000_000L,
        )
        val encoded = GoogleYouTubeClient.encodeSession(session)
        val decoded = GoogleYouTubeClient.loadSession(mapOf(GoogleYouTubeClient.SESSION_SETTING_KEY to encoded))
        assertEquals(session, decoded)
        assertNull(GoogleYouTubeClient.loadSession(mapOf(GoogleYouTubeClient.SESSION_SETTING_KEY to "")))
    }

    @Test
    fun `parses YouTube Data API v3 liked videos and playlists`() {
        val client = GoogleYouTubeClient()
        try {
            val likedJson = """
                {
                  "items": [
                    {
                      "id": "abc123",
                      "snippet": {
                        "title": "Night Song",
                        "channelTitle": "Artist Channel",
                        "thumbnails": {
                          "high": { "url": "https://img.youtube.com/vi/abc123/hqdefault.jpg" }
                        }
                      }
                    }
                  ]
                }
            """.trimIndent()
            val tracks = client.parseLikedVideosJson(likedJson)
            assertEquals(1, tracks.size)
            assertEquals("abc123", tracks[0].videoId)
            assertEquals("Night Song", tracks[0].title)
            assertEquals("Artist Channel", tracks[0].artist)

            val playlistsJson = """
                {
                  "items": [
                    {
                      "id": "PL999",
                      "snippet": {
                        "title": "Chill Mix",
                        "thumbnails": {
                          "medium": { "url": "https://i.ytimg.com/vi/xyz/mqdefault.jpg" }
                        }
                      },
                      "contentDetails": { "itemCount": 14 }
                    }
                  ]
                }
            """.trimIndent()
            val playlists = client.parsePlaylistsJson(playlistsJson)
            assertEquals(1, playlists.size)
            assertEquals("PL999", playlists[0].id)
            assertEquals("VLPL999", playlists[0].browseId)
            assertEquals("YouTube · 14 items", playlists[0].subtitle)
        } finally {
            client.close()
        }
    }

    @Test
    fun `parses YouTube channel title and falls back to YouTube User`() {
        val client = GoogleYouTubeClient()
        try {
            val channelJson = """
                {
                  "items": [
                    {
                      "snippet": { "title": "My Music Channel" }
                    }
                  ]
                }
            """.trimIndent()
            assertEquals("My Music Channel", client.parseChannelTitleJson(channelJson))
            assertEquals("", client.parseChannelTitleJson("""{"items":[]}"""))

            val parsed = client.parseTokenResponseJson(
                rawJson = """
                    {
                      "access_token": "ya29.access",
                      "id_token": "eyJ.google.idtoken"
                    }
                """.trimIndent(),
                email = "",
                displayName = "",
                nowEpochMs = 1_000_000L,
            )
            assertEquals("YouTube User", parsed.youtubeSession.displayName)
            assertEquals("", parsed.youtubeSession.email)
        } finally {
            client.close()
        }
    }
}
