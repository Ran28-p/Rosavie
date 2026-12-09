package com.auralys.desktop

import androidx.compose.animation.core.AnimationSpecKt
import androidx.compose.animation.core.SpringSpec
import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public object Motion {
   public final val Soft: SpringSpec<Float> = AnimationSpecKt.spring$default(0.8F, 380.0F, null, 4, null)
   public final val Snap: SpringSpec<Float> = AnimationSpecKt.spring$default(0.72F, 720.0F, null, 4, null)
   public final val Bouncy: SpringSpec<Float> = AnimationSpecKt.spring$default(0.55F, 420.0F, null, 4, null)
   public const val Quick: Int = 140
   public const val Normal: Int = 260
   public const val Slow: Int = 420
   public final val Gentle: SpringSpec<Float> = AnimationSpecKt.spring$default(1.0F, 200.0F, null, 4, null)
}
