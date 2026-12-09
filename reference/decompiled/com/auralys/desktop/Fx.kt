package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public class Fx(speed: Float = 1.0F, reverb: Float = 0.0F, lofi: Boolean = false, spatial: Boolean = false) {
   public final val speed: Float
   public final val reverb: Float
   public final val lofi: Boolean
   public final val spatial: Boolean

   init {
      this.speed = speed;
      this.reverb = reverb;
      this.lofi = lofi;
      this.spatial = spatial;
   }

   fun Fx() {
      this(0.0F, 0.0F, false, false, 15, null);
   }
}
