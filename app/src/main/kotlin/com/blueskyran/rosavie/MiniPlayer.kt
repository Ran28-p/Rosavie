package com.blueskyran.rosavie

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.QueueMusic
import androidx.compose.material.icons.automirrored.outlined.VolumeOff
import androidx.compose.material.icons.automirrored.outlined.VolumeUp
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material.icons.outlined.OpenInFull
import androidx.compose.material.icons.outlined.Repeat
import androidx.compose.material.icons.outlined.RepeatOne
import androidx.compose.material.icons.outlined.Shuffle
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
internal fun MiniPlayer(
    state: PlaybackState,
    playlists: List<LocalMusicPlaylist>,
    queueOpen: Boolean,
    volume: Float,
    onVolumeChange: (Float) -> Unit,
    onToggleQueue: () -> Unit,
    onToggleFullscreen: () -> Unit,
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
    val theme = LocalRosavieTheme.current
    val palette = theme.palette
    val strings = theme.strings

    val durationMs = state.durationMs.takeIf { it > 0 }
        ?: state.current?.durationSeconds?.times(1000L)
        ?: 0L
    var previewPositionMs by remember { mutableStateOf(0L) }
    var isScrubbing by remember { mutableStateOf(false) }
    var previousVolume by remember { mutableFloatStateOf(if (volume > 0f) volume else 0.8f) }

    LaunchedEffect(state.current?.videoId) {
        previewPositionMs = 0L
        isScrubbing = false
    }

    val artScale by animateFloatAsState(
        targetValue = if (state.isPlaying) 1f else 0.95f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessLow),
        label = "miniArtScale",
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .height(82.dp)
            .background(palette.bgPlayer),
    ) {
        // Top 1dp outline
        Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(palette.outline))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            // Left: cover 52dp + title + artist
            Row(
                modifier = Modifier
                    .widthIn(min = 180.dp, max = 280.dp)
                    .clickable(onClick = onOpenNowPlaying),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                TrackArtwork(
                    url = state.current?.thumbnailUrl,
                    modifier = Modifier.size(52.dp).scale(artScale),
                    shape = RoundedCornerShape(RosavieRadii.thumbnail),
                )
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = state.current?.title ?: strings.noTrackPlaying,
                        style = RosavieTypography.cardTitle,
                        color = palette.textPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = state.error ?: state.current?.artist ?: strings.searchMusicToStart,
                        style = RosavieTypography.metadata,
                        color = if (state.error == null) palette.textSecondary else palette.accent,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }

            // Center: transport controls + 4dp progress bar
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    IconButton(
                        onClick = onToggleShuffle,
                        enabled = state.current != null,
                        modifier = Modifier.size(28.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Shuffle,
                            contentDescription = "Shuffle",
                            tint = if (state.shuffleEnabled) palette.accent else palette.textSecondary,
                            modifier = Modifier.size(18.dp),
                        )
                    }
                    IconButton(
                        onClick = onPrevious,
                        enabled = state.current != null && !state.isLoading,
                        modifier = Modifier.size(30.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Default.SkipPrevious,
                            contentDescription = "Previous",
                            tint = if (state.current != null) palette.textPrimary else palette.textSecondary.copy(alpha = 0.38f),
                            modifier = Modifier.size(22.dp),
                        )
                    }

                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(palette.accentBrush(100f, 100f))
                            .clickable(enabled = state.current != null && !state.isLoading, onClick = onToggle),
                        contentAlignment = Alignment.Center,
                    ) {
                        if (state.isLoading) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                color = palette.onAccent,
                                strokeWidth = 2.dp,
                            )
                        } else {
                            Icon(
                                imageVector = if (state.isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                contentDescription = if (state.isPlaying) "Pause" else "Play",
                                tint = palette.onAccent,
                                modifier = Modifier.size(22.dp),
                            )
                        }
                    }

                    IconButton(
                        onClick = onNext,
                        enabled = state.currentIndex + 1 in state.queue.indices && !state.isLoading,
                        modifier = Modifier.size(30.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Default.SkipNext,
                            contentDescription = "Next",
                            tint = if (state.currentIndex + 1 in state.queue.indices) palette.textPrimary else palette.textSecondary.copy(alpha = 0.38f),
                            modifier = Modifier.size(22.dp),
                        )
                    }
                    IconButton(
                        onClick = onCycleRepeat,
                        enabled = state.current != null,
                        modifier = Modifier.size(28.dp),
                    ) {
                        Icon(
                            imageVector = if (state.repeatMode == RepeatMode.ONE) Icons.Outlined.RepeatOne else Icons.Outlined.Repeat,
                            contentDescription = "Repeat",
                            tint = if (state.repeatMode == RepeatMode.OFF) palette.textSecondary else palette.accent,
                            modifier = Modifier.size(18.dp),
                        )
                    }
                }

                Spacer(Modifier.height(2.dp))

                Row(
                    modifier = Modifier.fillMaxWidth().widthIn(max = 520.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    val positionMs = if (isScrubbing) previewPositionMs else state.positionMs
                    Text(
                        text = formatDurationMs(positionMs),
                        style = RosavieTypography.metadata.copy(fontSize = 11.sp),
                        color = palette.textSecondary,
                    )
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
                        inactiveColor = palette.textPrimary.copy(alpha = 0.20f),
                        idleHeight = 4.dp,
                        activeHeight = 7.dp,
                        modifier = Modifier.weight(1f).padding(horizontal = 10.dp),
                    )
                    Text(
                        text = formatDurationMs(durationMs),
                        style = RosavieTypography.metadata.copy(fontSize = 11.sp),
                        color = palette.textSecondary,
                    )
                }
            }

            // Right: volume, queue/lyrics, fullscreen
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                IconButton(
                    onClick = {
                        if (volume > 0f) {
                            previousVolume = volume
                            onVolumeChange(0f)
                        } else {
                            onVolumeChange(previousVolume.coerceAtLeast(0.5f))
                        }
                    },
                    modifier = Modifier.size(30.dp),
                ) {
                    Icon(
                        imageVector = if (volume <= 0.01f) Icons.AutoMirrored.Outlined.VolumeOff else Icons.AutoMirrored.Outlined.VolumeUp,
                        contentDescription = strings.volumeLabel,
                        tint = palette.textSecondary,
                        modifier = Modifier.size(19.dp),
                    )
                }

                ThinScrubber(
                    value = volume.coerceIn(0f, 1f),
                    onValueChange = { next ->
                        if (next > 0.01f) previousVolume = next
                        onVolumeChange(next)
                    },
                    enabled = true,
                    activeColor = palette.accent,
                    inactiveColor = palette.textPrimary.copy(alpha = 0.20f),
                    idleHeight = 4.dp,
                    activeHeight = 6.dp,
                    modifier = Modifier.width(84.dp),
                )

                state.current?.let { currentTrack ->
                    AddToPlaylistButton(
                        track = currentTrack,
                        playlists = playlists,
                        onPlayNext = { onPlayNext(currentTrack) },
                        onAddToQueue = { onAddToQueue(currentTrack) },
                        onToggleTrackInPlaylist = onToggleTrackInPlaylist,
                        onCreateNewPlaylistWithTrack = onCreateNewPlaylistWithTrack,
                        iconSize = 18.dp,
                        buttonSize = 30.dp,
                    )
                }

                IconButton(onClick = onToggleQueue, modifier = Modifier.size(32.dp)) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.QueueMusic,
                        contentDescription = strings.queueTitle,
                        tint = if (queueOpen) palette.accent else palette.textSecondary,
                        modifier = Modifier.size(19.dp),
                    )
                }

                IconButton(onClick = onToggleFullscreen, modifier = Modifier.size(32.dp)) {
                    Icon(
                        imageVector = Icons.Outlined.OpenInFull,
                        contentDescription = strings.fullscreenLabel,
                        tint = palette.textSecondary,
                        modifier = Modifier.size(18.dp),
                    )
                }
            }
        }
    }
}
