
package com.auralys.desktop

import androidx.compose.animation.AnimatedContentKt
import androidx.compose.animation.AnimatedContentScope
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.ContentTransform
import androidx.compose.animation.EnterExitTransitionKt
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimatableKt
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.AnimationSpecKt
import androidx.compose.animation.core.EasingKt
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.foundation.BackgroundKt
import androidx.compose.foundation.CanvasKt
import androidx.compose.foundation.OverscrollEffect
import androidx.compose.foundation.ScrollKt
import androidx.compose.foundation.gestures.FlingBehavior
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxKt
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxScopeInstance
import androidx.compose.foundation.layout.ColumnKt
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ColumnScopeInstance
import androidx.compose.foundation.layout.PaddingKt
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowKt
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.RowScopeInstance
import androidx.compose.foundation.layout.SizeKt
import androidx.compose.foundation.layout.SpacerKt
import androidx.compose.foundation.layout.Arrangement.Vertical
import androidx.compose.foundation.lazy.LazyDslKt
import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.RoundedCornerShapeKt
import androidx.compose.material.icons.Icons.Rounded
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeftKt
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRightKt
import androidx.compose.material.icons.rounded.LocalFireDepartmentKt
import androidx.compose.material.icons.rounded.PlayArrowKt
import androidx.compose.material.icons.rounded.ShareKt
import androidx.compose.material3.IconKt
import androidx.compose.material3.TextKt
import androidx.compose.runtime.Applier
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.ComposablesKt
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.CompositionLocal
import androidx.compose.runtime.CompositionLocalMap
import androidx.compose.runtime.EffectsKt
import androidx.compose.runtime.FloatState
import androidx.compose.runtime.IntState
import androidx.compose.runtime.MutableFloatState
import androidx.compose.runtime.MutableIntState
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.PrimitiveSnapshotStateKt
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.SnapshotIntStateKt
import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.State
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Alignment
import androidx.compose.ui.ComposedModifierKt
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment.Horizontal
import androidx.compose.ui.draw.ClipKt
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.Brush.Companion
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnitKt
import java.awt.Font
import java.awt.GradientPaint
import java.awt.Graphics2D
import java.awt.RenderingHints
import java.awt.image.BufferedImage
import java.io.File
import java.io.InputStream
import java.net.URI
import java.time.LocalDate
import java.util.ArrayList
import javax.imageio.ImageIO
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.Boxing
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.functions.Function4
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.DelayKt

private const val SLIDE_MS: Long = 5600L
private const val SLIDES: Int = 6
internal const val FONT_EXTRABOLD: String = "/fonts/PlusJakartaSans-ExtraBold.ttf"
internal const val FONT_BOLD: String = "/fonts/PlusJakartaSans-Bold.ttf"
internal const val FONT_SEMIBOLD: String = "/fonts/PlusJakartaSans-SemiBold.ttf"
internal const val FONT_MEDIUM: String = "/fonts/PlusJakartaSans-Medium.ttf"

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1125730960, startOffset = 3417, endOffset = 6504)
public fun RecapScreen() {
   `$composer` = `$composer`.startRestartGroup(-1125730960);
   ComposerKt.sourceInformation(
      `$composer`,
      "C(RecapScreen)80@3466L7,81@3493L43,83@3563L365,87@3946L33,89@4053L83,90@4157L34,91@4212L34,92@4269L34,100@4750L1752,100@4665L1837:Recap.kt#31dvcs"
   );
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1125730960, `$changed`, -1, "com.auralys.desktop.RecapScreen (Recap.kt:79)");
      }

      val thisYear: CompositionLocal = NavKt.getLocalPlayer() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val stats: Any = `$composer`.consume(thisYear);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val player: PlayerController = stats as PlayerController;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 504308507, "CC(remember):Recap.kt#9igjgp");
      val `watching$delegate`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`watching$delegate` === Composer.Companion.getEmpty()) {
         val var70: Any = LocalDate.now().getYear();
         `$composer`.updateRememberedValue(var70);
         var10000 = (ScopeUpdateScope)var70;
      } else {
         var10000 = (ScopeUpdateScope)`watching$delegate`;
      }

      val periods: Int = (var10000 as java.lang.Number).intValue();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var52: Int = periods;
      val var54: Int = Store.INSTANCE.getEventRev();
      ComposerKt.sourceInformationMarkerStart(`$composer`, 504311069, "CC(remember):Recap.kt#9igjgp");
      val var62: Boolean = `$composer`.changed(var54);
      var `it$ivx`: Any = `$composer`.rememberedValue();
      if (!var62 && `it$ivx` != Composer.Companion.getEmpty()) {
         var10000 = `it$ivx`;
      } else {
         var `invalid$iv`: java.lang.Iterable = Store.INSTANCE.getEvents() as java.lang.Iterable;
         var var16: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(`invalid$iv`, 10));

         for (Object item$iv$iv : $this$map$iv) {
            var16.add(LocalDate.ofEpochDay(Streaks.INSTANCE.dayOf((`measurePolicy$iv$iv` as PlayEvent).getAt())).getYear());
         }

         `invalid$iv` = CollectionsKt.distinct(var16 as java.util.List);
         var16 = new ArrayList();

         for (Object element$iv$iv : $this$map$iv) {
            if ((var126 as java.lang.Number).intValue() < var52) {
               var16.add(var126);
            }
         }

         val `compositeKeyHash$iv$iv`: java.util.List = CollectionsKt.sortedDescending(var16 as java.util.List);
         var10000 = CollectionsKt.listOf(
            new Period[]{
               new Period(java.lang.String.valueOf(var52), null, var52), new Period("30 hari terakhir", 30, null), new Period("Sepanjang waktu", null, null)
            }
         );
         `invalid$iv` = `compositeKeyHash$iv$iv`;
         var16 = new ArrayList(CollectionsKt.collectionSizeOrDefault(`compositeKeyHash$iv$iv`, 10));

         for (Object item$iv$iv : $this$map$iv) {
            val var129: Int = (var127 as java.lang.Number).intValue();
            var16.add(new Period(java.lang.String.valueOf(var129), null, var129));
         }

         val `materialized$iv$iv`: Any = CollectionsKt.plus((java.util.Collection)var10000, var16 as java.util.List);
         `$composer`.updateRememberedValue(`materialized$iv$iv`);
         var10000 = `materialized$iv$iv`;
      }

      val var57: java.util.List = var10000 as java.util.List;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 504322993, "CC(remember):Recap.kt#9igjgp");
      `it$ivx` = `$composer`.rememberedValue();
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val var82: Any = SnapshotIntStateKt.mutableIntStateOf(0);
         `$composer`.updateRememberedValue(var82);
         var10000 = var82;
      } else {
         var10000 = `it$ivx`;
      }

      val var58: MutableIntState = var10000 as MutableIntState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var64: Int = RecapScreen$lambda$3(var58);
      val var59: Period = (if (0 <= var64 && var64 < var57.size()) var57.get(var64) else var57.get(0) as Period) as Period;
      val var65: Int = RecapScreen$lambda$3(var58);
      val var68: Int = Store.INSTANCE.getEventRev();
      ComposerKt.sourceInformationMarkerStart(`$composer`, 504326467, "CC(remember):Recap.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changed(var65) or `$composer`.changed(var68);
      var `it$ivxx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivxx` != Composer.Companion.getEmpty()) {
         var10000 = `it$ivxx`;
      } else {
         val var119: Any = Store.INSTANCE.stats(var59.getDays(), var59.getYear(), 25);
         `$composer`.updateRememberedValue(var119);
         var10000 = var119;
      }

      `it$ivx` = var10000 as Stats;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 504329746, "CC(remember):Recap.kt#9igjgp");
      var `it$ivxxx`: Any = `$composer`.rememberedValue();
      if (`it$ivxxx` === Composer.Companion.getEmpty()) {
         val var104: Any = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
         `$composer`.updateRememberedValue(var104);
         var10000 = var104;
      } else {
         var10000 = `it$ivxxx`;
      }

      val var69: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 504331506, "CC(remember):Recap.kt#9igjgp");
      `it$ivxx` = `$composer`.rememberedValue();
      if (`it$ivxx` === Composer.Companion.getEmpty()) {
         val var113: Any = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
         `$composer`.updateRememberedValue(var113);
         var10000 = var113;
      } else {
         var10000 = `it$ivxx`;
      }

      `it$ivx` = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 504333330, "CC(remember):Recap.kt#9igjgp");
      var `it$ivxxxx`: Any = `$composer`.rememberedValue();
      if (`it$ivxxxx` === Composer.Companion.getEmpty()) {
         val var121: Any = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
         `$composer`.updateRememberedValue(var121);
         var10000 = var121;
      } else {
         var10000 = `it$ivxxxx`;
      }

      val var78: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      if (RecapScreen$lambda$8(var69) && ((Stats)`it$ivx`).getPlays() > 0) {
         `$composer`.startReplaceGroup(-1545455693);
         ComposerKt.sourceInformation(`$composer`, "94@4351L288");
         val var80: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
         `it$ivxxx` = Alignment.Companion.getCenterHorizontally();
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         val var123: MeasurePolicy = ColumnKt.columnMeasurePolicy(
            Arrangement.INSTANCE.getTop(), (Horizontal)`it$ivxxx`, `$composer`, 14 and 390 shr 3 or 112 and 390 shr 3
         );
         val var130: Int = 112 and 390 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val var134: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val var135: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var80);
         val `factory$iv$iv$iv`: Function0 = ComposeUiNode.Companion.getConstructor();
         val `$changed$iv$iv$iv`: Int = 6 or 896 and var130 shl 6;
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
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var123, ComposeUiNode.Companion.getSetMeasurePolicy());
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var134, ComposeUiNode.Companion.getSetCompositeKeyHash());
         androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var135, ComposeUiNode.Companion.getSetModifier());
         val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         val `$changedx`: Int = 6 or 112 and 390 shr 6;
         val `$this$RecapScreen_u24lambda_u2416`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 22471309, "C95@4504L39,95@4448L96,96@4557L72:Recap.kt#31dvcs");
         ComponentsKt.PageHeader(
            "Recap",
            SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
            null,
            ComposableLambdaKt.rememberComposableLambda(-952950899, true, RecapKt::RecapScreen$lambda$16$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
            `$composer`,
            3126,
            4
         );
         Story(
            (Stats)`it$ivx`,
            var59.getLabel(),
            PaddingKt.padding-qDBjuR0$default(
               ColumnScope.weight$default(`$this$RecapScreen_u24lambda_u2416`, Modifier.Companion as Modifier, 1.0F, false, 2, null),
               0.0F,
               0.0F,
               0.0F,
               Dp.constructor-impl((float)100),
               7,
               null
            ),
            `$composer`,
            Stats.$stable
         );
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endReplaceGroup();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }

         var10000 = `$composer`.endRestartGroup();
         if (var10000 != null) {
            var10000.updateScope(RecapKt::RecapScreen$lambda$17);
         }

         return;
      }

      `$composer`.startReplaceGroup(-1545149134);
      `$composer`.endReplaceGroup();
      val var144: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      var var10001: Any = null;
      val var10002: PaddingValues = PaddingKt.PaddingValues-a9UjIt4$default(0.0F, 0.0F, 0.0F, ComponentsKt.getDockPad(), 7, null);
      var var10003: Boolean = false;
      var var10004: Any = null;
      var var10005: Any = null;
      var var10006: Any = null;
      var var10007: Boolean = false;
      var var10008: Any = null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 504350440, "CC(remember):Recap.kt#9igjgp");
      val `invalid$ivxx`: Boolean = `$composer`.changedInstance(var57) or `$composer`.changedInstance(`it$ivx`) or `$composer`.changed(var59) or `$composer`.changedInstance(
         player
      );
      `it$ivxxxx` = `$composer`.rememberedValue();
      val var10009: Any;
      if (!`invalid$ivxx` && `it$ivxxxx` != Composer.Companion.getEmpty()) {
         var10009 = `it$ivxxxx`;
      } else {
         val var50: Function1 = RecapKt::RecapScreen$lambda$18$0;
         var10001 = null;
         var10003 = false;
         var10004 = null;
         var10005 = null;
         var10006 = null;
         var10007 = false;
         var10008 = null;
         `$composer`.updateRememberedValue(var50);
         var10009 = var50;
      }

      val var79: Function1 = var10009 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      LazyDslKt.LazyColumn(
         var144,
         (LazyListState)var10001,
         var10002,
         var10003,
         (Vertical)var10004,
         (Horizontal)var10005,
         (FlingBehavior)var10006,
         var10007,
         (OverscrollEffect)var10008,
         var79,
         `$composer`,
         6,
         506
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var146: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var146 != null) {
      var146.updateScope(RecapKt::RecapScreen$lambda$19);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -2009364326, startOffset = 6526, endOffset = 6738)
private fun MoreButton(expanded: Boolean, onClick: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(-2009364326);
   ComposerKt.sourceInformation(`$composer`, "C(MoreButton)N(expanded,onClick)136@6587L149:Recap.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(expanded)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onClick)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-2009364326, `$dirty`, -1, "com.auralys.desktop.MoreButton (Recap.kt:135)");
      }

      val var34: Modifier = PaddingKt.padding-VpY3zN4(Modifier.Companion as Modifier, ComponentsKt.getGutter(), Dp.constructor-impl((float)10));
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var34);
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
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$MoreButton_u24lambda_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1593117233, "C136@6650L84:Recap.kt#31dvcs");
      WidgetsKt.Pill(
         if (expanded) "Tampilkan lebih sedikit" else "Tampilkan lebih banyak", onClick, null, null, false, false, false, `$composer`, 112 and `$dirty`, 124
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

   val var36: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var36 != null) {
      var36.updateScope(RecapKt::MoreButton$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -563225374, startOffset = 6800, endOffset = 7569)
private fun HeroButton(label: String, icon: ImageVector, onClick: () -> Unit, filled: Boolean) {
   `$composer` = `$composer`.startRestartGroup(-563225374);
   ComposerKt.sourceInformation(`$composer`, "C(HeroButton)N(label,icon,onClick,filled)142@6941L62,144@7064L503:Recap.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(label)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(icon)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onClick)) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(filled)) 2048 else 1024;
   }

   if (`$composer`.shouldExecute((`$dirty` and 1171) != 1170, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-563225374, `$dirty`, -1, "com.auralys.desktop.HeroButton (Recap.kt:141)");
      }

      val touch: Touch = MotionKt.rememberTouch(onClick, false, 1.03F, 0.96F, null, `$composer`, 3456 or 14 and `$dirty` shr 6, 18);
      val fg: Long = if (filled) Brand.INSTANCE.getNavy900-0d7_KjU() else Color.Companion.getWhite-0d7_KjU();
      val var43: Modifier = PaddingKt.padding-VpY3zN4$default(
         BackgroundKt.background-bw27NRU$default(
            ClipKt.clip(
               SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)40)).then(touch.getModifier()),
               RoundedCornerShapeKt.RoundedCornerShape(50) as Shape
            ),
            if (filled)
               Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), if (touch.getHovered()) 0.92F else 1.0F, 0.0F, 0.0F, 0.0F, 14, null)
               else
               Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), if (touch.getHovered()) 0.22F else 0.14F, 0.0F, 0.0F, 0.0F, 14, null),
            null,
            2,
            null
         ),
         Dp.constructor-impl((float)20),
         0.0F,
         2,
         null
      );
      val `verticalAlignment$iv`: androidx.compose.ui.Alignment.Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), `verticalAlignment$iv`, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var43);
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
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 384 shr 6;
      val `$this$HeroButton_u24lambda_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -429327150, "C149@7414L60,150@7483L28,151@7520L41:Recap.kt#31dvcs");
      IconKt.Icon-ww6aTOc(
         icon, null, SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)19)), fg, `$composer`, 432 or 14 and `$dirty` shr 3, 0
      );
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)8)), `$composer`, 6);
      TextKt.Text-Nvy7gAk(
         label, null, fg, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, T.INSTANCE.getButton(), `$composer`, 14 and `$dirty`, 0, 131066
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

   val var52: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var52 != null) {
      var52.updateScope(RecapKt::HeroButton$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -2031627928, startOffset = 7816, endOffset = 9646)
private fun RecapHero(stats: Stats, label: String, onWatch: () -> Unit, onShare: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(-2031627928);
   ComposerKt.sourceInformation(`$composer`, "C(RecapHero)N(stats,label,onWatch,onShare)162@7961L34,163@8022L152,163@8000L174,167@8179L1465:Recap.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(stats) else `$composer`.changedInstance(stats))) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(label)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onWatch)) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onShare)) 2048 else 1024;
   }

   if (`$composer`.shouldExecute((`$dirty` and 1171) != 1170, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-2031627928, `$dirty`, -1, "com.auralys.desktop.RecapHero (Recap.kt:160)");
      }

      val shape: RoundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)24));
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1815685546, "CC(remember):Recap.kt#9igjgp");
      var `propagateMinConstraints$iv`: Boolean = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changed(stats);
      var `$changed$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (!`propagateMinConstraints$iv` && `$changed$iv` != Composer.Companion.getEmpty()) {
         var10000 = `$changed$iv`;
      } else {
         val var123: Any = AnimatableKt.Animatable$default(0.0F, 0.0F, 2, null);
         `$composer`.updateRememberedValue(var123);
         var10000 = var123;
      }

      val var110: Animatable = var10000 as Animatable;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = stats;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1815687616, "CC(remember):Recap.kt#9igjgp");
      `propagateMinConstraints$iv` = `$composer`.changedInstance(var110) or (
         (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(stats)
      );
      `$changed$iv` = `$composer`.rememberedValue();
      var var175: Any;
      if (!`propagateMinConstraints$iv` && `$changed$iv` != Composer.Companion.getEmpty()) {
         var175 = `$changed$iv`;
      } else {
         var175 = (
            new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var110, stats, null) {
               int label;

               {
                  super(2, `$completionx`);
                  this.$shown = `$shown`;
                  this.$stats = `$stats`;
               }

               public final Object invokeSuspend(Object $result) {
                  val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure(`$result`);
                        val var10000: Animatable = this.$shown;
                        val var10001: java.lang.Float = Boxing.boxFloat(0.0F);
                        val var10002: Continuation = this as Continuation;
                        this.label = 1;
                        if (var10000.snapTo(var10001, var10002) === var2) {
                           return var2;
                        }
                        break;
                     case 1:
                        ResultKt.throwOnFailure(`$result`);
                        break;
                     case 2:
                        ResultKt.throwOnFailure(`$result`);
                        return Unit.INSTANCE;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  val var3: Animatable = this.$shown;
                  val var4: java.lang.Float = Boxing.boxFloat((float)this.$stats.getTotalMinutes());
                  val var5: AnimationSpec = AnimationSpecKt.tween$default(if (MotionKt.animated()) 1400 else 0, 0, EasingKt.getFastOutSlowInEasing(), 2, null) as AnimationSpec;
                  val var10005: Continuation = this as Continuation;
                  this.label = 2;
                  return if (Animatable.animateTo$default(var3, var4, var5, null, null, var10005, 12, null) === var2) var2 else Unit.INSTANCE;
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (new <anonymous constructor>(this.$shown, this.$stats, `$completion`)) as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }
            }
         ) as Function2;
         var10000 = stats;
         `$composer`.updateRememberedValue(var175);
         var175 = var175;
      }

      val var111: Function2 = var175 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, var111, `$composer`, Stats.$stable or 14 and `$dirty`);
      val var114: Modifier = BackgroundKt.background$default(
         ClipKt.clip(
            SizeKt.fillMaxWidth$default(
               PaddingKt.padding-VpY3zN4(Modifier.Companion as Modifier, ComponentsKt.getGutter(), Dp.constructor-impl((float)8)), 0.0F, 1, null
            ),
            shape as Shape
         ),
         Companion.linearGradient-mHitzGk$default(
            Brush.Companion,
            CollectionsKt.listOf(
               new Color[]{
                  Color.box-impl(Brand.INSTANCE.getNavy900-0d7_KjU()),
                  Color.box-impl(Brand.INSTANCE.getNavy700-0d7_KjU()),
                  Color.box-impl(Brand.INSTANCE.getBlue600-0d7_KjU())
               }
            ),
            0L,
            0L,
            0,
            14,
            null
         ),
         null,
         0.0F,
         6,
         null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val var125: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var114);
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var125, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$RecapHero_u24lambda_u242`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -56511463, "C168@8425L140,168@8390L175,172@8574L1064:Recap.kt#31dvcs");
      var10000 = `$this$RecapHero_u24lambda_u242`.matchParentSize(Modifier.Companion as Modifier);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 552367258, "CC(remember):Recap.kt#9igjgp");
      val `$changed$ivxx`: Any = `$composer`.rememberedValue();
      if (`$changed$ivxx` === Composer.Companion.getEmpty()) {
         var175 = RecapKt::RecapHero$lambda$2$0$0;
         `$composer`.updateRememberedValue(var175);
         var175 = var175;
      } else {
         var175 = `$changed$ivxx`;
      }

      val `modifier$iv`: Function1 = var175 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      CanvasKt.Canvas((Modifier)var10000, `modifier$iv`, `$composer`, 48);
      val var135: Modifier = PaddingKt.padding-VpY3zN4(Modifier.Companion as Modifier, Dp.constructor-impl((float)30), Dp.constructor-impl((float)28));
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 6 shr 3 or 112 and 6 shr 3
      );
      val `$changed$iv$ivx`: Int = 112 and 6 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var135);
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
      val `$changed$ivxxx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedxx`: Int = 6 or 112 and 6 shr 6;
      val `$this$RecapHero_u24lambda_u242_u241`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1869465774, "C173@8651L78,174@8742L390,178@9145L191,179@9349L279:Recap.kt#31dvcs");
      TextKt.Text-Nvy7gAk(
         "Recap $label",
         null,
         Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.78F, 0.0F, 0.0F, 0.0F, 14, null),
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
         T.INSTANCE.getSmall(),
         `$composer`,
         384,
         0,
         131066
      );
      val var136: androidx.compose.ui.Alignment.Vertical = Alignment.Companion.getBottom();
      val var145: Modifier = PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)4), 0.0F, 0.0F, 13, null);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$ivxx`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), var136, `$composer`, 14 and 390 shr 3 or 112 and 390 shr 3
      );
      var `compositeKeyHash$iv$ivxx`: Int = 112 and 390 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `materialized$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `factory$iv$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var145);
      val `$changed$iv$iv$ivxx`: Function0 = ComposeUiNode.Companion.getConstructor();
      val `$this$Layout_u24lambda_u240$iv$ivxx`: Int = 6 or 896 and `compositeKeyHash$iv$ivxx` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`$changed$iv$iv$ivxx`);
      } else {
         `$composer`.useNode();
      }

      val `$changed$ivxxxx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$changed$ivxxxx`, `measurePolicy$ivxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(`$changed$ivxxxx`, `factory$iv$iv$ivxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      androidx.compose.runtime.Updater.set-impl(`$changed$ivxxxx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$changed$ivxxxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$changed$ivxxxx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetModifier());
      val var91: Int = 14 and `$this$Layout_u24lambda_u240$iv$ivxx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$this$RecapHero_u24lambda_u242_u241_u241`: Int = 6 or 112 and 390 shr 6;
      val `$this$RecapHero_u24lambda_u242_u241_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1715390792, "C175@8843L114,176@8974L144:Recap.kt#31dvcs");
      TextKt.Text-Nvy7gAk(
         java.lang.String.valueOf((long)(var110.getValue() as java.lang.Number).floatValue()),
         null,
         Color.Companion.getWhite-0d7_KjU(),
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
            T.INSTANCE.getDisplay(),
            0L,
            TextUnitKt.getSp(80),
            null,
            null,
            null,
            null,
            null,
            0L,
            null,
            null,
            null,
            0L,
            null,
            null,
            null,
            0,
            0,
            TextUnitKt.getSp(86),
            null,
            null,
            null,
            0,
            0,
            null,
            16646141,
            null
         ),
         `$composer`,
         384,
         0,
         131066
      );
      TextKt.Text-Nvy7gAk(
         "menit didengarkan",
         PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, Dp.constructor-impl((float)14), 0.0F, 0.0F, Dp.constructor-impl((float)14), 6, null),
         Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.9F, 0.0F, 0.0F, 0.0F, 14, null),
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
         438,
         0,
         131064
      );
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      TextKt.Text-Nvy7gAk(
         "${stats.getUniqueSongs()} lagu  •  ${stats.getUniqueArtists()} artis  •  ${stats.getPlays()} putaran",
         PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)4), 0.0F, 0.0F, 13, null),
         Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.8F, 0.0F, 0.0F, 0.0F, 14, null),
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
         T.INSTANCE.getSmall(),
         `$composer`,
         432,
         0,
         131064
      );
      val var139: Modifier = PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)22), 0.0F, 0.0F, 13, null);
      val var143: androidx.compose.foundation.layout.Arrangement.Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10)) as androidx.compose.foundation.layout.Arrangement.Horizontal;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$ivxxx`: MeasurePolicy = RowKt.rowMeasurePolicy(var143, Alignment.Companion.getTop(), `$composer`, 14 and 54 shr 3 or 112 and 54 shr 3);
      val `$changed$iv$ivxx`: Int = 112 and 54 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      `compositeKeyHash$iv$ivxx` = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var139);
      val var155: Function0 = ComposeUiNode.Companion.getConstructor();
      val var156: Int = 6 or 896 and `$changed$iv$ivxx` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(var155);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$ivxxx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `measurePolicy$ivxxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxx`, `localMap$iv$ivxxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `materialized$iv$ivxxx`, ComposeUiNode.Companion.getSetModifier());
      val var159: Int = 14 and var156 shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedxxx`: Int = 6 or 112 and 54 shr 6;
      val var161: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -815316507, "C180@9455L75,181@9547L67:Recap.kt#31dvcs");
      HeroButton("Tonton Recap", PlayArrowKt.getPlayArrow(Rounded.INSTANCE), onWatch, true, `$composer`, 3078 or 896 and `$dirty`);
      HeroButton("Bagikan", ShareKt.getShare(Rounded.INSTANCE), onShare, false, `$composer`, 3078 or 896 and `$dirty` shr 3);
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

   val var174: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var174 != null) {
      var174.updateScope(RecapKt::RecapHero$lambda$3);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 658526583, startOffset = 9668, endOffset = 12638)
private fun Story(stats: Stats, period: String, modifier: Modifier) {
   `$composer` = `$composer`.startRestartGroup(658526583);
   ComposerKt.sourceInformation(
      `$composer`, "C(Story)N(stats,period,modifier)189@9755L7,190@9780L40,191@9841L43,192@9901L19,193@9954L239,193@9925L268,202@10198L2438:Recap.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(stats) else `$composer`.changedInstance(stats))) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(period)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 256 else 128;
   }

   if (`$composer`.shouldExecute((`$dirty` and 147) != 146, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(658526583, `$dirty`, -1, "com.auralys.desktop.Story (Recap.kt:188)");
      }

      val `index$delegate`: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `horizontalArrangement$iv`: Any = `$composer`.consume(`index$delegate`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `horizontalArrangement$iv` as Skin;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1483857375, "CC(remember):Recap.kt#9igjgp");
      val var170: Boolean = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changed(stats);
      var `verticalAlignment$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (!var170 && `verticalAlignment$iv` != Composer.Companion.getEmpty()) {
         var10000 = `verticalAlignment$iv`;
      } else {
         val var181: Any = SnapshotIntStateKt.mutableIntStateOf(0);
         `$composer`.updateRememberedValue(var181);
         var10000 = var181;
      }

      val `progress$delegate`: MutableIntState = var10000 as MutableIntState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var166: MutableIntState = `progress$delegate`;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1483859330, "CC(remember):Recap.kt#9igjgp");
      val `invalid$ivx`: Boolean = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changed(stats);
      val `it$ivx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var10000 = `it$ivx`;
      } else {
         val var185: Any = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0F);
         `$composer`.updateRememberedValue(var185);
         var10000 = var185;
      }

      val var168: MutableFloatState = var10000 as MutableFloatState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var167: MutableFloatState = var168;
      val var169: Touch = MotionKt.rememberTouch(null, false, 0.0F, 0.0F, null, `$composer`, 6, 30);
      var10000 = Story$lambda$1(`progress$delegate`);
      var var10001: Stats = stats;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1483863142, "CC(remember):Recap.kt#9igjgp");
      val `invalid$ivxx`: Boolean = `$composer`.changed(var169) or `$composer`.changed(var168) or `$composer`.changed(`progress$delegate`);
      val `it$ivxx`: Any = `$composer`.rememberedValue();
      var var10002: Any;
      if (!`invalid$ivxx` && `it$ivxx` != Composer.Companion.getEmpty()) {
         var10002 = `it$ivxx`;
      } else {
         val var164: Function2 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var169, var168, `progress$delegate`, null) {
            long J$0;
            int label;

            {
               super(2, `$completionx`);
               this.$touch = `$touch`;
               this.$progress$delegate = `$progress$delegate`;
               this.$index$delegate = `$index$delegate`;
            }

            // $VF: Irreducible bytecode was duplicated to produce valid code
            public final Object invokeSuspend(Object $result) {
               val var5: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               var elapsed: Long;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     elapsed = 0L;
                     break;
                  case 1:
                     elapsed = this.J$0;
                     ResultKt.throwOnFailure(`$result`);
                     if (!this.$touch.getHovered()) {
                        elapsed += 40;
                     }

                     RecapKt.access$Story$lambda$5(this.$progress$delegate, (float)elapsed / (float)5600L);
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               for (; elapsed < 5600L; RecapKt.access$Story$lambda$5(this.$progress$delegate, (float)elapsed / (float)5600L)) {
                  val var10001: Continuation = this as Continuation;
                  this.J$0 = elapsed;
                  this.label = 1;
                  if (DelayKt.delay(40L, var10001) === var5) {
                     return var5;
                  }

                  if (!this.$touch.getHovered()) {
                     elapsed += 40;
                  }
               }

               if (RecapKt.access$Story$lambda$1(this.$index$delegate) < 5) {
                  RecapKt.access$Story$lambda$2(this.$index$delegate, RecapKt.access$Story$lambda$1(this.$index$delegate) + 1);
               }

               return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$touch, this.$progress$delegate, this.$index$delegate, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function2;
         var10001 = stats;
         `$composer`.updateRememberedValue(var164);
         var10002 = var164;
      }

      val var171: Function2 = var10002 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, var10001, var171, `$composer`, Stats.$stable shl 3 or 112 and `$dirty` shl 3);
      val var172: Modifier = SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, null);
      `horizontalArrangement$iv` = Arrangement.INSTANCE.getCenter() as androidx.compose.foundation.layout.Arrangement.Horizontal;
      `verticalAlignment$iv` = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val var188: MeasurePolicy = RowKt.rowMeasurePolicy(
         (androidx.compose.foundation.layout.Arrangement.Horizontal)`horizontalArrangement$iv`,
         (androidx.compose.ui.Alignment.Vertical)`verticalAlignment$iv`,
         `$composer`,
         14 and 432 shr 3 or 112 and 432 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 432 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var172);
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var188, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 432 shr 6;
      val `$this$Story_u24lambda_u247`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1086448371, "C203@10397L45,203@10329L167,204@10505L29,205@10543L1854,235@12406L29,236@12513L54,236@12444L186:Recap.kt#31dvcs"
      );
      var10000 = KeyboardArrowLeftKt.getKeyboardArrowLeft(androidx.compose.material.icons.Icons.AutoMirrored.Rounded.INSTANCE);
      var var256: java.lang.String = "Sebelumnya";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1627521344, "CC(remember):Recap.kt#9igjgp");
      var `invalid$ivxxx`: Boolean = `$composer`.changed(`progress$delegate`) or `$composer`.changed(var168);
      var `it$ivxxx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivxxx` && `it$ivxxx` != Composer.Companion.getEmpty()) {
         var10002 = `it$ivxxx`;
      } else {
         val var46: Function0 = RecapKt::Story$lambda$7$0$0;
         var256 = "Sebelumnya";
         `$composer`.updateRememberedValue(var46);
         var10002 = var46;
      }

      var `$this$dp$iv`: Function0 = var10002 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.IconBtn-XW89MRY(
         (ImageVector)var10000,
         var256,
         `$this$dp$iv`,
         null,
         null,
         Dp.constructor-impl((float)46),
         Dp.constructor-impl((float)28),
         Story$lambda$1(`progress$delegate`) > 0,
         false,
         `$composer`,
         1769520,
         280
      );
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)18)), `$composer`, 6);
      val var195: Horizontal = Alignment.Companion.getCenterHorizontally();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val var210: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$ivx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), var195, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
      );
      val `$changed$iv$ivx`: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var210);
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
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedxx`: Int = 6 or 112 and 384 shr 6;
      val `$this$Story_u24lambda_u247_u241`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -218800581, "C208@10742L45,206@10616L1611,232@12240L30,233@12314L29,233@12283L104:Recap.kt#31dvcs");
      val var217: Modifier = SurfacesKt.surface(
         SizeKt.height-3ABfNKs(
               `$this$Story_u24lambda_u247_u241`.weight(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)400)), 1.0F, false),
               Dp.constructor-impl((float)560)
            )
            .then(var169.getModifier()),
         Surf.Card,
         RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)24)) as Shape,
         false,
         false,
         `$composer`,
         48,
         12
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$ivxx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$ivxx`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var217);
      val `factory$iv$iv$ivxx`: Function0 = ComposeUiNode.Companion.getConstructor();
      val `$changed$iv$iv$ivxx`: Int = 6 or 896 and `$changed$iv$ivxx` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$ivxx`);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$ivxx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `measurePolicy$ivxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxx`, `localMap$iv$ivxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivxx`: Int = 14 and `$changed$iv$iv$ivxx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedxxx`: Int = 6 or 112 and 0 shr 6;
      val `$this$Story_u24lambda_u247_u241_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 627757369, "C213@10931L600,221@11588L36,211@10850L774,223@11678L535:Recap.kt#31dvcs");
      var10000 = Story$lambda$1(`progress$delegate`);
      var10001 = null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 435894063, "CC(remember):Recap.kt#9igjgp");
      val `$changed$ivxxx`: Any = `$composer`.rememberedValue();
      if (`$changed$ivxxx` === Composer.Companion.getEmpty()) {
         val var105: Function1 = RecapKt::Story$lambda$7$1$0$0$0;
         var10001 = null;
         `$composer`.updateRememberedValue(var105);
         var10002 = var105;
      } else {
         var10002 = `$changed$ivxxx`;
      }

      val `modifier$iv`: Function1 = var10002 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      AnimatedContentKt.AnimatedContent(
         var10000,
         var10001,
         `modifier$iv`,
         null,
         "recap",
         null,
         ComposableLambdaKt.rememberComposableLambda(-824108787, true, RecapKt::Story$lambda$7$1$0$1, `$composer`, 54) as Function4,
         `$composer`,
         1597824,
         42
      );
      val var236: Modifier = PaddingKt.padding-3ABfNKs(
         SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)18)
      );
      val var229: androidx.compose.foundation.layout.Arrangement.Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)5)) as androidx.compose.foundation.layout.Arrangement.Horizontal;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$ivxxx`: MeasurePolicy = RowKt.rowMeasurePolicy(var229, Alignment.Companion.getTop(), `$composer`, 14 and 54 shr 3 or 112 and 54 shr 3);
      val `$changed$iv$ivxxx`: Int = 112 and 54 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var236);
      val `factory$iv$iv$ivxxx`: Function0 = ComposeUiNode.Companion.getConstructor();
      val `$changed$iv$iv$ivxxx`: Int = 6 or 896 and `$changed$iv$ivxxx` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$ivxxx`);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$ivxxx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `measurePolicy$ivxxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxx`, `localMap$iv$ivxxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxx`, `compositeKeyHash$iv$ivxxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `materialized$iv$ivxxx`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivxxxx`: Int = 14 and `$changed$iv$iv$ivxxx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedxxxx`: Int = 6 or 112 and 54 shr 6;
      val `$composerx`: Composer = `$composer`;
      val `$this$Story_u24lambda_u247_u241_u240_u242`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1422462463, "C:Recap.kt#31dvcs");
      `$composer`.startReplaceGroup(-45885886);
      ComposerKt.sourceInformation(`$composer`, "*225@11842L331");
      val var128: Byte = 6;

      for (int var129 = 0; var129 < var128; var129 += 1) {
         val var238: Modifier = BackgroundKt.background-bw27NRU$default(
            ClipKt.clip(
               SizeKt.height-3ABfNKs(
                  RowScope.weight$default(`$this$Story_u24lambda_u247_u241_u240_u242`, Modifier.Companion as Modifier, 1.0F, false, 2, null),
                  Dp.constructor-impl((float)4)
               ),
               RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)2)) as Shape
            ),
            Color.copy-wmQWz5c$default(skin.getText-0d7_KjU(), 0.15F, 0.0F, 0.0F, 0.0F, 14, null),
            null,
            2,
            null
         );
         ComposerKt.sourceInformationMarkerStart(
            `$composerx`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         val `measurePolicy$ivxxxx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
         val `$changed$iv$ivxxxx`: Int = 112 and 0 shl 3;
         ComposerKt.sourceInformationMarkerStart(
            `$composerx`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh"
         );
         val `compositeKeyHash$iv$ivxxxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composerx`, 0));
         val `localMap$iv$ivxxxx`: CompositionLocalMap = `$composerx`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivxxxx`: Modifier = ComposedModifierKt.materializeModifier(`$composerx`, var238);
         val `factory$iv$iv$ivxxxx`: Function0 = ComposeUiNode.Companion.getConstructor();
         val `$changed$iv$iv$ivxxxx`: Int = 6 or 896 and `$changed$iv$ivxxxx` shl 6;
         ComposerKt.sourceInformationMarkerStart(`$composerx`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
         if (`$composerx`.getApplier() !is Applier) {
            ComposablesKt.invalidApplier();
         }

         `$composerx`.startReusableNode();
         if (`$composerx`.getInserting()) {
            `$composerx`.createNode(`factory$iv$iv$ivxxxx`);
         } else {
            `$composerx`.useNode();
         }

         val `$this$Layout_u24lambda_u240$iv$ivxxxx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composerx`);
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$ivxxxx`, `measurePolicy$ivxxxx`, ComposeUiNode.Companion.getSetMeasurePolicy()
         );
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$ivxxxx`, `localMap$iv$ivxxxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$ivxxxx`, `compositeKeyHash$iv$ivxxxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxxxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxxx`, `materialized$iv$ivxxxx`, ComposeUiNode.Companion.getSetModifier());
         val `$changed$ivxxxxx`: Int = 14 and `$changed$iv$iv$ivxxxx` shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composerx`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         val `$changedxxxxx`: Int = 6 or 112 and 0 shr 6;
         val `$this$Story_u24lambda_u247_u241_u240_u242_u240_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
         ComposerKt.sourceInformationMarkerStart(`$composerx`, 1756195574, "C227@12078L69:Recap.kt#31dvcs");
         BoxKt.Box(
            BackgroundKt.background-bw27NRU$default(
               SizeKt.fillMaxWidth(
                  SizeKt.fillMaxHeight$default(Modifier.Companion as Modifier, 0.0F, 1, null),
                  if (var129 < Story$lambda$1(var166)) 1.0F else (if (var129 == Story$lambda$1(var166)) Story$lambda$4(var167) else 0.0F)
               ),
               skin.getInk-0d7_KjU(),
               null,
               2,
               null
            ),
            `$composerx`,
            0
         );
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
         `$composerx`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
      }

      `$composerx`.endReplaceGroup();
      ComposerKt.sourceInformationMarkerEnd(`$composerx`);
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
      SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)16)), `$composer`, 6);
      var10000 = "Bagikan sebagai gambar";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -699742150, "CC(remember):Recap.kt#9igjgp");
      val `invalid$ivxxxx`: Boolean = ((`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(stats)) or (`$dirty` and 112) == 32;
      val `it$ivxxxxx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivxxxx` && `it$ivxxxxx` != Composer.Companion.getEmpty()) {
         var10001 = (Stats)`it$ivxxxxx`;
      } else {
         val var259: Function0 = RecapKt::Story$lambda$7$1$1$0;
         var10000 = "Bagikan sebagai gambar";
         `$composer`.updateRememberedValue(var259);
         var10001 = var259;
      }

      val var219: Function0 = var10001 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill((java.lang.String)var10000, var219, null, ShareKt.getShare(Rounded.INSTANCE), true, false, false, `$composer`, 24582, 100);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)18)), `$composer`, 6);
      var10000 = KeyboardArrowRightKt.getKeyboardArrowRight(androidx.compose.material.icons.Icons.AutoMirrored.Rounded.INSTANCE);
      var var261: java.lang.String = "Berikutnya";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1627453623, "CC(remember):Recap.kt#9igjgp");
      `invalid$ivxxx` = `$composer`.changed(var166) or `$composer`.changed(var167);
      `it$ivxxx` = `$composer`.rememberedValue();
      if (!`invalid$ivxxx` && `it$ivxxx` != Composer.Companion.getEmpty()) {
         var10002 = `it$ivxxx`;
      } else {
         val var206: Function0 = RecapKt::Story$lambda$7$2$0;
         var261 = "Berikutnya";
         `$composer`.updateRememberedValue(var206);
         var10002 = var206;
      }

      `$this$dp$iv` = var10002 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.IconBtn-XW89MRY(
         (ImageVector)var10000,
         var261,
         `$this$dp$iv`,
         null,
         null,
         Dp.constructor-impl((float)46),
         Dp.constructor-impl((float)28),
         Story$lambda$1(var166) < 5,
         false,
         `$composer`,
         1769520,
         280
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

   val var255: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var255 != null) {
      var255.updateScope(RecapKt::Story$lambda$8);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1290005821, startOffset = 12660, endOffset = 16760)
private fun SlideBody(i: Int, stats: Stats, period: String) {
   `$composer` = `$composer`.startRestartGroup(1290005821);
   ComposerKt.sourceInformation(`$composer`, "C(SlideBody)N(i,stats,period)242@12739L7,243@12751L4007:Recap.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(i)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if ((if ((`$changed` and 64) == 0) `$composer`.changed(stats) else `$composer`.changedInstance(stats))) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(period)) 256 else 128;
   }

   if (`$composer`.shouldExecute((`$dirty` and 147) != 146, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1290005821, `$dirty`, -1, "com.auralys.desktop.SlideBody (Recap.kt:241)");
      }

      val `this_$iv`: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `verticalArrangement$iv`: Any = `$composer`.consume(`this_$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `verticalArrangement$iv` as Skin;
      val var123: Modifier = PaddingKt.padding-VpY3zN4(
         SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)30), Dp.constructor-impl((float)52)
      );
      val var125: Horizontal = Alignment.Companion.getCenterHorizontally();
      `verticalArrangement$iv` = Arrangement.INSTANCE.getCenter() as Vertical;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         (Vertical)`verticalArrangement$iv`, var125, `$composer`, 14 and 438 shr 3 or 112 and 438 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 438 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var123);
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
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 438 shr 6;
      val `$composerx`: Composer = `$composer`;
      val `$this$SlideBody_u24lambda_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 551088580, "C:Recap.kt#31dvcs");
      switch (i) {
         case 0:
            `$composer`.startReplaceGroup(551010769);
            ComposerKt.sourceInformation(`$composer`, "246@12978L49,247@13044L190,248@13251L109");
            TextKt.Text-Nvy7gAk(
               period,
               null,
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
               T.INSTANCE.getSmall(),
               `$composer`,
               14 and `$dirty` shr 6,
               0,
               131066
            );
            TextKt.Text-Nvy7gAk(
               StringsKt.replace$default("Ini kamu\\ndalam musik", "\\n", "\n", false, 4, null),
               PaddingKt.padding-VpY3zN4$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)14), 1, null),
               0L,
               null,
               0L,
               null,
               null,
               null,
               0L,
               null,
               TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()),
               0L,
               0,
               false,
               0,
               0,
               null,
               TextStyle.copy-p1EtxEg$default(
                  T.INSTANCE.getDisplay(),
                  0L,
                  TextUnitKt.getSp(44),
                  null,
                  null,
                  null,
                  null,
                  null,
                  0L,
                  null,
                  null,
                  null,
                  0L,
                  null,
                  null,
                  null,
                  0,
                  0,
                  TextUnitKt.getSp(50),
                  null,
                  null,
                  null,
                  0,
                  0,
                  null,
                  16646141,
                  null
               ),
               `$composer`,
               48,
               0,
               130044
            );
            TextKt.Text-Nvy7gAk(
               "Apa yang paling sering kamu putar.",
               null,
               skin.getMuted-0d7_KjU(),
               null,
               0L,
               null,
               null,
               null,
               0L,
               null,
               TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()),
               0L,
               0,
               false,
               0,
               0,
               null,
               T.INSTANCE.getSmall(),
               `$composer`,
               6,
               0,
               130042
            );
            `$composer`.endReplaceGroup();
            break;
         case 1:
            `$composer`.startReplaceGroup(551447807);
            ComposerKt.sourceInformation(`$composer`, "251@13410L62,252@13501L34,253@13574L92,253@13552L114,254@13683L139,255@13839L32,256@13888L178");
            TextKt.Text-Nvy7gAk(
               "Kamu mendengarkan",
               null,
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
               T.INSTANCE.getSmall(),
               `$composer`,
               6,
               0,
               131066
            );
            ComposerKt.sourceInformationMarkerStart(`$composer`, 156338805, "CC(remember):Recap.kt#9igjgp");
            var var180: Boolean = (`$dirty` and 112) == 32 || (`$dirty` and 64) != 0 && `$composer`.changed(stats);
            var var173: Any = `$composer`.rememberedValue();
            var var246: Any;
            if (!var180 && var173 != Composer.Companion.getEmpty()) {
               var246 = var173;
            } else {
               val var187: Any = AnimatableKt.Animatable$default(0.0F, 0.0F, 2, null);
               `$composer`.updateRememberedValue(var187);
               var246 = var187;
            }

            val var145: Animatable = var246 as Animatable;
            ComposerKt.sourceInformationMarkerEnd(`$composer`);
            var246 = stats;
            ComposerKt.sourceInformationMarkerStart(`$composer`, 156341199, "CC(remember):Recap.kt#9igjgp");
            var180 = `$composer`.changedInstance(var145) or ((`$dirty` and 112) == 32 || (`$dirty` and 64) != 0 && `$composer`.changedInstance(stats));
            var173 = `$composer`.rememberedValue();
            var var253: Any;
            if (!var180 && var173 != Composer.Companion.getEmpty()) {
               var253 = var173;
            } else {
               var253 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var145, stats, null) {
                  int label;

                  {
                     super(2, `$completionx`);
                     this.$shown = `$shown`;
                     this.$stats = `$stats`;
                  }

                  public final Object invokeSuspend(Object $result) {
                     val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure(`$result`);
                           val var10000: Animatable = this.$shown;
                           val var10001: java.lang.Float = Boxing.boxFloat((float)this.$stats.getTotalMinutes());
                           val var10002: AnimationSpec = AnimationSpecKt.tween$default(1600, 0, EasingKt.getFastOutSlowInEasing(), 2, null) as AnimationSpec;
                           val var10005: Continuation = this as Continuation;
                           this.label = 1;
                           if (Animatable.animateTo$default(var10000, var10001, var10002, null, null, var10005, 12, null) === var2) {
                              return var2;
                           }
                           break;
                        case 1:
                           ResultKt.throwOnFailure(`$result`);
                           break;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     return Unit.INSTANCE;
                  }

                  public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                     return (new <anonymous constructor>(this.$shown, this.$stats, `$completion`)) as Continuation<Unit>;
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                     return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                  }
               }) as Function2;
               var246 = stats;
               `$composer`.updateRememberedValue(var253);
               var253 = var253;
            }

            val var146: Function2 = var253 as Function2;
            ComposerKt.sourceInformationMarkerEnd(`$composer`);
            EffectsKt.LaunchedEffect(var246, var146, `$composer`, Stats.$stable or 14 and `$dirty` shr 3);
            TextKt.Text-Nvy7gAk(
               java.lang.String.valueOf((long)(var145.getValue() as java.lang.Number).floatValue()),
               PaddingKt.padding-VpY3zN4$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)6), 1, null),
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
                  T.INSTANCE.getDisplay(),
                  0L,
                  TextUnitKt.getSp(88),
                  null,
                  null,
                  null,
                  null,
                  null,
                  0L,
                  null,
                  null,
                  null,
                  0L,
                  null,
                  null,
                  null,
                  0,
                  0,
                  TextUnitKt.getSp(94),
                  null,
                  null,
                  null,
                  0,
                  0,
                  null,
                  16646141,
                  null
               ),
               `$composer`,
               48,
               0,
               131068
            );
            TextKt.Text-Nvy7gAk(
               "menit", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, T.INSTANCE.getSection(), `$composer`, 6, 0, 131070
            );
            TextKt.Text-Nvy7gAk(
               "${stats.getPlays()} putaran dari ${stats.getUniqueSongs()} lagu berbeda",
               PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)14), 0.0F, 0.0F, 13, null),
               skin.getMuted-0d7_KjU(),
               null,
               0L,
               null,
               null,
               null,
               0L,
               null,
               TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()),
               0L,
               0,
               false,
               0,
               0,
               null,
               T.INSTANCE.getSmall(),
               `$composer`,
               48,
               0,
               130040
            );
            `$composer`.endReplaceGroup();
            break;
         case 2:
            `$composer`.startReplaceGroup(552174664);
            ComposerKt.sourceInformation(`$composer`, "");
            val var144: Ranked = CollectionsKt.firstOrNull(stats.getTopSongs()) as Ranked;
            if (var144 == null) {
               `$composer`.startReplaceGroup(552174663);
               `$composer`.endReplaceGroup();
            } else {
               `$composer`.startReplaceGroup(552174664);
               ComposerKt.sourceInformation(`$composer`, "*259@14155L59,260@14231L84,261@14332L154,262@14503L67,263@14587L110");
               TextKt.Text-Nvy7gAk(
                  "Lagu favoritmu",
                  null,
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
                  T.INSTANCE.getSmall(),
                  `$composer`,
                  6,
                  0,
                  131066
               );
               ComponentsKt.Cover-y0ezcJw(
                  var144.getThumb(),
                  Dp.constructor-impl((float)220),
                  PaddingKt.padding-VpY3zN4$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)18), 1, null),
                  false,
                  null,
                  true,
                  `$composer`,
                  197040,
                  24
               );
               TextKt.Text-Nvy7gAk(
                  var144.getTitle(),
                  null,
                  0L,
                  null,
                  0L,
                  null,
                  null,
                  null,
                  0L,
                  null,
                  TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()),
                  0L,
                  TextOverflow.Companion.getEllipsis-gIe3tQ8(),
                  false,
                  2,
                  0,
                  null,
                  TextStyle.copy-p1EtxEg$default(
                     T.INSTANCE.getHeadline(),
                     0L,
                     TextUnitKt.getSp(26),
                     null,
                     null,
                     null,
                     null,
                     null,
                     0L,
                     null,
                     null,
                     null,
                     0L,
                     null,
                     null,
                     null,
                     0,
                     0,
                     TextUnitKt.getSp(31),
                     null,
                     null,
                     null,
                     0,
                     0,
                     null,
                     16646141,
                     null
                  ),
                  `$composer`,
                  0,
                  24960,
                  109566
               );
               TextKt.Text-Nvy7gAk(
                  var144.getSubtitle(),
                  null,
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
                  1,
                  0,
                  null,
                  T.INSTANCE.getSmall(),
                  `$composer`,
                  0,
                  24576,
                  114682
               );
               TextKt.Text-Nvy7gAk(
                  "Diputar ${var144.getCount()} kali",
                  PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)10), 0.0F, 0.0F, 13, null),
                  skin.getFaint-0d7_KjU(),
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
                  T.INSTANCE.getSmall(),
                  `$composer`,
                  48,
                  0,
                  131064
               );
               `$composer`.endReplaceGroup();
            }

            `$composer`.endReplaceGroup();
            break;
         case 3:
            `$composer`.startReplaceGroup(552799531);
            ComposerKt.sourceInformation(`$composer`, "");
            val var143: Ranked = CollectionsKt.firstOrNull(stats.getTopArtists()) as Ranked;
            if (var143 == null) {
               `$composer`.startReplaceGroup(552799530);
               `$composer`.endReplaceGroup();
            } else {
               `$composer`.startReplaceGroup(552799531);
               ComposerKt.sourceInformation(`$composer`, "*266@14788L58,267@14863L98,268@14978L111,269@15106L125");
               TextKt.Text-Nvy7gAk(
                  "Artis teratas",
                  null,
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
                  T.INSTANCE.getSmall(),
                  `$composer`,
                  6,
                  0,
                  131066
               );
               ComponentsKt.Cover-y0ezcJw(
                  var143.getThumb(),
                  Dp.constructor-impl((float)200),
                  PaddingKt.padding-VpY3zN4$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)18), 1, null),
                  true,
                  null,
                  true,
                  `$composer`,
                  200112,
                  16
               );
               TextKt.Text-Nvy7gAk(
                  var143.getTitle(),
                  null,
                  0L,
                  null,
                  0L,
                  null,
                  null,
                  null,
                  0L,
                  null,
                  TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()),
                  0L,
                  TextOverflow.Companion.getEllipsis-gIe3tQ8(),
                  false,
                  2,
                  0,
                  null,
                  T.INSTANCE.getHeadline(),
                  `$composer`,
                  0,
                  24960,
                  109566
               );
               TextKt.Text-Nvy7gAk(
                  "${var143.getCount()} putaran • ${var143.getMinutes()} menit",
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
                  T.INSTANCE.getSmall(),
                  `$composer`,
                  48,
                  0,
                  131064
               );
               `$composer`.endReplaceGroup();
            }

            `$composer`.endReplaceGroup();
            break;
         case 4:
            `$composer`.startReplaceGroup(553310969);
            ComposerKt.sourceInformation(`$composer`, "272@15281L102,*274@15468L681");
            TextKt.Text-Nvy7gAk(
               "Lima teratas",
               PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, 0.0F, 0.0F, Dp.constructor-impl((float)14), 7, null),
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
               T.INSTANCE.getSmall(),
               `$composer`,
               54,
               0,
               131064
            );
            val var132: java.lang.Iterable = CollectionsKt.take(stats.getTopSongs(), 5);
            var `index$iv`: Int = 0;

            for (Object item$iv : $this$forEachIndexed$iv) {
               val var163: Int = `index$iv`++;
               if (var163 < 0) {
                  CollectionsKt.throwIndexOverflow();
               }

               val var183: Ranked = var155 as Ranked;
               val var199: Modifier = PaddingKt.padding-VpY3zN4$default(
                  SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), 0.0F, Dp.constructor-impl((float)6), 1, null
               );
               val `verticalAlignment$iv`: androidx.compose.ui.Alignment.Vertical = Alignment.Companion.getCenterVertically();
               ComposerKt.sourceInformationMarkerStart(
                  `$composerx`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
               );
               val `measurePolicy$ivx`: MeasurePolicy = RowKt.rowMeasurePolicy(
                  Arrangement.INSTANCE.getStart(), `verticalAlignment$iv`, `$composerx`, 14 and 390 shr 3 or 112 and 390 shr 3
               );
               val `$changed$iv$ivx`: Int = 112 and 390 shl 3;
               ComposerKt.sourceInformationMarkerStart(
                  `$composerx`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh"
               );
               val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composerx`, 0));
               val `localMap$iv$ivx`: CompositionLocalMap = `$composerx`.getCurrentCompositionLocalMap();
               val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composerx`, var199);
               val `factory$iv$iv$ivx`: Function0 = ComposeUiNode.Companion.getConstructor();
               val `$changed$iv$iv$ivx`: Int = 6 or 896 and `$changed$iv$ivx` shl 6;
               ComposerKt.sourceInformationMarkerStart(
                  `$composerx`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp"
               );
               if (`$composerx`.getApplier() !is Applier) {
                  ComposablesKt.invalidApplier();
               }

               `$composerx`.startReusableNode();
               if (`$composerx`.getInserting()) {
                  `$composerx`.createNode(`factory$iv$iv$ivx`);
               } else {
                  `$composerx`.useNode();
               }

               val `$this$Layout_u24lambda_u240$iv$ivx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composerx`);
               androidx.compose.runtime.Updater.set-impl(
                  `$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy()
               );
               androidx.compose.runtime.Updater.set-impl(
                  `$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
               );
               androidx.compose.runtime.Updater.set-impl(
                  `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
               );
               androidx.compose.runtime.Updater.reconcile-impl(
                  `$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
               );
               androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
               val `$changed$ivx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
               ComposerKt.sourceInformationMarkerStart(`$composerx`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
               val `$changedxx`: Int = 6 or 112 and 390 shr 6;
               val `$this$SlideBody_u24lambda_u240_u244_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
               ComposerKt.sourceInformationMarkerStart(`$composerx`, 1260068847, "C275@15596L114,276@15735L21,277@15781L29,278@15835L292:Recap.kt#31dvcs");
               TextKt.Text-Nvy7gAk(
                  java.lang.String.valueOf(var163 + 1),
                  SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)30)),
                  if (var163 == 0) skin.getText-0d7_KjU() else skin.getFaint-0d7_KjU(),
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
                  T.INSTANCE.getTitle(),
                  `$composerx`,
                  48,
                  0,
                  131064
               );
               ComponentsKt.Cover-y0ezcJw(var183.getThumb(), Dp.constructor-impl((float)44), null, false, null, false, `$composerx`, 48, 60);
               SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)12)), `$composerx`, 6);
               val var224: Modifier = RowScope.weight$default(`$this$SlideBody_u24lambda_u240_u244_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null);
               ComposerKt.sourceInformationMarkerStart(
                  `$composerx`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
               );
               val `measurePolicy$ivxx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
                  Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composerx`, 14 and 0 shr 3 or 112 and 0 shr 3
               );
               val `$changed$iv$ivxx`: Int = 112 and 0 shl 3;
               ComposerKt.sourceInformationMarkerStart(
                  `$composerx`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh"
               );
               val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composerx`, 0));
               val `localMap$iv$ivxx`: CompositionLocalMap = `$composerx`.getCurrentCompositionLocalMap();
               val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composerx`, var224);
               val `factory$iv$iv$ivxx`: Function0 = ComposeUiNode.Companion.getConstructor();
               val `$changed$iv$iv$ivxx`: Int = 6 or 896 and `$changed$iv$ivxx` shl 6;
               ComposerKt.sourceInformationMarkerStart(
                  `$composerx`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp"
               );
               if (`$composerx`.getApplier() !is Applier) {
                  ComposablesKt.invalidApplier();
               }

               `$composerx`.startReusableNode();
               if (`$composerx`.getInserting()) {
                  `$composerx`.createNode(`factory$iv$iv$ivxx`);
               } else {
                  `$composerx`.useNode();
               }

               val `$this$Layout_u24lambda_u240$iv$ivxx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composerx`);
               androidx.compose.runtime.Updater.set-impl(
                  `$this$Layout_u24lambda_u240$iv$ivxx`, `measurePolicy$ivxx`, ComposeUiNode.Companion.getSetMeasurePolicy()
               );
               androidx.compose.runtime.Updater.set-impl(
                  `$this$Layout_u24lambda_u240$iv$ivxx`, `localMap$iv$ivxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
               );
               androidx.compose.runtime.Updater.set-impl(
                  `$this$Layout_u24lambda_u240$iv$ivxx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
               );
               androidx.compose.runtime.Updater.reconcile-impl(
                  `$this$Layout_u24lambda_u240$iv$ivxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
               );
               androidx.compose.runtime.Updater.set-impl(
                  `$this$Layout_u24lambda_u240$iv$ivxx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetModifier()
               );
               val `$changed$ivxx`: Int = 14 and `$changed$iv$iv$ivxx` shr 6;
               ComposerKt.sourceInformationMarkerStart(`$composerx`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
               val `$changedxxx`: Int = 6 or 112 and 0 shr 6;
               val `$this$SlideBody_u24lambda_u240_u244_u240_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
               ComposerKt.sourceInformationMarkerStart(`$composerx`, 1590598300, "C279@15893L78,280@16000L101:Recap.kt#31dvcs");
               TextKt.Text-Nvy7gAk(
                  var183.getTitle(),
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
                  TextOverflow.Companion.getEllipsis-gIe3tQ8(),
                  false,
                  1,
                  0,
                  null,
                  T.INSTANCE.getTitle(),
                  `$composerx`,
                  0,
                  24960,
                  110590
               );
               TextKt.Text-Nvy7gAk(
                  var183.getSubtitle(),
                  null,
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
                  TextOverflow.Companion.getEllipsis-gIe3tQ8(),
                  false,
                  1,
                  0,
                  null,
                  T.INSTANCE.getSmall(),
                  `$composerx`,
                  0,
                  24960,
                  110586
               );
               ComposerKt.sourceInformationMarkerEnd(`$composerx`);
               ComposerKt.sourceInformationMarkerEnd(`$composerx`);
               `$composerx`.endNode();
               ComposerKt.sourceInformationMarkerEnd(`$composerx`);
               ComposerKt.sourceInformationMarkerEnd(`$composerx`);
               ComposerKt.sourceInformationMarkerEnd(`$composerx`);
               ComposerKt.sourceInformationMarkerEnd(`$composerx`);
               ComposerKt.sourceInformationMarkerEnd(`$composerx`);
               `$composerx`.endNode();
               ComposerKt.sourceInformationMarkerEnd(`$composerx`);
               ComposerKt.sourceInformationMarkerEnd(`$composerx`);
               ComposerKt.sourceInformationMarkerEnd(`$composerx`);
            }

            `$composerx`.endReplaceGroup();
            break;
         default:
            `$composer`.startReplaceGroup(554230739);
            ComposerKt.sourceInformation(`$composer`, "286@16220L135,287@16372L85,288@16474L46,289@16537L191");
            IconKt.Icon-ww6aTOc(
               LocalFireDepartmentKt.getLocalFireDepartment(Rounded.INSTANCE),
               null,
               SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)80)),
               if (stats.getActiveToday()) skin.getText-0d7_KjU() else skin.getFaint-0d7_KjU(),
               `$composer`,
               432,
               0
            );
            TextKt.Text-Nvy7gAk(
               java.lang.String.valueOf(stats.getStreak()),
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
                  T.INSTANCE.getDisplay(),
                  0L,
                  TextUnitKt.getSp(80),
                  null,
                  null,
                  null,
                  null,
                  null,
                  0L,
                  null,
                  null,
                  null,
                  0L,
                  null,
                  null,
                  null,
                  0,
                  0,
                  TextUnitKt.getSp(86),
                  null,
                  null,
                  null,
                  0,
                  0,
                  null,
                  16646141,
                  null
               ),
               `$composer`,
               0,
               0,
               131070
            );
            TextKt.Text-Nvy7gAk(
               "hari berturut-turut",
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
               6,
               0,
               131070
            );
            TextKt.Text-Nvy7gAk(
               "Terpanjang ${stats.getLongestStreak()} hari • aktif di ${stats.getActiveDays()} hari",
               PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)14), 0.0F, 0.0F, 13, null),
               skin.getMuted-0d7_KjU(),
               null,
               0L,
               null,
               null,
               null,
               0L,
               null,
               TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()),
               0L,
               0,
               false,
               0,
               0,
               null,
               T.INSTANCE.getSmall(),
               `$composer`,
               48,
               0,
               130040
            );
            `$composer`.endReplaceGroup();
      }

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

   val var251: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var251 != null) {
      var251.updateScope(RecapKt::SlideBody$lambda$1);
   }
}

internal fun font(resource: String, size: Float): Font {
   var var2: Any;
   try {
      val var10001: InputStream = Engine.class.getResourceAsStream(resource);
      var2 = Result.constructor-impl(Font.createFont(0, var10001).deriveFont(0, size));
   } catch (var4: java.lang.Throwable) {
      var2 = Result.constructor-impl(ResultKt.createFailure(var4));
   }

   return (if (Result.isFailure-impl(var2)) new Font("SansSerif", 0, (int)size) else var2) as Font;
}

internal fun BufferedImage.centered(g: Graphics2D, text: String, y: Int) {
   g.drawString(text, (`$this$centered`.getWidth() - g.getFontMetrics().stringWidth(text)) / 2, y);
}

internal fun paintBrandBackground(g: Graphics2D, w: Int, h: Int, sunTop: Int, sunDiameter: Int) {
   g.setPaint(new GradientPaint(0.0F, 0.0F, new java.awt.Color(11, 34, 54), 0.0F, (float)h, new java.awt.Color(7, 19, 31)));
   g.fillRect(0, 0, w, h);
   val s: Float = sunDiameter / 380.0F;
   val left: Int = (w - sunDiameter) / 2;
   val dome: java.awt.geom.Ellipse2D.Float = new java.awt.geom.Ellipse2D.Float((w - sunDiameter) / 2, sunTop, sunDiameter, sunDiameter);
   val old: java.awt.Shape = g.getClip();
   g.setClip(dome);
   g.setPaint(new GradientPaint(0.0F, (float)sunTop, new java.awt.Color(106, 209, 242), 0.0F, (float)sunTop + 176.0F * s, new java.awt.Color(47, 143, 224)));

   val var17: java.lang.Iterable;
   for (Object element$iv : var17) {
      val a: Float = ((`element$iv` as Pair).component1() as java.lang.Number).floatValue();
      g.fillRect(
         left,
         (int)((float)sunTop + a * s),
         sunDiameter,
         RangesKt.coerceAtLeast((int)((((`element$iv` as Pair).component2() as java.lang.Number).floatValue() - a) * s), 1)
      );
   }

   g.setClip(old);
   g.setColor(new java.awt.Color(47, 143, 224));
   g.fillRoundRect(
      (int)((float)left + (float)sunDiameter * 0.18F),
      (int)((float)sunTop + 196.0F * s),
      (int)((float)sunDiameter * 0.64F),
      RangesKt.coerceAtLeast((int)(8.0F * s), 2),
      (int)(8.0F * s),
      (int)(8.0F * s)
   );
}

public fun renderRecap(stats: Stats, period: String): BufferedImage {
   var img: BufferedImage;
   var g: Graphics2D;
   var foam: java.awt.Color;
   var top: Ranked;
   var var34: BufferedImage;
   label67: {
      img = new BufferedImage(1080, 1920, 1);
      g = img.createGraphics();
      g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
      g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
      g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
      paintBrandBackground(g, 1080, 1920, 90, 340);
      foam = new java.awt.Color(234, 248, 253);
      g.setColor(new java.awt.Color(255, 255, 255, 200));
      g.setFont(font("/fonts/PlusJakartaSans-SemiBold.ttf", 34.0F));
      centered(img, g, "Recap $period", 330);
      g.setColor(foam);
      g.setFont(font("/fonts/PlusJakartaSans-ExtraBold.ttf", 190.0F));
      centered(img, g, java.lang.String.valueOf(stats.getTotalMinutes()), 540);
      g.setFont(font("/fonts/PlusJakartaSans-Bold.ttf", 54.0F));
      centered(img, g, "menit mendengarkan", 614);
      g.setFont(font("/fonts/PlusJakartaSans-Medium.ttf", 32.0F));
      g.setColor(new java.awt.Color(234, 248, 253, 200));
      centered(img, g, "${stats.getPlays()} putaran  •  ${stats.getUniqueSongs()} lagu berbeda", 668);
      top = CollectionsKt.firstOrNull(stats.getTopSongs()) as Ranked;
      if (top != null) {
         val var10000: java.lang.String = top.getThumb();
         if (var10000 != null) {
            val var11: java.lang.String = var10000;

            var var13: Any;
            try {
               val var35: URI = new URI;
               var var10002: java.lang.String = ComponentsKt.sized(var11, 600);
               if (var10002 == null) {
                  var10002 = var11;
               }

               var35./* $VF: Unable to resugar constructor */<init>(var10002);
               var13 = Result.constructor-impl(ImageIO.read(var35.toURL()));
            } catch (var20: java.lang.Throwable) {
               var13 = Result.constructor-impl(ResultKt.createFailure(var20));
            }

            var34 = (if (Result.isFailure-impl(var13)) null else var13) as BufferedImage;
            break label67;
         }
      }

      var34 = null;
   }

   var var21: Int = 740;
   if (var34 != null) {
      val var24: Int = (1080 - 400) / 2;
      g.setColor(new java.awt.Color(0, 0, 0, 90));
      g.fillRoundRect(var24 + 8, 740 + 14, 400, 400, 40, 40);
      val var28: java.awt.Shape = g.getClip();
      g.setClip(new java.awt.geom.RoundRectangle2D.Float((float)var24, (float)740, (float)400, (float)400, 40.0F, 40.0F));
      g.drawImage(var34, var24, 740, 400, 400, null);
      g.setClip(var28);
      var21 = 740 + 400 + 70;
   }

   if (top != null) {
      g.setColor(foam);
      g.setFont(font("/fonts/PlusJakartaSans-Bold.ttf", 50.0F));
      centered(img, g, StringsKt.take(top.getTitle(), 34), var21);
      g.setFont(font("/fonts/PlusJakartaSans-Medium.ttf", 30.0F));
      g.setColor(new java.awt.Color(234, 248, 253, 190));
      centered(img, g, "${StringsKt.take(top.getSubtitle(), 40)}  •  ${top.getCount()}x diputar", var21 + 50);
      var21 += 130;
   }

   g.setFont(font("/fonts/PlusJakartaSans-SemiBold.ttf", 30.0F));
   g.setColor(new java.awt.Color(255, 255, 255, 190));
   centered(img, g, "Artis teratas", var21);
   g.setFont(font("/fonts/PlusJakartaSans-Bold.ttf", 42.0F));
   g.setColor(foam);
   val var23: java.lang.Iterable = CollectionsKt.take(stats.getTopArtists(), 3);
   var var29: Int = 0;

   for (Object item$iv : $this$forEachIndexed$iv) {
      val var15: Int = var29++;
      if (var15 < 0) {
         CollectionsKt.throwIndexOverflow();
      }

      centered(img, g, "${var15 + 1}.  ${StringsKt.take((`item$iv` as Ranked).getTitle(), 28)}", var21 + 64 + var15 * 58);
   }

   var21 = var21 + 274;
   g.setFont(font("/fonts/PlusJakartaSans-Medium.ttf", 32.0F));
   g.setColor(new java.awt.Color(234, 248, 253, 220));
   centered(img, g, "${stats.getStreak()} hari berturut-turut  •  terpanjang ${stats.getLongestStreak()}", var21);

   var var26: Any;
   try {
      var26 = Result.constructor-impl(ImageIO.read(Engine.class.getResourceAsStream("/logo.png")));
   } catch (var19: java.lang.Throwable) {
      var26 = Result.constructor-impl(ResultKt.createFailure(var19));
   }

   var34 = (if (Result.isFailure-impl(var26)) null else var26) as BufferedImage;
   if (var34 != null) {
      g.drawImage(var34, 1080 / 2 - 150, 1920 - 150, 64, 64, null);
      g.setFont(font("/fonts/PlusJakartaSans-ExtraBold.ttf", 42.0F));
      g.setColor(foam);
      g.drawString("Auralys", 1080 / 2 - 70, 1920 - 103);
   }

   g.dispose();
   return img;
}

public fun shareRecap(stats: Stats, period: String) {
   shareImage("Recap-Auralys.png", "Recap tersimpan dan disalin", RecapKt::shareRecap$lambda$0);
}

public fun shareImage(fileName: String, doneMessage: String, render: () -> BufferedImage) {
   Toasts.show$default(Toasts.INSTANCE, "Membuat gambar…", false, null, null, 14, null);
   val var3: Thread = new Thread(RecapKt::shareImage$lambda$0);
   var3.setDaemon(true);
   var3.start();
}

fun `RecapScreen$lambda$3`(`$range$delegate`: MutableIntState): Int {
   return (`$range$delegate` as IntState).getIntValue();
}

fun `RecapScreen$lambda$4`(`$range$delegate`: MutableIntState, var1: Int) {
   `$range$delegate`.setIntValue(var1);
}

fun `RecapScreen$lambda$8`(`$watching$delegate`: MutableState<java.lang.Boolean>): Boolean {
   return (`$watching$delegate` as State).getValue() as java.lang.Boolean;
}

fun `RecapScreen$lambda$9`(`$watching$delegate`: MutableState<java.lang.Boolean>, var1: Boolean) {
   `$watching$delegate`.setValue(var1);
}

fun `RecapScreen$lambda$11`(`$allSongs$delegate`: MutableState<java.lang.Boolean>): Boolean {
   return (`$allSongs$delegate` as State).getValue() as java.lang.Boolean;
}

fun `RecapScreen$lambda$12`(`$allSongs$delegate`: MutableState<java.lang.Boolean>, var1: Boolean) {
   `$allSongs$delegate`.setValue(var1);
}

fun `RecapScreen$lambda$14`(`$allArtists$delegate`: MutableState<java.lang.Boolean>): Boolean {
   return (`$allArtists$delegate` as State).getValue() as java.lang.Boolean;
}

fun `RecapScreen$lambda$15`(`$allArtists$delegate`: MutableState<java.lang.Boolean>, var1: Boolean) {
   `$allArtists$delegate`.setValue(var1);
}

fun `Story$lambda$1`(`$index$delegate`: MutableIntState): Int {
   return (`$index$delegate` as IntState).getIntValue();
}

fun `Story$lambda$2`(`$index$delegate`: MutableIntState, var1: Int) {
   `$index$delegate`.setIntValue(var1);
}

fun `Story$lambda$4`(`$progress$delegate`: MutableFloatState): Float {
   return (`$progress$delegate` as FloatState).getFloatValue();
}

fun `Story$lambda$5`(`$progress$delegate`: MutableFloatState, var1: Float) {
   `$progress$delegate`.setFloatValue(var1);
}

fun `RecapScreen$lambda$16$0$0$0`(`$watching$delegate`: MutableState): Unit {
   RecapScreen$lambda$9(`$watching$delegate`, false);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -952950899, startOffset = 4504, endOffset = 4543)
fun `RecapScreen$lambda$16$0`(`$watching$delegate`: MutableState, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C95@4520L20,95@4506L35:Recap.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-952950899, `$changed`, -1, "com.auralys.desktop.RecapScreen.<anonymous>.<anonymous> (Recap.kt:95)");
      }

      var var10000: java.lang.String = "Tutup";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -957779359, "CC(remember):Recap.kt#9igjgp");
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var12: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         var12 = RecapKt::RecapScreen$lambda$16$0$0$0;
         var10000 = "Tutup";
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

fun `RecapScreen$lambda$17`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   RecapScreen(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `RecapScreen$lambda$18$0$0$0$0$0$0`(`$i`: Int, `$range$delegate`: MutableIntState, `$allSongs$delegate`: MutableState, `$allArtists$delegate`: MutableState): Unit {
   RecapScreen$lambda$4(`$range$delegate`, `$i`);
   RecapScreen$lambda$12(`$allSongs$delegate`, false);
   RecapScreen$lambda$15(`$allArtists$delegate`, false);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1385547899, startOffset = 4765, endOffset = 5117)
fun `RecapScreen$lambda$18$0$0`(
   `$periods`: java.util.List,
   `$range$delegate`: MutableIntState,
   `$allSongs$delegate`: MutableState,
   `$allArtists$delegate`: MutableState,
   `$this$item`: LazyItemScope,
   `$composer`: Composer,
   `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C102@4779L19,103@4841L21,103@4811L296:Recap.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1385547899, `$changed`, -1, "com.auralys.desktop.RecapScreen.<anonymous>.<anonymous>.<anonymous> (Recap.kt:102)");
      }

      ComponentsKt.PageHeader("Recap", null, null, null, `$composer`, 6, 14);
      val var55: Modifier = PaddingKt.padding-VpY3zN4(
         ScrollKt.horizontalScroll$default(Modifier.Companion as Modifier, ScrollKt.rememberScrollState(0, `$composer`, 0, 1), false, null, false, 14, null),
         ComponentsKt.getGutter(),
         Dp.constructor-impl((float)8)
      );
      val var57: androidx.compose.foundation.layout.Arrangement.Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as androidx.compose.foundation.layout.Arrangement.Horizontal;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(var57, Alignment.Companion.getTop(), `$composer`, 14 and 48 shr 3 or 112 and 48 shr 3);
      val `$changed$iv$iv`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var55);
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
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 48 shr 6;
      val `$composerx`: Composer = `$composer`;
      val `$this$RecapScreen_u24lambda_u2418_u240_u240_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -458422582, "C:Recap.kt#31dvcs");
      `$composer`.startReplaceGroup(-1815902895);
      ComposerKt.sourceInformation(`$composer`, "*104@5040L51,104@5014L77");
      val `$this$forEachIndexed$iv`: java.lang.Iterable = `$periods`;
      var `index$iv`: Int = 0;

      for (Object item$iv : $this$forEachIndexed$iv) {
         val var40: Int = `index$iv`++;
         if (var40 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         val var60: java.lang.String = (`item$iv` as Period).getLabel();
         val var61: Boolean = RecapScreen$lambda$3(`$range$delegate`) == var40;
         ComposerKt.sourceInformationMarkerStart(`$composerx`, 2104360978, "CC(remember):Recap.kt#9igjgp");
         val `invalid$iv`: Boolean = `$composerx`.changed(var40);
         val `it$iv`: Any = `$composerx`.rememberedValue();
         val var10002: Any;
         if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
            var10002 = `it$iv`;
         } else {
            val var52: Function0 = RecapKt::RecapScreen$lambda$18$0$0$0$0$0$0;
            `$composerx`.updateRememberedValue(var52);
            var10002 = var52;
         }

         val var54: Function0 = var10002 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
         WidgetsKt.Chip(var60, var61, var54, `$composerx`, 0);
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

fun `RecapScreen$lambda$18$0$1$0$0`(`$watching$delegate`: MutableState): Unit {
   RecapScreen$lambda$9(`$watching$delegate`, true);
   return Unit.INSTANCE;
}

fun `RecapScreen$lambda$18$0$1$1$0`(`$stats`: Stats, `$period`: Period): Unit {
   shareRecap(`$stats`, `$period`.getLabel());
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 732670844, startOffset = 5330, endOffset = 5442)
fun `RecapScreen$lambda$18$0$1`(
   `$stats`: Stats, `$period`: Period, `$watching$delegate`: MutableState, `$this$item`: LazyItemScope, `$composer`: Composer, `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C111@5373L19,111@5404L35,111@5332L108:Recap.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(732670844, `$changed`, -1, "com.auralys.desktop.RecapScreen.<anonymous>.<anonymous>.<anonymous> (Recap.kt:111)");
      }

      var var10000: Stats = `$stats`;
      val var10001: java.lang.String = `$period`.getLabel();
      ComposerKt.sourceInformationMarkerStart(`$composer`, -277954065, "CC(remember):Recap.kt#9igjgp");
      var `it$iv`: Any = `$composer`.rememberedValue();
      var var10002: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var16: Function0 = RecapKt::RecapScreen$lambda$18$0$1$0$0;
         var10000 = `$stats`;
         `$composer`.updateRememberedValue(var16);
         var10002 = var16;
      } else {
         var10002 = `it$iv`;
      }

      var var6: Function0 = var10002 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10002 = var6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -277953057, "CC(remember):Recap.kt#9igjgp");
      val var19: Boolean = `$composer`.changedInstance(`$stats`) or `$composer`.changed(`$period`);
      `it$iv` = `$composer`.rememberedValue();
      val var10003: Any;
      if (!var19 && `it$iv` != Composer.Companion.getEmpty()) {
         var10003 = `it$iv`;
      } else {
         val var17: Function0 = RecapKt::RecapScreen$lambda$18$0$1$1$0;
         var10002 = var6;
         `$composer`.updateRememberedValue(var17);
         var10003 = var17;
      }

      var6 = var10003 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      RecapHero(var10000, var10001, (Function0<Unit>)var10002, var6, `$composer`, 384 or Stats.$stable);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `RecapScreen$lambda$18$0$3$0$0`(`$allSongs$delegate`: MutableState): Unit {
   RecapScreen$lambda$12(`$allSongs$delegate`, !RecapScreen$lambda$11(`$allSongs$delegate`));
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1503573033, startOffset = 5982, endOffset = 6031)
fun `RecapScreen$lambda$18$0$3`(`$allSongs$delegate`: MutableState, `$this$item`: LazyItemScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C122@6005L24,122@5984L45:Recap.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1503573033, `$changed`, -1, "com.auralys.desktop.RecapScreen.<anonymous>.<anonymous>.<anonymous> (Recap.kt:122)");
      }

      val var10000: Boolean = RecapScreen$lambda$11(`$allSongs$delegate`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1824672497, "CC(remember):Recap.kt#9igjgp");
      val `it$iv`: Any = `$composer`.rememberedValue();
      val var10001: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var13: Function0 = RecapKt::RecapScreen$lambda$18$0$3$0$0;
         `$composer`.updateRememberedValue(var13);
         var10001 = var13;
      } else {
         var10001 = `it$iv`;
      }

      val var4: Function0 = var10001 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      MoreButton(var10000, var4, `$composer`, 48);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `RecapScreen$lambda$18$0$5$0$0`(`$allArtists$delegate`: MutableState): Unit {
   RecapScreen$lambda$15(`$allArtists$delegate`, !RecapScreen$lambda$14(`$allArtists$delegate`));
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1180417101, startOffset = 6431, endOffset = 6486)
fun `RecapScreen$lambda$18$0$5`(`$allArtists$delegate`: MutableState, `$this$item`: LazyItemScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C129@6456L28,129@6433L51:Recap.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1180417101, `$changed`, -1, "com.auralys.desktop.RecapScreen.<anonymous>.<anonymous>.<anonymous> (Recap.kt:129)");
      }

      val var10000: Boolean = RecapScreen$lambda$14(`$allArtists$delegate`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -509467089, "CC(remember):Recap.kt#9igjgp");
      val `it$iv`: Any = `$composer`.rememberedValue();
      val var10001: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var13: Function0 = RecapKt::RecapScreen$lambda$18$0$5$0$0;
         `$composer`.updateRememberedValue(var13);
         var10001 = var13;
      } else {
         var10001 = `it$iv`;
      }

      val var4: Function0 = var10001 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      MoreButton(var10000, var4, `$composer`, 48);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `RecapScreen$lambda$18$0`(
   `$stats`: Stats,
   `$periods`: java.util.List,
   `$range$delegate`: MutableIntState,
   `$allSongs$delegate`: MutableState,
   `$allArtists$delegate`: MutableState,
   `$period`: Period,
   `$watching$delegate`: MutableState,
   `$player`: PlayerController,
   `$this$LazyColumn`: LazyListScope
): Unit {
   LazyListScope.item$default(
      `$this$LazyColumn`, null, null, ComposableLambdaKt.composableLambdaInstance(-1385547899, true, RecapKt::RecapScreen$lambda$18$0$0) as Function3, 3, null
   );
   if (`$stats`.getPlays() == 0) {
      LazyListScope.item$default(`$this$LazyColumn`, null, null, ComposableSingletons$RecapKt.INSTANCE.getLambda$976368288$AuralysDesktop_app(), 3, null);
      return Unit.INSTANCE;
   } else {
      LazyListScope.item$default(
         `$this$LazyColumn`, null, null, ComposableLambdaKt.composableLambdaInstance(732670844, true, RecapKt::RecapScreen$lambda$18$0$1) as Function3, 3, null
      );
      LazyListScope.item$default(`$this$LazyColumn`, null, null, ComposableSingletons$RecapKt.INSTANCE.getLambda$91584701$AuralysDesktop_app(), 3, null);
      val songs: java.util.List = if (RecapScreen$lambda$11(`$allSongs$delegate`)) `$stats`.getTopSongs() else CollectionsKt.take(`$stats`.getTopSongs(), 5);
      `$this$LazyColumn`.items(
         songs.size(),
         null,
         new RecapKt$RecapScreen$lambda$18$0$$inlined$itemsIndexed$default$2(songs),
         ComposableLambdaKt.composableLambdaInstance(
            2039820996, true, new RecapKt$RecapScreen$lambda$18$0$$inlined$itemsIndexed$default$3(songs, `$player`, `$stats`)
         ) as Function4
      );
      if (`$stats`.getTopSongs().size() > 5) {
         LazyListScope.item$default(
            `$this$LazyColumn`,
            null,
            null,
            ComposableLambdaKt.composableLambdaInstance(-1503573033, true, RecapKt::RecapScreen$lambda$18$0$3) as Function3,
            3,
            null
         );
      }

      if (!`$stats`.getTopArtists().isEmpty()) {
         LazyListScope.item$default(`$this$LazyColumn`, null, null, ComposableSingletons$RecapKt.INSTANCE.getLambda$-2144659176$AuralysDesktop_app(), 3, null);
         val `items$iv`: java.util.List = if (RecapScreen$lambda$14(`$allArtists$delegate`))
            `$stats`.getTopArtists()
            else
            CollectionsKt.take(`$stats`.getTopArtists(), 5);
         `$this$LazyColumn`.items(
            `items$iv`.size(),
            null,
            new RecapKt$RecapScreen$lambda$18$0$$inlined$itemsIndexed$default$5(`items$iv`),
            ComposableLambdaKt.composableLambdaInstance(2039820996, true, new RecapKt$RecapScreen$lambda$18$0$$inlined$itemsIndexed$default$6(`items$iv`)) as Function4
         );
         if (`$stats`.getTopArtists().size() > 5) {
            LazyListScope.item$default(
               `$this$LazyColumn`,
               null,
               null,
               ComposableLambdaKt.composableLambdaInstance(-1180417101, true, RecapKt::RecapScreen$lambda$18$0$5) as Function3,
               3,
               null
            );
         }
      }

      return Unit.INSTANCE;
   }
}

fun `RecapScreen$lambda$19`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   RecapScreen(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `MoreButton$lambda$1`(`$expanded`: Boolean, `$onClick`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   MoreButton(`$expanded`, `$onClick`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `HeroButton$lambda$1`(
   `$label`: java.lang.String, `$icon`: ImageVector, `$onClick`: Function0, `$filled`: Boolean, `$$changed`: Int, `$composer`: Composer, `$force`: Int
): Unit {
   HeroButton(`$label`, `$icon`, `$onClick`, `$filled`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun DrawScope.`RecapHero$lambda$2$0$0`(): Unit {
   val d: Float = java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() and 4294967295L)) * 1.15F;
   BrandKt.drawStripedSun-PrpMGN8$default(
      `$this$Canvas`,
      java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() shr 32)) - d * 0.95F,
      java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() and 4294967295L)) * 0.08F,
      d,
      0L,
      0L,
      0L,
      0.9F,
      56,
      null
   );
   return Unit.INSTANCE;
}

fun `RecapHero$lambda$3`(
   `$stats`: Stats, `$label`: java.lang.String, `$onWatch`: Function0, `$onShare`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int
): Unit {
   RecapHero(`$stats`, `$label`, `$onWatch`, `$onShare`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `Story$lambda$7$0$0`(`$index$delegate`: MutableIntState, `$progress$delegate`: MutableFloatState): Unit {
   if (Story$lambda$1(`$index$delegate`) > 0) {
      Story$lambda$2(`$index$delegate`, Story$lambda$1(`$index$delegate`) + -1);
      Story$lambda$5(`$progress$delegate`, 0.0F);
   }

   return Unit.INSTANCE;
}

fun `Story$lambda$7$1$0$0$0$0`(it: Int): Int {
   return it / 5;
}

fun `Story$lambda$7$1$0$0$0$1`(it: Int): Int {
   return -it / 5;
}

fun `Story$lambda$7$1$0$0$0$2`(it: Int): Int {
   return -it / 5;
}

fun `Story$lambda$7$1$0$0$0$3`(it: Int): Int {
   return it / 5;
}

fun AnimatedContentTransitionScope.`Story$lambda$7$1$0$0$0`(): ContentTransform {
   return if ((`$this$AnimatedContent`.getTargetState() as java.lang.Number).intValue()
         > (`$this$AnimatedContent`.getInitialState() as java.lang.Number).intValue())
      AnimatedContentKt.togetherWith(
         EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(420, 0, null, 6, null) as FiniteAnimationSpec, 0.0F, 2, null)
            .plus(
               EnterExitTransitionKt.slideInHorizontally(
                  AnimationSpecKt.tween$default(420, 0, EasingKt.getFastOutSlowInEasing(), 2, null) as FiniteAnimationSpec, RecapKt::Story$lambda$7$1$0$0$0$0
               )
            ),
         EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(200, 0, null, 6, null) as FiniteAnimationSpec, 0.0F, 2, null)
            .plus(
               EnterExitTransitionKt.slideOutHorizontally(
                  AnimationSpecKt.tween$default(420, 0, null, 6, null) as FiniteAnimationSpec, RecapKt::Story$lambda$7$1$0$0$0$1
               )
            )
      )
      else
      AnimatedContentKt.togetherWith(
         EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(420, 0, null, 6, null) as FiniteAnimationSpec, 0.0F, 2, null)
            .plus(
               EnterExitTransitionKt.slideInHorizontally(
                  AnimationSpecKt.tween$default(420, 0, EasingKt.getFastOutSlowInEasing(), 2, null) as FiniteAnimationSpec, RecapKt::Story$lambda$7$1$0$0$0$2
               )
            ),
         EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(200, 0, null, 6, null) as FiniteAnimationSpec, 0.0F, 2, null)
            .plus(
               EnterExitTransitionKt.slideOutHorizontally(
                  AnimationSpecKt.tween$default(420, 0, null, 6, null) as FiniteAnimationSpec, RecapKt::Story$lambda$7$1$0$0$0$3
               )
            )
      );
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -824108787, startOffset = 11588, endOffset = 11624)
fun `Story$lambda$7$1$0$1`(
   `$stats`: Stats, `$period`: java.lang.String, `$this$AnimatedContent`: AnimatedContentScope, i: Int, `$composer`: Composer, `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "CN(i)221@11595L27:Recap.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 48) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(i)) 32 else 16);
   }

   if (`$composer`.shouldExecute((`$dirty` and 145) != 144, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-824108787, `$dirty`, -1, "com.auralys.desktop.Story.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Recap.kt:221)");
      }

      SlideBody(i, `$stats`, `$period`, `$composer`, 14 and `$dirty` shr 3 or Stats.$stable shl 3);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `Story$lambda$7$1$1$0`(`$stats`: Stats, `$period`: java.lang.String): Unit {
   shareRecap(`$stats`, `$period`);
   return Unit.INSTANCE;
}

fun `Story$lambda$7$2$0`(`$index$delegate`: MutableIntState, `$progress$delegate`: MutableFloatState): Unit {
   if (Story$lambda$1(`$index$delegate`) < 5) {
      Story$lambda$2(`$index$delegate`, Story$lambda$1(`$index$delegate`) + 1);
      Story$lambda$5(`$progress$delegate`, 0.0F);
   }

   return Unit.INSTANCE;
}

fun `Story$lambda$8`(`$stats`: Stats, `$period`: java.lang.String, `$modifier`: Modifier, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   Story(`$stats`, `$period`, `$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `SlideBody$lambda$1`(`$i`: Int, `$stats`: Stats, `$period`: java.lang.String, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   SlideBody(`$i`, `$stats`, `$period`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `shareRecap$lambda$0`(`$stats`: Stats, `$period`: java.lang.String): BufferedImage {
   return renderRecap(`$stats`, `$period`);
}

fun `shareImage$lambda$0`(`$render`: Function0, `$fileName`: java.lang.String, `$doneMessage`: java.lang.String) {
   var var3: Any;
   try {
      val image: BufferedImage = `$render`.invoke() as BufferedImage;
      val it: File = KnownFolders.INSTANCE.picturesAuralys();
      ImageIO.write(image, "png", new File(it, `$fileName`));
      Toasts.show$default(
         Toasts.INSTANCE,
         if (ExtrasKt.copyImage(image)) "$`$doneMessage` (${it.getPath()})" else "Gambar tersimpan di ${it.getPath()} (clipboard sedang dipakai program lain)",
         false,
         null,
         null,
         14,
         null
      );
      var3 = Result.constructor-impl(Unit.INSTANCE);
   } catch (var7: java.lang.Throwable) {
      var3 = Result.constructor-impl(ResultKt.createFailure(var7));
   }

   val var10000: java.lang.Throwable = Result.exceptionOrNull-impl(var3);
   if (var10000 != null) {
      Toasts.show$default(Toasts.INSTANCE, "Gagal membuat gambar: ${var10000.getMessage()}", true, null, null, 12, null);
   }
}

@JvmSynthetic
fun `access$Story$lambda$5`(`$progress$delegate`: MutableFloatState, var1: Float) {
   Story$lambda$5(`$progress$delegate`, var1);
}

@JvmSynthetic
fun `access$Story$lambda$1`(`$index$delegate`: MutableIntState): Int {
   return Story$lambda$1(`$index$delegate`);
}

@JvmSynthetic
fun `access$Story$lambda$2`(`$index$delegate`: MutableIntState, var1: Int) {
   Story$lambda$2(`$index$delegate`, var1);
}
