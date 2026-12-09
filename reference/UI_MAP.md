# Peta UI -> source (golden image dari app terpasang 1.9.7)

Screenshot di `reference/golden/` adalah acuan visual untuk restore. Kolom "Source" dicocokkan dengan string UI yang ada di hasil dekompilasi (observed). Pembagian tanggung jawab antar file adalah dugaan.

| Golden | Layar | Source (observed lewat string) |
|---|---|---|
| 01 | Beranda ("Selamat pagi", rak Song mixes, Today's Indonesian Hits, "Muat lebih banyak") | `Screens.kt`, `Shelves.kt` (gaya rak) |
| 02 | Jelajahi (Rilis baru, Suasana dan genre) | `Screens.kt` |
| 03 | Pustaka (tab Playlist/Lagu/Album/Artis/Unduhan, Impor playlist, Playlist baru) | `LibraryScreen.kt`, `Extras.kt` (Impor playlist) |
| 04-06 | Disukai, Terakhir diputar, Unduhan (tombol Putar/Acak/Poster) | `DetailScreens.kt`, `poster/PosterEntry.kt` |
| 10 | Pengaturan > Tampilan | `SettingsScreen.kt`, `Shelves.kt`, `Streak.kt` |
| 11 | Pengaturan > Pemutar | `SettingsScreen.kt`, `SoundSettings.kt` |
| 12 | Pengaturan > Lirik | `SettingsScreen.kt`, `Lyrics.kt` |
| 13 | Pengaturan > Konten | `SettingsScreen.kt` |
| 14 | Pengaturan > Penyimpanan | `SettingsExtra.kt` |
| 15 | Pengaturan > Privasi | `SettingsScreen.kt`, `SettingsExtra.kt` |
| 16 | Pengaturan > Cadangan (Sinkron dengan HP, Ekspor, Impor) | `sync/SyncSession.kt`, `sync/SyncDialog.kt`, `Backup*` |
| 17 | Pengaturan > Sistem | `SystemSettings.kt`, `SystemKeys.kt`, `TrayIntegration.kt`, `TaskbarThumbs*.kt`, `SystemAutostart.kt` |
| 18 | Pengaturan > Dynamic Island | `island/IslandSettings.kt`, `island/IslandUi.kt` |

`About.kt` ikut memuat hampir semua string UI di atas. Dugaan: file itu juga berisi indeks/daftar teks pengaturan, bukan hanya layar Tentang. Periksa isinya sebelum menulis ulang layar Tentang.

## Fakta dari screenshot yang memengaruhi restore
- Sumber lirik tertulis di UI: BetterLyrics, LyricsPlus, LrcLib, Unison, KuGou, lalu cadangan dari YouTube Music. Parameter yang dikirim: judul, nama artis, durasi lagu. Rinci URL ada di `ANALYSIS.md`.
- "Sinkron dengan HP" lewat kode QR menyiratkan ada aplikasi Auralys versi HP. Protokolnya ada di `sync/` (`SyncWire`, `SyncNet`, `SyncMerge`). Kalau aplikasi HP ikut dirawat, protokol ini harus tetap kompatibel.
- Browse YouTube Music (Beranda, Jelajahi) jalan. Pemutaran: lihat pembaruan di bawah (terbukti berjalan).
- Folder unduhan bawaan `%USERPROFILE%\Music\Auralys`; data app di `%APPDATA%\Auralys`.
- Ukuran jendela berbeda antar screenshot (golden 10 vs screenshot jendela sempit): UI responsif, ada mode skala 80-120%.

## Pembaruan: screenshot 20-28 (lagu sedang diputar)
Observed dari gambar: ikon pause tampil, progres bergerak (bagian yang sudah lewat berbentuk gelombang), lirik tersinkron per kata, antrean terisi. Jadi per 2026-12-04 stream YouTube Music dan lirik **masih berfungsi** di app terpasang. Putaran suara sendiri tidak bisa dibuktikan dari gambar, tetapi progres maju dan status pause menunjukkan engine jalan.

| Golden | Layar | Source (observed lewat string) |
|---|---|---|
| 20 | Hasil pencarian, tab Lagu/Album/Artis/Playlist/Video | `Screens.kt`, `SearchRanking.kt`, `Display.kt` |
| 21, 22 | Now Playing: sampul besar, lirik tersinkron, label "Lirik: LyricsPlus" / "Lirik: BetterLyrics · Apple Music", tombol "Lirik lebih cepat/lambat" | `NowPlaying.kt`, `Lyrics.kt` |
| 23 | Dialog "Gaya suara": Normal, Sped up 1,25x, Slowed + reverb 0,85x, Nightcore 1,4x, Lo-fi, 8D, Konser + slider kecepatan dan gema | `SoundStyle.kt`, `PlayerDialogs.kt`, `Dsp.kt` |
| 24 | Panel Antrean (50 lagu, tombol Bersihkan) | `App.kt`, `PlayerController.kt`, `Prefetch.kt` |
| 25-28 | Hasil pencarian per tab Album, Artis, Playlist, Video | `Screens.kt` |

Catatan dari gambar:
- Baris aksi Now Playing: suka, bagikan, equalizer, ikon bulan (kemungkinan pewaktu tidur, string "Pewaktu tidur" tidak ditemukan), gelombang, layar penuh, unduh.
- Sampul bisa berganti per lagu dan latar jendela mengikuti warna sampul (observed: warna latar beda antara Celebrity dan Suddenly). Pemetaan ke `CoverTint.kt` dan `Palette.kt` adalah dugaan.
- Label sumber lirik memuat sub-sumber ("BetterLyrics · Apple Music"): logika ini ada di `Lyrics.kt`.
- Jendela berukuran berbeda di beberapa screenshot (sidebar terpotong). Itu hanya ukuran jendela, bukan tema lain.
- `AboutKt.kt` memuat string UI hampir semua layar. Dugaan kuat: tabel/daftar teks bersama, bukan hanya layar Tentang.

## Layar yang masih belum ada golden-nya
Beranda bagian bawah (setelah "Muat lebih banyak"), mode mini, Dynamic Island sebagai overlay nyata, detail album/artis/playlist, Pustaka tab Lagu/Album/Artis, Statistik, Recap, Tentang, Poster (editor), dialog Sinkron (QR), dialog Impor playlist, equalizer, pewaktu tidur, layar penuh, menu "..." pada lagu, panel unduh, dialog error, bagian bawah tab Tampilan/Pemutar/Sistem/Dynamic Island (di-scroll).
