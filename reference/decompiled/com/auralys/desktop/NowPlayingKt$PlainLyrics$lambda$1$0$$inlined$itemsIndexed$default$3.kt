package com.auralys.desktop

import androidx.compose.foundation.layout.SizeKt
import androidx.compose.foundation.layout.SpacerKt
import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import kotlin.jvm.functions.Function4
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$4\n+ 2 NowPlaying.kt\ncom/auralys/desktop/NowPlayingKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,523:1\n181#2,2:524\n183#2,4:527\n118#3:526\n*S KotlinDebug\n*F\n+ 1 NowPlaying.kt\ncom/auralys/desktop/NowPlayingKt\n*L\n182#1:526\n*E\n"])
internal class `NowPlayingKt$PlainLyrics$lambda$1$0$$inlined$itemsIndexed$default$3` : Function4<LazyItemScope, Integer, Composer, Integer, Unit> {
   fun `NowPlayingKt$PlainLyrics$lambda$1$0$$inlined$itemsIndexed$default$3`(`$items`: java.util.List, var2: LazyListState, var3: Settings) {
      this.$items = `$items`;
      this.$state$inlined = var2;
      this.$settings$inlined = var3;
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
         val line: java.lang.String = var10002 as java.lang.String;
         `$composer`.startReplaceGroup(-239369514);
         ComposerKt.sourceInformation(`$composer`, "CN(i,line):NowPlaying.kt#31dvcs");
         if (line.length() == 0) {
            `$composer`.startReplaceGroup(-239353240);
            ComposerKt.sourceInformation(`$composer`, "181@10139L30");
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)22)), `$composer`, 6);
            `$composer`.endReplaceGroup();
         } else {
            `$composer`.startReplaceGroup(-239284947);
            ComposerKt.sourceInformation(`$composer`, "183@10232L31,183@10207L57");
            NowPlayingKt.access$PlainRow(
               line,
               it,
               this.$state$inlined,
               NowPlayingKt.access$lyricStyle(this.$settings$inlined.getLyricsSize(), `$composer`, 0),
               `$composer`,
               14 and `$changedx` shr 6 or 112 and `$changedx`
            );
            `$composer`.endReplaceGroup();
         }

         `$composer`.endReplaceGroup();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }
   }
}
