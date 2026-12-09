package com.auralys.desktop.sync

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 0)
public class MergeResult(local: SyncLocal, state: SyncStateData, counts: SyncCounts) {
   public final val local: SyncLocal
   public final val state: SyncStateData
   public final val counts: SyncCounts

   init {
      this.local = local;
      this.state = state;
      this.counts = counts;
   }
}
