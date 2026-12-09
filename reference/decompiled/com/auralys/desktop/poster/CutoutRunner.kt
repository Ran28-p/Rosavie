package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred
import com.sun.jna.Library
import com.sun.jna.Native
import com.sun.jna.Pointer
import java.io.BufferedInputStream
import java.io.BufferedOutputStream
import java.io.Closeable
import java.io.DataInputStream
import java.io.DataOutputStream
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.io.InputStream
import java.io.OutputStream
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nCutoutWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CutoutWorker.kt\ncom/auralys/desktop/poster/CutoutRunner\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,137:1\n1#2:138\n*E\n"])
public object CutoutRunner {
   public const val TIMEOUT_SECONDS: Long = 90L

   private fun appExe(): File? {
      val var10000: java.lang.String = System.getProperty("jpackage.app-path");
      val var5: File;
      if (var10000 != null) {
         val var1: File = new File(var10000);
         var5 = if (var1.isFile()) var1 else null;
      } else {
         var5 = null;
      }

      return var5;
   }

   public suspend fun run(photoFile: File, photo: Photo): Matte {
      return BuildersKt.withContext(
         Dispatchers.getIO() as CoroutineContext,
         (
            new Function2<CoroutineScope, Continuation<? super Matte>, Object>(photo, photoFile, null)// $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
         ) as Function2,
         `$completion`
      );
   }

   private fun killTree(p: Process) {
      var var2: CutoutRunner = this;

      try {
         var var8: CutoutRunner = var2;
         p.descendants().forEach(CutoutRunner::killTree$lambda$0$1);
         var8 = (CutoutRunner)Result.constructor-impl(Unit.INSTANCE);
      } catch (var6: java.lang.Throwable) {
         val `$this$killTree_u24lambda_u241`: Any = Result.constructor-impl(ResultKt.createFailure(var6));
      }

      var2 = this;

      try {
         var var11: CutoutRunner = var2;
         var11 = (CutoutRunner)Result.constructor-impl(p.destroyForcibly());
      } catch (var5: java.lang.Throwable) {
         val var10: Any = Result.constructor-impl(ResultKt.createFailure(var5));
      }
   }

   internal fun writeMatte(file: File, m: Matte) {
      label29: {
         val var3: OutputStream = new FileOutputStream(file);
         val var11: Closeable = new DataOutputStream(if (var3 is BufferedOutputStream) var3 as BufferedOutputStream else new BufferedOutputStream(var3, 8192));
         var var12: java.lang.Throwable = null;

         try {
            try {
               val o: DataOutputStream = var11 as DataOutputStream;
               (var11 as DataOutputStream).writeBytes("AMAT");
               o.writeInt(m.getW());
               o.writeInt(m.getH());
               o.writeByte(if (m.getModel() == "MODNet") 1 else 2);
               o.writeInt((int)m.getMillis());
               o.write(m.getAlpha());
            } catch (var7: java.lang.Throwable) {
               var12 = var7;
               throw var7;
            }
         } catch (var8: java.lang.Throwable) {
            CloseableKt.closeFinally(var11, var12);
         }

         CloseableKt.closeFinally(var11, null);
      }
   }

   internal fun readMatte(file: File, photo: Photo): Matte {
      label40: {
         val var3: InputStream = new FileInputStream(file);
         val var19: Closeable = new DataInputStream(if (var3 is BufferedInputStream) var3 as BufferedInputStream else new BufferedInputStream(var3, 8192));
         var var20: java.lang.Throwable = null;

         try {
            try {
               val i: DataInputStream = var19 as DataInputStream;
               val magic: ByteArray = new byte[4];
               i.readFully(magic);
               if (!(new java.lang.String(magic, Charsets.ISO_8859_1) == "AMAT")) {
                  throw new CutoutException("Hasil potong latar rusak.");
               }

               val w: Int = i.readInt();
               val h: Int = i.readInt();
               val code: Int = i.readByte();
               val ms: Long = i.readInt();
               if (w != photo.getW() || h != photo.getH()) {
                  throw new CutoutException("Hasil potong latar tidak cocok dengan fotonya.");
               }

               val alpha: ByteArray = new byte[w * h];
               i.readFully(alpha);
               new Matte(w, h, alpha, if (code == 1) "MODNet" else "u2netp", ms);
            } catch (var15: java.lang.Throwable) {
               var20 = var15;
               throw var15;
            }
         } catch (var16: java.lang.Throwable) {
            CloseableKt.closeFinally(var19, var20);
         }

         CloseableKt.closeFinally(var19, null);
      }
   }

   internal fun lowerThisThread() {
      val var1: CutoutRunner = this;

      try {
         var var5: CutoutRunner = var1;
         Thread.currentThread().setPriority(2);
         var5 = (CutoutRunner)Result.constructor-impl(Unit.INSTANCE);
      } catch (var4: java.lang.Throwable) {
         val `$this$lowerThisThread_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var4));
      }
   }

   internal fun lowerThisProcess() {
      val var1: CutoutRunner = this;

      try {
         var var6: CutoutRunner = var1;
         val k: CutoutRunner.Kernel = Native.load("kernel32", CutoutRunner.Kernel.class) as CutoutRunner.Kernel;
         var6 = (CutoutRunner)Result.constructor-impl(k.SetPriorityClass(k.GetCurrentProcess(), 16384));
      } catch (var5: java.lang.Throwable) {
         val `$this$lowerThisProcess_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var5));
      }
   }

   @JvmStatic
   fun `killTree$lambda$0$0`(it: ProcessHandle): Unit {
      it.destroyForcibly();
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `killTree$lambda$0$1`(`$tmp0`: Function1, p0: Any) {
      `$tmp0`.invoke(p0);
   }

   private interface Kernel : Library {
      public abstract fun GetCurrentProcess(): Pointer {
      }

      public abstract fun SetPriorityClass(process: Pointer, priority: Int): Boolean {
      }
   }
}
