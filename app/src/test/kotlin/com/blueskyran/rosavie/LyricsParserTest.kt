package com.blueskyran.rosavie

import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals

class LyricsParserTest {
    @Test
    fun parsesLrcTimestampsAndDerivesLineEnds() {
        val lines = LyricsParser.parseLrc(
            """
                [00:02.50]Second line
                [00:01.25]First line
            """.trimIndent(),
        )

        assertEquals(listOf("First line", "Second line"), lines.map(LyricLine::text))
        assertEquals(1_250L, lines.first().startMs)
        assertEquals(2_500L, lines.first().endMs)
        assertEquals(6_500L, lines.last().endMs)
    }

    @Test
    fun combinesLyricsPlusSyllablesAndUsesFallbackText() {
        val lines = LyricsParser.parseLyricsPlus(
            Json.parseToJsonElement(
                """
                {
                  "lyrics": [
                    {"time": 1000, "duration": 900, "syllabus": [{"text": "Good "}, {"text": "morning"}]},
                    {"time": 2500, "text": "Sunshine", "syllabus": []}
                  ]
                }
                """.trimIndent(),
            ),
        )

        assertEquals(listOf("Good morning", "Sunshine"), lines.map(LyricLine::text))
        assertEquals(1_900L, lines.first().endMs)
    }

    @Test
    fun parsesTtmlWithoutIncludingBackgroundWords() {
        val lines = LyricsParser.parseTtml(
            """
                <tt xmlns:ttm="http://www.w3.org/ns/ttml#metadata">
                  <body><div>
                    <p begin="00:00:01.200" end="00:00:02.400">Hello <span>world</span><span ttm:role="x-bg">echo</span></p>
                  </div></body>
                </tt>
            """.trimIndent(),
        )

        assertEquals(1_200L, lines.single().startMs)
        assertEquals(2_400L, lines.single().endMs)
        assertEquals("Hello world", lines.single().text)
    }

    @Test
    fun lyricPreviewShowsCurrentAndNextLineOnly() {
        val lines = listOf(
            LyricLine(0, "Previous"),
            LyricLine(2_000, "Current"),
            LyricLine(4_000, "Next"),
            LyricLine(6_000, "Later"),
        )

        assertEquals(
            listOf("Current", "Next"),
            previewLyricLines(lines, 2_500).map(LyricLine::text),
        )
    }

    @Test
    fun lyricPreviewStartsAtFirstLineBeforeLyricsBegin() {
        val lines = listOf(LyricLine(1_000, "First"), LyricLine(3_000, "Second"))

        assertEquals(listOf("First", "Second"), previewLyricLines(lines, 0).map(LyricLine::text))
        assertEquals(emptyList(), previewLyricLines(emptyList(), 0))
    }
}
