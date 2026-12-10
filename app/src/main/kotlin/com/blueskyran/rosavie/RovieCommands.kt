package com.blueskyran.rosavie

internal sealed interface RovieCommand {
    data object PLAY : RovieCommand
    data object PAUSE : RovieCommand
    data object NEXT : RovieCommand
    data object PREVIOUS : RovieCommand
    data object OPEN_NOW_PLAYING : RovieCommand
    data object UNKNOWN : RovieCommand
    data class SetVolume(val percent: Int) : RovieCommand
    data class PlayQuery(val query: String) : RovieCommand
}

/**
 * English-only command parser. A command is accepted only when its keyword is the first content word
 * (or "play"/"resume" followed by "next"/"previous"), so lyrics picked up from speakers do not trigger it.
 * "play <words>" is a search request; it is the only form allowed to carry free text.
 */
internal object RovieCommandParser {
    private const val MAX_CONTENT_WORDS = 3
    private const val MAX_QUERY_WORDS = 8

    private val negations = setOf("dont", "not", "never", "no", "cant", "wont", "cannot")
    private val fillers = setOf(
        "please", "could", "would", "can", "you", "just", "kindly", "ok", "okay", "thanks", "thank",
        "the", "a", "this", "that", "it", "to", "me", "go", "ahead", "and", "then",
        "song", "track", "music", "playback",
    )
    private val queryLeadWords = setOf("me", "some", "something", "song", "songs", "track", "music", "by", "from", "please")
    private val nextWords = setOf("next", "skip")
    private val previousWords = setOf("previous", "prev", "back", "last")
    private val pauseWords = setOf("pause", "paws", "paused", "stop", "halt")
    private val playWords = setOf("play", "resume", "continue", "unpause", "start")
    private val maxVolumeWords = setOf("max", "maximum", "full")

    fun parse(rawInput: String): RovieCommand {
        val commandInput = RovieWakePhrase.removePrefix(rawInput)
        val words = normalize(commandInput ?: rawInput)
        if (commandInput == null && "rovie" in words) return RovieCommand.UNKNOWN
        if (words.isEmpty()) return RovieCommand.UNKNOWN

        // Before the negation check: titles such as "Don't Stop Believin'" contain negation words.
        parsePlayQuery(words)?.let { return it }

        if (words.any(negations::contains)) return RovieCommand.UNKNOWN

        val content = words.filterNot(fillers::contains)
        // Before the length cap: "set volume to 30 percent" has four content words.
        parseVolume(content)?.let { return it }
        if (content.isEmpty() || content.size > MAX_CONTENT_WORDS) return RovieCommand.UNKNOWN

        val first = content.first()
        if ((first == "now" && content.getOrNull(1) == "playing") ||
            (first == "open" && content.getOrNull(1) == "now" && content.getOrNull(2) == "playing")
        ) {
            return RovieCommand.OPEN_NOW_PLAYING
        }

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

    /** "play <title or artist>"; plain "play", "play music" and "play next/previous" stay with the old rules. */
    private fun parsePlayQuery(words: List<String>): RovieCommand.PlayQuery? {
        val afterFillers = words.dropWhile(fillers::contains)
        if (afterFillers.firstOrNull() != "play") return null
        val query = afterFillers.drop(1).dropWhile(queryLeadWords::contains)
        if (query.isEmpty() || query.size > MAX_QUERY_WORDS) return null
        val firstContent = query.firstOrNull { it !in fillers } ?: return null
        if (firstContent in nextWords || firstContent in previousWords) return null
        return RovieCommand.PlayQuery(query.joinToString(" "))
    }

    /** Digits only ("volume 50", "set volume to 30 percent") plus max/full; spelled-out numbers are not handled. */
    private fun parseVolume(content: List<String>): RovieCommand.SetVolume? {
        val argumentIndex = when {
            content.firstOrNull() == "volume" -> 1
            content.take(2) == listOf("set", "volume") -> 2
            else -> return null
        }
        if (content.size > argumentIndex + 2) return null
        val argument = content.getOrNull(argumentIndex) ?: return null
        val percent = if (argument in maxVolumeWords) 100 else argument.toIntOrNull()
        return percent?.takeIf { it in 0..100 }?.let { RovieCommand.SetVolume(it) }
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
