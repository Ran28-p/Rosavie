package com.auralys.desktop.poster

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorKt
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.ImageBitmapKt
import java.io.File
import java.util.ArrayList
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorKt

@SourceDebugExtension(["SMAP\nPosterUiTest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PosterUiTest.kt\ncom/auralys/desktop/poster/Rig\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1521:1\n546#2,6:1522\n1#3:1528\n*S KotlinDebug\n*F\n+ 1 PosterUiTest.kt\ncom/auralys/desktop/poster/Rig\n*L\n110#1:1522,6\n*E\n"])
private class Rig(songCount: Int = 5,
   io: CoroutineDispatcher = Dispatchers.getUnconfined(),
   scope: CoroutineScope = CoroutineScopeKt.CoroutineScope(
         SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getUnconfined() as CoroutineContext)
      ),
   cutout: (File, Photo, Continuation<Matte>) -> Any? = (new Function3<File, Photo, Continuation<? super Matte>, Object>(null) {
         int label;

         {
            super(3, `$completion`);
         }

         public final Object invokeSuspend(Object $result) {
            val p: Photo = this.L$0 as Photo;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure(`$result`);
                  val var10000: Int = p.getW();
                  val var10001: Int = p.getH();
                  var var3: Int = 0;
                  val var4x: Int = p.getW() * p.getH();
                  val var5: ByteArray = new byte[var4x];

                  for (; var3 < var4x; var3++) {
                     var5[var3] = -1;
                  }

                  return new Matte(var10000, var10001, var5, "fake", 1L);
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Object invoke(File p1, Photo p2, Continuation<? super Matte> p3) {
            val var4: Function3 = new <anonymous constructor>(p3);
            var4.L$0 = p2;
            return var4.invokeSuspend(Unit.INSTANCE);
         }
      }) as Function3,
   loader: (File) -> Photo = Rig::_init_$lambda$0,
   exporter: (PosterState, File) -> Unit = Rig::_init_$lambda$1,
   clipboard: ((ByteArray) -> Boolean)? = null,
   renderPng: (PosterState) -> ByteArray = Rig::_init_$lambda$2,
   saveDir: File = new File(System.getProperty("java.io.tmpdir"), "auralys-poster-ui-${System.nanoTime()}"),
   stickerDir: File = new File(System.getProperty("java.io.tmpdir"), "auralys-poster-sticker-lib-${System.nanoTime()}"),
   withCovers: Boolean = false
) {
   public final val saveDir: File
   public final val stickerDir: File
   public final val said: ArrayList<Said>
   public final val copied: ArrayList<ByteArray>
   public final val opened: ArrayList<File>
   public final val coverCalls: ArrayList<String?>
   public final val c: PosterController

   init {
      this.saveDir = saveDir;
      this.stickerDir = stickerDir;
      this.said = new ArrayList<>();
      this.copied = new ArrayList<>();
      this.opened = new ArrayList<>();
      this.coverCalls = new ArrayList<>();
      val var10001: PosterController = new PosterController;
      val var10003: java.util.List = PosterDevData.INSTANCE.songs(songCount, withCovers);
      val var10008: Function2 = (
         new Function2<java.lang.String, Continuation<? super Pair<? extends ImageBitmap, ? extends Color>>, Object>(this, null) {
            int label;

            {
               super(2, `$completionx`);
               this.this$0 = `$receiver`;
            }

            public final Object invokeSuspend(Object $result) {
               val url: java.lang.String = this.L$0 as java.lang.String;
               IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     this.this$0.getCoverCalls().add(url);
                     return if (url == null)
                        null
                        else
                        TuplesKt.to(ImageBitmapKt.ImageBitmap-x__-hDU$default(4, 4, 0, false, null, 28, null), Color.box-impl(ColorKt.Color(4282085336L)));
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               val var3: Function2 = new <anonymous constructor>(this.this$0, `$completion`);
               var3.L$0 = value;
               return var3 as Continuation<Unit>;
            }

            public final Object invoke(java.lang.String p1, Continuation<? super Pair<? extends ImageBitmap, Color>> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }
      ) as Function2;
      var var10010: Function1 = clipboard;
      if (clipboard == null) {
         var10010 = Rig::c$lambda$0;
      }

      var10001./* $VF: Unable to resugar constructor */<init>(
         var10003, scope, io, loader, cutout, var10008, exporter, var10010, Rig::c$lambda$1, Rig::c$lambda$2, Rig::c$lambda$3, renderPng, Rig::c$lambda$4
      );
      this.c = var10001;
   }

   public fun lastError(): String? {
      val `iterator$iv`: java.util.ListIterator = this.said.listIterator(this.said.size());

      var var10000: Any;
      while (true) {
         if (`iterator$iv`.hasPrevious()) {
            val `element$iv`: Any = `iterator$iv`.previous();
            if (!(`element$iv` as Said).getError()) {
               continue;
            }

            var10000 = `element$iv`;
            break;
         }

         var10000 = null;
         break;
      }

      return if (var10000 as Said != null) (var10000 as Said).getText() else null;
   }

   fun Rig() {
      this(0, null, null, null, null, null, null, null, null, null, false, 2047, null);
   }

   @JvmStatic
   fun `_init_$lambda$0`(it: File): Photo {
      return PhotoLoader.load$default(PhotoLoader.INSTANCE, it, 0, 2, null);
   }

   @JvmStatic
   fun `_init_$lambda$1`(var0: PosterState, f: File): Unit {
      var var2: Int = 0;

      val var3: ByteArray;
      for (var3 = new byte[64]; var2 < 64; var2++) {
         var3[var2] = 7;
      }

      FilesKt.writeBytes(f, var3);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `_init_$lambda$2`(it: PosterState): ByteArray {
      return new byte[64];
   }

   @JvmStatic
   fun `c$lambda$0`(`this$0`: Rig, it: ByteArray): Boolean {
      `this$0`.copied.add(it);
      return true;
   }

   @JvmStatic
   fun `c$lambda$1`(`this$0`: Rig): File {
      val var1: File = `this$0`.saveDir;
      `this$0`.saveDir.mkdirs();
      return var1;
   }

   @JvmStatic
   fun `c$lambda$2`(`this$0`: Rig, it: File): Unit {
      `this$0`.opened.add(it);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `c$lambda$3`(`this$0`: Rig, t: java.lang.String, e: Boolean, l: java.lang.String, a: Function0): Unit {
      `this$0`.said.add(new Said(t, e, l, a));
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `c$lambda$4`(`this$0`: Rig): File {
      return `this$0`.stickerDir;
   }
}
