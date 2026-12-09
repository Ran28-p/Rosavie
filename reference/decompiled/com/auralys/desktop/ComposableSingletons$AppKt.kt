package com.auralys.desktop

import androidx.compose.foundation.ImageKt
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingKt
import androidx.compose.foundation.layout.RowKt
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.RowScopeInstance
import androidx.compose.foundation.layout.SizeKt
import androidx.compose.foundation.layout.SpacerKt
import androidx.compose.material3.TextKt
import androidx.compose.runtime.Applier
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.ComposablesKt
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.CompositionLocalMap
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Alignment
import androidx.compose.ui.ComposedModifierKt
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment.Vertical
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.res.PainterResources_desktopKt
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnitKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nApp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 App.kt\ncom/auralys/desktop/ComposableSingletons$AppKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,613:1\n1047#2,6:614\n1047#2,6:620\n118#3:626\n118#3:659\n118#3:660\n99#4:627\n96#4,9:628\n106#4:664\n81#5,6:637\n88#5,6:652\n96#5:663\n402#6,9:643\n411#6:658\n412#6,2:661\n*S KotlinDebug\n*F\n+ 1 App.kt\ncom/auralys/desktop/ComposableSingletons$AppKt\n*L\n318#1:614,6\n313#1:620,6\n353#1:626\n354#1:659\n355#1:660\n353#1:627\n353#1:628,9\n353#1:664\n353#1:637,6\n353#1:652,6\n353#1:663\n353#1:643,9\n353#1:658\n353#1:661,2\n*E\n"])
internal class `ComposableSingletons$AppKt` {
   @JvmStatic
   public ComposableSingletons$AppKt INSTANCE = new ComposableSingletons$AppKt();
   @JvmStatic
   private Function3<Function0<Unit>, Composer, Integer, Unit> lambda$449475289 = ComposableLambdaKt.composableLambdaInstance(
      449475289, false, ComposableSingletons$AppKt::lambda_449475289$lambda$0
   ) as ((() -> Unit)?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function2<Composer, Integer, Unit> lambda$-2266261 = ComposableLambdaKt.composableLambdaInstance(
      -2266261, false, ComposableSingletons$AppKt::lambda__2266261$lambda$0
   ) as (Composer?, Int?) -> Unit;
   @JvmStatic
   private Function2<Composer, Integer, Unit> lambda$-414525126 = ComposableLambdaKt.composableLambdaInstance(
      -414525126, false, ComposableSingletons$AppKt::lambda__414525126$lambda$0
   ) as (Composer?, Int?) -> Unit;
   @JvmStatic
   private Function3<Function0<Unit>, Composer, Integer, Unit> lambda$-744324597 = ComposableLambdaKt.composableLambdaInstance(
      -744324597, false, ComposableSingletons$AppKt::lambda__744324597$lambda$0
   ) as ((() -> Unit)?, Composer?, Int?) -> Unit;

   fun `getLambda$449475289$AuralysDesktop_app`(): ((() -> Unit)?, Composer?, Int?) -> Unit {
      return lambda$449475289;
   }

   fun `getLambda$-2266261$AuralysDesktop_app`(): (Composer?, Int?) -> Unit {
      return lambda$-2266261;
   }

   fun `getLambda$-414525126$AuralysDesktop_app`(): (Composer?, Int?) -> Unit {
      return lambda$-414525126;
   }

   fun `getLambda$-744324597$AuralysDesktop_app`(): ((() -> Unit)?, Composer?, Int?) -> Unit {
      return lambda$-744324597;
   }

   @JvmStatic
   fun `lambda_449475289$lambda$0$0$0$0`(`$dismiss`: Function0): Unit {
      Store.INSTANCE.clearHistory();
      Toasts.show$default(Toasts.INSTANCE, "Riwayat dihapus", false, null, null, 14, null);
      `$dismiss`.invoke();
      return Unit.INSTANCE;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = 111099088, startOffset = 18603, endOffset = 18831)
   @JvmStatic
   fun `lambda_449475289$lambda$0$0`(`$dismiss`: Function0, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C316@18641L22,317@18714L67,317@18700L97:App.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               111099088, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$AppKt.lambda$449475289.<anonymous>.<anonymous> (App.kt:316)"
            );
         }

         WidgetsKt.Pill("Batal", `$dismiss`, null, null, false, false, false, `$composer`, 6, 124);
         var var10000: java.lang.String = "Hapus";
         ComposerKt.sourceInformationMarkerStart(`$composer`, -607955213, "CC(remember):App.kt#9igjgp");
         val `invalid$iv`: Boolean = `$composer`.changed(`$dismiss`);
         val `it$iv`: Any = `$composer`.rememberedValue();
         var var12: Any;
         if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
            var12 = `it$iv`;
         } else {
            var12 = ComposableSingletons$AppKt::lambda_449475289$lambda$0$0$0$0;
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
   @FunctionKeyMeta(key = 449475289, startOffset = 18448, endOffset = 18861)
   @JvmStatic
   fun `lambda_449475289$lambda$0`(dismiss: Function0, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "CN(dismiss)315@18603L228,315@18493L338:App.kt#31dvcs");
      var `$dirty`: Int = `$changed`;
      if ((`$changed` and 6) == 0) {
         `$dirty` = `$changed` or (if (`$composer`.changedInstance(dismiss)) 4 else 2);
      }

      if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(449475289, `$dirty`, -1, "com.auralys.desktop.ComposableSingletons$AppKt.lambda$449475289.<anonymous> (App.kt:315)");
         }

         OverlayKt.DialogFrame(
            "Hapus semua riwayat?",
            "Terakhir diputar dan Statistik akan kosong. Ini tidak bisa dibatalkan.",
            null,
            ComposableLambdaKt.rememberComposableLambda(111099088, true, ComposableSingletons$AppKt::lambda_449475289$lambda$0$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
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
   fun `lambda__2266261$lambda$0$0$0`(): Unit {
      Overlay.INSTANCE.showDialog(lambda$449475289);
      return Unit.INSTANCE;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = -2266261, startOffset = 18171, endOffset = 18943)
   @JvmStatic
   fun `lambda__2266261$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C:App.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2266261, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$AppKt.lambda$-2266261.<anonymous> (App.kt:311)");
         }

         if (!(Store.INSTANCE.getEvents() as java.util.Collection).isEmpty()) {
            `$composer`.startReplaceGroup(1205369594);
            ComposerKt.sourceInformation(`$composer`, "312@18272L615,312@18250L653");
            var var10000: java.lang.String = "Hapus riwayat";
            ComposerKt.sourceInformationMarkerStart(`$composer`, 2117094322, "CC(remember):App.kt#9igjgp");
            val `it$iv`: Any = `$composer`.rememberedValue();
            var var11: Any;
            if (`it$iv` === Composer.Companion.getEmpty()) {
               var11 = ComposableSingletons$AppKt::lambda__2266261$lambda$0$0$0;
               var10000 = "Hapus riwayat";
               `$composer`.updateRememberedValue(var11);
               var11 = var11;
            } else {
               var11 = `it$iv`;
            }

            val var2: Function0 = var11 as Function0;
            ComposerKt.sourceInformationMarkerEnd(`$composer`);
            WidgetsKt.Pill(var10000, var2, null, null, false, false, true, `$composer`, 1572918, 60);
            `$composer`.endReplaceGroup();
         } else {
            `$composer`.startReplaceGroup(1206043255);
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

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = -414525126, startOffset = 20212, endOffset = 20616)
   @JvmStatic
   fun `lambda__414525126$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C352@20226L380:App.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-414525126, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$AppKt.lambda$-414525126.<anonymous> (App.kt:352)");
         }

         val var36: Modifier = PaddingKt.padding-qDBjuR0$default(
            SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)22), 0.0F, 0.0F, 0.0F, 14, null
         );
         val `verticalAlignment$iv`: Vertical = Alignment.Companion.getCenterVertically();
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(
            Arrangement.INSTANCE.getStart(), `verticalAlignment$iv`, `$composer`, 14 and 390 shr 3 or 112 and 390 shr 3
         );
         val `$changed$iv$iv`: Int = 112 and 390 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var36);
         val `factory$iv$iv$iv`: Function0 = ComposeUiNode.Companion.getConstructor();
         val `$changed$iv$iv$iv`: Int = 6 or 896 and `$changed$iv$iv` shl 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
         if (`$composer`.getApplier() !is Applier) {
            ComposablesKt.invalidApplier();
         }

         `$composer`.startReusableNode();
         if (`$composer`.getInserting()) {
            `$composer`.createNode(`factory$iv$iv$iv`);
         } else {
            `$composer`.useNode();
         }

         val `$this$Layout_u24lambda_u240$iv$iv`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `measurePolicy$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
         val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         val `$changedx`: Int = 6 or 112 and 390 shr 6;
         val `$this$lambda__414525126_u24lambda_u240_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 2035685076, "C353@20349L27,353@20343L67,354@20427L29,355@20473L119:App.kt#31dvcs");
         ImageKt.Image(
            PainterResources_desktopKt.painterResource("logo.png", `$composer`, 6),
            "Auralys",
            SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)28)),
            null,
            null,
            0.0F,
            null,
            `$composer`,
            432 or Painter.$stable,
            120
         );
         SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)10)), `$composer`, 6);
         TextKt.Text-Nvy7gAk(
            "Auralys",
            null,
            0L,
            null,
            0L,
            null,
            null,
            null,
            0L,
            null,
            null,
            0L,
            0,
            false,
            0,
            0,
            null,
            TextStyle.copy-p1EtxEg$default(
               T.INSTANCE.getSection(),
               0L,
               TextUnitKt.getSp(18),
               FontWeight.Companion.getExtraBold(),
               null,
               null,
               null,
               null,
               TextUnitKt.getSp(-0.2),
               null,
               null,
               null,
               0L,
               null,
               null,
               null,
               0,
               0,
               0L,
               null,
               null,
               null,
               0,
               0,
               null,
               16777081,
               null
            ),
            `$composer`,
            6,
            0,
            131070
         );
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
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
   @FunctionKeyMeta(key = -744324597, startOffset = 29184, endOffset = 29207)
   @JvmStatic
   fun `lambda__744324597$lambda$0`(d: Function0, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "CN(d)499@29191L14:App.kt#31dvcs");
      var `$dirty`: Int = `$changed`;
      if ((`$changed` and 6) == 0) {
         `$dirty` = `$changed` or (if (`$composer`.changedInstance(d)) 4 else 2);
      }

      if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-744324597, `$dirty`, -1, "com.auralys.desktop.ComposableSingletons$AppKt.lambda$-744324597.<anonymous> (App.kt:499)");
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
}
