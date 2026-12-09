package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.text.Normalizer
import java.text.Normalizer.Form
import java.util.ArrayList
import java.util.Locale
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nPalette.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Palette.kt\ncom/auralys/desktop/PaletteMath\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,275:1\n777#2:276\n873#2,2:277\n777#2:279\n873#2,2:280\n2091#2,3:282\n777#2:285\n873#2,2:286\n1801#2,10:288\n2199#2:298\n2200#2:301\n1811#2:302\n1745#2:303\n1820#2,3:304\n1#3:299\n1#3:300\n*S KotlinDebug\n*F\n+ 1 Palette.kt\ncom/auralys/desktop/PaletteMath\n*L\n76#1:276\n76#1:277,2\n80#1:279\n80#1:280,2\n86#1:282,3\n98#1:285\n98#1:286,2\n100#1:288,10\n100#1:298\n100#1:301\n100#1:302\n103#1:303\n103#1:304,3\n100#1:300\n*E\n"])
public object PaletteMath {
   public const val MaxResults: Int = 40

   public fun normalize(text: String): String {
      var var10000: java.lang.String = text.toLowerCase(Locale.ROOT);
      var10000 = Normalizer.normalize(var10000, Form.NFD);
      return StringsKt.trim(new Regex("[^\\p{L}\\p{N}]+").replace(new Regex("\\p{Mn}+").replace(var10000, ""), " ")).toString();
   }

   public fun score(query: String, entry: PaletteEntry): Int? {
      val var18: java.lang.Iterable = StringsKt.split$default(this.normalize(query), new char[]{' '}, false, 0, 6, null);
      val total: java.util.Collection = new ArrayList();

      for (Object element$iv$iv : $this$filter$iv) {
         if ((`$this$any$iv` as java.lang.String).length() > 0) {
            total.add(`$this$any$iv`);
         }
      }

      val tokens: java.util.List = total as java.util.List;
      if ((total as java.util.List).isEmpty()) {
         return 0;
      } else {
         val var19: java.lang.String = this.normalize(entry.getTitle());
         val var20: java.lang.String = "$var19 ${this.normalize(entry.getKeywords())}";
         val `$this$filter$ivx`: java.lang.Iterable = StringsKt.split$default(var20, new char[]{' '}, false, 0, 6, null);
         val `destination$iv$ivx`: java.util.Collection = new ArrayList();

         for (Object element$iv$ivx : $this$filter$ivx) {
            if ((`element$iv$ivx` as java.lang.String).length() > 0) {
               `destination$iv$ivx`.add(`element$iv$ivx`);
            }
         }

         val words: java.util.List = `destination$iv$ivx` as java.util.List;
         var var23: Int = 0;

         for (java.lang.String token : tokens) {
            var var37: Int = var23;
            val var10001: Byte;
            if (StringsKt.startsWith$default(var19, var26, false, 2, null)) {
               var10001 = 100;
            } else {
               val var28: java.lang.Iterable = words;
               var var38: Boolean;
               if (words is java.util.Collection && (words as java.util.Collection).isEmpty()) {
                  var38 = false;
               } else {
                  val var32: java.util.Iterator = var28.iterator();

                  while (true) {
                     if (!var32.hasNext()) {
                        var38 = false;
                        break;
                     }

                     if (StringsKt.startsWith$default(var32.next() as java.lang.String, var26, false, 2, null)) {
                        var38 = true;
                        break;
                     }
                  }
               }

               var37 = var23;
               if (var38) {
                  var10001 = 60;
               } else {
                  if (!StringsKt.contains$default(var20, var26, false, 2, null)) {
                     return null;
                  }

                  var10001 = 25;
               }
            }

            var23 = var37 + var10001;
         }

         if (StringsKt.startsWith$default(var19, this.normalize(query), false, 2, null)) {
            var23 += 50;
         }

         return var23;
      }
   }

   public fun rank(query: String, entries: List<PaletteEntry>): List<PaletteEntry> {
      if (this.normalize(query).length() == 0) {
         val var27: java.lang.Iterable = entries;
         val var31: java.util.Collection = new ArrayList();

         for (Object element$iv$iv : $this$filter$iv) {
            if ((var36 as PaletteEntry).getGroup() === PaletteGroup.PAGE || (var36 as PaletteEntry).getGroup() === PaletteGroup.ACTION) {
               var31.add(var36);
            }
         }

         return var31 as MutableList<PaletteEntry>;
      } else {
         var `$this$map$iv`: java.lang.Iterable = CollectionsKt.withIndex(entries);
         var `destination$iv$iv`: java.util.Collection = new ArrayList();

         for (Object element$iv$iv$iv : $this$map$iv) {
            val i: Int = (var11 as IndexedValue).component1();
            val e: PaletteEntry = (var11 as IndexedValue).component2() as PaletteEntry;
            val var10000: Int = INSTANCE.score(query, e);
            val var41: Triple = if (var10000 != null) new Triple(var10000.intValue(), e, i) else null;
            if (var41 != null) {
               `destination$iv$iv`.add(var41);
            }
         }

         `$this$map$iv` = CollectionsKt.take(
            CollectionsKt.sortedWith(
               `destination$iv$iv` as java.util.List,
               new PaletteMath$rank$$inlined$thenBy$3(
                  new PaletteMath$rank$$inlined$thenBy$2(new PaletteMath$rank$$inlined$thenBy$1(new PaletteMath$rank$$inlined$compareByDescending$1()))
               )
            ),
            40
         );
         `destination$iv$iv` = new ArrayList(CollectionsKt.collectionSizeOrDefault(`$this$map$iv`, 10));

         for (Object item$iv$iv : $this$map$iv) {
            `destination$iv$iv`.add((var35 as Triple).getSecond() as PaletteEntry);
         }

         return `destination$iv$iv` as MutableList<PaletteEntry>;
      }
   }
}
