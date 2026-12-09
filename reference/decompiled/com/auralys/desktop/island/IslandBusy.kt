package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public object IslandBusy {
   public fun isFullscreenState(state: Int): Boolean {
      return state == 2 || state == 3 || state == 4;
   }
}
