
package com.auralys.desktop

import androidx.compose.animation.core.AnimateAsStateKt
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.AnimationSpecKt
import androidx.compose.animation.core.DurationBasedAnimationSpec
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.InfiniteRepeatableSpec
import androidx.compose.animation.core.InfiniteTransition
import androidx.compose.animation.core.InfiniteTransitionKt
import androidx.compose.animation.core.RepeatMode
import androidx.compose.foundation.OverscrollEffect
import androidx.compose.foundation.gestures.FlingBehavior
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxKt
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxScopeInstance
import androidx.compose.foundation.layout.BoxWithConstraintsKt
import androidx.compose.foundation.layout.BoxWithConstraintsScope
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
import androidx.compose.foundation.lazy.LazyDslKt
import androidx.compose.foundation.lazy.LazyListItemInfo
import androidx.compose.foundation.lazy.LazyListLayoutInfo
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyListStateKt
import androidx.compose.foundation.shape.RoundedCornerShapeKt
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material.icons.Icons.Rounded
import androidx.compose.material.icons.rounded.BedtimeKt
import androidx.compose.material.icons.rounded.DownloadDoneKt
import androidx.compose.material.icons.rounded.DownloadKt
import androidx.compose.material.icons.rounded.EqualizerKt
import androidx.compose.material.icons.rounded.FavoriteBorderKt
import androidx.compose.material.icons.rounded.FavoriteKt
import androidx.compose.material.icons.rounded.FullscreenKt
import androidx.compose.material.icons.rounded.GraphicEqKt
import androidx.compose.material.icons.rounded.ShareKt
import androidx.compose.material3.ProgressIndicatorKt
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
import androidx.compose.runtime.MutableLongState
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.SnapshotLongStateKt
import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.State
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Alignment
import androidx.compose.ui.ComposedModifierKt
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment.Horizontal
import androidx.compose.ui.Alignment.Vertical
import androidx.compose.ui.draw.BlurKt
import androidx.compose.ui.draw.ClipKt
import androidx.compose.ui.draw.DrawModifierKt
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.ClipOp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.GraphicsLayerModifierKt
import androidx.compose.ui.graphics.GraphicsLayerScope
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.TransformOriginKt
import androidx.compose.ui.graphics.Brush.Companion
import androidx.compose.ui.graphics.drawscope.ContentDrawScope
import androidx.compose.ui.graphics.drawscope.DrawContext
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnitKt
import com.auralys.desktop.LyricsState.Synced
import com.metrolist.innertube.models.SongItem
import java.lang.runtime.SwitchBootstraps
import java.util.ArrayList
import java.util.Arrays
import java.util.Locale
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.functions.Function4
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.DelayKt

@Composable
@FunctionKeyMeta(key = -245751700, startOffset = 3587, endOffset = 4585)
public fun rememberLivePosition(player: PlayerController): State<Long> {
   ComposerKt.sourceInformationMarkerStart(
      `$composer`, -245751700, "C(rememberLivePosition)N(player)77@3669L50,78@3769L698,78@3724L743,91@4506L60,91@4472L94:NowPlaying.kt#31dvcs"
   );
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventStart(-245751700, `$changed`, -1, "com.auralys.desktop.rememberLivePosition (NowPlaying.kt:76)");
   }

   ComposerKt.sourceInformationMarkerStart(`$composer`, 55820254, "CC(remember):NowPlaying.kt#9igjgp");
   var `it$iv`: Any = `$composer`.rememberedValue();
   var var10000: Any;
   if (`it$iv` === Composer.Companion.getEmpty()) {
      val `value$iv`: Any = SnapshotLongStateKt.mutableLongStateOf(player.getPositionMs());
      `$composer`.updateRememberedValue(`value$iv`);
      var10000 = `value$iv`;
   } else {
      var10000 = `it$iv`;
   }

   val var4: MutableLongState = var10000 as MutableLongState;
   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   var10000 = player.getPlaying();
   var var10001: Int = player.getIndex();
   ComposerKt.sourceInformationMarkerStart(`$composer`, 55824102, "CC(remember):NowPlaying.kt#9igjgp");
   var var17: Boolean = (`$changed` and 14 xor 6) > 4 && `$composer`.changedInstance(player) || (`$changed` and 6) == 4;
   `it$iv` = `$composer`.rememberedValue();
   val var10002: Any;
   if (!var17 && `it$iv` != Composer.Companion.getEmpty()) {
      var10002 = `it$iv`;
   } else {
      val var14: Function2 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(player, var4, null) {
         int label;

         {
            super(2, `$completionx`);
            this.$player = `$player`;
            this.$state = `$state`;
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         public final Object invokeSuspend(Object $result) {
            val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure(`$result`);
                  if (!this.$player.getPlaying()) {
                     this.$state.setLongValue(this.$player.getPositionMs());
                     return Unit.INSTANCE;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure(`$result`);
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            val var10000: Long;
            val var10001: Continuation;
            do {
               this.$state.setLongValue(this.$player.livePosition());
               var10000 = if (WindowActivity.INSTANCE.getMinimized()) 500L else (if (Quality.INSTANCE.getLevel() == 2) 66L else 30L);
               var10001 = this as Continuation;
               this.label = 1;
            } while (DelayKt.delay(var10000, var10001) != var2);

            return var2;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (new <anonymous constructor>(this.$player, this.$state, `$completion`)) as Continuation<Unit>;
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }
      }) as Function2;
      `$composer`.updateRememberedValue(var14);
      var10002 = var14;
   }

   val var15: Function2 = var10002 as Function2;
   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   EffectsKt.LaunchedEffect(var10000, var10001, var15, `$composer`, 0);
   var10000 = player.getPositionMs();
   ComposerKt.sourceInformationMarkerStart(`$composer`, 55847048, "CC(remember):NowPlaying.kt#9igjgp");
   var17 = (`$changed` and 14 xor 6) > 4 && `$composer`.changedInstance(player) || (`$changed` and 6) == 4;
   `it$iv` = `$composer`.rememberedValue();
   if (!var17 && `it$iv` != Composer.Companion.getEmpty()) {
      var10001 = (Integer)`it$iv`;
   } else {
      val var31: Function2 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(player, var4, null) {
         int label;

         {
            super(2, `$completionx`);
            this.$player = `$player`;
            this.$state = `$state`;
         }

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure(`$result`);
                  if (!this.$player.getPlaying()) {
                     this.$state.setLongValue(this.$player.getPositionMs());
                  }

                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (new <anonymous constructor>(this.$player, this.$state, `$completion`)) as Continuation<Unit>;
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }
      }) as Function2;
      `$composer`.updateRememberedValue(var31);
      var10001 = var31;
   }

   val var16: Function2 = var10001 as Function2;
   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   EffectsKt.LaunchedEffect(var10000, var16, `$composer`, 0);
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventEnd();
   }

   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   return var4 as State<java.lang.Long>;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1677245253, startOffset = 4703, endOffset = 7355)
public fun NowPlaying(player: PlayerController) {
   `$composer` = `$composer`.startRestartGroup(-1677245253);
   ComposerKt.sourceInformation(`$composer`, "C(NowPlaying)N(player)98@4771L7,100@4813L2540:NowPlaying.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(player) else `$composer`.changedInstance(player))) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1677245253, `$dirty`, -1, "com.auralys.desktop.NowPlaying (NowPlaying.kt:97)");
      }

      val song: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$composer$iv`: Any = `$composer`.consume(song);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$composer$iv` as Skin;
      val var116: SongItem = player.getCurrent();
      val var117: Modifier = PaddingKt.padding-qDBjuR0(
         SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         Dp.constructor-impl((float)48),
         Dp.constructor-impl((float)6),
         Dp.constructor-impl((float)30),
         Dp.constructor-impl((float)108)
      );
      val var122: Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val var131: MeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), var122, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3);
      val `$changed$iv$iv`: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var117);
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var131, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 384 shr 6;
      val `$this$NowPlaying_u24lambda_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1864590549, "C101@4964L2273,125@7246L29,126@7284L63:NowPlaying.kt#31dvcs");
      var var132: Modifier = SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)380));
      val `propagateMinConstraints$iv`: Horizontal = Alignment.Companion.getStart();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      var `measurePolicy$ivx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), `propagateMinConstraints$iv`, `$composer`, 14 and 390 shr 3 or 112 and 390 shr 3
      );
      var `$changed$iv$ivx`: Int = 112 and 390 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      var `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      var `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      var `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var132);
      var `factory$iv$iv$ivx`: Function0 = ComposeUiNode.Companion.getConstructor();
      var `$changed$iv$iv$ivx`: Int = 6 or 896 and `$changed$iv$ivx` shl 6;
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

      var var242: java.lang.String;
      label208: {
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
         val `$changedxx`: Int = 6 or 112 and 390 shr 6;
         val `$this$NowPlaying_u24lambda_u240_u241`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1790264981, "C102@5048L45,103@5106L30,104@5149L105,106@5445L30:NowPlaying.kt#31dvcs");
         ComponentsKt.Cover-y0ezcJw(
            if (var116 != null) var116.getThumbnail() else null, Dp.constructor-impl((float)340), null, false, null, true, `$composer`, 196656, 28
         );
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)24)), `$composer`, 6);
         if (var116 != null) {
            var242 = var116.getTitle();
            if (var242 != null) {
               break label208;
            }
         }

         var242 = "Belum ada lagu";
      }

      TextKt.Text-Nvy7gAk(
         var242,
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
         2,
         0,
         null,
         T.INSTANCE.getHeadline(),
         `$composer`,
         0,
         24960,
         110590
      );
      if (var116 != null) {
         `$composer`.startReplaceGroup(-1790092870);
         ComposerKt.sourceInformation(`$composer`, "105@5285L147");
         TextKt.Text-Nvy7gAk(
            ComponentsKt.artistsOf(var116),
            PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)4), 0.0F, 0.0F, 13, null),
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
            T.INSTANCE.getTitle(),
            `$composer`,
            48,
            24960,
            110584
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-1789951603);
         `$composer`.endReplaceGroup();
      }

      SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)12)), `$composer`, 6);
      if (var116 == null) {
         `$composer`.startReplaceGroup(-1788170963);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-1789824844);
         ComposerKt.sourceInformation(`$composer`, "108@5524L1689");
         val var167: Vertical = Alignment.Companion.getCenterVertically();
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         val var161: Modifier = Modifier.Companion as Modifier;
         val `measurePolicy$ivxx`: MeasurePolicy = RowKt.rowMeasurePolicy(
            Arrangement.INSTANCE.getStart(), var167, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
         );
         val `$changed$iv$ivxx`: Int = 112 and 384 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var161);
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

         val `$this$Layout_u24lambda_u240$iv$ivx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetModifier());
         val `$changed$ivx`: Int = 14 and `$changed$iv$iv$ivxx` shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         val `$changedxx`: Int = 6 or 112 and 384 shr 6;
         val `$this$NowPlaying_u24lambda_u240_u240_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
         ComposerKt.sourceInformationMarkerStart(
            `$composer`,
            504459515,
            "C110@5738L26,110@5653L157,111@5882L25,111@5831L96,112@5994L50,112@5948L116,113@6131L46,113@6085L175,114@6328L46,114@6281L157,115@6513L22,115@6459L96:NowPlaying.kt#31dvcs"
         );
         val liked: Boolean = Store.INSTANCE.isLiked(var116.getId());
         val var245: ImageVector = if (liked) FavoriteKt.getFavorite(Rounded.INSTANCE) else FavoriteBorderKt.getFavoriteBorder(Rounded.INSTANCE);
         var var10001: java.lang.String = "Suka";
         ComposerKt.sourceInformationMarkerStart(`$composer`, 570465125, "CC(remember):NowPlaying.kt#9igjgp");
         var `$this$cache$iv`: Boolean = `$composer`.changedInstance(var116);
         var `$i$f$cache`: Any = `$composer`.rememberedValue();
         var var10002: Any;
         if (!`$this$cache$iv` && `$i$f$cache` != Composer.Companion.getEmpty()) {
            var10002 = `$i$f$cache`;
         } else {
            val var101: Function0 = NowPlayingKt::NowPlaying$lambda$0$0$0$0$0;
            var10001 = "Suka";
            `$composer`.updateRememberedValue(var101);
            var10002 = var101;
         }

         var progress: Function0 = var10002 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.IconBtn-XW89MRY(
            var245,
            var10001,
            progress,
            null,
            Color.box-impl(if (liked) skin.getText-0d7_KjU() else skin.getMuted-0d7_KjU()),
            0.0F,
            0.0F,
            false,
            false,
            `$composer`,
            48,
            488
         );
         val var246: ImageVector = ShareKt.getShare(Rounded.INSTANCE);
         var10001 = "Bagikan kartu lagu";
         ComposerKt.sourceInformationMarkerStart(`$composer`, 570469732, "CC(remember):NowPlaying.kt#9igjgp");
         `$this$cache$iv` = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(player);
         `$i$f$cache` = `$composer`.rememberedValue();
         if (!`$this$cache$iv` && `$i$f$cache` != Composer.Companion.getEmpty()) {
            var10002 = `$i$f$cache`;
         } else {
            val var224: Function0 = NowPlayingKt::NowPlaying$lambda$0$0$0$1$0;
            var10001 = "Bagikan kartu lagu";
            `$composer`.updateRememberedValue(var224);
            var10002 = var224;
         }

         progress = var10002 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.IconBtn-XW89MRY(var246, var10001, progress, null, Color.box-impl(skin.getMuted-0d7_KjU()), 0.0F, 0.0F, false, false, `$composer`, 48, 488);
         val var247: ImageVector = EqualizerKt.getEqualizer(Rounded.INSTANCE);
         var10001 = "Equalizer";
         ComposerKt.sourceInformationMarkerStart(`$composer`, 570473341, "CC(remember):NowPlaying.kt#9igjgp");
         `$i$f$cache` = `$composer`.rememberedValue();
         if (`$i$f$cache` === Composer.Companion.getEmpty()) {
            val var225: Function0 = NowPlayingKt::NowPlaying$lambda$0$0$0$2$0;
            var10001 = "Equalizer";
            `$composer`.updateRememberedValue(var225);
            var10002 = var225;
         } else {
            var10002 = `$i$f$cache`;
         }

         progress = var10002 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.IconBtn-XW89MRY(var247, var10001, progress, null, Color.box-impl(skin.getMuted-0d7_KjU()), 0.0F, 0.0F, false, false, `$composer`, 432, 488);
         val var248: ImageVector = BedtimeKt.getBedtime(Rounded.INSTANCE);
         var10001 = "Timer tidur";
         ComposerKt.sourceInformationMarkerStart(`$composer`, 570477721, "CC(remember):NowPlaying.kt#9igjgp");
         `$i$f$cache` = `$composer`.rememberedValue();
         if (`$i$f$cache` === Composer.Companion.getEmpty()) {
            val var226: Function0 = NowPlayingKt::NowPlaying$lambda$0$0$0$3$0;
            var10001 = "Timer tidur";
            `$composer`.updateRememberedValue(var226);
            var10002 = var226;
         } else {
            var10002 = `$i$f$cache`;
         }

         progress = var10002 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.IconBtn-XW89MRY(
            var248,
            var10001,
            progress,
            null,
            Color.box-impl(skin.getMuted-0d7_KjU()),
            0.0F,
            0.0F,
            false,
            player.getSleepRemainingMs() > 0L || player.getSleepEndOfSong(),
            `$composer`,
            432,
            232
         );
         val var249: ImageVector = GraphicEqKt.getGraphicEq(Rounded.INSTANCE);
         var10001 = "Gaya suara";
         ComposerKt.sourceInformationMarkerStart(`$composer`, 570484025, "CC(remember):NowPlaying.kt#9igjgp");
         `$i$f$cache` = `$composer`.rememberedValue();
         if (`$i$f$cache` === Composer.Companion.getEmpty()) {
            val var227: Function0 = NowPlayingKt::NowPlaying$lambda$0$0$0$4$0;
            var10001 = "Gaya suara";
            `$composer`.updateRememberedValue(var227);
            var10002 = var227;
         } else {
            var10002 = `$i$f$cache`;
         }

         progress = var10002 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.IconBtn-XW89MRY(
            var249,
            var10001,
            progress,
            null,
            Color.box-impl(skin.getMuted-0d7_KjU()),
            0.0F,
            0.0F,
            false,
            player.getStyle() != SoundStyle.NORMAL,
            `$composer`,
            432,
            232
         );
         val var250: ImageVector = FullscreenKt.getFullscreen(Rounded.INSTANCE);
         var10001 = "Mode ambient (A)";
         ComposerKt.sourceInformationMarkerStart(`$composer`, 570489921, "CC(remember):NowPlaying.kt#9igjgp");
         `$i$f$cache` = `$composer`.rememberedValue();
         if (`$i$f$cache` === Composer.Companion.getEmpty()) {
            val var228: Function0 = NowPlayingKt::NowPlaying$lambda$0$0$0$5$0;
            var10001 = "Mode ambient (A)";
            `$composer`.updateRememberedValue(var228);
            var10002 = var228;
         } else {
            var10002 = `$i$f$cache`;
         }

         progress = var10002 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.IconBtn-XW89MRY(var250, var10001, progress, null, Color.box-impl(skin.getMuted-0d7_KjU()), 0.0F, 0.0F, false, false, `$composer`, 432, 488);
         val var239: java.lang.Float = player.getDownloading().get(var116.getId()) as java.lang.Float;
         if (var239 != null) {
            `$composer`.startReplaceGroup(505498262);
            ComposerKt.sourceInformation(`$composer`, "118@6727L12,118@6690L161");
            val `$this$cache$ivx`: Modifier = SizeKt.size-3ABfNKs(
               PaddingKt.padding-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)9)), Dp.constructor-impl((float)20)
            );
            val var104: Long = skin.getInk-0d7_KjU();
            val var106: Long = skin.getSheet3-0d7_KjU();
            val var221: Float = Dp.constructor-impl((float)2);
            ComposerKt.sourceInformationMarkerStart(`$composer`, 570496759, "CC(remember):NowPlaying.kt#9igjgp");
            val `invalid$ivx`: Boolean = `$composer`.changed(var239);
            val `it$ivx`: Any = `$composer`.rememberedValue();
            if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
               var242 = (java.lang.String)`it$ivx`;
            } else {
               val `value$iv`: Any = NowPlayingKt::NowPlaying$lambda$0$0$0$6$0;
               `$composer`.updateRememberedValue(`value$iv`);
               var242 = (java.lang.String)`value$iv`;
            }

            val var231: Function0 = var242 as Function0;
            ComposerKt.sourceInformationMarkerEnd(`$composer`);
            ProgressIndicatorKt.CircularProgressIndicator-IyT6zlY(var231, `$this$cache$ivx`, var104, var221, var106, 0, 0.0F, `$composer`, 3120, 96);
            `$composer`.endReplaceGroup();
         } else if (Store.INSTANCE.downloadFor(var116.getId()) != null) {
            `$composer`.startReplaceGroup(570502844);
            ComposerKt.sourceInformation(`$composer`, "119@6967L41,119@6914L113");
            val var254: ImageVector = DownloadDoneKt.getDownloadDone(Rounded.INSTANCE);
            var10001 = "Sudah diunduh";
            ComposerKt.sourceInformationMarkerStart(`$composer`, 570504468, "CC(remember):NowPlaying.kt#9igjgp");
            val `it$ivx`: Any = `$composer`.rememberedValue();
            if (`it$ivx` === Composer.Companion.getEmpty()) {
               val var229: Function0 = NowPlayingKt::NowPlaying$lambda$0$0$0$7$0;
               var10001 = "Sudah diunduh";
               `$composer`.updateRememberedValue(var229);
               var10002 = var229;
            } else {
               var10002 = `it$ivx`;
            }

            val var170: Function0 = var10002 as Function0;
            ComposerKt.sourceInformationMarkerEnd(`$composer`);
            WidgetsKt.IconBtn-XW89MRY(var254, var10001, var170, null, Color.box-impl(skin.getText-0d7_KjU()), 0.0F, 0.0F, false, false, `$composer`, 432, 488);
            `$composer`.endReplaceGroup();
         } else {
            `$composer`.startReplaceGroup(570507516);
            ComposerKt.sourceInformation(`$composer`, "120@7101L52,120@7060L113");
            val var255: ImageVector = DownloadKt.getDownload(Rounded.INSTANCE);
            var10001 = "Unduh";
            ComposerKt.sourceInformationMarkerStart(`$composer`, 570508767, "CC(remember):NowPlaying.kt#9igjgp");
            val `invalid$ivx`: Boolean = ((`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(player)) or `$composer`.changedInstance(
               var116
            );
            val `it$ivx`: Any = `$composer`.rememberedValue();
            if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
               var10002 = `it$ivx`;
            } else {
               val var230: Function0 = NowPlayingKt::NowPlaying$lambda$0$0$0$8$0;
               var10001 = "Unduh";
               `$composer`.updateRememberedValue(var230);
               var10002 = var230;
            }

            val var171: Function0 = var10002 as Function0;
            ComposerKt.sourceInformationMarkerEnd(`$composer`);
            WidgetsKt.IconBtn-XW89MRY(var255, var10001, var171, null, Color.box-impl(skin.getMuted-0d7_KjU()), 0.0F, 0.0F, false, false, `$composer`, 48, 488);
            `$composer`.endReplaceGroup();
         }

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
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)40)), `$composer`, 6);
      var132 = SizeKt.fillMaxHeight$default(
         RowScope.weight$default(`$this$NowPlaying_u24lambda_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null), 0.0F, 1, null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      `measurePolicy$ivx` = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      `$changed$iv$ivx` = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      `compositeKeyHash$iv$ivx` = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      `localMap$iv$ivx` = `$composer`.getCurrentCompositionLocalMap();
      `materialized$iv$ivx` = ComposedModifierKt.materializeModifier(`$composer`, var132);
      `factory$iv$iv$ivx` = ComposeUiNode.Companion.getConstructor();
      `$changed$iv$iv$ivx` = 6 or 896 and `$changed$iv$ivx` shl 6;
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

      val `$this$Layout_u24lambda_u240$iv$ivxx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      val var152: Int = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val var154: Int = 6 or 112 and 0 shr 6;
      val var155: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2018815916, "C126@7327L18:NowPlaying.kt#31dvcs");
      LyricsView(player, `$composer`, PlayerController.$stable or 14 and `$dirty`);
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

   val var257: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var257 != null) {
      var257.updateScope(NowPlayingKt::NowPlaying$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 23517338, startOffset = 7377, endOffset = 9285)
private fun LyricsView(player: PlayerController) {
   `$composer` = `$composer`.startRestartGroup(23517338);
   ComposerKt.sourceInformation(`$composer`, "C(LyricsView)N(player)132@7445L7,135@7512L55,136@7597L217,140@7819L1464:NowPlaying.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(player) else `$composer`.changedInstance(player))) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(23517338, `$dirty`, -1, "com.auralys.desktop.LyricsView (NowPlaying.kt:131)");
      }

      val fade: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$composer$iv`: Any = `$composer`.consume(fade);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$composer$iv` as Skin;
      var var10000: Modifier = Modifier.Companion as Modifier;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1125329713, "CC(remember):NowPlaying.kt#9igjgp");
      var `$changed$iv`: Any = `$composer`.rememberedValue();
      var var161: Any;
      if (`$changed$iv` === Composer.Companion.getEmpty()) {
         var161 = NowPlayingKt::LyricsView$lambda$0$0;
         `$composer`.updateRememberedValue(var161);
         var161 = var161;
      } else {
         var161 = `$changed$iv`;
      }

      var `modifier$iv`: Function1 = var161 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = GraphicsLayerModifierKt.graphicsLayer(var10000, `modifier$iv`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1125332595, "CC(remember):NowPlaying.kt#9igjgp");
      `$changed$iv` = `$composer`.rememberedValue();
      if (`$changed$iv` === Composer.Companion.getEmpty()) {
         var161 = NowPlayingKt::LyricsView$lambda$1$0;
         `$composer`.updateRememberedValue(var161);
         var161 = var161;
      } else {
         var161 = `$changed$iv`;
      }

      `modifier$iv` = var161 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var104: Modifier = DrawModifierKt.drawWithContent(var10000, `modifier$iv`);
      val var106: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val var120: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and 6 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var106);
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var120, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 6 shr 6;
      val `$this$LyricsView_u24lambda_u242`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -908691049, "C:NowPlaying.kt#31dvcs");
      val source: LyricsState = player.getLyrics();
      if (source == LyricsState.Loading.INSTANCE) {
         `$composer`.startReplaceGroup(-1553332284);
         ComposerKt.sourceInformation(`$composer`, "142@7928L132");
         val l: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
         val `contentAlignment$iv`: Alignment = Alignment.Companion.getCenter();
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         val `measurePolicy$ivx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(`contentAlignment$iv`, false);
         val `$changed$iv$ivx`: Int = 112 and 54 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, l);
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
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         val `$changedxx`: Int = 6 or 112 and 54 shr 6;
         val `$this$LyricsView_u24lambda_u242_u241`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -185754362, "C142@7995L63:NowPlaying.kt#31dvcs");
         ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(null, skin.getInk-0d7_KjU(), Dp.constructor-impl((float)3), 0L, 0, 0.0F, `$composer`, 384, 57);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endReplaceGroup();
      } else if (source == LyricsState.None.INSTANCE) {
         `$composer`.startReplaceGroup(-1553326057);
         ComposerKt.sourceInformation(`$composer`, "144@8109L567");
         val var123: Modifier = PaddingKt.padding-3ABfNKs(
            SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)30)
         );
         val var127: Alignment = Alignment.Companion.getCenter();
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         val `measurePolicy$ivxx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var127, false);
         val var137: Int = 112 and 54 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var123);
         val var142: Function0 = ComposeUiNode.Companion.getConstructor();
         val var143: Int = 6 or 896 and var137 shl 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
         if (`$composer`.getApplier() !is Applier) {
            ComposablesKt.invalidApplier();
         }

         `$composer`.startReusableNode();
         if (`$composer`.getInserting()) {
            `$composer`.createNode(var142);
         } else {
            `$composer`.useNode();
         }

         val `$this$Layout_u24lambda_u240$iv$ivx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetModifier());
         val var147: Int = 14 and var143 shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         val var149: Int = 6 or 112 and 54 shr 6;
         val var150: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 76628989, "C145@8211L447:NowPlaying.kt#31dvcs");
         val var152: Horizontal = Alignment.Companion.getCenterHorizontally();
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         val `modifier$ivx`: Modifier = Modifier.Companion as Modifier;
         val `measurePolicy$ivxxx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
            Arrangement.INSTANCE.getTop(), var152, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
         );
         val `$changed$iv$ivxx`: Int = 112 and 384 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, `modifier$ivx`);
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

         val `$this$Layout_u24lambda_u240$iv$ivx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivxxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetModifier());
         val `$changed$ivxx`: Int = 14 and `$changed$iv$iv$ivxx` shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         val `$changedxx`: Int = 6 or 112 and 384 shr 6;
         val `$this$LyricsView_u24lambda_u242_u241_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 2052573522, "C146@8296L147,147@8468L168:NowPlaying.kt#31dvcs");
         TextKt.Text-Nvy7gAk(
            if (player.getCurrent() == null) "Putar lagu untuk melihat liriknya." else "Lirik lagu ini belum tersedia.",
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
            T.INSTANCE.getSection(),
            `$composer`,
            0,
            0,
            131066
         );
         TextKt.Text-Nvy7gAk(
            "Kami mencari di BetterLyrics, LyricsPlus, LrcLib, Unison, KuGou dan YouTube Music.",
            PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)6), 0.0F, 0.0F, 13, null),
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
            54,
            0,
            131064
         );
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
         `$composer`.endReplaceGroup();
      } else if (source is LyricsState.Plain) {
         `$composer`.startReplaceGroup(-1553307266);
         ComposerKt.sourceInformation(`$composer`, "150@8713L30");
         PlainLyrics((source as LyricsState.Plain).getText(), var104, `$composer`, 0);
         `$composer`.endReplaceGroup();
      } else {
         if (source !is LyricsState.Synced) {
            `$composer`.startReplaceGroup(-1553333720);
            `$composer`.endReplaceGroup();
            throw new NoWhenBranchMatchedException();
         }

         `$composer`.startReplaceGroup(-1553305086);
         ComposerKt.sourceInformation(`$composer`, "151@8781L34");
         SyncedLyrics(
            player, source as LyricsState.Synced, var104, `$composer`, PlayerController.$stable or 14 and `$dirty` or LyricsState.Synced.$stable shl 3
         );
         `$composer`.endReplaceGroup();
      }

      val var124: LyricsState = player.getLyrics();
      var var158: java.lang.String;
      switch (SwitchBootstraps.typeSwitch<"typeSwitch",LyricsState.Plain,LyricsState.Synced>(l, 0)) {
         case 0:
            var158 = (var124 as LyricsState.Plain).getSource();
            break;
         case 1:
            var158 = (var124 as LyricsState.Synced).getSource();
            break;
         default:
            var158 = "";
      }

      if (!StringsKt.isBlank(var158) && Store.INSTANCE.getSettings().getLyricsSource()) {
         `$composer`.startReplaceGroup(-907489149);
         ComposerKt.sourceInformation(`$composer`, "160@9108L159");
         TextKt.Text-Nvy7gAk(
            "Lirik: $var158",
            PaddingKt.padding-qDBjuR0$default(
               `$this$LyricsView_u24lambda_u242`.align(Modifier.Companion as Modifier, Alignment.Companion.getBottomEnd()),
               0.0F,
               0.0F,
               Dp.constructor-impl((float)12),
               Dp.constructor-impl((float)6),
               3,
               null
            ),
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
            1,
            0,
            null,
            T.INSTANCE.getCaption(),
            `$composer`,
            0,
            24576,
            114680
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-907326430);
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

   val var160: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var160 != null) {
      var160.updateScope(NowPlayingKt::LyricsView$lambda$3);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1619611094, startOffset = 9546, endOffset = 10296)
private fun PlainLyrics(text: String, fade: Modifier) {
   `$composer` = `$composer`.startRestartGroup(1619611094);
   ComposerKt.sourceInformation(`$composer`, "C(PlainLyrics)N(text,fade)172@9643L167,173@9827L23,178@10047L247,174@9855L439:NowPlaying.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(text)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(fade)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1619611094, `$dirty`, -1, "com.auralys.desktop.PlainLyrics (NowPlaying.kt:170)");
      }

      val settings: Settings = Store.INSTANCE.getSettings();
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1668103453, "CC(remember):NowPlaying.kt#9igjgp");
      val `invalid$iv`: Boolean = (`$dirty` and 14) == 4;
      val `$this$cache$iv`: Any = `$composer`.rememberedValue();
      var var63: Any;
      if (!`invalid$iv` && `$this$cache$iv` != Composer.Companion.getEmpty()) {
         var63 = `$this$cache$iv`;
      } else {
         var `it$iv`: java.lang.Iterable = StringsKt.lines(text);
         var `value$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(`it$iv`, 10));

         for (Object item$iv$iv : $this$map$iv) {
            `value$iv`.add(StringsKt.trim(l as java.lang.String).toString());
         }

         `it$iv` = `value$iv` as java.util.List;
         `value$iv` = new ArrayList();

         for (Object element$iv : $this$map$iv) {
            label83: {
               val var61: java.lang.String = var60 as java.lang.String;
               if ((var60 as java.lang.String).length() <= 0) {
                  var63 = CollectionsKt.lastOrNull(`value$iv` as java.util.List) as java.lang.String;
                  if (var63 == null || (var63 as java.lang.CharSequence).length() <= 0) {
                     break label83;
                  }
               }

               `value$iv`.add(var61);
            }

            `value$iv` = `value$iv`;
         }

         `$composer`.updateRememberedValue(`value$iv`);
         var63 = `value$iv`;
      }

      val state: ArrayList = var63 as ArrayList;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var36: LazyListState = LazyListStateKt.rememberLazyListState(0, 0, `$composer`, 0, 3);
      val `$this$cache$ivx`: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion.then(fade), 0.0F, 1, null);
      val var37: PaddingValues = PaddingKt.PaddingValues-a9UjIt4(
         Dp.constructor-impl((float)4), Dp.constructor-impl((float)40), Dp.constructor-impl((float)20), Dp.constructor-impl((float)120)
      );
      var63 = `$this$cache$ivx`;
      var var10001: LazyListState = var36;
      var var10002: PaddingValues = var37;
      var var10003: Boolean = false;
      var var10004: Any = null;
      var var10005: Any = null;
      var var10006: Any = null;
      var var10007: Boolean = false;
      var var10008: Any = null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1668116461, "CC(remember):NowPlaying.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changedInstance(state) or `$composer`.changed(var36) or `$composer`.changedInstance(settings);
      val `it$ivx`: Any = `$composer`.rememberedValue();
      val var10009: Any;
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var10009 = `it$ivx`;
      } else {
         val var34: Function1 = NowPlayingKt::PlainLyrics$lambda$1$0;
         var63 = `$this$cache$ivx`;
         var10001 = var36;
         var10002 = var37;
         var10003 = false;
         var10004 = null;
         var10005 = null;
         var10006 = null;
         var10007 = false;
         var10008 = null;
         `$composer`.updateRememberedValue(var34);
         var10009 = var34;
      }

      val var39: Function1 = var10009 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      LazyDslKt.LazyColumn(
         (Modifier)var63,
         var10001,
         var10002,
         var10003,
         (androidx.compose.foundation.layout.Arrangement.Vertical)var10004,
         (Horizontal)var10005,
         (FlingBehavior)var10006,
         var10007,
         (OverscrollEffect)var10008,
         var39,
         `$composer`,
         0,
         504
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var65: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var65 != null) {
      var65.updateScope(NowPlayingKt::PlainLyrics$lambda$2);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -2074579067, startOffset = 10318, endOffset = 11889)
private fun PlainRow(text: String, index: Int, state: LazyListState, style: TextStyle) {
   `$composer` = `$composer`.startRestartGroup(-2074579067);
   ComposerKt.sourceInformation(
      `$composer`,
      "C(PlainRow)N(text,index,state,style)191@10482L7,192@10507L34,193@10567L83,193@10546L104,197@10668L92,199@10893L480,217@11704L116,209@11436L451:NowPlaying.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(text)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(index)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(state)) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(style)) 2048 else 1024;
   }

   if (`$composer`.shouldExecute((`$dirty` and 1171) != 1170, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-2074579067, `$dirty`, -1, "com.auralys.desktop.PlainRow (NowPlaying.kt:190)");
      }

      val `shown$delegate`: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$this$cache$iv`: Any = `$composer`.consume(`shown$delegate`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$this$cache$iv` as Skin;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -805651961, "CC(remember):NowPlaying.kt#9igjgp");
      var `invalid$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`invalid$iv` === Composer.Companion.getEmpty()) {
         val var41: Any = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
         `$composer`.updateRememberedValue(var41);
         var10000 = var41;
      } else {
         var10000 = `invalid$iv`;
      }

      val `enter$delegate`: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = Unit.INSTANCE;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -805649992, "CC(remember):NowPlaying.kt#9igjgp");
      val var30: Boolean = (`$dirty` and 112) == 32;
      `invalid$iv` = `$composer`.rememberedValue();
      var var62: Any;
      if (!var30 && `invalid$iv` != Composer.Companion.getEmpty()) {
         var62 = `invalid$iv`;
      } else {
         var62 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(index, `enter$delegate`, null) {
            int label;

            {
               super(2, `$completionx`);
               this.$index = `$index`;
               this.$shown$delegate = `$shown$delegate`;
            }

            public final Object invokeSuspend(Object $result) {
               val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     val var10000: Long = Math.min(this.$index, 14) * 40L;
                     val var10001: Continuation = this as Continuation;
                     this.label = 1;
                     if (DelayKt.delay(var10000, var10001) === var2) {
                        return var2;
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure(`$result`);
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               NowPlayingKt.access$PlainRow$lambda$2(this.$shown$delegate, true);
               return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$index, this.$shown$delegate, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function2;
         `$composer`.updateRememberedValue(var62);
         var62 = var62;
      }

      val var26: Function2 = var62 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, var26, `$composer`, 6);
      val var27: State = AnimateAsStateKt.animateFloatAsState(
         if (PlainRow$lambda$1(`enter$delegate`)) 1.0F else 0.0F,
         (if (MotionKt.animated()) AnimationSpecKt.tween$default(420, 0, null, 6, null) else AnimationSpecKt.tween$default(0, 0, null, 6, null)) as AnimationSpec,
         0.0F,
         null,
         null,
         `$composer`,
         0,
         28
      );
      ComposerKt.sourceInformationMarkerStart(`$composer`, -805639163, "CC(remember):NowPlaying.kt#9igjgp");
      var `it$ivx`: Any = `$composer`.rememberedValue();
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val `$i$f$cache`: Any = SnapshotStateKt.derivedStateOf(NowPlayingKt::PlainRow$lambda$5$0);
         `$composer`.updateRememberedValue(`$i$f$cache`);
         var10000 = `$i$f$cache`;
      } else {
         var10000 = `it$ivx`;
      }

      val var31: State = var10000 as State;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var32: Float = if (Quality.INSTANCE.getLyricBlur()) PlainRow$lambda$6(var31) * 0.7F else 0.0F;
      val var35: Long = Color.copy-wmQWz5c$default(skin.getText-0d7_KjU(), 0.9F - 0.16F * (float)PlainRow$lambda$6(var31), 0.0F, 0.0F, 0.0F, 14, null);
      var10000 = PaddingKt.padding-VpY3zN4(
         SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)6), Dp.constructor-impl((float)7)
      );
      ComposerKt.sourceInformationMarkerStart(`$composer`, -805613575, "CC(remember):NowPlaying.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changed(var27);
      val `it$ivxx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivxx` != Composer.Companion.getEmpty()) {
         var62 = `it$ivxx`;
      } else {
         var62 = NowPlayingKt::PlainRow$lambda$7$0;
         `$composer`.updateRememberedValue(var62);
         var62 = var62;
      }

      `it$ivx` = var62 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      TextKt.Text-Nvy7gAk(
         text,
         GraphicsLayerModifierKt.graphicsLayer((Modifier)var10000, (Function1)`it$ivx`)
            .then(
               if (var32 > 0.2F)
                  BlurKt.blur-F8QBwvs$default(Modifier.Companion as Modifier, Dp.constructor-impl(var32), null, 2, null)
                  else
                  Modifier.Companion as Modifier
            ),
         var35,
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
         style,
         `$composer`,
         14 and `$dirty`,
         29360128 and `$dirty` shl 12,
         131064
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var61: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var61 != null) {
      var61.updateScope(NowPlayingKt::PlainRow$lambda$8);
   }
}

@Composable
@FunctionKeyMeta(key = -334094777, startOffset = 11911, endOffset = 12141)
private fun lyricStyle(sizeIndex: Int): TextStyle {
   ComposerKt.sourceInformationMarkerStart(`$composer`, -334094777, "C(lyricStyle)N(sizeIndex):NowPlaying.kt#31dvcs");
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventStart(-334094777, `$changed`, -1, "com.auralys.desktop.lyricStyle (NowPlaying.kt:225)");
   }

   val px: Int = (CollectionsKt.listOf(new Integer[]{26, 32, 38}).get(RangesKt.coerceIn(sizeIndex, 0, 2)) as java.lang.Number).intValue();
   val var12: TextStyle = TextStyle.copy-p1EtxEg$default(
      T.INSTANCE.getHeadline(),
      0L,
      TextUnitKt.getSp(px),
      null,
      null,
      null,
      null,
      null,
      TextUnitKt.getSp(-0.3),
      null,
      null,
      null,
      0L,
      null,
      null,
      null,
      0,
      0,
      TextUnitKt.getSp((float)px * 1.25F),
      null,
      null,
      null,
      0,
      0,
      null,
      16646013,
      null
   );
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventEnd();
   }

   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   return var12;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 2041249922, startOffset = 12163, endOffset = 14706)
private fun SyncedLyrics(player: PlayerController, lyrics: Synced, fade: Modifier) {
   `$composer` = `$composer`.startRestartGroup(2041249922);
   ComposerKt.sourceInformation(
      `$composer`,
      "C(SyncedLyrics)N(player,lyrics,fade)232@12277L7,234@12333L28,236@12409L108,237@12534L23,238@12585L91,238@12562L114,241@12759L1945,241@12716L1988:NowPlaying.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(player) else `$composer`.changedInstance(player))) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if ((if ((`$changed` and 64) == 0) `$composer`.changed(lyrics) else `$composer`.changedInstance(lyrics))) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(fade)) 256 else 128;
   }

   if (`$composer`.shouldExecute((`$dirty` and 147) != 146, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(2041249922, `$dirty`, -1, "com.auralys.desktop.SyncedLyrics (NowPlaying.kt:231)");
      }

      val settings: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var state: Any = `$composer`.consume(settings);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = state as Skin;
      val var22: Settings = Store.INSTANCE.getSettings();
      val pos: State = rememberLivePosition(player, `$composer`, PlayerController.$stable or 14 and `$dirty`);
      val var23: java.util.List = lyrics.getLines();
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1158871250, "CC(remember):NowPlaying.kt#9igjgp");
      val `$this$cache$iv`: Boolean = `$composer`.changed(var23);
      val `$i$f$cache`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (!`$this$cache$iv` && `$i$f$cache` != Composer.Companion.getEmpty()) {
         var10000 = `$i$f$cache`;
      } else {
         val var18: Any = SnapshotStateKt.derivedStateOf(NowPlayingKt::SyncedLyrics$lambda$0$0);
         `$composer`.updateRememberedValue(var18);
         var10000 = var18;
      }

      state = var10000 as State;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var26: LazyListState = LazyListStateKt.rememberLazyListState(0, 0, `$composer`, 0, 3);
      var10000 = SyncedLyrics$lambda$1((State<Integer>)state);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1158865635, "CC(remember):NowPlaying.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changed(state) or `$composer`.changed(var26);
      val `it$ivx`: Any = `$composer`.rememberedValue();
      var var34: Any;
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var34 = `it$ivx`;
      } else {
         var34 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var26, (State<Integer>)state, null) {
            int label;

            {
               super(2, `$completionx`);
               this.$state = `$state`;
               this.$active$delegate = `$active$delegate`;
            }

            public final Object invokeSuspend(Object $result) {
               val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     if (NowPlayingKt.access$SyncedLyrics$lambda$1(this.$active$delegate) >= 0) {
                        val var10000: LazyListState = this.$state;
                        val var10001: Int = NowPlayingKt.access$SyncedLyrics$lambda$1(this.$active$delegate) + 1;
                        val var10003: Continuation = this as Continuation;
                        this.label = 1;
                        if (var10000.animateScrollToItem(var10001, -170, var10003) === var2) {
                           return var2;
                        }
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
               return (new <anonymous constructor>(this.$state, this.$active$delegate, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function2;
         `$composer`.updateRememberedValue(var34);
         var34 = var34;
      }

      val `$this$cache$ivx`: Function2 = var34 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, `$this$cache$ivx`, `$composer`, 0);
      BoxWithConstraintsKt.BoxWithConstraints(
         SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         null,
         false,
         ComposableLambdaKt.rememberComposableLambda(-633103912, true, NowPlayingKt::SyncedLyrics$lambda$3, `$composer`, 54) as Function3,
         `$composer`,
         3078,
         6
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var33: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var33 != null) {
      var33.updateScope(NowPlayingKt::SyncedLyrics$lambda$4);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -635972556, startOffset = 14729, endOffset = 17557)
internal fun LyricRow(
   text: String,
   isActive: Boolean,
   distance: Int,
   progress: () -> Float,
   settings: Settings,
   styleOverride: TextStyle? = ...,
   onClick: () -> Unit
) {
   `$composer` = `$composer`.startRestartGroup(-635972556);
   ComposerKt.sourceInformation(
      `$composer`,
      "C(LyricRow)N(text,isActive,distance,progress,settings,styleOverride,onClick)269@14940L7,270@14964L60,272@15134L114,273@15266L91,275@15477L52,289@15986L172,283@15773L1782:NowPlaying.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(text)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(isActive)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(distance)) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(progress)) 2048 else 1024;
   }

   if ((`$changed` and 24576) == 0) {
      `$dirty` |= if ((if ((`$changed` and '耀') == 0) `$composer`.changed(settings) else `$composer`.changedInstance(settings))) 16384 else 8192;
   }

   if ((var9 and 32) != 0) {
      `$dirty` |= 196608;
   } else if ((`$changed` and 196608) == 0) {
      `$dirty` |= if (`$composer`.changed(styleOverride)) 131072 else 65536;
   }

   if ((`$changed` and 1572864) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onClick)) 1048576 else 524288;
   }

   if (`$composer`.shouldExecute((`$dirty` and 599187) != 599186, `$dirty` and 1)) {
      if ((var9 and 32) != 0) {
         styleOverride = null;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-635972556, `$dirty`, -1, "com.auralys.desktop.LyricRow (NowPlaying.kt:268)");
      }

      val touch: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val blur: Any = `$composer`.consume(touch);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = blur as Skin;
      val var112: Touch = MotionKt.rememberTouch(onClick, false, 1.0F, 0.985F, null, `$composer`, 3456 or 14 and `$dirty` shr 18, 18);
      val dim: Float = if (isActive) 1.0F else RangesKt.coerceAtLeast(0.56F - 0.09F * (float)Math.min(distance, 4), 0.18F);
      val var113: State = AnimateAsStateKt.animateFloatAsState(
         if (var112.getHovered() && !isActive) RangesKt.coerceAtMost(dim + 0.25F, 0.8F) else dim,
         AnimationSpecKt.tween$default(420, 0, null, 6, null) as AnimationSpec,
         0.0F,
         null,
         null,
         `$composer`,
         48,
         28
      );
      val var114: State = AnimateAsStateKt.animateFloatAsState(
         if (isActive) 1.0F else 0.94F,
         (
            if (MotionKt.animated())
               Motion.INSTANCE.getSoft() as FiniteAnimationSpec
               else
               AnimationSpecKt.tween$default(0, 0, null, 6, null) as FiniteAnimationSpec
         ) as AnimationSpec,
         0.0F,
         null,
         null,
         `$composer`,
         0,
         28
      );
      val var115: Float = if (Quality.INSTANCE.getLyricBlur() && !isActive && !var112.getHovered()) Math.min(distance, 4) * 0.8F else 0.0F;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1284246296, "CC(remember):NowPlaying.kt#9igjgp");
      val `$composer$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`$composer$iv` === Composer.Companion.getEmpty()) {
         val var146: Any = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
         `$composer`.updateRememberedValue(var146);
         var10000 = (ScopeUpdateScope)var146;
      } else {
         var10000 = (ScopeUpdateScope)`$composer$iv`;
      }

      val style: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      if (styleOverride == null) {
         `$composer`.startReplaceGroup(-1284243565);
         ComposerKt.sourceInformation(`$composer`, "276@15563L31");
         val var121: TextStyle = lyricStyle(settings.getLyricsSize(), `$composer`, 0);
         `$composer`.endReplaceGroup();
         var10000 = var121;
      } else {
         `$composer`.startReplaceGroup(-1284244092);
         `$composer`.endReplaceGroup();
         var10000 = styleOverride;
      }

      if (StringsKt.isBlank(text)) {
         `$composer`.startReplaceGroup(-1156784709);
         ComposerKt.sourceInformation(`$composer`, "279@15723L22,279@15630L116");
         var var164: Boolean = isActive;
         var var173: Function0 = progress;
         val var174: Modifier = PaddingKt.padding-VpY3zN4(Modifier.Companion as Modifier, Dp.constructor-impl((float)6), Dp.constructor-impl((float)14));
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1284238454, "CC(remember):NowPlaying.kt#9igjgp");
         val var134: Boolean = `$composer`.changed(var113);
         val `it$ivx`: Any = `$composer`.rememberedValue();
         val var175: Any;
         if (!var134 && `it$ivx` != Composer.Companion.getEmpty()) {
            var175 = `it$ivx`;
         } else {
            val var110: Function1 = NowPlayingKt::LyricRow$lambda$5$0;
            var164 = isActive;
            var173 = progress;
            `$composer`.updateRememberedValue(var110);
            var175 = var110;
         }

         val var120: Function1 = var175 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         Dots(var164, var173, GraphicsLayerModifierKt.graphicsLayer(var174, var120), `$composer`, 14 and `$dirty` shr 3 or 112 and `$dirty` shr 6);
         `$composer`.endReplaceGroup();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }

         var10000 = `$composer`.endRestartGroup();
         if (var10000 != null) {
            var10000.updateScope(NowPlayingKt::LyricRow$lambda$6);
         }

         return;
      }

      `$composer`.startReplaceGroup(-1156643442);
      `$composer`.endReplaceGroup();
      val var160: Modifier = PaddingKt.padding-VpY3zN4(
         ClipKt.clip(
            SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null).then(var112.getModifier()),
            RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)14)) as Shape
         ),
         Dp.constructor-impl((float)6),
         Dp.constructor-impl((float)8)
      );
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1284229888, "CC(remember):NowPlaying.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changed(var113) or `$composer`.changed(var114);
      val `it$ivxx`: Any = `$composer`.rememberedValue();
      var var167: Any;
      if (!`invalid$ivx` && `it$ivxx` != Composer.Companion.getEmpty()) {
         var167 = `it$ivxx`;
      } else {
         var167 = NowPlayingKt::LyricRow$lambda$7$0;
         `$composer`.updateRememberedValue(var167);
         var167 = var167;
      }

      val var117: Function1 = var167 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var118: Modifier = GraphicsLayerModifierKt.graphicsLayer(var160, var117)
         .then(
            if (var115 > 0.2F)
               BlurKt.blur-F8QBwvs$default(Modifier.Companion as Modifier, Dp.constructor-impl(var115), null, 2, null)
               else
               Modifier.Companion as Modifier
         );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val var150: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var118);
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var150, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$LyricRow_u24lambda_u248`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -549914092, "C296@16236L1313:NowPlaying.kt#31dvcs");
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `modifier$iv`: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$ivx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$ivx`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, `modifier$iv`);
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedxx`: Int = 6 or 112 and 0 shr 6;
      val `$this$LyricRow_u24lambda_u248_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1720062134, "C300@16435L15,297@16254L211:NowPlaying.kt#31dvcs");
      var var75: Long = if (isActive && settings.getLyricsSweep())
         Color.copy-wmQWz5c$default(skin.getText-0d7_KjU(), 0.4F, 0.0F, 0.0F, 0.0F, 14, null)
         else
         skin.getText-0d7_KjU();
      var var162: java.lang.String = text;
      var167 = null;
      var var10002: Long = var75;
      var var10003: Any = null;
      var var10004: Long = 0L;
      var var10005: Any = null;
      var var10006: Any = null;
      var var10007: Any = null;
      var var10008: Long = 0L;
      var var10009: Any = null;
      var var10010: Any = null;
      var var10011: Long = 0L;
      var var10012: Byte = 0;
      var var10013: Boolean = false;
      var var10014: Byte = 0;
      var var10015: Byte = 0;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1995153047, "CC(remember):NowPlaying.kt#9igjgp");
      val `it$ivxxx`: Any = `$composer`.rememberedValue();
      val var10016: Any;
      if (`it$ivxxx` === Composer.Companion.getEmpty()) {
         val var103: Function1 = NowPlayingKt::LyricRow$lambda$8$0$0$0;
         var162 = text;
         var167 = null;
         var10002 = var75;
         var10003 = null;
         var10004 = 0L;
         var10005 = null;
         var10006 = null;
         var10007 = null;
         var10008 = 0L;
         var10009 = null;
         var10010 = null;
         var10011 = 0L;
         var10012 = 0;
         var10013 = false;
         var10014 = 0;
         var10015 = 0;
         `$composer`.updateRememberedValue(var103);
         var10016 = var103;
      } else {
         var10016 = `it$ivxxx`;
      }

      val var105: Function1 = var10016 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      TextKt.Text-Nvy7gAk(
         var162,
         (Modifier)var167,
         var10002,
         (TextAutoSize)var10003,
         var10004,
         (FontStyle)var10005,
         (FontWeight)var10006,
         (FontFamily)var10007,
         var10008,
         (TextDecoration)var10009,
         (TextAlign)var10010,
         var10011,
         var10012,
         var10013,
         var10014,
         var10015,
         var105,
         (TextStyle)var10000,
         `$composer`,
         14 and `$dirty`,
         1572864,
         65530
      );
      if (isActive && settings.getLyricsSweep()) {
         `$composer`.startReplaceGroup(1720426879);
         ComposerKt.sourceInformation(`$composer`, "306@16756L750,304@16634L891");
         var75 = skin.getText-0d7_KjU();
         val var163: Modifier = Modifier.Companion as Modifier;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1995164054, "CC(remember):NowPlaying.kt#9igjgp");
         val `invalid$ivxx`: Boolean = (`$dirty` and 7168) == 2048;
         val `it$ivxxxx`: Any = `$composer`.rememberedValue();
         if (!`invalid$ivxx` && `it$ivxxxx` != Composer.Companion.getEmpty()) {
            var167 = `it$ivxxxx`;
         } else {
            var167 = NowPlayingKt::LyricRow$lambda$8$0$1$0;
            `$composer`.updateRememberedValue(var167);
            var167 = var167;
         }

         val `$this$cache$iv`: Function1 = var167 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         TextKt.Text-Nvy7gAk(
            text,
            DrawModifierKt.drawWithContent(var163, `$this$cache$iv`),
            var75,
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
            (TextStyle)var10000,
            `$composer`,
            14 and `$dirty`,
            0,
            131064
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(1721297018);
         `$composer`.endReplaceGroup();
      }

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

   val var166: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var166 != null) {
      var166.updateScope(NowPlayingKt::LyricRow$lambda$9);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 50089531, startOffset = 17673, endOffset = 18575)
private fun Dots(active: Boolean, progress: () -> Float, modifier: Modifier) {
   `$composer` = `$composer`.startRestartGroup(50089531);
   ComposerKt.sourceInformation(
      `$composer`, "C(Dots)N(active,progress,modifier)326@17769L7,327@17789L42,328@17855L97,330@18040L97,330@18013L560:NowPlaying.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(active)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(progress)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 256 else 128;
   }

   if (`$composer`.shouldExecute((`$dirty` and 147) != 146, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(50089531, `$dirty`, -1, "com.auralys.desktop.Dots (NowPlaying.kt:325)");
      }

      val t: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `horizontalArrangement$iv`: Any = `$composer`.consume(t);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `horizontalArrangement$iv` as Skin;
      val var54: Float = if (Quality.INSTANCE.getEndless())
         Dots$lambda$0(
            InfiniteTransitionKt.animateFloat(
               InfiniteTransitionKt.rememberInfiniteTransition("dots", `$composer`, 6, 0),
               0.92F,
               1.08F,
               AnimationSpecKt.infiniteRepeatable-9IiC70o$default(
                  AnimationSpecKt.tween$default(1100, 0, null, 6, null) as DurationBasedAnimationSpec, RepeatMode.Reverse, 0L, 4, null
               ),
               "breath",
               `$composer`,
               25008 or InfiniteTransition.$stable or InfiniteRepeatableSpec.$stable shl 9,
               0
            )
         )
         else
         1.0F;
      var var10000: Modifier = modifier;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 891410876, "CC(remember):NowPlaying.kt#9igjgp");
      val `verticalAlignment$iv`: Boolean = (`$dirty` and 14) == 4 or `$composer`.changed(var54);
      val `$changed$iv`: Any = `$composer`.rememberedValue();
      var var68: Any;
      if (!`verticalAlignment$iv` && `$changed$iv` != Composer.Companion.getEmpty()) {
         var68 = `$changed$iv`;
      } else {
         var68 = NowPlayingKt::Dots$lambda$1$0;
         var10000 = modifier;
         `$composer`.updateRememberedValue(var68);
         var68 = var68;
      }

      val var55: Function1 = var68 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var56: Modifier = GraphicsLayerModifierKt.graphicsLayer(var10000, var55);
      `horizontalArrangement$iv` = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)9)) as androidx.compose.foundation.layout.Arrangement.Horizontal;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val var63: MeasurePolicy = RowKt.rowMeasurePolicy(
         (androidx.compose.foundation.layout.Arrangement.Horizontal)`horizontalArrangement$iv`,
         Alignment.Companion.getTop(),
         `$composer`,
         14 and 48 shr 3 or 112 and 48 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var56);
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var63, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 48 shr 6;
      val `$composerx`: Composer = `$composer`;
      val `$this$Dots_u24lambda_u242`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1299810582, "C:NowPlaying.kt#31dvcs");
      `$composer`.startReplaceGroup(-512259955);
      ComposerKt.sourceInformation(`$composer`, "*333@18283L259,332@18230L327");
      val var38: Byte = 3;

      for (int var39 = 0; var39 < var38; var39++) {
         var10000 = SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)13));
         ComposerKt.sourceInformationMarkerStart(`$composerx`, 1146584466, "CC(remember):NowPlaying.kt#9igjgp");
         val `invalid$ivx`: Boolean = `$composer`.changed(skin) or (`$dirty` and 112) == 32 or `$composer`.changed(var39) or (`$dirty` and 14) == 4;
         val `it$ivx`: Any = `$composerx`.rememberedValue();
         if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
            var68 = `it$ivx`;
         } else {
            var68 = NowPlayingKt::Dots$lambda$2$0$0$0;
            `$composerx`.updateRememberedValue(var68);
            var68 = var68;
         }

         val var64: Function1 = var68 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
         BoxKt.Box(DrawModifierKt.drawBehind(var10000, var64), `$composerx`, 0);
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

   val var67: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var67 != null) {
      var67.updateScope(NowPlayingKt::Dots$lambda$3);
   }
}

fun `PlainRow$lambda$1`(`$shown$delegate`: MutableState<java.lang.Boolean>): Boolean {
   return (`$shown$delegate` as State).getValue() as java.lang.Boolean;
}

fun `PlainRow$lambda$2`(`$shown$delegate`: MutableState<java.lang.Boolean>, var1: Boolean) {
   `$shown$delegate`.setValue(var1);
}

fun `PlainRow$lambda$4`(`$enter$delegate`: State<java.lang.Float>): Float {
   return (`$enter$delegate`.getValue() as java.lang.Number).floatValue();
}

fun `PlainRow$lambda$6`(`$step$delegate`: State<Integer>): Int {
   return (`$step$delegate`.getValue() as java.lang.Number).intValue();
}

fun `SyncedLyrics$lambda$1`(`$active$delegate`: State<Integer>): Int {
   return (`$active$delegate`.getValue() as java.lang.Number).intValue();
}

fun `LyricRow$lambda$0`(`$alpha$delegate`: State<java.lang.Float>): Float {
   return (`$alpha$delegate`.getValue() as java.lang.Number).floatValue();
}

fun `LyricRow$lambda$1`(`$scale$delegate`: State<java.lang.Float>): Float {
   return (`$scale$delegate`.getValue() as java.lang.Number).floatValue();
}

fun `LyricRow$lambda$3`(`$layout$delegate`: MutableState<TextLayoutResult>): TextLayoutResult {
   return (`$layout$delegate` as State).getValue() as TextLayoutResult;
}

fun `LyricRow$lambda$4`(`$layout$delegate`: MutableState<TextLayoutResult>, var1: TextLayoutResult) {
   `$layout$delegate`.setValue(var1);
}

fun `Dots$lambda$0`(`$breathing$delegate`: State<java.lang.Float>): Float {
   return (`$breathing$delegate`.getValue() as java.lang.Number).floatValue();
}

fun `NowPlaying$lambda$0$0$0$0$0`(`$song`: SongItem): Unit {
   Store.INSTANCE.toggleLike(`$song`);
   return Unit.INSTANCE;
}

fun `NowPlaying$lambda$0$0$0$1$0`(`$player`: PlayerController): Unit {
   ExtrasKt.shareSongCard(`$player`);
   return Unit.INSTANCE;
}

fun `NowPlaying$lambda$0$0$0$2$0`(): Unit {
   Overlay.INSTANCE.showDialog(ComposableSingletons$NowPlayingKt.INSTANCE.getLambda$1116638857$AuralysDesktop_app());
   return Unit.INSTANCE;
}

fun `NowPlaying$lambda$0$0$0$3$0`(): Unit {
   Overlay.INSTANCE.showDialog(ComposableSingletons$NowPlayingKt.INSTANCE.getLambda$1764866314$AuralysDesktop_app());
   return Unit.INSTANCE;
}

fun `NowPlaying$lambda$0$0$0$4$0`(): Unit {
   Overlay.INSTANCE.showDialog(ComposableSingletons$NowPlayingKt.INSTANCE.getLambda$-1881873525$AuralysDesktop_app());
   return Unit.INSTANCE;
}

fun `NowPlaying$lambda$0$0$0$5$0`(): Unit {
   AmbientMode.INSTANCE.open();
   return Unit.INSTANCE;
}

fun `NowPlaying$lambda$0$0$0$6$0`(`$progress`: java.lang.Float): Float {
   return `$progress`;
}

fun `NowPlaying$lambda$0$0$0$7$0`(): Unit {
   Toasts.show$default(Toasts.INSTANCE, "Lagu ini sudah diunduh", false, null, null, 14, null);
   return Unit.INSTANCE;
}

fun `NowPlaying$lambda$0$0$0$8$0`(`$player`: PlayerController, `$song`: SongItem): Unit {
   `$player`.download(`$song`);
   Toasts.show$default(Toasts.INSTANCE, "Mengunduh…", false, null, null, 14, null);
   return Unit.INSTANCE;
}

fun `NowPlaying$lambda$1`(`$player`: PlayerController, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   NowPlaying(`$player`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun GraphicsLayerScope.`LyricsView$lambda$0$0`(): Unit {
   `$this$graphicsLayer`.setCompositingStrategy-aDBOjCE(CompositingStrategy.Companion.getOffscreen--NrFUSI());
   return Unit.INSTANCE;
}

fun ContentDrawScope.`LyricsView$lambda$1$0`(): Unit {
   `$this$drawWithContent`.drawContent();
   DrawScope.drawRect-AsUm42w$default(
      `$this$drawWithContent` as DrawScope,
      Companion.verticalGradient-8A-3gB4$default(
         Brush.Companion,
         new Pair[]{
            TuplesKt.to(0.0F, Color.box-impl(Color.Companion.getTransparent-0d7_KjU())),
            TuplesKt.to(0.13F, Color.box-impl(Color.Companion.getBlack-0d7_KjU())),
            TuplesKt.to(0.86F, Color.box-impl(Color.Companion.getBlack-0d7_KjU())),
            TuplesKt.to(1.0F, Color.box-impl(Color.Companion.getTransparent-0d7_KjU()))
         },
         0.0F,
         0.0F,
         0,
         14,
         null
      ),
      0L,
      0L,
      0.0F,
      null,
      null,
      BlendMode.Companion.getDstIn-0nO6VwU(),
      62,
      null
   );
   return Unit.INSTANCE;
}

fun `LyricsView$lambda$3`(`$player`: PlayerController, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   LyricsView(`$player`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `PlainLyrics$lambda$1$0`(`$rows`: ArrayList, `$state`: LazyListState, `$settings`: Settings, `$this$LazyColumn`: LazyListScope): Unit {
   `$this$LazyColumn`.items(
      `$rows`.size(),
      null,
      new NowPlayingKt$PlainLyrics$lambda$1$0$$inlined$itemsIndexed$default$2(`$rows`),
      ComposableLambdaKt.composableLambdaInstance(
         2039820996, true, new NowPlayingKt$PlainLyrics$lambda$1$0$$inlined$itemsIndexed$default$3(`$rows`, `$state`, `$settings`)
      ) as Function4
   );
   return Unit.INSTANCE;
}

fun `PlainLyrics$lambda$2`(`$text`: java.lang.String, `$fade`: Modifier, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   PlainLyrics(`$text`, `$fade`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `PlainRow$lambda$5$0`(`$state`: LazyListState, `$index`: Int): Int {
   val info: LazyListLayoutInfo = `$state`.getLayoutInfo();
   val var7: java.util.Iterator = info.getVisibleItemsInfo().iterator();

   var var10000: Any;
   while (true) {
      if (var7.hasNext()) {
         val `element$iv`: Any = var7.next();
         if ((`element$iv` as LazyListItemInfo).getIndex() != `$index`) {
            continue;
         }

         var10000 = `element$iv`;
         break;
      }

      var10000 = null;
      break;
   }

   var10000 = var10000 as LazyListItemInfo;
   if (var10000 as LazyListItemInfo == null) {
      return 0;
   } else {
      val var11: Float = Math.abs(
            (float)var10000.getOffset() + (float)var10000.getSize() / 2.0F - (float)(info.getViewportStartOffset() + info.getViewportEndOffset()) / 2.0F
         )
         / RangesKt.coerceAtLeast(info.getViewportEndOffset() - info.getViewportStartOffset(), 1);
      return if (var11 < 0.28F) 0 else (if (var11 < 0.38F) 1 else 2);
   }
}

fun `PlainRow$lambda$7$0`(`$enter$delegate`: State, `$this$graphicsLayer`: GraphicsLayerScope): Unit {
   `$this$graphicsLayer`.setAlpha(PlainRow$lambda$4(`$enter$delegate`));
   `$this$graphicsLayer`.setTranslationY((1.0F - PlainRow$lambda$4(`$enter$delegate`)) * `$this$graphicsLayer`.toPx-0680j_4(Dp.constructor-impl((float)18)));
   return Unit.INSTANCE;
}

fun `PlainRow$lambda$8`(
   `$text`: java.lang.String, `$index`: Int, `$state`: LazyListState, `$style`: TextStyle, `$$changed`: Int, `$composer`: Composer, `$force`: Int
): Unit {
   PlainRow(`$text`, `$index`, `$state`, `$style`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `SyncedLyrics$lambda$0$0`(`$lines`: java.util.List, `$pos`: State, `$player`: PlayerController): Int {
   val `iterator$iv`: java.util.ListIterator = `$lines`.listIterator(`$lines`.size());

   var var10000: Int;
   while (true) {
      if (`iterator$iv`.hasPrevious()) {
         if ((`iterator$iv`.previous() as LyricLine).getMs() > (`$pos`.getValue() as java.lang.Number).longValue() + 120 + `$player`.getLyricOffsetMs()) {
            continue;
         }

         var10000 = `iterator$iv`.nextIndex();
         break;
      }

      var10000 = -1;
      break;
   }

   return var10000;
}

fun `SyncedLyrics$lambda$3$0$0`(
   `$lines`: java.util.List, `$pos`: State, `$player`: PlayerController, `$settings`: Settings, `$active$delegate`: State, `$this$LazyColumn`: LazyListScope
): Unit {
   LazyListScope.item$default(`$this$LazyColumn`, null, null, ComposableSingletons$NowPlayingKt.INSTANCE.getLambda$-414522195$AuralysDesktop_app(), 3, null);
   `$this$LazyColumn`.items(
      `$lines`.size(),
      null,
      new NowPlayingKt$SyncedLyrics$lambda$3$0$0$$inlined$itemsIndexed$default$2(`$lines`),
      ComposableLambdaKt.composableLambdaInstance(
         2039820996,
         true,
         new NowPlayingKt$SyncedLyrics$lambda$3$0$0$$inlined$itemsIndexed$default$3(`$lines`, `$lines`, `$pos`, `$player`, `$settings`, `$active$delegate`)
      ) as Function4
   );
   return Unit.INSTANCE;
}

fun `SyncedLyrics$lambda$3$1$0$0`(`$player`: PlayerController): Unit {
   `$player`.nudgeLyrics((long)Store.INSTANCE.getSettings().getLyricsNudgeMs());
   return Unit.INSTANCE;
}

fun `SyncedLyrics$lambda$3$1$1$0`(`$player`: PlayerController): Unit {
   `$player`.nudgeLyrics(-((long)Store.INSTANCE.getSettings().getLyricsNudgeMs()));
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -633103912, startOffset = 12759, endOffset = 14704)
fun `SyncedLyrics$lambda$3`(
   `$fade`: Modifier,
   `$state`: LazyListState,
   `$lines`: java.util.List,
   `$pos`: State,
   `$player`: PlayerController,
   `$active$delegate`: State,
   `$settings`: Settings,
   `$skin`: Skin,
   `$this$BoxWithConstraints`: BoxWithConstraintsScope,
   `$composer`: Composer,
   `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C248@13149L664,244@12941L872,258@13956L742:NowPlaying.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(`$this$BoxWithConstraints`)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-633103912, `$dirty`, -1, "com.auralys.desktop.SyncedLyrics.<anonymous> (NowPlaying.kt:243)");
      }

      val narrow: Boolean = Dp.compareTo-0680j_4(`$this$BoxWithConstraints`.getMaxWidth-D9Ej5fM(), Dp.constructor-impl((float)360)) < 0;
      var var64: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion.then(`$fade`), 0.0F, 1, null);
      val var68: PaddingValues = PaddingKt.PaddingValues-a9UjIt4(
         Dp.constructor-impl((float)4), Dp.constructor-impl((float)24), Dp.constructor-impl((float)20), Dp.constructor-impl((float)320)
      );
      var var104: Modifier = var64;
      var var10001: LazyListState = `$state`;
      var var10002: PaddingValues = var68;
      var var10003: Boolean = false;
      var var10004: Any = null;
      var var10005: Any = null;
      var var10006: Any = null;
      var var10007: Boolean = false;
      var var10008: Any = null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1472509744, "CC(remember):NowPlaying.kt#9igjgp");
      val var77: Boolean = `$composer`.changedInstance(`$lines`) or `$composer`.changed(`$pos`) or `$composer`.changedInstance(`$player`) or `$composer`.changed(
         `$active$delegate`
      ) or `$composer`.changedInstance(`$settings`);
      var var84: Any = `$composer`.rememberedValue();
      val var10009: Any;
      if (!var77 && var84 != Composer.Companion.getEmpty()) {
         var10009 = var84;
      } else {
         val var63: Function1 = NowPlayingKt::SyncedLyrics$lambda$3$0$0;
         var104 = var64;
         var10001 = `$state`;
         var10002 = var68;
         var10003 = false;
         var10004 = null;
         var10005 = null;
         var10006 = null;
         var10007 = false;
         var10008 = null;
         `$composer`.updateRememberedValue(var63);
         var10009 = var63;
      }

      val var72: Function1 = var10009 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      LazyDslKt.LazyColumn(
         var104,
         var10001,
         var10002,
         var10003,
         (androidx.compose.foundation.layout.Arrangement.Vertical)var10004,
         (Horizontal)var10005,
         (FlingBehavior)var10006,
         var10007,
         (OverscrollEffect)var10008,
         var72,
         `$composer`,
         0,
         504
      );
      var64 = PaddingKt.padding-qDBjuR0$default(
         `$this$BoxWithConstraints`.align(Modifier.Companion as Modifier, Alignment.Companion.getTopEnd()),
         0.0F,
         Dp.constructor-impl((float)4),
         Dp.constructor-impl((float)10),
         0.0F,
         9,
         null
      );
      val var73: Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      var84 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), var73, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3);
      val `$changed$iv$iv`: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var64);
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var84, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 384 shr 6;
      val `$this$SyncedLyrics_u24lambda_u243_u241`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, -1870766832, "C260@14445L61,260@14381L125,261@14519L28,262@14626L62,262@14560L128:NowPlaying.kt#31dvcs"
      );
      if (`$player`.getLyricOffsetMs() != 0L) {
         `$composer`.startReplaceGroup(-1870746001);
         ComposerKt.sourceInformation(`$composer`, "259@14121L247");
         val `invalid$iv`: Locale = Locale.forLanguageTag("id-ID");
         val `$i$f$cache`: java.lang.String = if (Store.INSTANCE.getSettings().getLyricsNudgeMs() % 500 == 0) "%+.1f dtk" else "%+.2f dtk";
         val `it$iv`: Array<Any> = new Object[]{(double)`$player`.getLyricOffsetMs() / 1000.0};
         val var106: java.lang.String = java.lang.String.format(`invalid$iv`, `$i$f$cache`, Arrays.copyOf(`it$iv`, `it$iv`.length));
         TextKt.Text-Nvy7gAk(
            var106,
            PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, 0.0F, Dp.constructor-impl((float)6), 0.0F, 11, null),
            `$skin`.getMuted-0d7_KjU(),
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
            T.INSTANCE.getCaption(),
            `$composer`,
            48,
            0,
            131064
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-1870508634);
         `$composer`.endReplaceGroup();
      }

      val var108: java.lang.String = if (narrow) "Lebih cepat" else "Lirik lebih cepat";
      var var111: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 216758201, "CC(remember):NowPlaying.kt#9igjgp");
      var `invalid$ivx`: Boolean = `$composer`.changedInstance(`$player`);
      var `it$ivx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var10002 = (PaddingValues)`it$ivx`;
      } else {
         val var52: Function0 = NowPlayingKt::SyncedLyrics$lambda$3$1$0$0;
         var111 = false;
         `$composer`.updateRememberedValue(var52);
         var10002 = var52;
      }

      var var93: Function0 = var10002 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Chip(var108, var111, var93, `$composer`, 48);
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)6)), `$composer`, 6);
      val var110: java.lang.String = if (narrow) "Lebih lambat" else "Lirik lebih lambat";
      var var112: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 216763994, "CC(remember):NowPlaying.kt#9igjgp");
      `invalid$ivx` = `$composer`.changedInstance(`$player`);
      `it$ivx` = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var10002 = (PaddingValues)`it$ivx`;
      } else {
         val var103: Function0 = NowPlayingKt::SyncedLyrics$lambda$3$1$1$0;
         var112 = false;
         `$composer`.updateRememberedValue(var103);
         var10002 = var103;
      }

      var93 = var10002 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Chip(var110, var112, var93, `$composer`, 48);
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

fun `SyncedLyrics$lambda$4`(
   `$player`: PlayerController, `$lyrics`: LyricsState.Synced, `$fade`: Modifier, `$$changed`: Int, `$composer`: Composer, `$force`: Int
): Unit {
   SyncedLyrics(`$player`, `$lyrics`, `$fade`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `LyricRow$lambda$5$0`(`$alpha$delegate`: State, `$this$graphicsLayer`: GraphicsLayerScope): Unit {
   `$this$graphicsLayer`.setAlpha(LyricRow$lambda$0(`$alpha$delegate`));
   return Unit.INSTANCE;
}

fun `LyricRow$lambda$6`(
   `$text`: java.lang.String,
   `$isActive`: Boolean,
   `$distance`: Int,
   `$progress`: Function0,
   `$settings`: Settings,
   `$styleOverride`: TextStyle,
   `$onClick`: Function0,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   LyricRow(
      `$text`,
      `$isActive`,
      `$distance`,
      `$progress`,
      `$settings`,
      `$styleOverride`,
      `$onClick`,
      `$composer`,
      RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1),
      `$$default`
   );
   return Unit.INSTANCE;
}

fun `LyricRow$lambda$7$0`(`$alpha$delegate`: State, `$scale$delegate`: State, `$this$graphicsLayer`: GraphicsLayerScope): Unit {
   `$this$graphicsLayer`.setAlpha(LyricRow$lambda$0(`$alpha$delegate`));
   `$this$graphicsLayer`.setScaleX(LyricRow$lambda$1(`$scale$delegate`));
   `$this$graphicsLayer`.setScaleY(LyricRow$lambda$1(`$scale$delegate`));
   `$this$graphicsLayer`.setTransformOrigin-__ExYCQ(TransformOriginKt.TransformOrigin(0.0F, 0.5F));
   return Unit.INSTANCE;
}

fun `LyricRow$lambda$8$0$0$0`(`$layout$delegate`: MutableState, it: TextLayoutResult): Unit {
   LyricRow$lambda$4(`$layout$delegate`, it);
   return Unit.INSTANCE;
}

fun `LyricRow$lambda$8$0$1$0`(`$progress`: Function0, `$layout$delegate`: MutableState, `$this$drawWithContent`: ContentDrawScope): Unit {
   val var10000: TextLayoutResult = LyricRow$lambda$3(`$layout$delegate`);
   if (var10000 == null) {
      `$this$drawWithContent`.drawContent();
      return Unit.INSTANCE;
   } else {
      label66: {
         val l: TextLayoutResult = var10000;
         val remaining: java.lang.Iterable = RangesKt.until(0, var10000.getLineCount()) as java.lang.Iterable;
         var i: Double = 0.0;
         val w: java.util.Iterator = remaining.iterator();

         while (w.hasNext()) {
            val `$this$clipRect_u2drOu3jXo_u24default$iv`: Int = (w as IntIterator).nextInt();
            i += l.getLineRight(`$this$clipRect_u2drOu3jXo_u24default$iv`) - l.getLineLeft(`$this$clipRect_u2drOu3jXo_u24default$iv`);
         }

         var var33: Float = (`$progress`.invoke() as java.lang.Number).floatValue() * (float)i;
         val var34: Int = 0;
         val var7: Int = l.getLineCount();

         while (i < var7) {
            val var35: Float = Math.min(l.getLineRight(var34) - l.getLineLeft(var34), var33);
            if (var35 <= 0.0F) {
               break;
            }

            var33 -= var35;
            val var36: DrawScope = `$this$drawWithContent` as DrawScope;
            val `left$iv`: Float = l.getLineLeft(var34);
            val var37: Float = l.getLineTop(var34);
            val var38: Float = l.getLineLeft(var34) + var35 + `$this$drawWithContent`.toPx-0680j_4(Dp.constructor-impl((float)6));
            val var39: Float = l.getLineBottom(var34);
            val `clipOp$iv`: Int = ClipOp.Companion.getIntersect-rtfAjoo();
            val `$this$withTransform_u24lambda_u240$iv$iv`: DrawContext = var36.getDrawContext();
            val `previousSize$iv$iv`: Long = `$this$withTransform_u24lambda_u240$iv$iv`.getSize-NH-jbRc();
            `$this$withTransform_u24lambda_u240$iv$iv`.getCanvas().save();

            try {
               `$this$withTransform_u24lambda_u240$iv$iv`.getTransform().clipRect-N_I0leg(`left$iv`, var37, var38, var39, `clipOp$iv`);
               `$this$drawWithContent`.drawContent();
            } catch (var31: java.lang.Throwable) {
               `$this$withTransform_u24lambda_u240$iv$iv`.getCanvas().restore();
               `$this$withTransform_u24lambda_u240$iv$iv`.setSize-uvyYCjk(`previousSize$iv$iv`);
            }

            `$this$withTransform_u24lambda_u240$iv$iv`.getCanvas().restore();
            `$this$withTransform_u24lambda_u240$iv$iv`.setSize-uvyYCjk(`previousSize$iv$iv`);
         }

         return Unit.INSTANCE;
      }
   }
}

fun `LyricRow$lambda$9`(
   `$text`: java.lang.String,
   `$isActive`: Boolean,
   `$distance`: Int,
   `$progress`: Function0,
   `$settings`: Settings,
   `$styleOverride`: TextStyle,
   `$onClick`: Function0,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   LyricRow(
      `$text`,
      `$isActive`,
      `$distance`,
      `$progress`,
      `$settings`,
      `$styleOverride`,
      `$onClick`,
      `$composer`,
      RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1),
      `$$default`
   );
   return Unit.INSTANCE;
}

fun `Dots$lambda$1$0`(`$active`: Boolean, `$breath`: Float, `$this$graphicsLayer`: GraphicsLayerScope): Unit {
   if (`$active`) {
      `$this$graphicsLayer`.setScaleX(`$breath`);
      `$this$graphicsLayer`.setScaleY(`$breath`);
      `$this$graphicsLayer`.setTransformOrigin-__ExYCQ(TransformOriginKt.TransformOrigin(0.0F, 0.5F));
   }

   return Unit.INSTANCE;
}

fun `Dots$lambda$2$0$0$0`(`$skin`: Skin, `$progress`: Function0, `$i`: Int, `$active`: Boolean, `$this$drawBehind`: DrawScope): Unit {
   DrawScope.drawCircle-VaOC9Bg$default(
      `$this$drawBehind`, Color.copy-wmQWz5c$default(`$skin`.getText-0d7_KjU(), 0.25F, 0.0F, 0.0F, 0.0F, 14, null), 0.0F, 0L, 0.0F, null, null, 0, 126, null
   );
   val fill: Float = RangesKt.coerceIn((`$progress`.invoke() as java.lang.Number).floatValue() * 3.0F - (float)`$i`, 0.0F, 1.0F);
   if (`$active` && fill > 0.0F) {
      DrawScope.drawCircle-VaOC9Bg$default(
         `$this$drawBehind`,
         `$skin`.getText-0d7_KjU(),
         Size.getMinDimension-impl(`$this$drawBehind`.getSize-NH-jbRc()) / (float)2 * fill,
         0L,
         0.0F,
         null,
         null,
         0,
         124,
         null
      );
   }

   return Unit.INSTANCE;
}

fun `Dots$lambda$3`(`$active`: Boolean, `$progress`: Function0, `$modifier`: Modifier, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   Dots(`$active`, `$progress`, `$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

@JvmSynthetic
fun `access$PlainRow$lambda$2`(`$shown$delegate`: MutableState, var1: Boolean) {
   PlainRow$lambda$2(`$shown$delegate`, var1);
}

@JvmSynthetic
fun `access$SyncedLyrics$lambda$1`(`$active$delegate`: State): Int {
   return SyncedLyrics$lambda$1(`$active$delegate`);
}

@JvmSynthetic
fun `access$PlainRow`(text: java.lang.String, index: Int, state: LazyListState, style: TextStyle, `$composer`: Composer, `$changed`: Int) {
   PlainRow(text, index, state, style, `$composer`, `$changed`);
}

@JvmSynthetic
fun `access$lyricStyle`(sizeIndex: Int, `$composer`: Composer, `$changed`: Int): TextStyle {
   return lyricStyle(sizeIndex, `$composer`, `$changed`);
}
