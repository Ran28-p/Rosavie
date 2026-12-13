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
    val customWidth: Int? = null,
    val customHeight: Int? = null,
) {
    val isExpanded: Boolean
        get() = mode != IslandMode.COMPACT

    fun clampedWidth(): Int = preferredWidth.coerceIn(MIN_WIDTH, MAX_WIDTH)

    fun targetDimension(): Dimension {
        val base = when (mode) {
            IslandMode.COMPACT -> Dimension(COMPACT_WIDTH, COMPACT_HEIGHT)
            IslandMode.HOVER -> Dimension(HOVER_WIDTH, HOVER_HEIGHT)
            IslandMode.EXPANDED_LYRICS -> Dimension(maxOf(clampedWidth(), EXPANDED_MIN_WIDTH), EXPANDED_LYRICS_HEIGHT)
            IslandMode.EXPANDED_QUEUE -> Dimension(maxOf(clampedWidth(), EXPANDED_MIN_WIDTH), EXPANDED_QUEUE_HEIGHT)
        }
        if (mode == IslandMode.COMPACT) return base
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

    fun withResizedSize(width: Int, height: Int): DynamicIslandState = copy(
        mode = if (mode == IslandMode.COMPACT) IslandMode.HOVER else mode,
        pinnedExpanded = true,
        customWidth = width.coerceIn(RESIZE_MIN_WIDTH, RESIZE_MAX_WIDTH),
        customHeight = height.coerceIn(RESIZE_MIN_HEIGHT, RESIZE_MAX_HEIGHT),
    )

    fun resetCustomSize(): DynamicIslandState = copy(
        customWidth = null,
        customHeight = null,
    )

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
        const val EDGE_MARGIN = 16
    }
}
