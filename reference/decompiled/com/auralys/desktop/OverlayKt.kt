
package com.auralys.desktop

import androidx.compose.animation.AnimatedVisibilityKt
import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.EnterExitTransitionKt
import androidx.compose.animation.core.AnimationSpecKt
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.foundation.BackgroundKt
import androidx.compose.foundation.ClickableKt
import androidx.compose.foundation.Indication
import androidx.compose.foundation.ScrollKt
import androidx.compose.foundation.interaction.InteractionSourceKt
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxKt
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxScopeInstance
import androidx.compose.foundation.layout.BoxWithConstraintsKt
import androidx.compose.foundation.layout.BoxWithConstraintsScope
import androidx.compose.foundation.layout.ColumnKt
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ColumnScopeInstance
import androidx.compose.foundation.layout.OffsetKt
import androidx.compose.foundation.layout.PaddingKt
import androidx.compose.foundation.layout.RowKt
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.RowScopeInstance
import androidx.compose.foundation.layout.SizeKt
import androidx.compose.foundation.layout.SpacerKt
import androidx.compose.foundation.layout.Arrangement.Horizontal
import androidx.compose.foundation.shape.RoundedCornerShapeKt
import androidx.compose.material3.IconKt
import androidx.compose.material3.TextKt
import androidx.compose.runtime.Applier
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableInferredTarget
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.ComposablesKt
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.CompositionLocal
import androidx.compose.runtime.CompositionLocalMap
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Alignment
import androidx.compose.ui.ComposedModifierKt
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment.Vertical
import androidx.compose.ui.draw.ClipKt
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.TransformOriginKt
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.platform.CompositionLocalsKt
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.math.MathKt

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1971671948, startOffset = 5711, endOffset = 9287)
public fun OverlayHost() {
   `$composer` = `$composer`.startRestartGroup(1971671948);
   ComposerKt.sourceInformation(`$composer`, "C(OverlayHost)144@5756L7,149@6000L923,149@5885L1038:Overlay.kt#31dvcs");
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1971671948, `$changed`, -1, "com.auralys.desktop.OverlayHost (Overlay.kt:143)");
      }

      val dialog: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `propagateMinConstraints$iv`: Any = `$composer`.consume(dialog);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `propagateMinConstraints$iv` as Skin;
      val var41: Function3 = Overlay.INSTANCE.getDialog();
      val menu: MenuSpec = Overlay.INSTANCE.getMenu();
      AnimatedVisibilityKt.AnimatedVisibility(
         var41 != null,
         null,
         EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(260, 0, null, 6, null) as FiniteAnimationSpec, 0.0F, 2, null),
         EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(180, 0, null, 6, null) as FiniteAnimationSpec, 0.0F, 2, null),
         null,
         ComposableLambdaKt.rememberComposableLambda(-1506188188, true, OverlayKt::OverlayHost$lambda$0, `$composer`, 54) as Function3,
         `$composer`,
         200064,
         18
      );
      if (menu != null) {
         `$composer`.startReplaceGroup(107580584);
         ComposerKt.sourceInformation(`$composer`, "172@7047L39,172@7107L23,171@6977L2302");
         val var10000: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
         ComposerKt.sourceInformationMarkerStart(`$composer`, 696207283, "CC(remember):Overlay.kt#9igjgp");
         var `$changed$iv`: Any = `$composer`.rememberedValue();
         var var59: Any;
         if (`$changed$iv` === Composer.Companion.getEmpty()) {
            var59 = InteractionSourceKt.MutableInteractionSource();
            `$composer`.updateRememberedValue(var59);
            var59 = var59;
         } else {
            var59 = `$changed$iv`;
         }

         val var42: MutableInteractionSource = var59 as MutableInteractionSource;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         var59 = var42;
         var var10002: Any = null;
         var var10003: Boolean = false;
         var var10004: Any = null;
         var var10005: Any = null;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 696209187, "CC(remember):Overlay.kt#9igjgp");
         `$changed$iv` = `$composer`.rememberedValue();
         val var10006: Any;
         if (`$changed$iv` === Composer.Companion.getEmpty()) {
            val var39: Function0 = OverlayKt::OverlayHost$lambda$2$0;
            var59 = var42;
            var10002 = null;
            var10003 = false;
            var10004 = null;
            var10005 = null;
            `$composer`.updateRememberedValue(var39);
            var10006 = var39;
         } else {
            var10006 = `$changed$iv`;
         }

         val var43: Function0 = var10006 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         val var44: Modifier = ClickableKt.clickable-O2vRcR0$default(
            var10000, (MutableInteractionSource)var59, (Indication)var10002, var10003, (java.lang.String)var10004, (Role)var10005, var43, 28, null
         );
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         val var56: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
         val `$changed$iv$iv`: Int = 112 and 0 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var44);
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
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var56, ComposeUiNode.Companion.getSetMeasurePolicy());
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
         val `$changedx`: Int = 6 or 112 and 0 shr 6;
         val `$this$OverlayHost_u24lambda_u243`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -166178923, "C174@7199L2070,174@7156L2113:Overlay.kt#31dvcs");
         BoxWithConstraintsKt.BoxWithConstraints(
            SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null),
            null,
            false,
            ComposableLambdaKt.rememberComposableLambda(679617987, true, OverlayKt::OverlayHost$lambda$3$0, `$composer`, 54) as Function3,
            `$composer`,
            3078,
            6
         );
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(109808182);
         `$composer`.endReplaceGroup();
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var58: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var58 != null) {
      var58.updateScope(OverlayKt::OverlayHost$lambda$4);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1755867086, startOffset = 9309, endOffset = 10188)
private fun MenuRow(entry: MenuEntry) {
   `$composer` = `$composer`.startRestartGroup(-1755867086);
   ComposerKt.sourceInformation(`$composer`, "C(MenuRow)N(entry)214@9366L7,215@9404L60,215@9390L95,216@9490L696:Overlay.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(entry)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1755867086, `$dirty`, -1, "com.auralys.desktop.MenuRow (Overlay.kt:213)");
      }

      val touch: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$composer$iv`: Any = `$composer`.consume(touch);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$composer$iv` as Skin;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 533880782, "CC(remember):Overlay.kt#9igjgp");
      val var53: Boolean = (`$dirty` and 14) == 4;
      val `$changed$iv`: Any = `$composer`.rememberedValue();
      val var10000: Any;
      if (!var53 && `$changed$iv` != Composer.Companion.getEmpty()) {
         var10000 = `$changed$iv`;
      } else {
         val `modifier$iv$iv`: Any = OverlayKt::MenuRow$lambda$0$0;
         `$composer`.updateRememberedValue(`modifier$iv$iv`);
         var10000 = `modifier$iv$iv`;
      }

      val `modifier$iv`: Function0 = var10000 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var44: Touch = MotionKt.rememberTouch(`modifier$iv`, false, 0.0F, 0.98F, null, `$composer`, 3072, 22);
      val var48: Modifier = PaddingKt.padding-VpY3zN4$default(
         BackgroundKt.background-bw27NRU$default(
            ClipKt.clip(
               SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)40))
                  .then(var44.getModifier()),
               RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)10)) as Shape
            ),
            if (var44.getHovered()) skin.getSelect-0d7_KjU() else Color.Companion.getTransparent-0d7_KjU(),
            null,
            2,
            null
         ),
         Dp.constructor-impl((float)10),
         0.0F,
         2,
         null
      );
      val var54: Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val var58: MeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), var54, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3);
      val `$changed$iv$iv`: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var48);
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var58, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 384 shr 6;
      val `$this$MenuRow_u24lambda_u241`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1391957248, "C230@10046L134:Overlay.kt#31dvcs");
      if (entry.getIcon() != null) {
         `$composer`.startReplaceGroup(1391975878);
         ComposerKt.sourceInformation(`$composer`, "227@9877L108,228@9998L29");
         IconKt.Icon-ww6aTOc(
            entry.getIcon(),
            null,
            SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)20)),
            if (entry.getDanger()) skin.getDanger-0d7_KjU() else skin.getText-0d7_KjU(),
            `$composer`,
            432,
            0
         );
         SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)12)), `$composer`, 6);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(1392143092);
         `$composer`.endReplaceGroup();
      }

      TextKt.Text-Nvy7gAk(
         entry.getLabel(),
         null,
         if (entry.getDanger()) skin.getDanger-0d7_KjU() else skin.getText-0d7_KjU(),
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         null,
         0L,
         TextOverflow.Companion.getEllipsis-gIe3tQ8(),
         false,
         1,
         0,
         null,
         T.INSTANCE.getNav(),
         `$composer`,
         0,
         24960,
         110586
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

   val var68: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var68 != null) {
      var68.updateScope(OverlayKt::MenuRow$lambda$2);
   }
}

@Composable
@ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
@FunctionKeyMeta(key = 1201271921, startOffset = 10299, endOffset = 10880)
public fun DialogFrame(title: String, message: String? = ..., content: () -> Unit = ..., buttons: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(1201271921);
   ComposerKt.sourceInformation(`$composer`, "C(DialogFrame)N(title,message,content,buttons)237@10453L7,238@10465L413:Overlay.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(title)) 4 else 2);
   }

   if ((var6 and 2) != 0) {
      `$dirty` |= 48;
   } else if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(message)) 32 else 16;
   }

   if ((var6 and 4) != 0) {
      `$dirty` |= 384;
   } else if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(content)) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(buttons)) 2048 else 1024;
   }

   if (`$composer`.shouldExecute((`$dirty` and 1171) != 1170, `$dirty` and 1)) {
      if ((var6 and 2) != 0) {
         message = null;
      }

      if ((var6 and 4) != 0) {
         content = ComposableSingletons$OverlayKt.INSTANCE.getLambda$-13295644$AuralysDesktop_app();
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1201271921, `$dirty`, -1, "com.auralys.desktop.DialogFrame (Overlay.kt:236)");
      }

      val `modifier$iv`: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$changed$iv`: Any = `$composer`.consume(`modifier$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$changed$iv` as Skin;
      val var69: Modifier = PaddingKt.padding-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)26));
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 6 shr 3 or 112 and 6 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 6 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var69);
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 6 shr 6;
      val `$this$DialogFrame_u24lambda_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -227632805, "C239@10507L30,241@10666L30,242@10705L9,243@10723L30,244@10762L110:Overlay.kt#31dvcs");
      TextKt.Text-Nvy7gAk(
         title,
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
         T.INSTANCE.getSection(),
         `$composer`,
         14 and `$dirty`,
         0,
         131070
      );
      if (message != null) {
         `$composer`.startReplaceGroup(-227581811);
         ComposerKt.sourceInformation(`$composer`, "240@10567L90");
         TextKt.Text-Nvy7gAk(
            message,
            PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)8), 0.0F, 0.0F, 13, null),
            skin.getMuted-0d7_KjU(),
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
            T.INSTANCE.getBody(),
            `$composer`,
            48 or 14 and `$dirty` shr 3,
            0,
            131064
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-227495321);
         `$composer`.endReplaceGroup();
      }

      SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)16)), `$composer`, 6);
      content.invoke(`$composer`, 14 and `$dirty` shr 6);
      SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)22)), `$composer`, 6);
      val var74: Modifier = SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      val var78: Horizontal = Arrangement.INSTANCE.spacedBy-D5KLDUw(Dp.constructor-impl((float)10), Alignment.Companion.getEnd());
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = RowKt.rowMeasurePolicy(var78, Alignment.Companion.getTop(), `$composer`, 14 and 54 shr 3 or 112 and 54 shr 3);
      val `$changed$iv$ivx`: Int = 112 and 54 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var74);
      val `factory$iv$iv$ivx`: Function0 = ComposeUiNode.Companion.getConstructor();
      val `$changed$iv$iv$ivx`: Int = 6 or 896 and `$changed$iv$ivx` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$ivx`);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$ivx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivxx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedxx`: Int = 6 or 112 and 54 shr 6;
      val `$this$DialogFrame_u24lambda_u240_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 668856227, "C244@10861L9:Overlay.kt#31dvcs");
      buttons.invoke(`$composer`, 14 and `$dirty` shr 9);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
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

   val var85: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var85 != null) {
      var85.updateScope(OverlayKt::DialogFrame$lambda$1);
   }
}

fun `OverlayHost$lambda$0$1$0`(): Unit {
   Overlay.INSTANCE.dismissByUser();
   return Unit.INSTANCE;
}

fun `OverlayHost$lambda$0$2$0$1$0`(): Unit {
   return Unit.INSTANCE;
}

fun `OverlayHost$lambda$0$2$0$2$0$0`(): Unit {
   Overlay.INSTANCE.closeDialog();
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1508216898, startOffset = 6478, endOffset = 6907)
fun `OverlayHost$lambda$0$2$0`(`$content`: Function3, `$this$AnimatedVisibility`: AnimatedVisibilityScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C160@6616L45,161@6717L39,161@6777L2,157@6496L397:Overlay.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1508216898, `$changed`, -1, "com.auralys.desktop.OverlayHost.<anonymous>.<anonymous>.<anonymous> (Overlay.kt:157)");
      }

      val var68: Modifier = SurfacesKt.surface(
         SizeKt.widthIn-VpY3zN4(Modifier.Companion as Modifier, Dp.constructor-impl((float)340), Dp.constructor-impl((float)560)),
         Surf.Menu,
         RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)28)) as Shape,
         false,
         false,
         `$composer`,
         54,
         12
      );
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1992467913, "CC(remember):Overlay.kt#9igjgp");
      var `$changed$iv`: Any = `$composer`.rememberedValue();
      var var71: Any;
      if (`$changed$iv` === Composer.Companion.getEmpty()) {
         var71 = InteractionSourceKt.MutableInteractionSource();
         `$composer`.updateRememberedValue(var71);
         var71 = var71;
      } else {
         var71 = `$changed$iv`;
      }

      val var49: MutableInteractionSource = var71 as MutableInteractionSource;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var71 = var49;
      var var10002: Any = null;
      var var10003: Boolean = false;
      var var10004: Any = null;
      var var10005: Any = null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1992469796, "CC(remember):Overlay.kt#9igjgp");
      `$changed$iv` = `$composer`.rememberedValue();
      val var10006: Any;
      if (`$changed$iv` === Composer.Companion.getEmpty()) {
         val var46: Function0 = OverlayKt::OverlayHost$lambda$0$2$0$1$0;
         var71 = var49;
         var10002 = null;
         var10003 = false;
         var10004 = null;
         var10005 = null;
         `$composer`.updateRememberedValue(var46);
         var10006 = var46;
      } else {
         var10006 = `$changed$iv`;
      }

      val var50: Function0 = var10006 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var51: Modifier = ClickableKt.clickable-O2vRcR0$default(
         var68, (MutableInteractionSource)var71, (Indication)var10002, var10003, (java.lang.String)var10004, (Role)var10005, var50, 28, null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val var64: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var51);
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var64, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$OverlayHost_u24lambda_u240_u242_u240_u242`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1369497339, "C:Overlay.kt#31dvcs");
      if (`$content` != null) {
         `$composer`.startReplaceGroup(-459818679);
         ComposerKt.sourceInformation(`$composer`, "163@6850L25,163@6842L33");
         var var69: Function3 = `$content`;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -459818431, "CC(remember):Overlay.kt#9igjgp");
         val `it$ivx`: Any = `$composer`.rememberedValue();
         if (`it$ivx` === Composer.Companion.getEmpty()) {
            var71 = OverlayKt::OverlayHost$lambda$0$2$0$2$0$0;
            var69 = `$content`;
            `$composer`.updateRememberedValue(var71);
            var71 = var71;
         } else {
            var71 = `it$ivx`;
         }

         val var39: Function0 = var71 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         var69.invoke(var39, `$composer`, 6);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-1369445446);
         `$composer`.endReplaceGroup();
      }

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
@FunctionKeyMeta(key = -1506188188, startOffset = 6000, endOffset = 6923)
fun `OverlayHost$lambda$0`(`$skin`: Skin, `$dialog`: Function3, `$this$AnimatedVisibility`: AnimatedVisibilityScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C152@6166L39,152@6226L27,150@6010L907:Overlay.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1506188188, `$changed`, -1, "com.auralys.desktop.OverlayHost.<anonymous> (Overlay.kt:150)");
      }

      val var10000: Modifier = BackgroundKt.background-bw27NRU$default(
         SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), if (`$skin`.getDark()) 0.55F else 0.4F, 0.0F, 0.0F, 0.0F, 14, null),
         null,
         2,
         null
      );
      ComposerKt.sourceInformationMarkerStart(`$composer`, -42864565, "CC(remember):Overlay.kt#9igjgp");
      var `$changed$iv`: Any = `$composer`.rememberedValue();
      var var54: Any;
      if (`$changed$iv` === Composer.Companion.getEmpty()) {
         var54 = InteractionSourceKt.MutableInteractionSource();
         `$composer`.updateRememberedValue(var54);
         var54 = var54;
      } else {
         var54 = `$changed$iv`;
      }

      val `modifier$iv`: MutableInteractionSource = var54 as MutableInteractionSource;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var54 = `modifier$iv`;
      var var10002: Any = null;
      var var10003: Boolean = false;
      var var10004: Any = null;
      var var10005: Any = null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -42862657, "CC(remember):Overlay.kt#9igjgp");
      `$changed$iv` = `$composer`.rememberedValue();
      val var10006: Any;
      if (`$changed$iv` === Composer.Companion.getEmpty()) {
         val var40: Function0 = OverlayKt::OverlayHost$lambda$0$1$0;
         var54 = `modifier$iv`;
         var10002 = null;
         var10003 = false;
         var10004 = null;
         var10005 = null;
         `$composer`.updateRememberedValue(var40);
         var10006 = var40;
      } else {
         var10006 = `$changed$iv`;
      }

      val var41: Function0 = var10006 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var42: Modifier = ClickableKt.clickable-O2vRcR0$default(
         var10000, (MutableInteractionSource)var54, (Indication)var10002, var10003, (java.lang.String)var10004, (Role)var10005, var41, 28, null
      );
      val `contentAlignment$iv`: Alignment = Alignment.Companion.getCenter();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val var52: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(`contentAlignment$iv`, false);
      val `$changed$iv$iv`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var42);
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var52, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 48 shr 6;
      val `$this$OverlayHost_u24lambda_u240_u242`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 606080694, "C156@6478L429,156@6361L546:Overlay.kt#31dvcs");
      AnimatedVisibilityKt.AnimatedVisibility(
         true,
         null,
         EnterExitTransitionKt.scaleIn-L8ZKh-E$default(AnimationSpecKt.tween$default(260, 0, null, 6, null) as FiniteAnimationSpec, 0.92F, 0L, 4, null)
            .plus(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(260, 0, null, 6, null) as FiniteAnimationSpec, 0.0F, 2, null)),
         null,
         null,
         ComposableLambdaKt.rememberComposableLambda(1508216898, true, OverlayKt::OverlayHost$lambda$0$2$0, `$composer`, 54) as Function3,
         `$composer`,
         196998,
         26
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

fun `OverlayHost$lambda$2$0`(): Unit {
   Overlay.INSTANCE.closeMenu();
   return Unit.INSTANCE;
}

fun `OverlayHost$lambda$3$0$2$0`(`$x`: Float, `$y`: Float, `$this$offset`: Density): IntOffset {
   return IntOffset.box-impl(IntOffset.constructor-impl((long)MathKt.roundToInt(`$x`) shl 32 or (long)MathKt.roundToInt(`$y`) and 4294967295L));
}

fun `OverlayHost$lambda$3$0$3$1$0`(): Unit {
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 325880475, startOffset = 8114, endOffset = 9255)
fun `OverlayHost$lambda$3$0$3`(
   `$menuWidth`: Float,
   `$this_BoxWithConstraints`: BoxWithConstraintsScope,
   `$menu`: MenuSpec,
   `$skin`: Skin,
   `$this$AnimatedVisibility`: AnimatedVisibilityScope,
   `$composer`: Composer,
   `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C192@8315L45,193@8405L21,195@8530L39,195@8590L2,188@8136L1101:Overlay.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(325880475, `$changed`, -1, "com.auralys.desktop.OverlayHost.<anonymous>.<anonymous>.<anonymous> (Overlay.kt:188)");
      }

      val var94: Modifier = PaddingKt.padding-3ABfNKs(
         ScrollKt.verticalScroll$default(
            SurfacesKt.surface(
               SizeKt.heightIn-VpY3zN4$default(
                  SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, `$menuWidth`),
                  0.0F,
                  Dp.constructor-impl(`$this_BoxWithConstraints`.getMaxHeight-D9Ej5fM() - Dp.constructor-impl((float)24)),
                  1,
                  null
               ),
               Surf.Menu,
               RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)16)) as Shape,
               false,
               false,
               `$composer`,
               48,
               12
            ),
            ScrollKt.rememberScrollState(0, `$composer`, 0, 1),
            false,
            null,
            false,
            14,
            null
         ),
         Dp.constructor-impl((float)8)
      );
      ComposerKt.sourceInformationMarkerStart(`$composer`, -361462782, "CC(remember):Overlay.kt#9igjgp");
      var `$changed$iv`: Any = `$composer`.rememberedValue();
      var var97: Any;
      if (`$changed$iv` === Composer.Companion.getEmpty()) {
         var97 = InteractionSourceKt.MutableInteractionSource();
         `$composer`.updateRememberedValue(var97);
         var97 = var97;
      } else {
         var97 = `$changed$iv`;
      }

      val var57: MutableInteractionSource = var97 as MutableInteractionSource;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var97 = var57;
      var var10002: Any = null;
      var var10003: Boolean = false;
      var var10004: Any = null;
      var var10005: Any = null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -361460899, "CC(remember):Overlay.kt#9igjgp");
      `$changed$iv` = `$composer`.rememberedValue();
      val var10006: Any;
      if (`$changed$iv` === Composer.Companion.getEmpty()) {
         val var54: Function0 = OverlayKt::OverlayHost$lambda$3$0$3$1$0;
         var97 = var57;
         var10002 = null;
         var10003 = false;
         var10004 = null;
         var10005 = null;
         `$composer`.updateRememberedValue(var54);
         var10006 = var54;
      } else {
         var10006 = `$changed$iv`;
      }

      val var58: Function0 = var10006 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var59: Modifier = ClickableKt.clickable-O2vRcR0$default(
         var94, (MutableInteractionSource)var97, (Indication)var10002, var10003, (java.lang.String)var10004, (Role)var10005, var58, 28, null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val var75: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var59);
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var75, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$composerx`: Composer = `$composer`;
      val `$this$OverlayHost_u24lambda_u243_u240_u243_u242`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 990265205, "C:Overlay.kt#31dvcs");
      val `$this$forEach$iv`: java.lang.String = `$menu`.getTitle();
      if (`$this$forEach$iv` == null) {
         `$composer`.startReplaceGroup(990264676);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(990264677);
         ComposerKt.sourceInformation(`$composer`, "*197@8660L164");
         TextKt.Text-Nvy7gAk(
            `$this$forEach$iv`,
            PaddingKt.padding-qDBjuR0$default(
               Modifier.Companion as Modifier, Dp.constructor-impl((float)10), Dp.constructor-impl((float)6), 0.0F, Dp.constructor-impl((float)6), 4, null
            ),
            `$skin`.getFaint-0d7_KjU(),
            null,
            0L,
            null,
            null,
            null,
            0L,
            null,
            null,
            0L,
            TextOverflow.Companion.getEllipsis-gIe3tQ8(),
            false,
            1,
            0,
            null,
            T.INSTANCE.getLabel(),
            `$composer`,
            48,
            24960,
            110584
         );
         `$composer`.endReplaceGroup();
      }

      `$composer`.startReplaceGroup(-799333072);
      ComposerKt.sourceInformation(`$composer`, "");

      for (Object element$iv : var76) {
         val var78: MenuEntry = var77 as MenuEntry;
         if (var77 as MenuEntry == null) {
            `$composerx`.startReplaceGroup(-1745434362);
            ComposerKt.sourceInformation(`$composerx`, "200@8964L111");
            BoxKt.Box(
               BackgroundKt.background-bw27NRU$default(
                  SizeKt.height-3ABfNKs(
                     SizeKt.fillMaxWidth$default(
                        PaddingKt.padding-VpY3zN4(Modifier.Companion as Modifier, Dp.constructor-impl((float)8), Dp.constructor-impl((float)4)), 0.0F, 1, null
                     ),
                     Dp.constructor-impl((float)1)
                  ),
                  `$skin`.getHairline-0d7_KjU(),
                  null,
                  2,
                  null
               ),
               `$composerx`,
               0
            );
            `$composerx`.endReplaceGroup();
         } else {
            `$composerx`.startReplaceGroup(-1745257817);
            ComposerKt.sourceInformation(`$composerx`, "202@9145L14");
            MenuRow(var78, `$composerx`, 0);
            `$composerx`.endReplaceGroup();
         }
      }

      `$composerx`.endReplaceGroup();
      ComposerKt.sourceInformationMarkerEnd(`$composerx`);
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
@FunctionKeyMeta(key = 679617987, startOffset = 7199, endOffset = 9269)
fun `OverlayHost$lambda$3$0`(`$menu`: MenuSpec, `$skin`: Skin, `$this$BoxWithConstraints`: BoxWithConstraintsScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C175@7244L7,185@7862L45,187@8114L1141,183@7769L1486:Overlay.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(`$this$BoxWithConstraints`)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(679617987, `$dirty`, -1, "com.auralys.desktop.OverlayHost.<anonymous>.<anonymous> (Overlay.kt:175)");
      }

      val menuWidth: CompositionLocal = CompositionLocalsKt.getLocalDensity() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val maxY: Any = `$composer`.consume(menuWidth);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val density: Density = maxY as Density;
      val var25: Float = Dp.constructor-impl((float)252);
      val var28: Float = Dp.constructor-impl((float)(`$menu`.getEntries().size() * 40 + 20 + (if (`$menu`.getTitle() != null) 34 else 0)));
      val var30: Float = density.toPx-0680j_4(
         Dp.constructor-impl(Dp.constructor-impl(`$this$BoxWithConstraints`.getMaxWidth-D9Ej5fM() - var25) - Dp.constructor-impl((float)12))
      );
      val var32: Float = density.toPx-0680j_4(
         Dp.constructor-impl(
            Dp.constructor-impl(
                  `$this$BoxWithConstraints`.getMaxHeight-D9Ej5fM()
                     - (RangesKt.coerceAtMost(
                           Dp.box-impl(var28),
                           Dp.box-impl(Dp.constructor-impl(`$this$BoxWithConstraints`.getMaxHeight-D9Ej5fM() - Dp.constructor-impl((float)24)))
                        ) as Dp)
                        .unbox-impl()
               )
               - Dp.constructor-impl((float)12)
         )
      );
      val var33: Float = RangesKt.coerceIn(java.lang.Float.intBitsToFloat((int)(`$menu`.getAt-F1C5BW0() shr 32)), 8.0F, Math.max(8.0F, var30));
      val var37: Float = RangesKt.coerceIn(java.lang.Float.intBitsToFloat((int)(`$menu`.getAt-F1C5BW0() and 4294967295L)), 8.0F, Math.max(8.0F, var32));
      var var10000: Boolean = true;
      val var63: Modifier = Modifier.Companion as Modifier;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 277877776, "CC(remember):Overlay.kt#9igjgp");
      val var55: Boolean = `$composer`.changed(var33) or `$composer`.changed(var37);
      val var58: Any = `$composer`.rememberedValue();
      val var10002: Any;
      if (!var55 && var58 != Composer.Companion.getEmpty()) {
         var10002 = var58;
      } else {
         val var24: Function1 = OverlayKt::OverlayHost$lambda$3$0$2$0;
         var10000 = true;
         `$composer`.updateRememberedValue(var24);
         var10002 = var24;
      }

      val var42: Function1 = var10002 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      AnimatedVisibilityKt.AnimatedVisibility(
         var10000,
         OffsetKt.offset(var63, var42),
         EnterExitTransitionKt.scaleIn-L8ZKh-E(
               AnimationSpecKt.tween$default(180, 0, null, 6, null) as FiniteAnimationSpec, 0.94F, TransformOriginKt.TransformOrigin(0.0F, 0.0F)
            )
            .plus(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(140, 0, null, 6, null) as FiniteAnimationSpec, 0.0F, 2, null)),
         null,
         null,
         ComposableLambdaKt.rememberComposableLambda(325880475, true, OverlayKt::OverlayHost$lambda$3$0$3, `$composer`, 54) as Function3,
         `$composer`,
         196614,
         24
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `OverlayHost$lambda$4`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   OverlayHost(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `MenuRow$lambda$0$0`(`$entry`: MenuEntry): Unit {
   if (!`$entry`.getKeepOpen()) {
      Overlay.INSTANCE.closeMenu();
   }

   `$entry`.getAction().invoke();
   return Unit.INSTANCE;
}

fun `MenuRow$lambda$2`(`$entry`: MenuEntry, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   MenuRow(`$entry`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `DialogFrame$lambda$1`(
   `$title`: java.lang.String,
   `$message`: java.lang.String,
   `$content`: Function2,
   `$buttons`: Function2,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   DialogFrame(`$title`, `$message`, `$content`, `$buttons`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}
