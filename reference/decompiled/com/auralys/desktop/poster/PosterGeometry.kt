package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.graphics.ImageBitmap
import java.util.ArrayList
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nPosterGeometry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PosterGeometry.kt\ncom/auralys/desktop/poster/PosterGeometry\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,259:1\n1#2:260\n*E\n"])
public object PosterGeometry {
   public const val CAMERA: Float = 1100.0F
   public const val CARD_RADIUS: Float = 48.0F

   public fun cardMatrix(p: CardPose, camera: Float = 1100.0F, depth: Float = 0.0F): FloatArray {
      val a: Double = p.getScale();
      val th: Double = Math.toRadians((double)p.getTiltY());
      val ph: Double = Math.toRadians((double)p.getTiltX());
      val rho: Double = Math.toRadians((double)p.getRotation());
      val d: Double = camera;
      val t: Double = depth;
      val ct: Double = Math.cos(th);
      val st: Double = Math.sin(th);
      val cp: Double = Math.cos(ph);
      val sp: Double = Math.sin(ph);
      val r0: DoubleArray = new double[]{a * d * ct, 0.0, -a * d * t * st};
      val var33: DoubleArray = new double[]{a * d * st * sp, a * d * cp, a * d * t * ct * sp};
      val var34: DoubleArray = new double[]{a * st * cp, -a * sp, d + a * t * ct * cp};
      val var35: Double = Math.cos(rho);
      val sr: Double = Math.sin(rho);
      val out: FloatArray = new float[9];

      for (int k = 0; k < 3; k++) {
         out[k] = (float)((var35 * r0[k] - sr * var33[k] + p.getX() * var34[k]) / var34[2]);
         out[3 + k] = (float)((sr * r0[k] + var35 * var33[k] + p.getY() * var34[k]) / var34[2]);
         out[6 + k] = (float)(var34[k] / var34[2]);
      }

      return out;
   }

   public fun cameraFor(perspective: Float): Float {
      return 600.0F + 2600.0F * (float)Math.pow((double)(1.0F - RangesKt.coerceIn(perspective, 0.0F, 1.0F)), 2.1);
   }

   public fun cornerFor(corner: Float): Float {
      return 18.0F + 60.0F * RangesKt.coerceIn(corner, 0.0F, 1.0F);
   }

   public fun thicknessFor(thickness: Float): Float {
      return 30.0F * RangesKt.coerceIn(thickness, 0.0F, 1.0F);
   }

   public fun rrectOutline(hw: Float, hh: Float, r: Float, arcSteps: Int): com.auralys.desktop.poster.PosterGeometry.Outline {
      val us: ArrayList = new ArrayList();
      val vs: ArrayList = new ArrayList();
      val nxs: ArrayList = new ArrayList();
      val nys: ArrayList = new ArrayList();
      rrectOutline$arc(arcSteps, r, us, vs, nxs, nys, hw - r, -hh + r, -90.0);
      rrectOutline$arc(arcSteps, r, us, vs, nxs, nys, hw - r, hh - r, 0.0);
      rrectOutline$arc(arcSteps, r, us, vs, nxs, nys, -hw + r, hh - r, 90.0);
      rrectOutline$arc(arcSteps, r, us, vs, nxs, nys, -hw + r, -hh + r, 180.0);
      return new PosterGeometry.Outline(
         CollectionsKt.toFloatArray(us), CollectionsKt.toFloatArray(vs), CollectionsKt.toFloatArray(nxs), CollectionsKt.toFloatArray(nys)
      );
   }

   public fun outline(p: CardPose, camera: Float, depth: Float, radius: Float, arcSteps: Int = 8): FloatArray {
      val o: PosterGeometry.Outline = this.rrectOutline(220.0F, 330.0F, radius, arcSteps);
      val m: FloatArray = this.cardMatrix(p, camera, depth);
      val out: FloatArray = new float[o.getSize() * 2];
      var i: Int = 0;

      for (int var10 = o.getSize(); i < var10; i++) {
         val var11: Pair = this.map(m, o.getU()[i], o.getV()[i]);
         out[i * 2] = (var11.component1() as java.lang.Number).floatValue();
         out[i * 2 + 1] = (var11.component2() as java.lang.Number).floatValue();
      }

      return out;
   }

   public fun map(m: FloatArray, u: Float, v: Float): Pair<Float, Float> {
      return TuplesKt.to((m[0] * u + m[1] * v + m[2]) / (m[6] * u + m[7] * v + m[8]), (m[3] * u + m[4] * v + m[5]) / (m[6] * u + m[7] * v + m[8]));
   }

   public fun invert(m: FloatArray): FloatArray? {
      return if (Math.abs(
               (double)m[0] * ((double)m[4] * (double)m[8] - (double)m[5] * (double)m[7])
                  - (double)m[1] * ((double)m[3] * (double)m[8] - (double)m[5] * (double)m[6])
                  + (double)m[2] * ((double)m[3] * (double)m[7] - (double)m[4] * (double)m[6])
            )
            < 1.0E-12)
         null
         else
         new float[]{
            (float)(
               ((double)m[4] * m[8] - (double)m[5] * m[7])
                  * (
                     1.0
                        / (
                           m[0] * ((double)m[4] * m[8] - (double)m[5] * m[7])
                              - m[1] * ((double)m[3] * m[8] - (double)m[5] * m[6])
                              + m[2] * ((double)m[3] * m[7] - (double)m[4] * m[6])
                        )
                  )
            ),
            (float)(
               ((double)m[2] * m[7] - (double)m[1] * m[8])
                  * (
                     1.0
                        / (
                           m[0] * ((double)m[4] * m[8] - (double)m[5] * m[7])
                              - m[1] * ((double)m[3] * m[8] - (double)m[5] * m[6])
                              + m[2] * ((double)m[3] * m[7] - (double)m[4] * m[6])
                        )
                  )
            ),
            (float)(
               ((double)m[1] * m[5] - (double)m[2] * m[4])
                  * (
                     1.0
                        / (
                           m[0] * ((double)m[4] * m[8] - (double)m[5] * m[7])
                              - m[1] * ((double)m[3] * m[8] - (double)m[5] * m[6])
                              + m[2] * ((double)m[3] * m[7] - (double)m[4] * m[6])
                        )
                  )
            ),
            (float)(
               ((double)m[5] * m[6] - (double)m[3] * m[8])
                  * (
                     1.0
                        / (
                           m[0] * ((double)m[4] * m[8] - (double)m[5] * m[7])
                              - m[1] * ((double)m[3] * m[8] - (double)m[5] * m[6])
                              + m[2] * ((double)m[3] * m[7] - (double)m[4] * m[6])
                        )
                  )
            ),
            (float)(
               ((double)m[0] * m[8] - (double)m[2] * m[6])
                  * (
                     1.0
                        / (
                           m[0] * ((double)m[4] * m[8] - (double)m[5] * m[7])
                              - m[1] * ((double)m[3] * m[8] - (double)m[5] * m[6])
                              + m[2] * ((double)m[3] * m[7] - (double)m[4] * m[6])
                        )
                  )
            ),
            (float)(
               ((double)m[2] * m[3] - (double)m[0] * m[5])
                  * (
                     1.0
                        / (
                           m[0] * ((double)m[4] * m[8] - (double)m[5] * m[7])
                              - m[1] * ((double)m[3] * m[8] - (double)m[5] * m[6])
                              + m[2] * ((double)m[3] * m[7] - (double)m[4] * m[6])
                        )
                  )
            ),
            (float)(
               ((double)m[3] * m[7] - (double)m[4] * m[6])
                  * (
                     1.0
                        / (
                           m[0] * ((double)m[4] * m[8] - (double)m[5] * m[7])
                              - m[1] * ((double)m[3] * m[8] - (double)m[5] * m[6])
                              + m[2] * ((double)m[3] * m[7] - (double)m[4] * m[6])
                        )
                  )
            ),
            (float)(
               ((double)m[1] * m[6] - (double)m[0] * m[7])
                  * (
                     1.0
                        / (
                           m[0] * ((double)m[4] * m[8] - (double)m[5] * m[7])
                              - m[1] * ((double)m[3] * m[8] - (double)m[5] * m[6])
                              + m[2] * ((double)m[3] * m[7] - (double)m[4] * m[6])
                        )
                  )
            ),
            (float)(
               ((double)m[0] * m[4] - (double)m[1] * m[3])
                  * (
                     1.0
                        / (
                           m[0] * ((double)m[4] * m[8] - (double)m[5] * m[7])
                              - m[1] * ((double)m[3] * m[8] - (double)m[5] * m[6])
                              + m[2] * ((double)m[3] * m[7] - (double)m[4] * m[6])
                        )
                  )
            )
         };
   }

   public fun corners(p: CardPose): FloatArray {
      val m: FloatArray = cardMatrix$default(this, p, 0.0F, 0.0F, 6, null);
      val out: FloatArray = new float[8];
      val var7: Array<Pair> = new Pair[]{
         TuplesKt.to(-220.0F, -330.0F), TuplesKt.to(220.0F, -330.0F), TuplesKt.to(220.0F, 330.0F), TuplesKt.to(-220.0F, 330.0F)
      };
      val pts: Array<Pair> = var7;
      var var14: Int = 0;

      for (int var8 = var7.length; var14 < var8; var14++) {
         val var11: Pair = this.map(m, (pts[var14].getFirst() as java.lang.Number).floatValue(), (pts[var14].getSecond() as java.lang.Number).floatValue());
         out[var14 * 2] = (var11.component1() as java.lang.Number).floatValue();
         out[var14 * 2 + 1] = (var11.component2() as java.lang.Number).floatValue();
      }

      return out;
   }

   public fun hit(p: CardPose, x: Float, y: Float): Boolean {
      val var10000: FloatArray = this.invert(cardMatrix$default(this, p, 0.0F, 0.0F, 6, null));
      if (var10000 == null) {
         return false;
      } else {
         val w: Float = var10000[6] * x + var10000[7] * y + var10000[8];
         if (Math.abs(var10000[6] * x + var10000[7] * y + var10000[8]) < 1.0E-9F) {
            return false;
         } else {
            val u: Float = (var10000[0] * x + var10000[1] * y + var10000[2]) / w;
            val v: Float = (var10000[3] * x + var10000[4] * y + var10000[5]) / w;
            if (!(Math.abs(u) > 220.0F) && !(Math.abs((var10000[3] * x + var10000[4] * y + var10000[5]) / w) > 330.0F)) {
               val cx: Float = Math.abs(u) - (220.0F - 48.0F);
               val cy: Float = Math.abs(v) - (330.0F - 48.0F);
               return !(cx > 0.0F) || !(cy > 0.0F) || !(cx * cx + cy * cy > 2304.0F);
            } else {
               return false;
            }
         }
      }
   }

   public fun hitCard(poses: List<CardPose>, x: Float, y: Float): Int {
      var var4: Int = poses.size() + -1;
      if (0 <= var4) {
         do {
            val i: Int = var4--;
            if (this.hit(poses.get(i) as CardPose, x, y)) {
               return i;
            }
         } while (0 <= var4);
      }

      return -1;
   }

   public fun stickerAspect(s: PosterSticker, images: Map<String, ImageBitmap>?): Float {
      if (s.getKind() != StickerKind.CUSTOM) {
         return 1.0F;
      } else {
         val var10000: java.lang.String = s.getImageKey();
         if (var10000 != null) {
            val var6: ImageBitmap = if (images != null) images.get(var10000) as ImageBitmap else null;
            if (var6 != null) {
               return (float)var6.getWidth() / Math.max(1, var6.getHeight());
            }
         }

         return 1.0F;
      }
   }

   private fun stickerHalf(s: PosterSticker, aspect: Float): Pair<Float, Float> {
      val h: Float = 240.0F * s.getScale() / 2.0F;
      val a: Float = RangesKt.coerceIn(aspect, 0.02F, 50.0F);
      return if (a >= 1.0F) TuplesKt.to(h, h / a) else TuplesKt.to(h * a, h);
   }

   public fun stickerBounds(s: PosterSticker, aspect: Float = 1.0F): FloatArray {
      val var3: Pair = this.stickerHalf(s, aspect);
      val hw: Float = (var3.component1() as java.lang.Number).floatValue();
      val hh: Float = (var3.component2() as java.lang.Number).floatValue();
      val rad: Double = Math.toRadians((double)s.getRotation());
      val c: Float = (float)Math.cos(rad);
      val sn: Float = (float)Math.sin(rad);
      val fl: Float = if (s.getFlip()) -1.0F else 1.0F;
      val out: FloatArray = new float[8];
      val var13: Array<Pair> = new Pair[]{TuplesKt.to(-hw, -hh), TuplesKt.to(hw, -hh), TuplesKt.to(hw, hh), TuplesKt.to(-hw, hh)};
      val corners: Array<Pair> = var13;
      var var19: Int = 0;

      for (int var14 = var13.length; var19 < var14; var19++) {
         val u: Float = (corners[var19].getFirst() as java.lang.Number).floatValue() * fl;
         val v: Float = (corners[var19].getSecond() as java.lang.Number).floatValue();
         out[var19 * 2] = s.getX() + u * c - v * sn;
         out[var19 * 2 + 1] = s.getY() + u * sn + v * c;
      }

      return out;
   }

   public fun stickerHandle(s: PosterSticker, aspect: Float = 1.0F): Pair<Float, Float> {
      val k: FloatArray = this.stickerBounds(s, aspect);
      val i: Int = if (s.getFlip()) 3 else 2;
      return TuplesKt.to(k[i * 2], k[i * 2 + 1]);
   }

   public fun hitSticker(s: PosterSticker, x: Float, y: Float, aspect: Float = 1.0F): Boolean {
      val var5: Pair = this.stickerHalf(s, aspect);
      val hw: Float = (var5.component1() as java.lang.Number).floatValue();
      val hh: Float = (var5.component2() as java.lang.Number).floatValue();
      val rad: Double = Math.toRadians((double)s.getRotation());
      val dx: Float = x - s.getX();
      val dy: Float = y - s.getY();
      return Math.abs(dx * (float)Math.cos(rad) + dy * (float)Math.sin(rad)) <= hw && Math.abs(-dx * (float)Math.sin(rad) + dy * (float)Math.cos(rad)) <= hh;
   }

   public fun hitSticker(list: List<PosterSticker>, x: Float, y: Float, images: Map<String, ImageBitmap>? = null): Int {
      var var5: Int = list.size() + -1;
      if (0 <= var5) {
         do {
            val i: Int = var5--;
            if (this.hitSticker(list.get(i) as PosterSticker, x, y, this.stickerAspect(list.get(i) as PosterSticker, images))) {
               return i;
            }
         } while (0 <= var5);
      }

      return -1;
   }

   public fun hitSticker(state: PosterState, x: Float, y: Float): Int {
      return this.hitSticker(state.getStickers().toList(), x, y, state.getStickerImages() as MutableMap<java.lang.String, ImageBitmap>);
   }

   public fun clock(sec: Int): String {
      val s: Int = RangesKt.coerceAtLeast(sec, 0);
      return "${s / 60}:${StringsKt.padStart(java.lang.String.valueOf(s % 60), 2, '0')}";
   }

   public fun progressOf(id: String): Float {
      var h: Int = 17;
      var var3: Int = 0;

      for (int var4 = id.length(); var3 < var4; var3++) {
         h = h * 31 + id.charAt(var3);
      }

      return 0.2F + (h and Integer.MAX_VALUE) % 51 / 100.0F;
   }

   public fun shownDuration(song: PosterSong): Int {
      if (song.getDurationSec() > 0) {
         return song.getDurationSec();
      } else {
         var h: Int = 7;
         val var3: java.lang.String = song.getId();
         var var4: Int = 0;

         for (int var5 = var3.length(); var4 < var5; var4++) {
            h = h * 37 + var3.charAt(var4);
         }

         return 160 + (h and Integer.MAX_VALUE) % 91;
      }
   }

   @JvmStatic
   fun `rrectOutline$add`(
      us: ArrayList<java.lang.Float>,
      vs: ArrayList<java.lang.Float>,
      nxs: ArrayList<java.lang.Float>,
      nys: ArrayList<java.lang.Float>,
      u: Float,
      v: Float,
      nx: Float,
      ny: Float
   ) {
      us.add(u);
      vs.add(v);
      nxs.add(nx);
      nys.add(ny);
   }

   @JvmStatic
   fun `rrectOutline$arc`(
      `$arcSteps`: Int,
      `$r`: Float,
      us: ArrayList<java.lang.Float>,
      vs: ArrayList<java.lang.Float>,
      nxs: ArrayList<java.lang.Float>,
      nys: ArrayList<java.lang.Float>,
      cx: Float,
      cy: Float,
      from: Double
   ) {
      var k: Int = 0;
      if (0 <= `$arcSteps`) {
         while (true) {
            val ang: Double = Math.toRadians(from + 90.0 * (double)k / (double)`$arcSteps`);
            val c: Float = (float)Math.cos(ang);
            val s: Float = (float)Math.sin(ang);
            rrectOutline$add(us, vs, nxs, nys, cx + `$r` * c, cy + `$r` * s, c, s);
            if (k == `$arcSteps`) {
               break;
            }

            k++;
         }
      }
   }

   @StabilityInferred(parameters = 0)
   public class Outline(u: FloatArray, v: FloatArray, nx: FloatArray, ny: FloatArray) {
      public final val u: FloatArray
      public final val v: FloatArray
      public final val nx: FloatArray
      public final val ny: FloatArray

      public final val size: Int
         public final get() {
            return this.u.length;
         }


      init {
         this.u = u;
         this.v = v;
         this.nx = nx;
         this.ny = ny;
      }
   }
}
