# Dynamic Island Design Tokens

Source screenshots: `reference/assets/screen-recordings/dynamic-island-1.png`, `dynamic-island-2.png`, `dynamic-island-3.png`.

## Observed tokens

| Token | Observed value | Confidence | Use |
|---|---:|---|---|
| Compact capture size | 700 × 207 px | high | Golden screenshot bounds only. |
| Expanded capture size | 787 × 282 px | high | Golden screenshot bounds only. |
| Warm-state capture size | 827 × 237 px | high | Golden screenshot bounds only. |
| Dark base | near `#050506` to `#0B0C0E` | high | Surface/background family. |
| Warm base | near `#33131B` to `#3B161F` | high | Accent or active state family. |
| Alpha | `255` for all pixels | high | Captures are opaque. |

## Implementation guidance

- Treat screenshot dimensions as reference bounds, not fixed runtime dimensions.
- Use responsive width from `IslandConfig`; the recovered model exposes configurable island behavior.
- Keep dark theme default. The recovered `IslandTheme` initializes `IslandPalettes.DARK` and white accent.
- Keep warm state as a separate visual state or accent palette. Do not infer exact semantic meaning from color alone.
- Compare rendered output against the PNGs at 1× scale before adding blur, transparency, or shadows.

## Recovered behavior tokens

From `reference/decompiled/com/auralys/desktop/island/IslandModel.kt`:

- Suppression can occur when disabled, playback failed, hidden until next song, fullscreen-hidden, app-active-hidden, only-playing mode is enabled while paused, or pause timeout expires.
- Surfaces include `COMPACT`, `LINE`, `HOTZONE`, `MUSIC`, `LYRICS`, `VOLUME`, `TOAST`, `MENU`, and `NONE`.
- Expanded state selects `MUSIC` or `LYRICS` depending on current page.
- Volume feedback takes priority over normal compact rendering.

Exact font sizes, corner radii, animation durations, and easing curves are not safely measurable from the three raster files without a decoded frame or original layout bounds. Keep those values in the existing recovered implementation until measured from video frames.
