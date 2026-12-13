package com.blueskyran.rosavie

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode as AnimRepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.automirrored.filled.QueueMusic
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.awt.ComposePanel
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.awt.Cursor
import java.awt.Dimension
import java.awt.GraphicsEnvironment
import java.awt.MouseInfo
import java.awt.Point
import java.awt.Window
import javax.swing.JWindow
import javax.swing.SwingUtilities

/** Compose player dock hosted in the same non-activating utility window contract. */
internal class DynamicIslandOverlayCompose(
    private val onTogglePlayback: () -> Unit,
    private val onPrevious: () -> Unit,
    private val onNext: () -> Unit,
    private val onToggleShuffle: () -> Unit,
    private val onCycleRepeat: () -> Unit,
    private val onSeek: (Long) -> Unit,
    private val onToggleLyrics: () -> Unit,
    private val onOpenNowPlaying: () -> Unit,
) {
    private var window: JWindow? = null
    private var interopApplied = false
    private var state by mutableStateOf(PlaybackState())
    private var islandState by mutableStateOf(DynamicIslandState())

    fun setAppearance(width: Int, position: String) {
        islandState = islandState.withAppearance(width, position)
        SwingUtilities.invokeLater { window?.let(::resizeWindow) }
    }

    fun update(next: PlaybackState, showLyrics: Boolean) {
        if (next.current == null) return hide()
        SwingUtilities.invokeLater {
            state = next
            if (showLyrics) {
                islandState = islandState.withLyricsVisible(true)
            } else if (islandState.mode == IslandMode.EXPANDED_LYRICS && !islandState.pinnedExpanded) {
                islandState = islandState.withLyricsVisible(false)
            }
            val overlay = window ?: createWindow()
            resizeWindow(overlay)
            if (!overlay.isVisible) overlay.isVisible = true
            if (!interopApplied) {
                WindowsOverlayInterop.apply(overlay)
                interopApplied = true
            } else {
                WindowsOverlayInterop.keepAboveWithoutActivation(overlay)
            }
        }
    }

    fun hide() { SwingUtilities.invokeLater { window?.isVisible = false } }

    fun close() {
        SwingUtilities.invokeLater {
            window?.dispose()
            window = null
            interopApplied = false
        }
    }

    private fun createWindow(): JWindow {
        val overlay = JWindow().apply {
            isAlwaysOnTop = true
            isAutoRequestFocus = false
            setFocusableWindowState(false)
            type = Window.Type.UTILITY
            background = java.awt.Color(0, 0, 0, 0)
        }
        val composePanel = ComposePanel()
        composePanel.setContent { WithRosavieImageLoader { IslandContent() } }
        overlay.contentPane.add(composePanel)
        window = overlay
        return overlay
    }

    private fun resizeWindow(overlay: JWindow) {
        val target = islandState.targetDimension()
        overlay.size = target
        if (!islandState.manuallyPositioned) {
            val bounds = GraphicsEnvironment.getLocalGraphicsEnvironment()
                .defaultScreenDevice.defaultConfiguration.bounds
            overlay.location = islandState.calculateLocation(bounds, target)
        }
    }

    private fun dragWindowByScreenPointer(pointerStart: Point, windowStart: Point) {
        val overlay = window ?: return
        val current = MouseInfo.getPointerInfo()?.location ?: return
        overlay.location = Point(
            windowStart.x + (current.x - pointerStart.x),
            windowStart.y + (current.y - pointerStart.y),
        )
        islandState = islandState.copy(manuallyPositioned = true)
    }

    private fun resizeWindowByScreenPointer(pointerStart: Point, sizeStart: Dimension) {
        val overlay = window ?: return
        val current = MouseInfo.getPointerInfo()?.location ?: return
        val nextWidth = sizeStart.width + (current.x - pointerStart.x)
        val nextHeight = sizeStart.height + (current.y - pointerStart.y)
        islandState = islandState.withResizedSize(nextWidth, nextHeight)
        resizeWindow(overlay)
    }


    @Composable
    private fun IslandContent() {
        val track = state.current ?: return
        val palette = rememberArtworkPalette(track.thumbnailUrl)
        val duration = state.durationMs.takeIf { it > 0 } ?: (track.durationSeconds ?: 0) * 1000L
        val position = state.positionMs.coerceIn(0L, duration.coerceAtLeast(0L))
        val interactionSource = remember { MutableInteractionSource() }
        val isHovered by interactionSource.collectIsHoveredAsState()
        val effectiveMode = when {
            islandState.mode == IslandMode.EXPANDED_LYRICS || islandState.mode == IslandMode.EXPANDED_QUEUE -> islandState.mode
            islandState.pinnedExpanded -> IslandMode.HOVER
            isHovered -> IslandMode.HOVER
            else -> IslandMode.COMPACT
        }
        LaunchedEffect(effectiveMode) {
            if (islandState.mode != effectiveMode && islandState.mode != IslandMode.EXPANDED_LYRICS && islandState.mode != IslandMode.EXPANDED_QUEUE) {
                islandState = islandState.copy(mode = effectiveMode)
                window?.let(::resizeWindow)
            }
        }
        val artSize by animateDpAsState(
            targetValue = when (effectiveMode) {
                IslandMode.COMPACT -> 26.dp
                IslandMode.HOVER -> 54.dp
                else -> 84.dp
            },
            animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessLow),
            label = "islandArtSize",
        )
        val artScale by animateFloatAsState(
            targetValue = if (state.isPlaying) 1f else 0.94f,
            animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessLow),
            label = "islandArtScale",
        )
        val shape = RoundedCornerShape(if (effectiveMode == IslandMode.COMPACT) 22.dp else 24.dp)

        Box(
            Modifier
                .fillMaxSize()
                .hoverable(interactionSource)
                .clip(shape)
                .frostedSurface(shape = shape, palette = palette, alpha = 0.94f)
                .pointerHoverIcon(PointerIcon(Cursor.getPredefinedCursor(Cursor.MOVE_CURSOR)))
                .pointerInput(Unit) {
                    var pointerStart: Point? = null
                    var windowStart: Point? = null
                    detectDragGestures(
                        onDragStart = {
                            pointerStart = MouseInfo.getPointerInfo()?.location
                            windowStart = window?.location
                        },
                        onDrag = { change, _ ->
                            change.consume()
                            val pStart = pointerStart ?: return@detectDragGestures
                            val wStart = windowStart ?: return@detectDragGestures
                            dragWindowByScreenPointer(pStart, wStart)
                        },
                        onDragEnd = {
                            pointerStart = null
                            windowStart = null
                        },
                        onDragCancel = {
                            pointerStart = null
                            windowStart = null
                        },
                    )
                }
                .padding(horizontal = if (effectiveMode == IslandMode.COMPACT) 10.dp else 14.dp, vertical = if (effectiveMode == IslandMode.COMPACT) 6.dp else 12.dp),
        ) {
            if (effectiveMode == IslandMode.COMPACT) {
                CompactIslandContent(track, position, palette, artSize, artScale)
                return@Box
            }
            Box(Modifier.fillMaxSize()) {
                Row(Modifier.fillMaxSize(), verticalAlignment = Alignment.CenterVertically) {
                    TrackArtwork(
                        track.thumbnailUrl,
                        Modifier
                            .size(artSize)
                            .scale(artScale)
                            .pointerHoverIcon(PointerIcon.Hand)
                            .pointerInput(Unit) {
                                detectTapGestures(
                                    onTap = { onTogglePlayback() },
                                    onDoubleTap = { onOpenNowPlaying() },
                                )
                            },
                        RoundedCornerShape(16.dp),
                    )
                    Spacer(Modifier.width(14.dp))
                    Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Column(
                                Modifier
                                    .weight(1f)
                                    .pointerHoverIcon(PointerIcon.Hand)
                                    .pointerInput(Unit) {
                                        detectTapGestures(
                                            onDoubleTap = { onOpenNowPlaying() },
                                        )
                                    },
                            ) {
                                Text(track.title, color = palette.onBackground, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                Text(state.error ?: track.artist, color = if (state.error == null) palette.onBackgroundVariant else palette.accent, fontSize = 11.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                            IconButton(
                                onClick = {
                                    islandState = islandState.withLyricsVisible(islandState.mode != IslandMode.EXPANDED_LYRICS)
                                    window?.let(::resizeWindow)
                                    onToggleLyrics()
                                },
                                modifier = Modifier.size(30.dp).pointerHoverIcon(PointerIcon.Hand),
                            ) {
                                Icon(
                                    if (islandState.mode == IslandMode.EXPANDED_LYRICS) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                    "Perbesar lirik",
                                    tint = palette.accent,
                                    modifier = Modifier.size(18.dp),
                                )
                            }
                            IconButton(
                                onClick = onOpenNowPlaying,
                                modifier = Modifier.size(30.dp).pointerHoverIcon(PointerIcon.Hand),
                            ) {
                                Icon(
                                    Icons.AutoMirrored.Filled.OpenInNew,
                                    "Buka Now Playing",
                                    tint = palette.onBackgroundVariant,
                                    modifier = Modifier.size(16.dp),
                                )
                            }
                            IconButton(
                                onClick = {
                                    islandState = islandState.collapseToCompact()
                                    window?.let(::resizeWindow)
                                },
                                modifier = Modifier.size(30.dp).pointerHoverIcon(PointerIcon.Hand),
                            ) {
                                Icon(
                                    Icons.Default.CloseFullscreen,
                                    "Perkecil",
                                    tint = palette.onBackgroundVariant,
                                    modifier = Modifier.size(16.dp),
                                )
                            }
                        }
                        AnimatedVisibility(
                            visible = islandState.mode == IslandMode.EXPANDED_LYRICS,
                            enter = fadeIn() + expandVertically(),
                            exit = fadeOut() + shrinkVertically(),
                        ) {
                            LyricsPreview(state, palette.accent)
                        }
                        AnimatedVisibility(
                            visible = islandState.mode == IslandMode.EXPANDED_QUEUE,
                            enter = fadeIn() + expandVertically(),
                            exit = fadeOut() + shrinkVertically(),
                        ) {
                            IslandQueuePreview(state, palette)
                        }
                        ThinScrubber(
                            value = if (duration > 0) position.toFloat() / duration else 0f,
                            onValueChange = { onSeek((it * duration).toLong()) },
                            enabled = !state.isLoading && duration > 0,
                            activeColor = palette.accent,
                            modifier = Modifier.fillMaxWidth().pointerHoverIcon(PointerIcon.Hand),
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(formatIslandTime(position), color = palette.onBackgroundVariant, fontSize = 10.sp)
                            Spacer(Modifier.weight(1f))
                            IslandControls(palette)
                            Spacer(Modifier.weight(1f))
                            Text(formatIslandTime(duration), color = palette.onBackgroundVariant, fontSize = 10.sp)
                        }
                    }
                }
                ResizeHandle(
                    color = palette.onBackgroundVariant.copy(alpha = 0.55f),
                    modifier = Modifier.align(Alignment.BottomEnd),
                )
            }
        }
    }

    @Composable
    private fun CompactIslandContent(
        track: MusicTrack,
        position: Long,
        palette: ArtworkPalette,
        artSize: androidx.compose.ui.unit.Dp,
        artScale: Float,
    ) {
        val activeLyricIndex = state.lyrics.lines.indexOfLast { it.startMs <= position }
        val activeLyric = state.lyrics.lines.getOrNull(activeLyricIndex)?.text?.takeIf { it.isNotBlank() }
        Row(
            Modifier
                .fillMaxSize()
                .pointerHoverIcon(PointerIcon.Hand)
                .pointerInput(Unit) {
                    detectTapGestures(
                        onTap = {
                            islandState = islandState.expandFromCompact()
                            window?.let(::resizeWindow)
                        },
                        onDoubleTap = { onOpenNowPlaying() },
                    )
                },
            verticalAlignment = Alignment.CenterVertically,
        ) {
            TrackArtwork(
                track.thumbnailUrl,
                Modifier.size(artSize).scale(artScale),
                RoundedCornerShape(8.dp),
            )
            Spacer(Modifier.width(8.dp))
            Text(
                activeLyric ?: "${track.title} — ${track.artist}",
                color = palette.onBackground,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f),
            )
            if (state.isPlaying) {
                Spacer(Modifier.width(6.dp))
                LiveEqualizerDots(palette.accent)
            }
            Spacer(Modifier.width(4.dp))
            IconButton(
                onClick = onTogglePlayback,
                modifier = Modifier.size(28.dp).pointerHoverIcon(PointerIcon.Hand),
            ) {
                Icon(
                    if (state.isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                    "Putar",
                    tint = palette.accent,
                    modifier = Modifier.size(16.dp),
                )
            }
            IconButton(
                onClick = {
                    islandState = islandState.expandFromCompact()
                    window?.let(::resizeWindow)
                },
                modifier = Modifier.size(26.dp).pointerHoverIcon(PointerIcon.Hand),
            ) {
                Icon(
                    Icons.Default.OpenInFull,
                    "Perbesar",
                    tint = palette.onBackgroundVariant,
                    modifier = Modifier.size(14.dp),
                )
            }
        }
    }

    @Composable
    private fun LiveEqualizerDots(color: Color) {
        val transition = rememberInfiniteTransition(label = "islandEq")
        val bar1 by transition.animateFloat(
            initialValue = 0.35f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(tween(420, easing = FastOutSlowInEasing), AnimRepeatMode.Reverse),
            label = "eq1",
        )
        val bar2 by transition.animateFloat(
            initialValue = 0.9f,
            targetValue = 0.3f,
            animationSpec = infiniteRepeatable(tween(520, easing = FastOutSlowInEasing), AnimRepeatMode.Reverse),
            label = "eq2",
        )
        val bar3 by transition.animateFloat(
            initialValue = 0.45f,
            targetValue = 0.95f,
            animationSpec = infiniteRepeatable(tween(380, easing = FastOutSlowInEasing), AnimRepeatMode.Reverse),
            label = "eq3",
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(2.dp),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.height(12.dp),
        ) {
            listOf(bar1, bar2, bar3).forEach { fraction ->
                Box(
                    Modifier
                        .width(2.5.dp)
                        .fillMaxHeight(fraction)
                        .clip(CircleShape)
                        .background(color),
                )
            }
        }
    }

    @Composable
    private fun ResizeHandle(color: Color, modifier: Modifier = Modifier) {
        Box(
            modifier = modifier
                .size(18.dp)
                .pointerHoverIcon(PointerIcon(Cursor.getPredefinedCursor(Cursor.SE_RESIZE_CURSOR)))
                .pointerInput(Unit) {
                    detectTapGestures(
                        onDoubleTap = {
                            islandState = islandState.resetCustomSize()
                            window?.let(::resizeWindow)
                        },
                    )
                }
                .pointerInput(Unit) {
                    var pointerStart: Point? = null
                    var sizeStart: Dimension? = null
                    detectDragGestures(
                        onDragStart = {
                            pointerStart = MouseInfo.getPointerInfo()?.location
                            sizeStart = window?.size
                        },
                        onDrag = { change, _ ->
                            change.consume()
                            val pStart = pointerStart ?: return@detectDragGestures
                            val sStart = sizeStart ?: return@detectDragGestures
                            resizeWindowByScreenPointer(pStart, sStart)
                        },
                        onDragEnd = {
                            pointerStart = null
                            sizeStart = null
                        },
                        onDragCancel = {
                            pointerStart = null
                            sizeStart = null
                        },
                    )
                },
            contentAlignment = Alignment.BottomEnd,
        ) {
            Canvas(Modifier.size(12.dp)) {
                val stroke = 1.5.dp.toPx()
                drawLine(color, Offset(size.width * 0.35f, size.height), Offset(size.width, size.height * 0.35f), strokeWidth = stroke)
                drawLine(color, Offset(size.width * 0.68f, size.height), Offset(size.width, size.height * 0.68f), strokeWidth = stroke)
            }
        }
    }

    @Composable
    private fun LyricsPreview(current: PlaybackState, accent: Color) {
        val active = current.lyrics.lines.indexOfLast { it.startMs <= current.positionMs }
        val lines = current.lyrics.lines.drop((active - 1).coerceAtLeast(0)).take(3)
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            if (current.lyrics.isLoading) Text("Mencari lirik…", color = RosavieColors.muted, fontSize = 12.sp)
            else if (lines.isEmpty()) Text(current.lyrics.message ?: "Lirik belum tersedia", color = RosavieColors.muted, fontSize = 12.sp)
            else lines.forEachIndexed { index, line ->
                val isCurrent = (active <= 0 && index == 0) || (active > 0 && index == 1)
                Text(
                    line.text,
                    color = if (isCurrent) accent else RosavieColors.muted,
                    fontSize = if (isCurrent) 14.sp else 11.sp,
                    fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Normal,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }

    @Composable
    private fun IslandQueuePreview(current: PlaybackState, palette: ArtworkPalette) {
        val upcomingStart = (current.currentIndex + 1).coerceAtLeast(0)
        val upcoming = if (upcomingStart in current.queue.indices) {
            current.queue.subList(upcomingStart, current.queue.size).take(5)
        } else {
            emptyList()
        }
        Column(modifier = Modifier.fillMaxWidth().heightIn(max = 150.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text("Berikutnya (${upcoming.size})", color = palette.onBackgroundVariant, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
            if (upcoming.isEmpty()) {
                Text("Antrean berikutnya kosong.", color = palette.onBackgroundVariant, fontSize = 12.sp)
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    itemsIndexed(upcoming, key = { idx, item -> "iq-$idx-${item.videoId}" }) { _, item ->
                        Row(
                            modifier = Modifier.fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .background(palette.elevated.copy(alpha = 0.7f))
                                .padding(horizontal = 8.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            TrackArtwork(item.thumbnailUrl, Modifier.size(28.dp), RoundedCornerShape(6.dp))
                            Spacer(Modifier.width(8.dp))
                            Column(Modifier.weight(1f)) {
                                Text(item.title, color = palette.onBackground, fontSize = 12.sp, fontWeight = FontWeight.Medium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                Text(item.artist, color = palette.onBackgroundVariant, fontSize = 10.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                        }
                    }
                }
            }
        }
    }

    @Composable
    private fun IslandControls(palette: ArtworkPalette) {
        val btnMod = Modifier.pointerHoverIcon(PointerIcon.Hand)
        IconButton(onClick = onToggleShuffle, enabled = state.current != null, modifier = btnMod) {
            Icon(Icons.Default.Shuffle, "Acak", tint = if (state.shuffleEnabled) palette.accent else palette.onBackgroundVariant)
        }
        IconButton(onClick = onCycleRepeat, enabled = state.current != null, modifier = btnMod) {
            Icon(
                if (state.repeatMode == RepeatMode.ONE) Icons.Default.RepeatOne else Icons.Default.Repeat,
                "Ulangi",
                tint = if (state.repeatMode == RepeatMode.OFF) palette.onBackgroundVariant else palette.accent,
            )
        }
        IconButton(onClick = onPrevious, enabled = !state.isLoading, modifier = btnMod) {
            Icon(Icons.Default.SkipPrevious, "Sebelumnya", tint = palette.onBackground)
        }
        IconButton(onClick = onTogglePlayback, enabled = !state.isLoading, modifier = btnMod) {
            Icon(if (state.isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow, "Putar", tint = palette.accent)
        }
        IconButton(onClick = onNext, enabled = !state.isLoading, modifier = btnMod) {
            Icon(Icons.Default.SkipNext, "Berikutnya", tint = palette.onBackground)
        }
        IconButton(
            onClick = {
                islandState = islandState.toggleQueue()
                window?.let(::resizeWindow)
            },
            modifier = btnMod,
        ) {
            Icon(
                Icons.AutoMirrored.Filled.QueueMusic,
                "Antrean",
                tint = if (islandState.mode == IslandMode.EXPANDED_QUEUE) palette.accent else palette.onBackgroundVariant,
            )
        }
    }

    private fun formatIslandTime(value: Long): String {
        val seconds = (value.coerceAtLeast(0) / 1000).toInt()
        return "${seconds / 60}:${(seconds % 60).toString().padStart(2, '0')}"
    }
}
