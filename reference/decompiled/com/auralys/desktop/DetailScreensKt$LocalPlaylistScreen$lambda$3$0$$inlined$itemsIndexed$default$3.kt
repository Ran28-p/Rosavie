package com.auralys.desktop

import androidx.compose.foundation.layout.PaddingKt
import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.material.icons.Icons.Rounded
import androidx.compose.material.icons.rounded.RemoveCircleOutlineKt
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import com.metrolist.innertube.models.SongItem
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function4
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$4\n+ 2 DetailScreens.kt\ncom/auralys/desktop/DetailScreensKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,523:1\n269#2,2:524\n271#2:534\n272#2,2:541\n1047#3,6:526\n1047#3,6:535\n118#4:532\n52#5:533\n*S KotlinDebug\n*F\n+ 1 DetailScreens.kt\ncom/auralys/desktop/DetailScreensKt\n*L\n270#1:526,6\n271#1:535,6\n270#1:532\n270#1:533\n*E\n"])
internal class `DetailScreensKt$LocalPlaylistScreen$lambda$3$0$$inlined$itemsIndexed$default$3` : Function4<LazyItemScope, Integer, Composer, Integer, Unit> {
   fun `DetailScreensKt$LocalPlaylistScreen$lambda$3$0$$inlined$itemsIndexed$default$3`(
      `$items`: java.util.List, var2: PlayerController, var3: java.util.List, var4: java.lang.String, var5: UserPlaylist
   ) {
      this.$items = `$items`;
      this.$player$inlined = var2;
      this.$songs$inlined = var3;
      this.$playing$inlined = var4;
      this.$playlist$inlined = var5;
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
         `$composer`.startReplaceGroup(1810230657);
         ComposerKt.sourceInformation(`$composer`, "CN(i,song)*269@13651L25,270@13888L50,268@13620L334:DetailScreens.kt#31dvcs");
         var var10000: SongItem = song;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 889679213, "CC(remember):DetailScreens.kt#9igjgp");
         var `invalid$iv`: Boolean = `$composer`.changedInstance(this.$player$inlined) or `$composer`.changedInstance(this.$songs$inlined) or (
            (`$changedx` and 112 xor 48) > 32 && `$composer`.changed(it) || (`$changedx` and 48) == 32
         );
         var `it$iv`: Any = `$composer`.rememberedValue();
         var var47: Any;
         if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
            var47 = `it$iv`;
         } else {
            var47 = new Function0<Unit>(this.$player$inlined, this.$songs$inlined, it) {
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
            `$composer`.updateRememberedValue(var47);
            var47 = var47;
         }

         var `arg0$iv`: Function0 = var47 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         var47 = `arg0$iv`;
         var10002 = PaddingKt.padding-VpY3zN4$default(
            Modifier.Companion as Modifier, Dp.constructor-impl(ComponentsKt.getGutter() - Dp.constructor-impl((float)12)), 0.0F, 2, null
         );
         val var10003: Int = it + 1;
         val var10004: Boolean = song.getId() == this.$playing$inlined;
         var var10005: java.lang.String = "Hapus dari playlist";
         val var10006: ImageVector = RemoveCircleOutlineKt.getRemoveCircleOutline(Rounded.INSTANCE);
         var var10007: Boolean = true;
         var var10008: Boolean = false;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 889686822, "CC(remember):DetailScreens.kt#9igjgp");
         `invalid$iv` = `$composer`.changedInstance(this.$playlist$inlined) or `$composer`.changedInstance(song);
         `it$iv` = `$composer`.rememberedValue();
         val var10009: Any;
         if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
            var10009 = `it$iv`;
         } else {
            val var29: Function0 = new Function0<Unit>(this.$playlist$inlined, song) {
               {
                  this.$playlist = `$playlist`;
                  this.$song = `$song`;
               }

               public final void invoke() {
                  Store.INSTANCE.removeFromPlaylist(this.$playlist.getId(), this.$song.getId());
               }
            };
            var47 = `arg0$iv`;
            var10005 = "Hapus dari playlist";
            var10007 = true;
            var10008 = false;
            `$composer`.updateRememberedValue(var29);
            var10009 = var29;
         }

         `arg0$iv` = var10009 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComponentsKt.SongRow(
            var10000,
            (Function0<Unit>)var47,
            (Modifier)var10002,
            var10003,
            var10004,
            CollectionsKt.listOf(new MenuEntry(var10005, var10006, var10007, var10008, `arg0$iv`, 8, null)),
            0,
            `$composer`,
            14 and `$changedx` shr 6 or MenuEntry.$stable shl 15,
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
