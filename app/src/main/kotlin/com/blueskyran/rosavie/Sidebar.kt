package com.blueskyran.rosavie

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.QueueMusic
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
internal fun Sidebar(
    selected: AppPage,
    playlists: List<LocalMusicPlaylist>,
    selectedPlaylistId: String?,
    onSelect: (AppPage) -> Unit,
    onCreatePlaylist: () -> Unit,
    onSelectPlaylist: (String) -> Unit,
) {
    Column(
        modifier = Modifier.width(232.dp).fillMaxHeight().background(RosavieColors.sidebar).padding(18.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 10.dp, bottom = 38.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                "R.O.S.A.V.I.E",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = RosavieColors.text,
                letterSpacing = 1.5.sp,
            )
            Spacer(Modifier.height(4.dp))
            Text(
                RosavieBranding.TAGLINE,
                fontSize = 10.sp,
                color = RosavieColors.muted,
                letterSpacing = 0.3.sp,
            )
        }

        listOf(AppPage.HOME).forEach { item ->
            NavigationItem(item, selected == item || selected == AppPage.EXPLORE, iconFor(item)) { onSelect(item) }
        }
        Spacer(Modifier.height(22.dp))
        Row(
            modifier = Modifier.fillMaxWidth().padding(start = 8.dp, end = 2.dp, bottom = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text("KOLEKSI", color = RosavieColors.muted, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
            IconButton(onClick = onCreatePlaylist, modifier = Modifier.size(24.dp)) {
                Icon(Icons.Default.Add, "Buat Playlist", tint = RosavieColors.muted, modifier = Modifier.size(16.dp))
            }
        }
        listOf(AppPage.LIBRARY, AppPage.LIKED, AppPage.HISTORY, AppPage.DOWNLOADS).forEach { item ->
            NavigationItem(item, selected == item, iconFor(item)) { onSelect(item) }
        }

        Spacer(Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp))
                .background(RosavieColors.raised)
                .clickable(onClick = onCreatePlaylist)
                .padding(horizontal = 10.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(Icons.Default.Add, null, tint = RosavieColors.accent, modifier = Modifier.size(17.dp))
            Spacer(Modifier.width(10.dp))
            Text("Buat Playlist", color = RosavieColors.text, fontSize = 13.sp, fontWeight = FontWeight.Medium)
        }
        Spacer(Modifier.height(8.dp))
        LazyColumn(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            items(playlists, key = { it.id }) { playlist ->
                val isSelected = selected == AppPage.PLAYLIST_DETAIL && selectedPlaylistId == playlist.id
                Row(
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp))
                        .background(if (isSelected) RosavieColors.raised else RosavieColors.sidebar)
                        .clickable { onSelectPlaylist(playlist.id) }
                        .padding(horizontal = 8.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    PlaylistCoverArtwork(
                        playlist = playlist,
                        modifier = Modifier.size(30.dp),
                        shape = RoundedCornerShape(6.dp),
                        fallbackIconSize = 15.dp,
                    )
                    Spacer(Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            playlist.name,
                            color = if (isSelected) RosavieColors.text else RosavieColors.muted,
                            fontSize = 13.sp,
                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                            "${playlist.tracks.size} lagu",
                            color = RosavieColors.muted.copy(alpha = 0.7f),
                            fontSize = 10.sp,
                            maxLines = 1,
                        )
                    }
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        NavigationItem(AppPage.STATS, selected == AppPage.STATS, iconFor(AppPage.STATS)) { onSelect(AppPage.STATS) }
        NavigationItem(AppPage.SETTINGS, selected == AppPage.SETTINGS, iconFor(AppPage.SETTINGS)) { onSelect(AppPage.SETTINGS) }
    }
}

@Composable
private fun NavigationItem(
    page: AppPage,
    selected: Boolean,
    icon: ImageVector,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp).clip(RoundedCornerShape(10.dp))
            .background(if (selected) RosavieColors.raised else RosavieColors.sidebar)
            .clickable(onClick = onClick).padding(horizontal = 10.dp, vertical = 11.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(icon, null, tint = if (selected) RosavieColors.accent else RosavieColors.muted, modifier = Modifier.size(19.dp))
        Spacer(Modifier.width(12.dp))
        Text(
            page.label,
            color = if (selected) RosavieColors.text else RosavieColors.muted,
            fontSize = 14.sp,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
        )
    }
}

private fun iconFor(page: AppPage): ImageVector = when (page) {
    AppPage.HOME -> Icons.Default.Home
    AppPage.EXPLORE -> Icons.Default.Search
    AppPage.LIBRARY -> Icons.Default.LibraryMusic
    AppPage.LIKED -> Icons.Default.FavoriteBorder
    AppPage.HISTORY -> Icons.Default.History
    AppPage.DOWNLOADS -> Icons.Default.Download
    AppPage.PLAYLIST_DETAIL -> Icons.AutoMirrored.Filled.QueueMusic
    AppPage.STATS -> Icons.Default.BarChart
    AppPage.NOW_PLAYING -> Icons.Default.MusicNote
    AppPage.SETTINGS -> Icons.Default.Settings
}
