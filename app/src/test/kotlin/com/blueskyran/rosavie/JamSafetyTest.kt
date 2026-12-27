package com.blueskyran.rosavie

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class JamSafetyTest {
    @Test
    fun `validates 11-char youtube video ids and rejects path traversal`() {
        assertTrue(JamSafety.isVideoId("dQw4w9WgXcQ"))
        assertTrue(JamSafety.isVideoId("abc_DEF-123"))
        assertFalse(JamSafety.isVideoId("../etc/passwd"))
        assertFalse(JamSafety.isVideoId("short"))
    }

    @Test
    fun `sanitizes peer track thumbnails to youtube image hosts only`() {
        val safe = JamSafety.sanitizeTrack(
            JamTrack(
                id = "dQw4w9WgXcQ",
                title = "Test",
                artist = "Artist",
                thumbnailUrl = "https://i.ytimg.com/vi/dQw4w9WgXcQ/hqdefault.jpg",
            ),
        )
        assertNotNull(safe)
        assertEquals("https://i.ytimg.com/vi/dQw4w9WgXcQ/hqdefault.jpg", safe.thumbnailUrl)

        val unsafeThumb = JamSafety.sanitizeTrack(
            JamTrack(
                id = "dQw4w9WgXcQ",
                title = "Test",
                artist = "Artist",
                thumbnailUrl = "https://evil.example.com/pixel.png",
            ),
        )
        assertNotNull(unsafeThumb)
        assertNull(unsafeThumb.thumbnailUrl)

        val badId = JamSafety.sanitizeTrack(
            JamTrack(id = "../../bad", title = "Bad", artist = "X"),
        )
        assertNull(badId)
    }
}
