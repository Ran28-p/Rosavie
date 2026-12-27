package com.blueskyran.rosavie

import com.metrolist.innertube.YouTube
import com.metrolist.innertubex.InnerTubeLogger
import com.metrolist.innertubex.cipher.PlayerConfigRepository
import com.metrolist.innertubex.cipher.RemotePlayerConfigStore
import com.metrolist.innertubex.cipher.YouTubeCipherService
import com.metrolist.innertubex.extraction.AudioQuality
import com.metrolist.innertubex.extraction.ContentHints
import com.metrolist.innertubex.extraction.ExtractedStream
import com.metrolist.innertubex.extraction.InnerTubeExtractor
import com.metrolist.innertubex.extraction.YtConfigParserImpl
import java.util.UUID

internal class YouTubeStreamResolver {
    private val transport = YouTube.extractionTransport()
    private val logger = InnerTubeLogger { event ->
        System.getLogger("Rosavie.YouTube").log(System.Logger.Level.DEBUG, event.toString())
    }
    private val repository = InMemoryPlayerConfigRepository()
    private val configStore = RemotePlayerConfigStore(transport.httpClient, repository, logger)
    private val cipherService = YouTubeCipherService(transport.httpClient, configStore, logger)
    private val configParser = YtConfigParserImpl(
        transport.httpClient,
        transport.innerTube,
        configStore,
        logger,
    )
    private val extractor = InnerTubeExtractor(
        configParser,
        cipherService,
        transport.innerTube,
    )

    suspend fun resolveAudioStream(
        videoId: String,
        qualityPreset: AudioQualityPreset = AudioQualityPreset.HI_FI,
    ): ExtractedStream {
        require(videoId.isNotBlank()) { "Video ID tidak boleh kosong." }
        val extractorQuality = when (qualityPreset) {
            AudioQualityPreset.STANDARD -> AudioQuality.LOW
            AudioQualityPreset.HI_FI -> AudioQuality.HIGH
        }
        return extractor.extract(
            videoId,
            ContentHints().withStreamCapabilities(false, false, true),
            emptySet(),
            extractorQuality,
            UUID.randomUUID().toString(),
        ) ?: throw IllegalStateException("YouTube tidak menyediakan stream audio untuk lagu ini.")
    }

    private class InMemoryPlayerConfigRepository : PlayerConfigRepository {
        override val enabled = true
        override val sourceUrl = PLAYER_CONFIG_URL
        override val defaultSourceUrl = PLAYER_CONFIG_URL
        @Volatile
        override var cachedJson: String = ""
        @Volatile
        override var cachedAtMs: Long = 0L
        @Volatile
        override var cachedSourceUrl: String = ""
        @Volatile
        override var cachedEtag: String = ""

        private companion object {
            const val PLAYER_CONFIG_URL =
                "https://raw.githubusercontent.com/ZemerTeam/zemer-cipher/master/library/src/main/assets/player_configs.json"
        }
    }
}
