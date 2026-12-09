package com.auralys.desktop

import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import com.metrolist.innertube.models.SongItem
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function4
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$4\n+ 2 LibraryScreen.kt\ncom/auralys/desktop/LibraryScreenKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,523:1\n75#2:524\n76#2:531\n1047#3,6:525\n*S KotlinDebug\n*F\n+ 1 LibraryScreen.kt\ncom/auralys/desktop/LibraryScreenKt\n*L\n75#1:525,6\n*E\n"])
internal class `LibraryScreenKt$SongList$lambda$0$0$$inlined$itemsIndexed$default$3` : Function4<LazyItemScope, Integer, Composer, Integer, Unit> {
   fun `LibraryScreenKt$SongList$lambda$0$0$$inlined$itemsIndexed$default$3`(
      `$items`: java.util.List, var2: PlayerController, var3: java.util.List, var4: java.lang.String
   ) {
      this.$items = `$items`;
      this.$player$inlined = var2;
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

         val var10002: Any = this.$items.get(it);
         val `$changedx`: Int = 14 and `$dirty` or 112 and `$dirty`;
         val song: SongItem = var10002 as SongItem;
         `$composer`.startReplaceGroup(-1961956613);
         ComposerKt.sourceInformation(`$composer`, "CN(i,song)*74@3967L25,74@3953L85:LibraryScreen.kt#31dvcs");
         var var10000: SongItem = song;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1033119860, "CC(remember):LibraryScreen.kt#9igjgp");
         val `invalid$iv`: Boolean = `$composer`.changedInstance(this.$player$inlined) or `$composer`.changedInstance(this.$songs$inlined) or (
            (`$changedx` and 112 xor 48) > 32 && `$composer`.changed(it) || (`$changedx` and 48) == 32
         );
         val `it$iv`: Any = `$composer`.rememberedValue();
         var var21: Any;
         if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
            var21 = `it$iv`;
         } else {
            var21 = new Function0<Unit>(this.$player$inlined, this.$songs$inlined, it) {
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
            `$composer`.updateRememberedValue(var21);
            var21 = var21;
         }

         val var20: Function0 = var21 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComponentsKt.SongRow(var10000, var20, null, it + 1, song.getId() == this.$playing$inlined, null, 0, `$composer`, 14 and `$changedx` shr 6, 100);
         `$composer`.endReplaceGroup();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }
   }
}
