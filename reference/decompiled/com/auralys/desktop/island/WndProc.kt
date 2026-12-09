package com.auralys.desktop.island

import com.sun.jna.Callback
import com.sun.jna.Pointer

private interface WndProc : Callback {
   public abstract fun callback(hwnd: Pointer?, msg: Int, wParam: Long, lParam: Long): Long {
   }
}
