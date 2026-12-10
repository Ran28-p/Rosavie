# Rovie voice baseline

Harness ini mengukur baseline Fase 0 tanpa mengubah runtime produksi.

## Prasyarat

Semua komponen workflow ini gratis dan lokal. Tidak ada API key, subscription, cloud inference, atau biaya per-request.

- Windows PowerShell 5.1 atau PowerShell 7.
- `whisper-cli-x86_64-pc-windows-msvc.exe`.
- Model Whisper yang sudah diunduh dan hash-nya tervalidasi oleh aplikasi.
- WAV PCM yang konsisten, idealnya 16 kHz, mono, 16-bit.
- Mikrofon dan speaker/headset untuk dataset nyata. Sampel sintetis hanya smoke test, bukan bukti akurasi.

Model, executable, dan model wake-word pihak ketiga tetap harus memiliki lisensi gratis yang kompatibel. Jangan mengunduh model dari sumber yang mensyaratkan pembayaran.

Hash executable yang dipaketkan saat ini:

```text
A3A3E872029F97448DBDAA133A76A250A9976C04FB0F3D721DBAFB57B5B5C348
```

## Benchmark latency

```powershell
.\Invoke-WhisperBaseline.ps1 `
  -Executable 'Y:\project\Rosavie-Desk\app\src\main\resources\rovie\whisper-cli-x86_64-pc-windows-msvc.exe' `
  -Model 'C:\path\to\ggml-base-q5_1.bin' `
  -WavDirectory 'C:\path\to\wav' `
  -Runs 5
```

Perintah mengukur waktu proses dari `Start()` sampai exit. Ini mencakup startup executable, model initialization, decode, dan shutdown. Untuk baseline gunakan klip sekitar 3 detik dan pisahkan hasil `latency` dari hasil dataset.

## Dataset wake

Buat `manifest.csv` dengan kolom:

```csv
Path,ExpectedWake,MusicPlaying,Label
quiet.wav,false,false,quiet
hey-01.wav,true,false,normal-01
music-false-01.wav,false,true,music-01
```

Path relatif dihitung dari folder manifest. Jalankan:

```powershell
.\Invoke-WhisperBaseline.ps1 `
  -Executable 'Y:\project\Rosavie-Desk\app\src\main\resources\rovie\whisper-cli-x86_64-pc-windows-msvc.exe' `
  -Model 'C:\path\to\ggml-base-q5_1.bin' `
  -Manifest 'C:\path\to\manifest.csv' `
  -Runs 1
```

Untuk gerbang akurasi, siapkan minimal 20 ucapan valid `Hey Rovie` dan rekaman musik/noise yang durasinya diketahui. Harness mengklasifikasikan transcript yang diawali wake phrase sebagai `WakeDetected` dan menghasilkan `FalseAccepts`, `FalseRejects`, serta `WakeAccuracy`.

## Output

Output disimpan ke `tools/voice-baseline/results/` secara default:

- `whisper-baseline-*.csv`: satu baris per run.
- `whisper-baseline-*.json`: metadata mesin, hash executable, ringkasan, dan semua measurement.

Hasil `results/` tidak dikomit. Jangan menyimpan rekaman suara pengguna di repository.

## Interpretasi

`ElapsedMs` bukan model-load murni. Karena `whisper-cli` saat ini adalah proses baru setiap transkripsi, angka ini adalah total cold process cost. Gunakan hasil ini sebagai baseline sebelum membandingkan prompt, thread count, model, streaming detector, atau server yang tetap hidup.

Wajib mencatat manual: Windows build, CPU, microphone, sample rate, speaker/headset, volume musik, model, thread count, dan kondisi power.
