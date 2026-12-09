package com.blueskyran.rosavie

import java.awt.Image
import java.awt.MenuItem
import java.awt.PopupMenu
import java.awt.SystemTray
import java.awt.Toolkit
import java.awt.TrayIcon
import java.nio.file.Files
import java.nio.file.Path

internal object WindowsDesktopIntegration {
    private var trayIcon: TrayIcon? = null

    fun setAutoStart(enabled: Boolean) {
        val executable = ProcessHandle.current().info().command().orElse(null) ?: return
        val executableName = Path.of(executable).fileName?.toString()?.lowercase()
        if (enabled && executableName in setOf("java.exe", "javaw.exe")) return
        val command = if (enabled) {
            listOf("reg", "add", "HKCU\\Software\\Microsoft\\Windows\\CurrentVersion\\Run",
                "/v", "Rosavie", "/t", "REG_SZ", "/d", "\"$executable\"", "/f")
        } else {
            listOf("reg", "delete", "HKCU\\Software\\Microsoft\\Windows\\CurrentVersion\\Run",
                "/v", "Rosavie", "/f")
        }
        try {
            ProcessBuilder(command).redirectErrorStream(true).start().waitFor()
        } catch (_: Exception) {
        }
    }

    fun installTray(onShow: () -> Unit, onExit: () -> Unit) {
        if (!SystemTray.isSupported() || trayIcon != null) return
        val menu = PopupMenu()
        menu.add(MenuItem("Tampilkan ${RosavieBranding.DISPLAY_NAME}").apply {
            addActionListener { onShow() }
        })
        menu.add(MenuItem("Keluar").apply {
            addActionListener { onExit() }
        })
        val image: Image = try {
            val resource = WindowsDesktopIntegration::class.java.getResource("/icon.png")
            if (resource != null) Toolkit.getDefaultToolkit().createImage(resource) else
                Toolkit.getDefaultToolkit().createImage(ByteArray(0))
        } catch (_: Exception) {
            Toolkit.getDefaultToolkit().createImage(ByteArray(0))
        }
        TrayIcon(image, RosavieBranding.DISPLAY_NAME, menu).also {
            it.isImageAutoSize = true
            it.addActionListener { onShow() }
            try {
                SystemTray.getSystemTray().add(it)
                trayIcon = it
            } catch (_: Exception) {
            }
        }
    }

    fun removeTray() {
        trayIcon?.let { SystemTray.getSystemTray().remove(it) }
        trayIcon = null
    }
}
