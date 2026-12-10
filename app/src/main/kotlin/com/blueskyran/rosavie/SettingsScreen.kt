package com.blueskyran.rosavie

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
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
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
internal fun SettingsScreen(
    modifier: Modifier,
    islandEnabled: Boolean,
    onIslandEnabledChange: (Boolean) -> Unit,
    islandLyricsVisible: Boolean,
    onIslandLyricsVisibleChange: (Boolean) -> Unit,
    islandWidth: Int,
    onIslandWidthChange: (Int) -> Unit,
    islandPosition: String,
    onIslandPositionChange: (String) -> Unit,
    lyricsSource: String,
    onLyricsSourceChange: (String) -> Unit,
    storageLocation: java.nio.file.Path,
    settingsMessage: String?,
    settingsError: String?,
    onExportBackup: () -> Unit,
    onImportBackup: () -> Unit,
    onClearHistory: () -> Unit,
    rovieVoiceEnabled: Boolean,
    onRovieVoiceEnabledChange: (Boolean) -> Unit,
    rovieVoiceState: RovieVoiceState,
    onRovieRetry: () -> Unit,
    onRovieCommand: (String) -> Unit,
) {
    var selectedTab by remember { mutableStateOf(SettingsTab.APPEARANCE) }
    var confirmClearHistory by remember { mutableStateOf(false) }
    var rovieCommand by remember { mutableStateOf("") }
    var rovieResult by remember { mutableStateOf<String?>(null) }
    var autoStartEnabled by remember { mutableStateOf(false) }

    Column(modifier = modifier.fillMaxWidth().padding(horizontal = 32.dp, vertical = 18.dp)) {
        Text("Pengaturan", fontSize = 30.sp, fontWeight = FontWeight.Bold, color = RosavieColors.text)
        Spacer(Modifier.height(16.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(SettingsTab.entries, key = SettingsTab::name) { tab ->
                SearchChip(tab.label, selectedTab == tab) { selectedTab = tab }
            }
        }
        Spacer(Modifier.height(20.dp))
        when (selectedTab) {
            SettingsTab.APPEARANCE -> {
                SettingsCard("Tema", "Blushing Sunset: plum gelap, blush rose, dan peach glow.")
                SettingsCard("Bahasa", "Bahasa antarmuka saat ini: Indonesia.")
            }
            SettingsTab.PLAYER -> {
                SettingsCard("Sumber audio", "YouTube Music melalui Innertube.")
                Text("Prioritas sumber lirik", color = RosavieColors.muted, fontSize = 12.sp)
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("BetterLyrics", "LyricsPlus").forEach { source ->
                        SearchChip(source, lyricsSource.equals(source, ignoreCase = true)) {
                            onLyricsSourceChange(source)
                        }
                    }
                }
                SettingsCard("Fallback", "LrcLib tetap dicoba bila penyedia prioritas tidak menemukan lirik.")
            }
            SettingsTab.LYRICS -> {
                SettingsCard("Prioritas sumber", "Pilih penyedia yang dicoba lebih dahulu.")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("BetterLyrics", "LyricsPlus").forEach { source ->
                        SearchChip(source, lyricsSource.equals(source, ignoreCase = true)) {
                            onLyricsSourceChange(source)
                        }
                    }
                }
                SettingsCard("Fallback", "LrcLib tetap dicoba bila penyedia prioritas tidak menemukan lirik.")
            }
            SettingsTab.CONTENT -> {
                SettingsCard("Wilayah", "Indonesia (ID) · Bahasa Indonesia (id)")
                SettingsCard("Video", "Hasil video diputar sebagai audio di pemutar Rosavie.")
            }
            SettingsTab.STORAGE -> {
                SettingsCard("Data koleksi", "Disimpan lokal dan dipertahankan setelah app ditutup.")
                Text(storageLocation.toString(), color = RosavieColors.muted, fontSize = 12.sp)
            }
            SettingsTab.PRIVACY -> {
                SettingsCard("Privasi", "Suka, riwayat, playlist, dan pengaturan disimpan lokal.")
                Button(onClick = { confirmClearHistory = true }) { Text("Hapus riwayat") }
            }
            SettingsTab.BACKUP -> {
                SettingsCard("Cadangan lokal", "Ekspor atau pulihkan playlist, suka, riwayat, statistik, dan pengaturan.")
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(onClick = onExportBackup) { Text("Ekspor") }
                    Button(onClick = onImportBackup) { Text("Pulihkan") }
                }
                SettingsCard("Sinkronisasi HP", "Belum tersedia: diperlukan aplikasi pendamping dan protokol yang kompatibel.")
            }
            SettingsTab.SYSTEM -> {
                SettingsCard("Platform", "Rosavie Desktop untuk Windows.")
                SettingsCard("Pembaruan", "Pembaruan dilakukan melalui installer MSI.")
                SettingsCard("Mulai bersama Windows", "Tambahkan atau hapus Rosavie dari startup Windows.") {
                    Switch(
                        checked = autoStartEnabled,
                        onCheckedChange = {
                            autoStartEnabled = it
                            WindowsDesktopIntegration.setAutoStart(it)
                        },
                    )
                }
                SettingsCard("Tray Windows", "Ikon tray tersedia untuk membuka atau menutup aplikasi.")
            }
            SettingsTab.DYNAMIC_ISLAND -> {
                SettingsCard("Dynamic Island", "Tampilkan pemutar mini di atas jendela lain.") {
                    Switch(checked = islandEnabled, onCheckedChange = onIslandEnabledChange)
                }
                SettingsCard("Mode lirik expanded", "Aktifkan untuk menampilkan 5 baris lirik. Mode compact menampilkan 2 baris.") {
                    Switch(checked = islandLyricsVisible, onCheckedChange = onIslandLyricsVisibleChange)
                }
                Text("Ukuran", color = RosavieColors.muted, fontSize = 12.sp)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SearchChip("Compact", islandWidth == 760) { onIslandWidthChange(760) }
                    SearchChip("Lebar", islandWidth == 880) { onIslandWidthChange(880) }
                }
                Text("Posisi", color = RosavieColors.muted, fontSize = 12.sp)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("CENTER" to "Tengah", "LEFT" to "Kiri", "RIGHT" to "Kanan").forEach { (value, label) ->
                        SearchChip(label, islandPosition == value) { onIslandPositionChange(value) }
                    }
                }
                SettingsCard("Lapisan", "Overlay selalu di atas jendela lain.")
            }
            SettingsTab.ROVIE -> {
                SettingsCard("Rovie", "Asisten suara modular untuk kontrol pemutar.")
                SettingsCard("Status", "Wake phrase lokal “Hey Rovie” melalui Whisper. Perintah hanya diproses setelah wake phrase. Rovie hanya memahami bahasa Inggris: play, pause, next, previous, now playing. Balasan diucapkan dengan suara perempuan Inggris Windows.")
                SettingsCard("Privasi", "Audio diproses lokal dan tidak dikirim. Model Whisper sekitar 57 MiB diunduh saat Rovie diaktifkan.")
                SettingsCard("Aktivasi suara", "Rovie nonaktif secara default. Aktifkan mikrofon untuk mendengar Hey Rovie.") {
                    Switch(
                        checked = rovieVoiceEnabled,
                        onCheckedChange = onRovieVoiceEnabledChange,
                    )
                }
                val indicatorColor = when (rovieVoiceState.phase) {
                    RovieVoicePhase.ERROR -> Color(0xFFFF9A8B)
                    RovieVoicePhase.SPEAKING -> RosavieColors.accent
                    else -> if (rovieVoiceState.microphoneActive) {
                        Color(0xFF79D4A5)
                    } else {
                        RosavieColors.muted
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp))
                        .background(RosavieColors.raised).padding(14.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(
                        Modifier.size(10.dp).clip(CircleShape).background(indicatorColor),
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "${if (rovieVoiceState.microphoneActive) "Mikrofon aktif" else "Mikrofon nonaktif"} · ${rovieVoiceState.phase.label}",
                            color = RosavieColors.text,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 13.sp,
                        )
                        Text(rovieVoiceState.message, color = RosavieColors.muted, fontSize = 12.sp)
                        rovieVoiceState.lastHeard?.let { heard ->
                            Text(
                                "Terakhir didengar: \"$heard\"",
                                color = RosavieColors.accent,
                                fontSize = 12.sp,
                                modifier = Modifier.padding(top = 4.dp),
                            )
                        }
                    }
                    if (rovieVoiceState.phase == RovieVoicePhase.ERROR) {
                        TextButton(onClick = onRovieRetry) { Text("Coba lagi") }
                    }
                }
                Text("Uji manual (opsional; suara tidak memerlukan tombol)", color = RosavieColors.muted, fontSize = 12.sp)
                Spacer(Modifier.height(6.dp))
                BasicTextField(
                    value = rovieCommand,
                    onValueChange = { rovieCommand = it },
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp))
                        .background(RosavieColors.raised)
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    singleLine = true,
                    textStyle = androidx.compose.ui.text.TextStyle(color = RosavieColors.text, fontSize = 14.sp),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Go),
                    keyboardActions = KeyboardActions(onGo = {
                        val command = RovieCommandParser.parse(rovieCommand)
                        if (command == RovieCommand.UNKNOWN) {
                            rovieResult = "Perintah tidak dikenali."
                        } else {
                            onRovieCommand(rovieCommand)
                            rovieResult = "Perintah dijalankan."
                        }
                    }),
                )
                Spacer(Modifier.height(8.dp))
                Button(onClick = {
                    val command = RovieCommandParser.parse(rovieCommand)
                    if (command == RovieCommand.UNKNOWN) {
                        rovieResult = "Perintah tidak dikenali."
                    } else {
                        onRovieCommand(rovieCommand)
                        rovieResult = "Perintah dijalankan."
                    }
                }) { Text("Jalankan perintah") }
                rovieResult?.let {
                    Text(it, color = RosavieColors.accent, fontSize = 12.sp, modifier = Modifier.padding(top = 8.dp))
                }
            }
            SettingsTab.ABOUT -> {
                SettingsCard(RosavieBranding.DISPLAY_NAME, RosavieBranding.TAGLINE)
                SettingsCard("Versi", "1.9.7")
                SettingsCard("Pengembang", RosavieBranding.DEVELOPER)
                SettingsCard("Platform", "Windows Desktop")
                SettingsCard("Data", "Pustaka tersimpan lokal di folder Rosavie.")
            }
        }
        settingsMessage?.let { Text(it, color = RosavieColors.accent, fontSize = 12.sp, modifier = Modifier.padding(top = 12.dp)) }
        settingsError?.let { Text(it, color = Color(0xFFFF9A8B), fontSize = 12.sp, modifier = Modifier.padding(top = 12.dp)) }
    }
    if (confirmClearHistory) {
        AlertDialog(
            onDismissRequest = { confirmClearHistory = false },
            title = { Text("Hapus riwayat?") },
            text = { Text("Riwayat dan statistik pemutaran akan dihapus dari perangkat ini.") },
            confirmButton = {
                TextButton(onClick = {
                    onClearHistory()
                    confirmClearHistory = false
                }) { Text("Hapus") }
            },
            dismissButton = {
                TextButton(onClick = { confirmClearHistory = false }) { Text("Batal") }
            },
        )
    }
}

@Composable
internal fun SettingsCard(
    title: String,
    detail: String,
    modifier: Modifier = Modifier,
    trailing: (@Composable () -> Unit)? = null,
) {
    Row(
        modifier = modifier.fillMaxWidth().padding(bottom = 10.dp).clip(RoundedCornerShape(16.dp))
            .background(RosavieColors.surface).padding(horizontal = 20.dp, vertical = 17.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, color = RosavieColors.text, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(4.dp))
            Text(detail, color = RosavieColors.muted, fontSize = 13.sp)
        }
        if (trailing != null) {
            trailing()
        } else if (title == "Dynamic Island") {
            Icon(Icons.Default.Tune, null, tint = RosavieColors.accent, modifier = Modifier.size(20.dp))
        }
    }
}
