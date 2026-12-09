package com.auralys.desktop.poster

import androidx.compose.runtime.DisposableEffectResult
import com.auralys.desktop.Nav
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt

@SourceDebugExtension(["SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 PosterScreen.kt\ncom/auralys/desktop/poster/PosterScreenKt\n*L\n1#1,776:1\n125#2,4:777\n*E\n"])
public class `PosterScreenKt$PosterScreen$lambda$2$0$$inlined$onDispose$1` : DisposableEffectResult {
   fun `PosterScreenKt$PosterScreen$lambda$2$0$$inlined$onDispose$1`(var1: Nav, var2: Function1, var3: PosterController, var4: CoroutineScope) {
      this.$nav$inlined = var1;
      this.$ask$inlined = var2;
      this.$controller$inlined = var3;
      this.$scope$inlined = var4;
   }

   public open fun dispose() {
      if (this.$nav$inlined.getLeave().getAsk() === this.$ask$inlined) {
         this.$nav$inlined.getLeave().setAsk(null);
      }

      this.$controller$inlined.release();
      CoroutineScopeKt.cancel$default(this.$scope$inlined, null, 1, null);
   }
}
