package com.auralys.desktop

import androidx.compose.runtime.DisposableEffectResult
import kotlin.jvm.internal.SourceDebugExtension

@SourceDebugExtension(["SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 CoverTint.kt\ncom/auralys/desktop/CoverTintKt\n*L\n1#1,776:1\n220#2:777\n*E\n"])
public class `CoverTintKt$PageTintEffect$lambda$1$0$$inlined$onDispose$1` : DisposableEffectResult {
   fun `CoverTintKt$PageTintEffect$lambda$1$0$$inlined$onDispose$1`(var1: Any) {
      this.$owner$inlined = var1;
   }

   public open fun dispose() {
      PageTint.INSTANCE.remove(this.$owner$inlined);
   }
}
