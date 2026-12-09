package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.sun.jna.Library
import com.sun.jna.Native
import com.sun.jna.Pointer
import com.sun.jna.WString
import com.sun.jna.ptr.IntByReference
import com.sun.jna.ptr.PointerByReference
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nSystemAutostart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SystemAutostart.kt\ncom/auralys/desktop/JnaRegistry\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,326:1\n1#2:327\n*E\n"])
public class JnaRegistry : RegistryApi {
   private final val api: com.auralys.desktop.JnaRegistry.Advapi? by LazyKt.lazy(JnaRegistry::api_delegate$lambda$0)
      private final get() {
         return this.api$delegate.getValue() as JnaRegistry.Advapi;
      }


   public override fun getString(path: String, name: String): String? {
      this.guard(path);
      val var10000: JnaRegistry.Advapi = this.getApi();
      if (var10000 == null) {
         return null;
      } else {
         val a: JnaRegistry.Advapi = var10000;
         val var16: Pointer = this.open(var10000, path, 1);
         if (var16 == null) {
            return null;
         } else {
            label85: {
               val key: Pointer = var16;

               label45: {
                  label44: {
                     label43: {
                        try {
                           val type: IntByReference = new IntByReference(0);
                           val size: IntByReference = new IntByReference(0);
                           if (a.RegQueryValueExW(key, new WString(name), null, type, null, size) != 0) {
                              break label45;
                           }

                           if (type.getValue() != 1 && type.getValue() != 2) {
                              break label44;
                           }

                           val buf: ByteArray = new byte[size.getValue() + 2];
                           val size2: IntByReference = new IntByReference(size.getValue());
                           if (a.RegQueryValueExW(key, new WString(name), null, type, buf, size2) != 0) {
                              break label43;
                           }

                           val var14: java.lang.String = StringsKt.trimEnd(
                              new java.lang.String(buf, 0, size2.getValue(), Charsets.UTF_16LE), new char[]{'\u0000'}
                           );
                        } catch (var10: java.lang.Throwable) {
                           var10000.RegCloseKey(var16);
                        }

                        var10000.RegCloseKey(var16);
                     }

                     var10000.RegCloseKey(var16);
                  }

                  var10000.RegCloseKey(var16);
               }

               var10000.RegCloseKey(var16);
            }
         }
      }
   }

   public override fun setString(path: String, name: String, value: String): Boolean {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.IfStatement.initExprents(IfStatement.java:276)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:189)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:148)
      //
      // Bytecode:
      // 00: aload 1
      // 01: ldc "path"
      // 03: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullParameter (Ljava/lang/Object;Ljava/lang/String;)V
      // 06: aload 2
      // 07: ldc "name"
      // 09: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullParameter (Ljava/lang/Object;Ljava/lang/String;)V
      // 0c: aload 3
      // 0d: ldc "value"
      // 0f: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullParameter (Ljava/lang/Object;Ljava/lang/String;)V
      // 12: aload 0
      // 13: aload 1
      // 14: invokespecial com/auralys/desktop/JnaRegistry.guard (Ljava/lang/String;)V
      // 17: aload 0
      // 18: invokespecial com/auralys/desktop/JnaRegistry.getApi ()Lcom/auralys/desktop/JnaRegistry$Advapi;
      // 1b: dup
      // 1c: ifnonnull 22
      // 1f: pop
      // 20: bipush 0
      // 21: ireturn
      // 22: astore 4
      // 24: new com/sun/jna/ptr/PointerByReference
      // 27: dup
      // 28: invokespecial com/sun/jna/ptr/PointerByReference.<init> ()V
      // 2b: astore 5
      // 2d: aload 4
      // 2f: getstatic com/auralys/desktop/JnaRegistry.HKCU Lcom/sun/jna/Pointer;
      // 32: dup
      // 33: ldc "HKCU"
      // 35: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 38: new com/sun/jna/WString
      // 3b: dup
      // 3c: aload 1
      // 3d: invokespecial com/sun/jna/WString.<init> (Ljava/lang/String;)V
      // 40: bipush 0
      // 41: aconst_null
      // 42: bipush 0
      // 43: bipush 3
      // 44: aconst_null
      // 45: aload 5
      // 47: aconst_null
      // 48: invokeinterface com/auralys/desktop/JnaRegistry$Advapi.RegCreateKeyExW (Lcom/sun/jna/Pointer;Lcom/sun/jna/WString;ILcom/sun/jna/WString;IILcom/sun/jna/Pointer;Lcom/sun/jna/ptr/PointerByReference;Lcom/sun/jna/ptr/IntByReference;)I 10
      // 4d: ifeq 52
      // 50: bipush 0
      // 51: ireturn
      // 52: aload 5
      // 54: invokevirtual com/sun/jna/ptr/PointerByReference.getValue ()Lcom/sun/jna/Pointer;
      // 57: astore 6
      // 59: nop
      // 5a: aload 3
      // 5b: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0000" ]
      // 60: getstatic kotlin/text/Charsets.UTF_16LE Ljava/nio/charset/Charset;
      // 63: invokevirtual java/lang/String.getBytes (Ljava/nio/charset/Charset;)[B
      // 66: dup
      // 67: ldc "getBytes(...)"
      // 69: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 6c: astore 7
      // 6e: aload 4
      // 70: aload 6
      // 72: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 75: aload 6
      // 77: new com/sun/jna/WString
      // 7a: dup
      // 7b: aload 2
      // 7c: invokespecial com/sun/jna/WString.<init> (Ljava/lang/String;)V
      // 7f: bipush 0
      // 80: bipush 1
      // 81: aload 7
      // 83: aload 7
      // 85: arraylength
      // 86: invokeinterface com/auralys/desktop/JnaRegistry$Advapi.RegSetValueExW (Lcom/sun/jna/Pointer;Lcom/sun/jna/WString;II[BI)I 7
      // 8b: ifne 92
      // 8e: bipush 1
      // 8f: goto 93
      // 92: bipush 0
      // 93: istore 8
      // 95: aload 4
      // 97: aload 6
      // 99: invokeinterface com/auralys/desktop/JnaRegistry$Advapi.RegCloseKey (Lcom/sun/jna/Pointer;)I 2
      // 9e: pop
      // 9f: iload 8
      // a1: ireturn
      // a2: astore 8
      // a4: aload 4
      // a6: aload 6
      // a8: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // ab: aload 6
      // ad: invokeinterface com/auralys/desktop/JnaRegistry$Advapi.RegCloseKey (Lcom/sun/jna/Pointer;)I 2
      // b2: pop
      // b3: aload 8
      // b5: athrow
   }

   public override fun deleteValue(path: String, name: String): Boolean {
      this.guard(path);
      val var10000: JnaRegistry.Advapi = this.getApi();
      if (var10000 == null) {
         return false;
      } else {
         val a: JnaRegistry.Advapi = var10000;
         val var9: Pointer = this.open(var10000, path, 2);
         if (var9 == null) {
            return true;
         } else {
            label49: {
               val key: Pointer = var9;

               try {
                  val rc: Int = a.RegDeleteValueW(key, new WString(name));
                  if (rc == 0 || rc == 2) {
                     ;
                  }
               } catch (var7: java.lang.Throwable) {
                  var10000.RegCloseKey(var9);
               }

               var10000.RegCloseKey(var9);
            }
         }
      }
   }

   internal fun keyExists(path: String): Boolean {
      this.guardTest(path);
      val var10000: JnaRegistry.Advapi = this.getApi();
      if (var10000 == null) {
         return false;
      } else {
         val var4: Pointer = this.open(var10000, path, 1);
         if (var4 == null) {
            return false;
         } else {
            var10000.RegCloseKey(var4);
            return true;
         }
      }
   }

   internal fun deleteTestKeys(path: String) {
      this.guardTest(path);
      val var10000: JnaRegistry.Advapi = this.getApi();
      if (var10000 != null) {
         val a: JnaRegistry.Advapi = var10000;
         var p: java.lang.String = path;

         while (StringsKt.startsWith$default(p, "Software\\AuralysTest-", false, 2, null)) {
            val var10001: Pointer = HKCU;
            a.RegDeleteKeyW(var10001, new WString(p));
            val cut: Int = StringsKt.lastIndexOf$default(p, '\\', 0, false, 6, null);
            if (cut < 0 || p.length() == 21) {
               break;
            }

            val var5: java.lang.String = p.substring(0, cut);
            if (!StringsKt.startsWith$default(var5, "Software\\AuralysTest-", false, 2, null)) {
               break;
            }

            val var6: java.lang.String = p.substring(0, cut);
            p = var6;
         }
      }
   }

   private fun open(a: com.auralys.desktop.JnaRegistry.Advapi, path: String, sam: Int): Pointer? {
      val ref: PointerByReference = new PointerByReference();
      val var10001: Pointer = HKCU;
      return if (a.RegOpenKeyExW(var10001, new WString(path), 0, sam, ref) == 0) ref.getValue() else null;
   }

   private fun guard(path: String) {
      if (!StringsKt.equals(path, "Software\\Microsoft\\Windows\\CurrentVersion\\Run", true)
         && !StringsKt.startsWith$default(path, "Software\\AuralysTest-", false, 2, null)) {
         throw new IllegalArgumentException(("registry path not allowed: $path").toString());
      }
   }

   private fun guardTest(path: String) {
      if (!StringsKt.startsWith$default(path, "Software\\AuralysTest-", false, 2, null)
         || path.length() <= 21
         || StringsKt.contains$default(path, "..", false, 2, null)) {
         throw new IllegalArgumentException(("not a self-test key: $path").toString());
      }
   }

   @JvmStatic
   fun `api_delegate$lambda$0`(`this$0`: JnaRegistry): JnaRegistry.Advapi {
      var `$this$api_delegate_u24lambda_u240_u240`: Any;
      try {
         `$this$api_delegate_u24lambda_u240_u240` = Result.constructor-impl(Native.load("advapi32", JnaRegistry.Advapi.class) as JnaRegistry.Advapi);
      } catch (var4: java.lang.Throwable) {
         `$this$api_delegate_u24lambda_u240_u240` = Result.constructor-impl(ResultKt.createFailure(var4));
      }

      return (if (Result.isFailure-impl(`$this$api_delegate_u24lambda_u240_u240`)) null else `$this$api_delegate_u24lambda_u240_u240`) as JnaRegistry.Advapi;
   }

   private interface Advapi : Library {
      public abstract fun RegCreateKeyExW(
         hKey: Pointer,
         subKey: WString,
         reserved: Int,
         cls: WString?,
         options: Int,
         sam: Int,
         sa: Pointer?,
         result: PointerByReference,
         disposition: IntByReference?
      ): Int {
      }

      public abstract fun RegOpenKeyExW(hKey: Pointer, subKey: WString, options: Int, sam: Int, result: PointerByReference): Int {
      }

      public abstract fun RegSetValueExW(hKey: Pointer, name: WString, reserved: Int, type: Int, data: ByteArray, size: Int): Int {
      }

      public abstract fun RegQueryValueExW(hKey: Pointer, name: WString, reserved: Pointer?, type: IntByReference?, data: ByteArray?, size: IntByReference): Int {
      }

      public abstract fun RegDeleteValueW(hKey: Pointer, name: WString): Int {
      }

      public abstract fun RegDeleteKeyW(hKey: Pointer, subKey: WString): Int {
      }

      public abstract fun RegCloseKey(hKey: Pointer): Int {
      }
   }

   public companion object {
      private final val HKCU: Pointer
      public const val TEST_PREFIX: String
      private const val KEY_QUERY_VALUE: Int
      private const val KEY_SET_VALUE: Int
      private const val REG_SZ: Int
      private const val REG_EXPAND_SZ: Int
      private const val ERROR_FILE_NOT_FOUND: Int
   }
}
