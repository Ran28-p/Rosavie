package com.auralys.desktop

import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.State
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.text.TextStyle
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function4
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$4\n+ 2 NowPlaying.kt\ncom/auralys/desktop/NowPlayingKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,523:1\n252#2,3:524\n255#2:533\n256#2:540\n1047#3,6:527\n1047#3,6:534\n*S KotlinDebug\n*F\n+ 1 NowPlaying.kt\ncom/auralys/desktop/NowPlayingKt\n*L\n254#1:527,6\n255#1:534,6\n*E\n"])
internal class `NowPlayingKt$SyncedLyrics$lambda$3$0$0$$inlined$itemsIndexed$default$3` : Function4<LazyItemScope, Integer, Composer, Integer, Unit> {
   fun `NowPlayingKt$SyncedLyrics$lambda$3$0$0$$inlined$itemsIndexed$default$3`(
      `$items`: java.util.List, var2: java.util.List, var3: State, var4: PlayerController, var5: Settings, var6: State
   ) {
      this.$items = `$items`;
      this.$lines$inlined = var2;
      this.$pos$inlined = var3;
      this.$player$inlined = var4;
      this.$settings$inlined = var5;
      this.$active$delegate$inlined = var6;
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
         val line: LyricLine = var10002 as LyricLine;
         `$composer`.startReplaceGroup(-89636503);
         ComposerKt.sourceInformation(`$composer`, "CN(i,line)*253@13496L117,254@13723L66,254@13630L159:NowPlaying.kt#31dvcs");
         val var10000: LyricLine = CollectionsKt.getOrNull(this.$lines$inlined, it + 1) as LyricLine;
         val next: Long = if (var10000 != null) var10000.getMs() else line.getMs() + 4000;
         val sweepEnd: Long = if (line.getEndMs() > line.getMs())
            Math.min(next, line.getEndMs())
            else
            Math.min(next, line.getMs() + Math.max(1600L, (long)line.getText().length() * 95L));
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1942547165, "CC(remember):NowPlaying.kt#9igjgp");
         var `invalid$iv`: Boolean = `$composer`.changed(this.$pos$inlined) or `$composer`.changedInstance(this.$player$inlined) or (
            (`$changedx` and 896 xor 384) > 256 && `$composer`.changedInstance(line) || (`$changedx` and 384) == 256
         ) or `$composer`.changed(sweepEnd);
         var `it$iv`: Any = `$composer`.rememberedValue();
         var var38: Any;
         if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
            var38 = `it$iv`;
         } else {
            val `value$iv`: Any = new Function0<java.lang.Float>(this.$pos$inlined, this.$player$inlined, line, sweepEnd) {
               {
                  this.$pos = `$pos`;
                  this.$player = `$player`;
                  this.$line = `$line`;
                  this.$sweepEnd = `$sweepEnd`;
               }

               public final java.lang.Float invoke() {
                  return RangesKt.coerceIn(
                     (float)((this.$pos.getValue() as java.lang.Number).longValue() + this.$player.getLyricOffsetMs() - this.$line.getMs())
                        / (float)RangesKt.coerceAtLeast(this.$sweepEnd - this.$line.getMs(), 1L),
                     0.0F,
                     1.0F
                  );
               }
            };
            `$composer`.updateRememberedValue(`value$iv`);
            var38 = `value$iv`;
         }

         var var23: Function0 = var38 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         var38 = line.getText();
         val var10001: Boolean = it == NowPlayingKt.access$SyncedLyrics$lambda$1(this.$active$delegate$inlined);
         val var40: Int = if (NowPlayingKt.access$SyncedLyrics$lambda$1(this.$active$delegate$inlined) < 0)
            2
            else
            Math.abs(it - NowPlayingKt.access$SyncedLyrics$lambda$1(this.$active$delegate$inlined));
         var var10003: Function0 = var23;
         val var10004: Settings = this.$settings$inlined;
         var var10005: Any = null;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1942539952, "CC(remember):NowPlaying.kt#9igjgp");
         `invalid$iv` = `$composer`.changedInstance(this.$player$inlined) or (
            (`$changedx` and 896 xor 384) > 256 && `$composer`.changedInstance(line) || (`$changedx` and 384) == 256
         );
         `it$iv` = `$composer`.rememberedValue();
         val var10006: Any;
         if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
            var10006 = `it$iv`;
         } else {
            val var31: Function0 = new Function0<Unit>(this.$player$inlined, line) {
               {
                  this.$player = `$player`;
                  this.$line = `$line`;
               }

               public final void invoke() {
                  this.$player.seek(RangesKt.coerceAtLeast(this.$line.getMs() - this.$player.getLyricOffsetMs(), 0L));
               }
            };
            var10003 = var23;
            var10005 = null;
            `$composer`.updateRememberedValue(var31);
            var10006 = var31;
         }

         var23 = var10006 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         NowPlayingKt.LyricRow(
            (java.lang.String)var38, var10001, var40, var10003, var10004, (TextStyle)var10005, var23, `$composer`, Settings.$stable shl 12, 32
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
