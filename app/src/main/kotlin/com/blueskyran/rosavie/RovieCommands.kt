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
        val commandInput = RovieWakePhrase.removePrefix(rawInput)
        val input = normalize(commandInput ?: rawInput)
        if (commandInput == null && input.contains("rovie")) return RovieCommand.UNKNOWN
        if (input.isBlank()) return RovieCommand.UNKNOWN
        return when {
            matchesAny(input, "putar", "putarkan", "lanjut", "lanjutkan", "play", "resume") -> RovieCommand.PLAY
            matchesAny(input, "jeda", "pause", "berhenti", "stop") -> RovieCommand.PAUSE
            matchesAny(input, "lagu berikutnya", "berikutnya", "next", "skip", "lewati") -> RovieCommand.NEXT
            matchesAny(input, "lagu sebelumnya", "sebelumnya", "previous", "back") -> RovieCommand.PREVIOUS
            matchesAny(input, "buka yang sedang diputar", "sedang diputar", "now playing", "pemutar sekarang") ->
                RovieCommand.OPEN_NOW_PLAYING
            else -> RovieCommand.UNKNOWN
        }
    }

    private fun normalize(value: String): String = value
        .lowercase()
        .replace(Regex("[^\\p{L}\\p{N}]+"), " ")
        .trim()

    private fun matchesAny(input: String, vararg phrases: String): Boolean =
        phrases.any { phrase -> input == phrase || input.startsWith("$phrase ") || input.endsWith(" $phrase") }
}
