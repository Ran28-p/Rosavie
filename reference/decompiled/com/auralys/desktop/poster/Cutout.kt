package com.auralys.desktop.poster

import ai.onnxruntime.OnnxTensor
import ai.onnxruntime.OnnxValue
import ai.onnxruntime.OrtEnvironment
import ai.onnxruntime.OrtSession
import ai.onnxruntime.OrtSession.Result
import ai.onnxruntime.OrtSession.SessionOptions
import androidx.compose.runtime.internal.StabilityInferred
import java.nio.FloatBuffer
import kotlin.jdk7.AutoCloseableKt
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.math.MathKt

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nCutout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Cutout.kt\ncom/auralys/desktop/poster/Cutout\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,197:1\n1#2:198\n*E\n"])
public object Cutout {
   private const val MODNET: String = "poster/modnet.onnx"
   private const val U2NETP: String = "poster/u2netp.onnx"
   public const val REF_SIZE: Int = 512

   public fun run(photo: Photo, threads: Int = this.defaultThreads()): Matte {
      val t0: Long = System.nanoTime();
      val env: OrtEnvironment = OrtEnvironment.getEnvironment();
      var matte: Cutout.Raw = this.runModnet(env, photo, threads);
      var used: java.lang.String = "MODNet";
      if (matte.coverageOf() < 0.02F) {
         matte = this.runU2netp(env, photo, threads);
         used = "u2netp";
      }

      return new Matte(photo.getW(), photo.getH(), this.upscale(matte, photo.getW(), photo.getH()), used, (System.nanoTime() - t0) / 1000000);
   }

   public fun defaultThreads(): Int {
      return RangesKt.coerceIn(Runtime.getRuntime().availableProcessors() / 2, 1, 4);
   }

   private fun modelBytes(path: String): ByteArray {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.util.collections.ListStack.pop(ListStack.java:31)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processBlock(ExprProcessor.java:441)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:134)
      //
      // Bytecode:
      // 00: ldc com/auralys/desktop/poster/Cutout
      // 02: invokevirtual java/lang/Class.getClassLoader ()Ljava/lang/ClassLoader;
      // 05: aload 1
      // 06: invokevirtual java/lang/ClassLoader.getResourceAsStream (Ljava/lang/String;)Ljava/io/InputStream;
      // 09: dup
      // 0a: ifnull 44
      // 0d: checkcast java/io/Closeable
      // 10: astore 2
      // 11: aconst_null
      // 12: astore 3
      // 13: nop
      // 14: aload 2
      // 15: checkcast java/io/InputStream
      // 18: astore 4
      // 1a: bipush 0
      // 1b: istore 5
      // 1d: aload 4
      // 1f: invokestatic kotlin/io/ByteStreamsKt.readBytes (Ljava/io/InputStream;)[B
      // 22: astore 4
      // 24: aload 2
      // 25: aload 3
      // 26: invokestatic kotlin/io/CloseableKt.closeFinally (Ljava/io/Closeable;Ljava/lang/Throwable;)V
      // 29: aload 4
      // 2b: goto 40
      // 2e: astore 5
      // 30: aload 5
      // 32: astore 3
      // 33: aload 5
      // 35: athrow
      // 36: astore 5
      // 38: aload 2
      // 39: aload 3
      // 3a: invokestatic kotlin/io/CloseableKt.closeFinally (Ljava/io/Closeable;Ljava/lang/Throwable;)V
      // 3d: aload 5
      // 3f: athrow
      // 40: dup
      // 41: ifnonnull 53
      // 44: pop
      // 45: new java/lang/IllegalStateException
      // 48: dup
      // 49: aload 1
      // 4a: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "Model \u0001 tidak ada di aplikasi." ]
      // 4f: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 52: athrow
      // 53: areturn
   }

   private fun options(threads: Int): SessionOptions {
      val var2: SessionOptions = new SessionOptions();
      var2.setIntraOpNumThreads(threads);
      var2.setInterOpNumThreads(1);
      var2.setCPUArenaAllocator(false);
      var2.setMemoryPatternOptimization(false);
      return var2;
   }

   private fun runModnet(env: OrtEnvironment, photo: Photo, threads: Int): com.auralys.desktop.poster.Cutout.Raw {
      val ratio: Float = 512.0F / Math.min(photo.getW(), photo.getH());
      val rw: Int = RangesKt.coerceAtMost(Math.max(32, MathKt.roundToInt((float)photo.getW() * ratio / 32.0F) * 32), 1024);
      val rh: Int = RangesKt.coerceAtMost(Math.max(32, MathKt.roundToInt((float)photo.getH() * ratio / 32.0F) * 32), 1024);
      val input: FloatArray = new float[3 * rh * rw];
      val plane: Int = rh * rw;
      val small: IntArray = this.scaleRgb(photo, rw, rh);

      for (int i = 0; i < plane; i++) {
         val p: Int = small[out];
         input[out] = ((small[out] shr 16 and 255) / 255.0F - 0.5F) / 0.5F;
         input[plane + out] = ((small[out] shr 8 and 255) / 255.0F - 0.5F) / 0.5F;
         input[2 * plane + out] = ((p and 255) / 255.0F - 0.5F) / 0.5F;
      }

      return new Cutout.Raw(rw, rh, this.infer(env, "poster/modnet.onnx", input, rh, rw, threads));
   }

   private fun runU2netp(env: OrtEnvironment, photo: Photo, threads: Int): com.auralys.desktop.poster.Cutout.Raw {
      val small: IntArray = this.scaleRgb(photo, 320, 320);
      val input: FloatArray = new float[3 * 320 * 320];
      val plane: Int = 320 * 320;
      val mean: FloatArray = new float[]{0.485F, 0.456F, 0.406F};
      val var16: FloatArray = new float[]{0.229F, 0.224F, 0.225F};

      for (int i = 0; i < plane; i++) {
         val lo: Int = small[var17];
         input[var17] = ((small[var17] shr 16 and 255) / 255.0F - mean[0]) / var16[0];
         input[plane + var17] = ((small[var17] shr 8 and 255) / 255.0F - mean[1]) / var16[1];
         input[2 * plane + var17] = ((lo and 255) / 255.0F - mean[2]) / var16[2];
      }

      val var18: FloatArray = this.infer(env, "poster/u2netp.onnx", input, 320, 320, threads);
      var var19: Float = java.lang.Float.MAX_VALUE;
      var hi: Float = -java.lang.Float.MAX_VALUE;

      for (float v : out) {
         if (v < var19) {
            var19 = v;
         }

         if (v > hi) {
            hi = v;
         }
      }

      val var20: Float = RangesKt.coerceAtLeast(hi - var19, 1.0E-6F);
      var var21: Int = 0;

      for (int var22 = out.length; i < var22; i++) {
         var18[var21] = (var18[var21] - var19) / var20;
      }

      return new Cutout.Raw(320, 320, var18);
   }

   private fun infer(env: OrtEnvironment, model: String, chw: FloatArray, h: Int, w: Int, threads: Int): FloatArray {
      label60: {
         val var7: AutoCloseable = this.options(threads) as AutoCloseable;
         var var8: java.lang.Throwable = null;

         try {
            try {
               val var11: AutoCloseable = env.createSession(INSTANCE.modelBytes(model), var7 as SessionOptions) as AutoCloseable;
               var var12: java.lang.Throwable = null;

               try {
                  try {
                     val session: OrtSession = var11 as OrtSession;
                     val var10000: java.util.Set = (var11 as OrtSession).getInputNames();
                     val name: java.lang.String = CollectionsKt.first(var10000) as java.lang.String;
                     val var71: AutoCloseable = OnnxTensor.createTensor(env, FloatBuffer.wrap(chw), new long[]{1L, 3L, (long)h, (long)w}) as AutoCloseable;
                     var var17: java.lang.Throwable = null;

                     try {
                        try {
                           val var20: AutoCloseable = session.run(MapsKt.mapOf(TuplesKt.to(name, var71 as OnnxTensor))) as AutoCloseable;
                           var var21: java.lang.Throwable = null;

                           try {
                              try {
                                 val var72: OnnxValue = (var20 as Result).get(0);
                                 val fb: FloatBuffer = (var72 as OnnxTensor).getFloatBuffer();
                                 fb.get(new float[fb.remaining()]);
                              } catch (var31: java.lang.Throwable) {
                                 var21 = var31;
                                 throw var31;
                              }
                           } catch (var32: java.lang.Throwable) {
                              AutoCloseableKt.closeFinally(var20, var21);
                           }

                           AutoCloseableKt.closeFinally(var20, null);
                        } catch (var33: java.lang.Throwable) {
                           var17 = var33;
                           throw var33;
                        }
                     } catch (var34: java.lang.Throwable) {
                        AutoCloseableKt.closeFinally(var71, var17);
                     }

                     AutoCloseableKt.closeFinally(var71, null);
                  } catch (var35: java.lang.Throwable) {
                     var12 = var35;
                     throw var35;
                  }
               } catch (var36: java.lang.Throwable) {
                  AutoCloseableKt.closeFinally(var11, var12);
               }

               AutoCloseableKt.closeFinally(var11, null);
            } catch (var37: java.lang.Throwable) {
               var8 = var37;
               throw var37;
            }
         } catch (var38: java.lang.Throwable) {
            AutoCloseableKt.closeFinally(var7, var8);
         }

         AutoCloseableKt.closeFinally(var7, null);
      }
   }

   private fun scaleRgb(photo: Photo, w: Int, h: Int): IntArray {
      val out: IntArray = new int[w * h];
      val sx: Float = (float)photo.getW() / w;
      val sy: Float = (float)photo.getH() / h;

      for (int y = 0; y < h; y++) {
         val y0: Int = RangesKt.coerceIn((int)((float)y * sy), 0, photo.getH() - 1);
         val y1: Int = RangesKt.coerceIn((int)((float)(y + 1) * sy), y0 + 1, photo.getH());

         for (int x = 0; x < w; x++) {
            val x0: Int = RangesKt.coerceIn((int)((float)x * sx), 0, photo.getW() - 1);
            val x1: Int = RangesKt.coerceIn((int)((float)(x + 1) * sx), x0 + 1, photo.getW());
            var r: Int = 0;
            var g: Int = 0;
            var b: Int = 0;
            var n: Int = 0;
            val stepY: Int = Math.max(1, (y1 - y0) / 4);
            val stepX: Int = Math.max(1, (x1 - x0) / 4);

            for (int yy = y0; yy < y1; yy += stepY) {
               for (int xx = x0; xx < x1; xx += stepX) {
                  val p: Int = photo.getArgb()[yy * photo.getW() + xx];
                  r += p shr 16 and 255;
                  g += p shr 8 and 255;
                  b += p and 255;
                  n++;
               }
            }

            out[y * w + x] = -16777216 or r / n shl 16 or g / n shl 8 or b / n;
         }
      }

      return out;
   }

   private fun com.auralys.desktop.poster.Cutout.Raw.upscale(photoW: Int, photoH: Int): ByteArray {
      val out: ByteArray = new byte[photoW * photoH];
      val fx: Float = if (photoW > 1) (float)(`$this$upscale`.getW() - 1) / (photoW - 1) else 0.0F;
      val fy: Float = if (photoH > 1) (float)(`$this$upscale`.getH() - 1) / (photoH - 1) else 0.0F;

      for (int y = 0; y < photoH; y++) {
         val sy: Float = y * fy;
         val y0: Int = RangesKt.coerceIn((int)((float)y * fy), 0, `$this$upscale`.getH() - 1);
         val y1: Int = Math.min(y0 + 1, `$this$upscale`.getH() - 1);
         val ty: Float = sy - y0;

         for (int x = 0; x < photoW; x++) {
            val sx: Float = x * fx;
            val x0: Int = RangesKt.coerceIn((int)((float)x * fx), 0, `$this$upscale`.getW() - 1);
            val x1: Int = Math.min(x0 + 1, `$this$upscale`.getW() - 1);
            out[y * photoW + x] = (byte)(
               RangesKt.coerceIn(
                        (
                                 `$this$upscale`.getValues()[y0 * `$this$upscale`.getW() + x0] * ((float)1 - (sx - (float)x0))
                                    + `$this$upscale`.getValues()[y0 * `$this$upscale`.getW() + x1] * (sx - (float)x0)
                              )
                              * ((float)1 - ty)
                           + (
                                 `$this$upscale`.getValues()[y1 * `$this$upscale`.getW() + x0] * ((float)1 - (sx - (float)x0))
                                    + `$this$upscale`.getValues()[y1 * `$this$upscale`.getW() + x1] * (sx - (float)x0)
                              )
                              * ty,
                        0.0F,
                        1.0F
                     )
                     * 255.0F
                  + 0.5F
            );
         }
      }

      return out;
   }

   private class Raw(w: Int, h: Int, values: FloatArray) {
      public final val w: Int
      public final val h: Int
      public final val values: FloatArray

      init {
         this.w = w;
         this.h = h;
         this.values = values;
      }

      public fun coverageOf(): Float {
         var n: Int = 0;

         for (float v : this.values) {
            if (v > 0.5F) {
               n++;
            }
         }

         return (float)n / RangesKt.coerceAtLeast(this.values.length, 1);
      }
   }
}
