package com.auralys.desktop

import com.metrolist.innertube.models.Album
import com.metrolist.innertube.models.Artist
import com.metrolist.innertube.models.SongItem

public fun SongItem.toSaved(): SavedSong {
   val var10002: java.lang.String = `$this$toSaved`.getId();
   val var10003: java.lang.String = `$this$toSaved`.getTitle();
   val var10004: java.lang.String = CollectionsKt.joinToString$default(
      `$this$toSaved`.getArtists(), ", ", null, null, 0, null, StoreKt::toSaved$lambda$0, 30, null
   );
   val var10005: java.lang.String = `$this$toSaved`.getThumbnail();
   val var10006: Int = `$this$toSaved`.getDuration();
   val var10007: Artist = CollectionsKt.firstOrNull(`$this$toSaved`.getArtists()) as Artist;
   val var1: java.lang.String = if (var10007 != null) var10007.getId() else null;
   val var10008: Album = `$this$toSaved`.getAlbum();
   val var2: java.lang.String = if (var10008 != null) var10008.getId() else null;
   val var10009: Album = `$this$toSaved`.getAlbum();
   return new SavedSong(var10002, var10003, var10004, var10005, var10006, var1, var2, if (var10009 != null) var10009.getName() else null);
}

public fun SavedSong.toSong(): SongItem {
   return new SongItem(
      `$this$toSong`.getId(),
      `$this$toSong`.getTitle(),
      CollectionsKt.listOf(new Artist(`$this$toSong`.getArtist(), `$this$toSong`.getArtistId())),
      if (`$this$toSong`.getAlbumId() != null && `$this$toSong`.getAlbum() != null) new Album(`$this$toSong`.getAlbum(), `$this$toSong`.getAlbumId()) else null,
      `$this$toSong`.getDuration(),
      null,
      null,
      null,
      `$this$toSong`.getThumb(),
      false,
      null,
      null,
      null,
      null,
      null,
      false,
      null,
      130784,
      null
   );
}

fun `toSaved$lambda$0`(it: Artist): java.lang.CharSequence {
   return it.getName();
}
