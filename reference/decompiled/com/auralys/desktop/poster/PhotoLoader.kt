package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.graphics.DesktopImageConverters_desktopKt
import androidx.compose.ui.graphics.SkiaImageAsset_skikoKt
import java.awt.Graphics2D
import java.awt.RenderingHints
import java.awt.image.BufferedImage
import java.io.ByteArrayInputStream
import java.io.File
import javax.imageio.ImageIO
import kotlin.jvm.internal.SourceDebugExtension
import org.jetbrains.skia.Image

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nPhoto.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Photo.kt\ncom/auralys/desktop/poster/PhotoLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,140:1\n1#2:141\n*E\n"])
public object PhotoLoader {
   public const val MAX_EDGE: Int = 2400

   public fun load(file: File, maxEdge: Int = 2400): Photo {
      if (!file.isFile()) {
         throw new IllegalArgumentException("Berkas foto tidak ditemukan.");
      } else if (file.length() > 83886080L) {
         throw new IllegalArgumentException("Foto terlalu besar (lebih dari 80 MB).");
      } else {
         val bytes: ByteArray = FilesKt.readBytes(file);
         var orientation: PhotoLoader = this;

         var upright: PhotoLoader;
         try {
            upright = orientation;
            upright = (PhotoLoader)Result.constructor-impl(ImageIO.read(new ByteArrayInputStream(bytes)));
         } catch (var19: java.lang.Throwable) {
            upright = (PhotoLoader)Result.constructor-impl(ResultKt.createFailure(var19));
         }

         var img: BufferedImage = (if (Result.isFailure-impl(upright)) null else upright) as BufferedImage;
         if (img == null) {
            orientation = this;

            try {
               upright = (PhotoLoader)Result.constructor-impl(orientation.skiaDecode(bytes));
            } catch (var18: java.lang.Throwable) {
               upright = (PhotoLoader)Result.constructor-impl(ResultKt.createFailure(var18));
            }

            img = (if (Result.isFailure-impl(upright)) null else upright) as BufferedImage;
         }

         if (img == null) {
            throw new IllegalArgumentException("Foto tidak bisa dibaca. Pakai JPG, PNG, atau WebP.");
         } else {
            val var21: Int = this.exifOrientation(bytes);
            val var27: BufferedImage = this.fit(if (2 <= var21 && var21 < 9) this.applyOrientation(img, var21) else img, maxEdge);
            val w: Int = var27.getWidth();
            val h: Int = var27.getHeight();
            val out: IntArray = new int[w * h];
            var27.getRGB(0, 0, w, h, out, 0, w);
            if (var27.getColorModel().hasAlpha()) {
               var i: Int = 0;

               for (int var12 = out.length; i < var12; i++) {
                  val p: Int = out[i];
                  val a: Int = out[i] ushr 24;
                  if (out[i] ushr 24 != 255) {
                     out[i] = -16777216 or ((p shr 16 and 255) * a + 255 * (255 - a)) / 255 shl 16 or ((p shr 8 and 255) * a + 255 * (255 - a)) / 255 shl 8 or (
                           (p and 255) * a + 255 * (255 - a)
                        )
                        / 255;
                  } else {
                     out[i] = p or -16777216;
                  }
               }
            } else {
               var var28: Int = 0;

               for (int var29 = out.length; i < var29; i++) {
                  out[var28] |= -16777216;
               }
            }

            return new Photo(w, h, out);
         }
      }
   }

   private fun skiaDecode(bytes: ByteArray): BufferedImage? {
      return DesktopImageConverters_desktopKt.toAwtImage(SkiaImageAsset_skikoKt.toComposeImageBitmap(Image.Companion.makeFromEncoded(bytes)));
   }

   public fun exifOrientation(b: ByteArray): Int {
      if (b.length >= 12 && (b[0] and 255) == 255 && (b[1] and 255) == 216) {
         var i: Int = 2;

         while (i + 4 < b.length) {
            if ((b[i] and 255) != 255) {
               return 1;
            }

            val marker: Int = b[i + 1] and 255;
            val len: Int = (b[i + 2] and 255) shl 8 or b[i + 3] and 255;
            if (marker == 225
               && ((b[i + 2] and 255) shl 8 or b[i + 3] and 255) >= 14
               && i + 4 + 6 < b.length
               && new java.lang.String(b, i + 4, 4, Charsets.ISO_8859_1) == "Exif") {
               val t: Int = i + 10;
               if (i + 10 + 8 >= b.length) {
                  return 1;
               }

               val little: Boolean = b[t] == 73;
               val ifd: Int = t + exifOrientation$u32(b[t] == 73, b, t + 4);
               if (ifd >= 0 && ifd + 2 < b.length) {
                  val n: Int = exifOrientation$u16(little, b, ifd);

                  for (int k = 0; k < n; k++) {
                     val e: Int = ifd + 2 + k * 12;
                     if (ifd + 2 + k * 12 + 12 > b.length) {
                        break;
                     }

                     if (exifOrientation$u16(little, b, e) == 274) {
                        return RangesKt.coerceIn(exifOrientation$u16(little, b, e + 8), 1, 8);
                     }
                  }

                  return 1;
               }

               return 1;
            }

            if (marker == 218 || len < 2) {
               return 1;
            }

            i += 2 + len;
         }

         return 1;
      } else {
         return 1;
      }
   }

   private fun applyOrientation(src: BufferedImage, o: Int): BufferedImage {
      val w: Int = src.getWidth();
      val h: Int = src.getHeight();
      val out: BufferedImage = new BufferedImage(if (5 <= o && o < 9) h else w, if (5 <= o && o < 9) w else h, 2);
      val s: IntArray = new int[w * h];
      src.getRGB(0, 0, w, h, s, 0, w);
      val ow: Int = out.getWidth();
      val d: IntArray = new int[ow * out.getHeight()];

      for (int y = 0; y < h; y++) {
         for (int x = 0; x < w; x++) {
            var var10000: Pair;
            switch (o) {
               case 2:
                  var10000 = TuplesKt.to(w - 1 - x, y);
                  break;
               case 3:
                  var10000 = TuplesKt.to(w - 1 - x, h - 1 - y);
                  break;
               case 4:
                  var10000 = TuplesKt.to(x, h - 1 - y);
                  break;
               case 5:
                  var10000 = TuplesKt.to(y, x);
                  break;
               case 6:
                  var10000 = TuplesKt.to(h - 1 - y, x);
                  break;
               case 7:
                  var10000 = TuplesKt.to(h - 1 - y, w - 1 - x);
                  break;
               case 8:
                  var10000 = TuplesKt.to(y, w - 1 - x);
                  break;
               default:
                  var10000 = TuplesKt.to(x, y);
            }

            d[(var10000.component2() as java.lang.Number).intValue() * ow + (var10000.component1() as java.lang.Number).intValue()] = s[y * w + x];
         }
      }

      out.setRGB(0, 0, ow, out.getHeight(), d, 0, ow);
      return out;
   }

   public fun fit(src: BufferedImage, maxEdge: Int): BufferedImage {
      var cur: BufferedImage = src;
      val longEdge: Int = Math.max(src.getWidth(), src.getHeight());
      if (longEdge <= maxEdge) {
         return src;
      } else {
         val target: Double = (double)maxEdge / longEdge;

         for (double scale = 1.0; scale * 0.5 > target; scale *= 0.5) {
            cur = this.resize(cur, Math.max(1, cur.getWidth() / 2), Math.max(1, cur.getHeight() / 2));
         }

         return this.resize(cur, Math.max(1, (int)((double)src.getWidth() * target)), Math.max(1, (int)((double)src.getHeight() * target)));
      }
   }

   public fun resize(src: BufferedImage, w: Int, h: Int): BufferedImage {
      val out: BufferedImage = new BufferedImage(w, h, 2);
      val g: Graphics2D = out.createGraphics();
      g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
      g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
      g.drawImage(src, 0, 0, w, h, null);
      g.dispose();
      return out;
   }

   @JvmStatic
   fun `exifOrientation$u16`(little: Boolean, `$b`: ByteArray, o: Int): Int {
      return if (little) `$b`[o] and 255 or (`$b`[o + 1] and 255) shl 8 else (`$b`[o] and 255) shl 8 or `$b`[o + 1] and 255;
   }

   @JvmStatic
   fun `exifOrientation$u32`(little: Boolean, `$b`: ByteArray, o: Int): Int {
      return if (little)
         exifOrientation$u16(little, `$b`, o) or exifOrientation$u16(little, `$b`, o + 2) shl 16
         else
         exifOrientation$u16(little, `$b`, o) shl 16 or exifOrientation$u16(little, `$b`, o + 2);
   }
}
