package com.auralys.desktop

import androidx.compose.foundation.layout.PaddingKt
import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import com.metrolist.innertube.models.SongItem
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function4
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$4\n+ 2 DetailScreens.kt\ncom/auralys/desktop/DetailScreensKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,523:1\n231#2:524\n232#2:533\n1047#3,6:525\n118#4:531\n52#5:532\n*S KotlinDebug\n*F\n+ 1 DetailScreens.kt\ncom/auralys/desktop/DetailScreensKt\n*L\n231#1:525,6\n231#1:531\n231#1:532\n*E\n"])
internal class `DetailScreensKt$SongCollection$lambda$1$0$$inlined$itemsIndexed$default$3` : Function4<LazyItemScope, Integer, Composer, Integer, Unit> {
   fun `DetailScreensKt$SongCollection$lambda$1$0$$inlined$itemsIndexed$default$3`(
      `$items`: java.util.List, var2: PlayerController, var3: java.util.List, var4: java.lang.String, var5: Function1
   ) {
      this.$items = `$items`;
      this.$player$inlined = var2;
      this.$songs$inlined = var3;
      this.$playing$inlined = var4;
      this.$extraMenu$inlined = var5;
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
         val song: SongItem = var10002 as SongItem;
         `$composer`.startReplaceGroup(-930014289);
         ComposerKt.sourceInformation(`$composer`, "CN(i,song)*230@11707L25,230@11693L161:DetailScreens.kt#31dvcs");
         var var10000: SongItem = song;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1078378508, "CC(remember):DetailScreens.kt#9igjgp");
         val var13: Boolean = `$composer`.changedInstance(this.$player$inlined) or `$composer`.changedInstance(this.$songs$inlined) or (
            (`$changedx` and 112 xor 48) > 32 && `$composer`.changed(it) || (`$changedx` and 48) == 32
         );
         val `it$iv`: Any = `$composer`.rememberedValue();
         var var25: Any;
         if (!var13 && `it$iv` != Composer.Companion.getEmpty()) {
            var25 = `it$iv`;
         } else {
            var25 = new Function0<Unit>(this.$player$inlined, this.$songs$inlined, it) {
               {
                  this.$player = `$player`;
                  this.$songs = `$songs`;
                  this.$i = `$i`;
               }

               public final void invoke() {
                  this.$player.play(this.$songs, this.$i);
               }
            };
            var10000 = song;
            `$composer`.updateRememberedValue(var25);
            var25 = var25;
         }

         val `arg0$iv`: Function0 = var25 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComponentsKt.SongRow(
            var10000,
            `arg0$iv`,
            PaddingKt.padding-VpY3zN4$default(
               Modifier.Companion as Modifier, Dp.constructor-impl(ComponentsKt.getGutter() - Dp.constructor-impl((float)12)), 0.0F, 2, null
            ),
            it + 1,
            song.getId() == this.$playing$inlined,
            this.$extraMenu$inlined.invoke(song) as MutableList<MenuEntry>,
            0,
            `$composer`,
            14 and `$changedx` shr 6,
            64
         );
         `$composer`.endReplaceGroup();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }
   }
}
