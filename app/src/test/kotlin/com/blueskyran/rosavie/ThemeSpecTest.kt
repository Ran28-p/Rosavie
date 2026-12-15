package com.blueskyran.rosavie

import androidx.compose.ui.graphics.Color
import java.awt.image.BufferedImage
import java.nio.file.Files
import java.util.Comparator
import javax.imageio.ImageIO
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class ThemeSpecTest {
    @Test
    fun `default ThemeSpec resolves exact section 1_1 tokens`() {
        val palette = resolveThemePalette(ThemeSpec())
        assertEquals(Color(0xFF1C0F20), palette.bgBase)
        assertEquals(Color(0xFF2A192C), palette.bgSidebar)
        assertEquals(Color(0xFF27182B), palette.bgPlayer)
        assertEquals(Color(0xFF2B1A2D), palette.surface)
        assertEquals(Color(0xFF311E32), palette.surfacePanel)
        assertEquals(Color(0xFF4B2E4A), palette.surfaceInput)
        assertEquals(Color(0xFF522B4A), palette.navActive)
        assertEquals(Color(0xFFE180B6), palette.accent)
        assertEquals(Color(0xFFEFB1E0), palette.bubble)
        assertEquals(Color(0xFF2A192C), palette.onBubble)
        assertEquals(Color(0xFF931056), palette.favorite)
        assertEquals(Color(0xFFF5E9E5), palette.textPrimary)
        assertEquals(Color(0xFFC4AEDB), palette.textSecondary)
    }

    @Test
    fun `brightest custom background maintains at least 4_5 text contrast`() {
        val brightSpec = ThemeSpec(
            presetId = "custom",
            accentStops = listOf("#F2B99C", "#E7A9BC"),
            backgroundStops = listOf("#F5E9E5", "#FFFFFF"),
        )
        val palette = resolveThemePalette(brightSpec)
        assertTrue(palette.isLightBackground)
        assertTrue(contrastRatio(palette.textPrimary, palette.bgBase) >= 4.5f)
        assertTrue(contrastRatio(palette.textSecondary, palette.bgBase) >= 4.5f)
        assertTrue(contrastRatio(palette.onAccent, palette.accent) >= 4.5f)
        assertTrue(contrastRatio(palette.onBubble, palette.bubble) >= 4.5f)
    }

    @Test
    fun `ThemeSpecStorage round-trips and falls back safely on corrupt input`() {
        val custom = ThemeSpec(
            presetId = "sunset",
            accentStops = listOf("#E98D97", "#F2B99C"),
            backgroundStops = listOf("#241A2B", "#332338"),
            heroZoom = 1.4f,
            companionId = "rovie_love",
            animationEnabled = false,
            userName = "Rannie",
            language = "id",
        )
        val encoded = ThemeSpecStorage.encode(custom)
        val loaded = ThemeSpecStorage.load(mapOf(ThemeSpecStorage.SETTING_KEY to encoded))
        assertEquals(custom, loaded)

        val fallback = ThemeSpecStorage.load(mapOf(ThemeSpecStorage.SETTING_KEY to "{invalid-json"))
        assertEquals(ThemeSpec(), fallback)
    }

    @Test
    fun `Hero Character import accepts PNG and rejects invalid format size and dimensions`() {
        val directory = Files.createTempDirectory("rosavie-hero-upload-test")
        try {
            val storageLocation = directory.resolve("library.json")
            val validPng = directory.resolve("hero.png")
            assertTrue(ImageIO.write(BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB), "png", validPng.toFile()))

            val imported = ThemeAssetStorage.importAsset(validPng, "characters", storageLocation)
            assertTrue(imported.isSuccess)
            assertTrue(Files.isRegularFile(java.nio.file.Path.of(imported.getOrThrow())))

            val wrongFormat = directory.resolve("hero.jpg")
            Files.write(wrongFormat, byteArrayOf(1, 2, 3))
            assertEquals(
                "Hero Character harus berformat PNG.",
                ThemeAssetStorage.importAsset(wrongFormat, "characters", storageLocation).exceptionOrNull()?.message,
            )

            val oversized = directory.resolve("oversized.png")
            Files.write(oversized, ByteArray((MAX_UPLOAD_BYTES + 1L).toInt()))
            assertEquals(
                "Ukuran file maksimal 5 MB.",
                ThemeAssetStorage.importAsset(oversized, "characters", storageLocation).exceptionOrNull()?.message,
            )

            val tooWide = directory.resolve("too-wide.png")
            assertTrue(ImageIO.write(BufferedImage(2049, 1, BufferedImage.TYPE_INT_ARGB), "png", tooWide.toFile()))
            assertEquals(
                "Dimensi gambar maksimal 2048px.",
                ThemeAssetStorage.importAsset(tooWide, "characters", storageLocation).exceptionOrNull()?.message,
            )
        } finally {
            Files.walk(directory).use { paths ->
                paths.sorted(Comparator.reverseOrder()).forEach { Files.deleteIfExists(it) }
            }
        }
    }

    @Test
    fun `all built-in companions load idle bitmap and derived avatar`() {
        CompanionCatalog.builtIn.forEach { manifest ->
            val path = manifest.imagePathFor(RovieVoiceState.IDLE)
            val full = ThemeImageCache.loadBitmap(path, isCustomFile = false)
            val avatar = ThemeImageCache.loadCroppedAvatar(path, isCustomFile = false, manifest.headCrop)
            assertNotNull(full, "Expected full bitmap for ${manifest.id}")
            assertNotNull(avatar, "Expected derived avatar for ${manifest.id}")
        }
    }

    @Test
    fun `language switcher returns distinct English and Indonesian strings`() {
        val en = stringsForLanguage("en")
        val id = stringsForLanguage("id")
        assertEquals("Home", en.navHome)
        assertEquals("Beranda", id.navHome)
        assertEquals("Recently Played", en.recentlyPlayed)
        assertEquals("Baru Diputar", id.recentlyPlayed)
    }

    @Test
    fun `curated mood and weather home queries rotate on refresh seed`() {
        val initial = YouTubeMusicRepository.pickCuratedQueries(0)
        val refreshed = YouTubeMusicRepository.pickCuratedQueries(1)
        assertEquals(5, initial.size)
        assertEquals(5, refreshed.size)
        assertTrue(initial != refreshed)
    }
}
