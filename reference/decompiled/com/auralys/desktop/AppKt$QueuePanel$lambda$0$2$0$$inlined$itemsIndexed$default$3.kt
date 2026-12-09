package com.auralys.desktop

import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.material.icons.Icons.Rounded
import androidx.compose.material.icons.rounded.RemoveCircleOutlineKt
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.metrolist.innertube.models.SongItem
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function4
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$4\n+ 2 App.kt\ncom/auralys/desktop/AppKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,523:1\n562#2,2:524\n564#2:532\n565#2,2:539\n1047#3,6:526\n1047#3,6:533\n*S KotlinDebug\n*F\n+ 1 App.kt\ncom/auralys/desktop/AppKt\n*L\n563#1:526,6\n564#1:533,6\n*E\n"])
internal class `AppKt$QueuePanel$lambda$0$2$0$$inlined$itemsIndexed$default$3` : Function4<LazyItemScope, Integer, Composer, Integer, Unit> {
   fun `AppKt$QueuePanel$lambda$0$2$0$$inlined$itemsIndexed$default$3`(`$items`: java.util.List, var2: PlayerController) {
      this.$items = `$items`;
      this.$player$inlined = var2;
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

         var var10002: Any = this.$items.get(it);
         val `$changedx`: Int = 14 and `$dirty` or 112 and `$dirty`;
         val song: SongItem = var10002 as SongItem;
         `$composer`.startReplaceGroup(-1949156662);
         ComposerKt.sourceInformation(`$composer`, "CN(i,song)*562@32495L18,561@32460L309:App.kt#31dvcs");
         var var10000: SongItem = song;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1725443178, "CC(remember):App.kt#9igjgp");
         val `$this$cache$iv`: Boolean = `$composer`.changedInstance(this.$player$inlined) or (
            (`$changedx` and 112 xor 48) > 32 && `$composer`.changed(it) || (`$changedx` and 48) == 32
         );
         val `$i$f$cache`: Any = `$composer`.rememberedValue();
         var var44: Any;
         if (!`$this$cache$iv` && `$i$f$cache` != Composer.Companion.getEmpty()) {
            var44 = `$i$f$cache`;
         } else {
            var44 = new Function0<Unit>(this.$player$inlined, it) {
               {
                  this.$player = `$player`;
                  this.$i = `$i`;
               }

               public final void invoke() {
                  this.$player.jump(this.$i);
               }
            };
            var10000 = song;
            `$composer`.updateRememberedValue(var44);
            var44 = var44;
         }

         val var20: Function0 = var44 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         var44 = var20;
         var10002 = null;
         val var10003: Int = it + 1;
         val var10004: Boolean = it == this.$player$inlined.getIndex();
         val var47: java.util.List;
         if (it == this.$player$inlined.getIndex()) {
            `$composer`.startReplaceGroup(-1725435377);
            `$composer`.endReplaceGroup();
            var47 = CollectionsKt.emptyList();
         } else {
            `$composer`.startReplaceGroup(-1725439269);
            ComposerKt.sourceInformation(`$composer`, "563@32703L29");
            var var10005: java.lang.String = "Hapus dari antrean";
            val var10006: ImageVector = RemoveCircleOutlineKt.getRemoveCircleOutline(Rounded.INSTANCE);
            var var10007: Boolean = true;
            var var10008: Boolean = false;
            ComposerKt.sourceInformationMarkerStart(`$composer`, -1725436511, "CC(remember):App.kt#9igjgp");
            val `invalid$ivx`: Boolean = `$composer`.changedInstance(this.$player$inlined) or (
               (`$changedx` and 112 xor 48) > 32 && `$composer`.changed(it) || (`$changedx` and 48) == 32
            );
            val `it$ivx`: Any = `$composer`.rememberedValue();
            val var10009: Any;
            if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
               var10009 = `it$ivx`;
            } else {
               val var29: Function0 = new Function0<Unit>(this.$player$inlined, it) {
                  {
                     this.$player = `$player`;
                     this.$i = `$i`;
                  }

                  public final void invoke() {
                     this.$player.removeFromQueue(this.$i);
                  }
               };
               var44 = var20;
               var10002 = null;
               var10005 = "Hapus dari antrean";
               var10007 = true;
               var10008 = false;
               `$composer`.updateRememberedValue(var29);
               var10009 = var29;
            }

            val `$this$cache$ivx`: Function0 = var10009 as Function0;
            ComposerKt.sourceInformationMarkerEnd(`$composer`);
            val var43: java.util.List = CollectionsKt.listOf(new MenuEntry(var10005, var10006, var10007, var10008, `$this$cache$ivx`, 8, null));
            `$composer`.endReplaceGroup();
            var47 = var43;
         }

         ComponentsKt.SongRow(var10000, (Function0<Unit>)var44, (Modifier)var10002, var10003, var10004, var47, 0, `$composer`, 14 and `$changedx` shr 6, 68);
         `$composer`.endReplaceGroup();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }
   }
}
