package com.blueskyran.rosavie

import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class SponsorBlockClientTest {
    @Test
    fun `sha256Prefix4 returns 4 lowercase hex chars`() {
        val prefix = SponsorBlockClient.sha256Prefix4("dQw4w9WgXcQ")
        assertEquals(4, prefix.length)
        assertTrue(prefix.all { it in '0'..'9' || it in 'a'..'f' })
    }

    @Test
    fun `parseSegments filters by videoId, skip action, and minimum length`() {
        val payload = """
            [
              {
                "videoID": "other123",
                "segments": [
                  { "segment": [10.0, 30.0], "actionType": "skip", "videoDuration": 180.0 }
                ]
              },
              {
                "videoID": "target123",
                "segments": [
                  { "segment": [45.0, 62.5], "actionType": "skip", "videoDuration": 200.0 },
                  { "segment": [5.0, 5.2], "actionType": "skip", "videoDuration": 200.0 },
                  { "segment": [70.0, 90.0], "actionType": "mute", "videoDuration": 200.0 },
                  { "segment": [0.0, 12.0], "actionType": "skip", "videoDuration": 200.0 }
                ]
              }
            ]
        """.trimIndent()

        val parsed = SponsorBlockClient.parseSegments(payload, "target123")
        assertEquals(2, parsed.size)
        assertEquals(0.0, parsed[0].startSec)
        assertEquals(12.0, parsed[0].endSec)
        assertEquals(45.0, parsed[1].startSec)
        assertEquals(62.5, parsed[1].endSec)
        assertTrue(parsed[0].fits(201.0))
        assertFalse(parsed[0].fits(150.0))
    }

    @Test
    fun `fetchSegments handles HTTP errors gracefully`() = runBlocking {
        val client = SponsorBlockClient(httpGet = { error("network down") })
        assertEquals(emptyList(), client.fetchSegments("target123"))
    }
}
