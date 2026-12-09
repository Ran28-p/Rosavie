
package com.auralys.desktop.poster

import com.auralys.desktop.island.IslandDevKt
import java.awt.Color
import java.awt.Graphics2D
import java.awt.RenderingHints
import java.awt.image.BufferedImage
import java.io.ByteArrayInputStream
import java.io.File
import java.util.ArrayList
import java.util.Arrays
import java.util.NoSuchElementException
import javax.imageio.ImageIO
import kotlin.jvm.internal.SourceDebugExtension

internal final val POSTER_SHOT_NAMES: List<String> =
   CollectionsKt.listOf(
      new java.lang.String[]{
         "orbit5",
         "orbit3",
         "tumpuk5",
         "deret5",
         "kolom5",
         "nophoto",
         "selected",
         "selected-sticker",
         "fx-sinema",
         "fx-film",
         "fx-bersih",
         "zoomout",
         "cards-glass",
         "cards-3d",
         "stickers",
         "watermark",
         "preview1",
         "preview2",
         "box"
      }
   )

public fun posterShot(args: List<String>) {
   System.out.println("=== POSTER SHOT: the poster drawn offscreen (no window, no data folder) ===");
   IslandDevKt.devData();
   if (args.size() < 2) {
      System.out.println("usage: --poster-shot <name> <out.png>   or   --poster-shot all <out-dir>");
      System.out.println("names: ${CollectionsKt.joinToString$default(POSTER_SHOT_NAMES, " ", null, null, 0, null, null, 62, null)}");
      System.exit(2);
      throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
   } else {
      val name: java.lang.String = args.get(0) as java.lang.String;

      var dir: File;
      try {
         dir = (File)Result.constructor-impl(PosterSamples.INSTANCE.samplePhoto());
      } catch (var15: java.lang.Throwable) {
         dir = (File)Result.constructor-impl(ResultKt.createFailure(var15));
      }

      val var10000: java.lang.Throwable = Result.exceptionOrNull-impl(dir);
      if (var10000 != null) {
         System.out.println("sample photo failed: ${var10000.getMessage()}");
      }

      val photo: PosterPhoto = (if (Result.isFailure-impl(dir)) null else dir) as PosterPhoto;
      if (photo == null) {
         System.out.println("(no sample photo: the pictures that want one are drawn without)");
      }

      if (!(name == "all")) {
         if (!POSTER_SHOT_NAMES.contains(name)) {
            System.out
               .println("unknown name '$name'; names: ${CollectionsKt.joinToString$default(POSTER_SHOT_NAMES, " ", null, null, 0, null, null, 62, null)}");
            System.exit(2);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
         } else {
            shoot(name, new File(args.get(1) as java.lang.String), photo);
            System.out.println("POSTER SHOT: DONE");
            System.exit(0);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
         }
      } else {
         dir = new File(args.get(1) as java.lang.String);
         dir.mkdirs();
         val var18: java.util.List = new ArrayList();

         for (java.lang.String n : POSTER_SHOT_NAMES) {
            var18.add(shoot(var20, new File(dir, "$var20.png"), photo));
         }

         val var21: java.lang.Iterable = var18;
         val `destination$iv$iv`: java.util.Collection = new ArrayList();

         for (Object element$iv$iv : $this$filter$iv) {
            label68: {
               val it: File = `element$iv$iv` as File;
               val var24: java.lang.String = (`element$iv$iv` as File).getName();
               if (!StringsKt.startsWith$default(var24, "cards-", false, 2, null)) {
                  val var25: java.lang.String = it.getName();
                  if (!StringsKt.startsWith$default(var25, "stickers.", false, 2, null)) {
                     val var26: java.lang.String = it.getName();
                     if (!StringsKt.startsWith$default(var26, "watermark", false, 2, null)) {
                        var27 = true;
                        break label68;
                     }
                  }
               }

               var27 = false;
            }

            if (var27) {
               `destination$iv$iv`.add(`element$iv$iv`);
            }
         }

         val var19: java.util.Iterator = CollectionsKt.chunked(`destination$iv$iv` as java.util.List, 3).iterator();
         var var22: Int = 0;

         while (var19.hasNext()) {
            sheet(var19.next() as MutableList<File>, new File(dir, "sheet-${var22++ + 1}.png"));
         }

         System.out.println("POSTER SHOT: DONE (${var18.size()} pictures in $dir)");
         System.exit(0);
         throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
      }
   }
}

private fun freshCopy(p: PosterPhoto?): PosterPhoto? {
   val var10000: PosterPhoto;
   if (p != null) {
      val var10002: Photo = p.getPhoto();
      var var10003: ByteArray = p.getAlpha();
      var10003 = Arrays.copyOf(var10003, var10003.length);
      var10000 = new PosterPhoto(var10002, var10003);
   } else {
      var10000 = null;
   }

   return var10000;
}

private fun decodePng(png: ByteArray): BufferedImage {
   val var10000: BufferedImage = ImageIO.read(new ByteArrayInputStream(png));
   return var10000;
}

private fun write(out: File, png: ByteArray) {
   val var10000: File = out.getParentFile();
   if (var10000 != null) {
      var10000.mkdirs();
   }

   FilesKt.writeBytes(out, png);
}

private fun write(out: File, img: BufferedImage) {
   val var10000: File = out.getParentFile();
   if (var10000 != null) {
      var10000.mkdirs();
   }

   ImageIO.write(img, "png", out);
}

private fun tiles(imgs: List<BufferedImage>, columns: Int, tileW: Int): BufferedImage {
   val gap: java.util.Iterator = imgs.iterator();
   if (!gap.hasNext()) {
      throw new NoSuchElementException();
   } else {
      var sheet: BufferedImage = gap.next() as BufferedImage;
      var var13: Int = (int)((double)sheet.getHeight() * tileW / sheet.getWidth());

      while (gap.hasNext()) {
         val itx: BufferedImage = gap.next() as BufferedImage;
         val var16: Int = (int)((double)itx.getHeight() * tileW / itx.getWidth());
         if (var13 < var16) {
            var13 = var16;
         }
      }

      val th: Int = var13;
      val rows: Int = (imgs.size() + columns - 1) / columns;
      val var12: Int = 10;
      sheet = new BufferedImage(columns * tileW + (columns - 1) * 10, rows * var13 + (rows - 1) * 10, 1);
      val var17: Graphics2D = sheet.createGraphics();
      var17.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
      var17.setColor(new Color(40, 40, 44));
      var17.fillRect(0, 0, sheet.getWidth(), sheet.getHeight());
      val var18: java.util.Iterator = imgs.iterator();
      var var9: Int = 0;

      while (var18.hasNext()) {
         val i: Int = var9++;
         val im: BufferedImage = var18.next() as BufferedImage;
         var17.drawImage(
            im, i % columns * (tileW + var12), i / columns * (th + var12), tileW, (int)((double)im.getHeight() * (double)tileW / (double)im.getWidth()), null
         );
      }

      var17.dispose();
      return sheet;
   }
}

private fun glassSheet(sample: PosterPhoto?): BufferedImage {
   val imgs: ArrayList = new ArrayList();

   for (boolean withPhoto : CollectionsKt.listOf(new java.lang.Boolean[]{true, false})) {
      for (CardMaterial m : CardMaterial.getEntries()) {
         val st: PosterState = PosterSamples.state$default(PosterSamples.INSTANCE, 3, PosterLayout.ORBIT, if (var7) freshCopy(sample) else null, false, 8, null);
         st.applyMaterial(m);
         imgs.add(decodePng(PosterExport.INSTANCE.renderPng(st)));
      }
   }

   return tiles(imgs, 4, 420);
}

private fun threeDSheet(sample: PosterPhoto?): BufferedImage {
   val strong: PosterState = PosterSamples.state$default(PosterSamples.INSTANCE, 3, PosterLayout.ORBIT, freshCopy(sample), false, 8, null);
   strong.setCardPerspective(0.9F);
   strong.setCardThickness(1.0F);
   strong.setShadowDistance(0.9F);
   strong.setShadowBlur(0.6F);
   strong.setShadowStrength(0.75F);
   var flat: Int = 0;

   for (int i = ((java.util.Collection)strong.getPoses()).size(); i < i; i++) {
      strong.getPoses()
         .set(
            flat,
            CardPose.copy$default(
               strong.getPoses().get(flat) as CardPose,
               0.0F,
               0.0F,
               0.0F,
               0.0F,
               0.0F,
               (strong.getPoses().get(flat) as CardPose).getTiltY() * 1.5F,
               0.95F,
               31,
               null
            )
         );
   }

   val var6: PosterState = PosterSamples.state$default(PosterSamples.INSTANCE, 3, PosterLayout.ORBIT, freshCopy(sample), false, 8, null);
   var6.setCardPerspective(0.1F);
   var6.setCardThickness(0.0F);
   var6.setShadowDistance(0.1F);
   var6.setShadowBlur(0.1F);
   var6.setShadowStrength(0.8F);
   var ix: Int = 0;

   for (int var9 = ((java.util.Collection)flat.getPoses()).size(); ix < var9; ix++) {
      var6.getPoses().set(ix, CardPose.copy$default(var6.getPoses().get(ix) as CardPose, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.05F, 63, null));
   }

   return tiles(
      CollectionsKt.listOf(new BufferedImage[]{decodePng(PosterExport.INSTANCE.renderPng(strong)), decodePng(PosterExport.INSTANCE.renderPng(var6))}), 2, 700
   );
}

private fun stickersState(photo: PosterPhoto?): PosterState {
   val st: PosterState = PosterSamples.state$default(PosterSamples.INSTANCE, 3, PosterLayout.ORBIT, photo, false, 8, null);

   for (int k = 0; k < 3; k++) {
      (st.getStickerImages() as java.util.Map).put("sample-sticker-$k", PosterSamples.INSTANCE.customSticker(k));
   }

   stickersState$put$default(st, StickerKind.BURUNG, null, 820.0F, 880.0F, 1.0F, -12.0F, false, 128, null);
   stickersState$put$default(st, StickerKind.KILAU, null, 200.0F, 980.0F, 0.7F, 0.0F, false, 128, null);
   stickersState$put$default(st, StickerKind.CUSTOM, "sample-sticker-0", 880.0F, 1500.0F, 0.9F, 14.0F, false, 128, null);
   stickersState$put$default(st, StickerKind.CUSTOM, "sample-sticker-1", 300.0F, 1540.0F, 1.1F, -8.0F, false, 128, null);
   stickersState$put(st, StickerKind.CUSTOM, "sample-sticker-2", 600.0F, 380.0F, 0.9F, 10.0F, true);
   st.setSelectedSticker(-1);
   return st;
}

private fun shoot(name: String, out: File, sample: PosterPhoto?): File {
   val t0: Long = System.nanoTime();
   var w: Int = 1080;
   var h: Int = 1920;
   var export: Boolean = true;
   var level: Int = 0;
   var handles: Boolean = false;
   var frames: Int = 1;
   switch (name.hashCode()) {
      case -725046126:
         if (name.equals("cards-glass")) {
            write(out, glassSheet(sample));
            System.out.println("$name: sheet, ${(System.nanoTime() - t0) / (long)1000000} ms -> $out");
            return out;
         }
         break;
      case -213424028:
         if (name.equals("watermark")) {
            val img: BufferedImage = decodePng(
                  PosterExport.INSTANCE
                     .renderPng(PosterSamples.state$default(PosterSamples.INSTANCE, 5, PosterLayout.ORBIT, freshCopy(sample), false, 8, null))
               )
               .getSubimage(240, 1700, 600, 220);
            val it: BufferedImage = new BufferedImage(1200, 440, 1);
            val var15: Graphics2D = it.createGraphics();
            var15.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            var15.drawImage(img, 0, 0, 1200, 440, null);
            var15.dispose();
            write(out, it);
            System.out.println("$name: close-up, ${(System.nanoTime() - t0) / (long)1000000} ms -> $out");
            return out;
         }
         break;
      case -7378629:
         if (name.equals("cards-3d")) {
            write(out, threeDSheet(sample));
            System.out.println("$name: sheet, ${(System.nanoTime() - t0) / (long)1000000} ms -> $out");
            return out;
         }
      default:
   }

   var var10000: PosterState;
   switch (name.hashCode()) {
      case -1335279691:
         if (!name.equals("deret5")) {
            throw new IllegalStateException(("unknown shot $name").toString());
         }

         var10000 = PosterSamples.state$default(PosterSamples.INSTANCE, 5, PosterLayout.DERET, freshCopy(sample), false, 8, null);
         break;
      case -1273784983:
         if (!name.equals("preview1")) {
            throw new IllegalStateException(("unknown shot $name").toString());
         }

         export = false;
         level = 1;
         frames = 4;
         var10000 = PosterSamples.state$default(PosterSamples.INSTANCE, 5, PosterLayout.ORBIT, freshCopy(sample), false, 8, null);
         break;
      case -1273784982:
         if (!name.equals("preview2")) {
            throw new IllegalStateException(("unknown shot $name").toString());
         }

         export = false;
         level = 2;
         frames = 4;
         var10000 = PosterSamples.state$default(PosterSamples.INSTANCE, 5, PosterLayout.ORBIT, freshCopy(sample), false, 8, null);
         break;
      case -1169353717:
         if (!name.equals("selected-sticker")) {
            throw new IllegalStateException(("unknown shot $name").toString());
         }

         export = false;
         handles = true;
         frames = 4;
         val var22: PosterState = PosterSamples.state$default(PosterSamples.INSTANCE, 3, PosterLayout.ORBIT, freshCopy(sample), false, 8, null);
         (var22.getStickerImages() as java.util.Map).put("sample-sticker-0", PosterSamples.INSTANCE.customSticker(0));
         var22.addSticker(StickerKind.CUSTOM, "sample-sticker-0");
         var22.getStickers()
            .set(0, PosterSticker.copy$default(var22.getStickers().get(0) as PosterSticker, 0, null, 780.0F, 1000.0F, 1.1F, -18.0F, false, null, 195, null));
         PosterState.addSticker$default(var22, StickerKind.BURUNG, null, 2, null);
         var22.getStickers()
            .set(1, PosterSticker.copy$default(var22.getStickers().get(1) as PosterSticker, 0, null, 300.0F, 1000.0F, 0.8F, 12.0F, true, null, 131, null));
         var22.setSelectedSticker(1);
         var10000 = var22;
         break;
      case -1125809777:
         if (!name.equals("kolom5")) {
            throw new IllegalStateException(("unknown shot $name").toString());
         }

         var10000 = PosterSamples.state$default(PosterSamples.INSTANCE, 5, PosterLayout.KOLOM, freshCopy(sample), false, 8, null);
         break;
      case -1102483650:
         if (!name.equals("fx-bersih")) {
            throw new IllegalStateException(("unknown shot $name").toString());
         }

         val var21: PosterState = PosterSamples.state$default(PosterSamples.INSTANCE, 5, PosterLayout.ORBIT, freshCopy(sample), false, 8, null);
         var21.applyPreset(PosterFxPreset.BERSIH);
         var10000 = var21;
         break;
      case -1008826071:
         if (!name.equals("orbit3")) {
            throw new IllegalStateException(("unknown shot $name").toString());
         }

         var10000 = PosterSamples.state$default(PosterSamples.INSTANCE, 3, PosterLayout.ORBIT, freshCopy(sample), false, 8, null);
         break;
      case -1008826069:
         if (!name.equals("orbit5")) {
            throw new IllegalStateException(("unknown shot $name").toString());
         }

         var10000 = PosterSamples.state$default(PosterSamples.INSTANCE, 5, PosterLayout.ORBIT, freshCopy(sample), false, 8, null);
         break;
      case -970028549:
         if (!name.equals("tumpuk5")) {
            throw new IllegalStateException(("unknown shot $name").toString());
         }

         var10000 = PosterSamples.state$default(PosterSamples.INSTANCE, 5, PosterLayout.TUMPUK, freshCopy(sample), false, 8, null);
         break;
      case -612226500:
         if (!name.equals("fx-sinema")) {
            throw new IllegalStateException(("unknown shot $name").toString());
         }

         val var20: PosterState = PosterSamples.state$default(PosterSamples.INSTANCE, 5, PosterLayout.ORBIT, freshCopy(sample), false, 8, null);
         var20.applyPreset(PosterFxPreset.SINEMA);
         var10000 = var20;
         break;
      case -483705441:
         if (!name.equals("fx-film")) {
            throw new IllegalStateException(("unknown shot $name").toString());
         }

         val var19: PosterState = PosterSamples.state$default(PosterSamples.INSTANCE, 5, PosterLayout.ORBIT, freshCopy(sample), false, 8, null);
         var19.applyPreset(PosterFxPreset.FILM);
         var10000 = var19;
         break;
      case -109996389:
         if (!name.equals("zoomout")) {
            throw new IllegalStateException(("unknown shot $name").toString());
         }

         val var18: PosterState = PosterSamples.state$default(PosterSamples.INSTANCE, 5, PosterLayout.ORBIT, freshCopy(sample), false, 8, null);
         var18.setPhotoZoom(0.6F);
         var10000 = var18;
         break;
      case 97739:
         if (!name.equals("box")) {
            throw new IllegalStateException(("unknown shot $name").toString());
         }

         export = false;
         frames = 4;
         w = 760;
         h = 700;
         var10000 = PosterSamples.state$default(PosterSamples.INSTANCE, 4, PosterLayout.ORBIT, freshCopy(sample), false, 8, null);
         break;
      case 1191572123:
         if (!name.equals("selected")) {
            throw new IllegalStateException(("unknown shot $name").toString());
         }

         export = false;
         handles = true;
         frames = 4;
         val var17: PosterState = PosterSamples.state$default(PosterSamples.INSTANCE, 5, PosterLayout.ORBIT, freshCopy(sample), false, 8, null);
         var17.setSelected(1);
         var10000 = var17;
         break;
      case 1531715286:
         if (!name.equals("stickers")) {
            throw new IllegalStateException(("unknown shot $name").toString());
         }

         var10000 = stickersState(freshCopy(sample));
         break;
      case 2125635857:
         if (name.equals("nophoto")) {
            var10000 = PosterSamples.state$default(PosterSamples.INSTANCE, 5, PosterLayout.ORBIT, null, false, 8, null);
            break;
         }

         throw new IllegalStateException(("unknown shot $name").toString());
      default:
         throw new IllegalStateException(("unknown shot $name").toString());
   }

   val var16: ByteArray = PosterExport.INSTANCE.renderPng$AuralysDesktop_app(var10000, w, h, export, level, handles, frames);
   write(out, var16);
   val var23: BufferedImage = decodePng(var16);
   System.out.println("$name: ${var23.getWidth()} x ${var23.getHeight()}, ${var16.length / 1024} KB, ${(System.nanoTime() - t0) / (long)1000000} ms -> $out");
   return out;
}

private fun sheet(files: List<File>, out: File) {
   val `$this$map$iv`: java.lang.Iterable = files;
   val `destination$iv$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(files, 10));

   for (Object item$iv$iv : $this$map$iv) {
      `destination$iv$iv`.add(ImageIO.read(`item$iv$iv` as File));
   }

   write(out, tiles(`destination$iv$iv` as MutableList<BufferedImage>, files.size(), 480));
   System.out.println("sheet: $out");
}

fun `stickersState$put`(st: PosterState, kind: StickerKind, key: java.lang.String, x: Float, y: Float, scale: Float, rotation: Float, flip: Boolean) {
   val i: Int = st.addSticker(kind, key);
   if (i >= 0) {
      st.getStickers().set(i, PosterSticker.copy$default(st.getStickers().get(i) as PosterSticker, 0, null, x, y, scale, rotation, flip, null, 131, null));
   }
}

@JvmSynthetic
fun `stickersState$put$default`(
   var0: PosterState, var1: StickerKind, var2: java.lang.String, var3: Float, var4: Float, var5: Float, var6: Float, var7: Boolean, var8: Int, var9: Any
) {
   if ((var8 and 128) != 0) {
      var7 = false;
   }

   stickersState$put(var0, var1, var2, var3, var4, var5, var6, var7);
}
