package com.auralys.desktop.poster

import kotlin.enums.EnumEntries

public enum class ExportJob {
   NONE,
   SAVE,
   COPY
   @JvmStatic
   fun getEntries(): EnumEntries<ExportJob> {
      return $ENTRIES;
   }
}
