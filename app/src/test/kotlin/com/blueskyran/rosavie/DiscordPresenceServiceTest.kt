package com.blueskyran.rosavie

import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class DiscordPresenceServiceTest {
    @Test
    fun `buildActivityPayload encodes listening activity and timestamps`() {
        val track = MusicTrack(
            videoId = "vid-1",
            title = "Night Drive",
            artist = "Rosavie",
            durationSeconds = 200,
            thumbnailUrl = "https://example.com/cover.jpg",
        )
        val state = PlaybackState(
            queue = listOf(track),
            currentIndex = 0,
            isPlaying = true,
            positionMs = 30_000L,
            durationMs = 200_000L,
        )

        val raw = DiscordPresenceService.buildActivityPayload(track, state, nowMs = 1_700_000_000_000L)
        val root = Json.parseToJsonElement(raw).jsonObject
        assertEquals("SET_ACTIVITY", root["cmd"]?.jsonPrimitive?.content)
        val activity = root["args"]!!.jsonObject["activity"]!!.jsonObject
        assertEquals("2", activity["type"]?.jsonPrimitive?.content)
        assertEquals("Night Drive", activity["details"]?.jsonPrimitive?.content)
        assertEquals("Rosavie", activity["state"]?.jsonPrimitive?.content)
        val timestamps = activity["timestamps"]!!.jsonObject
        assertEquals("1699999970", timestamps["start"]?.jsonPrimitive?.content)
        assertEquals("1700000170", timestamps["end"]?.jsonPrimitive?.content)
    }

    @Test
    fun `buildClearPayload sets null activity`() {
        val raw = DiscordPresenceService.buildClearPayload()
        val root = Json.parseToJsonElement(raw).jsonObject
        assertEquals("SET_ACTIVITY", root["cmd"]?.jsonPrimitive?.content)
        assertTrue(root["args"]!!.jsonObject["activity"].toString() == "null")
    }
}
