
package com.auralys.desktop.poster

import androidx.compose.foundation.CanvasKt
import androidx.compose.foundation.layout.SizeKt
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.CompositionLocal
import androidx.compose.runtime.DisposableEffectResult
import androidx.compose.runtime.DisposableEffectScope
import androidx.compose.runtime.EffectsKt
import androidx.compose.runtime.IntState
import androidx.compose.runtime.MutableIntState
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.SnapshotIntStateKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.platform.CompositionLocalsKt
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.font.FontFamily.Resolver
import androidx.compose.ui.unit.DensityKt
import androidx.compose.ui.unit.LayoutDirection
import com.auralys.desktop.Quality
import com.auralys.desktop.Skin
import com.auralys.desktop.SkinKt
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1799486649, startOffset = 4023, endOffset = 5748)
internal fun PosterCanvasImpl(state: PosterState, modifier: Modifier, showHandles: Boolean = ..., export: Boolean = ..., level: Int = ...) {
   `$composer` = `$composer`.startRestartGroup(-1799486649);
   ComposerKt.sourceInformation(
      `$composer`,
      "C(PosterCanvasImpl)N(state,modifier,showHandles,export,level)78@4201L7,80@4337L84,81@4440L62,82@4533L33,82@4507L59,84@4612L51,85@4693L33,85@4668L58,86@4744L33,105@5438L7,106@5481L265,106@5450L296:PosterCanvas.kt#jtpkeh"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(state) else `$composer`.changedInstance(state))) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 32 else 16;
   }

   if ((var7 and 4) != 0) {
      `$dirty` |= 384;
   } else if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(showHandles)) 256 else 128;
   }

   if ((var7 and 8) != 0) {
      `$dirty` |= 3072;
   } else if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(export)) 2048 else 1024;
   }

   if ((var7 and 16) != 0) {
      `$dirty` |= 24576;
   } else if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changed(level)) 16384 else 8192;
   }

   if (`$composer`.shouldExecute((`$dirty` and 9363) != 9362, `$dirty` and 1)) {
      if ((var7 and 4) != 0) {
         showHandles = false;
      }

      if ((var7 and 8) != 0) {
         export = false;
      }

      if ((var7 and 16) != 0) {
         level = -1;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1799486649, `$dirty`, -1, "com.auralys.desktop.poster.PosterCanvasImpl (PosterCanvas.kt:77)");
      }

      val measurer: CompositionLocal = CompositionLocalsKt.getLocalFontFamilyResolver() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `ready$delegate`: PosterAssets = (PosterAssets)`$composer`.consume(measurer);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val resolver: Resolver = `ready$delegate` as Resolver;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1565160731, "CC(remember):PosterCanvas.kt#9igjgp");
      val var32: Boolean = `$composer`.changed(resolver);
      var skin: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (!var32 && skin != Composer.Companion.getEmpty()) {
         var10000 = skin;
      } else {
         val `invalid$iv`: Any = new TextMeasurer(resolver, DensityKt.Density$default(1.0F, 0.0F, 2, null), LayoutDirection.Ltr, 128);
         `$composer`.updateRememberedValue(`invalid$iv`);
         var10000 = `invalid$iv`;
      }

      val painter: TextMeasurer = var10000 as TextMeasurer;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1565164005, "CC(remember):PosterCanvas.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changed(painter) or (`$dirty` and 7168) == 2048;
      var `it$ivx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var10000 = `it$ivx`;
      } else {
         val `$i$f$cache`: Any = new PosterPainter(painter, export);
         `$composer`.updateRememberedValue(`$i$f$cache`);
         var10000 = `$i$f$cache`;
      }

      val var29: PosterPainter = var10000 as PosterPainter;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = var29;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1565166952, "CC(remember):PosterCanvas.kt#9igjgp");
      val `invalid$ivxx`: Boolean = `$composer`.changedInstance(var29);
      `it$ivx` = `$composer`.rememberedValue();
      var var101: Any;
      if (!`invalid$ivxx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var101 = `it$ivx`;
      } else {
         var101 = PosterCanvasKt::PosterCanvasImpl$lambda$2$0;
         var10000 = var29;
         `$composer`.updateRememberedValue(var101);
         var101 = var101;
      }

      val var30: Function1 = var101 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.DisposableEffect(var10000, var30, `$composer`, 0);
      val var31: PosterPhoto = state.getPhoto();
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1565169498, "CC(remember):PosterCanvas.kt#9igjgp");
      val `invalid$ivxxx`: Boolean = `$composer`.changed(var31);
      var `it$ivxx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivxxx` && `it$ivxx` != Composer.Companion.getEmpty()) {
         var10000 = `it$ivxx`;
      } else {
         val `value$iv`: Any = if (var31 != null) new PosterAssets(var31) else null;
         `$composer`.updateRememberedValue(`value$iv`);
         var10000 = `value$iv`;
      }

      `ready$delegate` = var10000 as PosterAssets;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = `ready$delegate`;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1565172072, "CC(remember):PosterCanvas.kt#9igjgp");
      val `invalid$ivxxxx`: Boolean = `$composer`.changedInstance(`ready$delegate`);
      `it$ivxx` = `$composer`.rememberedValue();
      if (!`invalid$ivxxxx` && `it$ivxx` != Composer.Companion.getEmpty()) {
         var101 = `it$ivxx`;
      } else {
         var101 = PosterCanvasKt::PosterCanvasImpl$lambda$4$0;
         var10000 = `ready$delegate`;
         `$composer`.updateRememberedValue(var101);
         var101 = var101;
      }

      val var38: Function1 = var101 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.DisposableEffect(var10000, var38, `$composer`, PosterAssets.$stable);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1565173704, "CC(remember):PosterCanvas.kt#9igjgp");
      var `it$ivxxx`: Any = `$composer`.rememberedValue();
      if (`it$ivxxx` === Composer.Companion.getEmpty()) {
         val var83: Any = SnapshotIntStateKt.mutableIntStateOf(0);
         `$composer`.updateRememberedValue(var83);
         var10000 = var83;
      } else {
         var10000 = `it$ivxxx`;
      }

      skin = var10000 as MutableIntState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      if (`ready$delegate` == null) {
         `$composer`.startReplaceGroup(1276406203);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(1275819993);
         ComposerKt.sourceInformation(`$composer`, "");
         if (export) {
            `$composer`.startReplaceGroup(1275824271);
            `$composer`.endReplaceGroup();
            `ready$delegate`.buildAllNow();
         } else {
            `$composer`.startReplaceGroup(1275888999);
            ComposerKt.sourceInformation(`$composer`, "91@4911L112,91@4888L135,96@5103L293,96@5073L323");
            var10000 = `ready$delegate`;
            ComposerKt.sourceInformationMarkerStart(`$composer`, 1565179127, "CC(remember):PosterCanvas.kt#9igjgp");
            val `invalid$ivxxxxx`: Boolean = `$composer`.changedInstance(`ready$delegate`);
            `it$ivxxx` = `$composer`.rememberedValue();
            if (!`invalid$ivxxxxx` && `it$ivxxx` != Composer.Companion.getEmpty()) {
               var101 = `it$ivxxx`;
            } else {
               var101 = (
                  new Function2<CoroutineScope, Continuation<? super Unit>, Object>(`ready$delegate`, (MutableIntState)skin, null) {
                     int label;

                     {
                        super(2, `$completionx`);
                        this.$assets = `$assets`;
                        this.$ready$delegate = `$ready$delegate`;
                     }

                     public final Object invokeSuspend(Object $result) {
                        val var3: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure(`$result`);
                              val var10000: CoroutineContext = Dispatchers.getDefault() as CoroutineContext;
                              val var10001: Function2 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$assets, null) {
                                 int label;

                                 {
                                    super(2, `$completionx`);
                                    this.$assets = `$assets`;
                                 }

                                 public final Object invokeSuspend(Object $result) {
                                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                       case 0:
                                          ResultKt.throwOnFailure(`$result`);
                                          this.$assets.buildPhoto();
                                          return Unit.INSTANCE;
                                       default:
                                          throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                 }

                                 public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                    return (new <anonymous constructor>(this.$assets, `$completion`)) as Continuation<Unit>;
                                 }

                                 public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                    return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                                 }
                              }) as Function2;
                              val var10002: Continuation = this as Continuation;
                              this.label = 1;
                              if (BuildersKt.withContext(var10000, var10001, var10002) === var3) {
                                 return var3;
                              }
                              break;
                           case 1:
                              ResultKt.throwOnFailure(`$result`);
                              break;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        PosterCanvasKt.access$PosterCanvasImpl$lambda$7(
                           this.$ready$delegate, PosterCanvasKt.access$PosterCanvasImpl$lambda$6(this.$ready$delegate) + 1
                        );
                        return Unit.INSTANCE;
                     }

                     public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (new <anonymous constructor>(this.$assets, this.$ready$delegate, `$completion`)) as Continuation<Unit>;
                     }

                     public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                     }
                  }
               ) as Function2;
               var10000 = `ready$delegate`;
               `$composer`.updateRememberedValue(var101);
               var101 = var101;
            }

            skin = var101 as Function2;
            ComposerKt.sourceInformationMarkerEnd(`$composer`);
            EffectsKt.LaunchedEffect(var10000, (Function2)skin, `$composer`, PosterAssets.$stable);
            skin = state.getCutout();
            var10000 = `ready$delegate`;
            var101 = skin;
            ComposerKt.sourceInformationMarkerStart(`$composer`, 1565185452, "CC(remember):PosterCanvas.kt#9igjgp");
            val `invalid$ivxxxxxx`: Boolean = `$composer`.changed((skin as java.lang.Enum).ordinal()) or `$composer`.changedInstance(`ready$delegate`);
            val `it$ivxxxx`: Any = `$composer`.rememberedValue();
            val var10002: Any;
            if (!`invalid$ivxxxxxx` && `it$ivxxxx` != Composer.Companion.getEmpty()) {
               var10002 = `it$ivxxxx`;
            } else {
               val var26: Function2 = (
                  new Function2<CoroutineScope, Continuation<? super Unit>, Object>((CutoutPhase)skin, `ready$delegate`, (MutableIntState)skin, null) {
                     int label;

                     {
                        super(2, `$completionx`);
                        this.$phase = `$phase`;
                        this.$assets = `$assets`;
                        this.$ready$delegate = `$ready$delegate`;
                     }

                     public final Object invokeSuspend(Object $result) {
                        val var3: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure(`$result`);
                              if (this.$phase === CutoutPhase.RUNNING) {
                                 return Unit.INSTANCE;
                              }

                              val var10000: CoroutineContext = Dispatchers.getDefault() as CoroutineContext;
                              val var10001: Function2 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$assets, null) {
                                 int label;

                                 {
                                    super(2, `$completionx`);
                                    this.$assets = `$assets`;
                                 }

                                 public final Object invokeSuspend(Object $result) {
                                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                       case 0:
                                          ResultKt.throwOnFailure(`$result`);
                                          this.$assets.getCutout().buildFull();
                                          return Unit.INSTANCE;
                                       default:
                                          throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                 }

                                 public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                    return (new <anonymous constructor>(this.$assets, `$completion`)) as Continuation<Unit>;
                                 }

                                 public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                    return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                                 }
                              }) as Function2;
                              val var10002: Continuation = this as Continuation;
                              this.label = 1;
                              if (BuildersKt.withContext(var10000, var10001, var10002) === var3) {
                                 return var3;
                              }
                              break;
                           case 1:
                              ResultKt.throwOnFailure(`$result`);
                              break;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        PosterCanvasKt.access$PosterCanvasImpl$lambda$7(
                           this.$ready$delegate, PosterCanvasKt.access$PosterCanvasImpl$lambda$6(this.$ready$delegate) + 1
                        );
                        return Unit.INSTANCE;
                     }

                     public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (new <anonymous constructor>(this.$phase, this.$assets, this.$ready$delegate, `$completion`)) as Continuation<Unit>;
                     }

                     public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                     }
                  }
               ) as Function2;
               var10000 = `ready$delegate`;
               var101 = skin;
               `$composer`.updateRememberedValue(var26);
               var10002 = var26;
            }

            `it$ivx` = var10002 as Function2;
            ComposerKt.sourceInformationMarkerEnd(`$composer`);
            EffectsKt.LaunchedEffect(var10000, var101, (Function2)`it$ivx`, `$composer`, PosterAssets.$stable);
            `$composer`.endReplaceGroup();
         }

         `$composer`.endReplaceGroup();
      }

      `it$ivx` = SkinKt.getLocalSkin();
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `it$ivxxxx`: Any = `$composer`.consume((CompositionLocal)`it$ivx`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      skin = `it$ivxxxx` as Skin;
      var10000 = SizeKt.fillMaxSize$default(modifier, 0.0F, 1, null);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1565197520, "CC(remember):PosterCanvas.kt#9igjgp");
      val `invalid$ivxxxxxx`: Boolean = (`$dirty` and '\ue000') == 16384 or (`$dirty` and 7168) == 2048 or `$composer`.changedInstance(var29) or (
         (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(state)
      ) or `$composer`.changedInstance(`ready$delegate`) or (`$dirty` and 896) == 256 or `$composer`.changed(skin);
      `it$ivxxxx` = `$composer`.rememberedValue();
      if (!`invalid$ivxxxxxx` && `it$ivxxxx` != Composer.Companion.getEmpty()) {
         var101 = `it$ivxxxx`;
      } else {
         var101 = PosterCanvasKt::PosterCanvasImpl$lambda$10$0;
         `$composer`.updateRememberedValue(var101);
         var101 = var101;
      }

      `it$ivx` = var101 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      CanvasKt.Canvas((Modifier)var10000, (Function1)`it$ivx`, `$composer`, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var100: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var100 != null) {
      var100.updateScope(PosterCanvasKt::PosterCanvasImpl$lambda$11);
   }
}

fun `PosterCanvasImpl$lambda$6`(`$ready$delegate`: MutableIntState): Int {
   return (`$ready$delegate` as IntState).getIntValue();
}

fun `PosterCanvasImpl$lambda$7`(`$ready$delegate`: MutableIntState, var1: Int) {
   `$ready$delegate`.setIntValue(var1);
}

fun `PosterCanvasImpl$lambda$2$0`(`$painter`: PosterPainter, `$this$DisposableEffect`: DisposableEffectScope): DisposableEffectResult {
   return new PosterCanvasKt$PosterCanvasImpl$lambda$2$0$$inlined$onDispose$1(`$painter`);
}

fun `PosterCanvasImpl$lambda$4$0`(`$assets`: PosterAssets, `$this$DisposableEffect`: DisposableEffectScope): DisposableEffectResult {
   return new PosterCanvasKt$PosterCanvasImpl$lambda$4$0$$inlined$onDispose$1(`$assets`);
}

fun `PosterCanvasImpl$lambda$10$0`(
   `$level`: Int,
   `$export`: Boolean,
   `$painter`: PosterPainter,
   `$state`: PosterState,
   `$assets`: PosterAssets,
   `$showHandles`: Boolean,
   `$skin`: Skin,
   `$ready$delegate`: MutableIntState,
   `$this$Canvas`: DrawScope
): Unit {
   PosterCanvasImpl$lambda$6(`$ready$delegate`);
   val var10000: Int;
   if (`$level` >= 0) {
      var10000 = `$level`;
   } else if (`$export`) {
      var10000 = 0;
   } else {
      var `$this$PosterCanvasImpl_u24lambda_u2410_u240_u240`: Any;
      try {
         `$this$PosterCanvasImpl_u24lambda_u2410_u240_u240` = Result.constructor-impl(Quality.INSTANCE.getLevel());
      } catch (var13: java.lang.Throwable) {
         `$this$PosterCanvasImpl_u24lambda_u2410_u240_u240` = Result.constructor-impl(ResultKt.createFailure(var13));
      }

      var10000 = ((if (Result.isFailure-impl(`$this$PosterCanvasImpl_u24lambda_u2410_u240_u240`)) 0 else `$this$PosterCanvasImpl_u24lambda_u2410_u240_u240`) as java.lang.Number)
         .intValue();
   }

   `$painter`.draw-_GLGcWc(`$this$Canvas`, `$state`, `$assets`, `$showHandles`, var10000, if (`$export`) null else Color.box-impl(`$skin`.getBg-0d7_KjU()));
   return Unit.INSTANCE;
}

fun `PosterCanvasImpl$lambda$11`(
   `$state`: PosterState,
   `$modifier`: Modifier,
   `$showHandles`: Boolean,
   `$export`: Boolean,
   `$level`: Int,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   PosterCanvasImpl(
      `$state`, `$modifier`, `$showHandles`, `$export`, `$level`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`
   );
   return Unit.INSTANCE;
}

@JvmSynthetic
fun `access$PosterCanvasImpl$lambda$6`(`$ready$delegate`: MutableIntState): Int {
   return PosterCanvasImpl$lambda$6(`$ready$delegate`);
}

@JvmSynthetic
fun `access$PosterCanvasImpl$lambda$7`(`$ready$delegate`: MutableIntState, var1: Int) {
   PosterCanvasImpl$lambda$7(`$ready$delegate`, var1);
}
