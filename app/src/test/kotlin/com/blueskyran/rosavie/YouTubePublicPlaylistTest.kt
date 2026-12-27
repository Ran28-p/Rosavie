package com.blueskyran.rosavie

import java.io.IOException
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

class YouTubePublicPlaylistTest {
    @Test
    fun acceptsStandardPublicPlaylistUrls() {
        val client = YouTubePublicPlaylistClient()

        assertEquals(
            "PL1234567890_abc-DEF",
            client.parsePlaylistId("https://www.youtube.com/playlist?list=PL1234567890_abc-DEF"),
        )
        assertEquals(
            "PLxyz987",
            client.parsePlaylistId("https://youtube.com/playlist?list=PLxyz987&si=share"),
        )
        assertEquals(
            "PLmusic123",
            client.parsePlaylistId("https://music.youtube.com/playlist?list=PLmusic123"),
        )
    }

    @Test
    fun rejectsInvalidHostsSchemesAndNonPlaylistUrls() {
        val client = YouTubePublicPlaylistClient()

        assertFailsWith<IllegalArgumentException> {
            client.parsePlaylistId("http://www.youtube.com/playlist?list=PL123")
        }
        assertFailsWith<IllegalArgumentException> {
            client.parsePlaylistId("https://example.com/playlist?list=PL123")
        }
        assertFailsWith<IllegalArgumentException> {
            client.parsePlaylistId("https://www.youtube.com/watch?v=dQw4w9WgXcQ")
        }
        assertFailsWith<IllegalArgumentException> {
            client.parsePlaylistId("https://www.youtube.com/playlist")
        }
        assertFailsWith<IllegalArgumentException> {
            client.parsePlaylistId("https://youtu.be/dQw4w9WgXcQ")
        }
    }

    @Test
    fun parsesPlaylistItemsSkipsInvalidEntriesAndCapsAtOneHundred() {
        val validItems = (1..105).joinToString(",") { index ->
            """
            {
              "playlistVideoRenderer": {
                "videoId": "vid${index.toString().padStart(8, '0')}",
                "title": { "runs": [{ "text": "Song $index" }] },
                "shortBylineText": { "runs": [{ "text": "Artist $index" }] },
                "lengthSeconds": "215",
                "thumbnail": { "thumbnails": [{ "url": "https://i.ytimg.com/vi/vid${index.toString().padStart(8, '0')}/hqdefault.jpg" }] }
              }
            }
            """.trimIndent()
        }
        val html = """
            <html><script>var ytInitialData = {
              "metadata": {
                "playlistMetadataRenderer": { "title": "My Public Mix" }
              },
              "contents": {
                "twoColumnBrowseResultsRenderer": {
                  "tabs": [{
                    "tabRenderer": {
                      "content": {
                        "sectionListRenderer": {
                          "contents": [{
                            "itemSectionRenderer": {
                              "contents": [{
                                "playlistVideoListRenderer": {
                                  "contents": [
                                    { "playlistVideoRenderer": { "videoId": "", "title": { "simpleText": "Missing id" } } },
                                    { "playlistVideoRenderer": { "videoId": "badtitle", "title": { "simpleText": "Private video" } } },
                                    $validItems
                                  ]
                                }
                              }]
                            }
                          }]
                        }
                      }
                    }
                  }]
                }
              }
            };</script></html>
        """.trimIndent()

        val playlist = parsePublicYouTubePlaylist("PL123", html)

        assertEquals("PL123", playlist.id)
        assertEquals("My Public Mix", playlist.name)
        assertEquals(100, playlist.tracks.size)
        assertEquals("vid00000001", playlist.tracks.first().videoId)
        assertEquals("Song 1", playlist.tracks.first().title)
        assertEquals("Artist 1", playlist.tracks.first().artist)
        assertEquals(215, playlist.tracks.first().durationSeconds)
        assertEquals("https://i.ytimg.com/vi/vid00000001/hqdefault.jpg", playlist.tracks.first().thumbnailUrl)
        assertEquals("vid00000100", playlist.tracks.last().videoId)
    }

    @Test
    fun rejectsPlaylistWithoutPlayablePublicItems() {
        val failure = assertFailsWith<IOException> {
            parsePublicYouTubePlaylist("PLempty", "<html><body>No data</body></html>")
        }

        assertTrue(failure.message.orEmpty().contains("privat", ignoreCase = true))
    }
}
