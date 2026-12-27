package com.blueskyran.rosavie

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNull
import kotlin.test.assertTrue

class FreeHybridCoreTest {
    private fun track(id: String, title: String, artist: String = "Artist A", thumb: String? = null) = MusicTrack(
        videoId = id,
        title = title,
        artist = artist,
        durationSeconds = 180,
        thumbnailUrl = thumb,
    )

    @Test
    fun `cloud quota guard blocks writes downloads and oversized rooms`() {
        var day = 100L
        val guard = CloudQuotaGuard(2, 100L, 50, 3, 2) { day }
        assertIs<CloudBudgetDecision.Allowed>(guard.checkWrite(20))
        guard.recordWrite()
        guard.recordWrite()
        assertIs<CloudBudgetDecision.Blocked>(guard.checkWrite(10))
        assertIs<CloudBudgetDecision.Blocked>(guard.checkWrite(51))
        assertIs<CloudBudgetDecision.Blocked>(guard.checkDownload(120L))
        guard.recordDownload(60L)
        assertIs<CloudBudgetDecision.Blocked>(guard.checkDownload(41L))
        assertIs<CloudBudgetDecision.Blocked>(guard.validateRoomCounts(4, 1))
        assertIs<CloudBudgetDecision.Blocked>(guard.validateRoomCounts(1, 3))
        day += 1L
        assertIs<CloudBudgetDecision.Allowed>(guard.checkWrite(20))
        guard.pauseForRemoteError("HTTP 403")
        val paused = guard.checkWrite(10)
        assertIs<CloudBudgetDecision.Blocked>(paused)
        assertEquals("HTTP 403", paused.reason)
        guard.resume()
        assertIs<CloudBudgetDecision.Allowed>(guard.checkWrite(10))
    }

    @Test
    fun `recommendation engine is deterministic deduplicates and respects skips`() {
        val liked = track("vid00000001", "Alpha", "Nadin")
        val skipped = track("vid00000002", "Beta", "Nadin")
        val fresh = track("vid00000003", "Gamma", "Hindia")
        val state = SessionLibraryState(
            likedTracks = listOf(liked, liked),
            recentTracks = listOf(skipped, liked),
            playlists = listOf(LocalMusicPlaylist("p1", "Saved", tracks = listOf(fresh, liked))),
            playCounts = mapOf(liked.videoId to 4L, skipped.videoId to 1L, fresh.videoId to 0L),
            playEvents = listOf(
                PlayEvent("e1", PlaybackEventType.COMPLETED, liked, 100L),
                PlayEvent("e2", PlaybackEventType.SKIPPED, skipped, 200L),
                PlayEvent("e3", PlaybackEventType.SKIPPED, skipped, 300L),
            ),
        )
        val first = RecommendationEngine.generate(state, RecommendationRequest(RecommendationIntent.MIX, limit = 10))
        val second = RecommendationEngine.generate(state, RecommendationRequest(RecommendationIntent.MIX, limit = 10))
        assertEquals(first, second)
        assertEquals(3, first.size)
        assertEquals(liked.videoId, first.first().track.videoId)
        assertTrue(first.first().reasons.contains("Disukai"))
        assertTrue(first.last { it.track.videoId == skipped.videoId }.reasons.any { it.startsWith("Dilewati") })
        assertEquals(fresh.videoId, RecommendationEngine.generate(state, RecommendationRequest(RecommendationIntent.FRESH)).first().track.videoId)
        assertEquals(listOf(fresh.videoId), RecommendationEngine.generate(state, RecommendationRequest(RecommendationIntent.ARTIST, targetArtist = "hindia")).map { it.track.videoId })
        assertTrue(RecommendationEngine.generate(state, RecommendationRequest(RecommendationIntent.MIX, excludeVideoIds = setOf(liked.videoId))).none { it.track.videoId == liked.videoId })
    }

    @Test
    fun `recommendation engine handles empty library safely`() {
        val empty = SessionLibraryState()
        assertTrue(RecommendationEngine.generate(empty).isEmpty())
        val preview = RecommendationEngine.generatePlaylistPreview(empty)
        assertTrue(preview.tracks.isEmpty())
        assertTrue(preview.suggestedName.isNotBlank())
    }

    @Test
    fun `playlist share codec round-trips safely and rejects invalid input`() {
        val playlist = LocalMusicPlaylist(
            id = "local-secret-id",
            name = "Malam Tenang",
            description = "Lagu sebelum tidur",
            customCoverPath = "C:\\Users\\secret\\cover.png",
            tracks = listOf(
                track("dQw4w9WgXcQ", "Song One", "Artist One", "https://i.ytimg.com/vi/dQw4w9WgXcQ/hqdefault.jpg"),
                track("abc_DEF-123", "Song Two", "Artist Two", "https://evil.example.com/pixel.png"),
                track("dQw4w9WgXcQ", "Duplicate", "Artist One"),
                track("bad-id", "Should Skip", "Nope"),
            ),
        )
        val encoded = PlaylistShareCodec.export(playlist)
        assertTrue(!encoded.contains("local-secret-id"))
        assertTrue(!encoded.contains("cover.png"))
        assertTrue(!encoded.contains("evil.example.com"))
        val outcome = PlaylistShareCodec.import(encoded)
        assertIs<PlaylistShareImportOutcome.Valid>(outcome)
        assertEquals("Malam Tenang", outcome.payload.name)
        assertEquals(2, outcome.payload.tracks.size)
        assertNull(outcome.payload.tracks[1].thumbnailUrl)
        assertIs<PlaylistShareImportOutcome.Invalid>(PlaylistShareCodec.import(""))
        assertIs<PlaylistShareImportOutcome.Invalid>(PlaylistShareCodec.import("{bad json"))
        assertIs<PlaylistShareImportOutcome.Invalid>(PlaylistShareCodec.import("""{"schemaVersion":99,"name":"X","tracks":[]}"""))
        assertIs<PlaylistShareImportOutcome.Invalid>(PlaylistShareCodec.import("""{"schemaVersion":1,"name":"X","tracks":[{"videoId":"../bad","title":"T","artist":"A"}]}"""))
        assertIs<PlaylistShareImportOutcome.Invalid>(PlaylistShareCodec.import("x".repeat(FreeTierLimits.SHARE_MAX_PAYLOAD_CHARS + 1)))
    }
}
