package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public class MonitorPx(left: Int, top: Int, right: Int, bottom: Int, dpi: Int) {
   public final val left: Int
   public final val top: Int
   public final val right: Int
   public final val bottom: Int
   public final val dpi: Int

   public final val width: Int
      public final get() {
         return this.right - this.left;
      }


   public final val height: Int
      public final get() {
         return this.bottom - this.top;
      }


   init {
      this.left = left;
      this.top = top;
      this.right = right;
      this.bottom = bottom;
      this.dpi = dpi;
   }
}
