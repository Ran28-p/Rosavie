package com.auralys.desktop.poster

import androidx.compose.runtime.FloatState
import androidx.compose.runtime.PrimitiveSnapshotStateKt
import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.State
import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import com.auralys.desktop.Toasts
import java.io.File
import java.lang.runtime.SwitchBootstraps
import java.util.ArrayList
import java.util.HashSet
import java.util.concurrent.CancellationException
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.ConcurrentHashMap.KeySetView
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.Boxing
import kotlin.coroutines.jvm.internal.SpillingKt
import kotlin.enums.EnumEntries
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nPosterController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PosterController.kt\ncom/auralys/desktop/poster/PosterController\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,598:1\n1745#2:599\n1820#2,3:600\n2199#2,2:603\n1745#2:624\n1820#2,3:625\n1745#2:628\n1820#2,3:629\n85#3:605\n117#3,2:606\n85#3:608\n117#3,2:609\n85#3:611\n117#3,2:612\n85#3:614\n117#3,2:615\n85#3:620\n117#3,2:621\n80#4:617\n113#4,2:618\n1#5:623\n*S KotlinDebug\n*F\n+ 1 PosterController.kt\ncom/auralys/desktop/poster/PosterController\n*L\n85#1:599\n85#1:600,3\n92#1:603,2\n278#1:624\n278#1:625,3\n314#1:628\n314#1:629,3\n52#1:605\n52#1:606,2\n55#1:608\n55#1:609,2\n59#1:611\n59#1:612,2\n62#1:614\n62#1:615,2\n71#1:620\n71#1:621,2\n68#1:617\n68#1:618,2\n*E\n"])
public class PosterController(songs: List<PosterSong>,
   scope: CoroutineScope,
   io: CoroutineDispatcher = Dispatchers.getIO(),
   loader: (File) -> Photo = PosterController::_init_$lambda$0,
   cutout: (File, Photo, Continuation<Matte>) -> Any? = (new Function3<File, Photo, Continuation<? super Matte>, Object>(null) {
         int label;

         {
            super(3, `$completion`);
         }

         public final Object invokeSuspend(Object $result) {
            val file: File = this.L$0 as File;
            val photo: Photo = this.L$1 as Photo;
            val var4x: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            var var10000: Any;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure(`$result`);
                  var10000 = CutoutRunner.INSTANCE;
                  val var10003: Continuation = this as Continuation;
                  this.L$0 = SpillingKt.nullOutSpilledVariable(file);
                  this.L$1 = SpillingKt.nullOutSpilledVariable(photo);
                  this.label = 1;
                  var10000 = (CutoutRunner)var10000.run(file, photo, var10003);
                  if (var10000 === var4x) {
                     return var4x;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure(`$result`);
                  var10000 = (CutoutRunner)`$result`;
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            return var10000;
         }

         public final Object invoke(File p1, Photo p2, Continuation<? super Matte> p3) {
            val var4: Function3 = new <anonymous constructor>(p3);
            var4.L$0 = p1;
            var4.L$1 = p2;
            return var4.invokeSuspend(Unit.INSTANCE);
         }
      }) as Function3,
   coverLoader: (String?, Continuation<Pair<ImageBitmap, Color?>?>) -> Any? = (
         new Function2<java.lang.String, Continuation<? super Pair<? extends ImageBitmap, ? extends Color>>, Object>(null) {
            int label;

            {
               super(2, `$completion`);
            }

            public final Object invokeSuspend(Object $result) {
               val it: java.lang.String = this.L$0 as java.lang.String;
               val var3x: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               var var10000: Any;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     val var10001: Continuation = this as Continuation;
                     this.L$0 = SpillingKt.nullOutSpilledVariable(it);
                     this.label = 1;
                     var10000 = PosterModelKt.loadPosterCover(it, var10001);
                     if (var10000 === var3x) {
                        return var3x;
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
               val var3: Function2 = new <anonymous constructor>(`$completion`);
               var3.L$0 = value;
               return var3 as Continuation<Unit>;
            }

            public final Object invoke(java.lang.String p1, Continuation<? super Pair<? extends ImageBitmap, Color>> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }
      ) as Function2,
   exporter: (PosterState, File) -> Unit = PosterController::_init_$lambda$1,
   clipboard: (ByteArray) -> Boolean = PosterController::_init_$lambda$2,
   saveDir: () -> File = PosterController::_init_$lambda$3,
   openFolder: (File) -> Unit = PosterController::_init_$lambda$4,
   notify: (String, Boolean, String?, (() -> Unit)?) -> Unit = PosterController::_init_$lambda$5,
   renderPng: (PosterState) -> ByteArray = PosterController::_init_$lambda$6,
   stickerFolder: () -> File = PosterController::_init_$lambda$7
) {
   private final val scope: CoroutineScope
   private final val io: CoroutineDispatcher
   private final val loader: (File) -> Photo
   private final val cutout: (File, Photo, Continuation<Matte>) -> Any?
   private final val coverLoader: (String?, Continuation<Pair<ImageBitmap, Color?>?>) -> Any?
   private final val exporter: (PosterState, File) -> Unit
   private final val clipboard: (ByteArray) -> Boolean
   private final val saveDir: () -> File
   private final val openFolder: (File) -> Unit
   private final val notify: (String, Boolean, String?, (() -> Unit)?) -> Unit
   private final val renderPng: (PosterState) -> ByteArray
   private final val stickerFolder: () -> File
   public final val state: PosterState

   public final var loading: Boolean
      public final get() {
         return (this.loading$delegate as State).getValue() as java.lang.Boolean;
      }

      public final set(<set-?>) {
         this.loading$delegate.setValue(var1);
      }


   public final var exporting: ExportJob
      public final get() {
         return (this.exporting$delegate as State).getValue() as ExportJob;
      }

      public final set(<set-?>) {
         this.exporting$delegate.setValue(var1);
      }


   public final var dropHover: Boolean
      public final get() {
         return (this.dropHover$delegate as State).getValue() as java.lang.Boolean;
      }

      public final set(<set-?>) {
         this.dropHover$delegate.setValue(var1);
      }


   public final var stickerDropHover: Boolean
      public final get() {
         return (this.stickerDropHover$delegate as State).getValue() as java.lang.Boolean;
      }

      public final set(<set-?>) {
         this.stickerDropHover$delegate.setValue(var1);
      }


   public final val library: SnapshotStateList<StickerLibItem>

   public final var scrollRequest: Float
      public final get() {
         return (this.scrollRequest$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.scrollRequest$delegate.setFloatValue(var1);
      }


   public final var previewBounds: Rect
      public final get() {
         return (this.previewBounds$delegate as State).getValue() as Rect;
      }

      public final set(<set-?>) {
         this.previewBounds$delegate.setValue(var1);
      }


   private final var photoJob: Job?
   private final var generation: Int
   private final var released: Boolean
   private final val requestedCovers: HashSet<String>
   private final val live: MutableSet<String>
   private final val openedSongIds: List<String>
   private final var baseline: Int

   public final val canEditPhoto: Boolean
      public final get() {
         return this.state.getPhoto() != null && !this.getLoading() && this.state.getCutout() != CutoutPhase.RUNNING;
      }


   public final val isReleased: Boolean
      public final get() {
         return this.released;
      }


   private final var drag: com.auralys.desktop.poster.PosterController.Drag
   private final var lastX: Float
   private final var lastY: Float

   public final val dragging: Boolean
      public final get() {
         return this.drag != PosterController.Drag.NONE;
      }


   init {
      this.scope = scope;
      this.io = io;
      this.loader = loader;
      this.cutout = cutout;
      this.coverLoader = coverLoader;
      this.exporter = exporter;
      this.clipboard = clipboard;
      this.saveDir = saveDir;
      this.openFolder = openFolder;
      this.notify = notify;
      this.renderPng = renderPng;
      this.stickerFolder = stickerFolder;
      this.state = new PosterState();
      this.loading$delegate = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
      this.exporting$delegate = SnapshotStateKt.mutableStateOf$default(ExportJob.NONE, null, 2, null);
      this.dropHover$delegate = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
      this.stickerDropHover$delegate = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
      this.library = SnapshotStateKt.mutableStateListOf();
      this.scrollRequest$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(-1.0F);
      this.previewBounds$delegate = SnapshotStateKt.mutableStateOf$default(Rect.Companion.getZero(), null, 2, null);
      this.requestedCovers = new HashSet<>();
      val var10001: KeySetView = ConcurrentHashMap.newKeySet();
      this.live = var10001;
      val `$this$forEach$iv`: java.lang.Iterable = CollectionsKt.take(songs, 5);
      val `element$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(`$this$forEach$iv`, 10));

      for (Object item$iv$iv : $this$forEach$iv) {
         `element$iv`.add((`item$iv$iv` as PosterSong).getId());
      }

      this.openedSongIds = `element$iv` as MutableList<java.lang.String>;
      this.state.setSongs(songs);

      for (Object element$ivx : $this$forEach$iv) {
         this.live.add((`element$ivx` as PosterSong).getId());
      }

      this.loadCovers();
      this.loadLibrary();
      this.baseline = this.signature();
      this.drag = PosterController.Drag.NONE;
   }

   public fun loadCovers() {
      for (PosterSong song : this.state.getSongs().toList()) {
         if (!(this.state.getCovers() as java.util.Map).containsKey(song.getId()) && this.requestedCovers.add(song.getId())) {
            BuildersKt.launch$default(
               this.scope,
               null,
               null,
               (
                  new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, song, null) {
                     int label;

                     {
                        super(2, `$completionx`);
                        this.this$0 = `$receiver`;
                        this.$song = `$song`;
                     }

                     // $VF: Handled exception range with multiple entry points by splitting it
                     // $VF: Duplicated exception handlers to handle obfuscated exceptions
                     public final Object invokeSuspend(Object $result) {
                        var var3: Pair;
                        label47: {
                           val var6: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           var var10000: Any;
                           switch (this.label) {
                              case 0:
                                 ResultKt.throwOnFailure(`$result`);

                                 try {
                                    var10000 = PosterController.access$getIo$p(this.this$0) as CoroutineContext;
                                    val var10001: Function2 = (
                                       new Function2<CoroutineScope, Continuation<? super Pair<? extends ImageBitmap, ? extends Color>>, Object>(
                                          this.this$0, this.$song, null
                                       ) {
                                          int label;

                                          {
                                             super(2, `$completionx`);
                                             this.this$0 = `$receiver`;
                                             this.$song = `$song`;
                                          }

                                          public final Object invokeSuspend(Object $result) {
                                             val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                             var var10000: Any;
                                             switch (this.label) {
                                                case 0:
                                                   ResultKt.throwOnFailure(`$result`);
                                                   var10000 = PosterController.access$getCoverLoader$p(this.this$0);
                                                   val var10001: java.lang.String = this.$song.getCoverUrl();
                                                   this.label = 1;
                                                   var10000 = (Function2)var10000.invoke(var10001, this);
                                                   if (var10000 === var2) {
                                                      return var2;
                                                   }
                                                   break;
                                                case 1:
                                                   ResultKt.throwOnFailure(`$result`);
                                                   var10000 = (Function2)`$result`;
                                                   break;
                                                default:
                                                   throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                             }

                                             return var10000;
                                          }

                                          public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                             return (new <anonymous constructor>(this.this$0, this.$song, `$completion`)) as Continuation<Unit>;
                                          }

                                          public final Object invoke(CoroutineScope p1, Continuation<? super Pair<? extends ImageBitmap, Color>> p2) {
                                             return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                                          }
                                       }
                                    ) as Function2;
                                    val var10002: Continuation = this as Continuation;
                                    this.label = 1;
                                    var10000 = BuildersKt.withContext((CoroutineContext)var10000, var10001, var10002);
                                 } catch (var9: CancellationException) {
                                    throw var9;
                                 } catch (var10: java.lang.Throwable) {
                                    var3 = null;
                                    break label47;
                                 }

                                 if (var10000 === var6) {
                                    return var6;
                                 }
                                 break;
                              case 1:
                                 try {
                                    ResultKt.throwOnFailure(`$result`);
                                    var10000 = `$result`;
                                    break;
                                 } catch (var11: CancellationException) {
                                    throw var11;
                                 } catch (var12: java.lang.Throwable) {
                                    var3 = null;
                                    break label47;
                                 }
                              default:
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           try {
                              var3 = var10000 as Pair;
                           } catch (var7: CancellationException) {
                              throw var7;
                           } catch (var8: java.lang.Throwable) {
                              var3 = null;
                           }
                        }

                        if (!PosterController.access$getReleased$p(this.this$0) && var3 != null) {
                           val bitmap: ImageBitmap = var3.component1() as ImageBitmap;
                           val tint: Color = var3.component2() as Color;
                           if (PosterController.access$getLive$p(this.this$0).contains(this.$song.getId())) {
                              (this.this$0.getState().getCovers() as java.util.Map).put(this.$song.getId(), bitmap);
                              if (tint != null) {
                                 (this.this$0.getState().getTints() as java.util.Map).put(this.$song.getId(), tint);
                              }
                           }

                           return Unit.INSTANCE;
                        } else {
                           return Unit.INSTANCE;
                        }
                     }

                     public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (new <anonymous constructor>(this.this$0, this.$song, `$completion`)) as Continuation<Unit>;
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
      }
   }

   public fun openFiles(files: List<File>): Job? {
      val v: PosterDrop.Verdict = PosterDrop.verdict$default(PosterDrop.INSTANCE, files, null, null, 6, null);
      var var10000: Job;
      switch (SwitchBootstraps.typeSwitch<"typeSwitch",PosterDrop.Verdict.Accept,PosterDrop.Verdict.Reject>(v, 0)) {
         case 0:
            var10000 = this.loadPhoto((v as PosterDrop.Verdict.Accept).getFile());
            break;
         case 1:
            this.notify.invoke((v as PosterDrop.Verdict.Reject).getMessage(), true, null, null);
            var10000 = null;
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      return var10000;
   }

   public fun loadPhoto(file: File): Job {
      if (this.photoJob != null) {
         Job.cancel$default(this.photoJob, null, 1, null);
      }

      this.generation++;
      val mine: Int = this.generation;
      this.setLoading(true);
      val job: Job = BuildersKt.launch$default(
         this.scope,
         null,
         null,
         (
            new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, mine, file, null)// $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
         ) as Function2,
         3,
         null
      );
      this.photoJob = job;
      return job;
   }

   public fun removePhoto() {
      val var1: Int = this.generation++;
      if (this.photoJob != null) {
         Job.cancel$default(this.photoJob, null, 1, null);
      }

      this.photoJob = null;
      this.setLoading(false);
      this.state.setPhoto(null);
      this.state.setCutout(CutoutPhase.NONE);
      this.resetPhotoView();
   }

   public fun resetPhotoView() {
      this.state.setPhotoZoom(1.0F);
      this.state.setPhotoPanX(0.0F);
      this.state.setPhotoPanY(0.0F);
   }

   public fun setZoom(z: Float) {
      val var10000: PosterPhoto = this.state.getPhoto();
      if (var10000 != null) {
         val nz: Float = RangesKt.coerceIn(z, 0.5F, 3.0F);
         val k: Float = nz / this.state.getPhotoZoom();
         val var5: Pair = PosterEdit.INSTANCE.clampPan(var10000.getW(), var10000.getH(), nz, this.state.getPhotoPanX() * k, this.state.getPhotoPanY() * k);
         val px: Float = (var5.component1() as java.lang.Number).floatValue();
         val py: Float = (var5.component2() as java.lang.Number).floatValue();
         this.state.setPhotoZoom(nz);
         this.state.setPhotoPanX(px);
         this.state.setPhotoPanY(py);
      }
   }

   public fun setPan(x: Float, y: Float) {
      val var10000: PosterPhoto = this.state.getPhoto();
      if (var10000 != null) {
         val var4: Pair = PosterEdit.INSTANCE.clampPan(var10000.getW(), var10000.getH(), this.state.getPhotoZoom(), x, y);
         val py: Float = (var4.component2() as java.lang.Number).floatValue();
         this.state.setPhotoPanX((var4.component1() as java.lang.Number).floatValue());
         this.state.setPhotoPanY(py);
      }
   }

   public fun fillScreen() {
      this.resetPhotoView();
   }

   public fun fitWhole() {
      val var10000: PosterPhoto = this.state.getPhoto();
      if (var10000 != null) {
         this.state.setPhotoZoom(PosterEdit.INSTANCE.fitZoom(var10000.getW(), var10000.getH()));
         this.state.setPhotoPanX(0.0F);
         this.state.setPhotoPanY(0.0F);
      }
   }

   public fun rotatePhoto() {
      val var10000: PosterPhoto = this.state.getPhoto();
      if (var10000 != null) {
         if (this.getCanEditPhoto()) {
            this.swapPhoto(PosterPhotoOps.INSTANCE.rotateRight(var10000));
         }
      }
   }

   public fun mirrorPhoto() {
      val var10000: PosterPhoto = this.state.getPhoto();
      if (var10000 != null) {
         if (this.getCanEditPhoto()) {
            this.swapPhoto(PosterPhotoOps.INSTANCE.mirror(var10000));
         }
      }
   }

   private fun swapPhoto(n: PosterPhoto) {
      this.state.setPhoto(n);
      val var2: Pair = PosterEdit.INSTANCE.clampPan(n.getW(), n.getH(), this.state.getPhotoZoom(), this.state.getPhotoPanX(), this.state.getPhotoPanY());
      val py: Float = (var2.component2() as java.lang.Number).floatValue();
      this.state.setPhotoPanX((var2.component1() as java.lang.Number).floatValue());
      this.state.setPhotoPanY(py);
   }

   public fun signature(): Int {
      var var8: Int = CollectionsKt.joinToString$default(
                  this.state.getSongs() as java.lang.Iterable, ",", null, null, 0, null, PosterController::signature$lambda$0, 30, null
               )
               .hashCode()
            * 31
         + this.state.getPoses().toList().hashCode();
      var var2: java.util.Iterator = CollectionsKt.listOf(
            new java.lang.Float[]{
               this.state.getGlow(),
               this.state.getDim(),
               this.state.getBlur(),
               this.state.getPhotoZoom(),
               this.state.getPhotoPanX(),
               this.state.getPhotoPanY(),
               this.state.getFxBloom(),
               this.state.getFxLeak(),
               this.state.getFxStreak(),
               this.state.getFxSparkle(),
               this.state.getFxGrain(),
               this.state.getFxRim()
            }
         )
         .iterator();

      while (var2.hasNext()) {
         var8 = var8 * 31 + java.lang.Float.hashCode((var2.next() as java.lang.Number).floatValue());
      }

      var var10000: Int = (var8 * 31 + this.state.getLayout().hashCode()) * 31;
      val var10001: Color = this.state.getGlowTint-QN2ZGVo();
      var8 = (var10000 + (if (var10001 != null) Color.hashCode-impl(var10001.unbox-impl()) else 0)) * 31 + this.state.getGrade().hashCode();
      var2 = CollectionsKt.listOf(
            new java.lang.Float[]{
               this.state.getCardPerspective(),
               this.state.getCardThickness(),
               this.state.getCardFrost(),
               this.state.getCardOpacity(),
               this.state.getCardCorner(),
               this.state.getCardGloss(),
               this.state.getCardDof(),
               this.state.getShadowStrength(),
               this.state.getShadowBlur(),
               this.state.getShadowDistance(),
               this.state.getShadowAngle()
            }
         )
         .iterator();

      while (var2.hasNext()) {
         var8 = var8 * 31 + java.lang.Float.hashCode((var2.next() as java.lang.Number).floatValue());
      }

      var10000 = (
            (
                     ((var8 * 31 + this.state.getMaterial().hashCode()) * 31 + this.state.getShadowTone().hashCode()) * 31
                        + this.state.getStickers().toList().hashCode()
                  )
                  * 31
               + this.state.getCutout().hashCode()
         )
         * 31;
      val var21: PosterPhoto = this.state.getPhoto();
      return var10000 + (if (var21 != null) System.identityHashCode(var21) * 31 + var21.getVersion() else -1);
   }

   public fun needsConfirm(): Boolean {
      val var10000: PosterExit = PosterExit.INSTANCE;
      val var10001: Boolean = this.state.getPhoto() != null;
      val `$this$map$iv`: java.lang.Iterable = this.state.getSongs() as java.lang.Iterable;
      val `destination$iv$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(`$this$map$iv`, 10));

      for (Object item$iv$iv : $this$map$iv) {
         `destination$iv$iv`.add((`item$iv$iv` as PosterSong).getId());
      }

      return var10000.needsConfirm(var10001, !(`destination$iv$iv` as java.util.List == this.openedSongIds), this.signature() != this.baseline);
   }

   public fun release() {
      this.released = true;
      val var1: Int = this.generation++;
      if (this.photoJob != null) {
         Job.cancel$default(this.photoJob, null, 1, null);
      }

      this.photoJob = null;
      this.setLoading(false);
      this.state.setPhoto(null);
      this.state.setCutout(CutoutPhase.NONE);
      this.state.getCovers().clear();
      this.state.getTints().clear();
      this.state.getStickers().clear();
      this.state.getStickerImages().clear();
      this.state.setSelectedSticker(-1);
      this.library.clear();
      this.state.getSongs().clear();
      this.state.getPoses().clear();
      this.state.setSelected(-1);
      this.requestedCovers.clear();
      this.live.clear();
   }

   public fun selectCard(i: Int) {
      this.state.setSelected(if (0 <= i && i < (this.state.getSongs() as java.util.Collection).size()) i else -1);
      if (this.state.getSelected() >= 0) {
         this.state.setSelectedSticker(-1);
      }
   }

   public fun moveSong(i: Int, delta: Int) {
      PosterEdit.INSTANCE.moveSong(this.state, i, delta);
   }

   public fun removeSong(i: Int) {
      if (PosterEdit.INSTANCE.removeSong(this.state, i)) {
         val var10000: java.util.Set = this.live;
         val `$this$map$iv`: java.lang.Iterable = this.state.getSongs() as java.lang.Iterable;
         val `destination$iv$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(`$this$map$iv`, 10));

         for (Object item$iv$iv : $this$map$iv) {
            `destination$iv$iv`.add((`item$iv$iv` as PosterSong).getId());
         }

         var10000.retainAll(CollectionsKt.toSet(`destination$iv$iv` as java.util.List));
      }
   }

   public fun resetCard(i: Int) {
      val var10000: CardPose = PosterEdit.INSTANCE.layoutPose(this.state, i);
      if (var10000 != null) {
         if (0 <= i && i < (this.state.getPoses() as java.util.Collection).size()) {
            this.state.getPoses().set(i, var10000);
         }
      }
   }

   public fun updateCard(change: (CardPose) -> CardPose) {
      val i: Int = this.state.getSelected();
      if (0 <= i && i < (this.state.getPoses() as java.util.Collection).size()) {
         this.state.getPoses().set(i, change.invoke(this.state.getPoses().get(i)));
      }
   }

   public fun selectSticker(i: Int) {
      this.state.setSelectedSticker(if (0 <= i && i < (this.state.getStickers() as java.util.Collection).size()) i else -1);
      if (this.state.getSelectedSticker() >= 0) {
         this.state.setSelected(-1);
      }
   }

   public fun addSticker(kind: StickerKind, imageKey: String? = null): Int {
      val i: Int = this.state.addSticker(kind, imageKey);
      if (i < 0 && this.state.getStickers().size() >= 30) {
         this.notify.invoke("Paling banyak 30 stiker.", true, null, null);
      }

      return i;
   }

   public fun duplicateSticker(): Int {
      val i: Int = this.state.getSelectedSticker();
      if (0 > i || i >= (this.state.getStickers() as java.util.Collection).size()) {
         return -1;
      } else {
         val n: Int = this.state.duplicateSticker(i);
         if (n < 0) {
            this.notify.invoke("Paling banyak 30 stiker.", true, null, null);
         }

         return n;
      }
   }

   public fun deleteSticker() {
      val i: Int = this.state.getSelectedSticker();
      if (0 <= i && i < (this.state.getStickers() as java.util.Collection).size()) {
         this.state.removeSticker(i);
      }
   }

   public fun flipSticker() {
      this.updateSticker(PosterController::flipSticker$lambda$0);
   }

   public fun setStickerScale(scale: Float) {
      this.updateSticker(PosterController::setStickerScale$lambda$0);
   }

   public fun setStickerRotation(degrees: Float) {
      this.updateSticker(PosterController::setStickerRotation$lambda$0);
   }

   public fun loadLibrary() {
      BuildersKt.launch$default(
         this.scope,
         null,
         null,
         (
            new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null) {
               Object L$0;
               Object L$1;
               Object L$2;
               Object L$3;
               int label;

               {
                  super(2, `$completionx`);
                  this.this$0 = `$receiver`;
               }

               // $VF: Handled exception range with multiple entry points by splitting it
               // $VF: Duplicated exception handlers to handle obfuscated exceptions
               // $VF: Irreducible bytecode was duplicated to produce valid code
               public final Object invokeSuspend(Object $result) {
                  val var13: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  var c: File;
                  var keys: java.util.List;
                  var var4: java.util.Iterator;
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure(`$result`);

                        var var42: Any;
                        try {
                           c = PosterController.access$getStickerFolder$p(this.this$0).invoke() as File;
                           var42 = PosterController.access$getIo$p(this.this$0) as CoroutineContext;
                           val var10001: Function2 = (
                              new Function2<CoroutineScope, Continuation<? super java.util.List<? extends java.lang.String>>, Object>(c, null) {
                                 int label;

                                 {
                                    super(2, `$completionx`);
                                    this.$folder = `$folder`;
                                 }

                                 public final Object invokeSuspend(Object $result) {
                                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                       case 0:
                                          ResultKt.throwOnFailure(`$result`);
                                          return PosterStickerLibrary.INSTANCE.list(this.$folder);
                                       default:
                                          throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                 }

                                 public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                    return (new <anonymous constructor>(this.$folder, `$completion`)) as Continuation<Unit>;
                                 }

                                 public final Object invoke(CoroutineScope p1, Continuation<? super java.util.List<java.lang.String>> p2) {
                                    return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                                 }
                              }
                           ) as Function2;
                           val var10002: Continuation = this as Continuation;
                           this.L$0 = c;
                           this.label = 1;
                           var42 = BuildersKt.withContext((CoroutineContext)var42, var10001, var10002);
                        } catch (var18: CancellationException) {
                           throw var18;
                        } catch (var19: java.lang.Throwable) {
                           return Unit.INSTANCE;
                        }

                        if (var42 === var13) {
                           return var13;
                        }

                        try {
                           keys = var42 as java.util.List;
                           var4 = (var42 as java.util.List).iterator();
                           break;
                        } catch (var26: CancellationException) {
                           throw var26;
                        } catch (var27: java.lang.Throwable) {
                           return Unit.INSTANCE;
                        }
                     case 1:
                        c = this.L$0 as File;

                        var var40: Any;
                        try {
                           ResultKt.throwOnFailure(`$result`);
                           var40 = `$result`;
                        } catch (var20: CancellationException) {
                           throw var20;
                        } catch (var21: java.lang.Throwable) {
                           return Unit.INSTANCE;
                        }

                        try {
                           keys = var40 as java.util.List;
                           var4 = (var40 as java.util.List).iterator();
                           break;
                        } catch (var16: CancellationException) {
                           throw var16;
                        } catch (var17: java.lang.Throwable) {
                           return Unit.INSTANCE;
                        }
                     case 2:
                        val key: java.lang.String = this.L$3 as java.lang.String;
                        var4 = this.L$2 as java.util.Iterator;
                        keys = this.L$1 as java.util.List;
                        c = this.L$0 as File;

                        var var10000: Any;
                        try {
                           ResultKt.throwOnFailure(`$result`);
                           var10000 = `$result`;
                        } catch (var22: CancellationException) {
                           throw var22;
                        } catch (var23: java.lang.Throwable) {
                           return Unit.INSTANCE;
                        }

                        try {
                           var10000 = var10000 as ImageBitmap;
                           if (var10000 as ImageBitmap != null) {
                              if (PosterController.access$getReleased$p(this.this$0)) {
                                 return Unit.INSTANCE;
                              }

                              val `$this$none$iv`: java.lang.Iterable = this.this$0.getLibrary() as java.lang.Iterable;
                              var var39: Boolean;
                              if (`$this$none$iv` is java.util.Collection && (`$this$none$iv` as java.util.Collection).isEmpty()) {
                                 var39 = true;
                              } else {
                                 val var9: java.util.Iterator = `$this$none$iv`.iterator();

                                 while (true) {
                                    if (!var9.hasNext()) {
                                       var39 = true;
                                       break;
                                    }

                                    if ((var9.next() as StickerLibItem).getKey() == key) {
                                       var39 = false;
                                       break;
                                    }
                                 }
                              }

                              if (var39) {
                                 this.this$0.getLibrary().add(new StickerLibItem(key, (ImageBitmap)var10000));
                              }
                           }
                           break;
                        } catch (var24: CancellationException) {
                           throw var24;
                        } catch (var25: java.lang.Throwable) {
                           return Unit.INSTANCE;
                        }
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  while (true) {
                     var var30: java.lang.String;
                     var var44: Any;
                     try {
                        if (!var4.hasNext()) {
                           break;
                        }

                        var30 = var4.next() as java.lang.String;
                        var44 = PosterController.access$getIo$p(this.this$0) as CoroutineContext;
                        val var47: Function2 = (new Function2<CoroutineScope, Continuation<? super ImageBitmap>, Object>(c, var30, null) {
                           int label;

                           {
                              super(2, `$completionx`);
                              this.$folder = `$folder`;
                              this.$key = `$key`;
                           }

                           public final Object invokeSuspend(Object $result) {
                              IntrinsicsKt.getCOROUTINE_SUSPENDED();
                              switch (this.label) {
                                 case 0:
                                    ResultKt.throwOnFailure(`$result`);
                                    return PosterStickerLibrary.INSTANCE.thumbnail(this.$folder, this.$key);
                                 default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }
                           }

                           public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                              return (new <anonymous constructor>(this.$folder, this.$key, `$completion`)) as Continuation<Unit>;
                           }

                           public final Object invoke(CoroutineScope p1, Continuation<? super ImageBitmap> p2) {
                              return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                           }
                        }) as Function2;
                        val var48: Continuation = this as Continuation;
                        this.L$0 = c;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(keys);
                        this.L$2 = var4;
                        this.L$3 = var30;
                        this.label = 2;
                        var44 = BuildersKt.withContext((CoroutineContext)var44, var47, var48);
                     } catch (var14: CancellationException) {
                        throw var14;
                     } catch (var15: java.lang.Throwable) {
                        break;
                     }

                     if (var44 === var13) {
                        return var13;
                     }

                     try {
                        var44 = var44 as ImageBitmap;
                        if (var44 as ImageBitmap != null) {
                           if (PosterController.access$getReleased$p(this.this$0)) {
                              return Unit.INSTANCE;
                           }

                           val var32: java.lang.Iterable = this.this$0.getLibrary() as java.lang.Iterable;
                           var var46: Boolean;
                           if (var32 is java.util.Collection && (var32 as java.util.Collection).isEmpty()) {
                              var46 = true;
                           } else {
                              val var34: java.util.Iterator = var32.iterator();

                              while (true) {
                                 if (!var34.hasNext()) {
                                    var46 = true;
                                    break;
                                 }

                                 if ((var34.next() as StickerLibItem).getKey() == var30) {
                                    var46 = false;
                                    break;
                                 }
                              }
                           }

                           if (var46) {
                              this.this$0.getLibrary().add(new StickerLibItem(var30, (ImageBitmap)var44));
                           }
                        }
                     } catch (var28: CancellationException) {
                        throw var28;
                     } catch (var29: java.lang.Throwable) {
                        break;
                     }
                  }

                  return Unit.INSTANCE;
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (new <anonymous constructor>(this.this$0, `$completion`)) as Continuation<Unit>;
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

   public fun importStickers(files: List<File>): Job? {
      val v: PosterStickerLibrary.Verdict = PosterStickerLibrary.verdict$default(PosterStickerLibrary.INSTANCE, files, null, null, 6, null);
      val var10000: java.lang.String = CollectionsKt.firstOrNull(v.getRejected()) as java.lang.String;
      if (var10000 != null) {
         this.notify.invoke(var10000, true, null, null);
      }

      return if (v.getAccepted().isEmpty())
         null
         else
         BuildersKt.launch$default(
            this.scope,
            null,
            null,
            (
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(v, this, null)// $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         
            ) as Function2,
            3,
            null
         );
   }

   public fun placeLibrarySticker(key: String): Job? {
      if (this.state.getStickers().size() >= 30) {
         this.notify.invoke("Paling banyak 30 stiker.", true, null, null);
         return null;
      } else if (this.state.getStickerImages().containsKey(key)) {
         this.state.addSticker(StickerKind.CUSTOM, key);
         return null;
      } else {
         return BuildersKt.launch$default(
            this.scope,
            null,
            null,
            (
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, key, null) {
                  int label;

                  {
                     super(2, `$completionx`);
                     this.this$0 = `$receiver`;
                     this.$key = `$key`;
                  }

                  // $VF: Handled exception range with multiple entry points by splitting it
                  // $VF: Duplicated exception handlers to handle obfuscated exceptions
                  public final Object invokeSuspend(Object $result) {
                     var var3: ImageBitmap;
                     label47: {
                        val var5: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        var var10000: Any;
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure(`$result`);

                              try {
                                 var10000 = PosterController.access$getIo$p(this.this$0) as CoroutineContext;
                                 val var10001: Function2 = (
                                    new Function2<CoroutineScope, Continuation<? super ImageBitmap>, Object>(this.this$0, this.$key, null) {
                                       int label;

                                       {
                                          super(2, `$completionx`);
                                          this.this$0 = `$receiver`;
                                          this.$key = `$key`;
                                       }

                                       public final Object invokeSuspend(Object $result) {
                                          IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                          switch (this.label) {
                                             case 0:
                                                ResultKt.throwOnFailure(`$result`);
                                                return PosterStickerLibrary.INSTANCE
                                                   .load(PosterController.access$getStickerFolder$p(this.this$0).invoke() as File, this.$key);
                                             default:
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                          }
                                       }

                                       public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                          return (new <anonymous constructor>(this.this$0, this.$key, `$completion`)) as Continuation<Unit>;
                                       }

                                       public final Object invoke(CoroutineScope p1, Continuation<? super ImageBitmap> p2) {
                                          return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                                       }
                                    }
                                 ) as Function2;
                                 val var10002: Continuation = this as Continuation;
                                 this.label = 1;
                                 var10000 = BuildersKt.withContext((CoroutineContext)var10000, var10001, var10002);
                              } catch (var8: CancellationException) {
                                 throw var8;
                              } catch (var9: java.lang.Throwable) {
                                 var3 = null;
                                 break label47;
                              }

                              if (var10000 === var5) {
                                 return var5;
                              }
                              break;
                           case 1:
                              try {
                                 ResultKt.throwOnFailure(`$result`);
                                 var10000 = `$result`;
                                 break;
                              } catch (var10: CancellationException) {
                                 throw var10;
                              } catch (var11: java.lang.Throwable) {
                                 var3 = null;
                                 break label47;
                              }
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        try {
                           var3 = var10000 as ImageBitmap;
                        } catch (var6: CancellationException) {
                           throw var6;
                        } catch (var7: java.lang.Throwable) {
                           var3 = null;
                        }
                     }

                     if (PosterController.access$getReleased$p(this.this$0)) {
                        return Unit.INSTANCE;
                     } else if (var3 == null) {
                        PosterController.access$getNotify$p(this.this$0).invoke("Stiker tidak bisa dibuka.", Boxing.boxBoolean(true), null, null);
                        CollectionsKt.removeAll(this.this$0.getLibrary() as java.util.List, <unrepresentable>::invokeSuspend$lambda$0);
                        return Unit.INSTANCE;
                     } else {
                        (this.this$0.getState().getStickerImages() as java.util.Map).put(this.$key, var3);
                        if (this.this$0.getState().addSticker(StickerKind.CUSTOM, this.$key) < 0) {
                           PosterController.access$getNotify$p(this.this$0).invoke("Paling banyak 30 stiker.", Boxing.boxBoolean(true), null, null);
                        }

                        return Unit.INSTANCE;
                     }
                  }

                  public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                     return (new <anonymous constructor>(this.this$0, this.$key, `$completion`)) as Continuation<Unit>;
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                     return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                  }

                  private static final boolean invokeSuspend$lambda$0(java.lang.String $key, StickerLibItem it) {
                     return it.getKey() == `$key`;
                  }
               }
            ) as Function2,
            3,
            null
         );
      }
   }

   public fun removeFromLibrary(key: String) {
      PosterStickerLibrary.INSTANCE.delete(this.stickerFolder.invoke() as File, key);
      CollectionsKt.removeAll(this.library as java.util.List, PosterController::removeFromLibrary$lambda$0);
      PosterEdit.INSTANCE.removeStickersWithKey(this.state, key);
      this.state.getStickerImages().remove(key);
   }

   private fun updateSticker(change: (PosterSticker) -> PosterSticker) {
      val i: Int = this.state.getSelectedSticker();
      if (0 <= i && i < (this.state.getStickers() as java.util.Collection).size()) {
         this.state.getStickers().set(i, change.invoke(this.state.getStickers().get(i)));
      }
   }

   public fun pointerDown(x: Float, y: Float) {
      this.lastX = x;
      this.lastY = y;
      val sel: Int = this.state.getSelectedSticker();
      if (0 <= sel
         && sel < (this.state.getStickers() as java.util.Collection).size()
         && PosterEdit.INSTANCE
            .onStickerHandle(
               this.state.getStickers().get(sel) as PosterSticker,
               x,
               y,
               PosterGeometry.INSTANCE
                  .stickerAspect(this.state.getStickers().get(sel) as PosterSticker, this.state.getStickerImages() as MutableMap<java.lang.String, ImageBitmap>)
            )) {
         this.drag = PosterController.Drag.HANDLE;
      } else {
         val s: Int = PosterEdit.INSTANCE
            .hitSticker(
               this.state.getStickers() as MutableList<PosterSticker>, x, y, this.state.getStickerImages() as MutableMap<java.lang.String, ImageBitmap>
            );
         if (s >= 0) {
            this.selectSticker(s);
            this.drag = PosterController.Drag.STICKER;
         } else {
            val i: Int = PosterEdit.INSTANCE.hitCard(this.state.getPoses() as MutableList<CardPose>, x, y);
            if (i >= 0) {
               this.selectCard(i);
               this.drag = PosterController.Drag.CARD;
            } else {
               this.state.setSelected(-1);
               this.state.setSelectedSticker(-1);
               this.drag = if (this.state.getPhoto() != null) PosterController.Drag.PAN else PosterController.Drag.NONE;
            }
         }
      }
   }

   public fun pointerMove(x: Float, y: Float) {
      val dx: Float = x - this.lastX;
      val dy: Float = y - this.lastY;
      switch (PosterController.WhenMappings.$EnumSwitchMapping$0[this.drag.ordinal()]) {
         case 1:
            this.updateCard(PosterController::pointerMove$lambda$0);
            break;
         case 2:
            this.updateSticker(PosterController::pointerMove$lambda$1);
            break;
         case 3:
            this.updateSticker(PosterController::pointerMove$lambda$2);
            break;
         case 4:
            val ph: PosterPhoto = this.state.getPhoto();
            if (ph != null) {
               val var6: Pair = PosterEdit.INSTANCE
                  .clampPan(ph.getW(), ph.getH(), this.state.getPhotoZoom(), this.state.getPhotoPanX() + dx, this.state.getPhotoPanY() + dy);
               val py: Float = (var6.component2() as java.lang.Number).floatValue();
               this.state.setPhotoPanX((var6.component1() as java.lang.Number).floatValue());
               this.state.setPhotoPanY(py);
            }
         case 5:
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      this.lastX = x;
      this.lastY = y;
   }

   public fun pointerUp() {
      this.drag = PosterController.Drag.NONE;
   }

   public fun wheel(x: Float, y: Float, notches: Float) {
      if (notches != 0.0F) {
         var sel: Int = (this.state.getStickers() as java.util.Collection).size();
         val ph: Int = this.state.getSelectedSticker();
         if (0 <= ph && ph < sel) {
            this.updateSticker(PosterController::wheel$lambda$0);
         } else {
            sel = this.state.getSelected();
            if (0 <= sel && sel < (this.state.getPoses() as java.util.Collection).size()) {
               this.state.getPoses().set(sel, PosterEdit.INSTANCE.sized(this.state.getPoses().get(sel) as CardPose, notches));
            } else {
               val var10000: PosterPhoto = this.state.getPhoto();
               if (var10000 != null) {
                  val var6: Triple = PosterEdit.INSTANCE
                     .zoomedPhoto(
                        var10000.getW(), var10000.getH(), this.state.getPhotoZoom(), this.state.getPhotoPanX(), this.state.getPhotoPanY(), x, y, notches
                     );
                  val z: Float = (var6.component1() as java.lang.Number).floatValue();
                  val px: Float = (var6.component2() as java.lang.Number).floatValue();
                  val py: Float = (var6.component3() as java.lang.Number).floatValue();
                  this.state.setPhotoZoom(z);
                  this.state.setPhotoPanX(px);
                  this.state.setPhotoPanY(py);
               }
            }
         }
      }
   }

   public fun save(): Job? {
      if (this.getExporting() === ExportJob.NONE && !this.state.getSongs().isEmpty()) {
         this.setExporting(ExportJob.SAVE);
         val at: Int = this.signature();
         return BuildersKt.launch$default(
            this.scope,
            null,
            null,
            (
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, at, null)// $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
            ) as Function2,
            3,
            null
         );
      } else {
         return null;
      }
   }

   public fun copy(): Job? {
      if (this.getExporting() === ExportJob.NONE && !this.state.getSongs().isEmpty()) {
         this.setExporting(ExportJob.COPY);
         val at: Int = this.signature();
         return BuildersKt.launch$default(
            this.scope,
            null,
            null,
            (
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, at, null)// $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
            ) as Function2,
            3,
            null
         );
      } else {
         return null;
      }
   }

   @JvmStatic
   fun `_init_$lambda$0`(it: File): Photo {
      return PhotoLoader.load$default(PhotoLoader.INSTANCE, it, 0, 2, null);
   }

   @JvmStatic
   fun `_init_$lambda$1`(state: PosterState, file: File): Unit {
      PosterExport.INSTANCE.save(state, file);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `_init_$lambda$2`(it: ByteArray): Boolean {
      return PosterFiles.copyPng$default(PosterFiles.INSTANCE, it, null, 2, null);
   }

   @JvmStatic
   fun `_init_$lambda$3`(): File {
      return PosterFiles.INSTANCE.picturesDir();
   }

   @JvmStatic
   fun `_init_$lambda$4`(it: File): Unit {
      PosterFiles.INSTANCE.showInFolder(it);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `_init_$lambda$5`(text: java.lang.String, error: Boolean, label: java.lang.String, action: Function0): Unit {
      Toasts.INSTANCE.show(text, error, label, action);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `_init_$lambda$6`(it: PosterState): ByteArray {
      return PosterExport.INSTANCE.renderPng(it);
   }

   @JvmStatic
   fun `_init_$lambda$7`(): File {
      return PosterStickerLibrary.INSTANCE.defaultFolder();
   }

   @JvmStatic
   fun `signature$lambda$0`(it: PosterSong): java.lang.CharSequence {
      return it.getId();
   }

   @JvmStatic
   fun `flipSticker$lambda$0`(it: PosterSticker): PosterSticker {
      return PosterSticker.copy$default(it, 0, null, 0.0F, 0.0F, 0.0F, 0.0F, !it.getFlip(), null, 191, null);
   }

   @JvmStatic
   fun `setStickerScale$lambda$0`(`$scale`: Float, it: PosterSticker): PosterSticker {
      return PosterSticker.copy$default(it, 0, null, 0.0F, 0.0F, RangesKt.coerceIn(`$scale`, 0.25F, 4.0F), 0.0F, false, null, 239, null);
   }

   @JvmStatic
   fun `setStickerRotation$lambda$0`(`$degrees`: Float, it: PosterSticker): PosterSticker {
      return PosterSticker.copy$default(it, 0, null, 0.0F, 0.0F, 0.0F, PosterEdit.INSTANCE.normalizeDegrees(`$degrees`), false, null, 223, null);
   }

   @JvmStatic
   fun `removeFromLibrary$lambda$0`(`$key`: java.lang.String, it: StickerLibItem): Boolean {
      return it.getKey() == `$key`;
   }

   @JvmStatic
   fun `pointerMove$lambda$0`(`$dx`: Float, `$dy`: Float, it: CardPose): CardPose {
      return PosterEdit.INSTANCE.moved(it, `$dx`, `$dy`);
   }

   @JvmStatic
   fun `pointerMove$lambda$1`(`$dx`: Float, `$dy`: Float, it: PosterSticker): PosterSticker {
      return PosterEdit.INSTANCE.movedSticker(it, `$dx`, `$dy`);
   }

   @JvmStatic
   fun `pointerMove$lambda$2`(`$x`: Float, `$y`: Float, `this$0`: PosterController, it: PosterSticker): PosterSticker {
      return PosterEdit.INSTANCE
         .draggedHandle(
            it, `$x`, `$y`, PosterGeometry.INSTANCE.stickerAspect(it, `this$0`.state.getStickerImages() as MutableMap<java.lang.String, ImageBitmap>)
         );
   }

   @JvmStatic
   fun `wheel$lambda$0`(`$notches`: Float, it: PosterSticker): PosterSticker {
      return PosterEdit.INSTANCE.sizedSticker(it, `$notches`);
   }

   private enum class Drag {
      NONE,
      CARD,
      STICKER,
      HANDLE,
      PAN
      @JvmStatic
      fun getEntries(): EnumEntries<PosterController.Drag> {
         return $ENTRIES;
      }
   }
}
