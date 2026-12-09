package com.auralys.desktop

import kotlin.enums.EnumEntries

public enum class ShelfLayout {
   LIST,
   BIG,
   WIDE,
   TILE,
   SMALL
   @JvmStatic
   fun getEntries(): EnumEntries<ShelfLayout> {
      return $ENTRIES;
   }
}
