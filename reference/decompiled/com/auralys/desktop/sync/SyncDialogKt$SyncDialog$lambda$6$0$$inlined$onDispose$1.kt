package com.auralys.desktop.sync

import androidx.compose.runtime.DisposableEffectResult
import com.auralys.desktop.Overlay
import kotlin.jvm.internal.SourceDebugExtension

@SourceDebugExtension(["SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 SyncDialog.kt\ncom/auralys/desktop/sync/SyncDialogKt\n*L\n1#1,776:1\n60#2,3:777\n*E\n"])
public class `SyncDialogKt$SyncDialog$lambda$6$0$$inlined$onDispose$1` : DisposableEffectResult {
   fun `SyncDialogKt$SyncDialog$lambda$6$0$$inlined$onDispose$1`(var1: SyncSession) {
      this.$session$inlined = var1;
   }

   public open fun dispose() {
      this.$session$inlined.stop();
      Overlay.INSTANCE.setBusy(false);
   }
}
