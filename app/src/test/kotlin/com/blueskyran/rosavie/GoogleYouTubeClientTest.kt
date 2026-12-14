package com.blueskyran.rosavie

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class GoogleYouTubeClientTest {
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
}
