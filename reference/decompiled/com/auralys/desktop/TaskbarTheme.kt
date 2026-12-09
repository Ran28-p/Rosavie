package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.sun.jna.Library
import com.sun.jna.Native
import com.sun.jna.Pointer
import com.sun.jna.WString
import com.sun.jna.ptr.IntByReference

@StabilityInferred(parameters = 1)
public object TaskbarTheme {
   public fun systemUsesLight(): Boolean? {
      val var1: TaskbarTheme = this;

      var `$this$systemUsesLight_u24lambda_u240`: TaskbarTheme;
      try {
         `$this$systemUsesLight_u24lambda_u240` = var1;
         val lib: TaskbarTheme.Advapi = Native.load("advapi32", TaskbarTheme.Advapi.class) as TaskbarTheme.Advapi;
         val data: IntByReference = new IntByReference(0);
         val size: IntByReference = new IntByReference(4);
         val hkcu: Pointer = Pointer.createConstant(-2147483647L);
         `$this$systemUsesLight_u24lambda_u240` = (TaskbarTheme)Result.constructor-impl(
            if (lib.RegGetValueW(
                     hkcu,
                     new WString("Software\\Microsoft\\Windows\\CurrentVersion\\Themes\\Personalize"),
                     new WString("SystemUsesLightTheme"),
                     16,
                     null,
                     data,
                     size
                  )
                  != 0)
               null
               else
               data.getValue() != 0
         );
      } catch (var9: java.lang.Throwable) {
         `$this$systemUsesLight_u24lambda_u240` = (TaskbarTheme)Result.constructor-impl(ResultKt.createFailure(var9));
      }

      return (if (Result.isFailure-impl(`$this$systemUsesLight_u24lambda_u240`)) null else `$this$systemUsesLight_u24lambda_u240`) as java.lang.Boolean;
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
