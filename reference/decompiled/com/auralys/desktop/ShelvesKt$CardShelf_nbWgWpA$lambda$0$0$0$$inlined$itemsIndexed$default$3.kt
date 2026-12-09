package com.auralys.desktop

import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import com.metrolist.innertube.models.YTItem
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function4
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$4\n+ 2 Shelves.kt\ncom/auralys/desktop/ShelvesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,523:1\n305#2:524\n1047#3,6:525\n*S KotlinDebug\n*F\n+ 1 Shelves.kt\ncom/auralys/desktop/ShelvesKt\n*L\n305#1:525,6\n*E\n"])
internal class `ShelvesKt$CardShelf_nbWgWpA$lambda$0$0$0$$inlined$itemsIndexed$default$3` : Function4<LazyItemScope, Integer, Composer, Integer, Unit> {
   fun `ShelvesKt$CardShelf_nbWgWpA$lambda$0$0$0$$inlined$itemsIndexed$default$3`(
      `$items`: java.util.List, var2: Function4, var3: Function2, var4: java.util.List
   ) {
      this.$items = `$items`;
      this.$card$inlined = var2;
      this.$onOpen$inlined = var3;
      this.$songs$inlined = var4;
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

         var var10001: Any = this.$items.get(it);
         val `$changedx`: Int = 14 and `$dirty` or 112 and `$dirty`;
         val item: YTItem = var10001 as YTItem;
         `$composer`.startReplaceGroup(-593839082);
         ComposerKt.sourceInformation(`$composer`, "CN(item)*304@15201L23,304@15190L34:Shelves.kt#31dvcs");
         val var10000: Function4 = this.$card$inlined;
         var10001 = item;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 535033570, "CC(remember):Shelves.kt#9igjgp");
         val `invalid$iv`: Boolean = `$composer`.changed(this.$onOpen$inlined) or `$composer`.changedInstance(item) or `$composer`.changedInstance(
            this.$songs$inlined
         );
         val `it$iv`: Any = `$composer`.rememberedValue();
         val var10002: Any;
         if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
            var10002 = `it$iv`;
         } else {
            val var19: Function0 = new Function0<Unit>(this.$onOpen$inlined, item, this.$songs$inlined) {
               {
                  this.$onOpen = `$onOpen`;
                  this.$item = `$item`;
                  this.$songs = `$songs`;
               }

               public final void invoke() {
                  this.$onOpen.invoke(this.$item, this.$songs);
               }
            };
            var10001 = item;
            `$composer`.updateRememberedValue(var19);
            var10002 = var19;
         }

         val var21: Function0 = var10002 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         var10000.invoke(var10001, var21, `$composer`, 14 and `$changedx` shr 6);
         `$composer`.endReplaceGroup();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }
   }
}
