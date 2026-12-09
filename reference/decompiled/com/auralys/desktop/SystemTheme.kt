package com.auralys.desktop

import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.State
import androidx.compose.runtime.internal.StabilityInferred
import com.sun.jna.Library
import com.sun.jna.Native
import com.sun.jna.Pointer
import com.sun.jna.WString
import com.sun.jna.ptr.IntByReference
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nSystemTheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SystemTheme.kt\ncom/auralys/desktop/SystemTheme\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,54:1\n85#2:55\n117#2,2:56\n1#3:58\n*S KotlinDebug\n*F\n+ 1 SystemTheme.kt\ncom/auralys/desktop/SystemTheme\n*L\n26#1:55\n26#1:56,2\n*E\n"])
public object SystemTheme {
   private final val api: com.auralys.desktop.SystemTheme.Advapi? by LazyKt.lazy(SystemTheme::api_delegate$lambda$0)
      private final get() {
         return api$delegate.getValue() as SystemTheme.Advapi;
      }


   private final val hkcu: Pointer = Pointer.createConstant(-2147483647L)

   public final var dark: Boolean by SnapshotStateKt.mutableStateOf$default(false, null, 2, null)
      public final get() {
         return (dark$delegate as State).getValue() as java.lang.Boolean;
      }

      public final set(<set-?>) {
         dark$delegate.setValue(var1);
      }


   public fun refresh() {
      val var10000: java.lang.Boolean = this.read();
      if (var10000 != null) {
         val now: Boolean = var10000;
         if (now != this.getDark()) {
            this.setDark(now);
         }
      }
   }

   public fun probe(): Boolean? {
      return this.read();
   }

   private fun read(): Boolean? {
      var var10000: java.lang.String = System.getProperty("os.name");
      if (var10000 == null) {
         var10000 = "";
      }

      if (!StringsKt.startsWith$default(var10000, "Windows", false, 2, null)) {
         return null;
      } else {
         val var1: SystemTheme = this;

         var `$this$read_u24lambda_u240`: Any;
         try {
            val var10: SystemTheme.Advapi = var1.getApi();
            if (var10 == null) {
               return null;
            }

            val data: IntByReference = new IntByReference(1);
            val size: IntByReference = new IntByReference(4);
            val var10001: Pointer = hkcu;
            `$this$read_u24lambda_u240` = Result.constructor-impl(
               if (var10.RegGetValueW(
                        var10001,
                        new WString("Software\\Microsoft\\Windows\\CurrentVersion\\Themes\\Personalize"),
                        new WString("AppsUseLightTheme"),
                        16,
                        null,
                        data,
                        size
                     )
                     != 0)
                  null
                  else
                  data.getValue() == 0
            );
         } catch (var8: java.lang.Throwable) {
            `$this$read_u24lambda_u240` = Result.constructor-impl(ResultKt.createFailure(var8));
         }

         return (if (Result.isFailure-impl(`$this$read_u24lambda_u240`)) null else `$this$read_u24lambda_u240`) as java.lang.Boolean;
      }
   }

   @JvmStatic
   fun `api_delegate$lambda$0`(): SystemTheme.Advapi {
      val var0: SystemTheme = INSTANCE;

      var `$this$api_delegate_u24lambda_u240_u240`: Any;
      try {
         `$this$api_delegate_u24lambda_u240_u240` = Result.constructor-impl(Native.load("advapi32", SystemTheme.Advapi.class) as SystemTheme.Advapi);
      } catch (var3: java.lang.Throwable) {
         `$this$api_delegate_u24lambda_u240_u240` = Result.constructor-impl(ResultKt.createFailure(var3));
      }

      return (if (Result.isFailure-impl(`$this$api_delegate_u24lambda_u240_u240`)) null else `$this$api_delegate_u24lambda_u240_u240`) as SystemTheme.Advapi;
   }

   @JvmStatic
   fun {
      val var10000: java.lang.Boolean = INSTANCE.read();
      if (var10000 != null) {
         INSTANCE.setDark(var10000);
      }
   }

   private interface Advapi : Library {
      public abstract fun RegGetValueW(
         hkey: Pointer,
         subKey: WString,
         value: WString,
         flags: Int,
         type: IntByReference?,
         data: IntByReference,
         size: IntByReference
      ): Int {
      }
   }
}
