# Impor Playlist YouTube Publik

## Tujuan

Menambahkan import playlist YouTube publik tanpa bergantung pada login Google, OAuth, atau API key. Pengguna dapat menempel URL playlist pada layar Pustaka dan menyimpannya sebagai playlist lokal Rosavie.

## Ruang lingkup

- Dialog baru di bawah kartu import Spotify pada `SpotifyLibraryScreen`.
- Validasi URL YouTube playlist publik.
- Pengambilan metadata playlist dan item lagu melalui endpoint web publik YouTube.
- Batas maksimal 100 item.
- Konversi item menjadi `MusicTrack`.
- Penyimpanan hasil sebagai `LocalMusicPlaylist`.
- Pesan loading, sukses, playlist kosong, URL invalid, playlist privat, dan kegagalan jaringan.
- Versi aktif aplikasi tetap `2.0.1`.

## Di luar ruang lingkup

- Login Google dan OAuth YouTube.
- YouTube Data API key.
- Import playlist privat atau playlist milik akun.
- Penghapusan atau pemindahan source login yang sudah ada.
- Perubahan `.gitignore` untuk source code.

## Desain teknis

`YouTubePublicPlaylistClient` akan memisahkan tiga tanggung jawab:

1. `parsePlaylistId(input)` memvalidasi HTTPS host YouTube dan mengambil parameter `list`.
2. `parsePlaylistJson(rawJson)` membaca title playlist serta video ID, title, channel title, dan thumbnail.
3. `importPlaylist(input)` melakukan HTTP request di dispatcher IO, memeriksa status/response, lalu mengembalikan playlist maksimum 100 item.

Dialog pada `SpotifyLibraryScreen` mengelola URL, status busy, pesan, dan error. Setelah client mengembalikan playlist, `RosavieApp` membuat `LocalMusicPlaylist` dengan ID stabil berbasis playlist ID dan menyimpan tracks melalui `SessionLibrary.savePlaylist`.

Import tidak melakukan pencarian atau pencocokan ulang: video ID dari YouTube langsung digunakan sebagai `MusicTrack`, sehingga audio tetap dapat diputar melalui repository yang sudah ada.

## Error handling

- URL non-HTTPS, host bukan `youtube.com`/`www.youtube.com`, atau parameter `list` kosong ditolak sebelum request.
- Response non-2xx atau data tanpa playlist/item valid menghasilkan pesan yang dapat dibaca pengguna.
- Item tanpa video ID atau title dilewati.
- Playlist tanpa item valid ditolak sebagai playlist kosong.
- Cancellation coroutine diteruskan, error lain ditampilkan pada dialog.

## Verifikasi

- Test URL valid dan invalid.
- Test parsing response, thumbnail, item invalid, dan batas 100 item.
- Test gagal untuk playlist tanpa item.
- Jalankan `./gradlew.bat :app:test`.
- Audit source aktif untuk referensi versi `1.9.7`.
