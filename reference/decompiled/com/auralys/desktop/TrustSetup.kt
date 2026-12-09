package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.io.Closeable
import java.io.File
import java.io.FileOutputStream
import java.io.OutputStream
import java.security.KeyStore
import java.util.Arrays
import java.util.HashSet
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nTrustSetup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrustSetup.kt\ncom/auralys/desktop/TrustSetup\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,54:1\n1#2:55\n*E\n"])
public object TrustSetup {
   private const val PASSWORD: String = "auralys-trust"

   public fun apply() {
      var var10000: java.lang.String = System.getProperty("os.name");
      if (var10000 == null) {
         var10000 = "";
      }

      if (StringsKt.startsWith$default(var10000, "Windows", false, 2, null)) {
         if (System.getProperty("javax.net.ssl.trustStore") == null) {
            label117: {
               val var1: TrustSetup = this;

               var `$this$apply_u24lambda_u240`: TrustSetup;
               try {
                  var file: File;
                  label78: {
                     `$this$apply_u24lambda_u240` = var1;
                     val var4: KeyStore = KeyStore.getInstance("Windows-ROOT");
                     var4.load(null, null);
                     val var27: File = new File(System.getProperty("java.home"), "lib/security/cacerts");
                     file = new File(AppDirs.INSTANCE.getData(), "truststore.jks");
                     val var29: File = new File(AppDirs.INSTANCE.getData(), "truststore.stamp");
                     val expected: java.lang.String = "${var4.size()}|${var27.lastModified()}|${var27.length()}|${System.getProperty("java.version")}";
                     if (file.isFile()) {
                        var seen: Any;
                        try {
                           seen = Result.constructor-impl(FilesKt.readText$default(var29, null, 1, null) == expected);
                        } catch (var18: java.lang.Throwable) {
                           seen = Result.constructor-impl(ResultKt.createFailure(var18));
                        }

                        if ((if (Result.isFailure-impl(seen)) false else seen) as java.lang.Boolean) {
                           break label78;
                        }
                     }

                     val var32: KeyStore = KeyStore.getInstance("JKS");
                     var32.load(null, null);
                     val var30: KeyStore = var32;
                     val var33: HashSet = new HashSet();
                     if (var27.isFile()) {
                        val var10003: CharArray = "changeit".toCharArray();
                        val var10002: KeyStore = KeyStore.getInstance(var27, var10003);
                        apply$lambda$0$addAll(var33, var32, var10002);
                     }

                     apply$lambda$0$addAll(var33, var32, var4);

                     try {
                        val var36: Any = Result.constructor-impl(var29.delete());
                     } catch (var17: java.lang.Throwable) {
                        val var35: Any = Result.constructor-impl(ResultKt.createFailure(var17));
                     }

                     val var34: Closeable = new FileOutputStream(file);
                     var var37: java.lang.Throwable = null;

                     try {
                        try {
                           val var10001: OutputStream = var34 as FileOutputStream;
                           val var41: CharArray = "auralys-trust".toCharArray();
                           var30.store(var10001, var41);
                        } catch (var15: java.lang.Throwable) {
                           var37 = var15;
                           throw var15;
                        }
                     } catch (var16: java.lang.Throwable) {
                        CloseableKt.closeFinally(var34, var37);
                     }

                     CloseableKt.closeFinally(var34, null);
                  }

                  System.setProperty("javax.net.ssl.trustStore", file.getPath());
                  System.setProperty("javax.net.ssl.trustStoreType", "JKS");
                  `$this$apply_u24lambda_u240` = (TrustSetup)Result.constructor-impl(System.setProperty("javax.net.ssl.trustStorePassword", "auralys-trust"));
               } catch (var19: java.lang.Throwable) {
                  `$this$apply_u24lambda_u240` = (TrustSetup)Result.constructor-impl(ResultKt.createFailure(var19));
               }

               val var40: java.lang.Throwable = Result.exceptionOrNull-impl(`$this$apply_u24lambda_u240`);
               if (var40 != null) {
                  Diag.INSTANCE.log("Could not add the Windows certificates to the trust list (the app keeps Java's own list): $var40");
               }
            }
         }
      }
   }

   @JvmStatic
   fun `apply$lambda$0$addAll$3`(it: Byte): java.lang.CharSequence {
      val var2: Array<Any> = new Object[]{it};
      val var10000: java.lang.String = java.lang.String.format("%02x", Arrays.copyOf(var2, var2.length));
      return var10000;
   }
}
