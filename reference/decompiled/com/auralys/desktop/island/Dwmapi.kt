package com.auralys.desktop.island

import com.sun.jna.Library

private interface Dwmapi : Library {
   public abstract fun DwmFlush(): Int {
   }
}
