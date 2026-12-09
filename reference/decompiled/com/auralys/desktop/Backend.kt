package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.metrolist.innertube.YouTube
import com.metrolist.innertubex.models.YouTubeLocale
import java.io.File
import java.util.Locale
import java.util.concurrent.CancellationException
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.Boxing
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.coroutines.jvm.internal.SpillingKt
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorKt
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nBackend.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Backend.kt\ncom/auralys/desktop/Backend\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,54:1\n1#2:55\n*E\n"])
public object Backend {
   private final val scope: CoroutineScope =
      CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getIO() as CoroutineContext))
      private final var lastVisitorTry: Long

   private final val ready: Deferred<Unit> =
      BuildersKt.async$default(scope, null, null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
         Object L$1;
         Object L$2;
         int label;

         {
            super(2, `$completion`);
         }

         // $VF: Handled exception range with multiple entry points by splitting it
         // $VF: Duplicated exception handlers to handle obfuscated exceptions
         public final Object invokeSuspend(Object $result) {
            var var33: YouTube;
            var var35: java.lang.String;
            label87: {
               val `$this$async`: CoroutineScope = this.L$0 as CoroutineScope;
               val var14: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               var var9: YouTube;
               var var10000: Any;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);

                     try {
                        val var24: Locale = Locale.getDefault();
                        var10000 = YouTube.INSTANCE;
                        var35 = Store.INSTANCE.getSettings().getCountry();
                        if (var35 == null) {
                           val var6: java.lang.String = var24.getCountry();
                           val var10: Boolean = var6.length() == 2;
                           var35 = if (var10) var6 else null;
                           if ((if (var10) var6 else null) == null) {
                              var35 = "US";
                           }
                        }

                        var var10002: java.lang.String = Store.INSTANCE.getSettings().getLanguage();
                        if (var10002 == null) {
                           val var26: java.lang.String = var24.getLanguage();
                           val var11: Boolean = var26.length() == 2;
                           var10002 = if (var11) var26 else null;
                           if ((if (var11) var26 else null) == null) {
                              var10002 = "en";
                           }
                        }

                        var10000.setLocale(new YouTubeLocale(var35, var10002));

                        try {
                           val var25: Any = Result.constructor-impl(Boxing.boxBoolean(new File(Store.INSTANCE.getDir(), "account.json").delete()));
                        } catch (var17: java.lang.Throwable) {
                           val `$this$invokeSuspend_u24lambda_u242`: Any = Result.constructor-impl(ResultKt.createFailure(var17));
                        }

                        var33 = YouTube.INSTANCE;
                        var35 = Store.INSTANCE.getSettings().getVisitorData();
                        if (var35 != null) {
                           break label87;
                        }

                        var9 = var33;
                        val var34: Backend = Backend.INSTANCE;
                        val var36: Continuation = this as Continuation;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(`$this$async`);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(var24);
                        this.L$2 = var33;
                        this.label = 1;
                        var10000 = (YouTube)Backend.access$fetchVisitor(var34, var36);
                     } catch (var22: CancellationException) {
                        throw var22;
                     } catch (var23: Exception) {
                        Diag.INSTANCE.log("YouTube client set-up failed: $var23");
                        return Unit.INSTANCE;
                     }

                     if (var10000 === var14) {
                        return var14;
                     }
                     break;
                  case 1:
                     var9 = this.L$2 as YouTube;
                     val e: Locale = this.L$1 as Locale;

                     try {
                        ResultKt.throwOnFailure(`$result`);
                        var10000 = (YouTube)`$result`;
                        break;
                     } catch (var20: CancellationException) {
                        throw var20;
                     } catch (var21: Exception) {
                        Diag.INSTANCE.log("YouTube client set-up failed: $var21");
                        return Unit.INSTANCE;
                     }
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               try {
                  var33 = var9;
                  var35 = var10000 as java.lang.String;
               } catch (var18: CancellationException) {
                  throw var18;
               } catch (var19: Exception) {
                  Diag.INSTANCE.log("YouTube client set-up failed: $var19");
                  return Unit.INSTANCE;
               }
            }

            try {
               var33.setVisitorData(var35);
            } catch (var15: CancellationException) {
               throw var15;
            } catch (var16: Exception) {
               Diag.INSTANCE.log("YouTube client set-up failed: $var16");
            }

            return Unit.INSTANCE;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            val var3: Function2 = new <anonymous constructor>(`$completion`);
            var3.L$0 = value;
            return var3 as Continuation<Unit>;
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }
      }) as Function2, 3, null)

   private suspend fun fetchVisitor(): String? {
      var `$continuation`: Continuation;
      label52: {
         if (`$completion` is <unrepresentable>) {
            `$continuation` = `$completion` as <unrepresentable>;
            if (((`$completion` as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
               `$continuation`.label -= Integer.MIN_VALUE;
               break label52;
            }
         }

         `$continuation` = new ContinuationImpl(this, `$completion`) {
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
               return Backend.access$fetchVisitor(this.this$0, this as Continuation);
            }
         };
      }

      var var12: Backend;
      label46: {
         val `$result`: Any = `$continuation`.result;
         val var8: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         var var10000: Any;
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure(`$result`);
               lastVisitorTry = System.currentTimeMillis();
               val var3: Backend = this;

               try {
                  var12 = var3;
                  val var10002: Function2 = (new Function2<CoroutineScope, Continuation<? super java.lang.String>, Object>(null) {
                     int label;

                     {
                        super(2, `$completion`);
                     }

                     public final Object invokeSuspend(Object $result) {
                        val var3: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        var var10000: Any;
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure(`$result`);
                              var10000 = YouTube.INSTANCE;
                              val var10001: Continuation = this as Continuation;
                              this.label = 1;
                              var10000 = (YouTube)var10000.visitorData-IoAF18A(var10001);
                              if (var10000 === var3) {
                                 return var3;
                              }
                              break;
                           case 1:
                              ResultKt.throwOnFailure(`$result`);
                              var10000 = (YouTube)(`$result` as Result).unbox-impl();
                              break;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        return if (Result.isFailure-impl(var10000)) null else var10000;
                     }

                     public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (new <anonymous constructor>(`$completion`)) as Continuation<Unit>;
                     }

                     public final Object invoke(CoroutineScope p1, Continuation<? super java.lang.String> p2) {
                        return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                     }
                  }) as Function2;
                  `$continuation`.L$0 = SpillingKt.nullOutSpilledVariable(var12);
                  `$continuation`.label = 1;
                  var10000 = ErrorsKt.withLimit(15000L, "Server tidak menjawab", var10002, `$continuation`);
               } catch (var10: java.lang.Throwable) {
                  var12 = (Backend)Result.constructor-impl(ResultKt.createFailure(var10));
                  break label46;
               }

               if (var10000 === var8) {
                  return var8;
               }
               break;
            case 1:
               var12 = `$continuation`.L$0 as Backend;

               try {
                  ResultKt.throwOnFailure(`$result`);
                  var10000 = `$result`;
                  break;
               } catch (var11: java.lang.Throwable) {
                  var12 = (Backend)Result.constructor-impl(ResultKt.createFailure(var11));
                  break label46;
               }
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         try {
            var12 = (Backend)Result.constructor-impl(var10000 as java.lang.String);
         } catch (var9: java.lang.Throwable) {
            var12 = (Backend)Result.constructor-impl(ResultKt.createFailure(var9));
         }
      }

      val visitor: java.lang.String = (if (Result.isFailure-impl(var12)) null else var12) as java.lang.String;
      if (visitor != null) {
         Store.INSTANCE.update(Backend::fetchVisitor$lambda$1);
      }

      return visitor;
   }

   public suspend fun await() {
      var `$continuation`: Continuation;
      label42: {
         if (`$completion` is <unrepresentable>) {
            `$continuation` = `$completion` as <unrepresentable>;
            if (((`$completion` as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
               `$continuation`.label -= Integer.MIN_VALUE;
               break label42;
            }
         }

         `$continuation` = new ContinuationImpl(this, `$completion`) {
            int label;

            {
               super(`$completion`);
               this.this$0 = `this$0`;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = `$result`;
               this.label |= Integer.MIN_VALUE;
               return this.this$0.await(this as Continuation<? super Unit>);
            }
         };
      }

      var var10000: Any;
      label45: {
         val `$result`: Any = `$continuation`.result;
         val var6: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure(`$result`);
               var10000 = ready;
               `$continuation`.label = 1;
               if (var10000.await(`$continuation`) === var6) {
                  return var6;
               }
               break;
            case 1:
               ResultKt.throwOnFailure(`$result`);
               break;
            case 2:
               ResultKt.throwOnFailure(`$result`);
               var10000 = `$result`;
               break label45;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         if (YouTube.INSTANCE.getVisitorData() != null || System.currentTimeMillis() - lastVisitorTry <= 30000L) {
            return Unit.INSTANCE;
         }

         `$continuation`.label = 2;
         var10000 = this.fetchVisitor(`$continuation`);
         if (var10000 === var6) {
            return var6;
         }
      }

      var10000 = var10000 as java.lang.String;
      if (var10000 as java.lang.String != null) {
         YouTube.INSTANCE.setVisitorData((java.lang.String)var10000);
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `fetchVisitor$lambda$1`(`$visitor`: java.lang.String, it: Settings): Settings {
      return Settings.copy$default(
         it,
         null,
         null,
         0.0F,
         `$visitor`,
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
         -9,
         -1,
         -1,
         1023,
         null
      );
   }
}
