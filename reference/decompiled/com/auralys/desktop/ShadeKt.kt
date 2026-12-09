
package com.auralys.desktop

import androidx.compose.foundation.layout.SizeKt
import androidx.compose.foundation.layout.SpacerKt
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.CompositionLocal
import androidx.compose.runtime.EffectsKt
import androidx.compose.runtime.MonotonicFrameClockKt
import androidx.compose.runtime.MutableFloatState
import androidx.compose.runtime.MutableLongState
import androidx.compose.runtime.PrimitiveSnapshotStateKt
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.ClipKt
import androidx.compose.ui.draw.DrawModifierKt
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.LayoutCoordinatesKt
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt
import androidx.compose.ui.platform.CompositionLocalsKt
import androidx.compose.ui.platform.WindowInfo
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.coroutines.CoroutineScope

@Composable
@FunctionKeyMeta(key = 949540581, startOffset = 14170, endOffset = 14951)
public fun Modifier.occludingShade(base: Color): Modifier {
   ComposerKt.sourceInformationMarkerStart(
      `$composer`, 949540581, "C(occludingShade)N(base:c#ui.graphics.Color)311@14237L36,312@14313L7,314@14398L44,316@14487L462:Shade.kt#31dvcs"
   );
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventStart(949540581, `$changed`, -1, "com.auralys.desktop.occludingShade (Shade.kt:310)");
   }

   ComposerKt.sourceInformationMarkerStart(`$composer`, 1975433769, "CC(remember):Shade.kt#9igjgp");
   val `invalid$iv`: Any = `$composer`.rememberedValue();
   var var10000: Any;
   if (`invalid$iv` === Composer.Companion.getEmpty()) {
      val var30: Any = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0F);
      `$composer`.updateRememberedValue(var30);
      var10000 = var30;
   } else {
      var10000 = `invalid$iv`;
   }

   val windowHeight: MutableFloatState = var10000 as MutableFloatState;
   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   val `arg0$iv`: CompositionLocal = CompositionLocalsKt.getLocalWindowInfo() as CompositionLocal;
   ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
   val var27: Any = `$composer`.consume(`arg0$iv`);
   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   val var17: Float = (int)((var27 as WindowInfo).getContainerSize-YbymL2g() and 4294967295L);
   var10000 = `$this$occludingShade_u2dRPmYEkk`;
   ComposerKt.sourceInformationMarkerStart(`$composer`, 1975438929, "CC(remember):Shade.kt#9igjgp");
   var `it$ivx`: Any = `$composer`.rememberedValue();
   var var39: Any;
   if (`it$ivx` === Composer.Companion.getEmpty()) {
      var39 = ShadeKt::occludingShade_RPmYEkk$lambda$1$0;
      var10000 = `$this$occludingShade_u2dRPmYEkk`;
      `$composer`.updateRememberedValue(var39);
      var39 = var39;
   } else {
      var39 = `it$ivx`;
   }

   var var20: Function1 = var39 as Function1;
   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   var10000 = ClipKt.clipToBounds(OnGloballyPositionedModifierKt.onGloballyPositioned((Modifier)var10000, var20));
   ComposerKt.sourceInformationMarkerStart(`$composer`, 1975442195, "CC(remember):Shade.kt#9igjgp");
   val var26: Boolean = ((`$changed` and 112 xor 48) > 32 && `$composer`.changed(base) || (`$changed` and 48) == 32) or `$composer`.changed(var17);
   `it$ivx` = `$composer`.rememberedValue();
   if (!var26 && `it$ivx` != Composer.Companion.getEmpty()) {
      var39 = `it$ivx`;
   } else {
      var39 = ShadeKt::occludingShade_RPmYEkk$lambda$2$0;
      `$composer`.updateRememberedValue(var39);
      var39 = var39;
   }

   var20 = var39 as Function1;
   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   val var19: Modifier = DrawModifierKt.drawBehind((Modifier)var10000, var20);
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventEnd();
   }

   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   return var19;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 738901477, startOffset = 15437, endOffset = 16743)
public fun ShadeWash(coverUrl: String?, modifier: Modifier = ...) {
   `$composer` = `$composer`.startRestartGroup(738901477);
   ComposerKt.sourceInformation(
      `$composer`,
      "C(ShadeWash)N(coverUrl,modifier)335@15528L7,337@15605L26,339@15681L87,344@15967L251,344@15935L283,352@16273L461,351@16223L518:Shade.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(coverUrl)) 4 else 2);
   }

   if ((var4 and 2) != 0) {
      `$dirty` |= 48;
   } else if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if ((var4 and 2) != 0) {
         modifier = Modifier.Companion as Modifier;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(738901477, `$dirty`, -1, "com.auralys.desktop.ShadeWash (Shade.kt:334)");
      }

      val level: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val animate: Any = `$composer`.consume(level);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = animate as Skin;
      val var27: ShadeLevel = ShadeLevel.Companion.parse(Store.INSTANCE.getSettings().getShade());
      val raw: Color = CoverTintKt.rememberCoverRaw(coverUrl, `$composer`, 14 and `$dirty`);
      val var28: Color = PageTint.INSTANCE.getCurrent-QN2ZGVo();
      val var30: Boolean = skin.getDark();
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1414723452, "CC(remember):Shade.kt#9igjgp");
      val tick: Boolean = `$composer`.changed(var27.ordinal()) or `$composer`.changed(var30) or `$composer`.changed(raw) or `$composer`.changed(var28);
      val `$this$cache$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (!tick && `$this$cache$iv` != Composer.Companion.getEmpty()) {
         var10000 = `$this$cache$iv`;
      } else {
         val `it$iv`: Any = ShadeMath.INSTANCE.target-Ij2XjQ8(var27, skin.getDark(), raw, var28);
         `$composer`.updateRememberedValue(`it$iv`);
         var10000 = `it$iv`;
      }

      val transition: ShadeTarget = var10000 as ShadeTarget;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var31: Boolean = MotionKt.animated() && !WindowActivity.INSTANCE.getMinimized();
      val var32: ShadeTransition = ShadeLive.INSTANCE.getTransition();
      val cache: ShadeBrushCache = ShadeLive.INSTANCE.getCache();
      val var33: MutableLongState = ShadeLive.INSTANCE.getTick();
      var10000 = transition;
      var var10001: java.lang.Boolean = var31;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1414732768, "CC(remember):Shade.kt#9igjgp");
      var `invalid$ivx`: Boolean = `$composer`.changedInstance(var32) or `$composer`.changed(transition) or `$composer`.changed(var31);
      var `it$ivx`: Any = `$composer`.rememberedValue();
      val var10002: Any;
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var10002 = `it$ivx`;
      } else {
         val var25: Function2 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var32, transition, var31, var33, null) {
            int label;

            {
               super(2, `$completionx`);
               this.$transition = `$transition`;
               this.$target = `$target`;
               this.$animate = `$animate`;
               this.$tick = `$tick`;
            }

            // $VF: Irreducible bytecode was duplicated to produce valid code
            public final Object invokeSuspend(Object $result) {
               label30: {
                  val var5: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure(`$result`);
                        ShadeTransition.retarget$default(this.$transition, System.nanoTime() / (long)1000000, this.$target, this.$animate, 0, 8, null);
                        if (!this.$animate) {
                           break label30;
                        }
                        break;
                     case 1:
                        ResultKt.throwOnFailure(`$result`);
                        break;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  val var10000: Function1;
                  val var10001: Continuation;
                  do {
                     if (this.$transition.settled(System.nanoTime() / (long)1000000)) {
                        break label30;
                     }

                     var10000 = <unrepresentable>::invokeSuspend$lambda$0;
                     var10001 = this as Continuation;
                     this.label = 1;
                  } while (MonotonicFrameClockKt.withFrameNanos(var10000, var10001) != var5);

                  return var5;
               }

               this.$tick.setLongValue(this.$tick.getLongValue() + 1L);
               return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$transition, this.$target, this.$animate, this.$tick, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }

            private static final Unit invokeSuspend$lambda$0(MutableLongState $tick, long it) {
               `$tick`.setLongValue(it);
               return Unit.INSTANCE;
            }
         }) as Function2;
         var10000 = transition;
         `$composer`.updateRememberedValue(var25);
         var10002 = var25;
      }

      val var34: Function2 = var10002 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, var10001, var34, `$composer`, 0);
      var10000 = SizeKt.fillMaxSize$default(modifier, 0.0F, 1, null);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1414742770, "CC(remember):Shade.kt#9igjgp");
      `invalid$ivx` = `$composer`.changedInstance(var32) or `$composer`.changedInstance(cache);
      `it$ivx` = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var10001 = (java.lang.Boolean)`it$ivx`;
      } else {
         val var47: Function1 = ShadeKt::ShadeWash$lambda$2$0;
         `$composer`.updateRememberedValue(var47);
         var10001 = var47;
      }

      val var35: Function1 = var10001 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SpacerKt.Spacer(DrawModifierKt.drawBehind((Modifier)var10000, var35), `$composer`, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var46: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var46 != null) {
      var46.updateScope(ShadeKt::ShadeWash$lambda$3);
   }
}

fun `occludingShade_RPmYEkk$lambda$1$0`(`$top`: MutableFloatState, it: LayoutCoordinates): Unit {
   `$top`.setFloatValue(java.lang.Float.intBitsToFloat((int)(LayoutCoordinatesKt.positionInWindow(it) and 4294967295L)));
   return Unit.INSTANCE;
}

fun `occludingShade_RPmYEkk$lambda$2$0`(`$base`: Long, `$windowHeight`: Float, `$top`: MutableFloatState, `$this$drawBehind`: DrawScope): Unit {
   DrawScope.drawRect-n-J9OG0$default(`$this$drawBehind`, `$base`, 0L, 0L, 0.0F, null, null, 0, 126, null);
   ShadeLive.INSTANCE.getTick().getLongValue();
   val v: ShadeValue = ShadeLive.INSTANCE.getTransition().current(AmbientModeKt.nowMs());
   if (v.getStrength() <= 0.004F) {
      return Unit.INSTANCE;
   } else {
      val reachPx: Float = `$windowHeight` * v.getReach();
      if (reachPx < 1.0F) {
         return Unit.INSTANCE;
      } else {
         label36: {
            val `$this$translate_u24default$iv`: DrawScope = `$this$drawBehind`;
            val `top$iv`: Float = -`$top`.getFloatValue();
            `$this$drawBehind`.getDrawContext().getTransform().translate(0.0F, `top$iv`);

            try {
               DrawScope.drawRect-AsUm42w$default(
                  `$this$translate_u24default$iv`,
                  ShadeLive.INSTANCE.getCache().get-ek8zF_U(v.getTint-0d7_KjU(), v.getStrength(), reachPx),
                  0L,
                  Size.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits(java.lang.Float.intBitsToFloat((int)(`$this$translate_u24default$iv`.getSize-NH-jbRc() shr 32))) shl 32 or (long)java.lang.Float.floatToRawIntBits(
                        Math.min(reachPx, `$windowHeight`)
                     ) and 4294967295L
                  ),
                  0.0F,
                  null,
                  null,
                  0,
                  122,
                  null
               );
            } catch (var30: java.lang.Throwable) {
               `$this$drawBehind`.getDrawContext().getTransform().translate(-0.0F, -`top$iv`);
            }

            `$this$drawBehind`.getDrawContext().getTransform().translate(-0.0F, -`top$iv`);
         }
      }
   }
}

fun `ShadeWash$lambda$2$0`(`$tick`: MutableLongState, `$transition`: ShadeTransition, `$cache`: ShadeBrushCache, `$this$drawBehind`: DrawScope): Unit {
   `$tick`.getLongValue();
   val v: ShadeValue = `$transition`.current(System.nanoTime() / (long)1000000);
   if (v.getStrength() <= 0.004F) {
      return Unit.INSTANCE;
   } else {
      val reachPx: Float = java.lang.Float.intBitsToFloat((int)(`$this$drawBehind`.getSize-NH-jbRc() and 4294967295L)) * v.getReach();
      if (reachPx < 1.0F) {
         return Unit.INSTANCE;
      } else {
         DrawScope.drawRect-AsUm42w$default(
            `$this$drawBehind`,
            `$cache`.get-ek8zF_U(v.getTint-0d7_KjU(), v.getStrength(), reachPx),
            0L,
            Size.constructor-impl(
               (long)java.lang.Float.floatToRawIntBits(java.lang.Float.intBitsToFloat((int)(`$this$drawBehind`.getSize-NH-jbRc() shr 32))) shl 32 or (long)java.lang.Float.floatToRawIntBits(
                  Math.min(reachPx, java.lang.Float.intBitsToFloat((int)(`$this$drawBehind`.getSize-NH-jbRc() and 4294967295L)))
               ) and 4294967295L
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
   }
}

fun `ShadeWash$lambda$3`(`$coverUrl`: java.lang.String, `$modifier`: Modifier, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int): Unit {
   ShadeWash(`$coverUrl`, `$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}
