package com.auralys.desktop.island

import com.sun.jna.Library
import com.sun.jna.ptr.IntByReference

private interface Shell32 : Library {
   public abstract fun SHQueryUserNotificationState(state: IntByReference): Int {
   }
}
