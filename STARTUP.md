# Cinematic Startup

## Flow

`MainKt` shows `OpeningAnimationWindow` first. After the animation completes, the main undecorated window renders `RosavieStartupHost`, which initializes local state before revealing `RosavieApp`.

Startup states:

- `INITIALIZING`
- `LOGO_ANIMATION`
- `BRAND_REVEAL`
- `TRANSITIONING`
- `READY`
- `ERROR`

The local `SessionLibrary` and configuration initialization runs in a coroutine. The splash stays visible until initialization completes and the visual sequence reaches its transition point.

The capital R is drawn with Compose Canvas paths and arcs. PNG assets remain reusable resources for branding and effects; the R itself is not rasterized.

## Assets

- `app/src/main/resources/branding/rosavie-icon.png`
- `app/src/main/resources/branding/rosavie-logo.png`
- `app/src/main/resources/branding/rosavie-wordmark.png`
- `app/src/main/resources/splash/splash-background.png`
- `app/src/main/resources/effects/sparkle.png`
- `app/src/main/resources/fonts/CormorantGaramond.ttf`
- `app/src/main/resources/fonts/NunitoSans.ttf`
- `app/src/main/resources/icon.ico`

## Recovery

Initialization has a three-second local timeout. Windows transparency preferences are used to reduce startup motion. Failure shows retry and offline continuation controls instead of an indefinite splash. The app can continue without Firebase, Google YouTube, Spotify, lyrics, or other online services; those features report their own errors when used.
