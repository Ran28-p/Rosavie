package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.util.HashMap

@StabilityInferred(parameters = 0)
public class ThumbClickRouter(actions: ThumbActions, clock: () -> Long, debounceMs: Long = 200L) {
   private final val actions: ThumbActions
   private final val clock: () -> Long
   private final val debounceMs: Long
   private final val last: HashMap<ThumbAction, Long>

   init {
      this.actions = actions;
      this.clock = clock;
      this.debounceMs = debounceMs;
      this.last = new HashMap<>();
   }

   public fun click(id: Int): Boolean {
      val var10000: ThumbAction = ThumbIds.INSTANCE.action(id);
      if (var10000 == null) {
         return false;
      } else {
         val now: Long = (this.clock.invoke() as java.lang.Number).longValue();
         val before: java.lang.Long = this.last.get(var10000);
         if (before != null && now - before < this.debounceMs) {
            return false;
         } else {
            this.last.put(var10000, now);
            switch (ThumbClickRouter.WhenMappings.$EnumSwitchMapping$0[var10000.ordinal()]) {
               case 1:
                  this.actions.like();
                  break;
               case 2:
                  this.actions.previous();
                  break;
               case 3:
                  this.actions.playPause();
                  break;
               case 4:
                  this.actions.next();
                  break;
               default:
                  throw new NoWhenBranchMatchedException();
            }

            return true;
         }
      }
   }
}
