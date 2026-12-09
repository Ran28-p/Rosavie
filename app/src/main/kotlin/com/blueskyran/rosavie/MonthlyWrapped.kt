package com.blueskyran.rosavie

import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.nio.channels.FileChannel
import java.nio.charset.StandardCharsets
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.StandardCopyOption
import java.nio.file.StandardOpenOption
import java.time.LocalDate
import java.time.YearMonth

internal const val MIN_LISTENING_SECONDS = 30L
@Serializable internal data class ListeningTrackStat(val track: MusicTrack, val playCount: Long = 0, val listeningSeconds: Long = 0)
@Serializable internal data class ListeningArtistStat(val artist: String, val playCount: Long = 0, val listeningSeconds: Long = 0)
@Serializable internal data class ListeningDayStat(val date: String, val listeningSeconds: Long = 0)
@Serializable internal data class MonthlyListeningData(val month: String, val totalListeningSeconds: Long = 0, val qualifiedPlayCount: Long = 0, val tracks: List<ListeningTrackStat> = emptyList(), val artists: List<ListeningArtistStat> = emptyList(), val days: List<ListeningDayStat> = emptyList())
@Serializable internal data class MonthlyListeningDocument(val schemaVersion: Int = 1, val months: List<MonthlyListeningData> = emptyList())
internal data class MonthlyWrappedReport(val month: YearMonth, val totalListeningSeconds: Long, val qualifiedPlayCount: Long, val topSongs: List<ListeningTrackStat>, val topArtists: List<ListeningArtistStat>, val dailyActivity: List<ListeningDayStat>, val mood: WrappedMood) { val hasEnoughData get() = qualifiedPlayCount > 0 && topSongs.isNotEmpty() }
internal enum class WrappedMood(val hashtag: String) { NOSTALGIC("#NOSTALGIC"), HEARTBROKEN("#HEARTBROKEN"), HAPPY("#HAPPY"), PEACEFUL("#PEACEFUL"), ENERGETIC("#ENERGETIC"), MIXED("#MIXED"), UNDEFINED("#UNDEFINED") }

internal object WrappedMoodClassifier {
    private val buckets = linkedMapOf(WrappedMood.NOSTALGIC to setOf("nostalgia", "oldies", "classic", "memory"), WrappedMood.HEARTBROKEN to setOf("sad", "heartbreak", "broken", "alone", "galau", "patah hati"), WrappedMood.HAPPY to setOf("happy", "joy", "smile", "sunshine", "love", "bahagia"), WrappedMood.PEACEFUL to setOf("calm", "peace", "acoustic", "sleep", "relax", "tenang"), WrappedMood.ENERGETIC to setOf("dance", "party", "rock", "workout", "energy", "remix"))
    fun classify(tracks: List<ListeningTrackStat>): WrappedMood {
        val scores = buckets.mapValues { (_, words) -> tracks.sumOf { stat -> stat.playCount * words.count("${stat.track.title} ${stat.track.artist}".lowercase()::contains) } }
        val best = scores.maxByOrNull { it.value } ?: return WrappedMood.UNDEFINED
        return if (best.value <= 0) WrappedMood.UNDEFINED else if (scores.values.count { it == best.value } > 1) WrappedMood.MIXED else best.key
    }
}

internal class MonthlyListeningStore(private val path: Path) {
    private val lock = Any(); private var document = load()
    fun record(track: MusicTrack, listenedSeconds: Long, at: LocalDate, qualifiedPlay: Boolean) {
        if (listenedSeconds <= 0 || track.videoId.isBlank() || track.title.isBlank() || track.artist.isBlank()) return
        synchronized(lock) {
            val key = YearMonth.from(at).toString(); val month = document.months.firstOrNull { it.month == key } ?: MonthlyListeningData(key)
            val oldTrack = month.tracks.firstOrNull { it.track.videoId == track.videoId }; val oldArtist = month.artists.firstOrNull { it.artist == track.artist }; val oldDay = month.days.firstOrNull { it.date == at.toString() }
            val updated = month.copy(totalListeningSeconds = month.totalListeningSeconds + listenedSeconds, qualifiedPlayCount = month.qualifiedPlayCount + if (qualifiedPlay) 1 else 0,
                tracks = listOf((oldTrack ?: ListeningTrackStat(track)).copy(track = track, playCount = (oldTrack?.playCount ?: 0) + if (qualifiedPlay) 1 else 0, listeningSeconds = (oldTrack?.listeningSeconds ?: 0) + listenedSeconds)) + month.tracks.filterNot { it.track.videoId == track.videoId },
                artists = listOf((oldArtist ?: ListeningArtistStat(track.artist)).copy(playCount = (oldArtist?.playCount ?: 0) + if (qualifiedPlay) 1 else 0, listeningSeconds = (oldArtist?.listeningSeconds ?: 0) + listenedSeconds)) + month.artists.filterNot { it.artist == track.artist },
                days = listOf((oldDay ?: ListeningDayStat(at.toString())).copy(listeningSeconds = (oldDay?.listeningSeconds ?: 0) + listenedSeconds)) + month.days.filterNot { it.date == at.toString() })
            document = document.copy(months = listOf(updated) + document.months.filterNot { it.month == key }); save()
        }
    }
    fun report(month: YearMonth): MonthlyWrappedReport {
        val data = synchronized(lock) { document.months.firstOrNull { it.month == month.toString() } ?: MonthlyListeningData(month.toString()) }
        return MonthlyWrappedReport(month, data.totalListeningSeconds, data.qualifiedPlayCount, data.tracks.sortedWith(compareByDescending<ListeningTrackStat> { it.playCount }.thenByDescending { it.listeningSeconds }.thenBy { it.track.title }).take(5), data.artists.sortedWith(compareByDescending<ListeningArtistStat> { it.playCount }.thenByDescending { it.listeningSeconds }.thenBy { it.artist }).take(10), data.days.sortedBy { it.date }, WrappedMoodClassifier.classify(data.tracks))
    }
    fun months() = synchronized(lock) { document.months.mapNotNull { runCatching { YearMonth.parse(it.month) }.getOrNull() }.sortedDescending() }
    private fun load(): MonthlyListeningDocument {
        val primary = readDocument(path)
        if (primary != null) return primary
        val backup = path.resolveSibling("${path.fileName}.bak")
        return readDocument(backup) ?: MonthlyListeningDocument()
    }
    private fun readDocument(source: Path): MonthlyListeningDocument? = try {
        if (Files.isRegularFile(source)) json.decodeFromString<MonthlyListeningDocument>(Files.readString(source, StandardCharsets.UTF_8)) else null
    } catch (_: Exception) { null }
    private fun save() {
        Files.createDirectories(path.toAbsolutePath().parent)
        val tmp = path.resolveSibling("${path.fileName}.tmp")
        val backup = path.resolveSibling("${path.fileName}.bak")
        Files.writeString(tmp, json.encodeToString(document), StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)
        FileChannel.open(tmp, StandardOpenOption.WRITE).use { it.force(true) }
        if (Files.isRegularFile(path)) {
            Files.copy(path, backup, StandardCopyOption.REPLACE_EXISTING)
            FileChannel.open(backup, StandardOpenOption.WRITE).use { it.force(true) }
        }
        try { Files.move(tmp, path, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE) } catch (_: Exception) { Files.move(tmp, path, StandardCopyOption.REPLACE_EXISTING) }
    }
    private companion object { val json = Json { encodeDefaults = true; ignoreUnknownKeys = true } }
}

internal fun defaultWrappedPath() = Path.of(System.getenv("APPDATA")?.takeIf(String::isNotBlank) ?: System.getProperty("user.home"), "Rosavie", "monthly-listening.json")

internal fun qualifiedPlayThresholdSeconds(durationSeconds: Long): Long = if (durationSeconds in 1..59) ((durationSeconds + 1) / 2).coerceAtLeast(1) else MIN_LISTENING_SECONDS

internal class ListeningStatisticsTracker(
    private val store: MonthlyListeningStore,
    private val clock: java.time.Clock = java.time.Clock.systemDefaultZone(),
    private val onRecorded: () -> Unit = {},
) {
    private var sessionId: String? = null
    private var track: MusicTrack? = null
    private var ready = false
    private var lastPositionMs = 0L
    private var listenedMs = 0L
    private var failed = false
    private val qualifiedSessions = LinkedHashSet<String>()

    fun onState(state: PlaybackState) {
        val current = state.current
        val id = if (current == null) null else "${state.playbackRequestId}:${current.videoId}"
        if (id != sessionId) { flush(); sessionId = id; track = current; ready = false; lastPositionMs = state.positionMs; listenedMs = 0; failed = false }
        if (current == null) return
        if (state.error != null) failed = true
        if (!state.isPlaying && state.positionMs == 0L && state.durationMs == 0L && !ready) return
        if (state.isPlaying || state.positionMs > 0L) ready = true
        if (ready && state.isPlaying && !failed) {
            val delta = state.positionMs - lastPositionMs
            if (delta in 1..5000) listenedMs += delta
        }
        lastPositionMs = state.positionMs
    }

    fun flush() {
        val item = track ?: return
        val id = sessionId
        val seconds = listenedMs / 1000
        val qualified = !failed && id != null && id !in qualifiedSessions && seconds >= qualifiedPlayThresholdSeconds(item.durationSeconds?.toLong() ?: 0L)
        if (qualified && id != null) {
            qualifiedSessions += id
            if (qualifiedSessions.size > 512) {
                val iterator = qualifiedSessions.iterator()
                if (iterator.hasNext()) {
                    iterator.next()
                    iterator.remove()
                }
            }
        }
        if (!failed && seconds > 0) {
            store.record(item, seconds, LocalDate.now(clock), qualified)
            onRecorded()
        }
        listenedMs = 0; lastPositionMs = 0
    }

    fun closeSession() { flush(); sessionId = null; track = null; ready = false; failed = false }
}

