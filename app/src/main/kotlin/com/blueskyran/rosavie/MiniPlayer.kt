package com.blueskyran.rosavie

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.QueueMusic
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Repeat
import androidx.compose.material.icons.filled.RepeatOne
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
internal fun MiniPlayer(
    state: PlaybackState,
    playlists: List<LocalMusicPlaylist>,
    queueOpen: Boolean,
    onToggleQueue: () -> Unit,
    onPrevious: () -> Unit,
    onToggle: () -> Unit,
    onNext: () -> Unit,
    onToggleShuffle: () -> Unit,
    onCycleRepeat: () -> Unit,
    onOpenNowPlaying: () -> Unit,
    onSeek: (Long) -> Unit,
    onPlayNext: (MusicTrack) -> Unit,
    onAddToQueue: (MusicTrack) -> Unit,
    onToggleTrackInPlaylist: (String, MusicTrack) -> Unit,
    onCreateNewPlaylistWithTrack: (MusicTrack) -> Unit,
) {
    val durationMs = state.durationMs.takeIf { it > 0 }
        ?: state.current?.durationSeconds?.times(1000L)
        ?: 0L
    var previewPositionMs by remember { mutableStateOf(0L) }
    var isScrubbing by remember { mutableStateOf(false) }
    LaunchedEffect(state.current?.videoId) {
        previewPositionMs = 0L
        isScrubbing = false
    }

    val palette = rememberArtworkPalette(state.current?.thumbnailUrl)
    val artScale by animateFloatAsState(
        targetValue = if (state.isPlaying) 1f else 0.94f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessLow),
        label = "miniArtScale",
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .background(
                Brush.horizontalGradient(
                    listOf(palette.wash.copy(alpha = 0.94f), RosavieColors.sidebar),
                ),
            )
            .padding(horizontal = 24.dp),
    ) {
        Row(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            TrackArtwork(
                state.current?.thumbnailUrl,
                Modifier.size(48.dp).scale(artScale),
                RoundedCornerShape(9.dp),
            )
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.width(260.dp).clickable(onClick = onOpenNowPlaying)) {
                Text(
                    state.current?.title ?: "Belum ada lagu diputar",
                    color = RosavieColors.text,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    state.error ?: state.current?.artist ?: "Cari musik untuk memulai",
                    color = if (state.error == null) RosavieColors.muted else palette.accent,
                    fontSize = 11.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            Spacer(Modifier.weight(1f))
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onPrevious, enabled = state.current != null && !state.isLoading) {
                    Icon(Icons.Default.SkipPrevious, "Sebelumnya", tint = RosavieColors.text)
                }
                if (state.isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(28.dp).padding(5.dp),
                        color = palette.accent,
                        strokeWidth = 2.dp,
                    )
                } else {
                    IconButton(onClick = onToggle, enabled = state.current != null) {
                        Icon(
                            if (state.isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                            if (state.isPlaying) "Jeda" else "Putar",
                            tint = palette.accent,
                            modifier = Modifier.size(29.dp),
                        )
                    }
                }
                IconButton(onClick = onNext, enabled = state.currentIndex + 1 in state.queue.indices && !state.isLoading) {
                    Icon(Icons.Default.SkipNext, "Berikutnya", tint = RosavieColors.text)
                }
                IconButton(onClick = onToggleShuffle, enabled = state.current != null) {
                    Icon(Icons.Default.Shuffle, "Acak", tint = if (state.shuffleEnabled) palette.accent else RosavieColors.muted)
                }
                IconButton(onClick = onCycleRepeat, enabled = state.current != null) {
                    Icon(
                        if (state.repeatMode == RepeatMode.ONE) Icons.Default.RepeatOne else Icons.Default.Repeat,
                        "Ulangi ${state.repeatMode.name.lowercase()}",
                        tint = if (state.repeatMode == RepeatMode.OFF) RosavieColors.muted else palette.accent,
                    )
                }
                IconButton(onClick = onToggleQueue) {
                    Icon(
                        Icons.AutoMirrored.Filled.QueueMusic,
                        "Antrean lagu",
                        tint = if (queueOpen) palette.accent else RosavieColors.muted,
                    )
                }
                state.current?.let { currentTrack ->
                    AddToPlaylistButton(
                        track = currentTrack,
                        playlists = playlists,
                        onPlayNext = { onPlayNext(currentTrack) },
                        onAddToQueue = { onAddToQueue(currentTrack) },
                        onToggleTrackInPlaylist = onToggleTrackInPlaylist,
                        onCreateNewPlaylistWithTrack = onCreateNewPlaylistWithTrack,
                    )
                }
            }
            Spacer(Modifier.weight(1f))
            Text("Bluesky", color = RosavieColors.muted, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 0.5.sp)
        }
        Row(
            modifier = Modifier.fillMaxWidth().height(31.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            val positionMs = if (isScrubbing) previewPositionMs else state.positionMs
            Text(formatDurationMs(positionMs), color = RosavieColors.muted, fontSize = 10.sp)
            ThinScrubber(
                value = if (durationMs > 0) positionMs.coerceIn(0, durationMs).toFloat() / durationMs else 0f,
                onValueChange = { fraction ->
                    isScrubbing = true
                    previewPositionMs = (fraction * durationMs).toLong()
                },
                onValueChangeFinished = {
                    if (isScrubbing) onSeek(previewPositionMs)
                    isScrubbing = false
                },
                enabled = state.current != null && !state.isLoading && state.durationMs > 0,
                activeColor = palette.accent,
                modifier = Modifier.weight(1f).padding(horizontal = 10.dp),
            )
            Text(formatDurationMs(durationMs), color = RosavieColors.muted, fontSize = 10.sp)
        }
    }
}
