package com.blueskyran.rosavie

import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.util.Locale

internal enum class WrappedStoryCard {
    INTRO,
    TOTAL_LISTENING,
    TOP_SONG,
    TOP_ARTIST,
    MOOD,
    ACTIVE_DAY,
    CLOSING,
}

internal data class WrappedStoryState(
    val isOpen: Boolean = false,
    val cardIndex: Int = 0,
    val cards: List<WrappedStoryCard> = WrappedStoryCard.entries,
) {
    val cardCount: Int get() = cards.size
    val currentCard: WrappedStoryCard get() = cards[cardIndex.coerceIn(0, cards.lastIndex)]
    val canGoPrevious: Boolean get() = isOpen && cardIndex > 0
    val canGoNext: Boolean get() = isOpen && cardIndex < cards.lastIndex

    fun open(report: MonthlyWrappedReport): WrappedStoryState {
        if (!report.hasEnoughData) return close()
        return copy(isOpen = true, cardIndex = 0)
    }

    fun next(): WrappedStoryState =
        if (!isOpen) this else copy(cardIndex = (cardIndex + 1).coerceAtMost(cards.lastIndex))

    fun previous(): WrappedStoryState =
        if (!isOpen) this else copy(cardIndex = (cardIndex - 1).coerceAtLeast(0))

    fun close(): WrappedStoryState = copy(isOpen = false, cardIndex = 0)
}

internal data class MonthlyWrappedUiModel(
    val month: YearMonth,
    val monthLabel: String,
    val totalListeningSeconds: Long,
    val totalListeningLabel: String,
    val qualifiedPlayCount: Long,
    val hasEnoughData: Boolean,
    val isPartialData: Boolean,
    val topSong: ListeningTrackStat?,
    val topSongs: List<ListeningTrackStat>,
    val topArtist: ListeningArtistStat?,
    val topArtists: List<ListeningArtistStat>,
    val dailyActivity: List<ListeningDayStat>,
    val mostActiveDay: ListeningDayStat?,
    val maxDailySeconds: Long,
    val mood: WrappedMood,
) {
    companion object {
        fun from(report: MonthlyWrappedReport): MonthlyWrappedUiModel {
            val hasEnoughData = report.hasEnoughData
            val isPartialData = !hasEnoughData && report.totalListeningSeconds > 0L
            val mostActiveDay = if (hasEnoughData) {
                report.dailyActivity.maxWithOrNull(
                    compareBy<ListeningDayStat> { it.listeningSeconds }.thenBy { it.date },
                )
            } else {
                null
            }
            return MonthlyWrappedUiModel(
                month = report.month,
                monthLabel = wrappedMonthLabel(report.month),
                totalListeningSeconds = report.totalListeningSeconds,
                totalListeningLabel = formatListeningDuration(report.totalListeningSeconds),
                qualifiedPlayCount = report.qualifiedPlayCount,
                hasEnoughData = hasEnoughData,
                isPartialData = isPartialData,
                topSong = if (hasEnoughData) report.topSongs.firstOrNull() else null,
                topSongs = if (hasEnoughData) report.topSongs else emptyList(),
                topArtist = if (hasEnoughData) report.topArtists.firstOrNull() else null,
                topArtists = if (hasEnoughData) report.topArtists else emptyList(),
                dailyActivity = report.dailyActivity,
                mostActiveDay = mostActiveDay,
                maxDailySeconds = report.dailyActivity.maxOfOrNull { it.listeningSeconds } ?: 0L,
                mood = report.mood,
            )
        }
    }
}

private val wrappedMonthFormatter = DateTimeFormatter.ofPattern("MMMM yyyy", Locale.forLanguageTag("id-ID"))
private val wrappedDayFormatter = DateTimeFormatter.ofPattern("d MMM", Locale.forLanguageTag("id-ID"))

internal fun wrappedMonthLabel(month: YearMonth): String =
    month.atDay(1).format(wrappedMonthFormatter)
        .replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.forLanguageTag("id-ID")) else it.toString() }

internal fun wrappedDayLabel(isoDate: String): String =
    runCatching { LocalDate.parse(isoDate).format(wrappedDayFormatter) }.getOrElse { isoDate }

internal fun moveWrappedMonth(
    selected: YearMonth,
    deltaMonths: Long,
    today: YearMonth = YearMonth.now(),
): YearMonth {
    val candidate = selected.plusMonths(deltaMonths)
    return if (candidate.isAfter(today)) today else candidate
}

internal fun formatListeningDuration(seconds: Long): String {
    val safeSeconds = seconds.coerceAtLeast(0L)
    if (safeSeconds < 60L) return "$safeSeconds detik"
    val hours = safeSeconds / 3600L
    val minutes = (safeSeconds % 3600L) / 60L
    val remainingSeconds = safeSeconds % 60L
    return when {
        hours > 0L && minutes > 0L -> "$hours jam $minutes menit"
        hours > 0L -> "$hours jam"
        remainingSeconds > 0L -> "$minutes menit $remainingSeconds detik"
        else -> "$minutes menit"
    }
}
