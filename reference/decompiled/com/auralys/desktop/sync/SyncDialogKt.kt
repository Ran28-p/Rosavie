
package com.auralys.desktop.sync

import androidx.compose.foundation.BackgroundKt
import androidx.compose.foundation.CanvasKt
import androidx.compose.foundation.ScrollKt
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxKt
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxScopeInstance
import androidx.compose.foundation.layout.ColumnKt
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ColumnScopeInstance
import androidx.compose.foundation.layout.PaddingKt
import androidx.compose.foundation.layout.SizeKt
import androidx.compose.foundation.layout.Arrangement.Vertical
import androidx.compose.foundation.shape.RoundedCornerShapeKt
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
import androidx.compose.runtime.LongState
import androidx.compose.runtime.MutableLongState
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.SnapshotLongStateKt
import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.State
import androidx.compose.runtime.Updater
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Alignment
import androidx.compose.ui.ComposedModifierKt
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment.Horizontal
import androidx.compose.ui.draw.ClipKt
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import com.auralys.desktop.Overlay
import com.auralys.desktop.OverlayKt
import com.auralys.desktop.Skin
import com.auralys.desktop.SkinKt
import com.auralys.desktop.T
import com.auralys.desktop.WidgetsKt
import com.google.zxing.BarcodeFormat
import com.google.zxing.EncodeHintType
import com.google.zxing.common.BitMatrix
import com.google.zxing.qrcode.QRCodeWriter
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel
import java.lang.runtime.SwitchBootstraps
import java.util.Arrays
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.DelayKt
import kotlinx.coroutines.Dispatchers

public fun openSyncDialog() {
   Overlay.INSTANCE.showDialog(ComposableSingletons$SyncDialogKt.INSTANCE.getLambda$996169581$AuralysDesktop_app());
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1281508201, startOffset = 2082, endOffset = 7496)
public fun SyncDialog(dismiss: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(1281508201);
   ComposerKt.sourceInformation(
      `$composer`,
      "C(SyncDialog)N(dismiss)53@2139L30,54@2188L35,55@2255L16,56@2300L51,56@2276L75,57@2382L97,57@2356L123,64@2627L99,64@2605L121,65@2752L7:SyncDialog.kt#ejie6d"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(dismiss)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1281508201, `$dirty`, -1, "com.auralys.desktop.sync.SyncDialog (SyncDialog.kt:52)");
      }

      ComposerKt.sourceInformationMarkerStart(`$composer`, -1126230937, "CC(remember):SyncDialog.kt#9igjgp");
      val `$composer$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`$composer$iv` === Composer.Companion.getEmpty()) {
         val var35: Any = SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
         `$composer`.updateRememberedValue(var35);
         var10000 = var35;
      } else {
         var10000 = `$composer$iv`;
      }

      val session: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val `state$delegate`: Int = SyncDialog$lambda$1(session);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1126229364, "CC(remember):SyncDialog.kt#9igjgp");
      val var26: Boolean = `$composer`.changed(`state$delegate`);
      var `it$ivx`: Any = `$composer`.rememberedValue();
      if (!var26 && `it$ivx` != Composer.Companion.getEmpty()) {
         var10000 = `it$ivx`;
      } else {
         val var45: Any = new SyncSession(null, null, 0L, 0L, 0, 31, null);
         `$composer`.updateRememberedValue(var45);
         var10000 = var45;
      }

      val var19: SyncSession = var10000 as SyncSession;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var18: State = SnapshotStateKt.collectAsState(var19.getState(), null, `$composer`, 0, 1);
      var10000 = var19;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1126225764, "CC(remember):SyncDialog.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changedInstance(var19);
      `it$ivx` = `$composer`.rememberedValue();
      var var56: Any;
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var56 = `it$ivx`;
      } else {
         var56 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var19, null) {
            int label;

            {
               super(2, `$completionx`);
               this.$session = `$session`;
            }

            public final Object invokeSuspend(Object $result) {
               val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     val var10000: CoroutineContext = Dispatchers.getIO() as CoroutineContext;
                     val var10001: Function2 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$session, null) {
                        int label;

                        {
                           super(2, `$completionx`);
                           this.$session = `$session`;
                        }

                        public final Object invokeSuspend(Object $result) {
                           IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           switch (this.label) {
                              case 0:
                                 ResultKt.throwOnFailure(`$result`);
                                 this.$session.start();
                                 return Unit.INSTANCE;
                              default:
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }
                        }

                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                           return (new <anonymous constructor>(this.$session, `$completion`)) as Continuation<Unit>;
                        }

                        public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                           return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                        }
                     }) as Function2;
                     val var10002: Continuation = this as Continuation;
                     this.label = 1;
                     if (BuildersKt.withContext(var10000, var10001, var10002) === var2) {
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
               return (new <anonymous constructor>(this.$session, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function2;
         var10000 = var19;
         `$composer`.updateRememberedValue(var56);
         var56 = var56;
      }

      val var20: Function2 = var56 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, var20, `$composer`, SyncSession.$stable);
      var10000 = var19;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1126223094, "CC(remember):SyncDialog.kt#9igjgp");
      val `invalid$ivxx`: Boolean = `$composer`.changedInstance(var19);
      `it$ivx` = `$composer`.rememberedValue();
      if (!`invalid$ivxx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var56 = `it$ivx`;
      } else {
         var56 = SyncDialogKt::SyncDialog$lambda$6$0;
         var10000 = var19;
         `$composer`.updateRememberedValue(var56);
         var56 = var56;
      }

      val var21: Function1 = var56 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.DisposableEffect(var10000, var21, `$composer`, SyncSession.$stable);
      var10000 = SyncDialog$lambda$4(var18);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1126215252, "CC(remember):SyncDialog.kt#9igjgp");
      val `invalid$ivxxx`: Boolean = `$composer`.changed(var18);
      `it$ivx` = `$composer`.rememberedValue();
      if (!`invalid$ivxxx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var56 = `it$ivx`;
      } else {
         var56 = (
            new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var18, null) {
               int label;

               {
                  super(2, `$completionx`);
                  this.$state$delegate = `$state$delegate`;
               }

               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure(`$result`);
                        Overlay.INSTANCE
                           .setBusy(
                              SyncDialogKt.access$SyncDialog$lambda$4(this.$state$delegate) is SyncUi.Connected
                                 || SyncDialogKt.access$SyncDialog$lambda$4(this.$state$delegate) is SyncUi.Preview
                                 || SyncDialogKt.access$SyncDialog$lambda$4(this.$state$delegate) is SyncUi.Applying
                           );
                        return Unit.INSTANCE;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (new <anonymous constructor>(this.$state$delegate, `$completion`)) as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }
            }
         ) as Function2;
         `$composer`.updateRememberedValue(var56);
         var56 = var56;
      }

      val var22: Function2 = var56 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, var22, `$composer`, 0);
      val var24: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val var44: Any = `$composer`.consume(var24);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var23: Skin = var44 as Skin;
      val var25: SyncUi = SyncDialog$lambda$4(var18);
      switch (SwitchBootstraps.typeSwitch<"typeSwitch",SyncUi.Idle,SyncUi.Waiting,SyncUi.Connected,SyncUi.Preview,SyncUi.Applying,SyncUi.Done,SyncUi.Declined,SyncUi.Failed>(
         s, 0
      )) {
         case 0:
            `$composer`.startReplaceGroup(-1126208899);
            ComposerKt.sourceInformation(`$composer`, "69@2884L26,69@2826L84");
            OverlayKt.DialogFrame(
               "Sinkron dengan HP",
               "Menyiapkan sambungan…",
               null,
               ComposableLambdaKt.rememberComposableLambda(760477272, true, SyncDialogKt::SyncDialog$lambda$8, `$composer`, 54) as (Composer?, Int?) -> Unit,
               `$composer`,
               3126,
               4
            );
            `$composer`.endReplaceGroup();
            break;
         case 1:
            `$composer`.startReplaceGroup(-1126203980);
            ComposerKt.sourceInformation(`$composer`, "75@3149L701,84@3866L26,72@2953L939");
            OverlayKt.DialogFrame(
               "Sinkron dengan HP",
               "Di Auralys HP, buka Pengaturan > Cadangan & impor > Sinkron dengan Auralys PC, lalu pindai kode ini.",
               ComposableLambdaKt.rememberComposableLambda(-440307998, true, SyncDialogKt::SyncDialog$lambda$9, `$composer`, 54) as (Composer?, Int?) -> Unit,
               ComposableLambdaKt.rememberComposableLambda(641500289, true, SyncDialogKt::SyncDialog$lambda$10, `$composer`, 54) as (Composer?, Int?) -> Unit,
               `$composer`,
               3510,
               0
            );
            `$composer`.endReplaceGroup();
            break;
         case 2:
            `$composer`.startReplaceGroup(-1126173325);
            ComposerKt.sourceInformation(`$composer`, "87@4014L29,87@3937L106");
            OverlayKt.DialogFrame(
               "HP tersambung",
               "${(var25 as SyncUi.Connected).getDevice()} sudah tersambung. Menerima data…",
               null,
               ComposableLambdaKt.rememberComposableLambda(1849418464, true, SyncDialogKt::SyncDialog$lambda$11, `$composer`, 54) as (Composer?, Int?) -> Unit,
               `$composer`,
               3078,
               4
            );
            `$composer`.endReplaceGroup();
            break;
         case 3:
            `$composer`.startReplaceGroup(-1126167327);
            ComposerKt.sourceInformation(`$composer`, "93@4356L903,101@5275L147,90@4086L1336");
            OverlayKt.DialogFrame(
               "Gabungkan data dari ${(var25 as SyncUi.Preview).getDevice()}?",
               if ((var25 as SyncUi.Preview).getCounts().getNothingNew())
                  "Tidak ada data baru dari HP. Lanjutkan agar HP menerima data PC yang belum ada di HP."
                  else
                  "Data dari HP yang akan ditambahkan ke PC:",
               ComposableLambdaKt.rememberComposableLambda(1975528352, true, SyncDialogKt::SyncDialog$lambda$12, `$composer`, 54) as (Composer?, Int?) -> Unit,
               ComposableLambdaKt.rememberComposableLambda(-1237630657, true, SyncDialogKt::SyncDialog$lambda$13, `$composer`, 54) as (Composer?, Int?) -> Unit,
               `$composer`,
               3456,
               0
            );
            `$composer`.endReplaceGroup();
            break;
         case 4:
            `$composer`.startReplaceGroup(-1126124430);
            ComposerKt.sourceInformation(`$composer`, "107@5466L73");
            OverlayKt.DialogFrame(
               "Menggabungkan…",
               "Jangan tutup Auralys hingga selesai.",
               null,
               ComposableSingletons$SyncDialogKt.INSTANCE.getLambda$-29712482$AuralysDesktop_app(),
               `$composer`,
               3126,
               4
            );
            `$composer`.endReplaceGroup();
            break;
         case 5:
            `$composer`.startReplaceGroup(-1126119732);
            ComposerKt.sourceInformation(`$composer`, "113@5727L950,125@6693L41,110@5579L1155");
            OverlayKt.DialogFrame(
               if ((var25 as SyncUi.Done).getWarning() == null) "Sinkron selesai" else "Sebagian selesai",
               (var25 as SyncUi.Done).getWarning(),
               ComposableLambdaKt.rememberComposableLambda(96397406, true, SyncDialogKt::SyncDialog$lambda$14, `$composer`, 54) as (Composer?, Int?) -> Unit,
               ComposableLambdaKt.rememberComposableLambda(1178205693, true, SyncDialogKt::SyncDialog$lambda$15, `$composer`, 54) as (Composer?, Int?) -> Unit,
               `$composer`,
               3456,
               0
            );
            `$composer`.endReplaceGroup();
            break;
         case 6:
            `$composer`.startReplaceGroup(-1126082414);
            ComposerKt.sourceInformation(`$composer`, "128@6842L41,128@6778L105");
            OverlayKt.DialogFrame(
               "Dibatalkan",
               "Tidak ada data yang berubah di PC.",
               null,
               ComposableLambdaKt.rememberComposableLambda(-1908843428, true, SyncDialogKt::SyncDialog$lambda$16, `$composer`, 54) as (Composer?, Int?) -> Unit,
               `$composer`,
               3126,
               4
            );
            `$composer`.endReplaceGroup();
            break;
         case 7:
            `$composer`.startReplaceGroup(-1126077252);
            ComposerKt.sourceInformation(`$composer`, "134@7024L330,141@7370L118,131@6925L563");
            OverlayKt.DialogFrame(
               "Sinkron gagal",
               (var25 as SyncUi.Failed).getMessage(),
               ComposableLambdaKt.rememberComposableLambda(-1782733540, true, SyncDialogKt::SyncDialog$lambda$17, `$composer`, 54) as (Composer?, Int?) -> Unit,
               ComposableLambdaKt.rememberComposableLambda(-700925253, true, SyncDialogKt::SyncDialog$lambda$18, `$composer`, 54) as (Composer?, Int?) -> Unit,
               `$composer`,
               3462,
               0
            );
            `$composer`.endReplaceGroup();
            break;
         default:
            `$composer`.startReplaceGroup(-1126206206);
            `$composer`.endReplaceGroup();
            throw new NoWhenBranchMatchedException();
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var55: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var55 != null) {
      var55.updateScope(SyncDialogKt::SyncDialog$lambda$19);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 646776265, startOffset = 7518, endOffset = 7933)
private fun Countdown(deadline: Long) {
   `$composer` = `$composer`.startRestartGroup(646776265);
   ComposerKt.sourceInformation(`$composer`, "C(Countdown)N(deadline)150@7565L59,151@7654L109,151@7629L134,158@7917L7,158@7826L105:SyncDialog.kt#ejie6d");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(deadline)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(646776265, `$dirty`, -1, "com.auralys.desktop.sync.Countdown (SyncDialog.kt:149)");
      }

      ComposerKt.sourceInformationMarkerStart(`$composer`, -1218265692, "CC(remember):SyncDialog.kt#9igjgp");
      var `it$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var30: Any = SnapshotLongStateKt.mutableLongStateOf(System.currentTimeMillis());
         `$composer`.updateRememberedValue(var30);
         var10000 = var30;
      } else {
         var10000 = `it$iv`;
      }

      val left: MutableLongState = var10000 as MutableLongState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = deadline;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1218262794, "CC(remember):SyncDialog.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      var var36: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         var36 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(left, null) {
            int label;

            {
               super(2, `$completionx`);
               this.$now$delegate = `$now$delegate`;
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
                  SyncDialogKt.access$Countdown$lambda$2(this.$now$delegate, System.currentTimeMillis());
                  var10001 = this as Continuation;
                  this.label = 1;
               } while (DelayKt.delay(1000L, var10001) != var2);

               return var2;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$now$delegate, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function2;
         `$composer`.updateRememberedValue(var36);
         var36 = var36;
      } else {
         var36 = `it$iv`;
      }

      val var19: Function2 = var36 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, var19, `$composer`, 14 and `$dirty`);
      val var20: Long = RangesKt.coerceAtLeast((deadline - Countdown$lambda$1(left)) / (long)1000, 0L);
      `it$iv` = new Object[]{var20 / (long)60, var20 % (long)60};
      var10000 = java.lang.String.format("Sisa waktu %d:%02d", Arrays.copyOf((Object[])`it$iv`, ((Object[])`it$iv`).length));
      val var25: TextStyle = T.INSTANCE.getSmall();
      val var32: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val var16: Any = `$composer`.consume(var32);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      TextKt.Text-Nvy7gAk(
         (java.lang.String)var10000,
         null,
         (var16 as Skin).getMuted-0d7_KjU(),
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
         var25,
         `$composer`,
         0,
         0,
         131066
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var35: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var35 != null) {
      var35.updateScope(SyncDialogKt::Countdown$lambda$4);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1321182801, startOffset = 8095, endOffset = 9128)
private fun QrCode(text: String, size: Dp) {
   `$composer` = `$composer`.startRestartGroup(-1321182801);
   ComposerKt.sourceInformation(`$composer`, "C(QrCode)N(text,size:c#ui.unit.Dp)165@8157L325,174@8487L639:SyncDialog.kt#ejie6d");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(text)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(size)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1321182801, `$dirty`, -1, "com.auralys.desktop.sync.QrCode (SyncDialog.kt:163)");
      }

      ComposerKt.sourceInformationMarkerStart(`$composer`, 1653650164, "CC(remember):SyncDialog.kt#9igjgp");
      val `propagateMinConstraints$iv`: Boolean = (`$dirty` and 14) == 4;
      val `$changed$iv`: Any = `$composer`.rememberedValue();
      var var51: Any;
      if (!`propagateMinConstraints$iv` && `$changed$iv` != Composer.Companion.getEmpty()) {
         var51 = `$changed$iv`;
      } else {
         val `measurePolicy$iv$iv`: Any = new QRCodeWriter()
            .encode(
               text,
               BarcodeFormat.QR_CODE,
               0,
               0,
               MapsKt.mapOf(
                  new Pair[]{
                     TuplesKt.to(EncodeHintType.MARGIN, 0),
                     TuplesKt.to(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.M),
                     TuplesKt.to(EncodeHintType.CHARACTER_SET, "UTF-8")
                  }
               )
            );
         `$composer`.updateRememberedValue(`measurePolicy$iv$iv`);
         var51 = `measurePolicy$iv$iv`;
      }

      val `modifier$iv`: BitMatrix = var51 as BitMatrix;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var45: Modifier = BackgroundKt.background-bw27NRU$default(
         ClipKt.clip(Modifier.Companion as Modifier, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)8)) as Shape),
         Color.Companion.getWhite-0d7_KjU(),
         null,
         2,
         null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val var50: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var45);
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

      val `$this$Layout_u24lambda_u240$iv$iv`: Composer = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var50, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$QrCode_ziNgDLE_u24lambda_u241`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1417793284, "C175@8594L526,175@8566L554:SyncDialog.kt#ejie6d");
      var51 = SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, size);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -92811197, "CC(remember):SyncDialog.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changedInstance(`modifier$iv`);
      val `it$ivx`: Any = `$composer`.rememberedValue();
      var var55: Any;
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var55 = `it$ivx`;
      } else {
         var55 = SyncDialogKt::QrCode_ziNgDLE$lambda$1$0$0;
         `$composer`.updateRememberedValue(var55);
         var55 = var55;
      }

      val var42: Function1 = var55 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      CanvasKt.Canvas((Modifier)var51, var42, `$composer`, 0);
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

   val var54: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var54 != null) {
      var54.updateScope(SyncDialogKt::QrCode_ziNgDLE$lambda$2);
   }
}

fun `SyncDialog$lambda$1`(`$attempt$delegate`: MutableState<Integer>): Int {
   return ((`$attempt$delegate` as State).getValue() as java.lang.Number).intValue();
}

fun `SyncDialog$lambda$2`(`$attempt$delegate`: MutableState<Integer>, var1: Int) {
   `$attempt$delegate`.setValue(var1);
}

fun `SyncDialog$lambda$4`(`$state$delegate`: State<? extends SyncUi>): SyncUi {
   return `$state$delegate`.getValue() as SyncUi;
}

fun `Countdown$lambda$1`(`$now$delegate`: MutableLongState): Long {
   return (`$now$delegate` as LongState).getLongValue();
}

fun `Countdown$lambda$2`(`$now$delegate`: MutableLongState, var1: Long) {
   `$now$delegate`.setLongValue(var1);
}

fun `SyncDialog$lambda$6$0`(`$session`: SyncSession, `$this$DisposableEffect`: DisposableEffectScope): DisposableEffectResult {
   return new SyncDialogKt$SyncDialog$lambda$6$0$$inlined$onDispose$1(`$session`);
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 760477272, startOffset = 2884, endOffset = 2910)
fun `SyncDialog$lambda$8`(`$dismiss`: Function0, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C69@2886L22:SyncDialog.kt#ejie6d");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(760477272, `$changed`, -1, "com.auralys.desktop.sync.SyncDialog.<anonymous> (SyncDialog.kt:69)");
      }

      WidgetsKt.Pill("Tutup", `$dismiss`, null, null, false, false, false, `$composer`, 6, 124);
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
@FunctionKeyMeta(key = -440307998, startOffset = 3149, endOffset = 3850)
fun `SyncDialog$lambda$9`(`$s`: SyncUi, `$skin`: Skin, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C76@3240L21,76@3171L661:SyncDialog.kt#ejie6d");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-440307998, `$changed`, -1, "com.auralys.desktop.sync.SyncDialog.<anonymous> (SyncDialog.kt:76)");
      }

      val var4: Modifier = ScrollKt.verticalScroll$default(
         SizeKt.heightIn-VpY3zN4$default(
            SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), 0.0F, Dp.constructor-impl((float)520), 1, null
         ),
         ScrollKt.rememberScrollState(0, `$composer`, 0, 1),
         false,
         null,
         false,
         14,
         null
      );
      val var41: Horizontal = Alignment.Companion.getCenterHorizontally();
      val var43: Vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10)) as Vertical;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = ColumnKt.columnMeasurePolicy(var43, var41, `$composer`, 14 and 432 shr 3 or 112 and 432 shr 3);
      val `$changed$iv$iv`: Int = 112 and 432 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var4);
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

      val `$this$Layout_u24lambda_u240$iv$iv`: Composer = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `measurePolicy$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 432 shr 6;
      val `$this$SyncDialog_u24lambda_u249_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -809491178, "C77@3393L23,78@3441L21,79@3487L65,80@3577L138:SyncDialog.kt#ejie6d");
      QrCode-ziNgDLE((`$s` as SyncUi.Waiting).getQrUrl(), Dp.constructor-impl((float)300), `$composer`, 48);
      Countdown((`$s` as SyncUi.Waiting).getDeadline(), `$composer`, 0);
      TextKt.Text-Nvy7gAk(
         "Nama PC: ${(`$s` as SyncUi.Waiting).getPcName()}",
         null,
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
         T.INSTANCE.getSmall(),
         `$composer`,
         0,
         0,
         131066
      );
      TextKt.Text-Nvy7gAk(
         "HP dan PC harus berada di Wi-Fi yang sama. Jika Firewall Windows meminta izin, pilih Izinkan.",
         null,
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
         T.INSTANCE.getSmall(),
         `$composer`,
         6,
         0,
         131066
      );
      if ((`$s` as SyncUi.Waiting).getNote() != null) {
         `$composer`.startReplaceGroup(-809138492);
         ComposerKt.sourceInformation(`$composer`, "81@3760L50");
         TextKt.Text-Nvy7gAk(
            (`$s` as SyncUi.Waiting).getNote(),
            null,
            `$skin`.getDanger-0d7_KjU(),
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
            0,
            0,
            131066
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-809090442);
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
@FunctionKeyMeta(key = 641500289, startOffset = 3866, endOffset = 3892)
fun `SyncDialog$lambda$10`(`$dismiss`: Function0, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C84@3868L22:SyncDialog.kt#ejie6d");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(641500289, `$changed`, -1, "com.auralys.desktop.sync.SyncDialog.<anonymous> (SyncDialog.kt:84)");
      }

      WidgetsKt.Pill("Tutup", `$dismiss`, null, null, false, false, false, `$composer`, 6, 124);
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
@FunctionKeyMeta(key = 1849418464, startOffset = 4014, endOffset = 4043)
fun `SyncDialog$lambda$11`(`$dismiss`: Function0, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C87@4016L25:SyncDialog.kt#ejie6d");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1849418464, `$changed`, -1, "com.auralys.desktop.sync.SyncDialog.<anonymous> (SyncDialog.kt:87)");
      }

      WidgetsKt.Pill("Batalkan", `$dismiss`, null, null, false, false, false, `$composer`, 6, 124);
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
@FunctionKeyMeta(key = 1975528352, startOffset = 4356, endOffset = 5259)
fun `SyncDialog$lambda$12`(`$s`: SyncUi, `$skin`: Skin, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C94@4447L21,94@4378L863:SyncDialog.kt#ejie6d");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1975528352, `$changed`, -1, "com.auralys.desktop.sync.SyncDialog.<anonymous> (SyncDialog.kt:94)");
      }

      val var43: Modifier = ScrollKt.verticalScroll$default(
         SizeKt.heightIn-VpY3zN4$default(
            SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), 0.0F, Dp.constructor-impl((float)360), 1, null
         ),
         ScrollKt.rememberScrollState(0, `$composer`, 0, 1),
         false,
         null,
         false,
         14,
         null
      );
      val var45: Vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)4)) as Vertical;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         var45, Alignment.Companion.getStart(), `$composer`, 14 and 48 shr 3 or 112 and 48 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 48 shl 3;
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

      val `$this$Layout_u24lambda_u240$iv$iv`: Composer = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `measurePolicy$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 48 shr 6;
      val `$composerx`: Composer = `$composer`;
      val `$this$SyncDialog_u24lambda_u2412_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1395759495, "C98@5058L161:SyncDialog.kt#ejie6d");
      `$composer`.startReplaceGroup(2033185652);
      ComposerKt.sourceInformation(`$composer`, "*95@4582L30");

      val `$this$forEach$iv`: java.lang.Iterable;
      for (Object element$iv : $this$forEach$iv) {
         TextKt.Text-Nvy7gAk(
            "•  ${`element$iv` as java.lang.String}",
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
            T.INSTANCE.getBody(),
            `$composerx`,
            0,
            0,
            131070
         );
      }

      `$composerx`.endReplaceGroup();
      if ((`$s` as SyncUi.Preview).getCounts().getTrimmedEvents() > 0) {
         `$composerx`.startReplaceGroup(-1395651027);
         ComposerKt.sourceInformation(`$composerx`, "96@4671L203");
         TextKt.Text-Nvy7gAk(
            "Riwayat PC menyimpan maksimal 15.000 putaran, sehingga ${(`$s` as SyncUi.Preview).getCounts().getTrimmedEvents()} putaran terlama tidak dipertahankan.",
            PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)6), 0.0F, 0.0F, 13, null),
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
            T.INSTANCE.getSmall(),
            `$composerx`,
            48,
            0,
            131064
         );
         `$composerx`.endReplaceGroup();
      } else {
         `$composerx`.startReplaceGroup(-1395455944);
         `$composerx`.endReplaceGroup();
      }

      if ((`$s` as SyncUi.Preview).getCounts().getSkipped() > 0) {
         `$composerx`.startReplaceGroup(-1395402004);
         ComposerKt.sourceInformation(`$composerx`, "97@4925L108");
         TextKt.Text-Nvy7gAk(
            "${(`$s` as SyncUi.Preview).getCounts().getSkipped()} item dilewati karena datanya tidak lengkap.",
            null,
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
            T.INSTANCE.getSmall(),
            `$composerx`,
            0,
            0,
            131066
         );
         `$composerx`.endReplaceGroup();
      } else {
         `$composerx`.startReplaceGroup(-1395298216);
         `$composerx`.endReplaceGroup();
      }

      TextKt.Text-Nvy7gAk(
         "Tidak ada data yang dihapus. Data PC dicadangkan otomatis sebelum digabung.",
         PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)6), 0.0F, 0.0F, 13, null),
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
         T.INSTANCE.getSmall(),
         `$composerx`,
         54,
         0,
         131064
      );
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

fun `SyncDialog$lambda$13$0$0`(`$session`: SyncSession): Unit {
   `$session`.decide(false);
   return Unit.INSTANCE;
}

fun `SyncDialog$lambda$13$1$0`(`$session`: SyncSession): Unit {
   `$session`.decide(true);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1237630657, startOffset = 5275, endOffset = 5422)
fun `SyncDialog$lambda$13`(`$session`: SyncSession, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C102@5307L25,102@5293L40,103@5368L24,103@5350L58:SyncDialog.kt#ejie6d");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1237630657, `$changed`, -1, "com.auralys.desktop.sync.SyncDialog.<anonymous> (SyncDialog.kt:102)");
      }

      var var10000: java.lang.String = "Batal";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 342880664, "CC(remember):SyncDialog.kt#9igjgp");
      var `invalid$iv`: Boolean = `$composer`.changedInstance(`$session`);
      var `it$iv`: Any = `$composer`.rememberedValue();
      var var21: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var21 = `it$iv`;
      } else {
         var21 = SyncDialogKt::SyncDialog$lambda$13$0$0;
         var10000 = "Batal";
         `$composer`.updateRememberedValue(var21);
         var21 = var21;
      }

      var var3: Function0 = var21 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, var3, null, null, false, false, false, `$composer`, 6, 124);
      var10000 = "Gabungkan";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 342882615, "CC(remember):SyncDialog.kt#9igjgp");
      `invalid$iv` = `$composer`.changedInstance(`$session`);
      `it$iv` = `$composer`.rememberedValue();
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var21 = `it$iv`;
      } else {
         var21 = SyncDialogKt::SyncDialog$lambda$13$1$0;
         var10000 = "Gabungkan";
         `$composer`.updateRememberedValue(var21);
         var21 = var21;
      }

      var3 = var21 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, var3, null, null, true, false, false, `$composer`, 24582, 108);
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
@FunctionKeyMeta(key = 96397406, startOffset = 5727, endOffset = 6677)
fun `SyncDialog$lambda$14`(`$s`: SyncUi, `$skin`: Skin, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C114@5818L21,114@5749L910:SyncDialog.kt#ejie6d");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(96397406, `$changed`, -1, "com.auralys.desktop.sync.SyncDialog.<anonymous> (SyncDialog.kt:114)");
      }

      val var44: Modifier = ScrollKt.verticalScroll$default(
         SizeKt.heightIn-VpY3zN4$default(
            SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), 0.0F, Dp.constructor-impl((float)360), 1, null
         ),
         ScrollKt.rememberScrollState(0, `$composer`, 0, 1),
         false,
         null,
         false,
         14,
         null
      );
      val var46: Vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)4)) as Vertical;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         var46, Alignment.Companion.getStart(), `$composer`, 14 and 48 shr 3 or 112 and 48 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 48 shl 3;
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

      val `$this$Layout_u24lambda_u240$iv$iv`: Composer = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `measurePolicy$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 48 shr 6;
      val `$composerx`: Composer = `$composer`;
      val `$this$SyncDialog_u24lambda_u2414_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1982034260, "C122@6511L126:SyncDialog.kt#ejie6d");
      if (SyncSessionKt.syncCountLines((`$s` as SyncUi.Done).getCounts()).isEmpty()) {
         `$composer`.startReplaceGroup(74612721);
         ComposerKt.sourceInformation(`$composer`, "116@6000L73");
         TextKt.Text-Nvy7gAk(
            "Tidak ada data baru di PC, kedua sisi sudah sama.",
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
            T.INSTANCE.getBody(),
            `$composer`,
            6,
            0,
            131070
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-1981866954);
         ComposerKt.sourceInformation(`$composer`, "118@6133L63,*119@6241L30");
         TextKt.Text-Nvy7gAk(
            "Ditambahkan ke PC:",
            null,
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
            T.INSTANCE.getSmall(),
            `$composer`,
            6,
            0,
            131066
         );

         val var48: java.lang.Iterable;
         for (Object element$iv : var48) {
            TextKt.Text-Nvy7gAk(
               "•  ${`element$iv` as java.lang.String}",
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
               T.INSTANCE.getBody(),
               `$composerx`,
               0,
               0,
               131070
            );
         }

         `$composerx`.endReplaceGroup();
      }

      if ((`$s` as SyncUi.Done).getWarning() == null) {
         `$composerx`.startReplaceGroup(-1981626673);
         ComposerKt.sourceInformation(`$composerx`, "121@6347L139");
         TextKt.Text-Nvy7gAk(
            "Data PC juga dikirim ke HP untuk digabungkan di sana.",
            PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)6), 0.0F, 0.0F, 13, null),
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
            T.INSTANCE.getSmall(),
            `$composerx`,
            54,
            0,
            131064
         );
         `$composerx`.endReplaceGroup();
      } else {
         `$composerx`.startReplaceGroup(-1981493094);
         `$composerx`.endReplaceGroup();
      }

      TextKt.Text-Nvy7gAk(
         "Cadangan data PC sebelumnya: ${(`$s` as SyncUi.Done).getBackup()}",
         PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)6), 0.0F, 0.0F, 13, null),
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
         T.INSTANCE.getSmall(),
         `$composerx`,
         48,
         0,
         131064
      );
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
@FunctionKeyMeta(key = 1178205693, startOffset = 6693, endOffset = 6734)
fun `SyncDialog$lambda$15`(`$dismiss`: Function0, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C125@6695L37:SyncDialog.kt#ejie6d");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1178205693, `$changed`, -1, "com.auralys.desktop.sync.SyncDialog.<anonymous> (SyncDialog.kt:125)");
      }

      WidgetsKt.Pill("Tutup", `$dismiss`, null, null, true, false, false, `$composer`, 24582, 108);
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
@FunctionKeyMeta(key = -1908843428, startOffset = 6842, endOffset = 6883)
fun `SyncDialog$lambda$16`(`$dismiss`: Function0, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C128@6844L37:SyncDialog.kt#ejie6d");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1908843428, `$changed`, -1, "com.auralys.desktop.sync.SyncDialog.<anonymous> (SyncDialog.kt:128)");
      }

      WidgetsKt.Pill("Tutup", `$dismiss`, null, null, true, false, false, `$composer`, 24582, 108);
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
@FunctionKeyMeta(key = -1782733540, startOffset = 7024, endOffset = 7354)
fun `SyncDialog$lambda$17`(`$skin`: Skin, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C135@7046L290:SyncDialog.kt#ejie6d");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1782733540, `$changed`, -1, "com.auralys.desktop.sync.SyncDialog.<anonymous> (SyncDialog.kt:135)");
      }

      TextKt.Text-Nvy7gAk(
         "Periksa: HP dan PC berada di Wi-Fi yang sama (bukan Wi-Fi tamu), VPN dimatikan, dan Firewall Windows mengizinkan Auralys (pilih Izinkan jika diminta).",
         null,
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
         T.INSTANCE.getSmall(),
         `$composer`,
         6,
         0,
         131066
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `SyncDialog$lambda$18$0$0`(`$attempt$delegate`: MutableState): Unit {
   SyncDialog$lambda$2(`$attempt$delegate`, SyncDialog$lambda$1(`$attempt$delegate`) + 1);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -700925253, startOffset = 7370, endOffset = 7488)
fun `SyncDialog$lambda$18`(`$dismiss`: Function0, `$attempt$delegate`: MutableState, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C142@7388L22,143@7445L13,143@7427L47:SyncDialog.kt#ejie6d");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-700925253, `$changed`, -1, "com.auralys.desktop.sync.SyncDialog.<anonymous> (SyncDialog.kt:142)");
      }

      WidgetsKt.Pill("Tutup", `$dismiss`, null, null, false, false, false, `$composer`, 6, 124);
      var var10000: java.lang.String = "Coba lagi";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 720699752, "CC(remember):SyncDialog.kt#9igjgp");
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var13: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         var13 = SyncDialogKt::SyncDialog$lambda$18$0$0;
         var10000 = "Coba lagi";
         `$composer`.updateRememberedValue(var13);
         var13 = var13;
      } else {
         var13 = `it$iv`;
      }

      val var4: Function0 = var13 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, var4, null, null, true, false, false, `$composer`, 24630, 108);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `SyncDialog$lambda$19`(`$dismiss`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   SyncDialog(`$dismiss`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `Countdown$lambda$4`(`$deadline`: Long, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   Countdown(`$deadline`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `QrCode_ziNgDLE$lambda$1$0$0`(`$matrix`: BitMatrix, `$this$Canvas`: DrawScope): Unit {
   val modules: Int = `$matrix`.getWidth();
   val cell: Float = RangesKt.coerceAtLeast(
      (float)Math.floor(
         (double)(
            Math.min(
                  java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() shr 32)),
                  java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() and 4294967295L))
               )
               / (float)(modules + 8)
         )
      ),
      1.0F
   );
   val var19: Float = (java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() shr 32)) - cell * modules) / 2.0F;
   val var22: Float = (java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() and 4294967295L)) - cell * modules) / 2.0F;

   for (int y = 0; y < modules; y++) {
      for (int x = 0; x < modules; x++) {
         if (`$matrix`.get(var26, var24)) {
            DrawScope.drawRect-n-J9OG0$default(
               `$this$Canvas`,
               Color.Companion.getBlack-0d7_KjU(),
               Offset.constructor-impl(
                  (long)java.lang.Float.floatToRawIntBits(var19 + (float)var26 * cell) shl 32 or (long)java.lang.Float.floatToRawIntBits(
                     var22 + (float)var24 * cell
                  ) and 4294967295L
               ),
               Size.constructor-impl((long)java.lang.Float.floatToRawIntBits(cell) shl 32 or (long)java.lang.Float.floatToRawIntBits(cell) and 4294967295L),
               0.0F,
               null,
               null,
               0,
               120,
               null
            );
         }
      }
   }

   return Unit.INSTANCE;
}

fun `QrCode_ziNgDLE$lambda$2`(`$text`: java.lang.String, `$size`: Float, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   QrCode-ziNgDLE(`$text`, `$size`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

@JvmSynthetic
fun `access$SyncDialog$lambda$4`(`$state$delegate`: State): SyncUi {
   return SyncDialog$lambda$4(`$state$delegate`);
}

@JvmSynthetic
fun `access$Countdown$lambda$2`(`$now$delegate`: MutableLongState, var1: Long) {
   Countdown$lambda$2(`$now$delegate`, var1);
}
