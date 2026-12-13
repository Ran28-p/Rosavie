package com.blueskyran.rosavie

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.TextUnit

private const val DEFAULT_LINE_DURATION_MS = 3_500L
private val WORD_REGEX = Regex("""\S+""")

/** Resolves the effective end timestamp for [lineIndex] using explicit endMs, next line start, or track duration. */
internal fun resolveLineEndMs(
    lines: List<LyricLine>,
    lineIndex: Int,
    trackDurationMs: Long,
): Long {
    val line = lines.getOrNull(lineIndex) ?: return 0L
    if (line.endMs > line.startMs) return line.endMs
    val nextStart = lines.getOrNull(lineIndex + 1)?.startMs
    if (nextStart != null && nextStart > line.startMs) return nextStart
    if (trackDurationMs > line.startMs) return trackDurationMs
    return line.startMs + DEFAULT_LINE_DURATION_MS
}

/** Computes the active word index in [text] weighted by word character length across [startMs]..[endMs]. */
internal fun computeActiveWordIndex(
    text: String,
    positionMs: Long,
    startMs: Long,
    endMs: Long,
): Int {
    if (positionMs < startMs) return -1
    val words = WORD_REGEX.findAll(text).toList()
    if (words.isEmpty()) return -1
    val duration = (endMs - startMs).coerceAtLeast(1L)
    val progress = ((positionMs - startMs).toDouble() / duration.toDouble()).coerceIn(0.0, 1.0)
    val totalChars = words.sumOf { it.value.length.coerceAtLeast(1) }.coerceAtLeast(1)
    val targetChar = progress * totalChars
    var cumulative = 0
    for (index in words.indices) {
        cumulative += words[index].value.length.coerceAtLeast(1)
        if (targetChar < cumulative) return index
    }
    return words.lastIndex
}

/** Builds a karaoke-styled [AnnotatedString] highlighting sung, active, and upcoming words. */
internal fun buildKaraokeAnnotatedString(
    text: String,
    activeWordIndex: Int,
    sungColor: Color,
    activeColor: Color,
    upcomingColor: Color,
    activeWeight: FontWeight = FontWeight.Bold,
): AnnotatedString = buildAnnotatedString {
    append(text)
    if (activeWordIndex < 0) {
        addStyle(SpanStyle(color = upcomingColor), 0, text.length)
        return@buildAnnotatedString
    }
    val words = WORD_REGEX.findAll(text).toList()
    words.forEachIndexed { index, match ->
        val style = when {
            index < activeWordIndex -> SpanStyle(color = sungColor)
            index == activeWordIndex -> SpanStyle(color = activeColor, fontWeight = activeWeight)
            else -> SpanStyle(color = upcomingColor)
        }
        addStyle(style, match.range.first, match.range.last + 1)
    }
}

/** Renders a lyric line with word-by-word karaoke highlighting when [isActiveLine] is true. */
@Composable
internal fun KaraokeLyricText(
    line: LyricLine,
    lineEndMs: Long,
    positionMs: Long,
    isActiveLine: Boolean,
    sungColor: Color,
    activeColor: Color,
    upcomingColor: Color,
    inactiveLineColor: Color,
    fontSize: TextUnit,
    lineHeight: TextUnit,
    fontWeight: FontWeight,
    maxLines: Int = Int.MAX_VALUE,
    overflow: TextOverflow = TextOverflow.Clip,
    modifier: Modifier = Modifier,
) {
    if (!isActiveLine) {
        Text(
            text = line.text,
            color = inactiveLineColor,
            fontSize = fontSize,
            lineHeight = lineHeight,
            fontWeight = fontWeight,
            maxLines = maxLines,
            overflow = overflow,
            modifier = modifier,
        )
        return
    }
    val activeWord = computeActiveWordIndex(
        text = line.text,
        positionMs = positionMs,
        startMs = line.startMs,
        endMs = lineEndMs,
    )
    Text(
        text = buildKaraokeAnnotatedString(
            text = line.text,
            activeWordIndex = activeWord,
            sungColor = sungColor,
            activeColor = activeColor,
            upcomingColor = upcomingColor,
        ),
        fontSize = fontSize,
        lineHeight = lineHeight,
        fontWeight = fontWeight,
        maxLines = maxLines,
        overflow = overflow,
        modifier = modifier,
    )
}
