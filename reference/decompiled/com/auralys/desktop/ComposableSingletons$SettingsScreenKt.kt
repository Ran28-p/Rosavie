package com.auralys.desktop

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import com.auralys.desktop.sync.SyncDialogKt
import java.io.File
import java.time.LocalDate
import javax.swing.JFileChooser
import javax.swing.SwingUtilities
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nSettingsScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingsScreen.kt\ncom/auralys/desktop/ComposableSingletons$SettingsScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,415:1\n1047#2,6:416\n1047#2,6:423\n1047#2,6:429\n1047#2,6:435\n1047#2,6:441\n1047#2,6:447\n1047#2,6:453\n1047#2,6:459\n1#3:422\n*S KotlinDebug\n*F\n+ 1 SettingsScreen.kt\ncom/auralys/desktop/ComposableSingletons$SettingsScreenKt\n*L\n218#1:416,6\n333#1:423,6\n329#1:429,6\n353#1:435,6\n358#1:441,6\n368#1:447,6\n409#1:453,6\n411#1:459,6\n*E\n"])
internal class `ComposableSingletons$SettingsScreenKt` {
   @JvmStatic
   public ComposableSingletons$SettingsScreenKt INSTANCE = new ComposableSingletons$SettingsScreenKt();
   @JvmStatic
   private Function3<Function0<Unit>, Composer, Integer, Unit> lambda$-921238880 = ComposableLambdaKt.composableLambdaInstance(
      -921238880, false, ComposableSingletons$SettingsScreenKt::lambda__921238880$lambda$0
   ) as ((() -> Unit)?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function3<Function0<Unit>, Composer, Integer, Unit> lambda$654231497 = ComposableLambdaKt.composableLambdaInstance(
      654231497, false, ComposableSingletons$SettingsScreenKt::lambda_654231497$lambda$0
   ) as ((() -> Unit)?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function3<Function0<Unit>, Composer, Integer, Unit> lambda$-1589177588 = ComposableLambdaKt.composableLambdaInstance(
      -1589177588, false, ComposableSingletons$SettingsScreenKt::lambda__1589177588$lambda$0
   ) as ((() -> Unit)?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function2<Composer, Integer, Unit> lambda$166120035 = ComposableLambdaKt.composableLambdaInstance(
      166120035, false, ComposableSingletons$SettingsScreenKt::lambda_166120035$lambda$0
   ) as (Composer?, Int?) -> Unit;
   @JvmStatic
   private Function2<Composer, Integer, Unit> lambda$-1654412248 = ComposableLambdaKt.composableLambdaInstance(
      -1654412248, false, ComposableSingletons$SettingsScreenKt::lambda__1654412248$lambda$0
   ) as (Composer?, Int?) -> Unit;
   @JvmStatic
   private Function3<ColumnScope, Composer, Integer, Unit> lambda$1382279650 = ComposableLambdaKt.composableLambdaInstance(
      1382279650, false, ComposableSingletons$SettingsScreenKt::lambda_1382279650$lambda$0
   ) as (ColumnScope?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function2<Composer, Integer, Unit> lambda$-1167121260 = ComposableLambdaKt.composableLambdaInstance(
      -1167121260, false, ComposableSingletons$SettingsScreenKt::lambda__1167121260$lambda$0
   ) as (Composer?, Int?) -> Unit;
   @JvmStatic
   private Function3<Function0<Unit>, Composer, Integer, Unit> lambda$-484088002 = ComposableLambdaKt.composableLambdaInstance(
      -484088002, false, ComposableSingletons$SettingsScreenKt::lambda__484088002$lambda$0
   ) as ((() -> Unit)?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function2<Composer, Integer, Unit> lambda$-1993488569 = ComposableLambdaKt.composableLambdaInstance(
      -1993488569, false, ComposableSingletons$SettingsScreenKt::lambda__1993488569$lambda$0
   ) as (Composer?, Int?) -> Unit;
   @JvmStatic
   private Function2<Composer, Integer, Unit> lambda$25134819 = ComposableLambdaKt.composableLambdaInstance(
      25134819, false, ComposableSingletons$SettingsScreenKt::lambda_25134819$lambda$0
   ) as (Composer?, Int?) -> Unit;
   @JvmStatic
   private Function3<ColumnScope, Composer, Integer, Unit> lambda$-150476003 = ComposableLambdaKt.composableLambdaInstance(
      -150476003, false, ComposableSingletons$SettingsScreenKt::lambda__150476003$lambda$0
   ) as (ColumnScope?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function3<ColumnScope, Composer, Integer, Unit> lambda$-1706668332 = ComposableLambdaKt.composableLambdaInstance(
      -1706668332, false, ComposableSingletons$SettingsScreenKt::lambda__1706668332$lambda$0
   ) as (ColumnScope?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function3<Function0<Unit>, Composer, Integer, Unit> lambda$-1132143527 = ComposableLambdaKt.composableLambdaInstance(
      -1132143527, false, ComposableSingletons$SettingsScreenKt::lambda__1132143527$lambda$0
   ) as ((() -> Unit)?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function2<Composer, Integer, Unit> lambda$940026530 = ComposableLambdaKt.composableLambdaInstance(
      940026530, false, ComposableSingletons$SettingsScreenKt::lambda_940026530$lambda$0
   ) as (Composer?, Int?) -> Unit;
   @JvmStatic
   private Function2<Composer, Integer, Unit> lambda$-1281578791 = ComposableLambdaKt.composableLambdaInstance(
      -1281578791, false, ComposableSingletons$SettingsScreenKt::lambda__1281578791$lambda$0
   ) as (Composer?, Int?) -> Unit;
   @JvmStatic
   private Function3<ColumnScope, Composer, Integer, Unit> lambda$103077672 = ComposableLambdaKt.composableLambdaInstance(
      103077672, false, ComposableSingletons$SettingsScreenKt::lambda_103077672$lambda$0
   ) as (ColumnScope?, Composer?, Int?) -> Unit;

   fun `getLambda$-921238880$AuralysDesktop_app`(): ((() -> Unit)?, Composer?, Int?) -> Unit {
      return lambda$-921238880;
   }

   fun `getLambda$654231497$AuralysDesktop_app`(): ((() -> Unit)?, Composer?, Int?) -> Unit {
      return lambda$654231497;
   }

   fun `getLambda$-1589177588$AuralysDesktop_app`(): ((() -> Unit)?, Composer?, Int?) -> Unit {
      return lambda$-1589177588;
   }

   fun `getLambda$166120035$AuralysDesktop_app`(): (Composer?, Int?) -> Unit {
      return lambda$166120035;
   }

   fun `getLambda$-1654412248$AuralysDesktop_app`(): (Composer?, Int?) -> Unit {
      return lambda$-1654412248;
   }

   fun `getLambda$1382279650$AuralysDesktop_app`(): (ColumnScope?, Composer?, Int?) -> Unit {
      return lambda$1382279650;
   }

   fun `getLambda$-1167121260$AuralysDesktop_app`(): (Composer?, Int?) -> Unit {
      return lambda$-1167121260;
   }

   fun `getLambda$-484088002$AuralysDesktop_app`(): ((() -> Unit)?, Composer?, Int?) -> Unit {
      return lambda$-484088002;
   }

   fun `getLambda$-1993488569$AuralysDesktop_app`(): (Composer?, Int?) -> Unit {
      return lambda$-1993488569;
   }

   fun `getLambda$25134819$AuralysDesktop_app`(): (Composer?, Int?) -> Unit {
      return lambda$25134819;
   }

   fun `getLambda$-150476003$AuralysDesktop_app`(): (ColumnScope?, Composer?, Int?) -> Unit {
      return lambda$-150476003;
   }

   fun `getLambda$-1706668332$AuralysDesktop_app`(): (ColumnScope?, Composer?, Int?) -> Unit {
      return lambda$-1706668332;
   }

   fun `getLambda$-1132143527$AuralysDesktop_app`(): ((() -> Unit)?, Composer?, Int?) -> Unit {
      return lambda$-1132143527;
   }

   fun `getLambda$940026530$AuralysDesktop_app`(): (Composer?, Int?) -> Unit {
      return lambda$940026530;
   }

   fun `getLambda$-1281578791$AuralysDesktop_app`(): (Composer?, Int?) -> Unit {
      return lambda$-1281578791;
   }

   fun `getLambda$103077672$AuralysDesktop_app`(): (ColumnScope?, Composer?, Int?) -> Unit {
      return lambda$103077672;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = -921238880, startOffset = 11062, endOffset = 11085)
   @JvmStatic
   fun `lambda__921238880$lambda$0`(d: Function0, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "CN(d)208@11069L14:SettingsScreen.kt#31dvcs");
      var `$dirty`: Int = `$changed`;
      if ((`$changed` and 6) == 0) {
         `$dirty` = `$changed` or (if (`$composer`.changedInstance(d)) 4 else 2);
      }

      if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -921238880, `$dirty`, -1, "com.auralys.desktop.ComposableSingletons$SettingsScreenKt.lambda$-921238880.<anonymous> (SettingsScreen.kt:208)"
            );
         }

         PlayerDialogsKt.SoundDialog(d, `$composer`, 14 and `$dirty`);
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
   @FunctionKeyMeta(key = 654231497, startOffset = 11350, endOffset = 11377)
   @JvmStatic
   fun `lambda_654231497$lambda$0`(d: Function0, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "CN(d)214@11357L18:SettingsScreen.kt#31dvcs");
      var `$dirty`: Int = `$changed`;
      if ((`$changed` and 6) == 0) {
         `$dirty` = `$changed` or (if (`$composer`.changedInstance(d)) 4 else 2);
      }

      if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               654231497, `$dirty`, -1, "com.auralys.desktop.ComposableSingletons$SettingsScreenKt.lambda$654231497.<anonymous> (SettingsScreen.kt:214)"
            );
         }

         PlayerDialogsKt.EqualizerDialog(d, `$composer`, 14 and `$dirty`);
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
   @FunctionKeyMeta(key = -1589177588, startOffset = 11492, endOffset = 11515)
   @JvmStatic
   fun `lambda__1589177588$lambda$0`(d: Function0, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "CN(d)217@11499L14:SettingsScreen.kt#31dvcs");
      var `$dirty`: Int = `$changed`;
      if ((`$changed` and 6) == 0) {
         `$dirty` = `$changed` or (if (`$composer`.changedInstance(d)) 4 else 2);
      }

      if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1589177588, `$dirty`, -1, "com.auralys.desktop.ComposableSingletons$SettingsScreenKt.lambda$-1589177588.<anonymous> (SettingsScreen.kt:217)"
            );
         }

         PlayerDialogsKt.SleepDialog(d, `$composer`, 14 and `$dirty`);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `lambda_166120035$lambda$0$0$0`(): Unit {
      Overlay.INSTANCE.showDialog(lambda$-1589177588);
      return Unit.INSTANCE;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = 166120035, startOffset = 11456, endOffset = 11520)
   @JvmStatic
   fun `lambda_166120035$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C217@11471L46,217@11458L60:SettingsScreen.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               166120035, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$SettingsScreenKt.lambda$166120035.<anonymous> (SettingsScreen.kt:217)"
            );
         }

         var var10000: java.lang.String = "Atur";
         ComposerKt.sourceInformationMarkerStart(`$composer`, 727564209, "CC(remember):SettingsScreen.kt#9igjgp");
         val `it$iv`: Any = `$composer`.rememberedValue();
         var var11: Any;
         if (`it$iv` === Composer.Companion.getEmpty()) {
            var11 = ComposableSingletons$SettingsScreenKt::lambda_166120035$lambda$0$0$0;
            var10000 = "Atur";
            `$composer`.updateRememberedValue(var11);
            var11 = var11;
         } else {
            var11 = `it$iv`;
         }

         val var2: Function0 = var11 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Pill(var10000, var2, null, null, false, false, false, `$composer`, 54, 124);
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
   @FunctionKeyMeta(key = -1654412248, startOffset = 12430, endOffset = 12451)
   @JvmStatic
   fun `lambda__1654412248$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C236@12432L17:SettingsScreen.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1654412248, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$SettingsScreenKt.lambda$-1654412248.<anonymous> (SettingsScreen.kt:236)"
            );
         }

         SettingsScreenKt.Value("Otomatis", `$composer`, 6);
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
   @FunctionKeyMeta(key = 1382279650, startOffset = 12152, endOffset = 12457)
   @JvmStatic
   fun ColumnScope.`lambda_1382279650$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C232@12162L289:SettingsScreen.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1382279650, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$SettingsScreenKt.lambda$1382279650.<anonymous> (SettingsScreen.kt:232)"
            );
         }

         SettingsScreenKt.SettingRow(
            "Lirik berjalan",
            "Dicari ke BetterLyrics, LyricsPlus, LrcLib, Unison, dan KuGou sekaligus, lalu cadangan lirik biasa dari YouTube Music. Yang dikirim hanya judul, nama artis, dan lama lagu.",
            false,
            lambda$-1654412248,
            `$composer`,
            3510,
            0
         );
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
   @FunctionKeyMeta(key = -1167121260, startOffset = 16988, endOffset = 17084)
   @JvmStatic
   fun `lambda__1167121260$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C316@16990L92:SettingsScreen.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1167121260, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$SettingsScreenKt.lambda$-1167121260.<anonymous> (SettingsScreen.kt:316)"
            );
         }

         val var10000: Int = Store.INSTANCE.getDownloads().size();
         val var2: java.lang.Iterable = Store.INSTANCE.getDownloads() as java.lang.Iterable;
         var var3: Long = 0L;

         for (Object var6 : var2) {
            var3 += (var6 as DownloadEntry).getBytes();
         }

         SettingsScreenKt.Value("$var10000 lagu • ${var3 / (long)1048576} MB", `$composer`, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `lambda__484088002$lambda$0$0$0$0`(`$dismiss`: Function0): Unit {
      Store.INSTANCE.clearHistory();
      Toasts.show$default(Toasts.INSTANCE, "Riwayat dihapus", false, null, null, 14, null);
      `$dismiss`.invoke();
      return Unit.INSTANCE;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = 777997735, startOffset = 17773, endOffset = 17965)
   @JvmStatic
   fun `lambda__484088002$lambda$0$0`(`$dismiss`: Function0, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C331@17799L22,332@17860L67,332@17846L97:SettingsScreen.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               777997735,
               `$changed`,
               -1,
               "com.auralys.desktop.ComposableSingletons$SettingsScreenKt.lambda$-484088002.<anonymous>.<anonymous> (SettingsScreen.kt:331)"
            );
         }

         WidgetsKt.Pill("Batal", `$dismiss`, null, null, false, false, false, `$composer`, 6, 124);
         var var10000: java.lang.String = "Hapus";
         ComposerKt.sourceInformationMarkerStart(`$composer`, 331516682, "CC(remember):SettingsScreen.kt#9igjgp");
         val `invalid$iv`: Boolean = `$composer`.changed(`$dismiss`);
         val `it$iv`: Any = `$composer`.rememberedValue();
         var var12: Any;
         if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
            var12 = `it$iv`;
         } else {
            var12 = ComposableSingletons$SettingsScreenKt::lambda__484088002$lambda$0$0$0$0;
            var10000 = "Hapus";
            `$composer`.updateRememberedValue(var12);
            var12 = var12;
         }

         val var3: Function0 = var12 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Pill(var10000, var3, null, null, false, false, true, `$composer`, 1572870, 60);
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
   @FunctionKeyMeta(key = -484088002, startOffset = 17630, endOffset = 17983)
   @JvmStatic
   fun `lambda__484088002$lambda$0`(dismiss: Function0, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "CN(dismiss)330@17773L192,330@17663L302:SettingsScreen.kt#31dvcs");
      var `$dirty`: Int = `$changed`;
      if ((`$changed` and 6) == 0) {
         `$dirty` = `$changed` or (if (`$composer`.changedInstance(dismiss)) 4 else 2);
      }

      if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -484088002, `$dirty`, -1, "com.auralys.desktop.ComposableSingletons$SettingsScreenKt.lambda$-484088002.<anonymous> (SettingsScreen.kt:330)"
            );
         }

         OverlayKt.DialogFrame(
            "Hapus semua riwayat?",
            "Terakhir diputar dan Statistik akan kosong. Ini tidak bisa dibatalkan.",
            null,
            ComposableLambdaKt.rememberComposableLambda(777997735, true, ComposableSingletons$SettingsScreenKt::lambda__484088002$lambda$0$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
            `$composer`,
            3126,
            4
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `lambda__1993488569$lambda$0$0$0`(): Unit {
      Overlay.INSTANCE.showDialog(lambda$-484088002);
      return Unit.INSTANCE;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = -1993488569, startOffset = 17565, endOffset = 18023)
   @JvmStatic
   fun `lambda__1993488569$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C328@17593L404,328@17579L434:SettingsScreen.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1993488569, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$SettingsScreenKt.lambda$-1993488569.<anonymous> (SettingsScreen.kt:328)"
            );
         }

         var var10000: java.lang.String = "Hapus";
         ComposerKt.sourceInformationMarkerStart(`$composer`, -187099493, "CC(remember):SettingsScreen.kt#9igjgp");
         val `it$iv`: Any = `$composer`.rememberedValue();
         var var11: Any;
         if (`it$iv` === Composer.Companion.getEmpty()) {
            var11 = ComposableSingletons$SettingsScreenKt::lambda__1993488569$lambda$0$0$0;
            var10000 = "Hapus";
            `$composer`.updateRememberedValue(var11);
            var11 = var11;
         } else {
            var11 = `it$iv`;
         }

         val var2: Function0 = var11 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Pill(var10000, var2, null, null, false, false, true, `$composer`, 1572918, 60);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `lambda_25134819$lambda$0$0$0`(): Unit {
      SyncDialogKt.openSyncDialog();
      return Unit.INSTANCE;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = 25134819, startOffset = 18746, endOffset = 18833)
   @JvmStatic
   fun `lambda_25134819$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C352@18777L45,352@18760L63:SettingsScreen.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               25134819, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$SettingsScreenKt.lambda$25134819.<anonymous> (SettingsScreen.kt:352)"
            );
         }

         var var10000: java.lang.String = "Sinkron…";
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1615241680, "CC(remember):SettingsScreen.kt#9igjgp");
         val `it$iv`: Any = `$composer`.rememberedValue();
         var var11: Any;
         if (`it$iv` === Composer.Companion.getEmpty()) {
            var11 = ComposableSingletons$SettingsScreenKt::lambda_25134819$lambda$0$0$0;
            var10000 = "Sinkron…";
            `$composer`.updateRememberedValue(var11);
            var11 = var11;
         } else {
            var11 = `it$iv`;
         }

         val var2: Function0 = var11 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Pill(var10000, var2, null, null, false, false, false, `$composer`, 54, 124);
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
   @FunctionKeyMeta(key = -150476003, startOffset = 18578, endOffset = 18839)
   @JvmStatic
   fun ColumnScope.`lambda__150476003$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C351@18588L245:SettingsScreen.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -150476003, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$SettingsScreenKt.lambda$-150476003.<anonymous> (SettingsScreen.kt:351)"
            );
         }

         SettingsScreenKt.SettingRow(
            "Sinkron dengan HP",
            "Samakan playlist, lagu disukai, pustaka, riwayat putar, dan pencarian dengan Auralys di HP lewat kode QR.",
            false,
            lambda$25134819,
            `$composer`,
            3510,
            0
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `lambda__1706668332$lambda$0$0$0$0$0`(`$this_Group`: ColumnScope) {
      val var2: JFileChooser = new JFileChooser();
      var2.setSelectedFile(new File("auralys-cadangan-${LocalDate.now()}.json"));
      var2.setDialogTitle("Simpan cadangan");
      val chooser: JFileChooser = var2;
      if (var2.showSaveDialog(null) == 0) {
         var it: Unit;
         try {
            val var10000: Store = Store.INSTANCE;
            val var10001: File = chooser.getSelectedFile();
            var10000.exportTo(var10001);
            it = (Unit)Result.constructor-impl(Unit.INSTANCE);
         } catch (var6: java.lang.Throwable) {
            it = (Unit)Result.constructor-impl(ResultKt.createFailure(var6));
         }

         if (Result.isSuccess-impl(it)) {
            it = it;
            Toasts.show$default(Toasts.INSTANCE, "Cadangan disimpan", false, null, null, 14, null);
         }

         val var12: java.lang.Throwable = Result.exceptionOrNull-impl(it);
         if (var12 != null) {
            Toasts.show$default(
               Toasts.INSTANCE,
               "Gagal menyimpan: ${StringsKt.removePrefix(Errors.INSTANCE.friendly(var12, "menyimpan"), "Gagal menyimpan: ")}",
               true,
               null,
               null,
               12,
               null
            );
         }
      }
   }

   @JvmStatic
   fun `lambda__1706668332$lambda$0$0$0$0`(`$this_Group`: ColumnScope): Unit {
      SwingUtilities.invokeLater(ComposableSingletons$SettingsScreenKt::lambda__1706668332$lambda$0$0$0$0$0);
      return Unit.INSTANCE;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = -448392934, startOffset = 18984, endOffset = 19632)
   @JvmStatic
   fun `lambda__1706668332$lambda$0$0`(`$this_Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C357@19014L607,357@18998L624:SettingsScreen.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -448392934,
               `$changed`,
               -1,
               "com.auralys.desktop.ComposableSingletons$SettingsScreenKt.lambda$-1706668332.<anonymous>.<anonymous> (SettingsScreen.kt:357)"
            );
         }

         var var10000: java.lang.String = "Ekspor…";
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1408878407, "CC(remember):SettingsScreen.kt#9igjgp");
         val `invalid$iv`: Boolean = `$composer`.changed(`$this_Group`);
         val `it$iv`: Any = `$composer`.rememberedValue();
         var var12: Any;
         if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
            var12 = `it$iv`;
         } else {
            var12 = ComposableSingletons$SettingsScreenKt::lambda__1706668332$lambda$0$0$0$0;
            var10000 = "Ekspor…";
            `$composer`.updateRememberedValue(var12);
            var12 = var12;
         }

         val var3: Function0 = var12 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Pill(var10000, var3, null, null, false, false, false, `$composer`, 6, 124);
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
   @FunctionKeyMeta(key = -21952740, startOffset = 20336, endOffset = 20390)
   @JvmStatic
   fun `lambda__1706668332$lambda$0$1$0$0$0$2$0`(`$file`: File, `$info`: Store.BackupInfo, dismiss: Function0, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "CN(dismiss)374@20349L39:SettingsScreen.kt#31dvcs");
      var `$dirty`: Int = `$changed`;
      if ((`$changed` and 6) == 0) {
         `$dirty` = `$changed` or (if (`$composer`.changedInstance(dismiss)) 4 else 2);
      }

      if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -21952740,
               `$dirty`,
               -1,
               "com.auralys.desktop.ComposableSingletons$SettingsScreenKt.lambda$-1706668332.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:374)"
            );
         }

         SettingsScreenKt.access$ImportBackupDialog(`$file`, `$info`, dismiss, `$composer`, Store.BackupInfo.$stable shl 3 or 896 and `$dirty` shl 6);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `lambda__1706668332$lambda$0$1$0$0$0`(`$this_Group`: ColumnScope) {
      val file: JFileChooser = new JFileChooser();
      file.setDialogTitle("Pilih file cadangan");
      if (file.showOpenDialog(null) == 0) {
         val var7: File = file.getSelectedFile();

         var var8: Any;
         try {
            val var10000: Store = Store.INSTANCE;
            var8 = Result.constructor-impl(var10000.peekBackup(var7));
         } catch (var6: java.lang.Throwable) {
            var8 = Result.constructor-impl(ResultKt.createFailure(var6));
         }

         if (Result.exceptionOrNull-impl(var8) == null) {
            Overlay.INSTANCE
               .showDialog(
                  ComposableLambdaKt.composableLambdaInstance(-21952740, true, ComposableSingletons$SettingsScreenKt::lambda__1706668332$lambda$0$1$0$0$0$2$0) as ((() -> Unit)?, Composer?, Int?) -> Unit
               );
         } else {
            Toasts.show$default(Toasts.INSTANCE, "File ini bukan cadangan Auralys yang bisa dibaca.", true, null, null, 12, null);
         }
      }
   }

   @JvmStatic
   fun `lambda__1706668332$lambda$0$1$0$0`(`$this_Group`: ColumnScope): Unit {
      SwingUtilities.invokeLater(ComposableSingletons$SettingsScreenKt::lambda__1706668332$lambda$0$1$0$0$0);
      return Unit.INSTANCE;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = 1153520515, startOffset = 19781, endOffset = 20608)
   @JvmStatic
   fun `lambda__1706668332$lambda$0$1`(`$this_Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C367@19810L787,367@19795L803:SettingsScreen.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1153520515,
               `$changed`,
               -1,
               "com.auralys.desktop.ComposableSingletons$SettingsScreenKt.lambda$-1706668332.<anonymous>.<anonymous> (SettingsScreen.kt:367)"
            );
         }

         var var10000: java.lang.String = "Impor…";
         ComposerKt.sourceInformationMarkerStart(`$composer`, 431654262, "CC(remember):SettingsScreen.kt#9igjgp");
         val `invalid$iv`: Boolean = `$composer`.changed(`$this_Group`);
         val `it$iv`: Any = `$composer`.rememberedValue();
         var var12: Any;
         if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
            var12 = `it$iv`;
         } else {
            var12 = ComposableSingletons$SettingsScreenKt::lambda__1706668332$lambda$0$1$0$0;
            var10000 = "Impor…";
            `$composer`.updateRememberedValue(var12);
            var12 = var12;
         }

         val var3: Function0 = var12 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Pill(var10000, var3, null, null, false, false, false, `$composer`, 6, 124);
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
   @FunctionKeyMeta(key = -1706668332, startOffset = 18867, endOffset = 20614)
   @JvmStatic
   fun ColumnScope.`lambda__1706668332$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C356@18984L648,356@18877L755,366@19781L827,366@19641L967:SettingsScreen.kt#31dvcs");
      var `$dirty`: Int = `$changed`;
      if ((`$changed` and 6) == 0) {
         `$dirty` = `$changed` or (if (`$composer`.changed(`$this$Group`)) 4 else 2);
      }

      if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1706668332, `$dirty`, -1, "com.auralys.desktop.ComposableSingletons$SettingsScreenKt.lambda$-1706668332.<anonymous> (SettingsScreen.kt:356)"
            );
         }

         SettingsScreenKt.SettingRow(
            "Ekspor",
            "Simpan playlist, lagu yang disukai, pustaka, riwayat, dan pengaturan ke satu file.",
            false,
            ComposableLambdaKt.rememberComposableLambda(-448392934, true, ComposableSingletons$SettingsScreenKt::lambda__1706668332$lambda$0$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
            `$composer`,
            3126,
            4
         );
         SettingsScreenKt.SettingRow(
            "Impor",
            "Ganti data sekarang dengan isi file cadangan. Data yang ada disimpan dulu sebagai salinan pengaman.",
            false,
            ComposableLambdaKt.rememberComposableLambda(1153520515, true, ComposableSingletons$SettingsScreenKt::lambda__1706668332$lambda$0$1, `$composer`, 54) as (Composer?, Int?) -> Unit,
            `$composer`,
            3510,
            0
         );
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
   @FunctionKeyMeta(key = -1132143527, startOffset = 21757, endOffset = 21784)
   @JvmStatic
   fun `lambda__1132143527$lambda$0`(d: Function0, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "CN(d)408@21764L18:SettingsScreen.kt#31dvcs");
      var `$dirty`: Int = `$changed`;
      if ((`$changed` and 6) == 0) {
         `$dirty` = `$changed` or (if (`$composer`.changedInstance(d)) 4 else 2);
      }

      if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1132143527, `$dirty`, -1, "com.auralys.desktop.ComposableSingletons$SettingsScreenKt.lambda$-1132143527.<anonymous> (SettingsScreen.kt:408)"
            );
         }

         ExtrasKt.ShortcutsDialog(d, `$composer`, 14 and `$dirty`);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `lambda_940026530$lambda$0$0$0`(): Unit {
      Overlay.INSTANCE.showDialog(lambda$-1132143527);
      return Unit.INSTANCE;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = 940026530, startOffset = 21720, endOffset = 21789)
   @JvmStatic
   fun `lambda_940026530$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C408@21736L50,408@21722L65:SettingsScreen.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               940026530, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$SettingsScreenKt.lambda$940026530.<anonymous> (SettingsScreen.kt:408)"
            );
         }

         var var10000: java.lang.String = "Lihat";
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1422363732, "CC(remember):SettingsScreen.kt#9igjgp");
         val `it$iv`: Any = `$composer`.rememberedValue();
         var var11: Any;
         if (`it$iv` === Composer.Companion.getEmpty()) {
            var11 = ComposableSingletons$SettingsScreenKt::lambda_940026530$lambda$0$0$0;
            var10000 = "Lihat";
            `$composer`.updateRememberedValue(var11);
            var11 = var11;
         } else {
            var11 = `it$iv`;
         }

         val var2: Function0 = var11 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Pill(var10000, var2, null, null, false, false, false, `$composer`, 54, 124);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `lambda__1281578791$lambda$0$0$0`(): Unit {
      SettingsScreenKt.access$openFolder(Store.INSTANCE.getDir());
      return Unit.INSTANCE;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = -1281578791, startOffset = 21997, endOffset = 22040)
   @JvmStatic
   fun `lambda__1281578791$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C410@22012L25,410@21999L39:SettingsScreen.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1281578791, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$SettingsScreenKt.lambda$-1281578791.<anonymous> (SettingsScreen.kt:410)"
            );
         }

         var var10000: java.lang.String = "Buka";
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1058396306, "CC(remember):SettingsScreen.kt#9igjgp");
         val `it$iv`: Any = `$composer`.rememberedValue();
         var var11: Any;
         if (`it$iv` === Composer.Companion.getEmpty()) {
            var11 = ComposableSingletons$SettingsScreenKt::lambda__1281578791$lambda$0$0$0;
            var10000 = "Buka";
            `$composer`.updateRememberedValue(var11);
            var11 = var11;
         } else {
            var11 = `it$iv`;
         }

         val var2: Function0 = var11 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Pill(var10000, var2, null, null, false, false, false, `$composer`, 54, 124);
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
   @FunctionKeyMeta(key = 103077672, startOffset = 21678, endOffset = 22046)
   @JvmStatic
   fun ColumnScope.`lambda_103077672$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C408@21688L101,410@21938L102:SettingsScreen.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               103077672, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$SettingsScreenKt.lambda$103077672.<anonymous> (SettingsScreen.kt:408)"
            );
         }

         SettingsScreenKt.SettingRow("Pintasan keyboard", null, false, lambda$940026530, `$composer`, 3078, 6);
         SettingsScreenKt.SettingRow("Folder data", Store.INSTANCE.getDir().getPath(), false, lambda$-1281578791, `$composer`, 3462, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }
}
