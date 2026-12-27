package com.blueskyran.rosavie

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.async
import kotlinx.coroutines.runInterruptible
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import java.util.concurrent.ConcurrentHashMap
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.longOrNull
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.IOException
import java.io.StringReader
import java.net.URI
import java.net.URLEncoder
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.nio.charset.StandardCharsets
import java.nio.file.Files
import java.nio.file.Path
import java.security.MessageDigest
import java.time.Duration
import java.util.zip.GZIPInputStream
import java.util.zip.GZIPOutputStream
import javax.xml.parsers.DocumentBuilderFactory
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import org.w3c.dom.Element
import org.w3c.dom.Node
import org.xml.sax.InputSource

internal sealed interface LyricsOutcome {
    data class Found(val source: String, val lines: List<LyricLine>) : LyricsOutcome
    data object NotFound : LyricsOutcome
    data class Failed(val message: String) : LyricsOutcome
}

@Serializable
internal data class LyricLine(
    val startMs: Long,
    val text: String,
    val endMs: Long = 0,
)

@Serializable
private data class CachedLyricsDocument(
    val source: String,
    val lines: List<LyricLine>,
)

internal data class TrackLyricsState(
    val isLoading: Boolean = false,
    val source: String? = null,
    val lines: List<LyricLine> = emptyList(),
    val message: String? = null,
)

internal fun previewLyricLines(lines: List<LyricLine>, positionMs: Long): List<LyricLine> {
    if (lines.isEmpty()) return emptyList()
    val activeIndex = lines.indexOfLast { it.startMs <= positionMs }.coerceAtLeast(0)
    return lines.drop(activeIndex).take(2)
}

internal class LyricsRepository(
    private val providerTimeoutMs: Long = PROVIDER_TIMEOUT_MS,
    private val cacheDirectory: Path? = null,
    private val httpGet: (suspend (String) -> String)? = null,
) {
    private val resolvedCacheDirectory: Path? = cacheDirectory ?: if (httpGet == null) defaultCacheDirectory() else null
    private val client = HttpClient.newBuilder()
        .connectTimeout(Duration.ofSeconds(4))
        .followRedirects(HttpClient.Redirect.NORMAL)
        .build()
    private val requestScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val cache = ConcurrentHashMap<String, LyricsOutcome>()
    private val inFlight = ConcurrentHashMap<String, Deferred<LyricsOutcome>>()
    private val json = Json {
        encodeDefaults = true
        ignoreUnknownKeys = true
    }

    suspend fun findLyrics(track: MusicTrack, preferredSource: String? = null): LyricsOutcome {
        val key = cacheKey(track, preferredSource)
        cache[key]?.let { return it }
        readDiskCache(key)?.let { cached ->
            cache[key] = cached
            return cached
        }
        val request = inFlight.computeIfAbsent(key) {
            requestScope.async {
                lookup(track, preferredSource)
            }
        }
        return try {
            request.await().also { outcome ->
                if (outcome is LyricsOutcome.Found || outcome is LyricsOutcome.NotFound) {
                    cache[key] = outcome
                    if (outcome is LyricsOutcome.Found) writeDiskCache(key, outcome)
                }
            }
        } finally {
            inFlight.remove(key, request)
        }
    }

    fun loadLocalLyrics(path: Path, track: MusicTrack? = null): LyricsOutcome {
        if (!Files.isRegularFile(path)) return LyricsOutcome.Failed("File lirik tidak ditemukan.")
        val content = try {
            Files.readString(path, StandardCharsets.UTF_8)
        } catch (failure: IOException) {
            return LyricsOutcome.Failed(failure.message ?: "Gagal membaca file lirik.")
        }
        val parsed = LyricsParser.parseLrc(content).validated()
        if (parsed.isEmpty()) return LyricsOutcome.NotFound
        val outcome = LyricsOutcome.Found("Local LRC", parsed)
        if (track != null) {
            val key = cacheKey(track, null)
            cache[key] = outcome
            writeDiskCache(key, outcome)
        }
        return outcome
    }

    private suspend fun lookup(track: MusicTrack, preferredSource: String?): LyricsOutcome = withContext(Dispatchers.IO) {
        val errors = mutableListOf<String>()
        val providers: List<Pair<String, suspend () -> List<LyricLine>>> = listOf(
            "BetterLyrics" to { betterLyrics(track) },
            "LyricsPlus" to { lyricsPlus(track) },
            "LrcLib" to { lrclib(track) },
        )
        val attempts = providers.sortedBy { (provider, _) -> if (provider.equals(preferredSource, ignoreCase = true)) 0 else 1 }

        for ((provider, lookup) in attempts) {
            try {
                val lines = withTimeout(providerTimeoutMs) { lookup() }.validated()
                if (lines.isNotEmpty()) return@withContext LyricsOutcome.Found(provider, lines)
            } catch (cancelled: CancellationException) {
                if (cancelled is TimeoutCancellationException) errors += "$provider: timeout" else throw cancelled
            } catch (interrupted: InterruptedException) {
                Thread.currentThread().interrupt()
                throw CancellationException("Lyrics lookup interrupted", interrupted)
            } catch (failure: IOException) {
                errors += "$provider: ${failure.message ?: "request failed"}"
            } catch (failure: SerializationException) {
                errors += "$provider: invalid response"
            } catch (failure: javax.xml.parsers.ParserConfigurationException) {
                errors += "$provider: invalid TTML parser configuration"
            } catch (failure: org.xml.sax.SAXException) {
                errors += "$provider: invalid TTML document"
            }
        }

        if (errors.isEmpty()) LyricsOutcome.NotFound else LyricsOutcome.Failed(errors.joinToString("; "))
    }

    private fun cacheKey(track: MusicTrack, preferredSource: String?): String =
        listOf(track.videoId, track.title, track.artist, track.durationSeconds ?: 0, preferredSource.orEmpty().lowercase()).joinToString("|")

    private fun diskCacheFile(key: String): Path? {
        val dir = resolvedCacheDirectory ?: return null
        val digest = MessageDigest.getInstance("SHA-256").digest(key.toByteArray(StandardCharsets.UTF_8))
        val hex = digest.joinToString("") { "%02x".format(it) }
        return dir.resolve("$hex.json.gz")
    }

    private fun readDiskCache(key: String): LyricsOutcome.Found? {
        val file = diskCacheFile(key) ?: return null
        if (!Files.isRegularFile(file)) return null
        return runCatching {
            val bytes = Files.readAllBytes(file)
            val text = GZIPInputStream(ByteArrayInputStream(bytes)).use { gzip ->
                gzip.readBytes().toString(StandardCharsets.UTF_8)
            }
            val doc = json.decodeFromString<CachedLyricsDocument>(text)
            val validLines = doc.lines.validated()
            if (validLines.isEmpty()) null else LyricsOutcome.Found(doc.source, validLines)
        }.getOrNull()
    }

    private fun writeDiskCache(key: String, outcome: LyricsOutcome.Found) {
        val file = diskCacheFile(key) ?: return
        runCatching {
            Files.createDirectories(file.parent)
            val payload = json.encodeToString(CachedLyricsDocument(outcome.source, outcome.lines))
            val out = ByteArrayOutputStream()
            GZIPOutputStream(out).use { gzip ->
                gzip.write(payload.toByteArray(StandardCharsets.UTF_8))
            }
            Files.write(file, out.toByteArray())
        }
    }

    private fun List<LyricLine>.validated(): List<LyricLine> {
        if (isEmpty() || size > MAX_LINES) return emptyList()
        if (any { it.startMs < 0 || it.text.isBlank() }) return emptyList()
        if (zipWithNext().any { (a, b) -> b.startMs < a.startMs }) return emptyList()
        return map { it.copy(text = it.text.trim()) }
    }

    private suspend fun betterLyrics(track: MusicTrack): List<LyricLine> {
        val query = buildString {
            append("s=").append(track.title.encoded())
            append("&a=").append(track.artist.encoded())
            track.durationSeconds?.takeIf { it > 0 }?.let { append("&d=").append(it) }
        }
        val body = request("https://lyrics-api.boidu.dev/getLyrics?$query")
        val ttml = Json.parseToJsonElement(body).jsonObject["ttml"]?.stringValue() ?: return emptyList()
        return LyricsParser.parseTtml(ttml)
    }

    private suspend fun lyricsPlus(track: MusicTrack): List<LyricLine> {
        val query = buildString {
            append("title=").append(track.title.encoded())
            append("&artist=").append(track.artist.encoded())
            track.durationSeconds?.takeIf { it > 0 }?.let { append("&duration=").append(it) }
        }
        val mirrors = listOf(
            "https://lyricsplus.prjktla.my.id",
            "https://lyricsplus.binimum.org",
            "https://lyricsplus.atomix.one",
            "https://lyricsplus.prjktla.workers.dev",
        )
        var lastFailure: IOException? = null
        for (mirror in mirrors) {
            try {
                val body = request("$mirror/v2/lyrics/get?$query")
                val lines = LyricsParser.parseLyricsPlus(Json.parseToJsonElement(body))
                if (lines.isNotEmpty()) return lines
            } catch (failure: IOException) {
                lastFailure = failure
            } catch (failure: SerializationException) {
                lastFailure = IOException("invalid LyricsPlus response", failure)
            }
        }
        if (lastFailure != null) throw lastFailure
        return emptyList()
    }

    private suspend fun lrclib(track: MusicTrack): List<LyricLine> {
        val query = buildString {
            append("track_name=").append(track.title.encoded())
            append("&artist_name=").append(track.artist.encoded())
            track.durationSeconds?.takeIf { it > 0 }?.let { append("&duration=").append(it) }
        }
        val body = request("https://lrclib.net/api/get?$query")
        val synced = Json.parseToJsonElement(body).jsonObject["syncedLyrics"]?.stringValue()
        return synced?.let(LyricsParser::parseLrc).orEmpty()
    }

    private suspend fun request(url: String): String = httpGet?.invoke(url) ?: defaultHttpGet(url)

    private suspend fun defaultHttpGet(url: String): String = runInterruptible(Dispatchers.IO) {
        val request = HttpRequest.newBuilder(URI.create(url))
            .timeout(Duration.ofSeconds(5))
            .header("User-Agent", "RosavieDesktop/2.0")
            .GET()
            .build()
        val response = client.send(request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8))
        if (response.statusCode() !in 200..299) {
            throw IOException("HTTP ${response.statusCode()}")
        }
        response.body()
    }

    private fun String.encoded(): String = URLEncoder.encode(this, StandardCharsets.UTF_8)

    private companion object {
        const val PROVIDER_TIMEOUT_MS = 2_500L
        const val MAX_LINES = 2_000

        fun defaultCacheDirectory(): Path = Path.of(
            System.getenv("APPDATA")?.takeIf(String::isNotBlank) ?: System.getProperty("user.home"),
        ).resolve("Rosavie").resolve("lyrics_cache")
    }

    private fun kotlinx.serialization.json.JsonElement.stringValue(): String? =
        (this as? JsonPrimitive)?.contentOrNull
}

internal object LyricsParser {
    fun parseLyricsPlus(root: kotlinx.serialization.json.JsonElement): List<LyricLine> {
        val rows = (root as? JsonObject)?.get("lyrics") as? JsonArray ?: return emptyList()
        val parsed = rows.mapNotNull { element ->
            val row = element as? JsonObject ?: return@mapNotNull null
            val start = row["time"]?.longValue() ?: return@mapNotNull null
            val duration = row["duration"]?.longValue() ?: 0L
            val syllables = (row["syllabus"] as? JsonArray).orEmpty()
                .mapNotNull { (it as? JsonObject)?.get("text")?.stringValue() }
                .joinToString("")
            val text = (if (syllables.isBlank()) row["text"]?.stringValue().orEmpty() else syllables)
                .replace(Regex("\\s+"), " ")
                .trim()
            if (text.isBlank()) null else LyricLine(start, text, if (duration > 0) start + duration else 0)
        }
        return addLineEnds(parsed.sortedBy(LyricLine::startMs))
    }

    fun parseLrc(lrc: String): List<LyricLine> {
        val timestamp = Regex("""\[(\d{1,2}):(\d{2})(?:[.:](\d{1,3}))?]""")
        val parsed = lrc.lineSequence().flatMap { line ->
            val matches = timestamp.findAll(line).toList()
            val text = timestamp.replace(line, "").trim()
            if (text.isEmpty()) return@flatMap emptySequence()
            matches.asSequence().mapNotNull { match ->
                val minutes = match.groupValues[1].toLongOrNull() ?: return@mapNotNull null
                val seconds = match.groupValues[2].toLongOrNull() ?: return@mapNotNull null
                val fractionText = match.groupValues[3]
                val fractionMs = when (fractionText.length) {
                    1 -> fractionText.toLongOrNull()?.times(100) ?: 0L
                    2 -> fractionText.toLongOrNull()?.times(10) ?: 0L
                    3 -> fractionText.toLongOrNull() ?: 0L
                    else -> 0L
                }
                LyricLine((minutes * 60 + seconds) * 1000 + fractionMs, text)
            }
        }.sortedBy(LyricLine::startMs).toList()
        return addLineEnds(parsed)
    }

    fun parseTtml(xml: String): List<LyricLine> {
        val factory = DocumentBuilderFactory.newInstance().apply {
            setFeature("http://apache.org/xml/features/disallow-doctype-decl", true)
            setFeature("http://xml.org/sax/features/external-general-entities", false)
            setFeature("http://xml.org/sax/features/external-parameter-entities", false)
            isXIncludeAware = false
            isExpandEntityReferences = false
        }
        val document = factory.newDocumentBuilder().parse(InputSource(StringReader(xml)))
        val paragraphs = document.getElementsByTagName("p")
        val parsed = buildList {
            for (index in 0 until paragraphs.length) {
                val paragraph = paragraphs.item(index) as? Element ?: continue
                val start = parseTime(paragraph.getAttribute("begin")) ?: continue
                val end = parseTime(paragraph.getAttribute("end")) ?: 0L
                val text = paragraphText(paragraph).replace(Regex("\\s+"), " ").trim()
                if (text.isNotBlank()) add(LyricLine(start, text, end))
            }
        }.sortedBy(LyricLine::startMs)
        return addLineEnds(parsed)
    }

    private fun paragraphText(node: Node): String = buildString {
        fun appendText(current: Node) {
            var child = current.firstChild
            while (child != null) {
                if (child.nodeType == Node.TEXT_NODE) {
                    append(child.nodeValue)
                } else if (child.nodeType == Node.ELEMENT_NODE) {
                    val element = child as Element
                    if (element.getAttribute("ttm:role") != "x-bg") appendText(element)
                }
                child = child.nextSibling
            }
        }
        appendText(node)
    }

    private fun parseTime(value: String): Long? {
        val normalized = value.trim().removeSuffix("s")
        if (normalized.isEmpty()) return null
        if (normalized.contains(':')) {
            val parts = normalized.split(':')
            if (parts.size != 3) return null
            val hours = parts[0].toLongOrNull() ?: return null
            val minutes = parts[1].toLongOrNull() ?: return null
            val seconds = parts[2].toDoubleOrNull() ?: return null
            return ((hours * 3600 + minutes * 60 + seconds) * 1000).toLong()
        }
        val seconds = normalized.toDoubleOrNull() ?: return null
        return (seconds * 1000).toLong()
    }

    private fun addLineEnds(lines: List<LyricLine>): List<LyricLine> =
        lines.mapIndexed { index, line ->
            val nextStart = lines.getOrNull(index + 1)?.startMs
            line.copy(endMs = line.endMs.takeIf { it > line.startMs } ?: nextStart ?: line.startMs + 4000)
        }

    private fun kotlinx.serialization.json.JsonElement.stringValue(): String? =
        (this as? JsonPrimitive)?.contentOrNull

    private fun kotlinx.serialization.json.JsonElement.longValue(): Long? =
        (this as? JsonPrimitive)?.longOrNull
}
