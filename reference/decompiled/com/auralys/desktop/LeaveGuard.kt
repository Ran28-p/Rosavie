package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 0)
public class LeaveGuard {
   public final var ask: ((() -> Unit) -> Boolean)?
      internal set

   public fun run(go: () -> Unit) {
      if (this.ask == null || !this.ask.invoke(go) as java.lang.Boolean) {
         go.invoke();
      }
   }
}
