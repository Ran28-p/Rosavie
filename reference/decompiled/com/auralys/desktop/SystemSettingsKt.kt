package com.auralys.desktop

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.State
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -912325430, startOffset = 404, endOffset = 4507)
public fun SystemSettings() {
   `$composer` = `$composer`.startRestartGroup(-912325430);
   ComposerKt.sourceInformation(
      `$composer`,
      "C(SystemSettings)14@533L854,14@504L883,31@1414L664,31@1393L685,47@2101L780,47@2084L797,63@2917L1313,63@2887L1343,90@4250L236,90@4236L250,98@4491L14:SystemSettings.kt#31dvcs"
   );
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-912325430, `$changed`, -1, "com.auralys.desktop.SystemSettings (SystemSettings.kt:10)");
      }

      val s: Settings = Store.INSTANCE.getSettings();
      SettingsScreenKt.Group(
         "Tombol dan pintasan",
         ComposableLambdaKt.rememberComposableLambda(-1760214547, true, SystemSettingsKt::SystemSettings$lambda$0, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
         0
      );
      SettingsScreenKt.Group(
         "Baki sistem",
         ComposableLambdaKt.rememberComposableLambda(978560420, true, SystemSettingsKt::SystemSettings$lambda$1, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
         0
      );
      SettingsScreenKt.Group(
         "Taskbar",
         ComposableLambdaKt.rememberComposableLambda(23039141, true, SystemSettingsKt::SystemSettings$lambda$2, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
         0
      );
      SettingsScreenKt.Group(
         "Saat Windows dimulai",
         ComposableLambdaKt.rememberComposableLambda(-932482138, true, SystemSettingsKt::SystemSettings$lambda$3, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
         0
      );
      SettingsScreenKt.Group(
         "Daya",
         ComposableLambdaKt.rememberComposableLambda(-1888003417, true, SystemSettingsKt::SystemSettings$lambda$4, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
         0
      );
      SettingsExtraKt.WindowExtras(`$composer`, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(SystemSettingsKt::SystemSettings$lambda$5);
   }
}

fun `SystemSettings$lambda$2$1`(`$retried$delegate`: MutableState<java.lang.Boolean>): Boolean {
   return (`$retried$delegate` as State).getValue() as java.lang.Boolean;
}

fun `SystemSettings$lambda$2$2`(`$retried$delegate`: MutableState<java.lang.Boolean>, var1: Boolean) {
   `$retried$delegate`.setValue(var1);
}

fun `SystemSettings$lambda$3$1`(`$autostart$delegate`: MutableState<AutostartState>): AutostartState {
   return (`$autostart$delegate` as State).getValue() as AutostartState;
}

fun `SystemSettings$lambda$3$2`(`$autostart$delegate`: MutableState<AutostartState>, var1: AutostartState) {
   `$autostart$delegate`.setValue(var1);
}

fun `SystemSettings$lambda$0$0$0$0`(`$v`: Boolean, it: Settings): Settings {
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
      `$v`,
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
      -1,
      -2,
      -1,
      1023,
      null
   );
}

fun `SystemSettings$lambda$0$0$0`(v: Boolean): Unit {
   Store.INSTANCE.update(SystemSettingsKt::SystemSettings$lambda$0$0$0$0);
   return Unit.INSTANCE;
}

fun `SystemSettings$lambda$0$1$0$0`(`$v`: Boolean, it: Settings): Settings {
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
      `$v`,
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
      -1,
      -3,
      -1,
      1023,
      null
   );
}

fun `SystemSettings$lambda$0$1$0`(v: Boolean): Unit {
   Store.INSTANCE.update(SystemSettingsKt::SystemSettings$lambda$0$1$0$0);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1760214547, startOffset = 533, endOffset = 1387)
fun `SystemSettings$lambda$0`(`$s`: Settings, `$conflicts`: java.util.List, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C19@760L48,15@543L265,25@1076L52,20@817L311:SystemSettings.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1760214547, `$changed`, -1, "com.auralys.desktop.SystemSettings.<anonymous> (SystemSettings.kt:15)");
      }

      var var10000: java.lang.String = "Tombol media";
      var var10001: java.lang.String = "Putar, jeda, berikutnya, dan sebelumnya di keyboard atau headset bekerja dari jendela mana pun. Aktif jika ada lagu di antrean.";
      var var10002: Boolean = `$s`.getMediaKeys();
      var var10003: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 650942269, "CC(remember):SystemSettings.kt#9igjgp");
      var `it$iv`: Any = `$composer`.rememberedValue();
      var var10004: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var16: Function1 = SystemSettingsKt::SystemSettings$lambda$0$0$0;
         var10000 = "Tombol media";
         var10001 = "Putar, jeda, berikutnya, dan sebelumnya di keyboard atau headset bekerja dari jendela mana pun. Aktif jika ada lagu di antrean.";
         var10003 = false;
         `$composer`.updateRememberedValue(var16);
         var10004 = var16;
      } else {
         var10004 = `it$iv`;
      }

      var var5: Function1 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, var10001, var10002, var10003, var5, `$composer`, 24630, 8);
      var10000 = "Pintasan global";
      var10001 = "Ctrl+Alt+Spasi putar atau jeda, Ctrl+Alt+Kanan berikutnya, Ctrl+Alt+Kiri sebelumnya, Ctrl+Alt+Atas dan Bawah volume.";
      var10002 = `$s`.getGlobalHotkeys();
      var10003 = !`$conflicts`.isEmpty();
      ComposerKt.sourceInformationMarkerStart(`$composer`, 650952385, "CC(remember):SystemSettings.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var27: Function1 = SystemSettingsKt::SystemSettings$lambda$0$1$0;
         var10000 = "Pintasan global";
         var10001 = "Ctrl+Alt+Spasi putar atau jeda, Ctrl+Alt+Kanan berikutnya, Ctrl+Alt+Kiri sebelumnya, Ctrl+Alt+Atas dan Bawah volume.";
         `$composer`.updateRememberedValue(var27);
         var10004 = var27;
      } else {
         var10004 = `it$iv`;
      }

      var5 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, var10001, var10002, var10003, var5, `$composer`, 24630, 0);
      if (!`$conflicts`.isEmpty()) {
         `$composer`.startReplaceGroup(-1295219171);
         ComposerKt.sourceInformation(`$composer`, "27@1179L192");
         SettingsScreenKt.SettingRow(
            "Dipakai aplikasi lain",
            "${CollectionsKt.joinToString$default(`$conflicts`, ", ", null, null, 0, null, null, 62, null)} sudah dipakai aplikasi lain, jadi belum bisa dipakai Auralys. Tutup aplikasi itu, lalu nyalakan lagi.",
            false,
            ComposableSingletons$SystemSettingsKt.INSTANCE.getLambda$1595522744$AuralysDesktop_app(),
            `$composer`,
            3462,
            0
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-1295011595);
         `$composer`.endReplaceGroup();
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `SystemSettings$lambda$1$0$0$0`(`$v`: Boolean, it: Settings): Settings {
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
      `$v`,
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
      -1,
      -5,
      -1,
      1023,
      null
   );
}

fun `SystemSettings$lambda$1$0$0`(v: Boolean): Unit {
   Store.INSTANCE.update(SystemSettingsKt::SystemSettings$lambda$1$0$0$0);
   return Unit.INSTANCE;
}

fun `SystemSettings$lambda$1$1$0$0`(`$v`: Boolean, it: Settings): Settings {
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
      `$v`,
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
      -1,
      -9,
      -1,
      1023,
      null
   );
}

fun `SystemSettings$lambda$1$1$0`(`$s`: Settings, v: Boolean): Unit {
   if (v && !`$s`.getTrayIcon()) {
      Toasts.show$default(Toasts.INSTANCE, "Nyalakan ikon di baki sistem dulu.", false, null, null, 14, null);
   } else {
      Store.INSTANCE.update(SystemSettingsKt::SystemSettings$lambda$1$1$0$0);
   }

   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 978560420, startOffset = 1414, endOffset = 2078)
fun `SystemSettings$lambda$1`(`$s`: Settings, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C36@1601L47,32@1424L224,42@1925L147,37@1657L415:SystemSettings.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(978560420, `$changed`, -1, "com.auralys.desktop.SystemSettings.<anonymous> (SystemSettings.kt:32)");
      }

      var var10000: java.lang.String = "Ikon di baki sistem";
      var var10001: java.lang.String = "Klik sekali untuk menampilkan atau menyembunyikan jendela. Klik kanan untuk menu.";
      var var10002: Boolean = `$s`.getTrayIcon();
      var var10003: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -201268173, "CC(remember):SystemSettings.kt#9igjgp");
      var `it$iv`: Any = `$composer`.rememberedValue();
      var var10004: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var16: Function1 = SystemSettingsKt::SystemSettings$lambda$1$0$0;
         var10000 = "Ikon di baki sistem";
         var10001 = "Klik sekali untuk menampilkan atau menyembunyikan jendela. Klik kanan untuk menu.";
         var10003 = false;
         `$composer`.updateRememberedValue(var16);
         var10004 = var16;
      } else {
         var10004 = `it$iv`;
      }

      var var4: Function1 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, var10001, var10002, var10003, var4, `$composer`, 24630, 8);
      var10000 = "Tutup jendela ke baki sistem";
      var10001 = "Tombol tutup hanya menyembunyikan jendela dan musik tetap berjalan. Untuk menutup Auralys, pilih Keluar di menu ikon.";
      var10002 = `$s`.getCloseToTray() && `$s`.getTrayIcon();
      var10003 = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -201257705, "CC(remember):SystemSettings.kt#9igjgp");
      val var18: Boolean = `$composer`.changedInstance(`$s`);
      `it$iv` = `$composer`.rememberedValue();
      if (!var18 && `it$iv` != Composer.Companion.getEmpty()) {
         var10004 = `it$iv`;
      } else {
         val var27: Function1 = SystemSettingsKt::SystemSettings$lambda$1$1$0;
         var10000 = "Tutup jendela ke baki sistem";
         var10001 = "Tombol tutup hanya menyembunyikan jendela dan musik tetap berjalan. Untuk menutup Auralys, pilih Keluar di menu ikon.";
         var10003 = false;
         `$composer`.updateRememberedValue(var27);
         var10004 = var27;
      }

      var4 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, var10001, var10002, var10003, var4, `$composer`, 3126, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `SystemSettings$lambda$2$3$0$0`(`$v`: Boolean, it: Settings): Settings {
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
      `$v`,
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
      -1,
      -65,
      -1,
      1023,
      null
   );
}

fun `SystemSettings$lambda$2$3$0`(v: Boolean): Unit {
   Store.INSTANCE.update(SystemSettingsKt::SystemSettings$lambda$2$3$0$0);
   return Unit.INSTANCE;
}

fun `SystemSettings$lambda$2$4$0$0`(`$retried$delegate`: MutableState): Unit {
   ThumbBarService.INSTANCE.retry();
   SystemSettings$lambda$2$2(`$retried$delegate`, true);
   Toasts.show$default(Toasts.INSTANCE, "Tutup Auralys lalu buka lagi untuk mencobanya.", false, null, null, 14, null);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -633863504, startOffset = 2708, endOffset = 2865)
fun `SystemSettings$lambda$2$4`(`$retried$delegate`: MutableState, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C58@2744L106,58@2726L125:SystemSettings.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-633863504, `$changed`, -1, "com.auralys.desktop.SystemSettings.<anonymous>.<anonymous> (SystemSettings.kt:58)");
      }

      var var10000: java.lang.String = "Coba lagi";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 742529946, "CC(remember):SystemSettings.kt#9igjgp");
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var12: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         var12 = SystemSettingsKt::SystemSettings$lambda$2$4$0$0;
         var10000 = "Coba lagi";
         `$composer`.updateRememberedValue(var12);
         var12 = var12;
      } else {
         var12 = `it$iv`;
      }

      val var3: Function0 = var12 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, var3, null, null, false, false, false, `$composer`, 54, 124);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 23039141, startOffset = 2101, endOffset = 2881)
fun `SystemSettings$lambda$2`(`$s`: Settings, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C48@2126L34,55@2492L47,50@2228L311:SystemSettings.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(23039141, `$changed`, -1, "com.auralys.desktop.SystemSettings.<anonymous> (SystemSettings.kt:48)");
      }

      ComposerKt.sourceInformationMarkerStart(`$composer`, 665778855, "CC(remember):SystemSettings.kt#9igjgp");
      val `$i$f$cache`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`$i$f$cache` === Composer.Companion.getEmpty()) {
         val var22: Any = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
         `$composer`.updateRememberedValue(var22);
         var10000 = var22;
      } else {
         var10000 = `$i$f$cache`;
      }

      val off: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var18: Boolean = !SystemSettings$lambda$2$1(off) && ThumbBarService.INSTANCE.offForGood();
      var10000 = "Tombol di pratinjau taskbar";
      var var10001: java.lang.String = "Suka, sebelumnya, putar atau jeda, dan berikutnya muncul saat kursor di ikon Auralys di taskbar. Nama lagu tampil di judul pratinjau.";
      val var10002: Boolean = `$s`.getThumbBar();
      var var10003: Boolean = var18;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 665790580, "CC(remember):SystemSettings.kt#9igjgp");
      val `it$ivx`: Any = `$composer`.rememberedValue();
      val var10004: Any;
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val var17: Function1 = SystemSettingsKt::SystemSettings$lambda$2$3$0;
         var10000 = "Tombol di pratinjau taskbar";
         var10001 = "Suka, sebelumnya, putar atau jeda, dan berikutnya muncul saat kursor di ikon Auralys di taskbar. Nama lagu tampil di judul pratinjau.";
         var10003 = var18;
         `$composer`.updateRememberedValue(var17);
         var10004 = var17;
      } else {
         var10004 = `it$ivx`;
      }

      val `$this$cache$iv`: Function1 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow((java.lang.String)var10000, var10001, var10002, var10003, `$this$cache$iv`, `$composer`, 24630, 0);
      if (var18) {
         `$composer`.startReplaceGroup(-835255617);
         ComposerKt.sourceInformation(`$composer`, "57@2708L157,57@2571L294");
         SettingsScreenKt.SettingRow(
            "Dimatikan karena ada masalah",
            "Auralys pernah berhenti saat memakai tombol ini. Coba lagi jika kamu mau.",
            false,
            ComposableLambdaKt.rememberComposableLambda(-633863504, true, SystemSettingsKt::SystemSettings$lambda$2$4, `$composer`, 54) as (Composer?, Int?) -> Unit,
            `$composer`,
            3510,
            0
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-834950019);
         `$composer`.endReplaceGroup();
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `SystemSettings$lambda$3$3$0`(`$autostart$delegate`: MutableState, v: Boolean): Unit {
   val ok: Boolean = if (v) Autostart.Companion.getReal().enable(Store.INSTANCE.getSettings().getStartMinimized()) else Autostart.Companion.getReal().disable();
   SystemSettings$lambda$3$2(`$autostart$delegate`, Autostart.Companion.getReal().state());
   if (!ok) {
      Toasts.show$default(
         Toasts.INSTANCE, if (v) "Pengaturan Windows tidak bisa diubah." else "Entri start Windows tidak bisa dihapus.", true, null, null, 12, null
      );
   }

   return Unit.INSTANCE;
}

fun `SystemSettings$lambda$3$4$0$0`(`$v`: Boolean, it: Settings): Settings {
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
      `$v`,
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
      -1,
      -17,
      -1,
      1023,
      null
   );
}

fun `SystemSettings$lambda$3$4$0`(`$autostart$delegate`: MutableState, v: Boolean): Unit {
   Store.INSTANCE.update(SystemSettingsKt::SystemSettings$lambda$3$4$0$0);
   if (SystemSettings$lambda$3$1(`$autostart$delegate`) != AutostartState.OFF && SystemSettings$lambda$3$1(`$autostart$delegate`) != AutostartState.UNAVAILABLE
      )
    {
      Autostart.Companion.getReal().repair(v);
   }

   SystemSettings$lambda$3$2(`$autostart$delegate`, Autostart.Companion.getReal().state());
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -932482138, startOffset = 2917, endOffset = 4230)
fun `SystemSettings$lambda$3`(`$s`: Settings, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C64@2944L51,73@3430L316,65@3004L742,83@3987L237,78@3755L469:SystemSettings.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-932482138, `$changed`, -1, "com.auralys.desktop.SystemSettings.<anonymous> (SystemSettings.kt:64)");
      }

      ComposerKt.sourceInformationMarkerStart(`$composer`, 1532831161, "CC(remember):SystemSettings.kt#9igjgp");
      var `it$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var28: Any = SnapshotStateKt.mutableStateOf$default(Autostart.Companion.getReal().state(), null, 2, null);
         `$composer`.updateRememberedValue(var28);
         var10000 = var28;
      } else {
         var10000 = `it$iv`;
      }

      val var5: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = "Jalankan saat Windows dimulai";
      var var10001: java.lang.String;
      switch (SystemSettingsKt.WhenMappings.$EnumSwitchMapping$0[SystemSettings$lambda$3$1(var5).ordinal()]) {
         case 1:
            var10001 = "Hanya bisa dinyalakan di Auralys yang sudah dipasang.";
            break;
         case 2:
            var10001 = "Lokasi lama akan diperbaiki saat Auralys dibuka berikutnya.";
            break;
         default:
            var10001 = null;
      }

      var var10002: Boolean = SystemSettings$lambda$3$1(var5) === AutostartState.ON || SystemSettings$lambda$3$1(var5) === AutostartState.STALE;
      var var10003: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1532846978, "CC(remember):SystemSettings.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      var var10004: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var17: Function1 = SystemSettingsKt::SystemSettings$lambda$3$3$0;
         var10000 = "Jalankan saat Windows dimulai";
         var10003 = false;
         `$composer`.updateRememberedValue(var17);
         var10004 = var17;
      } else {
         var10004 = `it$iv`;
      }

      val var18: Function1 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow((java.lang.String)var10000, var10001, var10002, var10003, var18, `$composer`, 24582, 8);
      var10000 = "Mulai diminimalkan ke baki sistem";
      var10001 = "Berlaku saat Auralys dijalankan oleh Windows. Jendela tidak muncul, hanya ikon di baki.";
      var10002 = `$s`.getStartMinimized();
      var10003 = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1532864723, "CC(remember):SystemSettings.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var35: Function1 = SystemSettingsKt::SystemSettings$lambda$3$4$0;
         var10000 = "Mulai diminimalkan ke baki sistem";
         var10001 = "Berlaku saat Auralys dijalankan oleh Windows. Jendela tidak muncul, hanya ikon di baki.";
         var10003 = false;
         `$composer`.updateRememberedValue(var35);
         var10004 = var35;
      } else {
         var10004 = `it$iv`;
      }

      val var19: Function1 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow((java.lang.String)var10000, var10001, var10002, var10003, var19, `$composer`, 27702, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `SystemSettings$lambda$4$0$0$0`(`$v`: Boolean, it: Settings): Settings {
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
      `$v`,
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
      -1,
      -33,
      -1,
      1023,
      null
   );
}

fun `SystemSettings$lambda$4$0$0`(v: Boolean): Unit {
   Store.INSTANCE.update(SystemSettingsKt::SystemSettings$lambda$4$0$0$0);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1888003417, startOffset = 4250, endOffset = 4486)
fun `SystemSettings$lambda$4`(`$s`: Settings, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C96@4432L48,91@4260L220:SystemSettings.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1888003417, `$changed`, -1, "com.auralys.desktop.SystemSettings.<anonymous> (SystemSettings.kt:91)");
      }

      var var10000: java.lang.String = "Jangan biarkan PC tidur saat musik diputar";
      var var10001: java.lang.String = "Layar tetap boleh mati.";
      val var10002: Boolean = `$s`.getKeepAwake();
      var var10003: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1895078953, "CC(remember):SystemSettings.kt#9igjgp");
      val `it$iv`: Any = `$composer`.rememberedValue();
      val var10004: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var15: Function1 = SystemSettingsKt::SystemSettings$lambda$4$0$0;
         var10000 = "Jangan biarkan PC tidur saat musik diputar";
         var10001 = "Layar tetap boleh mati.";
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

fun `SystemSettings$lambda$5`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   SystemSettings(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}
// $VF: Class flags could not be determined
@JvmSynthetic
internal class WhenMappings {
   @JvmStatic
   fun {
      val var0: IntArray = new int[AutostartState.values().length];

      try {
         var0[AutostartState.UNAVAILABLE.ordinal()] = 1;
      } catch (var3: NoSuchFieldError) {
      }

      try {
         var0[AutostartState.STALE.ordinal()] = 2;
      } catch (var2: NoSuchFieldError) {
      }

      $EnumSwitchMapping$0 = var0;
   }
}
