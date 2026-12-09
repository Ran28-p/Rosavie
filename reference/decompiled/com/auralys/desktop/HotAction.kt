package com.auralys.desktop

import kotlin.enums.EnumEntries

public enum class HotAction {
   PLAY_PAUSE,
   NEXT,
   PREVIOUS,
   STOP,
   VOLUME_UP,
   VOLUME_DOWN
   @JvmStatic
   fun getEntries(): EnumEntries<HotAction> {
      return $ENTRIES;
   }
}
