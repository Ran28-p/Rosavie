package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred
import kotlin.jdk7.AutoCloseableKt
import org.jetbrains.skia.Canvas
import org.jetbrains.skia.ColorAlphaType
import org.jetbrains.skia.ColorType
import org.jetbrains.skia.FilterTileMode
import org.jetbrains.skia.Image
import org.jetbrains.skia.ImageFilter
import org.jetbrains.skia.ImageInfo
import org.jetbrains.skia.Paint
import org.jetbrains.skia.Surface
import org.jetbrains.skia.ImageFilter.Companion

@StabilityInferred(parameters = 0)
internal class SilhouetteShadow : AutoCloseable {
   private final var key: String = ""
   private final var image: Image?

   public final var builds: Int
      private set

   public fun get(poster: PosterPhoto, zoom: Float, panX: Float, panY: Float, cell: Int): Image? {
      val k: java.lang.String = "${System.identityHashCode(poster)}/${poster.getVersion()}/$zoom/$panX/$panY/$cell";
      if (k == this.key) {
         return this.image;
      } else {
         this.key = k;
         if (this.image != null) {
            this.image.close();
         }

         this.image = this.build(poster, zoom, panX, panY, cell);
         val var7: Int = this.builds++;
         return this.image;
      }
   }

   private fun build(poster: PosterPhoto, zoom: Float, panX: Float, panY: Float, cell: Int): Image? {
      label131: {
         val gw: Int = (1080 + cell - 1) / cell;
         val gh: Int = (1920 + cell - 1) / cell;
         val pw: Int = poster.getW();
         val ph: Int = poster.getH();
         val scale: Float = PosterPhotoGeometry.INSTANCE.scale(pw, ph, zoom);
         val bytes: ByteArray = new byte[gw * gh * 4];
         var any: Boolean = false;
         val sub: FloatArray = new float[]{0.16666667F, 0.5F, 0.8333333F};

         for (int gy = 0; gy < gh; gy++) {
            for (int gx = 0; gx < gw; gx++) {
               var blurred: Int = 0;

               for (float sy : sub) {
                  val sigma: Float = ph / 2.0F + ((var33 + paint) * cell - 960.0F - panY) / scale;
                  val iy: Int = (int)(ph / 2.0F + ((var33 + paint) * cell - 960.0F - panY) / scale);
                  if (!(sigma < 0.0F) && (int)(ph / 2.0F + ((var33 + paint) * cell - 960.0F - panY) / scale) < ph) {
                     for (float sx : sub) {
                        val fx: Float = pw / 2.0F + ((raw + sx) * cell - 540.0F - panX) / scale;
                        val ix: Int = (int)(pw / 2.0F + ((raw + sx) * cell - 540.0F - panX) / scale);
                        if (!(fx < 0.0F) && (int)(pw / 2.0F + ((raw + sx) * cell - 540.0F - panX) / scale) < pw) {
                           blurred += poster.getAlpha()[iy * pw + ix] and 255;
                        }
                     }
                  }
               }

               val var37: Int = blurred / 9;
               if (blurred / 9 > 0) {
                  any = true;
               }

               bytes[(var33 * gw + raw) * 4 + 3] = (byte)var37;
            }
         }

         if (!any) {
            return null;
         } else {
            val var34: ImageInfo = new ImageInfo(gw, gh, ColorType.BGRA_8888, ColorAlphaType.PREMUL);
            val var35: Image = Image.Companion.makeRaster(var34, bytes, gw * 4);
            val var36: Surface = Surface.Companion.makeRaster(var34);
            val var38: AutoCloseable = (new Paint()) as AutoCloseable;
            var var39: java.lang.Throwable = null;

            try {
               try {
                  val var40: Paint = var38 as Paint;
                  (var38 as Paint)
                     .setImageFilter(
                        Companion.makeBlur$default(ImageFilter.Companion, 22.0F / (float)cell, 22.0F / (float)cell, FilterTileMode.DECAL, null, null, 24, null)
                     );
                  val var41: Canvas = var36.getCanvas().drawImage(var35, 0.0F, 0.0F, var40);
               } catch (var29: java.lang.Throwable) {
                  var39 = var29;
                  throw var29;
               }
            } catch (var30: java.lang.Throwable) {
               AutoCloseableKt.closeFinally(var38, var39);
            }

            AutoCloseableKt.closeFinally(var38, null);
         }
      }
   }

   public override fun close() {
      if (this.image != null) {
         this.image.close();
      }

      this.image = null;
      this.key = "";
   }
}
