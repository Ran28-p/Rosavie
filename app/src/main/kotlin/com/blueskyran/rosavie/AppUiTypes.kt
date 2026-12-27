package com.blueskyran.rosavie

/** Navigation destinations owned by the desktop UI. */
internal enum class AppPage(val label: String) {
    HOME("Beranda"),
    EXPLORE("Jelajahi"),
    LIBRARY("Pustaka"),
    PLAYLISTS("Playlist"),
    LIKED("Disukai"),
    HISTORY("Terakhir diputar"),
    DOWNLOADS("Unduhan"),
    PLAYLIST_DETAIL("Playlist"),
    MIX_DETAIL("Mix Songs"),
    STATS("Statistik"),
    MONTHLY_WRAPPED("Monthly Wrapped"),
    NOW_PLAYING("Now Playing"),
    SETTINGS("Pengaturan"),
}

/** Dialog state passed between playlist actions and the playlist editor UI. */
internal sealed interface PlaylistDialogState {
    data class Create(val initialTrack: MusicTrack? = null) : PlaylistDialogState
    data class Edit(val playlist: LocalMusicPlaylist) : PlaylistDialogState
}

/** Settings categories displayed by the settings screen. */
internal enum class SettingsTab(val label: String) {
    APPEARANCE("Tampilan"),
    PLAYER("Audio Settings"),
    PLAYBACK("Pemutaran"),
    LYRICS("Lirik"),
    CONTENT("Konten"),
    STORAGE("Penyimpanan"),
    PRIVACY("Privasi"),
    BACKUP("Cadangan"),
    SYSTEM("Sistem"),
    DYNAMIC_ISLAND("Dynamic Island"),
    ABOUT("Tentang"),
}
