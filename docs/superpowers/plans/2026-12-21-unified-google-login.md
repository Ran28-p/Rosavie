# Rencana Implementasi: Sesi Google Terpadu (Jalur 1)

> **Untuk agen pekerja:** REQUIRED SUB-SKILL: Gunakan `superpowers:executing-plans` untuk implementasi berurutan di sesi ini.

**Goal:** Menyatukan login Google satu kali untuk Firebase Sync + YouTube Data API read-only dengan penyimpanan DPAPI aman, pemulihan otomatis saat startup, dan migrasi dari setting lama.

**Architecture:** `GoogleYouTubeClient.signIn` mengembalikan ID token Google bersama token YouTube dan profil. `FirebaseSync.signInWithGoogleIdToken` menukarkan token tersebut ke Firebase Auth. `DpapiCredentialStore` menyimpan kedua sesi; `RosavieApp` memulihkan sesi, melakukan sync, memigrasikan session YouTube lama, serta membersihkan sesi saat logout.

**Tech Stack:** Kotlin, Compose Desktop, Ktor Client, kotlinx-serialization, JNA DPAPI, KotlinTest.

**Spec:** Keputusan pengguna “jalur 1” pada 2026-12-21; tujuan sesi terpadu dari konteks percakapan.

## Global Constraints
- Tidak mengubah `MonthlyWrapped`.
- Tidak menyimpan token OAuth dalam `library.json`.
- Mempertahankan refresh Firebase dan refresh Google yang sudah ada.
- UTF-8 tanpa BOM.

## Review Focus
- DPAPI gagal membaca: aplikasi tetap masuk mode lokal tanpa crash.
- Refresh token tidak hilang saat Firebase refresh; Google refresh mempertahankan refresh token lama.
- Logout menghapus bundle aman dan sesi aktif.
- Setting token YouTube lama dimigrasikan lalu dibersihkan.

## Task 1: Kontrak autentikasi Google terpadu
- [ ] Tambahkan model hasil login Google yang membawa `idToken` plus sesi YouTube.
- [ ] Pastikan authorization code exchange meminta `openid email profile youtube.readonly` dan parsing mengambil `id_token`.
- [ ] Tambahkan `FirebaseSync.signInWithGoogleIdToken(idToken)` dengan payload Identity Toolkit yang sama seperti login Google saat ini; hindari OAuth browser kedua.
- [ ] Tambahkan test unit untuk decode token response/mapping sesi.
- [ ] Jalankan `.\gradlew.bat :app:test --console=plain`.

## Task 2: Uji penyimpanan credential aman
- [ ] Tambahkan `SecureCredentialStoreTest.kt` memakai fungsi protect/unprotect injeksi untuk menguji roundtrip, bundle kosong, dan clear.
- [ ] Pastikan tidak ada plaintext token pada file hasil simpan.
- [ ] Jalankan `.\gradlew.bat :app:test --console=plain`.

## Task 3: Integrasi startup, migrasi, dan login/logout
- [ ] Hubungkan `DpapiCredentialStore` ke `RosavieApp`.
- [ ] Saat startup baca bundle; pulihkan Firebase `user`, Google YouTube session, lakukan pull cloud dan ambil YouTube data. Tangani kegagalan credential load sebagai mode lokal.
- [ ] Migrasikan nilai `GoogleYouTubeClient.SESSION_SETTING_KEY` lama ke bundle DPAPI, lalu set setting lama kosong.
- [ ] Pada Google login, lakukan login browser sekali, tukarkan ID token ke Firebase, simpan kedua sesi DPAPI.
- [ ] Logout menghapus DPAPI, Firebase user, session YouTube aktif, dan data YouTube; logout parsial YouTube mempertahankan Firebase session.
- [ ] Jalankan compile dan test.

## Task 4: Build akhir
- [ ] Jalankan `.\gradlew.bat :app:build --console=plain`.
- [ ] Cek diff untuk memastikan MonthlyWrapped tidak berubah dan token tak disimpan kembali ke settings.
