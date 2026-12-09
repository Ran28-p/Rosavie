
package com.auralys.desktop.poster

import androidx.compose.material.icons.Icons.Rounded
import androidx.compose.material.icons.rounded.ImageKt
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Modifier
import com.auralys.desktop.WidgetsKt
import com.metrolist.innertube.models.SongItem
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.SourceDebugExtension

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 498810296, startOffset = 1500, endOffset = 1690)
public fun PosterButton(songs: List<SongItem>, modifier: Modifier = ...) {
   `$composer` = `$composer`.startRestartGroup(498810296);
   ComposerKt.sourceInformation(`$composer`, "C(PosterButton)N(songs,modifier)36@1592L27,36@1577L111:PosterEntry.kt#jtpkeh");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(songs) else `$composer`.changedInstance(songs))) 4 else 2);
   }

   if ((var4 and 2) != 0) {
      `$dirty` |= 48;
   } else if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if ((var4 and 2) != 0) {
         modifier = Modifier.Companion as Modifier;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(498810296, `$dirty`, -1, "com.auralys.desktop.poster.PosterButton (PosterEntry.kt:35)");
      }

      var var10000: java.lang.String = "Poster";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1679639725, "CC(remember):PosterEntry.kt#9igjgp");
      val `invalid$iv`: Boolean = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(songs);
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var17: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var17 = `it$iv`;
      } else {
         var17 = PosterEntryKt::PosterButton$lambda$0$0;
         var10000 = "Poster";
         `$composer`.updateRememberedValue(var17);
         var17 = var17;
      }

      val var6: Function0 = var17 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, var6, modifier, ImageKt.getImage(Rounded.INSTANCE), false, !songs.isEmpty(), false, `$composer`, 6 or 896 and `$dirty` shl 3, 80);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var16: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var16 != null) {
      var16.updateScope(PosterEntryKt::PosterButton$lambda$1);
   }
}

fun `PosterButton$lambda$0$0`(`$songs`: java.util.List): Unit {
   PosterEntry.INSTANCE.open(`$songs`);
   return Unit.INSTANCE;
}

fun `PosterButton$lambda$1`(`$songs`: java.util.List, `$modifier`: Modifier, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int): Unit {
   PosterButton(`$songs`, `$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}
