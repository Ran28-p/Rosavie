package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.awt.BasicStroke
import java.awt.Color
import java.awt.Graphics2D
import java.awt.RenderingHints
import java.awt.Shape
import java.awt.geom.Path2D
import java.awt.image.BufferedImage
import java.io.File
import javax.imageio.ImageIO
import kotlin.enums.EnumEntries
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nTaskbarThumbsWin32.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskbarThumbsWin32.kt\ncom/auralys/desktop/ThumbGlyphs\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,553:1\n1#2:554\n2208#3,2:555\n2208#3,2:557\n2210#3:562\n2210#3:563\n16239#4,3:559\n*S KotlinDebug\n*F\n+ 1 TaskbarThumbsWin32.kt\ncom/auralys/desktop/ThumbGlyphs\n*L\n186#1:555,2\n187#1:557,2\n187#1:562\n186#1:563\n190#1:559,3\n*E\n"])
public object ThumbGlyphs {
   private fun heart(): Path2D {
      val var1: java.awt.geom.Path2D.Double = new java.awt.geom.Path2D.Double();
      var1.moveTo(12.0, 21.35);
      var1.lineTo(10.55, 20.03);
      var1.curveTo(5.4, 15.36, 2.0, 12.28, 2.0, 8.5);
      var1.curveTo(2.0, 5.42, 4.42, 3.0, 7.5, 3.0);
      var1.curveTo(9.24, 3.0, 10.91, 3.81, 12.0, 5.09);
      var1.curveTo(13.09, 3.81, 14.76, 3.0, 16.5, 3.0);
      var1.curveTo(19.58, 3.0, 22.0, 5.42, 22.0, 8.5);
      var1.curveTo(22.0, 12.28, 18.6, 15.36, 13.45, 20.04);
      var1.lineTo(12.0, 21.35);
      var1.closePath();
      return var1;
   }

   private fun triangle(x1: Double, y1: Double, x2: Double, y2: Double, x3: Double, y3: Double): Path2D {
      val var13: java.awt.geom.Path2D.Double = new java.awt.geom.Path2D.Double();
      var13.moveTo(x1, y1);
      var13.lineTo(x2, y2);
      var13.lineTo(x3, y3);
      var13.closePath();
      return var13;
   }

   private fun shapeOf(icon: ThumbIcon): Shape {
      var var10000: Shape;
      switch (ThumbGlyphs.WhenMappings.$EnumSwitchMapping$0[icon.ordinal()]) {
         case 1:
         case 2:
            var10000 = this.heart();
            break;
         case 3:
            val var6: java.awt.geom.Path2D.Double = new java.awt.geom.Path2D.Double();
            var6.append(new java.awt.geom.Rectangle2D.Double(5.0, 5.0, 2.4, 14.0), false);
            var6.append(INSTANCE.triangle(19.0, 5.0, 9.0, 12.0, 19.0, 19.0), false);
            var10000 = var6;
            break;
         case 4:
            val var5: java.awt.geom.Path2D.Double = new java.awt.geom.Path2D.Double();
            var5.append(new java.awt.geom.Rectangle2D.Double(16.6, 5.0, 2.4, 14.0), false);
            var5.append(INSTANCE.triangle(5.0, 5.0, 15.0, 12.0, 5.0, 19.0), false);
            var10000 = var5;
            break;
         case 5:
            var10000 = this.triangle(7.0, 4.5, 7.0, 19.5, 20.0, 12.0);
            break;
         case 6:
            val var2: java.awt.geom.Path2D.Double = new java.awt.geom.Path2D.Double();
            var2.append(new java.awt.geom.Rectangle2D.Double(6.0, 5.0, 4.0, 14.0), false);
            var2.append(new java.awt.geom.Rectangle2D.Double(14.0, 5.0, 4.0, 14.0), false);
            var10000 = var2;
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      return var10000;
   }

   public fun render(icon: ThumbIcon, size: Int, darkGlyph: Boolean): IntArray {
      label32: {
         val img: BufferedImage = new BufferedImage(size, size, 2);
         val g: Graphics2D = img.createGraphics();

         var shape: Shape;
         try {
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
            g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            g.scale((double)size / 24.0, (double)size / 24.0);
            g.setColor(if (darkGlyph) new Color(32, 32, 32) else Color.WHITE);
            shape = this.shapeOf(icon);
            if (icon === ThumbIcon.HEART_OUTLINE) {
               g.setStroke(new BasicStroke(2.1F, 1, 1));
               g.draw(shape);
            } else {
               g.fill(shape);
            }
         } catch (var10: java.lang.Throwable) {
            g.dispose();
         }

         g.dispose();

         val var7: Byte;
         val var12: Any;
         while (shape < var7) {
            ((Object[])var12)[shape] = img.getRGB(shape % size, shape / size);
            shape++;
         }

         return (int[])var12;
      }
   }

   public fun premultiply(argb: Int): Int {
      val a: Int = argb ushr 24;
      if (argb ushr 24 == 255) {
         return argb;
      } else {
         return if (a == 0)
            0
            else
            a shl 24 or premultiply$c(a, argb shr 16 and 255) shl 16 or premultiply$c(a, argb shr 8 and 255) shl 8 or premultiply$c(a, argb and 255);
      }
   }

   public fun sheet(out: File) {
      val sizes: java.util.List = CollectionsKt.listOf(new Integer[]{16, 20, 24, 32});
      val var42: EnumEntries = ThumbIcon.getEntries();
      val zoom: Int = 4;
      val cell: Int = 32 * 4 + 12;
      val w: Int = var42.size() * (32 * 4 + 12) + 12;
      val h: Int = 2 * (sizes.size() * (32 * 4 + 12) / 2 + 40);
      val img: BufferedImage = new BufferedImage(w, h, 2);
      val g: Graphics2D = img.createGraphics();
      var y: Int = 0;

      for (boolean dark : CollectionsKt.listOf(new java.lang.Boolean[]{false, true})) {
         g.setColor(if (var43) new Color(230, 230, 230) else new Color(43, 43, 43));
         g.fillRect(0, y, w, h / 2);
         val `$this$forEachIndexed$iv`: java.lang.Iterable = sizes;
         var `index$iv`: Int = 0;

         for (Object item$iv : $this$forEachIndexed$iv) {
            val var18: Int = `index$iv`++;
            if (var18 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            val size: Int = (`item$iv` as java.lang.Number).intValue();
            val row: Int = var18;
            val `$this$forEachIndexed$ivx`: java.lang.Iterable = var42 as java.lang.Iterable;
            var `index$ivx`: Int = 0;

            for (Object item$ivx : $this$forEachIndexed$ivx) {
               val var27: Int = `index$ivx`++;
               if (var27 < 0) {
                  CollectionsKt.throwIndexOverflow();
               }

               val px: IntArray = INSTANCE.render(`item$ivx` as ThumbIcon, size, var43);
               val small: BufferedImage = new BufferedImage(size, size, 2);
               var `index$ivxx`: Int = 0;

               for (int item$ivxx : px) {
                  val i: Int = `index$ivxx`++;
                  small.setRGB(i % size, i / size, `item$ivxx`);
               }

               g.drawImage(small, 12 + var27 * cell, y + 8 + row * (cell / 2), size * zoom / 2, size * zoom / 2, null);
            }
         }

         y += h / 2;
      }

      g.dispose();
      val var46: File = out.getParentFile();
      if (var46 != null) {
         var46.mkdirs();
      }

      ImageIO.write(img, "png", out);
   }

   @JvmStatic
   fun `premultiply$c`(a: Int, v: Int): Int {
      return (v * a + 127) / 255;
   }
}
