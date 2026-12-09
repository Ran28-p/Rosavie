package com.auralys.desktop

import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.State
import androidx.compose.runtime.internal.StabilityInferred
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nApp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 App.kt\ncom/auralys/desktop/Typing\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,613:1\n85#2:614\n117#2,2:615\n*S KotlinDebug\n*F\n+ 1 App.kt\ncom/auralys/desktop/Typing\n*L\n111#1:614\n111#1:615,2\n*E\n"])
public object Typing {
   public final var active: Boolean by SnapshotStateKt.mutableStateOf$default(false, null, 2, null)
      public final get() {
         return (active$delegate as State).getValue() as java.lang.Boolean;
      }

      public final set(<set-?>) {
         active$delegate.setValue(var1);
      }

}
