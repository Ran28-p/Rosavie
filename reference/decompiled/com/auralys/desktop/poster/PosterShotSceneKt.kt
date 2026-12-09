
package com.auralys.desktop.poster

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.runtime.snapshots.Snapshot
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.snapshots.SnapshotStateMap
import androidx.compose.ui.ImageComposeScene
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.unit.DensityKt
import com.auralys.desktop.AppKt
import com.auralys.desktop.Engine
import com.auralys.desktop.LeaveGuard
import com.auralys.desktop.NoWindowHost
import com.auralys.desktop.Overlay
import com.auralys.desktop.PlayerController
import com.auralys.desktop.Route
import com.auralys.desktop.Store
import com.auralys.desktop.Toasts
import com.metrolist.innertube.models.SongItem
import java.io.File
import java.util.ArrayList
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.SpillingKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.jvm.internal.Ref.ObjectRef
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.TimeoutKt
import org.jetbrains.skia.Data
import org.jetbrains.skia.EncodedImageFormat
import org.jetbrains.skia.Image

private fun scenePhoto(): File {
   val var10000: java.lang.String = System.getenv("AURALYS_POSTER_PHOTO");
   val var5: File;
   if (var10000 != null) {
      val var1: File = new File(var10000);
      var5 = if (var1.isFile()) var1 else null;
   } else {
      var5 = null;
   }

   var var6: File = var5;
   if (var5 == null) {
      var6 = PosterDevData.portrait$default(PosterDevData.INSTANCE, 0, 0, 3, null).getFirst() as File;
   }

   return var6;
}

internal fun posterShotScene(out: String, shotW: Int, shotH: Int, scope: CoroutineScope): Nothing {
   val player: PlayerController = new PlayerController(scope);
   player.changeVolume(0.0F);
   Toasts.INSTANCE.windowReady();
   val photo: File = scenePhoto();
   System.out.println("poster scene: photo ${photo.getPath()}");
   val songs: java.util.List = PosterDevData.songs$default(PosterDevData.INSTANCE, 5, false, 2, null);

   val route: java.lang.Iterable;
   for (Object element$iv : route) {
      PosterStickerLibrary.INSTANCE.import(`$i$f$map` as File, PosterStickerLibrary.INSTANCE.defaultFolder());
   }

   BuildersKt.runBlockingK$default(
      null,
      (
         new Function2<CoroutineScope, Continuation<? super Unit>, Object>(songs, null) {
            long J$0;
            int label;

            {
               super(2, `$completionx`);
               this.$songs = `$songs`;
            }

            public final Object invokeSuspend(Object $result) {
               val var12: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               var t1: Long;
               var var10000: Any;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     t1 = System.nanoTime();
                     var10000 = (
                        new Function2<CoroutineScope, Continuation<? super java.util.List<? extends Pair<? extends ImageBitmap, ? extends Color>>>, Object>(
                           this.$songs, null
                        ) {
                           Object L$1;
                           Object L$2;
                           Object L$3;
                           Object L$4;
                           Object L$5;
                           Object L$6;
                           Object L$7;
                           int label;

                           {
                              super(2, `$completionx`);
                              this.$songs = `$songs`;
                           }

                           // $VF: Irreducible bytecode was duplicated to produce valid code
                           public final Object invokeSuspend(Object $result) {
                              val `$this$coroutineScope`: CoroutineScope = this.L$0 as CoroutineScope;
                              val var13: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                              var `$this$map$iv`: java.lang.Iterable;
                              var `$this$mapTo$iv$iv`: java.lang.Iterable;
                              var `destination$iv$iv`: java.util.Collection;
                              var var8: java.util.Iterator;
                              switch (this.label) {
                                 case 0:
                                    ResultKt.throwOnFailure(`$result`);
                                    `$this$map$iv` = this.$songs;
                                    `destination$iv$iv` = new ArrayList(CollectionsKt.collectionSizeOrDefault(this.$songs, 10));

                                    for (Object item$iv$iv : $this$map$iv) {
                                       `destination$iv$iv`.add(
                                          BuildersKt.async$default(
                                             `$this$coroutineScope`,
                                             Dispatchers.getIO() as CoroutineContext,
                                             null,
                                             (
                                                new Function2<CoroutineScope, Continuation<? super Pair<? extends ImageBitmap, ? extends Color>>, Object>(
                                                   var21 as PosterSong, null
                                                ) {
                                                   int label;

                                                   {
                                                      super(2, `$completionx`);
                                                      this.$s = `$s`;
                                                   }

                                                   public final Object invokeSuspend(Object $result) {
                                                      val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                      var var10000: Any;
                                                      switch (this.label) {
                                                         case 0:
                                                            ResultKt.throwOnFailure(`$result`);
                                                            val var10001: Function2 = (
                                                               new Function2<CoroutineScope, Continuation<? super Pair<? extends ImageBitmap, ? extends Color>>, Object>(
                                                                  this.$s, null
                                                               ) {
                                                                  int label;

                                                                  {
                                                                     super(2, `$completionx`);
                                                                     this.$s = `$s`;
                                                                  }

                                                                  public final Object invokeSuspend(Object $result) {
                                                                     val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                                     var var10000: Any;
                                                                     switch (this.label) {
                                                                        case 0:
                                                                           ResultKt.throwOnFailure(`$result`);
                                                                           var10000 = this.$s.getCoverUrl();
                                                                           val var10001: Continuation = this as Continuation;
                                                                           this.label = 1;
                                                                           var10000 = PosterModelKt.loadPosterCover((java.lang.String)var10000, var10001);
                                                                           if (var10000 === var2) {
                                                                              return var2;
                                                                           }
                                                                           break;
                                                                        case 1:
                                                                           ResultKt.throwOnFailure(`$result`);
                                                                           var10000 = `$result`;
                                                                           break;
                                                                        default:
                                                                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                     }

                                                                     return var10000;
                                                                  }

                                                                  public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                                                     return (new <anonymous constructor>(this.$s, `$completion`)) as Continuation<Unit>;
                                                                  }

                                                                  public final Object invoke(
                                                                     CoroutineScope p1, Continuation<? super Pair<? extends ImageBitmap, Color>> p2
                                                                  ) {
                                                                     return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                                                                  }
                                                               }
                                                            ) as Function2;
                                                            val var10002: Continuation = this as Continuation;
                                                            this.label = 1;
                                                            var10000 = TimeoutKt.withTimeoutOrNull(20000L, var10001, var10002);
                                                            if (var10000 === var2) {
                                                               return var2;
                                                            }
                                                            break;
                                                         case 1:
                                                            ResultKt.throwOnFailure(`$result`);
                                                            var10000 = `$result`;
                                                            break;
                                                         default:
                                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                      }

                                                      return var10000;
                                                   }

                                                   public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                                      return (new <anonymous constructor>(this.$s, `$completion`)) as Continuation<Unit>;
                                                   }

                                                   public final Object invoke(CoroutineScope p1, Continuation<? super Pair<? extends ImageBitmap, Color>> p2) {
                                                      return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                                                   }
                                                }
                                             ) as Function2,
                                             2,
                                             null
                                          )
                                       );
                                    }

                                    `$this$map$iv` = `destination$iv$iv` as java.util.List;
                                    `$this$mapTo$iv$iv` = `destination$iv$iv` as java.util.List;
                                    `destination$iv$iv` = new ArrayList(CollectionsKt.collectionSizeOrDefault(`destination$iv$iv` as java.util.List, 10));
                                    var8 = `$this$map$iv`.iterator();
                                    break;
                                 case 1:
                                    val var12: java.util.Collection = this.L$7 as java.util.Collection;
                                    val it: Deferred = this.L$6 as Deferred;
                                    val `item$iv$iv`: Any = this.L$5;
                                    var8 = this.L$4 as java.util.Iterator;
                                    `destination$iv$iv` = this.L$3 as java.util.Collection;
                                    `$this$mapTo$iv$iv` = this.L$2 as java.lang.Iterable;
                                    `$this$map$iv` = this.L$1 as java.lang.Iterable;
                                    ResultKt.throwOnFailure(`$result`);
                                    var12.add(`$result` as Pair);
                                    break;
                                 default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }

                              while (var8.hasNext()) {
                                 val var22: Any = var8.next();
                                 val var24: Deferred = var22 as Deferred;
                                 this.L$0 = SpillingKt.nullOutSpilledVariable(`$this$coroutineScope`);
                                 this.L$1 = SpillingKt.nullOutSpilledVariable(`$this$map$iv`);
                                 this.L$2 = SpillingKt.nullOutSpilledVariable(`$this$mapTo$iv$iv`);
                                 this.L$3 = `destination$iv$iv`;
                                 this.L$4 = var8;
                                 this.L$5 = SpillingKt.nullOutSpilledVariable(var22);
                                 this.L$6 = SpillingKt.nullOutSpilledVariable(var24);
                                 this.L$7 = `destination$iv$iv`;
                                 this.label = 1;
                                 val var10000: Any = var24.await(this);
                                 if (var10000 === var13) {
                                    return var13;
                                 }

                                 `destination$iv$iv`.add(var10000 as Pair);
                              }

                              return `destination$iv$iv` as java.util.List;
                           }

                           public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                              val var3: Function2 = new <anonymous constructor>(this.$songs, `$completion`);
                              var3.L$0 = value;
                              return var3 as Continuation<Unit>;
                           }

                           public final Object invoke(CoroutineScope p1, Continuation<? super java.util.List<? extends Pair<? extends ImageBitmap, Color>>> p2) {
                              return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                           }
                        }
                     ) as Function2;
                     val var10001: Continuation = this as Continuation;
                     this.J$0 = t1;
                     this.label = 1;
                     var10000 = CoroutineScopeKt.coroutineScope((Function2)var10000, var10001);
                     if (var10000 === var12) {
                        return var12;
                     }
                     break;
                  case 1:
                     t1 = this.J$0;
                     ResultKt.throwOnFailure(`$result`);
                     var10000 = `$result`;
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               val `$this$count$iv`: java.lang.Iterable = var10000 as java.util.List;
               val var14: Int;
               if (var10000 as java.util.List is java.util.Collection && ((var10000 as java.util.List) as java.util.Collection).isEmpty()) {
                  var14 = 0;
               } else {
                  val `count$iv`: Int = 0;

                  for (Object element$iv : $this$count$iv) {
                     if (`element$iv` as Pair != null) {
                        if (++`count$iv` < 0) {
                           CollectionsKt.throwCountOverflow();
                        }
                     }
                  }

                  var14 = `count$iv`;
               }

               System.out.println("poster scene: covers all at once (cold): $var14 of ${this.$songs.size()} in ${(System.nanoTime() - t1) / (long)1000000} ms");
               return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$songs, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }
      ) as Function2,
      1,
      null
   );
   val var19: Route.Poster = new Route.Poster(songs);
   posterShotScene$shoot(
      out,
      player,
      "",
      shotW,
      shotH,
      var19,
      <unrepresentable>.INSTANCE,
      PosterShotSceneKt::posterShotScene$lambda$11,
      PosterShotSceneKt::posterShotScene$lambda$12
   );
   posterShotScene$shoot$default(out, player, "nophoto", shotW, shotH, var19, <unrepresentable>.INSTANCE, null, null, 384, null);
   posterShotScene$shoot(
      out,
      player,
      "small",
      980,
      640,
      var19,
      <unrepresentable>.INSTANCE,
      PosterShotSceneKt::posterShotScene$lambda$13,
      PosterShotSceneKt::posterShotScene$lambda$14
   );
   posterShotScene$shoot(
      out,
      player,
      "foto",
      shotW,
      shotH,
      var19,
      <unrepresentable>.INSTANCE,
      PosterShotSceneKt::posterShotScene$lambda$15,
      PosterShotSceneKt::posterShotScene$lambda$16
   );
   posterShotScene$shoot(
      out,
      player,
      "efek",
      shotW,
      shotH,
      var19,
      <unrepresentable>.INSTANCE,
      PosterShotSceneKt::posterShotScene$lambda$17,
      PosterShotSceneKt::posterShotScene$lambda$18
   );
   posterShotScene$shoot(
      out,
      player,
      "efek-small",
      980,
      640,
      var19,
      <unrepresentable>.INSTANCE,
      PosterShotSceneKt::posterShotScene$lambda$19,
      PosterShotSceneKt::posterShotScene$lambda$20
   );
   posterShotScene$shoot(
      out,
      player,
      "bottom",
      shotW,
      shotH,
      var19,
      <unrepresentable>.INSTANCE,
      PosterShotSceneKt::posterShotScene$lambda$21,
      PosterShotSceneKt::posterShotScene$lambda$22
   );
   posterShotScene$shoot(
      out,
      player,
      "stiker",
      shotW,
      shotH,
      var19,
      <unrepresentable>.INSTANCE,
      PosterShotSceneKt::posterShotScene$lambda$23,
      PosterShotSceneKt::posterShotScene$lambda$24
   );
   posterShotScene$shoot(
      out,
      player,
      "kartu",
      shotW,
      shotH,
      var19,
      <unrepresentable>.INSTANCE,
      PosterShotSceneKt::posterShotScene$lambda$25,
      PosterShotSceneKt::posterShotScene$lambda$26
   );
   posterShotScene$shoot(
      out,
      player,
      "gaya",
      shotW,
      shotH,
      var19,
      <unrepresentable>.INSTANCE,
      PosterShotSceneKt::posterShotScene$lambda$27,
      PosterShotSceneKt::posterShotScene$lambda$28
   );
   posterShotScene$shoot(
      out,
      player,
      "rotated",
      shotW,
      shotH,
      var19,
      <unrepresentable>.INSTANCE,
      PosterShotSceneKt::posterShotScene$lambda$29,
      PosterShotSceneKt::posterShotScene$lambda$30
   );
   posterShotScene$shoot(
      out,
      player,
      "exit",
      shotW,
      shotH,
      var19,
      <unrepresentable>.INSTANCE,
      PosterShotSceneKt::posterShotScene$lambda$31,
      PosterShotSceneKt::posterShotScene$lambda$32
   );
   val var20: java.util.List = PosterDevData.INSTANCE.songItems(8);

   val var21: java.lang.Iterable;
   for (Object element$iv : $this$map$iv) {
      Store.INSTANCE.toggleLike(var26 as SongItem);
   }

   var21 = CollectionsKt.take(var20, 3);
   val var27: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var21, 10));

   for (Object item$iv$iv : $this$map$iv) {
      var27.add((`item$iv$iv` as SongItem).getId());
   }

   PosterPickerKt.setPosterPickerSeed(var27 as MutableList<java.lang.String>);
   posterShotScene$shoot$default(
      out,
      player,
      "picker",
      shotW,
      shotH,
      Route.Liked.INSTANCE,
      null,
      PosterShotSceneKt::posterShotScene$lambda$35,
      PosterShotSceneKt::posterShotScene$lambda$36,
      64,
      null
   );
   PosterPickerKt.setPosterPickerSeed(null);
   Overlay.INSTANCE.closeDialog();
   posterShotScene$shoot(
      out,
      player,
      "toast",
      shotW,
      shotH,
      var19,
      <unrepresentable>.INSTANCE,
      PosterShotSceneKt::posterShotScene$lambda$37,
      PosterShotSceneKt::posterShotScene$lambda$38
   );
   Toasts.INSTANCE.getItems().clear();
   Engine.INSTANCE.stop();
   System.exit(0);
   throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
}

fun `posterShotScene$shoot$frame`(scene: ImageComposeScene, t0: Long): Image {
   Snapshot.Companion.sendApplyNotifications();
   return scene.render(System.nanoTime() - t0);
}

fun `posterShotScene$waitReady`(ctl: PosterController, frames: Int): Boolean {
   return ctl != null && !ctl.getLoading() && ctl.getState().getCutout() != CutoutPhase.RUNNING && frames >= 20;
}

fun `posterShotScene$putCovers`(ctl: PosterController) {
   if (ctl != null) {
      val c: PosterController = ctl;
      val folder: File = PosterStickerLibrary.INSTANCE.defaultFolder();
      ctl.getLibrary().clear();

      for (java.lang.String k : PosterStickerLibrary.INSTANCE.list(folder)) {
         val var10000: ImageBitmap = PosterStickerLibrary.INSTANCE.thumbnail(folder, k);
         if (var10000 != null) {
            c.getLibrary().add(new StickerLibItem(k, var10000));
         }
      }

      BuildersKt.runBlockingK$default(null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(c, null) {
         Object L$0;
         Object L$1;
         int label;

         {
            super(2, `$completionx`);
            this.$c = `$c`;
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         public final Object invokeSuspend(Object $result) {
            val var10: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            var var2: java.util.Iterator;
            var s: PosterSong;
            var var10000: Any;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure(`$result`);
                  var2 = this.$c.getState().getSongs().toList().iterator();
                  if (!var2.hasNext()) {
                     return Unit.INSTANCE;
                  }

                  s = var2.next() as PosterSong;
                  var10000 = s.getCoverUrl();
                  val var10001: Continuation = this as Continuation;
                  this.L$0 = var2;
                  this.L$1 = s;
                  this.label = 1;
                  var10000 = (Pair)PosterModelKt.loadPosterCover((java.lang.String)var10000, var10001);
                  if (var10000 === var10) {
                     return var10;
                  }
                  break;
               case 1:
                  s = this.L$1 as PosterSong;
                  var2 = this.L$0 as java.util.Iterator;
                  ResultKt.throwOnFailure(`$result`);
                  var10000 = (Pair)`$result`;
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            do {
               var10000 = var10000;
               if (var10000 != null) {
                  val var5: PosterController = this.$c;
                  val bmp: ImageBitmap = var10000.component1() as ImageBitmap;
                  val tint: Color = var10000.component2() as Color;
                  (var5.getState().getCovers() as java.util.Map).put(s.getId(), bmp);
                  if (tint != null) {
                     (var5.getState().getTints() as java.util.Map).put(s.getId(), tint);
                  }
               }

               if (!var2.hasNext()) {
                  return Unit.INSTANCE;
               }

               s = var2.next() as PosterSong;
               val var13: java.lang.String = s.getCoverUrl();
               val var14: Continuation = this as Continuation;
               this.L$0 = var2;
               this.L$1 = s;
               this.label = 1;
               var10000 = (Pair)PosterModelKt.loadPosterCover(var13, var14);
            } while (var10000 != var10);

            return var10;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (new <anonymous constructor>(this.$c, `$completion`)) as Continuation<Unit>;
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }
      }) as Function2, 1, null);
   }
}

fun `posterShotScene$shoot`(
   `$out`: java.lang.String,
   player: PlayerController,
   name: java.lang.String,
   w: Int,
   h: Int,
   route: Route,
   wait: (PosterController?, Int?) -> java.lang.Boolean,
   seed: (PosterController?) -> Unit,
   after: (PosterController?) -> Unit
) {
   var var37: java.util.List;
   label121: {
      val var10000: java.lang.String = System.getenv("AURALYS_POSTER_ONLY");
      if (var10000 != null) {
         var37 = StringsKt.split$default(var10000, new char[]{','}, false, 0, 6, null);
         if (var37 != null) {
            val var25: java.lang.Iterable = var37;
            val bytes: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var37, 10));

            for (Object item$iv$iv : $this$map$iv) {
               bytes.add(StringsKt.trim(var18 as java.lang.String).toString());
            }

            var37 = bytes as java.util.List;
            break label121;
         }
      }

      var37 = null;
   }

   if (var37 != null) {
      var37 = var37;
      val ctl: java.lang.CharSequence = name;
      val var10001: Any;
      if (name.length() == 0) {
         var10001 = "main";
         var37 = var37;
      } else {
         var10001 = ctl;
      }

      if (!var37.contains(var10001)) {
         return;
      }
   }

   val var23: ObjectRef = new ObjectRef();
   PosterScreenKt.setPosterScreenSeed(PosterShotSceneKt::posterShotScene$shoot$lambda$7);
   val var24: ImageComposeScene = new ImageComposeScene(
      w,
      h,
      DensityKt.Density$default(1.0F, 0.0F, 2, null),
      null,
      ComposableLambdaKt.composableLambdaInstance(-1658048358, true, PosterShotSceneKt::posterShotScene$shoot$lambda$8) as Function2,
      8,
      null
   );
   val var26: Long = System.nanoTime();
   var n: Int = 0;

   while (true) {
      posterShotScene$shoot$frame(var24, var26);
      Thread.sleep(100L);
      n++;
      if (n >= 14 && wait.invoke(var23.element, n) as java.lang.Boolean) {
         break;
      }

      if ((System.nanoTime() - var26) / 1000000000L > 150L) {
         System.out.println("poster scene: $name did not become ready in time");
         break;
      }
   }

   posterShotScene$putCovers(var23.element as PosterController);
   after.invoke(var23.element);
   val var27: Byte = 6;

   for (int var29 = 0; var29 < var27; var29++) {
      posterShotScene$shoot$frame(var24, var26);
      Thread.sleep(100L);
   }

   var var45: CutoutPhase;
   label94: {
      val var39: Data = Image.encodeToData$default(posterShotScene$shoot$frame(var24, var26), EncodedImageFormat.PNG, 0, 0, 6, null);
      val var28: ByteArray = var39.getBytes();
      val var30: File = new File(if (name.length() == 0) `$out` else StringsKt.replace$default(`$out`, ".png", "-$name.png", false, 4, null));
      FilesKt.writeBytes(var30, var28);
      var40 = var30.getPath();
      val var10003: PosterController = var23.element as PosterController;
      if (var23.element as PosterController != null) {
         val var44: PosterState = var10003.getState();
         if (var44 != null) {
            var45 = var44.getCutout();
            break label94;
         }
      }

      var45 = null;
   }

   var var48: Int;
   label89: {
      val var10004: PosterController = var23.element as PosterController;
      if (var23.element as PosterController != null) {
         val var46: PosterState = var10004.getState();
         if (var46 != null) {
            val var47: SnapshotStateList = var46.getSongs();
            if (var47 != null) {
               var48 = var47.size();
               break label89;
            }
         }
      }

      var48 = null;
   }

   var var51: Int;
   label83: {
      val var10005: PosterController = var23.element as PosterController;
      if (var23.element as PosterController != null) {
         val var49: PosterState = var10005.getState();
         if (var49 != null) {
            val var50: SnapshotStateMap = var49.getCovers();
            if (var50 != null) {
               var51 = var50.size();
               break label83;
            }
         }
      }

      var51 = null;
   }

   System.out.println("poster scene: $var40 $wx$h, $var45, $var48 songs, $var51 covers in the state");
   if (name.length() == 0 && var23.element != null) {
      var37 = (java.util.List)var23.element;
      (var37 as PosterController).getState().setGlow((var37 as PosterController).getState().getGlow() + 0.001F);
      val var33: Byte = 3;

      for (int var34 = 0; var34 < var33; var34++) {
         posterShotScene$shoot$frame(var24, var26);
         Thread.sleep(100L);
      }

      val var42: File = new File(StringsKt.replace$default(`$out`, ".png", "-nudged.png", false, 4, null));
      val var43: Data = Image.encodeToData$default(posterShotScene$shoot$frame(var24, var26), EncodedImageFormat.PNG, 0, 0, 6, null);
      FilesKt.writeBytes(var42, var43.getBytes());
   }

   var24.close();
   PosterScreenKt.setPosterScreenSeed(null);
}

@JvmSynthetic
fun `posterShotScene$shoot$default`(
   var0: java.lang.String,
   var1: PlayerController,
   var2: java.lang.String,
   var3: Int,
   var4: Int,
   var5: Route,
   var6: Function2,
   var7: Function1,
   var8: Function1,
   var9: Int,
   var10: Any
) {
   if ((var9 and 64) != 0) {
      var6 = PosterShotSceneKt::posterShotScene$shoot$lambda$2;
   }

   if ((var9 and 128) != 0) {
      var7 = PosterShotSceneKt::posterShotScene$shoot$lambda$3;
   }

   if ((var9 and 256) != 0) {
      var8 = PosterShotSceneKt::posterShotScene$shoot$lambda$4;
   }

   posterShotScene$shoot(var0, var1, var2, var3, var4, var5, var6, var7, var8);
}

fun `posterShotScene$lambda$11`(`$photo`: File, it: PosterController): Unit {
   it.loadPhoto(`$photo`);
   return Unit.INSTANCE;
}

fun `posterShotScene$lambda$12`(it: PosterController): Unit {
   if (it != null) {
      it.selectCard(1);
   }

   return Unit.INSTANCE;
}

fun `posterShotScene$lambda$13`(`$photo`: File, it: PosterController): Unit {
   it.loadPhoto(`$photo`);
   return Unit.INSTANCE;
}

fun `posterShotScene$lambda$14`(it: PosterController): Unit {
   if (it != null) {
      it.selectCard(0);
   }

   return Unit.INSTANCE;
}

fun `posterShotScene$lambda$15`(`$photo`: File, it: PosterController): Unit {
   it.loadPhoto(`$photo`);
   return Unit.INSTANCE;
}

fun `posterShotScene$lambda$16`(it: PosterController): Unit {
   if (it != null) {
      it.setScrollRequest(0.2F);
   }

   return Unit.INSTANCE;
}

fun `posterShotScene$lambda$17`(`$photo`: File, it: PosterController): Unit {
   it.loadPhoto(`$photo`);
   return Unit.INSTANCE;
}

fun `posterShotScene$lambda$18`(it: PosterController): Unit {
   if (it != null) {
      it.setScrollRequest(0.55F);
   }

   return Unit.INSTANCE;
}

fun `posterShotScene$lambda$19`(`$photo`: File, it: PosterController): Unit {
   it.loadPhoto(`$photo`);
   return Unit.INSTANCE;
}

fun `posterShotScene$lambda$20`(it: PosterController): Unit {
   if (it != null) {
      it.setScrollRequest(0.55F);
   }

   return Unit.INSTANCE;
}

fun `posterShotScene$lambda$21`(`$photo`: File, it: PosterController): Unit {
   it.loadPhoto(`$photo`);
   return Unit.INSTANCE;
}

fun `posterShotScene$lambda$22`(it: PosterController): Unit {
   if (it != null) {
      it.setScrollRequest(1.0F);
   }

   return Unit.INSTANCE;
}

fun `posterShotScene$lambda$23`(`$photo`: File, it: PosterController): Unit {
   it.loadPhoto(`$photo`);
   return Unit.INSTANCE;
}

fun `posterShotScene$lambda$24`(c: PosterController): Unit {
   if (c != null) {
      PosterController.addSticker$default(c, StickerKind.BURUNG, null, 2, null);
      PosterController.addSticker$default(c, StickerKind.KILAU, null, 2, null);
      c.getState()
         .getStickers()
         .set(0, PosterSticker.copy$default(c.getState().getStickers().get(0) as PosterSticker, 0, null, 780.0F, 1020.0F, 0.9F, 15.0F, false, null, 195, null));
      c.getState()
         .getStickers()
         .set(1, PosterSticker.copy$default(c.getState().getStickers().get(1) as PosterSticker, 0, null, 180.0F, 260.0F, 0.6F, 0.0F, false, null, 227, null));

      for (StickerLibItem item : CollectionsKt.take((java.lang.Iterable)c.getLibrary(), 2)) {
         val var10000: ImageBitmap = PosterStickerLibrary.INSTANCE.load(PosterStickerLibrary.INSTANCE.defaultFolder(), last.getKey());
         if (var10000 != null) {
            (c.getState().getStickerImages() as java.util.Map).put(last.getKey(), var10000);
            c.getState().addSticker(StickerKind.CUSTOM, last.getKey());
         }
      }

      var var6: Int = CollectionsKt.getLastIndex(c.getState().getStickers() as java.util.List);
      if (var6 >= 2) {
         c.getState()
            .getStickers()
            .set(
               var6 - 1,
               PosterSticker.copy$default(
                  c.getState().getStickers().get(var6 - 1) as PosterSticker, 0, null, 300.0F, 1300.0F, 0.7F, -10.0F, false, null, 195, null
               )
            );
      }

      var6 = CollectionsKt.getLastIndex(c.getState().getStickers() as java.util.List);
      if (var6 >= 2) {
         c.getState()
            .getStickers()
            .set(
               var6,
               PosterSticker.copy$default(c.getState().getStickers().get(var6) as PosterSticker, 0, null, 820.0F, 300.0F, 0.6F, 12.0F, false, null, 195, null)
            );
      }

      c.setScrollRequest(0.5F);
   }

   return Unit.INSTANCE;
}

fun `posterShotScene$lambda$25`(`$photo`: File, it: PosterController): Unit {
   it.loadPhoto(`$photo`);
   return Unit.INSTANCE;
}

fun `posterShotScene$lambda$26`(c: PosterController): Unit {
   if (c != null) {
      c.selectCard(1);
   }

   if (c != null) {
      c.setScrollRequest(0.72F);
   }

   return Unit.INSTANCE;
}

fun `posterShotScene$lambda$27`(`$photo`: File, it: PosterController): Unit {
   it.loadPhoto(`$photo`);
   return Unit.INSTANCE;
}

fun `posterShotScene$lambda$28`(it: PosterController): Unit {
   if (it != null) {
      it.setScrollRequest(0.93F);
   }

   return Unit.INSTANCE;
}

fun `posterShotScene$lambda$29`(`$photo`: File, it: PosterController): Unit {
   it.loadPhoto(`$photo`);
   return Unit.INSTANCE;
}

fun `posterShotScene$lambda$30`(c: PosterController): Unit {
   if (c != null) {
      c.rotatePhoto();
   }

   if (c != null) {
      c.mirrorPhoto();
   }

   if (c != null) {
      c.setZoom(0.8F);
   }

   if (c != null) {
      c.setScrollRequest(0.2F);
   }

   return Unit.INSTANCE;
}

fun `posterShotScene$lambda$31`(`$photo`: File, it: PosterController): Unit {
   it.loadPhoto(`$photo`);
   return Unit.INSTANCE;
}

fun `posterShotScene$lambda$32$0`(): Unit {
   return Unit.INSTANCE;
}

fun `posterShotScene$lambda$32`(it: PosterController): Unit {
   PosterScreenKt.askToLeave(new LeaveGuard(), PosterShotSceneKt::posterShotScene$lambda$32$0);
   return Unit.INSTANCE;
}

fun `posterShotScene$lambda$35`(it: PosterController): Unit {
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1339099905, startOffset = 9513, endOffset = 9560)
fun `posterShotScene$lambda$36$0`(`$items`: java.util.List, dismiss: Function0, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "CN(dismiss)152@9526L32:PosterShotScene.kt#jtpkeh");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(dismiss)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1339099905, `$dirty`, -1, "com.auralys.desktop.poster.posterShotScene.<anonymous>.<anonymous> (PosterShotScene.kt:152)");
      }

      PosterPickerKt.PosterPickerHost(`$items`, dismiss, `$composer`, 112 and `$dirty` shl 3);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `posterShotScene$lambda$36`(`$items`: java.util.List, it: PosterController): Unit {
   Overlay.INSTANCE
      .showDialog(
         ComposableLambdaKt.composableLambdaInstance(1339099905, true, PosterShotSceneKt::posterShotScene$lambda$36$0) as ((() -> Unit)?, Composer?, Int?) -> Unit
      );
   return Unit.INSTANCE;
}

fun `posterShotScene$lambda$37`(`$photo`: File, it: PosterController): Unit {
   it.loadPhoto(`$photo`);
   return Unit.INSTANCE;
}

fun `posterShotScene$lambda$38$0`(): Unit {
   return Unit.INSTANCE;
}

fun `posterShotScene$lambda$38`(it: PosterController): Unit {
   Toasts.INSTANCE.show("Poster tersimpan", false, "Buka folder", PosterShotSceneKt::posterShotScene$lambda$38$0);
   Toasts.show$default(Toasts.INSTANCE, "Berkas itu bukan foto.", true, null, null, 12, null);
   return Unit.INSTANCE;
}

fun `posterShotScene$shoot$lambda$7`(`$ctl`: ObjectRef, `$seed`: Function1, c: PosterController): Unit {
   `$ctl`.element = c;
   `$seed`.invoke(c);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1658048358, startOffset = 4586, endOffset = 4622)
fun `posterShotScene$shoot$lambda$8`(`$player`: PlayerController, `$route`: Route, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C75@4588L32:PosterShotScene.kt#jtpkeh");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1658048358, `$changed`, -1, "com.auralys.desktop.poster.posterShotScene.shoot.<anonymous> (PosterShotScene.kt:75)");
      }

      AppKt.App(`$player`, NoWindowHost.INSTANCE, `$route`, false, false, null, `$composer`, 48 or PlayerController.$stable, 56);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `posterShotScene$shoot$lambda$2`(var0: PosterController, var1: Int): Boolean {
   return true;
}

fun `posterShotScene$shoot$lambda$3`(it: PosterController): Unit {
   return Unit.INSTANCE;
}

fun `posterShotScene$shoot$lambda$4`(it: PosterController): Unit {
   return Unit.INSTANCE;
}

@JvmSynthetic
fun `access$posterShotScene$waitReady`(ctl: PosterController, frames: Int): Boolean {
   return posterShotScene$waitReady(ctl, frames);
}
