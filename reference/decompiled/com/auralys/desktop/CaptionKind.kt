package com.auralys.desktop

import kotlin.enums.EnumEntries

private enum class CaptionKind {
   Minimize,
   Maximize,
   Restore,
   Close
   @JvmStatic
   fun getEntries(): EnumEntries<CaptionKind> {
      return $ENTRIES;
   }
}
