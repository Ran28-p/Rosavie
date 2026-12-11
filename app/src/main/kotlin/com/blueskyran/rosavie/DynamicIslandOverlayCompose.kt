package com.blueskyran.rosavie

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.awt.GraphicsEnvironment
import java.awt.Point
import java.awt.Window
import java.awt.event.MouseAdapter
import java.awt.event.MouseEvent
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
    private var state by mutableStateOf(PlaybackState())
    private var islandState by mutableStateOf(DynamicIslandState())
    private var dragOrigin: Point? = null
    private var windowOrigin: Point? = null

    fun setAppearance(width: Int, position: String) {
        islandState = islandState.withAppearance(width, position)
        SwingUtilities.invokeLater { window?.let(::resizeWindow) }
    }

    fun update(next: PlaybackState, showLyrics: Boolean) {
        if (next.current == null) return hide()
        SwingUtilities.invokeLater {
            state = next
            islandState = islandState.withLyricsVisible(showLyrics)
            val overlay = window ?: createWindow()
            resizeWindow(overlay)
            overlay.isVisible = true
            WindowsOverlayInterop.keepAboveWithoutActivation(overlay)
        }
    }

    fun hide() { SwingUtilities.invokeLater { window?.isVisible = false } }

    fun close() { SwingUtilities.invokeLater { window?.dispose(); window = null } }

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
        installDrag(overlay, composePanel)
        window = overlay
        WindowsOverlayInterop.apply(overlay)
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

    private fun installDrag(overlay: JWindow, component: java.awt.Component) {
        val listener = object : MouseAdapter() {
            override fun mousePressed(event: MouseEvent) {
                if (event.source is javax.swing.AbstractButton) return
                dragOrigin = event.locationOnScreen
                windowOrigin = overlay.location
            }
            override fun mouseDragged(event: MouseEvent) {
                val origin = dragOrigin ?: return
                val start = windowOrigin ?: return
                val point = event.locationOnScreen
                overlay.location = Point(start.x + point.x - origin.x, start.y + point.y - origin.y)
                islandState = islandState.copy(manuallyPositioned = true)
            }
            override fun mouseClicked(event: MouseEvent) { if (event.clickCount == 2) onOpenNowPlaying() }
        }
        component.addMouseListener(listener)
        component.addMouseMotionListener(listener)
    }


    @Composable
    private fun IslandContent() {
        val track = state.current ?: return
        val palette = rememberArtworkPalette(track.thumbnailUrl)
        val duration = state.durationMs.takeIf { it > 0 } ?: (track.durationSeconds ?: 0) * 1000L
        val position = state.positionMs.coerceIn(0L, duration.coerceAtLeast(0L))
        val expanded = islandState.isExpanded
        val artSize by animateDpAsState(
            targetValue = if (expanded) 88.dp else 66.dp,
            animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessLow),
            label = "islandArtSize",
        )
        val artScale by animateFloatAsState(
            targetValue = if (state.isPlaying) 1f else 0.94f,
            animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessLow),
            label = "islandArtScale",
        )
        val shape = RoundedCornerShape(24.dp)

        Box(
            Modifier
                .fillMaxSize()
                .clip(shape)
                .frostedSurface(shape = shape, palette = palette, alpha = 0.92f)
                .padding(14.dp),
        ) {
            Row(Modifier.fillMaxSize(), verticalAlignment = Alignment.CenterVertically) {
                TrackArtwork(
                    track.thumbnailUrl,
                    Modifier.size(artSize).scale(artScale),
                    RoundedCornerShape(16.dp),
                )
                Spacer(Modifier.width(14.dp))
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f).clickable(onClick = onOpenNowPlaying)) {
                            Text(track.title, color = palette.onBackground, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text(state.error ?: track.artist, color = if (state.error == null) palette.onBackgroundVariant else palette.accent, fontSize = 11.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                        IconButton(onClick = {
                            islandState = islandState.withLyricsVisible(islandState.mode != IslandMode.EXPANDED_LYRICS)
                            window?.let(::resizeWindow)
                            onToggleLyrics()
                        }) {
                            Icon(
                                if (islandState.mode == IslandMode.EXPANDED_LYRICS) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                "Perbesar lirik",
                                tint = palette.accent,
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
                        modifier = Modifier.fillMaxWidth(),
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
        IconButton(onClick = onToggleShuffle, enabled = state.current != null) {
            Icon(Icons.Default.Shuffle, "Acak", tint = if (state.shuffleEnabled) palette.accent else palette.onBackgroundVariant)
        }
        IconButton(onClick = onCycleRepeat, enabled = state.current != null) {
            Icon(
                if (state.repeatMode == RepeatMode.ONE) Icons.Default.RepeatOne else Icons.Default.Repeat,
                "Ulangi",
                tint = if (state.repeatMode == RepeatMode.OFF) palette.onBackgroundVariant else palette.accent,
            )
        }
        IconButton(onClick = onPrevious, enabled = !state.isLoading) {
            Icon(Icons.Default.SkipPrevious, "Sebelumnya", tint = palette.onBackground)
        }
        IconButton(onClick = onTogglePlayback, enabled = !state.isLoading) {
            Icon(if (state.isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow, "Putar", tint = palette.accent)
        }
        IconButton(onClick = onNext, enabled = !state.isLoading) {
            Icon(Icons.Default.SkipNext, "Berikutnya", tint = palette.onBackground)
        }
        IconButton(onClick = {
            islandState = islandState.toggleQueue()
            window?.let(::resizeWindow)
        }) {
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
