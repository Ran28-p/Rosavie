
package com.auralys.desktop

import androidx.compose.animation.SingleValueAnimationKt
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.AnimationSpecKt
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.CompositionLocal
import androidx.compose.runtime.CompositionLocalKt
import androidx.compose.runtime.DisposableEffectResult
import androidx.compose.runtime.DisposableEffectScope
import androidx.compose.runtime.EffectsKt
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.State
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.DrawModifierKt
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush.Companion
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.Dp
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.coroutines.CoroutineScope

public final val LocalCoverTint: ProvidableCompositionLocal<Color?> = CompositionLocalKt.staticCompositionLocalOf(<unrepresentable>.INSTANCE)

@Composable
@FunctionKeyMeta(key = 115696856, startOffset = 9142, endOffset = 9401)
public fun PageTintEffect(cover: String?) {
   `$composer` = `$composer`.startRestartGroup(115696856);
   ComposerKt.sourceInformation(`$composer`, "C(PageTintEffect)N(cover)215@9194L24,216@9235L18,217@9313L86,217@9283L116:CoverTint.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(cover)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(115696856, `$dirty`, -1, "com.auralys.desktop.PageTintEffect (CoverTint.kt:214)");
      }

      val tint: Color = rememberCoverTint(cover, `$composer`, 14 and `$dirty`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -484468086, "CC(remember):CoverTint.kt#9igjgp");
      var `it$iv`: Any = `$composer`.rememberedValue();
      val var10000: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var23: Any = new Object();
         `$composer`.updateRememberedValue(var23);
         var10000 = var23;
      } else {
         var10000 = `it$iv`;
      }

      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var var25: Any = var10000;
      var var10001: Color = tint;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -484465522, "CC(remember):CoverTint.kt#9igjgp");
      val var19: Boolean = `$composer`.changedInstance(var10000) or `$composer`.changed(tint);
      `it$iv` = `$composer`.rememberedValue();
      val var10002: Any;
      if (!var19 && `it$iv` != Composer.Companion.getEmpty()) {
         var10002 = `it$iv`;
      } else {
         val var16: Function1 = CoverTintKt::PageTintEffect$lambda$1$0;
         var25 = var10000;
         var10001 = tint;
         `$composer`.updateRememberedValue(var16);
         var10002 = var16;
      }

      val var18: Function1 = var10002 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.DisposableEffect(var25, var10001, var18, `$composer`, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var26: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var26 != null) {
      var26.updateScope(CoverTintKt::PageTintEffect$lambda$2);
   }
}

@Composable
@FunctionKeyMeta(key = 528232887, startOffset = 9544, endOffset = 9798)
public fun rememberCoverTint(url: String?): Color? {
   ComposerKt.sourceInformationMarkerStart(`$composer`, 528232887, "C(rememberCoverTint)N(url)226@9606L81,227@9712L68,227@9692L88:CoverTint.kt#31dvcs");
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventStart(528232887, `$changed`, -1, "com.auralys.desktop.rememberCoverTint (CoverTint.kt:225)");
   }

   ComposerKt.sourceInformationMarkerStart(`$composer`, 825665544, "CC(remember):CoverTint.kt#9igjgp");
   var `invalid$iv`: Boolean = (`$changed` and 14 xor 6) > 4 && `$composer`.changed(url) || (`$changed` and 6) == 4;
   var `it$iv`: Any = `$composer`.rememberedValue();
   var var10000: Any;
   if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
      var10000 = `it$iv`;
   } else {
      val `value$iv`: Any = SnapshotStateKt.mutableStateOf$default(if (url != null) CoverTints.INSTANCE.peek-ijrfgN4(url) else null, null, 2, null);
      `$composer`.updateRememberedValue(`value$iv`);
      var10000 = `value$iv`;
   }

   val var4: MutableState = var10000 as MutableState;
   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   var10000 = url;
   ComposerKt.sourceInformationMarkerStart(`$composer`, 825668923, "CC(remember):CoverTint.kt#9igjgp");
   `invalid$iv` = `$composer`.changed(var4) or ((`$changed` and 14 xor 6) > 4 && `$composer`.changed(url) || (`$changed` and 6) == 4);
   `it$iv` = `$composer`.rememberedValue();
   var var22: Any;
   if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
      var22 = `it$iv`;
   } else {
      var22 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(url, var4, null) {
         Object L$0;
         int label;

         {
            super(2, `$completionx`);
            this.$url = `$url`;
            this.$tint$delegate = `$tint$delegate`;
         }

         public final Object invokeSuspend(Object $result) {
            var var4: MutableState;
            var var7: Color;
            label18: {
               val var3: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               var var2: MutableState;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     var4 = this.$tint$delegate;
                     if (this.$url == null) {
                        var7 = null;
                        break label18;
                     }

                     var2 = this.$tint$delegate;
                     val var5: CoverTints = CoverTints.INSTANCE;
                     val var10001: java.lang.String = this.$url;
                     val var10002: Continuation = this as Continuation;
                     this.L$0 = this.$tint$delegate;
                     this.label = 1;
                     var4 = (MutableState)var5.of-6MYuD4A(var10001, var10002);
                     if (var4 === var3) {
                        return var3;
                     }
                     break;
                  case 1:
                     var2 = this.L$0 as MutableState;
                     ResultKt.throwOnFailure(`$result`);
                     var4 = (MutableState)`$result`;
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var4 = var2;
               var7 = var4 as Color;
            }

            CoverTintKt.access$rememberCoverTint$lambda$2(var4, var7);
            return Unit.INSTANCE;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (new <anonymous constructor>(this.$url, this.$tint$delegate, `$completion`)) as Continuation<Unit>;
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }
      }) as Function2;
      var10000 = url;
      `$composer`.updateRememberedValue(var22);
      var22 = var22;
   }

   val var13: Function2 = var22 as Function2;
   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   EffectsKt.LaunchedEffect(var10000, var13, `$composer`, 14 and `$changed`);
   val var14: Color = rememberCoverTint$lambda$1(var4);
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventEnd();
   }

   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   return var14;
}

@Composable
@FunctionKeyMeta(key = 1435325282, startOffset = 10096, endOffset = 10383)
public fun rememberCoverRaw(url: String?): Color? {
   ComposerKt.sourceInformationMarkerStart(`$composer`, 1435325282, "C(rememberCoverRaw)N(url)239@10156L79,240@10260L106,240@10240L126:CoverTint.kt#31dvcs");
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventStart(1435325282, `$changed`, -1, "com.auralys.desktop.rememberCoverRaw (CoverTint.kt:238)");
   }

   ComposerKt.sourceInformationMarkerStart(`$composer`, 663095985, "CC(remember):CoverTint.kt#9igjgp");
   var `it$iv`: Any = `$composer`.rememberedValue();
   var var10000: Any;
   if (`it$iv` === Composer.Companion.getEmpty()) {
      val `value$iv`: Any = SnapshotStateKt.mutableStateOf$default(if (url != null) CoverTints.INSTANCE.peekRaw-ijrfgN4(url) else null, null, 2, null);
      `$composer`.updateRememberedValue(`value$iv`);
      var10000 = `value$iv`;
   } else {
      var10000 = `it$iv`;
   }

   val var4: MutableState = var10000 as MutableState;
   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   var10000 = url;
   ComposerKt.sourceInformationMarkerStart(`$composer`, 663099340, "CC(remember):CoverTint.kt#9igjgp");
   val var15: Boolean = (`$changed` and 14 xor 6) > 4 && `$composer`.changed(url) || (`$changed` and 6) == 4;
   `it$iv` = `$composer`.rememberedValue();
   var var22: Any;
   if (!var15 && `it$iv` != Composer.Companion.getEmpty()) {
      var22 = `it$iv`;
   } else {
      var22 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(url, var4, null) {
         Object L$0;
         int label;

         {
            super(2, `$completionx`);
            this.$url = `$url`;
            this.$raw$delegate = `$raw$delegate`;
         }

         public final Object invokeSuspend(Object $result) {
            var var4: MutableState;
            var var10001: Color;
            label23: {
               val var3: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               var var2: MutableState;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     var4 = this.$raw$delegate;
                     if (this.$url == null) {
                        var10001 = null;
                        break label23;
                     }

                     var10001 = CoverTints.INSTANCE.peekRaw-ijrfgN4(this.$url);
                     if (var10001 != null) {
                        break label23;
                     }

                     var2 = var4;
                     val var5: CoverTints = CoverTints.INSTANCE;
                     val var6: java.lang.String = this.$url;
                     val var10002: Continuation = this as Continuation;
                     this.L$0 = var4;
                     this.label = 1;
                     var4 = (MutableState)var5.rawOf-6MYuD4A(var6, var10002);
                     if (var4 === var3) {
                        return var3;
                     }
                     break;
                  case 1:
                     var2 = this.L$0 as MutableState;
                     ResultKt.throwOnFailure(`$result`);
                     var4 = (MutableState)`$result`;
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var4 = var2;
               var10001 = var4 as Color;
               if (var4 as Color == null) {
                  var10001 = CoverTintKt.access$rememberCoverRaw$lambda$1(this.$raw$delegate);
               }
            }

            CoverTintKt.access$rememberCoverRaw$lambda$2(var4, var10001);
            return Unit.INSTANCE;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (new <anonymous constructor>(this.$url, this.$raw$delegate, `$completion`)) as Continuation<Unit>;
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }
      }) as Function2;
      var10000 = url;
      `$composer`.updateRememberedValue(var22);
      var22 = var22;
   }

   val var13: Function2 = var22 as Function2;
   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   EffectsKt.LaunchedEffect(var10000, var13, `$composer`, 14 and `$changed`);
   val var14: Color = rememberCoverRaw$lambda$1(var4);
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventEnd();
   }

   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   return var14;
}

@Composable
@FunctionKeyMeta(key = -1988002981, startOffset = 10627, endOffset = 11134)
public fun Modifier.coverWash(tint: Color?, height: Dp = ..., strength: Float = ...): Modifier {
   ComposerKt.sourceInformationMarkerStart(
      `$composer`,
      -1988002981,
      "C(coverWash)N(tint:c#ui.graphics.Color,height:c#ui.unit.Dp,strength)252@10744L7,254@10899L62,255@10989L143:CoverTint.kt#31dvcs"
   );
   if ((var6 and 2) != 0) {
      height = Dp.constructor-impl((float)380);
   }

   if ((var6 and 4) != 0) {
      strength = 1.0F;
   }

   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventStart(-1988002981, `$changed`, -1, "com.auralys.desktop.coverWash (CoverTint.kt:251)");
   }

   val var22: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
   ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
   var var12: Any = `$composer`.consume(var22);
   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   val var24: State = SingleValueAnimationKt.animateColorAsState-euL9pac(
      Color.copy-wmQWz5c$default(
         if (tint != null) tint.unbox-impl() else Color.Companion.getTransparent-0d7_KjU(),
         if (tint == null) 0.0F else (if ((var12 as Skin).getDark()) 0.28F else 0.16F) * strength,
         0.0F,
         0.0F,
         0.0F,
         14,
         null
      ),
      AnimationSpecKt.tween$default(if (MotionKt.animated()) 700 else 0, 0, null, 6, null) as AnimationSpec,
      null,
      null,
      `$composer`,
      0,
      12
   );
   var var10000: Modifier = `$this$coverWash_u2dBeb8uqY`;
   ComposerKt.sourceInformationMarkerStart(`$composer`, 789593706, "CC(remember):CoverTint.kt#9igjgp");
   val `invalid$iv`: Boolean = `$composer`.changed(var24) or ((`$changed` and 896 xor 384) > 256 && `$composer`.changed(height) || (`$changed` and 384) == 256);
   val `it$iv`: Any = `$composer`.rememberedValue();
   var var27: Any;
   if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
      var27 = `it$iv`;
   } else {
      var27 = CoverTintKt::coverWash_Beb8uqY$lambda$1$0;
      var10000 = `$this$coverWash_u2dBeb8uqY`;
      `$composer`.updateRememberedValue(var27);
      var27 = var27;
   }

   var12 = var27 as Function1;
   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   val var25: Modifier = DrawModifierKt.drawBehind(var10000, (Function1)var12);
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventEnd();
   }

   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   return var25;
}

fun `rememberCoverTint$lambda$1`(`$tint$delegate`: MutableState<Color>): Color {
   return (`$tint$delegate` as State).getValue() as Color;
}

fun `rememberCoverTint$lambda$2`(`$tint$delegate`: MutableState<Color>, var1: Color) {
   `$tint$delegate`.setValue(var1);
}

fun `rememberCoverRaw$lambda$1`(`$raw$delegate`: MutableState<Color>): Color {
   return (`$raw$delegate` as State).getValue() as Color;
}

fun `rememberCoverRaw$lambda$2`(`$raw$delegate`: MutableState<Color>, var1: Color) {
   `$raw$delegate`.setValue(var1);
}

fun `coverWash_Beb8uqY$lambda$0`(`$color$delegate`: State<Color>): Long {
   return (`$color$delegate`.getValue() as Color).unbox-impl();
}

fun `PageTintEffect$lambda$1$0`(`$owner`: Any, `$tint`: Color, `$this$DisposableEffect`: DisposableEffectScope): DisposableEffectResult {
   PageTint.INSTANCE.put-0Yiz4hI(`$owner`, `$tint`);
   return new CoverTintKt$PageTintEffect$lambda$1$0$$inlined$onDispose$1(`$owner`);
}

fun `PageTintEffect$lambda$2`(`$cover`: java.lang.String, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   PageTintEffect(`$cover`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `coverWash_Beb8uqY$lambda$1$0`(`$height`: Float, `$color$delegate`: State, `$this$drawBehind`: DrawScope): Unit {
   if (Color.getAlpha-impl(coverWash_Beb8uqY$lambda$0(`$color$delegate`)) > 0.002F) {
      DrawScope.drawRect-AsUm42w$default(
         `$this$drawBehind`,
         Companion.verticalGradient-8A-3gB4$default(
            Brush.Companion,
            CollectionsKt.listOf(
               new Color[]{Color.box-impl(coverWash_Beb8uqY$lambda$0(`$color$delegate`)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())}
            ),
            0.0F,
            `$this$drawBehind`.toPx-0680j_4(`$height`),
            0,
            8,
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
   }

   return Unit.INSTANCE;
}

@JvmSynthetic
fun `access$rememberCoverTint$lambda$2`(`$tint$delegate`: MutableState, var1: Color) {
   rememberCoverTint$lambda$2(`$tint$delegate`, var1);
}

@JvmSynthetic
fun `access$rememberCoverRaw$lambda$2`(`$raw$delegate`: MutableState, var1: Color) {
   rememberCoverRaw$lambda$2(`$raw$delegate`, var1);
}

@JvmSynthetic
fun `access$rememberCoverRaw$lambda$1`(`$raw$delegate`: MutableState): Color {
   return rememberCoverRaw$lambda$1(`$raw$delegate`);
}
