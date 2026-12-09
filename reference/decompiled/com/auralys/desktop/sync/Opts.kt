package com.auralys.desktop.sync

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public class Opts(dayOf: (Long) -> Long, maxEvents: Int, searchCap: Int, now: Long, newPlaylistId: (Set<String>) -> String = Opts::_init_$lambda$0) {
   public final val dayOf: (Long) -> Long
   public final val maxEvents: Int
   public final val searchCap: Int
   public final val now: Long
   public final val newPlaylistId: (Set<String>) -> String

   init {
      this.dayOf = dayOf;
      this.maxEvents = maxEvents;
      this.searchCap = searchCap;
      this.now = now;
      this.newPlaylistId = newPlaylistId;
   }

   @JvmStatic
   fun `_init_$lambda$0`(`$now`: Long, taken: java.util.Set): java.lang.String {
      var t: Long = `$now`;

      while (taken.contains("pl-" + t)) {
         t++;
      }

      return "pl-$t";
   }
}
