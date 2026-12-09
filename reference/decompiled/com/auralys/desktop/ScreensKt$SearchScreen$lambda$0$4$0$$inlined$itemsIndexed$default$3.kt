package com.auralys.desktop

import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import com.metrolist.innertube.models.YTItem
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function4
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$4\n+ 2 Screens.kt\ncom/auralys/desktop/ScreensKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,523:1\n531#2:524\n1047#3,6:525\n*S KotlinDebug\n*F\n+ 1 Screens.kt\ncom/auralys/desktop/ScreensKt\n*L\n531#1:525,6\n*E\n"])
internal class `ScreensKt$SearchScreen$lambda$0$4$0$$inlined$itemsIndexed$default$3` : Function4<LazyItemScope, Integer, Composer, Integer, Unit> {
   fun `ScreensKt$SearchScreen$lambda$0$4$0$$inlined$itemsIndexed$default$3`(`$items`: java.util.List, var2: Nav, var3: java.util.List, var4: java.lang.String) {
      this.$items = `$items`;
      this.$nav$inlined = var2;
      this.$songs$inlined = var3;
      this.$playing$inlined = var4;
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
         `$composer`.startReplaceGroup(-1646425139);
         ComposerKt.sourceInformation(`$composer`, "CN(item)*530@23382L25,530@23368L69:Screens.kt#31dvcs");
         var var10000: YTItem = item;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1715678070, "CC(remember):Screens.kt#9igjgp");
         val `invalid$iv`: Boolean = `$composer`.changedInstance(this.$nav$inlined) or `$composer`.changedInstance(item) or `$composer`.changedInstance(
            this.$songs$inlined
         );
         val `it$iv`: Any = `$composer`.rememberedValue();
         if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
            var10001 = `it$iv`;
         } else {
            var10001 = new Function0<Unit>(this.$nav$inlined, item, this.$songs$inlined) {
               {
                  this.$nav = `$nav`;
                  this.$item = `$item`;
                  this.$songs = `$songs`;
               }

               public final void invoke() {
                  this.$nav.open(this.$item, this.$songs);
               }
            };
            var10000 = item;
            `$composer`.updateRememberedValue(var10001);
            var10001 = var10001;
         }

         val var19: Function0 = var10001 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComponentsKt.ItemRow(var10000, var19, item.getId() == this.$playing$inlined, `$composer`, 14 and `$changedx` shr 6, 0);
         `$composer`.endReplaceGroup();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }
   }
}
