package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.graphics.DesktopImageConverters_desktopKt
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.SkiaImageAsset_skikoKt
import com.auralys.desktop.AppDirs
import java.awt.Graphics2D
import java.awt.image.BufferedImage
import java.io.ByteArrayInputStream
import java.io.File
import java.util.ArrayList
import java.util.Arrays
import java.util.LinkedHashSet
import java.util.Locale
import java.util.concurrent.atomic.AtomicInteger
import javax.imageio.ImageIO
import kotlin.jvm.internal.SourceDebugExtension
import org.jetbrains.skia.Image

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nPosterStickerLibrary.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PosterStickerLibrary.kt\ncom/auralys/desktop/poster/PosterStickerLibrary\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,140:1\n1#2:141\n18#3:142\n12850#4:143\n13197#4,3:144\n*S KotlinDebug\n*F\n+ 1 PosterStickerLibrary.kt\ncom/auralys/desktop/poster/PosterStickerLibrary\n*L\n119#1:142\n119#1:143\n119#1:144,3\n*E\n"])
public object PosterStickerLibrary {
   public const val MAX_KEPT: Int = 60
   public const val MAX_EDGE: Int = 1024
   public const val THUMB_EDGE: Int = 160
   public const val MAX_BYTES: Long = 20971520L
   public final val EXTENSIONS: Set<String> = SetsKt.setOf(new java.lang.String[]{"png", "webp", "jpg", "jpeg", "bmp"})
   public const val NOT_A_PICTURE: String = "Berkas itu bukan gambar."
   public const val TOO_BIG: String = "Stiker terlalu besar."
   public const val UNREADABLE: String = "Gambar tidak bisa dibaca."
   private final val sequence: AtomicInteger = new AtomicInteger()

   public fun defaultFolder(): File {
      return new File(AppDirs.INSTANCE.getData(), "stickers");
   }

   public fun isPictureName(name: String): Boolean {
      val var10000: java.util.Set = EXTENSIONS;
      val var10001: java.lang.String = StringsKt.substringAfterLast(name, '.', "").toLowerCase(Locale.ROOT);
      return var10000.contains(var10001);
   }

   public fun verdict(
      files: List<File>,
      isFile: (File) -> Boolean = PosterStickerLibrary::verdict$lambda$0,
      sizeOf: (File) -> Long = PosterStickerLibrary::verdict$lambda$1
   ): com.auralys.desktop.poster.PosterStickerLibrary.Verdict {
      val accepted: ArrayList = new ArrayList();
      val rejected: LinkedHashSet = new LinkedHashSet();

      for (File f : files) {
         val var10001: java.lang.String = f.getName();
         if (this.isPictureName(var10001) && isFile.invoke(f) as java.lang.Boolean) {
            if ((sizeOf.invoke(f) as java.lang.Number).longValue() > 20971520L) {
               rejected.add("Stiker terlalu besar.");
            } else {
               accepted.add(f);
            }
         } else {
            rejected.add("Berkas itu bukan gambar.");
         }
      }

      return new PosterStickerLibrary.Verdict(accepted, CollectionsKt.toList(rejected));
   }

   public fun decode(file: File): BufferedImage {
      var var4: PosterStickerLibrary = this;

      var `$this$decode_u24lambda_u242`: PosterStickerLibrary;
      try {
         `$this$decode_u24lambda_u242` = var4;
         `$this$decode_u24lambda_u242` = (PosterStickerLibrary)Result.constructor-impl(FilesKt.readBytes(file));
      } catch (var9: java.lang.Throwable) {
         `$this$decode_u24lambda_u242` = (PosterStickerLibrary)Result.constructor-impl(ResultKt.createFailure(var9));
      }

      val var10000: ByteArray = (if (Result.isFailure-impl(`$this$decode_u24lambda_u242`)) null else `$this$decode_u24lambda_u242`) as ByteArray;
      if (var10000 == null) {
         throw new IllegalArgumentException("Gambar tidak bisa dibaca.");
      } else {
         val bytes: ByteArray = var10000;
         var4 = this;

         try {
            `$this$decode_u24lambda_u242` = var4;
            `$this$decode_u24lambda_u242` = (PosterStickerLibrary)Result.constructor-impl(ImageIO.read(new ByteArrayInputStream(bytes)));
         } catch (var8: java.lang.Throwable) {
            `$this$decode_u24lambda_u242` = (PosterStickerLibrary)Result.constructor-impl(ResultKt.createFailure(var8));
         }

         var img: BufferedImage = (if (Result.isFailure-impl(`$this$decode_u24lambda_u242`)) null else `$this$decode_u24lambda_u242`) as BufferedImage;
         if (img == null) {
            var4 = this;

            try {
               `$this$decode_u24lambda_u242` = var4;
               `$this$decode_u24lambda_u242` = (PosterStickerLibrary)Result.constructor-impl(
                  DesktopImageConverters_desktopKt.toAwtImage(SkiaImageAsset_skikoKt.toComposeImageBitmap(Image.Companion.makeFromEncoded(bytes)))
               );
            } catch (var7: java.lang.Throwable) {
               `$this$decode_u24lambda_u242` = (PosterStickerLibrary)Result.constructor-impl(ResultKt.createFailure(var7));
            }

            img = (if (Result.isFailure-impl(`$this$decode_u24lambda_u242`)) null else `$this$decode_u24lambda_u242`) as BufferedImage;
         }

         if (img != null && img.getWidth() >= 1 && img.getHeight() >= 1) {
            return img;
         } else {
            throw new IllegalArgumentException("Gambar tidak bisa dibaca.");
         }
      }
   }

   private fun withAlpha(src: BufferedImage): BufferedImage {
      if (src.getType() == 2) {
         return src;
      } else {
         val out: BufferedImage = new BufferedImage(src.getWidth(), src.getHeight(), 2);
         val g: Graphics2D = out.createGraphics();
         g.drawImage(src, 0, 0, null);
         g.dispose();
         return out;
      }
   }

   public fun scaleDown(src: BufferedImage, maxEdge: Int): BufferedImage {
      val var3: Int = Math.max(src.getWidth(), src.getHeight());
      if (var3 <= maxEdge) {
         return src;
      } else {
         val tw: Int = Math.max(1, (int)Math.round((double)src.getWidth() * ((double)maxEdge / (double)var3)));
         val th: Int = Math.max(1, (int)Math.round((double)src.getHeight() * ((double)maxEdge / (double)var3)));
         var cur: BufferedImage = src;

         while (cur.getWidth() / 2 >= tw && cur.getHeight() / 2 >= th) {
            cur = PhotoLoader.INSTANCE.resize(cur, cur.getWidth() / 2, cur.getHeight() / 2);
         }

         return PhotoLoader.INSTANCE.resize(cur, tw, th);
      }
   }

   private fun newKey(folder: File): String {
      val var10000: java.lang.String;
      do {
         val var4: Array<Any> = new Object[]{System.currentTimeMillis(), sequence.incrementAndGet() % 10000};
         var10000 = java.lang.String.format("s%013d%04d.png", Arrays.copyOf(var4, var4.length));
      } while (new File(folder, var10000).exists());

      return var10000;
   }

   public fun import(file: File, folder: File): com.auralys.desktop.poster.PosterStickerLibrary.Imported {
      val img: BufferedImage = this.withAlpha(this.scaleDown(this.withAlpha(this.decode(file)), 1024));
      folder.mkdirs();
      val key: java.lang.String = this.newKey(folder);
      if (!ImageIO.write(img, "png", new File(folder, key))) {
         throw new IllegalArgumentException("Gambar tidak bisa dibaca.");
      } else {
         val dropped: java.util.List = CollectionsKt.drop(this.list(folder), 60);

         for (java.lang.String k : dropped) {
            this.delete(folder, k);
         }

         return new PosterStickerLibrary.Imported(
            key,
            DesktopImageConverters_desktopKt.toComposeImageBitmap(img),
            DesktopImageConverters_desktopKt.toComposeImageBitmap(this.scaleDown(img, 160)),
            dropped
         );
      }
   }

   public fun list(folder: File): List<String> {
      val `$this$map$iv`: Array<Any> = folder.listFiles(PosterStickerLibrary::list$lambda$0);
      var var10000: Any = `$this$map$iv`;
      if (`$this$map$iv` == null) {
         var10000 = new File[0];
      }

      val `destination$iv$iv`: java.util.Collection = new ArrayList(((Object[])var10000).length);

      for (Object item$iv$iv : $this$orEmpty$iv) {
         `destination$iv$iv`.add(`item$iv$iv`.getName());
      }

      return CollectionsKt.sortedDescending(`destination$iv$iv` as java.util.List);
   }

   public fun load(folder: File, key: String): ImageBitmap? {
      val var10000: BufferedImage = this.read(folder, key);
      return if (var10000 != null) DesktopImageConverters_desktopKt.toComposeImageBitmap(var10000) else null;
   }

   public fun thumbnail(folder: File, key: String): ImageBitmap? {
      val var10000: BufferedImage = this.read(folder, key);
      return if (var10000 != null) DesktopImageConverters_desktopKt.toComposeImageBitmap(INSTANCE.scaleDown(INSTANCE.withAlpha(var10000), 160)) else null;
   }

   public fun delete(folder: File, key: String): Boolean {
      if (!StringsKt.contains$default(key, '/', false, 2, null) && !StringsKt.contains$default(key, '\\', false, 2, null)) {
         val var3: PosterStickerLibrary = this;

         var `$this$delete_u24lambda_u240`: PosterStickerLibrary;
         try {
            `$this$delete_u24lambda_u240` = var3;
            `$this$delete_u24lambda_u240` = (PosterStickerLibrary)Result.constructor-impl(new File(folder, key).delete());
         } catch (var6: java.lang.Throwable) {
            `$this$delete_u24lambda_u240` = (PosterStickerLibrary)Result.constructor-impl(ResultKt.createFailure(var6));
         }

         return (if (Result.isFailure-impl(`$this$delete_u24lambda_u240`)) false else `$this$delete_u24lambda_u240`) as java.lang.Boolean;
      } else {
         return false;
      }
   }

   private fun read(folder: File, key: String): BufferedImage? {
      if (!StringsKt.contains$default(key, '/', false, 2, null) && !StringsKt.contains$default(key, '\\', false, 2, null)) {
         val f: File = new File(folder, key);
         if (!f.isFile()) {
            return null;
         } else {
            val var4: PosterStickerLibrary = this;

            var it: PosterStickerLibrary;
            try {
               it = var4;
               it = (PosterStickerLibrary)Result.constructor-impl(ImageIO.read(f));
            } catch (var7: java.lang.Throwable) {
               it = (PosterStickerLibrary)Result.constructor-impl(ResultKt.createFailure(var7));
            }

            val var10000: BufferedImage = (if (Result.isFailure-impl(it)) null else it) as BufferedImage;
            return if (var10000 != null) INSTANCE.withAlpha(var10000) else null;
         }
      } else {
         return null;
      }
   }

   @JvmStatic
   fun `verdict$lambda$0`(it: File): Boolean {
      return it.isFile();
   }

   @JvmStatic
   fun `verdict$lambda$1`(it: File): Long {
      return it.length();
   }

   @JvmStatic
   fun `list$lambda$0`(f: File): Boolean {
      if (f.isFile()) {
         if (StringsKt.equals(FilesKt.getExtension(f), "png", true)) {
            return true;
         }
      }

      return false;
   }

   @StabilityInferred(parameters = 1)
   public class Imported(key: String, bitmap: ImageBitmap, thumb: ImageBitmap, dropped: List<String>) {
      public final val key: String
      public final val bitmap: ImageBitmap
      public final val thumb: ImageBitmap
      public final val dropped: List<String>

      init {
         this.key = key;
         this.bitmap = bitmap;
         this.thumb = thumb;
         this.dropped = dropped;
      }
   }

   @StabilityInferred(parameters = 1)
   public class Verdict(accepted: List<File>, rejected: List<String>) {
      public final val accepted: List<File>
      public final val rejected: List<String>

      init {
         this.accepted = accepted;
         this.rejected = rejected;
      }
   }
}
