package com.blueskyran.rosavie

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
internal fun SpotifyLibraryScreen(
    modifier: Modifier,
    playlistUrl: String,
    onPlaylistUrlChange: (String) -> Unit,
    playlist: SpotifyPlaylist?,
    savedPlaylists: List<LocalMusicPlaylist>,
    matches: List<SpotifyTrackMatch>,
    busy: Boolean,
    progress: String?,
    message: String?,
    error: String?,
    onImport: () -> Unit,
    onSelectCandidate: (Int, MusicTrack) -> Unit,
    onPlayMatched: () -> Unit,
    onPlaySavedPlaylist: (LocalMusicPlaylist) -> Unit,
    onRemoveSavedPlaylist: (String) -> Unit,
) {
    var playlistToDelete by remember { mutableStateOf<LocalMusicPlaylist?>(null) }
    Column(modifier = modifier.fillMaxWidth().padding(horizontal = 32.dp, vertical = 18.dp)) {
        Text("Pustaka", fontSize = 30.sp, fontWeight = FontWeight.Bold, color = RosavieColors.text)
        Spacer(Modifier.height(18.dp))
        Surface(color = RosavieColors.surface, shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(19.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Impor playlist Spotify publik", color = RosavieColors.text, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
                Text(
                    "Spotify Free didukung. Rosavie membaca metadata playlist publik tanpa API key, lalu mencari kecocokan di YouTube Music.",
                    color = RosavieColors.muted,
                    fontSize = 12.sp,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                    InputField("URL playlist", playlistUrl, onPlaylistUrlChange, "https://open.spotify.com/playlist/…", Modifier.weight(1f))
                    ActionButton("Impor & cocokkan", busy || playlistUrl.isBlank(), onImport)
                }
                Text("Maksimal 100 lagu. Playlist privat tidak dapat diimpor.", color = RosavieColors.muted, fontSize = 11.sp)
                if (busy) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                        CircularProgressIndicator(modifier = Modifier.size(18.dp), color = RosavieColors.accent, strokeWidth = 2.dp)
                        Text(progress ?: "Memuat playlist...", color = RosavieColors.muted, fontSize = 12.sp)
                    }
                }
                message?.let { Text(it, color = RosavieColors.accent, fontSize = 12.sp) }
                error?.let { Text(it, color = RosavieThemeTokens.colors.error, fontSize = 12.sp) }
            }
        }
        if (savedPlaylists.isNotEmpty()) {
            Spacer(Modifier.height(18.dp))
            Text("Playlist tersimpan", color = RosavieColors.text, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
            savedPlaylists.forEach { saved ->
                Surface(color = RosavieColors.surface, shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth().padding(top = 7.dp)) {
                    Row(
                        modifier = Modifier.padding(horizontal = 13.dp, vertical = 9.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(saved.name, color = RosavieColors.text, fontSize = 13.sp, fontWeight = FontWeight.Medium)
                            Text("${saved.tracks.size} lagu cocok", color = RosavieColors.muted, fontSize = 11.sp)
                        }
                        Button(onClick = { onPlaySavedPlaylist(saved) }, enabled = saved.tracks.isNotEmpty()) { Text("Putar") }
                        TextButton(onClick = { playlistToDelete = saved }) { Text("Hapus") }
                    }
                }
            }
        }
        playlist?.let { imported ->
            Spacer(Modifier.height(18.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(imported.name, color = RosavieColors.text, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                    Text("${imported.tracks.size} lagu dari Spotify Â· Audio melalui YouTube Music", color = RosavieColors.muted, fontSize = 12.sp)
                }
                ActionButton("Putar yang cocok", busy || matches.none { it.selected != null }, onPlayMatched)
            }
            Spacer(Modifier.height(10.dp))
            if (matches.isEmpty()) {
                Text("Playlist ini tidak memiliki lagu yang dapat dicocokkan.", color = RosavieColors.muted, fontSize = 13.sp)
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    itemsIndexed(matches, key = { _, match -> match.source.id }) { index, match ->
                        Surface(
                            color = RosavieColors.surface,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                                Text(match.source.name, color = RosavieColors.text, fontSize = 13.sp, fontWeight = FontWeight.Medium)
                                Text(match.source.artist.ifBlank { "Artis tidak tersedia" }, color = RosavieColors.muted, fontSize = 11.sp)
                                when {
                                    match.error != null -> Text("Pencarian gagal: ${match.error}", color = RosavieThemeTokens.colors.error, fontSize = 11.sp)
                                    match.candidates.isEmpty() -> Text("Tidak ditemukan di YouTube Music.", color = RosavieColors.muted, fontSize = 11.sp)
                                    else -> {
                                        Text(
                                            if (match.selected == null) "Pilih kecocokan:" else "Dipilih: ${match.selected.title}",
                                            color = RosavieColors.accent,
                                            fontSize = 11.sp,
                                        )
                                        match.candidates.forEach { candidate ->
                                            Button(
                                                onClick = { onSelectCandidate(index, candidate) },
                                                colors = ButtonDefaults.buttonColors(
                                                    containerColor = if (match.selected?.videoId == candidate.videoId) RosavieColors.raised else RosavieColors.surface,
                                                    contentColor = RosavieColors.text,
                                                ),
                                                modifier = Modifier.fillMaxWidth(),
                                            ) {
                                                Text(
                                                    "${candidate.title} Â· ${candidate.artist}",
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis,
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    playlistToDelete?.let { selected ->
        AlertDialog(
            onDismissRequest = { playlistToDelete = null },
            title = { Text("Hapus playlist?") },
            text = { Text("Playlist ${selected.name} akan dihapus dari pustaka lokal.") },
            confirmButton = {
                TextButton(onClick = {
                    onRemoveSavedPlaylist(selected.id)
                    playlistToDelete = null
                }) { Text("Hapus") }
            },
            dismissButton = {
                TextButton(onClick = { playlistToDelete = null }) { Text("Batal") }
            },
        )
    }
}

@Composable
internal fun SessionTracksScreen(
    modifier: Modifier,
    title: String,
    emptyMessage: String,
    tracks: List<MusicTrack>,
    isLiked: (MusicTrack) -> Boolean,
    playlists: List<LocalMusicPlaylist>,
    onToggleLiked: (MusicTrack) -> Unit,
    onPlay: (Int) -> Unit,
    onPlayQueue: (List<MusicTrack>, Int) -> Unit,
    onPlayNext: (MusicTrack) -> Unit,
    onAddToQueue: (MusicTrack) -> Unit,
    onAddTracksToQueue: (List<MusicTrack>) -> Unit,
    onToggleTrackInPlaylist: (String, MusicTrack) -> Unit,
    onCreateNewPlaylistWithTrack: (MusicTrack) -> Unit,
) {
    var selectionMode by remember { mutableStateOf(false) }
    var selectedVideoIds by remember { mutableStateOf<Set<String>>(emptySet()) }
    val selectedTracks = remember(tracks, selectedVideoIds) {
        tracks.filter { it.videoId in selectedVideoIds }
    }
    Column(modifier = modifier.fillMaxSize()) {
        Column(modifier = Modifier.weight(1f).fillMaxWidth().padding(horizontal = 32.dp, vertical = 18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(title, color = RosavieColors.text, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                if (tracks.isNotEmpty()) {
                    SearchChip("Pilih Banyak", selected = selectionMode) {
                        selectionMode = !selectionMode
                        if (!selectionMode) selectedVideoIds = emptySet()
                    }
                }
            }
            Spacer(Modifier.height(18.dp))
            if (tracks.isEmpty()) {
                Text(emptyMessage, color = RosavieColors.muted, fontSize = 14.sp)
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(4.dp), modifier = Modifier.weight(1f)) {
                    itemsIndexed(tracks, key = { index, track -> "$index-${track.videoId}" }) { index, track ->
                        TrackRow(
                            track = track,
                            isLiked = isLiked(track),
                            playlists = playlists,
                            selectionMode = selectionMode,
                            selected = track.videoId in selectedVideoIds,
                            onToggleSelect = {
                                selectedVideoIds = if (track.videoId in selectedVideoIds) {
                                    selectedVideoIds - track.videoId
                                } else {
                                    selectedVideoIds + track.videoId
                                }
                            },
                            onClick = { onPlay(index) },
                            onToggleLiked = { onToggleLiked(track) },
                            onPlayNext = { onPlayNext(track) },
                            onAddToQueue = { onAddToQueue(track) },
                            onToggleTrackInPlaylist = onToggleTrackInPlaylist,
                            onCreateNewPlaylistWithTrack = onCreateNewPlaylistWithTrack,
                        )
                    }
                }
            }
        }
        if (selectionMode && selectedTracks.isNotEmpty()) {
            MultiSelectActionBar(
                selectedCount = selectedTracks.size,
                onPlayAll = {
                    onPlayQueue(selectedTracks, 0)
                    selectionMode = false
                    selectedVideoIds = emptySet()
                },
                onAddToQueue = {
                    onAddTracksToQueue(selectedTracks)
                    selectionMode = false
                    selectedVideoIds = emptySet()
                },
                onCancel = {
                    selectionMode = false
                    selectedVideoIds = emptySet()
                },
            )
        }
    }
}

@Composable
internal fun EmptyLibraryScreen(modifier: Modifier, label: String) {
    Column(
        modifier = modifier.fillMaxWidth().padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(label, color = RosavieColors.text, fontSize = 29.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))
        Text("Koleksimu akan muncul di sini.", color = RosavieColors.muted, fontSize = 14.sp)
    }
}

@Composable
internal fun DownloadsScreen(modifier: Modifier, tracks: List<MusicTrack>) {
    Column(modifier = modifier.fillMaxWidth().padding(32.dp)) {
        Text("Unduhan", color = RosavieColors.text, fontSize = 30.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(18.dp))
        if (tracks.isEmpty()) {
            Text("Belum ada file audio lokal.", color = RosavieColors.muted, fontSize = 14.sp)
            Spacer(Modifier.height(8.dp))
            Text(
                "Rosavie tidak menyimpan stream YouTube yang dibatasi. Unduhan hanya tersedia dari sumber yang mengizinkan penyimpanan.",
                color = RosavieColors.muted,
                fontSize = 12.sp,
            )
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                itemsIndexed(tracks, key = { index, track -> "$index-${track.videoId}" }) { _, track ->
                    TrackRow(track, false, emptyList(), {}, {}, {}, { _, _ -> }, {}, showActions = false)
                }
            }
        }
    }
}

@Composable
internal fun StatisticsScreen(
    modifier: Modifier,
    recentTracks: List<MusicTrack>,
    playCounts: Map<String, Long>,
    likedCount: Int,
) {
    val recentById = recentTracks.associateBy(MusicTrack::videoId)
    val topTracks = playCounts.entries.sortedByDescending { it.value }
        .mapNotNull { (videoId, count) -> recentById[videoId]?.let { it to count } }
        .take(5)
    Column(modifier = modifier.fillMaxWidth().padding(32.dp)) {
        Text("Statistik", color = RosavieColors.text, fontSize = 30.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(18.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            SettingsCard("Pemutaran", playCounts.values.sum().toString(), Modifier.weight(1f))
            SettingsCard("Lagu unik", playCounts.size.toString(), Modifier.weight(1f))
            SettingsCard("Disukai", likedCount.toString(), Modifier.weight(1f))
        }
        Spacer(Modifier.height(20.dp))
        Text("Paling sering diputar", color = RosavieColors.text, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(8.dp))
        if (topTracks.isEmpty()) {
            Text("Statistik akan terisi setelah kamu memutar lagu.", color = RosavieColors.muted, fontSize = 13.sp)
        } else {
            topTracks.forEach { (track, count) ->
                TrackRow(track, false, emptyList(), {}, {}, {}, { _, _ -> }, {}, showActions = false)
                Text("$count kali diputar", color = RosavieColors.muted, fontSize = 11.sp, modifier = Modifier.padding(start = 64.dp, bottom = 8.dp))
            }
        }
    }
}

@Composable
internal fun StorageErrorBanner(message: String) {
    Text(
        "Penyimpanan lokal: $message",
        color = RosavieColors.accent,
        fontSize = 11.sp,
        modifier = Modifier.fillMaxWidth().background(RosavieColors.surface).padding(horizontal = 24.dp, vertical = 7.dp),
    )
}
