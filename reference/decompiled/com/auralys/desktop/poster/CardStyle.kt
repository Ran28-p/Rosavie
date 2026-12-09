package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
internal class CardStyle(camera: Float,
   radius: Float,
   thickness: Float,
   opacity: Float,
   frost: Float,
   gloss: Float,
   dof: Float,
   shadowStrength: Float,
   shadowBlur: Float,
   shadowDistance: Float,
   shadowAngle: Float,
   shadowTone: ShadowTone,
   rim: Float,
   level: Int
) {
   public final val camera: Float
   public final val radius: Float
   public final val thickness: Float
   public final val opacity: Float
   public final val frost: Float
   public final val gloss: Float
   public final val dof: Float
   public final val shadowStrength: Float
   public final val shadowBlur: Float
   public final val shadowDistance: Float
   public final val shadowAngle: Float
   public final val shadowTone: ShadowTone
   public final val rim: Float
   public final val level: Int

   init {
      this.camera = camera;
      this.radius = radius;
      this.thickness = thickness;
      this.opacity = opacity;
      this.frost = frost;
      this.gloss = gloss;
      this.dof = dof;
      this.shadowStrength = shadowStrength;
      this.shadowBlur = shadowBlur;
      this.shadowDistance = shadowDistance;
      this.shadowAngle = shadowAngle;
      this.shadowTone = shadowTone;
      this.rim = rim;
      this.level = level;
   }
}
