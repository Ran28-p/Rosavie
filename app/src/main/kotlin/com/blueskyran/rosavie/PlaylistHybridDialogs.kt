package com.blueskyran.rosavie

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.awt.Toolkit
import java.awt.datatransfer.StringSelection

@Composable
internal fun AiPlaylistGeneratorDialog(
    state: SessionLibraryState,
    onDismiss: () -> Unit,
    onPlayPreview: (List<MusicTrack>) -> Unit,
    onSavePlaylist: (name: String, description: String, tracks: List<MusicTrack>) -> Unit,
) {
    var intent by remember { mutableStateOf(RecommendationIntent.MIX) }
    val artists = remember(state) { RecommendationEngine.availableArtists(state, 12) }
    var targetArtist by remember(artists) { mutableStateOf(artists.firstOrNull().orEmpty()) }
    var excludedIds by remember(intent, targetArtist) { mutableStateOf<Set<String>>(emptySet()) }
    val preview = remember(state, intent, targetArtist, excludedIds) {
        RecommendationEngine.generatePlaylistPreview(
            state,
            RecommendationRequest(intent, if (intent == RecommendationIntent.ARTIST) targetArtist else null, FreeTierLimits.RECOMMENDATION_DEFAULT_SIZE, excludedIds),
        )
    }
    var name by remember(preview.suggestedName) { mutableStateOf(preview.suggestedName) }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = RosavieColors.surface,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(Icons.Outlined.AutoAwesome, null, tint = RosavieColors.accent, modifier = Modifier.size(20.dp))
                Text("Buat Playlist AI (Lokal)", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = RosavieColors.text)
            }
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.width(460.dp)) {
                Text("Gratis & offline dari pustaka lokal. Tanpa API key.", color = RosavieColors.muted, fontSize = 11.sp)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(RecommendationIntent.entries) { c -> SearchChip(c.label, intent == c) { intent = c } }
                }
                if (intent == RecommendationIntent.ARTIST && artists.isNotEmpty()) {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(artists) { a -> SearchChip(a, targetArtist == a) { targetArtist = a } }
                    }
                }
                OutlinedTextField(name, { name = it }, label = { Text("Nama playlist") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                if (preview.items.isEmpty()) {
                    Text("Belum ada lagu yang cocok.", color = RosavieColors.muted, fontSize = 12.sp)
                } else {
                    Text("${preview.items.size} lagu • ${preview.description}", color = RosavieColors.muted, fontSize = 11.sp)
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth().heightIn(max = 220.dp)) {
                        itemsIndexed(preview.items, key = { _, it -> it.track.videoId }) { i, item ->
                            Surface(color = RosavieColors.raised.copy(alpha = 0.6f), shape = RoundedCornerShape(9.dp), border = BorderStroke(1.dp, RosavieColors.outline), modifier = Modifier.fillMaxWidth()) {
                                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(8.dp)) {
                                    Column(Modifier.weight(1f)) {
                                        Text("${i + 1}. ${item.track.title}", color = RosavieColors.text, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                        Text("${item.track.artist} • ${item.reasons.joinToString(", ")}", color = RosavieColors.muted, fontSize = 10.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    }
                                    IconButton({ excludedIds = excludedIds + item.track.videoId }, Modifier.size(28.dp)) {
                                        Icon(Icons.Default.Close, "Hapus", tint = RosavieColors.muted, modifier = Modifier.size(15.dp))
                                    }
                                }
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (excludedIds.isNotEmpty()) TextButton({ excludedIds = emptySet() }) { Text("Pulihkan") }
                TextButton({ onPlayPreview(preview.tracks); onDismiss() }, enabled = preview.tracks.isNotEmpty()) { Text("Putar") }
                Button({ onSavePlaylist(name.trim().ifBlank { preview.suggestedName }, preview.description, preview.tracks); onDismiss() }, enabled = preview.tracks.isNotEmpty() && name.isNotBlank()) { Text("Simpan") }
            }
        },
        dismissButton = { TextButton(onDismiss) { Text("Tutup") } },
    )
}


@Composable
internal fun PlaylistShareExportDialog(
    playlist: LocalMusicPlaylist,
    onDismiss: () -> Unit,
) {
    val payload = remember(playlist) { PlaylistShareCodec.export(playlist) }
    var copied by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = RosavieColors.surface,
        title = { Text("Bagikan Playlist (Offline)", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = RosavieColors.text) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.width(440.dp)) {
                Text(
                    "Hanya metadata playlist dan ID lagu yang diekspor. Riwayat putar, token akun, dan path lokal tidak disertakan.",
                    color = RosavieColors.muted,
                    fontSize = 11.sp,
                )
                OutlinedTextField(
                    value = payload,
                    onValueChange = {},
                    readOnly = true,
                    maxLines = 8,
                    modifier = Modifier.fillMaxWidth(),
                )
                if (copied) Text("Kode playlist disalin ke clipboard.", color = RosavieColors.accent, fontSize = 11.sp)
            }
        },
        confirmButton = {
            Button(onClick = {
                runCatching {
                    Toolkit.getDefaultToolkit().systemClipboard.setContents(StringSelection(payload), null)
                    copied = true
                }
            }) {
                Icon(Icons.Default.ContentCopy, null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(6.dp))
                Text("Salin Kode")
            }
        },
        dismissButton = { TextButton(onDismiss) { Text("Tutup") } },
    )
}

@Composable
internal fun PlaylistShareImportDialog(
    onDismiss: () -> Unit,
    onImportConfirmed: (SharedPlaylistPayload) -> Unit,
) {
    var raw by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    var preview by remember { mutableStateOf<SharedPlaylistPayload?>(null) }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = RosavieColors.surface,
        title = { Text("Impor Playlist Rosavie", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = RosavieColors.text) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.width(440.dp)) {
                Text("Tempel JSON playlist Rosavie. Data divalidasi sebelum disimpan lokal.", color = RosavieColors.muted, fontSize = 11.sp)
                OutlinedTextField(
                    value = raw,
                    onValueChange = { raw = it; error = null; preview = null },
                    label = { Text("Kode / JSON playlist") },
                    maxLines = 6,
                    modifier = Modifier.fillMaxWidth(),
                )
                error?.let { Text(it, color = RosavieThemeTokens.colors.error, fontSize = 11.sp) }
                preview?.let { valid ->
                    Surface(color = RosavieColors.raised, shape = RoundedCornerShape(9.dp), modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(10.dp)) {
                            Text(valid.name, color = RosavieColors.text, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                            Text("${valid.tracks.size} lagu valid siap diimpor.", color = RosavieColors.muted, fontSize = 11.sp)
                        }
                    }
                }
            }
        },
        confirmButton = {
            val valid = preview
            if (valid != null) {
                Button(onClick = { onImportConfirmed(valid); onDismiss() }) { Text("Simpan Lokal") }
            } else {
                Button(onClick = {
                    when (val outcome = PlaylistShareCodec.import(raw)) {
                        is PlaylistShareImportOutcome.Valid -> { preview = outcome.payload; error = null }
                        is PlaylistShareImportOutcome.Invalid -> { error = outcome.message; preview = null }
                    }
                }, enabled = raw.isNotBlank()) { Text("Validasi") }
            }
        },
        dismissButton = { TextButton(onDismiss) { Text("Batal") } },
    )
}
