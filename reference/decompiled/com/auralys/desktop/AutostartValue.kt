package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nSystemAutostart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SystemAutostart.kt\ncom/auralys/desktop/AutostartValue\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,326:1\n2091#2,3:327\n*S KotlinDebug\n*F\n+ 1 SystemAutostart.kt\ncom/auralys/desktop/AutostartValue\n*L\n167#1:327,3\n*E\n"])
public object AutostartValue {
   public const val RUN_KEY: String = "Software\\Microsoft\\Windows\\CurrentVersion\\Run"
   public const val NAME: String = "Auralys"
   public const val MINIMIZED_FLAG: String = "--minimized"

   public fun build(exe: String, minimized: Boolean): String {
      return "\"$exe\"${if (minimized) " --minimized" else ""}";
   }

   public fun parse(value: String): com.auralys.desktop.AutostartValue.Parsed? {
      val v: java.lang.String = StringsKt.trim(value).toString();
      if (v.length() == 0) {
         return null;
      } else {
         val var15: java.lang.String;
         val var16: java.lang.String;
         if (StringsKt.startsWith$default(v, "\"", false, 2, null)) {
            val `$this$any$iv`: Int = StringsKt.indexOf$default(v, '"', 1, false, 4, null);
            if (`$this$any$iv` < 0) {
               return null;
            }

            var var10000: java.lang.String = v.substring(1, `$this$any$iv`);
            var15 = var10000;
            var10000 = v.substring(`$this$any$iv` + 1);
            var16 = var10000;
         } else {
            val var17: Int = StringsKt.indexOf$default(v, " --", 0, false, 6, null);
            var var21: java.lang.String;
            if (var17 < 0) {
               var21 = v;
            } else {
               var21 = v.substring(0, var17);
            }

            var15 = var21;
            if (var17 < 0) {
               var21 = "";
            } else {
               var21 = v.substring(var17);
            }

            var16 = var21;
         }

         if (StringsKt.isBlank(var15)) {
            return null;
         } else {
            val var19: java.lang.Iterable = StringsKt.split$default(var16, new char[]{' '}, false, 0, 6, null);
            var var23: Boolean;
            if (var19 is java.util.Collection && (var19 as java.util.Collection).isEmpty()) {
               var23 = false;
            } else {
               val var7: java.util.Iterator = var19.iterator();

               while (true) {
                  if (!var7.hasNext()) {
                     var23 = false;
                     break;
                  }

                  if (StringsKt.equals(var7.next() as java.lang.String, "--minimized", true)) {
                     var23 = true;
                     break;
                  }
               }
            }

            return new AutostartValue.Parsed(var15, var23);
         }
      }
   }

   @StabilityInferred(parameters = 1)
   public class Parsed(exe: String, minimized: Boolean) {
      public final val exe: String
      public final val minimized: Boolean

      init {
         this.exe = exe;
         this.minimized = minimized;
      }
   }
}
