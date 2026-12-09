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
) {
    var queueVisible by remember { mutableStateOf(false) }
    var ambientEnabled by remember { mutableStateOf(false) }
    val activeIndex = state.lyrics.lines.indexOfLast { it.startMs <= state.positionMs }
    val lyricListState = rememberLazyListState()
    LaunchedEffect(state.current?.videoId, activeIndex) {
        if (activeIndex >= 0) lyricListState.animateScrollToItem(activeIndex)
        else lyricListState.scrollToItem(0)
    }

    Row(
        modifier = modifier.fillMaxWidth()
            .background(
                if (ambientEnabled) Brush.radialGradient(
                    listOf(RosavieColors.raised.copy(alpha = 0.72f), RosavieColors.background),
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
            state.error?.let { Text(it, color = Color(0xFFFF9A8B), fontSize = 12.sp, maxLines = 2, overflow = TextOverflow.Ellipsis) }
            Row(verticalAlignment = Alignment.CenterVertically) {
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
                            Text(
                                line.text,
                                color = if (index == activeIndex) RosavieColors.text else RosavieColors.muted,
                                fontSize = if (index == activeIndex) 22.sp else 17.sp,
                                fontWeight = if (index == activeIndex) FontWeight.Bold else FontWeight.Medium,
                                lineHeight = if (index == activeIndex) 28.sp else 22.sp,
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
