package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public object NoIslandToggle : IslandToggle {
   public open val available: Boolean

   public open var enabled: Boolean
      internal final set
}
