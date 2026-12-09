package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 0)
public class PcmBlock(frames: Int, left: FloatArray, right: FloatArray) {
   public final val frames: Int
   public final val left: FloatArray
   public final val right: FloatArray

   init {
      this.frames = frames;
      this.left = left;
      this.right = right;
   }
}
