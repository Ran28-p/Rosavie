package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.sun.jna.Library
import com.sun.jna.Memory
import com.sun.jna.Native
import com.sun.jna.Pointer
import com.sun.jna.ptr.PointerByReference
import java.io.File
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nKnownFolders.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KnownFolders.kt\ncom/auralys/desktop/KnownFolders\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,54:1\n16239#2,3:55\n1#3:58\n*S KotlinDebug\n*F\n+ 1 KnownFolders.kt\ncom/auralys/desktop/KnownFolders\n*L\n28#1:55,3\n*E\n"])
public object KnownFolders {
   private final val home: File = new File(System.getProperty("user.home"))

   private fun guid(d1: Int, d2: Int, d3: Int, d4: IntArray): Memory {
      val var5: Memory = new Memory(16L);
      val `$this$guid_u24lambda_u240`: Memory = var5;
      var5.setInt(0L, d1);
      var5.setShort(4L, (short)d2);
      var5.setShort(6L, (short)d3);
      var `index$iv`: Int = 0;

      for (int item$iv : d4) {
         `$this$guid_u24lambda_u240`.setByte(8L + (long)(`index$iv`++), (byte)`item$iv`);
      }

      return var5;
   }

   private fun lookup(id: Memory): File? {
      val var2: KnownFolders = this;

      var `$this$lookup_u24lambda_u240`: KnownFolders;
      try {
         `$this$lookup_u24lambda_u240` = var2;
         var var10000: java.lang.String = System.getProperty("os.name");
         if (var10000 == null) {
            var10000 = "";
         }

         var var18: File;
         if (!StringsKt.startsWith$default(var10000, "Windows", false, 2, null)) {
            var18 = null;
         } else {
            val shell: KnownFolders.Shell32 = Native.load("shell32", KnownFolders.Shell32.class) as KnownFolders.Shell32;
            val out: PointerByReference = new PointerByReference();
            val result: Int = shell.SHGetKnownFolderPath(id as Pointer, 0, null, out);
            val var17: Pointer = out.getValue();
            if (var17 == null) {
               var18 = null;
            } else {
               label57: {
                  val pointer: Pointer = var17;
                  val path: java.lang.String = var17.getWideString(0L);

                  try {
                     (Native.load("ole32", KnownFolders.Ole32.class) as KnownFolders.Ole32).CoTaskMemFree(pointer);
                     val var16: Any = Result.constructor-impl(Unit.INSTANCE);
                  } catch (var13: java.lang.Throwable) {
                     val `$this$lookup_u24lambda_u240_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var13));
                  }

                  if (result == 0) {
                     if (!StringsKt.isBlank(path)) {
                        var18 = new File(path);
                        break label57;
                     }
                  }

                  var18 = null;
               }
            }
         }

         `$this$lookup_u24lambda_u240` = (KnownFolders)Result.constructor-impl(var18);
      } catch (var14: java.lang.Throwable) {
         `$this$lookup_u24lambda_u240` = (KnownFolders)Result.constructor-impl(ResultKt.createFailure(var14));
      }

      return (if (Result.isFailure-impl(`$this$lookup_u24lambda_u240`)) null else `$this$lookup_u24lambda_u240`) as File;
   }

   public fun pictures(): File {
      var var10000: File = this.lookup(this.guid(870482224, 19998, 18038, 131, 90, 152, 57, 92, 59, 195, 187));
      if (var10000 != null) {
         var10000 = if (var10000.isDirectory()) var10000 else null;
         if (var10000 != null) {
            return var10000;
         }
      }

      return new File(home, "Pictures");
   }

   public fun picturesAuralys(): File {
      val var1: File = new File(this.pictures(), "Auralys");
      var1.mkdirs();
      return var1;
   }

   public fun music(): File {
      var var10000: File = this.lookup(this.guid(1272501617, 27929, 18643, 190, 151, 66, 34, 32, 8, 14, 67));
      if (var10000 != null) {
         var10000 = if (var10000.isDirectory()) var10000 else null;
         if (var10000 != null) {
            return var10000;
         }
      }

      return new File(home, "Music");
   }

   private interface Ole32 : Library {
      public abstract fun CoTaskMemFree(p: Pointer?) {
      }
   }

   private interface Shell32 : Library {
      public abstract fun SHGetKnownFolderPath(id: Pointer, flags: Int, token: Pointer?, path: PointerByReference): Int {
      }
   }
}
