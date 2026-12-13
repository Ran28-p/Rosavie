package com.blueskyran.rosavie

import androidx.compose.ui.graphics.Color
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class KaraokeLyricsTest {
    @Test
    fun `resolveLineEndMs uses explicit endMs, then next line start, then track duration`() {
        val lines = listOf(
            LyricLine(startMs = 1_000L, text = "First line", endMs = 3_200L),
            LyricLine(startMs = 4_000L, text = "Second line", endMs = 0L),
            LyricLine(startMs = 8_000L, text = "Last line", endMs = 0L),
        )

        assertEquals(3_200L, resolveLineEndMs(lines, 0, trackDurationMs = 20_000L))
        assertEquals(8_000L, resolveLineEndMs(lines, 1, trackDurationMs = 20_000L))
        assertEquals(20_000L, resolveLineEndMs(lines, 2, trackDurationMs = 20_000L))
        assertEquals(11_500L, resolveLineEndMs(lines, 2, trackDurationMs = 0L))
    }

    @Test
    fun `computeActiveWordIndex weights progress by character length`() {
        val text = "hi wonderful day"
        // Lengths: "hi"=2, "wonderful"=9, "day"=3 -> total=14
        // Fractions: [0..2/14), [2/14..11/14), [11/14..1]
        assertEquals(-1, computeActiveWordIndex(text, positionMs = 900L, startMs = 1_000L, endMs = 15_000L))
        assertEquals(0, computeActiveWordIndex(text, positionMs = 1_000L, startMs = 1_000L, endMs = 15_000L))
        assertEquals(1, computeActiveWordIndex(text, positionMs = 5_000L, startMs = 1_000L, endMs = 15_000L))
        assertEquals(2, computeActiveWordIndex(text, positionMs = 13_000L, startMs = 1_000L, endMs = 15_000L))
        assertEquals(2, computeActiveWordIndex(text, positionMs = 15_000L, startMs = 1_000L, endMs = 15_000L))
    }

    @Test
    fun `buildKaraokeAnnotatedString highlights sung active and upcoming words`() {
        val text = "one two three"
        val sung = Color.Cyan
        val active = Color.White
        val upcoming = Color.Gray

        val annotated = buildKaraokeAnnotatedString(
            text = text,
            activeWordIndex = 1,
            sungColor = sung,
            activeColor = active,
            upcomingColor = upcoming,
        )

        assertEquals(text, annotated.text)
        assertTrue(annotated.spanStyles.any { it.item.color == sung && it.start == 0 && it.end == 3 })
        assertTrue(annotated.spanStyles.any { it.item.color == active && it.start == 4 && it.end == 7 })
        assertTrue(annotated.spanStyles.any { it.item.color == upcoming && it.start == 8 && it.end == 13 })
    }
}
