package com.blueskyran.rosavie

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
private fun SearchHeader(
    query: String,
    onQueryChange: (String) -> Unit,
    onSearch: () -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth().height(68.dp).padding(horizontal = 30.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(
            modifier = Modifier.width(470.dp).height(42.dp).clip(CircleShape)
                .background(RosavieColors.raised)
                .border(1.dp, RosavieColors.outline.copy(alpha = 0.55f), CircleShape)
                .padding(horizontal = 15.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(Icons.Default.Search, null, tint = RosavieColors.muted, modifier = Modifier.size(19.dp))
            Spacer(Modifier.width(12.dp))
            BasicTextField(
                value = query,
                onValueChange = onQueryChange,
                modifier = Modifier.weight(1f),
                singleLine = true,
                textStyle = androidx.compose.ui.text.TextStyle(color = RosavieColors.text, fontSize = 14.sp),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { onSearch() }),
                decorationBox = { inner ->
                    Box {
                        if (query.isEmpty()) Text("Cari lagu, album, artis, playlist, atau video", color = RosavieColors.muted, fontSize = 14.sp)
                        inner()
                    }
                },
            )
            IconButton(onClick = onSearch, modifier = Modifier.size(30.dp)) {
                Icon(Icons.Default.Search, "Cari", tint = RosavieColors.muted, modifier = Modifier.size(18.dp))
            }
        }
    }
}

@Composable
private fun SearchScreen(
    modifier: Modifier,
    query: String,
    results: List<MusicSearchResult>,
    category: MusicSearchCategory,
    heading: String?,
    searching: Boolean,
    error: String?,
    onCategorySelect: (MusicSearchCategory) -> Unit,
    onPlay: (MusicSearchResult) -> Unit,
    onOpenResult: (MusicSearchResult) -> Unit,
    isLiked: (MusicTrack) -> Boolean,
    playlists: List<LocalMusicPlaylist>,
    onToggleLiked: (MusicTrack) -> Unit,
    onAddToQueue: (MusicTrack) -> Unit,
    onToggleTrackInPlaylist: (String, MusicTrack) -> Unit,
    onCreateNewPlaylistWithTrack: (MusicTrack) -> Unit,
) {
    Column(modifier = modifier.fillMaxWidth().padding(horizontal = 32.dp, vertical = 18.dp)) {
        Text(heading ?: "Jelajahi", fontSize = 30.sp, fontWeight = FontWeight.Bold, color = RosavieColors.text, maxLines = 1, overflow = TextOverflow.Ellipsis)
        Spacer(Modifier.height(20.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            MusicSearchCategory.entries.forEach { type ->
                SearchChip(type.label, selected = type == category) { onCategorySelect(type) }
            }
        }

        Spacer(Modifier.height(20.dp))
        when {
            searching -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = RosavieColors.accent)
            }
            error != null -> Text(error, color = RosavieColors.accent, fontSize = 14.sp)
            results.isEmpty() -> Text(
                if (query.isBlank()) "Cari lagu, album, artis, playlist, atau video untuk memulai." else "Tidak ada hasil. Coba kata kunci lain.",
                color = RosavieColors.muted,
                fontSize = 14.sp,
            )
            else -> LazyColumn(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                itemsIndexed(results, key = { index, result -> "$index-${result.id}" }) { _, result ->
                    val track = result.track
                    if (track != null) {
                        TrackRow(
                            track = track,
                            isLiked = isLiked(track),
                            playlists = playlists,
                            onClick = { onPlay(result) },
                            onToggleLiked = { onToggleLiked(track) },
                            onAddToQueue = { onAddToQueue(track) },
                            onToggleTrackInPlaylist = onToggleTrackInPlaylist,
                            onCreateNewPlaylistWithTrack = onCreateNewPlaylistWithTrack,
                        )
                    } else {
                        SearchResultRow(result, onClick = { onOpenResult(result) })
                    }
                }
            }
        }
    }
}
