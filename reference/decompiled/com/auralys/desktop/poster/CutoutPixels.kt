package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
internal object CutoutPixels {
   private final val shape: IntArray = new int[4081]

   public fun convert(px: IntArray, alpha: ByteArray, w: Int, h: Int, x0: Int, y0: Int, x1: Int, y1: Int, out: ByteArray) {
      val rw: Int = x1 - x0;
      var r0: IntArray = new int[x1 - x0];
      var r1: IntArray = new int[x1 - x0];
      var r2: IntArray = new int[rw];
      convert$fill(h, w, rw, x0, alpha, r0, y0 - 1);
      convert$fill(h, w, rw, x0, alpha, r1, y0);
      var o: Int = 0;

      for (int y = y0; y < y1; y++) {
         convert$fill(h, w, rw, x0, alpha, r2, y + 1);
         val prow: Int = y * w + x0;

         for (int i = 0; i < rw; i++) {
            val a: Int = shape[r0[t] + 2 * r1[t] + r2[t]];
            if (shape[r0[t] + 2 * r1[t] + r2[t]] == 0) {
               out[o] = 0;
               out[o + 1] = 0;
               out[o + 2] = 0;
               out[o + 3] = 0;
            } else {
               val p: Int = px[prow + t];
               if (a == 255) {
                  out[o] = (byte)p;
                  out[o + 1] = (byte)(p shr 8);
                  out[o + 2] = (byte)(p shr 16);
                  out[o + 3] = -1;
               } else {
                  var r: Int = p shr 16 and 255;
                  var g: Int = p shr 8 and 255;
                  var b: Int = p and 255;
                  val cx: Int = x0 + t;
                  var sw: Int = 0;
                  var sr: Int = 0;
                  var sg: Int = 0;
                  var sb: Int = 0;

                  for (int dy = -2; dy < 3; dy++) {
                     val yy: Int = RangesKt.coerceIn(y + dy, 0, h - 1) * w;

                     for (int dx = -2; dx < 3; dx++) {
                        val idx: Int = yy + RangesKt.coerceIn(cx + dx, 0, w - 1);
                        val m: Int = alpha[idx] and 255;
                        if ((alpha[idx] and 255) >= 96) {
                           val q: Int = px[idx];
                           val wgt: Int = m * m;
                           sw += m * m;
                           sr += m * m * (q shr 16 and 255);
                           sg += wgt * (q shr 8 and 255);
                           sb += wgt * (q and 255);
                        }
                     }
                  }

                  if (sw > 0) {
                     r = (r + 4 * (sr / sw)) / 5;
                     g = (g + 4 * (sg / sw)) / 5;
                     b = (b + 4 * (sb / sw)) / 5;
                  }

                  out[o] = (byte)((b * a + 127) / 255);
                  out[o + 1] = (byte)((g * a + 127) / 255);
                  out[o + 2] = (byte)((r * a + 127) / 255);
                  out[o + 3] = (byte)a;
               }
            }

            o += 4;
         }

         val var35: IntArray = r0;
         r0 = r1;
         r1 = r2;
         r2 = var35;
      }
   }

   @JvmStatic
   fun `convert$fill`(`$h`: Int, `$w`: Int, rw: Int, `$x0`: Int, `$alpha`: ByteArray, row: IntArray, y: Int) {
      val base: Int = RangesKt.coerceIn(y, 0, `$h` - 1) * `$w`;

      for (int i = 0; i < rw; i++) {
         row[i] = (`$alpha`[base + (if (`$x0` + i > 0) `$x0` + i - 1 else 0)] and 255)
            + 2 * (`$alpha`[base + `$x0` + i] and 255)
            + (`$alpha`[base + (if (`$x0` + i < `$w` - 1) `$x0` + i + 1 else `$w` - 1)] and 255);
      }
   }

   @JvmStatic
   fun {
      for (int s = 0; s < 4081; s++) {
         shape[s] = (int)(RangesKt.coerceIn(((float)s - 320.0F) / 3600.0F, 0.0F, 1.0F) * 255.0F + 0.5F);
      }
   }
}
