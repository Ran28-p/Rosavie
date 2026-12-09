package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.graphics.Color

@StabilityInferred(parameters = 1)
public class StreakTier(index: Int,
   minDays: Int,
   name: String,
   outer: List<Color>,
   mid: List<Color>,
   core: List<Color>,
   glow: Color,
   tongues: Int,
   embers: Int,
   halo: Boolean
) : StreakTier(index, minDays, name, outer, mid, core, glow, tongues, embers, halo) {
   public final val index: Int
   public final val minDays: Int
   public final val name: String
   public final val outer: List<Color>
   public final val mid: List<Color>
   public final val core: List<Color>
   public final val glow: Color
   public final val tongues: Int
   public final val embers: Int
   public final val halo: Boolean

   public final val accent: Color
      public final get() {
         return this.mid.get(0).unbox-impl();
      }


   public final val tip: Color
      public final get() {
         return this.core.get(0).unbox-impl();
      }


   fun StreakTier(
      index: Int,
      minDays: Int,
      name: java.lang.String,
      outer: MutableList<Color>,
      mid: MutableList<Color>,
      core: MutableList<Color>,
      glow: Long,
      tongues: Int,
      embers: Int,
      halo: Boolean
   ) {
      this.index = index;
      this.minDays = minDays;
      this.name = name;
      this.outer = outer;
      this.mid = mid;
      this.core = core;
      this.glow = glow;
      this.tongues = tongues;
      this.embers = embers;
      this.halo = halo;
   }
}
