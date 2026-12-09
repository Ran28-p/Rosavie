# Historical reverse-engineering reference: Rosavie 1.9.7

Dokumen ini mencatat installer dan aplikasi lama untuk keperluan audit serta kompatibilitas. Nama Rosavie di sini adalah identitas historis, bukan branding aplikasi aktif.

Sumber: `Rosavie-Setup-1_9_7.msi` (SHA-256 `47e8c2b1ff18fc77d8287ad78f8b5814e3a0ec2cc0c9db4108e51280aef2f4bf`).
Metode: `msiextract` (msitools) -> inventaris JAR -> dekompilasi `app-*.jar` dengan Vineflower 1.11.1.
REA MCP server tidak tersedia di sesi ini, jadi analisis memakai alat baris perintah setara. Semua temuan di bawah berasal dari artefak statis; tidak ada yang dijalankan.

## Yang diamati (observed)
- Installer dibuat dengan WiX 3.14.1 dan jpackage. Produsen `DAPZ.DEV`, ProductName `Rosavie`, versi `1.9.7`, UpgradeCode `{179C766F-F233-4FDE-94A0-0E439F96D813}`.
- Aplikasi Kotlin/JVM, Compose Multiplatform Desktop. Main class `com.rosavie.desktop.MainKt`. Runtime JDK 21.0.11 (jlink, 16 modul) ikut terpasang.
- Kode aplikasi ada di satu JAR (`app-3c41...jar`, 41 MB): 1233 file kelas, 136 file source asli. Daftar nama source asli (`Main.kt`, `Store.kt`, `Updater.kt`, `island/*`, `poster/*`, `sync/*`, dst) dipulihkan dari atribut `SourceFile`: lihat `reference/SOURCE_MAP.txt`.
- Nama modul Kotlin `RosavieDesktop_app` menunjukkan proyek `RosavieDesktop` dengan modul `app`.
- Resource di dalam JAR: font Plus Jakarta Sans, `icon.png`, `logo.png`, `qris.png`, `dapz_avatar.png`, `dev_banner.mp4`, `spotify_reader.js`, model ONNX `poster/modnet.onnx` dan `poster/u2netp.onnx` (lisensi di `licenses/NOTICE-poster.txt`).
- Data pengguna: `%APPDATA%\Rosavie` (bisa diganti dengan `-Drosavie.data=...`).
- Versi dependensi (dari nama JAR): Kotlin 2.4.20, Compose 1.12.2, Material3 1.9.0, Ktor 3.6.0, Coil 3.6.3, OkHttp 5.5.0, kotlinx-serialization/coroutines 1.11.0, JavaFX 21.0.8 (win), Skiko 0.150.2, JNA 5.14.0, kaml 0.79.0, ONNX Runtime, quickjs-kt (`com.dokar.quickjs`). Dekoder AAC JAAD ter-shade di dalam JAR aplikasi.
- Pustaka YouTube Music `com.metrolist.innertube` dan `innertubex` v0.8.4 ikut sebagai JAR terpisah. Pustaka UI `com.kashif_e.backdrop` juga.

## Fitur (disimpulkan dari nama kelas, bukan dijalankan)
Pemutar musik lokal + streaming, engine PCM/DSP sendiri (equalizer, loudness, gapless), lirik tersinkron, overlay "island" dan tray/hotkey/thumbnail taskbar Win32 lewat JNA, sinkronisasi antar perangkat (`sync/`), pembuat poster dengan potong-latar (`poster/`), statistik/recap/streak, impor playlist Spotify, updater mandiri. Ada ±25 kelas `Dev*Test`/`*Tests` ikut terkirim di build produksi.

## Titik rawan "mati" (kandidat perawatan pertama)
Ini endpoint eksternal yang tertanam di kode. Apakah masing-masing masih hidup belum diuji.
1. **Resolusi stream YouTube** (`StreamResolver.kt`): mengambil konfigurasi cipher dari `raw.githubusercontent.com/ZemerTeam/zemer-cipher/master/.../player_configs.json`. Bagian ini paling sering rusak karena YouTube mengubah player.
2. **Lirik**: lrclib.net, lyrics.kugou.com, mobileservice.kugou.com, lyrics-api.boidu.dev, unison.boidu.dev, empat host `lyricsplus.*`.
3. **Updater** (`Updater.kt`): mengambil halaman `https://rosavie.my.id/` lalu mencari pola `Rosavie-Setup-<versi>.(exe|msi)` dan label versi Windows dengan regex. Jika situs hilang atau berubah, update otomatis berhenti.
4. **Impor Spotify** (`SpotifyWeb.kt` + `spotify_reader.js`): scraping DOM (`role="grid"`, `data-testid="tracklist-row"`) dan embed `open.spotify.com/embed/playlist/...`. Rapuh terhadap perubahan markup Spotify.
5. Layanan YouTube Music lewat pustaka Metrolist pihak ketiga: kepatuhan terhadap ketentuan layanan YouTube perlu Anda nilai sendiri.

## Batas penting
- Hasil dekompilasi adalah **referensi, bukan source siap-kompilasi**. Wujudnya Kotlin gaya Java (`BoxKt.Box(...)`, state machine coroutine `invokeSuspend`, kunci Compose). Nama variabel lokal, komentar, struktur modul Gradle, dan file `build.gradle.kts` asli **tidak ada** di installer dan tidak bisa dipulihkan.
- `app/build.gradle.kts` di paket ini direkonstruksi dari nama JAR. **Belum diuji build** (sandbox tidak punya akses Maven). Baris `VERIFY` adalah tebakan koordinat/versi.
- Jalur perawatan yang disarankan: **overlay**. JAR asli dipakai sebagai dependensi biner (`app/libs`), lalu kelas pengganti ditulis ulang bersih di `app/src/main/kotlin/com/rosavie/desktop/` dengan nama paket dan kelas yang sama. Kelas lokal diutamakan di classpath. Perbaiki dulu titik rawan 1-4, lalu pindahkan bagian lain secara bertahap ke Kotlin bersih.
- Menulis ulang seluruh aplikasi dari dekompilasi (±235 ribu baris, ±sebagian besar kode uji dan hasil kompilator Compose) tidak disarankan sebagai langkah awal.

## Langkah berikutnya
1. Build lokal `./gradlew :app:run` di Windows/JDK 21, perbaiki baris `VERIFY`.
2. Jalankan app asli dan catat endpoint mana yang gagal.
3. Tulis ulang kelas yang rusak (`StreamResolver`, `Updater`, `SpotifyWeb`) dengan referensi dari `reference/decompiled`.
4. Pertahankan `upgradeUuid` agar instalasi lama ter-upgrade.
