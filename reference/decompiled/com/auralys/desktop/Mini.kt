package com.auralys.desktop

import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.State
import androidx.compose.runtime.internal.StabilityInferred
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nExtras.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Extras.kt\ncom/auralys/desktop/Mini\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,529:1\n85#2:530\n117#2,2:531\n*S KotlinDebug\n*F\n+ 1 Extras.kt\ncom/auralys/desktop/Mini\n*L\n78#1:530\n78#1:531,2\n*E\n"])
public object Mini {
   public final var active: Boolean by SnapshotStateKt.mutableStateOf$default(false, null, 2, null)
      public final get() {
         return (active$delegate as State).getValue() as java.lang.Boolean;
      }

      public final set(<set-?>) {
         active$delegate.setValue(var1);
      }

}
