
package com.auralys.desktop

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import java.util.ArrayList
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.SourceDebugExtension

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1826864710, startOffset = 4681, endOffset = 5790)
internal fun AppearanceExtras() {
   `$composer` = `$composer`.startRestartGroup(-1826864710);
   ComposerKt.sourceInformation(`$composer`, "C(AppearanceExtras)106@4763L520,106@4737L546,111@5305L483,111@5288L500:SettingsExtra.kt#31dvcs");
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1826864710, `$changed`, -1, "com.auralys.desktop.AppearanceExtras (SettingsExtra.kt:104)");
      }

      val s: Settings = Store.INSTANCE.getSettings();
      SettingsScreenKt.Group(
         "Kartu dan daftar",
         ComposableLambdaKt.rememberComposableLambda(1953343735, true, SettingsExtraKt::AppearanceExtras$lambda$0, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
         0
      );
      SettingsScreenKt.Group(
         "Beranda",
         ComposableLambdaKt.rememberComposableLambda(956021792, true, SettingsExtraKt::AppearanceExtras$lambda$1, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
         0
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(SettingsExtraKt::AppearanceExtras$lambda$2);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -645029641, startOffset = 5813, endOffset = 7502)
internal fun PlayerExtras() {
   `$composer` = `$composer`.startRestartGroup(-645029641);
   ComposerKt.sourceInformation(`$composer`, "C(PlayerExtras)121@5882L893,121@5865L910,134@6797L703,134@6780L720:SettingsExtra.kt#31dvcs");
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-645029641, `$changed`, -1, "com.auralys.desktop.PlayerExtras (SettingsExtra.kt:119)");
      }

      val s: Settings = Store.INSTANCE.getSettings();
      SettingsScreenKt.Group(
         "Antrean",
         ComposableLambdaKt.rememberComposableLambda(-1450824012, true, SettingsExtraKt::PlayerExtras$lambda$0, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
         0
      );
      SettingsScreenKt.Group(
         "Kontrol",
         ComposableLambdaKt.rememberComposableLambda(-2124005795, true, SettingsExtraKt::PlayerExtras$lambda$1, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
         0
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(SettingsExtraKt::PlayerExtras$lambda$2);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1942806602, startOffset = 7525, endOffset = 8285)
internal fun LyricsExtras() {
   `$composer` = `$composer`.startRestartGroup(1942806602);
   ComposerKt.sourceInformation(`$composer`, "C(LyricsExtras)149@7595L688,149@7577L706:SettingsExtra.kt#31dvcs");
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1942806602, `$changed`, -1, "com.auralys.desktop.LyricsExtras (SettingsExtra.kt:147)");
      }

      SettingsScreenKt.Group(
         "Perilaku",
         ComposableLambdaKt.rememberComposableLambda(1137012231, true, SettingsExtraKt::LyricsExtras$lambda$0, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
         0
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(SettingsExtraKt::LyricsExtras$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -596314893, startOffset = 8308, endOffset = 8837)
internal fun ContentExtras() {
   `$composer` = `$composer`.startRestartGroup(-596314893);
   ComposerKt.sourceInformation(`$composer`, "C(ContentExtras)160@8380L455,160@8361L474:SettingsExtra.kt#31dvcs");
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-596314893, `$changed`, -1, "com.auralys.desktop.ContentExtras (SettingsExtra.kt:158)");
      }

      SettingsScreenKt.Group(
         "Pencarian",
         ComposableLambdaKt.rememberComposableLambda(193863382, true, SettingsExtraKt::ContentExtras$lambda$0, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
         0
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(SettingsExtraKt::ContentExtras$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -322167691, startOffset = 8860, endOffset = 9121)
internal fun StorageExtras() {
   `$composer` = `$composer`.startRestartGroup(-322167691);
   ComposerKt.sourceInformation(`$composer`, "C(StorageExtras)174@8934L185,174@8913L206:SettingsExtra.kt#31dvcs");
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-322167691, `$changed`, -1, "com.auralys.desktop.StorageExtras (SettingsExtra.kt:172)");
      }

      SettingsScreenKt.Group(
         "Pembersihan",
         ComposableLambdaKt.rememberComposableLambda(468010584, true, SettingsExtraKt::StorageExtras$lambda$0, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
         0
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(SettingsExtraKt::StorageExtras$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -661839038, startOffset = 9144, endOffset = 9962)
internal fun PrivacyExtras() {
   `$composer` = `$composer`.startRestartGroup(-661839038);
   ComposerKt.sourceInformation(`$composer`, "C(PrivacyExtras)182@9215L745,182@9197L763:SettingsExtra.kt#31dvcs");
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-661839038, `$changed`, -1, "com.auralys.desktop.PrivacyExtras (SettingsExtra.kt:180)");
      }

      SettingsScreenKt.Group(
         "Otomatis",
         ComposableLambdaKt.rememberComposableLambda(128339237, true, SettingsExtraKt::PrivacyExtras$lambda$0, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
         0
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(SettingsExtraKt::PrivacyExtras$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1052680518, startOffset = 9985, endOffset = 10201)
internal fun WindowExtras() {
   `$composer` = `$composer`.startRestartGroup(1052680518);
   ComposerKt.sourceInformation(`$composer`, "C(WindowExtras)200@10054L145,200@10037L162:SettingsExtra.kt#31dvcs");
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1052680518, `$changed`, -1, "com.auralys.desktop.WindowExtras (SettingsExtra.kt:198)");
      }

      SettingsScreenKt.Group(
         "Jendela",
         ComposableLambdaKt.rememberComposableLambda(246886147, true, SettingsExtraKt::WindowExtras$lambda$0, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
         0
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(SettingsExtraKt::WindowExtras$lambda$1);
   }
}

fun `AppearanceExtras$lambda$0$0$0$0`(`$v`: Boolean, it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      false,
      false,
      false,
      false,
      0.0F,
      null,
      0.0F,
      false,
      false,
      null,
      null,
      0,
      false,
      false,
      null,
      null,
      false,
      null,
      null,
      0,
      false,
      null,
      false,
      false,
      false,
      0,
      false,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      false,
      0,
      null,
      null,
      false,
      0,
      false,
      false,
      0,
      0,
      false,
      `$v`,
      0,
      0,
      0,
      false,
      false,
      0,
      false,
      false,
      0,
      false,
      false,
      false,
      0,
      false,
      false,
      0,
      null,
      0,
      false,
      0,
      0,
      false,
      false,
      null,
      null,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      null,
      null,
      0,
      false,
      false,
      false,
      false,
      false,
      0,
      0,
      0,
      false,
      -1,
      -1048577,
      -1,
      1023,
      null
   );
}

fun `AppearanceExtras$lambda$0$0$0`(v: Boolean): Unit {
   Store.INSTANCE.update(SettingsExtraKt::AppearanceExtras$lambda$0$0$0$0);
   return Unit.INSTANCE;
}

fun `AppearanceExtras$lambda$0$1$0$0`(`$v`: Int, it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      false,
      false,
      false,
      false,
      0.0F,
      null,
      0.0F,
      false,
      false,
      null,
      null,
      0,
      false,
      false,
      null,
      null,
      false,
      null,
      null,
      0,
      false,
      null,
      false,
      false,
      false,
      0,
      false,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      false,
      0,
      null,
      null,
      false,
      0,
      false,
      false,
      0,
      0,
      false,
      false,
      `$v`,
      0,
      0,
      false,
      false,
      0,
      false,
      false,
      0,
      false,
      false,
      false,
      0,
      false,
      false,
      0,
      null,
      0,
      false,
      0,
      0,
      false,
      false,
      null,
      null,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      null,
      null,
      0,
      false,
      false,
      false,
      false,
      false,
      0,
      0,
      0,
      false,
      -1,
      -2097153,
      -1,
      1023,
      null
   );
}

fun `AppearanceExtras$lambda$0$1$0`(v: Int): Unit {
   Store.INSTANCE.update(SettingsExtraKt::AppearanceExtras$lambda$0$1$0$0);
   return Unit.INSTANCE;
}

fun `AppearanceExtras$lambda$0$2$0$0`(`$v`: Int, it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      false,
      false,
      false,
      false,
      0.0F,
      null,
      0.0F,
      false,
      false,
      null,
      null,
      0,
      false,
      false,
      null,
      null,
      false,
      null,
      null,
      0,
      false,
      null,
      false,
      false,
      false,
      0,
      false,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      false,
      0,
      null,
      null,
      false,
      0,
      false,
      false,
      0,
      0,
      false,
      false,
      0,
      `$v`,
      0,
      false,
      false,
      0,
      false,
      false,
      0,
      false,
      false,
      false,
      0,
      false,
      false,
      0,
      null,
      0,
      false,
      0,
      0,
      false,
      false,
      null,
      null,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      null,
      null,
      0,
      false,
      false,
      false,
      false,
      false,
      0,
      0,
      0,
      false,
      -1,
      -4194305,
      -1,
      1023,
      null
   );
}

fun `AppearanceExtras$lambda$0$2$0`(v: Int): Unit {
   Store.INSTANCE.update(SettingsExtraKt::AppearanceExtras$lambda$0$2$0$0);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1953343735, startOffset = 4763, endOffset = 5283)
fun `AppearanceExtras$lambda$0`(`$s`: Settings, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C107@4898L48,107@4773L173,108@5043L50,108@4955L138,109@5227L50,109@5102L175:SettingsExtra.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1953343735, `$changed`, -1, "com.auralys.desktop.AppearanceExtras.<anonymous> (SettingsExtra.kt:107)");
      }

      var var10000: java.lang.String = "Kartu menyatu dengan sampul";
      var var10001: java.lang.String = "Sampul menyatu ke panel berwarna sampulnya. Hanya di Kinerja Penuh.";
      val var10002: Boolean = `$s`.getMeltCards();
      var var10003: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 262625351, "CC(remember):SettingsExtra.kt#9igjgp");
      var `it$iv`: Any = `$composer`.rememberedValue();
      val var10004: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var15: Function1 = SettingsExtraKt::AppearanceExtras$lambda$0$0$0;
         var10000 = "Kartu menyatu dengan sampul";
         var10001 = "Sampul menyatu ke panel berwarna sampulnya. Hanya di Kinerja Penuh.";
         var10003 = false;
         `$composer`.updateRememberedValue(var15);
         var10004 = var15;
      } else {
         var10004 = `it$iv`;
      }

      var var4: Function1 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, var10001, var10002, var10003, var4, `$composer`, 24630, 8);
      var10000 = "Kepadatan daftar";
      var10001 = null;
      val var46: java.util.List = CollectionsKt.listOf(new Pair[]{TuplesKt.to("Nyaman", 0), TuplesKt.to("Rapat", 1)});
      val var48: Int = `$s`.getListDensity();
      var var50: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 262629993, "CC(remember):SettingsExtra.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      var var10005: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var16: Function1 = SettingsExtraKt::AppearanceExtras$lambda$0$1$0;
         var10000 = "Kepadatan daftar";
         var10001 = null;
         var50 = false;
         `$composer`.updateRememberedValue(var16);
         var10005 = var16;
      } else {
         var10005 = `it$iv`;
      }

      var4 = var10005 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.ChoiceRow(var10000, var10001, var46, var48, var50, var4, `$composer`, 197046, 16);
      var10000 = "Sudut kartu dan sampul";
      var10001 = null;
      val var47: java.util.List = CollectionsKt.listOf(new Pair[]{TuplesKt.to("Tajam", 0), TuplesKt.to("Sedang", 1), TuplesKt.to("Bulat", 2)});
      val var49: Int = `$s`.getCornerStyle();
      var var51: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 262635881, "CC(remember):SettingsExtra.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var41: Function1 = SettingsExtraKt::AppearanceExtras$lambda$0$2$0;
         var10000 = "Sudut kartu dan sampul";
         var10001 = null;
         var51 = false;
         `$composer`.updateRememberedValue(var41);
         var10005 = var41;
      } else {
         var10005 = `it$iv`;
      }

      var4 = var10005 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.ChoiceRow(var10000, var10001, var47, var49, var51, var4, `$composer`, 221622, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `AppearanceExtras$lambda$1$1$0$0`(`$v`: Int, it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      false,
      false,
      false,
      false,
      0.0F,
      null,
      0.0F,
      false,
      false,
      null,
      null,
      0,
      false,
      false,
      null,
      null,
      false,
      null,
      null,
      0,
      false,
      null,
      false,
      false,
      false,
      0,
      false,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      false,
      0,
      null,
      null,
      false,
      0,
      false,
      false,
      0,
      0,
      false,
      false,
      0,
      0,
      `$v`,
      false,
      false,
      0,
      false,
      false,
      0,
      false,
      false,
      false,
      0,
      false,
      false,
      0,
      null,
      0,
      false,
      0,
      0,
      false,
      false,
      null,
      null,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      null,
      null,
      0,
      false,
      false,
      false,
      false,
      false,
      0,
      0,
      0,
      false,
      -1,
      -8388609,
      -1,
      1023,
      null
   );
}

fun `AppearanceExtras$lambda$1$1$0`(v: Int): Unit {
   Store.INSTANCE.update(SettingsExtraKt::AppearanceExtras$lambda$1$1$0$0);
   return Unit.INSTANCE;
}

fun `AppearanceExtras$lambda$1$2$0$0`(`$v`: Boolean, it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      false,
      false,
      false,
      false,
      0.0F,
      null,
      0.0F,
      false,
      false,
      null,
      null,
      0,
      false,
      false,
      null,
      null,
      false,
      null,
      null,
      0,
      false,
      null,
      false,
      false,
      false,
      0,
      false,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      false,
      0,
      null,
      null,
      false,
      0,
      false,
      false,
      0,
      0,
      false,
      false,
      0,
      0,
      0,
      `$v`,
      false,
      0,
      false,
      false,
      0,
      false,
      false,
      false,
      0,
      false,
      false,
      0,
      null,
      0,
      false,
      0,
      0,
      false,
      false,
      null,
      null,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      null,
      null,
      0,
      false,
      false,
      false,
      false,
      false,
      0,
      0,
      0,
      false,
      -1,
      -16777217,
      -1,
      1023,
      null
   );
}

fun `AppearanceExtras$lambda$1$2$0`(v: Boolean): Unit {
   Store.INSTANCE.update(SettingsExtraKt::AppearanceExtras$lambda$1$2$0$0);
   return Unit.INSTANCE;
}

fun `AppearanceExtras$lambda$1$3$0$0`(`$v`: Boolean, it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      false,
      false,
      false,
      false,
      0.0F,
      null,
      0.0F,
      false,
      false,
      null,
      null,
      0,
      false,
      false,
      null,
      null,
      false,
      null,
      null,
      0,
      false,
      null,
      false,
      false,
      false,
      0,
      false,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      false,
      0,
      null,
      null,
      false,
      0,
      false,
      false,
      0,
      0,
      false,
      false,
      0,
      0,
      0,
      false,
      `$v`,
      0,
      false,
      false,
      0,
      false,
      false,
      false,
      0,
      false,
      false,
      0,
      null,
      0,
      false,
      0,
      0,
      false,
      false,
      null,
      null,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      null,
      null,
      0,
      false,
      false,
      false,
      false,
      false,
      0,
      0,
      0,
      false,
      -1,
      -33554433,
      -1,
      1023,
      null
   );
}

fun `AppearanceExtras$lambda$1$3$0`(v: Boolean): Unit {
   Store.INSTANCE.update(SettingsExtraKt::AppearanceExtras$lambda$1$3$0$0);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 956021792, startOffset = 5305, endOffset = 5788)
fun `AppearanceExtras$lambda$1`(`$s`: Settings, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C112@5447L48,112@5315L180,113@5588L51,113@5504L135,114@5729L53,114@5648L134:SettingsExtra.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(956021792, `$changed`, -1, "com.auralys.desktop.AppearanceExtras.<anonymous> (SettingsExtra.kt:112)");
      }

      val `$this$mapIndexed$iv`: java.lang.Iterable = ExtraRules.INSTANCE.getStartPageNames();
      val `$i$f$cache`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(`$this$mapIndexed$iv`, 10));
      var var9: Int = 0;

      for (Object item$iv$iv : $this$mapIndexed$iv) {
         val var12: Int = var9++;
         if (var12 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         `$i$f$cache`.add(TuplesKt.to(`item$iv$iv` as java.lang.String, var12));
      }

      val var18: java.util.List = `$i$f$cache` as java.util.List;
      var var10000: java.lang.String = "Mulai di halaman";
      var var51: java.lang.String = "Berlaku saat Auralys dibuka.";
      var var10002: java.util.List = var18;
      val var10003: Int = `$s`.getStartPage();
      var var10004: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -386054640, "CC(remember):SettingsExtra.kt#9igjgp");
      var var30: Any = `$composer`.rememberedValue();
      val var10005: Any;
      if (var30 === Composer.Companion.getEmpty()) {
         val var21: Function1 = SettingsExtraKt::AppearanceExtras$lambda$1$1$0;
         var10000 = "Mulai di halaman";
         var51 = "Berlaku saat Auralys dibuka.";
         var10002 = var18;
         var10004 = false;
         `$composer`.updateRememberedValue(var21);
         var10005 = var21;
      } else {
         var10005 = var30;
      }

      val var22: Function1 = var10005 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.ChoiceRow(var10000, var51, var10002, var10003, var10004, var22, `$composer`, 196662, 16);
      var10000 = "Tampilkan sapaan";
      var51 = "Mati: judul halaman tetap Beranda.";
      val var54: Boolean = `$s`.getShowGreeting();
      var var56: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -386050125, "CC(remember):SettingsExtra.kt#9igjgp");
      var30 = `$composer`.rememberedValue();
      val var58: Any;
      if (var30 === Composer.Companion.getEmpty()) {
         val var47: Function1 = SettingsExtraKt::AppearanceExtras$lambda$1$2$0;
         var10000 = "Tampilkan sapaan";
         var51 = "Mati: judul halaman tetap Beranda.";
         var56 = false;
         `$composer`.updateRememberedValue(var47);
         var58 = var47;
      } else {
         var58 = var30;
      }

      val var23: Function1 = var58 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, var51, var54, var56, var23, `$composer`, 24630, 8);
      var10000 = "Tampilkan Terakhir diputar";
      var51 = null;
      val var55: Boolean = `$s`.getShowRecentHome();
      var var57: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -386045611, "CC(remember):SettingsExtra.kt#9igjgp");
      var30 = `$composer`.rememberedValue();
      val var59: Any;
      if (var30 === Composer.Companion.getEmpty()) {
         val var48: Function1 = SettingsExtraKt::AppearanceExtras$lambda$1$3$0;
         var10000 = "Tampilkan Terakhir diputar";
         var51 = null;
         var57 = false;
         `$composer`.updateRememberedValue(var48);
         var59 = var48;
      } else {
         var59 = var30;
      }

      val var24: Function1 = var59 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, var51, var55, var57, var24, `$composer`, 27702, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `AppearanceExtras$lambda$2`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   AppearanceExtras(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `PlayerExtras$lambda$0$0$0$0`(`$v`: Boolean, it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      false,
      false,
      false,
      false,
      0.0F,
      null,
      0.0F,
      false,
      false,
      null,
      null,
      0,
      false,
      false,
      null,
      null,
      false,
      null,
      null,
      0,
      false,
      null,
      false,
      false,
      false,
      0,
      false,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      false,
      0,
      null,
      null,
      `$v`,
      0,
      false,
      false,
      0,
      0,
      false,
      false,
      0,
      0,
      0,
      false,
      false,
      0,
      false,
      false,
      0,
      false,
      false,
      false,
      0,
      false,
      false,
      0,
      null,
      0,
      false,
      0,
      0,
      false,
      false,
      null,
      null,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      null,
      null,
      0,
      false,
      false,
      false,
      false,
      false,
      0,
      0,
      0,
      false,
      -1,
      -8193,
      -1,
      1023,
      null
   );
}

fun `PlayerExtras$lambda$0$0$0`(v: Boolean): Unit {
   Store.INSTANCE.update(SettingsExtraKt::PlayerExtras$lambda$0$0$0$0);
   return Unit.INSTANCE;
}

fun `PlayerExtras$lambda$0$1$0$0`(`$v`: Int, it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      false,
      false,
      false,
      false,
      0.0F,
      null,
      0.0F,
      false,
      false,
      null,
      null,
      0,
      false,
      false,
      null,
      null,
      false,
      null,
      null,
      0,
      false,
      null,
      false,
      false,
      false,
      0,
      false,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      false,
      0,
      null,
      null,
      false,
      `$v`,
      false,
      false,
      0,
      0,
      false,
      false,
      0,
      0,
      0,
      false,
      false,
      0,
      false,
      false,
      0,
      false,
      false,
      false,
      0,
      false,
      false,
      0,
      null,
      0,
      false,
      0,
      0,
      false,
      false,
      null,
      null,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      null,
      null,
      0,
      false,
      false,
      false,
      false,
      false,
      0,
      0,
      0,
      false,
      -1,
      -16385,
      -1,
      1023,
      null
   );
}

fun `PlayerExtras$lambda$0$1$0`(v: Int): Unit {
   Store.INSTANCE.update(SettingsExtraKt::PlayerExtras$lambda$0$1$0$0);
   return Unit.INSTANCE;
}

fun `PlayerExtras$lambda$0$2$0$0`(`$v`: Boolean, it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      false,
      false,
      false,
      false,
      0.0F,
      null,
      0.0F,
      false,
      false,
      null,
      null,
      0,
      false,
      false,
      null,
      null,
      false,
      null,
      null,
      0,
      false,
      null,
      false,
      false,
      false,
      0,
      false,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      false,
      0,
      null,
      null,
      false,
      0,
      `$v`,
      false,
      0,
      0,
      false,
      false,
      0,
      0,
      0,
      false,
      false,
      0,
      false,
      false,
      0,
      false,
      false,
      false,
      0,
      false,
      false,
      0,
      null,
      0,
      false,
      0,
      0,
      false,
      false,
      null,
      null,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      null,
      null,
      0,
      false,
      false,
      false,
      false,
      false,
      0,
      0,
      0,
      false,
      -1,
      -32769,
      -1,
      1023,
      null
   );
}

fun `PlayerExtras$lambda$0$2$0`(v: Boolean): Unit {
   Store.INSTANCE.update(SettingsExtraKt::PlayerExtras$lambda$0$2$0$0);
   if (!v) {
      QueueMemory.INSTANCE.forget();
   }

   return Unit.INSTANCE;
}

fun `PlayerExtras$lambda$0$3$0$0`(`$v`: Boolean, it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      false,
      false,
      false,
      false,
      0.0F,
      null,
      0.0F,
      false,
      false,
      null,
      null,
      0,
      false,
      false,
      null,
      null,
      false,
      null,
      null,
      0,
      false,
      null,
      false,
      false,
      false,
      0,
      false,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      false,
      0,
      null,
      null,
      false,
      0,
      false,
      `$v`,
      0,
      0,
      false,
      false,
      0,
      0,
      0,
      false,
      false,
      0,
      false,
      false,
      0,
      false,
      false,
      false,
      0,
      false,
      false,
      0,
      null,
      0,
      false,
      0,
      0,
      false,
      false,
      null,
      null,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      null,
      null,
      0,
      false,
      false,
      false,
      false,
      false,
      0,
      0,
      0,
      false,
      -1,
      -65537,
      -1,
      1023,
      null
   );
}

fun `PlayerExtras$lambda$0$3$0`(v: Boolean): Unit {
   Store.INSTANCE.update(SettingsExtraKt::PlayerExtras$lambda$0$3$0$0);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1450824012, startOffset = 5882, endOffset = 6775)
fun `PlayerExtras$lambda$0`(`$s`: Settings, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(
      `$composer`, "C126@6118L50,122@5892L276,127@6320L48,127@6177L191,128@6517L111,128@6377L251,132@6716L53,132@6637L132:SettingsExtra.kt#31dvcs"
   );
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1450824012, `$changed`, -1, "com.auralys.desktop.PlayerExtras.<anonymous> (SettingsExtra.kt:122)");
      }

      var var10000: java.lang.String = "Mulai radio saat memilih lagu";
      var var10001: java.lang.String = "Lagu dari pencarian atau rak diputar bersama lagu-lagu serupa. Mati: daftar tempat lagu itu berada yang jadi antrean.";
      var var10002: Boolean = `$s`.getRadioOnPick();
      var var10003: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1622503270, "CC(remember):SettingsExtra.kt#9igjgp");
      var `it$iv`: Any = `$composer`.rememberedValue();
      var var10004: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var15: Function1 = SettingsExtraKt::PlayerExtras$lambda$0$0$0;
         var10000 = "Mulai radio saat memilih lagu";
         var10001 = "Lagu dari pencarian atau rak diputar bersama lagu-lagu serupa. Mati: daftar tempat lagu itu berada yang jadi antrean.";
         var10003 = false;
         `$composer`.updateRememberedValue(var15);
         var10004 = var15;
      } else {
         var10004 = `it$iv`;
      }

      var var4: Function1 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, var10001, var10002, var10003, var4, `$composer`, 24630, 8);
      var10000 = "Jumlah lagu radio";
      var10001 = "Berapa lagu serupa yang ditambahkan sekali ambil.";
      val var57: java.util.List = CollectionsKt.listOf(new Pair[]{TuplesKt.to("10", 10), TuplesKt.to("25", 25), TuplesKt.to("Semua", 0)});
      val var60: Int = `$s`.getRadioSize();
      var var63: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1622509732, "CC(remember):SettingsExtra.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      val var10005: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var16: Function1 = SettingsExtraKt::PlayerExtras$lambda$0$1$0;
         var10000 = "Jumlah lagu radio";
         var10001 = "Berapa lagu serupa yang ditambahkan sekali ambil.";
         var63 = false;
         `$composer`.updateRememberedValue(var16);
         var10005 = var16;
      } else {
         var10005 = `it$iv`;
      }

      var4 = var10005 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.ChoiceRow(var10000, var10001, var57, var60, var63, var4, `$composer`, 197046, 16);
      var10000 = "Lanjutkan antrean terakhir";
      var10001 = "Saat Auralys dibuka, antrean dan posisi lagu terakhir kembali dalam keadaan jeda.";
      var10002 = `$s`.getResumeQueue();
      var10003 = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1622516099, "CC(remember):SettingsExtra.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var49: Function1 = SettingsExtraKt::PlayerExtras$lambda$0$2$0;
         var10000 = "Lanjutkan antrean terakhir";
         var10001 = "Saat Auralys dibuka, antrean dan posisi lagu terakhir kembali dalam keadaan jeda.";
         var10003 = false;
         `$composer`.updateRememberedValue(var49);
         var10004 = var49;
      } else {
         var10004 = `it$iv`;
      }

      var4 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, var10001, var10002, var10003, var4, `$composer`, 24630, 8);
      var10000 = "Acak menyala saat dibuka";
      var10001 = null;
      var10002 = `$s`.getShuffleOnStart();
      var10003 = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1622522409, "CC(remember):SettingsExtra.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var50: Function1 = SettingsExtraKt::PlayerExtras$lambda$0$3$0;
         var10000 = "Acak menyala saat dibuka";
         var10001 = null;
         var10003 = false;
         `$composer`.updateRememberedValue(var50);
         var10004 = var50;
      } else {
         var10004 = `it$iv`;
      }

      var4 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, var10001, var10002, var10003, var4, `$composer`, 27702, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `PlayerExtras$lambda$1$0$0$0`(`$v`: Int, it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      false,
      false,
      false,
      false,
      0.0F,
      null,
      0.0F,
      false,
      false,
      null,
      null,
      0,
      false,
      false,
      null,
      null,
      false,
      null,
      null,
      0,
      false,
      null,
      false,
      false,
      false,
      0,
      false,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      false,
      0,
      null,
      null,
      false,
      0,
      false,
      false,
      `$v`,
      0,
      false,
      false,
      0,
      0,
      0,
      false,
      false,
      0,
      false,
      false,
      0,
      false,
      false,
      false,
      0,
      false,
      false,
      0,
      null,
      0,
      false,
      0,
      0,
      false,
      false,
      null,
      null,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      null,
      null,
      0,
      false,
      false,
      false,
      false,
      false,
      0,
      0,
      0,
      false,
      -1,
      -131073,
      -1,
      1023,
      null
   );
}

fun `PlayerExtras$lambda$1$0$0`(v: Int): Unit {
   Store.INSTANCE.update(SettingsExtraKt::PlayerExtras$lambda$1$0$0$0);
   return Unit.INSTANCE;
}

fun `PlayerExtras$lambda$1$1$0$0`(`$v`: Int, it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      false,
      false,
      false,
      false,
      0.0F,
      null,
      0.0F,
      false,
      false,
      null,
      null,
      0,
      false,
      false,
      null,
      null,
      false,
      null,
      null,
      0,
      false,
      null,
      false,
      false,
      false,
      0,
      false,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      false,
      0,
      null,
      null,
      false,
      0,
      false,
      false,
      0,
      `$v`,
      false,
      false,
      0,
      0,
      0,
      false,
      false,
      0,
      false,
      false,
      0,
      false,
      false,
      false,
      0,
      false,
      false,
      0,
      null,
      0,
      false,
      0,
      0,
      false,
      false,
      null,
      null,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      null,
      null,
      0,
      false,
      false,
      false,
      false,
      false,
      0,
      0,
      0,
      false,
      -1,
      -262145,
      -1,
      1023,
      null
   );
}

fun `PlayerExtras$lambda$1$1$0`(v: Int): Unit {
   Store.INSTANCE.update(SettingsExtraKt::PlayerExtras$lambda$1$1$0$0);
   return Unit.INSTANCE;
}

fun `PlayerExtras$lambda$1$2$0$0`(`$v`: Boolean, it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      false,
      false,
      false,
      false,
      0.0F,
      null,
      0.0F,
      false,
      false,
      null,
      null,
      0,
      false,
      false,
      null,
      null,
      false,
      null,
      null,
      0,
      false,
      null,
      false,
      false,
      false,
      0,
      false,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      false,
      0,
      null,
      null,
      false,
      0,
      false,
      false,
      0,
      0,
      `$v`,
      false,
      0,
      0,
      0,
      false,
      false,
      0,
      false,
      false,
      0,
      false,
      false,
      false,
      0,
      false,
      false,
      0,
      null,
      0,
      false,
      0,
      0,
      false,
      false,
      null,
      null,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      null,
      null,
      0,
      false,
      false,
      false,
      false,
      false,
      0,
      0,
      0,
      false,
      -1,
      -524289,
      -1,
      1023,
      null
   );
}

fun `PlayerExtras$lambda$1$2$0`(v: Boolean): Unit {
   Store.INSTANCE.update(SettingsExtraKt::PlayerExtras$lambda$1$2$0$0);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -2124005795, startOffset = 6797, endOffset = 7500)
fun `PlayerExtras$lambda$1`(`$s`: Settings, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C135@6940L50,135@6807L183,141@7296L53,136@6999L350,142@7448L46,142@7358L136:SettingsExtra.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-2124005795, `$changed`, -1, "com.auralys.desktop.PlayerExtras.<anonymous> (SettingsExtra.kt:135)");
      }

      var var10000: java.lang.String = "Volume saat dibuka";
      var var10001: Any = null;
      var var10002: java.util.List = CollectionsKt.listOf(
         new Pair[]{TuplesKt.to("Terakhir", -1), TuplesKt.to("30%", 30), TuplesKt.to("50%", 50), TuplesKt.to("70%", 70), TuplesKt.to("100%", 100)}
      );
      var var10003: Int = `$s`.getStartVolume();
      var var10004: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1060098769, "CC(remember):SettingsExtra.kt#9igjgp");
      var `it$iv`: Any = `$composer`.rememberedValue();
      var var10005: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var16: Function1 = SettingsExtraKt::PlayerExtras$lambda$1$0$0;
         var10000 = "Volume saat dibuka";
         var10001 = null;
         var10004 = false;
         `$composer`.updateRememberedValue(var16);
         var10005 = var16;
      } else {
         var10005 = `it$iv`;
      }

      var var17: Function1 = var10005 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.ChoiceRow(var10000, (java.lang.String)var10001, var10002, var10003, var10004, var17, `$composer`, 197046, 16);
      var10000 = "Sebelumnya mengulang lagu";
      var10001 = "Setelah lagu berjalan sekian detik, Sebelumnya kembali ke awal lagu itu, bukan ke lagu sebelumnya.";
      var10002 = CollectionsKt.listOf(
         new Pair[]{TuplesKt.to("Tidak pernah", 0), TuplesKt.to("3 detik", 3), TuplesKt.to("5 detik", 5), TuplesKt.to("10 detik", 10)}
      );
      var10003 = `$s`.getPrevRestartSec();
      var10004 = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1060087374, "CC(remember):SettingsExtra.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var41: Function1 = SettingsExtraKt::PlayerExtras$lambda$1$1$0;
         var10000 = "Sebelumnya mengulang lagu";
         var10001 = "Setelah lagu berjalan sekian detik, Sebelumnya kembali ke awal lagu itu, bukan ke lagu sebelumnya.";
         var10004 = false;
         `$composer`.updateRememberedValue(var41);
         var10005 = var41;
      } else {
         var10005 = `it$iv`;
      }

      var17 = var10005 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.ChoiceRow(var10000, (java.lang.String)var10001, var10002, var10003, var10004, var17, `$composer`, 197046, 16);
      var10000 = "Bilah progres bergelombang";
      var10001 = "Mati: garis lurus.";
      val var47: Boolean = `$s`.getWaveBar();
      var var49: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1060082517, "CC(remember):SettingsExtra.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      val var51: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var40: Function1 = SettingsExtraKt::PlayerExtras$lambda$1$2$0;
         var10000 = "Bilah progres bergelombang";
         var10001 = "Mati: garis lurus.";
         var49 = false;
         `$composer`.updateRememberedValue(var40);
         var51 = var40;
      } else {
         var51 = `it$iv`;
      }

      var17 = var51 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, (java.lang.String)var10001, var47, var49, var17, `$composer`, 27702, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `PlayerExtras$lambda$2`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   PlayerExtras(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `LyricsExtras$lambda$0$0$0$0`(`$v`: Boolean, it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      false,
      false,
      false,
      false,
      0.0F,
      null,
      0.0F,
      false,
      false,
      null,
      null,
      0,
      false,
      false,
      null,
      null,
      false,
      null,
      null,
      0,
      false,
      null,
      `$v`,
      false,
      false,
      0,
      false,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      false,
      0,
      null,
      null,
      false,
      0,
      false,
      false,
      0,
      0,
      false,
      false,
      0,
      0,
      0,
      false,
      false,
      0,
      false,
      false,
      0,
      false,
      false,
      false,
      0,
      false,
      false,
      0,
      null,
      0,
      false,
      0,
      0,
      false,
      false,
      null,
      null,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      null,
      null,
      0,
      false,
      false,
      false,
      false,
      false,
      0,
      0,
      0,
      false,
      -67108865,
      -1,
      -1,
      1023,
      null
   );
}

fun `LyricsExtras$lambda$0$0$0`(v: Boolean): Unit {
   Store.INSTANCE.update(SettingsExtraKt::LyricsExtras$lambda$0$0$0$0);
   return Unit.INSTANCE;
}

fun `LyricsExtras$lambda$0$1$0$0`(`$v`: Int, it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      false,
      false,
      false,
      false,
      0.0F,
      null,
      0.0F,
      false,
      false,
      null,
      null,
      0,
      false,
      false,
      null,
      null,
      false,
      null,
      null,
      0,
      false,
      null,
      false,
      false,
      false,
      0,
      false,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      false,
      0,
      null,
      null,
      false,
      0,
      false,
      false,
      0,
      0,
      false,
      false,
      0,
      0,
      0,
      false,
      false,
      `$v`,
      false,
      false,
      0,
      false,
      false,
      false,
      0,
      false,
      false,
      0,
      null,
      0,
      false,
      0,
      0,
      false,
      false,
      null,
      null,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      null,
      null,
      0,
      false,
      false,
      false,
      false,
      false,
      0,
      0,
      0,
      false,
      -1,
      -67108865,
      -1,
      1023,
      null
   );
}

fun `LyricsExtras$lambda$0$1$0`(v: Int): Unit {
   Store.INSTANCE.update(SettingsExtraKt::LyricsExtras$lambda$0$1$0$0);
   return Unit.INSTANCE;
}

fun `LyricsExtras$lambda$0$2$0$0`(`$v`: Boolean, it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      false,
      false,
      false,
      false,
      0.0F,
      null,
      0.0F,
      false,
      false,
      null,
      null,
      0,
      false,
      false,
      null,
      null,
      false,
      null,
      null,
      0,
      false,
      null,
      false,
      false,
      false,
      0,
      false,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      false,
      0,
      null,
      null,
      false,
      0,
      false,
      false,
      0,
      0,
      false,
      false,
      0,
      0,
      0,
      false,
      false,
      0,
      `$v`,
      false,
      0,
      false,
      false,
      false,
      0,
      false,
      false,
      0,
      null,
      0,
      false,
      0,
      0,
      false,
      false,
      null,
      null,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      null,
      null,
      0,
      false,
      false,
      false,
      false,
      false,
      0,
      0,
      0,
      false,
      -1,
      -134217729,
      -1,
      1023,
      null
   );
}

fun `LyricsExtras$lambda$0$2$0`(v: Boolean): Unit {
   Store.INSTANCE.update(SettingsExtraKt::LyricsExtras$lambda$0$2$0$0);
   return Unit.INSTANCE;
}

fun `LyricsExtras$lambda$0$3$0$0`(`$v`: Boolean, it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      false,
      false,
      false,
      false,
      0.0F,
      null,
      0.0F,
      false,
      false,
      null,
      null,
      0,
      false,
      false,
      null,
      null,
      false,
      null,
      null,
      0,
      false,
      null,
      false,
      false,
      false,
      0,
      false,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      false,
      0,
      null,
      null,
      false,
      0,
      false,
      false,
      0,
      0,
      false,
      false,
      0,
      0,
      0,
      false,
      false,
      0,
      false,
      `$v`,
      0,
      false,
      false,
      false,
      0,
      false,
      false,
      0,
      null,
      0,
      false,
      0,
      0,
      false,
      false,
      null,
      null,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      null,
      null,
      0,
      false,
      false,
      false,
      false,
      false,
      0,
      0,
      0,
      false,
      -1,
      -268435457,
      -1,
      1023,
      null
   );
}

fun `LyricsExtras$lambda$0$3$0`(v: Boolean): Unit {
   Store.INSTANCE.update(SettingsExtraKt::LyricsExtras$lambda$0$3$0$0);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1137012231, startOffset = 7595, endOffset = 8283)
fun `LyricsExtras$lambda$0`(`$s`: Settings, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(
      `$composer`, "C150@7663L49,150@7605L107,151@7897L52,151@7721L228,152@8092L50,152@7958L184,153@8226L51,153@8151L126:SettingsExtra.kt#31dvcs"
   );
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1137012231, `$changed`, -1, "com.auralys.desktop.LyricsExtras.<anonymous> (SettingsExtra.kt:150)");
      }

      var var10000: java.lang.String = "Lirik kecil di mode mini";
      var var10001: Any = null;
      var var10002: Boolean = `$s`.getMiniLyrics();
      var var10003: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1747063032, "CC(remember):SettingsExtra.kt#9igjgp");
      var `it$iv`: Any = `$composer`.rememberedValue();
      var var10004: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var15: Function1 = SettingsExtraKt::LyricsExtras$lambda$0$0$0;
         var10000 = "Lirik kecil di mode mini";
         var10001 = null;
         var10003 = false;
         `$composer`.updateRememberedValue(var15);
         var10004 = var15;
      } else {
         var10004 = `it$iv`;
      }

      var var4: Function1 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, (java.lang.String)var10001, var10002, var10003, var4, `$composer`, 24630, 8);
      var10000 = "Langkah geser waktu lirik";
      var10001 = "Untuk tombol Lirik lebih cepat dan lebih lambat.";
      val var57: java.util.List = CollectionsKt.listOf(new Pair[]{TuplesKt.to("0,25 detik", 250), TuplesKt.to("0,5 detik", 500), TuplesKt.to("1 detik", 1000)});
      val var60: Int = `$s`.getLyricsNudgeMs();
      var var63: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1747070523, "CC(remember):SettingsExtra.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      val var10005: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var16: Function1 = SettingsExtraKt::LyricsExtras$lambda$0$1$0;
         var10000 = "Langkah geser waktu lirik";
         var10001 = "Untuk tombol Lirik lebih cepat dan lebih lambat.";
         var63 = false;
         `$composer`.updateRememberedValue(var16);
         var10005 = var16;
      } else {
         var10005 = `it$iv`;
      }

      var4 = var10005 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.ChoiceRow(var10000, (java.lang.String)var10001, var57, var60, var63, var4, `$composer`, 197046, 16);
      var10000 = "Tampilkan lirik biasa";
      var10001 = "Lirik tanpa waktu, jika lirik berjalan tidak ada. Berlaku untuk lagu berikutnya.";
      var10002 = `$s`.getLyricsPlain();
      var10003 = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1747076761, "CC(remember):SettingsExtra.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var49: Function1 = SettingsExtraKt::LyricsExtras$lambda$0$2$0;
         var10000 = "Tampilkan lirik biasa";
         var10001 = "Lirik tanpa waktu, jika lirik berjalan tidak ada. Berlaku untuk lagu berikutnya.";
         var10003 = false;
         `$composer`.updateRememberedValue(var49);
         var10004 = var49;
      } else {
         var10004 = `it$iv`;
      }

      var4 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, (java.lang.String)var10001, var10002, var10003, var4, `$composer`, 24630, 8);
      var10000 = "Tampilkan sumber lirik";
      var10001 = null;
      var10002 = `$s`.getLyricsSource();
      var10003 = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1747081050, "CC(remember):SettingsExtra.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var50: Function1 = SettingsExtraKt::LyricsExtras$lambda$0$3$0;
         var10000 = "Tampilkan sumber lirik";
         var10001 = null;
         var10003 = false;
         `$composer`.updateRememberedValue(var50);
         var10004 = var50;
      } else {
         var10004 = `it$iv`;
      }

      var4 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, (java.lang.String)var10001, var10002, var10003, var4, `$composer`, 27702, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `LyricsExtras$lambda$1`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   LyricsExtras(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `ContentExtras$lambda$0$0$0$0`(`$v`: Int, it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      false,
      false,
      false,
      false,
      0.0F,
      null,
      0.0F,
      false,
      false,
      null,
      null,
      0,
      false,
      false,
      null,
      null,
      false,
      null,
      null,
      0,
      false,
      null,
      false,
      false,
      false,
      0,
      false,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      false,
      0,
      null,
      null,
      false,
      0,
      false,
      false,
      0,
      0,
      false,
      false,
      0,
      0,
      0,
      false,
      false,
      0,
      false,
      false,
      `$v`,
      false,
      false,
      false,
      0,
      false,
      false,
      0,
      null,
      0,
      false,
      0,
      0,
      false,
      false,
      null,
      null,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      null,
      null,
      0,
      false,
      false,
      false,
      false,
      false,
      0,
      0,
      0,
      false,
      -1,
      -536870913,
      -1,
      1023,
      null
   );
}

fun `ContentExtras$lambda$0$0$0`(v: Int): Unit {
   Store.INSTANCE.update(SettingsExtraKt::ContentExtras$lambda$0$0$0$0);
   return Unit.INSTANCE;
}

fun `ContentExtras$lambda$0$1$0$0`(`$v`: Boolean, it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      false,
      false,
      false,
      false,
      0.0F,
      null,
      0.0F,
      false,
      false,
      null,
      null,
      0,
      false,
      false,
      null,
      null,
      false,
      null,
      null,
      0,
      false,
      null,
      false,
      false,
      false,
      0,
      false,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      false,
      0,
      null,
      null,
      false,
      0,
      false,
      false,
      0,
      0,
      false,
      false,
      0,
      0,
      0,
      false,
      false,
      0,
      false,
      false,
      0,
      `$v`,
      false,
      false,
      0,
      false,
      false,
      0,
      null,
      0,
      false,
      0,
      0,
      false,
      false,
      null,
      null,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      null,
      null,
      0,
      false,
      false,
      false,
      false,
      false,
      0,
      0,
      0,
      false,
      -1,
      -1073741825,
      -1,
      1023,
      null
   );
}

fun `ContentExtras$lambda$0$1$0`(v: Boolean): Unit {
   Store.INSTANCE.update(SettingsExtraKt::ContentExtras$lambda$0$1$0$0);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 193863382, startOffset = 8380, endOffset = 8835)
fun `ContentExtras$lambda$0`(`$s`: Settings, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C166@8610L50,161@8390L270,167@8778L51,167@8669L160:SettingsExtra.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(193863382, `$changed`, -1, "com.auralys.desktop.ContentExtras.<anonymous> (SettingsExtra.kt:161)");
      }

      var var10000: java.lang.String = "Filter pencarian awal";
      var var10001: Any = null;
      val var10002: java.util.List = CollectionsKt.listOf(
         new Pair[]{TuplesKt.to("Lagu", 0), TuplesKt.to("Album", 1), TuplesKt.to("Artis", 2), TuplesKt.to("Playlist", 3), TuplesKt.to("Video", 4)}
      );
      val var10003: Int = ExtraRules.INSTANCE.searchFilter(`$s`.getSearchStart());
      var var10004: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1619123784, "CC(remember):SettingsExtra.kt#9igjgp");
      var `it$iv`: Any = `$composer`.rememberedValue();
      val var10005: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var16: Function1 = SettingsExtraKt::ContentExtras$lambda$0$0$0;
         var10000 = "Filter pencarian awal";
         var10001 = null;
         var10004 = false;
         `$composer`.updateRememberedValue(var16);
         var10005 = var16;
      } else {
         var10005 = `it$iv`;
      }

      var var17: Function1 = var10005 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.ChoiceRow(var10000, (java.lang.String)var10001, var10002, var10003, var10004, var17, `$composer`, 197046, 16);
      var10000 = "Sembunyikan lagu eksplisit";
      var10001 = "Di hasil pencarian dan di radio.";
      val var31: Boolean = `$s`.getHideExplicit();
      var var32: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1619129161, "CC(remember):SettingsExtra.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      val var33: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var28: Function1 = SettingsExtraKt::ContentExtras$lambda$0$1$0;
         var10000 = "Sembunyikan lagu eksplisit";
         var10001 = "Di hasil pencarian dan di radio.";
         var32 = false;
         `$composer`.updateRememberedValue(var28);
         var33 = var28;
      } else {
         var33 = `it$iv`;
      }

      var17 = var33 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, (java.lang.String)var10001, var31, var32, var17, `$composer`, 27702, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `ContentExtras$lambda$1`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   ContentExtras(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `StorageExtras$lambda$0$0$0$0`(`$v`: Boolean, it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      false,
      false,
      false,
      false,
      0.0F,
      null,
      0.0F,
      false,
      false,
      null,
      null,
      0,
      false,
      false,
      null,
      null,
      false,
      null,
      null,
      0,
      false,
      null,
      false,
      false,
      false,
      0,
      false,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      false,
      0,
      null,
      null,
      false,
      0,
      false,
      false,
      0,
      0,
      false,
      false,
      0,
      0,
      0,
      false,
      false,
      0,
      false,
      false,
      0,
      false,
      `$v`,
      false,
      0,
      false,
      false,
      0,
      null,
      0,
      false,
      0,
      0,
      false,
      false,
      null,
      null,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      null,
      null,
      0,
      false,
      false,
      false,
      false,
      false,
      0,
      0,
      0,
      false,
      -1,
      Integer.MAX_VALUE,
      -1,
      1023,
      null
   );
}

fun `StorageExtras$lambda$0$0$0`(v: Boolean): Unit {
   Store.INSTANCE.update(SettingsExtraKt::StorageExtras$lambda$0$0$0$0);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 468010584, startOffset = 8934, endOffset = 9119)
fun `StorageExtras$lambda$0`(`$s`: Settings, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C175@9058L55,175@8944L169:SettingsExtra.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(468010584, `$changed`, -1, "com.auralys.desktop.StorageExtras.<anonymous> (SettingsExtra.kt:175)");
      }

      var var10000: java.lang.String = "Bersihkan cache lagu saat keluar";
      var var10001: java.lang.String = "Unduhan tidak ikut dihapus.";
      val var10002: Boolean = `$s`.getClearCacheOnExit();
      var var10003: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1213390833, "CC(remember):SettingsExtra.kt#9igjgp");
      val `it$iv`: Any = `$composer`.rememberedValue();
      val var10004: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var15: Function1 = SettingsExtraKt::StorageExtras$lambda$0$0$0;
         var10000 = "Bersihkan cache lagu saat keluar";
         var10001 = "Unduhan tidak ikut dihapus.";
         var10003 = false;
         `$composer`.updateRememberedValue(var15);
         var10004 = var15;
      } else {
         var10004 = `it$iv`;
      }

      val var4: Function1 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, var10001, var10002, var10003, var4, `$composer`, 27702, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `StorageExtras$lambda$1`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   StorageExtras(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `PrivacyExtras$lambda$0$0$0$0`(`$v`: Boolean, it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      false,
      false,
      false,
      false,
      0.0F,
      null,
      0.0F,
      false,
      false,
      null,
      null,
      0,
      false,
      false,
      null,
      null,
      false,
      null,
      null,
      0,
      false,
      null,
      false,
      false,
      false,
      0,
      false,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      false,
      0,
      null,
      null,
      false,
      0,
      false,
      false,
      0,
      0,
      false,
      false,
      0,
      0,
      0,
      false,
      false,
      0,
      false,
      false,
      0,
      false,
      false,
      `$v`,
      0,
      false,
      false,
      0,
      null,
      0,
      false,
      0,
      0,
      false,
      false,
      null,
      null,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      null,
      null,
      0,
      false,
      false,
      false,
      false,
      false,
      0,
      0,
      0,
      false,
      -1,
      -1,
      -2,
      1023,
      null
   );
}

fun `PrivacyExtras$lambda$0$0$0`(v: Boolean): Unit {
   Store.INSTANCE.update(SettingsExtraKt::PrivacyExtras$lambda$0$0$0$0);
   return Unit.INSTANCE;
}

fun `PrivacyExtras$lambda$0$1$0$0`(`$v`: Int, it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      false,
      false,
      false,
      false,
      0.0F,
      null,
      0.0F,
      false,
      false,
      null,
      null,
      0,
      false,
      false,
      null,
      null,
      false,
      null,
      null,
      0,
      false,
      null,
      false,
      false,
      false,
      0,
      false,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      false,
      0,
      null,
      null,
      false,
      0,
      false,
      false,
      0,
      0,
      false,
      false,
      0,
      0,
      0,
      false,
      false,
      0,
      false,
      false,
      0,
      false,
      false,
      false,
      `$v`,
      false,
      false,
      0,
      null,
      0,
      false,
      0,
      0,
      false,
      false,
      null,
      null,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      null,
      null,
      0,
      false,
      false,
      false,
      false,
      false,
      0,
      0,
      0,
      false,
      -1,
      -1,
      -3,
      1023,
      null
   );
}

fun `PrivacyExtras$lambda$0$1$0`(v: Int): Unit {
   Store.INSTANCE.update(SettingsExtraKt::PrivacyExtras$lambda$0$1$0$0);
   ExtraRules.INSTANCE.pruneHistory();
   return Unit.INSTANCE;
}

fun `PrivacyExtras$lambda$0$2$0$0`(`$v`: Boolean, it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      false,
      false,
      false,
      false,
      0.0F,
      null,
      0.0F,
      false,
      false,
      null,
      null,
      0,
      false,
      false,
      null,
      null,
      false,
      null,
      null,
      0,
      false,
      null,
      false,
      false,
      false,
      0,
      false,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      false,
      0,
      null,
      null,
      false,
      0,
      false,
      false,
      0,
      0,
      false,
      false,
      0,
      0,
      0,
      false,
      false,
      0,
      false,
      false,
      0,
      false,
      false,
      false,
      0,
      `$v`,
      false,
      0,
      null,
      0,
      false,
      0,
      0,
      false,
      false,
      null,
      null,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      null,
      null,
      0,
      false,
      false,
      false,
      false,
      false,
      0,
      0,
      0,
      false,
      -1,
      -1,
      -5,
      1023,
      null
   );
}

fun `PrivacyExtras$lambda$0$2$0`(v: Boolean): Unit {
   Store.INSTANCE.update(SettingsExtraKt::PrivacyExtras$lambda$0$2$0$0);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 128339237, startOffset = 9215, endOffset = 9960)
fun `PrivacyExtras$lambda$0`(`$s`: Settings, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C183@9318L51,183@9225L144,189@9640L108,184@9378L370,193@9906L48,193@9757L197:SettingsExtra.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(128339237, `$changed`, -1, "com.auralys.desktop.PrivacyExtras.<anonymous> (SettingsExtra.kt:183)");
      }

      var var10000: java.lang.String = "Simpan riwayat pencarian";
      var var10001: java.lang.String = "Mati: pencarian baru tidak dicatat.";
      var var10002: Boolean = `$s`.getSaveSearches();
      var var10003: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1220041480, "CC(remember):SettingsExtra.kt#9igjgp");
      var `it$iv`: Any = `$composer`.rememberedValue();
      var var10004: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var15: Function1 = SettingsExtraKt::PrivacyExtras$lambda$0$0$0;
         var10000 = "Simpan riwayat pencarian";
         var10001 = "Mati: pencarian baru tidak dicatat.";
         var10003 = false;
         `$composer`.updateRememberedValue(var15);
         var10004 = var15;
      } else {
         var10004 = `it$iv`;
      }

      var var4: Function1 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, var10001, var10002, var10003, var4, `$composer`, 24630, 8);
      var10000 = "Hapus riwayat dengar otomatis";
      var10001 = "Catatan yang lebih lama dihapus. Hari-hari streak tetap ada.";
      val var44: java.util.List = CollectionsKt.listOf(
         new Pair[]{TuplesKt.to("Tidak pernah", 0), TuplesKt.to("30 hari", 30), TuplesKt.to("90 hari", 90), TuplesKt.to("1 tahun", 365)}
      );
      val var46: Int = `$s`.getHistoryDays();
      var var48: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1220031119, "CC(remember):SettingsExtra.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      val var10005: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var16: Function1 = SettingsExtraKt::PrivacyExtras$lambda$0$1$0;
         var10000 = "Hapus riwayat dengar otomatis";
         var10001 = "Catatan yang lebih lama dihapus. Hari-hari streak tetap ada.";
         var48 = false;
         `$composer`.updateRememberedValue(var16);
         var10005 = var16;
      } else {
         var10005 = `it$iv`;
      }

      var4 = var10005 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.ChoiceRow(var10000, var10001, var44, var46, var48, var4, `$composer`, 197046, 16);
      var10000 = "Sembunyikan judul lagu di jendela";
      var10001 = "Judul jendela dan pratinjau taskbar tetap Auralys saat lagu diputar.";
      var10002 = `$s`.getHideTitle();
      var10003 = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1220022667, "CC(remember):SettingsExtra.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var39: Function1 = SettingsExtraKt::PrivacyExtras$lambda$0$2$0;
         var10000 = "Sembunyikan judul lagu di jendela";
         var10001 = "Judul jendela dan pratinjau taskbar tetap Auralys saat lagu diputar.";
         var10003 = false;
         `$composer`.updateRememberedValue(var39);
         var10004 = var39;
      } else {
         var10004 = `it$iv`;
      }

      var4 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, var10001, var10002, var10003, var4, `$composer`, 27702, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `PrivacyExtras$lambda$1`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   PrivacyExtras(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `WindowExtras$lambda$0$0$0$0`(`$v`: Boolean, it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      false,
      false,
      false,
      false,
      0.0F,
      null,
      0.0F,
      false,
      false,
      null,
      null,
      0,
      false,
      false,
      null,
      null,
      false,
      null,
      null,
      0,
      false,
      null,
      false,
      false,
      false,
      0,
      false,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      false,
      0,
      null,
      null,
      false,
      0,
      false,
      false,
      0,
      0,
      false,
      false,
      0,
      0,
      0,
      false,
      false,
      0,
      false,
      false,
      0,
      false,
      false,
      false,
      0,
      false,
      `$v`,
      0,
      null,
      0,
      false,
      0,
      0,
      false,
      false,
      null,
      null,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      null,
      null,
      0,
      false,
      false,
      false,
      false,
      false,
      0,
      0,
      0,
      false,
      -1,
      -1,
      -9,
      1023,
      null
   );
}

fun `WindowExtras$lambda$0$0$0`(v: Boolean): Unit {
   Store.INSTANCE.update(SettingsExtraKt::WindowExtras$lambda$0$0$0$0);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 246886147, startOffset = 10054, endOffset = 10199)
fun `WindowExtras$lambda$0`(`$s`: Settings, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C201@10143L50,201@10064L129:SettingsExtra.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(246886147, `$changed`, -1, "com.auralys.desktop.WindowExtras.<anonymous> (SettingsExtra.kt:201)");
      }

      var var10000: java.lang.String = "Selalu di atas jendela lain";
      var var10001: Any = null;
      val var10002: Boolean = `$s`.getAlwaysOnTop();
      var var10003: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1034388885, "CC(remember):SettingsExtra.kt#9igjgp");
      val `it$iv`: Any = `$composer`.rememberedValue();
      val var10004: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var15: Function1 = SettingsExtraKt::WindowExtras$lambda$0$0$0;
         var10000 = "Selalu di atas jendela lain";
         var10001 = null;
         var10003 = false;
         `$composer`.updateRememberedValue(var15);
         var10004 = var15;
      } else {
         var10004 = `it$iv`;
      }

      val var4: Function1 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, (java.lang.String)var10001, var10002, var10003, var4, `$composer`, 27702, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `WindowExtras$lambda$1`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   WindowExtras(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}
