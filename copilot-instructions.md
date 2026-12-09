# Aturan Build & Code Signing

- Setiap kali selesai membuat atau mem-build file installer (`.msi`) atau executable (`.exe`), kamu WAJIB menandatanganinya secara digital sebelum melaporkan tugas selesai.
- Pastikan tidak ada proses aplikasi yang sedang berjalan/mengunci file target sebelum menandatanganinya.
- Jalankan perintah berikut di terminal VS Code untuk menandatangani hasil build:
  `powershell -ExecutionPolicy Bypass -File .\sign.ps1 -FilePath "<path_ke_file_hasil_build>"`
- Pastikan output terminal menunjukkan status `BERHASIL` dan `Valid`.
