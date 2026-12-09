package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 0)
public class ControllerActions(p: PlayerController) : PlayerActions {
   private final val p: PlayerController

   init {
      this.p = p;
   }

   public override fun playPause() {
      this.p.toggle();
   }

   public override fun next() {
      PlayerController.next$default(this.p, false, 1, null);
   }

   public override fun previous() {
      this.p.previous();
   }

   public override fun stop() {
      if (this.p.getCurrent() != null) {
         if (this.p.getPlaying()) {
            this.p.toggle();
         }

         this.p.seek(0L);
      }
   }

   public override fun volumeUp() {
      this.p.changeVolume(RangesKt.coerceAtMost(this.p.getVolume() + 0.05F, 1.0F));
   }

   public override fun volumeDown() {
      this.p.changeVolume(RangesKt.coerceAtLeast(this.p.getVolume() - 0.05F, 0.0F));
   }
}
