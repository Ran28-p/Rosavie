package com.blueskyran.rosavie

import java.awt.Dimension
import java.awt.Rectangle
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class DynamicIslandStateTest {
    @Test
    fun `clamps preferred width within bounds`() {
        val narrow = DynamicIslandState().withAppearance(400, "CENTER")
        val wide = DynamicIslandState().withAppearance(1400, "CENTER")
        assertEquals(DynamicIslandState.MIN_WIDTH, narrow.clampedWidth())
        assertEquals(DynamicIslandState.MAX_WIDTH, wide.clampedWidth())
    }

    @Test
    fun `falls back to CENTER for unknown position`() {
        val state = DynamicIslandState().withAppearance(760, "TOP_SECRET")
        assertEquals(IslandPosition.CENTER, state.position)
    }

    @Test
    fun `computes LEFT CENTER RIGHT coordinates within screen bounds`() {
        val screen = Rectangle(100, 50, 1920, 1080)
        val size = Dimension(DynamicIslandState.COMPACT_WIDTH, DynamicIslandState.COMPACT_HEIGHT)

        val left = DynamicIslandState(position = IslandPosition.LEFT).calculateLocation(screen, size)
        val center = DynamicIslandState(position = IslandPosition.CENTER).calculateLocation(screen, size)
        val right = DynamicIslandState(position = IslandPosition.RIGHT).calculateLocation(screen, size)

        assertEquals(116, left.x)
        assertEquals(66, left.y)
        assertEquals(100 + (1920 - DynamicIslandState.COMPACT_WIDTH) / 2, center.x)
        assertEquals(100 + 1920 - DynamicIslandState.COMPACT_WIDTH - 16, right.x)
    }

    @Test
    fun `switches between compact lyrics and queue modes cleanly`() {
        val initial = DynamicIslandState()
        assertFalse(initial.isExpanded)
        assertEquals(DynamicIslandState.COMPACT_WIDTH, initial.targetDimension().width)
        assertEquals(DynamicIslandState.COMPACT_HEIGHT, initial.targetDimension().height)
        assertEquals(DynamicIslandState.HOVER_WIDTH, initial.copy(mode = IslandMode.HOVER).targetDimension().width)

        val lyrics = initial.withLyricsVisible(true)
        assertTrue(lyrics.isExpanded)
        assertEquals(IslandMode.EXPANDED_LYRICS, lyrics.mode)
        assertEquals(DynamicIslandState.EXPANDED_LYRICS_HEIGHT, lyrics.targetDimension().height)

        val queue = lyrics.toggleQueue()
        assertEquals(IslandMode.EXPANDED_QUEUE, queue.mode)
        assertEquals(DynamicIslandState.EXPANDED_QUEUE_HEIGHT, queue.targetDimension().height)

        // Closing lyrics while queue is open should not collapse queue unexpectedly
        val stillQueue = queue.withLyricsVisible(false)
        assertEquals(IslandMode.EXPANDED_QUEUE, stillQueue.mode)

        val collapsed = stillQueue.toggleQueue()
        assertEquals(IslandMode.COMPACT, collapsed.mode)
        assertFalse(collapsed.isExpanded)
    }

    @Test
    fun `expands from compact, resizes within bounds, and collapses cleanly`() {
        val initial = DynamicIslandState()
        val expanded = initial.expandFromCompact()
        assertEquals(IslandMode.HOVER, expanded.mode)
        assertTrue(expanded.pinnedExpanded)
        assertTrue(expanded.isExpanded)

        val resized = expanded.withResizedSize(2000, 900)
        assertEquals(DynamicIslandState.RESIZE_MAX_WIDTH, resized.targetDimension().width)
        assertEquals(DynamicIslandState.RESIZE_MAX_HEIGHT, resized.targetDimension().height)

        val tooSmall = expanded.withResizedSize(100, 20)
        assertEquals(DynamicIslandState.RESIZE_MIN_WIDTH, tooSmall.targetDimension().width)
        assertEquals(DynamicIslandState.RESIZE_MIN_HEIGHT, tooSmall.targetDimension().height)

        val reset = resized.resetCustomSize()
        assertEquals(DynamicIslandState.HOVER_WIDTH, reset.targetDimension().width)
        assertEquals(DynamicIslandState.HOVER_HEIGHT, reset.targetDimension().height)

        val collapsed = reset.collapseToCompact()
        assertEquals(IslandMode.COMPACT, collapsed.mode)
        assertFalse(collapsed.pinnedExpanded)
        assertEquals(DynamicIslandState.COMPACT_WIDTH, collapsed.targetDimension().width)
    }

    @Test
    fun `adapts lyrics size for long lines within safe bounds`() {
        val lines = listOf(
            LyricLine(0, "Short line"),
            LyricLine(1_000, "This is a deliberately long lyric line that needs more horizontal space to remain readable"),
            LyricLine(2_000, "Another line"),
        )

        val adaptive = DynamicIslandState().withAdaptiveLyricsSize(lines)

        assertTrue(adaptive.adaptiveLyricsWidth > DynamicIslandState.EXPANDED_MIN_WIDTH)
        assertTrue(adaptive.adaptiveLyricsHeight >= DynamicIslandState.EXPANDED_LYRICS_HEIGHT)
        assertTrue(adaptive.adaptiveLyricsWidth <= DynamicIslandState.RESIZE_MAX_WIDTH)
        assertTrue(adaptive.adaptiveLyricsHeight <= DynamicIslandState.RESIZE_MAX_HEIGHT)
        assertEquals(adaptive.adaptiveLyricsWidth, adaptive.copy(mode = IslandMode.EXPANDED_LYRICS).targetDimension().width)
    }

    @Test
    fun `manual size overrides adaptive lyrics size`() {
        val state = DynamicIslandState()
            .withAdaptiveLyricsSize(listOf(LyricLine(0, "A very long lyric line")))
            .copy(mode = IslandMode.EXPANDED_LYRICS)
            .withResizedSize(900, 400)

        assertEquals(900, state.targetDimension().width)
        assertEquals(400, state.targetDimension().height)
    }

    @Test
    fun `toggles lyrics mode and snaps position cleanly`() {
        val initial = DynamicIslandState().copy(manuallyPositioned = true)
        val lyrics = initial.toggleLyrics()
        assertEquals(IslandMode.EXPANDED_LYRICS, lyrics.mode)
        assertTrue(lyrics.pinnedExpanded)

        val snapped = lyrics.withPosition(IslandPosition.RIGHT)
        assertEquals(IslandPosition.RIGHT, snapped.position)
        assertFalse(snapped.manuallyPositioned)

        val backToCompact = snapped.toggleLyrics()
        assertEquals(IslandMode.COMPACT, backToCompact.mode)
        assertFalse(backToCompact.pinnedExpanded)
    }

    @Test
    fun `resizes compact mode width only within bounds and resets cleanly`() {
        val initial = DynamicIslandState()
        val widened = initial.withCompactResizedWidth(580)
        assertEquals(IslandMode.COMPACT, widened.mode)
        assertEquals(580, widened.targetDimension().width)
        assertEquals(DynamicIslandState.COMPACT_HEIGHT, widened.targetDimension().height)

        val tooNarrow = widened.withCompactResizedWidth(200)
        assertEquals(DynamicIslandState.COMPACT_RESIZE_MIN_WIDTH, tooNarrow.targetDimension().width)

        val tooWide = widened.withCompactResizedWidth(1500)
        assertEquals(DynamicIslandState.COMPACT_RESIZE_MAX_WIDTH, tooWide.targetDimension().width)

        val reset = tooWide.resetCustomSize()
        assertEquals(DynamicIslandState.COMPACT_WIDTH, reset.targetDimension().width)
        assertEquals(DynamicIslandState.COMPACT_HEIGHT, reset.targetDimension().height)
    }
}
