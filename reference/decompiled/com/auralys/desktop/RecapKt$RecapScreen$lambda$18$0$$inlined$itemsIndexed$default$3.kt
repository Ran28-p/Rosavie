package com.auralys.desktop

import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import com.metrolist.innertube.models.SongItem
import java.util.ArrayList
import java.util.NoSuchElementException
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function4
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$4\n+ 2 Recap.kt\ncom/auralys/desktop/RecapKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,523:1\n119#2:524\n121#2,2:531\n1047#3,6:525\n*S KotlinDebug\n*F\n+ 1 Recap.kt\ncom/auralys/desktop/RecapKt\n*L\n119#1:525,6\n*E\n"])
internal class `RecapKt$RecapScreen$lambda$18$0$$inlined$itemsIndexed$default$3` : Function4<LazyItemScope, Integer, Composer, Integer, Unit> {
   fun `RecapKt$RecapScreen$lambda$18$0$$inlined$itemsIndexed$default$3`(`$items`: java.util.List, var2: PlayerController, var3: Stats) {
      this.$items = `$items`;
      this.$player$inlined = var2;
      this.$stats$inlined = var3;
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
         val r: Ranked = var10002 as Ranked;
         `$composer`.startReplaceGroup(-1322066516);
         ComposerKt.sourceInformation(`$composer`, "CN(i,r)*118@5728L201,118@5710L219:Recap.kt#31dvcs");
         val var10000: Int = it + 1;
         var var10001: Ranked = r;
         var var24: Boolean = false;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -2120856731, "CC(remember):Recap.kt#9igjgp");
         val `invalid$iv`: Boolean = `$composer`.changedInstance(this.$player$inlined) or `$composer`.changedInstance(this.$stats$inlined) or (
            (`$changedx` and 112 xor 48) > 32 && `$composer`.changed(it) || (`$changedx` and 48) == 32
         );
         val `it$iv`: Any = `$composer`.rememberedValue();
         val var10003: Any;
         if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
            var10003 = `it$iv`;
         } else {
            val var21: Function0 = new Function0<Unit>(this.$player$inlined, this.$stats$inlined, it) {
               {
                  this.$player = `$player`;
                  this.$stats = `$stats`;
                  this.$i = `$i`;
               }

               public final void invoke() {
                  val var10000: PlayerController = this.$player;
                  val `$this$map$iv`: java.lang.Iterable = this.$stats.getTopSongs();
                  val `destination$iv$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(`$this$map$iv`, 10));

                  label22:
                  for (Object item$iv$iv : $this$map$iv) {
                     val t: Ranked = `item$iv$iv` as Ranked;

                     val `$this$first$iv`: java.lang.Iterable;
                     for (Object element$iv : $this$first$iv) {
                        if ((`element$iv` as PlayEvent).getId() == t.getKey()) {
                           `destination$iv$iv`.add(
                              StoreKt.toSong(
                                 new SavedSong(
                                    (`element$iv` as PlayEvent).getId(),
                                    (`element$iv` as PlayEvent).getTitle(),
                                    (`element$iv` as PlayEvent).getArtist(),
                                    (`element$iv` as PlayEvent).getThumb(),
                                    null,
                                    (`element$iv` as PlayEvent).getArtistId(),
                                    null,
                                    null,
                                    192,
                                    null
                                 )
                              )
                           );
                           continue label22;
                        }
                     }

                     throw new NoSuchElementException("Collection contains no element matching the predicate.");
                  }

                  var10000.play(`destination$iv$iv` as MutableList<SongItem>, this.$i);
               }
            };
            var10001 = r;
            var24 = false;
            `$composer`.updateRememberedValue(var21);
            var10003 = var21;
         }

         val var23: Function0 = var10003 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         StatsScreenKt.RankRow(var10000, var10001, var24, var23, `$composer`, Ranked.$stable shl 3 or 112 and `$changedx` shr 3, 4);
         `$composer`.endReplaceGroup();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }
   }
}
