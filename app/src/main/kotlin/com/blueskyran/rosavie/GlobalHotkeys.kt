package com.blueskyran.rosavie

import com.sun.jna.platform.win32.Kernel32
import com.sun.jna.platform.win32.User32
import com.sun.jna.platform.win32.WinDef.WPARAM
import com.sun.jna.platform.win32.WinDef.LPARAM
import com.sun.jna.platform.win32.WinUser
import java.util.concurrent.atomic.AtomicBoolean

internal class GlobalHotkeys(
    private val onPlayPause: () -> Unit,
    private val onNext: () -> Unit,
    private val onPrevious: () -> Unit,
    private val onStop: () -> Unit,
) {
    private val running = AtomicBoolean(false)
    @Volatile
    private var workerThread: Thread? = null
    @Volatile
    private var nativeThreadId: Int = 0

    fun setEnabled(enabled: Boolean) {
        if (!isWindows()) return
        if (enabled) start() else stop()
    }

    fun start() {
        if (!isWindows() || !running.compareAndSet(false, true)) return
        val thread = Thread({
            nativeThreadId = Kernel32.INSTANCE.GetCurrentThreadId()
            val user32 = User32.INSTANCE
            val registered = mutableListOf<Int>()
            val bindings = listOf(
                HOTKEY_PLAY_PAUSE to VK_MEDIA_PLAY_PAUSE,
                HOTKEY_NEXT to VK_MEDIA_NEXT_TRACK,
                HOTKEY_PREVIOUS to VK_MEDIA_PREV_TRACK,
                HOTKEY_STOP to VK_MEDIA_STOP,
            )
            bindings.forEach { (id, vk) ->
                if (user32.RegisterHotKey(null, id, MOD_NOREPEAT, vk)) {
                    registered.add(id)
                }
            }
            val msg = WinUser.MSG()
            try {
                while (running.get() && user32.GetMessage(msg, null, 0, 0) > 0) {
                    if (msg.message == WM_HOTKEY) {
                        when (msg.wParam.toInt()) {
                            HOTKEY_PLAY_PAUSE -> onPlayPause()
                            HOTKEY_NEXT -> onNext()
                            HOTKEY_PREVIOUS -> onPrevious()
                            HOTKEY_STOP -> onStop()
                        }
                    }
                }
            } finally {
                registered.forEach { id ->
                    runCatching { user32.UnregisterHotKey(null, id) }
                }
                nativeThreadId = 0
            }
        }, "rosavie-global-hotkeys").apply { isDaemon = true }
        workerThread = thread
        thread.start()
    }

    fun stop() {
        if (!running.compareAndSet(true, false)) return
        val tid = nativeThreadId
        if (tid != 0) {
            runCatching {
                User32.INSTANCE.PostThreadMessage(tid, WinUser.WM_QUIT, WPARAM(0), LPARAM(0))
            }
        }
        workerThread = null
    }

    fun close() {
        stop()
    }

    private fun isWindows(): Boolean =
        System.getProperty("os.name").contains("Windows", ignoreCase = true)

    internal companion object {
        const val ENABLED_SETTING_KEY = "system.globalHotkeys.enabled"
        private const val WM_HOTKEY = 0x0312
        private const val MOD_NOREPEAT = 0x4000
        private const val VK_MEDIA_NEXT_TRACK = 0xB0
        private const val VK_MEDIA_PREV_TRACK = 0xB1
        private const val VK_MEDIA_STOP = 0xB2
        private const val VK_MEDIA_PLAY_PAUSE = 0xB3
        private const val HOTKEY_PLAY_PAUSE = 1001
        private const val HOTKEY_NEXT = 1002
        private const val HOTKEY_PREVIOUS = 1003
        private const val HOTKEY_STOP = 1004
    }
}
