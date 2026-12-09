package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nSystemAutostart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SystemAutostart.kt\ncom/auralys/desktop/LaunchArgs\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,326:1\n15309#2,2:327\n*S KotlinDebug\n*F\n+ 1 SystemAutostart.kt\ncom/auralys/desktop/LaunchArgs\n*L\n244#1:327,2\n*E\n"])
public object LaunchArgs {
   public fun minimized(args: Array<String>): Boolean {
      val `$this$any$iv`: Array<Any> = args;
      var var4: Int = 0;
      val var5: Int = args.length;

      var var10000: Boolean;
      while (true) {
         if (var4 >= var5) {
            var10000 = false;
            break;
         }

         if (StringsKt.equals((java.lang.String)`$this$any$iv`[var4], "--minimized", true)) {
            var10000 = true;
            break;
         }

         var4++;
      }

      return var10000;
   }

   public fun plan(args: Array<String>, trayExpected: Boolean): com.auralys.desktop.LaunchArgs.Plan {
      val hidden: Boolean = this.minimized(args) && trayExpected;
      return new LaunchArgs.Plan(hidden, !ArraysKt.contains(args, "--no-splash") && !hidden);
   }

   @StabilityInferred(parameters = 1)
   public class Plan(startHidden: Boolean, splash: Boolean) {
      public final val startHidden: Boolean
      public final val splash: Boolean

      init {
         this.startHidden = startHidden;
         this.splash = splash;
      }
   }
}
