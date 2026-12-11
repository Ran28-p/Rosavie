package com.blueskyran.rosavie

/** User-controlled playback options that do not depend on a particular stream provider. */
internal data class PlaybackPreferences(
    val speed: Double = 1.0,
    val sleepTimerMinutes: Int? = null,
    val stopAfterCurrentTrack: Boolean = false,
) {
    init {
        require(speed in PLAYBACK_SPEEDS) { "Kecepatan pemutaran tidak didukung." }
        require(sleepTimerMinutes == null || sleepTimerMinutes > 0) { "Durasi timer harus lebih besar dari nol." }
    }

    companion object {
        val PLAYBACK_SPEEDS = listOf(0.5, 0.75, 1.0, 1.25, 1.5, 1.75, 2.0)

        fun fromSettings(settings: Map<String, String>): PlaybackPreferences = PlaybackPreferences(
            speed = settings["playback.speed"]?.toDoubleOrNull()?.takeIf { it in PLAYBACK_SPEEDS } ?: 1.0,
            sleepTimerMinutes = settings["playback.sleepTimerMinutes"]?.toIntOrNull()?.takeIf { it > 0 },
            stopAfterCurrentTrack = settings["playback.stopAfterCurrentTrack"] == "true",
        )
    }
}

internal fun formatPlaybackSpeed(speed: Double): String =
    if (speed % 1.0 == 0.0) "${speed.toInt()}×" else "${speed}×"

internal fun sleepTimerLabel(preferences: PlaybackPreferences): String = when {
    preferences.stopAfterCurrentTrack -> "Setelah lagu ini"
    preferences.sleepTimerMinutes != null -> "${preferences.sleepTimerMinutes} menit"
    else -> "Nonaktif"
}

internal fun remainingSleepTimerMs(startedAtMs: Long, durationMinutes: Int, nowMs: Long): Long =
    (durationMinutes * 60_000L - (nowMs - startedAtMs)).coerceAtLeast(0L)
