package com.auralys.desktop

import com.metrolist.innertube.pages.HomePage.Section

private object HomeMemory {
   public final var sections: List<Section> = CollectionsKt.emptyList()
      internal set

   public final var continuation: String?
      internal set

   public final var at: Long
      internal set

   public fun fresh(): Boolean {
      return !sections.isEmpty() && System.currentTimeMillis() - at < 600000L;
   }

   public fun save(list: List<Section>, next: String?) {
      sections = list;
      continuation = next;
      at = System.currentTimeMillis();
   }

   public fun clear() {
      sections = CollectionsKt.emptyList();
      continuation = null;
      at = 0L;
   }
}
