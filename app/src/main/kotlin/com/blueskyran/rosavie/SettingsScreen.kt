package com.blueskyran.rosavie

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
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
    playbackSpeed: Double = 1.0,
    onPlaybackSpeedChange: (Double) -> Unit = {},
    sleepTimerLabel: String = "Nonaktif",
    onSleepTimerChange: (Int?) -> Unit = {},
    stopAfterCurrentTrack: Boolean = false,
    onStopAfterCurrentTrackChange: (Boolean) -> Unit = {},
    audioPreferences: AudioPreferences,
    audioStreamInfo: AudioStreamInfo?,
    audioEngine: AudioEngine?,
    integratedLufs: Double?,
    truePeakDbtp: Double?,
    loudnessAnalysisPending: Boolean,
    loudnessAnalysisError: String?,
    loudnessNormalizationApplied: Boolean,
    equalizerError: String?,
    onAudioPreferencesChange: (AudioPreferences) -> Unit,
    onAudioPreferencesCommit: (AudioPreferences) -> Unit,
    storageLocation: java.nio.file.Path,
    settingsMessage: String?,
    settingsError: String?,
    onExportBackup: () -> Unit,
    onImportBackup: () -> Unit,
    onClearHistory: () -> Unit,
    discordRpcEnabled: Boolean = true,
    onDiscordRpcEnabledChange: (Boolean) -> Unit = {},
    discordClientId: String = DiscordPresenceService.DEFAULT_CLIENT_ID,
    onDiscordClientIdChange: (String) -> Unit = {},
    globalHotkeysEnabled: Boolean = true,
    onGlobalHotkeysEnabledChange: (Boolean) -> Unit = {},
) {
    val theme = LocalRosavieTheme.current
    val palette = theme.palette
    val strings = theme.strings
    var selectedTab by remember { mutableStateOf(SettingsTab.APPEARANCE) }
    var confirmClearHistory by remember { mutableStateOf(false) }
    var autoStartEnabled by remember { mutableStateOf(false) }
    var showCustomizePanel by remember { mutableStateOf(true) }
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(scrollState)
            .padding(horizontal = 32.dp, vertical = 18.dp),
    ) {
        Text(strings.settingsTitle, style = RosavieTypography.sectionTitle.copy(fontSize = 30.sp), color = palette.textPrimary)
        Spacer(Modifier.height(16.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(SettingsTab.entries, key = SettingsTab::name) { tab ->
                SearchChip(tab.label, selectedTab == tab) { selectedTab = tab }
            }
        }
        Spacer(Modifier.height(20.dp))
        when (selectedTab) {
            SettingsTab.APPEARANCE -> {
                SettingsCard(strings.appearanceLanguageTitle, strings.appearanceLanguageDesc) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        AppLanguage.entries.forEach { lang ->
                            SearchChip(lang.label, theme.spec.language == lang.code) {
                                val next = theme.spec.copy(language = lang.code)
                                theme.onPreviewSpec(next)
                                theme.onCommitSpec(next)
                            }
                        }
                    }
                }
                SettingsCard(strings.appearanceUserNameTitle, theme.spec.userName) {
                    var nameInput by remember(theme.spec.userName) { mutableStateOf(theme.spec.userName) }
                    BasicTextField(
                        value = nameInput,
                        onValueChange = { nextName ->
                            nameInput = nextName
                            if (nextName.isNotBlank()) {
                                val updated = theme.spec.copy(userName = nextName)
                                theme.onPreviewSpec(updated)
                                theme.onCommitSpec(updated)
                            }
                        },
                        singleLine = true,
                        cursorBrush = SolidColor(palette.accent),
                        textStyle = TextStyle(color = palette.textPrimary, fontSize = 13.sp),
                        modifier = Modifier
                            .clip(RoundedCornerShape(RosavieRadii.nav))
                            .background(palette.surfaceInput)
                            .border(1.dp, palette.outline, RoundedCornerShape(RosavieRadii.nav))
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                    )
                }
                SettingsCard(strings.appearanceCustomizeTitle, strings.appearanceCustomizeDesc) {
                    Switch(checked = showCustomizePanel, onCheckedChange = { showCustomizePanel = it })
                }
                if (showCustomizePanel) {
                    Spacer(Modifier.height(4.dp))
                    CustomizePanel(
                        initialSpec = theme.spec,
                        storageLocation = storageLocation,
                        onPreviewSpec = theme.onPreviewSpec,
                        onCommitSpec = { committed ->
                            theme.onCommitSpec(committed)
                        },
                        onCancel = { showCustomizePanel = false },
                    )
                }
            }
            SettingsTab.PLAYER -> {
                AudioSettingsPanel(
                    preferences = audioPreferences,
                    streamInfo = audioStreamInfo,
                    audioEngine = audioEngine,
                    integratedLufs = integratedLufs,
                    truePeakDbtp = truePeakDbtp,
                    analysisPending = loudnessAnalysisPending,
                    analysisError = loudnessAnalysisError,
                    normalizationApplied = loudnessNormalizationApplied,
                    equalizerError = equalizerError,
                    onPreview = onAudioPreferencesChange,
                    onCommit = onAudioPreferencesCommit,
                )
            }
            SettingsTab.PLAYBACK -> {
                Text("Kecepatan pemutaran", color = RosavieColors.muted, fontSize = 12.sp)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    PlaybackPreferences.PLAYBACK_SPEEDS.forEach { speed ->
                        SearchChip(formatPlaybackSpeed(speed), playbackSpeed == speed) { onPlaybackSpeedChange(speed) }
                    }
                }
                SettingsCard("Timer tidur", "Status: $sleepTimerLabel") {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        listOf(null, 15, 30, 60).forEach { minutes ->
                            TextButton(onClick = { onSleepTimerChange(minutes) }) {
                                Text(if (minutes == null) "Off" else "${minutes}m")
                            }
                        }
                    }
                }
                SettingsCard("Berhenti setelah lagu ini", "Hentikan pemutaran saat lagu aktif selesai.") {
                    Switch(checked = stopAfterCurrentTrack, onCheckedChange = onStopAfterCurrentTrackChange)
                }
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
                SettingsCard(
                    "Pintasan media global (Windows)",
                    "Daftarkan tombol media Play/Pause, Next, Previous, dan Stop secara global.",
                ) {
                    Switch(
                        checked = globalHotkeysEnabled,
                        onCheckedChange = onGlobalHotkeysEnabledChange,
                    )
                }
                SettingsCard(
                    "Discord Rich Presence",
                    "Tampilkan lagu yang sedang diputar di profil Discord melalui IPC lokal.",
                ) {
                    Switch(
                        checked = discordRpcEnabled,
                        onCheckedChange = onDiscordRpcEnabledChange,
                    )
                }
                if (discordRpcEnabled) {
                    SettingsCard("Discord Application ID", "Kosongkan untuk memakai ID default Rosavie.") {
                        var clientIdInput by remember(discordClientId) { mutableStateOf(discordClientId) }
                        BasicTextField(
                            value = clientIdInput,
                            onValueChange = { nextId ->
                                clientIdInput = nextId
                                onDiscordClientIdChange(nextId)
                            },
                            singleLine = true,
                            cursorBrush = SolidColor(palette.accent),
                            textStyle = TextStyle(color = palette.textPrimary, fontSize = 13.sp),
                            modifier = Modifier
                                .clip(RoundedCornerShape(RosavieRadii.nav))
                                .background(palette.surfaceInput)
                                .border(1.dp, palette.outline, RoundedCornerShape(RosavieRadii.nav))
                                .padding(horizontal = 12.dp, vertical = 8.dp),
                        )
                    }
                }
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
                    SearchChip("Adaptif", islandWidth == 760) { onIslandWidthChange(760) }
                    SearchChip("Lebar", islandWidth == 880) { onIslandWidthChange(880) }
                }
                Text(
                    "Mode adaptif memperlebar dan meninggikan island saat baris lirik panjang. Resize manual tetap tersedia dari handle kanan bawah.",
                    color = RosavieColors.muted,
                    fontSize = 11.sp,
                )
                Text("Posisi", color = RosavieColors.muted, fontSize = 12.sp)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("CENTER" to "Tengah", "LEFT" to "Kiri", "RIGHT" to "Kanan").forEach { (value, label) ->
                        SearchChip(label, islandPosition == value) { onIslandPositionChange(value) }
                    }
                }
                SettingsCard("Lapisan", "Overlay selalu di atas jendela lain.")
            }
            SettingsTab.ABOUT -> {
                SettingsCard(RosavieBranding.DISPLAY_NAME, RosavieBranding.TAGLINE)
                SettingsCard("Versi", RosavieBranding.VERSION)
                SettingsCard("Pengembang", RosavieBranding.DEVELOPER)
                SettingsCard("Platform", "Windows Desktop")
                SettingsCard(
                    if (theme.spec.language == "id") "Runtime analisis audio" else "Audio analysis runtime",
                    if (theme.spec.language == "id") {
                        "FFmpeg LGPL v3. Sumber dan lisensi disertakan di aplikasi."
                    } else {
                        "FFmpeg LGPL v3. Source and license are included with the application."
                    },
                )
                SettingsCard("Data", "Pustaka tersimpan lokal di folder Rosavie.")
            }
        }
        settingsMessage?.let { Text(it, color = palette.accent, fontSize = 12.sp, modifier = Modifier.padding(top = 12.dp)) }
        settingsError?.let { Text(it, color = palette.error, fontSize = 12.sp, modifier = Modifier.padding(top = 12.dp)) }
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
    val palette = RosavieThemeTokens.colors
    Row(
        modifier = modifier.fillMaxWidth().padding(bottom = 10.dp).clip(RoundedCornerShape(RosavieRadii.card))
            .background(palette.surface)
            .border(1.dp, palette.outline, RoundedCornerShape(RosavieRadii.card))
            .padding(horizontal = 20.dp, vertical = 17.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, color = palette.textPrimary, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(4.dp))
            Text(detail, color = palette.textSecondary, fontSize = 13.sp)
        }
        if (trailing != null) {
            trailing()
        } else if (title == "Dynamic Island") {
            Icon(Icons.Default.Tune, null, tint = palette.accent, modifier = Modifier.size(20.dp))
        }
    }
}
