package com.blueskyran.rosavie

import java.awt.Dimension
import java.awt.Point
import java.awt.Rectangle

internal enum class IslandMode {
    COMPACT,
    HOVER,
    EXPANDED_LYRICS,
    EXPANDED_QUEUE,
}

internal enum class IslandPosition(val raw: String) {
    LEFT("LEFT"),
    CENTER("CENTER"),
    RIGHT("RIGHT"),
    ;

    companion object {
        fun fromRaw(raw: String): IslandPosition =
            entries.firstOrNull { it.raw == raw } ?: CENTER
    }
}

internal data class DynamicIslandState(
    val mode: IslandMode = IslandMode.COMPACT,
    val preferredWidth: Int = DEFAULT_WIDTH,
    val position: IslandPosition = IslandPosition.CENTER,
    val manuallyPositioned: Boolean = false,
    val pinnedExpanded: Boolean = false,
    val compactCustomWidth: Int? = null,
    val customWidth: Int? = null,
    val customHeight: Int? = null,
    val adaptiveLyricsWidth: Int = EXPANDED_MIN_WIDTH,
    val adaptiveLyricsHeight: Int = EXPANDED_LYRICS_HEIGHT,
) {
    val isExpanded: Boolean
        get() = mode != IslandMode.COMPACT

    fun clampedWidth(): Int = preferredWidth.coerceIn(MIN_WIDTH, MAX_WIDTH)

    fun targetDimension(): Dimension {
        if (mode == IslandMode.COMPACT) {
            val width = compactCustomWidth?.coerceIn(COMPACT_RESIZE_MIN_WIDTH, COMPACT_RESIZE_MAX_WIDTH) ?: COMPACT_WIDTH
            return Dimension(width, COMPACT_HEIGHT)
        }
        val base = when (mode) {
            IslandMode.COMPACT -> Dimension(COMPACT_WIDTH, COMPACT_HEIGHT)
            IslandMode.HOVER -> Dimension(HOVER_WIDTH, HOVER_HEIGHT)
            IslandMode.EXPANDED_LYRICS -> Dimension(maxOf(clampedWidth(), adaptiveLyricsWidth), adaptiveLyricsHeight)
            IslandMode.EXPANDED_QUEUE -> Dimension(maxOf(clampedWidth(), EXPANDED_MIN_WIDTH), EXPANDED_QUEUE_HEIGHT)
        }
        val width = customWidth?.coerceIn(RESIZE_MIN_WIDTH, RESIZE_MAX_WIDTH) ?: base.width
        val height = customHeight?.coerceIn(RESIZE_MIN_HEIGHT, RESIZE_MAX_HEIGHT) ?: base.height
        return Dimension(width, height)
    }

    fun calculateLocation(screenBounds: Rectangle, windowSize: Dimension): Point {
        val x = when (position) {
            IslandPosition.LEFT -> screenBounds.x + EDGE_MARGIN
            IslandPosition.RIGHT -> screenBounds.x + screenBounds.width - windowSize.width - EDGE_MARGIN
            IslandPosition.CENTER -> screenBounds.x + (screenBounds.width - windowSize.width) / 2
        }.coerceIn(screenBounds.x, (screenBounds.x + screenBounds.width - windowSize.width).coerceAtLeast(screenBounds.x))
        val y = screenBounds.y + EDGE_MARGIN
        return Point(x, y)
    }

    fun withAppearance(width: Int, positionRaw: String): DynamicIslandState = copy(
        preferredWidth = width.coerceIn(MIN_WIDTH, MAX_WIDTH),
        position = IslandPosition.fromRaw(positionRaw),
    )

    fun expandFromCompact(): DynamicIslandState = copy(
        mode = if (mode == IslandMode.COMPACT) IslandMode.HOVER else mode,
        pinnedExpanded = true,
    )

    fun collapseToCompact(): DynamicIslandState = copy(
        mode = IslandMode.COMPACT,
        pinnedExpanded = false,
    )

    fun withCompactResizedWidth(width: Int): DynamicIslandState = copy(
        mode = IslandMode.COMPACT,
        pinnedExpanded = false,
        compactCustomWidth = width.coerceIn(COMPACT_RESIZE_MIN_WIDTH, COMPACT_RESIZE_MAX_WIDTH),
    )

    fun withResizedSize(width: Int, height: Int): DynamicIslandState = copy(
        mode = if (mode == IslandMode.COMPACT) IslandMode.HOVER else mode,
        pinnedExpanded = true,
        customWidth = width.coerceIn(RESIZE_MIN_WIDTH, RESIZE_MAX_WIDTH),
        customHeight = height.coerceIn(RESIZE_MIN_HEIGHT, RESIZE_MAX_HEIGHT),
    )

    fun resetCustomSize(): DynamicIslandState = if (mode == IslandMode.COMPACT) {
        copy(compactCustomWidth = null)
    } else {
        copy(
            customWidth = null,
            customHeight = null,
        )
    }

    fun withAdaptiveLyricsSize(lines: List<LyricLine>): DynamicIslandState {
        val longestLine = lines.maxOfOrNull { it.text.length } ?: 0
        val width = (EXPANDED_MIN_WIDTH + ((longestLine - ADAPTIVE_BASE_CHARACTERS).coerceAtLeast(0) * ADAPTIVE_WIDTH_PER_CHARACTER))
            .coerceIn(EXPANDED_MIN_WIDTH, RESIZE_MAX_WIDTH)
        val wrappedRows = lines.sumOf { (it.text.length + ADAPTIVE_CHARACTERS_PER_ROW - 1) / ADAPTIVE_CHARACTERS_PER_ROW }
            .coerceAtLeast(1)
        val height = (ADAPTIVE_LYRICS_BASE_HEIGHT + ((wrappedRows - 3).coerceAtLeast(0) * ADAPTIVE_HEIGHT_PER_ROW))
            .coerceIn(EXPANDED_LYRICS_HEIGHT, RESIZE_MAX_HEIGHT)
        return copy(adaptiveLyricsWidth = width, adaptiveLyricsHeight = height)
    }

    fun withPosition(nextPosition: IslandPosition): DynamicIslandState = copy(
        position = nextPosition,
        manuallyPositioned = false,
    )

    fun withLyricsVisible(visible: Boolean): DynamicIslandState = when {
        visible -> copy(mode = IslandMode.EXPANDED_LYRICS, pinnedExpanded = true)
        mode == IslandMode.EXPANDED_LYRICS -> copy(mode = IslandMode.COMPACT, pinnedExpanded = false)
        else -> this
    }

    fun toggleLyrics(): DynamicIslandState = if (mode == IslandMode.EXPANDED_LYRICS) {
        copy(mode = IslandMode.COMPACT, pinnedExpanded = false)
    } else {
        copy(mode = IslandMode.EXPANDED_LYRICS, pinnedExpanded = true)
    }

    fun toggleQueue(): DynamicIslandState = if (mode == IslandMode.EXPANDED_QUEUE) {
        copy(mode = IslandMode.COMPACT, pinnedExpanded = false)
    } else {
        copy(mode = IslandMode.EXPANDED_QUEUE, pinnedExpanded = true)
    }

    companion object {
        const val MIN_WIDTH = 520
        const val MAX_WIDTH = 920
        const val DEFAULT_WIDTH = 620
        const val COMPACT_WIDTH = 410
        const val COMPACT_RESIZE_MIN_WIDTH = COMPACT_WIDTH
        const val COMPACT_RESIZE_MAX_WIDTH = 800
        const val HOVER_WIDTH = 480
        const val EXPANDED_MIN_WIDTH = 560
        const val COMPACT_HEIGHT = 76
        const val HOVER_HEIGHT = 112
        const val EXPANDED_LYRICS_HEIGHT = 276
        const val EXPANDED_QUEUE_HEIGHT = 320
        const val RESIZE_MIN_WIDTH = 460
        const val RESIZE_MAX_WIDTH = 1040
        const val RESIZE_MIN_HEIGHT = 112
        const val RESIZE_MAX_HEIGHT = 520
        const val ADAPTIVE_BASE_CHARACTERS = 42
        const val ADAPTIVE_CHARACTERS_PER_ROW = 55
        const val ADAPTIVE_WIDTH_PER_CHARACTER = 6
        const val ADAPTIVE_LYRICS_BASE_HEIGHT = EXPANDED_LYRICS_HEIGHT
        const val ADAPTIVE_HEIGHT_PER_ROW = 24
        const val EDGE_MARGIN = 16
    }
}
