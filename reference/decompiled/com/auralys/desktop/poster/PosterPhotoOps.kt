package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred
import java.util.Arrays

@StabilityInferred(parameters = 1)
public object PosterPhotoOps {
   public fun rotateRight(p: PosterPhoto): PosterPhoto {
      val w: Int = p.getW();
      val h: Int = p.getH();
      val pixels: IntArray = new int[w * h];
      val mask: ByteArray = new byte[w * h];
      val orig: ByteArray = p.originalMask();
      val origOut: ByteArray = new byte[w * h];
      val src: IntArray = p.getPhoto().getArgb();

      for (int y = 0; y < h; y++) {
         val nx: Int = h - 1 - y;

         for (int x = 0; x < w; x++) {
            val d: Int = x * h + nx;
            val s: Int = y * w + x;
            pixels[d] = src[y * w + x];
            mask[d] = p.getAlpha()[y * w + x];
            origOut[d] = orig[s];
         }
      }

      return this.build(new Photo(h, w, pixels), mask, origOut);
   }

   public fun mirror(p: PosterPhoto): PosterPhoto {
      val w: Int = p.getW();
      val h: Int = p.getH();
      val pixels: IntArray = new int[w * h];
      val mask: ByteArray = new byte[w * h];
      val orig: ByteArray = p.originalMask();
      val origOut: ByteArray = new byte[w * h];
      val src: IntArray = p.getPhoto().getArgb();

      for (int y = 0; y < h; y++) {
         val row: Int = y * w;

         for (int x = 0; x < w; x++) {
            val d: Int = row + (w - 1 - x);
            val s: Int = row + x;
            pixels[d] = src[row + x];
            mask[d] = p.getAlpha()[row + x];
            origOut[d] = orig[s];
         }
      }

      return this.build(new Photo(w, h, pixels), mask, origOut);
   }

   private fun build(photo: Photo, current: ByteArray, original: ByteArray): PosterPhoto {
      val out: PosterPhoto = new PosterPhoto(photo, original);
      if (!Arrays.equals(current, original)) {
         System.arraycopy(current, 0, out.getAlpha(), 0, current.length);
      }

      return out;
   }
}
