package com.blueskyran.rosavie

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.QueueMusic
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Repeat
import androidx.compose.material.icons.filled.RepeatOne
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
internal fun NowPlayingScreen(
    modifier: Modifier,
    state: PlaybackState,
    isLiked: Boolean,
    playlists: List<LocalMusicPlaylist>,
    onToggleLiked: () -> Unit,
    onPlayNext: (MusicTrack) -> Unit,
    onAddToQueue: (MusicTrack) -> Unit,
    onToggleTrackInPlaylist: (String, MusicTrack) -> Unit,
    onCreateNewPlaylistWithTrack: (MusicTrack) -> Unit,
    onPlayQueueItem: (Int) -> Unit,
    onPrevious: () -> Unit,
    onTogglePlayback: () -> Unit,
    onNext: () -> Unit,
    onToggleShuffle: () -> Unit,
    onCycleRepeat: () -> Unit,
    onSeek: (Long) -> Unit,
    onAdjustLyricOffset: (Long) -> Unit = {},
    onLoadLocalLrc: () -> Unit = {},
    spectrumBars: FloatArray = FloatArray(SpectrumMeter.DEFAULT_BARS),
    onToggleKaraoke: () -> Unit = {},
) {
    var queueVisible by remember { mutableStateOf(false) }
    var ambientEnabled by remember { mutableStateOf(false) }
    var previewPositionMs by remember { mutableStateOf(0L) }
    var isScrubbing by remember { mutableStateOf(false) }
    val durationMs = state.durationMs.takeIf { it > 0 }
        ?: state.current?.durationSeconds?.times(1000L)
        ?: 0L
    LaunchedEffect(state.current?.videoId) {
        previewPositionMs = 0L
        isScrubbing = false
    }
    val effectivePositionMs = (state.positionMs + state.lyricOffsetMs).coerceAtLeast(0L)
    val activeIndex = state.lyrics.lines.indexOfLast { it.startMs <= effectivePositionMs }
    val lyricListState = rememberLazyListState()
    LaunchedEffect(state.current?.videoId, activeIndex) {
        if (activeIndex >= 0) lyricListState.animateScrollToItem(activeIndex)
        else lyricListState.scrollToItem(0)
    }

    val palette = rememberArtworkPalette(state.current?.thumbnailUrl)

    Row(
        modifier = modifier.fillMaxWidth()
            .background(
                if (ambientEnabled) Brush.radialGradient(
                    listOf(palette.wash.copy(alpha = 0.85f), palette.background),
                ) else Brush.verticalGradient(listOf(Color.Transparent, Color.Transparent)),
            )
            .padding(horizontal = 38.dp, vertical = 28.dp),
        horizontalArrangement = Arrangement.spacedBy(34.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(0.9f).fillMaxHeight(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            TrackArtwork(
                state.current?.thumbnailUrl,
                modifier = Modifier.fillMaxWidth().weight(1f),
                shape = RoundedCornerShape(24.dp),
                fallbackIconSize = 88.dp,
            )
            Text(state.current?.title ?: "Belum ada lagu diputar", color = RosavieColors.text, fontSize = 25.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(state.current?.artist ?: "Pilih lagu dari pencarian", color = RosavieColors.muted, fontSize = 15.sp)
            state.error?.let { Text(it, color = RosavieThemeTokens.colors.error, fontSize = 12.sp, maxLines = 2, overflow = TextOverflow.Ellipsis) }
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onPrevious, enabled = state.current != null && !state.isLoading) {
                    Icon(Icons.Default.SkipPrevious, "Sebelumnya", tint = RosavieColors.text)
                }
                IconButton(onClick = onTogglePlayback, enabled = state.current != null && !state.isLoading) {
                    Icon(if (state.isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow, if (state.isPlaying) "Jeda" else "Putar", tint = RosavieColors.accent)
                }
                IconButton(onClick = onNext, enabled = state.current != null && !state.isLoading) {
                    Icon(Icons.Default.SkipNext, "Berikutnya", tint = RosavieColors.text)
                }
                IconButton(onClick = onToggleShuffle, enabled = state.current != null) {
                    Icon(Icons.Default.Shuffle, "Acak", tint = if (state.shuffleEnabled) RosavieColors.accent else RosavieColors.muted)
                }
                IconButton(onClick = onCycleRepeat, enabled = state.current != null) {
                    Icon(if (state.repeatMode == RepeatMode.ONE) Icons.Default.RepeatOne else Icons.Default.Repeat, "Ulangi ${state.repeatMode.name.lowercase()}", tint = if (state.repeatMode == RepeatMode.OFF) RosavieColors.muted else RosavieColors.accent)
                }
                IconButton(onClick = onToggleLiked, enabled = state.current != null) {
                    Icon(
                        if (isLiked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        if (isLiked) "Hapus dari disukai" else "Sukai",
                        tint = if (isLiked) RosavieColors.accent else RosavieColors.muted,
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
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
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
                    enabled = state.current != null && !state.isLoading && durationMs > 0,
                    activeColor = palette.accent,
                    modifier = Modifier.weight(1f).padding(horizontal = 10.dp),
                )
                Text(formatDurationMs(durationMs), color = RosavieColors.muted, fontSize = 10.sp)
            }
        }
        Column(modifier = Modifier.weight(1.1f).fillMaxHeight(), horizontalAlignment = Alignment.Start) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                Text(
                    state.lyrics.source?.let { "Lirik: $it" } ?: "Lirik tersinkron",
                    color = RosavieColors.muted,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.weight(1f),
                )
                if (state.lyrics.lines.isNotEmpty()) {
                    Text(
                        "Karaoke",
                        color = if (state.karaokeModeEnabled) RosavieColors.accent else RosavieColors.muted,
                        fontSize = 11.sp,
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .clickable(onClick = onToggleKaraoke)
                            .padding(horizontal = 6.dp, vertical = 3.dp),
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = Modifier.padding(end = 6.dp),
                    ) {
                        Text(
                            "-0.1s",
                            color = RosavieColors.muted,
                            fontSize = 11.sp,
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .clickable { onAdjustLyricOffset(-100L) }
                                .padding(horizontal = 6.dp, vertical = 3.dp),
                        )
                        Text(
                            if (state.lyricOffsetMs == 0L) "0.0s"
                            else "%+.1fs".format(state.lyricOffsetMs / 1000.0),
                            color = if (state.lyricOffsetMs == 0L) RosavieColors.muted else RosavieColors.accent,
                            fontSize = 11.sp,
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .clickable(enabled = state.lyricOffsetMs != 0L) { onAdjustLyricOffset(0L) }
                                .padding(horizontal = 4.dp, vertical = 3.dp),
                        )
                        Text(
                            "+0.1s",
                            color = RosavieColors.muted,
                            fontSize = 11.sp,
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .clickable { onAdjustLyricOffset(100L) }
                                .padding(horizontal = 6.dp, vertical = 3.dp),
                        )
                    }
                }
                if (state.current != null) {
                    Text(
                        ".lrc",
                        color = RosavieColors.muted,
                        fontSize = 11.sp,
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .clickable(onClick = onLoadLocalLrc)
                            .padding(horizontal = 6.dp, vertical = 3.dp),
                    )
                }
                IconButton(onClick = { queueVisible = !queueVisible }, enabled = state.queue.isNotEmpty()) {
                    Icon(Icons.AutoMirrored.Filled.QueueMusic, "Tampilkan antrean", tint = if (queueVisible) RosavieColors.accent else RosavieColors.muted)
                }
                IconButton(onClick = { ambientEnabled = !ambientEnabled }) {
                    Icon(
                        Icons.Default.Tune,
                        if (ambientEnabled) "Matikan Mode Ambient" else "Aktifkan Mode Ambient",
                        tint = if (ambientEnabled) RosavieColors.accent else RosavieColors.muted,
                    )
                }
            }
            Spacer(Modifier.height(18.dp))
            AudioSpectrumVisualizer(
                bars = spectrumBars,
                isPlaying = state.isPlaying,
                accentColor = palette.accent,
                secondaryColor = palette.accent.copy(alpha = 0.42f),
                height = 42.dp,
                modifier = Modifier.padding(end = 12.dp),
            )
            Spacer(Modifier.height(10.dp))
            when {
                state.lyrics.isLoading -> CircularProgressIndicator(color = RosavieColors.accent)
                state.lyrics.lines.isEmpty() -> Text(
                    state.lyrics.message ?: "Lirik akan tampil saat lagu diputar.",
                    color = RosavieColors.muted,
                    fontSize = 15.sp,
                )
                else -> {
                    LazyColumn(
                        state = lyricListState,
                        modifier = Modifier.weight(1f).fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(13.dp),
                    ) {
                        itemsIndexed(state.lyrics.lines) { index, line ->
                            val isCurrent = index == activeIndex
                            KaraokeLyricText(
                                line = line,
                                lineEndMs = resolveLineEndMs(state.lyrics.lines, index, state.durationMs),
                                positionMs = effectivePositionMs,
                                isActiveLine = isCurrent,
                                sungColor = RosavieColors.text,
                                activeColor = if (state.karaokeModeEnabled) RosavieColors.accent else RosavieColors.text,
                                upcomingColor = if (state.karaokeModeEnabled) RosavieColors.muted.copy(alpha = 0.78f) else RosavieColors.text,
                                inactiveLineColor = RosavieColors.muted,
                                fontSize = if (isCurrent) 22.sp else 17.sp,
                                fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Medium,
                                lineHeight = if (isCurrent) 28.sp else 22.sp,
                            )
                        }
                    }
                }
            }
        }
        if (queueVisible) {
            Column(modifier = Modifier.weight(0.9f).fillMaxHeight()) {
                Text("Antrean", color = RosavieColors.text, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                Text("${state.queue.size} lagu", color = RosavieColors.muted, fontSize = 12.sp)
                Spacer(Modifier.height(12.dp))
                LazyColumn(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    itemsIndexed(state.queue, key = { index, track -> "$index-${track.videoId}" }) { index, track ->
                        Row(
                            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(9.dp))
                                .background(if (index == state.currentIndex) RosavieColors.raised else Color.Transparent)
                                .clickable { onPlayQueueItem(index) }
                                .padding(horizontal = 8.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            TrackArtwork(track.thumbnailUrl, Modifier.size(36.dp), RoundedCornerShape(7.dp))
                            Spacer(Modifier.width(9.dp))
                            Column(Modifier.weight(1f)) {
                                Text(track.title, color = RosavieColors.text, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                Text(track.artist, color = RosavieColors.muted, fontSize = 10.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                            if (index == state.currentIndex) {
                                Icon(
                                    if (state.isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                    null,
                                    tint = RosavieColors.accent,
                                    modifier = Modifier.size(16.dp),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

internal fun formatDuration(seconds: Int): String {
    val minutes = seconds / 60
    val remainder = seconds % 60
    return "%d:%02d".format(minutes, remainder)
}

internal fun formatDurationMs(milliseconds: Long): String =
    formatDuration((milliseconds.coerceAtLeast(0L) / 1000).toInt())
