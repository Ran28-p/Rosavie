package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public class IslandPixels(addr: Long, rowBytes: Int) {
   public final val addr: Long
   public final val rowBytes: Int

   init {
      this.addr = addr;
      this.rowBytes = rowBytes;
   }
}
