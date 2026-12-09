package com.auralys.desktop

import kotlin.enums.EnumEntries

public enum class Surf {
   Card,
   Float,
   Sidebar,
   Control,
   Menu,
   Glass
   @JvmStatic
   fun getEntries(): EnumEntries<Surf> {
      return $ENTRIES;
   }
}
