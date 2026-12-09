package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 0)
public class IdleClock(timeoutMs: Long) {
   public final val timeoutMs: Long
   private final var last: Long

   init {
      this.timeoutMs = timeoutMs;
      this.last = -4611686018427387904L;
   }

   public fun poke(nowMs: Long) {
      this.last = nowMs;
   }

   public fun visible(nowMs: Long): Boolean {
      return nowMs - this.last < this.timeoutMs;
   }
}
