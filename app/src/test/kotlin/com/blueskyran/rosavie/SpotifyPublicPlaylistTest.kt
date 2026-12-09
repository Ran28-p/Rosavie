package com.blueskyran.rosavie

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

class SpotifyPublicPlaylistTest {
    @Test
    fun parsesPublicEmbedRowsAndCapsTracksAtOneHundred() {
        val rows = (0..100).joinToString("") { index ->
            "<li data-testid=\"tracklist-row-$index\"><h3>Track $index</h3>" +
                "<h4>Artist &amp; Friend</h4><div data-testid=\"duration-cell\">03:30</div></li>"
        }
        val html = "<html><head><title>Daily Mix - Spotify | Spotify</title></head>" +
            "<body><ol aria-label=\"Track list\">$rows</ol></body></html>"

        val playlist = parsePublicPlaylist("playlist-id", html)

        assertEquals("Daily Mix", playlist.name)
        assertEquals(100, playlist.tracks.size)
        assertEquals("Artist & Friend", playlist.tracks.first().artist)
        assertEquals(210, playlist.tracks.first().durationSeconds)
    }

    @Test
    fun rejectsNonSpotifyHostsAndNonPlaylistUrls() {
        val client = SpotifyPublicPlaylistClient()

        val hostError = kotlin.test.assertFailsWith<IllegalArgumentException> {
            client.parsePlaylistId("https://example.com/playlist/abc")
        }
        val pathError = kotlin.test.assertFailsWith<IllegalArgumentException> {
            client.parsePlaylistId("https://open.spotify.com/album/abc")
        }

        assertTrue(hostError.message.orEmpty().contains("URL playlist"))
        assertTrue(pathError.message.orEmpty().contains("playlist"))
    }

    @Test
    fun acceptsPublicPlaylistUrlAndSpotifyUri() {
        val client = SpotifyPublicPlaylistClient()

        assertEquals("abc123", client.parsePlaylistId("https://open.spotify.com/playlist/abc123?si=share"))
        assertEquals("abc123", client.parsePlaylistId("spotify:playlist:abc123"))
    }

    @Test
    fun autoSelectsOnlyClearHighConfidenceMatch() {
        val source = SpotifyTrack("spotify-1", "Blue Sky", "The Band")
        val exact = MusicTrack("yt-1", "Blue Sky", "The Band", 200, null)
        val unrelated = MusicTrack("yt-2", "Blue Skies", "Different Artist", 210, null)

        val match = SpotifyTrackMatcher.rankCandidates(source, listOf(unrelated, exact))
        val ambiguous = SpotifyTrackMatcher.rankCandidates(source, listOf(exact, exact.copy(videoId = "yt-3")))

        assertEquals(exact, match.selected)
        assertNull(ambiguous.selected)
        assertEquals(2, ambiguous.candidates.size)
    }

    @Test
    fun prefersOfficialDurationMatchedCandidateOverLiveVersion() {
        val source = SpotifyTrack("spotify-1", "Blue Sky", "The Band", durationSeconds = 200)
        val live = MusicTrack("yt-live", "Blue Sky Live", "The Band", 320, null)
        val official = MusicTrack("yt-official", "Blue Sky", "The Band", 202, null)

        val match = SpotifyTrackMatcher.rankCandidates(source, listOf(live, official))

        assertEquals(official, match.selected)
        assertEquals(listOf(official, live), match.candidates.take(2))
    }

    @Test
    fun rejectsSpotifyEmbedWithoutTrackList() {
        val failure = kotlin.test.assertFailsWith<java.io.IOException> {
            parsePublicPlaylist("playlist-id", "<html><head><title>Private</title></head><body></body></html>")
        }

        assertTrue(failure.message.orEmpty().contains("privat"))
    }
}
