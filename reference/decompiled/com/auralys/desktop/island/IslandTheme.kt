package com.auralys.desktop.island

import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.State
import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.graphics.Color
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nIslandTheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IslandTheme.kt\ncom/auralys/desktop/island/IslandTheme\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,189:1\n85#2:190\n117#2,2:191\n85#2:193\n117#2,2:194\n*S KotlinDebug\n*F\n+ 1 IslandTheme.kt\ncom/auralys/desktop/island/IslandTheme\n*L\n186#1:190\n186#1:191,2\n187#1:193\n187#1:194,2\n*E\n"])
public object IslandTheme {
   public final var p: IslandPalette by SnapshotStateKt.mutableStateOf$default(IslandPalettes.INSTANCE.getDARK(), null, 2, null)
      public final get() {
         return (p$delegate as State).getValue() as IslandPalette;
      }

      public final set(<set-?>) {
         p$delegate.setValue(var1);
      }


   public final var accent: Color by SnapshotStateKt.mutableStateOf$default(Color.box-impl(Color.Companion.getWhite-0d7_KjU()), null, 2, null)
      public final get() {
         return ((accent$delegate as State).getValue() as Color).unbox-impl();
      }

      public final set(<set-?>) {
         accent$delegate.setValue(Color.box-impl(var1));
      }

}
