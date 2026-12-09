package com.auralys.desktop

import com.sun.jna.Pointer
import com.sun.jna.win32.StdCallLibrary.StdCallCallback

public interface WndProcCallback : StdCallCallback {
   public abstract fun callback(hwnd: Pointer?, msg: Int, wParam: Long, lParam: Long): Long {
   }
}
