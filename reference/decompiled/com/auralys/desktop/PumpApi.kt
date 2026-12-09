package com.auralys.desktop

import com.sun.jna.Library
import com.sun.jna.Pointer

private interface PumpApi : Library {
   public abstract fun GetMessageW(msg: Pointer, hWnd: Pointer?, min: Int, max: Int): Int {
   }

   public abstract fun PeekMessageW(msg: Pointer, hWnd: Pointer?, min: Int, max: Int, remove: Int): Boolean {
   }

   public abstract fun PostThreadMessageW(threadId: Int, msg: Int, wParam: Long, lParam: Long): Boolean {
   }

   public abstract fun TranslateMessage(msg: Pointer): Boolean {
   }

   public abstract fun DispatchMessageW(msg: Pointer): Long {
   }
}
