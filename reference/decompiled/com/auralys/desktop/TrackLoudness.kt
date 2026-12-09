package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public class TrackLoudness(loudnessDb: Double?, perceptualDb: Double?) {
   public final val loudnessDb: Double?
   public final val perceptualDb: Double?

   public final val measuredLufs: Double?
      public final get() {
         return LoudnessRule.INSTANCE.measuredLufs(this.loudnessDb, this.perceptualDb);
      }


   init {
      this.loudnessDb = loudnessDb;
      this.perceptualDb = perceptualDb;
   }

   public companion object {
      public final val UNKNOWN: TrackLoudness
   }
}
