package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.metrolist.innertube.YouTube.SearchFilter
import com.metrolist.innertube.models.Artist
import com.metrolist.innertube.models.SongItem
import com.metrolist.innertube.models.YTItem
import java.text.Normalizer
import java.text.Normalizer.Form
import java.util.ArrayList
import java.util.Locale
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nSearchRanking.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchRanking.kt\ncom/auralys/desktop/SearchRanking\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,152:1\n832#2:153\n862#2,2:154\n812#2,12:156\n363#2,7:168\n832#2:175\n862#2,2:176\n2091#2,3:179\n296#2,2:182\n2118#2,4:184\n777#2:188\n873#2,2:189\n1801#2,10:191\n2199#2:201\n2200#2:203\n1811#2:204\n1550#2:205\n1639#2,5:206\n777#2:211\n873#2,2:212\n1#3:178\n1#3:202\n*S KotlinDebug\n*F\n+ 1 SearchRanking.kt\ncom/auralys/desktop/SearchRanking\n*L\n27#1:153\n27#1:154,2\n36#1:156,12\n40#1:168,7\n41#1:175\n41#1:176,2\n52#1:179,3\n54#1:182,2\n59#1:184,4\n67#1:188\n67#1:189,2\n67#1:191,10\n67#1:201\n67#1:203\n67#1:204\n77#1:205\n77#1:206,5\n81#1:211\n81#1:212,2\n67#1:202\n*E\n"])
public object SearchRanking {
   private final val MEDLEY_INTENT: Set<String> =
      SetsKt.setOf(new java.lang.String[]{"medley", "mashup", "mix", "nonstop", "kompilasi", "compilation", "full", "album"})
      private const val FAR_LONGER_FACTOR: Double = 2.5
   private const val FAR_LONGER_MIN_SECONDS: Int = 360
   private final val WORD_SPLIT: Regex = new Regex("[^\\p{L}\\p{N}]+")
   private final val MEDLEY_WORD: Regex = new Regex("\\b(medley|mashup|non-?stop)\\b", RegexOption.IGNORE_CASE)

   private fun YTItem.isVideoRow(): Boolean {
      return `$this$isVideoRow` is SongItem && !(`$this$isVideoRow` as SongItem).isEpisode() && (`$this$isVideoRow` as SongItem).isVideoSong();
   }

   public fun musicOnly(items: List<YTItem>): List<YTItem> {
      val `$this$filterNot$iv`: java.lang.Iterable = items;
      val `destination$iv$iv`: java.util.Collection = new ArrayList();

      for (Object element$iv$iv : $this$filterNot$iv) {
         if (!INSTANCE.isVideoRow(`element$iv$iv` as YTItem)) {
            `destination$iv$iv`.add(`element$iv$iv`);
         }
      }

      return `destination$iv$iv` as MutableList<YTItem>;
   }

   public fun musicOnlyFor(filter: SearchFilter, items: List<YTItem>): List<YTItem> {
      return if (SearchFilter.equals-impl0(filter, SearchFilter.Companion.getFILTER_SONG-QembvnQ())) this.musicOnly(items) else items;
   }

   public fun forFilter(filter: SearchFilter, query: String, items: List<YTItem>): List<YTItem> {
      if (!SearchFilter.equals-impl0(filter, SearchFilter.Companion.getFILTER_SONG-QembvnQ())) {
         return items;
      } else {
         val clean: java.util.List = this.musicOnly(items);
         val lead: java.lang.Iterable = clean;
         val it: java.util.Collection = new ArrayList();

         for (Object element$iv$iv : $this$filterIsInstance$iv) {
            if (`$i$f$filterNotTo` is SongItem) {
               it.add(`$i$f$filterNotTo`);
            }
         }

         val songs: java.util.List = it as java.util.List;
         var var10000: SongItem = this.pickTopSong(query, it as MutableList<SongItem>);
         if (var10000 == null) {
            return clean;
         } else {
            val var17: SongItem = var10000;
            var10000 = CollectionsKt.firstOrNull(songs) as SongItem;
            if ((if (var10000 != null) var10000.getId() else null) == var10000.getId()) {
               return clean;
            } else {
               var var22: Int = 0;
               val var24: java.util.Iterator = clean.iterator();

               while (true) {
                  if (!var24.hasNext()) {
                     var31 = -1;
                     break;
                  }

                  if (var24.next() as YTItem is SongItem) {
                     var31 = var22;
                     break;
                  }

                  var22++;
               }

               val `$this$filterNot$iv`: java.lang.Iterable = clean;
               val `destination$iv$ivx`: java.util.Collection = new ArrayList();

               for (Object element$iv$ivx : $this$filterNot$iv) {
                  if (!((`element$iv$ivx` as YTItem).getId() == var17.getId())) {
                     `destination$iv$ivx`.add(`element$iv$ivx`);
                  }
               }

               val var19: java.util.List = CollectionsKt.toMutableList(`destination$iv$ivx` as java.util.List);
               var19.add(RangesKt.coerceAtLeast(var31, 0), var17);
               return var19;
            }
         }
      }
   }

   public fun pickTopSong(query: String?, candidates: List<SongItem>): SongItem? {
      var var10000: SongItem = CollectionsKt.firstOrNull(candidates) as SongItem;
      if (var10000 == null) {
         return null;
      } else {
         var var10001: java.lang.String = query;
         if (query == null) {
            var10001 = "";
         }

         val tokens: java.util.Set = this.tokens(var10001);
         if (!tokens.isEmpty()) {
            var var17: java.lang.String = query;
            if (query == null) {
               var17 = "";
            }

            if (!StringsKt.contains$default(var17, '/', false, 2, null)) {
               val `$this$any$iv`: java.lang.Iterable = tokens;
               var var18: Boolean;
               if (tokens is java.util.Collection && (tokens as java.util.Collection).isEmpty()) {
                  var18 = false;
               } else {
                  val `$i$f$firstOrNull`: java.util.Iterator = `$this$any$iv`.iterator();

                  while (true) {
                     if (!`$i$f$firstOrNull`.hasNext()) {
                        var18 = false;
                        break;
                     }

                     if (MEDLEY_INTENT.contains(`$i$f$firstOrNull`.next() as java.lang.String)) {
                        var18 = true;
                        break;
                     }
                  }
               }

               if (!var18) {
                  if (!this.isSuspicious(var10000, candidates, tokens)) {
                     return var10000;
                  }

                  val var14: java.util.Iterator = CollectionsKt.drop(candidates, 1).iterator();

                  while (true) {
                     if (!var14.hasNext()) {
                        var19 = null;
                        break;
                     }

                     val var15: Any = var14.next();
                     if (INSTANCE.matches(var15 as SongItem, tokens) && !INSTANCE.isSuspicious(var15 as SongItem, candidates, tokens)) {
                        var19 = var15;
                        break;
                     }
                  }

                  var10000 = var19 as SongItem;
                  if (var19 as SongItem == null) {
                     var10000 = var10000;
                  }

                  return var10000;
               }
            }
         }

         return var10000;
      }
   }

   public fun looksLikeMedley(title: String): Boolean {
      val var9: java.lang.Iterable = StringsKt.split$default(title, new java.lang.String[]{" / "}, false, 0, 6, null);
      val var10: Int;
      if (var9 is java.util.Collection && (var9 as java.util.Collection).isEmpty()) {
         var10 = 0;
      } else {
         val `count$iv`: Int = 0;

         for (Object element$iv : $this$count$iv) {
            if (!StringsKt.isBlank(`element$iv` as java.lang.String)) {
               if (++`count$iv` < 0) {
                  CollectionsKt.throwCountOverflow();
               }
            }
         }

         var10 = `count$iv`;
      }

      return var10 >= 3 || MEDLEY_WORD.containsMatchIn(title);
   }

   private fun isSuspicious(song: SongItem, all: List<SongItem>, queryTokens: Set<String>): Boolean {
      if (this.looksLikeMedley(song.getTitle())) {
         return true;
      } else {
         var var10000: Int = song.getDuration();
         if (var10000 == null) {
            return false;
         } else {
            val length: Int = var10000;
            if (length < 360) {
               return false;
            } else {
               var median: java.lang.Iterable = all;
               var `destination$iv$iv`: java.util.Collection = new ArrayList();

               for (Object element$iv$iv : $this$filter$iv) {
                  if (!((`$i$f$forEach` as SongItem).getId() == song.getId())
                     && INSTANCE.matches(`$i$f$forEach` as SongItem, queryTokens)
                     && !INSTANCE.looksLikeMedley((`$i$f$forEach` as SongItem).getTitle())) {
                     `destination$iv$iv`.add(`$i$f$forEach`);
                  }
               }

               median = `destination$iv$iv` as java.util.List;
               `destination$iv$iv` = new ArrayList();

               for (Object element$iv$iv$iv : $this$filter$iv) {
                  var10000 = (var28 as SongItem).getDuration();
                  if (var10000 != null) {
                     `destination$iv$iv`.add(var10000);
                  }
               }

               val reference: java.util.List = CollectionsKt.sorted(`destination$iv$iv` as java.util.List);
               if (reference.isEmpty()) {
                  return false;
               } else {
                  return length > (reference.get(reference.size() / 2) as java.lang.Number).intValue() * 2.5;
               }
            }
         }
      }
   }

   private fun matches(song: SongItem, queryTokens: Set<String>): Boolean {
      val titleTokens: java.util.Set = this.tokens(song.getTitle());
      if (titleTokens.containsAll(queryTokens)) {
         return true;
      } else {
         val `$this$flatMap$iv`: java.lang.Iterable = song.getArtists();
         val `destination$iv$iv`: java.util.Collection = new ArrayList();

         for (Object element$iv$iv : $this$flatMap$iv) {
            CollectionsKt.addAll(`destination$iv$iv`, INSTANCE.tokens((`element$iv$iv` as Artist).getName()));
         }

         return SetsKt.plus(titleTokens, `destination$iv$iv` as java.util.List).containsAll(queryTokens);
      }
   }

   private fun tokens(text: String): Set<String> {
      var var10000: java.lang.String = text.toLowerCase(Locale.ROOT);
      var10000 = Normalizer.normalize(var10000, Form.NFD);
      val var12: java.lang.Iterable = WORD_SPLIT.split(new Regex("\\p{Mn}+").replace(var10000, ""), 0);
      val `destination$iv$iv`: java.util.Collection = new ArrayList();

      for (Object element$iv$iv : var12) {
         if ((`element$iv$iv` as java.lang.String).length() > 0) {
            `destination$iv$iv`.add(`element$iv$iv`);
         }
      }

      return CollectionsKt.toSet(`destination$iv$iv` as java.util.List);
   }
}
