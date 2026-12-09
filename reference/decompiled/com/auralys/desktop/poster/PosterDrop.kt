package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred
import java.awt.datatransfer.DataFlavor
import java.awt.datatransfer.Transferable
import java.io.File
import java.util.ArrayList
import java.util.Locale
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nPosterDrop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PosterDrop.kt\ncom/auralys/desktop/poster/PosterDrop\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,86:1\n296#2,2:87\n812#2,12:89\n1#3:101\n*S KotlinDebug\n*F\n+ 1 PosterDrop.kt\ncom/auralys/desktop/poster/PosterDrop\n*L\n44#1:87,2\n53#1:89,12\n*E\n"])
public object PosterDrop {
   public final val EXTENSIONS: Set<String> = SetsKt.setOf(new java.lang.String[]{"jpg", "jpeg", "png", "webp", "bmp"})
   public const val MAX_BYTES: Long = 83886080L
   public const val NOT_A_PHOTO: String = "Berkas itu bukan foto."
   public const val TOO_BIG: String = "Foto terlalu besar."

   public fun isPhotoName(name: String): Boolean {
      val var10000: java.util.Set = EXTENSIONS;
      val var10001: java.lang.String = StringsKt.substringAfterLast(name, '.', "").toLowerCase(Locale.ROOT);
      return var10000.contains(var10001);
   }

   public fun verdict(files: List<File>, isFile: (File) -> Boolean = PosterDrop::verdict$lambda$0, sizeOf: (File) -> Long = PosterDrop::verdict$lambda$1): com.auralys.desktop.poster.PosterDrop.Verdict {
      val var7: java.util.Iterator = files.iterator();

      var var11: Any;
      while (true) {
         if (!var7.hasNext()) {
            var11 = null;
            break;
         }

         val `element$iv`: Any = var7.next();
         val it: File = `element$iv` as File;
         var11 = INSTANCE;
         val var10001: java.lang.String = it.getName();
         if (((PosterDrop)var11).isPhotoName(var10001) && isFile.invoke(it) as java.lang.Boolean) {
            var11 = `element$iv`;
            break;
         }
      }

      var11 = var11 as File;
      if (var11 as File == null) {
         return new PosterDrop.Verdict.Reject("Berkas itu bukan foto.");
      } else {
         return if ((sizeOf.invoke(var11) as java.lang.Number).longValue() > 83886080L)
            new PosterDrop.Verdict.Reject("Foto terlalu besar.")
            else
            new PosterDrop.Verdict.Accept((File)var11);
      }
   }

   public fun filesOf(t: Transferable): List<File> {
      val var2: PosterDrop = this;

      var `$this$filesOf_u24lambda_u240`: PosterDrop;
      try {
         `$this$filesOf_u24lambda_u240` = var2;
         var var17: java.util.List;
         if (!t.isDataFlavorSupported(DataFlavor.javaFileListFlavor)) {
            var17 = CollectionsKt.emptyList();
         } else {
            var `$this$filterIsInstance$iv`: Any = t.getTransferData(DataFlavor.javaFileListFlavor);
            var17 = `$this$filterIsInstance$iv` as? java.util.List;
            if ((`$this$filterIsInstance$iv` as? java.util.List) == null) {
               var17 = CollectionsKt.emptyList();
            }

            `$this$filterIsInstance$iv` = var17;
            val `destination$iv$iv`: java.util.Collection = new ArrayList();

            for (Object element$iv$iv : $this$filterIsInstance$iv) {
               if (`element$iv$iv` is File) {
                  `destination$iv$iv`.add(`element$iv$iv`);
               }
            }

            var17 = `destination$iv$iv` as java.util.List;
         }

         `$this$filesOf_u24lambda_u240` = (PosterDrop)Result.constructor-impl(var17);
      } catch (var12: java.lang.Throwable) {
         `$this$filesOf_u24lambda_u240` = (PosterDrop)Result.constructor-impl(ResultKt.createFailure(var12));
      }

      return (if (Result.isFailure-impl(`$this$filesOf_u24lambda_u240`)) CollectionsKt.emptyList() else `$this$filesOf_u24lambda_u240`) as MutableList<File>;
   }

   public fun carriesFiles(t: Transferable): Boolean {
      val var2: PosterDrop = this;

      var `$this$carriesFiles_u24lambda_u240`: PosterDrop;
      try {
         `$this$carriesFiles_u24lambda_u240` = var2;
         `$this$carriesFiles_u24lambda_u240` = (PosterDrop)Result.constructor-impl(t.isDataFlavorSupported(DataFlavor.javaFileListFlavor));
      } catch (var5: java.lang.Throwable) {
         `$this$carriesFiles_u24lambda_u240` = (PosterDrop)Result.constructor-impl(ResultKt.createFailure(var5));
      }

      return (if (Result.isFailure-impl(`$this$carriesFiles_u24lambda_u240`)) false else `$this$carriesFiles_u24lambda_u240`) as java.lang.Boolean;
   }

   @JvmStatic
   fun `verdict$lambda$0`(it: File): Boolean {
      return it.isFile();
   }

   @JvmStatic
   fun `verdict$lambda$1`(it: File): Long {
      return it.length();
   }

   public sealed interface Verdict {
      @StabilityInferred(parameters = 0)
      public class Accept(file: File) : PosterDrop.Verdict {
         public final val file: File

         init {
            this.file = file;
         }
      }

      @StabilityInferred(parameters = 1)
      public class Reject(message: String) : PosterDrop.Verdict {
         public final val message: String

         init {
            this.message = message;
         }
      }
   }
}
