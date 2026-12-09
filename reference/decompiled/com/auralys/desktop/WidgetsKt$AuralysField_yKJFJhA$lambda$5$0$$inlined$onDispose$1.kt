package com.auralys.desktop

import androidx.compose.runtime.DisposableEffectResult
import androidx.compose.runtime.MutableState
import kotlin.jvm.internal.SourceDebugExtension

@SourceDebugExtension(["SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 Widgets.kt\ncom/auralys/desktop/WidgetsKt\n*L\n1#1,776:1\n482#2:777\n*E\n"])
public class `WidgetsKt$AuralysField_yKJFJhA$lambda$5$0$$inlined$onDispose$1` : DisposableEffectResult {
   fun `WidgetsKt$AuralysField_yKJFJhA$lambda$5$0$$inlined$onDispose$1`(var1: MutableState) {
      this.$focused$delegate$inlined = var1;
   }

   public open fun dispose() {
      if (WidgetsKt.access$AuralysField_yKJFJhA$lambda$1(this.$focused$delegate$inlined)) {
         Typing.INSTANCE.setActive(false);
      }
   }
}
