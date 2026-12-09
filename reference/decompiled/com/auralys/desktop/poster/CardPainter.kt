package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.RoundRectKt
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.ClipOp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorKt
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.SkiaBackedCanvas_skikoKt
import androidx.compose.ui.graphics.SkiaBackedPath_skikoKt
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawContext
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.DrawStyle
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.TextUnitKt
import com.auralys.desktop.SkinKt
import kotlin.jdk7.AutoCloseableKt
import kotlin.jvm.internal.SourceDebugExtension
import org.jetbrains.skia.Canvas
import org.jetbrains.skia.FilterBlurMode
import org.jetbrains.skia.FilterTileMode
import org.jetbrains.skia.ImageFilter
import org.jetbrains.skia.MaskFilter
import org.jetbrains.skia.Matrix33
import org.jetbrains.skia.Paint
import org.jetbrains.skia.PaintMode
import org.jetbrains.skia.PathBuilder
import org.jetbrains.skia.RRect
import org.jetbrains.skia.Rect
import org.jetbrains.skia.ImageFilter.Companion

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nPosterCardPaint.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PosterCardPaint.kt\ncom/auralys/desktop/poster/CardPainter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 7 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 8 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 9 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 10 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,600:1\n1#2:601\n233#3:602\n233#3:603\n221#3,5:614\n249#3,9:619\n259#3,4:691\n221#3,5:739\n249#3,9:744\n259#3,4:773\n30#4:604\n30#4:630\n30#4:638\n30#4:642\n30#4:650\n30#4:655\n30#4:659\n30#4:663\n30#4:671\n30#4:675\n30#4:679\n30#4:695\n30#4:699\n30#4:703\n30#4:715\n30#4:719\n30#4:723\n30#4:761\n30#4:765\n30#4:777\n30#4:783\n30#4:787\n30#4:791\n30#4:795\n30#4:799\n30#4:803\n30#4:807\n30#4:811\n30#4:817\n30#4:821\n30#4:825\n30#4:829\n30#4:835\n30#4:841\n30#4:847\n30#4:853\n30#4:857\n53#5,3:605\n53#5,3:611\n80#5:629\n53#5,3:631\n53#5,3:635\n53#5,3:639\n53#5,3:643\n53#5,3:647\n53#5,3:651\n53#5,3:656\n53#5,3:660\n53#5,3:664\n53#5,3:668\n53#5,3:672\n53#5,3:676\n53#5,3:680\n53#5,3:684\n53#5,3:688\n53#5,3:696\n53#5,3:700\n53#5,3:704\n53#5,3:708\n53#5,3:712\n53#5,3:716\n53#5,3:720\n53#5,3:724\n53#5,3:728\n53#5,3:732\n53#5,3:736\n80#5:754\n80#5:756\n80#5:758\n80#5:760\n53#5,3:762\n53#5,3:766\n53#5,3:770\n53#5,3:778\n53#5,3:784\n53#5,3:788\n53#5,3:792\n53#5,3:796\n53#5,3:800\n53#5,3:804\n53#5,3:808\n53#5,3:812\n85#5:816\n53#5,3:818\n53#5,3:822\n53#5,3:826\n53#5,3:830\n53#5,3:836\n53#5,3:842\n53#5,3:848\n53#5,3:854\n53#5,3:858\n33#6:608\n33#6:634\n33#6:646\n33#6:654\n33#6:667\n33#6:683\n33#6:707\n33#6:727\n33#6:769\n33#6:781\n33#6:833\n33#6:839\n33#6:845\n33#6:851\n33#7:609\n33#7:610\n33#7:687\n33#7:711\n33#7:731\n33#7:735\n33#7:782\n33#7:834\n33#7:840\n33#7:846\n33#7:852\n30#8:628\n30#8:755\n30#8:759\n32#9:753\n32#9:757\n54#10:815\n*S KotlinDebug\n*F\n+ 1 PosterCardPaint.kt\ncom/auralys/desktop/poster/CardPainter\n*L\n137#1:602\n269#1:603\n323#1:614,5\n323#1:619,9\n323#1:691,4\n444#1:739,5\n444#1:744,9\n444#1:773,4\n271#1:604\n337#1:630\n343#1:638\n344#1:642\n350#1:650\n375#1:655\n376#1:659\n378#1:663\n387#1:671\n388#1:675\n390#1:679\n402#1:695\n403#1:699\n405#1:703\n421#1:715\n422#1:719\n424#1:723\n457#1:761\n458#1:765\n464#1:777\n469#1:783\n472#1:787\n474#1:791\n481#1:795\n482#1:799\n483#1:803\n484#1:807\n489#1:811\n490#1:817\n505#1:821\n506#1:825\n551#1:829\n552#1:835\n583#1:841\n584#1:847\n586#1:853\n587#1:857\n271#1:605,3\n313#1:611,3\n330#1:629\n337#1:631,3\n338#1:635,3\n343#1:639,3\n344#1:643,3\n345#1:647,3\n350#1:651,3\n375#1:656,3\n376#1:660,3\n378#1:664,3\n379#1:668,3\n387#1:672,3\n388#1:676,3\n390#1:680,3\n391#1:684,3\n392#1:688,3\n402#1:696,3\n403#1:700,3\n405#1:704,3\n406#1:708,3\n407#1:712,3\n421#1:716,3\n422#1:720,3\n424#1:724,3\n425#1:728,3\n426#1:732,3\n440#1:736,3\n449#1:754\n450#1:756\n451#1:758\n452#1:760\n457#1:762,3\n458#1:766,3\n459#1:770,3\n464#1:778,3\n469#1:784,3\n472#1:788,3\n474#1:792,3\n481#1:796,3\n482#1:800,3\n483#1:804,3\n484#1:808,3\n489#1:812,3\n490#1:816\n490#1:818,3\n505#1:822,3\n506#1:826,3\n551#1:830,3\n552#1:836,3\n583#1:842,3\n584#1:848,3\n586#1:854,3\n587#1:858,3\n271#1:608\n338#1:634\n345#1:646\n350#1:654\n379#1:667\n391#1:683\n406#1:707\n425#1:727\n459#1:769\n464#1:781\n551#1:833\n552#1:839\n583#1:845\n584#1:851\n271#1:609\n313#1:610\n392#1:687\n407#1:711\n426#1:731\n440#1:735\n464#1:782\n551#1:834\n552#1:840\n583#1:846\n584#1:852\n330#1:628\n450#1:755\n452#1:759\n449#1:753\n451#1:757\n490#1:815\n*E\n"])
internal class CardPainter(measurer: TextMeasurer) : AutoCloseable {
   private final val measurer: TextMeasurer
   private final val titleStyle: TextStyle
   private final val artistStyle: TextStyle
   private final val deviceStyle: TextStyle
   private final val clockStyle: TextStyle
   private final val coverShadow: Paint
   private final val rimGlowPaint: Paint
   private final val rimGlowLite: Paint

   init {
      this.measurer = measurer;
      this.titleStyle = new TextStyle(
         0L,
         TextUnitKt.getSp(34),
         FontWeight.Companion.getBold(),
         null,
         null,
         SkinKt.getJakarta(),
         null,
         TextUnitKt.getSp(-0.3),
         null,
         null,
         null,
         0L,
         null,
         null,
         null,
         0,
         0,
         TextUnitKt.getSp(40),
         null,
         null,
         null,
         0,
         0,
         null,
         16645977,
         null
      );
      this.artistStyle = new TextStyle(
         0L,
         TextUnitKt.getSp(24),
         FontWeight.Companion.getMedium(),
         null,
         null,
         SkinKt.getJakarta(),
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         null,
         null,
         0,
         0,
         TextUnitKt.getSp(30),
         null,
         null,
         null,
         0,
         0,
         null,
         16646105,
         null
      );
      this.deviceStyle = new TextStyle(
         0L,
         TextUnitKt.getSp(16),
         FontWeight.Companion.getSemiBold(),
         null,
         null,
         SkinKt.getJakarta(),
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         null,
         null,
         0,
         0,
         TextUnitKt.getSp(20),
         null,
         null,
         null,
         0,
         0,
         null,
         16646105,
         null
      );
      this.clockStyle = new TextStyle(
         0L,
         TextUnitKt.getSp(18),
         FontWeight.Companion.getMedium(),
         null,
         null,
         SkinKt.getJakarta(),
         "tnum",
         0L,
         null,
         null,
         null,
         0L,
         null,
         null,
         null,
         0,
         0,
         TextUnitKt.getSp(22),
         null,
         null,
         null,
         0,
         0,
         null,
         16646041,
         null
      );
      this.coverShadow = this.blurPaint(11.0F);
      this.rimGlowPaint = this.rimPaint(18.0F);
      this.rimGlowLite = this.rimPaint(8.0F);
   }

   private fun blurPaint(sigma: Float): Paint {
      val var2: Paint = new Paint();
      var2.setMaskFilter(MaskFilter.Companion.makeBlur(FilterBlurMode.NORMAL, sigma, true));
      return var2;
   }

   private fun rimPaint(sigma: Float): Paint {
      val var2: Paint = new Paint();
      var2.setMode(PaintMode.STROKE);
      var2.setStrokeWidth(14.0F);
      var2.setMaskFilter(MaskFilter.Companion.makeBlur(FilterBlurMode.NORMAL, sigma, true));
      return var2;
   }

   private fun DrawScope.blurRRect(paint: Paint, color: Color, l: Float, t: Float, r: Float, b: Float, rad: Float) {
      paint.setColor(ColorKt.toArgb-8_81llA(color));
      SkiaBackedCanvas_skikoKt.getSkiaCanvas(`$this$blurRRect_u2dT042LqI`.getDrawContext().getCanvas())
         .drawRRect(RRect.Companion.makeLTRB(l, t, r, b, rad), paint);
   }

   private fun lightX(st: CardStyle): Float {
      return (float)(-Math.cos(Math.toRadians((double)st.getShadowAngle())));
   }

   private fun lightY(st: CardStyle): Float {
      return (float)(-Math.sin(Math.toRadians((double)st.getShadowAngle())));
   }

   private fun lightInCard(st: CardStyle, rotation: Float): Pair<Float, Float> {
      val r: Double = Math.toRadians(-((double)rotation));
      val c: Float = (float)Math.cos(r);
      val s: Float = (float)Math.sin(r);
      val lx: Float = this.lightX(st);
      val ly: Float = this.lightY(st);
      return TuplesKt.to(lx * c - ly * s, lx * s + ly * c);
   }

   public fun draw(scope: DrawScope, a: CardArgs) {
      label52: {
         val sk: Canvas = SkiaBackedCanvas_skikoKt.getSkiaCanvas(scope.getDrawContext().getCanvas());
         val st: CardStyle = a.getStyle();
         val pose: CardPose = a.getPose();
         val front: FloatArray = PosterGeometry.INSTANCE.outline(pose, st.getCamera(), 0.0F, st.getRadius(), if (st.getLevel() >= 1) 5 else 9);
         this.shadow(scope, a, front);
         val dofSigma: Float = if (st.getLevel() == 0)
            st.getDof() * 5.5F * (1.0F - pose.getLift()) * (1.25F - RangesKt.coerceIn(pose.getScale(), 0.3F, 1.2F))
            else
            0.0F;
         if (dofSigma > 0.35F) {
            var var23: Float = java.lang.Float.MAX_VALUE;
            var var25: Float = java.lang.Float.MAX_VALUE;
            var var26: Float = -java.lang.Float.MAX_VALUE;
            var var30: Float = -java.lang.Float.MAX_VALUE;
            var pad: Int = 0;

            for (int var14 = front.length / 2; i < var14; i++) {
               var23 = Math.min(var23, front[pad * 2]);
               var26 = Math.max(var26, front[pad * 2]);
               var25 = Math.min(var25, front[pad * 2 + 1]);
               var30 = Math.max(var30, front[pad * 2 + 1]);
            }

            val var31: Float = dofSigma * 3.0F + 60.0F;
            val var32: AutoCloseable = (new Paint()) as AutoCloseable;
            var var15: java.lang.Throwable = null;

            try {
               try {
                  val var36: Paint = var32 as Paint;
                  (var32 as Paint)
                     .setImageFilter(Companion.makeBlur$default(ImageFilter.Companion, dofSigma, dofSigma, FilterTileMode.DECAL, null, null, 24, null));
                  val var37: Int = sk.saveLayer(Rect.Companion.makeLTRB(var23 - var31, var25 - var31, var26 + var31, var30 + var31), var36);
               } catch (var18: java.lang.Throwable) {
                  var15 = var18;
                  throw var18;
               }
            } catch (var19: java.lang.Throwable) {
               AutoCloseableKt.closeFinally(var32, var15);
            }

            AutoCloseableKt.closeFinally(var32, null);
         }

         val var24: FloatArray = PosterGeometry.cardMatrix$default(PosterGeometry.INSTANCE, pose, st.getCamera(), 0.0F, 4, null);
         sk.save();
         sk.concat-K5cbt0w(this.matrix33-IdsEl9E(var24));
         this.rimGlow(scope, a);
         sk.restore();
         if (st.getLevel() < 2 && st.getThickness() > 0.6F) {
            this.extrusion(scope, a, front);
         }

         sk.save();
         sk.concat-K5cbt0w(this.matrix33-IdsEl9E(var24));
         this.glass(scope, a, var24);
         this.content(scope, a);
         this.rimLine(scope, a);
         sk.restore();
         if (false) {
            sk.restore();
         }
      }
   }

   private fun matrix33(m: FloatArray): Matrix33 {
      return Matrix33.constructor-impl(m[0], m[1], m[2], m[3], m[4], m[5], m[6], m[7], m[8]);
   }

   private fun DrawScope.shadow(a: CardArgs, front: FloatArray) {
      val st: CardStyle = a.getStyle();
      if (!(st.getShadowStrength() <= 0.01F)) {
         val lift: Float = RangesKt.coerceIn(a.getPose().getLift(), 0.0F, 1.0F);
         val dx: Float = (float)Math.cos(Math.toRadians((double)st.getShadowAngle()));
         val dy: Float = (float)Math.sin(Math.toRadians((double)st.getShadowAngle()));
         val len: Float = (4.0F + 80.0F * st.getShadowDistance())
            * (0.2F + 1.6F * lift)
            * (0.6F + 0.4F * RangesKt.coerceIn(a.getPose().getScale(), 0.4F, 1.4F));
         val sigmaFar: Float = (3.0F + 34.0F * st.getShadowBlur()) * (0.5F + 1.1F * lift);
         var var18: Long;
         switch (CardPainter.WhenMappings.$EnumSwitchMapping$0[st.getShadowTone().ordinal()]) {
            case 1:
               var18 = Color.Companion.getBlack-0d7_KjU();
               break;
            case 2:
               var18 = ColorKt.lerp-jxsXWHM(Color.Companion.getBlack-0d7_KjU(), ColorKt.Color(4283050000L), 0.75F);
               break;
            case 3:
               val var10000: Color = a.getTint-QN2ZGVo();
               var18 = if (var10000 != null)
                  ColorKt.lerp-jxsXWHM(Color.Companion.getBlack-0d7_KjU(), var10000.unbox-impl(), 0.5F)
                  else
                  Color.Companion.getBlack-0d7_KjU();
               break;
            default:
               throw new NoWhenBranchMatchedException();
         }

         val alphaFar: Float = RangesKt.coerceIn(st.getShadowStrength() * (0.66F - 0.3F * lift), 0.0F, 1.0F);
         val alphaContact: Float = RangesKt.coerceIn(st.getShadowStrength() * (0.62F * (1.0F - lift) + 0.16F), 0.0F, 1.0F);
         val sk: Canvas = SkiaBackedCanvas_skikoKt.getSkiaCanvas(`$this$shadow`.getDrawContext().getCanvas());
         switch (st.getLevel()) {
            case 0:
               shadow$cast(sk, front, dx * len, dy * len, sigmaFar, var18, alphaFar);
               shadow$cast(sk, front, dx * len * 0.22F, dy * len * 0.22F, 2.0F + sigmaFar * 0.16F, Color.Companion.getBlack-0d7_KjU(), alphaContact);
               break;
            case 1:
               shadow$cast(sk, front, dx * len, dy * len, sigmaFar * 0.6F, var18, alphaFar);
               break;
            default:
               shadow$cast(sk, front, dx * len, dy * len, 0.0F, var18, alphaFar * 0.45F);
               shadow$cast(sk, front, dx * len * 0.5F, dy * len * 0.5F, 0.0F, var18, alphaFar * 0.3F);
         }
      }
   }

   private fun rimColor(a: CardArgs): Color {
      val var10000: Color = a.getTint-QN2ZGVo();
      return if (var10000 != null) PosterFx.INSTANCE.glowColor-l2rxGTc(var10000.unbox-impl()) else CardLook.INSTANCE.getFOAM-0d7_KjU();
   }

   private fun DrawScope.rimGlow(a: CardArgs) {
      val st: CardStyle = a.getStyle();
      if (!(st.getRim() <= 0.01F)) {
         val c: Long = this.rimColor-vNxB06k(a);
         val alpha: Float = RangesKt.coerceAtMost(0.62F * st.getRim(), 1.0F);
         val r: Float = st.getRadius();
         switch (st.getLevel()) {
            case 0:
            case 1:
               val var20: Paint = if (st.getLevel() == 0) this.rimGlowPaint else this.rimGlowLite;
               var20.setColor(ColorKt.toArgb-8_81llA(Color.copy-wmQWz5c$default(c, alpha, 0.0F, 0.0F, 0.0F, 14, null)));
               SkiaBackedCanvas_skikoKt.getSkiaCanvas(`$this$rimGlow`.getDrawContext().getCanvas())
                  .drawRRect(RRect.Companion.makeLTRB(-220.0F, -330.0F, 220.0F, 330.0F, r), var20);
               break;
            default:
               DrawScope.drawRoundRect-u-Aw5IA$default(
                  `$this$rimGlow`,
                  Color.copy-wmQWz5c$default(c, 0.3F * st.getRim(), 0.0F, 0.0F, 0.0F, 14, null),
                  Offset.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits(-225.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(-335.0F) and 4294967295L
                  ),
                  Size.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits(450.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(670.0F) and 4294967295L
                  ),
                  CornerRadius.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits(r + 5.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(r + 5.0F) and 4294967295L
                  ),
                  (new Stroke(9.0F, 0.0F, 0, 0, null, 30, null)) as DrawStyle,
                  0.0F,
                  null,
                  0,
                  224,
                  null
               );
         }
      }
   }

   private fun DrawScope.extrusion(a: CardArgs, front: FloatArray) {
      val st: CardStyle = a.getStyle();
      val back: FloatArray = PosterGeometry.INSTANCE.outline(a.getPose(), st.getCamera(), st.getThickness(), st.getRadius(), if (st.getLevel() >= 1) 5 else 9);
      val o: PosterGeometry.Outline = PosterGeometry.INSTANCE.rrectOutline(220.0F, 330.0F, st.getRadius(), if (st.getLevel() >= 1) 5 else 9);
      val var7: Pair = this.lightInCard(st, a.getPose().getRotation());
      val lx: Float = (var7.component1() as java.lang.Number).floatValue();
      val ly: Float = (var7.component2() as java.lang.Number).floatValue();
      val n: Int = front.length / 2;

      for (int i = 0; i < n; i++) {
         val j: Int = (i + 1) % n;
         if (!(
            (front[(i + 1) % n * 2] - front[i * 2]) * (back[i * 2 + 1] - front[i * 2 + 1])
                  - (front[(i + 1) % n * 2 + 1] - front[i * 2 + 1]) * (back[i * 2] - front[i * 2])
               >= 0.0F
         )) {
            val k: Float = RangesKt.coerceIn(
               ((o.getNx()[i] + o.getNx()[j]) / 2.0F * lx + (o.getNy()[i] + o.getNy()[j]) / 2.0F * ly + 0.35F) / 1.25F, 0.0F, 1.0F
            );
            val color: Long = ColorKt.lerp-jxsXWHM(CardLook.INSTANCE.getEDGE_DARK-0d7_KjU(), CardLook.INSTANCE.getEDGE_LIT-0d7_KjU(), k * k);
            val var24: Path = SkiaBackedPath_skikoKt.Path();
            var24.moveTo(front[i * 2], front[i * 2 + 1]);
            var24.lineTo(front[j * 2], front[j * 2 + 1]);
            var24.lineTo(back[j * 2], back[j * 2 + 1]);
            var24.lineTo(back[i * 2], back[i * 2 + 1]);
            var24.close();
            DrawScope.drawPath-LG529CI$default(`$this$extrusion`, var24, color, 0.0F, null, null, 0, 60, null);
            DrawScope.drawPath-LG529CI$default(
               `$this$extrusion`, var24, color, 0.0F, (new Stroke(0.9F, 0.0F, 0, 0, null, 30, null)) as DrawStyle, null, 0, 52, null
            );
         }
      }
   }

   private fun glassPath(r: Float): Path {
      val var2: Path = SkiaBackedPath_skikoKt.Path();
      Path.addRoundRect$default(
         var2,
         RoundRectKt.RoundRect-gG7oq9Y(
            -220.0F,
            -330.0F,
            220.0F,
            330.0F,
            CornerRadius.constructor-impl((long)java.lang.Float.floatToRawIntBits(r) shl 32 or (long)java.lang.Float.floatToRawIntBits(r) and 4294967295L)
         ),
         null,
         2,
         null
      );
      return var2;
   }

   private fun DrawScope.glass(a: CardArgs, m: FloatArray) {
      label77: {
         val st: CardStyle = a.getStyle();
         val nc: Canvas = SkiaBackedCanvas_skikoKt.getSkiaCanvas(`$this$glass`.getDrawContext().getCanvas());
         val r: Float = st.getRadius();
         val var7: Pair = this.lightInCard(st, a.getPose().getRotation());
         val lx: Float = (var7.component1() as java.lang.Number).floatValue();
         val ly: Float = (var7.component2() as java.lang.Number).floatValue();
         val withBackdrop: Boolean = st.getLevel() < 2 && a.getBackdrop() != null;
         val topA: Float = RangesKt.coerceIn(st.getOpacity() * 0.92F, 0.0F, 1.0F);
         val botA: Float = RangesKt.coerceAtMost(topA + 0.12F, 1.0F);
         val `y$iv`: Path = this.glassPath(r);
         val `$i$f$CornerRadius`: Int = ClipOp.Companion.getIntersect-rtfAjoo();
         val `val2$iv$iv`: DrawScope = `$this$glass`;
         val `v1$iv$iv`: DrawContext = `$this$glass`.getDrawContext();
         val `v2$iv$iv`: Long = `v1$iv$iv`.getSize-NH-jbRc();
         `v1$iv$iv`.getCanvas().save();

         try {
            `v1$iv$iv`.getTransform().clipPath-mtrdD-E(`y$iv`, `$i$f$CornerRadius`);
            if (withBackdrop) {
               val milk: FloatArray = PosterGeometry.INSTANCE.invert(m);
               if (milk != null) {
                  nc.save();
                  nc.concat-K5cbt0w(Matrix33.constructor-impl(milk[0], milk[1], milk[2], milk[3], milk[4], milk[5], milk[6], milk[7], milk[8]));
                  val var10001: ImageBitmap = a.getBackdrop();
                  DrawScope.drawImage-AZ2fEMs$default(
                     `val2$iv$iv`,
                     var10001,
                     0L,
                     0L,
                     IntOffset.Companion.getZero-nOcc-ac(),
                     IntSize.constructor-impl((long)1080 shl 32 or (long)1920 and 4294967295L),
                     0.0F,
                     null,
                     null,
                     0,
                     FilterQuality.Companion.getLow-f-v9h1I(),
                     486,
                     null
                  );
                  nc.restore();
               }
            }

            DrawScope.drawRect-AsUm42w$default(
               `val2$iv$iv`,
               androidx.compose.ui.graphics.Brush.Companion.verticalGradient-8A-3gB4$default(
                  Brush.Companion,
                  CollectionsKt.listOf(
                     new Color[]{
                        Color.box-impl(Color.copy-wmQWz5c$default(CardLook.INSTANCE.getINK_TOP-0d7_KjU(), topA, 0.0F, 0.0F, 0.0F, 14, null)),
                        Color.box-impl(Color.copy-wmQWz5c$default(CardLook.INSTANCE.getINK_BOTTOM-0d7_KjU(), botA, 0.0F, 0.0F, 0.0F, 14, null))
                     }
                  ),
                  -330.0F,
                  330.0F,
                  0,
                  8,
                  null
               ),
               Offset.constructor-impl(
                  (long)java.lang.Float.floatToRawIntBits(-220.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(-330.0F) and 4294967295L
               ),
               Size.constructor-impl((long)java.lang.Float.floatToRawIntBits(440.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(660.0F) and 4294967295L),
               0.0F,
               null,
               null,
               0,
               120,
               null
            );
            val var10000: Color = a.getTint-QN2ZGVo();
            if (var10000 != null) {
               val t: Long = var10000.unbox-impl();
               DrawScope.drawRect-AsUm42w$default(
                  `val2$iv$iv`,
                  androidx.compose.ui.graphics.Brush.Companion.radialGradient-P_Vx-Ks$default(
                     Brush.Companion,
                     CollectionsKt.listOf(
                        new Color[]{
                           Color.box-impl(Color.copy-wmQWz5c$default(t, 0.34F, 0.0F, 0.0F, 0.0F, 14, null)),
                           Color.box-impl(Color.copy-wmQWz5c$default(t, 0.1F, 0.0F, 0.0F, 0.0F, 14, null)),
                           Color.box-impl(Color.Companion.getTransparent-0d7_KjU())
                        }
                     ),
                     Offset.constructor-impl(
                        (long)java.lang.Float.floatToRawIntBits(0.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(360.0F) and 4294967295L
                     ),
                     420.0F,
                     0,
                     8,
                     null
                  ),
                  Offset.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits(-220.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(-330.0F) and 4294967295L
                  ),
                  Size.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits(440.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(660.0F) and 4294967295L
                  ),
                  0.0F,
                  null,
                  null,
                  0,
                  120,
                  null
               );
            }

            val var59: Float = RangesKt.coerceIn(st.getFrost() * (1.0F - st.getOpacity()) * 0.9F, 0.0F, 0.4F);
            if (var59 > 0.01F) {
               DrawScope.drawRect-n-J9OG0$default(
                  `val2$iv$iv`,
                  Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), var59, 0.0F, 0.0F, 0.0F, 14, null),
                  Offset.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits(-220.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(-330.0F) and 4294967295L
                  ),
                  Size.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits(440.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(660.0F) and 4294967295L
                  ),
                  0.0F,
                  null,
                  null,
                  0,
                  120,
                  null
               );
            }

            val var64: Float = st.getGloss();
            if (var64 > 0.01F) {
               val var69: Float = RangesKt.coerceIn(-a.getPose().getTiltY() * 4.5F, -90.0F, 90.0F);
               val var83: Brush = androidx.compose.ui.graphics.Brush.Companion.verticalGradient-8A-3gB4$default(
                  Brush.Companion,
                  new Pair[]{
                     TuplesKt.to(0.0F, Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2F * var64, 0.0F, 0.0F, 0.0F, 14, null))),
                     TuplesKt.to(
                        0.55F, Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.05F * var64, 0.0F, 0.0F, 0.0F, 14, null))
                     ),
                     TuplesKt.to(1.0F, Color.box-impl(Color.Companion.getTransparent-0d7_KjU()))
                  },
                  -330.0F,
                  150.0F,
                  0,
                  8,
                  null
               );
               DrawScope.drawPath-GBMwjPU$default(`val2$iv$iv`, glass$lambda$0$pane(var69, 0.34F, -120.0F, -18.0F), var83, 0.0F, null, null, 0, 60, null);
               DrawScope.drawPath-GBMwjPU$default(`val2$iv$iv`, glass$lambda$0$pane(var69, 0.34F, -2.0F, 120.0F), var83, 0.0F, null, null, 0, 60, null);
               DrawScope.drawRect-AsUm42w$default(
                  `val2$iv$iv`,
                  androidx.compose.ui.graphics.Brush.Companion.linearGradient-mHitzGk$default(
                     Brush.Companion,
                     new Pair[]{
                        TuplesKt.to(
                           0.0F, Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1F * var64, 0.0F, 0.0F, 0.0F, 14, null))
                        ),
                        TuplesKt.to(
                           0.34F, Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.02F * var64, 0.0F, 0.0F, 0.0F, 14, null))
                        ),
                        TuplesKt.to(0.6F, Color.box-impl(Color.Companion.getTransparent-0d7_KjU()))
                     },
                     Offset.constructor-impl(
                        (long)java.lang.Float.floatToRawIntBits(-220.0F * RangesKt.coerceIn(lx, -1.0F, 1.0F) * 1.1F - 20.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(
                           -330.0F * RangesKt.coerceIn(ly, -1.0F, 1.0F)
                        ) and 4294967295L
                     ),
                     Offset.constructor-impl(
                        (long)java.lang.Float.floatToRawIntBits(154.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(165.0F) and 4294967295L
                     ),
                     0,
                     8,
                     null
                  ),
                  Offset.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits(-220.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(-330.0F) and 4294967295L
                  ),
                  Size.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits(440.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(660.0F) and 4294967295L
                  ),
                  0.0F,
                  null,
                  null,
                  0,
                  120,
                  null
               );
            }

            DrawScope.drawRoundRect-ZuiqVtQ$default(
               `val2$iv$iv`,
               androidx.compose.ui.graphics.Brush.Companion.linearGradient-mHitzGk$default(
                  Brush.Companion,
                  new Pair[]{
                     TuplesKt.to(0.0F, Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.04F, 0.0F, 0.0F, 0.0F, 14, null))),
                     TuplesKt.to(1.0F, Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.34F, 0.0F, 0.0F, 0.0F, 14, null)))
                  },
                  Offset.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits(lx * 220.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(ly * 330.0F) and 4294967295L
                  ),
                  Offset.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits(-lx * 220.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(-ly * 330.0F) and 4294967295L
                  ),
                  0,
                  8,
                  null
               ),
               Offset.constructor-impl(
                  (long)java.lang.Float.floatToRawIntBits(-216.5F) shl 32 or (long)java.lang.Float.floatToRawIntBits(-326.5F) and 4294967295L
               ),
               Size.constructor-impl((long)java.lang.Float.floatToRawIntBits(433.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(653.0F) and 4294967295L),
               CornerRadius.constructor-impl(
                  (long)java.lang.Float.floatToRawIntBits(r - 3.5F) shl 32 or (long)java.lang.Float.floatToRawIntBits(r - 3.5F) and 4294967295L
               ),
               0.0F,
               (new Stroke(9.0F, 0.0F, 0, 0, null, 30, null)) as DrawStyle,
               null,
               0,
               208,
               null
            );
         } catch (var54: java.lang.Throwable) {
            `v1$iv$iv`.getCanvas().restore();
            `v1$iv$iv`.setSize-uvyYCjk(`v2$iv$iv`);
         }

         `v1$iv$iv`.getCanvas().restore();
         `v1$iv$iv`.setSize-uvyYCjk(`v2$iv$iv`);
      }
   }

   private fun DrawScope.rimLine(a: CardArgs) {
      val st: CardStyle = a.getStyle();
      if (!(st.getRim() <= 0.01F)) {
         val c: Long = this.rimColor-vNxB06k(a);
         val var6: Pair = this.lightInCard(st, a.getPose().getRotation());
         val lx: Float = (var6.component1() as java.lang.Number).floatValue();
         val ly: Float = (var6.component2() as java.lang.Number).floatValue();
         val var43: Brush = androidx.compose.ui.graphics.Brush.Companion.linearGradient-mHitzGk$default(
            Brush.Companion,
            new Pair[]{
               TuplesKt.to(0.0F, Color.box-impl(Color.copy-wmQWz5c$default(c, 0.1F * st.getRim(), 0.0F, 0.0F, 0.0F, 14, null))),
               TuplesKt.to(1.0F, Color.box-impl(Color.copy-wmQWz5c$default(c, RangesKt.coerceAtMost(0.85F * st.getRim(), 1.0F), 0.0F, 0.0F, 0.0F, 14, null)))
            },
            Offset.constructor-impl(
               (long)java.lang.Float.floatToRawIntBits(-lx * 220.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(-ly * 330.0F) and 4294967295L
            ),
            Offset.constructor-impl(
               (long)java.lang.Float.floatToRawIntBits(lx * 220.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(ly * 330.0F) and 4294967295L
            ),
            0,
            8,
            null
         );
         val var44: Long = Offset.constructor-impl(
            (long)java.lang.Float.floatToRawIntBits(-217.6F) shl 32 or (long)java.lang.Float.floatToRawIntBits(-327.6F) and 4294967295L
         );
         val var45: Long = Size.constructor-impl(
            (long)java.lang.Float.floatToRawIntBits(435.2F) shl 32 or (long)java.lang.Float.floatToRawIntBits(655.2F) and 4294967295L
         );
         val var23: Float = st.getRadius() - 2.4F;
         DrawScope.drawRoundRect-ZuiqVtQ$default(
            `$this$rimLine`,
            var43,
            var44,
            var45,
            CornerRadius.constructor-impl(
               (long)java.lang.Float.floatToRawIntBits(var23) shl 32 or (long)java.lang.Float.floatToRawIntBits(var23) and 4294967295L
            ),
            0.0F,
            (new Stroke(2.2F, 0.0F, 0, 0, null, 30, null)) as DrawStyle,
            null,
            0,
            208,
            null
         );
      }
   }

   private fun DrawScope.content(a: CardArgs) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.util.collections.ListStack.pop(ListStack.java:31)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processBlock(ExprProcessor.java:305)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:134)
      //
      // Bytecode:
      // 000: aload 2
      // 001: invokevirtual com/auralys/desktop/poster/CardArgs.getSong ()Lcom/auralys/desktop/poster/PosterSong;
      // 004: astore 3
      // 005: aload 2
      // 006: invokevirtual com/auralys/desktop/poster/CardArgs.getStyle ()Lcom/auralys/desktop/poster/CardStyle;
      // 009: astore 4
      // 00b: ldc_w -176.0
      // 00e: fstore 5
      // 010: ldc_w 176.0
      // 013: fstore 6
      // 015: aload 2
      // 016: invokevirtual com/auralys/desktop/poster/CardArgs.getCover ()Landroidx/compose/ui/graphics/ImageBitmap;
      // 019: astore 7
      // 01b: aload 4
      // 01d: invokevirtual com/auralys/desktop/poster/CardStyle.getRadius ()F
      // 020: ldc_w 0.62
      // 023: fmul
      // 024: ldc_w 10.0
      // 027: invokestatic kotlin/ranges/RangesKt.coerceAtLeast (FF)F
      // 02a: fstore 8
      // 02c: ldc_w -302.0
      // 02f: fstore 9
      // 031: invokestatic androidx/compose/ui/graphics/SkiaBackedPath_skikoKt.Path ()Landroidx/compose/ui/graphics/Path;
      // 034: astore 11
      // 036: aload 11
      // 038: astore 12
      // 03a: bipush 0
      // 03b: istore 13
      // 03d: aload 12
      // 03f: fload 5
      // 041: fload 9
      // 043: fload 6
      // 045: fload 9
      // 047: ldc_w 352.0
      // 04a: fadd
      // 04b: fload 8
      // 04d: fstore 14
      // 04f: fload 14
      // 051: fstore 15
      // 053: bipush 0
      // 054: istore 16
      // 056: fload 14
      // 058: fstore 17
      // 05a: fload 15
      // 05c: fstore 18
      // 05e: bipush 0
      // 05f: istore 19
      // 061: fload 17
      // 063: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 066: i2l
      // 067: lstore 20
      // 069: fload 18
      // 06b: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 06e: i2l
      // 06f: lstore 22
      // 071: lload 20
      // 073: bipush 32
      // 075: lshl
      // 076: lload 22
      // 078: ldc2_w 4294967295
      // 07b: land
      // 07c: lor
      // 07d: invokestatic androidx/compose/ui/geometry/CornerRadius.constructor-impl (J)J
      // 080: invokestatic androidx/compose/ui/geometry/RoundRectKt.RoundRect-gG7oq9Y (FFFFJ)Landroidx/compose/ui/geometry/RoundRect;
      // 083: aconst_null
      // 084: bipush 2
      // 085: aconst_null
      // 086: invokestatic androidx/compose/ui/graphics/Path.addRoundRect$default (Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/geometry/RoundRect;Landroidx/compose/ui/graphics/Path$Direction;ILjava/lang/Object;)V
      // 089: aload 11
      // 08b: astore 10
      // 08d: aload 4
      // 08f: invokevirtual com/auralys/desktop/poster/CardStyle.getLevel ()I
      // 092: bipush 2
      // 093: if_icmpge 0cd
      // 096: aload 0
      // 097: aload 1
      // 098: aload 0
      // 099: getfield com/auralys/desktop/poster/CardPainter.coverShadow Lorg/jetbrains/skia/Paint;
      // 09c: getstatic androidx/compose/ui/graphics/Color.Companion Landroidx/compose/ui/graphics/Color$Companion;
      // 09f: invokevirtual androidx/compose/ui/graphics/Color$Companion.getBlack-0d7_KjU ()J
      // 0a2: ldc_w 0.42
      // 0a5: fconst_0
      // 0a6: fconst_0
      // 0a7: fconst_0
      // 0a8: bipush 14
      // 0aa: aconst_null
      // 0ab: invokestatic androidx/compose/ui/graphics/Color.copy-wmQWz5c$default (JFFFFILjava/lang/Object;)J
      // 0ae: fload 5
      // 0b0: ldc 8.0
      // 0b2: fadd
      // 0b3: fload 9
      // 0b5: ldc_w 12.0
      // 0b8: fadd
      // 0b9: fload 6
      // 0bb: ldc 8.0
      // 0bd: fsub
      // 0be: fload 9
      // 0c0: ldc_w 352.0
      // 0c3: fadd
      // 0c4: ldc_w 10.0
      // 0c7: fadd
      // 0c8: fload 8
      // 0ca: invokespecial com/auralys/desktop/poster/CardPainter.blurRRect-T042LqI (Landroidx/compose/ui/graphics/drawscope/DrawScope;Lorg/jetbrains/skia/Paint;JFFFFF)V
      // 0cd: aload 1
      // 0ce: astore 11
      // 0d0: aload 10
      // 0d2: astore 12
      // 0d4: getstatic androidx/compose/ui/graphics/ClipOp.Companion Landroidx/compose/ui/graphics/ClipOp$Companion;
      // 0d7: invokevirtual androidx/compose/ui/graphics/ClipOp$Companion.getIntersect-rtfAjoo ()I
      // 0da: istore 13
      // 0dc: bipush 0
      // 0dd: istore 14
      // 0df: aload 11
      // 0e1: astore 15
      // 0e3: bipush 0
      // 0e4: istore 16
      // 0e6: aload 15
      // 0e8: invokeinterface androidx/compose/ui/graphics/drawscope/DrawScope.getDrawContext ()Landroidx/compose/ui/graphics/drawscope/DrawContext; 1
      // 0ed: astore 17
      // 0ef: bipush 0
      // 0f0: istore 18
      // 0f2: aload 17
      // 0f4: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.getSize-NH-jbRc ()J 1
      // 0f9: lstore 19
      // 0fb: aload 17
      // 0fd: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.getCanvas ()Landroidx/compose/ui/graphics/Canvas; 1
      // 102: invokeinterface androidx/compose/ui/graphics/Canvas.save ()V 1
      // 107: nop
      // 108: aload 17
      // 10a: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.getTransform ()Landroidx/compose/ui/graphics/drawscope/DrawTransform; 1
      // 10f: astore 21
      // 111: bipush 0
      // 112: istore 22
      // 114: aload 21
      // 116: aload 12
      // 118: iload 13
      // 11a: invokeinterface androidx/compose/ui/graphics/drawscope/DrawTransform.clipPath-mtrdD-E (Landroidx/compose/ui/graphics/Path;I)V 3
      // 11f: nop
      // 120: aload 15
      // 122: astore 23
      // 124: bipush 0
      // 125: istore 24
      // 127: aload 7
      // 129: ifnull 221
      // 12c: aload 7
      // 12e: invokeinterface androidx/compose/ui/graphics/ImageBitmap.getWidth ()I 1
      // 133: bipush 1
      // 134: if_icmple 221
      // 137: aload 7
      // 139: invokeinterface androidx/compose/ui/graphics/ImageBitmap.getHeight ()I 1
      // 13e: bipush 1
      // 13f: if_icmple 221
      // 142: aload 7
      // 144: invokeinterface androidx/compose/ui/graphics/ImageBitmap.getWidth ()I 1
      // 149: aload 7
      // 14b: invokeinterface androidx/compose/ui/graphics/ImageBitmap.getHeight ()I 1
      // 150: invokestatic java/lang/Math.min (II)I
      // 153: istore 25
      // 155: aload 23
      // 157: aload 7
      // 159: aload 7
      // 15b: invokeinterface androidx/compose/ui/graphics/ImageBitmap.getWidth ()I 1
      // 160: iload 25
      // 162: isub
      // 163: bipush 2
      // 164: idiv
      // 165: istore 26
      // 167: aload 7
      // 169: invokeinterface androidx/compose/ui/graphics/ImageBitmap.getHeight ()I 1
      // 16e: iload 25
      // 170: isub
      // 171: bipush 2
      // 172: idiv
      // 173: istore 27
      // 175: bipush 0
      // 176: istore 28
      // 178: iload 26
      // 17a: istore 29
      // 17c: iload 27
      // 17e: istore 30
      // 180: bipush 0
      // 181: istore 31
      // 183: iload 29
      // 185: i2l
      // 186: bipush 32
      // 188: lshl
      // 189: iload 30
      // 18b: i2l
      // 18c: ldc2_w 4294967295
      // 18f: land
      // 190: lor
      // 191: invokestatic androidx/compose/ui/unit/IntOffset.constructor-impl (J)J
      // 194: iload 25
      // 196: istore 26
      // 198: iload 25
      // 19a: istore 27
      // 19c: bipush 0
      // 19d: istore 28
      // 19f: iload 26
      // 1a1: istore 29
      // 1a3: iload 27
      // 1a5: istore 30
      // 1a7: bipush 0
      // 1a8: istore 31
      // 1aa: iload 29
      // 1ac: i2l
      // 1ad: bipush 32
      // 1af: lshl
      // 1b0: iload 30
      // 1b2: i2l
      // 1b3: ldc2_w 4294967295
      // 1b6: land
      // 1b7: lor
      // 1b8: invokestatic androidx/compose/ui/unit/IntSize.constructor-impl (J)J
      // 1bb: fload 5
      // 1bd: f2i
      // 1be: istore 26
      // 1c0: fload 9
      // 1c2: f2i
      // 1c3: istore 27
      // 1c5: bipush 0
      // 1c6: istore 28
      // 1c8: iload 26
      // 1ca: istore 29
      // 1cc: iload 27
      // 1ce: istore 30
      // 1d0: bipush 0
      // 1d1: istore 31
      // 1d3: iload 29
      // 1d5: i2l
      // 1d6: bipush 32
      // 1d8: lshl
      // 1d9: iload 30
      // 1db: i2l
      // 1dc: ldc2_w 4294967295
      // 1df: land
      // 1e0: lor
      // 1e1: invokestatic androidx/compose/ui/unit/IntOffset.constructor-impl (J)J
      // 1e4: sipush 352
      // 1e7: istore 26
      // 1e9: sipush 352
      // 1ec: istore 27
      // 1ee: bipush 0
      // 1ef: istore 28
      // 1f1: iload 26
      // 1f3: istore 29
      // 1f5: iload 27
      // 1f7: istore 30
      // 1f9: bipush 0
      // 1fa: istore 31
      // 1fc: iload 29
      // 1fe: i2l
      // 1ff: bipush 32
      // 201: lshl
      // 202: iload 30
      // 204: i2l
      // 205: ldc2_w 4294967295
      // 208: land
      // 209: lor
      // 20a: invokestatic androidx/compose/ui/unit/IntSize.constructor-impl (J)J
      // 20d: fconst_0
      // 20e: aconst_null
      // 20f: aconst_null
      // 210: bipush 0
      // 211: getstatic androidx/compose/ui/graphics/FilterQuality.Companion Landroidx/compose/ui/graphics/FilterQuality$Companion;
      // 214: invokevirtual androidx/compose/ui/graphics/FilterQuality$Companion.getMedium-f-v9h1I ()I
      // 217: sipush 480
      // 21a: aconst_null
      // 21b: invokestatic androidx/compose/ui/graphics/drawscope/DrawScope.drawImage-AZ2fEMs$default (Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/graphics/ImageBitmap;JJJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;IIILjava/lang/Object;)V
      // 21e: goto 35c
      // 221: aload 23
      // 223: getstatic androidx/compose/ui/graphics/Brush.Companion Landroidx/compose/ui/graphics/Brush$Companion;
      // 226: bipush 2
      // 227: anewarray 481
      // 22a: astore 25
      // 22c: aload 25
      // 22e: bipush 0
      // 22f: ldc2_w 4281020474
      // 232: invokestatic androidx/compose/ui/graphics/ColorKt.Color (J)J
      // 235: invokestatic androidx/compose/ui/graphics/Color.box-impl (J)Landroidx/compose/ui/graphics/Color;
      // 238: aastore
      // 239: aload 25
      // 23b: bipush 1
      // 23c: ldc2_w 4279506717
      // 23f: invokestatic androidx/compose/ui/graphics/ColorKt.Color (J)J
      // 242: invokestatic androidx/compose/ui/graphics/Color.box-impl (J)Landroidx/compose/ui/graphics/Color;
      // 245: aastore
      // 246: aload 25
      // 248: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
      // 24b: fload 5
      // 24d: fstore 25
      // 24f: fload 9
      // 251: fstore 26
      // 253: bipush 0
      // 254: istore 27
      // 256: fload 25
      // 258: fstore 28
      // 25a: fload 26
      // 25c: fstore 29
      // 25e: bipush 0
      // 25f: istore 30
      // 261: fload 28
      // 263: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 266: i2l
      // 267: lstore 32
      // 269: fload 29
      // 26b: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 26e: i2l
      // 26f: lstore 34
      // 271: lload 32
      // 273: bipush 32
      // 275: lshl
      // 276: lload 34
      // 278: ldc2_w 4294967295
      // 27b: land
      // 27c: lor
      // 27d: invokestatic androidx/compose/ui/geometry/Offset.constructor-impl (J)J
      // 280: fload 6
      // 282: fstore 25
      // 284: fload 9
      // 286: ldc_w 352.0
      // 289: fadd
      // 28a: fstore 26
      // 28c: bipush 0
      // 28d: istore 27
      // 28f: fload 25
      // 291: fstore 28
      // 293: fload 26
      // 295: fstore 29
      // 297: bipush 0
      // 298: istore 30
      // 29a: fload 28
      // 29c: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 29f: i2l
      // 2a0: lstore 32
      // 2a2: fload 29
      // 2a4: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 2a7: i2l
      // 2a8: lstore 34
      // 2aa: lload 32
      // 2ac: bipush 32
      // 2ae: lshl
      // 2af: lload 34
      // 2b1: ldc2_w 4294967295
      // 2b4: land
      // 2b5: lor
      // 2b6: invokestatic androidx/compose/ui/geometry/Offset.constructor-impl (J)J
      // 2b9: bipush 0
      // 2ba: bipush 8
      // 2bc: aconst_null
      // 2bd: invokestatic androidx/compose/ui/graphics/Brush$Companion.linearGradient-mHitzGk$default (Landroidx/compose/ui/graphics/Brush$Companion;Ljava/util/List;JJIILjava/lang/Object;)Landroidx/compose/ui/graphics/Brush;
      // 2c0: fload 5
      // 2c2: fstore 25
      // 2c4: fload 9
      // 2c6: fstore 26
      // 2c8: bipush 0
      // 2c9: istore 27
      // 2cb: fload 25
      // 2cd: fstore 28
      // 2cf: fload 26
      // 2d1: fstore 29
      // 2d3: bipush 0
      // 2d4: istore 30
      // 2d6: fload 28
      // 2d8: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 2db: i2l
      // 2dc: lstore 32
      // 2de: fload 29
      // 2e0: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 2e3: i2l
      // 2e4: lstore 34
      // 2e6: lload 32
      // 2e8: bipush 32
      // 2ea: lshl
      // 2eb: lload 34
      // 2ed: ldc2_w 4294967295
      // 2f0: land
      // 2f1: lor
      // 2f2: invokestatic androidx/compose/ui/geometry/Offset.constructor-impl (J)J
      // 2f5: ldc_w 352.0
      // 2f8: fstore 25
      // 2fa: ldc_w 352.0
      // 2fd: fstore 26
      // 2ff: bipush 0
      // 300: istore 27
      // 302: fload 25
      // 304: fstore 28
      // 306: fload 26
      // 308: fstore 29
      // 30a: bipush 0
      // 30b: istore 30
      // 30d: fload 28
      // 30f: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 312: i2l
      // 313: lstore 32
      // 315: fload 29
      // 317: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 31a: i2l
      // 31b: lstore 34
      // 31d: lload 32
      // 31f: bipush 32
      // 321: lshl
      // 322: lload 34
      // 324: ldc2_w 4294967295
      // 327: land
      // 328: lor
      // 329: invokestatic androidx/compose/ui/geometry/Size.constructor-impl (J)J
      // 32c: fconst_0
      // 32d: aconst_null
      // 32e: aconst_null
      // 32f: bipush 0
      // 330: bipush 120
      // 332: aconst_null
      // 333: invokestatic androidx/compose/ui/graphics/drawscope/DrawScope.drawRect-AsUm42w$default (Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/graphics/Brush;JJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;IILjava/lang/Object;)V
      // 336: aload 23
      // 338: ldc_w -90.0
      // 33b: fload 9
      // 33d: ldc_w 90.0
      // 340: fadd
      // 341: ldc_w 180.0
      // 344: getstatic androidx/compose/ui/graphics/Color.Companion Landroidx/compose/ui/graphics/Color$Companion;
      // 347: invokevirtual androidx/compose/ui/graphics/Color$Companion.getWhite-0d7_KjU ()J
      // 34a: getstatic androidx/compose/ui/graphics/Color.Companion Landroidx/compose/ui/graphics/Color$Companion;
      // 34d: invokevirtual androidx/compose/ui/graphics/Color$Companion.getWhite-0d7_KjU ()J
      // 350: getstatic androidx/compose/ui/graphics/Color.Companion Landroidx/compose/ui/graphics/Color$Companion;
      // 353: invokevirtual androidx/compose/ui/graphics/Color$Companion.getWhite-0d7_KjU ()J
      // 356: ldc_w 0.26
      // 359: invokestatic com/auralys/desktop/BrandKt.drawStripedSun-PrpMGN8 (Landroidx/compose/ui/graphics/drawscope/DrawScope;FFFJJJF)V
      // 35c: nop
      // 35d: nop
      // 35e: aload 17
      // 360: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.getCanvas ()Landroidx/compose/ui/graphics/Canvas; 1
      // 365: invokeinterface androidx/compose/ui/graphics/Canvas.restore ()V 1
      // 36a: aload 17
      // 36c: lload 19
      // 36e: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.setSize-uvyYCjk (J)V 3
      // 373: goto 390
      // 376: astore 21
      // 378: aload 17
      // 37a: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.getCanvas ()Landroidx/compose/ui/graphics/Canvas; 1
      // 37f: invokeinterface androidx/compose/ui/graphics/Canvas.restore ()V 1
      // 384: aload 17
      // 386: lload 19
      // 388: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.setSize-uvyYCjk (J)V 3
      // 38d: aload 21
      // 38f: athrow
      // 390: nop
      // 391: nop
      // 392: nop
      // 393: nop
      // 394: aload 1
      // 395: getstatic androidx/compose/ui/graphics/Color.Companion Landroidx/compose/ui/graphics/Color$Companion;
      // 398: invokevirtual androidx/compose/ui/graphics/Color$Companion.getWhite-0d7_KjU ()J
      // 39b: ldc_w 0.14
      // 39e: fconst_0
      // 39f: fconst_0
      // 3a0: fconst_0
      // 3a1: bipush 14
      // 3a3: aconst_null
      // 3a4: invokestatic androidx/compose/ui/graphics/Color.copy-wmQWz5c$default (JFFFFILjava/lang/Object;)J
      // 3a7: fload 5
      // 3a9: ldc_w 0.7
      // 3ac: fadd
      // 3ad: fstore 11
      // 3af: fload 9
      // 3b1: ldc_w 0.7
      // 3b4: fadd
      // 3b5: fstore 12
      // 3b7: bipush 0
      // 3b8: istore 13
      // 3ba: fload 11
      // 3bc: fstore 14
      // 3be: fload 12
      // 3c0: fstore 15
      // 3c2: bipush 0
      // 3c3: istore 16
      // 3c5: fload 14
      // 3c7: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 3ca: i2l
      // 3cb: lstore 17
      // 3cd: fload 15
      // 3cf: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 3d2: i2l
      // 3d3: lstore 19
      // 3d5: lload 17
      // 3d7: bipush 32
      // 3d9: lshl
      // 3da: lload 19
      // 3dc: ldc2_w 4294967295
      // 3df: land
      // 3e0: lor
      // 3e1: invokestatic androidx/compose/ui/geometry/Offset.constructor-impl (J)J
      // 3e4: ldc_w 350.6
      // 3e7: fstore 11
      // 3e9: ldc_w 350.6
      // 3ec: fstore 12
      // 3ee: bipush 0
      // 3ef: istore 13
      // 3f1: fload 11
      // 3f3: fstore 14
      // 3f5: fload 12
      // 3f7: fstore 15
      // 3f9: bipush 0
      // 3fa: istore 16
      // 3fc: fload 14
      // 3fe: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 401: i2l
      // 402: lstore 17
      // 404: fload 15
      // 406: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 409: i2l
      // 40a: lstore 19
      // 40c: lload 17
      // 40e: bipush 32
      // 410: lshl
      // 411: lload 19
      // 413: ldc2_w 4294967295
      // 416: land
      // 417: lor
      // 418: invokestatic androidx/compose/ui/geometry/Size.constructor-impl (J)J
      // 41b: fload 8
      // 41d: ldc_w 0.7
      // 420: fsub
      // 421: fstore 11
      // 423: fload 11
      // 425: fstore 12
      // 427: bipush 0
      // 428: istore 13
      // 42a: fload 11
      // 42c: fstore 14
      // 42e: fload 12
      // 430: fstore 15
      // 432: bipush 0
      // 433: istore 16
      // 435: fload 14
      // 437: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 43a: i2l
      // 43b: lstore 17
      // 43d: fload 15
      // 43f: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 442: i2l
      // 443: lstore 19
      // 445: lload 17
      // 447: bipush 32
      // 449: lshl
      // 44a: lload 19
      // 44c: ldc2_w 4294967295
      // 44f: land
      // 450: lor
      // 451: invokestatic androidx/compose/ui/geometry/CornerRadius.constructor-impl (J)J
      // 454: new androidx/compose/ui/graphics/drawscope/Stroke
      // 457: dup
      // 458: ldc_w 1.4
      // 45b: fconst_0
      // 45c: bipush 0
      // 45d: bipush 0
      // 45e: aconst_null
      // 45f: bipush 30
      // 461: aconst_null
      // 462: invokespecial androidx/compose/ui/graphics/drawscope/Stroke.<init> (FFIILandroidx/compose/ui/graphics/PathEffect;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
      // 465: checkcast androidx/compose/ui/graphics/drawscope/DrawStyle
      // 468: fconst_0
      // 469: aconst_null
      // 46a: bipush 0
      // 46b: sipush 224
      // 46e: aconst_null
      // 46f: invokestatic androidx/compose/ui/graphics/drawscope/DrawScope.drawRoundRect-u-Aw5IA$default (Landroidx/compose/ui/graphics/drawscope/DrawScope;JJJJLandroidx/compose/ui/graphics/drawscope/DrawStyle;FLandroidx/compose/ui/graphics/ColorFilter;IILjava/lang/Object;)V
      // 472: aload 0
      // 473: aload 1
      // 474: fload 5
      // 476: ldc_w 7.0
      // 479: fadd
      // 47a: ldc_w 74.0
      // 47d: getstatic com/auralys/desktop/poster/CardLook.INSTANCE Lcom/auralys/desktop/poster/CardLook;
      // 480: invokevirtual com/auralys/desktop/poster/CardLook.getMUTED-0d7_KjU ()J
      // 483: ldc_w 0.8
      // 486: fconst_0
      // 487: fconst_0
      // 488: fconst_0
      // 489: bipush 14
      // 48b: aconst_null
      // 48c: invokestatic androidx/compose/ui/graphics/Color.copy-wmQWz5c$default (JFFFFILjava/lang/Object;)J
      // 48f: invokespecial com/auralys/desktop/poster/CardPainter.drawWave-g2O1Hgs (Landroidx/compose/ui/graphics/drawscope/DrawScope;FFJ)V
      // 492: aload 0
      // 493: getfield com/auralys/desktop/poster/CardPainter.measurer Landroidx/compose/ui/text/TextMeasurer;
      // 496: astore 12
      // 498: aload 0
      // 499: getfield com/auralys/desktop/poster/CardPainter.deviceStyle Landroidx/compose/ui/text/TextStyle;
      // 49c: astore 13
      // 49e: bipush 0
      // 49f: sipush 160
      // 4a2: bipush 0
      // 4a3: bipush 0
      // 4a4: bipush 13
      // 4a6: aconst_null
      // 4a7: invokestatic androidx/compose/ui/unit/ConstraintsKt.Constraints$default (IIIIILjava/lang/Object;)J
      // 4aa: lstore 14
      // 4ac: aload 12
      // 4ae: ldc_w "Auralys"
      // 4b1: aload 13
      // 4b3: bipush 0
      // 4b4: bipush 0
      // 4b5: bipush 1
      // 4b6: lload 14
      // 4b8: aconst_null
      // 4b9: aconst_null
      // 4ba: aconst_null
      // 4bb: bipush 0
      // 4bc: sipush 964
      // 4bf: aconst_null
      // 4c0: invokestatic androidx/compose/ui/text/TextMeasurer.measure-wNUYSr0$default (Landroidx/compose/ui/text/TextMeasurer;Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;IZIJLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;ZILjava/lang/Object;)Landroidx/compose/ui/text/TextLayoutResult;
      // 4c3: astore 11
      // 4c5: aload 1
      // 4c6: aload 11
      // 4c8: getstatic com/auralys/desktop/poster/CardLook.INSTANCE Lcom/auralys/desktop/poster/CardLook;
      // 4cb: invokevirtual com/auralys/desktop/poster/CardLook.getMUTED-0d7_KjU ()J
      // 4ce: ldc_w 0.8
      // 4d1: fconst_0
      // 4d2: fconst_0
      // 4d3: fconst_0
      // 4d4: bipush 14
      // 4d6: aconst_null
      // 4d7: invokestatic androidx/compose/ui/graphics/Color.copy-wmQWz5c$default (JFFFFILjava/lang/Object;)J
      // 4da: fload 5
      // 4dc: ldc_w 22.0
      // 4df: fadd
      // 4e0: fstore 12
      // 4e2: ldc_w 64.0
      // 4e5: fstore 13
      // 4e7: bipush 0
      // 4e8: istore 14
      // 4ea: fload 12
      // 4ec: fstore 15
      // 4ee: fload 13
      // 4f0: fstore 16
      // 4f2: bipush 0
      // 4f3: istore 17
      // 4f5: fload 15
      // 4f7: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 4fa: i2l
      // 4fb: lstore 18
      // 4fd: fload 16
      // 4ff: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 502: i2l
      // 503: lstore 20
      // 505: lload 18
      // 507: bipush 32
      // 509: lshl
      // 50a: lload 20
      // 50c: ldc2_w 4294967295
      // 50f: land
      // 510: lor
      // 511: invokestatic androidx/compose/ui/geometry/Offset.constructor-impl (J)J
      // 514: fconst_0
      // 515: aconst_null
      // 516: aconst_null
      // 517: aconst_null
      // 518: bipush 0
      // 519: sipush 248
      // 51c: aconst_null
      // 51d: invokestatic androidx/compose/ui/text/TextPainterKt.drawText-d8-rzKo$default (Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/text/TextLayoutResult;JJFLandroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/drawscope/DrawStyle;IILjava/lang/Object;)V
      // 520: sipush 300
      // 523: istore 12
      // 525: aload 0
      // 526: getfield com/auralys/desktop/poster/CardPainter.measurer Landroidx/compose/ui/text/TextMeasurer;
      // 529: aload 3
      // 52a: invokevirtual com/auralys/desktop/poster/PosterSong.getTitle ()Ljava/lang/String;
      // 52d: checkcast java/lang/CharSequence
      // 530: astore 14
      // 532: aload 14
      // 534: invokestatic kotlin/text/StringsKt.isBlank (Ljava/lang/CharSequence;)Z
      // 537: ifeq 548
      // 53a: astore 37
      // 53c: bipush 0
      // 53d: istore 15
      // 53f: ldc_w "Tanpa judul"
      // 542: aload 37
      // 544: swap
      // 545: goto 54a
      // 548: aload 14
      // 54a: checkcast java/lang/String
      // 54d: aload 0
      // 54e: getfield com/auralys/desktop/poster/CardPainter.titleStyle Landroidx/compose/ui/text/TextStyle;
      // 551: getstatic androidx/compose/ui/text/style/TextOverflow.Companion Landroidx/compose/ui/text/style/TextOverflow$Companion;
      // 554: invokevirtual androidx/compose/ui/text/style/TextOverflow$Companion.getEllipsis-gIe3tQ8 ()I
      // 557: bipush 0
      // 558: bipush 1
      // 559: bipush 0
      // 55a: iload 12
      // 55c: bipush 0
      // 55d: bipush 0
      // 55e: bipush 13
      // 560: aconst_null
      // 561: invokestatic androidx/compose/ui/unit/ConstraintsKt.Constraints$default (IIIIILjava/lang/Object;)J
      // 564: aconst_null
      // 565: aconst_null
      // 566: aconst_null
      // 567: bipush 0
      // 568: sipush 960
      // 56b: aconst_null
      // 56c: invokestatic androidx/compose/ui/text/TextMeasurer.measure-wNUYSr0$default (Landroidx/compose/ui/text/TextMeasurer;Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;IZIJLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;ZILjava/lang/Object;)Landroidx/compose/ui/text/TextLayoutResult;
      // 56f: astore 13
      // 571: aload 1
      // 572: aload 13
      // 574: getstatic com/auralys/desktop/poster/CardLook.INSTANCE Lcom/auralys/desktop/poster/CardLook;
      // 577: invokevirtual com/auralys/desktop/poster/CardLook.getFOAM-0d7_KjU ()J
      // 57a: fload 5
      // 57c: fstore 14
      // 57e: ldc_w 82.0
      // 581: fstore 15
      // 583: bipush 0
      // 584: istore 16
      // 586: fload 14
      // 588: fstore 17
      // 58a: fload 15
      // 58c: fstore 18
      // 58e: bipush 0
      // 58f: istore 19
      // 591: fload 17
      // 593: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 596: i2l
      // 597: lstore 20
      // 599: fload 18
      // 59b: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 59e: i2l
      // 59f: lstore 22
      // 5a1: lload 20
      // 5a3: bipush 32
      // 5a5: lshl
      // 5a6: lload 22
      // 5a8: ldc2_w 4294967295
      // 5ab: land
      // 5ac: lor
      // 5ad: invokestatic androidx/compose/ui/geometry/Offset.constructor-impl (J)J
      // 5b0: fconst_0
      // 5b1: aconst_null
      // 5b2: aconst_null
      // 5b3: aconst_null
      // 5b4: bipush 0
      // 5b5: sipush 248
      // 5b8: aconst_null
      // 5b9: invokestatic androidx/compose/ui/text/TextPainterKt.drawText-d8-rzKo$default (Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/text/TextLayoutResult;JJFLandroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/drawscope/DrawStyle;IILjava/lang/Object;)V
      // 5bc: aload 0
      // 5bd: getfield com/auralys/desktop/poster/CardPainter.measurer Landroidx/compose/ui/text/TextMeasurer;
      // 5c0: aload 3
      // 5c1: invokevirtual com/auralys/desktop/poster/PosterSong.getArtist ()Ljava/lang/String;
      // 5c4: aload 0
      // 5c5: getfield com/auralys/desktop/poster/CardPainter.artistStyle Landroidx/compose/ui/text/TextStyle;
      // 5c8: getstatic androidx/compose/ui/text/style/TextOverflow.Companion Landroidx/compose/ui/text/style/TextOverflow$Companion;
      // 5cb: invokevirtual androidx/compose/ui/text/style/TextOverflow$Companion.getEllipsis-gIe3tQ8 ()I
      // 5ce: bipush 0
      // 5cf: bipush 1
      // 5d0: bipush 0
      // 5d1: iload 12
      // 5d3: bipush 0
      // 5d4: bipush 0
      // 5d5: bipush 13
      // 5d7: aconst_null
      // 5d8: invokestatic androidx/compose/ui/unit/ConstraintsKt.Constraints$default (IIIIILjava/lang/Object;)J
      // 5db: aconst_null
      // 5dc: aconst_null
      // 5dd: aconst_null
      // 5de: bipush 0
      // 5df: sipush 960
      // 5e2: aconst_null
      // 5e3: invokestatic androidx/compose/ui/text/TextMeasurer.measure-wNUYSr0$default (Landroidx/compose/ui/text/TextMeasurer;Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;IZIJLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;ZILjava/lang/Object;)Landroidx/compose/ui/text/TextLayoutResult;
      // 5e6: astore 14
      // 5e8: aload 1
      // 5e9: aload 14
      // 5eb: getstatic com/auralys/desktop/poster/CardLook.INSTANCE Lcom/auralys/desktop/poster/CardLook;
      // 5ee: invokevirtual com/auralys/desktop/poster/CardLook.getMUTED-0d7_KjU ()J
      // 5f1: fload 5
      // 5f3: fstore 15
      // 5f5: ldc_w 120.0
      // 5f8: fstore 16
      // 5fa: bipush 0
      // 5fb: istore 17
      // 5fd: fload 15
      // 5ff: fstore 18
      // 601: fload 16
      // 603: fstore 19
      // 605: bipush 0
      // 606: istore 20
      // 608: fload 18
      // 60a: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 60d: i2l
      // 60e: lstore 21
      // 610: fload 19
      // 612: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 615: i2l
      // 616: lstore 23
      // 618: lload 21
      // 61a: bipush 32
      // 61c: lshl
      // 61d: lload 23
      // 61f: ldc2_w 4294967295
      // 622: land
      // 623: lor
      // 624: invokestatic androidx/compose/ui/geometry/Offset.constructor-impl (J)J
      // 627: fconst_0
      // 628: aconst_null
      // 629: aconst_null
      // 62a: aconst_null
      // 62b: bipush 0
      // 62c: sipush 248
      // 62f: aconst_null
      // 630: invokestatic androidx/compose/ui/text/TextPainterKt.drawText-d8-rzKo$default (Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/text/TextLayoutResult;JJFLandroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/drawscope/DrawStyle;IILjava/lang/Object;)V
      // 633: aload 0
      // 634: aload 1
      // 635: fload 6
      // 637: ldc_w 15.0
      // 63a: fsub
      // 63b: ldc_w 106.0
      // 63e: ldc 14.0
      // 640: invokespecial com/auralys/desktop/poster/CardPainter.drawHeart (Landroidx/compose/ui/graphics/drawscope/DrawScope;FFF)V
      // 643: getstatic com/auralys/desktop/poster/PosterGeometry.INSTANCE Lcom/auralys/desktop/poster/PosterGeometry;
      // 646: aload 3
      // 647: invokevirtual com/auralys/desktop/poster/PosterSong.getId ()Ljava/lang/String;
      // 64a: invokevirtual com/auralys/desktop/poster/PosterGeometry.progressOf (Ljava/lang/String;)F
      // 64d: fstore 15
      // 64f: ldc_w 184.0
      // 652: fstore 16
      // 654: fload 5
      // 656: ldc_w 352.0
      // 659: fload 15
      // 65b: fmul
      // 65c: fadd
      // 65d: fstore 17
      // 65f: aload 1
      // 660: getstatic com/auralys/desktop/poster/CardLook.INSTANCE Lcom/auralys/desktop/poster/CardLook;
      // 663: invokevirtual com/auralys/desktop/poster/CardLook.getFOAM-0d7_KjU ()J
      // 666: ldc_w 0.26
      // 669: fconst_0
      // 66a: fconst_0
      // 66b: fconst_0
      // 66c: bipush 14
      // 66e: aconst_null
      // 66f: invokestatic androidx/compose/ui/graphics/Color.copy-wmQWz5c$default (JFFFFILjava/lang/Object;)J
      // 672: fload 5
      // 674: fstore 18
      // 676: fload 16
      // 678: fstore 19
      // 67a: bipush 0
      // 67b: istore 20
      // 67d: fload 18
      // 67f: fstore 21
      // 681: fload 19
      // 683: fstore 22
      // 685: bipush 0
      // 686: istore 23
      // 688: fload 21
      // 68a: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 68d: i2l
      // 68e: lstore 24
      // 690: fload 22
      // 692: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 695: i2l
      // 696: lstore 26
      // 698: lload 24
      // 69a: bipush 32
      // 69c: lshl
      // 69d: lload 26
      // 69f: ldc2_w 4294967295
      // 6a2: land
      // 6a3: lor
      // 6a4: invokestatic androidx/compose/ui/geometry/Offset.constructor-impl (J)J
      // 6a7: fload 6
      // 6a9: fstore 18
      // 6ab: fload 16
      // 6ad: fstore 19
      // 6af: bipush 0
      // 6b0: istore 20
      // 6b2: fload 18
      // 6b4: fstore 21
      // 6b6: fload 19
      // 6b8: fstore 22
      // 6ba: bipush 0
      // 6bb: istore 23
      // 6bd: fload 21
      // 6bf: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 6c2: i2l
      // 6c3: lstore 24
      // 6c5: fload 22
      // 6c7: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 6ca: i2l
      // 6cb: lstore 26
      // 6cd: lload 24
      // 6cf: bipush 32
      // 6d1: lshl
      // 6d2: lload 26
      // 6d4: ldc2_w 4294967295
      // 6d7: land
      // 6d8: lor
      // 6d9: invokestatic androidx/compose/ui/geometry/Offset.constructor-impl (J)J
      // 6dc: ldc_w 4.5
      // 6df: getstatic androidx/compose/ui/graphics/StrokeCap.Companion Landroidx/compose/ui/graphics/StrokeCap$Companion;
      // 6e2: invokevirtual androidx/compose/ui/graphics/StrokeCap$Companion.getRound-KaPHkGw ()I
      // 6e5: aconst_null
      // 6e6: fconst_0
      // 6e7: aconst_null
      // 6e8: bipush 0
      // 6e9: sipush 480
      // 6ec: aconst_null
      // 6ed: invokestatic androidx/compose/ui/graphics/drawscope/DrawScope.drawLine-NGM6Ib0$default (Landroidx/compose/ui/graphics/drawscope/DrawScope;JJJFILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;IILjava/lang/Object;)V
      // 6f0: aload 1
      // 6f1: getstatic com/auralys/desktop/poster/CardLook.INSTANCE Lcom/auralys/desktop/poster/CardLook;
      // 6f4: invokevirtual com/auralys/desktop/poster/CardLook.getFOAM-0d7_KjU ()J
      // 6f7: fload 5
      // 6f9: fstore 18
      // 6fb: fload 16
      // 6fd: fstore 19
      // 6ff: bipush 0
      // 700: istore 20
      // 702: fload 18
      // 704: fstore 21
      // 706: fload 19
      // 708: fstore 22
      // 70a: bipush 0
      // 70b: istore 23
      // 70d: fload 21
      // 70f: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 712: i2l
      // 713: lstore 24
      // 715: fload 22
      // 717: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 71a: i2l
      // 71b: lstore 26
      // 71d: lload 24
      // 71f: bipush 32
      // 721: lshl
      // 722: lload 26
      // 724: ldc2_w 4294967295
      // 727: land
      // 728: lor
      // 729: invokestatic androidx/compose/ui/geometry/Offset.constructor-impl (J)J
      // 72c: fload 17
      // 72e: fstore 18
      // 730: fload 16
      // 732: fstore 19
      // 734: bipush 0
      // 735: istore 20
      // 737: fload 18
      // 739: fstore 21
      // 73b: fload 19
      // 73d: fstore 22
      // 73f: bipush 0
      // 740: istore 23
      // 742: fload 21
      // 744: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 747: i2l
      // 748: lstore 24
      // 74a: fload 22
      // 74c: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 74f: i2l
      // 750: lstore 26
      // 752: lload 24
      // 754: bipush 32
      // 756: lshl
      // 757: lload 26
      // 759: ldc2_w 4294967295
      // 75c: land
      // 75d: lor
      // 75e: invokestatic androidx/compose/ui/geometry/Offset.constructor-impl (J)J
      // 761: ldc_w 4.5
      // 764: getstatic androidx/compose/ui/graphics/StrokeCap.Companion Landroidx/compose/ui/graphics/StrokeCap$Companion;
      // 767: invokevirtual androidx/compose/ui/graphics/StrokeCap$Companion.getRound-KaPHkGw ()I
      // 76a: aconst_null
      // 76b: fconst_0
      // 76c: aconst_null
      // 76d: bipush 0
      // 76e: sipush 480
      // 771: aconst_null
      // 772: invokestatic androidx/compose/ui/graphics/drawscope/DrawScope.drawLine-NGM6Ib0$default (Landroidx/compose/ui/graphics/drawscope/DrawScope;JJJFILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;IILjava/lang/Object;)V
      // 775: aload 1
      // 776: getstatic androidx/compose/ui/graphics/Color.Companion Landroidx/compose/ui/graphics/Color$Companion;
      // 779: invokevirtual androidx/compose/ui/graphics/Color$Companion.getBlack-0d7_KjU ()J
      // 77c: ldc_w 0.28
      // 77f: fconst_0
      // 780: fconst_0
      // 781: fconst_0
      // 782: bipush 14
      // 784: aconst_null
      // 785: invokestatic androidx/compose/ui/graphics/Color.copy-wmQWz5c$default (JFFFFILjava/lang/Object;)J
      // 788: ldc_w 9.5
      // 78b: fload 17
      // 78d: fstore 18
      // 78f: fload 16
      // 791: ldc_w 1.5
      // 794: fadd
      // 795: fstore 19
      // 797: bipush 0
      // 798: istore 20
      // 79a: fload 18
      // 79c: fstore 21
      // 79e: fload 19
      // 7a0: fstore 22
      // 7a2: bipush 0
      // 7a3: istore 23
      // 7a5: fload 21
      // 7a7: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 7aa: i2l
      // 7ab: lstore 24
      // 7ad: fload 22
      // 7af: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 7b2: i2l
      // 7b3: lstore 26
      // 7b5: lload 24
      // 7b7: bipush 32
      // 7b9: lshl
      // 7ba: lload 26
      // 7bc: ldc2_w 4294967295
      // 7bf: land
      // 7c0: lor
      // 7c1: invokestatic androidx/compose/ui/geometry/Offset.constructor-impl (J)J
      // 7c4: fconst_0
      // 7c5: aconst_null
      // 7c6: aconst_null
      // 7c7: bipush 0
      // 7c8: bipush 120
      // 7ca: aconst_null
      // 7cb: invokestatic androidx/compose/ui/graphics/drawscope/DrawScope.drawCircle-VaOC9Bg$default (Landroidx/compose/ui/graphics/drawscope/DrawScope;JFJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;IILjava/lang/Object;)V
      // 7ce: aload 1
      // 7cf: getstatic com/auralys/desktop/poster/CardLook.INSTANCE Lcom/auralys/desktop/poster/CardLook;
      // 7d2: invokevirtual com/auralys/desktop/poster/CardLook.getFOAM-0d7_KjU ()J
      // 7d5: ldc_w 7.8
      // 7d8: fload 17
      // 7da: fstore 18
      // 7dc: fload 16
      // 7de: fstore 19
      // 7e0: bipush 0
      // 7e1: istore 20
      // 7e3: fload 18
      // 7e5: fstore 21
      // 7e7: fload 19
      // 7e9: fstore 22
      // 7eb: bipush 0
      // 7ec: istore 23
      // 7ee: fload 21
      // 7f0: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 7f3: i2l
      // 7f4: lstore 24
      // 7f6: fload 22
      // 7f8: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 7fb: i2l
      // 7fc: lstore 26
      // 7fe: lload 24
      // 800: bipush 32
      // 802: lshl
      // 803: lload 26
      // 805: ldc2_w 4294967295
      // 808: land
      // 809: lor
      // 80a: invokestatic androidx/compose/ui/geometry/Offset.constructor-impl (J)J
      // 80d: fconst_0
      // 80e: aconst_null
      // 80f: aconst_null
      // 810: bipush 0
      // 811: bipush 120
      // 813: aconst_null
      // 814: invokestatic androidx/compose/ui/graphics/drawscope/DrawScope.drawCircle-VaOC9Bg$default (Landroidx/compose/ui/graphics/drawscope/DrawScope;JFJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;IILjava/lang/Object;)V
      // 817: getstatic com/auralys/desktop/poster/PosterGeometry.INSTANCE Lcom/auralys/desktop/poster/PosterGeometry;
      // 81a: aload 3
      // 81b: invokevirtual com/auralys/desktop/poster/PosterGeometry.shownDuration (Lcom/auralys/desktop/poster/PosterSong;)I
      // 81e: istore 18
      // 820: iload 18
      // 822: i2f
      // 823: fload 15
      // 825: fmul
      // 826: f2i
      // 827: istore 19
      // 829: aload 0
      // 82a: getfield com/auralys/desktop/poster/CardPainter.measurer Landroidx/compose/ui/text/TextMeasurer;
      // 82d: getstatic com/auralys/desktop/poster/PosterGeometry.INSTANCE Lcom/auralys/desktop/poster/PosterGeometry;
      // 830: iload 19
      // 832: invokevirtual com/auralys/desktop/poster/PosterGeometry.clock (I)Ljava/lang/String;
      // 835: aload 0
      // 836: getfield com/auralys/desktop/poster/CardPainter.clockStyle Landroidx/compose/ui/text/TextStyle;
      // 839: bipush 0
      // 83a: bipush 0
      // 83b: bipush 0
      // 83c: bipush 0
      // 83d: bipush 120
      // 83f: bipush 0
      // 840: bipush 0
      // 841: bipush 13
      // 843: aconst_null
      // 844: invokestatic androidx/compose/ui/unit/ConstraintsKt.Constraints$default (IIIIILjava/lang/Object;)J
      // 847: aconst_null
      // 848: aconst_null
      // 849: aconst_null
      // 84a: bipush 0
      // 84b: sipush 988
      // 84e: aconst_null
      // 84f: invokestatic androidx/compose/ui/text/TextMeasurer.measure-wNUYSr0$default (Landroidx/compose/ui/text/TextMeasurer;Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;IZIJLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;ZILjava/lang/Object;)Landroidx/compose/ui/text/TextLayoutResult;
      // 852: astore 20
      // 854: aload 0
      // 855: getfield com/auralys/desktop/poster/CardPainter.measurer Landroidx/compose/ui/text/TextMeasurer;
      // 858: getstatic com/auralys/desktop/poster/PosterGeometry.INSTANCE Lcom/auralys/desktop/poster/PosterGeometry;
      // 85b: iload 18
      // 85d: iload 19
      // 85f: isub
      // 860: invokevirtual com/auralys/desktop/poster/PosterGeometry.clock (I)Ljava/lang/String;
      // 863: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "-\u0001" ]
      // 868: aload 0
      // 869: getfield com/auralys/desktop/poster/CardPainter.clockStyle Landroidx/compose/ui/text/TextStyle;
      // 86c: bipush 0
      // 86d: bipush 0
      // 86e: bipush 0
      // 86f: bipush 0
      // 870: bipush 120
      // 872: bipush 0
      // 873: bipush 0
      // 874: bipush 13
      // 876: aconst_null
      // 877: invokestatic androidx/compose/ui/unit/ConstraintsKt.Constraints$default (IIIIILjava/lang/Object;)J
      // 87a: aconst_null
      // 87b: aconst_null
      // 87c: aconst_null
      // 87d: bipush 0
      // 87e: sipush 988
      // 881: aconst_null
      // 882: invokestatic androidx/compose/ui/text/TextMeasurer.measure-wNUYSr0$default (Landroidx/compose/ui/text/TextMeasurer;Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;IZIJLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;ZILjava/lang/Object;)Landroidx/compose/ui/text/TextLayoutResult;
      // 885: astore 21
      // 887: aload 1
      // 888: aload 20
      // 88a: getstatic com/auralys/desktop/poster/CardLook.INSTANCE Lcom/auralys/desktop/poster/CardLook;
      // 88d: invokevirtual com/auralys/desktop/poster/CardLook.getMUTED-0d7_KjU ()J
      // 890: ldc_w 0.85
      // 893: fconst_0
      // 894: fconst_0
      // 895: fconst_0
      // 896: bipush 14
      // 898: aconst_null
      // 899: invokestatic androidx/compose/ui/graphics/Color.copy-wmQWz5c$default (JFFFFILjava/lang/Object;)J
      // 89c: fload 5
      // 89e: fstore 22
      // 8a0: ldc_w 196.0
      // 8a3: fstore 23
      // 8a5: bipush 0
      // 8a6: istore 24
      // 8a8: fload 22
      // 8aa: fstore 25
      // 8ac: fload 23
      // 8ae: fstore 26
      // 8b0: bipush 0
      // 8b1: istore 27
      // 8b3: fload 25
      // 8b5: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 8b8: i2l
      // 8b9: lstore 28
      // 8bb: fload 26
      // 8bd: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 8c0: i2l
      // 8c1: lstore 30
      // 8c3: lload 28
      // 8c5: bipush 32
      // 8c7: lshl
      // 8c8: lload 30
      // 8ca: ldc2_w 4294967295
      // 8cd: land
      // 8ce: lor
      // 8cf: invokestatic androidx/compose/ui/geometry/Offset.constructor-impl (J)J
      // 8d2: fconst_0
      // 8d3: aconst_null
      // 8d4: aconst_null
      // 8d5: aconst_null
      // 8d6: bipush 0
      // 8d7: sipush 248
      // 8da: aconst_null
      // 8db: invokestatic androidx/compose/ui/text/TextPainterKt.drawText-d8-rzKo$default (Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/text/TextLayoutResult;JJFLandroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/drawscope/DrawStyle;IILjava/lang/Object;)V
      // 8de: aload 1
      // 8df: aload 21
      // 8e1: getstatic com/auralys/desktop/poster/CardLook.INSTANCE Lcom/auralys/desktop/poster/CardLook;
      // 8e4: invokevirtual com/auralys/desktop/poster/CardLook.getMUTED-0d7_KjU ()J
      // 8e7: ldc_w 0.85
      // 8ea: fconst_0
      // 8eb: fconst_0
      // 8ec: fconst_0
      // 8ed: bipush 14
      // 8ef: aconst_null
      // 8f0: invokestatic androidx/compose/ui/graphics/Color.copy-wmQWz5c$default (JFFFFILjava/lang/Object;)J
      // 8f3: fload 6
      // 8f5: aload 21
      // 8f7: invokevirtual androidx/compose/ui/text/TextLayoutResult.getSize-YbymL2g ()J
      // 8fa: lstore 22
      // 8fc: bipush 0
      // 8fd: istore 24
      // 8ff: lload 22
      // 901: lstore 25
      // 903: bipush 0
      // 904: istore 27
      // 906: lload 25
      // 908: bipush 32
      // 90a: lshr
      // 90b: l2i
      // 90c: nop
      // 90d: i2f
      // 90e: fsub
      // 90f: fstore 22
      // 911: ldc_w 196.0
      // 914: fstore 23
      // 916: bipush 0
      // 917: istore 24
      // 919: fload 22
      // 91b: fstore 25
      // 91d: fload 23
      // 91f: fstore 26
      // 921: bipush 0
      // 922: istore 27
      // 924: fload 25
      // 926: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 929: i2l
      // 92a: lstore 28
      // 92c: fload 26
      // 92e: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 931: i2l
      // 932: lstore 30
      // 934: lload 28
      // 936: bipush 32
      // 938: lshl
      // 939: lload 30
      // 93b: ldc2_w 4294967295
      // 93e: land
      // 93f: lor
      // 940: invokestatic androidx/compose/ui/geometry/Offset.constructor-impl (J)J
      // 943: fconst_0
      // 944: aconst_null
      // 945: aconst_null
      // 946: aconst_null
      // 947: bipush 0
      // 948: sipush 248
      // 94b: aconst_null
      // 94c: invokestatic androidx/compose/ui/text/TextPainterKt.drawText-d8-rzKo$default (Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/text/TextLayoutResult;JJFLandroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/drawscope/DrawStyle;IILjava/lang/Object;)V
      // 94f: ldc_w 252.0
      // 952: fstore 22
      // 954: aload 0
      // 955: aload 1
      // 956: ldc_w -92.0
      // 959: fload 22
      // 95b: bipush 1
      // 95c: invokespecial com/auralys/desktop/poster/CardPainter.drawTriangles (Landroidx/compose/ui/graphics/drawscope/DrawScope;FFZ)V
      // 95f: aload 0
      // 960: aload 1
      // 961: fconst_0
      // 962: fload 22
      // 964: invokespecial com/auralys/desktop/poster/CardPainter.drawPause (Landroidx/compose/ui/graphics/drawscope/DrawScope;FF)V
      // 967: aload 0
      // 968: aload 1
      // 969: ldc_w 92.0
      // 96c: fload 22
      // 96e: bipush 0
      // 96f: invokespecial com/auralys/desktop/poster/CardPainter.drawTriangles (Landroidx/compose/ui/graphics/drawscope/DrawScope;FFZ)V
      // 972: ldc_w 300.0
      // 975: fstore 23
      // 977: aload 0
      // 978: aload 1
      // 979: fload 5
      // 97b: ldc_w 4.0
      // 97e: fadd
      // 97f: fload 23
      // 981: bipush 1
      // 982: invokespecial com/auralys/desktop/poster/CardPainter.drawSpeaker (Landroidx/compose/ui/graphics/drawscope/DrawScope;FFI)V
      // 985: aload 0
      // 986: aload 1
      // 987: fload 6
      // 989: ldc_w 16.0
      // 98c: fsub
      // 98d: fload 23
      // 98f: bipush 2
      // 990: invokespecial com/auralys/desktop/poster/CardPainter.drawSpeaker (Landroidx/compose/ui/graphics/drawscope/DrawScope;FFI)V
      // 993: fload 5
      // 995: ldc_w 38.0
      // 998: fadd
      // 999: fstore 24
      // 99b: fload 6
      // 99d: ldc_w 40.0
      // 9a0: fsub
      // 9a1: fstore 25
      // 9a3: ldc_w 0.42
      // 9a6: getstatic com/auralys/desktop/poster/PosterGeometry.INSTANCE Lcom/auralys/desktop/poster/PosterGeometry;
      // 9a9: aload 3
      // 9aa: invokevirtual com/auralys/desktop/poster/PosterSong.getId ()Ljava/lang/String;
      // 9ad: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001v" ]
      // 9b2: invokevirtual com/auralys/desktop/poster/PosterGeometry.progressOf (Ljava/lang/String;)F
      // 9b5: ldc_w 0.4
      // 9b8: fmul
      // 9b9: fadd
      // 9ba: fstore 26
      // 9bc: aload 1
      // 9bd: getstatic com/auralys/desktop/poster/CardLook.INSTANCE Lcom/auralys/desktop/poster/CardLook;
      // 9c0: invokevirtual com/auralys/desktop/poster/CardLook.getFOAM-0d7_KjU ()J
      // 9c3: ldc_w 0.26
      // 9c6: fconst_0
      // 9c7: fconst_0
      // 9c8: fconst_0
      // 9c9: bipush 14
      // 9cb: aconst_null
      // 9cc: invokestatic androidx/compose/ui/graphics/Color.copy-wmQWz5c$default (JFFFFILjava/lang/Object;)J
      // 9cf: fload 24
      // 9d1: fstore 27
      // 9d3: fload 23
      // 9d5: fstore 28
      // 9d7: bipush 0
      // 9d8: istore 29
      // 9da: fload 27
      // 9dc: fstore 30
      // 9de: fload 28
      // 9e0: fstore 31
      // 9e2: bipush 0
      // 9e3: istore 32
      // 9e5: fload 30
      // 9e7: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 9ea: i2l
      // 9eb: lstore 33
      // 9ed: fload 31
      // 9ef: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 9f2: i2l
      // 9f3: lstore 35
      // 9f5: lload 33
      // 9f7: bipush 32
      // 9f9: lshl
      // 9fa: lload 35
      // 9fc: ldc2_w 4294967295
      // 9ff: land
      // a00: lor
      // a01: invokestatic androidx/compose/ui/geometry/Offset.constructor-impl (J)J
      // a04: fload 25
      // a06: fstore 27
      // a08: fload 23
      // a0a: fstore 28
      // a0c: bipush 0
      // a0d: istore 29
      // a0f: fload 27
      // a11: fstore 30
      // a13: fload 28
      // a15: fstore 31
      // a17: bipush 0
      // a18: istore 32
      // a1a: fload 30
      // a1c: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // a1f: i2l
      // a20: lstore 33
      // a22: fload 31
      // a24: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // a27: i2l
      // a28: lstore 35
      // a2a: lload 33
      // a2c: bipush 32
      // a2e: lshl
      // a2f: lload 35
      // a31: ldc2_w 4294967295
      // a34: land
      // a35: lor
      // a36: invokestatic androidx/compose/ui/geometry/Offset.constructor-impl (J)J
      // a39: ldc_w 4.0
      // a3c: getstatic androidx/compose/ui/graphics/StrokeCap.Companion Landroidx/compose/ui/graphics/StrokeCap$Companion;
      // a3f: invokevirtual androidx/compose/ui/graphics/StrokeCap$Companion.getRound-KaPHkGw ()I
      // a42: aconst_null
      // a43: fconst_0
      // a44: aconst_null
      // a45: bipush 0
      // a46: sipush 480
      // a49: aconst_null
      // a4a: invokestatic androidx/compose/ui/graphics/drawscope/DrawScope.drawLine-NGM6Ib0$default (Landroidx/compose/ui/graphics/drawscope/DrawScope;JJJFILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;IILjava/lang/Object;)V
      // a4d: aload 1
      // a4e: getstatic com/auralys/desktop/poster/CardLook.INSTANCE Lcom/auralys/desktop/poster/CardLook;
      // a51: invokevirtual com/auralys/desktop/poster/CardLook.getFOAM-0d7_KjU ()J
      // a54: ldc_w 0.92
      // a57: fconst_0
      // a58: fconst_0
      // a59: fconst_0
      // a5a: bipush 14
      // a5c: aconst_null
      // a5d: invokestatic androidx/compose/ui/graphics/Color.copy-wmQWz5c$default (JFFFFILjava/lang/Object;)J
      // a60: fload 24
      // a62: fstore 27
      // a64: fload 23
      // a66: fstore 28
      // a68: bipush 0
      // a69: istore 29
      // a6b: fload 27
      // a6d: fstore 30
      // a6f: fload 28
      // a71: fstore 31
      // a73: bipush 0
      // a74: istore 32
      // a76: fload 30
      // a78: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // a7b: i2l
      // a7c: lstore 33
      // a7e: fload 31
      // a80: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // a83: i2l
      // a84: lstore 35
      // a86: lload 33
      // a88: bipush 32
      // a8a: lshl
      // a8b: lload 35
      // a8d: ldc2_w 4294967295
      // a90: land
      // a91: lor
      // a92: invokestatic androidx/compose/ui/geometry/Offset.constructor-impl (J)J
      // a95: fload 24
      // a97: fload 25
      // a99: fload 24
      // a9b: fsub
      // a9c: fload 26
      // a9e: fmul
      // a9f: fadd
      // aa0: fstore 27
      // aa2: fload 23
      // aa4: fstore 28
      // aa6: bipush 0
      // aa7: istore 29
      // aa9: fload 27
      // aab: fstore 30
      // aad: fload 28
      // aaf: fstore 31
      // ab1: bipush 0
      // ab2: istore 32
      // ab4: fload 30
      // ab6: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // ab9: i2l
      // aba: lstore 33
      // abc: fload 31
      // abe: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // ac1: i2l
      // ac2: lstore 35
      // ac4: lload 33
      // ac6: bipush 32
      // ac8: lshl
      // ac9: lload 35
      // acb: ldc2_w 4294967295
      // ace: land
      // acf: lor
      // ad0: invokestatic androidx/compose/ui/geometry/Offset.constructor-impl (J)J
      // ad3: ldc_w 4.0
      // ad6: getstatic androidx/compose/ui/graphics/StrokeCap.Companion Landroidx/compose/ui/graphics/StrokeCap$Companion;
      // ad9: invokevirtual androidx/compose/ui/graphics/StrokeCap$Companion.getRound-KaPHkGw ()I
      // adc: aconst_null
      // add: fconst_0
      // ade: aconst_null
      // adf: bipush 0
      // ae0: sipush 480
      // ae3: aconst_null
      // ae4: invokestatic androidx/compose/ui/graphics/drawscope/DrawScope.drawLine-NGM6Ib0$default (Landroidx/compose/ui/graphics/drawscope/DrawScope;JJJFILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;IILjava/lang/Object;)V
      // ae7: return
   }

   private fun DrawScope.drawWave(x: Float, y: Float, color: Color) {
      val p: Path = SkiaBackedPath_skikoKt.Path();
      p.moveTo(x - 7.0F, y);
      var xx: Float = x - 7.0F;

      while (xx < x + 7.0F) {
         p.lineTo(++xx, y + (float)Math.sin((double)((xx - (x - 7.0F)) / 7.0F) * Math.PI) * 3.4F);
      }

      DrawScope.drawPath-LG529CI$default(
         `$this$drawWave_u2dg2O1Hgs`,
         p,
         color,
         0.0F,
         (new Stroke(2.2F, 0.0F, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), null, 18, null)) as DrawStyle,
         null,
         0,
         52,
         null
      );
   }

   private fun DrawScope.drawHeart(x: Float, y: Float, r: Float) {
      val var6: Path = SkiaBackedPath_skikoKt.Path();
      var6.moveTo(x, y - 0.42F * r);
      var6.cubicTo(x + 0.12F * r, y - 0.98F * r, x + r, y - 0.98F * r, x + r, y - 0.28F * r);
      var6.cubicTo(x + r, y + 0.34F * r, x + 0.3F * r, y + 0.7F * r, x, y + r);
      var6.cubicTo(x - 0.3F * r, y + 0.7F * r, x - r, y + 0.34F * r, x - r, y - 0.28F * r);
      var6.cubicTo(x - r, y - 0.98F * r, x - 0.12F * r, y - 0.98F * r, x, y - 0.42F * r);
      var6.close();
      DrawScope.drawPath-LG529CI$default(
         `$this$drawHeart`,
         var6,
         Color.copy-wmQWz5c$default(CardLook.INSTANCE.getFOAM-0d7_KjU(), 0.85F, 0.0F, 0.0F, 0.0F, 14, null),
         0.0F,
         (new Stroke(2.8F, 0.0F, 0, StrokeJoin.Companion.getRound-LxFBmk8(), null, 22, null)) as DrawStyle,
         null,
         0,
         52,
         null
      );
   }

   private fun DrawScope.drawTriangles(cx: Float, cy: Float, left: Boolean) {
      val d: Float = if (left) -1.0F else 1.0F;

      for (int k = 0; k < 2; k++) {
         val x0: Float = cx - d * 22.0F + d * k * 21.0F;
         val var9: Path = SkiaBackedPath_skikoKt.Path();
         var9.moveTo(x0 - d * 11.0F, cy - 14.0F);
         var9.lineTo(x0 + d * 11.0F, cy);
         var9.lineTo(x0 - d * 11.0F, cy + 14.0F);
         var9.close();
         DrawScope.drawPath-LG529CI$default(
            `$this$drawTriangles`, var9, CardLook.INSTANCE.getFOAM-0d7_KjU(), 0.0F, Fill.INSTANCE as DrawStyle, null, 0, 52, null
         );
         DrawScope.drawPath-LG529CI$default(
            `$this$drawTriangles`,
            var9,
            CardLook.INSTANCE.getFOAM-0d7_KjU(),
            0.0F,
            (new Stroke(3.2F, 0.0F, 0, StrokeJoin.Companion.getRound-LxFBmk8(), null, 22, null)) as DrawStyle,
            null,
            0,
            52,
            null
         );
      }
   }

   private fun DrawScope.drawPause(cx: Float, cy: Float) {
      DrawScope.drawRoundRect-u-Aw5IA$default(
         `$this$drawPause`,
         CardLook.INSTANCE.getFOAM-0d7_KjU(),
         Offset.constructor-impl(
            (long)java.lang.Float.floatToRawIntBits(cx - 17.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(cy - 19.0F) and 4294967295L
         ),
         Size.constructor-impl((long)java.lang.Float.floatToRawIntBits(12.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(38.0F) and 4294967295L),
         CornerRadius.constructor-impl((long)java.lang.Float.floatToRawIntBits(3.6F) shl 32 or (long)java.lang.Float.floatToRawIntBits(3.6F) and 4294967295L),
         null,
         0.0F,
         null,
         0,
         240,
         null
      );
      DrawScope.drawRoundRect-u-Aw5IA$default(
         `$this$drawPause`,
         CardLook.INSTANCE.getFOAM-0d7_KjU(),
         Offset.constructor-impl(
            (long)java.lang.Float.floatToRawIntBits(cx + 5.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(cy - 19.0F) and 4294967295L
         ),
         Size.constructor-impl((long)java.lang.Float.floatToRawIntBits(12.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(38.0F) and 4294967295L),
         CornerRadius.constructor-impl((long)java.lang.Float.floatToRawIntBits(3.6F) shl 32 or (long)java.lang.Float.floatToRawIntBits(3.6F) and 4294967295L),
         null,
         0.0F,
         null,
         0,
         240,
         null
      );
   }

   private fun DrawScope.drawSpeaker(x: Float, cy: Float, waves: Int) {
      val w: Path = SkiaBackedPath_skikoKt.Path();
      w.moveTo(x, cy - 4.5F);
      w.lineTo(x + 5.0F, cy - 4.5F);
      w.lineTo(x + 12.0F, cy - 10.5F);
      w.lineTo(x + 12.0F, cy + 10.5F);
      w.lineTo(x + 5.0F, cy + 4.5F);
      w.lineTo(x, cy + 4.5F);
      w.close();
      DrawScope.drawPath-LG529CI$default(
         `$this$drawSpeaker`,
         w,
         Color.copy-wmQWz5c$default(CardLook.INSTANCE.getFOAM-0d7_KjU(), 0.9F, 0.0F, 0.0F, 0.0F, 14, null),
         0.0F,
         Fill.INSTANCE as DrawStyle,
         null,
         0,
         52,
         null
      );
      DrawScope.drawPath-LG529CI$default(
         `$this$drawSpeaker`,
         w,
         Color.copy-wmQWz5c$default(CardLook.INSTANCE.getFOAM-0d7_KjU(), 0.9F, 0.0F, 0.0F, 0.0F, 14, null),
         0.0F,
         (new Stroke(1.8F, 0.0F, 0, StrokeJoin.Companion.getRound-LxFBmk8(), null, 22, null)) as DrawStyle,
         null,
         0,
         52,
         null
      );
      var var12: Int = 1;
      if (1 <= waves) {
         while (true) {
            val rr: Float = 6.0F + var12 * 4.5F;
            val var9: Path = SkiaBackedPath_skikoKt.Path();
            var9.arcTo(new androidx.compose.ui.geometry.Rect(x + 12.0F - rr * 0.35F, cy - rr, x + 12.0F + rr * 1.65F, cy + rr), -48.0F, 96.0F, true);
            DrawScope.drawPath-LG529CI$default(
               `$this$drawSpeaker`,
               var9,
               Color.copy-wmQWz5c$default(CardLook.INSTANCE.getFOAM-0d7_KjU(), 0.9F, 0.0F, 0.0F, 0.0F, 14, null),
               0.0F,
               (new Stroke(2.2F, 0.0F, StrokeCap.Companion.getRound-KaPHkGw(), 0, null, 26, null)) as DrawStyle,
               null,
               0,
               52,
               null
            );
            if (var12 == waves) {
               break;
            }

            var12++;
         }
      }
   }

   public fun drawHandles(scope: DrawScope, pose: CardPose, st: CardStyle) {
      val nc: Canvas = SkiaBackedCanvas_skikoKt.getSkiaCanvas(scope.getDrawContext().getCanvas());
      val m: FloatArray = PosterGeometry.cardMatrix$default(PosterGeometry.INSTANCE, pose, st.getCamera(), 0.0F, 4, null);
      nc.save();
      nc.concat-K5cbt0w(this.matrix33-IdsEl9E(m));
      val `$this$drawHandles_u24lambda_u240`: DrawScope = scope;
      val r: Float = st.getRadius();
      DrawScope.drawRoundRect-u-Aw5IA$default(
         scope,
         Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.45F, 0.0F, 0.0F, 0.0F, 14, null),
         Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(-229.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(-339.0F) and 4294967295L),
         Size.constructor-impl((long)java.lang.Float.floatToRawIntBits(458.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(678.0F) and 4294967295L),
         CornerRadius.constructor-impl(
            (long)java.lang.Float.floatToRawIntBits(r + 9.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(r + 9.0F) and 4294967295L
         ),
         (new Stroke(6.0F, 0.0F, 0, 0, null, 30, null)) as DrawStyle,
         0.0F,
         null,
         0,
         224,
         null
      );
      DrawScope.drawRoundRect-u-Aw5IA$default(
         scope,
         Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.92F, 0.0F, 0.0F, 0.0F, 14, null),
         Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(-227.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(-337.0F) and 4294967295L),
         Size.constructor-impl((long)java.lang.Float.floatToRawIntBits(454.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(674.0F) and 4294967295L),
         CornerRadius.constructor-impl(
            (long)java.lang.Float.floatToRawIntBits(r + 7.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(r + 7.0F) and 4294967295L
         ),
         (new Stroke(3.2F, 0.0F, 0, 0, null, 30, null)) as DrawStyle,
         0.0F,
         null,
         0,
         224,
         null
      );

      for (Pair var37 : CollectionsKt.listOf(
         new Pair[]{TuplesKt.to(-220.0F, -330.0F), TuplesKt.to(220.0F, -330.0F), TuplesKt.to(220.0F, 330.0F), TuplesKt.to(-220.0F, 330.0F)}
      )) {
         val var43: Float = (var37.component1() as java.lang.Number).floatValue();
         val cy: Float = (var37.component2() as java.lang.Number).floatValue();
         DrawScope.drawCircle-VaOC9Bg$default(
            `$this$drawHandles_u24lambda_u240`,
            Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.45F, 0.0F, 0.0F, 0.0F, 14, null),
            11.0F,
            Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(var43) shl 32 or (long)java.lang.Float.floatToRawIntBits(cy) and 4294967295L),
            0.0F,
            null,
            null,
            0,
            120,
            null
         );
         DrawScope.drawCircle-VaOC9Bg$default(
            `$this$drawHandles_u24lambda_u240`,
            Color.Companion.getWhite-0d7_KjU(),
            8.0F,
            Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(var43) shl 32 or (long)java.lang.Float.floatToRawIntBits(cy) and 4294967295L),
            0.0F,
            null,
            null,
            0,
            120,
            null
         );
      }

      nc.restore();
   }

   public override fun close() {
      this.coverShadow.close();
      this.rimGlowPaint.close();
      this.rimGlowLite.close();
   }

   @JvmStatic
   fun `shadow$silhouette`(`$front`: FloatArray, ox: Float, oy: Float): org.jetbrains.skia.Path {
      val p: PathBuilder = new PathBuilder();
      val n: Int = `$front`.length / 2;

      for (int i = 0; i < n; i++) {
         val x: Float = `$front`[i * 2] + ox;
         val y: Float = `$front`[i * 2 + 1] + oy;
         if (i == 0) {
            p.moveTo(x, y);
         } else {
            p.lineTo(x, y);
         }
      }

      p.closePath();
      return p.detach();
   }

   @JvmStatic
   fun `shadow$cast`(sk: Canvas, `$front`: FloatArray, ox: Float, oy: Float, sigma: Float, color: Long, alpha: Float) {
      label25: {
         val var8: AutoCloseable = (new Paint()) as AutoCloseable;
         var var9: java.lang.Throwable = null;

         try {
            try {
               val paint: Paint = var8 as Paint;
               (var8 as Paint).setColor(ColorKt.toArgb-8_81llA(Color.copy-wmQWz5c$default(color, alpha, 0.0F, 0.0F, 0.0F, 14, null)));
               if (sigma > 0.5F) {
                  paint.setMaskFilter(MaskFilter.Companion.makeBlur(FilterBlurMode.NORMAL, sigma, true));
               }

               val var16: Canvas = sk.drawPath(shadow$silhouette(`$front`, ox, oy), paint);
            } catch (var12: java.lang.Throwable) {
               var9 = var12;
               throw var12;
            }
         } catch (var13: java.lang.Throwable) {
            AutoCloseableKt.closeFinally(var8, var9);
         }

         AutoCloseableKt.closeFinally(var8, null);
      }
   }

   @JvmStatic
   fun `glass$lambda$0$pane`(slide: Float, skew: Float, x0: Float, x1: Float): Path {
      val var4: Path = SkiaBackedPath_skikoKt.Path();
      var4.moveTo(x0 + slide, -330.0F);
      var4.lineTo(x1 + slide, -330.0F);
      var4.lineTo(x1 + slide - skew * (150.0F - -330.0F), 150.0F);
      var4.lineTo(x0 + slide - skew * (150.0F - -330.0F), 150.0F);
      var4.close();
      return var4;
   }
}
