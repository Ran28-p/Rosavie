package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.geometry.Offset

@StabilityInferred(parameters = 0)
public class MenuSpec(at: Offset, entries: List<MenuEntry?>, title: String? = ...) : MenuSpec(at, entries, title) {
   public final val at: Offset
   public final val entries: List<MenuEntry?>
   public final val title: String?

   fun MenuSpec(at: Long, entries: MutableList<MenuEntry>, title: java.lang.String) {
      this.at = at;
      this.entries = entries;
      this.title = title;
   }
}
