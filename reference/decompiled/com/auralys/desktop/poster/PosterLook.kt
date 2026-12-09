package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorKt
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.SkiaBackedPath_skikoKt
import androidx.compose.ui.graphics.drawscope.DrawContext
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.DrawTransform
import java.util.ArrayList
import kotlin.jdk7.AutoCloseableKt
import kotlin.jvm.internal.FloatSpreadBuilder
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.jvm.internal.Ref.LongRef
import org.jetbrains.skia.BlendMode
import org.jetbrains.skia.Canvas
import org.jetbrains.skia.Color4f
import org.jetbrains.skia.ColorFilter
import org.jetbrains.skia.ColorMatrix
import org.jetbrains.skia.FilterTileMode
import org.jetbrains.skia.Gradient
import org.jetbrains.skia.Image
import org.jetbrains.skia.Paint
import org.jetbrains.skia.Rect
import org.jetbrains.skia.Shader
import org.jetbrains.skia.ColorFilter.Companion
import org.jetbrains.skia.Gradient.Colors

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nPosterLook.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PosterLook.kt\ncom/auralys/desktop/poster/PosterLook\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,337:1\n1755#2:338\n1788#2,4:339\n1745#2:381\n1820#2,3:382\n1745#2:423\n1820#2,3:424\n1227#2:427\n1755#2:428\n1788#2,4:429\n33#3:343\n33#3:351\n33#3:373\n53#4,3:344\n53#4,3:348\n53#4,3:352\n53#4,3:356\n53#4,3:370\n53#4,3:374\n53#4,3:386\n53#4,3:390\n53#4,3:394\n53#4,3:398\n53#4,3:402\n53#4,3:406\n53#4,3:434\n30#5:347\n30#5:355\n30#5:369\n30#5:385\n30#5:389\n30#5:393\n30#5:397\n30#5:401\n30#5:405\n30#5:433\n138#6:359\n249#6,9:360\n259#6,4:377\n249#6,14:409\n*S KotlinDebug\n*F\n+ 1 PosterLook.kt\ncom/auralys/desktop/poster/PosterLook\n*L\n123#1:338\n123#1:339,4\n223#1:381\n223#1:382,3\n210#1:423\n210#1:424,3\n210#1:427\n211#1:428\n211#1:429,4\n142#1:343\n148#1:351\n157#1:373\n142#1:344,3\n147#1:348,3\n148#1:352,3\n153#1:356,3\n156#1:370,3\n157#1:374,3\n258#1:386,3\n260#1:390,3\n274#1:394,3\n275#1:398,3\n129#1:402,3\n131#1:406,3\n166#1:434,3\n147#1:347\n153#1:355\n156#1:369\n258#1:385\n260#1:389\n274#1:393\n275#1:397\n129#1:401\n131#1:405\n166#1:433\n153#1:359\n153#1:360,9\n153#1:377,4\n177#1:409,14\n*E\n"])
internal object PosterLook {
   public final val STREAK_CORE: Offset
   private const val STREAK_ANGLE: Float = -9.0F

   private final val sparks: List<com.auralys.desktop.poster.PosterLook.Spark> by LazyKt.lazy(PosterLook::sparks_delegate$lambda$0)
      private final get() {
         return sparks$delegate.getValue() as MutableList<PosterLook.Spark>;
      }


   public fun leakPalette(g: PosterGrade): List<Color> {
      var var10000: java.util.List;
      switch (PosterLook.WhenMappings.$EnumSwitchMapping$0[g.ordinal()]) {
         case 1:
         case 2:
            var10000 = CollectionsKt.listOf(
               new Color[]{
                  Color.box-impl(ColorKt.Color(4294937131L)),
                  Color.box-impl(ColorKt.Color(4294950989L)),
                  Color.box-impl(ColorKt.Color(4294925939L)),
                  Color.box-impl(ColorKt.Color(4294957450L))
               }
            );
            break;
         case 3:
            var10000 = CollectionsKt.listOf(
               new Color[]{
                  Color.box-impl(ColorKt.Color(4281058520L)),
                  Color.box-impl(ColorKt.Color(4283203071L)),
                  Color.box-impl(ColorKt.Color(4289261823L)),
                  Color.box-impl(ColorKt.Color(4286278911L))
               }
            );
            break;
         case 4:
            var10000 = CollectionsKt.listOf(
               new Color[]{
                  Color.box-impl(ColorKt.Color(4294912982L)),
                  Color.box-impl(ColorKt.Color(4280476159L)),
                  Color.box-impl(ColorKt.Color(4287385087L)),
                  Color.box-impl(ColorKt.Color(4294925470L))
               }
            );
            break;
         case 5:
            var10000 = CollectionsKt.listOf(
               new Color[]{
                  Color.box-impl(ColorKt.Color(4293435978L)),
                  Color.box-impl(ColorKt.Color(4291977274L)),
                  Color.box-impl(ColorKt.Color(4291342410L)),
                  Color.box-impl(ColorKt.Color(4294960816L))
               }
            );
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      return var10000;
   }

   public fun streakTint(g: PosterGrade): Color {
      var var10000: Long;
      switch (PosterLook.WhenMappings.$EnumSwitchMapping$0[g.ordinal()]) {
         case 1:
            var10000 = ColorKt.Color(4294963676L);
            break;
         case 2:
            var10000 = ColorKt.Color(4294957478L);
            break;
         case 3:
            var10000 = ColorKt.Color(4290767615L);
            break;
         case 4:
            var10000 = ColorKt.Color(4285526015L);
            break;
         case 5:
            var10000 = ColorKt.Color(4294959790L);
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      return var10000;
   }

   private fun grade(sat: Float, contrast: Float, gr: Float, gg: Float, gb: Float, lr: Float, lg: Float, lb: Float): ColorFilter {
      val sg: FloatArray = new float[]{0.2126F * (1 - sat) + sat, 0.7152F * (1 - sat), 0.0722F * (1 - sat)};
      val sb: FloatArray = new float[]{0.2126F * (1 - sat), 0.7152F * (1 - sat) + sat, 0.0722F * (1 - sat)};
      val r: FloatArray = new float[]{0.2126F * (1 - sat), 0.7152F * (1 - sat), 0.0722F * (1 - sat) + sat};
      val var21: FloatArray = grade$row(contrast, gr, sg[0], sg[1], sg[2], lr);
      val g: FloatArray = grade$row(contrast, gg, sb[0], sb[1], sb[2], lg);
      val b: FloatArray = grade$row(contrast, gb, r[0], r[1], r[2], lb);
      val var10000: Companion = ColorFilter.Companion;
      val var18: FloatSpreadBuilder = new FloatSpreadBuilder(8);
      var18.addSpread(var21);
      var18.addSpread(g);
      var18.addSpread(b);
      var18.add(0.0F);
      var18.add(0.0F);
      var18.add(0.0F);
      var18.add(1.0F);
      var18.add(0.0F);
      return var10000.makeMatrix-4761tnY(ColorMatrix.constructor-impl(var18.toArray()));
   }

   public fun gradeFilter(g: PosterGrade): ColorFilter? {
      var var10000: ColorFilter;
      switch (PosterLook.WhenMappings.$EnumSwitchMapping$0[g.ordinal()]) {
         case 1:
            var10000 = null;
            break;
         case 2:
            var10000 = this.grade(1.1F, 1.07F, 1.07F, 1.0F, 0.9F, -0.005F, 0.012F, 0.03F);
            break;
         case 3:
            var10000 = this.grade(1.0F, 1.06F, 0.9F, 1.0F, 1.1F, -0.01F, 0.01F, 0.035F);
            break;
         case 4:
            var10000 = this.grade(1.4F, 1.12F, 1.1F, 0.93F, 1.12F, 0.01F, -0.01F, 0.03F);
            break;
         case 5:
            var10000 = this.grade(0.8F, 0.86F, 1.03F, 1.0F, 0.93F, 0.045F, 0.06F, 0.03F);
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      return var10000;
   }

   public fun gradeWash(sk: Canvas, g: PosterGrade, w: Int, h: Int) {
      label34: {
         val rect: Rect = Rect.Companion.makeWH((float)w, (float)h);
         val var6: AutoCloseable = (new Paint()) as AutoCloseable;
         var var7: java.lang.Throwable = null;

         label31: {
            try {
               try {
                  val p: Paint = var6 as Paint;
                  (var6 as Paint).setBlendMode(BlendMode.SOFT_LIGHT);
                  switch (PosterLook.WhenMappings.$EnumSwitchMapping$0[g.ordinal()]) {
                     case 1:
                        break label31;
                     case 2:
                        p.setColor(ColorKt.toArgb-8_81llA(Color.copy-wmQWz5c$default(ColorKt.Color(4294941244L), 0.16F, 0.0F, 0.0F, 0.0F, 14, null)));
                        break;
                     case 3:
                        p.setColor(ColorKt.toArgb-8_81llA(Color.copy-wmQWz5c$default(ColorKt.Color(4282362313L), 0.18F, 0.0F, 0.0F, 0.0F, 14, null)));
                        break;
                     case 4:
                        p.setShader(
                           org.jetbrains.skia.Shader.Companion.makeLinearGradient-OmZatL4$default(
                              Shader.Companion,
                              0.0F,
                              0.0F,
                              0.0F,
                              (float)h,
                              new Gradient(
                                 new Colors(
                                    new Color4f[]{new Color4f(1.0F, 0.17F, 0.84F, 0.42F), new Color4f(0.13F, 0.88F, 1.0F, 0.42F)},
                                    null,
                                    FilterTileMode.CLAMP,
                                    null,
                                    8,
                                    null
                                 ),
                                 null,
                                 2,
                                 null
                              ),
                              null,
                              32,
                              null
                           )
                        );
                        break;
                     case 5:
                        p.setColor(ColorKt.toArgb-8_81llA(Color.copy-wmQWz5c$default(ColorKt.Color(4294959264L), 0.12F, 0.0F, 0.0F, 0.0F, 14, null)));
                        break;
                     default:
                        throw new NoWhenBranchMatchedException();
                  }

                  val var15: Canvas = sk.drawRect(rect, p);
               } catch (var11: java.lang.Throwable) {
                  var7 = var11;
                  throw var11;
               }
            } catch (var12: java.lang.Throwable) {
               AutoCloseableKt.closeFinally(var6, var7);
            }

            AutoCloseableKt.closeFinally(var6, null);
         }

         AutoCloseableKt.closeFinally(var6, null);
      }
   }

   public fun DrawScope.leaks(g: PosterGrade, strength: Float, coverColors: List<Color>, level: Int) {
      if (!(strength <= 0.01F)) {
         label66: {
            val s: java.lang.Iterable = this.leakPalette(g);
            val `$this$rotate_u2dRg1IO4c$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(s, 10));
            var `pivot$iv`: Int = 0;

            for (Object item$iv$iv : $this$mapIndexed$iv) {
               val `$this$withTransform$iv$iv`: Int = `pivot$iv`++;
               if (`$this$withTransform$iv$iv` < 0) {
                  CollectionsKt.throwIndexOverflow();
               }

               val `$i$f$withTransform`: Long = (var14 as Color).unbox-impl();
               `$this$rotate_u2dRg1IO4c$iv`.add(
                  Color.box-impl(
                     if (coverColors.isEmpty())
                        `$i$f$withTransform`
                        else
                        ColorKt.lerp-jxsXWHM(
                           `$i$f$withTransform`, (coverColors.get(`$this$withTransform$iv$iv` % coverColors.size()) as Color).unbox-impl(), 0.18F
                        )
                  )
               );
            }

            val pal: java.util.List = `$this$rotate_u2dRg1IO4c$iv` as java.util.List;
            val var39: Float = RangesKt.coerceIn(strength, 0.0F, 1.0F) * 0.7F;
            leaks$burst(`$this$leaks`, var39, -40.0F, -30.0F, 760.0F, (pal.get(0) as Color).unbox-impl(), 0.85F);
            leaks$burst(`$this$leaks`, var39, 1080.0F + 60.0F, 120.0F, 520.0F, (pal.get(2) as Color).unbox-impl(), 0.45F);
            leaks$burst(`$this$leaks`, var39, 1080.0F + 40.0F, 1920.0F + 30.0F, 760.0F, (pal.get(1) as Color).unbox-impl(), 0.8F);
            leaks$burst(`$this$leaks`, var39, -30.0F, 1920.0F - 380.0F, 420.0F, (pal.get(0) as Color).unbox-impl(), 0.35F);
            DrawScope.drawRect-AsUm42w$default(
               `$this$leaks`,
               androidx.compose.ui.graphics.Brush.Companion.verticalGradient-8A-3gB4$default(
                  Brush.Companion,
                  new Pair[]{
                     TuplesKt.to(0.0F, Color.box-impl(Color.copy-wmQWz5c$default((pal.get(1) as Color).unbox-impl(), 0.5F * var39, 0.0F, 0.0F, 0.0F, 14, null))),
                     TuplesKt.to(1.0F, Color.box-impl(Color.copy-wmQWz5c$default((pal.get(1) as Color).unbox-impl(), 0.0F, 0.0F, 0.0F, 0.0F, 14, null)))
                  },
                  0.0F,
                  230.0F,
                  0,
                  8,
                  null
               ),
               0L,
               Size.constructor-impl((long)java.lang.Float.floatToRawIntBits(1080.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(230.0F) and 4294967295L),
               0.0F,
               null,
               null,
               androidx.compose.ui.graphics.BlendMode.Companion.getScreen-0nO6VwU(),
               58,
               null
            );
            DrawScope.drawRect-AsUm42w$default(
               `$this$leaks`,
               androidx.compose.ui.graphics.Brush.Companion.verticalGradient-8A-3gB4$default(
                  Brush.Companion,
                  new Pair[]{
                     TuplesKt.to(0.0F, Color.box-impl(Color.copy-wmQWz5c$default((pal.get(0) as Color).unbox-impl(), 0.0F, 0.0F, 0.0F, 0.0F, 14, null))),
                     TuplesKt.to(
                        1.0F, Color.box-impl(Color.copy-wmQWz5c$default((pal.get(0) as Color).unbox-impl(), 0.65F * var39, 0.0F, 0.0F, 0.0F, 14, null))
                     )
                  },
                  1920.0F - 400.0F,
                  1920.0F,
                  0,
                  8,
                  null
               ),
               Offset.constructor-impl(
                  (long)java.lang.Float.floatToRawIntBits(0.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(1920.0F - 400.0F) and 4294967295L
               ),
               Size.constructor-impl((long)java.lang.Float.floatToRawIntBits(1080.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(400.0F) and 4294967295L),
               0.0F,
               null,
               null,
               androidx.compose.ui.graphics.BlendMode.Companion.getScreen-0nO6VwU(),
               56,
               null
            );
            if (level < 2) {
               val var47: Float = -28.0F;
               val var52: Long = Offset.constructor-impl(
                  (long)java.lang.Float.floatToRawIntBits(0.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(380.0F) and 4294967295L
               );
               val var59: DrawScope = `$this$leaks`;
               val var64: DrawContext = `$this$leaks`.getDrawContext();
               val var69: Long = var64.getSize-NH-jbRc();
               var64.getCanvas().save();

               try {
                  var64.getTransform().rotate-Uv8p0NA(var47, var52);
                  DrawScope.drawRect-AsUm42w$default(
                     var59,
                     androidx.compose.ui.graphics.Brush.Companion.verticalGradient-8A-3gB4$default(
                        Brush.Companion,
                        new Pair[]{
                           TuplesKt.to(0.0F, Color.box-impl(Color.copy-wmQWz5c$default((pal.get(3) as Color).unbox-impl(), 0.0F, 0.0F, 0.0F, 0.0F, 14, null))),
                           TuplesKt.to(
                              0.5F, Color.box-impl(Color.copy-wmQWz5c$default((pal.get(3) as Color).unbox-impl(), 0.42F * var39, 0.0F, 0.0F, 0.0F, 14, null))
                           ),
                           TuplesKt.to(1.0F, Color.box-impl(Color.copy-wmQWz5c$default((pal.get(3) as Color).unbox-impl(), 0.0F, 0.0F, 0.0F, 0.0F, 14, null)))
                        },
                        300.0F,
                        460.0F,
                        0,
                        8,
                        null
                     ),
                     Offset.constructor-impl(
                        (long)java.lang.Float.floatToRawIntBits(-300.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(300.0F) and 4294967295L
                     ),
                     Size.constructor-impl(
                        (long)java.lang.Float.floatToRawIntBits(1500.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(160.0F) and 4294967295L
                     ),
                     0.0F,
                     null,
                     null,
                     androidx.compose.ui.graphics.BlendMode.Companion.getScreen-0nO6VwU(),
                     56,
                     null
                  );
               } catch (var37: java.lang.Throwable) {
                  var64.getCanvas().restore();
                  var64.setSize-uvyYCjk(var69);
               }

               var64.getCanvas().restore();
               var64.setSize-uvyYCjk(var69);
            }
         }
      }
   }

   public fun DrawScope.streak(g: PosterGrade, strength: Float, level: Int) {
      if (!(strength <= 0.01F)) {
         val s: Float = RangesKt.coerceIn(strength, 0.0F, 1.0F);
         val tint: Long = this.streakTint-vNxB06k(g);
         val c: Long = STREAK_CORE;
         streak$stretched(`$this$streak`, STREAK_CORE, 1.0F, 0.05F, 820.0F, tint, 0.14F * s);
         streak$stretched(`$this$streak`, c, 1.0F, 0.016F, 760.0F, tint, 0.55F * s);
         streak$stretched(`$this$streak`, c, 1.0F, 0.007F, 620.0F, Color.Companion.getWhite-0d7_KjU(), 0.8F * s);
         streak$stretched(`$this$streak`, c, 0.028F, 1.0F, 190.0F, tint, 0.26F * s);
         DrawScope.drawCircle-V9BoPsw$default(
            `$this$streak`,
            androidx.compose.ui.graphics.Brush.Companion.radialGradient-P_Vx-Ks$default(
               Brush.Companion,
               new Pair[]{
                  TuplesKt.to(0.0F, Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7F * s, 0.0F, 0.0F, 0.0F, 14, null))),
                  TuplesKt.to(0.2F, Color.box-impl(Color.copy-wmQWz5c$default(tint, 0.3F * s, 0.0F, 0.0F, 0.0F, 14, null))),
                  TuplesKt.to(1.0F, Color.box-impl(Color.copy-wmQWz5c$default(tint, 0.0F, 0.0F, 0.0F, 0.0F, 14, null)))
               },
               c,
               80.0F,
               0,
               8,
               null
            ),
            80.0F,
            c,
            0.0F,
            null,
            null,
            androidx.compose.ui.graphics.BlendMode.Companion.getPlus-0nO6VwU(),
            56,
            null
         );
      }
   }

   internal fun visibleSparks(strength: Float, poses: List<CardPose>, level: Int): List<Triple<Float, Float, Float>> {
      if (strength <= 0.01F) {
         return CollectionsKt.emptyList();
      } else {
         val s: Float = RangesKt.coerceIn(strength, 0.0F, 1.0F);
         val limit: java.lang.Iterable = poses;
         val sp: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(poses, 10));

         for (Object item$iv$iv : $this$map$iv) {
            sp.add(PosterGeometry.INSTANCE.invert(PosterGeometry.cardMatrix$default(PosterGeometry.INSTANCE, inv as CardPose, 0.0F, 0.0F, 6, null)));
         }

         val inverses: java.util.List = sp as java.util.List;
         val var17: Float = s * 0.7F + 0.1F;
         val var18: ArrayList = new ArrayList();

         for (PosterLook.Spark spx : this.getSparks()) {
            if (!(spx.getOrder() > var17) && !(spx.getY() > 1700.0F) && (level < 1 || spx.getLarge() || !(spx.getOrder() > 0.6F))) {
               var var20: Boolean = true;

               for (float[] inv : inverses) {
                  if (var22 != null) {
                     val var23: Float = var22[6] * spx.getX() + var22[7] * spx.getY() + var22[8];
                     val var24: Float = (var22[0] * spx.getX() + var22[1] * spx.getY() + var22[2]) / var23;
                     val v: Float = (var22[3] * spx.getX() + var22[4] * spx.getY() + var22[5]) / var23;
                     if (Math.abs(var24) <= 232.0F && v > 66.0F && v < 345.0F) {
                        var20 = false;
                        break;
                     }
                  }
               }

               if (var20) {
                  var18.add(new Triple(spx.getX(), spx.getY(), spx.getSize()));
               }
            }
         }

         return var18;
      }
   }

   public fun DrawScope.sparkles(strength: Float, poses: List<CardPose>, level: Int) {
      val s: Float = RangesKt.coerceIn(strength, 0.0F, 1.0F);

      for (Triple var7 : this.visibleSparks$AuralysDesktop_app(strength, poses, level)) {
         val size: Float = (var7.component3() as java.lang.Number).floatValue();
         this.star(
            `$this$sparkles`, (var7.component1() as java.lang.Number).floatValue(), (var7.component2() as java.lang.Number).floatValue(), size, size > 18.0F, s
         );
      }
   }

   private fun DrawScope.star(cx: Float, cy: Float, size: Float, large: Boolean, s: Float) {
      DrawScope.drawCircle-V9BoPsw$default(
         `$this$star`,
         androidx.compose.ui.graphics.Brush.Companion.radialGradient-P_Vx-Ks$default(
            Brush.Companion,
            new Pair[]{
               TuplesKt.to(
                  0.0F, Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), if (large) 0.42F else 0.2F, 0.0F, 0.0F, 0.0F, 14, null))
               ),
               TuplesKt.to(0.4F, Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08F, 0.0F, 0.0F, 0.0F, 14, null))),
               TuplesKt.to(1.0F, Color.box-impl(Color.Companion.getTransparent-0d7_KjU()))
            },
            Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(cx) shl 32 or (long)java.lang.Float.floatToRawIntBits(cy) and 4294967295L),
            size * (if (large) 2.4F else 1.7F),
            0,
            8,
            null
         ),
         size * (if (large) 2.4F else 1.7F),
         Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(cx) shl 32 or (long)java.lang.Float.floatToRawIntBits(cy) and 4294967295L),
         0.0F,
         null,
         null,
         androidx.compose.ui.graphics.BlendMode.Companion.getPlus-0nO6VwU(),
         56,
         null
      );
      val `x$iv`: Path = SkiaBackedPath_skikoKt.Path();
      `x$iv`.moveTo(cx, cy - size);
      `x$iv`.quadraticTo(cx, cy, cx + size, cy);
      `x$iv`.quadraticTo(cx, cy, cx, cy + size);
      `x$iv`.quadraticTo(cx, cy, cx - size, cy);
      `x$iv`.quadraticTo(cx, cy, cx, cy - size);
      `x$iv`.close();
      DrawScope.drawPath-LG529CI$default(
         `$this$star`,
         `x$iv`,
         Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), if (large) 1.0F else 0.9F, 0.0F, 0.0F, 0.0F, 14, null),
         0.0F,
         null,
         null,
         0,
         60,
         null
      );
      if (large) {
         DrawScope.drawLine-NGM6Ib0$default(
            `$this$star`,
            Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.55F * s, 0.0F, 0.0F, 0.0F, 14, null),
            Offset.constructor-impl(
               (long)java.lang.Float.floatToRawIntBits(cx - size * 2.8F) shl 32 or (long)java.lang.Float.floatToRawIntBits(cy) and 4294967295L
            ),
            Offset.constructor-impl(
               (long)java.lang.Float.floatToRawIntBits(cx + size * 2.8F) shl 32 or (long)java.lang.Float.floatToRawIntBits(cy) and 4294967295L
            ),
            1.6F,
            0,
            null,
            0.0F,
            null,
            androidx.compose.ui.graphics.BlendMode.Companion.getPlus-0nO6VwU(),
            240,
            null
         );
         DrawScope.drawLine-NGM6Ib0$default(
            `$this$star`,
            Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.4F * s, 0.0F, 0.0F, 0.0F, 14, null),
            Offset.constructor-impl(
               (long)java.lang.Float.floatToRawIntBits(cx) shl 32 or (long)java.lang.Float.floatToRawIntBits(cy - size * 2.2F) and 4294967295L
            ),
            Offset.constructor-impl(
               (long)java.lang.Float.floatToRawIntBits(cx) shl 32 or (long)java.lang.Float.floatToRawIntBits(cy + size * 2.2F) and 4294967295L
            ),
            1.4F,
            0,
            null,
            0.0F,
            null,
            androidx.compose.ui.graphics.BlendMode.Companion.getPlus-0nO6VwU(),
            240,
            null
         );
      }
   }

   public fun bloom(sk: Canvas, scene: Image, w: Int, h: Int, amount: Float, level: Int, pre: ColorFilter?) {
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
      // 000: aload 1
      // 001: ldc "sk"
      // 003: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullParameter (Ljava/lang/Object;Ljava/lang/String;)V
      // 006: aload 2
      // 007: ldc_w "scene"
      // 00a: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullParameter (Ljava/lang/Object;Ljava/lang/String;)V
      // 00d: fload 5
      // 00f: ldc 0.01
      // 011: fcmpg
      // 012: ifgt 016
      // 015: return
      // 016: iload 6
      // 018: bipush 1
      // 019: if_icmplt 021
      // 01c: bipush 6
      // 01e: goto 022
      // 021: bipush 4
      // 022: istore 8
      // 024: bipush 8
      // 026: iload 3
      // 027: iload 8
      // 029: idiv
      // 02a: invokestatic java/lang/Math.max (II)I
      // 02d: istore 9
      // 02f: bipush 8
      // 031: iload 4
      // 033: iload 8
      // 035: idiv
      // 036: invokestatic java/lang/Math.max (II)I
      // 039: istore 10
      // 03b: getstatic org/jetbrains/skia/ImageInfo.Companion Lorg/jetbrains/skia/ImageInfo$Companion;
      // 03e: iload 9
      // 040: iload 10
      // 042: invokevirtual org/jetbrains/skia/ImageInfo$Companion.makeN32Premul (II)Lorg/jetbrains/skia/ImageInfo;
      // 045: astore 11
      // 047: getstatic org/jetbrains/skia/Surface.Companion Lorg/jetbrains/skia/Surface$Companion;
      // 04a: aload 11
      // 04c: invokevirtual org/jetbrains/skia/Surface$Companion.makeRaster (Lorg/jetbrains/skia/ImageInfo;)Lorg/jetbrains/skia/Surface;
      // 04f: astore 12
      // 051: getstatic org/jetbrains/skia/ColorFilter.Companion Lorg/jetbrains/skia/ColorFilter$Companion;
      // 054: bipush 20
      // 056: newarray 6
      // 058: astore 14
      // 05a: aload 14
      // 05c: bipush 0
      // 05d: ldc_w 2.6
      // 060: fastore
      // 061: aload 14
      // 063: bipush 1
      // 064: fconst_0
      // 065: fastore
      // 066: aload 14
      // 068: bipush 2
      // 069: fconst_0
      // 06a: fastore
      // 06b: aload 14
      // 06d: bipush 3
      // 06e: fconst_0
      // 06f: fastore
      // 070: aload 14
      // 072: bipush 4
      // 073: ldc_w -1.95
      // 076: fastore
      // 077: aload 14
      // 079: bipush 5
      // 07a: fconst_0
      // 07b: fastore
      // 07c: aload 14
      // 07e: bipush 6
      // 080: ldc_w 2.6
      // 083: fastore
      // 084: aload 14
      // 086: bipush 7
      // 088: fconst_0
      // 089: fastore
      // 08a: aload 14
      // 08c: bipush 8
      // 08e: fconst_0
      // 08f: fastore
      // 090: aload 14
      // 092: bipush 9
      // 094: ldc_w -1.95
      // 097: fastore
      // 098: aload 14
      // 09a: bipush 10
      // 09c: fconst_0
      // 09d: fastore
      // 09e: aload 14
      // 0a0: bipush 11
      // 0a2: fconst_0
      // 0a3: fastore
      // 0a4: aload 14
      // 0a6: bipush 12
      // 0a8: ldc_w 2.6
      // 0ab: fastore
      // 0ac: aload 14
      // 0ae: bipush 13
      // 0b0: fconst_0
      // 0b1: fastore
      // 0b2: aload 14
      // 0b4: bipush 14
      // 0b6: ldc_w -1.95
      // 0b9: fastore
      // 0ba: aload 14
      // 0bc: bipush 15
      // 0be: fconst_0
      // 0bf: fastore
      // 0c0: aload 14
      // 0c2: bipush 16
      // 0c4: fconst_0
      // 0c5: fastore
      // 0c6: aload 14
      // 0c8: bipush 17
      // 0ca: fconst_0
      // 0cb: fastore
      // 0cc: aload 14
      // 0ce: bipush 18
      // 0d0: fconst_1
      // 0d1: fastore
      // 0d2: aload 14
      // 0d4: bipush 19
      // 0d6: fconst_0
      // 0d7: fastore
      // 0d8: aload 14
      // 0da: invokestatic org/jetbrains/skia/ColorMatrix.constructor-impl ([F)[F
      // 0dd: invokevirtual org/jetbrains/skia/ColorFilter$Companion.makeMatrix-4761tnY ([F)Lorg/jetbrains/skia/ColorFilter;
      // 0e0: astore 13
      // 0e2: new org/jetbrains/skia/Paint
      // 0e5: dup
      // 0e6: invokespecial org/jetbrains/skia/Paint.<init> ()V
      // 0e9: checkcast java/lang/AutoCloseable
      // 0ec: astore 14
      // 0ee: aconst_null
      // 0ef: astore 15
      // 0f1: nop
      // 0f2: aload 14
      // 0f4: checkcast org/jetbrains/skia/Paint
      // 0f7: astore 16
      // 0f9: bipush 0
      // 0fa: istore 17
      // 0fc: aload 16
      // 0fe: aload 7
      // 100: ifnull 110
      // 103: getstatic org/jetbrains/skia/ColorFilter.Companion Lorg/jetbrains/skia/ColorFilter$Companion;
      // 106: aload 13
      // 108: aload 7
      // 10a: invokevirtual org/jetbrains/skia/ColorFilter$Companion.makeComposed (Lorg/jetbrains/skia/ColorFilter;Lorg/jetbrains/skia/ColorFilter;)Lorg/jetbrains/skia/ColorFilter;
      // 10d: goto 112
      // 110: aload 13
      // 112: invokevirtual org/jetbrains/skia/Paint.setColorFilter (Lorg/jetbrains/skia/ColorFilter;)V
      // 115: aload 12
      // 117: invokevirtual org/jetbrains/skia/Surface.getCanvas ()Lorg/jetbrains/skia/Canvas;
      // 11a: aload 2
      // 11b: getstatic org/jetbrains/skia/Rect.Companion Lorg/jetbrains/skia/Rect$Companion;
      // 11e: iload 3
      // 11f: i2f
      // 120: iload 4
      // 122: i2f
      // 123: invokevirtual org/jetbrains/skia/Rect$Companion.makeWH (FF)Lorg/jetbrains/skia/Rect;
      // 126: getstatic org/jetbrains/skia/Rect.Companion Lorg/jetbrains/skia/Rect$Companion;
      // 129: iload 9
      // 12b: i2f
      // 12c: iload 10
      // 12e: i2f
      // 12f: invokevirtual org/jetbrains/skia/Rect$Companion.makeWH (FF)Lorg/jetbrains/skia/Rect;
      // 132: new org/jetbrains/skia/FilterMipmap
      // 135: dup
      // 136: getstatic org/jetbrains/skia/FilterMode.LINEAR Lorg/jetbrains/skia/FilterMode;
      // 139: getstatic org/jetbrains/skia/MipmapMode.LINEAR Lorg/jetbrains/skia/MipmapMode;
      // 13c: invokespecial org/jetbrains/skia/FilterMipmap.<init> (Lorg/jetbrains/skia/FilterMode;Lorg/jetbrains/skia/MipmapMode;)V
      // 13f: checkcast org/jetbrains/skia/SamplingMode
      // 142: aload 16
      // 144: bipush 1
      // 145: invokevirtual org/jetbrains/skia/Canvas.drawImageRect (Lorg/jetbrains/skia/Image;Lorg/jetbrains/skia/Rect;Lorg/jetbrains/skia/Rect;Lorg/jetbrains/skia/SamplingMode;Lorg/jetbrains/skia/Paint;Z)Lorg/jetbrains/skia/Canvas;
      // 148: astore 16
      // 14a: aload 14
      // 14c: aload 15
      // 14e: invokestatic kotlin/jdk7/AutoCloseableKt.closeFinally (Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
      // 151: goto 169
      // 154: astore 17
      // 156: aload 17
      // 158: astore 15
      // 15a: aload 17
      // 15c: athrow
      // 15d: astore 17
      // 15f: aload 14
      // 161: aload 15
      // 163: invokestatic kotlin/jdk7/AutoCloseableKt.closeFinally (Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
      // 166: aload 17
      // 168: athrow
      // 169: aload 12
      // 16b: invokevirtual org/jetbrains/skia/Surface.makeImageSnapshot ()Lorg/jetbrains/skia/Image;
      // 16e: astore 14
      // 170: aload 12
      // 172: invokevirtual org/jetbrains/skia/Surface.close ()V
      // 175: iload 6
      // 177: bipush 1
      // 178: if_icmplt 181
      // 17b: ldc_w 0.5
      // 17e: goto 182
      // 181: fconst_1
      // 182: fstore 15
      // 184: getstatic org/jetbrains/skia/Rect.Companion Lorg/jetbrains/skia/Rect$Companion;
      // 187: iload 3
      // 188: i2f
      // 189: iload 4
      // 18b: i2f
      // 18c: invokevirtual org/jetbrains/skia/Rect$Companion.makeWH (FF)Lorg/jetbrains/skia/Rect;
      // 18f: astore 16
      // 191: getstatic org/jetbrains/skia/Rect.Companion Lorg/jetbrains/skia/Rect$Companion;
      // 194: iload 9
      // 196: i2f
      // 197: iload 10
      // 199: i2f
      // 19a: invokevirtual org/jetbrains/skia/Rect$Companion.makeWH (FF)Lorg/jetbrains/skia/Rect;
      // 19d: astore 17
      // 19f: bipush 2
      // 1a0: anewarray 394
      // 1a3: astore 19
      // 1a5: aload 19
      // 1a7: bipush 0
      // 1a8: ldc_w 4.0
      // 1ab: fload 15
      // 1ad: fmul
      // 1ae: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1b1: ldc_w 0.3
      // 1b4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1b7: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
      // 1ba: aastore
      // 1bb: aload 19
      // 1bd: bipush 1
      // 1be: ldc_w 11.0
      // 1c1: fload 15
      // 1c3: fmul
      // 1c4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1c7: ldc_w 0.42
      // 1ca: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1cd: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
      // 1d0: aastore
      // 1d1: aload 19
      // 1d3: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
      // 1d6: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1db: astore 18
      // 1dd: aload 18
      // 1df: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1e4: ifeq 2fb
      // 1e7: aload 18
      // 1e9: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1ee: checkcast kotlin/Pair
      // 1f1: astore 19
      // 1f3: aload 19
      // 1f5: invokevirtual kotlin/Pair.component1 ()Ljava/lang/Object;
      // 1f8: checkcast java/lang/Number
      // 1fb: invokevirtual java/lang/Number.floatValue ()F
      // 1fe: fstore 20
      // 200: aload 19
      // 202: invokevirtual kotlin/Pair.component2 ()Ljava/lang/Object;
      // 205: checkcast java/lang/Number
      // 208: invokevirtual java/lang/Number.floatValue ()F
      // 20b: fstore 21
      // 20d: getstatic org/jetbrains/skia/Surface.Companion Lorg/jetbrains/skia/Surface$Companion;
      // 210: aload 11
      // 212: invokevirtual org/jetbrains/skia/Surface$Companion.makeRaster (Lorg/jetbrains/skia/ImageInfo;)Lorg/jetbrains/skia/Surface;
      // 215: astore 22
      // 217: new org/jetbrains/skia/Paint
      // 21a: dup
      // 21b: invokespecial org/jetbrains/skia/Paint.<init> ()V
      // 21e: checkcast java/lang/AutoCloseable
      // 221: astore 23
      // 223: aconst_null
      // 224: astore 24
      // 226: nop
      // 227: aload 23
      // 229: checkcast org/jetbrains/skia/Paint
      // 22c: astore 25
      // 22e: bipush 0
      // 22f: istore 26
      // 231: aload 25
      // 233: getstatic org/jetbrains/skia/ImageFilter.Companion Lorg/jetbrains/skia/ImageFilter$Companion;
      // 236: fload 20
      // 238: fload 20
      // 23a: getstatic org/jetbrains/skia/FilterTileMode.CLAMP Lorg/jetbrains/skia/FilterTileMode;
      // 23d: aconst_null
      // 23e: aconst_null
      // 23f: bipush 24
      // 241: aconst_null
      // 242: invokestatic org/jetbrains/skia/ImageFilter$Companion.makeBlur$default (Lorg/jetbrains/skia/ImageFilter$Companion;FFLorg/jetbrains/skia/FilterTileMode;Lorg/jetbrains/skia/ImageFilter;Lorg/jetbrains/skia/IRect;ILjava/lang/Object;)Lorg/jetbrains/skia/ImageFilter;
      // 245: invokevirtual org/jetbrains/skia/Paint.setImageFilter (Lorg/jetbrains/skia/ImageFilter;)V
      // 248: aload 22
      // 24a: invokevirtual org/jetbrains/skia/Surface.getCanvas ()Lorg/jetbrains/skia/Canvas;
      // 24d: aload 14
      // 24f: fconst_0
      // 250: fconst_0
      // 251: aload 25
      // 253: invokevirtual org/jetbrains/skia/Canvas.drawImage (Lorg/jetbrains/skia/Image;FFLorg/jetbrains/skia/Paint;)Lorg/jetbrains/skia/Canvas;
      // 256: astore 25
      // 258: aload 23
      // 25a: aload 24
      // 25c: invokestatic kotlin/jdk7/AutoCloseableKt.closeFinally (Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
      // 25f: goto 277
      // 262: astore 26
      // 264: aload 26
      // 266: astore 24
      // 268: aload 26
      // 26a: athrow
      // 26b: astore 26
      // 26d: aload 23
      // 26f: aload 24
      // 271: invokestatic kotlin/jdk7/AutoCloseableKt.closeFinally (Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
      // 274: aload 26
      // 276: athrow
      // 277: aload 22
      // 279: invokevirtual org/jetbrains/skia/Surface.makeImageSnapshot ()Lorg/jetbrains/skia/Image;
      // 27c: astore 23
      // 27e: aload 22
      // 280: invokevirtual org/jetbrains/skia/Surface.close ()V
      // 283: new org/jetbrains/skia/Paint
      // 286: dup
      // 287: invokespecial org/jetbrains/skia/Paint.<init> ()V
      // 28a: checkcast java/lang/AutoCloseable
      // 28d: astore 24
      // 28f: aconst_null
      // 290: astore 25
      // 292: nop
      // 293: aload 24
      // 295: checkcast org/jetbrains/skia/Paint
      // 298: astore 26
      // 29a: bipush 0
      // 29b: istore 27
      // 29d: aload 26
      // 29f: getstatic org/jetbrains/skia/BlendMode.SCREEN Lorg/jetbrains/skia/BlendMode;
      // 2a2: invokevirtual org/jetbrains/skia/Paint.setBlendMode (Lorg/jetbrains/skia/BlendMode;)V
      // 2a5: aload 26
      // 2a7: fload 5
      // 2a9: fload 21
      // 2ab: fmul
      // 2ac: fconst_0
      // 2ad: fconst_1
      // 2ae: invokestatic kotlin/ranges/RangesKt.coerceIn (FFF)F
      // 2b1: invokevirtual org/jetbrains/skia/Paint.setAlphaf (F)Lorg/jetbrains/skia/Paint;
      // 2b4: pop
      // 2b5: aload 1
      // 2b6: aload 23
      // 2b8: aload 17
      // 2ba: aload 16
      // 2bc: new org/jetbrains/skia/FilterMipmap
      // 2bf: dup
      // 2c0: getstatic org/jetbrains/skia/FilterMode.LINEAR Lorg/jetbrains/skia/FilterMode;
      // 2c3: getstatic org/jetbrains/skia/MipmapMode.NONE Lorg/jetbrains/skia/MipmapMode;
      // 2c6: invokespecial org/jetbrains/skia/FilterMipmap.<init> (Lorg/jetbrains/skia/FilterMode;Lorg/jetbrains/skia/MipmapMode;)V
      // 2c9: checkcast org/jetbrains/skia/SamplingMode
      // 2cc: aload 26
      // 2ce: bipush 1
      // 2cf: invokevirtual org/jetbrains/skia/Canvas.drawImageRect (Lorg/jetbrains/skia/Image;Lorg/jetbrains/skia/Rect;Lorg/jetbrains/skia/Rect;Lorg/jetbrains/skia/SamplingMode;Lorg/jetbrains/skia/Paint;Z)Lorg/jetbrains/skia/Canvas;
      // 2d2: astore 26
      // 2d4: aload 24
      // 2d6: aload 25
      // 2d8: invokestatic kotlin/jdk7/AutoCloseableKt.closeFinally (Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
      // 2db: goto 2f3
      // 2de: astore 27
      // 2e0: aload 27
      // 2e2: astore 25
      // 2e4: aload 27
      // 2e6: athrow
      // 2e7: astore 27
      // 2e9: aload 24
      // 2eb: aload 25
      // 2ed: invokestatic kotlin/jdk7/AutoCloseableKt.closeFinally (Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
      // 2f0: aload 27
      // 2f2: athrow
      // 2f3: aload 23
      // 2f5: invokevirtual org/jetbrains/skia/Image.close ()V
      // 2f8: goto 1dd
      // 2fb: aload 14
      // 2fd: invokevirtual org/jetbrains/skia/Image.close ()V
      // 300: return
   }

   public fun grain(sk: Canvas, w: Int, h: Int, amount: Float) {
      if (!(amount <= 0.01F)) {
         label34: {
            val var5: AutoCloseable = (new Paint()) as AutoCloseable;
            var var6: java.lang.Throwable = null;

            try {
               try {
                  val p: Paint = var5 as Paint;
                  (var5 as Paint)
                     .setShader(org.jetbrains.skia.Shader.Companion.makeFractalNoise$default(Shader.Companion, 0.9F, 0.9F, 2, 7.0F, null, 16, null));
                  p.setColorFilter(
                     ColorFilter.Companion
                        .makeMatrix-4761tnY(
                           ColorMatrix.constructor-impl(
                              new float[]{
                                 0.33333334F,
                                 0.33333334F,
                                 0.33333334F,
                                 0.0F,
                                 0.0F,
                                 0.33333334F,
                                 0.33333334F,
                                 0.33333334F,
                                 0.0F,
                                 0.0F,
                                 0.33333334F,
                                 0.33333334F,
                                 0.33333334F,
                                 0.0F,
                                 0.0F,
                                 0.0F,
                                 0.0F,
                                 0.0F,
                                 0.0F,
                                 1.0F
                              }
                           )
                        )
                  );
                  p.setBlendMode(BlendMode.SOFT_LIGHT);
                  p.setAlphaf(RangesKt.coerceIn(amount * 0.7F, 0.0F, 1.0F));
                  val var15: Canvas = sk.drawRect(Rect.Companion.makeWH((float)w, (float)h), p);
               } catch (var11: java.lang.Throwable) {
                  var6 = var11;
                  throw var11;
               }
            } catch (var12: java.lang.Throwable) {
               AutoCloseableKt.closeFinally(var5, var6);
            }

            AutoCloseableKt.closeFinally(var5, null);
         }
      }
   }

   @JvmStatic
   fun `grade$row`(`$contrast`: Float, gain: Float, rs: Float, gs: Float, bs: Float, lift: Float): FloatArray {
      return new float[]{gain * `$contrast` * rs, gain * `$contrast` * gs, gain * `$contrast` * bs, 0.0F, gain * 0.5F * (1.0F - `$contrast`) + lift};
   }

   @JvmStatic
   fun `leaks$burst`(`$this_leaks`: DrawScope, s: Float, x: Float, y: Float, r: Float, c: Long, a: Float) {
      DrawScope.drawCircle-V9BoPsw$default(
         `$this_leaks`,
         androidx.compose.ui.graphics.Brush.Companion.radialGradient-P_Vx-Ks$default(
            Brush.Companion,
            new Pair[]{
               TuplesKt.to(0.0F, Color.box-impl(Color.copy-wmQWz5c$default(c, RangesKt.coerceAtMost(a * s, 1.0F), 0.0F, 0.0F, 0.0F, 14, null))),
               TuplesKt.to(0.45F, Color.box-impl(Color.copy-wmQWz5c$default(c, RangesKt.coerceAtMost(a * s * 0.45F, 1.0F), 0.0F, 0.0F, 0.0F, 14, null))),
               TuplesKt.to(1.0F, Color.box-impl(Color.copy-wmQWz5c$default(c, 0.0F, 0.0F, 0.0F, 0.0F, 14, null)))
            },
            Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(x) shl 32 or (long)java.lang.Float.floatToRawIntBits(y) and 4294967295L),
            r,
            0,
            8,
            null
         ),
         r,
         Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(x) shl 32 or (long)java.lang.Float.floatToRawIntBits(y) and 4294967295L),
         0.0F,
         null,
         null,
         androidx.compose.ui.graphics.BlendMode.Companion.getScreen-0nO6VwU(),
         56,
         null
      );
   }

   @JvmStatic
   fun `streak$stretched`(`$this_streak`: DrawScope, c: Long, sx: Float, sy: Float, r: Float, color: Long, a: Float) {
      label15: {
         val `$this$withTransform$iv`: DrawScope = `$this_streak`;
         val `$this$withTransform_u24lambda_u240$iv`: DrawContext = `$this_streak`.getDrawContext();
         val `previousSize$iv`: Long = `$this$withTransform_u24lambda_u240$iv`.getSize-NH-jbRc();
         `$this$withTransform_u24lambda_u240$iv`.getCanvas().save();

         try {
            val `$this$streak_u24stretched_u24lambda_u241`: DrawTransform = `$this$withTransform_u24lambda_u240$iv`.getTransform();
            `$this$streak_u24stretched_u24lambda_u241`.rotate-Uv8p0NA(-9.0F, c);
            `$this$streak_u24stretched_u24lambda_u241`.scale-0AR0LA0(sx, sy, c);
            DrawScope.drawCircle-V9BoPsw$default(
               `$this$withTransform$iv`,
               androidx.compose.ui.graphics.Brush.Companion.radialGradient-P_Vx-Ks$default(
                  Brush.Companion,
                  new Pair[]{
                     TuplesKt.to(0.0F, Color.box-impl(Color.copy-wmQWz5c$default(color, a, 0.0F, 0.0F, 0.0F, 14, null))),
                     TuplesKt.to(0.35F, Color.box-impl(Color.copy-wmQWz5c$default(color, a * 0.5F, 0.0F, 0.0F, 0.0F, 14, null))),
                     TuplesKt.to(1.0F, Color.box-impl(Color.copy-wmQWz5c$default(color, 0.0F, 0.0F, 0.0F, 0.0F, 14, null)))
                  },
                  c,
                  r,
                  0,
                  8,
                  null
               ),
               r,
               c,
               0.0F,
               null,
               null,
               androidx.compose.ui.graphics.BlendMode.Companion.getPlus-0nO6VwU(),
               56,
               null
            );
         } catch (var19: java.lang.Throwable) {
            `$this$withTransform_u24lambda_u240$iv`.getCanvas().restore();
            `$this$withTransform_u24lambda_u240$iv`.setSize-uvyYCjk(`previousSize$iv`);
         }

         `$this$withTransform_u24lambda_u240$iv`.getCanvas().restore();
         `$this$withTransform_u24lambda_u240$iv`.setSize-uvyYCjk(`previousSize$iv`);
      }
   }

   @JvmStatic
   fun `sparks_delegate$lambda$0$next`(seed: LongRef): Float {
      seed.element = seed.element * 6364136223846793005L + 1442695040888963407L;
      return (float)(seed.element ushr 40 and 16777215L) / 1.6777216E7F;
   }

   @JvmStatic
   fun `sparks_delegate$lambda$0`(): java.util.List {
      val seed: LongRef = new LongRef();
      seed.element = 20903L;
      val cells: ArrayList = new ArrayList();

      for (int gy = 0; gy < 7; gy++) {
         for (int gx = 0; gx < 5; gx++) {
            cells.add(TuplesKt.to(`$this$mapIndexed$iv`, order));
         }
      }

      var var22: java.lang.Iterable = cells;
      var `destination$iv$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(cells, 10));

      for (Object item$iv$iv : $this$map$iv) {
         `destination$iv$iv`.add(TuplesKt.to(`item$iv$iv` as Pair, sparks_delegate$lambda$0$next(seed)));
      }

      val var21: java.util.List = CollectionsKt.sortedWith(`destination$iv$iv` as java.util.List, new PosterLook$sparks_delegate$lambda$0$$inlined$sortedBy$1());
      var22 = var21;
      `destination$iv$iv` = new ArrayList(CollectionsKt.collectionSizeOrDefault(var21, 10));
      var var29: Int = 0;

      for (Object item$iv$iv : $this$map$iv) {
         val var32: Int = var29++;
         if (var32 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         val cell: Pair = (var31 as Pair).component1() as Pair;
         val o: Float = ((var31 as Pair).component2() as java.lang.Number).floatValue();
         `destination$iv$iv`.add(
            new PosterLook.Spark(
               ((cell.getFirst() as java.lang.Number).floatValue() + 0.15F + sparks_delegate$lambda$0$next(seed) * 0.7F) / 5.0F * (float)1080,
               ((cell.getSecond() as java.lang.Number).floatValue() + 0.15F + sparks_delegate$lambda$0$next(seed) * 0.7F) / 7.0F * (float)1920,
               if (var32 < 5) 20.0F + sparks_delegate$lambda$0$next(seed) * 18.0F else 6.0F + sparks_delegate$lambda$0$next(seed) * 7.0F,
               (float)var32 / (float)var21.size(),
               var32 < 5
            )
         );
      }

      return `destination$iv$iv` as java.util.List;
   }

   private class Spark(x: Float, y: Float, size: Float, order: Float, large: Boolean) {
      public final val x: Float
      public final val y: Float
      public final val size: Float
      public final val order: Float
      public final val large: Boolean

      init {
         this.x = x;
         this.y = y;
         this.size = size;
         this.order = order;
         this.large = large;
      }
   }
}
