package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public object IslandToastKinds {
   public fun classify(text: String): IslandToastKind? {
      return if (StringsKt.startsWith$default(text, "Timer tidur selesai", false, 2, null))
         IslandToastKind.SLEEP
         else
         (
            if (StringsKt.startsWith$default(text, "Diunduh:", false, 2, null))
               IslandToastKind.DOWNLOAD
               else
               (if (StringsKt.startsWith$default(text, "Sinkron selesai", false, 2, null)) IslandToastKind.SYNC else null)
         );
   }
}
