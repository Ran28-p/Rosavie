package com.auralys.desktop.poster

import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.internal.FunctionKeyMeta
import com.metrolist.innertube.models.SongItem
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function4
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$4\n+ 2 PosterPicker.kt\ncom/auralys/desktop/poster/PosterPickerKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,523:1\n91#2,3:524\n94#2:533\n1047#3,6:527\n*S KotlinDebug\n*F\n+ 1 PosterPicker.kt\ncom/auralys/desktop/poster/PosterPickerKt\n*L\n93#1:527,6\n*E\n"])
internal class `PosterPickerKt$PosterPickerDialog$lambda$4$0$1$0$$inlined$items$default$4` : Function4<LazyItemScope, Integer, Composer, Integer, Unit> {
   fun `PosterPickerKt$PosterPickerDialog$lambda$4$0$1$0$$inlined$items$default$4`(`$items`: java.util.List, var2: MutableState) {
      this.$items = `$items`;
      this.$selected$delegate$inlined = var2;
   }

   @Composable
   @FunctionKeyMeta(key = 802480018, startOffset = 8824, endOffset = 8862)
   fun LazyItemScope.invoke(it: Int, `$composer`: Composer, `$changed`: Int) {
      ComposerKt.sourceInformation(`$composer`, "CN(it)178@8834L22:LazyDsl.kt#428nma");
      var `$dirty`: Int = `$changed`;
      if ((`$changed` and 6) == 0) {
         `$dirty` = `$changed` or (if (`$composer`.changed(`$this$items`)) 4 else 2);
      }

      if ((`$changed` and 48) == 0) {
         `$dirty` |= if (`$composer`.changed(it)) 32 else 16;
      }

      if (`$composer`.shouldExecute((`$dirty` and 147) != 146, `$dirty` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(802480018, `$dirty`, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
         }

         val var10001: Any = this.$items.get(it);
         val `$changedx`: Int = 14 and `$dirty`;
         val song: SongItem = var10001 as SongItem;
         `$composer`.startReplaceGroup(-1550443408);
         ComposerKt.sourceInformation(`$composer`, "CN(song)*92@4572L51,92@4544L79:PosterPicker.kt#jtpkeh");
         val on: Boolean = PosterPickerKt.access$PosterPickerDialog$lambda$2(this.$selected$delegate$inlined).contains(song.getId());
         val disabled: Boolean = PosterPick.isDisabled$default(
            PosterPick.INSTANCE, PosterPickerKt.access$PosterPickerDialog$lambda$2(this.$selected$delegate$inlined), song.getId(), 0, 4, null
         );
         var var10000: SongItem = song;
         var var25: Boolean = on;
         var var10002: Boolean = disabled;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1574029966, "CC(remember):PosterPicker.kt#9igjgp");
         val `invalid$iv`: Boolean = `$composer`.changedInstance(song);
         val `it$iv`: Any = `$composer`.rememberedValue();
         val var10003: Any;
         if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
            var10003 = `it$iv`;
         } else {
            val var22: Function0 = new Function0<Unit>(song, this.$selected$delegate$inlined) {
               {
                  this.$song = `$song`;
                  this.$selected$delegate = `$selected$delegate`;
               }

               public final void invoke() {
                  PosterPickerKt.access$PosterPickerDialog$lambda$3(
                     this.$selected$delegate,
                     PosterPick.toggle$default(
                        PosterPick.INSTANCE, PosterPickerKt.access$PosterPickerDialog$lambda$2(this.$selected$delegate), this.$song.getId(), 0, 4, null
                     )
                  );
               }
            };
            var10000 = song;
            var25 = on;
            var10002 = disabled;
            `$composer`.updateRememberedValue(var22);
            var10003 = var22;
         }

         val var24: Function0 = var10003 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         PosterPickerKt.access$PickRow(var10000, var25, var10002, var24, `$composer`, 14 and `$changedx` shr 3);
         `$composer`.endReplaceGroup();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }
   }
}
