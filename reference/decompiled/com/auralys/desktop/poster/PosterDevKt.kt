package com.auralys.desktop.poster

import java.awt.image.BufferedImage
import java.io.File
import java.util.Arrays
import javax.imageio.ImageIO
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function2
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope

public fun cutoutTest(args: List<String>) {
   System.out.println("=== CUTOUT TEST: the subject of a photo, MODNet / u2netp on the CPU (no window, no data folder) ===");
   if (args.size() < 2) {
      System.out.println("usage: --cutout-test <photo> <out.png>");
      System.exit(2);
      throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
   } else {
      val rt: Runtime = Runtime.getRuntime();
      val t0: Long = System.nanoTime();
      val photo: Photo = PhotoLoader.load$default(PhotoLoader.INSTANCE, new File(args.get(0) as java.lang.String), 0, 2, null);
      System.out.println("photo: ${photo.getW()} x ${photo.getH()}, loaded in ${(System.nanoTime() - t0) / (long)1000000} ms");
      val var10000: Matte;
      if (CollectionsKt.getOrNull(args, 2) == "runner") {
         System.out
            .println(
               "road: CutoutRunner (${if (System.getProperty("jpackage.app-path") != null)
                  "separate worker process: ${System.getProperty("jpackage.app-path")}"
                  else
                  "in-process thread: development build"})"
            );
         var10000 = BuildersKt.runBlockingK$default(null, (new Function2<CoroutineScope, Continuation<? super Matte>, Object>(args, photo, null) {
            int label;

            {
               super(2, `$completionx`);
               this.$args = `$args`;
               this.$photo = `$photo`;
            }

            public final Object invokeSuspend(Object $result) {
               val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               var var10000: Any;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     var10000 = CutoutRunner.INSTANCE;
                     val var10001: File = new File(this.$args.get(0));
                     val var10002: Photo = this.$photo;
                     val var10003: Continuation = this as Continuation;
                     this.label = 1;
                     var10000 = (CutoutRunner)var10000.run(var10001, var10002, var10003);
                     if (var10000 === var2) {
                        return var2;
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

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$args, this.$photo, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Matte> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function2, 1, null) as Matte;
      } else {
         var10000 = Cutout.run$default(Cutout.INSTANCE, photo, 0, 2, null);
      }

      val matte: Matte = var10000;
      System.out
         .println(
            "model: ${var10000.getModel()}, ${var10000.getMillis()} ms, the subject covers ${(int)(var10000.getCoverage() * (float)100)} percent of the picture"
         );
      var clear: Int = 0;
      var solid: Int = 0;
      var soft: Int = 0;

      for (byte b : var10000.getAlpha()) {
         val pp: Int = prev and 255;
         if ((prev and 255) < 8) {
            clear++;
         } else if (pp > 247) {
            solid++;
         } else {
            soft++;
         }
      }

      val var26: Float = var10000.getAlpha().length;
      val var30: Array<Any> = new Object[]{(float)(clear * 100) / var26, (float)(solid * 100) / var26, (float)(soft * 100) / var26};
      val var37: java.lang.String = java.lang.String.format(
         "alpha: %.1f percent clear, %.1f percent solid, %.1f percent soft edge", Arrays.copyOf(var30, var30.length)
      );
      System.out.println((Object)var37);
      val var29: BufferedImage = new BufferedImage(photo.getW(), photo.getH(), 2);
      val var31: IntArray = new int[photo.getW() * photo.getH()];
      var var32: Int = 0;

      for (int var34 = px.length; i < var34; i++) {
         var31[var32] = (matte.getAlpha()[var32] and 255) shl 24 or photo.getArgb()[var32] and 16777215;
      }

      var29.setRGB(0, 0, photo.getW(), photo.getH(), var31, 0, photo.getW());
      ImageIO.write(var29, "png", new File(args.get(1) as java.lang.String));
      System.out.println("written: ${args.get(1)}");
      val var33: BufferedImage = new BufferedImage(photo.getW(), photo.getH(), 1);
      val var35: IntArray = new int[photo.getW() * photo.getH()];
      var previewFile: Int = 0;

      for (int var16 = photo.getH(); y < var16; y++) {
         var x: Int = 0;

         for (int var18 = photo.getW(); x < var18; x++) {
            val ix: Int = previewFile * photo.getW() + x;
            val a: Int = matte.getAlpha()[ix] and 255;
            val ground: Int = if ((x / 24 + previewFile / 24) % 2 == 0) 3122101 else 15222396;
            val p: Int = photo.getArgb()[ix];
            var35[ix] = ((p shr 16 and 255) * a + (ground shr 16 and 255) * (255 - a)) / 255 shl 16 or (
                  (p shr 8 and 255) * a + (ground shr 8 and 255) * (255 - a)
               )
               / 255 shl 8 or ((p and 255) * a + (ground and 255) * (255 - a)) / 255;
         }
      }

      var33.setRGB(0, 0, photo.getW(), photo.getH(), var35, 0, photo.getW());
      val var36: File = new File("${StringsKt.removeSuffix(args.get(1) as java.lang.String, ".png")}-preview.png");
      ImageIO.write(var33, "png", var36);
      System.out.println("preview: $var36");
      System.out
         .println(
            "heap used: ${(rt.totalMemory() - rt.freeMemory()) / (long)1048576} MB of max ${rt.maxMemory() / (long)1048576} MB; total ${(System.nanoTime() - t0)
               / (long)1000000} ms"
         );
      System.out.println("CUTOUT TEST: DONE");
      System.exit(0);
      throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
   }
}
