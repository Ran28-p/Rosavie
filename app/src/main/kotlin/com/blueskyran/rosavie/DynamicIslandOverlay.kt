package com.blueskyran.rosavie

import java.awt.BorderLayout
import java.awt.Color
import java.awt.Dimension
import java.awt.FlowLayout
import java.awt.GraphicsEnvironment
import java.awt.GridLayout
import java.awt.Image
import java.awt.Point
import java.awt.Window
import java.awt.geom.RoundRectangle2D
import java.io.IOException
import java.net.URI
import javax.imageio.ImageIO
import javax.swing.BorderFactory
import javax.swing.BoxLayout
import javax.swing.JButton
import javax.swing.ImageIcon
import javax.swing.JLabel
import javax.swing.JPanel
import javax.swing.JProgressBar
import javax.swing.SwingConstants
import javax.swing.SwingUtilities
import javax.swing.JWindow
import javax.swing.Timer
import kotlin.math.roundToInt

@Suppress("unused")
internal class LegacyDynamicIslandOverlay(
    private val onTogglePlayback: () -> Unit,
    private val onPrevious: () -> Unit,
    private val onNext: () -> Unit,
    private val onToggleShuffle: () -> Unit,
    private val onCycleRepeat: () -> Unit,
    private val onSeek: (Long) -> Unit,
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
    private var shuffleButton: JButton? = null
    private var repeatButton: JButton? = null
    private var lyricsButton: JButton? = null
    private var seekDurationMs = 0L
    private var seekDragging = false
    private var resizeHandleLabel: JLabel? = null
    private var lyricLabels: List<JLabel> = emptyList()
    private var lyricsPanel: JPanel? = null
    private var expandedPanel: JPanel? = null
    private var dragOrigin: Point? = null
    private var windowOrigin: Point? = null
    private var resizeOrigin: Point? = null
    private var sizeOrigin: Dimension? = null
    private var manuallyPositioned = false
    private var manualExpandedSize = Dimension(EXPANDED_WIDTH, EXPANDED_HEIGHT)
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
            if (!seekDragging) {
                progressBar?.value = if (duration > 0) ((state.positionMs * 1000) / duration).toInt().coerceIn(0, 1000) else 0
            }
            timeLabel?.text = "${formatTime(state.positionMs)} / ${formatTime(duration)}"
            playButton?.text = when {
                state.isLoading -> "…"
                state.isPlaying -> "Ⅱ"
                else -> "▶"
            }
            playButton?.isEnabled = !state.isLoading
            seekDurationMs = duration
            nextButton?.isEnabled = PlaybackQueue.nextIndex(
                QueueSnapshot(state.queue, state.currentIndex, state.repeatMode, state.shuffleEnabled),
                fromCompletion = false,
            ) != null && !state.isLoading
            shuffleButton?.isSelected = state.shuffleEnabled
            shuffleButton?.background = if (state.shuffleEnabled) islandAccent() else Color(81, 64, 93)
            repeatButton?.text = when (state.repeatMode) {
                RepeatMode.OFF -> ""
                RepeatMode.ALL -> "ALL"
                RepeatMode.ONE -> "ONE"
            }
            repeatButton?.isSelected = state.repeatMode != RepeatMode.OFF
            warmAccent = showLyrics && state.lyrics.lines.isNotEmpty()
            applyPalette()
            updateLyrics(state, showLyrics)
            val changedSize = expanded != showLyrics
            expanded = showLyrics
            applyPalette()
            resizeArtwork(showLyrics)
            if (changedSize) animateResize(island, showLyrics) else resizeWindow(island, showLyrics)
            island.isVisible = true
            WindowsOverlayInterop.keepAboveWithoutActivation(island)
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
            shuffleButton = null
            repeatButton = null
            lyricsButton = null
            resizeHandleLabel = null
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
        val card = JPanel(BorderLayout(16, 0)).apply {
            border = BorderFactory.createEmptyBorder(12, 16, 12, 16)
        }
        cardPanel = card
        applyPalette()
        coverLabel = JLabel("♪", SwingConstants.CENTER).apply {
            foreground = Color(25, 18, 15); background = Color(226, 161, 111); isOpaque = true
            preferredSize = Dimension(68, 68); font = font.deriveFont(23f)
        }
        titleLabel = JLabel().apply { foreground = Color(244, 239, 236); font = font.deriveFont(14f).deriveFont(java.awt.Font.BOLD) }
        artistLabel = JLabel().apply { foreground = Color(170, 161, 160); font = font.deriveFont(12f) }
        val metadata = JPanel(BorderLayout(0, 4)).apply { isOpaque = false; add(titleLabel, BorderLayout.CENTER); add(artistLabel, BorderLayout.SOUTH) }
        progressBar = JProgressBar(0, 1000).apply { isStringPainted = false; isBorderPainted = false; background = Color(49, 42, 43); foreground = Color(226, 161, 111); preferredSize = Dimension(190, 5) }
        timeLabel = JLabel("0:00 / 0:00").apply { foreground = Color(170, 161, 160); font = font.deriveFont(9f) }
        val progressPanel = JPanel(BorderLayout(7, 0)).apply { isOpaque = false; add(progressBar, BorderLayout.CENTER); add(timeLabel, BorderLayout.EAST) }
        lyricLabels = (0 until 5).map { index -> JLabel().apply {
            foreground = if (index == 1) Color(226, 161, 111) else Color(170, 161, 160)
            font = font.deriveFont(13f).deriveFont(if (index == 1) java.awt.Font.BOLD else java.awt.Font.PLAIN)
        } }
        val lyricRows = JPanel(GridLayout(5, 1, 0, 5)).apply { isOpaque = false; lyricLabels.forEach(::add) }
        resizeHandleLabel = JLabel("↘", SwingConstants.RIGHT).apply {
            foreground = Color(190, 177, 194)
            font = font.deriveFont(18f)
            isVisible = false
        }
        lyricsPanel = JPanel(BorderLayout()).apply {
            isOpaque = false
            // Lyrics live inside the same outer card; deliberately no inner border or surface.
            preferredSize = Dimension(300, 150)
            add(lyricRows, BorderLayout.CENTER)
            add(resizeHandleLabel, BorderLayout.SOUTH)
        }
        val controls = JPanel(FlowLayout(FlowLayout.TRAILING, 3, 0)).apply { isOpaque = false }
        playButton = controlButton("▶", onTogglePlayback)
        nextButton = controlButton("»", onNext)
        lyricsButton = controlButton("Perbesar", onToggleLyrics).apply { preferredSize = Dimension(78, 32) }
        shuffleButton = controlButton("⇄", onToggleShuffle)
        repeatButton = controlButton("↻", onCycleRepeat)
        controls.add(shuffleButton)
        controls.add(repeatButton)
        controls.add(controlButton("«", onPrevious))
        controls.add(playButton); controls.add(nextButton); controls.add(lyricsButton)
        progressBar?.addMouseListener(object : java.awt.event.MouseAdapter() {
            override fun mousePressed(event: java.awt.event.MouseEvent) {
                if (event.button == java.awt.event.MouseEvent.BUTTON1) { seekDragging = true; seekFrom(event) }
            }
            override fun mouseReleased(event: java.awt.event.MouseEvent) {
                if (seekDragging) { seekFrom(event); seekDragging = false }
            }
        })
        progressBar?.addMouseMotionListener(object : java.awt.event.MouseMotionAdapter() {
            override fun mouseDragged(event: java.awt.event.MouseEvent) { if (seekDragging) seekFrom(event) }
        })
        detailsPanel = JPanel().apply {
            layout = BoxLayout(this, BoxLayout.Y_AXIS)
            isOpaque = false
            preferredSize = Dimension(260, 80)
            add(metadata); add(progressPanel); add(controls)
        }
        expandedPanel = JPanel(BorderLayout(18, 0)).apply {
            isOpaque = false
            add(detailsPanel, BorderLayout.WEST)
            add(lyricsPanel, BorderLayout.CENTER)
        }
        card.add(coverLabel, BorderLayout.WEST)
        card.add(expandedPanel, BorderLayout.CENTER)
        overlay.contentPane.add(card)
        overlay.setSize(preferredWidth, COMPACT_HEIGHT)
        overlay.shape = RoundRectangle2D.Double(0.0, 0.0, preferredWidth.toDouble(), COMPACT_HEIGHT.toDouble(), 22.0, 22.0)
        installMouseBehavior(overlay, card)
        placeWindow(overlay)
        window = overlay
        SwingUtilities.invokeLater { WindowsOverlayInterop.apply(overlay) }
        return overlay
    }

    private fun updateLyrics(state: PlaybackState, showLyrics: Boolean) {
        val panel = lyricsPanel ?: return
        panel.isVisible = true
        expandedPanel?.isVisible = true
        val artworkSize = if (showLyrics) 124 else 68
        coverLabel?.preferredSize = Dimension(artworkSize, artworkSize)
        lyricsButton?.text = if (showLyrics) "Ringkas" else "Perbesar"
        resizeHandleLabel?.isVisible = showLyrics

        val rowCount = if (showLyrics) 5 else 2
        val activeIndex = state.lyrics.lines.indexOfLast { it.startMs <= state.positionMs }.coerceAtLeast(0)
        val anchor = if (showLyrics) 2 else 1
        val visibleStart = (activeIndex - anchor).coerceAtLeast(0)
        val visible = state.lyrics.lines.drop(visibleStart).take(rowCount)
        val texts = when {
            state.lyrics.isLoading -> listOf("Mencari lirik…")
            visible.isEmpty() -> listOf(state.lyrics.message ?: "Lirik belum tersedia")
            else -> visible.map(LyricLine::text)
        }
        lyricLabels.forEachIndexed { index, label ->
            val rowEnabled = index < rowCount
            val text = texts.getOrNull(index).orEmpty()
            label.text = text
            label.toolTipText = text.takeIf(String::isNotBlank)
            label.isVisible = rowEnabled && text.isNotBlank()
            val active = visible.isNotEmpty() && visibleStart + index == activeIndex
            label.foreground = if (active) islandAccent() else Color(170, 161, 160)
            label.font = label.font.deriveFont(if (active) java.awt.Font.BOLD else java.awt.Font.PLAIN)
        }
        panel.revalidate()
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
            window.setSize(if (showLyrics) manualExpandedSize.width else preferredWidth, height)
            window.shape = RoundRectangle2D.Double(0.0, 0.0, window.width.toDouble(), height.toDouble(), 24.0, 24.0)
            if (!manuallyPositioned) placeWindow(window)
            if (fraction >= 1f) {
                resizeTimer?.stop()
                resizeTimer = null
            }
        }.also { it.start() }
    }

    private fun resizeWindow(window: JWindow, showLyrics: Boolean) {
        val size = if (showLyrics) manualExpandedSize else Dimension(preferredWidth, COMPACT_HEIGHT)
        window.setSize(size)
        window.shape = RoundRectangle2D.Double(0.0, 0.0, size.width.toDouble(), size.height.toDouble(), 22.0, 22.0)
        if (!manuallyPositioned) placeWindow(window)
        window.validate()
    }

    private fun resizeArtwork(showLyrics: Boolean) {
        val label = coverLabel ?: return
        val current = label.icon as? ImageIcon ?: return
        val edge = if (showLyrics) 124 else 68
        label.icon = ImageIcon(current.image.getScaledInstance(edge, edge, Image.SCALE_SMOOTH))
    }

    private fun updateArtwork(source: String?) {
        if (source == artworkUrl) return
        artworkUrl = source
        val request = ++artworkRequest
        val label = coverLabel ?: return
        label.icon = null
        label.text = "♪"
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
                    val edge = if (expanded) 124 else 68
                    label.icon = ImageIcon(image.getScaledInstance(edge, edge, Image.SCALE_SMOOTH))
                    label.text = ""
                }
            }
        }, "rosavie-island-artwork").apply {
            isDaemon = true
            start()
        }
    }

    private fun installMouseBehavior(window: JWindow, card: JPanel) {
        val listener = object : java.awt.event.MouseAdapter() {
            override fun mousePressed(event: java.awt.event.MouseEvent) {
                if (event.source is JButton) return
                val localX = event.locationOnScreen.x - window.locationOnScreen.x
                val localY = event.locationOnScreen.y - window.locationOnScreen.y
                if (expanded && localX >= window.width - RESIZE_HANDLE && localY >= window.height - RESIZE_HANDLE) {
                    resizeOrigin = event.locationOnScreen
                    sizeOrigin = window.size
                } else {
                    dragOrigin = event.locationOnScreen
                    windowOrigin = window.location
                }
            }

            override fun mouseDragged(event: java.awt.event.MouseEvent) {
                val point = event.locationOnScreen
                resizeOrigin?.let { origin ->
                    val start = sizeOrigin ?: return
                    val width = (start.width + point.x - origin.x).coerceIn(MIN_EXPANDED_WIDTH, MAX_EXPANDED_WIDTH)
                    val height = (start.height + point.y - origin.y).coerceIn(MIN_EXPANDED_HEIGHT, MAX_EXPANDED_HEIGHT)
                    manualExpandedSize = Dimension(width, height)
                    window.setSize(manualExpandedSize)
                    window.shape = RoundRectangle2D.Double(0.0, 0.0, width.toDouble(), height.toDouble(), 24.0, 24.0)
                    return
                }
                val origin = dragOrigin ?: return
                val start = windowOrigin ?: return
                window.location = Point(start.x + point.x - origin.x, start.y + point.y - origin.y)
                manuallyPositioned = true
            }

            override fun mouseReleased(event: java.awt.event.MouseEvent) {
                dragOrigin = null; windowOrigin = null; resizeOrigin = null; sizeOrigin = null
            }

            override fun mouseClicked(event: java.awt.event.MouseEvent) {
                if (event.clickCount == 2) onOpenNowPlaying()
            }
        }
        fun attach(component: java.awt.Component) {
            component.addMouseListener(listener)
            component.addMouseMotionListener(listener)
            if (component is java.awt.Container) component.components.forEach(::attach)
        }
        attach(card)
    }

    private fun seekFrom(event: java.awt.event.MouseEvent) {
        val bar = progressBar ?: return
        if (seekDurationMs <= 0L || bar.width <= 0) return
        val fraction = (event.x.toFloat() / bar.width.toFloat()).coerceIn(0f, 1f)
        val value = (fraction * 1000f).roundToInt().coerceIn(0, 1000)
        bar.value = value
        timeLabel?.text = "${formatTime((seekDurationMs * value) / 1000L)} / ${formatTime(seekDurationMs)}"
        if (!event.isConsumed && event.id == java.awt.event.MouseEvent.MOUSE_RELEASED) {
            onSeek((seekDurationMs * value) / 1000L)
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
        const val DEFAULT_WIDTH = 760
        const val MIN_WIDTH = 620
        const val MAX_WIDTH = 920
        const val COMPACT_HEIGHT = 112
        const val EXPANDED_WIDTH = 900
        const val EXPANDED_HEIGHT = 320
        const val MIN_EXPANDED_WIDTH = 680
        const val MAX_EXPANDED_WIDTH = 1200
        const val MIN_EXPANDED_HEIGHT = 240
        const val MAX_EXPANDED_HEIGHT = 620
        const val RESIZE_HANDLE = 24
        const val RESIZE_DURATION_MS = 240L
        val POSITIONS = setOf("CENTER", "LEFT", "RIGHT")
    }
}
