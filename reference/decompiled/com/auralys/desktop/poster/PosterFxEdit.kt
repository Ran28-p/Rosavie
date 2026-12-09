package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public object PosterFxEdit {
   public fun value(state: PosterState, s: FxSlider): Float {
      var var10000: Float;
      switch (PosterFxEdit.WhenMappings.$EnumSwitchMapping$0[s.ordinal()]) {
         case 1:
            var10000 = state.getFxLeak();
            break;
         case 2:
            var10000 = state.getFxStreak();
            break;
         case 3:
            var10000 = state.getFxSparkle();
            break;
         case 4:
            var10000 = state.getFxBloom();
            break;
         case 5:
            var10000 = state.getFxGrain();
            break;
         case 6:
            var10000 = state.getFxRim();
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      return var10000;
   }

   public fun setSlider(state: PosterState, s: FxSlider, v: Float) {
      val x: Float = RangesKt.coerceIn(v, 0.0F, 1.0F);
      switch (PosterFxEdit.WhenMappings.$EnumSwitchMapping$0[s.ordinal()]) {
         case 1:
            state.setFxLeak(x);
            break;
         case 2:
            state.setFxStreak(x);
            break;
         case 3:
            state.setFxSparkle(x);
            break;
         case 4:
            state.setFxBloom(x);
            break;
         case 5:
            state.setFxGrain(x);
            break;
         case 6:
            state.setFxRim(x);
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      state.setPreset(null);
   }

   public fun setGrade(state: PosterState, g: PosterGrade) {
      state.setGrade(g);
      state.setPreset(null);
   }

   public fun setPreset(state: PosterState, p: PosterFxPreset) {
      state.applyPreset(p);
   }
}
