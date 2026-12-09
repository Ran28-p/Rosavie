package com.auralys.desktop.island

import androidx.compose.runtime.DisposableEffectResult
import kotlin.jvm.internal.SourceDebugExtension

@SourceDebugExtension(["SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 IslandUi.kt\ncom/auralys/desktop/island/IslandUiKt\n*L\n1#1,776:1\n468#2:777\n*E\n"])
public class `IslandUiKt$HoverCount$lambda$0$0$$inlined$onDispose$1` : DisposableEffectResult {
   fun `IslandUiKt$HoverCount$lambda$0$0$$inlined$onDispose$1`(var1: Boolean, var2: IslandActions) {
      this.$hovered$inlined = var1;
      this.$act$inlined = var2;
   }

   public open fun dispose() {
      if (this.$hovered$inlined && this.$act$inlined.getOverButton() > 0) {
         this.$act$inlined.setOverButton(this.$act$inlined.getOverButton() + -1);
      }
   }
}
