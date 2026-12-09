package com.auralys.desktop

import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import com.metrolist.innertube.models.SongItem
import com.metrolist.innertube.models.YTItem
import com.metrolist.innertube.pages.HomePage.Section
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function4
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$4\n+ 2 Screens.kt\ncom/auralys/desktop/ScreensKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,523:1\n254#2:524\n1047#3,6:525\n*S KotlinDebug\n*F\n+ 1 Screens.kt\ncom/auralys/desktop/ScreensKt\n*L\n254#1:525,6\n*E\n"])
internal class `ScreensKt$HomeScreen$lambda$14$0$$inlined$itemsIndexed$default$3` : Function4<LazyItemScope, Integer, Composer, Integer, Unit> {
   fun `ScreensKt$HomeScreen$lambda$14$0$$inlined$itemsIndexed$default$3`(`$items`: java.util.List, var2: Nav) {
      this.$items = `$items`;
      this.$nav$inlined = var2;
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
         val section: Section = var10001 as Section;
         `$composer`.startReplaceGroup(-983969608);
         ComposerKt.sourceInformation(`$composer`, "CN(section)*253@10774L36,253@10735L76:Screens.kt#31dvcs");
         val var10000: java.lang.String = section.getTitle();
         var10001 = section.getItems();
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1971402397, "CC(remember):Screens.kt#9igjgp");
         val `invalid$iv`: Boolean = `$composer`.changedInstance(this.$nav$inlined);
         val `it$iv`: Any = `$composer`.rememberedValue();
         val var10002: Any;
         if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
            var10002 = `it$iv`;
         } else {
            val var19: Function2 = new Function2<YTItem, java.util.List<? extends SongItem>, Unit>(this.$nav$inlined) {
               {
                  this.$nav = `$nav`;
               }

               public final void invoke(YTItem item, java.util.List<SongItem> ctx) {
                  this.$nav.open(item, ctx);
               }
            };
            `$composer`.updateRememberedValue(var19);
            var10002 = var19;
         }

         val var21: Function2 = var10002 as Function2;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComponentsKt.ShelfRow(var10000, (java.util.List<? extends YTItem>)var10001, var21, null, `$composer`, 0, 8);
         `$composer`.endReplaceGroup();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }
   }
}
