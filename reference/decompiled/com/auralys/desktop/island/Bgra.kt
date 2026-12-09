package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nIslandGeometry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IslandGeometry.kt\ncom/auralys/desktop/island/Bgra\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,488:1\n1945#2,3:489\n*S KotlinDebug\n*F\n+ 1 IslandGeometry.kt\ncom/auralys/desktop/island/Bgra\n*L\n204#1:489,3\n*E\n"])
public object Bgra {
   public fun premultiply(argb: Int): Int {
      val a: Int = argb ushr 24;
      label11:
      if (argb ushr 24 == 255) {
         return argb;
      } else {
         return if (a == 0)
            0
            else
            a shl 24 or ((argb shr 16 and 255) * a + 127) / 255 shl 16 or ((argb shr 8 and 255) * a + 127) / 255 shl 8 or ((argb and 255) * a + 127) / 255;
      }
   }

   public fun near(a: Int, b: Int, tol: Int): Boolean {
      val `$this$all$iv`: java.lang.Iterable = (new IntRange(0, 3)) as java.lang.Iterable;
      val var10000: Boolean;
      if (`$this$all$iv` is java.util.Collection && (`$this$all$iv` as java.util.Collection).isEmpty()) {
         var10000 = true;
      } else {
         val var6: java.util.Iterator = `$this$all$iv`.iterator();

         while (var6.hasNext()) {
            val `element$iv`: Int = (var6 as IntIterator).nextInt();
            if (Math.abs((a ushr `element$iv` * 8 and 255) - (b ushr `element$iv` * 8 and 255)) > tol) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }
}
