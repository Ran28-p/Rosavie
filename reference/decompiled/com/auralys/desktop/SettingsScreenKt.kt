
package com.auralys.desktop

import androidx.compose.animation.CrossfadeKt
import androidx.compose.animation.core.AnimationSpecKt
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.foundation.BackgroundKt
import androidx.compose.foundation.OverscrollEffect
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
import androidx.compose.foundation.lazy.LazyDslKt
import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.shape.RoundedCornerShapeKt
import androidx.compose.material.icons.Icons.Rounded
import androidx.compose.material.icons.rounded.CheckKt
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
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.State
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Alignment
import androidx.compose.ui.ComposedModifierKt
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment.Horizontal
import androidx.compose.ui.Alignment.Vertical
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.LayoutCoordinatesKt
import androidx.compose.ui.layout.Measurable
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.layout.MeasureResult
import androidx.compose.ui.layout.MeasureScope
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt
import androidx.compose.ui.layout.Placeable
import androidx.compose.ui.layout.Placeable.PlacementScope
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.ConstraintsKt
import androidx.compose.ui.unit.Dp
import com.auralys.desktop.Store.BackupInfo
import com.auralys.desktop.island.IslandSettingsKt
import com.metrolist.innertube.YouTube
import com.metrolist.innertubex.models.YouTubeLocale
import java.awt.Desktop
import java.io.File
import java.util.ArrayList
import java.util.Locale
import javax.swing.JFileChooser
import javax.swing.SwingUtilities
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.jvm.internal.Ref.IntRef

private final val sections: List<String> =
   CollectionsKt.listOf(
      new java.lang.String[]{"Tampilan", "Pemutar", "Lirik", "Konten", "Penyimpanan", "Privasi", "Cadangan", "Sistem", "Tentang", "Dynamic Island"}
   )
   private final val TwoColumnsFrom: Dp
private final val countries: List<Pair<String, String>> =
   CollectionsKt.listOf(
      new Pair[]{
         TuplesKt.to("ID", "Indonesia"),
         TuplesKt.to("US", "Amerika Serikat"),
         TuplesKt.to("GB", "Britania Raya"),
         TuplesKt.to("JP", "Jepang"),
         TuplesKt.to("KR", "Korea Selatan"),
         TuplesKt.to("IN", "India"),
         TuplesKt.to("BR", "Brasil"),
         TuplesKt.to("DE", "Jerman"),
         TuplesKt.to("FR", "Prancis"),
         TuplesKt.to("MX", "Meksiko"),
         TuplesKt.to("AU", "Australia"),
         TuplesKt.to("MY", "Malaysia")
      }
   )
   private final val languages: List<Pair<String, String>> =
   CollectionsKt.listOf(
      new Pair[]{
         TuplesKt.to("id", "Indonesia"),
         TuplesKt.to("en", "English"),
         TuplesKt.to("ja", "日本語"),
         TuplesKt.to("ko", "한국어"),
         TuplesKt.to("hi", "हिन्दी"),
         TuplesKt.to("pt", "Português"),
         TuplesKt.to("de", "Deutsch"),
         TuplesKt.to("fr", "Français"),
         TuplesKt.to("es", "Español"),
         TuplesKt.to("ms", "Melayu")
      }
   )
   private float TwoColumnsFrom = Dp.constructor-impl((float)1400);

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -447756397, startOffset = 1908, endOffset = 4031)
public fun SettingsScreen(route: com.auralys.desktop.Route.Settings) {
   `$composer` = `$composer`.startRestartGroup(-447756397);
   ComposerKt.sourceInformation(`$composer`, "C(SettingsScreen)N(route)45@1971L49,46@2056L7,47@2068L1961:SettingsScreen.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(route) else `$composer`.changedInstance(route))) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-447756397, `$dirty`, -1, "com.auralys.desktop.SettingsScreen (SettingsScreen.kt:44)");
      }

      ComposerKt.sourceInformationMarkerStart(`$composer`, -797165852, "CC(remember):SettingsScreen.kt#9igjgp");
      val `verticalArrangement$iv`: Boolean = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changed(route);
      val `$composer$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (!`verticalArrangement$iv` && `$composer$iv` != Composer.Companion.getEmpty()) {
         var10000 = `$composer$iv`;
      } else {
         val `measurePolicy$iv`: Any = SnapshotStateKt.mutableStateOf$default(route.getSection(), null, 2, null);
         `$composer`.updateRememberedValue(`measurePolicy$iv`);
         var10000 = `measurePolicy$iv`;
      }

      val pageWidth: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val `modifier$iv`: CompositionLocal = ComponentsKt.getLocalPageWidth() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val var52: Any = `$composer`.consume(`modifier$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var46: Float = (var52 as Dp).unbox-impl();
      val var47: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val var55: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 6 shr 3 or 112 and 6 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 6 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var47);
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var55, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 6 shr 6;
      val `$this$SettingsScreen_u24lambda_u243`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1510295904, "C48@2109L24,49@2166L16,49@2142L88,50@2323L1700,50@2266L1757:SettingsScreen.kt#31dvcs");
      ComponentsKt.PageHeader("Pengaturan", null, null, null, `$composer`, 6, 14);
      var10000 = sections;
      val var10001: Int = SettingsScreen$lambda$1(pageWidth);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 464361145, "CC(remember):SettingsScreen.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changed(pageWidth);
      val `it$ivx`: Any = `$composer`.rememberedValue();
      val var10002: Any;
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var10002 = `it$ivx`;
      } else {
         val var42: Function1 = SettingsScreenKt::SettingsScreen$lambda$3$0$0;
         `$composer`.updateRememberedValue(var42);
         var10002 = var42;
      }

      val `arg0$iv`: Function1 = var10002 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Tabs(
         (java.util.List<java.lang.String>)var10000,
         var10001,
         `arg0$iv`,
         PaddingKt.padding-VpY3zN4$default(
            Modifier.Companion as Modifier, Dp.constructor-impl(ComponentsKt.getGutter() - Dp.constructor-impl((float)16)), 0.0F, 2, null
         ),
         `$composer`,
         0,
         0
      );
      CrossfadeKt.Crossfade(
         SettingsScreen$lambda$1(pageWidth),
         null,
         AnimationSpecKt.tween$default(260, 0, null, 6, null) as FiniteAnimationSpec,
         null,
         ComposableLambdaKt.rememberComposableLambda(1338934031, true, SettingsScreenKt::SettingsScreen$lambda$3$1, `$composer`, 54) as Function3,
         `$composer`,
         24960,
         10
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

   val var61: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var61 != null) {
      var61.updateScope(SettingsScreenKt::SettingsScreen$lambda$4);
   }
}

@Composable
@ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
@FunctionKeyMeta(key = -111185545, startOffset = 4567, endOffset = 6235)
private fun SettingsColumns(modifier: Modifier, content: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(-111185545);
   ComposerKt.sourceInformation(`$composer`, "C(SettingsColumns)N(modifier,content)91@4662L27,92@4720L1513,92@4694L1539:SettingsScreen.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(modifier)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(content)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-111185545, `$dirty`, -1, "com.auralys.desktop.SettingsColumns (SettingsScreen.kt:90)");
      }

      ComposerKt.sourceInformationMarkerStart(`$composer`, 524876722, "CC(remember):SettingsScreen.kt#9igjgp");
      val `$i$f$Layout`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`$i$f$Layout` === Composer.Companion.getEmpty()) {
         val `materialized$iv`: IntArray = new int[]{-1};
         `$composer`.updateRememberedValue(`materialized$iv`);
         var10000 = `materialized$iv`;
      } else {
         var10000 = `$i$f$Layout`;
      }

      val `modifier$iv`: IntArray = var10000 as IntArray;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 524880064, "CC(remember):SettingsScreen.kt#9igjgp");
      var var21: Boolean = `$composer`.changedInstance(`modifier$iv`);
      val `it$ivx`: Any = `$composer`.rememberedValue();
      if (!var21 && `it$ivx` != Composer.Companion.getEmpty()) {
         var10000 = `it$ivx`;
      } else {
         val `factory$iv$iv`: Any = new MeasurePolicy(`modifier$iv`) {
            {
               this.$lastSplit = `$lastSplit`;
            }

            public final MeasureResult measure_3p2s80s/* $VF was: measure-3p2s80s*/(
               MeasureScope $this$measure_u2d3p2s80s, java.util.List<? extends Measurable> measurables, long constraints
            ) {
               val gap: Int = `$this$measure_u2d3p2s80s`.roundToPx-0680j_4(Dp.constructor-impl((float)24));
               val var24: Int = `$this$measure_u2d3p2s80s`.roundToPx-0680j_4(Dp.constructor-impl((float)20));
               val var26: Int = RangesKt.coerceAtMost(
                  (Constraints.getMaxWidth-impl(constraints) - gap) / 2, `$this$measure_u2d3p2s80s`.roundToPx-0680j_4(Dp.constructor-impl((float)830))
               );
               val var28: Long = ConstraintsKt.Constraints(var26, var26, 0, Integer.MAX_VALUE);
               val n: java.lang.Iterable = measurables;
               val height: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(measurables, 10));

               for (Object item$iv$iv : $this$map$iv) {
                  height.add((`iterator$iv` as Measurable).measure-BRTryo0(var28));
               }

               val placeables: java.util.List = height as java.util.List;
               val var29: Int = (height as java.util.List).size();
               val var30: IntRef = new IntRef();
               var30.element = var29;
               if (var29 >= 2) {
                  val var38: java.util.Iterator = (RangesKt.until(1, var29) as java.lang.Iterable).iterator();
                  val var44: Any;
                  if (!var38.hasNext()) {
                     var44 = null;
                  } else {
                     var var39: Any = var38.next();
                     if (!var38.hasNext()) {
                        var44 = var39;
                     } else {
                        var `minValue$iv`: Int = measure_3p2s80s$imbalance(var29, var24, placeables, (var39 as java.lang.Number).intValue());

                        do {
                           val var41: Any = var38.next();
                           val var43: Int = measure_3p2s80s$imbalance(var29, var24, placeables, (var41 as java.lang.Number).intValue());
                           if (`minValue$iv` > var43) {
                              var39 = var41;
                              `minValue$iv` = var43;
                           }
                        } while (iterator$iv.hasNext());

                        var44 = var39;
                     }
                  }

                  val width: Int = if (var44 as Int != null) var44 as Int else var29;
                  val var32: Int = this.$lastSplit[0];
                  var30.element = if (1 <= this.$lastSplit[0]
                        && this.$lastSplit[0] < var29
                        && measure_3p2s80s$imbalance(var29, var24, placeables, this.$lastSplit[0]) - measure_3p2s80s$imbalance(var29, var24, placeables, width)
                           < `$this$measure_u2d3p2s80s`.roundToPx-0680j_4(Dp.constructor-impl((float)120)))
                     var32
                     else
                     width;
                  this.$lastSplit[0] = var30.element;
               }

               return MeasureScope.layout$default(
                  `$this$measure_u2d3p2s80s`,
                  if (var30.element >= var29) var26 else var26 * 2 + gap,
                  Math.max(measure_3p2s80s$stack(var24, placeables, 0, var30.element), measure_3p2s80s$stack(var24, placeables, var30.element, var29)),
                  null,
                  <unrepresentable>::measure_3p2s80s$lambda$3,
                  4,
                  null
               );
            }

            private static final int measure_3p2s80s$stack(int vgap, java.util.List<? extends Placeable> placeables, int from, int to) {
               val var4: java.lang.Iterable = RangesKt.until(from, to) as java.lang.Iterable;
               var var5: Int = 0;
               val var6: java.util.Iterator = var4.iterator();

               while (var6.hasNext()) {
                  var5 += (placeables.get((var6 as IntIterator).nextInt()) as Placeable).getHeight();
               }

               return var5 + vgap * RangesKt.coerceAtLeast(to - from - 1, 0);
            }

            private static final int measure_3p2s80s$imbalance(int n, int vgap, java.util.List<? extends Placeable> placeables, int k) {
               return Math.abs(measure_3p2s80s$stack(vgap, placeables, 0, k) - measure_3p2s80s$stack(vgap, placeables, k, n));
            }

            private static final Unit measure_3p2s80s$lambda$3(
               IntRef $split, java.util.List $placeables, int $vgap, int $n, int $colW, int $gap, PlacementScope $this$layout
            ) {
               var y: Int = 0;
               var i: Int = 0;

               for (int var9 = $split.element; i < var9; i++) {
                  PlacementScope.placeRelative$default(`$this$layout`, `$placeables`.get(i) as Placeable, 0, y, 0.0F, 4, null);
                  y += (`$placeables`.get(i) as Placeable).getHeight() + `$vgap`;
               }

               y = 0;

               for (int ix = $split.element; ix < $n; ix++) {
                  PlacementScope.placeRelative$default(`$this$layout`, `$placeables`.get(ix) as Placeable, `$colW` + `$gap`, y, 0.0F, 4, null);
                  y += (`$placeables`.get(ix) as Placeable).getHeight() + `$vgap`;
               }

               return Unit.INSTANCE;
            }
         };
         `$composer`.updateRememberedValue(`factory$iv$iv`);
         var10000 = `factory$iv$iv`;
      }

      val `measurePolicy$iv`: MeasurePolicy = var10000 as MeasurePolicy;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var21 = (boolean)(14 and `$dirty` shr 3 or 112 and `$dirty` shl 3);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val var26: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val var28: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val var30: Modifier = ComposedModifierKt.materializeModifier(`$composer`, modifier);
      val var31: Function0 = ComposeUiNode.Companion.getConstructor();
      val `$changed$iv$iv`: Int = 6 or 896 and var21 shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(var31);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv`, `measurePolicy$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv`, var28, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv`, var26, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv`, var30, ComposeUiNode.Companion.getSetModifier());
      content.invoke(`$composer`, 14 and `$changed$iv$iv` shr 6);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var33: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var33 != null) {
      var33.updateScope(SettingsScreenKt::SettingsColumns$lambda$2);
   }
}

@Composable
@ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
@FunctionKeyMeta(key = -515540019, startOffset = 6343, endOffset = 6739)
internal fun Group(title: String? = ..., content: (ColumnScope) -> Unit) {
   `$composer` = `$composer`.startRestartGroup(-515540019);
   ComposerKt.sourceInformation(`$composer`, "C(Group)N(title,content)130@6448L7,131@6460L277:SettingsScreen.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((var4 and 1) != 0) {
      `$dirty` = `$changed` or 6;
   } else if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(title)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(content)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if ((var4 and 1) != 0) {
         title = null;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-515540019, `$dirty`, -1, "com.auralys.desktop.Group (SettingsScreen.kt:129)");
      }

      val `modifier$iv`: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$changed$iv`: Any = `$composer`.consume(`modifier$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$changed$iv` as Skin;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val var62: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$iv`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var62);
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
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$Group_u24lambda_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1452482190, "C133@6641L45,133@6610L121:SettingsScreen.kt#31dvcs");
      if (title != null) {
         `$composer`.startReplaceGroup(1452496418);
         ComposerKt.sourceInformation(`$composer`, "132@6496L105");
         TextKt.Text-Nvy7gAk(
            title,
            PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, Dp.constructor-impl((float)4), 0.0F, 0.0F, Dp.constructor-impl((float)8), 6, null),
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
            T.INSTANCE.getChip(),
            `$composer`,
            48 or 14 and `$dirty`,
            0,
            131064
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(1452597323);
         `$composer`.endReplaceGroup();
      }

      val var66: Modifier = PaddingKt.padding-VpY3zN4$default(
         SurfacesKt.surface(
            SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
            Surf.Card,
            RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)16)) as Shape,
            false,
            false,
            `$composer`,
            54,
            12
         ),
         0.0F,
         Dp.constructor-impl((float)4),
         1,
         null
      );
      val `$changed$ivxx`: Int = 7168 and `$dirty` shl 6;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and `$changed$ivxx` shr 3 or 112 and `$changed$ivxx` shr 3
      );
      val `$changed$iv$ivx`: Int = 112 and `$changed$ivxx` shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var66);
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
      content.invoke(ColumnScopeInstance.INSTANCE, `$composer`, 6 or 112 and `$changed$ivxx` shr 6);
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

   val var76: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var76 != null) {
      var76.updateScope(SettingsScreenKt::Group$lambda$1);
   }
}

@Composable
@ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
@FunctionKeyMeta(key = -940884100, startOffset = 6903, endOffset = 7614)
internal fun SettingRow(title: String, note: String? = ..., divider: Boolean = ..., trailing: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(-940884100);
   ComposerKt.sourceInformation(`$composer`, "C(SettingRow)N(title,note,divider,trailing)140@7041L7,141@7053L559:SettingsScreen.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(title)) 4 else 2);
   }

   if ((var6 and 2) != 0) {
      `$dirty` |= 48;
   } else if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(note)) 32 else 16;
   }

   if ((var6 and 4) != 0) {
      `$dirty` |= 384;
   } else if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(divider)) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(trailing)) 2048 else 1024;
   }

   if (`$composer`.shouldExecute((`$dirty` and 1171) != 1170, `$dirty` and 1)) {
      if ((var6 and 2) != 0) {
         note = null;
      }

      if ((var6 and 4) != 0) {
         divider = true;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-940884100, `$dirty`, -1, "com.auralys.desktop.SettingRow (SettingsScreen.kt:139)");
      }

      val `modifier$iv`: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$changed$iv`: Any = `$composer`.consume(`modifier$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$changed$iv` as Skin;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val var100: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$iv`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var100);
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
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$SettingRow_u24lambda_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 773755813, "C142@7070L424:SettingsScreen.kt#31dvcs");
      val var105: Modifier = PaddingKt.padding-VpY3zN4(
         SizeKt.heightIn-VpY3zN4$default(
            SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)56), 0.0F, 2, null
         ),
         Dp.constructor-impl((float)20),
         Dp.constructor-impl((float)10)
      );
      val `verticalAlignment$iv`: Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), `verticalAlignment$iv`, `$composer`, 14 and 390 shr 3 or 112 and 390 shr 3
      );
      val `$changed$iv$ivx`: Int = 112 and 390 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var105);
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
      val `$changedxx`: Int = 6 or 112 and 390 shr 6;
      val `$this$SettingRow_u24lambda_u240_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1772667774, "C143@7229L232,147@7474L10:SettingsScreen.kt#31dvcs");
      val var113: Modifier = PaddingKt.padding-qDBjuR0$default(
         RowScope.weight$default(`$this$SettingRow_u24lambda_u240_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null),
         0.0F,
         0.0F,
         Dp.constructor-impl((float)16),
         0.0F,
         11,
         null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$ivxx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      val `$changed$iv$ivxx`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var113);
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
      val `$changed$ivxxx`: Int = 14 and `$changed$iv$iv$ivxx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedxxx`: Int = 6 or 112 and 0 shr 6;
      val `$this$SettingRow_u24lambda_u240_u240_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1499775264, "C144@7296L28:SettingsScreen.kt#31dvcs");
      TextKt.Text-Nvy7gAk(
         title, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, T.INSTANCE.getTitle(), `$composer`, 14 and `$dirty`, 0, 131070
      );
      if (note != null) {
         `$composer`.startReplaceGroup(-1499714722);
         ComposerKt.sourceInformation(`$composer`, "145@7359L88");
         TextKt.Text-Nvy7gAk(
            note,
            PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)2), 0.0F, 0.0F, 13, null),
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
            48 or 14 and `$dirty` shr 3,
            0,
            131064
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-1499630154);
         `$composer`.endReplaceGroup();
      }

      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      trailing.invoke(`$composer`, 14 and `$dirty` shr 9);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      if (divider) {
         `$composer`.startReplaceGroup(1271899680);
         ComposerKt.sourceInformation(`$composer`, "149@7516L90");
         BoxKt.Box(
            BackgroundKt.background-bw27NRU$default(
               SizeKt.height-3ABfNKs(
                  SizeKt.fillMaxWidth$default(
                     PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, Dp.constructor-impl((float)20), 0.0F, 0.0F, 0.0F, 14, null),
                     0.0F,
                     1,
                     null
                  ),
                  Dp.constructor-impl((float)1)
               ),
               skin.getHairline-0d7_KjU(),
               null,
               2,
               null
            ),
            `$composer`,
            0
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(774270908);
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

   val var120: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var120 != null) {
      var120.updateScope(SettingsScreenKt::SettingRow$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1323174886, startOffset = 7637, endOffset = 7835)
internal fun SwitchRow(title: String, note: String? = ..., checked: Boolean, divider: Boolean = ..., onChange: (Boolean) -> Unit) {
   `$composer` = `$composer`.startRestartGroup(1323174886);
   ComposerKt.sourceInformation(`$composer`, "C(SwitchRow)N(title,note,checked,divider,onChange)155@7799L36,155@7766L69:SettingsScreen.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(title)) 4 else 2);
   }

   if ((var7 and 2) != 0) {
      `$dirty` |= 48;
   } else if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(note)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(checked)) 256 else 128;
   }

   if ((var7 and 8) != 0) {
      `$dirty` |= 3072;
   } else if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(divider)) 2048 else 1024;
   }

   if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onChange)) 16384 else 8192;
   }

   if (`$composer`.shouldExecute((`$dirty` and 9363) != 9362, `$dirty` and 1)) {
      if ((var7 and 2) != 0) {
         note = null;
      }

      if ((var7 and 8) != 0) {
         divider = true;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1323174886, `$dirty`, -1, "com.auralys.desktop.SwitchRow (SettingsScreen.kt:155)");
      }

      SettingRow(
         title,
         note,
         divider,
         ComposableLambdaKt.rememberComposableLambda(-994372768, true, SettingsScreenKt::SwitchRow$lambda$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         3072 or 14 and `$dirty` or 112 and `$dirty` or 896 and `$dirty` shr 3,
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
      var10000.updateScope(SettingsScreenKt::SwitchRow$lambda$1);
   }
}

@Composable
@FunctionKeyMeta(key = 2096486225, startOffset = 7858, endOffset = 8184)
internal fun <T> ChoiceRow(title: String, note: String? = ..., options: List<Pair<String, T>>, selected: T, divider: Boolean = ..., onSelect: (T) -> Unit) {
   `$composer` = `$composer`.startRestartGroup(2096486225);
   ComposerKt.sourceInformation(`$composer`, "C(ChoiceRow)N(title,note,options,selected,divider,onSelect)159@8045L137,159@8012L170:SettingsScreen.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(title)) 4 else 2);
   }

   if ((var8 and 2) != 0) {
      `$dirty` |= 48;
   } else if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(note)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if ((if ((`$changed` and 512) == 0) `$composer`.changed(options) else `$composer`.changedInstance(options))) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if ((if ((`$changed` and 4096) == 0) `$composer`.changed(selected) else `$composer`.changedInstance(selected))) 2048 else 1024;
   }

   if ((var8 and 16) != 0) {
      `$dirty` |= 24576;
   } else if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changed(divider)) 16384 else 8192;
   }

   if ((`$changed` and 196608) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onSelect)) 131072 else 65536;
   }

   if (`$composer`.shouldExecute((`$dirty` and 74899) != 74898, `$dirty` and 1)) {
      if ((var8 and 2) != 0) {
         note = null;
      }

      if ((var8 and 16) != 0) {
         divider = true;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(2096486225, `$dirty`, -1, "com.auralys.desktop.ChoiceRow (SettingsScreen.kt:158)");
      }

      SettingRow(
         title,
         note,
         divider,
         ComposableLambdaKt.rememberComposableLambda(1744631959, true, SettingsScreenKt::ChoiceRow$lambda$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         3072 or 14 and `$dirty` or 112 and `$dirty` or 896 and `$dirty` shr 6,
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
      var10000.updateScope(SettingsScreenKt::ChoiceRow$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1319659365, startOffset = 8260, endOffset = 8352)
internal fun Value(text: String) {
   `$composer` = `$composer`.startRestartGroup(-1319659365);
   ComposerKt.sourceInformation(`$composer`, "C(Value)N(text)167@8336L7,167@8290L60:SettingsScreen.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(text)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1319659365, `$dirty`, -1, "com.auralys.desktop.Value (SettingsScreen.kt:166)");
      }

      val var4: TextStyle = T.INSTANCE.getSmall();
      val `this_$iv`: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val var11: Any = `$composer`.consume(`this_$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      TextKt.Text-Nvy7gAk(
         text,
         null,
         (var11 as Skin).getMuted-0d7_KjU(),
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
         var4,
         `$composer`,
         14 and `$dirty`,
         0,
         131066
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(SettingsScreenKt::Value$lambda$0);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 2018193816, startOffset = 8452, endOffset = 10240)
private fun AppearanceSettings() {
   `$composer` = `$composer`.startRestartGroup(2018193816);
   ComposerKt.sourceInformation(`$composer`, "C(AppearanceSettings)175@8516L250,175@8510L256,179@8785L1453,179@8771L1467:SettingsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(2018193816, `$changed`, -1, "com.auralys.desktop.AppearanceSettings (SettingsScreen.kt:173)");
      }

      val s: Settings = Store.INSTANCE.getSettings();
      Group(
         null,
         ComposableLambdaKt.rememberComposableLambda(-129489605, true, SettingsScreenKt::AppearanceSettings$lambda$0, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         48,
         1
      );
      Group(
         "Efek",
         ComposableLambdaKt.rememberComposableLambda(1236260210, true, SettingsScreenKt::AppearanceSettings$lambda$1, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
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
      var10000.updateScope(SettingsScreenKt::AppearanceSettings$lambda$2);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -75158213, startOffset = 10339, endOffset = 11528)
private fun PlayerSettings() {
   `$composer` = `$composer`.startRestartGroup(-75158213);
   ComposerKt.sourceInformation(
      `$composer`, "C(PlayerSettings)197@10418L7,198@10449L286,198@10430L305,202@10740L14,203@10759L21,204@10800L726,204@10785L741:SettingsScreen.kt#31dvcs"
   );
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-75158213, `$changed`, -1, "com.auralys.desktop.PlayerSettings (SettingsScreen.kt:195)");
      }

      val s: Settings = Store.INSTANCE.getSettings();
      val `this_$iv`: CompositionLocal = NavKt.getLocalPlayer() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val var8: Any = `$composer`.consume(`this_$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val player: PlayerController = var8 as PlayerController;
      Group(
         "Pemutaran",
         ComposableLambdaKt.rememberComposableLambda(-923047330, true, SettingsScreenKt::PlayerSettings$lambda$0, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
         0
      );
      SettingsExtraKt.PlayerExtras(`$composer`, 0);
      SoundSettingsKt.SoundSettingsGroups(`$composer`, 0);
      Group(
         "Suara",
         ComposableLambdaKt.rememberComposableLambda(1815727637, true, SettingsScreenKt::PlayerSettings$lambda$1, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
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
      var10000.updateScope(SettingsScreenKt::PlayerSettings$lambda$2);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -508606200, startOffset = 11625, endOffset = 12459)
private fun LyricsSettings() {
   `$composer` = `$composer`.startRestartGroup(-508606200);
   ComposerKt.sourceInformation(`$composer`, "C(LyricsSettings)226@11703L428,226@11679L452,231@12136L321:SettingsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-508606200, `$changed`, -1, "com.auralys.desktop.LyricsSettings (SettingsScreen.kt:224)");
      }

      Group(
         "Tampilan lirik",
         ComposableLambdaKt.rememberComposableLambda(-1356495317, true, SettingsScreenKt::LyricsSettings$lambda$0, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
         0
      );
      Group("Sumber", ComposableSingletons$SettingsScreenKt.INSTANCE.getLambda$1382279650$AuralysDesktop_app(), `$composer`, 54, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(SettingsScreenKt::LyricsSettings$lambda$1);
   }
}

private fun applyLocale() {
   PageMemory.INSTANCE.clear();
   val s: Settings = Store.INSTANCE.getSettings();
   val system: Locale = Locale.getDefault();
   val var10000: YouTube = YouTube.INSTANCE;
   var var10001: java.lang.String = s.getCountry();
   if (var10001 == null) {
      val var2: java.lang.String = system.getCountry();
      val var6: Boolean = var2.length() == 2;
      var10001 = if (var6) var2 else null;
      if ((if (var6) var2 else null) == null) {
         var10001 = "US";
      }
   }

   var var10002: java.lang.String = s.getLanguage();
   if (var10002 == null) {
      val var10: java.lang.String = system.getLanguage();
      val var7: Boolean = var10.length() == 2;
      var10002 = if (var7) var10 else null;
      if ((if (var7) var10 else null) == null) {
         var10002 = "en";
      }
   }

   var10000.setLocale(new YouTubeLocale(var10001, var10002));
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -513046593, startOffset = 13439, endOffset = 14982)
private fun ContentSettings() {
   `$composer` = `$composer`.startRestartGroup(-513046593);
   ComposerKt.sourceInformation(`$composer`, "C(ContentSettings)261@13732L1248,261@13704L1276:SettingsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-513046593, `$changed`, -1, "com.auralys.desktop.ContentSettings (SettingsScreen.kt:256)");
      }

      val s: Settings = Store.INSTANCE.getSettings();
      val system: Locale = Locale.getDefault();
      var var10000: java.lang.String = s.getCountry();
      if (var10000 == null) {
         val var6: java.lang.String = system.getCountry();
         var10000 = if (var6.length() == 2) var6 else null;
         if (var10000 == null) {
            var10000 = "US";
         }
      }

      var10000 = s.getLanguage();
      if (var10000 == null) {
         val it: java.lang.String = system.getLanguage();
         var10000 = if (it.length() == 2) it else null;
         if (var10000 == null) {
            var10000 = "en";
         }
      }

      Group(
         "Wilayah dan bahasa",
         ComposableLambdaKt.rememberComposableLambda(-1027805444, true, SettingsScreenKt::ContentSettings$lambda$2, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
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

   val var12: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var12 != null) {
      var12.updateScope(SettingsScreenKt::ContentSettings$lambda$3);
   }
}

private fun openFolder(dir: File) {
   try {
      dir.mkdirs();
      Desktop.getDesktop().open(dir);
      val var5: Any = Result.constructor-impl(Unit.INSTANCE);
   } catch (var3: java.lang.Throwable) {
      val var1: Any = Result.constructor-impl(ResultKt.createFailure(var3));
   }
}

private fun chooseFolder(initial: File, onPick: (File) -> Unit) {
   SwingUtilities.invokeLater(SettingsScreenKt::chooseFolder$lambda$0);
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1873418493, startOffset = 15550, endOffset = 17092)
private fun StorageSettings() {
   `$composer` = `$composer`.startRestartGroup(1873418493);
   ComposerKt.sourceInformation(`$composer`, "C(StorageSettings)297@15620L64,299@15753L630,299@15733L650,308@16405L685,308@16388L702:SettingsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1873418493, `$changed`, -1, "com.auralys.desktop.StorageSettings (SettingsScreen.kt:295)");
      }

      val s: Settings = Store.INSTANCE.getSettings();
      ComposerKt.sourceInformationMarkerStart(`$composer`, 763877053, "CC(remember):SettingsScreen.kt#9igjgp");
      val `it$iv`: Any = `$composer`.rememberedValue();
      val var10000: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var13: Any = SnapshotStateKt.mutableStateOf$default(StreamCache.INSTANCE.sizeBytes() / (long)1048576, null, 2, null);
         `$composer`.updateRememberedValue(var13);
         var10000 = var13;
      } else {
         var10000 = `it$iv`;
      }

      val folder: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var12: File = StreamCache.INSTANCE.downloadsDir();
      Group(
         "Cache lagu",
         ComposableLambdaKt.rememberComposableLambda(1358659642, true, SettingsScreenKt::StorageSettings$lambda$3, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
         0
      );
      Group(
         "Unduhan",
         ComposableLambdaKt.rememberComposableLambda(361337699, true, SettingsScreenKt::StorageSettings$lambda$4, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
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

   val var14: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var14 != null) {
      var14.updateScope(SettingsScreenKt::StorageSettings$lambda$5);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1667269392, startOffset = 17191, endOffset = 18424)
private fun PrivacySettings() {
   `$composer` = `$composer`.startRestartGroup(1667269392);
   ComposerKt.sourceInformation(`$composer`, "C(PrivacySettings)325@17263L1159,325@17246L1176:SettingsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1667269392, `$changed`, -1, "com.auralys.desktop.PrivacySettings (SettingsScreen.kt:323)");
      }

      Group(
         "Riwayat",
         ComposableLambdaKt.rememberComposableLambda(1152510541, true, SettingsScreenKt::PrivacySettings$lambda$0, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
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
      var10000.updateScope(SettingsScreenKt::PrivacySettings$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 697413114, startOffset = 18524, endOffset = 20616)
private fun BackupSettings() {
   `$composer` = `$composer`.startRestartGroup(697413114);
   ComposerKt.sourceInformation(`$composer`, "C(BackupSettings)350@18551L288,355@18844L1770:SettingsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(697413114, `$changed`, -1, "com.auralys.desktop.BackupSettings (SettingsScreen.kt:349)");
      }

      Group("Sinkron dengan HP", ComposableSingletons$SettingsScreenKt.INSTANCE.getLambda$-150476003$AuralysDesktop_app(), `$composer`, 54, 0);
      Group("Cadangan data", ComposableSingletons$SettingsScreenKt.INSTANCE.getLambda$-1706668332$AuralysDesktop_app(), `$composer`, 54, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(SettingsScreenKt::BackupSettings$lambda$0);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1694741594, startOffset = 20638, endOffset = 21531)
private fun ImportBackupDialog(file: File, info: BackupInfo, dismiss: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(-1694741594);
   ComposerKt.sourceInformation(`$composer`, "C(ImportBackupDialog)N(file,info,dismiss)391@21191L338,386@20724L805:SettingsScreen.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(file)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if ((if ((`$changed` and 64) == 0) `$composer`.changed(info) else `$composer`.changedInstance(info))) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(dismiss)) 256 else 128;
   }

   if (`$composer`.shouldExecute((`$dirty` and 147) != 146, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1694741594, `$dirty`, -1, "com.auralys.desktop.ImportBackupDialog (SettingsScreen.kt:385)");
      }

      OverlayKt.DialogFrame(
         "Ganti data dengan cadangan ini?",
         "File ${file.getName()} berisi ${info.getLiked()} lagu disukai, ${info.getPlaylists()} playlist, ${info.getSaved()} item pustaka, dan ${info.getPlays()} catatan dengar. Semua itu menggantikan data yang ada sekarang (${Store.INSTANCE
            .getLiked()
            .size()} disukai, ${Store.INSTANCE.getPlaylists().size()} playlist, ${Store.INSTANCE.getEvents().size()} catatan dengar). Data sekarang disimpan dulu sebagai salinan pengaman di folder data.",
         null,
         ComposableLambdaKt.rememberComposableLambda(281325519, true, SettingsScreenKt::ImportBackupDialog$lambda$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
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
      var10000.updateScope(SettingsScreenKt::ImportBackupDialog$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1377354923, startOffset = 21630, endOffset = 22048)
private fun AboutSettings() {
   `$composer` = `$composer`.startRestartGroup(1377354923);
   ComposerKt.sourceInformation(`$composer`, "C(AboutSettings)406@21656L11,407@21672L374:SettingsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1377354923, `$changed`, -1, "com.auralys.desktop.AboutSettings (SettingsScreen.kt:405)");
      }

      AboutKt.AboutPage(`$composer`, 0);
      Group(null, ComposableSingletons$SettingsScreenKt.INSTANCE.getLambda$103077672$AuralysDesktop_app(), `$composer`, 48, 1);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(SettingsScreenKt::AboutSettings$lambda$0);
   }
}

fun `SettingsScreen$lambda$1`(`$section$delegate`: MutableState<Integer>): Int {
   return ((`$section$delegate` as State).getValue() as java.lang.Number).intValue();
}

fun `SettingsScreen$lambda$2`(`$section$delegate`: MutableState<Integer>, var1: Int) {
   `$section$delegate`.setValue(var1);
}

fun `ContentSettings$lambda$2$0$1`(`$origin$delegate`: MutableState<Offset>): Long {
   return ((`$origin$delegate` as State).getValue() as Offset).unbox-impl();
}

fun `ContentSettings$lambda$2$0$2`(`$origin$delegate`: MutableState<Offset>, var1: Long) {
   `$origin$delegate`.setValue(Offset.box-impl(var1));
}

fun `ContentSettings$lambda$2$1$1`(`$origin$delegate`: MutableState<Offset>): Long {
   return ((`$origin$delegate` as State).getValue() as Offset).unbox-impl();
}

fun `ContentSettings$lambda$2$1$2`(`$origin$delegate`: MutableState<Offset>, var1: Long) {
   `$origin$delegate`.setValue(Offset.box-impl(var1));
}

fun `StorageSettings$lambda$1`(`$cacheMb$delegate`: MutableState<java.lang.Long>): Long {
   return ((`$cacheMb$delegate` as State).getValue() as java.lang.Number).longValue();
}

fun `StorageSettings$lambda$2`(`$cacheMb$delegate`: MutableState<java.lang.Long>, var1: Long) {
   `$cacheMb$delegate`.setValue(var1);
}

fun `SettingsScreen$lambda$3$0$0`(`$section$delegate`: MutableState, it: Int): Unit {
   SettingsScreen$lambda$2(`$section$delegate`, it);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1911757312, startOffset = 2607, endOffset = 3340)
fun `SettingsScreen$lambda$3$1$0$0$0$0`(`$current`: Int, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C:SettingsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -1911757312,
            `$changed`,
            -1,
            "com.auralys.desktop.SettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:54)"
         );
      }

      switch ($current) {
         case 0:
            `$composer`.startReplaceGroup(-1895660074);
            ComposerKt.sourceInformation(`$composer`, "55@2685L20,55@2707L18");
            AppearanceSettings(`$composer`, 0);
            SettingsExtraKt.AppearanceExtras(`$composer`, 0);
            `$composer`.endReplaceGroup();
            break;
         case 1:
            `$composer`.startReplaceGroup(1047230800);
            ComposerKt.sourceInformation(`$composer`, "56@2761L16");
            PlayerSettings(`$composer`, 0);
            `$composer`.endReplaceGroup();
            break;
         case 2:
            `$composer`.startReplaceGroup(-1895533346);
            ComposerKt.sourceInformation(`$composer`, "57@2813L16,57@2831L14");
            LyricsSettings(`$composer`, 0);
            SettingsExtraKt.LyricsExtras(`$composer`, 0);
            `$composer`.endReplaceGroup();
            break;
         case 3:
            `$composer`.startReplaceGroup(-1895463844);
            ComposerKt.sourceInformation(`$composer`, "58@2883L17,58@2902L15");
            ContentSettings(`$composer`, 0);
            SettingsExtraKt.ContentExtras(`$composer`, 0);
            `$composer`.endReplaceGroup();
            break;
         case 4:
            `$composer`.startReplaceGroup(-1895392420);
            ComposerKt.sourceInformation(`$composer`, "59@2955L17,59@2974L15");
            StorageSettings(`$composer`, 0);
            SettingsExtraKt.StorageExtras(`$composer`, 0);
            `$composer`.endReplaceGroup();
            break;
         case 5:
            `$composer`.startReplaceGroup(-1895320996);
            ComposerKt.sourceInformation(`$composer`, "60@3027L17,60@3046L15");
            PrivacySettings(`$composer`, 0);
            SettingsExtraKt.PrivacyExtras(`$composer`, 0);
            `$composer`.endReplaceGroup();
            break;
         case 6:
            `$composer`.startReplaceGroup(1047241552);
            ComposerKt.sourceInformation(`$composer`, "61@3097L16");
            BackupSettings(`$composer`, 0);
            `$composer`.endReplaceGroup();
            break;
         case 7:
            `$composer`.startReplaceGroup(1047243152);
            ComposerKt.sourceInformation(`$composer`, "62@3147L16");
            SystemSettingsKt.SystemSettings(`$composer`, 0);
            `$composer`.endReplaceGroup();
            break;
         case 8:
         default:
            `$composer`.startReplaceGroup(1047247311);
            ComposerKt.sourceInformation(`$composer`, "64@3277L15");
            AboutSettings(`$composer`, 0);
            `$composer`.endReplaceGroup();
            break;
         case 9:
            `$composer`.startReplaceGroup(1047245616);
            ComposerKt.sourceInformation(`$composer`, "63@3224L16");
            IslandSettingsKt.IslandSettings(`$composer`, 0);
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
@FunctionKeyMeta(key = -1613079708, startOffset = 2550, endOffset = 3999)
fun `SettingsScreen$lambda$3$1$0$0$0`(`$current`: Int, `$pageWidth`: Float, `$this$item`: LazyItemScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C53@2607L733,67@3361L620:SettingsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -1613079708,
            `$changed`,
            -1,
            "com.auralys.desktop.SettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:53)"
         );
      }

      val body: Function2 = ComposableLambdaKt.rememberComposableLambda(-1911757312, true, SettingsScreenKt::SettingsScreen$lambda$3$1$0$0$0$0, `$composer`, 54) as Function2;
      val `modifier$iv`: Modifier = SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      val `contentAlignment$iv`: Alignment = Alignment.Companion.getTopStart();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(`contentAlignment$iv`, false);
      val `$changed$iv$iv`: Int = 112 and 54 shl 3;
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 54 shr 6;
      val `$this$SettingsScreen_u24lambda_u243_u241_u240_u240_u240_u241`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1934259194, "C:SettingsScreen.kt#31dvcs");
      if (Dp.compareTo-0680j_4(`$pageWidth`, TwoColumnsFrom) >= 0 && `$current` != 8) {
         `$composer`.startReplaceGroup(1934300795);
         ComposerKt.sourceInformation(`$composer`, "70@3687L69");
         SettingsColumns(
            SizeKt.fillMaxWidth$default(
               SizeKt.widthIn-VpY3zN4$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)1660), 1, null), 0.0F, 1, null
            ),
            body,
            `$composer`,
            54
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(1934432173);
         ComposerKt.sourceInformation(`$composer`, "72@3818L115");
         val var62: Modifier = SizeKt.fillMaxWidth$default(
            SizeKt.widthIn-VpY3zN4$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)880), 1, null), 0.0F, 1, null
         );
         val var65: androidx.compose.foundation.layout.Arrangement.Vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)20)) as androidx.compose.foundation.layout.Arrangement.Vertical;
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         val `measurePolicy$ivx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
            var65, Alignment.Companion.getStart(), `$composer`, 14 and 54 shr 3 or 112 and 54 shr 3
         );
         val `$changed$iv$ivx`: Int = 112 and 54 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var62);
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
         val `$changedxx`: Int = 6 or 112 and 54 shr 6;
         val `$this$SettingsScreen_u24lambda_u243_u241_u240_u240_u240_u241_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 953184505, "C72@3925L6:SettingsScreen.kt#31dvcs");
         body.invoke(`$composer`, 6);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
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

fun `SettingsScreen$lambda$3$1$0$0`(`$current`: Int, `$pageWidth`: Float, `$this$LazyColumn`: LazyListScope): Unit {
   LazyListScope.item$default(
      `$this$LazyColumn`,
      null,
      null,
      ComposableLambdaKt.composableLambdaInstance(-1613079708, true, SettingsScreenKt::SettingsScreen$lambda$3$1$0$0$0) as Function3,
      3,
      null
   );
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1338934031, startOffset = 2323, endOffset = 4023)
fun `SettingsScreen$lambda$3$1`(`$pageWidth`: Float, current: Int, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "CN(current)51@2527L1486,51@2348L1665:SettingsScreen.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(current)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1338934031, `$dirty`, -1, "com.auralys.desktop.SettingsScreen.<anonymous>.<anonymous> (SettingsScreen.kt:51)");
      }

      val var10000: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      var var10001: Any = null;
      val var10002: PaddingValues = PaddingKt.PaddingValues-a9UjIt4(
         ComponentsKt.getGutter(), Dp.constructor-impl((float)16), ComponentsKt.getGutter(), ComponentsKt.getDockPad()
      );
      var var10003: Boolean = false;
      val var10004: androidx.compose.foundation.layout.Arrangement.Vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14)) as androidx.compose.foundation.layout.Arrangement.Vertical;
      var var10005: Any = null;
      var var10006: Any = null;
      var var10007: Boolean = false;
      var var10008: Any = null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1774576995, "CC(remember):SettingsScreen.kt#9igjgp");
      val var26: Boolean = (`$dirty` and 14) == 4 or `$composer`.changed(`$pageWidth`);
      val var29: Any = `$composer`.rememberedValue();
      val var10009: Any;
      if (!var26 && var29 != Composer.Companion.getEmpty()) {
         var10009 = var29;
      } else {
         val var22: Function1 = SettingsScreenKt::SettingsScreen$lambda$3$1$0$0;
         var10001 = null;
         var10003 = false;
         var10005 = null;
         var10006 = null;
         var10007 = false;
         var10008 = null;
         `$composer`.updateRememberedValue(var22);
         var10009 = var22;
      }

      val var24: Function1 = var10009 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      LazyDslKt.LazyColumn(
         var10000,
         (LazyListState)var10001,
         var10002,
         var10003,
         var10004,
         (Horizontal)var10005,
         (FlingBehavior)var10006,
         var10007,
         (OverscrollEffect)var10008,
         var24,
         `$composer`,
         24582,
         490
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `SettingsScreen$lambda$4`(`$route`: Route.Settings, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   SettingsScreen(`$route`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `SettingsColumns$lambda$2`(`$modifier`: Modifier, `$content`: Function2, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   SettingsColumns(`$modifier`, `$content`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `Group$lambda$1`(`$title`: java.lang.String, `$content`: Function3, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int): Unit {
   Group(`$title`, `$content`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `SettingRow$lambda$1`(
   `$title`: java.lang.String,
   `$note`: java.lang.String,
   `$divider`: Boolean,
   `$trailing`: Function2,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   SettingRow(`$title`, `$note`, `$divider`, `$trailing`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -994372768, startOffset = 7799, endOffset = 7835)
fun `SwitchRow$lambda$0`(`$checked`: Boolean, `$onChange`: Function1, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C155@7801L32:SettingsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-994372768, `$changed`, -1, "com.auralys.desktop.SwitchRow.<anonymous> (SettingsScreen.kt:155)");
      }

      WidgetsKt.AuralysSwitch(`$checked`, `$onChange`, `$composer`, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `SwitchRow$lambda$1`(
   `$title`: java.lang.String,
   `$note`: java.lang.String,
   `$checked`: Boolean,
   `$divider`: Boolean,
   `$onChange`: Function1,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   SwitchRow(`$title`, `$note`, `$checked`, `$divider`, `$onChange`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `ChoiceRow$lambda$0$2$0`(`$onSelect`: Function1, `$options`: java.util.List, i: Int): Unit {
   `$onSelect`.invoke((`$options`.get(i) as Pair).getSecond());
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1744631959, startOffset = 8045, endOffset = 8182)
fun `ChoiceRow$lambda$0`(`$options`: java.util.List, `$onSelect`: Function1, `$selected`: Any, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C160@8139L36,160@8055L121:SettingsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1744631959, `$changed`, -1, "com.auralys.desktop.ChoiceRow.<anonymous> (SettingsScreen.kt:160)");
      }

      val `$this$indexOfFirst$iv`: java.lang.Iterable = `$options`;
      val `$i$f$cache`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(`$options`, 10));

      for (Object item$iv$iv : $this$map$iv) {
         `$i$f$cache`.add((var11 as Pair).getFirst() as java.lang.String);
      }

      val var14: java.util.List = `$i$f$cache` as java.util.List;
      var `invalid$iv`: Int = 0;
      val var20: java.util.Iterator = `$options`.iterator();

      var var10000: Int;
      while (true) {
         if (!var20.hasNext()) {
            var10000 = -1;
            break;
         }

         if ((var20.next() as Pair).getSecond() == `$selected`) {
            var10000 = `invalid$iv`;
            break;
         }

         `invalid$iv`++;
      }

      var var28: java.util.List = var14;
      var var10001: Int = var10000;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1554070203, "CC(remember):SettingsScreen.kt#9igjgp");
      val var19: Boolean = `$composer`.changed(`$onSelect`) or `$composer`.changedInstance(`$options`);
      val var23: Any = `$composer`.rememberedValue();
      val var10002: Any;
      if (!var19 && var23 != Composer.Companion.getEmpty()) {
         var10002 = var23;
      } else {
         val var16: Function1 = SettingsScreenKt::ChoiceRow$lambda$0$2$0;
         var28 = var14;
         var10001 = var10000;
         `$composer`.updateRememberedValue(var16);
         var10002 = var16;
      }

      val var17: Function1 = var10002 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Segmented(var28, var10001, var17, null, `$composer`, 0, 8);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `ChoiceRow$lambda$1`(
   `$title`: java.lang.String,
   `$note`: java.lang.String,
   `$options`: java.util.List,
   `$selected`: Any,
   `$divider`: Boolean,
   `$onSelect`: Function1,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   ChoiceRow(
      `$title`, `$note`, `$options`, `$selected`, `$divider`, `$onSelect`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`
   );
   return Unit.INSTANCE;
}

fun `Value$lambda$0`(`$text`: java.lang.String, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   Value(`$text`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `AppearanceSettings$lambda$0$0$0`(v: Appearance): Unit {
   Store.INSTANCE.setAppearance(v);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -129489605, startOffset = 8516, endOffset = 8766)
fun `AppearanceSettings$lambda$0`(`$s`: Settings, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C177@8729L31,177@8648L112:SettingsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-129489605, `$changed`, -1, "com.auralys.desktop.AppearanceSettings.<anonymous> (SettingsScreen.kt:176)");
      }

      val modes: java.util.List = CollectionsKt.listOf(
         new Pair[]{TuplesKt.to("Terang", Appearance.LIGHT), TuplesKt.to("Gelap", Appearance.DARK), TuplesKt.to("Ikuti sistem", Appearance.SYSTEM)}
      );
      var var10000: java.lang.String = "Tema";
      var var10001: Any = null;
      var var10002: java.util.List = modes;
      val var10003: Appearance = Appearances.INSTANCE.parse(`$s`.getAppearance());
      var var10004: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 114548026, "CC(remember):SettingsScreen.kt#9igjgp");
      val `it$iv`: Any = `$composer`.rememberedValue();
      val var10005: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var17: Function1 = SettingsScreenKt::AppearanceSettings$lambda$0$0$0;
         var10000 = "Tema";
         var10001 = null;
         var10002 = modes;
         var10004 = false;
         `$composer`.updateRememberedValue(var17);
         var10005 = var17;
      } else {
         var10005 = `it$iv`;
      }

      val var18: Function1 = var10005 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ChoiceRow(var10000, (java.lang.String)var10001, var10002, var10003, var10004, var18, `$composer`, 221622, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `AppearanceSettings$lambda$1$2$0$0`(`$v`: Int, it: Settings): Settings {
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
      `$v`,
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
      Integer.MAX_VALUE,
      -1,
      -1,
      1023,
      null
   );
}

fun `AppearanceSettings$lambda$1$2$0`(v: Int): Unit {
   Store.INSTANCE.update(SettingsScreenKt::AppearanceSettings$lambda$1$2$0$0);
   return Unit.INSTANCE;
}

fun `AppearanceSettings$lambda$1$3$0`(v: Int): Unit {
   RenderMode.INSTANCE.choose(v);
   Toasts.show$default(Toasts.INSTANCE, "Tutup Auralys lalu buka lagi supaya mode grafis berlaku.", false, null, null, 14, null);
   return Unit.INSTANCE;
}

fun `AppearanceSettings$lambda$1$4$0$0`(`$v`: Int, it: Settings): Settings {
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
      `$v`,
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
      -536870913,
      -1,
      -1,
      1023,
      null
   );
}

fun `AppearanceSettings$lambda$1$4$0`(v: Int): Unit {
   Store.INSTANCE.update(SettingsScreenKt::AppearanceSettings$lambda$1$4$0$0);
   return Unit.INSTANCE;
}

fun `AppearanceSettings$lambda$1$5$0$0`(`$v`: Boolean, it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      `$v`,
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
      -17,
      -1,
      -1,
      1023,
      null
   );
}

fun `AppearanceSettings$lambda$1$5$0`(v: Boolean): Unit {
   Store.INSTANCE.update(SettingsScreenKt::AppearanceSettings$lambda$1$5$0$0);
   return Unit.INSTANCE;
}

fun `AppearanceSettings$lambda$1$6$0$0`(`$v`: Boolean, it: Settings): Settings {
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
      `$v`,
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
      -16777217,
      -1,
      -1,
      1023,
      null
   );
}

fun `AppearanceSettings$lambda$1$6$0`(v: Boolean): Unit {
   Store.INSTANCE.update(SettingsScreenKt::AppearanceSettings$lambda$1$6$0$0);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1236260210, startOffset = 8785, endOffset = 10238)
fun `AppearanceSettings$lambda$1`(`$s`: Settings, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(
      `$composer`,
      "C182@9167L43,182@9082L128,183@9482L102,183@9219L365,184@9831L43,184@9593L281,185@9883L10,186@9902L15,187@10057L49,187@9926L180,188@10183L49,188@10115L117:SettingsScreen.kt#31dvcs"
   );
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1236260210, `$changed`, -1, "com.auralys.desktop.AppearanceSettings.<anonymous> (SettingsScreen.kt:181)");
      }

      val var10000: java.util.Collection = CollectionsKt.listOf(TuplesKt.to("Otomatis", 0));
      var var20: java.lang.Iterable = CollectionsKt.listOf(new Integer[]{70, 80, 90, 100, 110, 120, 130});
      var `$i$f$cache`: java.util.Collection = new ArrayList();

      for (Object element$iv$iv : var20) {
         val it: Int = (`value$iv` as java.lang.Number).intValue();
         if (80 <= it && it < 121 || it == `$s`.getZoom()) {
            `$i$f$cache`.add(`value$iv`);
         }
      }

      var20 = `$i$f$cache` as java.util.List;
      `$i$f$cache` = new ArrayList(CollectionsKt.collectionSizeOrDefault(`$i$f$cache` as java.util.List, 10));

      for (Object item$iv$iv : var20) {
         val var58: Int = (var52 as java.lang.Number).intValue();
         `$i$f$cache`.add(TuplesKt.to("$var58%", var58));
      }

      val zoomChoices: java.util.List = CollectionsKt.plus(var10000, `$i$f$cache` as java.util.List);
      var var82: java.lang.String = "Ukuran tampilan";
      var var10001: java.lang.String = "Pintasan: Ctrl dan +, - atau 0.";
      var var10002: java.util.List = zoomChoices;
      var var10003: Int = `$s`.getZoom();
      var var10004: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1659866915, "CC(remember):SettingsScreen.kt#9igjgp");
      var var41: Any = `$composer`.rememberedValue();
      var var10005: Any;
      if (var41 === Composer.Companion.getEmpty()) {
         val var19: Function1 = SettingsScreenKt::AppearanceSettings$lambda$1$2$0;
         var82 = "Ukuran tampilan";
         var10001 = "Pintasan: Ctrl dan +, - atau 0.";
         var10002 = zoomChoices;
         var10004 = false;
         `$composer`.updateRememberedValue(var19);
         var10005 = var19;
      } else {
         var10005 = var41;
      }

      val var22: Function1 = var10005 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ChoiceRow(var82, var10001, var10002, var10003, var10004, var22, `$composer`, 196662, 16);
      var var83: java.lang.String = "Mode grafis";
      var10001 = "Jika jendela Auralys tidak muncul, kosong, atau sering menutup sendiri, pilih Kompatibel atau Perangkat lunak. Berlaku setelah Auralys dibuka ulang.";
      var10002 = CollectionsKt.listOf(new Pair[]{TuplesKt.to("Otomatis", 0), TuplesKt.to("Kompatibel", 1), TuplesKt.to("Perangkat lunak", 2)});
      var10003 = RenderMode.INSTANCE.getLevel();
      var10004 = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1659856776, "CC(remember):SettingsScreen.kt#9igjgp");
      var41 = `$composer`.rememberedValue();
      if (var41 === Composer.Companion.getEmpty()) {
         val var80: Function1 = SettingsScreenKt::AppearanceSettings$lambda$1$3$0;
         var83 = "Mode grafis";
         var10001 = "Jika jendela Auralys tidak muncul, kosong, atau sering menutup sendiri, pilih Kompatibel atau Perangkat lunak. Berlaku setelah Auralys dibuka ulang.";
         var10004 = false;
         `$composer`.updateRememberedValue(var80);
         var10005 = var80;
      } else {
         var10005 = var41;
      }

      val var24: Function1 = var10005 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ChoiceRow(var83, var10001, var10002, var10003, var10004, var24, `$composer`, 197046, 16);
      var var84: java.lang.String = "Kinerja";
      var10001 = "Seimbang: tanpa blur di bilah pemutar dan bayangan besar. Ringan: tanpa bayangan dan animasi tak berujung, untuk PC yang lemah. Semua fitur tetap sama.";
      var10002 = CollectionsKt.listOf(new Pair[]{TuplesKt.to("Penuh", 0), TuplesKt.to("Seimbang", 1), TuplesKt.to("Ringan", 2)});
      var10003 = `$s`.getPerf();
      var10004 = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1659845667, "CC(remember):SettingsScreen.kt#9igjgp");
      var41 = `$composer`.rememberedValue();
      if (var41 === Composer.Companion.getEmpty()) {
         val var81: Function1 = SettingsScreenKt::AppearanceSettings$lambda$1$4$0;
         var84 = "Kinerja";
         var10001 = "Seimbang: tanpa blur di bilah pemutar dan bayangan besar. Ringan: tanpa bayangan dan animasi tak berujung, untuk PC yang lemah. Semua fitur tetap sama.";
         var10004 = false;
         `$composer`.updateRememberedValue(var81);
         var10005 = var81;
      } else {
         var10005 = var41;
      }

      val var26: Function1 = var10005 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ChoiceRow(var84, var10001, var10002, var10003, var10004, var26, `$composer`, 197046, 16);
      ShadeSettingsKt.ShadeRow(`$composer`, 0);
      ShelvesKt.ShelfStyleRow(`$composer`, 0);
      var var85: java.lang.String = "Animasi halus";
      var10001 = if (`$s`.getPerf() >= 2) "Di Kinerja Ringan, animasi yang berjalan terus selalu mati." else null;
      val var93: Boolean = `$s`.getAnimations();
      var var97: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1659838429, "CC(remember):SettingsScreen.kt#9igjgp");
      var41 = `$composer`.rememberedValue();
      val var101: Any;
      if (var41 === Composer.Companion.getEmpty()) {
         val var78: Function1 = SettingsScreenKt::AppearanceSettings$lambda$1$5$0;
         var85 = "Animasi halus";
         var97 = false;
         `$composer`.updateRememberedValue(var78);
         var101 = var78;
      } else {
         var101 = var41;
      }

      val var27: Function1 = var101 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SwitchRow(var85, var10001, var93, var97, var27, `$composer`, 24582, 8);
      var var86: java.lang.String = "Streak di Beranda";
      var10001 = null;
      val var94: Boolean = `$s`.getShowStreak();
      var var98: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1659834397, "CC(remember):SettingsScreen.kt#9igjgp");
      var41 = `$composer`.rememberedValue();
      val var102: Any;
      if (var41 === Composer.Companion.getEmpty()) {
         val var79: Function1 = SettingsScreenKt::AppearanceSettings$lambda$1$6$0;
         var86 = "Streak di Beranda";
         var10001 = null;
         var98 = false;
         `$composer`.updateRememberedValue(var79);
         var102 = var79;
      } else {
         var102 = var41;
      }

      val var28: Function1 = var102 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SwitchRow(var86, var10001, var94, var98, var28, `$composer`, 27702, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `AppearanceSettings$lambda$2`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   AppearanceSettings(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `PlayerSettings$lambda$0$0$0$0`(`$v`: Boolean, it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      false,
      false,
      `$v`,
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
      -65,
      -1,
      -1,
      1023,
      null
   );
}

fun `PlayerSettings$lambda$0$0$0`(v: Boolean): Unit {
   Store.INSTANCE.update(SettingsScreenKt::PlayerSettings$lambda$0$0$0$0);
   return Unit.INSTANCE;
}

fun `PlayerSettings$lambda$0$1$0$0`(`$v`: Boolean, it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      false,
      false,
      false,
      `$v`,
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
      -129,
      -1,
      -1,
      1023,
      null
   );
}

fun `PlayerSettings$lambda$0$1$0`(v: Boolean): Unit {
   Store.INSTANCE.update(SettingsScreenKt::PlayerSettings$lambda$0$1$0$0);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -923047330, startOffset = 10449, endOffset = 10735)
fun `PlayerSettings$lambda$0`(`$s`: Settings, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C199@10556L47,199@10459L144,200@10681L48,200@10612L117:SettingsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-923047330, `$changed`, -1, "com.auralys.desktop.PlayerSettings.<anonymous> (SettingsScreen.kt:199)");
      }

      var var10000: java.lang.String = "Putar otomatis";
      var var10001: java.lang.String = "Saat antrean habis, lanjutkan dengan lagu yang mirip.";
      var var10002: Boolean = `$s`.getAutoplay();
      var var10003: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2009749613, "CC(remember):SettingsScreen.kt#9igjgp");
      var `it$iv`: Any = `$composer`.rememberedValue();
      var var10004: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var15: Function1 = SettingsScreenKt::PlayerSettings$lambda$0$0$0;
         var10000 = "Putar otomatis";
         var10001 = "Saat antrean habis, lanjutkan dengan lagu yang mirip.";
         var10003 = false;
         `$composer`.updateRememberedValue(var15);
         var10004 = var15;
      } else {
         var10004 = `it$iv`;
      }

      var var4: Function1 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SwitchRow(var10000, var10001, var10002, var10003, var4, `$composer`, 24630, 8);
      var10000 = "Samakan volume lagu";
      var10001 = null;
      var10002 = `$s`.getNormalize();
      var10003 = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2009753614, "CC(remember):SettingsScreen.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var26: Function1 = SettingsScreenKt::PlayerSettings$lambda$0$1$0;
         var10000 = "Samakan volume lagu";
         var10001 = null;
         var10003 = false;
         `$composer`.updateRememberedValue(var26);
         var10004 = var26;
      } else {
         var10004 = `it$iv`;
      }

      var4 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SwitchRow(var10000, var10001, var10002, var10003, var4, `$composer`, 27702, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `PlayerSettings$lambda$1$0$0$0$0`(): Unit {
   Overlay.INSTANCE.showDialog(ComposableSingletons$SettingsScreenKt.INSTANCE.getLambda$-921238880$AuralysDesktop_app());
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1220964261, startOffset = 10835, endOffset = 11112)
fun `PlayerSettings$lambda$1$0`(`$player`: PlayerController, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C206@10849L253:SettingsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1220964261, `$changed`, -1, "com.auralys.desktop.PlayerSettings.<anonymous>.<anonymous> (SettingsScreen.kt:206)");
      }

      val var3: Vertical = Alignment.Companion.getCenterVertically();
      val var41: androidx.compose.foundation.layout.Arrangement.Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12)) as androidx.compose.foundation.layout.Arrangement.Horizontal;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val var40: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(var41, var3, `$composer`, 14 and 432 shr 3 or 112 and 432 shr 3);
      val `$changed$iv$iv`: Int = 112 and 432 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var40);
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

      var var43: java.lang.String;
      label34: {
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
         val `$changedx`: Int = 6 or 112 and 432 shr 6;
         val `$this$PlayerSettings_u24lambda_u241_u240_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1412482824, "C207@10972L38,208@11041L46,208@11027L61:SettingsScreen.kt#31dvcs");
         val var10000: SoundStyle = `$player`.getStyle();
         if (var10000 != null) {
            var43 = var10000.getLabel();
            if (var43 != null) {
               break label34;
            }
         }

         var43 = "Kustom";
      }

      Value(var43, `$composer`, 0);
      var43 = "Pilih";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1201364165, "CC(remember):SettingsScreen.kt#9igjgp");
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var45: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         var45 = SettingsScreenKt::PlayerSettings$lambda$1$0$0$0$0;
         var43 = "Pilih";
         `$composer`.updateRememberedValue(var45);
         var45 = var45;
      } else {
         var45 = `it$iv`;
      }

      val var39: Function0 = var45 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var43, var39, null, null, false, false, false, `$composer`, 54, 124);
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

fun `PlayerSettings$lambda$1$1$0$0$0`(): Unit {
   Overlay.INSTANCE.showDialog(ComposableSingletons$SettingsScreenKt.INSTANCE.getLambda$654231497$AuralysDesktop_app());
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 380949188, startOffset = 11145, endOffset = 11404)
fun `PlayerSettings$lambda$1$1`(`$s`: Settings, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C212@11159L235:SettingsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(380949188, `$changed`, -1, "com.auralys.desktop.PlayerSettings.<anonymous>.<anonymous> (SettingsScreen.kt:212)");
      }

      val var3: Vertical = Alignment.Companion.getCenterVertically();
      val var41: androidx.compose.foundation.layout.Arrangement.Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12)) as androidx.compose.foundation.layout.Arrangement.Horizontal;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val var40: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(var41, var3, `$composer`, 14 and 432 shr 3 or 112 and 432 shr 3);
      val `$changed$iv$iv`: Int = 112 and 432 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var40);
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
      val `$changedx`: Int = 6 or 112 and 432 shr 6;
      val `$this$PlayerSettings_u24lambda_u241_u241_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 381429441, "C213@11282L17,214@11329L50,214@11316L64:SettingsScreen.kt#31dvcs");
      Value(`$s`.getEqPreset(), `$composer`, 0);
      var var10000: java.lang.String = "Buka";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1511715022, "CC(remember):SettingsScreen.kt#9igjgp");
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var43: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         var43 = SettingsScreenKt::PlayerSettings$lambda$1$1$0$0$0;
         var10000 = "Buka";
         `$composer`.updateRememberedValue(var43);
         var43 = var43;
      } else {
         var43 = `it$iv`;
      }

      val var39: Function0 = var43 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, var39, null, null, false, false, false, `$composer`, 54, 124);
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
@FunctionKeyMeta(key = 1815727637, startOffset = 10800, endOffset = 11526)
fun `PlayerSettings$lambda$1`(`$player`: PlayerController, `$s`: Settings, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C205@10835L277,205@10810L302,211@11145L259,211@11121L283,217@11413L107:SettingsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1815727637, `$changed`, -1, "com.auralys.desktop.PlayerSettings.<anonymous> (SettingsScreen.kt:205)");
      }

      SettingRow(
         "Gaya suara",
         null,
         false,
         ComposableLambdaKt.rememberComposableLambda(-1220964261, true, SettingsScreenKt::PlayerSettings$lambda$1$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         3078,
         6
      );
      SettingRow(
         "Equalizer",
         null,
         false,
         ComposableLambdaKt.rememberComposableLambda(380949188, true, SettingsScreenKt::PlayerSettings$lambda$1$1, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         3078,
         6
      );
      SettingRow("Timer tidur", null, false, ComposableSingletons$SettingsScreenKt.INSTANCE.getLambda$166120035$AuralysDesktop_app(), `$composer`, 3462, 2);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `PlayerSettings$lambda$2`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   PlayerSettings(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `LyricsSettings$lambda$0$0$0$0`(`$v`: Int, it: Settings): Settings {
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
      `$v`,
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
      -32769,
      -1,
      -1,
      1023,
      null
   );
}

fun `LyricsSettings$lambda$0$0$0`(v: Int): Unit {
   Store.INSTANCE.update(SettingsScreenKt::LyricsSettings$lambda$0$0$0$0);
   return Unit.INSTANCE;
}

fun `LyricsSettings$lambda$0$1$0$0`(`$v`: Boolean, it: Settings): Settings {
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
      `$v`,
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
      -65537,
      -1,
      -1,
      1023,
      null
   );
}

fun `LyricsSettings$lambda$0$1$0`(v: Boolean): Unit {
   Store.INSTANCE.update(SettingsScreenKt::LyricsSettings$lambda$0$1$0$0);
   return Unit.INSTANCE;
}

fun `LyricsSettings$lambda$0$2$0$0`(`$v`: Boolean, it: Settings): Settings {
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
      `$v`,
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
      -131073,
      -1,
      -1,
      1023,
      null
   );
}

fun `LyricsSettings$lambda$0$2$0`(v: Boolean): Unit {
   Store.INSTANCE.update(SettingsScreenKt::LyricsSettings$lambda$0$2$0$0);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1356495317, startOffset = 11703, endOffset = 12131)
fun `LyricsSettings$lambda$0`(`$s`: Settings, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C227@11810L49,227@11713L146,228@11918L50,228@11868L100,229@12076L49,229@11977L148:SettingsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1356495317, `$changed`, -1, "com.auralys.desktop.LyricsSettings.<anonymous> (SettingsScreen.kt:227)");
      }

      var var10000: java.lang.String = "Ukuran huruf";
      var var10001: Any = null;
      val var10002: java.util.List = CollectionsKt.listOf(new Pair[]{TuplesKt.to("Kecil", 0), TuplesKt.to("Sedang", 1), TuplesKt.to("Besar", 2)});
      val var10003: Int = `$s`.getLyricsSize();
      var var10004: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2078061820, "CC(remember):SettingsScreen.kt#9igjgp");
      var `it$iv`: Any = `$composer`.rememberedValue();
      val var10005: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var16: Function1 = SettingsScreenKt::LyricsSettings$lambda$0$0$0;
         var10000 = "Ukuran huruf";
         var10001 = null;
         var10004 = false;
         `$composer`.updateRememberedValue(var16);
         var10005 = var16;
      } else {
         var10005 = `it$iv`;
      }

      var var17: Function1 = var10005 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ChoiceRow(var10000, (java.lang.String)var10001, var10002, var10003, var10004, var17, `$composer`, 197046, 16);
      var10000 = "Sapuan per kata";
      var10001 = null;
      val var44: Boolean = `$s`.getLyricsSweep();
      var var46: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2078065277, "CC(remember):SettingsScreen.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      val var48: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var38: Function1 = SettingsScreenKt::LyricsSettings$lambda$0$1$0;
         var10000 = "Sapuan per kata";
         var10001 = null;
         var46 = false;
         `$composer`.updateRememberedValue(var38);
         var48 = var38;
      } else {
         var48 = `it$iv`;
      }

      var17 = var48 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SwitchRow(var10000, (java.lang.String)var10001, var44, var46, var17, `$composer`, 24630, 8);
      var10000 = "Kaburkan baris lain";
      var10001 = "Hanya berlaku di Kinerja Penuh.";
      val var45: Boolean = `$s`.getLyricsBlur();
      var var47: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2078070332, "CC(remember):SettingsScreen.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      val var49: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var39: Function1 = SettingsScreenKt::LyricsSettings$lambda$0$2$0;
         var10000 = "Kaburkan baris lain";
         var10001 = "Hanya berlaku di Kinerja Penuh.";
         var47 = false;
         `$composer`.updateRememberedValue(var39);
         var49 = var39;
      } else {
         var49 = `it$iv`;
      }

      var17 = var49 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SwitchRow(var10000, (java.lang.String)var10001, var45, var47, var17, `$composer`, 27702, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `LyricsSettings$lambda$1`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   LyricsSettings(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `ContentSettings$lambda$2$0$4$0$0$0$0`(`$code`: java.lang.String, it: Settings): Settings {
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
      `$code`,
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
      -262145,
      -1,
      -1,
      1023,
      null
   );
}

fun `ContentSettings$lambda$2$0$4$0$0$0`(`$name`: java.lang.String, `$code`: java.lang.String): Unit {
   Store.INSTANCE.update(SettingsScreenKt::ContentSettings$lambda$2$0$4$0$0$0$0);
   applyLocale();
   Toasts.show$default(Toasts.INSTANCE, "Negara: $`$name`. Muat ulang Beranda untuk melihatnya.", false, null, null, 14, null);
   return Unit.INSTANCE;
}

fun `ContentSettings$lambda$2$0$4$0`(`$origin$delegate`: MutableState, `$country`: java.lang.String): Unit {
   val var10000: Overlay = Overlay.INSTANCE;
   val var22: Long = Offset.plus-MK-Hz9U(
      ContentSettings$lambda$2$0$1(`$origin$delegate`),
      Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(-120.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(44.0F) and 4294967295L)
   );
   val var17: java.lang.Iterable = countries;
   val `destination$iv$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(countries, 10));

   for (Object item$iv$iv : var17) {
      val code: java.lang.String = (var20 as Pair).component1() as java.lang.String;
      val name: java.lang.String = (var20 as Pair).component2() as java.lang.String;
      `destination$iv$iv`.add(
         new MenuEntry(
            name,
            if (code == `$country`) CheckKt.getCheck(Rounded.INSTANCE) else null,
            false,
            false,
            SettingsScreenKt::ContentSettings$lambda$2$0$4$0$0$0,
            12,
            null
         )
      );
   }

   var10000.showMenu-9KIMszo(var22, `destination$iv$iv` as MutableList<MenuEntry>, "Negara");
   return Unit.INSTANCE;
}

fun `ContentSettings$lambda$2$0$5$0`(`$origin$delegate`: MutableState, it: LayoutCoordinates): Unit {
   ContentSettings$lambda$2$0$2(`$origin$delegate`, LayoutCoordinatesKt.positionInRoot(it));
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 121162742, startOffset = 13770, endOffset = 14362)
fun `ContentSettings$lambda$2$0`(`$country`: java.lang.String, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C263@13798L40,264@13922L354,268@14319L32,264@13851L501:SettingsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(121162742, `$changed`, -1, "com.auralys.desktop.ContentSettings.<anonymous>.<anonymous> (SettingsScreen.kt:263)");
      }

      ComposerKt.sourceInformationMarkerStart(`$composer`, 473279006, "CC(remember):SettingsScreen.kt#9igjgp");
      var `it$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var30: Any = SnapshotStateKt.mutableStateOf$default(Offset.box-impl(Offset.Companion.getZero-F1C5BW0()), null, 2, null);
         `$composer`.updateRememberedValue(var30);
         var10000 = (Pair)var30;
      } else {
         var10000 = (Pair)`it$iv`;
      }

      val var4: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var21: java.util.Iterator = countries.iterator();

      while (true) {
         if (!var21.hasNext()) {
            var10000 = null;
            break;
         }

         `it$iv` = var21.next();
         if ((`it$iv` as Pair).getFirst() == `$country`) {
            var10000 = `it$iv`;
            break;
         }
      }

      label48: {
         var10000 = var10000 as Pair;
         if (var10000 as Pair != null) {
            var10000 = var10000.getSecond() as java.lang.String;
            if (var10000 != null) {
               break label48;
            }
         }

         var10000 = `$country`;
      }

      ComposerKt.sourceInformationMarkerStart(`$composer`, 473283288, "CC(remember):SettingsScreen.kt#9igjgp");
      val var19: Boolean = `$composer`.changed(`$country`);
      `it$iv` = `$composer`.rememberedValue();
      var var38: Any;
      if (!var19 && `it$iv` != Composer.Companion.getEmpty()) {
         var38 = `it$iv`;
      } else {
         var38 = SettingsScreenKt::ContentSettings$lambda$2$0$4$0;
         `$composer`.updateRememberedValue(var38);
         var38 = var38;
      }

      val var16: Function0 = var38 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var38 = var16;
      val var10002: Modifier = Modifier.Companion as Modifier;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 473295670, "CC(remember):SettingsScreen.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      val var10003: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var15: Function1 = SettingsScreenKt::ContentSettings$lambda$2$0$5$0;
         var38 = var16;
         `$composer`.updateRememberedValue(var15);
         var10003 = var15;
      } else {
         var10003 = `it$iv`;
      }

      val var17: Function1 = var10003 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(
         (java.lang.String)var10000,
         (Function0<Unit>)var38,
         OnGloballyPositionedModifierKt.onGloballyPositioned(var10002, var17),
         null,
         false,
         false,
         false,
         `$composer`,
         384,
         120
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `ContentSettings$lambda$2$1$4$0$0$0$0`(`$code`: java.lang.String, it: Settings): Settings {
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
      `$code`,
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
      -524289,
      -1,
      -1,
      1023,
      null
   );
}

fun `ContentSettings$lambda$2$1$4$0$0$0`(`$name`: java.lang.String, `$code`: java.lang.String): Unit {
   Store.INSTANCE.update(SettingsScreenKt::ContentSettings$lambda$2$1$4$0$0$0$0);
   applyLocale();
   Toasts.show$default(Toasts.INSTANCE, "Bahasa: $`$name`", false, null, null, 14, null);
   return Unit.INSTANCE;
}

fun `ContentSettings$lambda$2$1$4$0`(`$origin$delegate`: MutableState, `$language`: java.lang.String): Unit {
   val var10000: Overlay = Overlay.INSTANCE;
   val var22: Long = Offset.plus-MK-Hz9U(
      ContentSettings$lambda$2$1$1(`$origin$delegate`),
      Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(-120.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(44.0F) and 4294967295L)
   );
   val var17: java.lang.Iterable = languages;
   val `destination$iv$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(languages, 10));

   for (Object item$iv$iv : var17) {
      val code: java.lang.String = (var20 as Pair).component1() as java.lang.String;
      val name: java.lang.String = (var20 as Pair).component2() as java.lang.String;
      `destination$iv$iv`.add(
         new MenuEntry(
            name,
            if (code == `$language`) CheckKt.getCheck(Rounded.INSTANCE) else null,
            false,
            false,
            SettingsScreenKt::ContentSettings$lambda$2$1$4$0$0$0,
            12,
            null
         )
      );
   }

   var10000.showMenu-9KIMszo(var22, `destination$iv$iv` as MutableList<MenuEntry>, "Bahasa");
   return Unit.INSTANCE;
}

fun `ContentSettings$lambda$2$1$5$0`(`$origin$delegate`: MutableState, it: LayoutCoordinates): Unit {
   ContentSettings$lambda$2$1$2(`$origin$delegate`, LayoutCoordinatesKt.positionInRoot(it));
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -242804627, startOffset = 14416, endOffset = 14974)
fun `ContentSettings$lambda$2$1`(`$language`: java.lang.String, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C271@14444L40,272@14570L318,276@14931L32,272@14497L467:SettingsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-242804627, `$changed`, -1, "com.auralys.desktop.ContentSettings.<anonymous>.<anonymous> (SettingsScreen.kt:271)");
      }

      ComposerKt.sourceInformationMarkerStart(`$composer`, -1407011627, "CC(remember):SettingsScreen.kt#9igjgp");
      var `it$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var30: Any = SnapshotStateKt.mutableStateOf$default(Offset.box-impl(Offset.Companion.getZero-F1C5BW0()), null, 2, null);
         `$composer`.updateRememberedValue(var30);
         var10000 = (Pair)var30;
      } else {
         var10000 = (Pair)`it$iv`;
      }

      val var4: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var21: java.util.Iterator = languages.iterator();

      while (true) {
         if (!var21.hasNext()) {
            var10000 = null;
            break;
         }

         `it$iv` = var21.next();
         if ((`it$iv` as Pair).getFirst() == `$language`) {
            var10000 = `it$iv`;
            break;
         }
      }

      label48: {
         var10000 = var10000 as Pair;
         if (var10000 as Pair != null) {
            var10000 = var10000.getSecond() as java.lang.String;
            if (var10000 != null) {
               break label48;
            }
         }

         var10000 = `$language`;
      }

      ComposerKt.sourceInformationMarkerStart(`$composer`, -1407007317, "CC(remember):SettingsScreen.kt#9igjgp");
      val var19: Boolean = `$composer`.changed(`$language`);
      `it$iv` = `$composer`.rememberedValue();
      var var38: Any;
      if (!var19 && `it$iv` != Composer.Companion.getEmpty()) {
         var38 = `it$iv`;
      } else {
         var38 = SettingsScreenKt::ContentSettings$lambda$2$1$4$0;
         `$composer`.updateRememberedValue(var38);
         var38 = var38;
      }

      val var16: Function0 = var38 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var38 = var16;
      val var10002: Modifier = Modifier.Companion as Modifier;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1406996051, "CC(remember):SettingsScreen.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      val var10003: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var15: Function1 = SettingsScreenKt::ContentSettings$lambda$2$1$5$0;
         var38 = var16;
         `$composer`.updateRememberedValue(var15);
         var10003 = var15;
      } else {
         var10003 = `it$iv`;
      }

      val var17: Function1 = var10003 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(
         (java.lang.String)var10000,
         (Function0<Unit>)var38,
         OnGloballyPositionedModifierKt.onGloballyPositioned(var10002, var17),
         null,
         false,
         false,
         false,
         `$composer`,
         384,
         120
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
@FunctionKeyMeta(key = -1027805444, startOffset = 13732, endOffset = 14980)
fun `ContentSettings$lambda$2`(`$country`: java.lang.String, `$language`: java.lang.String, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C262@13770L592,262@13742L620,270@14416L558,270@14371L603:SettingsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1027805444, `$changed`, -1, "com.auralys.desktop.ContentSettings.<anonymous> (SettingsScreen.kt:262)");
      }

      SettingRow(
         "Negara konten",
         null,
         false,
         ComposableLambdaKt.rememberComposableLambda(121162742, true, SettingsScreenKt::ContentSettings$lambda$2$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         3078,
         6
      );
      SettingRow(
         "Bahasa konten",
         null,
         false,
         ComposableLambdaKt.rememberComposableLambda(-242804627, true, SettingsScreenKt::ContentSettings$lambda$2$1, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         3462,
         2
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `ContentSettings$lambda$3`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   ContentSettings(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `chooseFolder$lambda$0`(`$initial`: File, `$onPick`: Function1) {
   val var3: JFileChooser = new JFileChooser(`$initial`);
   var3.setFileSelectionMode(1);
   var3.setDialogTitle("Pilih folder unduhan");
   if (var3.showOpenDialog(null) == 0) {
      val var10001: File = var3.getSelectedFile();
      `$onPick`.invoke(var10001);
   }
}

fun `StorageSettings$lambda$3$0$0$0$0`(`$cacheMb$delegate`: MutableState): Unit {
   StreamCache.INSTANCE.clear();
   StorageSettings$lambda$2(`$cacheMb$delegate`, 0L);
   Toasts.show$default(Toasts.INSTANCE, "Cache dibersihkan", false, null, null, 14, null);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1787339468, startOffset = 15841, endOffset = 16128)
fun `StorageSettings$lambda$3$0`(`$cacheMb$delegate`: MutableState, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C301@15855L263:SettingsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1787339468, `$changed`, -1, "com.auralys.desktop.StorageSettings.<anonymous>.<anonymous> (SettingsScreen.kt:301)");
      }

      val var3: Vertical = Alignment.Companion.getCenterVertically();
      val var42: androidx.compose.foundation.layout.Arrangement.Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12)) as androidx.compose.foundation.layout.Arrangement.Horizontal;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val var41: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(var42, var3, `$composer`, 14 and 432 shr 3 or 112 and 432 shr 3);
      val `$changed$iv$iv`: Int = 112 and 432 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var41);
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
      val `$changedx`: Int = 6 or 112 and 432 shr 6;
      val `$this$StorageSettings_u24lambda_u243_u240_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 101443437, "C302@15978L20,303@16033L70,303@16015L89:SettingsScreen.kt#31dvcs");
      Value("${StorageSettings$lambda$1(`$cacheMb$delegate`)} MB", `$composer`, 0);
      var var10000: java.lang.String = "Bersihkan";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1250200062, "CC(remember):SettingsScreen.kt#9igjgp");
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var43: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         var43 = SettingsScreenKt::StorageSettings$lambda$3$0$0$0$0;
         var10000 = "Bersihkan";
         `$composer`.updateRememberedValue(var43);
         var43 = var43;
      } else {
         var43 = `it$iv`;
      }

      val var40: Function0 = var43 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, var40, null, null, false, false, false, `$composer`, 54, 124);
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

fun `StorageSettings$lambda$3$1$0$0`(`$v`: Int, it: Settings): Settings {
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
      `$v`,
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
      -8388609,
      -1,
      -1,
      1023,
      null
   );
}

fun `StorageSettings$lambda$3$1$0`(v: Int): Unit {
   Store.INSTANCE.update(SettingsScreenKt::StorageSettings$lambda$3$1$0$0);
   StreamCache.INSTANCE.trim(v);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1358659642, startOffset = 15753, endOffset = 16383)
fun `StorageSettings$lambda$3`(`$s`: Settings, `$cacheMb$delegate`: MutableState, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C300@15841L287,300@15763L365,306@16307L70,306@16137L240:SettingsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1358659642, `$changed`, -1, "com.auralys.desktop.StorageSettings.<anonymous> (SettingsScreen.kt:300)");
      }

      SettingRow(
         "Cache lagu",
         "Lagu yang baru diputar, supaya putar ulang cepat.",
         false,
         ComposableLambdaKt.rememberComposableLambda(-1787339468, true, SettingsScreenKt::StorageSettings$lambda$3$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         3126,
         4
      );
      var var10000: java.lang.String = "Batas cache";
      var var10001: java.lang.String = "Jumlah lagu terakhir yang disimpan (paling banyak sekitar 1 GB).";
      val var10002: java.util.List = CollectionsKt.listOf(new Pair[]{TuplesKt.to("20", 20), TuplesKt.to("40", 40), TuplesKt.to("100", 100)});
      val var10003: Int = `$s`.getCacheLimit();
      var var10004: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1875776, "CC(remember):SettingsScreen.kt#9igjgp");
      val `it$iv`: Any = `$composer`.rememberedValue();
      val var10005: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var17: Function1 = SettingsScreenKt::StorageSettings$lambda$3$1$0;
         var10000 = "Batas cache";
         var10001 = "Jumlah lagu terakhir yang disimpan (paling banyak sekitar 1 GB).";
         var10004 = false;
         `$composer`.updateRememberedValue(var17);
         var10005 = var17;
      } else {
         var10005 = `it$iv`;
      }

      val var18: Function1 = var10005 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ChoiceRow(var10000, var10001, var10002, var10003, var10004, var18, `$composer`, 221622, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `StorageSettings$lambda$4$0$0$0`(`$v`: Boolean, it: Settings): Settings {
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
      `$v`,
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
      -134217729,
      -1,
      -1,
      1023,
      null
   );
}

fun `StorageSettings$lambda$4$0$0`(v: Boolean): Unit {
   Store.INSTANCE.update(SettingsScreenKt::StorageSettings$lambda$4$0$0$0);
   return Unit.INSTANCE;
}

fun `StorageSettings$lambda$4$1$0$0$0`(`$folder`: File): Unit {
   openFolder(`$folder`);
   return Unit.INSTANCE;
}

fun `StorageSettings$lambda$4$1$0$1$0$0$0`(`$f`: File, it: Settings): Settings {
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
      `$f`.getPath(),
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
      -4194305,
      -1,
      -1,
      1023,
      null
   );
}

fun `StorageSettings$lambda$4$1$0$1$0$0`(f: File): Unit {
   Store.INSTANCE.update(SettingsScreenKt::StorageSettings$lambda$4$1$0$1$0$0$0);
   return Unit.INSTANCE;
}

fun `StorageSettings$lambda$4$1$0$1$0`(`$folder`: File): Unit {
   chooseFolder(`$folder`, SettingsScreenKt::StorageSettings$lambda$4$1$0$1$0$0);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 713169373, startOffset = 16675, endOffset = 16934)
fun `StorageSettings$lambda$4$1`(`$folder`: File, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C311@16689L235:SettingsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(713169373, `$changed`, -1, "com.auralys.desktop.StorageSettings.<anonymous>.<anonymous> (SettingsScreen.kt:311)");
      }

      val var40: androidx.compose.foundation.layout.Arrangement.Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as androidx.compose.foundation.layout.Arrangement.Horizontal;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `modifier$iv`: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(var40, Alignment.Companion.getTop(), `$composer`, 14 and 48 shr 3 or 112 and 48 shr 3);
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 48 shr 6;
      val `$this$StorageSettings_u24lambda_u244_u241_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 588900783, "C312@16776L22,312@16763L36,313@16829L80,313@16816L94:SettingsScreen.kt#31dvcs");
      var var10000: java.lang.String = "Buka";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 711733751, "CC(remember):SettingsScreen.kt#9igjgp");
      var `invalid$iv`: Boolean = `$composer`.changedInstance(`$folder`);
      var `it$iv`: Any = `$composer`.rememberedValue();
      var var51: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var51 = `it$iv`;
      } else {
         var51 = SettingsScreenKt::StorageSettings$lambda$4$1$0$0$0;
         var10000 = "Buka";
         `$composer`.updateRememberedValue(var51);
         var51 = var51;
      }

      var var39: Function0 = var51 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, var39, null, null, false, false, false, `$composer`, 6, 124);
      var10000 = "Ubah";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 711735505, "CC(remember):SettingsScreen.kt#9igjgp");
      `invalid$iv` = `$composer`.changedInstance(`$folder`);
      `it$iv` = `$composer`.rememberedValue();
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var51 = `it$iv`;
      } else {
         var51 = SettingsScreenKt::StorageSettings$lambda$4$1$0$1$0;
         var10000 = "Ubah";
         `$composer`.updateRememberedValue(var51);
         var51 = var51;
      }

      var39 = var51 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, var39, null, null, false, false, false, `$composer`, 6, 124);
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
@FunctionKeyMeta(key = 361337699, startOffset = 16405, endOffset = 17090)
fun `StorageSettings$lambda$4`(`$s`: Settings, `$folder`: File, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C309@16567L57,309@16415L209,310@16675L259,310@16633L301,316@16943L141:SettingsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(361337699, `$changed`, -1, "com.auralys.desktop.StorageSettings.<anonymous> (SettingsScreen.kt:309)");
      }

      var var10000: java.lang.String = "Unduh lagu yang disukai";
      var var10001: java.lang.String = "Lagu yang kamu sukai ikut disimpan di folder unduhan, supaya bisa diputar tanpa internet.";
      val var10002: Boolean = `$s`.getAutoDownloadOnLike();
      var var10003: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -646816996, "CC(remember):SettingsScreen.kt#9igjgp");
      val `it$iv`: Any = `$composer`.rememberedValue();
      val var10004: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var16: Function1 = SettingsScreenKt::StorageSettings$lambda$4$0$0;
         var10000 = "Unduh lagu yang disukai";
         var10001 = "Lagu yang kamu sukai ikut disimpan di folder unduhan, supaya bisa diputar tanpa internet.";
         var10003 = false;
         `$composer`.updateRememberedValue(var16);
         var10004 = var16;
      } else {
         var10004 = `it$iv`;
      }

      val var5: Function1 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SwitchRow(var10000, var10001, var10002, var10003, var5, `$composer`, 24630, 8);
      SettingRow(
         "Folder unduhan",
         `$folder`.getPath(),
         false,
         ComposableLambdaKt.rememberComposableLambda(713169373, true, SettingsScreenKt::StorageSettings$lambda$4$1, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         3078,
         4
      );
      SettingRow("Lagu terunduh", null, false, ComposableSingletons$SettingsScreenKt.INSTANCE.getLambda$-1167121260$AuralysDesktop_app(), `$composer`, 3462, 2);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `StorageSettings$lambda$5`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   StorageSettings(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `PrivacySettings$lambda$0$0$0$0`(`$v`: Boolean, it: Settings): Settings {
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
      `$v`,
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
      -1048577,
      -1,
      -1,
      1023,
      null
   );
}

fun `PrivacySettings$lambda$0$0$0`(v: Boolean): Unit {
   Store.INSTANCE.update(SettingsScreenKt::PrivacySettings$lambda$0$0$0$0);
   return Unit.INSTANCE;
}

fun `PrivacySettings$lambda$0$1$0$0$0$0`(it: Settings): Settings {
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
      CollectionsKt.emptyList(),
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
      -2097153,
      -1,
      -1,
      1023,
      null
   );
}

fun `PrivacySettings$lambda$0$1$0$0$0`(): Unit {
   Store.INSTANCE.update(SettingsScreenKt::PrivacySettings$lambda$0$1$0$0$0$0);
   Toasts.show$default(Toasts.INSTANCE, "Pencarian dihapus", false, null, null, 14, null);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1937511358, startOffset = 18088, endOffset = 18416)
fun `PrivacySettings$lambda$0$1`(`$s`: Settings, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C338@18102L304:SettingsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1937511358, `$changed`, -1, "com.auralys.desktop.PrivacySettings.<anonymous>.<anonymous> (SettingsScreen.kt:338)");
      }

      val var3: Vertical = Alignment.Companion.getCenterVertically();
      val var41: androidx.compose.foundation.layout.Arrangement.Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12)) as androidx.compose.foundation.layout.Arrangement.Horizontal;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val var40: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(var41, var3, `$composer`, 14 and 432 shr 3 or 112 and 432 shr 3);
      val `$changed$iv$iv`: Int = 112 and 432 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var40);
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
      val `$changedx`: Int = 6 or 112 and 432 shr 6;
      val `$this$PrivacySettings_u24lambda_u240_u241_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2098698906, "C339@18225L43,340@18299L92,340@18285L107:SettingsScreen.kt#31dvcs");
      Value("${`$s`.getRecentSearches().size()} pencarian", `$composer`, 0);
      var var10000: java.lang.String = "Hapus";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 483344254, "CC(remember):SettingsScreen.kt#9igjgp");
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var43: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         var43 = SettingsScreenKt::PrivacySettings$lambda$0$1$0$0$0;
         var10000 = "Hapus";
         `$composer`.updateRememberedValue(var43);
         var43 = var43;
      } else {
         var43 = `it$iv`;
      }

      val var39: Function0 = var43 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, var39, null, null, false, false, false, `$composer`, 54, 124);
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
@FunctionKeyMeta(key = 1152510541, startOffset = 17263, endOffset = 18422)
fun `PrivacySettings$lambda$0`(`$s`: Settings, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C326@17405L50,326@17273L182,327@17464L559,337@18088L328,337@18032L384:SettingsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1152510541, `$changed`, -1, "com.auralys.desktop.PrivacySettings.<anonymous> (SettingsScreen.kt:326)");
      }

      var var10000: java.lang.String = "Simpan riwayat dengar";
      var var10001: java.lang.String = "Dipakai untuk Terakhir diputar dan Statistik. Hanya tersimpan di komputer ini.";
      val var10002: Boolean = `$s`.getSaveHistory();
      var var10003: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -538927873, "CC(remember):SettingsScreen.kt#9igjgp");
      val `it$iv`: Any = `$composer`.rememberedValue();
      val var10004: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var15: Function1 = SettingsScreenKt::PrivacySettings$lambda$0$0$0;
         var10000 = "Simpan riwayat dengar";
         var10001 = "Dipakai untuk Terakhir diputar dan Statistik. Hanya tersimpan di komputer ini.";
         var10003 = false;
         `$composer`.updateRememberedValue(var15);
         var10004 = var15;
      } else {
         var10004 = `it$iv`;
      }

      val var4: Function1 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SwitchRow(var10000, var10001, var10002, var10003, var4, `$composer`, 24630, 8);
      SettingRow(
         "Hapus riwayat dengar",
         "${Store.INSTANCE.getEvents().size()} catatan akan dihapus, termasuk Statistik.",
         false,
         ComposableSingletons$SettingsScreenKt.INSTANCE.getLambda$-1993488569$AuralysDesktop_app(),
         `$composer`,
         3078,
         4
      );
      SettingRow(
         "Hapus pencarian terakhir",
         null,
         false,
         ComposableLambdaKt.rememberComposableLambda(1937511358, true, SettingsScreenKt::PrivacySettings$lambda$0$1, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         3462,
         2
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `PrivacySettings$lambda$1`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   PrivacySettings(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `BackupSettings$lambda$0`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   BackupSettings(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `ImportBackupDialog$lambda$0$0$0`(`$dismiss`: Function0, `$file`: File): Unit {
   var var2: Any;
   try {
      Store.INSTANCE.importFrom(`$file`);
      var2 = Result.constructor-impl(Unit.INSTANCE);
   } catch (var6: java.lang.Throwable) {
      var2 = Result.constructor-impl(ResultKt.createFailure(var6));
   }

   if (Result.isSuccess-impl(var2)) {
      val it: Unit = var2 as Unit;
      Toasts.show$default(Toasts.INSTANCE, "Cadangan dipulihkan", false, null, null, 14, null);
   }

   val var10000: java.lang.Throwable = Result.exceptionOrNull-impl(var2);
   if (var10000 != null) {
      Toasts.show$default(Toasts.INSTANCE, "Cadangan tidak bisa dipulihkan: ${var10000.getMessage()}", true, null, null, 12, null);
   }

   `$dismiss`.invoke();
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 281325519, startOffset = 21191, endOffset = 21529)
fun `ImportBackupDialog$lambda$0`(`$dismiss`: Function0, `$file`: File, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C392@21201L22,393@21251L256,393@21232L291:SettingsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(281325519, `$changed`, -1, "com.auralys.desktop.ImportBackupDialog.<anonymous> (SettingsScreen.kt:392)");
      }

      WidgetsKt.Pill("Batal", `$dismiss`, null, null, false, false, false, `$composer`, 6, 124);
      var var10000: java.lang.String = "Ganti data";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -229113713, "CC(remember):SettingsScreen.kt#9igjgp");
      val `invalid$iv`: Boolean = `$composer`.changedInstance(`$file`) or `$composer`.changed(`$dismiss`);
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var13: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var13 = `it$iv`;
      } else {
         var13 = SettingsScreenKt::ImportBackupDialog$lambda$0$0$0;
         var10000 = "Ganti data";
         `$composer`.updateRememberedValue(var13);
         var13 = var13;
      }

      val var4: Function0 = var13 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, var4, null, null, false, false, true, `$composer`, 1572870, 60);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `ImportBackupDialog$lambda$1`(`$file`: File, `$info`: Store.BackupInfo, `$dismiss`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   ImportBackupDialog(`$file`, `$info`, `$dismiss`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `AboutSettings$lambda$0`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   AboutSettings(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

@JvmSynthetic
fun `access$ImportBackupDialog`(file: File, info: Store.BackupInfo, dismiss: Function0, `$composer`: Composer, `$changed`: Int) {
   ImportBackupDialog(file, info, dismiss, `$composer`, `$changed`);
}

@JvmSynthetic
fun `access$openFolder`(dir: File) {
   openFolder(dir);
}
