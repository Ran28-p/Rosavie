package com.auralys.desktop

import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import kotlin.jvm.functions.Function4
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$4\n+ 2 Recap.kt\ncom/auralys/desktop/RecapKt\n*L\n1#1,523:1\n129#2:524\n*E\n"])
internal class `RecapKt$RecapScreen$lambda$18$0$$inlined$itemsIndexed$default$6` : Function4<LazyItemScope, Integer, Composer, Integer, Unit> {
   fun `RecapKt$RecapScreen$lambda$18$0$$inlined$itemsIndexed$default$6`(`$items`: java.util.List) {
      this.$items = `$items`;
   }

   @Composable
   @FunctionKeyMeta(key = 2039820996, startOffset = 10658, endOffset = 10700)
   fun LazyItemScope.invoke(it: Int, `$composer`: Composer, `$changed`: Int) {
      ComposerKt.sourceInformation(`$composer`, "CN(it)214@10668L26:LazyDsl.kt#428nma");
      var `$dirty`: Int = `$changed`;
      if ((`$changed` and 6) == 0) {
         `$dirty` = `$changed` or (if (`$composer`.changed(`$this$items`)) 4 else 2);
      }

      if ((`$changed` and 48) == 0) {
         `$dirty` |= if (`$composer`.changed(it)) 32 else 16;
      }

      if (`$composer`.shouldExecute((`$dirty` and 147) != 146, `$dirty` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2039820996, `$dirty`, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
         }

         val var10002: Any = this.$items.get(it);
         val `$changedx`: Int = 14 and `$dirty` or 112 and `$dirty`;
         val r: Ranked = var10002 as Ranked;
         `$composer`.startReplaceGroup(-1422072219);
         ComposerKt.sourceInformation(`$composer`, "CN(i,r)*128@6333L47:Recap.kt#31dvcs");
         StatsScreenKt.RankRow(it + 1, r, true, null, `$composer`, 3456 or Ranked.$stable shl 3 or 112 and `$changedx` shr 3, 0);
         `$composer`.endReplaceGroup();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }
   }
}
