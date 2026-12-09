package com.auralys.desktop.island

import androidx.compose.runtime.LongState
import androidx.compose.runtime.SnapshotLongStateKt
import androidx.compose.runtime.internal.StabilityInferred
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nIslandHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IslandHost.kt\ncom/auralys/desktop/island/IslandNav\n+ 2 SnapshotLongState.kt\nandroidx/compose/runtime/SnapshotLongStateKt__SnapshotLongStateKt\n*L\n1#1,416:1\n79#2:417\n112#2,2:418\n*S KotlinDebug\n*F\n+ 1 IslandHost.kt\ncom/auralys/desktop/island/IslandNav\n*L\n42#1:417\n42#1:418,2\n*E\n"])
public object IslandNav {
   public final var settingsRequest: Long by SnapshotLongStateKt.mutableLongStateOf(0L)
      public final get() {
         return (settingsRequest$delegate as LongState).getLongValue();
      }

      public final set(<set-?>) {
         settingsRequest$delegate.setLongValue(var1);
      }


   public const val SECTION: Int = 9
}
