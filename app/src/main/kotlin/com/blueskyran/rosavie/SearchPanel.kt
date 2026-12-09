package com.blueskyran.rosavie

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.VerticalScrollbar
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollbarAdapter
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
internal fun SearchPanel(
    modifier: Modifier,
    query: String,
    searchResults: List<MusicSearchResult>,
    searchCategory: MusicSearchCategory,
    searchHeading: String?,
    searching: Boolean,
    searchError: String?,
    isLiked: (MusicTrack) -> Boolean,
    playlists: List<LocalMusicPlaylist>,
    onClearSearch: () -> Unit,
    onCategorySelect: (MusicSearchCategory) -> Unit,
    onSelectResult: (MusicSearchResult) -> Unit,
    onPlaySearchResult: (MusicSearchResult) -> Unit,
    onPlayQueue: (List<MusicTrack>, Int) -> Unit,
    onToggleLiked: (MusicTrack) -> Unit,
    onPlayNext: (MusicTrack) -> Unit,
    onAddToQueue: (MusicTrack) -> Unit,
    onAddTracksToQueue: (List<MusicTrack>) -> Unit,
    onToggleTrackInPlaylist: (String, MusicTrack) -> Unit,
    onCreateNewPlaylistWithTrack: (MusicTrack) -> Unit,
) {
    var selectionMode by remember { mutableStateOf(false) }
    var selectedVideoIds by remember { mutableStateOf<Set<String>>(emptySet()) }
    LaunchedEffect(searchResults) {
        val validIds = searchResults.mapNotNull { it.track?.videoId }.toSet()
        selectedVideoIds = selectedVideoIds.intersect(validIds)
    }
    val trackResults = remember(searchResults) { searchResults.mapNotNull(MusicSearchResult::track) }
    val selectedTracks = remember(trackResults, selectedVideoIds) { trackResults.filter { it.videoId in selectedVideoIds } }
    val searchListState = rememberLazyListState()

    Column(modifier = modifier.fillMaxSize()) {
        Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
            LazyColumn(
                state = searchListState,
                modifier = Modifier.fillMaxSize().padding(start = 32.dp, end = 36.dp, top = 18.dp, bottom = 18.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text(
                            searchHeading ?: "Hasil pencarian",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            color = RosavieColors.text,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f),
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                            if (trackResults.isNotEmpty()) {
                                SearchChip("Pilih Banyak", selected = selectionMode) {
                                    selectionMode = !selectionMode
                                    if (!selectionMode) selectedVideoIds = emptySet()
                                }
                            }
                            TextButton(onClick = onClearSearch) {
                                Text("Kembali ke Beranda", color = RosavieColors.muted, fontSize = 12.sp)
                            }
                        }
                    }
                }
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.padding(vertical = 6.dp)) {
                        MusicSearchCategory.entries.forEach { type ->
                            SearchChip(type.label, selected = type == searchCategory) { onCategorySelect(type) }
                        }
                    }
                }
                when {
                    searching -> item {
                        Box(Modifier.fillMaxWidth().height(200.dp), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator(color = RosavieColors.accent)
                        }
                    }
                    searchError != null -> item { Text(searchError, color = RosavieColors.accent, fontSize = 14.sp) }
                    searchResults.isEmpty() -> item {
                        Text(
                            if (query.isBlank()) "Cari lagu, album, artis, playlist, atau video untuk memulai." else "Tidak ada hasil untuk \"$query\". Coba kata kunci lain.",
                            color = RosavieColors.muted,
                            fontSize = 14.sp,
                        )
                    }
                    else -> itemsIndexed(searchResults, key = { index, result -> "$index-${result.id}" }) { _, result ->
                        val track = result.track
                        if (track != null) {
                            TrackRow(
                                track = track,
                                isLiked = isLiked(track),
                                playlists = playlists,
                                onClick = { onPlaySearchResult(result) },
                                onToggleLiked = { onToggleLiked(track) },
                                onAddToQueue = { onAddToQueue(track) },
                                onToggleTrackInPlaylist = onToggleTrackInPlaylist,
                                onCreateNewPlaylistWithTrack = onCreateNewPlaylistWithTrack,
                                selectionMode = selectionMode,
                                selected = track.videoId in selectedVideoIds,
                                onToggleSelect = {
                                    selectedVideoIds = if (track.videoId in selectedVideoIds) selectedVideoIds - track.videoId else selectedVideoIds + track.videoId
                                },
                                onPlayNext = { onPlayNext(track) },
                            )
                        } else SearchResultRow(result) { onSelectResult(result) }
                    }
                }
            }
            VerticalScrollbar(rememberScrollbarAdapter(searchListState), Modifier.align(Alignment.CenterEnd).fillMaxHeight().padding(end = 6.dp, top = 8.dp, bottom = 8.dp))
        }
        if (selectionMode && selectedTracks.isNotEmpty()) {
            MultiSelectActionBar(selectedTracks.size, {
                onPlayQueue(selectedTracks, 0)
                selectionMode = false
                selectedVideoIds = emptySet()
            }, {
                onAddTracksToQueue(selectedTracks)
                selectionMode = false
                selectedVideoIds = emptySet()
            }) {
                selectionMode = false
                selectedVideoIds = emptySet()
            }
        }
    }
}

