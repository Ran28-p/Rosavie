package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred
import com.auralys.desktop.ExtrasKt
import com.auralys.desktop.KnownFolders
import java.awt.Desktop
import java.awt.FileDialog
import java.awt.Frame
import java.awt.Graphics2D
import java.awt.Window
import java.awt.image.BufferedImage
import java.io.ByteArrayInputStream
import java.io.File
import javax.imageio.ImageIO
import javax.swing.SwingUtilities
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nPosterFiles.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PosterFiles.kt\ncom/auralys/desktop/poster/PosterFiles\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,106:1\n1#2:107\n18#3:108\n*S KotlinDebug\n*F\n+ 1 PosterFiles.kt\ncom/auralys/desktop/poster/PosterFiles\n*L\n65#1:108\n*E\n"])
public object PosterFiles {
   private final val EXTENSIONS_PATTERN: String =
      CollectionsKt.joinToString$default(PosterDrop.INSTANCE.getEXTENSIONS(), ";", null, null, 0, null, PosterFiles::EXTENSIONS_PATTERN$lambda$0, 30, null)

   public fun picturesDir(): File {
      return KnownFolders.INSTANCE.picturesAuralys();
   }

   public fun isPosterFileName(name: String): Boolean {
      return new Regex("Auralys-Poster-\\d{8}-\\d{6}\\.png").matches(name);
   }

   public fun choosePhoto(owner: Window?, onResult: (File?) -> Unit, onError: (String) -> Unit) {
      try {
         SwingUtilities.invokeLater(PosterFiles::choosePhoto$lambda$0);
      } catch (var5: java.lang.Throwable) {
         onError.invoke("Jendela pilih foto tidak bisa dibuka.");
      }
   }

   public fun chooseStickers(owner: Window?, onResult: (List<File>) -> Unit, onError: (String) -> Unit) {
      try {
         SwingUtilities.invokeLater(PosterFiles::chooseStickers$lambda$0);
      } catch (var5: java.lang.Throwable) {
         onError.invoke("Jendela pilih stiker tidak bisa dibuka.");
      }
   }

   public fun showInFolder(file: File): Boolean {
      var var2: Boolean;
      try {
         val var6: Thread = new Thread(PosterFiles::showInFolder$lambda$0);
         var6.setDaemon(true);
         var6.setName("auralys-poster-explorer");
         var6.start();
         var2 = true;
      } catch (var5: java.lang.Throwable) {
         var2 = false;
      }

      return var2;
   }

   public fun copyPng(png: ByteArray, clipboard: (BufferedImage) -> Boolean = PosterFiles::copyPng$lambda$0): Boolean {
      val var3: PosterFiles = this;

      var `$this$copyPng_u24lambda_u241`: PosterFiles;
      try {
         `$this$copyPng_u24lambda_u241` = var3;
         val var10000: BufferedImage = ImageIO.read(new ByteArrayInputStream(png));
         if (var10000 == null) {
            return false;
         }

         val rgb: BufferedImage = new BufferedImage(var10000.getWidth(), var10000.getHeight(), 1);
         val g: Graphics2D = rgb.createGraphics();
         g.drawImage(var10000, 0, 0, null);
         g.dispose();
         `$this$copyPng_u24lambda_u241` = (PosterFiles)Result.constructor-impl(clipboard.invoke(rgb) as java.lang.Boolean);
      } catch (var9: java.lang.Throwable) {
         `$this$copyPng_u24lambda_u241` = (PosterFiles)Result.constructor-impl(ResultKt.createFailure(var9));
      }

      return (if (Result.isFailure-impl(`$this$copyPng_u24lambda_u241`)) false else `$this$copyPng_u24lambda_u241`) as java.lang.Boolean;
   }

   @JvmStatic
   fun `choosePhoto$lambda$0$0`(var0: File, name: java.lang.String): Boolean {
      val var10000: PosterDrop = PosterDrop.INSTANCE;
      return var10000.isPhotoName(name);
   }

   @JvmStatic
   fun `choosePhoto$lambda$0`(`$owner`: Window, `$onResult`: Function1, `$onError`: Function1) {
      try {
         val t: FileDialog = new FileDialog(`$owner` as? Frame, "Pilih foto", 0);
         t.setFile(EXTENSIONS_PATTERN);
         t.setFilenameFilter(PosterFiles::choosePhoto$lambda$0$0);
         t.setMultipleMode(false);
         val name: PosterFiles = INSTANCE;

         try {
            t.setDirectory(KnownFolders.INSTANCE.pictures().getPath());
            val var10: Any = Result.constructor-impl(Unit.INSTANCE);
         } catch (var7: java.lang.Throwable) {
            val dir: Any = Result.constructor-impl(ResultKt.createFailure(var7));
         }

         t.setVisible(true);
         val var9: java.lang.String = t.getFile();
         val var11: java.lang.String = t.getDirectory();
         t.dispose();
         `$onResult`.invoke(if (var9 != null && var11 != null) new File(var11, var9) else null);
      } catch (var8: java.lang.Throwable) {
         `$onError`.invoke("Jendela pilih foto tidak bisa dibuka.");
      }
   }

   @JvmStatic
   fun `EXTENSIONS_PATTERN$lambda$0`(it: java.lang.String): java.lang.CharSequence {
      return "*.$it";
   }

   @JvmStatic
   fun `chooseStickers$lambda$0$0`(it: java.lang.String): java.lang.CharSequence {
      return "*.$it";
   }

   @JvmStatic
   fun `chooseStickers$lambda$0$1`(var0: File, name: java.lang.String): Boolean {
      val var10000: PosterStickerLibrary = PosterStickerLibrary.INSTANCE;
      return var10000.isPictureName(name);
   }

   @JvmStatic
   fun `chooseStickers$lambda$0`(`$owner`: Window, `$onResult`: Function1, `$onError`: Function1) {
      try {
         val t: FileDialog = new FileDialog(`$owner` as? Frame, "Pilih stiker", 0);
         t.setFile(
            CollectionsKt.joinToString$default(
               PosterStickerLibrary.INSTANCE.getEXTENSIONS(), ";", null, null, 0, null, PosterFiles::chooseStickers$lambda$0$0, 30, null
            )
         );
         t.setFilenameFilter(PosterFiles::chooseStickers$lambda$0$1);
         t.setMultipleMode(true);
         val files: PosterFiles = INSTANCE;

         try {
            t.setDirectory(KnownFolders.INSTANCE.pictures().getPath());
            val var10: Any = Result.constructor-impl(Unit.INSTANCE);
         } catch (var7: java.lang.Throwable) {
            val `$this$orEmpty$iv`: Any = Result.constructor-impl(ResultKt.createFailure(var7));
         }

         t.setVisible(true);
         val var11: Array<Any> = t.getFiles();
         var var10000: Any = var11;
         if (var11 == null) {
            var10000 = new File[0];
         }

         val var9: java.util.List = ArraysKt.toList((Object[])var10000);
         t.dispose();
         `$onResult`.invoke(var9);
      } catch (var8: java.lang.Throwable) {
         `$onError`.invoke("Jendela pilih stiker tidak bisa dibuka.");
      }
   }

   @JvmStatic
   fun `showInFolder$lambda$0`(`$file`: File) {
      val var1: PosterFiles = INSTANCE;

      var `$this$showInFolder_u24lambda_u240_u240`: Any;
      try {
         `$this$showInFolder_u24lambda_u240_u240` = Result.constructor-impl(new ProcessBuilder("explorer.exe", "/select,", `$file`.getAbsolutePath()).start());
      } catch (var9: java.lang.Throwable) {
         `$this$showInFolder_u24lambda_u240_u240` = Result.constructor-impl(ResultKt.createFailure(var9));
      }

      if (Result.exceptionOrNull-impl(`$this$showInFolder_u24lambda_u240_u240`) != null) {
         val var5: PosterFiles = INSTANCE;

         try {
            Desktop.getDesktop().open(`$file`.getParentFile());
            val var11: Any = Result.constructor-impl(Unit.INSTANCE);
         } catch (var8: java.lang.Throwable) {
            val `$this$showInFolder_u24lambda_u240_u241_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var8));
         }
      }
   }

   @JvmStatic
   fun `copyPng$lambda$0`(image: BufferedImage): Boolean {
      return ExtrasKt.copyImage(image);
   }
}
