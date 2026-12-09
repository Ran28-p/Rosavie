# Screen Recording Reference Analysis

Source: `C:\Users\Rand\Videos\Screen Recordings`

## Imported assets

| Asset | Dimensions | Size | Notes |
|---|---:|---:|---|
| `app-auralys-asli.mp4` | not decoded in this environment | 63,801,525 bytes | Original Auralys app recording. MP4 container confirmed by `ftyp` box. |
| `dynamic-island-1.png` | 700 × 207 | 321,736 bytes | Opaque dark Dynamic Island state. |
| `dynamic-island-2.png` | 787 × 282 | 285,927 bytes | Opaque dark expanded Dynamic Island state. |
| `dynamic-island-3.png` | 827 × 237 | 143,790 bytes | Opaque warm red/maroon Dynamic Island state. |

## Image findings

All three PNGs use RGBA encoding but have no transparency: every sampled alpha value is `255`. They are raster captures, not transparent overlay components.

- Base dark palette is near-black blue-gray. The most frequent colors in states 1 and 2 include `(5,5,6)`, `(8,8,10)`, and `(11,12,14)`.
- State 3 uses a warm maroon surface. Frequent colors include `(57,21,30)`, `(59,22,31)`, and `(51,19,27)`.
- The screenshots have different canvas sizes. Do not use raw image width as the Dynamic Island layout width; crop or normalize against the captured window before comparing.
- Preserve the three files as golden visual references. Do not compress or convert them to JPEG.

## UI state mapping

Mapping follows the recovered island model in `reference/decompiled/com/auralys/desktop/island/IslandModel.kt`:

- State 1: compact or line surface candidate.
- State 2: expanded music or lyrics surface candidate.
- State 3: accent/theme or active playback surface candidate; verify exact content against the recording.

The model supports these surfaces: `COMPACT`, `LINE`, `HOTZONE`, `MUSIC`, `LYRICS`, `VOLUME`, `TOAST`, `MENU`, and `NONE`. The screenshots alone do not prove exact enum mapping, so state labels remain candidates.

## Video limitation

`ffmpeg`, `ffprobe`, and OpenCV are unavailable. The MP4 was not decoded or sampled frame-by-frame. The file remains imported unchanged for later review on a machine with a video decoder.

Recommended follow-up command when FFmpeg is available:

```powershell
ffprobe -v error -show_format -show_streams "C:\Users\Rand\Downloads\AuralysDesktop-recovered\AuralysDesktop\reference\assets\screen-recordings\app-auralys-asli.mp4"
ffmpeg -i "C:\Users\Rand\Downloads\AuralysDesktop-recovered\AuralysDesktop\reference\assets\screen-recordings\app-auralys-asli.mp4" -vf "fps=2,scale=iw:-1" "C:\Users\Rand\Downloads\AuralysDesktop-recovered\AuralysDesktop\reference\assets\screen-recordings\frame-%04d.png"
```

## Reference source links

- `reference/decompiled/com/auralys/desktop/island/IslandModel.kt`: state machine and suppression rules.
- `reference/decompiled/com/auralys/desktop/island/IslandTheme.kt`: palette and accent state holders.
- `reference/decompiled/com/auralys/desktop/island/IslandUiKt.kt`: recovered composable UI implementation.
- `reference/golden/18-set-dynamic-island.png`: existing Dynamic Island settings golden.

## Integrity

Imported files are copies. Source files in `C:\Users\Rand\Videos\Screen Recordings` were not modified.

| File | SHA-256 |
|---|---|
| `app-auralys-asli.mp4` | calculate with `Get-FileHash` before external sharing |
| `dynamic-island-1.png` | calculate with `Get-FileHash` before external sharing |
| `dynamic-island-2.png` | calculate with `Get-FileHash` before external sharing |
| `dynamic-island-3.png` | calculate with `Get-FileHash` before external sharing |

Generated: 2026-12-06.

## Update

The import verification filled the SHA-256 values below after copying the assets.

- `app-auralys-asli.mp4`: `2FECE630E51A72E761BE64ABDB5E7F0D2B1569213851D69869BBF2C3299815DC`
- `dynamic-island-1.png`: `10DABC0A9D1F294001632C85B59D174D82965E0AEE1621BF7450E0AF5CBD33E5`
- `dynamic-island-2.png`: `BF431F9BAF6DE2E604F41BBD2B9110C8691B52792F034BE2CBA51FF5136DEEC0`
- `dynamic-island-3.png`: `BB0B08774570C83551B5A86DD616FB85B590D584952A1CB9E1EDB5FF41729E30`

Replace these placeholders only if the files are replaced.