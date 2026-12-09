package com.auralys.desktop.island

import com.sun.jna.Library

private interface ProbeWinmm : Library {
   public abstract fun timeBeginPeriod(ms: Int): Int {
   }

   public abstract fun timeEndPeriod(ms: Int): Int {
   }
}
