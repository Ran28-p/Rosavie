# Rosavie UI redesign

Status: in_progress

## Entry points and layout

- `app/src/main/kotlin/com/blueskyran/rosavie/Main.kt`
- `app/src/main/kotlin/com/blueskyran/rosavie/RosavieStartup.kt`
- `app/src/main/kotlin/com/blueskyran/rosavie/RosavieApp.kt`
- `app/src/main/kotlin/com/blueskyran/rosavie/Sidebar.kt`
- `app/src/main/kotlin/com/blueskyran/rosavie/HomeScreen.kt`
- `app/src/main/kotlin/com/blueskyran/rosavie/CompanionBlock.kt`
- `app/src/main/kotlin/com/blueskyran/rosavie/CustomizePanel.kt`
- `app/src/main/kotlin/com/blueskyran/rosavie/ThemeSpec.kt`
- `app/src/main/kotlin/com/blueskyran/rosavie/RosavieTheme.kt`
- `app/src/main/kotlin/com/blueskyran/rosavie/SettingsScreen.kt`

## Tests

- `app/src/test/kotlin/com/blueskyran/rosavie/ThemeSpecTest.kt`

## Planned changes

- Add persistent animation enablement to `ThemeSpec`.
- Add the animation switch to `CustomizePanel`.
- Animate the hero background and petal overlay only when animations are enabled and the window is not minimized.
- Animate the companion character and speech-bubble border only when animations are enabled and the window is not minimized.
