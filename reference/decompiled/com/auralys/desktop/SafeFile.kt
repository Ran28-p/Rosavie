package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.io.Closeable
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.nio.file.AtomicMoveNotSupportedException
import java.nio.file.Files
import java.nio.file.StandardCopyOption
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nSafeFile.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeFile.kt\ncom/auralys/desktop/SafeFile\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,49:1\n1#2:50\n*E\n"])
public object SafeFile {
   public fun write(file: File, text: String) {
      val var10000: File = file.getParentFile();
      if (var10000 != null) {
         var10000.mkdirs();
      }

      val temp: File = new File(file.getParentFile(), "${file.getName()}.tmp");

      try {
         label40: {
            val e: Closeable = new FileOutputStream(temp);
            var var5: java.lang.Throwable = null;

            try {
               try {
                  val var17: FileOutputStream = e as FileOutputStream;
                  val var10001: ByteArray = text.getBytes(Charsets.UTF_8);
                  var17.write(var10001);
                  var17.getFD().sync();
               } catch (var9: java.lang.Throwable) {
                  var5 = var9;
                  throw var9;
               }
            } catch (var10: java.lang.Throwable) {
               CloseableKt.closeFinally(e, var5);
            }

            CloseableKt.closeFinally(e, null);
         }
      } catch (var11: Exception) {
         try {
            val var16: Any = Result.constructor-impl(temp.delete());
         } catch (var8: java.lang.Throwable) {
            val `$this$write_u24lambda_u241`: Any = Result.constructor-impl(ResultKt.createFailure(var8));
         }

         throw var11;
      }
   }

   private fun move(from: File, to: File) {
      var last: Any = null;
      val var4: Byte = 4;

      for (int var5 = 0; var5 < var4; var5++) {
         try {
            try {
               Files.move(from.toPath(), to.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (var11: AtomicMoveNotSupportedException) {
               Files.move(from.toPath(), to.toPath(), StandardCopyOption.REPLACE_EXISTING);
            }

            return;
         } catch (var12: IOException) {
            last = var12;
            Thread.sleep(40L * (long)(var5 + 1));
         }
      }

      throw if (last as Exception != null)
         (last as Exception) as java.lang.Throwable
         else
         (new IOException("Tidak bisa menyimpan ${to.getName()}")) as java.lang.Throwable;
   }
}
