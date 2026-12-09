package com.auralys.desktop

import java.util.ArrayList
import kotlin.jvm.internal.SourceDebugExtension

@SourceDebugExtension(["SMAP\nLyrics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Lyrics.kt\ncom/auralys/desktop/Query\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,452:1\n777#2:453\n873#2,2:454\n*S KotlinDebug\n*F\n+ 1 Lyrics.kt\ncom/auralys/desktop/Query\n*L\n72#1:453\n72#1:454,2\n*E\n"])
private class Query(title: String, artist: String, album: String?, durationSec: Int, videoId: String) {
   public final val title: String
   public final val artist: String
   public final val album: String?
   public final val durationSec: Int
   public final val videoId: String
   public final val cleanTitle: String
   public final val titles: List<String>

   init {
      this.title = title;
      this.artist = artist;
      this.album = album;
      this.durationSec = durationSec;
      this.videoId = videoId;
      this.cleanTitle = LyricsKt.access$cleanTitle(this.title);
      val var16: java.lang.Iterable = CollectionsKt.listOf(new java.lang.String[]{this.title, this.cleanTitle});
      val `destination$iv$iv`: java.util.Collection = new ArrayList();

      for (Object element$iv$iv : var16) {
         if (!StringsKt.isBlank(`element$iv$iv` as java.lang.String)) {
            `destination$iv$iv`.add(`element$iv$iv`);
         }
      }

      this.titles = CollectionsKt.distinct(`destination$iv$iv` as java.util.List);
   }
}
