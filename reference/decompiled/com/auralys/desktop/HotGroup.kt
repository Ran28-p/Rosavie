package com.auralys.desktop

import kotlin.enums.EnumEntries

public enum class HotGroup {
   MEDIA,
   GLOBAL
   @JvmStatic
   fun getEntries(): EnumEntries<HotGroup> {
      return $ENTRIES;
   }
}
