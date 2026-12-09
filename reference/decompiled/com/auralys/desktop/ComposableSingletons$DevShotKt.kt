package com.auralys.desktop

import androidx.compose.foundation.BackgroundKt
import androidx.compose.foundation.layout.BoxKt
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxScopeInstance
import androidx.compose.foundation.layout.SizeKt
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
import androidx.compose.ui.graphics.ColorKt
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.node.ComposeUiNode
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nDevShot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DevShot.kt\ncom/auralys/desktop/ComposableSingletons$DevShotKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,225:1\n70#2:226\n67#2,9:227\n77#2:267\n81#3,6:236\n88#3,6:251\n96#3:266\n402#4,9:242\n411#4:257\n412#4,2:264\n1047#5,6:258\n*S KotlinDebug\n*F\n+ 1 DevShot.kt\ncom/auralys/desktop/ComposableSingletons$DevShotKt\n*L\n54#1:226\n54#1:227,9\n54#1:267\n54#1:236,6\n54#1:251,6\n54#1:266\n54#1:242,9\n54#1:257\n54#1:264,2\n54#1:258,6\n*E\n"])
internal class `ComposableSingletons$DevShotKt` {
   @JvmStatic
   public ComposableSingletons$DevShotKt INSTANCE = new ComposableSingletons$DevShotKt();
   @JvmStatic
   private Function2<Composer, Integer, Unit> lambda$2115548413 = ComposableLambdaKt.composableLambdaInstance(
      2115548413, false, ComposableSingletons$DevShotKt::lambda_2115548413$lambda$0
   ) as (Composer?, Int?) -> Unit;

   fun `getLambda$2115548413$AuralysDesktop_app`(): (Composer?, Int?) -> Unit {
      return lambda$2115548413;
   }

   @JvmStatic
   fun `lambda_2115548413$lambda$0$0$0$0`(): Unit {
      return Unit.INSTANCE;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = 2115548413, startOffset = 2623, endOffset = 2828)
   @JvmStatic
   fun `lambda_2115548413$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C53@2676L138:DevShot.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               2115548413, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$DevShotKt.lambda$2115548413.<anonymous> (DevShot.kt:53)"
            );
         }

         val `modifier$iv`: Modifier = BackgroundKt.background-bw27NRU$default(
            SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null), ColorKt.Color(4286555849L), null, 2, null
         );
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         val `measurePolicy$iv`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
         val `$changed$iv$iv`: Int = 112 and 6 shl 3;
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
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         val `$changedx`: Int = 6 or 112 and 6 shr 6;
         val `$this$lambda_2115548413_u24lambda_u240_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1882540251, "C53@2808L3,53@2785L27:DevShot.kt#31dvcs");
         var var10000: Any = null;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1169105050, "CC(remember):DevShot.kt#9igjgp");
         val `it$iv`: Any = `$composer`.rememberedValue();
         var var39: Any;
         if (`it$iv` === Composer.Companion.getEmpty()) {
            var39 = ComposableSingletons$DevShotKt::lambda_2115548413$lambda$0$0$0$0;
            var10000 = null;
            `$composer`.updateRememberedValue(var39);
            var39 = var39;
         } else {
            var39 = `it$iv`;
         }

         val var37: Function0 = var39 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         SplashKt.SplashContent((Function0<Unit>)var10000, var37, false, `$composer`, 48, 5);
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
}
