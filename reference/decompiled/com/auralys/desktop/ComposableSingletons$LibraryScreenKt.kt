package com.auralys.desktop

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.RowKt
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.RowScopeInstance
import androidx.compose.foundation.layout.Arrangement.Horizontal
import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.material.icons.Icons.Rounded
import androidx.compose.material.icons.rounded.AddKt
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
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.unit.Dp
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.functions.Function4
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nLibraryScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LibraryScreen.kt\ncom/auralys/desktop/ComposableSingletons$LibraryScreenKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,137:1\n118#2:138\n99#3:139\n95#3,10:140\n106#3:187\n81#4,6:150\n88#4,6:165\n96#4:186\n402#5,9:156\n411#5:171\n412#5,2:184\n1047#6,6:172\n1047#6,6:178\n*S KotlinDebug\n*F\n+ 1 LibraryScreen.kt\ncom/auralys/desktop/ComposableSingletons$LibraryScreenKt\n*L\n48#1:138\n48#1:139\n48#1:140,10\n48#1:187\n48#1:150,6\n48#1:165,6\n48#1:186\n48#1:156,9\n48#1:171\n48#1:184,2\n49#1:172,6\n50#1:178,6\n*E\n"])
internal class `ComposableSingletons$LibraryScreenKt` {
   @JvmStatic
   public ComposableSingletons$LibraryScreenKt INSTANCE = new ComposableSingletons$LibraryScreenKt();
   @JvmStatic
   private Function3<Function0<Unit>, Composer, Integer, Unit> lambda$-450502561 = ComposableLambdaKt.composableLambdaInstance(
      -450502561, false, ComposableSingletons$LibraryScreenKt::lambda__450502561$lambda$0
   ) as ((() -> Unit)?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function3<Function0<Unit>, Composer, Integer, Unit> lambda$-414390186 = ComposableLambdaKt.composableLambdaInstance(
      -414390186, false, ComposableSingletons$LibraryScreenKt::lambda__414390186$lambda$0
   ) as ((() -> Unit)?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function2<Composer, Integer, Unit> lambda$-1533214780 = ComposableLambdaKt.composableLambdaInstance(
      -1533214780, false, ComposableSingletons$LibraryScreenKt::lambda__1533214780$lambda$0
   ) as (Composer?, Int?) -> Unit;
   @JvmStatic
   private Function4<LazyItemScope, Integer, Composer, Integer, Unit> lambda$-672385507 = ComposableLambdaKt.composableLambdaInstance(
      -672385507, false, ComposableSingletons$LibraryScreenKt::lambda__672385507$lambda$0
   ) as (LazyItemScope?, Int?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function3<LazyItemScope, Composer, Integer, Unit> lambda$-305252739 = ComposableLambdaKt.composableLambdaInstance(
      -305252739, false, ComposableSingletons$LibraryScreenKt::lambda__305252739$lambda$0
   ) as (LazyItemScope?, Composer?, Int?) -> Unit;

   fun `getLambda$-450502561$AuralysDesktop_app`(): ((() -> Unit)?, Composer?, Int?) -> Unit {
      return lambda$-450502561;
   }

   fun `getLambda$-414390186$AuralysDesktop_app`(): ((() -> Unit)?, Composer?, Int?) -> Unit {
      return lambda$-414390186;
   }

   fun `getLambda$-1533214780$AuralysDesktop_app`(): (Composer?, Int?) -> Unit {
      return lambda$-1533214780;
   }

   fun `getLambda$-672385507$AuralysDesktop_app`(): (LazyItemScope?, Int?, Composer?, Int?) -> Unit {
      return lambda$-672385507;
   }

   fun `getLambda$-305252739$AuralysDesktop_app`(): (LazyItemScope?, Composer?, Int?) -> Unit {
      return lambda$-305252739;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = -450502561, startOffset = 2229, endOffset = 2272)
   @JvmStatic
   fun `lambda__450502561$lambda$0`(dismiss: Function0, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "CN(dismiss)48@2242L28:LibraryScreen.kt#31dvcs");
      var `$dirty`: Int = `$changed`;
      if ((`$changed` and 6) == 0) {
         `$dirty` = `$changed` or (if (`$composer`.changedInstance(dismiss)) 4 else 2);
      }

      if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -450502561, `$dirty`, -1, "com.auralys.desktop.ComposableSingletons$LibraryScreenKt.lambda$-450502561.<anonymous> (LibraryScreen.kt:48)"
            );
         }

         ExtrasKt.SpotifyImportDialog(dismiss, `$composer`, 14 and `$dirty`);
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
   @FunctionKeyMeta(key = -414390186, startOffset = 2335, endOffset = 2382)
   @JvmStatic
   fun `lambda__414390186$lambda$0`(dismiss: Function0, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "CN(dismiss)49@2348L32:LibraryScreen.kt#31dvcs");
      var `$dirty`: Int = `$changed`;
      if ((`$changed` and 6) == 0) {
         `$dirty` = `$changed` or (if (`$composer`.changedInstance(dismiss)) 4 else 2);
      }

      if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -414390186, `$dirty`, -1, "com.auralys.desktop.ComposableSingletons$LibraryScreenKt.lambda$-414390186.<anonymous> (LibraryScreen.kt:49)"
            );
         }

         ComponentsKt.NewPlaylistDialog(null, dismiss, `$composer`, 6 or 112 and `$dirty` shl 3);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `lambda__1533214780$lambda$0$0$0$0`(): Unit {
      Overlay.INSTANCE.showDialog(lambda$-450502561);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `lambda__1533214780$lambda$0$0$1$0`(): Unit {
      Overlay.INSTANCE.showDialog(lambda$-414390186);
      return Unit.INSTANCE;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = -1533214780, startOffset = 2096, endOffset = 2450)
   @JvmStatic
   fun `lambda__1533214780$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C47@2110L330:LibraryScreen.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1533214780, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$LibraryScreenKt.lambda$-1533214780.<anonymous> (LibraryScreen.kt:47)"
            );
         }

         val var38: Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10)) as Horizontal;
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         val `modifier$iv`: Modifier = Modifier.Companion as Modifier;
         val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(var38, Alignment.Companion.getTop(), `$composer`, 14 and 48 shr 3 or 112 and 48 shr 3);
         val `$changed$iv$iv`: Int = 112 and 48 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, `modifier$iv`);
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
         val `$changedx`: Int = 6 or 112 and 48 shr 6;
         val `$this$lambda__1533214780_u24lambda_u240_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1774141130, "C48@2208L66,48@2185L90,49@2314L70,49@2292L134:LibraryScreen.kt#31dvcs");
         var var10000: java.lang.String = "Impor playlist";
         ComposerKt.sourceInformationMarkerStart(`$composer`, -2020979062, "CC(remember):LibraryScreen.kt#9igjgp");
         var `it$iv`: Any = `$composer`.rememberedValue();
         var var50: Any;
         if (`it$iv` === Composer.Companion.getEmpty()) {
            var50 = ComposableSingletons$LibraryScreenKt::lambda__1533214780$lambda$0$0$0$0;
            var10000 = "Impor playlist";
            `$composer`.updateRememberedValue(var50);
            var50 = var50;
         } else {
            var50 = `it$iv`;
         }

         var var37: Function0 = var50 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Pill(var10000, var37, null, null, false, false, false, `$composer`, 54, 124);
         var10000 = "Playlist baru";
         ComposerKt.sourceInformationMarkerStart(`$composer`, -2020975666, "CC(remember):LibraryScreen.kt#9igjgp");
         `it$iv` = `$composer`.rememberedValue();
         if (`it$iv` === Composer.Companion.getEmpty()) {
            var50 = ComposableSingletons$LibraryScreenKt::lambda__1533214780$lambda$0$0$1$0;
            var10000 = "Playlist baru";
            `$composer`.updateRememberedValue(var50);
            var50 = var50;
         } else {
            var50 = `it$iv`;
         }

         var37 = var50 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Pill(var10000, var37, null, AddKt.getAdd(Rounded.INSTANCE), true, false, false, `$composer`, 24630, 100);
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
   @FunctionKeyMeta(key = -672385507, startOffset = 3879, endOffset = 3899)
   @JvmStatic
   fun LazyItemScope.`lambda__672385507$lambda$0`(it: Int, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "CN(it)72@3881L16:LibraryScreen.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 129) != 128, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -672385507, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$LibraryScreenKt.lambda$-672385507.<anonymous> (LibraryScreen.kt:72)"
            );
         }

         ComponentsKt.SongListHeader(null, false, `$composer`, 0, 3);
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
   @FunctionKeyMeta(key = -305252739, startOffset = 5414, endOffset = 5496)
   @JvmStatic
   fun LazyItemScope.`lambda__305252739$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C96@5416L78:LibraryScreen.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -305252739, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$LibraryScreenKt.lambda$-305252739.<anonymous> (LibraryScreen.kt:96)"
            );
         }

         ScreensKt.Empty("Belum ada playlist buatanmu", "Tekan \"Playlist baru\" di kanan atas.", null, `$composer`, 54, 4);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }
}
