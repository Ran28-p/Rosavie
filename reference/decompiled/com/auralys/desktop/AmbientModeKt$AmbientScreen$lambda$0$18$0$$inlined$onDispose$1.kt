package com.auralys.desktop

import androidx.compose.runtime.DisposableEffectResult
import kotlin.jvm.internal.SourceDebugExtension

@SourceDebugExtension(["SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 AmbientMode.kt\ncom/auralys/desktop/AmbientModeKt\n*L\n1#1,776:1\n345#2,3:777\n*E\n"])
public class `AmbientModeKt$AmbientScreen$lambda$0$18$0$$inlined$onDispose$1` : DisposableEffectResult {
   public open fun dispose() {
      AmbientMode.INSTANCE.setChrome(true);
      AmbientCursor.INSTANCE.restore();
   }
}
