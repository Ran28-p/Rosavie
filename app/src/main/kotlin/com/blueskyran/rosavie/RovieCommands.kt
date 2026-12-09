package com.blueskyran.rosavie

internal enum class RovieCommand {
    PLAY,
    PAUSE,
    NEXT,
    PREVIOUS,
    OPEN_NOW_PLAYING,
    UNKNOWN,
}

/**
 * English-only command parser. A command is accepted only when its keyword is the first content word
 * (or "play"/"resume" followed by "next"/"previous"), so lyrics picked up from speakers do not trigger it.
 */
internal object RovieCommandParser {
    private const val MAX_CONTENT_WORDS = 3

    private val negations = setOf("dont", "not", "never", "no", "cant", "wont", "cannot")
    private val fillers = setOf(
        "please", "could", "would", "can", "you", "just", "kindly", "ok", "okay", "thanks", "thank",
        "the", "a", "this", "that", "it", "to", "me", "go", "ahead", "and", "then",
        "song", "track", "music", "playback",
    )
    private val nextWords = setOf("next", "skip")
    private val previousWords = setOf("previous", "prev", "back", "last")
    private val pauseWords = setOf("pause", "paws", "paused", "stop", "halt")
    private val playWords = setOf("play", "resume", "continue", "unpause", "start")

    fun parse(rawInput: String): RovieCommand {
        val commandInput = RovieWakePhrase.removePrefix(rawInput)
        val words = normalize(commandInput ?: rawInput)
        if (commandInput == null && "rovie" in words) return RovieCommand.UNKNOWN
        if (words.isEmpty() || words.any(negations::contains)) return RovieCommand.UNKNOWN

        val content = words.filterNot(fillers::contains)
        if (content.isEmpty() || content.size > MAX_CONTENT_WORDS) return RovieCommand.UNKNOWN

        if (content.zipWithNext().any { (first, second) -> first == "now" && second == "playing" }) {
            return RovieCommand.OPEN_NOW_PLAYING
        }

        val first = content.first()
        return when {
            first in nextWords -> RovieCommand.NEXT
            first in previousWords -> RovieCommand.PREVIOUS
            first in pauseWords -> RovieCommand.PAUSE
            first in playWords -> when (content.getOrNull(1)) {
                in nextWords -> RovieCommand.NEXT
                in previousWords -> RovieCommand.PREVIOUS
                else -> RovieCommand.PLAY
            }
            else -> RovieCommand.UNKNOWN
        }
    }

    private fun normalize(value: String): List<String> = value
        .lowercase()
        .replace("'", "")
        .replace("\u2019", "")
        .replace(Regex("[^\\p{L}\\p{N}]+"), " ")
        .trim()
        .split(' ')
        .filter(String::isNotEmpty)
}
