package com.auralys.desktop.island

import com.sun.jna.Library
import com.sun.jna.Pointer
import com.sun.jna.ptr.IntByReference

private interface Shcore : Library {
   public abstract fun GetDpiForMonitor(mon: Pointer, type: Int, dpiX: IntByReference, dpiY: IntByReference): Int {
   }
}
