
package com.auralys.desktop

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimatableKt
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.AnimationSpecKt
import androidx.compose.animation.core.AnimationVector1D
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.EasingKt
import androidx.compose.foundation.BackgroundKt
import androidx.compose.foundation.CanvasKt
import androidx.compose.foundation.gestures.TapGestureDetectorKt
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxKt
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxScopeInstance
import androidx.compose.foundation.layout.ColumnKt
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ColumnScopeInstance
import androidx.compose.foundation.layout.PaddingKt
import androidx.compose.foundation.layout.SizeKt
import androidx.compose.material3.TextKt
import androidx.compose.runtime.Applier
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.ComposablesKt
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.CompositionLocalMap
import androidx.compose.runtime.EffectsKt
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorKt
import androidx.compose.ui.graphics.GraphicsLayerModifierKt
import androidx.compose.ui.graphics.GraphicsLayerScope
import androidx.compose.ui.graphics.Brush.Companion
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.input.pointer.PointerInputEventHandler
import androidx.compose.ui.input.pointer.PointerInputScope
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpKt
import androidx.compose.ui.unit.TextUnitKt
import androidx.compose.ui.window.FrameWindowScope
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.window.WindowPosition_desktopKt
import androidx.compose.ui.window.WindowState
import androidx.compose.ui.window.WindowState_desktopKt
import androidx.compose.ui.window.Window_desktopKt
import java.awt.GraphicsEnvironment
import java.awt.GraphicsDevice.WindowTranslucency
import java.util.ArrayList
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.Boxing
import kotlin.coroutines.jvm.internal.SpillingKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.DelayKt
import kotlinx.coroutines.Job

private final val Terra: Color
private final val Cream: Color
private final val Smooth: CubicBezierEasing = new CubicBezierEasing(0.22F, 1.0F, 0.36F, 1.0F)
private long Terra = ColorKt.Color(4293032015L);
private long Cream = ColorKt.Color(4294242536L);

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -961266258, startOffset = 2596, endOffset = 3555)
public fun SplashWindow(onExit: () -> Unit, onDone: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(-961266258);
   ComposerKt.sourceInformation(`$composer`, "C(SplashWindow)N(onExit,onDone)61@2671L95,63@2925L320,71@3283L2,79@3487L66,70@3250L303:Splash.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(onExit)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onDone)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-961266258, `$dirty`, -1, "com.auralys.desktop.SplashWindow (Splash.kt:60)");
      }

      val state: WindowState = WindowState_desktopKt.rememberWindowState-Y_qrr4g(
         null,
         false,
         WindowPosition_desktopKt.WindowPosition(Alignment.Companion.getCenter()) as WindowPosition,
         DpKt.DpSize-YgX7TsA(Dp.constructor-impl((float)620), Dp.constructor-impl((float)560)),
         `$composer`,
         3072,
         3
      );
      ComposerKt.sourceInformationMarkerStart(`$composer`, -358894450, "CC(remember):Splash.kt#9igjgp");
      var `it$iv`: Any = `$composer`.rememberedValue();
      var var33: Any;
      if (`it$iv` != Composer.Companion.getEmpty()) {
         var33 = `it$iv`;
      } else {
         label66: {
            if (RenderMode.INSTANCE.getLevel() == 0) {
               var var14: Any;
               try {
                  var14 = Result.constructor-impl(
                     GraphicsEnvironment.getLocalGraphicsEnvironment()
                        .getDefaultScreenDevice()
                        .isWindowTranslucencySupported(WindowTranslucency.PERPIXEL_TRANSLUCENT)
                  );
               } catch (var16: java.lang.Throwable) {
                  var14 = Result.constructor-impl(ResultKt.createFailure(var16));
               }

               if ((if (Result.isFailure-impl(var14)) false else var14) as java.lang.Boolean) {
                  var32 = true;
                  break label66;
               }
            }

            var32 = false;
         }

         val var28: Any = var32;
         `$composer`.updateRememberedValue(var28);
         var33 = var28;
      }

      val var7: Boolean = var33 as java.lang.Boolean;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -358883312, "CC(remember):Splash.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var30: Any = SplashKt::SplashWindow$lambda$1$0;
         `$composer`.updateRememberedValue(var30);
         var33 = var30;
      } else {
         var33 = `it$iv`;
      }

      val var19: Function0 = var33 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      Window_desktopKt.Window(
         var19,
         state,
         false,
         "Auralys",
         null,
         true,
         var7,
         false,
         false,
         false,
         true,
         null,
         null,
         ComposableLambdaKt.rememberComposableLambda(-1513973092, true, SplashKt::SplashWindow$lambda$2, `$composer`, 54) as Function3,
         `$composer`,
         819661830,
         3078,
         6420
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var35: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var35 != null) {
      var35.updateScope(SplashKt::SplashWindow$lambda$3);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -563683511, startOffset = 3578, endOffset = 6612)
internal fun SplashContent(onExit: () -> Unit = ..., onDone: () -> Unit, solid: Boolean = ...) {
   `$composer` = `$composer`.startRestartGroup(-563683511);
   ComposerKt.sourceInformation(
      `$composer`,
      "C(SplashContent)N(onExit,onDone,solid)85@3617L2,86@3683L39,87@3737L27,88@3780L27,89@3823L27,90@3867L27,91@3910L27,92@3953L27,93@4000L34,95@4061L1049,95@4040L1070,123@5276L40,124@5344L157,119@5116L1494:Splash.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((var5 and 1) != 0) {
      `$dirty` = `$changed` or 6;
   } else if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(onExit)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onDone)) 32 else 16;
   }

   if ((var5 and 4) != 0) {
      `$dirty` |= 384;
   } else if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(solid)) 256 else 128;
   }

   if (`$composer`.shouldExecute((`$dirty` and 147) != 146, `$dirty` and 1)) {
      if ((var5 and 1) != 0) {
         ComposerKt.sourceInformationMarkerStart(`$composer`, -533973525, "CC(remember):Splash.kt#9igjgp");
         val glint: Any = `$composer`.rememberedValue();
         val var10000: Any;
         if (glint === Composer.Companion.getEmpty()) {
            val var109: Any = SplashKt::SplashContent$lambda$0$0;
            `$composer`.updateRememberedValue(var109);
            var10000 = var109;
         } else {
            var10000 = glint;
         }

         val bands: Function0 = var10000 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         onExit = bands;
      }

      if ((var5 and 4) != 0) {
         solid = false;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-563683511, `$dirty`, -1, "com.auralys.desktop.SplashContent (Splash.kt:85)");
      }

      ComposerKt.sourceInformationMarkerStart(`$composer`, -533971376, "CC(remember):Splash.kt#9igjgp");
      var var104: Any = `$composer`.rememberedValue();
      var var204: Any;
      if (var104 != Composer.Companion.getEmpty()) {
         var204 = var104;
      } else {
         val `modifier$iv`: Byte = 4;
         val `contentAlignment$iv`: ArrayList = new ArrayList(4);

         for (int propagateMinConstraints$iv = 0; propagateMinConstraints$iv < modifier$iv; propagateMinConstraints$iv++) {
            `contentAlignment$iv`.add(AnimatableKt.Animatable$default(0.0F, 0.0F, 2, null));
         }

         val var116: Any = `contentAlignment$iv`;
         `$composer`.updateRememberedValue(`contentAlignment$iv`);
         var204 = var116;
      }

      val bar: java.util.List = var204 as java.util.List;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -533969660, "CC(remember):Splash.kt#9igjgp");
      var `it$ivx`: Any = `$composer`.rememberedValue();
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val var124: Any = AnimatableKt.Animatable$default(0.0F, 0.0F, 2, null);
         `$composer`.updateRememberedValue(var124);
         var204 = var124;
      } else {
         var204 = `it$ivx`;
      }

      val var95: Animatable = var204 as Animatable;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -533968284, "CC(remember):Splash.kt#9igjgp");
      var `it$ivxx`: Any = `$composer`.rememberedValue();
      if (`it$ivxx` === Composer.Companion.getEmpty()) {
         val var135: Any = AnimatableKt.Animatable$default(0.0F, 0.0F, 2, null);
         `$composer`.updateRememberedValue(var135);
         var204 = var135;
      } else {
         var204 = `it$ivxx`;
      }

      val var98: Animatable = var204 as Animatable;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -533966908, "CC(remember):Splash.kt#9igjgp");
      var `it$ivxxx`: Any = `$composer`.rememberedValue();
      if (`it$ivxxx` === Composer.Companion.getEmpty()) {
         val var142: Any = AnimatableKt.Animatable$default(0.0F, 0.0F, 2, null);
         `$composer`.updateRememberedValue(var142);
         var204 = var142;
      } else {
         var204 = `it$ivxxx`;
      }

      val var102: Animatable = var204 as Animatable;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -533965500, "CC(remember):Splash.kt#9igjgp");
      var `it$ivxxxx`: Any = `$composer`.rememberedValue();
      if (`it$ivxxxx` === Composer.Companion.getEmpty()) {
         val var151: Any = AnimatableKt.Animatable$default(0.0F, 0.0F, 2, null);
         `$composer`.updateRememberedValue(var151);
         var204 = var151;
      } else {
         var204 = `it$ivxxxx`;
      }

      var104 = var204 as Animatable;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -533964124, "CC(remember):Splash.kt#9igjgp");
      val `it$ivxxxxx`: Any = `$composer`.rememberedValue();
      if (`it$ivxxxxx` === Composer.Companion.getEmpty()) {
         val var158: Any = AnimatableKt.Animatable$default(0.0F, 0.0F, 2, null);
         `$composer`.updateRememberedValue(var158);
         var204 = var158;
      } else {
         var204 = `it$ivxxxxx`;
      }

      `it$ivx` = var204 as Animatable;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -533962748, "CC(remember):Splash.kt#9igjgp");
      val `it$ivxxxxxx`: Any = `$composer`.rememberedValue();
      if (`it$ivxxxxxx` === Composer.Companion.getEmpty()) {
         val var165: Any = AnimatableKt.Animatable$default(0.0F, 0.0F, 2, null);
         `$composer`.updateRememberedValue(var165);
         var204 = var165;
      } else {
         var204 = `it$ivxxxxxx`;
      }

      `it$ivxx` = var204 as Animatable;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -533961237, "CC(remember):Splash.kt#9igjgp");
      var `it$ivxxxxxxx`: Any = `$composer`.rememberedValue();
      if (`it$ivxxxxxxx` === Composer.Companion.getEmpty()) {
         val var172: Any = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
         `$composer`.updateRememberedValue(var172);
         var204 = var172;
      } else {
         var204 = `it$ivxxxxxxx`;
      }

      `it$ivxxx` = var204 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var204 = Unit.INSTANCE;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -533958270, "CC(remember):Splash.kt#9igjgp");
      val var147: Boolean = `$composer`.changedInstance(`it$ivx`) or `$composer`.changedInstance(bar) or `$composer`.changedInstance(var95) or `$composer`.changedInstance(
         var98
      ) or `$composer`.changedInstance(var102) or `$composer`.changedInstance(var104) or (`$dirty` and 14) == 4 or `$composer`.changedInstance(`it$ivxx`) or (
            `$dirty` and 112
         )
         == 32;
      `it$ivxxxxxxx` = `$composer`.rememberedValue();
      var var224: Any;
      if (!var147 && `it$ivxxxxxxx` != Composer.Companion.getEmpty()) {
         var224 = `it$ivxxxxxxx`;
      } else {
         var224 = (
            new Function2<CoroutineScope, Continuation<? super Unit>, Object>(
               onExit,
               (Animatable<java.lang.Float, AnimationVector1D>)`it$ivxx`,
               onDone,
               bar,
               (Animatable<java.lang.Float, AnimationVector1D>)`it$ivx`,
               var95,
               var98,
               var102,
               (Animatable<java.lang.Float, AnimationVector1D>)var104,
               (MutableState<java.lang.Boolean>)`it$ivxxx`,
               null
            ) {
               Object L$1;
               Object L$2;
               int label;

               {
                  super(2, `$completionx`);
                  this.$onExit = `$onExit`;
                  this.$exit = `$exit`;
                  this.$onDone = `$onDone`;
                  this.$bands = `$bands`;
                  this.$glow = `$glow`;
                  this.$bar = `$bar`;
                  this.$wave = `$wave`;
                  this.$name = `$name`;
                  this.$glint = `$glint`;
                  this.$skipped$delegate = `$skipped$delegate`;
               }

               public final Object invokeSuspend(Object $result) {
                  label24: {
                     val `$this$LaunchedEffect`: CoroutineScope = this.L$0 as CoroutineScope;
                     val var5: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     var var6: Job;
                     var var7: Job;
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure(`$result`);
                           var6 = BuildersKt.launch$default(
                              `$this$LaunchedEffect`,
                              null,
                              null,
                              (
                                 new Function2<CoroutineScope, Continuation<? super Unit>, Object>(
                                    this.$bands, this.$glow, this.$bar, this.$wave, this.$name, this.$glint, null
                                 ) {
                                    int label;

                                    {
                                       super(2, `$completionx`);
                                       this.$bands = `$bands`;
                                       this.$glow = `$glow`;
                                       this.$bar = `$bar`;
                                       this.$wave = `$wave`;
                                       this.$name = `$name`;
                                       this.$glint = `$glint`;
                                    }

                                    public final Object invokeSuspend(Object $result) {
                                       val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                       switch (this.label) {
                                          case 0:
                                             ResultKt.throwOnFailure(`$result`);
                                             val var10000: Function2 = (
                                                new Function2<CoroutineScope, Continuation<? super Job>, Object>(
                                                   this.$bands, this.$glow, this.$bar, this.$wave, this.$name, this.$glint, null
                                                ) {
                                                   int label;

                                                   {
                                                      super(2, `$completionx`);
                                                      this.$bands = `$bands`;
                                                      this.$glow = `$glow`;
                                                      this.$bar = `$bar`;
                                                      this.$wave = `$wave`;
                                                      this.$name = `$name`;
                                                      this.$glint = `$glint`;
                                                   }

                                                   public final Object invokeSuspend(Object $result) {
                                                      val `$this$coroutineScope`: CoroutineScope = this.L$0 as CoroutineScope;
                                                      IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                      switch (this.label) {
                                                         case 0:
                                                            ResultKt.throwOnFailure(`$result`);
                                                            BuildersKt.launch$default(
                                                               `$this$coroutineScope`,
                                                               null,
                                                               null,
                                                               (
                                                                  new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$glow, null) {
                                                                     int label;

                                                                     {
                                                                        super(2, `$completionx`);
                                                                        this.$glow = `$glow`;
                                                                     }

                                                                     public final Object invokeSuspend(Object $result) {
                                                                        val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                                        switch (this.label) {
                                                                           case 0:
                                                                              ResultKt.throwOnFailure(`$result`);
                                                                              val var10000: Animatable = this.$glow;
                                                                              val var10001: java.lang.Float = Boxing.boxFloat(1.0F);
                                                                              val var10002: AnimationSpec = AnimationSpecKt.tween$default(
                                                                                 650, 0, SplashKt.access$getSmooth$p() as Easing, 2, null
                                                                              ) as AnimationSpec;
                                                                              val var10005: Continuation = this as Continuation;
                                                                              this.label = 1;
                                                                              if (Animatable.animateTo$default(
                                                                                 var10000, var10001, var10002, null, null, var10005, 12, null
                                                                              ) === var2) {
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
                                                                        return (new <anonymous constructor>(this.$glow, `$completion`)) as Continuation<Unit>;
                                                                     }

                                                                     public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                                                        return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                                                                     }
                                                                  }
                                                               ) as Function2,
                                                               3,
                                                               null
                                                            );
                                                            val `$this$forEachIndexed$iv`: java.lang.Iterable = this.$bands;
                                                            var `index$iv`: Int = 0;

                                                            for (Object item$iv : $this$forEachIndexed$iv) {
                                                               val var8: Int = `index$iv`++;
                                                               if (var8 < 0) {
                                                                  CollectionsKt.throwIndexOverflow();
                                                               }

                                                               BuildersKt.launch$default(
                                                                  `$this$coroutineScope`,
                                                                  null,
                                                                  null,
                                                                  (
                                                                     new Function2<CoroutineScope, Continuation<? super Unit>, Object>(
                                                                        var8, `item$iv` as Animatable<java.lang.Float, AnimationVector1D>, null
                                                                     ) {
                                                                        int label;

                                                                        {
                                                                           super(2, `$completionx`);
                                                                           this.$i = `$i`;
                                                                           this.$a = `$a`;
                                                                        }

                                                                        public final Object invokeSuspend(Object $result) {
                                                                           val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                                           switch (this.label) {
                                                                              case 0:
                                                                                 ResultKt.throwOnFailure(`$result`);
                                                                                 val var10000: Long = 100L + this.$i * 90L;
                                                                                 val var10001: Continuation = this as Continuation;
                                                                                 this.label = 1;
                                                                                 if (DelayKt.delay(var10000, var10001) === var2) {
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
                                                                                 throw new IllegalStateException(
                                                                                    "call to 'resume' before 'invoke' with coroutine"
                                                                                 );
                                                                           }

                                                                           val var3: Animatable = this.$a;
                                                                           val var4: java.lang.Float = Boxing.boxFloat(1.0F);
                                                                           val var10002: AnimationSpec = AnimationSpecKt.tween$default(
                                                                              540, 0, SplashKt.access$getSmooth$p() as Easing, 2, null
                                                                           ) as AnimationSpec;
                                                                           val var10005: Continuation = this as Continuation;
                                                                           this.label = 2;
                                                                           return if (Animatable.animateTo$default(
                                                                                 var3, var4, var10002, null, null, var10005, 12, null
                                                                              ) === var2)
                                                                              var2
                                                                              else
                                                                              Unit.INSTANCE;
                                                                        }

                                                                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                                                           return (new <anonymous constructor>(this.$i, this.$a, `$completion`)) as Continuation<Unit>;
                                                                        }

                                                                        public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                                                           return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                                                                        }
                                                                     }
                                                                  ) as Function2,
                                                                  3,
                                                                  null
                                                               );
                                                            }

                                                            BuildersKt.launch$default(
                                                               `$this$coroutineScope`,
                                                               null,
                                                               null,
                                                               (
                                                                  new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$bar, null) {
                                                                     int label;

                                                                     {
                                                                        super(2, `$completionx`);
                                                                        this.$bar = `$bar`;
                                                                     }

                                                                     public final Object invokeSuspend(Object $result) {
                                                                        val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                                        switch (this.label) {
                                                                           case 0:
                                                                              ResultKt.throwOnFailure(`$result`);
                                                                              val var10001: Continuation = this as Continuation;
                                                                              this.label = 1;
                                                                              if (DelayKt.delay(520L, var10001) === var2) {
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

                                                                        val var10000: Animatable = this.$bar;
                                                                        val var3: java.lang.Float = Boxing.boxFloat(1.0F);
                                                                        val var10002: AnimationSpec = AnimationSpecKt.tween$default(
                                                                           440, 0, SplashKt.access$getSmooth$p() as Easing, 2, null
                                                                        ) as AnimationSpec;
                                                                        val var10005: Continuation = this as Continuation;
                                                                        this.label = 2;
                                                                        return if (Animatable.animateTo$default(
                                                                              var10000, var3, var10002, null, null, var10005, 12, null
                                                                           ) === var2)
                                                                           var2
                                                                           else
                                                                           Unit.INSTANCE;
                                                                     }

                                                                     public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                                                        return (new <anonymous constructor>(this.$bar, `$completion`)) as Continuation<Unit>;
                                                                     }

                                                                     public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                                                        return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                                                                     }
                                                                  }
                                                               ) as Function2,
                                                               3,
                                                               null
                                                            );
                                                            BuildersKt.launch$default(
                                                               `$this$coroutineScope`,
                                                               null,
                                                               null,
                                                               (
                                                                  new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$wave, null) {
                                                                     int label;

                                                                     {
                                                                        super(2, `$completionx`);
                                                                        this.$wave = `$wave`;
                                                                     }

                                                                     public final Object invokeSuspend(Object $result) {
                                                                        val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                                        switch (this.label) {
                                                                           case 0:
                                                                              ResultKt.throwOnFailure(`$result`);
                                                                              val var10001: Continuation = this as Continuation;
                                                                              this.label = 1;
                                                                              if (DelayKt.delay(800L, var10001) === var2) {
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

                                                                        val var10000: Animatable = this.$wave;
                                                                        val var3: java.lang.Float = Boxing.boxFloat(1.0F);
                                                                        val var10002: AnimationSpec = AnimationSpecKt.tween$default(
                                                                           620, 0, EasingKt.getLinearEasing(), 2, null
                                                                        ) as AnimationSpec;
                                                                        val var10005: Continuation = this as Continuation;
                                                                        this.label = 2;
                                                                        return if (Animatable.animateTo$default(
                                                                              var10000, var3, var10002, null, null, var10005, 12, null
                                                                           ) === var2)
                                                                           var2
                                                                           else
                                                                           Unit.INSTANCE;
                                                                     }

                                                                     public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                                                        return (new <anonymous constructor>(this.$wave, `$completion`)) as Continuation<Unit>;
                                                                     }

                                                                     public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                                                        return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                                                                     }
                                                                  }
                                                               ) as Function2,
                                                               3,
                                                               null
                                                            );
                                                            BuildersKt.launch$default(
                                                               `$this$coroutineScope`,
                                                               null,
                                                               null,
                                                               (
                                                                  new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$name, null) {
                                                                     int label;

                                                                     {
                                                                        super(2, `$completionx`);
                                                                        this.$name = `$name`;
                                                                     }

                                                                     public final Object invokeSuspend(Object $result) {
                                                                        val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                                        switch (this.label) {
                                                                           case 0:
                                                                              ResultKt.throwOnFailure(`$result`);
                                                                              val var10001: Continuation = this as Continuation;
                                                                              this.label = 1;
                                                                              if (DelayKt.delay(1150L, var10001) === var2) {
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

                                                                        val var10000: Animatable = this.$name;
                                                                        val var3: java.lang.Float = Boxing.boxFloat(1.0F);
                                                                        val var10002: AnimationSpec = AnimationSpecKt.tween$default(
                                                                           620, 0, SplashKt.access$getSmooth$p() as Easing, 2, null
                                                                        ) as AnimationSpec;
                                                                        val var10005: Continuation = this as Continuation;
                                                                        this.label = 2;
                                                                        return if (Animatable.animateTo$default(
                                                                              var10000, var3, var10002, null, null, var10005, 12, null
                                                                           ) === var2)
                                                                           var2
                                                                           else
                                                                           Unit.INSTANCE;
                                                                     }

                                                                     public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                                                        return (new <anonymous constructor>(this.$name, `$completion`)) as Continuation<Unit>;
                                                                     }

                                                                     public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                                                        return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                                                                     }
                                                                  }
                                                               ) as Function2,
                                                               3,
                                                               null
                                                            );
                                                            return BuildersKt.launch$default(
                                                               `$this$coroutineScope`,
                                                               null,
                                                               null,
                                                               (
                                                                  new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$glint, null) {
                                                                     int label;

                                                                     {
                                                                        super(2, `$completionx`);
                                                                        this.$glint = `$glint`;
                                                                     }

                                                                     public final Object invokeSuspend(Object $result) {
                                                                        val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                                        switch (this.label) {
                                                                           case 0:
                                                                              ResultKt.throwOnFailure(`$result`);
                                                                              val var10001: Continuation = this as Continuation;
                                                                              this.label = 1;
                                                                              if (DelayKt.delay(1560L, var10001) === var2) {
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

                                                                        val var10000: Animatable = this.$glint;
                                                                        val var3: java.lang.Float = Boxing.boxFloat(1.0F);
                                                                        val var10002: AnimationSpec = AnimationSpecKt.tween$default(
                                                                           620, 0, EasingKt.getLinearEasing(), 2, null
                                                                        ) as AnimationSpec;
                                                                        val var10005: Continuation = this as Continuation;
                                                                        this.label = 2;
                                                                        return if (Animatable.animateTo$default(
                                                                              var10000, var3, var10002, null, null, var10005, 12, null
                                                                           ) === var2)
                                                                           var2
                                                                           else
                                                                           Unit.INSTANCE;
                                                                     }

                                                                     public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                                                        return (new <anonymous constructor>(this.$glint, `$completion`)) as Continuation<Unit>;
                                                                     }

                                                                     public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                                                        return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                                                                     }
                                                                  }
                                                               ) as Function2,
                                                               3,
                                                               null
                                                            );
                                                         default:
                                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                      }
                                                   }

                                                   public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                                      val var3: Function2 = new <anonymous constructor>(
                                                         this.$bands, this.$glow, this.$bar, this.$wave, this.$name, this.$glint, `$completion`
                                                      );
                                                      var3.L$0 = value;
                                                      return var3 as Continuation<Unit>;
                                                   }

                                                   public final Object invoke(CoroutineScope p1, Continuation<? super Job> p2) {
                                                      return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                                                   }
                                                }
                                             ) as Function2;
                                             val var10001: Continuation = this as Continuation;
                                             this.label = 1;
                                             if (CoroutineScopeKt.coroutineScope(var10000, var10001) === var2) {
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

                                       val var3: Continuation = this as Continuation;
                                       this.label = 2;
                                       return if (DelayKt.delay(300L, var3) === var2) var2 else Unit.INSTANCE;
                                    }

                                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                       return (
                                          new <anonymous constructor>(this.$bands, this.$glow, this.$bar, this.$wave, this.$name, this.$glint, `$completion`)
                                       ) as Continuation<Unit>;
                                    }

                                    public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                       return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                                    }
                                 }
                              ) as Function2,
                              3,
                              null
                           );
                           var7 = BuildersKt.launch$default(
                              `$this$LaunchedEffect`,
                              null,
                              null,
                              (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var6, this.$skipped$delegate, null) {
                                 int label;

                                 {
                                    super(2, `$completionx`);
                                    this.$intro = `$intro`;
                                    this.$skipped$delegate = `$skipped$delegate`;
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

                                    while (!SplashKt.access$SplashContent$lambda$9(this.$skipped$delegate)) {
                                       val var10001: Continuation = this as Continuation;
                                       this.label = 1;
                                       if (DelayKt.delay(40L, var10001) === var2) {
                                          return var2;
                                       }
                                    }

                                    Job.cancel$default(this.$intro, null, 1, null);
                                    return Unit.INSTANCE;
                                 }

                                 public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                    return (new <anonymous constructor>(this.$intro, this.$skipped$delegate, `$completion`)) as Continuation<Unit>;
                                 }

                                 public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                    return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                                 }
                              }) as Function2,
                              3,
                              null
                           );
                           val var10001: Continuation = this as Continuation;
                           this.L$0 = SpillingKt.nullOutSpilledVariable(`$this$LaunchedEffect`);
                           this.L$1 = SpillingKt.nullOutSpilledVariable(var6);
                           this.L$2 = var7;
                           this.label = 1;
                           if (var6.join(var10001) === var5) {
                              return var5;
                           }
                           break;
                        case 1:
                           var7 = this.L$2 as Job;
                           var6 = this.L$1 as Job;
                           ResultKt.throwOnFailure(`$result`);
                           break;
                        case 2:
                           var7 = this.L$2 as Job;
                           var6 = this.L$1 as Job;
                           ResultKt.throwOnFailure(`$result`);
                           break label24;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     Job.cancel$default(var7, null, 1, null);
                     this.$onExit.invoke();
                     val var10000: Animatable = this.$exit;
                     val var8: java.lang.Float = Boxing.boxFloat(1.0F);
                     val var10002: AnimationSpec = AnimationSpecKt.tween$default(
                        if (SplashKt.access$SplashContent$lambda$9(this.$skipped$delegate)) 180 else 360,
                        0,
                        (new CubicBezierEasing(0.5F, 0.0F, 0.75F, 0.0F)) as Easing,
                        2,
                        null
                     ) as AnimationSpec;
                     val var10005: Continuation = this as Continuation;
                     this.L$0 = SpillingKt.nullOutSpilledVariable(`$this$LaunchedEffect`);
                     this.L$1 = SpillingKt.nullOutSpilledVariable(var6);
                     this.L$2 = SpillingKt.nullOutSpilledVariable(var7);
                     this.label = 2;
                     if (Animatable.animateTo$default(var10000, var8, var10002, null, null, var10005, 12, null) === var5) {
                        return var5;
                     }
                  }

                  this.$onDone.invoke();
                  return Unit.INSTANCE;
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  val var3: Function2 = new <anonymous constructor>(
                     this.$onExit,
                     this.$exit,
                     this.$onDone,
                     this.$bands,
                     this.$glow,
                     this.$bar,
                     this.$wave,
                     this.$name,
                     this.$glint,
                     this.$skipped$delegate,
                     `$completion`
                  );
                  var3.L$0 = value;
                  return var3 as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }
            }
         ) as Function2;
         `$composer`.updateRememberedValue(var224);
         var224 = var224;
      }

      `it$ivxxx` = var224 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var204, (Function2)`it$ivxxx`, `$composer`, 6);
      var204 = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null)
         .then(
            if (solid)
               BackgroundKt.background-bw27NRU$default(Modifier.Companion as Modifier, Brand.INSTANCE.getNavy900-0d7_KjU(), null, 2, null)
               else
               Modifier.Companion as Modifier
         );
      var224 = Unit.INSTANCE;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -533920399, "CC(remember):Splash.kt#9igjgp");
      `it$ivxxxxxxx` = `$composer`.rememberedValue();
      val var10002: Any;
      if (`it$ivxxxxxxx` === Composer.Companion.getEmpty()) {
         val var91: PointerInputEventHandler = new PointerInputEventHandler((MutableState<java.lang.Boolean>)`it$ivxxx`) {
            {
               this.$skipped$delegate = `$skipped$delegate`;
            }

            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> $completion) {
               val var10000: Any = TapGestureDetectorKt.detectTapGestures$default(
                  `$this$invoke`, null, null, null, <unrepresentable>::invoke$lambda$0, `$completion`, 7, null
               );
               return if (var10000 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var10000 else Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$0(MutableState $skipped$delegate, Offset it) {
               SplashKt.access$SplashContent$lambda$10(`$skipped$delegate`, true);
               return Unit.INSTANCE;
            }
         };
         `$composer`.updateRememberedValue(var91);
         var10002 = var91;
      } else {
         var10002 = `it$ivxxxxxxx`;
      }

      `it$ivxxx` = var10002 as PointerInputEventHandler;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var204 = SuspendingPointerInputFilterKt.pointerInput((Modifier)var204, var224, (PointerInputEventHandler)`it$ivxxx`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -533918106, "CC(remember):Splash.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changedInstance(`it$ivxx`);
      `it$ivxxxxxxx` = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivxxxxxxx` != Composer.Companion.getEmpty()) {
         var224 = `it$ivxxxxxxx`;
      } else {
         var224 = SplashKt::SplashContent$lambda$13$0;
         `$composer`.updateRememberedValue(var224);
         var224 = var224;
      }

      `it$ivxxx` = var224 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `it$ivxxx` = GraphicsLayerModifierKt.graphicsLayer((Modifier)var204, (Function1)`it$ivxxx`);
      `it$ivxxxx` = Alignment.Companion.getCenter();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val var176: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)`it$ivxxxx`, false);
      val `$changed$iv$iv`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, (Modifier)`it$ivxxx`);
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var176, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 48 shr 6;
      val `$this$SplashContent_u24lambda_u2414`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 118681881, "C134@5702L29,133@5649L222,138@5933L72,138@5880L125,139@6014L590:Splash.kt#31dvcs");
      var204 = SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)520));
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1797286100, "CC(remember):Splash.kt#9igjgp");
      var `invalid$ivxx`: Boolean = `$composer`.changedInstance(`it$ivx`);
      var `$changed$ivx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivxx` && `$changed$ivx` != Composer.Companion.getEmpty()) {
         var224 = `$changed$ivx`;
      } else {
         var224 = SplashKt::SplashContent$lambda$14$0$0;
         `$composer`.updateRememberedValue(var224);
         var224 = var224;
      }

      var var178: Function1 = var224 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      BoxKt.Box(
         BackgroundKt.background$default(
            GraphicsLayerModifierKt.graphicsLayer((Modifier)var204, var178),
            Companion.radialGradient-P_Vx-Ks$default(
               Brush.Companion,
               CollectionsKt.listOf(
                  new Color[]{
                     Color.box-impl(ColorKt.Color(2852590367L)),
                     Color.box-impl(ColorKt.Color(1711739679)),
                     Color.box-impl(Color.Companion.getTransparent-0d7_KjU())
                  }
               ),
               0L,
               0.0F,
               0,
               14,
               null
            ),
            null,
            0.0F,
            6,
            null
         ),
         `$composer`,
         0
      );
      var204 = PaddingKt.padding-qDBjuR0$default(
         SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)360)), 0.0F, 0.0F, 0.0F, Dp.constructor-impl((float)0), 7, null
      );
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1797278665, "CC(remember):Splash.kt#9igjgp");
      `invalid$ivxx` = `$composer`.changedInstance(bar) or `$composer`.changedInstance(var95) or `$composer`.changedInstance(var98) or `$composer`.changedInstance(
         var104
      );
      `$changed$ivx` = `$composer`.rememberedValue();
      if (!`invalid$ivxx` && `$changed$ivx` != Composer.Companion.getEmpty()) {
         var224 = `$changed$ivx`;
      } else {
         var224 = SplashKt::SplashContent$lambda$14$1$0;
         `$composer`.updateRememberedValue(var224);
         var224 = var224;
      }

      var178 = var224 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      CanvasKt.Canvas((Modifier)var204, var178, `$composer`, 6);
      val var184: Modifier = PaddingKt.padding-qDBjuR0$default(
         `$this$SplashContent_u24lambda_u2414`.align(Modifier.Companion as Modifier, Alignment.Companion.getBottomCenter()),
         0.0F,
         0.0F,
         0.0F,
         Dp.constructor-impl((float)56),
         7,
         null
      );
      val var190: Horizontal = Alignment.Companion.getCenterHorizontally();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), var190, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
      );
      val `$changed$iv$ivx`: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var184);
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedxx`: Int = 6 or 112 and 384 shr 6;
      val `$this$SplashContent_u24lambda_u2414_u242`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2044638348, "C145@6517L62,142@6278L316:Splash.kt#31dvcs");
      val var80: TextStyle = new TextStyle(
         Color.Companion.getWhite-0d7_KjU(),
         TextUnitKt.getSp(40),
         FontWeight.Companion.getExtraBold(),
         null,
         null,
         SkinKt.getJakarta(),
         null,
         TextUnitKt.getSp(5.0F - 5.4F * (var102.getValue() as java.lang.Number).floatValue()),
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
         16777048,
         null
      );
      var204 = Modifier.Companion as Modifier;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -626771517, "CC(remember):Splash.kt#9igjgp");
      val `invalid$ivxxx`: Boolean = `$composer`.changedInstance(var102);
      val `it$ivxxxxxxxxx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivxxx` && `it$ivxxxxxxxxx` != Composer.Companion.getEmpty()) {
         var224 = `it$ivxxxxxxxxx`;
      } else {
         var224 = SplashKt::SplashContent$lambda$14$2$0$0;
         `$composer`.updateRememberedValue(var224);
         var224 = var224;
      }

      val var201: Function1 = var224 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      TextKt.Text-Nvy7gAk(
         "Auralys",
         GraphicsLayerModifierKt.graphicsLayer((Modifier)var204, var201),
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
         var80,
         `$composer`,
         6,
         0,
         131068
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
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var223: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var223 != null) {
      var223.updateScope(SplashKt::SplashContent$lambda$15);
   }
}

private fun DrawScope.drawMark(bands: List<Float>, bar: Float, wave: Float, glint: Float) {
   // $VF: Couldn't be decompiled
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   // java.lang.ClassCastException: class org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent cannot be cast to class org.jetbrains.java.decompiler.modules.decompiler.exps.IfExprent (org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent and org.jetbrains.java.decompiler.modules.decompiler.exps.IfExprent are in unnamed module of loader 'app')
   //   at org.jetbrains.java.decompiler.modules.decompiler.stats.IfStatement.initExprents(IfStatement.java:276)
   //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:189)
   //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
   //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
   //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:148)
   //
   // Bytecode:
   // 000: aload 0
   // 001: invokeinterface androidx/compose/ui/graphics/drawscope/DrawScope.getSize-NH-jbRc ()J 1
   // 006: invokestatic androidx/compose/ui/geometry/Size.getMinDimension-impl (J)F
   // 009: ldc_w 400.0
   // 00c: fdiv
   // 00d: fstore 5
   // 00f: aload 0
   // 010: invokeinterface androidx/compose/ui/graphics/drawscope/DrawScope.getSize-NH-jbRc ()J 1
   // 015: lstore 7
   // 017: bipush 0
   // 018: istore 9
   // 01a: lload 7
   // 01c: lstore 10
   // 01e: bipush 0
   // 01f: istore 12
   // 021: lload 10
   // 023: bipush 32
   // 025: lshr
   // 026: l2i
   // 027: istore 13
   // 029: bipush 0
   // 02a: istore 14
   // 02c: iload 13
   // 02e: invokestatic java/lang/Float.intBitsToFloat (I)F
   // 031: nop
   // 032: nop
   // 033: ldc_w 380.0
   // 036: fload 5
   // 038: fmul
   // 039: fsub
   // 03a: fconst_2
   // 03b: fdiv
   // 03c: ldc_w 66.0
   // 03f: fload 5
   // 041: fmul
   // 042: fsub
   // 043: fstore 6
   // 045: aload 0
   // 046: invokeinterface androidx/compose/ui/graphics/drawscope/DrawScope.getSize-NH-jbRc ()J 1
   // 04b: lstore 8
   // 04d: bipush 0
   // 04e: istore 10
   // 050: lload 8
   // 052: lstore 11
   // 054: bipush 0
   // 055: istore 13
   // 057: lload 11
   // 059: ldc2_w 4294967295
   // 05c: land
   // 05d: l2i
   // 05e: istore 14
   // 060: bipush 0
   // 061: istore 15
   // 063: iload 14
   // 065: invokestatic java/lang/Float.intBitsToFloat (I)F
   // 068: nop
   // 069: nop
   // 06a: ldc_w 254.0
   // 06d: fload 5
   // 06f: fmul
   // 070: fsub
   // 071: fconst_2
   // 072: fdiv
   // 073: ldc_w 150.0
   // 076: fload 5
   // 078: fmul
   // 079: fsub
   // 07a: fstore 7
   // 07c: invokestatic androidx/compose/ui/graphics/SkiaBackedPath_skikoKt.Path ()Landroidx/compose/ui/graphics/Path;
   // 07f: astore 9
   // 081: aload 9
   // 083: astore 10
   // 085: bipush 0
   // 086: istore 11
   // 088: aload 10
   // 08a: fload 6
   // 08c: fload 5
   // 08e: ldc_w 66.0
   // 091: invokestatic com/auralys/desktop/SplashKt.drawMark$x (FFF)F
   // 094: fstore 12
   // 096: fload 7
   // 098: fload 5
   // 09a: ldc_w 150.0
   // 09d: invokestatic com/auralys/desktop/SplashKt.drawMark$y (FFF)F
   // 0a0: fstore 13
   // 0a2: bipush 0
   // 0a3: istore 14
   // 0a5: fload 12
   // 0a7: fstore 15
   // 0a9: fload 13
   // 0ab: fstore 16
   // 0ad: bipush 0
   // 0ae: istore 17
   // 0b0: fload 15
   // 0b2: invokestatic java/lang/Float.floatToRawIntBits (F)I
   // 0b5: i2l
   // 0b6: lstore 18
   // 0b8: fload 16
   // 0ba: invokestatic java/lang/Float.floatToRawIntBits (F)I
   // 0bd: i2l
   // 0be: lstore 20
   // 0c0: lload 18
   // 0c2: bipush 32
   // 0c4: lshl
   // 0c5: lload 20
   // 0c7: ldc2_w 4294967295
   // 0ca: land
   // 0cb: lor
   // 0cc: invokestatic androidx/compose/ui/geometry/Offset.constructor-impl (J)J
   // 0cf: ldc_w 380.0
   // 0d2: fload 5
   // 0d4: fmul
   // 0d5: fstore 12
   // 0d7: ldc_w 380.0
   // 0da: fload 5
   // 0dc: fmul
   // 0dd: fstore 13
   // 0df: bipush 0
   // 0e0: istore 14
   // 0e2: fload 12
   // 0e4: fstore 15
   // 0e6: fload 13
   // 0e8: fstore 16
   // 0ea: bipush 0
   // 0eb: istore 17
   // 0ed: fload 15
   // 0ef: invokestatic java/lang/Float.floatToRawIntBits (F)I
   // 0f2: i2l
   // 0f3: lstore 18
   // 0f5: fload 16
   // 0f7: invokestatic java/lang/Float.floatToRawIntBits (F)I
   // 0fa: i2l
   // 0fb: lstore 20
   // 0fd: lload 18
   // 0ff: bipush 32
   // 101: lshl
   // 102: lload 20
   // 104: ldc2_w 4294967295
   // 107: land
   // 108: lor
   // 109: invokestatic androidx/compose/ui/geometry/Size.constructor-impl (J)J
   // 10c: invokestatic androidx/compose/ui/geometry/RectKt.Rect-tz77jQw (JJ)Landroidx/compose/ui/geometry/Rect;
   // 10f: aconst_null
   // 110: bipush 2
   // 111: aconst_null
   // 112: invokestatic androidx/compose/ui/graphics/Path.addOval$default (Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/graphics/Path$Direction;ILjava/lang/Object;)V
   // 115: aload 9
   // 117: astore 8
   // 119: bipush 4
   // 11a: anewarray 883
   // 11d: astore 10
   // 11f: aload 10
   // 121: bipush 0
   // 122: ldc_w 150.0
   // 125: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 128: ldc_w 250.0
   // 12b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 12e: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 131: aastore
   // 132: aload 10
   // 134: bipush 1
   // 135: ldc_w 258.0
   // 138: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 13b: ldc_w 278.0
   // 13e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 141: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 144: aastore
   // 145: aload 10
   // 147: bipush 2
   // 148: ldc_w 290.0
   // 14b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 14e: ldc_w 304.0
   // 151: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 154: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 157: aastore
   // 158: aload 10
   // 15a: bipush 3
   // 15b: ldc_w 320.0
   // 15e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 161: ldc_w 326.0
   // 164: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 167: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 16a: aastore
   // 16b: aload 10
   // 16d: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 170: astore 9
   // 172: aload 0
   // 173: astore 10
   // 175: aload 8
   // 177: astore 11
   // 179: getstatic androidx/compose/ui/graphics/ClipOp.Companion Landroidx/compose/ui/graphics/ClipOp$Companion;
   // 17c: invokevirtual androidx/compose/ui/graphics/ClipOp$Companion.getIntersect-rtfAjoo ()I
   // 17f: istore 12
   // 181: bipush 0
   // 182: istore 13
   // 184: aload 10
   // 186: astore 14
   // 188: bipush 0
   // 189: istore 15
   // 18b: aload 14
   // 18d: invokeinterface androidx/compose/ui/graphics/drawscope/DrawScope.getDrawContext ()Landroidx/compose/ui/graphics/drawscope/DrawContext; 1
   // 192: astore 16
   // 194: bipush 0
   // 195: istore 17
   // 197: aload 16
   // 199: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.getSize-NH-jbRc ()J 1
   // 19e: lstore 18
   // 1a0: aload 16
   // 1a2: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.getCanvas ()Landroidx/compose/ui/graphics/Canvas; 1
   // 1a7: invokeinterface androidx/compose/ui/graphics/Canvas.save ()V 1
   // 1ac: nop
   // 1ad: aload 16
   // 1af: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.getTransform ()Landroidx/compose/ui/graphics/drawscope/DrawTransform; 1
   // 1b4: astore 20
   // 1b6: bipush 0
   // 1b7: istore 21
   // 1b9: aload 20
   // 1bb: aload 11
   // 1bd: iload 12
   // 1bf: invokeinterface androidx/compose/ui/graphics/drawscope/DrawTransform.clipPath-mtrdD-E (Landroidx/compose/ui/graphics/Path;I)V 3
   // 1c4: nop
   // 1c5: aload 14
   // 1c7: astore 22
   // 1c9: bipush 0
   // 1ca: istore 23
   // 1cc: aload 9
   // 1ce: checkcast java/lang/Iterable
   // 1d1: astore 24
   // 1d3: bipush 0
   // 1d4: istore 25
   // 1d6: bipush 0
   // 1d7: istore 26
   // 1d9: aload 24
   // 1db: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 1e0: astore 27
   // 1e2: aload 27
   // 1e4: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 1e9: ifeq 341
   // 1ec: aload 27
   // 1ee: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 1f3: astore 28
   // 1f5: iload 26
   // 1f7: iinc 26 1
   // 1fa: istore 29
   // 1fc: iload 29
   // 1fe: ifge 204
   // 201: invokestatic kotlin/collections/CollectionsKt.throwIndexOverflow ()V
   // 204: iload 29
   // 206: aload 28
   // 208: checkcast kotlin/Pair
   // 20b: astore 30
   // 20d: istore 31
   // 20f: bipush 0
   // 210: istore 32
   // 212: aload 30
   // 214: invokevirtual kotlin/Pair.component1 ()Ljava/lang/Object;
   // 217: checkcast java/lang/Number
   // 21a: invokevirtual java/lang/Number.floatValue ()F
   // 21d: fstore 33
   // 21f: aload 30
   // 221: invokevirtual kotlin/Pair.component2 ()Ljava/lang/Object;
   // 224: checkcast java/lang/Number
   // 227: invokevirtual java/lang/Number.floatValue ()F
   // 22a: fstore 34
   // 22c: aload 1
   // 22d: iload 31
   // 22f: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 234: checkcast java/lang/Number
   // 237: invokevirtual java/lang/Number.floatValue ()F
   // 23a: fstore 35
   // 23c: fload 35
   // 23e: fconst_0
   // 23f: fcmpl
   // 240: ifle 33c
   // 243: fconst_1
   // 244: fload 35
   // 246: fsub
   // 247: ldc_w 38.0
   // 24a: fmul
   // 24b: fload 5
   // 24d: fmul
   // 24e: fstore 36
   // 250: aload 22
   // 252: getstatic androidx/compose/ui/graphics/Brush.Companion Landroidx/compose/ui/graphics/Brush$Companion;
   // 255: bipush 2
   // 256: anewarray 563
   // 259: astore 37
   // 25b: aload 37
   // 25d: bipush 0
   // 25e: getstatic com/auralys/desktop/SplashKt.Terra J
   // 261: fload 35
   // 263: fconst_0
   // 264: fconst_0
   // 265: fconst_0
   // 266: bipush 14
   // 268: aconst_null
   // 269: invokestatic androidx/compose/ui/graphics/Color.copy-wmQWz5c$default (JFFFFILjava/lang/Object;)J
   // 26c: invokestatic androidx/compose/ui/graphics/Color.box-impl (J)Landroidx/compose/ui/graphics/Color;
   // 26f: aastore
   // 270: aload 37
   // 272: bipush 1
   // 273: ldc2_w 4290929215
   // 276: invokestatic androidx/compose/ui/graphics/ColorKt.Color (J)J
   // 279: fload 35
   // 27b: fconst_0
   // 27c: fconst_0
   // 27d: fconst_0
   // 27e: bipush 14
   // 280: aconst_null
   // 281: invokestatic androidx/compose/ui/graphics/Color.copy-wmQWz5c$default (JFFFFILjava/lang/Object;)J
   // 284: invokestatic androidx/compose/ui/graphics/Color.box-impl (J)Landroidx/compose/ui/graphics/Color;
   // 287: aastore
   // 288: aload 37
   // 28a: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 28d: fload 7
   // 28f: fload 5
   // 291: fload 33
   // 293: invokestatic com/auralys/desktop/SplashKt.drawMark$y (FFF)F
   // 296: fload 36
   // 298: fadd
   // 299: fload 7
   // 29b: fload 5
   // 29d: fload 34
   // 29f: invokestatic com/auralys/desktop/SplashKt.drawMark$y (FFF)F
   // 2a2: fload 36
   // 2a4: fadd
   // 2a5: bipush 0
   // 2a6: bipush 8
   // 2a8: aconst_null
   // 2a9: invokestatic androidx/compose/ui/graphics/Brush$Companion.verticalGradient-8A-3gB4$default (Landroidx/compose/ui/graphics/Brush$Companion;Ljava/util/List;FFIILjava/lang/Object;)Landroidx/compose/ui/graphics/Brush;
   // 2ac: fload 6
   // 2ae: fload 5
   // 2b0: ldc_w 60.0
   // 2b3: invokestatic com/auralys/desktop/SplashKt.drawMark$x (FFF)F
   // 2b6: fstore 37
   // 2b8: fload 7
   // 2ba: fload 5
   // 2bc: fload 33
   // 2be: invokestatic com/auralys/desktop/SplashKt.drawMark$y (FFF)F
   // 2c1: fload 36
   // 2c3: fadd
   // 2c4: fstore 38
   // 2c6: bipush 0
   // 2c7: istore 39
   // 2c9: fload 37
   // 2cb: fstore 40
   // 2cd: fload 38
   // 2cf: fstore 41
   // 2d1: bipush 0
   // 2d2: istore 42
   // 2d4: fload 40
   // 2d6: invokestatic java/lang/Float.floatToRawIntBits (F)I
   // 2d9: i2l
   // 2da: lstore 43
   // 2dc: fload 41
   // 2de: invokestatic java/lang/Float.floatToRawIntBits (F)I
   // 2e1: i2l
   // 2e2: lstore 45
   // 2e4: lload 43
   // 2e6: bipush 32
   // 2e8: lshl
   // 2e9: lload 45
   // 2eb: ldc2_w 4294967295
   // 2ee: land
   // 2ef: lor
   // 2f0: invokestatic androidx/compose/ui/geometry/Offset.constructor-impl (J)J
   // 2f3: ldc_w 392.0
   // 2f6: fload 5
   // 2f8: fmul
   // 2f9: fstore 37
   // 2fb: fload 34
   // 2fd: fload 33
   // 2ff: fsub
   // 300: fload 5
   // 302: fmul
   // 303: fstore 38
   // 305: bipush 0
   // 306: istore 39
   // 308: fload 37
   // 30a: fstore 40
   // 30c: fload 38
   // 30e: fstore 41
   // 310: bipush 0
   // 311: istore 42
   // 313: fload 40
   // 315: invokestatic java/lang/Float.floatToRawIntBits (F)I
   // 318: i2l
   // 319: lstore 43
   // 31b: fload 41
   // 31d: invokestatic java/lang/Float.floatToRawIntBits (F)I
   // 320: i2l
   // 321: lstore 45
   // 323: lload 43
   // 325: bipush 32
   // 327: lshl
   // 328: lload 45
   // 32a: ldc2_w 4294967295
   // 32d: land
   // 32e: lor
   // 32f: invokestatic androidx/compose/ui/geometry/Size.constructor-impl (J)J
   // 332: fconst_0
   // 333: aconst_null
   // 334: aconst_null
   // 335: bipush 0
   // 336: bipush 120
   // 338: aconst_null
   // 339: invokestatic androidx/compose/ui/graphics/drawscope/DrawScope.drawRect-AsUm42w$default (Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/graphics/Brush;JJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;IILjava/lang/Object;)V
   // 33c: nop
   // 33d: nop
   // 33e: goto 1e2
   // 341: nop
   // 342: nop
   // 343: nop
   // 344: aload 16
   // 346: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.getCanvas ()Landroidx/compose/ui/graphics/Canvas; 1
   // 34b: invokeinterface androidx/compose/ui/graphics/Canvas.restore ()V 1
   // 350: aload 16
   // 352: lload 18
   // 354: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.setSize-uvyYCjk (J)V 3
   // 359: goto 376
   // 35c: astore 20
   // 35e: aload 16
   // 360: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.getCanvas ()Landroidx/compose/ui/graphics/Canvas; 1
   // 365: invokeinterface androidx/compose/ui/graphics/Canvas.restore ()V 1
   // 36a: aload 16
   // 36c: lload 18
   // 36e: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.setSize-uvyYCjk (J)V 3
   // 373: aload 20
   // 375: athrow
   // 376: nop
   // 377: nop
   // 378: nop
   // 379: nop
   // 37a: fload 2
   // 37b: fconst_0
   // 37c: fcmpl
   // 37d: ifle 460
   // 380: ldc_w 155.0
   // 383: fload 2
   // 384: fmul
   // 385: fstore 10
   // 387: aload 0
   // 388: getstatic com/auralys/desktop/SplashKt.Cream J
   // 38b: fload 2
   // 38c: fconst_0
   // 38d: fconst_0
   // 38e: fconst_0
   // 38f: bipush 14
   // 391: aconst_null
   // 392: invokestatic androidx/compose/ui/graphics/Color.copy-wmQWz5c$default (JFFFFILjava/lang/Object;)J
   // 395: fload 6
   // 397: fload 5
   // 399: ldc_w 256.0
   // 39c: fload 10
   // 39e: fsub
   // 39f: invokestatic com/auralys/desktop/SplashKt.drawMark$x (FFF)F
   // 3a2: fstore 11
   // 3a4: fload 7
   // 3a6: fload 5
   // 3a8: ldc_w 340.0
   // 3ab: invokestatic com/auralys/desktop/SplashKt.drawMark$y (FFF)F
   // 3ae: fstore 12
   // 3b0: bipush 0
   // 3b1: istore 13
   // 3b3: fload 11
   // 3b5: fstore 14
   // 3b7: fload 12
   // 3b9: fstore 15
   // 3bb: bipush 0
   // 3bc: istore 16
   // 3be: fload 14
   // 3c0: invokestatic java/lang/Float.floatToRawIntBits (F)I
   // 3c3: i2l
   // 3c4: lstore 17
   // 3c6: fload 15
   // 3c8: invokestatic java/lang/Float.floatToRawIntBits (F)I
   // 3cb: i2l
   // 3cc: lstore 19
   // 3ce: lload 17
   // 3d0: bipush 32
   // 3d2: lshl
   // 3d3: lload 19
   // 3d5: ldc2_w 4294967295
   // 3d8: land
   // 3d9: lor
   // 3da: invokestatic androidx/compose/ui/geometry/Offset.constructor-impl (J)J
   // 3dd: fload 10
   // 3df: bipush 2
   // 3e0: i2f
   // 3e1: fmul
   // 3e2: fload 5
   // 3e4: fmul
   // 3e5: fstore 11
   // 3e7: ldc_w 10.0
   // 3ea: fload 5
   // 3ec: fmul
   // 3ed: fstore 12
   // 3ef: bipush 0
   // 3f0: istore 13
   // 3f2: fload 11
   // 3f4: fstore 14
   // 3f6: fload 12
   // 3f8: fstore 15
   // 3fa: bipush 0
   // 3fb: istore 16
   // 3fd: fload 14
   // 3ff: invokestatic java/lang/Float.floatToRawIntBits (F)I
   // 402: i2l
   // 403: lstore 17
   // 405: fload 15
   // 407: invokestatic java/lang/Float.floatToRawIntBits (F)I
   // 40a: i2l
   // 40b: lstore 19
   // 40d: lload 17
   // 40f: bipush 32
   // 411: lshl
   // 412: lload 19
   // 414: ldc2_w 4294967295
   // 417: land
   // 418: lor
   // 419: invokestatic androidx/compose/ui/geometry/Size.constructor-impl (J)J
   // 41c: ldc_w 5.0
   // 41f: fload 5
   // 421: fmul
   // 422: fstore 11
   // 424: fload 11
   // 426: fstore 12
   // 428: bipush 0
   // 429: istore 13
   // 42b: fload 11
   // 42d: fstore 14
   // 42f: fload 12
   // 431: fstore 15
   // 433: bipush 0
   // 434: istore 16
   // 436: fload 14
   // 438: invokestatic java/lang/Float.floatToRawIntBits (F)I
   // 43b: i2l
   // 43c: lstore 17
   // 43e: fload 15
   // 440: invokestatic java/lang/Float.floatToRawIntBits (F)I
   // 443: i2l
   // 444: lstore 19
   // 446: lload 17
   // 448: bipush 32
   // 44a: lshl
   // 44b: lload 19
   // 44d: ldc2_w 4294967295
   // 450: land
   // 451: lor
   // 452: invokestatic androidx/compose/ui/geometry/CornerRadius.constructor-impl (J)J
   // 455: aconst_null
   // 456: fconst_0
   // 457: aconst_null
   // 458: bipush 0
   // 459: sipush 240
   // 45c: aconst_null
   // 45d: invokestatic androidx/compose/ui/graphics/drawscope/DrawScope.drawRoundRect-u-Aw5IA$default (Landroidx/compose/ui/graphics/drawscope/DrawScope;JJJJLandroidx/compose/ui/graphics/drawscope/DrawStyle;FLandroidx/compose/ui/graphics/ColorFilter;IILjava/lang/Object;)V
   // 460: fload 3
   // 461: fconst_0
   // 462: fcmpl
   // 463: ifle 53f
   // 466: invokestatic androidx/compose/ui/graphics/SkiaBackedPath_skikoKt.Path ()Landroidx/compose/ui/graphics/Path;
   // 469: astore 10
   // 46b: bipush 1
   // 46c: istore 11
   // 46e: ldc_w 176.0
   // 471: fstore 12
   // 473: fload 12
   // 475: ldc_w 336.0
   // 478: fcmpg
   // 479: ifgt 4e0
   // 47c: ldc_w 392.0
   // 47f: ldc_w 12.0
   // 482: ldc2_w 6.283185307179586
   // 485: fload 12
   // 487: ldc_w 176.0
   // 48a: fsub
   // 48b: f2d
   // 48c: dmul
   // 48d: ldc_w 53.333332
   // 490: f2d
   // 491: ddiv
   // 492: invokestatic java/lang/Math.sin (D)D
   // 495: d2f
   // 496: fmul
   // 497: fsub
   // 498: fstore 13
   // 49a: iload 11
   // 49c: ifeq 4be
   // 49f: aload 10
   // 4a1: fload 6
   // 4a3: fload 5
   // 4a5: fload 12
   // 4a7: invokestatic com/auralys/desktop/SplashKt.drawMark$x (FFF)F
   // 4aa: fload 7
   // 4ac: fload 5
   // 4ae: fload 13
   // 4b0: invokestatic com/auralys/desktop/SplashKt.drawMark$y (FFF)F
   // 4b3: invokeinterface androidx/compose/ui/graphics/Path.moveTo (FF)V 3
   // 4b8: bipush 0
   // 4b9: istore 11
   // 4bb: goto 4d7
   // 4be: aload 10
   // 4c0: fload 6
   // 4c2: fload 5
   // 4c4: fload 12
   // 4c6: invokestatic com/auralys/desktop/SplashKt.drawMark$x (FFF)F
   // 4c9: fload 7
   // 4cb: fload 5
   // 4cd: fload 13
   // 4cf: invokestatic com/auralys/desktop/SplashKt.drawMark$y (FFF)F
   // 4d2: invokeinterface androidx/compose/ui/graphics/Path.lineTo (FF)V 3
   // 4d7: fload 12
   // 4d9: fconst_1
   // 4da: fadd
   // 4db: fstore 12
   // 4dd: goto 473
   // 4e0: invokestatic androidx/compose/ui/graphics/SkiaBackedPathMeasure_skikoKt.PathMeasure ()Landroidx/compose/ui/graphics/PathMeasure;
   // 4e3: astore 14
   // 4e5: aload 14
   // 4e7: astore 15
   // 4e9: bipush 0
   // 4ea: istore 16
   // 4ec: aload 15
   // 4ee: aload 10
   // 4f0: bipush 0
   // 4f1: invokeinterface androidx/compose/ui/graphics/PathMeasure.setPath (Landroidx/compose/ui/graphics/Path;Z)V 3
   // 4f6: aload 14
   // 4f8: astore 13
   // 4fa: invokestatic androidx/compose/ui/graphics/SkiaBackedPath_skikoKt.Path ()Landroidx/compose/ui/graphics/Path;
   // 4fd: astore 14
   // 4ff: aload 13
   // 501: fconst_0
   // 502: aload 13
   // 504: invokeinterface androidx/compose/ui/graphics/PathMeasure.getLength ()F 1
   // 509: fload 3
   // 50a: fmul
   // 50b: aload 14
   // 50d: bipush 1
   // 50e: invokeinterface androidx/compose/ui/graphics/PathMeasure.getSegment (FFLandroidx/compose/ui/graphics/Path;Z)Z 5
   // 513: pop
   // 514: aload 0
   // 515: aload 14
   // 517: getstatic com/auralys/desktop/SplashKt.Cream J
   // 51a: fconst_0
   // 51b: new androidx/compose/ui/graphics/drawscope/Stroke
   // 51e: dup
   // 51f: ldc_w 9.0
   // 522: fload 5
   // 524: fmul
   // 525: fconst_0
   // 526: getstatic androidx/compose/ui/graphics/StrokeCap.Companion Landroidx/compose/ui/graphics/StrokeCap$Companion;
   // 529: invokevirtual androidx/compose/ui/graphics/StrokeCap$Companion.getRound-KaPHkGw ()I
   // 52c: bipush 0
   // 52d: aconst_null
   // 52e: bipush 26
   // 530: aconst_null
   // 531: invokespecial androidx/compose/ui/graphics/drawscope/Stroke.<init> (FFIILandroidx/compose/ui/graphics/PathEffect;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 534: checkcast androidx/compose/ui/graphics/drawscope/DrawStyle
   // 537: aconst_null
   // 538: bipush 0
   // 539: bipush 52
   // 53b: aconst_null
   // 53c: invokestatic androidx/compose/ui/graphics/drawscope/DrawScope.drawPath-LG529CI$default (Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/graphics/Path;JFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;IILjava/lang/Object;)V
   // 53f: ldc_w 0.01
   // 542: fload 4
   // 544: fcmpg
   // 545: ifgt 559
   // 548: fload 4
   // 54a: ldc_w 0.99
   // 54d: fcmpg
   // 54e: ifgt 555
   // 551: bipush 1
   // 552: goto 55a
   // 555: bipush 0
   // 556: goto 55a
   // 559: bipush 0
   // 55a: ifeq 7bf
   // 55d: fload 6
   // 55f: fload 5
   // 561: ldc_w 40.0
   // 564: invokestatic com/auralys/desktop/SplashKt.drawMark$x (FFF)F
   // 567: ldc_w 380.0
   // 56a: fload 5
   // 56c: fmul
   // 56d: ldc_w 80.0
   // 570: fload 5
   // 572: fmul
   // 573: fadd
   // 574: fload 4
   // 576: fmul
   // 577: fadd
   // 578: fstore 10
   // 57a: getstatic androidx/compose/ui/graphics/Brush.Companion Landroidx/compose/ui/graphics/Brush$Companion;
   // 57d: bipush 3
   // 57e: anewarray 563
   // 581: astore 12
   // 583: aload 12
   // 585: bipush 0
   // 586: getstatic androidx/compose/ui/graphics/Color.Companion Landroidx/compose/ui/graphics/Color$Companion;
   // 589: invokevirtual androidx/compose/ui/graphics/Color$Companion.getTransparent-0d7_KjU ()J
   // 58c: invokestatic androidx/compose/ui/graphics/Color.box-impl (J)Landroidx/compose/ui/graphics/Color;
   // 58f: aastore
   // 590: aload 12
   // 592: bipush 1
   // 593: getstatic androidx/compose/ui/graphics/Color.Companion Landroidx/compose/ui/graphics/Color$Companion;
   // 596: invokevirtual androidx/compose/ui/graphics/Color$Companion.getWhite-0d7_KjU ()J
   // 599: ldc_w 0.55
   // 59c: fconst_0
   // 59d: fconst_0
   // 59e: fconst_0
   // 59f: bipush 14
   // 5a1: aconst_null
   // 5a2: invokestatic androidx/compose/ui/graphics/Color.copy-wmQWz5c$default (JFFFFILjava/lang/Object;)J
   // 5a5: invokestatic androidx/compose/ui/graphics/Color.box-impl (J)Landroidx/compose/ui/graphics/Color;
   // 5a8: aastore
   // 5a9: aload 12
   // 5ab: bipush 2
   // 5ac: getstatic androidx/compose/ui/graphics/Color.Companion Landroidx/compose/ui/graphics/Color$Companion;
   // 5af: invokevirtual androidx/compose/ui/graphics/Color$Companion.getTransparent-0d7_KjU ()J
   // 5b2: invokestatic androidx/compose/ui/graphics/Color.box-impl (J)Landroidx/compose/ui/graphics/Color;
   // 5b5: aastore
   // 5b6: aload 12
   // 5b8: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 5bb: fload 10
   // 5bd: ldc_w 60.0
   // 5c0: fload 5
   // 5c2: fmul
   // 5c3: fsub
   // 5c4: fstore 12
   // 5c6: fload 7
   // 5c8: fload 5
   // 5ca: ldc_w 150.0
   // 5cd: invokestatic com/auralys/desktop/SplashKt.drawMark$y (FFF)F
   // 5d0: fstore 13
   // 5d2: bipush 0
   // 5d3: istore 14
   // 5d5: fload 12
   // 5d7: fstore 15
   // 5d9: fload 13
   // 5db: fstore 16
   // 5dd: bipush 0
   // 5de: istore 17
   // 5e0: fload 15
   // 5e2: invokestatic java/lang/Float.floatToRawIntBits (F)I
   // 5e5: i2l
   // 5e6: lstore 18
   // 5e8: fload 16
   // 5ea: invokestatic java/lang/Float.floatToRawIntBits (F)I
   // 5ed: i2l
   // 5ee: lstore 20
   // 5f0: lload 18
   // 5f2: bipush 32
   // 5f4: lshl
   // 5f5: lload 20
   // 5f7: ldc2_w 4294967295
   // 5fa: land
   // 5fb: lor
   // 5fc: invokestatic androidx/compose/ui/geometry/Offset.constructor-impl (J)J
   // 5ff: fload 10
   // 601: ldc_w 10.0
   // 604: fload 5
   // 606: fmul
   // 607: fadd
   // 608: fstore 12
   // 60a: fload 7
   // 60c: fload 5
   // 60e: ldc_w 330.0
   // 611: invokestatic com/auralys/desktop/SplashKt.drawMark$y (FFF)F
   // 614: fstore 13
   // 616: bipush 0
   // 617: istore 14
   // 619: fload 12
   // 61b: fstore 15
   // 61d: fload 13
   // 61f: fstore 16
   // 621: bipush 0
   // 622: istore 17
   // 624: fload 15
   // 626: invokestatic java/lang/Float.floatToRawIntBits (F)I
   // 629: i2l
   // 62a: lstore 18
   // 62c: fload 16
   // 62e: invokestatic java/lang/Float.floatToRawIntBits (F)I
   // 631: i2l
   // 632: lstore 20
   // 634: lload 18
   // 636: bipush 32
   // 638: lshl
   // 639: lload 20
   // 63b: ldc2_w 4294967295
   // 63e: land
   // 63f: lor
   // 640: invokestatic androidx/compose/ui/geometry/Offset.constructor-impl (J)J
   // 643: bipush 0
   // 644: bipush 8
   // 646: aconst_null
   // 647: invokestatic androidx/compose/ui/graphics/Brush$Companion.linearGradient-mHitzGk$default (Landroidx/compose/ui/graphics/Brush$Companion;Ljava/util/List;JJIILjava/lang/Object;)Landroidx/compose/ui/graphics/Brush;
   // 64a: astore 11
   // 64c: aload 0
   // 64d: astore 12
   // 64f: aload 8
   // 651: astore 13
   // 653: getstatic androidx/compose/ui/graphics/ClipOp.Companion Landroidx/compose/ui/graphics/ClipOp$Companion;
   // 656: invokevirtual androidx/compose/ui/graphics/ClipOp$Companion.getIntersect-rtfAjoo ()I
   // 659: istore 14
   // 65b: bipush 0
   // 65c: istore 15
   // 65e: aload 12
   // 660: astore 16
   // 662: bipush 0
   // 663: istore 17
   // 665: aload 16
   // 667: invokeinterface androidx/compose/ui/graphics/drawscope/DrawScope.getDrawContext ()Landroidx/compose/ui/graphics/drawscope/DrawContext; 1
   // 66c: astore 18
   // 66e: bipush 0
   // 66f: istore 19
   // 671: aload 18
   // 673: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.getSize-NH-jbRc ()J 1
   // 678: lstore 20
   // 67a: aload 18
   // 67c: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.getCanvas ()Landroidx/compose/ui/graphics/Canvas; 1
   // 681: invokeinterface androidx/compose/ui/graphics/Canvas.save ()V 1
   // 686: nop
   // 687: aload 18
   // 689: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.getTransform ()Landroidx/compose/ui/graphics/drawscope/DrawTransform; 1
   // 68e: astore 22
   // 690: bipush 0
   // 691: istore 23
   // 693: aload 22
   // 695: aload 13
   // 697: iload 14
   // 699: invokeinterface androidx/compose/ui/graphics/drawscope/DrawTransform.clipPath-mtrdD-E (Landroidx/compose/ui/graphics/Path;I)V 3
   // 69e: nop
   // 69f: aload 16
   // 6a1: astore 24
   // 6a3: bipush 0
   // 6a4: istore 25
   // 6a6: aload 9
   // 6a8: checkcast java/lang/Iterable
   // 6ab: astore 26
   // 6ad: bipush 0
   // 6ae: istore 27
   // 6b0: aload 26
   // 6b2: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 6b7: astore 28
   // 6b9: aload 28
   // 6bb: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 6c0: ifeq 786
   // 6c3: aload 28
   // 6c5: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 6ca: astore 29
   // 6cc: aload 29
   // 6ce: checkcast kotlin/Pair
   // 6d1: astore 30
   // 6d3: bipush 0
   // 6d4: istore 31
   // 6d6: aload 30
   // 6d8: invokevirtual kotlin/Pair.component1 ()Ljava/lang/Object;
   // 6db: checkcast java/lang/Number
   // 6de: invokevirtual java/lang/Number.floatValue ()F
   // 6e1: fstore 32
   // 6e3: aload 30
   // 6e5: invokevirtual kotlin/Pair.component2 ()Ljava/lang/Object;
   // 6e8: checkcast java/lang/Number
   // 6eb: invokevirtual java/lang/Number.floatValue ()F
   // 6ee: fstore 33
   // 6f0: aload 24
   // 6f2: aload 11
   // 6f4: fload 6
   // 6f6: fload 5
   // 6f8: ldc_w 60.0
   // 6fb: invokestatic com/auralys/desktop/SplashKt.drawMark$x (FFF)F
   // 6fe: fstore 34
   // 700: fload 7
   // 702: fload 5
   // 704: fload 32
   // 706: invokestatic com/auralys/desktop/SplashKt.drawMark$y (FFF)F
   // 709: fstore 35
   // 70b: bipush 0
   // 70c: istore 36
   // 70e: fload 34
   // 710: fstore 37
   // 712: fload 35
   // 714: fstore 38
   // 716: bipush 0
   // 717: istore 39
   // 719: fload 37
   // 71b: invokestatic java/lang/Float.floatToRawIntBits (F)I
   // 71e: i2l
   // 71f: lstore 40
   // 721: fload 38
   // 723: invokestatic java/lang/Float.floatToRawIntBits (F)I
   // 726: i2l
   // 727: lstore 42
   // 729: lload 40
   // 72b: bipush 32
   // 72d: lshl
   // 72e: lload 42
   // 730: ldc2_w 4294967295
   // 733: land
   // 734: lor
   // 735: invokestatic androidx/compose/ui/geometry/Offset.constructor-impl (J)J
   // 738: ldc_w 392.0
   // 73b: fload 5
   // 73d: fmul
   // 73e: fstore 34
   // 740: fload 33
   // 742: fload 32
   // 744: fsub
   // 745: fload 5
   // 747: fmul
   // 748: fstore 35
   // 74a: bipush 0
   // 74b: istore 36
   // 74d: fload 34
   // 74f: fstore 37
   // 751: fload 35
   // 753: fstore 38
   // 755: bipush 0
   // 756: istore 39
   // 758: fload 37
   // 75a: invokestatic java/lang/Float.floatToRawIntBits (F)I
   // 75d: i2l
   // 75e: lstore 40
   // 760: fload 38
   // 762: invokestatic java/lang/Float.floatToRawIntBits (F)I
   // 765: i2l
   // 766: lstore 42
   // 768: lload 40
   // 76a: bipush 32
   // 76c: lshl
   // 76d: lload 42
   // 76f: ldc2_w 4294967295
   // 772: land
   // 773: lor
   // 774: invokestatic androidx/compose/ui/geometry/Size.constructor-impl (J)J
   // 777: fconst_0
   // 778: aconst_null
   // 779: aconst_null
   // 77a: bipush 0
   // 77b: bipush 120
   // 77d: aconst_null
   // 77e: invokestatic androidx/compose/ui/graphics/drawscope/DrawScope.drawRect-AsUm42w$default (Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/graphics/Brush;JJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;IILjava/lang/Object;)V
   // 781: nop
   // 782: nop
   // 783: goto 6b9
   // 786: nop
   // 787: nop
   // 788: nop
   // 789: aload 18
   // 78b: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.getCanvas ()Landroidx/compose/ui/graphics/Canvas; 1
   // 790: invokeinterface androidx/compose/ui/graphics/Canvas.restore ()V 1
   // 795: aload 18
   // 797: lload 20
   // 799: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.setSize-uvyYCjk (J)V 3
   // 79e: goto 7bb
   // 7a1: astore 22
   // 7a3: aload 18
   // 7a5: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.getCanvas ()Landroidx/compose/ui/graphics/Canvas; 1
   // 7aa: invokeinterface androidx/compose/ui/graphics/Canvas.restore ()V 1
   // 7af: aload 18
   // 7b1: lload 20
   // 7b3: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.setSize-uvyYCjk (J)V 3
   // 7b8: aload 22
   // 7ba: athrow
   // 7bb: nop
   // 7bc: nop
   // 7bd: nop
   // 7be: nop
   // 7bf: return
}

fun `SplashContent$lambda$9`(`$skipped$delegate`: MutableState<java.lang.Boolean>): Boolean {
   return (`$skipped$delegate` as State).getValue() as java.lang.Boolean;
}

fun `SplashContent$lambda$10`(`$skipped$delegate`: MutableState<java.lang.Boolean>, var1: Boolean) {
   `$skipped$delegate`.setValue(var1);
}

fun `drawMark$x`(ox: Float, s: Float, v: Float): Float {
   return ox + v * s;
}

fun `drawMark$y`(oy: Float, s: Float, v: Float): Float {
   return oy + v * s;
}

fun `SplashWindow$lambda$1$0`(): Unit {
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1513973092, startOffset = 3487, endOffset = 3553)
fun `SplashWindow$lambda$2`(
   `$onExit`: Function0, `$onDone`: Function0, `$seeThrough`: Boolean, `$this$Window`: FrameWindowScope, `$composer`: Composer, `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C80@3497L50:Splash.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1513973092, `$changed`, -1, "com.auralys.desktop.SplashWindow.<anonymous> (Splash.kt:80)");
      }

      SplashContent(`$onExit`, `$onDone`, !`$seeThrough`, `$composer`, 0, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `SplashWindow$lambda$3`(`$onExit`: Function0, `$onDone`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   SplashWindow(`$onExit`, `$onDone`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `SplashContent$lambda$0$0`(): Unit {
   return Unit.INSTANCE;
}

fun `SplashContent$lambda$13$0`(`$exit`: Animatable, `$this$graphicsLayer`: GraphicsLayerScope): Unit {
   `$this$graphicsLayer`.setAlpha(1.0F - (`$exit`.getValue() as java.lang.Number).floatValue());
   val s: Float = 1.0F + 0.08F * (`$exit`.getValue() as java.lang.Number).floatValue();
   `$this$graphicsLayer`.setScaleX(s);
   `$this$graphicsLayer`.setScaleY(s);
   return Unit.INSTANCE;
}

fun `SplashContent$lambda$14$0$0`(`$glow`: Animatable, `$this$graphicsLayer`: GraphicsLayerScope): Unit {
   `$this$graphicsLayer`.setAlpha((`$glow`.getValue() as java.lang.Number).floatValue() * 0.9F);
   return Unit.INSTANCE;
}

fun `SplashContent$lambda$14$1$0`(`$bands`: java.util.List, `$bar`: Animatable, `$wave`: Animatable, `$glint`: Animatable, `$this$Canvas`: DrawScope): Unit {
   val `$this$map$iv`: java.lang.Iterable = `$bands`;
   val `destination$iv$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(`$bands`, 10));

   for (Object item$iv$iv : $this$map$iv) {
      `destination$iv$iv`.add(((`item$iv$iv` as Animatable).getValue() as java.lang.Number).floatValue());
   }

   drawMark(
      `$this$Canvas`,
      `destination$iv$iv` as MutableList<java.lang.Float>,
      (`$bar`.getValue() as java.lang.Number).floatValue(),
      (`$wave`.getValue() as java.lang.Number).floatValue(),
      (`$glint`.getValue() as java.lang.Number).floatValue()
   );
   return Unit.INSTANCE;
}

fun `SplashContent$lambda$14$2$0$0`(`$name`: Animatable, `$this$graphicsLayer`: GraphicsLayerScope): Unit {
   `$this$graphicsLayer`.setAlpha((`$name`.getValue() as java.lang.Number).floatValue());
   `$this$graphicsLayer`.setTranslationY((1.0F - (`$name`.getValue() as java.lang.Number).floatValue()) * 10.0F);
   return Unit.INSTANCE;
}

fun `SplashContent$lambda$15`(
   `$onExit`: Function0, `$onDone`: Function0, `$solid`: Boolean, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int
): Unit {
   SplashContent(`$onExit`, `$onDone`, `$solid`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

@JvmSynthetic
fun `access$getSmooth$p`(): CubicBezierEasing {
   return Smooth;
}

@JvmSynthetic
fun `access$SplashContent$lambda$9`(`$skipped$delegate`: MutableState): Boolean {
   return SplashContent$lambda$9(`$skipped$delegate`);
}

@JvmSynthetic
fun `access$SplashContent$lambda$10`(`$skipped$delegate`: MutableState, var1: Boolean) {
   SplashContent$lambda$10(`$skipped$delegate`, var1);
}
