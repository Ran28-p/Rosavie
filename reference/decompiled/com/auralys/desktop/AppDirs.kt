package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.io.File
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nSingleInstance.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleInstance.kt\ncom/auralys/desktop/AppDirs\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1#2:62\n*E\n"])
public object AppDirs {
   public final val data: File

   @JvmStatic
   fun {
      val var10000: java.lang.String = System.getProperty("auralys.data");
      val var5: File;
      if (var10000 != null) {
         var5 = new File(var10000);
      } else {
         var5 = new File;
         var var10002: java.lang.String = System.getenv("APPDATA");
         if (var10002 == null) {
            var10002 = System.getProperty("user.home");
         }

         var5./* $VF: Unable to resugar constructor */<init>(var10002, "Auralys");
      }

      var5.mkdirs();
      data = var5;
   }
}
