package com.auralys.desktop

import androidx.compose.animation.core.EasingKt
import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorKt

@StabilityInferred(parameters = 0)
public class ShadeTransition(initial: ShadeValue = new ShadeValue(
         Color.Companion.getTransparent-0d7_KjU(), 0.0F, ShadeMath.INSTANCE.reach(ShadeLevel.Companion.getDEFAULT()), null
      )
) {
   private final var from: ShadeValue
   private final var to: ShadeValue
   private final var startMs: Long
   private final var durMs: Int

   init {
      this.from = initial;
      this.to = initial;
   }

   public fun current(nowMs: Long): ShadeValue {
      if (this.durMs > 0 && nowMs < this.startMs + this.durMs) {
         val f: Float = EasingKt.getFastOutSlowInEasing().transform(RangesKt.coerceIn((float)(nowMs - this.startMs) / (float)this.durMs, 0.0F, 1.0F));
         return new ShadeValue(
            ColorKt.lerp-jxsXWHM(this.from.getTint-0d7_KjU(), this.to.getTint-0d7_KjU(), f),
            this.from.getStrength() + (this.to.getStrength() - this.from.getStrength()) * f,
            this.from.getReach() + (this.to.getReach() - this.from.getReach()) * f,
            null
         );
      } else {
         return this.to;
      }
   }

   public fun settled(nowMs: Long): Boolean {
      return this.durMs <= 0 || nowMs >= this.startMs + this.durMs;
   }

   public fun retarget(nowMs: Long, target: ShadeTarget, animate: Boolean, ms: Int = 700) {
      val now: ShadeValue = this.current(nowMs);
      val var10000: Color = target.getTint-QN2ZGVo();
      val tint: Long = if (var10000 != null) var10000.unbox-impl() else now.getTint-0d7_KjU();
      val var10004: java.lang.Float = target.getReach();
      val next: ShadeValue = new ShadeValue(tint, target.getStrength(), var10004 ?: now.getReach(), null);
      if (!animate) {
         this.from = next;
         this.to = next;
         this.durMs = 0;
      } else {
         this.from = new ShadeValue(if (now.getStrength() < 0.004F) tint else now.getTint-0d7_KjU(), now.getStrength(), now.getReach(), null);
         this.to = next;
         this.startMs = nowMs;
         this.durMs = ms;
      }
   }

   fun ShadeTransition() {
      this(null, 1, null);
   }
}
