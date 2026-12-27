package com.blueskyran.rosavie

import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.IOException
import java.nio.charset.StandardCharsets
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.StandardCopyOption

internal class AudioCache(
    private val cacheDirectory: Path = defaultDirectory(),
    private val maxBytesProvider: () -> Long = { DEFAULT_CAP_BYTES },
    private val nowProvider: () -> Long = System::currentTimeMillis,
) {
    private val lock = Any()
    private val json = Json {
        encodeDefaults = true
        ignoreUnknownKeys = true
    }

    @Serializable
    internal data class CachedAudioMetadata(
        val videoId: String,
        val extension: String,
        val mimeType: String? = null,
        val codecs: String? = null,
        val bitrateBps: Int? = null,
        val sampleRateHz: Int? = null,
        val bitDepth: Int? = null,
        val sizeBytes: Long = 0L,
        val lastAccessedEpochMs: Long = 0L,
    )

    fun contains(videoId: String): Boolean = synchronized(lock) {
        val safeId = sanitizeId(videoId) ?: return@synchronized false
        val meta = readMetadata(cacheDirectory.resolve("$safeId.meta.json")) ?: return@synchronized false
        val audioFile = cacheDirectory.resolve("$safeId${meta.extension}")
        Files.isRegularFile(audioFile) && Files.size(audioFile) > 0L
    }

    fun isManagedPath(file: Path): Boolean =
        file.toAbsolutePath().normalize().startsWith(cacheDirectory.toAbsolutePath().normalize())

    fun get(videoId: String): ResolvedAudioFile? = synchronized(lock) {
        val safeId = sanitizeId(videoId) ?: return@synchronized null
        val metaFile = cacheDirectory.resolve("$safeId.meta.json")
        val meta = readMetadata(metaFile) ?: return@synchronized null
        val audioFile = cacheDirectory.resolve("$safeId${meta.extension}")
        if (!Files.isRegularFile(audioFile) || Files.size(audioFile) <= 0L) {
            runCatching { Files.deleteIfExists(metaFile) }
            runCatching { Files.deleteIfExists(audioFile) }
            return@synchronized null
        }
        runCatching { writeMetadata(metaFile, meta.copy(lastAccessedEpochMs = nowProvider())) }
        ResolvedAudioFile(
            path = audioFile,
            streamInfo = AudioStreamInfo(
                mimeType = meta.mimeType,
                codecs = meta.codecs,
                bitrateBps = meta.bitrateBps,
                sampleRateHz = meta.sampleRateHz,
                bitDepth = meta.bitDepth,
            ),
        )
    }

    fun put(videoId: String, sourceFile: Path, streamInfo: AudioStreamInfo): Path = synchronized(lock) {
        val safeId = sanitizeId(videoId) ?: return@synchronized sourceFile
        if (!Files.isRegularFile(sourceFile) || Files.size(sourceFile) <= 0L) return@synchronized sourceFile
        val capBytes = maxBytesProvider().coerceAtLeast(0L)
        if (capBytes <= 0L) return@synchronized sourceFile

        Files.createDirectories(cacheDirectory)
        val ext = extensionFor(sourceFile, streamInfo.mimeType)
        val targetAudio = cacheDirectory.resolve("$safeId$ext")
        val targetMeta = cacheDirectory.resolve("$safeId.meta.json")

        val copiedSize = try {
            Files.copy(sourceFile, targetAudio, StandardCopyOption.REPLACE_EXISTING)
            Files.size(targetAudio)
        } catch (_: IOException) {
            return@synchronized sourceFile
        }

        val meta = CachedAudioMetadata(
            videoId = safeId,
            extension = ext,
            mimeType = streamInfo.mimeType,
            codecs = streamInfo.codecs,
            bitrateBps = streamInfo.bitrateBps,
            sampleRateHz = streamInfo.sampleRateHz,
            bitDepth = streamInfo.bitDepth,
            sizeBytes = copiedSize,
            lastAccessedEpochMs = nowProvider(),
        )
        runCatching { writeMetadata(targetMeta, meta) }
        trimLru(capBytes, protectedId = safeId)
        targetAudio
    }

    fun totalSizeBytes(): Long = synchronized(lock) {
        if (!Files.isDirectory(cacheDirectory)) return@synchronized 0L
        listEntries().sumOf { it.sizeBytes }
    }

    fun clear() = synchronized(lock) {
        if (!Files.isDirectory(cacheDirectory)) return@synchronized
        Files.list(cacheDirectory).use { stream ->
            stream.filter { Files.isRegularFile(it) }.forEach { runCatching { Files.deleteIfExists(it) } }
        }
    }

    private fun trimLru(capBytes: Long, protectedId: String? = null) {
        val entries = listEntries().sortedBy { it.meta.lastAccessedEpochMs }
        var total = entries.sumOf { it.sizeBytes }
        for (entry in entries) {
            if (total <= capBytes) break
            if (entry.meta.videoId == protectedId) continue
            runCatching { Files.deleteIfExists(entry.audioFile) }
            runCatching { Files.deleteIfExists(entry.metaFile) }
            total -= entry.sizeBytes
        }
    }

    private data class CacheEntry(
        val meta: CachedAudioMetadata,
        val metaFile: Path,
        val audioFile: Path,
        val sizeBytes: Long,
    )

    private fun listEntries(): List<CacheEntry> {
        if (!Files.isDirectory(cacheDirectory)) return emptyList()
        return Files.list(cacheDirectory).use { stream ->
            stream.filter { it.fileName.toString().endsWith(".meta.json") }
                .map { metaFile ->
                    val meta = readMetadata(metaFile) ?: return@map null
                    val audioFile = cacheDirectory.resolve("${meta.videoId}${meta.extension}")
                    val size = if (Files.isRegularFile(audioFile)) Files.size(audioFile) else 0L
                    CacheEntry(meta, metaFile, audioFile, size)
                }
                .toList()
                .filterNotNull()
        }
    }

    private fun readMetadata(metaFile: Path): CachedAudioMetadata? =
        if (!Files.isRegularFile(metaFile)) null
        else runCatching {
            json.decodeFromString<CachedAudioMetadata>(Files.readString(metaFile, StandardCharsets.UTF_8))
        }.getOrNull()

    private fun writeMetadata(metaFile: Path, meta: CachedAudioMetadata) {
        Files.writeString(metaFile, json.encodeToString(meta), StandardCharsets.UTF_8)
    }

    private fun extensionFor(sourceFile: Path, mimeType: String?): String {
        val name = sourceFile.fileName.toString().lowercase()
        return when {
            name.endsWith(".webm") || mimeType?.contains("webm", ignoreCase = true) == true -> ".webm"
            name.endsWith(".opus") -> ".opus"
            else -> ".m4a"
        }
    }

    private fun sanitizeId(videoId: String): String? =
        videoId.trim().replace(Regex("[^A-Za-z0-9_-]"), "").takeIf { it.isNotEmpty() }

    companion object {
        const val DEFAULT_CAP_BYTES = 2L * 1024L * 1024L * 1024L

        fun defaultDirectory(): Path = Path.of(
            System.getenv("APPDATA")?.takeIf(String::isNotBlank) ?: System.getProperty("user.home"),
        ).resolve("Rosavie").resolve("audio_cache")
    }
}
