package com.auralys.desktop.sync

public fun syncCountLines(c: SyncCounts): List<String> {
   val var1: java.util.List = CollectionsKt.createListBuilder();
   if (c.getNewPlaylists() > 0) {
      var1.add("${c.getNewPlaylists()} playlist baru");
   }

   if (c.getPlaylistsExtended() > 0) {
      var1.add("${c.getPlaylistsExtended()} playlist bertambah lagu");
   }

   if (c.getSongsAddedToPlaylists() > 0) {
      var1.add("${c.getSongsAddedToPlaylists()} lagu baru di dalam playlist");
   }

   if (c.getNewLiked() > 0) {
      var1.add("${c.getNewLiked()} lagu disukai baru");
   }

   if (c.getNewSaved() > 0) {
      var1.add("${c.getNewSaved()} album, artis, atau playlist tersimpan baru");
   }

   if (c.getNewEvents() > 0) {
      var1.add("${c.getNewEvents()} riwayat putar baru");
   }

   if (c.getNewSearches() > 0) {
      var1.add("${c.getNewSearches()} pencarian baru");
   }

   if (c.getNewDays() > 0) {
      var1.add("${c.getNewDays()} hari dengar baru");
   }

   return CollectionsKt.build(var1);
}
