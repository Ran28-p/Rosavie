package com.blueskyran.rosavie

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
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
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.awt.ComposePanel
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.isShiftPressed
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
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

/** Compose player dock hosted in the non-activating utility window contract. */
@OptIn(ExperimentalComposeUiApi::class)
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
    private var composePanel: ComposePanel? = null
    private var interopApplied = false
    private var closed = false
    private var state by mutableStateOf(PlaybackState())
    private var lastRoundedRegionSize: Dimension? = null
    private var lastRoundedRegionRadius: Int? = null

    private fun runOnEdt(action: () -> Unit) {
        if (SwingUtilities.isEventDispatchThread()) action() else SwingUtilities.invokeLater(action)
    }
    private var islandState by mutableStateOf(DynamicIslandState())

    fun setAppearance(width: Int, position: String) {
        if (closed) return
        islandState = islandState.withAppearance(width, position)
        runOnEdt { if (!closed) window?.let(::resizeWindow) }
    }

    fun update(next: PlaybackState, showLyrics: Boolean) {
        if (closed) return
        if (next.current == null) return hide()
        runOnEdt {
            if (closed) return@runOnEdt
            state = next
            val activeLyricIndex = next.lyrics.lines.indexOfLast { it.startMs <= next.positionMs }.coerceAtLeast(0)
            val adaptiveLyricLines = next.lyrics.lines.drop(activeLyricIndex).take(3)
            if (showLyrics && islandState.mode == IslandMode.COMPACT) {
                islandState = islandState
                    .withAdaptiveLyricsSize(adaptiveLyricLines)
                    .withLyricsVisible(true)
            } else if (showLyrics && islandState.mode == IslandMode.EXPANDED_LYRICS && islandState.customWidth == null && islandState.customHeight == null) {
                islandState = islandState.withAdaptiveLyricsSize(adaptiveLyricLines)
            } else if (!showLyrics && islandState.mode == IslandMode.EXPANDED_LYRICS && !islandState.pinnedExpanded) {
                islandState = islandState.withLyricsVisible(false)
            }
            val overlay = window ?: createWindow()
            resizeWindow(overlay)
            val becameVisible = !overlay.isVisible
            if (becameVisible) overlay.isVisible = true
            if (!interopApplied) {
                WindowsOverlayInterop.apply(overlay)
                WindowsOverlayInterop.applyRoundedRegion(overlay, currentCornerRadiusDp())
                interopApplied = true
            } else {
                WindowsOverlayInterop.keepAboveWithoutActivation(overlay)
                if (becameVisible) {
                    WindowsOverlayInterop.applyRoundedRegion(overlay, currentCornerRadiusDp())
                }
            }
        }
    }

    fun hide() {
        if (closed) return
        runOnEdt { if (!closed) window?.isVisible = false }
    }

    fun close() {
        if (closed) return
        closed = true
        runOnEdt {
            composePanel?.dispose()
            composePanel = null
            window?.dispose()
            window = null
            interopApplied = false
            lastRoundedRegionSize = null
            lastRoundedRegionRadius = null
        }
    }

    private fun createWindow(): JWindow {
        val overlay = JWindow().apply {
            isAlwaysOnTop = true
            isAutoRequestFocus = false
            setFocusableWindowState(false)
            type = Window.Type.UTILITY
            // Keep window opaque for Win32/Skiko hit-testing; SetWindowRgn clips rounded corners.
            background = java.awt.Color(18, 18, 22)
        }
        val panel = ComposePanel()
        panel.setContent { WithRosavieImageLoader { IslandContent() } }
        overlay.contentPane.add(panel)
        composePanel = panel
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
        if (overlay.isDisplayable) {
            val radius = currentCornerRadiusDp()
            if (lastRoundedRegionSize != target || lastRoundedRegionRadius != radius) {
                WindowsOverlayInterop.applyRoundedRegion(overlay, radius)
                lastRoundedRegionSize = Dimension(target)
                lastRoundedRegionRadius = radius
            }
        }
    }

    private fun currentCornerRadiusDp(): Int =
        if (islandState.mode == IslandMode.COMPACT) 20 else 24

    private fun updateStateAndResize(transform: (DynamicIslandState) -> DynamicIslandState) {
        islandState = transform(islandState)
        window?.let(::resizeWindow)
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

    private fun resizeCompactWidthByScreenPointer(pointerStart: Point, sizeStart: Dimension) {
        val overlay = window ?: return
        val current = MouseInfo.getPointerInfo()?.location ?: return
        val nextWidth = sizeStart.width + (current.x - pointerStart.x)
        islandState = islandState.withCompactResizedWidth(nextWidth)
        resizeWindow(overlay)
    }

    @Composable
    private fun IslandContent() {
        val track = state.current ?: return
        val palette = rememberArtworkPalette(track.thumbnailUrl)
        val duration = state.durationMs.takeIf { it > 0 } ?: (track.durationSeconds ?: 0) * 1000L
        val position = state.positionMs.coerceIn(0L, duration.coerceAtLeast(0L))
        val effectiveMode = islandState.mode

        val artScale by animateFloatAsState(
            targetValue = if (state.isPlaying) 1f else 0.94f,
            animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessLow),
            label = "islandArtScale",
        )
        val shape = RoundedCornerShape(currentCornerRadiusDp().dp)

        Box(
            Modifier
                .fillMaxSize()
                .clip(shape)
                .frostedSurface(shape = shape, palette = palette, alpha = 0.95f)
                .onPreviewKeyEvent { event ->
                    if (event.type != KeyEventType.KeyDown) return@onPreviewKeyEvent false
                    when (event.key) {
                        Key.Spacebar -> {
                            onTogglePlayback()
                            true
                        }
                        Key.DirectionLeft -> {
                            if (event.isShiftPressed) onPrevious()
                            else onSeek((position - 5_000L).coerceAtLeast(0L))
                            true
                        }
                        Key.DirectionRight -> {
                            if (event.isShiftPressed) onNext()
                            else onSeek((position + 5_000L).coerceAtMost(duration.coerceAtLeast(0L)))
                            true
                        }
                        Key.L -> {
                            updateStateAndResize { it.toggleLyrics() }
                            onToggleLyrics()
                            true
                        }
                        Key.Q -> {
                            updateStateAndResize { it.toggleQueue() }
                            true
                        }
                        Key.Escape -> {
                            if (effectiveMode != IslandMode.COMPACT) {
                                updateStateAndResize { it.collapseToCompact() }
                                true
                            } else false
                        }
                        else -> false
                    }
                }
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
        ) {
            AnimatedContent(
                targetState = effectiveMode == IslandMode.COMPACT,
                transitionSpec = { fadeIn() togetherWith fadeOut() },
                label = "islandModeContent",
                modifier = Modifier
                    .fillMaxSize()
                    .padding(
                        horizontal = if (effectiveMode == IslandMode.COMPACT) 12.dp else 16.dp,
                        vertical = if (effectiveMode == IslandMode.COMPACT) 10.dp else 14.dp,
                    ),
            ) { isCompact ->
                if (isCompact) {
                    CompactIslandContent(track, position, duration, palette, artScale)
                } else {
                    ExpandedIslandContent(track, position, duration, palette, artScale)
                }
            }
            if (effectiveMode == IslandMode.COMPACT) {
                CompactRightResizeHandle(
                    color = palette.onBackgroundVariant.copy(alpha = 0.45f),
                    modifier = Modifier.align(Alignment.CenterEnd),
                )
            }
        }
    }

    @Composable
    private fun CompactIslandContent(
        track: MusicTrack,
        position: Long,
        duration: Long,
        palette: ArtworkPalette,
        artScale: Float,
    ) {
        val activeIndex = state.lyrics.lines.indexOfLast { it.startMs <= position }
        val previewLines = previewLyricLines(state.lyrics.lines, position)

        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            TrackArtwork(
                track.thumbnailUrl,
                Modifier
                    .size(46.dp)
                    .scale(artScale)
                    .pointerHoverIcon(PointerIcon.Hand)
                    .semantics {
                        role = Role.Button
                        contentDescription = "Buka mode lirik untuk ${track.title}"
                    }
                    .pointerInput(Unit) {
                        detectTapGestures(
                            onTap = { updateStateAndResize { it.toggleLyrics() } },
                            onDoubleTap = { onOpenNowPlaying() },
                        )
                    },
                RoundedCornerShape(11.dp),
            )
            Spacer(Modifier.width(10.dp))
            Column(
                modifier = Modifier.width(184.dp),
                verticalArrangement = Arrangement.spacedBy(3.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .semantics(mergeDescendants = true) {
                                liveRegion = LiveRegionMode.Polite
                                contentDescription = "Sedang diputar: ${track.title} oleh ${track.artist}"
                            }
                            .pointerHoverIcon(PointerIcon.Hand)
                            .pointerInput(Unit) {
                                detectTapGestures(
                                    onTap = { updateStateAndResize { it.toggleLyrics() } },
                                    onDoubleTap = { onOpenNowPlaying() },
                                )
                            },
                    ) {
                        Text(
                            text = track.title,
                            color = palette.onBackground,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                            text = state.error ?: track.artist,
                            color = if (state.error == null) palette.onBackgroundVariant else palette.accent,
                            fontSize = 9.5.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                    Spacer(Modifier.width(4.dp))
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(1.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        IslandActionButton(
                            icon = Icons.Default.SkipPrevious,
                            description = "Lagu sebelumnya",
                            tint = palette.onBackground,
                            enabled = !state.isLoading,
                            buttonSize = 22.dp,
                            iconSize = 14.dp,
                            onClick = onPrevious,
                        )
                        IslandActionButton(
                            icon = if (state.isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                            description = if (state.isPlaying) "Jeda" else "Putar",
                            stateText = if (state.isPlaying) "Sedang diputar" else "Dijeda",
                            tint = palette.onBackground,
                            enabled = !state.isLoading,
                            buttonSize = 22.dp,
                            iconSize = 15.dp,
                            onClick = onTogglePlayback,
                        )
                        IslandActionButton(
                            icon = Icons.Default.SkipNext,
                            description = "Lagu berikutnya",
                            tint = palette.onBackground,
                            enabled = !state.isLoading,
                            buttonSize = 22.dp,
                            iconSize = 14.dp,
                            onClick = onNext,
                        )
                        IslandActionButton(
                            icon = Icons.Default.MoreHoriz,
                            description = "Perluas Dynamic Island dan tampilkan lirik",
                            tint = palette.onBackgroundVariant,
                            buttonSize = 20.dp,
                            iconSize = 13.dp,
                            onClick = { updateStateAndResize { it.toggleLyrics() } },
                        )
                    }
                }
                ThinScrubber(
                    value = if (duration > 0) position.toFloat() / duration else 0f,
                    onValueChange = { onSeek((it * duration).toLong()) },
                    enabled = !state.isLoading && duration > 0,
                    idleHeight = 3.dp,
                    activeHeight = 6.dp,
                    activeColor = palette.accent,
                    inactiveColor = palette.onBackground.copy(alpha = 0.20f),
                    modifier = Modifier.fillMaxWidth().pointerHoverIcon(PointerIcon.Hand),
                )
            }
            Spacer(Modifier.width(10.dp))
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(8.dp))
                    .clickable(role = Role.Button) { updateStateAndResize { it.toggleLyrics() } }
                    .pointerHoverIcon(PointerIcon.Hand)
                    .padding(start = 4.dp, end = 6.dp, top = 2.dp, bottom = 2.dp),
                verticalArrangement = Arrangement.Center,
            ) {
                when {
                    state.lyrics.isLoading -> Text(
                        text = "Mencari lirik…",
                        color = palette.onBackgroundVariant,
                        fontSize = 10.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    previewLines.isEmpty() -> Text(
                        text = state.lyrics.message ?: "Lirik belum tersedia",
                        color = palette.onBackgroundVariant.copy(alpha = 0.75f),
                        fontSize = 10.sp,
                        lineHeight = 13.sp,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                    else -> {
                        val baseIndex = activeIndex.coerceAtLeast(0)
                        previewLines.forEachIndexed { offset, line ->
                            val lineIndex = baseIndex + offset
                            val isCurrent = lineIndex == activeIndex || (activeIndex < 0 && offset == 0)
                            KaraokeLyricText(
                                line = line,
                                lineEndMs = resolveLineEndMs(state.lyrics.lines, lineIndex, duration),
                                positionMs = position,
                                isActiveLine = isCurrent,
                                sungColor = palette.accent.copy(alpha = 0.78f),
                                activeColor = palette.accent,
                                upcomingColor = palette.onBackgroundVariant.copy(alpha = 0.65f),
                                inactiveLineColor = palette.onBackgroundVariant.copy(alpha = 0.60f),
                                fontSize = if (isCurrent) 10.5.sp else 9.5.sp,
                                lineHeight = if (isCurrent) 13.sp else 12.sp,
                                fontWeight = if (isCurrent) FontWeight.SemiBold else FontWeight.Normal,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                    }
                }
            }
        }
    }

    @Composable
    private fun ExpandedIslandContent(
        track: MusicTrack,
        position: Long,
        duration: Long,
        palette: ArtworkPalette,
        artScale: Float,
    ) {
        val artSize by animateDpAsState(
            targetValue = if (islandState.mode == IslandMode.HOVER) 64.dp else 112.dp,
            animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessLow),
            label = "expandedArtSize",
        )

        Box(Modifier.fillMaxSize()) {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                // Left column: Artwork, Title, Artist, Scrubber, Time, Transport controls
                Column(
                    modifier = Modifier
                        .width(168.dp)
                        .fillMaxHeight(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    TrackArtwork(
                        track.thumbnailUrl,
                        Modifier
                            .size(artSize)
                            .scale(artScale)
                            .pointerHoverIcon(PointerIcon.Hand)
                            .semantics {
                                role = Role.Button
                                contentDescription = if (state.isPlaying) "Jeda ${track.title}" else "Putar ${track.title}"
                            }
                            .pointerInput(Unit) {
                                detectTapGestures(
                                    onTap = { onTogglePlayback() },
                                    onDoubleTap = { onOpenNowPlaying() },
                                )
                            },
                        RoundedCornerShape(16.dp),
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = track.title,
                        color = palette.onBackground,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    Text(
                        text = state.error ?: track.artist,
                        color = if (state.error == null) palette.onBackgroundVariant else palette.accent,
                        fontSize = 11.sp,
                        textAlign = TextAlign.Center,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    Spacer(Modifier.height(6.dp))
                    ThinScrubber(
                        value = if (duration > 0) position.toFloat() / duration else 0f,
                        onValueChange = { onSeek((it * duration).toLong()) },
                        enabled = !state.isLoading && duration > 0,
                        idleHeight = 5.dp,
                        activeHeight = 8.dp,
                        activeColor = palette.accent,
                        inactiveColor = palette.onBackground.copy(alpha = 0.22f),
                        modifier = Modifier.fillMaxWidth().pointerHoverIcon(PointerIcon.Hand),
                    )
                    Text(
                        text = "${formatIslandTime(position)} / ${formatIslandTime(duration)}",
                        color = palette.onBackgroundVariant,
                        fontSize = 10.sp,
                        style = TextStyle(fontFeatureSettings = "tnum"),
                    )
                    Spacer(Modifier.weight(1f))
                    IslandControls(palette)
                }

                // Right column: Inner panel with Lirik/Antrean pill, accessibility actions, and 3-line lyrics or queue
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(16.dp))
                        .background(palette.background.copy(alpha = 0.45f))
                        .border(1.dp, palette.divider.copy(alpha = 0.25f), RoundedCornerShape(16.dp))
                        .padding(14.dp),
                ) {
                    ExpandedRightHeader(palette)
                    Spacer(Modifier.height(10.dp))
                    Box(Modifier.weight(1f).fillMaxWidth()) {
                        if (islandState.mode == IslandMode.EXPANDED_QUEUE) {
                            IslandQueuePreview(state, palette)
                        } else {
                            LyricsPreview(state, duration, palette)
                        }
                    }
                }
            }

            ResizeHandle(
                color = palette.onBackgroundVariant.copy(alpha = 0.55f),
                modifier = Modifier.align(Alignment.BottomEnd),
            )
        }
    }

    @Composable
    private fun ExpandedRightHeader(palette: ArtworkPalette) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                IslandActionButton(
                    icon = Icons.AutoMirrored.Filled.OpenInNew,
                    description = "Buka Now Playing di Rosavie",
                    tint = palette.onBackgroundVariant,
                    buttonSize = 26.dp,
                    iconSize = 14.dp,
                    onClick = onOpenNowPlaying,
                )
                IslandActionButton(
                    icon = Icons.Default.SwapHoriz,
                    description = "Pindah posisi Dynamic Island (${islandState.position.raw})",
                    tint = palette.onBackgroundVariant,
                    buttonSize = 26.dp,
                    iconSize = 14.dp,
                    onClick = {
                        val entries = IslandPosition.entries
                        val next = entries[(entries.indexOf(islandState.position) + 1) % entries.size]
                        updateStateAndResize { it.withPosition(next) }
                    },
                )
                IslandActionButton(
                    icon = Icons.Default.CloseFullscreen,
                    description = "Perkecil ke mode minimalis",
                    tint = palette.onBackgroundVariant,
                    buttonSize = 26.dp,
                    iconSize = 14.dp,
                    onClick = { updateStateAndResize { it.collapseToCompact() } },
                )
            }
            Spacer(Modifier.weight(1f))
            val isQueue = islandState.mode == IslandMode.EXPANDED_QUEUE
            val pillLabel = if (isQueue) "Antrean" else "Lirik"
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(palette.elevated.copy(alpha = 0.85f))
                    .border(1.dp, palette.divider.copy(alpha = 0.3f), RoundedCornerShape(8.dp))
                    .clickable(role = Role.Button) {
                        updateStateAndResize {
                            if (isQueue) it.toggleLyrics() else it.toggleQueue()
                        }
                    }
                    .pointerHoverIcon(PointerIcon.Hand)
                    .semantics {
                        contentDescription = if (isQueue) "Mode Antrean, ketuk untuk pindah ke Lirik" else "Mode Lirik, ketuk untuk pindah ke Antrean"
                    }
                    .padding(horizontal = 10.dp, vertical = 4.dp),
            ) {
                Text(
                    text = pillLabel,
                    color = palette.onBackground,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                )
            }
        }
    }

    @Composable
    private fun LyricsPreview(current: PlaybackState, trackDurationMs: Long, palette: ArtworkPalette) {
        val totalLines = current.lyrics.lines.size
        val active = current.lyrics.lines.indexOfLast { it.startMs <= current.positionMs }
        val startIndex = if (active < 0) 0 else active.coerceAtMost((totalLines - 3).coerceAtLeast(0))
        val visibleLines = current.lyrics.lines.drop(startIndex).take(3)

        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Column(
                modifier = Modifier.weight(1f).fillMaxHeight(),
                verticalArrangement = Arrangement.Center,
            ) {
                if (current.lyrics.isLoading) {
                    Text("Mencari lirik…", color = palette.onBackgroundVariant, fontSize = 13.sp)
                } else if (visibleLines.isEmpty()) {
                    Text(
                        current.lyrics.message ?: "Lirik belum tersedia",
                        color = palette.onBackgroundVariant,
                        fontSize = 13.sp,
                    )
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        visibleLines.forEachIndexed { offset, line ->
                            val lineIndex = startIndex + offset
                            val isCurrent = lineIndex == active || (active < 0 && offset == 0)
                            KaraokeLyricText(
                                line = line,
                                lineEndMs = resolveLineEndMs(current.lyrics.lines, lineIndex, trackDurationMs),
                                positionMs = current.positionMs,
                                isActiveLine = isCurrent,
                                sungColor = palette.accent.copy(alpha = 0.78f),
                                activeColor = palette.accent,
                                upcomingColor = palette.onBackgroundVariant.copy(alpha = 0.65f),
                                inactiveLineColor = palette.onBackgroundVariant.copy(alpha = 0.85f),
                                fontSize = if (isCurrent) 15.sp else 13.sp,
                                lineHeight = if (isCurrent) 20.sp else 18.sp,
                                fontWeight = if (isCurrent) FontWeight.SemiBold else FontWeight.Normal,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(6.dp))
                                    .clickable(role = Role.Button) { onSeek(line.startMs) }
                                    .pointerHoverIcon(PointerIcon.Hand)
                                    .semantics {
                                        contentDescription = "Lompat ke lirik: ${line.text}"
                                        if (isCurrent) liveRegion = LiveRegionMode.Polite
                                    }
                                    .padding(vertical = 2.dp),
                            )
                        }
                    }
                }
            }

            if (totalLines > 3) {
                val progress = ((active.coerceAtLeast(0)).toFloat() / (totalLines - 1).coerceAtLeast(1)).coerceIn(0f, 1f)
                Canvas(modifier = Modifier.width(4.dp).fillMaxHeight().padding(vertical = 4.dp)) {
                    val trackRadius = CornerRadius(size.width / 2f, size.width / 2f)
                    drawRoundRect(
                        color = palette.onBackground.copy(alpha = 0.14f),
                        topLeft = Offset.Zero,
                        size = size,
                        cornerRadius = trackRadius,
                    )
                    val thumbHeight = (size.height * 0.28f).coerceAtLeast(18f)
                    val thumbTop = (size.height - thumbHeight) * progress
                    drawRoundRect(
                        color = palette.onBackground.copy(alpha = 0.6f),
                        topLeft = Offset(0f, thumbTop),
                        size = Size(size.width, thumbHeight),
                        cornerRadius = trackRadius,
                    )
                }
            }
        }
    }

    @Composable
    private fun IslandQueuePreview(current: PlaybackState, palette: ArtworkPalette) {
        val upcomingStart = (current.currentIndex + 1).coerceAtLeast(0)
        val upcoming = if (upcomingStart in current.queue.indices) {
            current.queue.subList(upcomingStart, current.queue.size).take(6)
        } else {
            emptyList()
        }
        Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                "Berikutnya (${upcoming.size})",
                color = palette.onBackgroundVariant,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
            )
            if (upcoming.isEmpty()) {
                Text("Antrean berikutnya kosong.", color = palette.onBackgroundVariant, fontSize = 12.sp)
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    itemsIndexed(upcoming, key = { idx, item -> "iq-$idx-${item.videoId}" }) { _, item ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .background(palette.elevated.copy(alpha = 0.65f))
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
        Row(
            horizontalArrangement = Arrangement.spacedBy(2.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IslandActionButton(
                icon = Icons.Default.Shuffle,
                description = "Acak",
                stateText = if (state.shuffleEnabled) "Aktif" else "Nonaktif",
                tint = if (state.shuffleEnabled) palette.accent else palette.onBackgroundVariant,
                enabled = state.current != null,
                buttonSize = 28.dp,
                iconSize = 15.dp,
                onClick = onToggleShuffle,
            )
            IslandActionButton(
                icon = Icons.Default.SkipPrevious,
                description = "Sebelumnya",
                tint = palette.onBackground,
                enabled = !state.isLoading,
                buttonSize = 30.dp,
                iconSize = 18.dp,
                onClick = onPrevious,
            )
            IslandActionButton(
                icon = if (state.isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                description = if (state.isPlaying) "Jeda" else "Putar",
                stateText = if (state.isPlaying) "Sedang diputar" else "Dijeda",
                tint = palette.accent,
                enabled = !state.isLoading,
                buttonSize = 32.dp,
                iconSize = 20.dp,
                onClick = onTogglePlayback,
            )
            IslandActionButton(
                icon = Icons.Default.SkipNext,
                description = "Berikutnya",
                tint = palette.onBackground,
                enabled = !state.isLoading,
                buttonSize = 30.dp,
                iconSize = 18.dp,
                onClick = onNext,
            )
            IslandActionButton(
                icon = if (state.repeatMode == RepeatMode.ONE) Icons.Default.RepeatOne else Icons.Default.Repeat,
                description = "Ulangi",
                stateText = state.repeatMode.name,
                tint = if (state.repeatMode == RepeatMode.OFF) palette.onBackgroundVariant else palette.accent,
                enabled = state.current != null,
                buttonSize = 28.dp,
                iconSize = 15.dp,
                onClick = onCycleRepeat,
            )
        }
    }

    @Composable
    private fun IslandActionButton(
        icon: ImageVector,
        description: String,
        tint: Color,
        onClick: () -> Unit,
        enabled: Boolean = true,
        stateText: String? = null,
        buttonSize: Dp = 32.dp,
        iconSize: Dp = 18.dp,
    ) {
        val interaction = remember { MutableInteractionSource() }
        val isHovered by interaction.collectIsHoveredAsState()
        val isFocused by interaction.collectIsFocusedAsState()
        val bgAlpha = when {
            !enabled -> 0f
            isFocused -> 0.24f
            isHovered -> 0.14f
            else -> 0f
        }
        Box(
            modifier = Modifier
                .size(buttonSize)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = bgAlpha))
                .then(
                    if (isFocused) Modifier.border(1.5.dp, tint.copy(alpha = 0.85f), CircleShape)
                    else Modifier
                )
                .hoverable(interaction)
                .focusable(enabled = enabled, interactionSource = interaction)
                .clickable(
                    enabled = enabled,
                    interactionSource = interaction,
                    indication = null,
                    role = Role.Button,
                    onClick = onClick,
                )
                .pointerHoverIcon(if (enabled) PointerIcon.Hand else PointerIcon.Default)
                .semantics {
                    contentDescription = description
                    if (stateText != null) stateDescription = stateText
                },
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (enabled) tint else tint.copy(alpha = 0.4f),
                modifier = Modifier.size(iconSize),
            )
        }
    }

    @Composable
    private fun ResizeHandle(color: Color, modifier: Modifier = Modifier) {
        Box(
            modifier = modifier
                .size(18.dp)
                .semantics {
                    contentDescription = "Ubah ukuran Dynamic Island, ketuk dua kali untuk reset ukuran"
                }
                .pointerHoverIcon(PointerIcon(Cursor.getPredefinedCursor(Cursor.SE_RESIZE_CURSOR)))
                .pointerInput(Unit) {
                    detectTapGestures(
                        onDoubleTap = { updateStateAndResize { it.resetCustomSize() } },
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
    private fun CompactRightResizeHandle(color: Color, modifier: Modifier = Modifier) {
        Box(
            modifier = modifier
                .width(12.dp)
                .fillMaxHeight()
                .semantics {
                    contentDescription = "Tarik sisi kanan untuk memperlebar Dynamic Island, ketuk dua kali untuk reset lebar"
                }
                .pointerHoverIcon(PointerIcon(Cursor.getPredefinedCursor(Cursor.E_RESIZE_CURSOR)))
                .pointerInput(Unit) {
                    detectTapGestures(
                        onDoubleTap = { updateStateAndResize { it.resetCustomSize() } },
                    )
                }
                .pointerInput(Unit) {
                    var pointerStart: Point? = null
                    var sizeStart: Dimension? = null
                    detectDragGestures(
                        onDragStart = {
                            pointerStart = MouseInfo.getPointerInfo()?.location
                            sizeStart = window?.size
                            islandState = islandState.copy(manuallyPositioned = true)

                        },
                        onDrag = { change, _ ->
                            change.consume()
                            val pStart = pointerStart ?: return@detectDragGestures
                            val sStart = sizeStart ?: return@detectDragGestures
                            resizeCompactWidthByScreenPointer(pStart, sStart)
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
            contentAlignment = Alignment.Center,
        ) {
            Box(
                modifier = Modifier
                    .width(2.5.dp)
                    .height(22.dp)
                    .clip(CircleShape)
                    .background(color),
            )
        }
    }

    private fun formatIslandTime(value: Long): String {
        val seconds = (value.coerceAtLeast(0) / 1000).toInt()
        return "${seconds / 60}:${(seconds % 60).toString().padStart(2, '0')}"
    }
}
