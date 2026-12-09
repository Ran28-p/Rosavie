package com.blueskyran.rosavie

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
internal fun QueueDrawer(
    state: PlaybackState,
    onClose: () -> Unit,
    onPlayAt: (Int) -> Unit,
    onMoveItem: (fromIndex: Int, toIndex: Int) -> Unit,
    onRemoveItem: (index: Int) -> Unit,
    onClearUpcoming: () -> Unit,
) {
    val upcomingStart = (state.currentIndex + 1).coerceAtLeast(0)
    val upcoming = if (upcomingStart in state.queue.indices) {
        state.queue.subList(upcomingStart, state.queue.size)
    } else {
        emptyList()
    }
    Surface(
        color = RosavieColors.sidebar,
        border = BorderStroke(1.dp, RosavieColors.outline),
        modifier = Modifier.width(340.dp).fillMaxHeight(),
    ) {
        Column(modifier = Modifier.fillMaxSize().padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text("Antrean", color = RosavieColors.text, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (upcoming.isNotEmpty()) {
                        TextButton(onClick = onClearUpcoming) {
                            Text("Bersihkan Antrean", color = RosavieColors.accent, fontSize = 11.sp)
                        }
                    }
                    IconButton(onClick = onClose, modifier = Modifier.size(30.dp)) {
                        Icon(Icons.Default.Close, "Tutup antrean", tint = RosavieColors.muted, modifier = Modifier.size(17.dp))
                    }
                }
            }
            Spacer(Modifier.height(14.dp))
            Text("Sedang diputar", color = RosavieColors.muted, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(8.dp))
            val currentTrack = state.current
            if (currentTrack == null) {
                Text("Belum ada lagu diputar.", color = RosavieColors.muted, fontSize = 13.sp)
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp))
                        .background(RosavieColors.raised)
                        .padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    TrackArtwork(currentTrack.thumbnailUrl, Modifier.size(42.dp), RoundedCornerShape(8.dp))
                    Spacer(Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(currentTrack.title, color = RosavieColors.accent, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        Text(currentTrack.artist, color = RosavieColors.muted, fontSize = 11.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                }
            }
            Spacer(Modifier.height(18.dp))
            Text("Berikutnya dalam antrean", color = RosavieColors.muted, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(8.dp))
            if (upcoming.isEmpty()) {
                Text("Antrean berikutnya kosong.", color = RosavieColors.muted, fontSize = 13.sp)
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(4.dp), modifier = Modifier.weight(1f)) {
                    itemsIndexed(upcoming, key = { offset, track -> "q-${upcomingStart + offset}-${track.videoId}" }) { offset, track ->
                        val queueIndex = upcomingStart + offset
                        Row(
                            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(9.dp))
                                .clickable { onPlayAt(queueIndex) }
                                .padding(horizontal = 8.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            TrackArtwork(track.thumbnailUrl, Modifier.size(36.dp), RoundedCornerShape(7.dp))
                            Spacer(Modifier.width(10.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(track.title, color = RosavieColors.text, fontSize = 12.sp, fontWeight = FontWeight.Medium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                Text(track.artist, color = RosavieColors.muted, fontSize = 10.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                            IconButton(
                                onClick = { onMoveItem(queueIndex, queueIndex - 1) },
                                enabled = offset > 0,
                                modifier = Modifier.size(26.dp),
                            ) {
                                Icon(
                                    Icons.Default.KeyboardArrowUp,
                                    "Majukan urutan",
                                    tint = if (offset > 0) RosavieColors.muted else RosavieColors.outline,
                                    modifier = Modifier.size(16.dp),
                                )
                            }
                            IconButton(
                                onClick = { onMoveItem(queueIndex, queueIndex + 1) },
                                enabled = offset < upcoming.lastIndex,
                                modifier = Modifier.size(26.dp),
                            ) {
                                Icon(
                                    Icons.Default.KeyboardArrowDown,
                                    "Mundurkan urutan",
                                    tint = if (offset < upcoming.lastIndex) RosavieColors.muted else RosavieColors.outline,
                                    modifier = Modifier.size(16.dp),
                                )
                            }
                            IconButton(onClick = { onRemoveItem(queueIndex) }, modifier = Modifier.size(26.dp)) {
                                Icon(Icons.Default.Close, "Hapus dari antrean", tint = RosavieColors.muted, modifier = Modifier.size(15.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}
