package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred
import java.util.Arrays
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
@SourceDebugExtension(["SMAP\nPosterAssets.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PosterAssets.kt\ncom/auralys/desktop/poster/PosterAssets\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,332:1\n1#2:333\n*E\n"])
internal class PosterAssets(poster: PosterPhoto) : AutoCloseable {
   public final val poster: PosterPhoto

   public final var photoImage: Image?
      private set

   public final val cutout: CutoutLayer
   public final val shadow: SilhouetteShadow
   private final var closed: Boolean

   init {
      this.poster = poster;
      this.cutout = new CutoutLayer(this.poster);
      this.shadow = new SilhouetteShadow();
   }

   public fun buildPhoto() {
      if (this.photoImage == null && !this.closed) {
         val p: Photo = this.poster.getPhoto();
         val s: Surface = Surface.Companion.makeRaster(new ImageInfo(p.getW(), p.getH(), ColorType.BGRA_8888, ColorAlphaType.PREMUL));
         val band: Paint = new Paint();
         band.setBlendMode(BlendMode.SRC);
         val copy: Paint = band;
         val var10: Int = 128;
         val bytes: ByteArray = new byte[p.getW() * Math.min(128, p.getH()) * 4];
         var var11: Int = 0;

         while (y < p.getH()) {
            val image: Int = Math.min(var10, p.getH() - var11);
            PosterAssetsKt.intsToBgra(p.getArgb(), var11 * p.getW(), p.getW() * image, bytes);
            val var10000: Companion = Image.Companion;
            val var10001: ImageInfo = new ImageInfo(p.getW(), image, ColorType.BGRA_8888, ColorAlphaType.PREMUL);
            val var10002: ByteArray;
            if (bytes.length == p.getW() * image * 4) {
               var10002 = bytes;
            } else {
               var10002 = Arrays.copyOf(bytes, p.getW() * image * 4);
            }

            val img: Image = var10000.makeRaster(var10001, var10002, p.getW() * 4);
            s.getCanvas().drawImage(img, 0.0F, (float)var11, copy);
            img.close();
            var11 += image;
         }

         copy.close();
         val var12: Image = s.makeImageSnapshot();
         s.close();
         if (this.closed) {
            var12.close();
         } else {
            this.photoImage = var12;
         }
      }
   }

   public fun buildAllNow() {
      this.buildPhoto();
      if (!this.cutout.getHasBuilt()) {
         this.cutout.buildFull();
      }
   }

   public override fun close() {
      this.closed = true;
      if (this.photoImage != null) {
         this.photoImage.close();
      }

      this.photoImage = null;
      this.cutout.close();
      this.shadow.close();
   }
}
