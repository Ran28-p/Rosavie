package com.auralys.desktop.poster

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.runtime.internal.StabilityInferred
import com.auralys.desktop.Overlay
import com.auralys.desktop.Toasts
import com.metrolist.innertube.models.SongItem
import java.util.ArrayList
import java.util.HashSet
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nPosterEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PosterEntry.kt\ncom/auralys/desktop/poster/PosterEntry\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,39:1\n1855#2,8:40\n1855#2,8:49\n1#3:48\n*S KotlinDebug\n*F\n+ 1 PosterEntry.kt\ncom/auralys/desktop/poster/PosterEntry\n*L\n16#1:40,8\n25#1:49,8\n*E\n"])
public object PosterEntry {
   public fun open(songs: List<SongItem>) {
      val `$this$distinctBy$iv`: java.lang.Iterable = songs;
      val `set$iv`: HashSet = new HashSet();
      val `list$iv`: ArrayList = new ArrayList();

      for (Object e$iv : $this$distinctBy$iv) {
         if (`set$iv`.add((`e$iv` as SongItem).getId())) {
            `list$iv`.add(`e$iv`);
         }
      }

      val list: java.util.List = `list$iv`;
      if (`list$iv`.isEmpty()) {
         Toasts.show$default(Toasts.INSTANCE, "Belum ada lagu untuk poster", false, null, null, 14, null);
      } else {
         Overlay.INSTANCE
            .showDialog(ComposableLambdaKt.composableLambdaInstance(-242848597, true, PosterEntry::open$lambda$1) as ((() -> Unit)?, Composer?, Int?) -> Unit);
      }
   }

   public fun paletteSongs(liked: List<SongItem>, queue: List<SongItem>): List<SongItem> {
      val var11: java.lang.Iterable = (if (liked.isEmpty()) queue else liked) as java.lang.Iterable;
      val `set$iv`: HashSet = new HashSet();
      val `list$iv`: ArrayList = new ArrayList();

      for (Object e$iv : var11) {
         if (`set$iv`.add((`e$iv` as SongItem).getId())) {
            `list$iv`.add(`e$iv`);
         }
      }

      return `list$iv`;
   }

   public fun fromPalette(liked: List<SongItem>, queue: List<SongItem>) {
      val songs: java.util.List = this.paletteSongs(liked, queue);
      if (songs.isEmpty()) {
         Toasts.show$default(Toasts.INSTANCE, "Suka beberapa lagu dulu, atau putar lagu", false, null, null, 14, null);
      } else {
         this.open(songs);
      }
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = -242848597, startOffset = 839, endOffset = 885)
   @JvmStatic
   fun `open$lambda$1`(`$list`: java.util.List, dismiss: Function0, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "CN(dismiss)20@852L31:PosterEntry.kt#jtpkeh");
      var `$dirty`: Int = `$changed`;
      if ((`$changed` and 6) == 0) {
         `$dirty` = `$changed` or (if (`$composer`.changedInstance(dismiss)) 4 else 2);
      }

      if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-242848597, `$dirty`, -1, "com.auralys.desktop.poster.PosterEntry.open.<anonymous> (PosterEntry.kt:20)");
         }

         PosterPickerKt.PosterPickerHost(`$list`, dismiss, `$composer`, 112 and `$dirty` shl 3);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }
}
