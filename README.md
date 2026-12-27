# R.O.S.A.V.I.E

**Your music, your moment** — aplikasi pemutar musik desktop Windows berbasis Kotlin & Compose Multiplatform Desktop oleh `Bluesky-Ran` (versi `2.0.1`).

## Deskripsi Singkat Project

R.O.S.A.V.I.E adalah pemutar musik desktop Windows yang terintegrasi dengan YouTube Music (melalui Innertube client), import metadata playlist publik Spotify (maks. 100 lagu tanpa API key), sinkronisasi lirik (BetterLyrics, LyricsPlus, LRCLib), equalizer 10-band, normalisasi loudness EBU R128 berbasis FFmpeg, Dynamic Island overlay always-on-top, serta sinkronisasi akun/cloud opsional via Firebase & Google OAuth PKCE.

Data aplikasi disimpan lokal secara atomik di `%APPDATA%\Rosavie\library.json` dan statistik bulanan di `%APPDATA%\Rosavie\monthly-listening.json`. Sesi kredensial disimpan di `%APPDATA%\Rosavie\auth-session.dat` menggunakan Windows DPAPI. Cache lirik, aset tema, dan buffer audio sementara berada di subdirektori `%APPDATA%\Rosavie` atau `%TEMP%\rosavie-playback`/`%TEMP%\rosavie-export-temp`. Jika akun atau cloud sync digunakan, state library dikirim ke Firebase Realtime Database yang dikonfigurasi pengguna. Lihat `PRIVACY_POLICY.md` untuk rincian data dan pihak ketiga.

---

## Prasyarat Sistem (System Requirements)

| Komponen | Versi Eksak / Target | Keterangan |
| --- | --- | --- |
| Sistem Operasi | Windows x64 | Wajib untuk target JavaFX `:win`, overlay Windows, dan installer `.msi` |
| JDK | `21` (`jvmToolchain(21)`) | Diuji pada Eclipse Temurin `21.0.13.1` (bundle runtime `21.0.11`) |
| Gradle Wrapper | `9.0.0` | Gunakan `.\gradlew.bat`; jangan mengandalkan Gradle global |
| Kotlin JVM | `2.4.20` | Dikelola via plugin Gradle (`jvm`, `plugin.serialization`, `plugin.compose`) |
| Compose Desktop | `1.12.2` | Plugin `org.jetbrains.compose` |
| FFmpeg LGPL Runtime | Build terbaru Windows x64 | Diunduh otomatis oleh task `:app:prepareFfmpegRuntime` dan diverifikasi dengan SHA-256 `c33b3935724cf1b1b8fe8259d8a0f3474f6a0fcc2ffbc6f21b6943da0375943b` |
| Inno Setup *(opsional)* | `6.7.3` | Hanya diperlukan jika membuat `Rosavie-Setup-2.0.1.exe` (`installer/build-installer.ps1`) |
| Sertifikat Authenticode *(opsional)* | — | Hanya diperlukan jika menjalankan `sign.ps1` untuk rilis |

> **Catatan `gradle.properties`:** Properti `org.gradle.java.installations.paths` di `gradle.properties` menunjuk path lokal JBR. Jika path tersebut tidak ada di mesin baru, Gradle akan otomatis memakai JDK 21 yang terdaftar di `JAVA_HOME` / sistem.

---

## Daftar Dependensi Utama

Semua dependensi dikelola di `app/build.gradle.kts` dan pustaka lokal di `app/libs/`:

- **UI & Compose:** `compose.desktop.currentOs`, `compose.foundation`, `compose.materialIconsExtended`, `org.jetbrains.compose.material3:material3:1.9.0`
- **Image Loading:** `io.coil-kt.coil3:coil-compose:3.6.3`, `io.coil-kt.coil3:coil-network-ktor3:3.6.3`
- **Networking & Serialization:** `io.ktor:ktor-client-{core,okhttp,content-negotiation,encoding}:3.6.0`, `io.ktor:ktor-serialization-kotlinx-json:3.6.0`, `com.squareup.okhttp3:okhttp:5.5.0`, `org.jetbrains.kotlinx:kotlinx-serialization-json:1.11.0`, `com.charleskorn.kaml:kaml:0.79.0`
- **Concurrency & Time:** `org.jetbrains.kotlinx:kotlinx-coroutines-swing:1.11.0`, `org.jetbrains.kotlinx:kotlinx-datetime:0.8.0`
- **Audio, Native & Logging:** `org.openjfx:javafx-{media,base,graphics}:21.0.8:win`, `net.java.dev.jna:{jna,jna-platform}:5.14.0`, `org.slf4j:slf4j-api:2.0.19`
- **YouTube Music Client (bundled JAR):** `app/libs/innertube-73b6e220e6ec23f7a7c8f379232961c.jar`, `app/libs/innertubex-desktop-v0.8.4-ea9e1f4c416a2c1f4bad7ebc6b883f.jar`
- **Testing:** `kotlin("test")` (JUnit `4.13.2`)

---

## Konfigurasi Environment

Aplikasi **tidak** menggunakan file `.env` untuk menyimpan kredensial saat runtime; `.env.example` di root hanya disediakan sebagai referensi variabel lingkungan lokal (misalnya `JAVA_HOME`, `GRADLE_USER_HOME`, atau `APPDATA`).

Konfigurasi akun dan cloud sync bersifat **opsional** (aplikasi tetap berjalan normal secara lokal/offline tanpa file ini):

1. Salin `app/src/main/resources/firebase-config.example.json` ke:
   ```text
   %APPDATA%\Rosavie\firebase-config.json
   ```
2. Isi nilai Firebase project dan Google OAuth Desktop Client ID:
   ```json
   {
     "apiKey": "YOUR_FIREBASE_WEB_API_KEY",
     "projectId": "YOUR_FIREBASE_PROJECT_ID",
     "databaseUrl": "https://YOUR_FIREBASE_PROJECT_ID-default-rtdb.REGION.firebasedatabase.app",
     "googleClientId": "YOUR_GOOGLE_OAUTH_DESKTOP_CLIENT_ID"
   }
   ```
3. Tambahkan `clientSecret` pada `firebase-config.json`, atau set environment variable `GOOGLE_OAUTH_CLIENT_SECRET`; environment variable memiliki prioritas.
4. **Keamanan:** Jangan pernah memasukkan `firebase-config.json`, `google-services.json`, service-account JSON, OAuth client secret, private key, `.jks`/`.keystore`, atau sertifikat `.pfx`/`.p12` ke Git. `firebase-config.json` sudah di-ignore oleh Git.

---

## Langkah Instalasi & Menjalankan (Setup Guide)

Jalankan perintah berikut di PowerShell setelah memastikan JDK 21 dan koneksi internet tersedia:

1. **Clone repository dan masuk ke direktori project:**
   ```powershell
   git clone <URL_REPOSITORY>
   cd Rosavie-Desk
   ```

2. **Verifikasi JDK dan Gradle Wrapper (`9.0.0`):**
   ```powershell
   java -version
   .\gradlew.bat --version
   ```

3. **Unduh & resolve seluruh dependensi Gradle:**
   ```powershell
   .\gradlew.bat :app:dependencies --configuration testRuntimeClasspath
   ```

4. **Jalankan test suite:**
   ```powershell
   .\gradlew.bat :app:test
   ```
   *(Jika unduhan FFmpeg di `:app:prepareFfmpegRuntime` terkena rate limit GitHub API HTTP 403 dan arsip belum ter-cache di `app\build\ffmpeg-runtime\ffmpeg-lgpl-shared.zip`, jalankan sementara: `.\gradlew.bat :app:test -x prepareFfmpegRuntime`.)*

5. **Jalankan aplikasi desktop:**
   ```powershell
   .\gradlew.bat :app:run
   ```

6. **Build Windows Installer *(opsional, untuk rilis)*:**
   ```powershell
   .\gradlew.bat :app:packageMsi
   powershell -ExecutionPolicy Bypass -File .\sign.ps1 -FilePath ".\app\build\compose\binaries\main\msi\Rosavie-2.0.1.msi"
   powershell -ExecutionPolicy Bypass -File .\installer\build-installer.ps1 -MsiPath ".\app\build\compose\binaries\main\msi\Rosavie-2.0.1.msi"
   powershell -ExecutionPolicy Bypass -File .\sign.ps1 -FilePath "$env:USERPROFILE\Downloads\Rosavie-Setup-2.0.1.exe"
   ```

Lihat juga `ARCHITECTURE.md`, `BUILD_AND_RELEASE.md`, `STARTUP.md`, `TESTING.md`, `PRIVACY_POLICY.md`, dan `TERMS_OF_SERVICE.md` untuk detail arsitektur, rilis, startup, pengujian, privasi, dan ketentuan penggunaan.

