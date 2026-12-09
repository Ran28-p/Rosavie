package com.auralys.desktop.poster

import androidx.compose.runtime.DisposableEffectResult
import kotlin.jvm.internal.SourceDebugExtension

@SourceDebugExtension(["SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 PosterCanvas.kt\ncom/auralys/desktop/poster/PosterCanvasKt\n*L\n1#1,776:1\n86#2:777\n*E\n"])
public class `PosterCanvasKt$PosterCanvasImpl$lambda$4$0$$inlined$onDispose$1` : DisposableEffectResult {
   fun `PosterCanvasKt$PosterCanvasImpl$lambda$4$0$$inlined$onDispose$1`(var1: PosterAssets) {
      this.$assets$inlined = var1;
   }

   public open fun dispose() {
      if (this.$assets$inlined != null) {
         this.$assets$inlined.close();
      }
   }
}
