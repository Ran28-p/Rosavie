package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public object IslandHit {
   public fun rect(s: IslandSurface, lineDp: Float, scale: Float, floating: Boolean, boxW: Int): RectPx {
      val tw: Int = IslandMetrics.INSTANCE.restWidthPx(s, lineDp, scale);
      val th: Int = IslandMetrics.INSTANCE.restHeightPx(s, scale);
      val f: Int = IslandMetrics.INSTANCE.restFlarePx(s, floating, scale);
      val gap: Int = IslandMetrics.INSTANCE.restGapPx(floating, scale);
      val tol: Int = if (s === IslandSurface.HOTZONE) 0 else 6;
      return new RectPx(
         (boxW - tw) / 2 - f - (if (s === IslandSurface.HOTZONE) 0 else 6),
         RangesKt.coerceAtLeast(gap - (if (s === IslandSurface.HOTZONE) 0 else 6), 0),
         (boxW + tw) / 2 + f + tol,
         gap + th + tol
      );
   }
}
