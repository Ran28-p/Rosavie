
package com.auralys.desktop

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.SourceDebugExtension

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1968208949, startOffset = 3666, endOffset = 4031)
public fun UpdateDialog(version: String, dismiss: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(-1968208949);
   ComposerKt.sourceInformation(`$composer`, "C(UpdateDialog)N(version,dismiss)78@3907L122,78@3727L302:Updater.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(version)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(dismiss)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1968208949, `$dirty`, -1, "com.auralys.desktop.UpdateDialog (Updater.kt:77)");
      }

      OverlayKt.DialogFrame(
         "Ada versi baru",
         "Auralys untuk Windows $version sudah tersedia. Kamu memakai versi 1.9.7. Pembaruan membawa perbaikan dan fitur baru, dan datamu tetap aman.",
         null,
         ComposableLambdaKt.rememberComposableLambda(-852398924, true, UpdaterKt::UpdateDialog$lambda$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         3078,
         4
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(UpdaterKt::UpdateDialog$lambda$1);
   }
}

fun `UpdateDialog$lambda$0$0$0`(`$dismiss`: Function0): Unit {
   Updater.INSTANCE.openPage();
   `$dismiss`.invoke();
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -852398924, startOffset = 3907, endOffset = 4029)
fun `UpdateDialog$lambda$0`(`$dismiss`: Function0, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C79@3917L22,80@3974L33,80@3948L75:Updater.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-852398924, `$changed`, -1, "com.auralys.desktop.UpdateDialog.<anonymous> (Updater.kt:79)");
      }

      WidgetsKt.Pill("Nanti", `$dismiss`, null, null, false, false, false, `$composer`, 6, 124);
      var var10000: java.lang.String = "Perbarui sekarang";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1183389749, "CC(remember):Updater.kt#9igjgp");
      val `invalid$iv`: Boolean = `$composer`.changed(`$dismiss`);
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var12: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var12 = `it$iv`;
      } else {
         var12 = UpdaterKt::UpdateDialog$lambda$0$0$0;
         var10000 = "Perbarui sekarang";
         `$composer`.updateRememberedValue(var12);
         var12 = var12;
      }

      val var3: Function0 = var12 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, var3, null, null, true, false, false, `$composer`, 24582, 108);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `UpdateDialog$lambda$1`(`$version`: java.lang.String, `$dismiss`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   UpdateDialog(`$version`, `$dismiss`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}
