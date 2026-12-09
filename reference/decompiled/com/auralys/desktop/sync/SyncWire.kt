package com.auralys.desktop.sync

import androidx.compose.runtime.internal.StabilityInferred
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.Closeable
import java.nio.ByteBuffer
import java.security.SecureRandom
import java.util.zip.GZIPInputStream
import java.util.zip.GZIPOutputStream
import javax.crypto.Cipher
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.SecretKeySpec
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nSyncWire.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncWire.kt\ncom/auralys/desktop/sync/SyncWire\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,168:1\n1#2:169\n*E\n"])
public object SyncWire {
   public const val MAX_FRAME: Int = 67108864
   private const val MAX_PLAIN: Long = 268435456L
   public const val DIR_PHONE_TO_PC: Int = 1
   public const val DIR_PC_TO_PHONE: Int = 2
   private final val PREFIX: ByteArray
   private final val random: SecureRandom = new SecureRandom()

   public fun newKey(): ByteArray {
      val var1: ByteArray = new byte[32];
      random.nextBytes(var1);
      return var1;
   }

   private fun aad(dir: Int, counter: Long): ByteArray {
      val var10000: ByteArray = ByteBuffer.allocate(PREFIX.length + 9).put(PREFIX).put((byte)dir).putLong(counter).array();
      return var10000;
   }

   public fun gzip(bytes: ByteArray): ByteArray {
      label19: {
         val var3: Closeable = new GZIPOutputStream(new ByteArrayOutputStream(bytes.length / 3 + 64));
         var var4: java.lang.Throwable = null;

         try {
            try {
               (var3 as GZIPOutputStream).write(bytes);
            } catch (var7: java.lang.Throwable) {
               var4 = var7;
               throw var7;
            }
         } catch (var8: java.lang.Throwable) {
            CloseableKt.closeFinally(var3, var4);
         }

         CloseableKt.closeFinally(var3, null);
      }
   }

   public fun gunzip(bytes: ByteArray): ByteArray {
      label32: {
         val out: ByteArrayOutputStream = new ByteArrayOutputStream(bytes.length * 4);
         val var3: Closeable = new GZIPInputStream(new ByteArrayInputStream(bytes));
         var var4: java.lang.Throwable = null;

         try {
            try {
               val gz: GZIPInputStream = var3 as GZIPInputStream;
               val buf: ByteArray = new byte[65536];
               var total: Long = 0L;

               while (true) {
                  val n: Int = gz.read(buf);
                  if (n < 0) {
                     break;
                  }

                  total += n;
                  if (total > 268435456L) {
                     throw new SyncAuthException("too big");
                  }

                  out.write(buf, 0, n);
               }
            } catch (var11: java.lang.Throwable) {
               var4 = var11;
               throw var11;
            }
         } catch (var12: java.lang.Throwable) {
            CloseableKt.closeFinally(var3, var4);
         }

         CloseableKt.closeFinally(var3, null);
      }
   }

   public fun seal(key: SecretKeySpec, dir: Int, counter: Long, text: String): ByteArray {
      val cipher: ByteArray = new byte[12];
      random.nextBytes(cipher);
      val var10: Cipher = Cipher.getInstance("AES/GCM/NoPadding");
      var10.init(1, key, new GCMParameterSpec(128, cipher));
      var10.updateAAD(this.aad(dir, counter));
      val var10002: ByteArray = text.getBytes(Charsets.UTF_8);
      val body: ByteArray = var10.doFinal(this.gzip(var10002));
      return ArraysKt.plus(cipher, body);
   }

   public fun open(key: SecretKeySpec, dir: Int, counter: Long, frame: ByteArray): String {
      if (frame.length < 28) {
         throw new SyncAuthException("short frame");
      } else {
         var var13: ByteArray;
         try {
            val cipher: Cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, key, new GCMParameterSpec(128, ArraysKt.copyOfRange(frame, 0, 12)));
            cipher.updateAAD(this.aad(dir, counter));
            var13 = cipher.doFinal(frame, 12, frame.length - 12);
         } catch (var11: SyncAuthException) {
            throw var11;
         } catch (var12: Exception) {
            throw new SyncAuthException("bad frame");
         }

         val plain: ByteArray = var13;

         try {
            return new java.lang.String(this.gunzip(plain), Charsets.UTF_8);
         } catch (var9: SyncAuthException) {
            throw var9;
         } catch (var10: Exception) {
            throw new SyncAuthException("bad payload");
         }
      }
   }

   @JvmStatic
   fun {
      val var10000: ByteArray = "auralys-sync-v1".getBytes(Charsets.US_ASCII);
      PREFIX = var10000;
   }
}
