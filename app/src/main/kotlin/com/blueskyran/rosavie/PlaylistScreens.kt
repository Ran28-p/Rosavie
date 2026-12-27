package com.blueskyran.rosavie

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.PlaylistAdd
import androidx.compose.material.icons.automirrored.filled.PlaylistPlay
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.FileDownload
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import javax.swing.JFileChooser
import javax.swing.filechooser.FileNameExtensionFilter

@Composable
internal fun AddToPlaylistButton(
    track: MusicTrack,
    playlists: List<LocalMusicPlaylist>,
    onToggleTrackInPlaylist: (String, MusicTrack) -> Unit,
    onCreateNewPlaylistWithTrack: (MusicTrack) -> Unit,
    onPlayNext: () -> Unit = {},
    onAddToQueue: () -> Unit = {},
    iconSize: androidx.compose.ui.unit.Dp = 18.dp,
    buttonSize: androidx.compose.ui.unit.Dp = 34.dp,
) {
    var expanded by remember { mutableStateOf(false) }
    val onExportTrack = LocalOnExportTrack.current
    Box {
        IconButton(onClick = { expanded = true }, modifier = Modifier.size(buttonSize)) {
            Icon(Icons.Default.MoreVert, "Menu lagu", tint = RosavieColors.muted, modifier = Modifier.size(iconSize))
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            containerColor = RosavieColors.surface,
        ) {
            if (onExportTrack != null) {
                DropdownMenuItem(
                    text = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Outlined.Download, null, tint = RosavieColors.accent, modifier = Modifier.size(17.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Ekspor Audio (MP3 / FLAC)", color = RosavieColors.text, fontSize = 13.sp)
                        }
                    },
                    onClick = {
                        expanded = false
                        onExportTrack(track)
                    },
                )
            }
            DropdownMenuItem(
                text = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.AutoMirrored.Filled.PlaylistPlay, null, tint = RosavieColors.text, modifier = Modifier.size(17.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Putar Berikutnya", color = RosavieColors.text, fontSize = 13.sp)
                    }
                },
                onClick = {
                    expanded = false
                    onPlayNext()
                },
            )
            DropdownMenuItem(
                text = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.AutoMirrored.Filled.PlaylistAdd, null, tint = RosavieColors.text, modifier = Modifier.size(17.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Tambahkan ke Antrean", color = RosavieColors.text, fontSize = 13.sp)
                    }
                },
                onClick = {
                    expanded = false
                    onAddToQueue()
                },
            )
            HorizontalDivider(color = RosavieColors.outline, modifier = Modifier.padding(vertical = 4.dp))
            Text(
                "Tambahkan ke Playlist",
                color = RosavieColors.muted,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
            )
            DropdownMenuItem(
                text = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Add, null, tint = RosavieColors.accent, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Playlist Baru", color = RosavieColors.accent, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                    }
                },
                onClick = {
                    expanded = false
                    onCreateNewPlaylistWithTrack(track)
                },
            )
            if (playlists.isNotEmpty()) {
                HorizontalDivider(color = RosavieColors.outline, modifier = Modifier.padding(vertical = 4.dp))
            }
            playlists.forEach { playlist ->
                val inPlaylist = playlist.tracks.any { it.videoId == track.videoId }
                DropdownMenuItem(
                    text = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            PlaylistCoverArtwork(
                                playlist = playlist,
                                modifier = Modifier.size(24.dp),
                                shape = RoundedCornerShape(5.dp),
                                fallbackIconSize = 12.dp,
                            )
                            Text(
                                playlist.name,
                                color = RosavieColors.text,
                                fontSize = 13.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f, fill = false),
                            )
                            if (inPlaylist) {
                                Icon(Icons.Default.Check, "Sudah ada di playlist", tint = RosavieColors.accent, modifier = Modifier.size(16.dp))
                            }
                        }
                    },
                    onClick = {
                        onToggleTrackInPlaylist(playlist.id, track)
                        expanded = false
                    },
                )
            }
        }
    }
}

@Composable
internal fun PlaylistEditorDialog(
    state: PlaylistDialogState,
    onDismiss: () -> Unit,
    onSaveCreate: (name: String, description: String, customCoverPath: String?, initialTrack: MusicTrack?) -> Unit,
    onSaveEdit: (playlistId: String, name: String, description: String, customCoverPath: String?) -> Unit,
    onRequestDelete: (LocalMusicPlaylist) -> Unit,
) {
    val existing = (state as? PlaylistDialogState.Edit)?.playlist
    val initialTrack = (state as? PlaylistDialogState.Create)?.initialTrack
    var name by remember(state) { mutableStateOf(existing?.name ?: "") }
    var description by remember(state) { mutableStateOf(existing?.description ?: "") }
    var customCoverPath by remember(state) { mutableStateOf(existing?.customCoverPath) }
    val previewTracks = remember(existing, initialTrack) {
        existing?.tracks ?: listOfNotNull(initialTrack)
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = RosavieColors.surface,
        titleContentColor = RosavieColors.text,
        textContentColor = RosavieColors.text,
        title = {
            Text(
                if (existing != null) "Edit Playlist" else "Buat Playlist Baru",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(14.dp), modifier = Modifier.width(380.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    PlaylistCoverArtwork(
                        tracks = previewTracks,
                        customCoverPath = customCoverPath,
                        modifier = Modifier.size(84.dp),
                        shape = RoundedCornerShape(12.dp),
                        fallbackIconSize = 30.dp,
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Sampul Playlist", color = RosavieColors.muted, fontSize = 11.sp, fontWeight = FontWeight.Medium)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            SearchChip("Kolase otomatis", selected = customCoverPath == null) {
                                customCoverPath = null
                            }
                            SearchChip("Pilih gambar", selected = customCoverPath != null) {
                                val chooser = JFileChooser().apply {
                                    dialogTitle = "Pilih sampul playlist"
                                    fileFilter = FileNameExtensionFilter("Gambar (PNG, JPG, WEBP)", "png", "jpg", "jpeg", "webp")
                                }
                                if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                                    customCoverPath = chooser.selectedFile.absolutePath
                                }
                            }
                        }
                    }
                }
                InputField(
                    label = "Nama playlist (wajib)",
                    value = name,
                    onValueChange = { name = it },
                    placeholder = "Misal: Favorit Malam",
                )
                InputField(
                    label = "Deskripsi singkat (opsional)",
                    value = description,
                    onValueChange = { description = it },
                    placeholder = "Ceritakan suasana playlist ini",
                )
            }
        },
        confirmButton = {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                if (existing != null) {
                    TextButton(onClick = { onRequestDelete(existing) }) {
                        Text("Hapus", color = RosavieThemeTokens.colors.error)
                    }
                }
                TextButton(onClick = onDismiss) {
                    Text("Batal", color = RosavieColors.muted)
                }
                Button(
                    onClick = {
                        if (existing != null) {
                            onSaveEdit(existing.id, name, description, customCoverPath)
                        } else {
                            onSaveCreate(name, description, customCoverPath, initialTrack)
                        }
                    },
                    enabled = name.isNotBlank(),
                    colors = ButtonDefaults.buttonColors(containerColor = RosavieColors.accent, contentColor = RosavieColors.background),
                    shape = RoundedCornerShape(9.dp),
                ) {
                    Text(if (existing != null) "Simpan" else "Buat", fontWeight = FontWeight.SemiBold)
                }
            }
        },
    )
}

@Composable
internal fun PlaylistDetailScreen(
    modifier: Modifier,
    playlist: LocalMusicPlaylist,
    allPlaylists: List<LocalMusicPlaylist>,
    isLiked: (MusicTrack) -> Boolean,
    onPlayAll: () -> Unit,
    onShufflePlay: () -> Unit,
    onPlayAt: (Int) -> Unit,
    onPlayQueue: (List<MusicTrack>, Int) -> Unit,
    onEditPlaylist: () -> Unit,
    onDeletePlaylist: () -> Unit,
    onSharePlaylist: () -> Unit = {},
    onMoveTrack: (fromIndex: Int, toIndex: Int) -> Unit,
    onRemoveTrack: (index: Int) -> Unit,
    onToggleLiked: (MusicTrack) -> Unit,
    onPlayNext: (MusicTrack) -> Unit,
    onAddToQueue: (MusicTrack) -> Unit,
    onAddTracksToQueue: (List<MusicTrack>) -> Unit,
    onToggleTrackInPlaylist: (String, MusicTrack) -> Unit,
    onCreateNewPlaylistWithTrack: (MusicTrack) -> Unit,
) {
    var selectionMode by remember(playlist.id) { mutableStateOf(false) }
    var selectedVideoIds by remember(playlist.id) { mutableStateOf<Set<String>>(emptySet()) }
    val selectedTracks = remember(playlist.tracks, selectedVideoIds) {
        playlist.tracks.filter { it.videoId in selectedVideoIds }
    }
    val totalDurationSeconds = playlist.tracks.sumOf { it.durationSeconds ?: 0 }
    Column(modifier = modifier.fillMaxSize()) {
        Column(modifier = Modifier.weight(1f).fillMaxWidth().padding(horizontal = 32.dp, vertical = 18.dp)) {
            Surface(
                color = RosavieColors.surface,
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(1.dp, RosavieColors.outline),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(22.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(22.dp),
                ) {
                    PlaylistCoverArtwork(
                        playlist = playlist,
                        modifier = Modifier.size(156.dp),
                        shape = RoundedCornerShape(16.dp),
                        fallbackIconSize = 54.dp,
                    )
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("PLAYLIST", color = RosavieColors.accent, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.2.sp)
                        Text(
                            playlist.name,
                            color = RosavieColors.text,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                        )
                        if (playlist.description.isNotBlank()) {
                            Text(playlist.description, color = RosavieColors.muted, fontSize = 13.sp, maxLines = 2, overflow = TextOverflow.Ellipsis)
                        }
                        val durationText = if (totalDurationSeconds > 0) " • ${formatDuration(totalDurationSeconds)}" else ""
                        Text("${playlist.tracks.size} lagu$durationText", color = RosavieColors.muted, fontSize = 12.sp)
                        Spacer(Modifier.height(4.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                            Button(
                                onClick = onPlayAll,
                                enabled = playlist.tracks.isNotEmpty(),
                                colors = ButtonDefaults.buttonColors(containerColor = RosavieColors.accent, contentColor = RosavieColors.background),
                                shape = RoundedCornerShape(10.dp),
                            ) {
                                Icon(Icons.Default.PlayArrow, null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Putar Semua", fontWeight = FontWeight.SemiBold)
                            }
                            Button(
                                onClick = onShufflePlay,
                                enabled = playlist.tracks.isNotEmpty(),
                                colors = ButtonDefaults.buttonColors(containerColor = RosavieColors.raised, contentColor = RosavieColors.text),
                                shape = RoundedCornerShape(10.dp),
                            ) {
                                Icon(Icons.Default.Shuffle, null, modifier = Modifier.size(17.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Acak")
                            }
                            if (playlist.tracks.isNotEmpty()) {
                                SearchChip("Pilih Banyak", selected = selectionMode) {
                                    selectionMode = !selectionMode
                                    if (!selectionMode) selectedVideoIds = emptySet()
                                }
                            }
                            IconButton(onClick = onSharePlaylist) {
                                Icon(Icons.Default.Share, "Bagikan playlist", tint = RosavieColors.muted)
                            }
                            IconButton(onClick = onEditPlaylist) {
                                Icon(Icons.Default.Edit, "Edit playlist", tint = RosavieColors.muted)
                            }
                            IconButton(onClick = onDeletePlaylist) {
                                Icon(Icons.Default.DeleteOutline, "Hapus playlist", tint = RosavieColors.muted)
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(18.dp))
            if (playlist.tracks.isEmpty()) {
                Text(
                    "Playlist ini masih kosong. Gunakan menu titik tiga (⋮) pada lagu untuk menambahkannya ke sini.",
                    color = RosavieColors.muted,
                    fontSize = 14.sp,
                )
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(4.dp), modifier = Modifier.weight(1f)) {
                    itemsIndexed(playlist.tracks, key = { index, track -> "${playlist.id}-$index-${track.videoId}" }) { index, track ->
                        val isSelected = track.videoId in selectedVideoIds
                        Row(
                            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp))
                                .background(if (selectionMode && isSelected) RosavieColors.raised.copy(alpha = 0.65f) else Color.Transparent)
                                .clickable {
                                    if (selectionMode) {
                                        selectedVideoIds = if (isSelected) selectedVideoIds - track.videoId else selectedVideoIds + track.videoId
                                    } else {
                                        onPlayAt(index)
                                    }
                                }
                                .padding(horizontal = 9.dp, vertical = 9.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            if (selectionMode) {
                                Checkbox(
                                    checked = isSelected,
                                    onCheckedChange = {
                                        selectedVideoIds = if (isSelected) selectedVideoIds - track.videoId else selectedVideoIds + track.videoId
                                    },
                                    colors = CheckboxDefaults.colors(
                                        checkedColor = RosavieColors.accent,
                                        uncheckedColor = RosavieColors.muted,
                                        checkmarkColor = RosavieColors.background,
                                    ),
                                    modifier = Modifier.size(30.dp),
                                )
                                Spacer(Modifier.width(6.dp))
                            } else {
                                Text(
                                    "${index + 1}",
                                    color = RosavieColors.muted,
                                    fontSize = 12.sp,
                                    modifier = Modifier.width(26.dp),
                                )
                            }
                            TrackArtwork(track.thumbnailUrl, Modifier.size(42.dp), RoundedCornerShape(8.dp))
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(track.title, color = RosavieColors.text, fontSize = 14.sp, fontWeight = FontWeight.Medium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                Spacer(Modifier.height(2.dp))
                                Text(track.artist, color = RosavieColors.muted, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                            IconButton(
                                onClick = { onMoveTrack(index, index - 1) },
                                enabled = index > 0,
                                modifier = Modifier.size(30.dp),
                            ) {
                                Icon(
                                    Icons.Default.KeyboardArrowUp,
                                    "Geser naik",
                                    tint = if (index > 0) RosavieColors.muted else RosavieColors.outline,
                                    modifier = Modifier.size(18.dp),
                                )
                            }
                            IconButton(
                                onClick = { onMoveTrack(index, index + 1) },
                                enabled = index < playlist.tracks.lastIndex,
                                modifier = Modifier.size(30.dp),
                            ) {
                                Icon(
                                    Icons.Default.KeyboardArrowDown,
                                    "Geser turun",
                                    tint = if (index < playlist.tracks.lastIndex) RosavieColors.muted else RosavieColors.outline,
                                    modifier = Modifier.size(18.dp),
                                )
                            }
                            IconButton(onClick = { onAddToQueue(track) }, modifier = Modifier.size(32.dp)) {
                                Icon(Icons.Default.Add, "Tambahkan ke antrean", tint = RosavieColors.muted, modifier = Modifier.size(17.dp))
                            }
                            IconButton(onClick = { onToggleLiked(track) }, modifier = Modifier.size(32.dp)) {
                                val liked = isLiked(track)
                                Icon(
                                    if (liked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                    if (liked) "Hapus dari disukai" else "Sukai",
                                    tint = if (liked) RosavieColors.accent else RosavieColors.muted,
                                    modifier = Modifier.size(17.dp),
                                )
                            }
                            AddToPlaylistButton(
                                track = track,
                                playlists = allPlaylists,
                                onPlayNext = { onPlayNext(track) },
                                onAddToQueue = { onAddToQueue(track) },
                                onToggleTrackInPlaylist = onToggleTrackInPlaylist,
                                onCreateNewPlaylistWithTrack = onCreateNewPlaylistWithTrack,
                                buttonSize = 32.dp,
                                iconSize = 17.dp,
                            )
                            IconButton(onClick = { onRemoveTrack(index) }, modifier = Modifier.size(32.dp)) {
                                Icon(Icons.Default.Close, "Hapus dari playlist", tint = RosavieColors.muted, modifier = Modifier.size(17.dp))
                            }
                            Spacer(Modifier.width(6.dp))
                            Text(track.durationSeconds?.let(::formatDuration) ?: "—", color = RosavieColors.muted, fontSize = 12.sp)
                        }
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
internal fun MixSongsDetailScreen(
    modifier: Modifier,
    mix: MusicSearchResult,
    tracks: List<MusicTrack>,
    loading: Boolean,
    error: String?,
    allPlaylists: List<LocalMusicPlaylist>,
    isLiked: (MusicTrack) -> Boolean,
    onBack: () -> Unit,
    onRetry: () -> Unit,
    onPlayAll: () -> Unit,
    onShufflePlay: () -> Unit,
    onPlayAt: (Int) -> Unit,
    onPlayQueue: (List<MusicTrack>, Int) -> Unit,
    onToggleLiked: (MusicTrack) -> Unit,
    onPlayNext: (MusicTrack) -> Unit,
    onAddToQueue: (MusicTrack) -> Unit,
    onAddTracksToQueue: (List<MusicTrack>) -> Unit,
    onToggleTrackInPlaylist: (String, MusicTrack) -> Unit,
    onCreateNewPlaylistWithTrack: (MusicTrack) -> Unit,
) {
    var selectionMode by remember(mix.id) { mutableStateOf(false) }
    var selectedVideoIds by remember(mix.id) { mutableStateOf<Set<String>>(emptySet()) }
    val selectedTracks = remember(tracks, selectedVideoIds) {
        tracks.filter { it.videoId in selectedVideoIds }
    }

    Column(modifier = modifier.fillMaxSize()) {
        Column(modifier = Modifier.weight(1f).fillMaxWidth().padding(horizontal = 32.dp, vertical = 18.dp)) {
            MixSongsHeaderCard(
                mix = mix,
                tracks = tracks,
                loading = loading,
                selectionMode = selectionMode,
                onBack = onBack,
                onPlayAll = onPlayAll,
                onShufflePlay = onShufflePlay,
                onToggleSelectionMode = {
                    selectionMode = !selectionMode
                    if (!selectionMode) selectedVideoIds = emptySet()
                },
            )
            Spacer(Modifier.height(18.dp))
            MixSongsTrackBody(
                mixId = mix.id,
                tracks = tracks,
                loading = loading,
                error = error,
                selectionMode = selectionMode,
                selectedVideoIds = selectedVideoIds,
                allPlaylists = allPlaylists,
                isLiked = isLiked,
                onRetry = onRetry,
                onPlayAt = onPlayAt,
                onToggleSelect = { videoId ->
                    selectedVideoIds = if (videoId in selectedVideoIds) selectedVideoIds - videoId else selectedVideoIds + videoId
                },
                onToggleLiked = onToggleLiked,
                onPlayNext = onPlayNext,
                onAddToQueue = onAddToQueue,
                onToggleTrackInPlaylist = onToggleTrackInPlaylist,
                onCreateNewPlaylistWithTrack = onCreateNewPlaylistWithTrack,
                modifier = Modifier.weight(1f),
            )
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
private fun MixSongsHeaderCard(
    mix: MusicSearchResult,
    tracks: List<MusicTrack>,
    loading: Boolean,
    selectionMode: Boolean,
    onBack: () -> Unit,
    onPlayAll: () -> Unit,
    onShufflePlay: () -> Unit,
    onToggleSelectionMode: () -> Unit,
) {
    val totalDurationSeconds = tracks.sumOf { it.durationSeconds ?: 0 }
    Surface(
        color = RosavieColors.surface,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, RosavieColors.outline),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(22.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(22.dp),
        ) {
            TrackArtwork(
                url = mix.thumbnailUrl ?: tracks.firstOrNull()?.thumbnailUrl,
                modifier = Modifier.size(156.dp),
                shape = RoundedCornerShape(16.dp),
            )
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("MIX SONGS", color = RosavieColors.accent, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.2.sp)
                Text(
                    mix.title,
                    color = RosavieColors.text,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                if (mix.subtitle.isNotBlank()) {
                    Text(mix.subtitle, color = RosavieColors.muted, fontSize = 13.sp, maxLines = 2, overflow = TextOverflow.Ellipsis)
                }
                val durationText = if (totalDurationSeconds > 0) " • ${formatDuration(totalDurationSeconds)}" else ""
                val countText = if (loading) "Memuat lagu…" else "${tracks.size} lagu$durationText"
                Text(countText, color = RosavieColors.muted, fontSize = 12.sp)
                Spacer(Modifier.height(4.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Button(
                        onClick = onPlayAll,
                        enabled = tracks.isNotEmpty() && !loading,
                        colors = ButtonDefaults.buttonColors(containerColor = RosavieColors.accent, contentColor = RosavieColors.background),
                        shape = RoundedCornerShape(10.dp),
                    ) {
                        Icon(Icons.Default.PlayArrow, null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Putar Semua", fontWeight = FontWeight.SemiBold)
                    }
                    Button(
                        onClick = onShufflePlay,
                        enabled = tracks.isNotEmpty() && !loading,
                        colors = ButtonDefaults.buttonColors(containerColor = RosavieColors.raised, contentColor = RosavieColors.text),
                        shape = RoundedCornerShape(10.dp),
                    ) {
                        Icon(Icons.Default.Shuffle, null, modifier = Modifier.size(17.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Acak")
                    }
                    if (tracks.isNotEmpty()) {
                        SearchChip("Pilih Banyak", selected = selectionMode, onClick = onToggleSelectionMode)
                    }
                    TextButton(onClick = onBack) {
                        Text("Kembali", color = RosavieColors.muted, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}

@Composable
private fun MixSongsTrackBody(
    mixId: String,
    tracks: List<MusicTrack>,
    loading: Boolean,
    error: String?,
    selectionMode: Boolean,
    selectedVideoIds: Set<String>,
    allPlaylists: List<LocalMusicPlaylist>,
    isLiked: (MusicTrack) -> Boolean,
    onRetry: () -> Unit,
    onPlayAt: (Int) -> Unit,
    onToggleSelect: (String) -> Unit,
    onToggleLiked: (MusicTrack) -> Unit,
    onPlayNext: (MusicTrack) -> Unit,
    onAddToQueue: (MusicTrack) -> Unit,
    onToggleTrackInPlaylist: (String, MusicTrack) -> Unit,
    onCreateNewPlaylistWithTrack: (MusicTrack) -> Unit,
    modifier: Modifier = Modifier,
) {
    when {
        loading -> Box(modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            androidx.compose.material3.CircularProgressIndicator(color = RosavieColors.accent)
        }
        error != null -> Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(error, color = RosavieColors.accent, fontSize = 14.sp)
            Button(
                onClick = onRetry,
                colors = ButtonDefaults.buttonColors(containerColor = RosavieColors.raised, contentColor = RosavieColors.text),
            ) {
                Text("Coba lagi")
            }
        }
        tracks.isEmpty() -> Text(
            "Tidak ada lagu yang dapat diputar dari mix ini.",
            color = RosavieColors.muted,
            fontSize = 14.sp,
            modifier = modifier,
        )
        else -> LazyColumn(verticalArrangement = Arrangement.spacedBy(4.dp), modifier = modifier) {
            itemsIndexed(tracks, key = { index, track -> "$mixId-$index-${track.videoId}" }) { index, track ->
                val isSelected = track.videoId in selectedVideoIds
                Row(
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp))
                        .background(if (selectionMode && isSelected) RosavieColors.raised.copy(alpha = 0.65f) else Color.Transparent)
                        .clickable { if (selectionMode) onToggleSelect(track.videoId) else onPlayAt(index) }
                        .padding(horizontal = 9.dp, vertical = 9.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    if (selectionMode) {
                        Checkbox(
                            checked = isSelected,
                            onCheckedChange = { onToggleSelect(track.videoId) },
                            colors = CheckboxDefaults.colors(
                                checkedColor = RosavieColors.accent,
                                uncheckedColor = RosavieColors.muted,
                                checkmarkColor = RosavieColors.background,
                            ),
                            modifier = Modifier.size(30.dp),
                        )
                        Spacer(Modifier.width(6.dp))
                    } else {
                        Text("${index + 1}", color = RosavieColors.muted, fontSize = 12.sp, modifier = Modifier.width(26.dp))
                    }
                    TrackArtwork(track.thumbnailUrl, Modifier.size(42.dp), RoundedCornerShape(8.dp))
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(track.title, color = RosavieColors.text, fontSize = 14.sp, fontWeight = FontWeight.Medium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        Spacer(Modifier.height(2.dp))
                        Text(track.artist, color = RosavieColors.muted, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                    IconButton(onClick = { onAddToQueue(track) }, modifier = Modifier.size(32.dp)) {
                        Icon(Icons.Default.Add, "Tambahkan ke antrean", tint = RosavieColors.muted, modifier = Modifier.size(17.dp))
                    }
                    IconButton(onClick = { onToggleLiked(track) }, modifier = Modifier.size(32.dp)) {
                        val liked = isLiked(track)
                        Icon(
                            if (liked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            if (liked) "Hapus dari disukai" else "Sukai",
                            tint = if (liked) RosavieColors.accent else RosavieColors.muted,
                            modifier = Modifier.size(17.dp),
                        )
                    }
                    AddToPlaylistButton(
                        track = track,
                        playlists = allPlaylists,
                        onPlayNext = { onPlayNext(track) },
                        onAddToQueue = { onAddToQueue(track) },
                        onToggleTrackInPlaylist = onToggleTrackInPlaylist,
                        onCreateNewPlaylistWithTrack = onCreateNewPlaylistWithTrack,
                        buttonSize = 32.dp,
                        iconSize = 17.dp,
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(track.durationSeconds?.let(::formatDuration) ?: "—", color = RosavieColors.muted, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
internal fun MultiSelectActionBar(
    selectedCount: Int,
    onPlayAll: () -> Unit,
    onAddToQueue: () -> Unit,
    onCancel: () -> Unit,
) {
    Surface(
        color = RosavieColors.surface,
        border = BorderStroke(1.dp, RosavieColors.outline),
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth().padding(horizontal = 32.dp, vertical = 12.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text("$selectedCount lagu dipilih", color = RosavieColors.text, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
            Button(
                onClick = onPlayAll,
                colors = ButtonDefaults.buttonColors(containerColor = RosavieColors.accent, contentColor = RosavieColors.background),
                shape = RoundedCornerShape(9.dp),
            ) {
                Icon(Icons.Default.PlayArrow, null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(5.dp))
                Text("Putar Semua", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            }
            Button(
                onClick = onAddToQueue,
                colors = ButtonDefaults.buttonColors(containerColor = RosavieColors.raised, contentColor = RosavieColors.text),
                shape = RoundedCornerShape(9.dp),
            ) {
                Icon(Icons.AutoMirrored.Filled.PlaylistAdd, null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(5.dp))
                Text("Tambahkan ke Antrean", fontSize = 12.sp)
            }
            TextButton(onClick = onCancel) {
                Text("Batal", color = RosavieColors.muted, fontSize = 12.sp)
            }
        }
    }
}

@Composable
internal fun DeletePlaylistDialog(playlist: LocalMusicPlaylist, onConfirm: () -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = RosavieColors.surface,
        titleContentColor = RosavieColors.text,
        textContentColor = RosavieColors.muted,
        title = { Text("Hapus playlist?") },
        text = { Text("Playlist \"${playlist.name}\" akan dihapus permanen dari pustaka.") },
        confirmButton = {
            TextButton(onClick = onConfirm) { Text("Hapus", color = RosavieColors.accent) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Batal", color = RosavieThemeTokens.colors.textSecondary) }
        },
    )
}

@Composable
internal fun PlaylistsOverviewScreen(
    modifier: Modifier = Modifier,
    playlists: List<LocalMusicPlaylist>,
    likedCount: Int,
    onCreatePlaylist: () -> Unit,
    onGenerateAiPlaylist: () -> Unit = {},
    onImportSharedPlaylist: () -> Unit = {},
    onSelectPlaylist: (String) -> Unit,
    onDeletePlaylist: (LocalMusicPlaylist) -> Unit,
    onOpenLiked: () -> Unit,
) {
    val theme = LocalRosavieTheme.current
    val palette = theme.palette
    val strings = theme.strings

    Column(
        modifier = modifier.fillMaxSize().padding(horizontal = 32.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(strings.navPlaylists, style = RosavieTypography.sectionTitle.copy(fontSize = 28.sp), color = palette.textPrimary)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                TextButton(onClick = onImportSharedPlaylist) {
                    Icon(Icons.Outlined.FileDownload, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Impor")
                }
                TextButton(onClick = onGenerateAiPlaylist) {
                    Icon(Icons.Outlined.AutoAwesome, contentDescription = null, tint = palette.accent, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("AI Lokal", color = palette.accent, fontWeight = FontWeight.SemiBold)
                }
                Button(
                    onClick = onCreatePlaylist,
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(containerColor = palette.accent, contentColor = palette.onAccent),
                ) {
                    Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Buat Playlist", fontWeight = FontWeight.SemiBold)
                }
            }
        }

        LazyColumn(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            item(key = "liked-tile") {
                Surface(
                    color = palette.surfacePanel,
                    shape = RoundedCornerShape(RosavieRadii.card),
                    border = BorderStroke(1.dp, palette.outline),
                    modifier = Modifier.fillMaxWidth().clickable(onClick = onOpenLiked),
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Box(
                            modifier = Modifier
                                .size(52.dp)
                                .clip(RoundedCornerShape(RosavieRadii.thumbnail))
                                .background(palette.favorite),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(Icons.Default.Favorite, contentDescription = null, tint = RosavieColors.cloudCream)
                        }
                        Spacer(Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(strings.myFavorites, style = RosavieTypography.cardTitle, color = palette.textPrimary)
                            Text(strings.songsCount(likedCount), style = RosavieTypography.metadata, color = palette.textSecondary)
                        }
                    }
                }
            }

            items(playlists, key = { it.id }) { playlist ->
                Surface(
                    color = palette.surface,
                    shape = RoundedCornerShape(RosavieRadii.card),
                    border = BorderStroke(1.dp, palette.outline),
                    modifier = Modifier.fillMaxWidth().clickable { onSelectPlaylist(playlist.id) },
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        PlaylistCoverArtwork(
                            playlist = playlist,
                            modifier = Modifier.size(52.dp),
                            shape = RoundedCornerShape(RosavieRadii.thumbnail),
                            fallbackIconSize = 22.dp,
                        )
                        Spacer(Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(playlist.name, style = RosavieTypography.cardTitle, color = palette.textPrimary, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text(strings.songsCount(playlist.tracks.size), style = RosavieTypography.metadata, color = palette.textSecondary)
                        }
                        IconButton(onClick = { onDeletePlaylist(playlist) }) {
                            Icon(Icons.Default.DeleteOutline, contentDescription = "Hapus playlist", tint = palette.textSecondary)
                        }
                    }
                }
            }
        }
    }
}
