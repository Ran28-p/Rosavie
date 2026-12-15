package com.blueskyran.rosavie

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
internal fun InputField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        Text(label, color = RosavieColors.muted, fontSize = 11.sp, fontWeight = FontWeight.Medium)
        Spacer(Modifier.height(5.dp))
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(9.dp)).background(RosavieColors.raised).padding(horizontal = 12.dp, vertical = 10.dp),
            textStyle = androidx.compose.ui.text.TextStyle(color = RosavieColors.text, fontSize = 12.sp),
            decorationBox = { inner ->
                Box {
                    if (value.isEmpty()) Text(placeholder, color = RosavieColors.muted, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    inner()
                }
            },
        )
    }
}

@Composable
internal fun ActionButton(label: String, disabled: Boolean, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        enabled = !disabled,
        shape = RoundedCornerShape(9.dp),
        colors = ButtonDefaults.buttonColors(containerColor = RosavieColors.accent, contentColor = RosavieColors.background),
    ) {
        Text(label, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
internal fun SearchChip(label: String, selected: Boolean, onClick: (() -> Unit)? = null) {
    Surface(
        color = if (selected) RosavieColors.raised else RosavieColors.surface,
        shape = RoundedCornerShape(9.dp),
        border = BorderStroke(1.dp, if (selected) RosavieColors.accent else RosavieColors.outline),
        modifier = Modifier.then(if (onClick == null) Modifier else Modifier.clickable(onClick = onClick)),
    ) {
        Text(
            label,
            color = if (selected) RosavieColors.text else RosavieColors.muted,
            modifier = Modifier.padding(horizontal = 15.dp, vertical = 9.dp),
            fontSize = 13.sp,
            maxLines = 1,
            softWrap = false,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
internal fun TrackRow(
    track: MusicTrack,
    isLiked: Boolean,
    playlists: List<LocalMusicPlaylist>,
    onClick: () -> Unit,
    onToggleLiked: () -> Unit,
    onAddToQueue: () -> Unit,
    onToggleTrackInPlaylist: (String, MusicTrack) -> Unit,
    onCreateNewPlaylistWithTrack: (MusicTrack) -> Unit,
    showActions: Boolean = true,
    selectionMode: Boolean = false,
    selected: Boolean = false,
    onToggleSelect: () -> Unit = {},
    onPlayNext: () -> Unit = {},
) {
    Row(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp))
            .background(if (selectionMode && selected) RosavieColors.raised.copy(alpha = 0.65f) else Color.Transparent)
            .clickable(onClick = if (selectionMode) onToggleSelect else onClick)
            .padding(horizontal = 9.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (selectionMode) {
            Checkbox(
                checked = selected,
                onCheckedChange = { onToggleSelect() },
                colors = CheckboxDefaults.colors(
                    checkedColor = RosavieColors.accent,
                    uncheckedColor = RosavieColors.muted,
                    checkmarkColor = RosavieColors.background,
                ),
                modifier = Modifier.size(32.dp),
            )
            Spacer(Modifier.width(6.dp))
        }
        TrackArtwork(track.thumbnailUrl, Modifier.size(42.dp), RoundedCornerShape(8.dp))
        Spacer(Modifier.width(13.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(track.title, color = RosavieColors.text, fontSize = 14.sp, fontWeight = FontWeight.Medium, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Spacer(Modifier.height(3.dp))
            Text(track.artist, color = RosavieColors.muted, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
        if (showActions) {
            IconButton(onClick = onAddToQueue, modifier = Modifier.size(34.dp)) {
                Icon(Icons.Default.Add, "Tambahkan ke antrean", tint = RosavieColors.muted, modifier = Modifier.size(18.dp))
            }
            IconButton(onClick = onToggleLiked, modifier = Modifier.size(34.dp)) {
                Icon(
                    if (isLiked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    if (isLiked) "Hapus dari disukai" else "Sukai",
                    tint = if (isLiked) RosavieColors.accent else RosavieColors.muted,
                    modifier = Modifier.size(18.dp),
                )
            }
            AddToPlaylistButton(
                track = track,
                playlists = playlists,
                onPlayNext = onPlayNext,
                onAddToQueue = onAddToQueue,
                onToggleTrackInPlaylist = onToggleTrackInPlaylist,
                onCreateNewPlaylistWithTrack = onCreateNewPlaylistWithTrack,
            )
        }
        Text(track.durationSeconds?.let(::formatDuration) ?: "—", color = RosavieColors.muted, fontSize = 12.sp)
    }
}

@Composable
internal fun SearchResultRow(result: MusicSearchResult, onClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).clickable(onClick = onClick).padding(horizontal = 9.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        TrackArtwork(
            result.thumbnailUrl,
            Modifier.size(48.dp),
            if (result.category == MusicSearchCategory.ARTISTS) CircleShape else RoundedCornerShape(8.dp),
        )
        Spacer(Modifier.width(13.dp))
        Column(Modifier.weight(1f)) {
            Text(result.title, color = RosavieColors.text, fontSize = 14.sp, fontWeight = FontWeight.Medium, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Spacer(Modifier.height(3.dp))
            Text(result.subtitle, color = RosavieColors.muted, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
        Text("Lihat lagu", color = RosavieColors.accent, fontSize = 12.sp)
        Icon(Icons.Default.PlayArrow, null, tint = RosavieColors.accent, modifier = Modifier.padding(start = 5.dp).size(18.dp))
    }
}
