package com.auralys.desktop

import kotlin.enums.EnumEntries

public enum class ThumbIcon {
   HEART_OUTLINE,
   HEART_FILLED,
   PREVIOUS,
   PLAY,
   PAUSE,
   NEXT
   @JvmStatic
   fun getEntries(): EnumEntries<ThumbIcon> {
      return $ENTRIES;
   }
}
