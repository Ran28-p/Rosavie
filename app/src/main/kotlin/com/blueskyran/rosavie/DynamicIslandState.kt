package com.blueskyran.rosavie

import java.awt.Dimension
import java.awt.Point
import java.awt.Rectangle

internal enum class IslandMode {
    COMPACT,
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
) {
    val isExpanded: Boolean
        get() = mode != IslandMode.COMPACT

    fun clampedWidth(): Int = preferredWidth.coerceIn(MIN_WIDTH, MAX_WIDTH)

    fun targetDimension(): Dimension = when (mode) {
        IslandMode.COMPACT -> Dimension(clampedWidth(), COMPACT_HEIGHT)
        IslandMode.EXPANDED_LYRICS -> Dimension(maxOf(clampedWidth(), EXPANDED_MIN_WIDTH), EXPANDED_LYRICS_HEIGHT)
        IslandMode.EXPANDED_QUEUE -> Dimension(maxOf(clampedWidth(), EXPANDED_MIN_WIDTH), EXPANDED_QUEUE_HEIGHT)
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

    fun withLyricsVisible(visible: Boolean): DynamicIslandState = when {
        visible -> copy(mode = IslandMode.EXPANDED_LYRICS)
        mode == IslandMode.EXPANDED_LYRICS -> copy(mode = IslandMode.COMPACT)
        else -> this
    }

    fun toggleQueue(): DynamicIslandState = copy(
        mode = if (mode == IslandMode.EXPANDED_QUEUE) IslandMode.COMPACT else IslandMode.EXPANDED_QUEUE,
    )

    companion object {
        const val MIN_WIDTH = 620
        const val MAX_WIDTH = 920
        const val DEFAULT_WIDTH = 760
        const val EXPANDED_MIN_WIDTH = 860
        const val COMPACT_HEIGHT = 116
        const val EXPANDED_LYRICS_HEIGHT = 340
        const val EXPANDED_QUEUE_HEIGHT = 380
        const val EDGE_MARGIN = 16
    }
}
