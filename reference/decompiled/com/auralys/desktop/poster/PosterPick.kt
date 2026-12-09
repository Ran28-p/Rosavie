package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred
import com.metrolist.innertube.models.SongItem
import java.util.ArrayList
import java.util.HashSet
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nPosterPicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PosterPicker.kt\ncom/auralys/desktop/poster/PosterPick\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,152:1\n1855#2,8:153\n1745#2:161\n1820#2,3:162\n1855#2,8:165\n777#2:173\n873#2,2:174\n*S KotlinDebug\n*F\n+ 1 PosterPicker.kt\ncom/auralys/desktop/poster/PosterPick\n*L\n61#1:153,8\n61#1:161\n61#1:162,3\n67#1:165,8\n67#1:173\n67#1:174,2\n*E\n"])
public object PosterPick {
   public const val MAX: Int = 5

   public fun toggle(selected: List<String>, id: String, max: Int = 5): List<String> {
      return if (selected.contains(id)) CollectionsKt.minus(selected, id) else (if (selected.size() >= max) selected else CollectionsKt.plus(selected, id));
   }

   public fun isDisabled(selected: List<String>, id: String, max: Int = 5): Boolean {
      return !selected.contains(id) && selected.size() >= max;
   }

   public fun firstIds(songs: List<SongItem>, max: Int = 5): List<String> {
      var `$this$map$iv`: java.lang.Iterable = songs;
      val `$this$mapTo$iv$iv`: HashSet = new HashSet();
      val `destination$iv$iv`: ArrayList = new ArrayList();

      for (Object e$iv : $this$distinctBy$iv) {
         if (`$this$mapTo$iv$iv`.add((`e$iv` as SongItem).getId())) {
            `destination$iv$iv`.add(`e$iv`);
         }
      }

      `$this$map$iv` = CollectionsKt.take(`destination$iv$iv`, max);
      val var15: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(`$this$map$iv`, 10));

      for (Object item$iv$iv : $this$distinctBy$iv) {
         var15.add((var19 as SongItem).getId());
      }

      return var15 as MutableList<java.lang.String>;
   }

   public fun counter(selected: List<String>, max: Int = 5): String {
      return "${selected.size()} dari $max";
   }

   public fun chosen(songs: List<SongItem>, selected: List<String>): List<SongItem> {
      var `$this$filter$iv`: java.lang.Iterable = songs;
      val `$this$filterTo$iv$iv`: HashSet = new HashSet();
      val `destination$iv$iv`: ArrayList = new ArrayList();

      for (Object e$iv : $this$distinctBy$iv) {
         if (`$this$filterTo$iv$iv`.add((`e$iv` as SongItem).getId())) {
            `destination$iv$iv`.add(`e$iv`);
         }
      }

      `$this$filter$iv` = `destination$iv$iv`;
      val var14: java.util.Collection = new ArrayList();

      for (Object element$iv$iv : $this$distinctBy$iv) {
         if (selected.contains((var18 as SongItem).getId())) {
            var14.add(var18);
         }
      }

      return var14 as MutableList<SongItem>;
   }

   public fun canContinue(selected: List<String>): Boolean {
      return !selected.isEmpty();
   }
}
