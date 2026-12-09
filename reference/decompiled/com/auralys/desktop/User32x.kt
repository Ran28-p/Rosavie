package com.auralys.desktop

import com.sun.jna.Library
import com.sun.jna.Pointer

private interface User32x : Library {
   public abstract fun CreateIconIndirect(info: Pointer): Pointer? {
   }

   public abstract fun DestroyIcon(icon: Pointer): Boolean {
   }

   public abstract fun GetSystemMetrics(index: Int): Int {
   }
}
