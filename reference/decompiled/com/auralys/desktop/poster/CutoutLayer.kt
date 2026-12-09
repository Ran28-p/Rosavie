package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred
import java.util.Arrays
import java.util.concurrent.atomic.AtomicLong
import java.util.concurrent.atomic.AtomicReference
import kotlin.jvm.internal.SourceDebugExtension
import org.jetbrains.skia.BlendMode
import org.jetbrains.skia.ColorAlphaType
import org.jetbrains.skia.ColorType
import org.jetbrains.skia.Image
import org.jetbrains.skia.ImageInfo
import org.jetbrains.skia.Paint
import org.jetbrains.skia.Surface
import org.jetbrains.skia.Image.Companion

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nPosterAssets.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PosterAssets.kt\ncom/auralys/desktop/poster/CutoutLayer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,332:1\n1#2:333\n*E\n"])
internal class CutoutLayer(poster: PosterPhoto) : AutoCloseable {
   private final val poster: PosterPhoto
   private final val pending: AtomicReference<com.auralys.desktop.poster.CutoutLayer.Built?>
   private final var surface: Surface?
   private final var builtVersion: Int
   private final var image: Image?
   private final val copyPaint: Paint
   private final var closed: Boolean
   public final val converted: AtomicLong
   public final val fullBuilds: AtomicLong

   public final var hasBuilt: Boolean
      private set

   init {
      this.poster = poster;
      this.pending = new AtomicReference<>(null);
      this.builtVersion = -1;
      val var2: Paint = new Paint();
      var2.setBlendMode(BlendMode.SRC);
      this.copyPaint = var2;
      this.converted = new AtomicLong(0L);
      this.fullBuilds = new AtomicLong(0L);
   }

   public fun buildFull() {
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
      // 00: aload 0
      // 01: getfield com/auralys/desktop/poster/CutoutLayer.poster Lcom/auralys/desktop/poster/PosterPhoto;
      // 04: invokevirtual com/auralys/desktop/poster/PosterPhoto.getVersion ()I
      // 07: istore 1
      // 08: getstatic org/jetbrains/skia/Surface.Companion Lorg/jetbrains/skia/Surface$Companion;
      // 0b: new org/jetbrains/skia/ImageInfo
      // 0e: dup
      // 0f: aload 0
      // 10: getfield com/auralys/desktop/poster/CutoutLayer.poster Lcom/auralys/desktop/poster/PosterPhoto;
      // 13: invokevirtual com/auralys/desktop/poster/PosterPhoto.getW ()I
      // 16: aload 0
      // 17: getfield com/auralys/desktop/poster/CutoutLayer.poster Lcom/auralys/desktop/poster/PosterPhoto;
      // 1a: invokevirtual com/auralys/desktop/poster/PosterPhoto.getH ()I
      // 1d: getstatic org/jetbrains/skia/ColorType.BGRA_8888 Lorg/jetbrains/skia/ColorType;
      // 20: getstatic org/jetbrains/skia/ColorAlphaType.PREMUL Lorg/jetbrains/skia/ColorAlphaType;
      // 23: invokespecial org/jetbrains/skia/ImageInfo.<init> (IILorg/jetbrains/skia/ColorType;Lorg/jetbrains/skia/ColorAlphaType;)V
      // 26: invokevirtual org/jetbrains/skia/Surface$Companion.makeRaster (Lorg/jetbrains/skia/ImageInfo;)Lorg/jetbrains/skia/Surface;
      // 29: astore 2
      // 2a: new org/jetbrains/skia/Paint
      // 2d: dup
      // 2e: invokespecial org/jetbrains/skia/Paint.<init> ()V
      // 31: astore 3
      // 32: aload 3
      // 33: astore 4
      // 35: bipush 0
      // 36: istore 5
      // 38: aload 4
      // 3a: getstatic org/jetbrains/skia/BlendMode.SRC Lorg/jetbrains/skia/BlendMode;
      // 3d: invokevirtual org/jetbrains/skia/Paint.setBlendMode (Lorg/jetbrains/skia/BlendMode;)V
      // 40: aload 3
      // 41: checkcast java/lang/AutoCloseable
      // 44: astore 3
      // 45: aconst_null
      // 46: astore 4
      // 48: nop
      // 49: aload 3
      // 4a: checkcast org/jetbrains/skia/Paint
      // 4d: astore 5
      // 4f: bipush 0
      // 50: istore 6
      // 52: aload 0
      // 53: aload 2
      // 54: bipush 0
      // 55: bipush 0
      // 56: aload 0
      // 57: getfield com/auralys/desktop/poster/CutoutLayer.poster Lcom/auralys/desktop/poster/PosterPhoto;
      // 5a: invokevirtual com/auralys/desktop/poster/PosterPhoto.getW ()I
      // 5d: aload 0
      // 5e: getfield com/auralys/desktop/poster/CutoutLayer.poster Lcom/auralys/desktop/poster/PosterPhoto;
      // 61: invokevirtual com/auralys/desktop/poster/PosterPhoto.getH ()I
      // 64: aload 5
      // 66: invokespecial com/auralys/desktop/poster/CutoutLayer.convertInto (Lorg/jetbrains/skia/Surface;IIIILorg/jetbrains/skia/Paint;)V
      // 69: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 6c: astore 5
      // 6e: aload 3
      // 6f: aload 4
      // 71: invokestatic kotlin/jdk7/AutoCloseableKt.closeFinally (Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
      // 74: goto 8b
      // 77: astore 6
      // 79: aload 6
      // 7b: astore 4
      // 7d: aload 6
      // 7f: athrow
      // 80: astore 6
      // 82: aload 3
      // 83: aload 4
      // 85: invokestatic kotlin/jdk7/AutoCloseableKt.closeFinally (Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
      // 88: aload 6
      // 8a: athrow
      // 8b: aload 0
      // 8c: getfield com/auralys/desktop/poster/CutoutLayer.closed Z
      // 8f: ifeq 97
      // 92: aload 2
      // 93: invokevirtual org/jetbrains/skia/Surface.close ()V
      // 96: return
      // 97: aload 0
      // 98: getfield com/auralys/desktop/poster/CutoutLayer.fullBuilds Ljava/util/concurrent/atomic/AtomicLong;
      // 9b: invokevirtual java/util/concurrent/atomic/AtomicLong.incrementAndGet ()J
      // 9e: pop2
      // 9f: aload 0
      // a0: getfield com/auralys/desktop/poster/CutoutLayer.pending Ljava/util/concurrent/atomic/AtomicReference;
      // a3: new com/auralys/desktop/poster/CutoutLayer$Built
      // a6: dup
      // a7: aload 2
      // a8: iload 1
      // a9: invokespecial com/auralys/desktop/poster/CutoutLayer$Built.<init> (Lorg/jetbrains/skia/Surface;I)V
      // ac: invokevirtual java/util/concurrent/atomic/AtomicReference.getAndSet (Ljava/lang/Object;)Ljava/lang/Object;
      // af: checkcast com/auralys/desktop/poster/CutoutLayer$Built
      // b2: dup
      // b3: ifnull c3
      // b6: invokevirtual com/auralys/desktop/poster/CutoutLayer$Built.getSurface ()Lorg/jetbrains/skia/Surface;
      // b9: dup
      // ba: ifnull c3
      // bd: invokevirtual org/jetbrains/skia/Surface.close ()V
      // c0: goto c4
      // c3: pop
      // c4: aload 0
      // c5: bipush 1
      // c6: putfield com/auralys/desktop/poster/CutoutLayer.hasBuilt Z
      // c9: return
   }

   public fun sync(): Image? {
      val var10000: CutoutLayer.Built = this.pending.getAndSet(null);
      if (var10000 != null) {
         if (this.surface != null) {
            this.surface.close();
         }

         if (this.image != null) {
            this.image.close();
         }

         this.surface = var10000.getSurface();
         this.builtVersion = var10000.getVersion();
         this.image = null;
      }

      if (this.surface == null) {
         return null;
      } else {
         val s: Surface = this.surface;
         val now: Int = this.poster.getVersion();
         if (this.builtVersion != now) {
            val var7: IntArray = this.poster.dirtySince(this.builtVersion);
            if (var7 == null) {
               convertInto$default(this, s, 0, 0, this.poster.getW(), this.poster.getH(), null, 32, null);
            } else if (var7.length != 0) {
               convertInto$default(
                  this,
                  s,
                  Math.max(0, var7[0] - 3),
                  Math.max(0, var7[1] - 3),
                  Math.min(this.poster.getW(), var7[2] + 3),
                  Math.min(this.poster.getH(), var7[3] + 3),
                  null,
                  32,
                  null
               );
            }

            this.builtVersion = now;
            if (this.image != null) {
               this.image.close();
            }

            this.image = null;
         }

         var var9: Image = this.image;
         if (this.image == null) {
            val var8: Image = s.makeImageSnapshot();
            this.image = var8;
            var9 = var8;
         }

         return var9;
      }
   }

   private fun convertInto(s: Surface, x0: Int, y0: Int, x1: Int, y1: Int, paint: Paint = this.copyPaint) {
      if (x1 > x0 && y1 > y0) {
         val rw: Int = x1 - x0;
         val band: Int = 96;
         var y: Int = y0;
         val bytes: ByteArray = new byte[rw * Math.min(96, y1 - y0) * 4];

         while (y < y1) {
            val bh: Int = Math.min(band, y1 - y);
            CutoutPixels.INSTANCE
               .convert(this.poster.getPhoto().getArgb(), this.poster.getAlpha(), this.poster.getW(), this.poster.getH(), x0, y, x1, y + bh, bytes);
            val var10000: Companion = Image.Companion;
            val var10001: ImageInfo = new ImageInfo(rw, bh, ColorType.BGRA_8888, ColorAlphaType.PREMUL);
            val var10002: ByteArray;
            if (bytes.length == rw * bh * 4) {
               var10002 = bytes;
            } else {
               var10002 = Arrays.copyOf(bytes, rw * bh * 4);
            }

            val img: Image = var10000.makeRaster(var10001, var10002, rw * 4);
            s.getCanvas().drawImage(img, (float)x0, (float)y, paint);
            img.close();
            y += bh;
         }

         this.converted.addAndGet((long)rw * (long)(y1 - y0));
      }
   }

   public override fun close() {
      this.closed = true;
      val var10000: CutoutLayer.Built = this.pending.getAndSet(null);
      if (var10000 != null) {
         val var1: Surface = var10000.getSurface();
         if (var1 != null) {
            var1.close();
         }
      }

      if (this.image != null) {
         this.image.close();
      }

      this.image = null;
      if (this.surface != null) {
         this.surface.close();
      }

      this.surface = null;
      this.copyPaint.close();
   }

   private class Built(surface: Surface, version: Int) {
      public final val surface: Surface
      public final val version: Int

      init {
         this.surface = surface;
         this.version = version;
      }
   }
}
