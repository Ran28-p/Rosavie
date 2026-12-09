package com.auralys.desktop

import kotlin.enums.EnumEntries
import kotlin.jvm.internal.SourceDebugExtension

public enum class LoudnessLevel(label: String, targetLufs: Double) {
   AGGRESSIVE("Agresif", -7.0),
   LOUD("Keras", -11.0),
   BALANCED("Seimbang", -14.0),
   QUIET("Pelan", -19.0)
   public final val label: String
   public final val targetLufs: Double
   @JvmStatic
   public LoudnessLevel.Companion Companion = new LoudnessLevel.Companion(null);
   @JvmStatic
   private LoudnessLevel DEFAULT = LoudnessLevel.AGGRESSIVE;

   init {
      this.label = label;
      this.targetLufs = targetLufs;
   }

   @JvmStatic
   fun getEntries(): EnumEntries<LoudnessLevel> {
      return $ENTRIES;
   }

   @SourceDebugExtension(["SMAP\nLoudness.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Loudness.kt\ncom/auralys/desktop/LoudnessLevel$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,351:1\n296#2,2:352\n*S KotlinDebug\n*F\n+ 1 Loudness.kt\ncom/auralys/desktop/LoudnessLevel$Companion\n*L\n25#1:352,2\n*E\n"])
   public companion object {
      public final val DEFAULT: LoudnessLevel

      public fun parse(name: String?): LoudnessLevel {
         val var4: java.util.Iterator = (LoudnessLevel.getEntries() as java.lang.Iterable).iterator();

         var var10000: Any;
         while (true) {
            if (var4.hasNext()) {
               val `element$iv`: Any = var4.next();
               if (!((`element$iv` as LoudnessLevel).name() == name)) {
                  continue;
               }

               var10000 = (LoudnessLevel)`element$iv`;
               break;
            }

            var10000 = null;
            break;
         }

         var10000 = var10000;
         if (var10000 == null) {
            var10000 = this.getDEFAULT();
         }

         return var10000;
      }
   }
}
