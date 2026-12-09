package com.blueskyran.rosavie

import androidx.compose.foundation.VerticalScrollbar
import androidx.compose.foundation.rememberScrollbarAdapter
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.clickable
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
internal fun HomeScreen(
    modifier: Modifier,
    recentTracks: List<MusicTrack>,
    searchHistory: List<String>,
    onSearchHistorySelected: (String) -> Unit,
    onRemoveSearchHistory: (String) -> Unit,
    onClearSearchHistory: () -> Unit,
    sections: List<HomeMusicSection>,
    loading: Boolean,
    error: String?,
    searchActive: Boolean,
    query: String,
    searchResults: List<MusicSearchResult>,
    searchCategory: MusicSearchCategory,
    searchHeading: String?,
    searching: Boolean,
    searchError: String?,
    isLiked: (MusicTrack) -> Boolean,
    playlists: List<LocalMusicPlaylist>,
    onSearch: () -> Unit,
    onClearSearch: () -> Unit,
    onCategorySelect: (MusicSearchCategory) -> Unit,
    onRetry: () -> Unit,
    onSelectResult: (MusicSearchResult) -> Unit,
    onPlaySearchResult: (MusicSearchResult) -> Unit,
    onPlay: (MusicTrack) -> Unit,
    onPlayQueue: (List<MusicTrack>, Int) -> Unit,
    onToggleLiked: (MusicTrack) -> Unit,
    onPlayNext: (MusicTrack) -> Unit,
    onAddToQueue: (MusicTrack) -> Unit,
    onAddTracksToQueue: (List<MusicTrack>) -> Unit,
    onToggleTrackInPlaylist: (String, MusicTrack) -> Unit,
    onCreateNewPlaylistWithTrack: (MusicTrack) -> Unit,
) {
    val listState = rememberLazyListState()
    Box(modifier = modifier.fillMaxSize()) {
        if (searchActive) {
            SearchPanel(
                modifier = Modifier.fillMaxSize(), query = query, searchResults = searchResults,
                searchCategory = searchCategory, searchHeading = searchHeading, searching = searching,
                searchError = searchError, isLiked = isLiked, playlists = playlists,
                onClearSearch = onClearSearch, onCategorySelect = onCategorySelect,
                onSelectResult = onSelectResult, onPlaySearchResult = onPlaySearchResult,
                onPlayQueue = onPlayQueue, onToggleLiked = onToggleLiked, onPlayNext = onPlayNext,
                onAddToQueue = onAddToQueue, onAddTracksToQueue = onAddTracksToQueue,
                onToggleTrackInPlaylist = onToggleTrackInPlaylist,
                onCreateNewPlaylistWithTrack = onCreateNewPlaylistWithTrack,
            )
        } else {
            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize().padding(start = 32.dp, end = 36.dp, top = 18.dp, bottom = 18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                item {
                    Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween, Alignment.CenterVertically) {
                        Text("Untuk kamu", color = RosavieColors.text, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                        if (error != null) Button(onClick = onRetry, colors = ButtonDefaults.buttonColors(containerColor = RosavieColors.raised, contentColor = RosavieColors.text)) { Text("Coba lagi") }
                    }
                }
                when {
                    loading -> item { Box(Modifier.fillMaxWidth().height(100.dp), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = RosavieColors.accent) } }
                    error != null -> item { Text(error, color = RosavieColors.accent, fontSize = 13.sp) }
                    sections.isEmpty() -> item { Text("Belum ada rekomendasi yang tersedia.", color = RosavieColors.muted, fontSize = 13.sp) }
                    else -> sections.forEachIndexed { index, section ->
                        item(key = "home-heading-$index-${section.title}") { Text(section.title, color = RosavieColors.text, fontSize = 19.sp, fontWeight = FontWeight.SemiBold) }
                        item(key = "home-row-$index-${section.title}") {
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                                items(section.results, key = { "${section.title}-${it.category}-${it.id}" }) { result ->
                                    HomeResultCard(result, playlists, { onSelectResult(result) }, onPlayNext, onAddToQueue, onToggleTrackInPlaylist, onCreateNewPlaylistWithTrack)
                                }
                            }
                        }
                    }
                }
            }
            VerticalScrollbar(rememberScrollbarAdapter(listState), Modifier.align(Alignment.CenterEnd).fillMaxHeight().padding(end = 6.dp, top = 8.dp, bottom = 8.dp))
        }
    }
}

@Composable
internal fun HomeResultCard(
    result: MusicSearchResult,
    playlists: List<LocalMusicPlaylist>,
    onSelect: () -> Unit,
    onPlayNext: (MusicTrack) -> Unit,
    onAddToQueue: (MusicTrack) -> Unit,
    onToggleTrackInPlaylist: (String, MusicTrack) -> Unit,
    onCreateNewPlaylistWithTrack: (MusicTrack) -> Unit,
) {
    Column(modifier = Modifier.width(150.dp)) {
        TrackArtwork(result.thumbnailUrl, Modifier.size(150.dp).clickable(onClick = onSelect), RoundedCornerShape(12.dp))
        Row(Modifier.fillMaxWidth().padding(top = 7.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(result.title, color = RosavieColors.text, fontSize = 13.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(result.subtitle, color = RosavieColors.muted, fontSize = 11.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
            result.track?.let { track ->
                AddToPlaylistButton(track, playlists, onToggleTrackInPlaylist, onCreateNewPlaylistWithTrack, onPlayNext = { onPlayNext(track) }, onAddToQueue = { onAddToQueue(track) }, iconSize = 16.dp, buttonSize = 30.dp)
            }
        }
    }
}