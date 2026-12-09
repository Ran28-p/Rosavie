package com.auralys.desktop

import kotlin.enums.EnumEntries

public enum class ThumbAction {
   LIKE,
   PREVIOUS,
   PLAY_PAUSE,
   NEXT
   @JvmStatic
   fun getEntries(): EnumEntries<ThumbAction> {
      return $ENTRIES;
   }
}
