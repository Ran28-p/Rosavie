package com.blueskyran.rosavie

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.FolderOpen
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import java.nio.file.Path
import javax.swing.JFileChooser

internal val LocalOnExportTrack = compositionLocalOf<((MusicTrack) -> Unit)?> { null }

internal fun defaultExportDirectory(): Path {
    val home = System.getProperty("user.home") ?: "."
    return Path.of(home, "Music", "Rosavie")
}

@Composable
internal fun AudioExportDialog(
    track: MusicTrack,
    initialDirectory: Path,
    onDismiss: () -> Unit,
    onConfirm: (AudioExportFormat, Path) -> Unit,
) {
    var selectedFormat by remember { mutableStateOf(AudioExportFormat.MP3_320K) }
    var targetDirectory by remember { mutableStateOf(initialDirectory) }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            color = RosavieColors.surface,
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.dp, RosavieColors.outline),
            modifier = Modifier.width(460.dp),
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.Download, null, tint = RosavieColors.accent, modifier = Modifier.size(22.dp))
                    Spacer(Modifier.width(10.dp))
                    Text("Ekspor Audio", color = RosavieColors.text, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.height(10.dp))
                Text(
                    "${track.artist} — ${track.title}",
                    color = RosavieColors.text,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(Modifier.height(16.dp))
                Text("Pilih Format", color = RosavieColors.muted, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(8.dp))

                AudioExportFormat.entries.forEach { format ->
                    val selected = selectedFormat == format
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(if (selected) RosavieColors.raised else RosavieColors.background.copy(alpha = 0.4f))
                            .clickable { selectedFormat = format }
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        RadioButton(
                            selected = selected,
                            onClick = { selectedFormat = format },
                            colors = RadioButtonDefaults.colors(
                                selectedColor = RosavieColors.accent,
                                unselectedColor = RosavieColors.muted,
                            ),
                        )
                        Spacer(Modifier.width(8.dp))
                        Column {
                            Text(format.displayName, color = RosavieColors.text, fontSize = 13.sp, fontWeight = FontWeight.Medium)
                            val detail = when (format) {
                                AudioExportFormat.MP3_320K -> "CBR 320 kbps · Kompatibel luas (.mp3)"
                                AudioExportFormat.FLAC_16BIT -> "16-bit PCM dalam kontainer lossless (.flac)"
                                AudioExportFormat.FLAC_24BIT -> "24-bit PCM dalam kontainer lossless (.flac)"
                            }
                            Text(detail, color = RosavieColors.muted, fontSize = 11.sp)
                        }
                    }
                    Spacer(Modifier.height(6.dp))
                }

                if (selectedFormat != AudioExportFormat.MP3_320K) {
                    Spacer(Modifier.height(6.dp))
                    Surface(
                        color = RosavieColors.raised,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, RosavieColors.outline),
                    ) {
                        Row(modifier = Modifier.padding(10.dp), verticalAlignment = Alignment.Top) {
                            Icon(Icons.Outlined.Info, null, tint = RosavieColors.accent, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(8.dp))
                            Text(
                                "Sumber stream YouTube Music berformat lossy (AAC). Ekspor ke FLAC hanya mengonversi kontainer tanpa meningkatkan kualitas audio asli.",
                                color = RosavieColors.muted,
                                fontSize = 11.sp,
                                lineHeight = 15.sp,
                            )
                        }
                    }
                }

                Spacer(Modifier.height(14.dp))
                Text("Folder Tujuan", color = RosavieColors.muted, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(6.dp))
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                    Text(
                        targetDirectory.toAbsolutePath().toString(),
                        color = RosavieColors.text,
                        fontSize = 12.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(8.dp))
                            .background(RosavieColors.raised)
                            .padding(horizontal = 10.dp, vertical = 9.dp),
                    )
                    Spacer(Modifier.width(8.dp))
                    OutlinedButton(
                        onClick = {
                            val chooser = JFileChooser(targetDirectory.toFile()).apply {
                                fileSelectionMode = JFileChooser.DIRECTORIES_ONLY
                                dialogTitle = "Pilih Folder Ekspor Audio"
                            }
                            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                                chooser.selectedFile?.toPath()?.let { targetDirectory = it }
                            }
                        },
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, RosavieColors.outline),
                    ) {
                        Icon(Icons.Outlined.FolderOpen, null, tint = RosavieColors.text, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Ubah", color = RosavieColors.text, fontSize = 12.sp)
                    }
                }

                Spacer(Modifier.height(12.dp))
                Text(
                    "Catatan: Gunakan fitur ekspor hanya untuk penggunaan pribadi sesuai ketentuan layanan sumber stream.",
                    color = RosavieColors.muted,
                    fontSize = 11.sp,
                    lineHeight = 15.sp,
                )

                Spacer(Modifier.height(18.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    TextButton(onClick = onDismiss) {
                        Text("Batal", color = RosavieColors.muted, fontSize = 13.sp)
                    }
                    Spacer(Modifier.width(8.dp))
                    Button(
                        onClick = { onConfirm(selectedFormat, targetDirectory) },
                        shape = RoundedCornerShape(9.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = RosavieColors.accent,
                            contentColor = RosavieColors.background,
                        ),
                    ) {
                        Text("Mulai Ekspor", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    }
}
