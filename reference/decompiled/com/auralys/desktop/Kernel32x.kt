package com.auralys.desktop

import com.sun.jna.Library

private interface Kernel32x : Library {
   public abstract fun GetCurrentThreadId(): Int {
   }
}
