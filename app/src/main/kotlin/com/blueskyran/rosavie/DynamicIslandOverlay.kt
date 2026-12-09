package com.blueskyran.rosavie

import java.awt.BorderLayout
import java.awt.Color
import java.awt.Dimension
import java.awt.FlowLayout
import java.awt.GraphicsEnvironment
import java.awt.Image
import java.awt.GridLayout
import java.awt.Window
import java.awt.geom.RoundRectangle2D
import java.io.IOException
import java.net.URI
import javax.imageio.ImageIO
import javax.swing.BorderFactory
import javax.swing.JButton
import javax.swing.ImageIcon
import javax.swing.JLabel
import javax.swing.JPanel
import javax.swing.JProgressBar
import javax.swing.SwingConstants
import javax.swing.SwingUtilities
import javax.swing.JWindow
import javax.swing.BoxLayout
import javax.swing.Timer
import kotlin.math.roundToInt

internal class DynamicIslandOverlay(
    private val onTogglePlayback: () -> Unit,
    private val onNext: () -> Unit,
    private val onToggleLyrics: () -> Unit,
    private val onOpenNowPlaying: () -> Unit,
) {
    private var window: JWindow? = null
    private var coverLabel: JLabel? = null
    private var titleLabel: JLabel? = null
    private var artistLabel: JLabel? = null
    private var progressBar: JProgressBar? = null
    private var timeLabel: JLabel? = null
    private var playButton: JButton? = null
    private var nextButton: JButton? = null
    private var lyricsButton: JButton? = null
    private var lyricLabels: List<JLabel> = emptyList()
    private var lyricsPanel: JPanel? = null
    private var detailsPanel: JPanel? = null
    private var cardPanel: JPanel? = null
    private var artworkUrl: String? = null
    private var artworkRequest = 0
    private var preferredWidth = DEFAULT_WIDTH
    private var preferredPosition = "CENTER"
    private var expanded = false
    private var warmAccent = false
    private var resizeTimer: Timer? = null

    fun setAppearance(width: Int, position: String) {
        preferredWidth = width.coerceIn(MIN_WIDTH, MAX_WIDTH)
        preferredPosition = position.takeIf { it in POSITIONS } ?: "CENTER"
        SwingUtilities.invokeLater {
            window?.let { resizeWindow(it, expanded) }
        }
    }

    fun update(state: PlaybackState, showLyrics: Boolean) {
        val track = state.current ?: run {
            hide()
            return
        }
        SwingUtilities.invokeLater {
            val island = window ?: createWindow()
            updateArtwork(track.thumbnailUrl)
            titleLabel?.text = track.title
            artistLabel?.text = state.error ?: track.artist
            val duration = state.durationMs.takeIf { it > 0 } ?: track.durationSeconds?.times(1000L) ?: 0L
            progressBar?.value = if (duration > 0) ((state.positionMs * 1000) / duration).toInt().coerceIn(0, 1000) else 0
            timeLabel?.text = "${formatTime(state.positionMs)} / ${formatTime(duration)}"
            playButton?.text = when {
                state.isLoading -> "â€¦"
                state.isPlaying -> "â…¡"
                else -> "â–¶"
            }
            playButton?.isEnabled = !state.isLoading
            nextButton?.isEnabled = state.currentIndex + 1 in state.queue.indices && !state.isLoading
            warmAccent = showLyrics && state.lyrics.lines.isNotEmpty()
            applyPalette()
            updateLyrics(state, showLyrics)
            val changedSize = expanded != showLyrics
            expanded = showLyrics
            if (changedSize) animateResize(island, showLyrics) else resizeWindow(island, showLyrics)
            island.isVisible = true
            island.toFront()
        }
    }

    fun hide() {
        SwingUtilities.invokeLater { window?.isVisible = false }
    }

    fun close() {
        SwingUtilities.invokeLater {
            window?.dispose()
            window = null
            coverLabel = null
            titleLabel = null
            artistLabel = null
            progressBar = null
            timeLabel = null
            playButton = null
            nextButton = null
            lyricsButton = null
            lyricLabels = emptyList()
            lyricsPanel = null
            detailsPanel = null
            cardPanel = null
            resizeTimer?.stop()
            resizeTimer = null
            artworkUrl = null
            artworkRequest += 1
        }
    }

    private fun createWindow(): JWindow {
        val overlay = JWindow().apply {
            background = Color(0, 0, 0, 0)
            isAlwaysOnTop = true
            isAutoRequestFocus = false
            setFocusableWindowState(false)
            type = Window.Type.UTILITY
        }
        val card = JPanel(BorderLayout(14, 0)).apply {
            border = BorderFactory.createEmptyBorder(12, 16, 12, 16)
        }
        cardPanel = card
        applyPalette()
        coverLabel = JLabel("â™ª", SwingConstants.CENTER).apply {
            foreground = Color(25, 18, 15)
            background = Color(226, 161, 111)
            isOpaque = true
            preferredSize = Dimension(48, 48)
            font = font.deriveFont(23f)
        }
        val metadata = JPanel(BorderLayout(0, 5)).apply {
            isOpaque = false
        }
        titleLabel = JLabel().apply {
            foreground = Color(244, 239, 236)
            font = font.deriveFont(14f).deriveFont(java.awt.Font.BOLD)
        }
        artistLabel = JLabel().apply {
            foreground = Color(170, 161, 160)
            font = font.deriveFont(12f)
        }
        metadata.add(titleLabel, BorderLayout.CENTER)
        metadata.add(artistLabel, BorderLayout.SOUTH)

        progressBar = JProgressBar(0, 1000).apply {
            isStringPainted = false
            isBorderPainted = false
            background = Color(49, 42, 43)
            foreground = Color(226, 161, 111)
            preferredSize = Dimension(170, 5)
        }
        timeLabel = JLabel("0:00 / 0:00").apply {
            foreground = Color(170, 161, 160)
            font = font.deriveFont(9f)
        }
        val progressPanel = JPanel(BorderLayout(7, 0)).apply {
            isOpaque = false
            add(progressBar, BorderLayout.CENTER)
            add(timeLabel, BorderLayout.EAST)
        }

        lyricLabels = listOf(
            JLabel().apply {
                foreground = Color(226, 161, 111)
                font = font.deriveFont(12f).deriveFont(java.awt.Font.BOLD)
            },
            JLabel().apply {
                foreground = Color(170, 161, 160)
                font = font.deriveFont(12f)
            },
        )
        lyricsPanel = JPanel(GridLayout(2, 1, 0, 2)).apply {
            isOpaque = false
            border = BorderFactory.createEmptyBorder(7, 0, 0, 0)
            lyricLabels.forEach(::add)
        }
        detailsPanel = JPanel().apply {
            layout = BoxLayout(this, BoxLayout.Y_AXIS)
            isOpaque = false
            add(metadata)
            add(progressPanel)
        }

        val controls = JPanel(FlowLayout(FlowLayout.TRAILING, 5, 0)).apply {
            isOpaque = false
        }
        playButton = controlButton("â–¶", onTogglePlayback)
        nextButton = controlButton("Â»", onNext)
        lyricsButton = controlButton("Lirik", onToggleLyrics).apply {
            preferredSize = Dimension(54, 34)
        }
        controls.add(playButton)
        controls.add(nextButton)
        controls.add(lyricsButton)
        card.add(coverLabel, BorderLayout.WEST)
        card.add(detailsPanel, BorderLayout.CENTER)
        card.add(controls, BorderLayout.EAST)
        overlay.contentPane.add(card)
        overlay.setSize(preferredWidth, COMPACT_HEIGHT)
        overlay.shape = RoundRectangle2D.Double(0.0, 0.0, preferredWidth.toDouble(), COMPACT_HEIGHT.toDouble(), 22.0, 22.0)
        placeWindow(overlay)
        overlay.addMouseListener(object : java.awt.event.MouseAdapter() {
            override fun mouseClicked(event: java.awt.event.MouseEvent) {
                if (event.clickCount == 2) onOpenNowPlaying()
            }
        })
        window = overlay
        return overlay
    }

    private fun updateLyrics(state: PlaybackState, showLyrics: Boolean) {
        val panel = lyricsPanel ?: return
        val details = detailsPanel ?: return
        if (showLyrics && panel.parent == null) details.add(panel)
        if (!showLyrics && panel.parent != null) details.remove(panel)
        details.revalidate()

        if (!showLyrics) return
        val preview = previewLyricLines(state.lyrics.lines, state.positionMs)
        val texts = when {
            state.lyrics.isLoading -> listOf("Mencari lirikâ€¦")
            preview.isEmpty() -> listOf(state.lyrics.message ?: "Lirik tidak ditemukan.")
            else -> preview.map(LyricLine::text)
        }
        lyricLabels.forEachIndexed { index, label ->
            val text = texts.getOrNull(index).orEmpty()
            label.text = text
            label.toolTipText = text.takeIf(String::isNotBlank)
            label.isVisible = text.isNotBlank()
        }
        lyricLabels.firstOrNull()?.foreground =
            if (preview.isEmpty()) Color(170, 161, 160) else islandAccent()
    }

    private fun islandAccent() = if (warmAccent) Color(233, 141, 135) else Color(231, 169, 188)

    private fun applyPalette() {
        val body = if (warmAccent) Color(51, 35, 56) else Color(36, 26, 43)
        val surface = if (warmAccent) Color(81, 64, 93) else Color(51, 35, 56)
        val accent = islandAccent()
        cardPanel?.background = surface
        coverLabel?.background = accent
        progressBar?.background = Color(81, 64, 93)
        progressBar?.foreground = accent
        lyricsButton?.background = if (expanded) accent else Color(81, 64, 93)
        lyricsButton?.foreground = if (expanded) Color(36, 26, 43) else Color(245, 233, 229)
        lyricLabels.firstOrNull()?.foreground = accent
        window?.background = body
        cardPanel?.repaint()
    }

    private fun animateResize(window: JWindow, showLyrics: Boolean) {
        resizeTimer?.stop()
        val start = window.height
        val target = if (showLyrics) EXPANDED_HEIGHT else COMPACT_HEIGHT
        val startedAt = System.currentTimeMillis()
        resizeTimer = Timer(15) {
            val fraction = ((System.currentTimeMillis() - startedAt) / RESIZE_DURATION_MS.toFloat()).coerceIn(0f, 1f)
            val eased = 1f - (1f - fraction) * (1f - fraction)
            val height = (start + (target - start) * eased).roundToInt()
            window.setSize(preferredWidth, height)
            window.shape = RoundRectangle2D.Double(0.0, 0.0, preferredWidth.toDouble(), height.toDouble(), 24.0, 24.0)
            placeWindow(window)
            if (fraction >= 1f) {
                resizeTimer?.stop()
                resizeTimer = null
            }
        }.also { it.start() }
    }

    private fun resizeWindow(window: JWindow, showLyrics: Boolean) {
        val height = if (showLyrics) EXPANDED_HEIGHT else COMPACT_HEIGHT
        window.setSize(preferredWidth, height)
        window.shape = RoundRectangle2D.Double(0.0, 0.0, preferredWidth.toDouble(), height.toDouble(), 22.0, 22.0)
        placeWindow(window)
        window.validate()
    }

    private fun updateArtwork(source: String?) {
        if (source == artworkUrl) return
        artworkUrl = source
        val request = ++artworkRequest
        val label = coverLabel ?: return
        label.icon = null
        label.text = "â™ª"
        val uri = try {
            source?.let(URI::create)
        } catch (_: IllegalArgumentException) {
            null
        } ?: return
        if (uri.scheme != "https") return
        Thread({
            val image = try {
                ImageIO.read(uri.toURL())
            } catch (_: IOException) {
                null
            }
            SwingUtilities.invokeLater {
                if (request != artworkRequest || artworkUrl != source) return@invokeLater
                if (image != null) {
                    label.icon = ImageIcon(image.getScaledInstance(48, 48, Image.SCALE_SMOOTH))
                    label.text = ""
                }
            }
        }, "rosavie-island-artwork").apply {
            isDaemon = true
            start()
        }
    }

    private fun controlButton(label: String, onClick: () -> Unit): JButton =
        JButton(label).apply {
            foreground = Color(245, 233, 229)
            background = Color(81, 64, 93)
            isFocusPainted = false
            isBorderPainted = false
            preferredSize = Dimension(34, 34)
            addActionListener { onClick() }
        }

    private fun placeWindow(window: Window) {
        val bounds = GraphicsEnvironment.getLocalGraphicsEnvironment()
            .defaultScreenDevice.defaultConfiguration.bounds
        val x = when (preferredPosition) {
            "LEFT" -> bounds.x + 16
            "RIGHT" -> bounds.x + bounds.width - window.width - 16
            else -> bounds.x + (bounds.width - window.width) / 2
        }
        window.setLocation(x, bounds.y + 16)
    }

    private fun formatTime(positionMs: Long): String {
        val totalSeconds = (positionMs.coerceAtLeast(0) / 1000).toInt()
        return "${totalSeconds / 60}:${(totalSeconds % 60).toString().padStart(2, '0')}"
    }

    private companion object {
        const val DEFAULT_WIDTH = 420
        const val MIN_WIDTH = 380
        const val MAX_WIDTH = 620
        const val COMPACT_HEIGHT = 90
        const val EXPANDED_HEIGHT = 142
        const val RESIZE_DURATION_MS = 240L
        val POSITIONS = setOf("CENTER", "LEFT", "RIGHT")
    }
}
