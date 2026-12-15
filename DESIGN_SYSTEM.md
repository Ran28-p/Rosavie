# Rosavie Design System

Brand lockup: `R.O.S.A.V.I.E` — `Your music, your moment`  
Developer: `Bluesky-Ran`

## Direction

Blushing Sunset: warm, elegant, immersive, and restrained. The active theme is data-driven, so users can change the gradient, hero image, overlay, companion, and language without changing code.

## Palette

- Midnight Plum: `#241A2B`
- Deep Aubergine: `#332338`
- Dusky Violet: `#51405D`
- Blush Rose: `#E7A9BC`
- Sunset Coral: `#E98D97`
- Peach Glow: `#F2B99C`
- Lavender Mist: `#C4AEDB`
- Cloud Cream: `#F5E9E5`
- Muted Rose: `#B98D9F`

## Foundation

- Compose colors come from `RosavieColors` and `RosavieThemePalette`.
- Theme settings are serialized through `ThemeSpecStorage` into `SessionLibrary` settings.
- Use `ThemeCatalog` for built-in presets, swatches, backgrounds, and overlays.
- Custom hero and companion files are bounded to `5 MB` and `2048 px` maximum dimensions.
- Keep text readable with the contrast helpers in `ThemeSpec.kt`.

The default Rosavie preset uses accent stops `#E180B6` and `#DD7AB3`, background stops `#1C0F20` and `#2A192C`, and a `135°` gradient.

Built-in presets: `rosavie`, `sunset`, `lavender_dream`, and `midnight_bloom`.

Built-in hero backgrounds: `sunset_city`, `iceberg_sunset`, `sunny_hills`, and `moonlight_beach`. Built-in overlays: `petals`, `waves`, and `none`.

## Components

- Rounded surfaces use 10 to 24 dp radii.
- Selected navigation and active controls use the active accent gradient.
- Main text uses contrast-selected light or dark text.
- Secondary text must pass the readability threshold against the active background.
- Main surfaces derive from the active background stops.
- The Rovie companion uses a `184x176 dp` block and supports idle, happy, listening, thinking, speaking, and error states.
- Dynamic Island remains compact by default and supports hover and expanded queue states.
