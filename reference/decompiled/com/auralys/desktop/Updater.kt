package com.auralys.desktop

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.runtime.internal.StabilityInferred
import java.awt.Desktop
import java.awt.Toolkit
import java.awt.datatransfer.StringSelection
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.net.http.HttpClient.Redirect
import java.net.http.HttpResponse.BodyHandlers
import java.time.Duration
import java.util.ArrayList
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.coroutines.jvm.internal.SpillingKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nUpdater.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Updater.kt\ncom/auralys/desktop/Updater\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,84:1\n1745#2:85\n1820#2,3:86\n1745#2:89\n1820#2,3:90\n1#3:93\n*S KotlinDebug\n*F\n+ 1 Updater.kt\ncom/auralys/desktop/Updater\n*L\n29#1:85\n29#1:86,3\n30#1:89\n30#1:90,3\n*E\n"])
public object Updater {
   public const val PAGE: String = "https://auralys.my.id/"
   private final val http: HttpClient
   private final val fileName: Regex = new Regex("Auralys-Setup-(\\d+(?:\\.\\d+){1,3})\\.(?:exe|msi)", RegexOption.IGNORE_CASE)
   private final val label: Regex = new Regex("Windows\\s*</span>\\s*<span[^>]*>\\s*v?(\\d+(?:\\.\\d+){1,3})", RegexOption.IGNORE_CASE)

   public fun compare(a: String, b: String): Int {
      val var16: java.lang.Iterable = StringsKt.split$default(a, new char[]{'.'}, false, 0, 6, null);
      val d: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var16, 10));

      for (Object item$iv$iv : $this$map$iv) {
         val var32: Int = StringsKt.toIntOrNull(var10 as java.lang.String);
         d.add(Integer.valueOf((int)(var32 ?: 0)));
      }

      val x: java.util.List = d as java.util.List;
      val `$this$map$ivx`: java.lang.Iterable = StringsKt.split$default(b, new char[]{'.'}, false, 0, 6, null);
      val `destination$iv$ivx`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(`$this$map$ivx`, 10));

      for (Object item$iv$iv : $this$map$ivx) {
         val var34: Int = StringsKt.toIntOrNull(var30 as java.lang.String);
         `destination$iv$ivx`.add(Integer.valueOf((int)(var34 ?: 0)));
      }

      val var17: java.util.List = `destination$iv$ivx` as java.util.List;
      var var20: Int = 0;

      for (int var21 = Math.max(x.size(), y.size()); i < var21; i++) {
         val var23: Int = Intrinsics.compare(
            ((if (0 <= var20 && var20 < x.size()) x.get(var20) else 0) as java.lang.Number).intValue(),
            ((if (0 <= var20 && var20 < var17.size()) var17.get(var20) else 0) as java.lang.Number).intValue()
         );
         if (var23 != 0) {
            return var23;
         }
      }

      return 0;
   }

   public fun isNewer(candidate: String, current: String): Boolean {
      return this.compare(candidate, current) > 0;
   }

   public fun parseWindows(html: String): String? {
      return SequencesKt.maxWithOrNull(
         SequencesKt.map(
            SequencesKt.plus(Regex.findAll$default(fileName, html, 0, 2, null), Regex.findAll$default(label, html, 0, 2, null)), Updater::parseWindows$lambda$0
         ),
         Updater::parseWindows$lambda$1
      ) as java.lang.String;
   }

   public suspend fun latest(): String? {
      return BuildersKt.withContext(
         Dispatchers.getIO() as CoroutineContext,
         (
            new Function2<CoroutineScope, Continuation<? super java.lang.String>, Object>(null) {
               int label;

               {
                  super(2, `$completion`);
               }

               public final Object invokeSuspend(Object $result) {
                  val `$this$withContext`: CoroutineScope = this.L$0 as CoroutineScope;
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure(`$result`);

                        var `$this$invokeSuspend_u24lambda_u240`: Any;
                        try {
                           val response: HttpResponse = Updater.access$getHttp$p()
                              .send(
                                 HttpRequest.newBuilder(new URI("https://auralys.my.id/"))
                                    .timeout(Duration.ofSeconds(12L))
                                    .header("User-Agent", "AuralysWindows/1.9.7")
                                    .GET()
                                    .build(),
                                 BodyHandlers.ofString()
                              );
                           val var8: Int = response.statusCode();
                           val var10: java.lang.String;
                           if (200 <= var8 && var8 < 300) {
                              val var10000: Updater = Updater.INSTANCE;
                              val var10001: Any = response.body();
                              var10 = var10000.parseWindows(var10001 as java.lang.String);
                           } else {
                              var10 = null;
                           }

                           `$this$invokeSuspend_u24lambda_u240` = Result.constructor-impl(var10);
                        } catch (var9: java.lang.Throwable) {
                           `$this$invokeSuspend_u24lambda_u240` = Result.constructor-impl(ResultKt.createFailure(var9));
                        }

                        return if (Result.isFailure-impl(`$this$invokeSuspend_u24lambda_u240`)) null else `$this$invokeSuspend_u24lambda_u240`;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  val var3: Function2 = new <anonymous constructor>(`$completion`);
                  var3.L$0 = value;
                  return var3 as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super java.lang.String> p2) {
                  return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }
            }
         ) as Function2,
         `$completion`
      );
   }

   public suspend fun check(manual: Boolean) {
      var `$continuation`: Continuation;
      label32: {
         if (`$completion` is <unrepresentable>) {
            `$continuation` = `$completion` as <unrepresentable>;
            if (((`$completion` as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
               `$continuation`.label -= Integer.MIN_VALUE;
               break label32;
            }
         }

         `$continuation` = new ContinuationImpl(this, `$completion`) {
            boolean Z$0;
            Object L$0;
            int label;

            {
               super(`$completion`);
               this.this$0 = `this$0`;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = `$result`;
               this.label |= Integer.MIN_VALUE;
               return this.this$0.check(false, this as Continuation<? super Unit>);
            }
         };
      }

      val `$result`: Any = `$continuation`.result;
      val var6: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      var var10000: Any;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure(`$result`);
            `$continuation`.Z$0 = manual;
            `$continuation`.label = 1;
            var10000 = this.latest(`$continuation`);
            if (var10000 === var6) {
               return var6;
            }
            break;
         case 1:
            manual = `$continuation`.Z$0;
            ResultKt.throwOnFailure(`$result`);
            var10000 = `$result`;
            break;
         case 2:
            manual = `$continuation`.Z$0;
            val version: java.lang.String = `$continuation`.L$0 as java.lang.String;
            ResultKt.throwOnFailure(`$result`);
            return Unit.INSTANCE;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      val var8: java.lang.String = var10000 as java.lang.String;
      var10000 = Dispatchers.getMain() as CoroutineContext;
      val var10001: Function2 = (
         new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var8, manual, null) {
            int label;

            {
               super(2, `$completionx`);
               this.$version = `$version`;
               this.$manual = `$manual`;
            }

            public final Object invokeSuspend(Object $result) {
               IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     if (this.$version == null) {
                        if (this.$manual) {
                           Toasts.show$default(Toasts.INSTANCE, "Tidak bisa memeriksa pembaruan. Cek koneksi internetmu.", true, null, null, 12, null);
                        }
                     } else if (Updater.INSTANCE.isNewer(this.$version, "1.9.7")) {
                        Overlay.INSTANCE
                           .showDialog(
                              ComposableLambdaKt.composableLambdaInstance(-1335378984, true, <unrepresentable>::invokeSuspend$lambda$0) as ((() -> Unit)?, Composer?, Int?) -> Unit
                           );
                     } else if (this.$manual) {
                        Toasts.show$default(Toasts.INSTANCE, "Auralys sudah versi terbaru (1.9.7).", false, null, null, 14, null);
                     }

                     return Unit.INSTANCE;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$version, this.$manual, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }

            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            @FunctionKeyMeta(
               key = -1335378984,
               startOffset = 2843,
               endOffset = 2888
            )
            private static final Unit invokeSuspend$lambda$0(java.lang.String $version, Function0 dismiss, Composer $composer, int $changed) {
               ComposerKt.sourceInformation(`$composer`, "CN(dismiss)58@2856L30:Updater.kt#31dvcs");
               var `$dirty`: Int = `$changed`;
               if ((`$changed` and 6) == 0) {
                  `$dirty` = `$changed` or (if (`$composer`.changedInstance(dismiss)) 4 else 2);
               }

               if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(-1335378984, `$dirty`, -1, "com.auralys.desktop.Updater.check.<anonymous>.<anonymous> (Updater.kt:58)");
                  }

                  UpdaterKt.UpdateDialog(`$version`, dismiss, `$composer`, 112 and `$dirty` shl 3);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               } else {
                  `$composer`.skipToGroupEnd();
               }

               return Unit.INSTANCE;
            }
         }
      ) as Function2;
      `$continuation`.L$0 = SpillingKt.nullOutSpilledVariable(var8);
      `$continuation`.Z$0 = manual;
      `$continuation`.label = 2;
      return if (BuildersKt.withContext((CoroutineContext)var10000, var10001, `$continuation`) === var6) var6 else Unit.INSTANCE;
   }

   public fun openPage() {
      val var1: Thread = new Thread(Updater::openPage$lambda$0);
      var1.setDaemon(true);
      var1.start();
   }

   @JvmStatic
   fun `parseWindows$lambda$0`(it: MatchResult): java.lang.String {
      return it.getGroupValues().get(1) as java.lang.String;
   }

   @JvmStatic
   fun `parseWindows$lambda$1`(`$tmp0`: Function2, p0: Any, p1: Any): Int {
      return (`$tmp0`.invoke(p0, p1) as java.lang.Number).intValue();
   }

   @JvmStatic
   fun `openPage$lambda$0`() {
      var var1: Updater = INSTANCE;

      var `$this$openPage_u24lambda_u240_u241`: Any;
      try {
         Desktop.getDesktop().browse(new URI("https://auralys.my.id/"));
         `$this$openPage_u24lambda_u240_u241` = Result.constructor-impl(Unit.INSTANCE);
      } catch (var5: java.lang.Throwable) {
         `$this$openPage_u24lambda_u240_u241` = Result.constructor-impl(ResultKt.createFailure(var5));
      }

      if (!Result.isSuccess-impl(`$this$openPage_u24lambda_u240_u241`)) {
         var1 = INSTANCE;

         try {
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection("https://auralys.my.id/"), null);
            `$this$openPage_u24lambda_u240_u241` = Result.constructor-impl(Unit.INSTANCE);
         } catch (var4: java.lang.Throwable) {
            `$this$openPage_u24lambda_u240_u241` = Result.constructor-impl(ResultKt.createFailure(var4));
         }

         Toasts.show$default(
            Toasts.INSTANCE, "Browser tidak bisa dibuka. Alamat halaman unduhan disalin, tempel di browser: https://auralys.my.id/", true, null, null, 12, null
         );
      }
   }

   @JvmStatic
   fun {
      val var10000: HttpClient = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(8L)).followRedirects(Redirect.NORMAL).build();
      http = var10000;
   }
}
