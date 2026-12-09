package com.blueskyran.rosavie

internal enum class RovieCommand {
    PLAY,
    PAUSE,
    NEXT,
    PREVIOUS,
    OPEN_NOW_PLAYING,
    UNKNOWN,
}

internal object RovieCommandParser {
    fun parse(rawInput: String): RovieCommand {
        var input = (RovieWakePhrase.removePrefix(rawInput) ?: rawInput).trim().lowercase()

        if (input.isBlank()) return RovieCommand.UNKNOWN
        return when {
            input in setOf("putar", "lanjutkan", "play", "resume") -> RovieCommand.PLAY
            input in setOf("jeda", "pause", "berhenti") -> RovieCommand.PAUSE
            input in setOf("lagu berikutnya", "next", "berikutnya") -> RovieCommand.NEXT
            input in setOf("lagu sebelumnya", "previous", "sebelumnya") -> RovieCommand.PREVIOUS
            input in setOf("buka yang sedang diputar", "sedang diputar", "now playing") ->
                RovieCommand.OPEN_NOW_PLAYING
            else -> RovieCommand.UNKNOWN
        }
    }
}
