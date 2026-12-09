
package com.auralys.desktop

import androidx.compose.animation.CrossfadeKt
import androidx.compose.animation.EnterExitTransitionKt
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimatableKt
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.AnimationSpecKt
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.foundation.BackgroundKt
import androidx.compose.foundation.ClickableKt
import androidx.compose.foundation.Indication
import androidx.compose.foundation.OverscrollEffect
import androidx.compose.foundation.gestures.FlingBehavior
import androidx.compose.foundation.gestures.TapGestureDetectorKt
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
import androidx.compose.foundation.layout.PaddingKt
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowKt
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.RowScopeInstance
import androidx.compose.foundation.layout.SizeKt
import androidx.compose.foundation.layout.SpacerKt
import androidx.compose.foundation.layout.Arrangement.Horizontal
import androidx.compose.foundation.lazy.LazyDslKt
import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyListStateKt
import androidx.compose.foundation.shape.RoundedCornerShapeKt
import androidx.compose.material.icons.Icons.Rounded
import androidx.compose.material.icons.rounded.CloseKt
import androidx.compose.material.icons.rounded.FullscreenExitKt
import androidx.compose.material.icons.rounded.FullscreenKt
import androidx.compose.material.icons.rounded.PauseKt
import androidx.compose.material.icons.rounded.PlayArrowKt
import androidx.compose.material.icons.rounded.SkipNextKt
import androidx.compose.material.icons.rounded.SkipPreviousKt
import androidx.compose.material3.IconKt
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
import androidx.compose.runtime.DisposableEffectResult
import androidx.compose.runtime.DisposableEffectScope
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
import androidx.compose.ui.Alignment.Vertical
import androidx.compose.ui.draw.ClipKt
import androidx.compose.ui.draw.DrawModifierKt
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.GraphicsLayerModifierKt
import androidx.compose.ui.graphics.GraphicsLayerScope
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.Brush.Companion
import androidx.compose.ui.graphics.drawscope.ContentDrawScope
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.PointerIconKt
import androidx.compose.ui.input.pointer.PointerInputEventHandler
import androidx.compose.ui.input.pointer.PointerInputScope
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.platform.CompositionLocalsKt
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.TextUnitKt
import com.auralys.desktop.LyricsState.Synced
import com.metrolist.innertube.models.SongItem
import java.time.LocalTime
import java.util.Arrays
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

internal fun nowMs(): Long {
   return System.nanoTime() / 1000000;
}

private fun DrawScope.drawField(f: AmbientField, seconds: Float) {
   DrawScope.drawRect-n-J9OG0$default(`$this$drawField`, f.getBase-0d7_KjU(), 0L, 0L, 0.0F, null, null, 0, 126, null);
   val w: Float = java.lang.Float.intBitsToFloat((int)(`$this$drawField`.getSize-NH-jbRc() shr 32));
   val var16: Float = java.lang.Float.intBitsToFloat((int)(`$this$drawField`.getSize-NH-jbRc() and 4294967295L));
   val var17: Float = Math.max(w, var16);
   drawField$blob(
      `$this$drawField`,
      f.getA-0d7_KjU(),
      AmbientMath.INSTANCE
         .drift-HG3JsDY(
            Offset.constructor-impl(
               (long)java.lang.Float.floatToRawIntBits(w * 0.22F) shl 32 or (long)java.lang.Float.floatToRawIntBits(var16 * 0.3F) and 4294967295L
            ),
            Offset.constructor-impl(
               (long)java.lang.Float.floatToRawIntBits(w * 0.1F) shl 32 or (long)java.lang.Float.floatToRawIntBits(var16 * 0.12F) and 4294967295L
            ),
            seconds,
            19.0F,
            23.0F,
            0.0F
         ),
      var17 * 0.8F
   );
   drawField$blob(
      `$this$drawField`,
      f.getB-0d7_KjU(),
      AmbientMath.INSTANCE
         .drift-HG3JsDY(
            Offset.constructor-impl(
               (long)java.lang.Float.floatToRawIntBits(w * 0.82F) shl 32 or (long)java.lang.Float.floatToRawIntBits(var16 * 0.78F) and 4294967295L
            ),
            Offset.constructor-impl(
               (long)java.lang.Float.floatToRawIntBits(w * 0.08F) shl 32 or (long)java.lang.Float.floatToRawIntBits(var16 * 0.1F) and 4294967295L
            ),
            seconds,
            27.0F,
            17.0F,
            1.7F
         ),
      var17 * 0.72F
   );
   drawField$blob(
      `$this$drawField`,
      f.getC-0d7_KjU(),
      AmbientMath.INSTANCE
         .drift-HG3JsDY(
            Offset.constructor-impl(
               (long)java.lang.Float.floatToRawIntBits(w * 0.55F) shl 32 or (long)java.lang.Float.floatToRawIntBits(var16 * 0.08F) and 4294967295L
            ),
            Offset.constructor-impl(
               (long)java.lang.Float.floatToRawIntBits(w * 0.1F) shl 32 or (long)java.lang.Float.floatToRawIntBits(var16 * 0.08F) and 4294967295L
            ),
            seconds,
            31.0F,
            29.0F,
            3.1F
         ),
      var17 * 0.55F
   );
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1876210762, startOffset = 11678, endOffset = 24203)
public fun AmbientScreen(player: PlayerController, host: WindowHost = ...) {
   `$composer` = `$composer`.startRestartGroup(1876210762);
   ComposerKt.sourceInformation(`$composer`, "C(AmbientScreen)N(player,host)285@11919L12282,285@11896L12305:AmbientMode.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(player) else `$composer`.changedInstance(player))) 4 else 2);
   }

   if ((var4 and 2) != 0) {
      `$dirty` |= 48;
   } else if ((`$changed` and 48) == 0) {
      `$dirty` |= if ((if ((`$changed` and 64) == 0) `$composer`.changed(host) else `$composer`.changedInstance(host))) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if ((var4 and 2) != 0) {
         host = NoWindowHost.INSTANCE;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1876210762, `$dirty`, -1, "com.auralys.desktop.AmbientScreen (AmbientMode.kt:283)");
      }

      SkinKt.AuralysTheme(
         SkinKt.getDarkSkin(),
         ComposableLambdaKt.rememberComposableLambda(159499062, true, AmbientModeKt::AmbientScreen$lambda$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         48
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(AmbientModeKt::AmbientScreen$lambda$1);
   }
}

private fun clockText(): String {
   val it: LocalTime = LocalTime.now();
   val var3: Array<Any> = new Object[]{it.getHour(), it.getMinute()};
   val var10000: java.lang.String = java.lang.String.format("%02d:%02d", Arrays.copyOf(var3, var3.length));
   return var10000;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1928731760, startOffset = 24444, endOffset = 26408)
private fun AmbientLyrics(player: PlayerController, lyrics: Synced, u: Float) {
   `$composer` = `$composer`.startRestartGroup(1928731760);
   ComposerKt.sourceInformation(
      `$composer`,
      "C(AmbientLyrics)N(player,lyrics,u)533@24576L28,535@24652L108,536@24777L23,541@24991L55,542@25076L217,546@25341L1065,546@25298L1108:AmbientMode.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(player) else `$composer`.changedInstance(player))) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if ((if ((`$changed` and 64) == 0) `$composer`.changed(lyrics) else `$composer`.changedInstance(lyrics))) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(u)) 256 else 128;
   }

   if (`$composer`.shouldExecute((`$dirty` and 147) != 146, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1928731760, `$dirty`, -1, "com.auralys.desktop.AmbientLyrics (AmbientMode.kt:531)");
      }

      val settings: Settings = Store.INSTANCE.getSettings();
      val pos: State = NowPlayingKt.rememberLivePosition(player, `$composer`, PlayerController.$stable or 14 and `$dirty`);
      val lines: java.util.List = lyrics.getLines();
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1914643748, "CC(remember):AmbientMode.kt#9igjgp");
      val `invalid$iv`: Boolean = `$composer`.changed(lines);
      var fade: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (!`invalid$iv` && fade != Composer.Companion.getEmpty()) {
         var10000 = fade;
      } else {
         val `invalid$ivx`: Any = SnapshotStateKt.derivedStateOf(AmbientModeKt::AmbientLyrics$lambda$0$0);
         `$composer`.updateRememberedValue(`invalid$ivx`);
         var10000 = `invalid$ivx`;
      }

      val state: State = var10000 as State;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var24: LazyListState = LazyListStateKt.rememberLazyListState(0, 0, `$composer`, 0, 3);
      val size: Long = TextUnitKt.getSp(34.0F * u);
      fade = T.INSTANCE.getHeadline();
      TextUnitKt.checkArithmetic--R2X_6o(size);
      val var25: TextStyle = TextStyle.copy-p1EtxEg$default(
         (TextStyle)fade,
         0L,
         size,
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
         TextUnitKt.pack(TextUnit.getRawType-impl(size), TextUnit.getValue-impl(size) * 1.25F),
         null,
         null,
         null,
         0,
         0,
         null,
         16646013,
         null
      );
      var10000 = Modifier.Companion as Modifier;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1914632953, "CC(remember):AmbientMode.kt#9igjgp");
      var `it$ivx`: Any = `$composer`.rememberedValue();
      var var46: Any;
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         var46 = AmbientModeKt::AmbientLyrics$lambda$2$0;
         `$composer`.updateRememberedValue(var46);
         var46 = var46;
      } else {
         var46 = `it$ivx`;
      }

      var var29: Function1 = var46 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = GraphicsLayerModifierKt.graphicsLayer((Modifier)var10000, var29);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1914630071, "CC(remember):AmbientMode.kt#9igjgp");
      `it$ivx` = `$composer`.rememberedValue();
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         var46 = AmbientModeKt::AmbientLyrics$lambda$3$0;
         `$composer`.updateRememberedValue(var46);
         var46 = var46;
      } else {
         var46 = `it$ivx`;
      }

      var29 = var46 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      BoxWithConstraintsKt.BoxWithConstraints(
         SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         null,
         false,
         ComposableLambdaKt.rememberComposableLambda(-1898315686, true, AmbientModeKt::AmbientLyrics$lambda$4, `$composer`, 54) as Function3,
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

   val var45: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var45 != null) {
      var45.updateScope(AmbientModeKt::AmbientLyrics$lambda$5);
   }
}

fun `drawField$blob`(`$this_drawField`: DrawScope, color: Long, center: Long, radius: Float) {
   val var10001: Companion = Brush.Companion;
   val var6: Array<Pair> = ShadeMath.INSTANCE.stops-DxMtmZc(color, 0.95F);
   DrawScope.drawCircle-V9BoPsw$default(
      `$this_drawField`,
      Companion.radialGradient-P_Vx-Ks$default(var10001, Arrays.copyOf(var6, var6.length), center, radius, 0, 8, null),
      radius,
      center,
      0.0F,
      null,
      null,
      0,
      120,
      null
   );
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1373243712, startOffset = 17060, endOffset = 17305)
fun `AmbientScreen$lambda$0$25$0$CoverBlock`(song: SongItem, motion: Boolean, coverSize: Float, u: Float, `$composer`: Composer, `$changed`: Int) {
   ComposerKt.sourceInformationMarkerStart(`$composer`, 1373243712, "C(CoverBlock)401@17173L114,401@17099L188:AmbientMode.kt#31dvcs");
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventStart(
         1373243712, `$changed`, -1, "com.auralys.desktop.AmbientScreen.<anonymous>.<anonymous>.<anonymous>.CoverBlock (AmbientMode.kt:400)"
      );
   }

   CrossfadeKt.Crossfade(
      if (song != null) song.getThumbnail() else null,
      null,
      AnimationSpecKt.tween$default(if (motion) 600 else 0, 0, null, 6, null) as FiniteAnimationSpec,
      null,
      ComposableLambdaKt.rememberComposableLambda(-458028290, true, AmbientModeKt::AmbientScreen$lambda$0$25$0$CoverBlock$0, `$composer`, 54) as Function3,
      `$composer`,
      24576,
      10
   );
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventEnd();
   }

   ComposerKt.sourceInformationMarkerEnd(`$composer`);
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -773817217, startOffset = 17351, endOffset = 18313)
fun `AmbientScreen$lambda$0$25$0$TitleBlock`(song: SongItem, u: Float, skin: Skin, large: Boolean, `$composer`: Composer, `$changed`: Int) {
   `$composer`.startReplaceGroup(-773817217);
   ComposerKt.sourceInformation(`$composer`, "C(TitleBlock)N(large)409@17449L403,416@17873L422:AmbientMode.kt#31dvcs");
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventStart(
         -773817217, `$changed`, -1, "com.auralys.desktop.AmbientScreen.<anonymous>.<anonymous>.<anonymous>.TitleBlock (AmbientMode.kt:407)"
      );
   }

   if (song == null) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      `$composer`.endReplaceGroup();
   } else {
      TextKt.Text-Nvy7gAk(
         song.getTitle(),
         null,
         skin.getText-0d7_KjU(),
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
         if (large) 4 else 2,
         0,
         null,
         if (large)
            TextStyle.copy-p1EtxEg$default(
               T.INSTANCE.getDisplay(),
               0L,
               TextUnitKt.getSp(52.0F * u),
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
               TextUnitKt.getSp(60.0F * u),
               null,
               null,
               null,
               0,
               0,
               null,
               16646141,
               null
            )
            else
            TextStyle.copy-p1EtxEg$default(
               T.INSTANCE.getSection(),
               0L,
               TextUnitKt.getSp(22.0F * u),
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
               TextUnitKt.getSp(28.0F * u),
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
         384,
         110586
      );
      TextKt.Text-Nvy7gAk(
         ComponentsKt.artistsOf(song),
         PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl(6.0F * u), 0.0F, 0.0F, 13, null),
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
         2,
         0,
         null,
         TextStyle.copy-p1EtxEg$default(
            T.INSTANCE.getTitle(),
            0L,
            TextUnitKt.getSp((if (large) 26.0F else 17.0F) * u),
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
            TextUnitKt.getSp((if (large) 32.0F else 22.0F) * u),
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
         110584
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      `$composer`.endReplaceGroup();
   }
}

fun `AmbientScreen$lambda$0$3`(`$from$delegate`: MutableState<AmbientField>): AmbientField {
   return (`$from$delegate` as State).getValue() as AmbientField;
}

fun `AmbientScreen$lambda$0$4`(`$from$delegate`: MutableState<AmbientField>, var1: AmbientField) {
   `$from$delegate`.setValue(var1);
}

fun `AmbientScreen$lambda$0$6`(`$to$delegate`: MutableState<AmbientField>): AmbientField {
   return (`$to$delegate` as State).getValue() as AmbientField;
}

fun `AmbientScreen$lambda$0$7`(`$to$delegate`: MutableState<AmbientField>, var1: AmbientField) {
   `$to$delegate`.setValue(var1);
}

fun `AmbientScreen$lambda$0$15`(`$controls$delegate`: MutableState<java.lang.Boolean>): Boolean {
   return (`$controls$delegate` as State).getValue() as java.lang.Boolean;
}

fun `AmbientScreen$lambda$0$16`(`$controls$delegate`: MutableState<java.lang.Boolean>, var1: Boolean) {
   `$controls$delegate`.setValue(var1);
}

fun `AmbientLyrics$lambda$1`(`$active$delegate`: State<Integer>): Int {
   return (`$active$delegate`.getValue() as java.lang.Number).intValue();
}

fun `AmbientScreen$lambda$0$13$0`(`$keeper`: AwakeKeeper, `$this$DisposableEffect`: DisposableEffectScope): DisposableEffectResult {
   return new AmbientModeKt$AmbientScreen$lambda$0$13$0$$inlined$onDispose$1(`$keeper`);
}

fun DisposableEffectScope.`AmbientScreen$lambda$0$18$0`(): DisposableEffectResult {
   return new AmbientModeKt$AmbientScreen$lambda$0$18$0$$inlined$onDispose$1();
}

fun `AmbientScreen$lambda$0$21$0`(
   `$drift`: MutableLongState,
   `$blend`: Animatable,
   `$drifting`: Boolean,
   `$to$delegate`: MutableState,
   `$from$delegate`: MutableState,
   `$this$drawBehind`: DrawScope
): Unit {
   `$drift`.getLongValue();
   drawField(
      `$this$drawBehind`,
      if ((`$blend`.getValue() as java.lang.Number).floatValue() >= 1.0F)
         AmbientScreen$lambda$0$6(`$to$delegate`)
         else
         AmbientMath.INSTANCE
            .mix(AmbientScreen$lambda$0$3(`$from$delegate`), AmbientScreen$lambda$0$6(`$to$delegate`), (`$blend`.getValue() as java.lang.Number).floatValue()),
      if (`$drifting`) (float)`$drift`.getLongValue() / 1000.0F else 0.0F
   );
   DrawScope.drawRect-AsUm42w$default(
      `$this$drawBehind`,
      Companion.verticalGradient-8A-3gB4$default(
         Brush.Companion,
         new Pair[]{
            TuplesKt.to(0.62F, Color.box-impl(Color.Companion.getTransparent-0d7_KjU())),
            TuplesKt.to(1.0F, Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.38F, 0.0F, 0.0F, 0.0F, 14, null)))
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
      0,
      126,
      null
   );
   return Unit.INSTANCE;
}

fun `AmbientScreen$lambda$0$24$0`(): Unit {
   return Unit.INSTANCE;
}

fun `AmbientScreen$lambda$0$25$0$4$0$0`(`$pos`: State, `$duration`: Long, `$this$drawBehind`: DrawScope): Unit {
   DrawScope.drawRect-n-J9OG0$default(
      `$this$drawBehind`,
      Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.16F, 0.0F, 0.0F, 0.0F, 14, null),
      0L,
      0L,
      0.0F,
      null,
      null,
      0,
      126,
      null
   );
   DrawScope.drawRect-n-J9OG0$default(
      `$this$drawBehind`,
      Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.85F, 0.0F, 0.0F, 0.0F, 14, null),
      0L,
      Size.constructor-impl(
         (long)java.lang.Float.floatToRawIntBits(
            java.lang.Float.intBitsToFloat((int)(`$this$drawBehind`.getSize-NH-jbRc() shr 32))
               * RangesKt.coerceIn((float)(`$pos`.getValue() as java.lang.Number).longValue() / (float)`$duration`, 0.0F, 1.0F)
         ) shl 32 or (long)java.lang.Float.floatToRawIntBits(java.lang.Float.intBitsToFloat((int)(`$this$drawBehind`.getSize-NH-jbRc() and 4294967295L))) and 4294967295L
      ),
      0.0F,
      null,
      null,
      0,
      122,
      null
   );
   return Unit.INSTANCE;
}

fun `AmbientScreen$lambda$0$25$0$5$0$0$0`(`$player`: PlayerController): Unit {
   `$player`.previous();
   return Unit.INSTANCE;
}

fun `AmbientScreen$lambda$0$25$0$5$0$1$0`(`$player`: PlayerController): Unit {
   `$player`.toggle();
   return Unit.INSTANCE;
}

fun `AmbientScreen$lambda$0$25$0$5$0$3$0`(`$player`: PlayerController): Unit {
   PlayerController.next$default(`$player`, false, 1, null);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1509092796, startOffset = 21858, endOffset = 23055)
fun `AmbientScreen$lambda$0$25$0$5`(`$u`: Float, `$player`: PlayerController, `$skin`: Skin, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C491@21880L1157:AmbientMode.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            1509092796, `$changed`, -1, "com.auralys.desktop.AmbientScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AmbientMode.kt:491)"
         );
      }

      val var5: Vertical = Alignment.Companion.getCenterVertically();
      val var74: Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(22.0F * `$u`)) as Horizontal;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val var73: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(var74, var5, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3);
      val `$changed$iv$iv`: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var73);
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
      val `$this$AmbientScreen_u24lambda_u240_u2425_u240_u245_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, -968818010, "C492@22068L21,492@22018L118,493@22187L19,493@22173L74,494@22272L608,501@22951L17,501@22905L110:AmbientMode.kt#31dvcs"
      );
      var var10000: ImageVector = SkipPreviousKt.getSkipPrevious(Rounded.INSTANCE);
      var var10001: java.lang.String = "Sebelumnya";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1139630227, "CC(remember):AmbientMode.kt#9igjgp");
      val `$i$f$getDp`: Boolean = `$composer`.changedInstance(`$player`);
      val `$i$f$cache`: Any = `$composer`.rememberedValue();
      var var10002: Any;
      if (!`$i$f$getDp` && `$i$f$cache` != Composer.Companion.getEmpty()) {
         var10002 = `$i$f$cache`;
      } else {
         val var42: Function0 = AmbientModeKt::AmbientScreen$lambda$0$25$0$5$0$0$0;
         var10001 = "Sebelumnya";
         `$composer`.updateRememberedValue(var42);
         var10002 = var42;
      }

      val touch: Function0 = var10002 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.IconBtn-XW89MRY(
         var10000, var10001, touch, null, null, Dp.constructor-impl(52.0F * `$u`), Dp.constructor-impl(30.0F * `$u`), false, false, `$composer`, 48, 408
      );
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1139626421, "CC(remember):AmbientMode.kt#9igjgp");
      var `invalid$ivx`: Boolean = `$composer`.changedInstance(`$player`);
      var `it$ivx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var10000 = (ImageVector)`it$ivx`;
      } else {
         val `value$iv`: Any = AmbientModeKt::AmbientScreen$lambda$0$25$0$5$0$1$0;
         `$composer`.updateRememberedValue(`value$iv`);
         var10000 = (ImageVector)`value$iv`;
      }

      var var76: Function0 = var10000 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var78: Modifier = BackgroundKt.background-bw27NRU$default(
         ClipKt.clip(
            SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl(64.0F * `$u`))
               .then(MotionKt.rememberTouch(var76, false, 1.06F, 0.92F, null, `$composer`, 3456, 18).getModifier()),
            RoundedCornerShapeKt.getCircleShape() as Shape
         ),
         `$skin`.getInk-0d7_KjU(),
         null,
         2,
         null
      );
      val var83: Alignment = Alignment.Companion.getCenter();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var83, false);
      val `$changed$iv$ivx`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var78);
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
      val `$changedxx`: Int = 6 or 112 and 48 shr 6;
      val `$this$AmbientScreen_u24lambda_u240_u2425_u240_u245_u240_u242`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1336529653, "C:AmbientMode.kt#31dvcs");
      if (`$player`.getLoading()) {
         `$composer`.startReplaceGroup(-1336517998);
         ComposerKt.sourceInformation(`$composer`, "496@22486L94");
         ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(
            SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl(26.0F * `$u`)),
            `$skin`.getOnInk-0d7_KjU(),
            Dp.constructor-impl((float)3),
            0L,
            0,
            0.0F,
            `$composer`,
            384,
            56
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-1336321086);
         ComposerKt.sourceInformation(`$composer`, "498@22650L174");
         IconKt.Icon-ww6aTOc(
            if (`$player`.getPlaying()) PauseKt.getPause(Rounded.INSTANCE) else PlayArrowKt.getPlayArrow(Rounded.INSTANCE),
            if (`$player`.getPlaying()) "Jeda" else "Putar",
            SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl(34.0F * `$u`)),
            `$skin`.getOnInk-0d7_KjU(),
            `$composer`,
            0,
            0
         );
         `$composer`.endReplaceGroup();
      }

      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = SkipNextKt.getSkipNext(Rounded.INSTANCE);
      var10001 = "Berikutnya";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1139601975, "CC(remember):AmbientMode.kt#9igjgp");
      `invalid$ivx` = `$composer`.changedInstance(`$player`);
      `it$ivx` = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var10002 = `it$ivx`;
      } else {
         val var99: Function0 = AmbientModeKt::AmbientScreen$lambda$0$25$0$5$0$3$0;
         var10001 = "Berikutnya";
         `$composer`.updateRememberedValue(var99);
         var10002 = var99;
      }

      var76 = var10002 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.IconBtn-XW89MRY(
         var10000, var10001, var76, null, null, Dp.constructor-impl(52.0F * `$u`), Dp.constructor-impl(30.0F * `$u`), false, false, `$composer`, 48, 408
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

fun `AmbientScreen$lambda$0$25$0$6$0$0$0`(): Unit {
   AmbientMode.INSTANCE.close();
   return Unit.INSTANCE;
}

fun `AmbientScreen$lambda$0$25$0$6$0$1$0`(`$host`: WindowHost): Unit {
   `$host`.toggleMaximize();
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -2014242331, startOffset = 23512, endOffset = 24171)
fun `AmbientScreen$lambda$0$25$0$6`(`$u`: Float, `$host`: WindowHost, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C512@23534L619:AmbientMode.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -2014242331, `$changed`, -1, "com.auralys.desktop.AmbientScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AmbientMode.kt:512)"
         );
      }

      val var44: Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)6)) as Horizontal;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `modifier$iv`: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(var44, Alignment.Companion.getTop(), `$composer`, 14 and 48 shr 3 or 112 and 48 shr 3);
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
      val `$this$AmbientScreen_u24lambda_u240_u2425_u240_u246_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 777533055, "C513@23673L23,513@23616L127,517@24005L25,514@23768L363:AmbientMode.kt#31dvcs");
      var var10000: ImageVector = CloseKt.getClose(Rounded.INSTANCE);
      var var10001: java.lang.String = "Tutup Mode ambient (Esc)";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 717819704, "CC(remember):AmbientMode.kt#9igjgp");
      val `$i$f$cache`: Any = `$composer`.rememberedValue();
      var var10002: Any;
      if (`$i$f$cache` === Composer.Companion.getEmpty()) {
         val var40: Function0 = AmbientModeKt::AmbientScreen$lambda$0$25$0$6$0$0$0;
         var10001 = "Tutup Mode ambient (Esc)";
         `$composer`.updateRememberedValue(var40);
         var10002 = var40;
      } else {
         var10002 = `$i$f$cache`;
      }

      val `$this$dp$iv`: Function0 = var10002 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.IconBtn-XW89MRY(
         var10000,
         var10001,
         `$this$dp$iv`,
         null,
         null,
         Dp.constructor-impl(44.0F * `$u`),
         Dp.constructor-impl(24.0F * `$u`),
         false,
         false,
         `$composer`,
         432,
         408
      );
      var10000 = if (`$host`.getMaximized()) FullscreenExitKt.getFullscreenExit(Rounded.INSTANCE) else FullscreenKt.getFullscreen(Rounded.INSTANCE);
      var10001 = if (`$host`.getMaximized()) "Perkecil jendela" else "Perbesar jendela";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 717830330, "CC(remember):AmbientMode.kt#9igjgp");
      val var50: Boolean = `$composer`.changedInstance(`$host`);
      val `it$ivx`: Any = `$composer`.rememberedValue();
      if (!var50 && `it$ivx` != Composer.Companion.getEmpty()) {
         var10002 = `it$ivx`;
      } else {
         val var56: Function0 = AmbientModeKt::AmbientScreen$lambda$0$25$0$6$0$1$0;
         `$composer`.updateRememberedValue(var56);
         var10002 = var56;
      }

      val var47: Function0 = var10002 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.IconBtn-XW89MRY(
         var10000, var10001, var47, null, null, Dp.constructor-impl(44.0F * `$u`), Dp.constructor-impl(24.0F * `$u`), false, false, `$composer`, 0, 408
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
@FunctionKeyMeta(key = -182523942, startOffset = 16524, endOffset = 24185)
fun `AmbientScreen$lambda$0$25$0`(
   `$player`: PlayerController,
   `$clock`: MutableState,
   `$skin`: Skin,
   `$motion`: Boolean,
   `$song`: SongItem,
   `$pos`: State,
   `$controls$delegate`: MutableState,
   `$host`: WindowHost,
   `$this$BoxWithConstraints`: BoxWithConstraintsScope,
   `$composer`: Composer,
   `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(
      `$composer`, "C459@20169L305,473@20871L106,468@20655L802,490@21858L1197,485@21552L1503,511@23512L659,506@23191L980:AmbientMode.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(`$this$BoxWithConstraints`)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-182523942, `$dirty`, -1, "com.auralys.desktop.AmbientScreen.<anonymous>.<anonymous>.<anonymous> (AmbientMode.kt:394)");
      }

      val u: Float = RangesKt.coerceIn(
         Math.min(`$this$BoxWithConstraints`.getMaxWidth-D9Ej5fM() / 1280.0F, `$this$BoxWithConstraints`.getMaxHeight-D9Ej5fM() / 720.0F), 0.6F, 3.0F
      );
      val wide: Boolean = Dp.compareTo-0680j_4(
            `$this$BoxWithConstraints`.getMaxWidth-D9Ej5fM(), Dp.constructor-impl(`$this$BoxWithConstraints`.getMaxHeight-D9Ej5fM() * 1.12F)
         )
         > 0;
      val var104: LyricsState = `$player`.getLyrics();
      val var103: LyricsState.Synced = var104 as? LyricsState.Synced;
      val var279: Float = if (wide)
         (ComparisonsKt.minOf(
               Dp.box-impl(Dp.constructor-impl(`$this$BoxWithConstraints`.getMaxWidth-D9Ej5fM() * 0.34F)),
               Dp.box-impl(Dp.constructor-impl(`$this$BoxWithConstraints`.getMaxHeight-D9Ej5fM() * 0.56F))
            ) as Dp)
            .unbox-impl()
         else
         (ComparisonsKt.minOf(
               Dp.box-impl(Dp.constructor-impl(`$this$BoxWithConstraints`.getMaxWidth-D9Ej5fM() * 0.62F)),
               Dp.box-impl(Dp.constructor-impl(`$this$BoxWithConstraints`.getMaxHeight-D9Ej5fM() * 0.34F))
            ) as Dp)
            .unbox-impl();
      if (wide) {
         `$composer`.startReplaceGroup(-140326168);
         ComposerKt.sourceInformation(`$composer`, "427@18363L952");
         val var111: Modifier = PaddingKt.padding-qDBjuR0(
            SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null),
            Dp.constructor-impl(72.0F * u),
            Dp.constructor-impl(40.0F * u),
            Dp.constructor-impl(56.0F * u),
            Dp.constructor-impl(96.0F * u)
         );
         val var129: Vertical = Alignment.Companion.getCenterVertically();
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         val var168: MeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), var129, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3);
         val `measurePolicy$iv$iv`: Int = 112 and 384 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `$changed$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `$i$f$Layout`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `compositeKeyHash$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var111);
         val `localMap$iv$iv`: Function0 = ComposeUiNode.Companion.getConstructor();
         val `factory$iv$iv$iv`: Int = 6 or 896 and `measurePolicy$iv$iv` shl 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
         if (`$composer`.getApplier() !is Applier) {
            ComposablesKt.invalidApplier();
         }

         `$composer`.startReusableNode();
         if (`$composer`.getInserting()) {
            `$composer`.createNode(`localMap$iv$iv`);
         } else {
            `$composer`.useNode();
         }

         val `$changed$iv$iv$iv`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
         androidx.compose.runtime.Updater.set-impl(`$changed$iv$iv$iv`, var168, ComposeUiNode.Companion.getSetMeasurePolicy());
         androidx.compose.runtime.Updater.set-impl(`$changed$iv$iv$iv`, `$i$f$Layout`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         androidx.compose.runtime.Updater.set-impl(`$changed$iv$iv$iv`, `$changed$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
         androidx.compose.runtime.Updater.reconcile-impl(`$changed$iv$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         androidx.compose.runtime.Updater.set-impl(`$changed$iv$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetModifier());
         val `$this$Layout_u24lambda_u240$iv$iv`: Int = 14 and `factory$iv$iv$iv` shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         val `$composer$iv`: Int = 6 or 112 and 384 shr 6;
         val `$changedx`: RowScope = RowScopeInstance.INSTANCE as RowScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1712619344, "C431@18629L349,438@19003L36,439@19064L229:AmbientMode.kt#31dvcs");
         var `$this$AmbientScreen_u24lambda_u240_u2425_u240_u244`: Modifier = SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, var279);
         val var45: androidx.compose.ui.Alignment.Horizontal = Alignment.Companion.getStart();
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         var `measurePolicy$ivx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
            Arrangement.INSTANCE.getTop(), var45, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
         );
         var `value$iv`: Int = 112 and 384 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         var `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         var `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         var `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, `$this$AmbientScreen_u24lambda_u240_u2425_u240_u244`);
         var `factory$iv$iv$ivx`: Function0 = ComposeUiNode.Companion.getConstructor();
         var `$changed$iv$iv$ivx`: Int = 6 or 896 and `value$iv` shl 6;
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

         var `$this$Layout_u24lambda_u240$iv$ivx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
         var `$changed$iv`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         var `$changedxx`: Int = 6 or 112 and 384 shr 6;
         val `$this$AmbientScreen_u24lambda_u240_u2425_u240_u242_u241`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 2132059266, "C432@18732L12:AmbientMode.kt#31dvcs");
         AmbientScreen$lambda$0$25$0$CoverBlock(`$song`, `$motion`, var279, u, `$composer`, 0);
         if (var103 != null) {
            `$composer`.startReplaceGroup(2132117886);
            ComposerKt.sourceInformation(`$composer`, "434@18827L37,435@18897L25");
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl(22.0F * u)), `$composer`, 0);
            AmbientScreen$lambda$0$25$0$TitleBlock(`$song`, u, `$skin`, false, `$composer`, 6);
            `$composer`.endReplaceGroup();
         } else {
            `$composer`.startReplaceGroup(2132270685);
            `$composer`.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl(64.0F * u)), `$composer`, 0);
         `$this$AmbientScreen_u24lambda_u240_u2425_u240_u244` = SizeKt.fillMaxHeight$default(
            RowScope.weight$default(`$changedx`, Modifier.Companion as Modifier, 1.0F, false, 2, null), 0.0F, 1, null
         );
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         `measurePolicy$ivx` = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
         `value$iv` = 112 and 0 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         `compositeKeyHash$iv$ivx` = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         `localMap$iv$ivx` = `$composer`.getCurrentCompositionLocalMap();
         `materialized$iv$ivx` = ComposedModifierKt.materializeModifier(`$composer`, `$this$AmbientScreen_u24lambda_u240_u2425_u240_u244`);
         `factory$iv$iv$ivx` = ComposeUiNode.Companion.getConstructor();
         `$changed$iv$iv$ivx` = 6 or 896 and `value$iv` shl 6;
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

         `$this$Layout_u24lambda_u240$iv$ivx` = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
         `$changed$iv` = 14 and `$changed$iv$iv$ivx` shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         `$changedxx` = 6 or 112 and 0 shr 6;
         val var271: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1958821226, "C:AmbientMode.kt#31dvcs");
         if (var103 != null) {
            `$composer`.startReplaceGroup(-352453675);
            ComposerKt.sourceInformation(`$composer`, "440@19155L32");
            AmbientLyrics(`$player`, var103, u, `$composer`, PlayerController.$stable or LyricsState.Synced.$stable shl 3);
            `$composer`.endReplaceGroup();
         } else {
            `$composer`.startReplaceGroup(-352452417);
            ComposerKt.sourceInformation(`$composer`, "440@19193L74");
            val var277: Modifier = var271.align(Modifier.Companion as Modifier, Alignment.Companion.getCenterStart());
            ComposerKt.sourceInformationMarkerStart(
               `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
            );
            val `measurePolicy$ivxx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
               Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
            );
            val `$changed$iv$ivx`: Int = 112 and 0 shl 3;
            ComposerKt.sourceInformationMarkerStart(
               `$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh"
            );
            val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
            val `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
            val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var277);
            val `factory$iv$iv$ivxx`: Function0 = ComposeUiNode.Companion.getConstructor();
            val `$changed$iv$iv$ivxx`: Int = 6 or 896 and `$changed$iv$ivx` shl 6;
            ComposerKt.sourceInformationMarkerStart(
               `$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp"
            );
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
            androidx.compose.runtime.Updater.set-impl(
               `$this$Layout_u24lambda_u240$iv$ivxx`, `measurePolicy$ivxx`, ComposeUiNode.Companion.getSetMeasurePolicy()
            );
            androidx.compose.runtime.Updater.set-impl(
               `$this$Layout_u24lambda_u240$iv$ivxx`, `localMap$iv$ivxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            androidx.compose.runtime.Updater.set-impl(
               `$this$Layout_u24lambda_u240$iv$ivxx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
            val `$changed$ivx`: Int = 14 and `$changed$iv$iv$ivxx` shr 6;
            ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            val `$changedxxx`: Int = 6 or 112 and 0 shr 6;
            val `$this$AmbientScreen_u24lambda_u240_u2425_u240_u241_u241_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
            ComposerKt.sourceInformationMarkerStart(`$composer`, 1114036848, "C440@19241L24:AmbientMode.kt#31dvcs");
            AmbientScreen$lambda$0$25$0$TitleBlock(`$song`, u, `$skin`, true, `$composer`, 6);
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
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-139344088);
         ComposerKt.sourceInformation(`$composer`, "444@19361L696");
         val var113: Modifier = PaddingKt.padding-qDBjuR0(
            SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null),
            Dp.constructor-impl(40.0F * u),
            Dp.constructor-impl(56.0F * u),
            Dp.constructor-impl(40.0F * u),
            Dp.constructor-impl(96.0F * u)
         );
         val var132: androidx.compose.ui.Alignment.Horizontal = Alignment.Companion.getCenterHorizontally();
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         val `measurePolicy$ivxxx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
            Arrangement.INSTANCE.getTop(), var132, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
         );
         val var177: Int = 112 and 384 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$ivxxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$ivxxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivxxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var113);
         val var185: Function0 = ComposeUiNode.Companion.getConstructor();
         val var187: Int = 6 or 896 and var177 shl 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
         if (`$composer`.getApplier() !is Applier) {
            ComposablesKt.invalidApplier();
         }

         `$composer`.startReusableNode();
         if (`$composer`.getInserting()) {
            `$composer`.createNode(var185);
         } else {
            `$composer`.useNode();
         }

         val `$this$Layout_u24lambda_u240$iv$ivxx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `measurePolicy$ivxxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$ivxx`, `localMap$iv$ivxxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$ivxx`, `compositeKeyHash$iv$ivxxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `materialized$iv$ivxxx`, ComposeUiNode.Companion.getSetModifier());
         val var194: Int = 14 and var187 shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         val var198: Int = 6 or 112 and 384 shr 6;
         val var199: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -518147758, "C448@19634L12,449@19671L37:AmbientMode.kt#31dvcs");
         AmbientScreen$lambda$0$25$0$CoverBlock(`$song`, `$motion`, var279, u, `$composer`, 0);
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl(20.0F * u)), `$composer`, 0);
         if (var103 != null) {
            `$composer`.startReplaceGroup(-518038050);
            ComposerKt.sourceInformation(`$composer`, "451@19783L76");
            val var205: Modifier = SizeKt.fillMaxWidth$default(
               ColumnScope.weight$default(var199, Modifier.Companion as Modifier, 1.0F, false, 2, null), 0.0F, 1, null
            );
            ComposerKt.sourceInformationMarkerStart(
               `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            val `measurePolicy$ivxxxx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            val var232: Int = 112 and 0 shl 3;
            ComposerKt.sourceInformationMarkerStart(
               `$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh"
            );
            val `compositeKeyHash$iv$ivxxxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
            val `localMap$iv$ivxxxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
            val `materialized$iv$ivxxxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var205);
            val var248: Function0 = ComposeUiNode.Companion.getConstructor();
            val var251: Int = 6 or 896 and var232 shl 6;
            ComposerKt.sourceInformationMarkerStart(
               `$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp"
            );
            if (`$composer`.getApplier() !is Applier) {
               ComposablesKt.invalidApplier();
            }

            `$composer`.startReusableNode();
            if (`$composer`.getInserting()) {
               `$composer`.createNode(var248);
            } else {
               `$composer`.useNode();
            }

            val `$this$Layout_u24lambda_u240$iv$ivxxx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
            androidx.compose.runtime.Updater.set-impl(
               `$this$Layout_u24lambda_u240$iv$ivxxx`, `measurePolicy$ivxxxx`, ComposeUiNode.Companion.getSetMeasurePolicy()
            );
            androidx.compose.runtime.Updater.set-impl(
               `$this$Layout_u24lambda_u240$iv$ivxxx`, `localMap$iv$ivxxxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            androidx.compose.runtime.Updater.set-impl(
               `$this$Layout_u24lambda_u240$iv$ivxxx`, `compositeKeyHash$iv$ivxxxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            androidx.compose.runtime.Updater.reconcile-impl(
               `$this$Layout_u24lambda_u240$iv$ivxxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
            );
            androidx.compose.runtime.Updater.set-impl(
               `$this$Layout_u24lambda_u240$iv$ivxxx`, `materialized$iv$ivxxxx`, ComposeUiNode.Companion.getSetModifier()
            );
            val var263: Int = 14 and var251 shr 6;
            ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            val var269: Int = 6 or 112 and 0 shr 6;
            val var272: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
            ComposerKt.sourceInformationMarkerStart(`$composer`, 163436164, "C451@19825L32:AmbientMode.kt#31dvcs");
            AmbientLyrics(`$player`, var103, u, `$composer`, PlayerController.$stable or LyricsState.Synced.$stable shl 3);
            ComposerKt.sourceInformationMarkerEnd(`$composer`);
            ComposerKt.sourceInformationMarkerEnd(`$composer`);
            `$composer`.endNode();
            ComposerKt.sourceInformationMarkerEnd(`$composer`);
            ComposerKt.sourceInformationMarkerEnd(`$composer`);
            ComposerKt.sourceInformationMarkerEnd(`$composer`);
            `$composer`.endReplaceGroup();
         } else {
            `$composer`.startReplaceGroup(-517900782);
            ComposerKt.sourceInformation(`$composer`, "453@19921L88");
            val var225: androidx.compose.ui.Alignment.Horizontal = Alignment.Companion.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(
               `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
            );
            val var206: Modifier = Modifier.Companion as Modifier;
            val `measurePolicy$ivxxxxx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
               Arrangement.INSTANCE.getTop(), var225, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
            );
            val var233: Int = 112 and 384 shl 3;
            ComposerKt.sourceInformationMarkerStart(
               `$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh"
            );
            val `compositeKeyHash$iv$ivxxxxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
            val `localMap$iv$ivxxxxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
            val `materialized$iv$ivxxxxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var206);
            val var249: Function0 = ComposeUiNode.Companion.getConstructor();
            val var252: Int = 6 or 896 and var233 shl 6;
            ComposerKt.sourceInformationMarkerStart(
               `$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp"
            );
            if (`$composer`.getApplier() !is Applier) {
               ComposablesKt.invalidApplier();
            }

            `$composer`.startReusableNode();
            if (`$composer`.getInserting()) {
               `$composer`.createNode(var249);
            } else {
               `$composer`.useNode();
            }

            val `$this$Layout_u24lambda_u240$iv$ivxxx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
            androidx.compose.runtime.Updater.set-impl(
               `$this$Layout_u24lambda_u240$iv$ivxxx`, `measurePolicy$ivxxxxx`, ComposeUiNode.Companion.getSetMeasurePolicy()
            );
            androidx.compose.runtime.Updater.set-impl(
               `$this$Layout_u24lambda_u240$iv$ivxxx`, `localMap$iv$ivxxxxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            androidx.compose.runtime.Updater.set-impl(
               `$this$Layout_u24lambda_u240$iv$ivxxx`, `compositeKeyHash$iv$ivxxxxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            androidx.compose.runtime.Updater.reconcile-impl(
               `$this$Layout_u24lambda_u240$iv$ivxxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
            );
            androidx.compose.runtime.Updater.set-impl(
               `$this$Layout_u24lambda_u240$iv$ivxxx`, `materialized$iv$ivxxxxx`, ComposeUiNode.Companion.getSetModifier()
            );
            val var264: Int = 14 and var252 shr 6;
            ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            val var270: Int = 6 or 112 and 384 shr 6;
            val var273: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
            ComposerKt.sourceInformationMarkerStart(`$composer`, 1175109092, "C453@19982L25:AmbientMode.kt#31dvcs");
            AmbientScreen$lambda$0$25$0$TitleBlock(`$song`, u, `$skin`, false, `$composer`, 6);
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
         `$composer`.endReplaceGroup();
      }

      TextKt.Text-Nvy7gAk(
         `$clock`.getValue() as java.lang.String,
         PaddingKt.padding-qDBjuR0$default(
            `$this$BoxWithConstraints`.align(Modifier.Companion as Modifier, Alignment.Companion.getBottomStart()),
            Dp.constructor-impl(28.0F * u),
            0.0F,
            0.0F,
            Dp.constructor-impl(30.0F * u),
            6,
            null
         ),
         Color.copy-wmQWz5c$default(`$skin`.getText-0d7_KjU(), 0.55F, 0.0F, 0.0F, 0.0F, 14, null),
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
            T.INSTANCE.getTitle(),
            0L,
            TextUnitKt.getSp(20.0F * u),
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
            0L,
            null,
            null,
            null,
            0,
            0,
            null,
            16777213,
            null
         ),
         `$composer`,
         0,
         0,
         131064
      );
      val var115: Long = RangesKt.coerceAtLeast(`$player`.getDurationMs(), 1L);
      val var286: Modifier = SizeKt.height-3ABfNKs(
         SizeKt.fillMaxWidth$default(`$this$BoxWithConstraints`.align(Modifier.Companion as Modifier, Alignment.Companion.getBottomCenter()), 0.0F, 1, null),
         Dp.constructor-impl((float)18)
      );
      var var291: java.lang.Long = var115;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 688290084, "CC(remember):AmbientMode.kt#9igjgp");
      val var158: Boolean = `$composer`.changedInstance(`$player`) or `$composer`.changed(var115);
      val var173: Any = `$composer`.rememberedValue();
      val var10002: Any;
      if (!var158 && var173 != Composer.Companion.getEmpty()) {
         var10002 = var173;
      } else {
         val var102: PointerInputEventHandler = new PointerInputEventHandler(`$player`, var115) {
            {
               this.$player = `$player`;
               this.$duration = `$duration`;
            }

            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> $completion) {
               val var10000: Any = TapGestureDetectorKt.detectTapGestures$default(
                  `$this$invoke`, null, null, null, <unrepresentable>::invoke$lambda$0, `$completion`, 7, null
               );
               return if (var10000 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var10000 else Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$0(PlayerController $player, PointerInputScope $this_pointerInput, long $duration, Offset at) {
               `$player`.seek(
                  RangesKt.coerceIn(
                     (long)(
                        java.lang.Float.intBitsToFloat((int)(at.unbox-impl() shr 32))
                           / (float)((int)(`$this_pointerInput`.getSize-YbymL2g() shr 32))
                           * (float)`$duration`
                     ),
                     0L,
                     `$duration`
                  )
               );
               return Unit.INSTANCE;
            }
         };
         `$composer`.updateRememberedValue(var102);
         var10002 = var102;
      }

      val var135: PointerInputEventHandler = var10002 as PointerInputEventHandler;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var136: Modifier = SuspendingPointerInputFilterKt.pointerInput(var286, var291, var135);
      val var146: Alignment = Alignment.Companion.getBottomCenter();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$ivxxxxxx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var146, false);
      val var180: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxxxxxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxxxxxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var136);
      val var188: Function0 = ComposeUiNode.Companion.getConstructor();
      val var191: Int = 6 or 896 and var180 shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(var188);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$ivxx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `measurePolicy$ivxxxxxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxx`, `localMap$iv$ivxxxxxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxx`, `compositeKeyHash$iv$ivxxxxxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetModifier());
      val var197: Int = 14 and var191 shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val var200: Int = 6 or 112 and 48 shr 6;
      val var207: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -549778582, "C477@21159L257,476@21082L357:AmbientMode.kt#31dvcs");
      val var288: Modifier = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)3));
      ComposerKt.sourceInformationMarkerStart(`$composer`, -2095942411, "CC(remember):AmbientMode.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changed(`$pos`) or `$composer`.changed(var115);
      val `it$ivx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var291 = (java.lang.Long)`it$ivx`;
      } else {
         val var292: Function1 = AmbientModeKt::AmbientScreen$lambda$0$25$0$4$0$0;
         `$composer`.updateRememberedValue(var292);
         var291 = var292;
      }

      val var213: Function1 = var291 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      BoxKt.Box(DrawModifierKt.drawBehind(var288, var213), `$composer`, 0);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Reveal(
         AmbientScreen$lambda$0$15(`$controls$delegate`),
         PaddingKt.padding-qDBjuR0$default(
            `$this$BoxWithConstraints`.align(Modifier.Companion as Modifier, Alignment.Companion.getBottomCenter()),
            0.0F,
            0.0F,
            0.0F,
            Dp.constructor-impl(28.0F * u),
            7,
            null
         ),
         EnterExitTransitionKt.fadeIn$default(
            (if (`$motion`) AnimationSpecKt.tween$default(220, 0, null, 6, null) else AnimationSpecKt.tween$default(0, 0, null, 6, null)) as FiniteAnimationSpec,
            0.0F,
            2,
            null
         ),
         EnterExitTransitionKt.fadeOut$default(
            (if (`$motion`) AnimationSpecKt.tween$default(400, 0, null, 6, null) else AnimationSpecKt.tween$default(0, 0, null, 6, null)) as FiniteAnimationSpec,
            0.0F,
            2,
            null
         ),
         ComposableLambdaKt.rememberComposableLambda(1509092796, true, AmbientModeKt::AmbientScreen$lambda$0$25$0$5, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         24576,
         0
      );
      WidgetsKt.Reveal(
         AmbientScreen$lambda$0$15(`$controls$delegate`),
         PaddingKt.padding-qDBjuR0$default(
            `$this$BoxWithConstraints`.align(Modifier.Companion as Modifier, Alignment.Companion.getTopStart()),
            Dp.constructor-impl(20.0F * u),
            Dp.constructor-impl(16.0F * u),
            0.0F,
            0.0F,
            12,
            null
         ),
         EnterExitTransitionKt.fadeIn$default(
            (if (`$motion`) AnimationSpecKt.tween$default(220, 0, null, 6, null) else AnimationSpecKt.tween$default(0, 0, null, 6, null)) as FiniteAnimationSpec,
            0.0F,
            2,
            null
         ),
         EnterExitTransitionKt.fadeOut$default(
            (if (`$motion`) AnimationSpecKt.tween$default(400, 0, null, 6, null) else AnimationSpecKt.tween$default(0, 0, null, 6, null)) as FiniteAnimationSpec,
            0.0F,
            2,
            null
         ),
         ComposableLambdaKt.rememberComposableLambda(-2014242331, true, AmbientModeKt::AmbientScreen$lambda$0$25$0$6, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         24576,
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
@FunctionKeyMeta(key = 159499062, startOffset = 11919, endOffset = 24201)
fun `AmbientScreen$lambda$0`(`$player`: PlayerController, `$host`: WindowHost, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(
      `$composer`,
      "C286@11950L7,288@12010L33,289@12065L40,293@12321L27,294@12369L35,295@12423L35,296@12490L365,296@12467L388,309@12925L35,310@12994L251,310@12969L276,320@13330L47,321@13417L153,321@13386L184,327@13602L45,327@13579L68,330@13743L33,331@13806L299,331@13785L320,342@14137L131,342@14114L154,349@14290L40,350@14360L170,350@14339L191,357@14550L28,362@14712L462,370@15341L1003,390@16392L39,390@16452L3,359@14627L9568:AmbientMode.kt#31dvcs"
   );
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(159499062, `$changed`, -1, "com.auralys.desktop.AmbientScreen.<anonymous> (AmbientMode.kt:286)");
      }

      val song: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val blend: Any = `$composer`.consume(song);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = blend as Skin;
      val var54: SongItem = `$player`.getCurrent();
      val raw: Color = CoverTintKt.rememberCoverRaw(if (var54 != null) var54.getThumbnail() else null, `$composer`, 0);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1340219362, "CC(remember):AmbientMode.kt#9igjgp");
      val `from$delegate`: Boolean = `$composer`.changed(raw);
      var drifting: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (!`from$delegate` && drifting != Composer.Companion.getEmpty()) {
         var10000 = drifting;
      } else {
         val `controls$delegate`: Any = AmbientMath.INSTANCE.field-Y2TPw74(raw);
         `$composer`.updateRememberedValue(`controls$delegate`);
         var10000 = `controls$delegate`;
      }

      val var56: AmbientField = var10000 as AmbientField;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var57: Boolean = MotionKt.animated();
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1340211183, "CC(remember):AmbientMode.kt#9igjgp");
      var `it$ivx`: Any = `$composer`.rememberedValue();
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val var85: Any = AnimatableKt.Animatable$default(1.0F, 0.0F, 2, null);
         `$composer`.updateRememberedValue(var85);
         var10000 = var85;
      } else {
         var10000 = `it$ivx`;
      }

      val var59: Animatable = var10000 as Animatable;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1340209639, "CC(remember):AmbientMode.kt#9igjgp");
      var `it$ivxx`: Any = `$composer`.rememberedValue();
      if (`it$ivxx` === Composer.Companion.getEmpty()) {
         val blank: Any = SnapshotStateKt.mutableStateOf$default(var56, null, 2, null);
         `$composer`.updateRememberedValue(blank);
         var10000 = blank;
      } else {
         var10000 = `it$ivxx`;
      }

      val var61: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1340207911, "CC(remember):AmbientMode.kt#9igjgp");
      var `it$ivxxx`: Any = `$composer`.rememberedValue();
      if (`it$ivxxx` === Composer.Companion.getEmpty()) {
         val `modifier$iv`: Any = SnapshotStateKt.mutableStateOf$default(var56, null, 2, null);
         `$composer`.updateRememberedValue(`modifier$iv`);
         var10000 = `modifier$iv`;
      } else {
         var10000 = `it$ivxxx`;
      }

      drifting = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = var56;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1340205437, "CC(remember):AmbientMode.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changed(var56) or `$composer`.changedInstance(var59) or `$composer`.changed(var57);
      `it$ivxxx` = `$composer`.rememberedValue();
      var var214: Any;
      if (!`invalid$ivx` && `it$ivxxx` != Composer.Companion.getEmpty()) {
         var214 = `it$ivxxx`;
      } else {
         var214 = (
            new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var56, var59, var57, (MutableState<AmbientField>)drifting, var61, null) {
               int label;

               {
                  super(2, `$completionx`);
                  this.$target = `$target`;
                  this.$blend = `$blend`;
                  this.$motion = `$motion`;
                  this.$to$delegate = `$to$delegate`;
                  this.$from$delegate = `$from$delegate`;
               }

               public final Object invokeSuspend(Object $result) {
                  val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure(`$result`);
                        if (AmbientModeKt.access$AmbientScreen$lambda$0$6(this.$to$delegate) === this.$target) {
                           return Unit.INSTANCE;
                        }

                        AmbientModeKt.access$AmbientScreen$lambda$0$4(
                           this.$from$delegate,
                           AmbientMath.INSTANCE
                              .mix(
                                 AmbientModeKt.access$AmbientScreen$lambda$0$3(this.$from$delegate),
                                 AmbientModeKt.access$AmbientScreen$lambda$0$6(this.$to$delegate),
                                 (this.$blend.getValue() as java.lang.Number).floatValue()
                              )
                        );
                        AmbientModeKt.access$AmbientScreen$lambda$0$7(this.$to$delegate, this.$target);
                        if (!this.$motion) {
                           val var4: Animatable = this.$blend;
                           val var6: java.lang.Float = Boxing.boxFloat(1.0F);
                           val var8: Continuation = this as Continuation;
                           this.label = 3;
                           if (var4.snapTo(var6, var8) === var2) {
                              return var2;
                           }

                           return Unit.INSTANCE;
                        }

                        val var10000: Animatable = this.$blend;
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
                     case 3:
                        ResultKt.throwOnFailure(`$result`);
                        return Unit.INSTANCE;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  val var3: Animatable = this.$blend;
                  val var5: java.lang.Float = Boxing.boxFloat(1.0F);
                  val var7: AnimationSpec = AnimationSpecKt.tween$default(700, 0, null, 6, null) as AnimationSpec;
                  val var10005: Continuation = this as Continuation;
                  this.label = 2;
                  return if (Animatable.animateTo$default(var3, var5, var7, null, null, var10005, 12, null) === var2) var2 else Unit.INSTANCE;
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (new <anonymous constructor>(this.$target, this.$blend, this.$motion, this.$to$delegate, this.$from$delegate, `$completion`)) as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }
            }
         ) as Function2;
         var10000 = var56;
         `$composer`.updateRememberedValue(var214);
         var214 = var214;
      }

      drifting = var214 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, (Function2)drifting, `$composer`, 0);
      val var66: Boolean = var57 && Quality.INSTANCE.getEndless();
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1340191847, "CC(remember):AmbientMode.kt#9igjgp");
      var `it$ivxxxx`: Any = `$composer`.rememberedValue();
      if (`it$ivxxxx` === Composer.Companion.getEmpty()) {
         val var132: Any = SnapshotLongStateKt.mutableLongStateOf(0L);
         `$composer`.updateRememberedValue(var132);
         var10000 = var132;
      } else {
         var10000 = `it$ivxxxx`;
      }

      `it$ivx` = var10000 as MutableLongState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = var66;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1340189423, "CC(remember):AmbientMode.kt#9igjgp");
      val `invalid$ivxx`: Boolean = `$composer`.changed(var66);
      `it$ivxxxx` = `$composer`.rememberedValue();
      if (!`invalid$ivxx` && `it$ivxxxx` != Composer.Companion.getEmpty()) {
         var214 = `it$ivxxxx`;
      } else {
         var214 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var66, (MutableLongState)`it$ivx`, null) {
            int label;

            {
               super(2, `$completionx`);
               this.$drifting = `$drifting`;
               this.$drift = `$drift`;
            }

            // $VF: Irreducible bytecode was duplicated to produce valid code
            public final Object invokeSuspend(Object $result) {
               val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     if (!this.$drifting) {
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
                  if (!WindowActivity.INSTANCE.getMinimized()) {
                     this.$drift.setLongValue(AmbientModeKt.nowMs());
                  }

                  var10000 = if (WindowActivity.INSTANCE.getMinimized()) 1000L else 50L;
                  var10001 = this as Continuation;
                  this.label = 1;
               } while (DelayKt.delay(var10000, var10001) != var2);

               return var2;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$drifting, this.$drift, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function2;
         `$composer`.updateRememberedValue(var214);
         var214 = var214;
      }

      `it$ivx` = var214 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, (Function2)`it$ivx`, `$composer`, 0);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1340178875, "CC(remember):AmbientMode.kt#9igjgp");
      var `it$ivxxxxx`: Any = `$composer`.rememberedValue();
      if (`it$ivxxxxx` === Composer.Companion.getEmpty()) {
         val var144: Any = new AwakeKeeper(AmbientMode.INSTANCE.getAwakeLock());
         `$composer`.updateRememberedValue(var144);
         var10000 = var144;
      } else {
         var10000 = `it$ivxxxxx`;
      }

      `it$ivxx` = var10000 as AwakeKeeper;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = `$player`.getPlaying();
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1340175985, "CC(remember):AmbientMode.kt#9igjgp");
      var `invalid$ivxxx`: Boolean = `$composer`.changedInstance(`it$ivxx`) or `$composer`.changedInstance(`$player`);
      `it$ivxxxxx` = `$composer`.rememberedValue();
      if (!`invalid$ivxxx` && `it$ivxxxxx` != Composer.Companion.getEmpty()) {
         var214 = `it$ivxxxxx`;
      } else {
         var214 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>((AwakeKeeper)`it$ivxx`, `$player`, null) {
            int label;

            {
               super(2, `$completionx`);
               this.$keeper = `$keeper`;
               this.$player = `$player`;
            }

            // $VF: Irreducible bytecode was duplicated to produce valid code
            public final Object invokeSuspend(Object $result) {
               val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     break;
                  case 1:
                     ResultKt.throwOnFailure(`$result`);
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               val var10001: Continuation;
               do {
                  this.$keeper.update(!WindowActivity.INSTANCE.getMinimized(), this.$player.getPlaying());
                  var10001 = this as Continuation;
                  this.label = 1;
               } while (DelayKt.delay(2000L, var10001) != var2);

               return var2;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$keeper, this.$player, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function2;
         `$composer`.updateRememberedValue(var214);
         var214 = var214;
      }

      val var82: Function2 = var214 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, var82, `$composer`, 0);
      var10000 = Unit.INSTANCE;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1340170173, "CC(remember):AmbientMode.kt#9igjgp");
      `invalid$ivxxx` = `$composer`.changedInstance(`it$ivxx`);
      `it$ivxxxxx` = `$composer`.rememberedValue();
      if (!`invalid$ivxxx` && `it$ivxxxxx` != Composer.Companion.getEmpty()) {
         var214 = `it$ivxxxxx`;
      } else {
         var214 = AmbientModeKt::AmbientScreen$lambda$0$13$0;
         `$composer`.updateRememberedValue(var214);
         var214 = var214;
      }

      `it$ivxx` = var214 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.DisposableEffect(var10000, (Function1)`it$ivxx`, `$composer`, 6);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1340165673, "CC(remember):AmbientMode.kt#9igjgp");
      var `it$ivxxxxxx`: Any = `$composer`.rememberedValue();
      if (`it$ivxxxxxx` === Composer.Companion.getEmpty()) {
         val var159: Any = SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
         `$composer`.updateRememberedValue(var159);
         var10000 = var159;
      } else {
         var10000 = `it$ivxxxxxx`;
      }

      `it$ivxxx` = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = Unit.INSTANCE;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1340163391, "CC(remember):AmbientMode.kt#9igjgp");
      `it$ivxxxxxx` = `$composer`.rememberedValue();
      if (`it$ivxxxxxx` === Composer.Companion.getEmpty()) {
         var214 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>((MutableState<java.lang.Boolean>)`it$ivxxx`, null) {
            int label;

            {
               super(2, `$completionx`);
               this.$controls$delegate = `$controls$delegate`;
            }

            // $VF: Irreducible bytecode was duplicated to produce valid code
            public final Object invokeSuspend(Object $result) {
               val var3: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     AmbientMode.INSTANCE.poke();
                     val var10001: Continuation = this as Continuation;
                     this.label = 1;
                     if (DelayKt.delay(250L, var10001) === var3) {
                        return var3;
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure(`$result`);
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               val var4: Continuation;
               do {
                  val v: Boolean = AmbientMode.INSTANCE.getIdle().visible(AmbientModeKt.nowMs());
                  if (v != AmbientModeKt.access$AmbientScreen$lambda$0$15(this.$controls$delegate)) {
                     AmbientModeKt.access$AmbientScreen$lambda$0$16(this.$controls$delegate, v);
                     AmbientMode.INSTANCE.setChrome(v);
                  }

                  var4 = this as Continuation;
                  this.label = 1;
               } while (DelayKt.delay(250L, var4) != var3);

               return var3;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$controls$delegate, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function2;
         `$composer`.updateRememberedValue(var214);
         var214 = var214;
      } else {
         var214 = `it$ivxxxxxx`;
      }

      `it$ivxxx` = var214 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, (Function2)`it$ivxxx`, `$composer`, 6);
      var10000 = Unit.INSTANCE;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1340152967, "CC(remember):AmbientMode.kt#9igjgp");
      `it$ivxxxxxx` = `$composer`.rememberedValue();
      if (`it$ivxxxxxx` === Composer.Companion.getEmpty()) {
         var214 = AmbientModeKt::AmbientScreen$lambda$0$18$0;
         `$composer`.updateRememberedValue(var214);
         var214 = var214;
      } else {
         var214 = `it$ivxxxxxx`;
      }

      `it$ivxxx` = var214 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.DisposableEffect(var10000, (Function1)`it$ivxxx`, `$composer`, 54);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1340148162, "CC(remember):AmbientMode.kt#9igjgp");
      var `it$ivxxxxxxx`: Any = `$composer`.rememberedValue();
      if (`it$ivxxxxxxx` === Composer.Companion.getEmpty()) {
         val var170: Any = SnapshotStateKt.mutableStateOf$default(clockText(), null, 2, null);
         `$composer`.updateRememberedValue(var170);
         var10000 = var170;
      } else {
         var10000 = `it$ivxxxxxxx`;
      }

      val var102: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = Unit.INSTANCE;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1340145792, "CC(remember):AmbientMode.kt#9igjgp");
      `it$ivxxxxxxx` = `$composer`.rememberedValue();
      if (`it$ivxxxxxxx` === Composer.Companion.getEmpty()) {
         var214 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var102, null) {
            int label;

            {
               super(2, `$completionx`);
               this.$clock = `$clock`;
            }

            // $VF: Irreducible bytecode was duplicated to produce valid code
            public final Object invokeSuspend(Object $result) {
               val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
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
                  this.$clock.setValue(AmbientModeKt.access$clockText());
                  var10000 = 60000L - System.currentTimeMillis() % 60000L + 50L;
                  var10001 = this as Continuation;
                  this.label = 1;
               } while (DelayKt.delay(var10000, var10001) != var2);

               return var2;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$clock, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function2;
         `$composer`.updateRememberedValue(var214);
         var214 = var214;
      } else {
         var214 = `it$ivxxxxxxx`;
      }

      val var103: Function2 = var214 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, var103, `$composer`, 6);
      val var104: State = NowPlayingKt.rememberLivePosition(`$player`, `$composer`, PlayerController.$stable);
      `it$ivxxxx` = AmbientCursor.INSTANCE.getBlank();
      var10000 = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1340134236, "CC(remember):AmbientMode.kt#9igjgp");
      val `invalid$ivxxxx`: Boolean = `$composer`.changedInstance(var59) or `$composer`.changed(var66);
      var `it$ivxxxxxxxx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivxxxx` && `it$ivxxxxxxxx` != Composer.Companion.getEmpty()) {
         var214 = `it$ivxxxxxxxx`;
      } else {
         var214 = AmbientModeKt::AmbientScreen$lambda$0$21$0;
         `$composer`.updateRememberedValue(var214);
         var214 = var214;
      }

      `it$ivxxxxx` = var214 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = DrawModifierKt.drawBehind((Modifier)var10000, (Function1)`it$ivxxxxx`)
         .then(
            if (!AmbientScreen$lambda$0$15((MutableState<java.lang.Boolean>)`it$ivxxx`) && `it$ivxxxx` != null)
               PointerIconKt.pointerHoverIcon(Modifier.Companion as Modifier, (PointerIcon)`it$ivxxxx`, true)
               else
               Modifier.Companion as Modifier
         );
      var214 = Unit.INSTANCE;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1340113567, "CC(remember):AmbientMode.kt#9igjgp");
      `it$ivxxxxxxxx` = `$composer`.rememberedValue();
      var var10002: Any;
      if (`it$ivxxxxxxxx` === Composer.Companion.getEmpty()) {
         val var49: PointerInputEventHandler = new PointerInputEventHandler((MutableState<java.lang.Boolean>)`it$ivxxx`)// $VF: Couldn't be decompiled
// Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
// java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.modules.decompiler.stats.Statement.getVarDefinitions()" because "stat" is null
//   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.iterateClashingNames(VarDefinitionHelper.java:1468)
//   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.iterateClashingExprent(VarDefinitionHelper.java:1679)
//   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.iterateClashingNames(VarDefinitionHelper.java:1496)
//   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.iterateClashingNames(VarDefinitionHelper.java:1545)
//   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.remapClashingNames(VarDefinitionHelper.java:1458)
//   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarProcessor.rerunClashing(VarProcessor.java:99)
//   at org.jetbrains.java.decompiler.main.ClassWriter.invokeProcessors(ClassWriter.java:118)
//   at org.jetbrains.java.decompiler.main.ClassWriter.writeClass(ClassWriter.java:352)
//   at org.jetbrains.java.decompiler.modules.decompiler.exps.NewExprent.toJava(NewExprent.java:407)
;
         `$composer`.updateRememberedValue(var49);
         var10002 = var49;
      } else {
         var10002 = `it$ivxxxxxxxx`;
      }

      `it$ivxxxxx` = var10002 as PointerInputEventHandler;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = SuspendingPointerInputFilterKt.pointerInput((Modifier)var10000, var214, (PointerInputEventHandler)`it$ivxxxxx`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1340080899, "CC(remember):AmbientMode.kt#9igjgp");
      `it$ivxxxxxxxx` = `$composer`.rememberedValue();
      if (`it$ivxxxxxxxx` === Composer.Companion.getEmpty()) {
         var214 = InteractionSourceKt.MutableInteractionSource();
         `$composer`.updateRememberedValue(var214);
         var214 = var214;
      } else {
         var214 = `it$ivxxxxxxxx`;
      }

      `it$ivxxxxx` = var214 as MutableInteractionSource;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var214 = `it$ivxxxxx`;
      var10002 = null;
      var var10003: Boolean = false;
      var var10004: Any = null;
      var var10005: Any = null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1340079015, "CC(remember):AmbientMode.kt#9igjgp");
      `it$ivxxxxxxxx` = `$composer`.rememberedValue();
      val var10006: Any;
      if (`it$ivxxxxxxxx` === Composer.Companion.getEmpty()) {
         val var53: Function0 = AmbientModeKt::AmbientScreen$lambda$0$24$0;
         var214 = `it$ivxxxxx`;
         var10002 = null;
         var10003 = false;
         var10004 = null;
         var10005 = null;
         `$composer`.updateRememberedValue(var53);
         var10006 = var53;
      } else {
         var10006 = `it$ivxxxxxxxx`;
      }

      `it$ivxxxxx` = var10006 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `it$ivxxxxx` = ClickableKt.clickable-O2vRcR0$default(
         (Modifier)var10000,
         (MutableInteractionSource)var214,
         (Indication)var10002,
         var10003,
         (java.lang.String)var10004,
         (Role)var10005,
         (Function0)`it$ivxxxxx`,
         28,
         null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val var186: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, (Modifier)`it$ivxxxxx`);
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var186, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$AmbientScreen_u24lambda_u240_u2425`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 421036219, "C392@16524L7661,392@16481L7704:AmbientMode.kt#31dvcs");
      BoxWithConstraintsKt.BoxWithConstraints(
         SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         null,
         false,
         ComposableLambdaKt.rememberComposableLambda(-182523942, true, AmbientModeKt::AmbientScreen$lambda$0$25$0, `$composer`, 54) as Function3,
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
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `AmbientScreen$lambda$1`(`$player`: PlayerController, `$host`: WindowHost, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int): Unit {
   AmbientScreen(`$player`, `$host`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `AmbientLyrics$lambda$0$0`(`$lines`: java.util.List, `$pos`: State, `$player`: PlayerController): Int {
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

fun GraphicsLayerScope.`AmbientLyrics$lambda$2$0`(): Unit {
   `$this$graphicsLayer`.setCompositingStrategy-aDBOjCE(CompositingStrategy.Companion.getOffscreen--NrFUSI());
   return Unit.INSTANCE;
}

fun ContentDrawScope.`AmbientLyrics$lambda$3$0`(): Unit {
   `$this$drawWithContent`.drawContent();
   DrawScope.drawRect-AsUm42w$default(
      `$this$drawWithContent` as DrawScope,
      Companion.verticalGradient-8A-3gB4$default(
         Brush.Companion,
         new Pair[]{
            TuplesKt.to(0.0F, Color.box-impl(Color.Companion.getTransparent-0d7_KjU())),
            TuplesKt.to(0.12F, Color.box-impl(Color.Companion.getBlack-0d7_KjU())),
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

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -2029811995, startOffset = 25737, endOffset = 25769)
fun `AmbientLyrics$lambda$4$2$0$0`(`$top`: Float, `$this$item`: LazyItemScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C553@25739L28:AmbientMode.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -2029811995, `$changed`, -1, "com.auralys.desktop.AmbientLyrics.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AmbientMode.kt:553)"
         );
      }

      SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, `$top`), `$composer`, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `AmbientLyrics$lambda$4$2$0`(
   `$lines`: java.util.List,
   `$top`: Float,
   `$pos`: State,
   `$player`: PlayerController,
   `$settings`: Settings,
   `$style`: TextStyle,
   `$active$delegate`: State,
   `$this$LazyColumn`: LazyListScope
): Unit {
   LazyListScope.item$default(
      `$this$LazyColumn`,
      null,
      null,
      ComposableLambdaKt.composableLambdaInstance(-2029811995, true, AmbientModeKt::AmbientLyrics$lambda$4$2$0$0) as Function3,
      3,
      null
   );
   `$this$LazyColumn`.items(
      `$lines`.size(),
      null,
      new AmbientModeKt$AmbientLyrics$lambda$4$2$0$$inlined$itemsIndexed$default$2(`$lines`),
      ComposableLambdaKt.composableLambdaInstance(
         2039820996,
         true,
         new AmbientModeKt$AmbientLyrics$lambda$4$2$0$$inlined$itemsIndexed$default$3(
            `$lines`, `$lines`, `$pos`, `$player`, `$settings`, `$style`, `$active$delegate`
         )
      ) as Function4
   );
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1898315686, startOffset = 25341, endOffset = 26406)
fun `AmbientLyrics$lambda$4`(
   `$active$delegate`: State,
   `$state`: LazyListState,
   `$fade`: Modifier,
   `$lines`: java.util.List,
   `$pos`: State,
   `$player`: PlayerController,
   `$settings`: Settings,
   `$style`: TextStyle,
   `$this$BoxWithConstraints`: BoxWithConstraintsScope,
   `$composer`: Composer,
   `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C548@25417L7,549@25477L101,549@25454L124,552@25718L682,552@25587L813:AmbientMode.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(`$this$BoxWithConstraints`)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1898315686, `$dirty`, -1, "com.auralys.desktop.AmbientLyrics.<anonymous> (AmbientMode.kt:547)");
      }

      val top: Float = Dp.constructor-impl(`$this$BoxWithConstraints`.getMaxHeight-D9Ej5fM() * 0.34F);
      val var35: CompositionLocal = CompositionLocalsKt.getLocalDensity() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `invalid$iv`: Any = `$composer`.consume(var35);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var34: Int = (`invalid$iv` as Density).roundToPx-0680j_4(top);
      val var10000: Int = AmbientLyrics$lambda$1(`$active$delegate`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1079731007, "CC(remember):AmbientMode.kt#9igjgp");
      val var41: Boolean = `$composer`.changed(`$active$delegate`) or `$composer`.changed(`$state`) or `$composer`.changed(var34);
      `invalid$iv` = `$composer`.rememberedValue();
      var var53: Any;
      if (!var41 && `invalid$iv` != Composer.Companion.getEmpty()) {
         var53 = `invalid$iv`;
      } else {
         var53 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(`$state`, var34, `$active$delegate`, null) {
            int label;

            {
               super(2, `$completionx`);
               this.$state = `$state`;
               this.$topPx = `$topPx`;
               this.$active$delegate = `$active$delegate`;
            }

            public final Object invokeSuspend(Object $result) {
               val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     if (AmbientModeKt.access$AmbientLyrics$lambda$1(this.$active$delegate) >= 0) {
                        val var10000: LazyListState = this.$state;
                        val var10001: Int = AmbientModeKt.access$AmbientLyrics$lambda$1(this.$active$delegate) + 1;
                        val var10002: Int = -this.$topPx;
                        val var10003: Continuation = this as Continuation;
                        this.label = 1;
                        if (var10000.animateScrollToItem(var10001, var10002, var10003) === var2) {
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
               return (new <anonymous constructor>(this.$state, this.$topPx, this.$active$delegate, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function2;
         `$composer`.updateRememberedValue(var53);
         var53 = var53;
      }

      val var36: Function2 = var53 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, var36, `$composer`, 0);
      val var37: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion.then(`$fade`), 0.0F, 1, null);
      val var39: PaddingValues = PaddingKt.PaddingValues-a9UjIt4$default(
         0.0F, 0.0F, 0.0F, Dp.constructor-impl(`$this$BoxWithConstraints`.getMaxHeight-D9Ej5fM() * 0.6F), 7, null
      );
      var var52: Modifier = var37;
      var53 = `$state`;
      var var10002: PaddingValues = var39;
      var var10003: Boolean = false;
      var var10004: Any = null;
      var var10005: Any = null;
      var var10006: Any = null;
      var var10007: Boolean = false;
      var var10008: Any = null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1079739300, "CC(remember):AmbientMode.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changed(top) or `$composer`.changedInstance(`$lines`) or `$composer`.changed(`$pos`) or `$composer`.changedInstance(
         `$player`
      ) or `$composer`.changed(`$active$delegate`) or `$composer`.changedInstance(`$settings`) or `$composer`.changed(`$style`);
      val `it$ivx`: Any = `$composer`.rememberedValue();
      val var10009: Any;
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var10009 = `it$ivx`;
      } else {
         val var33: Function1 = AmbientModeKt::AmbientLyrics$lambda$4$2$0;
         var52 = var37;
         var53 = `$state`;
         var10002 = var39;
         var10003 = false;
         var10004 = null;
         var10005 = null;
         var10006 = null;
         var10007 = false;
         var10008 = null;
         `$composer`.updateRememberedValue(var33);
         var10009 = var33;
      }

      val var43: Function1 = var10009 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      LazyDslKt.LazyColumn(
         var52,
         (LazyListState)var53,
         var10002,
         var10003,
         (androidx.compose.foundation.layout.Arrangement.Vertical)var10004,
         (androidx.compose.ui.Alignment.Horizontal)var10005,
         (FlingBehavior)var10006,
         var10007,
         (OverscrollEffect)var10008,
         var43,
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

   return Unit.INSTANCE;
}

fun `AmbientLyrics$lambda$5`(`$player`: PlayerController, `$lyrics`: LyricsState.Synced, `$u`: Float, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   AmbientLyrics(`$player`, `$lyrics`, `$u`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -458028290, startOffset = 17173, endOffset = 17287)
fun `AmbientScreen$lambda$0$25$0$CoverBlock$0`(`$coverSize`: Float, `$u`: Float, url: java.lang.String, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "CN(url)402@17206L59:AmbientMode.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(url)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -458028290, `$dirty`, -1, "com.auralys.desktop.AmbientScreen.<anonymous>.<anonymous>.<anonymous>.CoverBlock.<anonymous> (AmbientMode.kt:402)"
         );
      }

      ComponentsKt.Cover-y0ezcJw(
         url, `$coverSize`, null, false, Dp.box-impl(Dp.constructor-impl(16.0F * `$u`)), true, `$composer`, 196608 or 14 and `$dirty`, 12
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

@JvmSynthetic
fun `access$AmbientScreen$lambda$0$6`(`$to$delegate`: MutableState): AmbientField {
   return AmbientScreen$lambda$0$6(`$to$delegate`);
}

@JvmSynthetic
fun `access$AmbientScreen$lambda$0$4`(`$from$delegate`: MutableState, var1: AmbientField) {
   AmbientScreen$lambda$0$4(`$from$delegate`, var1);
}

@JvmSynthetic
fun `access$AmbientScreen$lambda$0$3`(`$from$delegate`: MutableState): AmbientField {
   return AmbientScreen$lambda$0$3(`$from$delegate`);
}

@JvmSynthetic
fun `access$AmbientScreen$lambda$0$7`(`$to$delegate`: MutableState, var1: AmbientField) {
   AmbientScreen$lambda$0$7(`$to$delegate`, var1);
}

@JvmSynthetic
fun `access$AmbientScreen$lambda$0$15`(`$controls$delegate`: MutableState): Boolean {
   return AmbientScreen$lambda$0$15(`$controls$delegate`);
}

@JvmSynthetic
fun `access$AmbientScreen$lambda$0$16`(`$controls$delegate`: MutableState, var1: Boolean) {
   AmbientScreen$lambda$0$16(`$controls$delegate`, var1);
}

@JvmSynthetic
fun `access$clockText`(): java.lang.String {
   return clockText();
}

@JvmSynthetic
fun `access$AmbientLyrics$lambda$1`(`$active$delegate`: State): Int {
   return AmbientLyrics$lambda$1(`$active$delegate`);
}
