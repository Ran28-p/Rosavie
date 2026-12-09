package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public object PosterExit {
   public fun needsConfirm(hasPhoto: Boolean, songsChanged: Boolean, changedSinceSave: Boolean): Boolean {
      return changedSinceSave && (hasPhoto || songsChanged);
   }
}
