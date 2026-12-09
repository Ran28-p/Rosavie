package com.auralys.desktop

import androidx.compose.runtime.MutableLongState
import androidx.compose.runtime.SnapshotLongStateKt
import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public object ShadeLive {
   public final val transition: ShadeTransition = new ShadeTransition(null, 1, null)
   public final val cache: ShadeBrushCache = new ShadeBrushCache()
   public final val tick: MutableLongState = SnapshotLongStateKt.mutableLongStateOf(0L)
}
