package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorKt
import java.util.ArrayList
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nAmbientMode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AmbientMode.kt\ncom/auralys/desktop/AmbientMath\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,564:1\n1745#2:565\n1820#2,3:566\n65#3:569\n69#3:572\n60#4:570\n70#4:573\n53#4,3:575\n23#5:571\n30#6:574\n*S KotlinDebug\n*F\n+ 1 AmbientMode.kt\ncom/auralys/desktop/AmbientMath\n*L\n261#1:565\n261#1:566,3\n267#1:569\n267#1:572\n267#1:570\n267#1:573\n267#1:575,3\n267#1:571\n267#1:574\n*E\n"])
public object AmbientMath {
   public const val IdleMs: Long = 3000L
   public const val MaxBlobLuminance: Float = 0.06F
   public final val Neutral: AmbientField =
      new AmbientField(ColorKt.Color(4278914063L), ColorKt.Color(4280493614L), ColorKt.Color(4279967269L), ColorKt.Color(4280757044L), null)
      public const val BlobAlpha: Float = 0.95F

   public fun field(raw: Color?): AmbientField {
      if (raw == null) {
         return Neutral;
      } else {
         val hsl: ShadeMath.Hsl = ShadeMath.INSTANCE.toHsl-8_81llA(raw.unbox-impl());
         val s: Float = Math.min(hsl.getS(), 0.62F);
         val h: Float = hsl.getH();
         val k: Float = 0.72F + 0.28F * ShadeMath.INSTANCE.weight-8_81llA(raw.unbox-impl());
         return new AmbientField(
            ShadeMath.INSTANCE.hslToColor-XeAY9LY(h, s * 0.55F, 0.055F),
            field_Y2TPw74$blob(s, h, 0.3F * k),
            field_Y2TPw74$blob(s, (h + 22.0F) % 360.0F, 0.26F * k),
            field_Y2TPw74$blob(s, (h + 338.0F) % 360.0F, 0.34F * k),
            null
         );
      }
   }

   public fun mix(x: AmbientField, y: AmbientField, f: Float): AmbientField {
      return new AmbientField(
         ColorKt.lerp-jxsXWHM(x.getBase-0d7_KjU(), y.getBase-0d7_KjU(), f),
         ColorKt.lerp-jxsXWHM(x.getA-0d7_KjU(), y.getA-0d7_KjU(), f),
         ColorKt.lerp-jxsXWHM(x.getB-0d7_KjU(), y.getB-0d7_KjU(), f),
         ColorKt.lerp-jxsXWHM(x.getC-0d7_KjU(), y.getC-0d7_KjU(), f),
         null
      );
   }

   public fun brightest(f: AmbientField): List<Color> {
      val var13: java.lang.Iterable = CollectionsKt.listOf(
         new Color[]{Color.box-impl(f.getA-0d7_KjU()), Color.box-impl(f.getB-0d7_KjU()), Color.box-impl(f.getC-0d7_KjU())}
      );
      val `destination$iv$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var13, 10));

      for (Object item$iv$iv : $this$map$iv) {
         `destination$iv$iv`.add(
            Color.box-impl(
               ShadeMath.INSTANCE
                  .over-bKOvKu4(Color.copy-wmQWz5c$default((`item$iv$iv` as Color).unbox-impl(), 0.95F, 0.0F, 0.0F, 0.0F, 14, null), f.getBase-0d7_KjU())
            )
         );
      }

      return `destination$iv$iv` as MutableList<Color>;
   }

   public fun drift(home: Offset, swing: Offset, seconds: Float, periodX: Float, periodY: Float, phase: Float): Offset {
      return Offset.constructor-impl(
         (long)java.lang.Float.floatToRawIntBits(
            java.lang.Float.intBitsToFloat((int)(home shr 32))
               + java.lang.Float.intBitsToFloat((int)(swing shr 32)) * (float)Math.sin((double)(seconds / periodX + phase))
         ) shl 32 or (long)java.lang.Float.floatToRawIntBits(
            java.lang.Float.intBitsToFloat((int)(home and 4294967295L))
               + java.lang.Float.intBitsToFloat((int)(swing and 4294967295L)) * (float)Math.cos((double)(seconds / periodY + phase))
         ) and 4294967295L
      );
   }

   @JvmStatic
   fun `field_Y2TPw74$blob`(s: Float, h: Float, l: Float): Long {
      var ll: Float = l;
      var col: Long = ShadeMath.INSTANCE.hslToColor-XeAY9LY(h, s, l);

      for (int guard = 0;
         ShadeMath.INSTANCE.relativeLuminance-8_81llA(col) > 0.06F && ll > 0.05F && guard++ < 60;
         col = ShadeMath.INSTANCE.hslToColor-XeAY9LY(h, s, ll)
      ) {
         ll -= 0.01F;
      }

      return col;
   }
}
