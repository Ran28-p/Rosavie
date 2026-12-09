package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred
import java.util.ArrayList

@StabilityInferred(parameters = 1)
internal object PosterLayoutMath {
   public fun poses(layout: PosterLayout, count: Int): List<CardPose> {
      val n: Int = RangesKt.coerceIn(count, 1, 5);
      var var10000: java.util.List;
      switch (PosterLayoutMath.WhenMappings.$EnumSwitchMapping$0[layout.ordinal()]) {
         case 1:
            var10000 = this.orbit(n);
            break;
         case 2:
            var10000 = this.tumpuk(n);
            break;
         case 3:
            var10000 = this.deret(n);
            break;
         case 4:
            var10000 = this.kolom(n);
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      return var10000;
   }

   private fun orbit(n: Int): List<CardPose> {
      var var10000: java.util.List;
      switch (n) {
         case 1:
            var10000 = CollectionsKt.listOf(new CardPose(330.0F, 720.0F, 0.98F, -5.0F, 0.0F, 24.0F, 0.0F, 64, null));
            break;
         case 2:
            var10000 = CollectionsKt.listOf(
               new CardPose[]{
                  new CardPose(275.0F, 560.0F, 0.88F, -5.0F, 0.0F, 26.0F, 0.0F, 64, null),
                  new CardPose(805.0F, 480.0F, 0.88F, 5.0F, 0.0F, -26.0F, 0.0F, 64, null)
               }
            );
            break;
         case 3:
            var10000 = CollectionsKt.listOf(
               new CardPose[]{
                  new CardPose(275.0F, 540.0F, 0.86F, -5.0F, 0.0F, 26.0F, 0.0F, 64, null),
                  new CardPose(810.0F, 455.0F, 0.86F, 5.0F, 0.0F, -26.0F, 0.0F, 64, null),
                  new CardPose(250.0F, 1350.0F, 0.86F, 4.0F, 0.0F, 28.0F, 0.0F, 64, null)
               }
            );
            break;
         case 4:
            var10000 = CollectionsKt.listOf(
               new CardPose[]{
                  new CardPose(275.0F, 540.0F, 0.86F, -5.0F, 0.0F, 26.0F, 0.0F, 64, null),
                  new CardPose(810.0F, 455.0F, 0.86F, 5.0F, 0.0F, -26.0F, 0.0F, 64, null),
                  new CardPose(250.0F, 1350.0F, 0.86F, 4.0F, 0.0F, 28.0F, 0.0F, 64, null),
                  new CardPose(850.0F, 1285.0F, 0.86F, -4.0F, 0.0F, -28.0F, 0.0F, 64, null)
               }
            );
            break;
         default:
            var10000 = CollectionsKt.listOf(
               new CardPose[]{
                  new CardPose(235.0F, 470.0F, 0.74F, -6.0F, 0.0F, 28.0F, 0.0F, 64, null),
                  new CardPose(850.0F, 395.0F, 0.74F, 6.0F, 0.0F, -28.0F, 0.0F, 64, null),
                  new CardPose(225.0F, 1400.0F, 0.76F, 4.0F, 0.0F, 30.0F, 0.0F, 64, null),
                  new CardPose(860.0F, 1335.0F, 0.76F, -4.0F, 0.0F, -30.0F, 0.0F, 64, null),
                  new CardPose(540.0F, 800.0F, 0.76F, 0.0F, 0.0F, 0.0F, 0.0F, 64, null)
               }
            );
      }

      return var10000;
   }

   private fun tumpuk(n: Int): List<CardPose> {
      val s: Float = new float[]{0.9F, 0.85F, 0.8F, 0.74F, 0.68F}[n - 1];
      val var16: Float = 15.0F;
      val cx: Float = 540.0F;
      val cy: Float = 1060.0F;
      val r: Float = 580.0F;
      val var7: ArrayList = new ArrayList(n);

      for (int var8 = 0; var8 < n; var8++) {
         val rad: Double = Math.toRadians((double)(((float)var8 - (float)(n - 1) / 2.0F) * var16));
         var7.add(
            new CardPose(
               cx + (float)((double)r * Math.sin(rad)),
               cy - (float)((double)r * Math.cos(rad)),
               s,
               ((float)var8 - (float)(n - 1) / 2.0F) * var16,
               0.0F,
               -(((float)var8 - (float)(n - 1) / 2.0F) * var16) / 3.0F,
               0.0F,
               64,
               null
            )
         );
      }

      return var7;
   }

   private fun deret(n: Int): List<CardPose> {
      val s: Float = new float[]{0.95F, 0.9F, 0.78F, 0.6F, 0.5F}[n - 1];
      val var13: Float = if (n == 1) 0.0F else 1000.0F / n;
      val var4: ArrayList = new ArrayList(n);

      for (int var5 = 0; var5 < n; var5++) {
         var4.add(
            new CardPose(
               540.0F + ((float)var5 - (float)(n - 1) / 2.0F) * var13,
               150.0F
                  + 660.0F * s / 2.0F
                  + 22.0F
                     * (if (n == 1) 0.0F else ((float)var5 - (float)(n - 1) / 2.0F) / ((float)(n - 1) / 2.0F))
                     * (if (n == 1) 0.0F else ((float)var5 - (float)(n - 1) / 2.0F) / ((float)(n - 1) / 2.0F)),
               s,
               3.0F * (if (n == 1) 0.0F else ((float)var5 - (float)(n - 1) / 2.0F) / ((float)(n - 1) / 2.0F)),
               0.0F,
               -15.0F * (if (n == 1) 0.0F else ((float)var5 - (float)(n - 1) / 2.0F) / ((float)(n - 1) / 2.0F)),
               0.0F,
               64,
               null
            )
         );
      }

      return var4;
   }

   private fun kolom(n: Int): List<CardPose> {
      val s: Float = new float[]{0.8F, 0.66F, 0.58F, 0.5F, 0.47F}[n - 1];
      val var12: Float = 739.2F * s;
      val x: Float = if (n <= 2) 780.0F else 835.0F;
      val var5: ArrayList = new ArrayList(n);

      for (int var6 = 0; var6 < n; var6++) {
         var5.add(new CardPose(x, 960.0F + ((float)var6 - (float)(n - 1) / 2.0F) * var12, s, 3.0F, 0.0F, -18.0F, 0.0F, 64, null));
      }

      return var5;
   }
}
