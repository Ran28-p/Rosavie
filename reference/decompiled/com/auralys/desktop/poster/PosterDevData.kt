package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred
import com.metrolist.innertube.models.Artist
import com.metrolist.innertube.models.SongItem
import java.awt.BasicStroke
import java.awt.Color
import java.awt.Font
import java.awt.GradientPaint
import java.awt.Graphics2D
import java.awt.Polygon
import java.awt.RenderingHints
import java.awt.image.BufferedImage
import java.io.File
import java.util.ArrayList
import javax.imageio.ImageIO
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nPosterDevData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PosterDevData.kt\ncom/auralys/desktop/poster/PosterDevData\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,131:1\n1745#2:132\n1820#2,3:133\n1745#2:136\n1820#2,3:137\n1#3:140\n*S KotlinDebug\n*F\n+ 1 PosterDevData.kt\ncom/auralys/desktop/poster/PosterDevData\n*L\n45#1:132\n45#1:133,3\n51#1:136\n51#1:137,3\n*E\n"])
internal object PosterDevData {
   private final val dir: File
   public final val titles: List<Pair<String, String>> =
      CollectionsKt.listOf(
         new Pair[]{
            TuplesKt.to("Lampu Kota", "Kelana"),
            TuplesKt.to("Angin Malam", "Senja Band"),
            TuplesKt.to("Selembar Senja", "Lintang"),
            TuplesKt.to("Jalan Pulang", "Auralys Demo"),
            TuplesKt.to("Hujan di Beranda", "Kelana"),
            TuplesKt.to("Kopi Pagi", "Rindu Kota"),
            TuplesKt.to("Langit Biru", "Senja Band"),
            TuplesKt.to("Pelan Pelan", "Lintang")
         }
      )
      private final val colors: List<Int> = CollectionsKt.listOf(new Integer[]{14242639, 3895256, 15251747, 3055211, 9067478, 1809066, 14711391, 7170165})

   public fun coverUrl(i: Int): String {
      val file: File = new File(dir, "cover-$i.png");
      if (!file.isFile()) {
         val img: BufferedImage = new BufferedImage(544, 544, 1);
         val g: Graphics2D = img.createGraphics();
         g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         val base: Color = new Color(colors.get(i % colors.size()).intValue());
         g.setPaint(new GradientPaint(0.0F, 0.0F, base.brighter(), (float)544, (float)544, base.darker().darker()));
         g.fillRect(0, 0, 544, 544);
         g.setColor(new Color(255, 255, 255, 50));
         g.fillOval(544 / 5, 544 / 5, 544 * 3 / 5, 544 * 3 / 5);
         g.dispose();
         ImageIO.write(img, "png", file);
      }

      val var10000: java.lang.String = file.getAbsolutePath();
      return "file:///${StringsKt.replace$default(var10000, '\\', '/', false, 4, null)}";
   }

   public fun songs(n: Int, withCovers: Boolean = true): List<PosterSong> {
      val `$this$map$iv`: java.lang.Iterable = RangesKt.until(0, n) as java.lang.Iterable;
      val `destination$iv$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(`$this$map$iv`, 10));
      val var8: java.util.Iterator = `$this$map$iv`.iterator();

      while (var8.hasNext()) {
         val `item$iv$iv`: Int = (var8 as IntIterator).nextInt();
         val var12: Pair = titles.get(`item$iv$iv` % titles.size());
         `destination$iv$iv`.add(
            new PosterSong(
               "dev$`item$iv$iv`",
               var12.component1() as java.lang.String,
               var12.component2() as java.lang.String,
               if (withCovers) INSTANCE.coverUrl(`item$iv$iv`) else null,
               190 + `item$iv$iv` * 7
            )
         );
      }

      return `destination$iv$iv` as MutableList<PosterSong>;
   }

   public fun songItems(n: Int): List<SongItem> {
      val `$this$map$iv`: java.lang.Iterable = RangesKt.until(0, n) as java.lang.Iterable;
      val `destination$iv$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(`$this$map$iv`, 10));
      val var7: java.util.Iterator = `$this$map$iv`.iterator();

      while (var7.hasNext()) {
         val `item$iv$iv`: Int = (var7 as IntIterator).nextInt();
         val var11: Pair = titles.get(`item$iv$iv` % titles.size());
         `destination$iv$iv`.add(
            new SongItem(
               "dev$`item$iv$iv`",
               var11.component1() as java.lang.String,
               CollectionsKt.listOf(new Artist(var11.component2() as java.lang.String, "UCdev$`item$iv$iv`")),
               null,
               190 + `item$iv$iv` * 7,
               null,
               null,
               null,
               INSTANCE.coverUrl(`item$iv$iv`),
               false,
               null,
               null,
               null,
               null,
               null,
               false,
               null,
               130792,
               null
            )
         );
      }

      return `destination$iv$iv` as MutableList<SongItem>;
   }

   public fun portrait(w: Int = 600, h: Int = 800): Pair<File, ByteArray> {
      val file: File = new File(dir, "portrait-$w-$h.png");
      val img: BufferedImage = new BufferedImage(w, h, 1);
      val g: Graphics2D = img.createGraphics();
      g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
      g.setPaint(new GradientPaint(0.0F, 0.0F, new Color(7109257), (float)w, (float)h, new Color(13220006)));
      g.fillRect(0, 0, w, h);
      g.setColor(new Color(3095114));
      val body: java.awt.geom.Ellipse2D.Float = new java.awt.geom.Ellipse2D.Float(w * 0.12F, h * 0.55F, w * 0.76F, h * 0.7F);
      g.fill(body);
      g.setColor(new Color(14726292));
      val head: java.awt.geom.Ellipse2D.Float = new java.awt.geom.Ellipse2D.Float(w * 0.33F, h * 0.2F, w * 0.34F, h * 0.3F);
      g.fill(head);
      g.dispose();
      ImageIO.write(img, "png", file);
      val mask: ByteArray = new byte[w * h];

      for (int y = 0; y < h; y++) {
         for (int x = 0; x < w; x++) {
            if (body.contains((double)x + 0.5, (double)y + 0.5) || head.contains((double)x + 0.5, (double)y + 0.5)) {
               mask[y * w + x] = -1;
            }
         }
      }

      return TuplesKt.to(file, mask);
   }

   public fun stickerFiles(): List<File> {
      return CollectionsKt.listOf(
         new File[]{
            stickerFiles$make("sticker-star.png", PosterDevData::stickerFiles$lambda$0),
            stickerFiles$make("sticker-heart.png", PosterDevData::stickerFiles$lambda$1),
            stickerFiles$make("sticker-badge.png", PosterDevData::stickerFiles$lambda$2)
         }
      );
   }

   @JvmStatic
   fun `stickerFiles$make`(name: java.lang.String, draw: (Graphics2D?) -> Unit): File {
      val file: File = new File(dir, name);
      val img: BufferedImage = new BufferedImage(360, 300, 2);
      val g: Graphics2D = img.createGraphics();
      g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
      draw.invoke(g);
      g.dispose();
      ImageIO.write(img, "png", file);
      return file;
   }

   @JvmStatic
   fun `stickerFiles$lambda$0`(g: Graphics2D): Unit {
      val p: Polygon = new Polygon();

      for (int i = 0; i < 10; i++) {
         p.addPoint(
            (int)((double)180 + (if (i % 2 == 0) 130.0 else 55.0) * Math.cos((Math.PI / 5) * (double)i - (Math.PI / 2))),
            (int)((double)150 + (if (i % 2 == 0) 130.0 else 55.0) * Math.sin((Math.PI / 5) * (double)i - (Math.PI / 2)))
         );
      }

      g.setColor(new Color(255, 255, 255));
      g.setStroke(new BasicStroke(18.0F, 1, 1));
      g.draw(p);
      g.setColor(new Color(255, 196, 40));
      g.fill(p);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `stickerFiles$lambda$1`(g: Graphics2D): Unit {
      val path: java.awt.geom.Path2D.Float = new java.awt.geom.Path2D.Float();
      path.moveTo(180.0F, 270.0F);
      path.curveTo(20.0F, 160.0F, 40.0F, 30.0F, 130.0F, 40.0F);
      path.curveTo(160.0F, 44.0F, 175.0F, 70.0F, 180.0F, 90.0F);
      path.curveTo(185.0F, 70.0F, 200.0F, 44.0F, 230.0F, 40.0F);
      path.curveTo(320.0F, 30.0F, 340.0F, 160.0F, 180.0F, 270.0F);
      path.closePath();
      g.setColor(Color.WHITE);
      g.setStroke(new BasicStroke(18.0F, 1, 1));
      g.draw(path);
      g.setColor(new Color(231, 62, 92));
      g.fill(path);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `stickerFiles$lambda$2`(g: Graphics2D): Unit {
      g.setColor(Color.WHITE);
      g.fillOval(30, 20, 300, 260);
      g.setColor(new Color(40, 120, 220));
      g.fillOval(46, 36, 268, 228);
      g.setColor(Color.WHITE);
      g.setFont(new Font("SansSerif", 1, 150));
      g.drawString("A", 128, 200);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun {
      val var0: File = new File(System.getProperty("java.io.tmpdir"), "auralys-poster-dev");
      var0.mkdirs();
      dir = var0;
   }
}
