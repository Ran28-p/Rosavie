package com.auralys.desktop

import androidx.compose.foundation.layout.BoxKt
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxScopeInstance
import androidx.compose.runtime.Applier
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableInferredTarget
import androidx.compose.runtime.ComposablesKt
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.CompositionLocalMap
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.Alignment
import androidx.compose.ui.ComposedModifierKt
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.node.ComposeUiNode
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nWidgets.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Widgets.kt\ncom/auralys/desktop/NoWindowHost\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,634:1\n70#2:635\n67#2,9:636\n77#2:670\n81#3,6:645\n88#3,6:660\n96#3:669\n402#4,9:651\n411#4,3:666\n*S KotlinDebug\n*F\n+ 1 Widgets.kt\ncom/auralys/desktop/NoWindowHost\n*L\n119#1:635\n119#1:636,9\n119#1:670\n119#1:645,6\n119#1:660,6\n119#1:669\n119#1:651,9\n119#1:666,3\n*E\n"])
public object NoWindowHost : WindowHost {
   public open val maximized: Boolean

   public override fun close() {
   }

   public override fun minimize() {
   }

   public override fun toggleMaximize() {
   }

   @Composable
   @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
   @FunctionKeyMeta(key = 1235664797, startOffset = 4890, endOffset = 4985)
   public override fun DragArea(modifier: Modifier, content: () -> Unit) {
      `$composer` = `$composer`.startRestartGroup(1235664797);
      ComposerKt.sourceInformation(`$composer`, "C(DragArea)N(modifier,content)118@4958L27:Widgets.kt#31dvcs");
      var `$dirty`: Int = `$changed`;
      if ((`$changed` and 6) == 0) {
         `$dirty` = `$changed` or (if (`$composer`.changed(modifier)) 4 else 2);
      }

      if ((`$changed` and 48) == 0) {
         `$dirty` |= if (`$composer`.changedInstance(content)) 32 else 16;
      }

      if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1235664797, `$dirty`, -1, "com.auralys.desktop.NoWindowHost.DragArea (Widgets.kt:118)");
         }

         val `$changed$iv`: Int = 14 and `$dirty`;
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         val `measurePolicy$iv`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
         val `$changed$iv$iv`: Int = 112 and `$changed$iv` shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, modifier);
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
         val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         val `$changedx`: Int = 6 or 112 and `$changed$iv` shr 6;
         val `$this$DragArea_u24lambda_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -66211497, "C118@4974L9:Widgets.kt#31dvcs");
         content.invoke(`$composer`, 14 and `$dirty` shr 3);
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

      val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(NoWindowHost::DragArea$lambda$1);
      }
   }

   @JvmStatic
   fun `DragArea$lambda$1`(`$tmp0_rcvr`: NoWindowHost, `$modifier`: Modifier, `$content`: Function2, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
      `$tmp0_rcvr`.DragArea(`$modifier`, `$content`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
      return Unit.INSTANCE;
   }
}
