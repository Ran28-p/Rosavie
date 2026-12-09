package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public object PosterLayouts {
   public fun poses(layout: PosterLayout, count: Int): List<CardPose> {
      return PosterLayoutMath.INSTANCE.poses(layout, count);
   }
}
