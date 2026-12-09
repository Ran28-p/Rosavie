package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 0)
public class AwakeKeeper(lock: AwakeLock) {
   private final val lock: AwakeLock

   public final var held: Boolean
      private set

   public final var holds: Int
      private set

   public final var releases: Int
      private set

   init {
      this.lock = lock;
   }

   public fun update(showing: Boolean, playing: Boolean) {
      val want: Boolean = showing && playing;
      if (showing && playing && !this.held) {
         this.lock.hold();
         this.held = true;
         val var5: Int = this.holds++;
      } else if (!want && this.held) {
         this.lock.release();
         this.held = false;
         val var4: Int = this.releases++;
      }
   }
}
