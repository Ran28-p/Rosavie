package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.auralys.desktop.poster.PosterSong

public sealed interface Route {
   @StabilityInferred(parameters = 1)
   public data class Album(browseId: String) : Route {
      public final val browseId: String

      init {
         this.browseId = browseId;
      }

      public operator fun component1(): String {
         return this.browseId;
      }

      public fun copy(browseId: String = this.browseId): com.auralys.desktop.Route.Album {
         return new Route.Album(browseId);
      }

      public override fun toString(): String {
         return "Album(browseId=${this.browseId})";
      }

      public override fun hashCode(): Int {
         return this.browseId.hashCode();
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else if (other !is Route.Album) {
            return false;
         } else {
            return this.browseId == (other as Route.Album).browseId;
         }
      }
   }

   @StabilityInferred(parameters = 1)
   public data class Artist(id: String) : Route {
      public final val id: String

      init {
         this.id = id;
      }

      public operator fun component1(): String {
         return this.id;
      }

      public fun copy(id: String = this.id): com.auralys.desktop.Route.Artist {
         return new Route.Artist(id);
      }

      public override fun toString(): String {
         return "Artist(id=${this.id})";
      }

      public override fun hashCode(): Int {
         return this.id.hashCode();
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else if (other !is Route.Artist) {
            return false;
         } else {
            return this.id == (other as Route.Artist).id;
         }
      }
   }

   @StabilityInferred(parameters = 1)
   public data object Downloads : Route {
      public override fun toString(): String {
         return "Downloads";
      }

      public override fun hashCode(): Int {
         return 1364494428;
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else {
            return other is Route.Downloads;
         }
      }
   }

   @StabilityInferred(parameters = 1)
   public data object Explore : Route {
      public override fun toString(): String {
         return "Explore";
      }

      public override fun hashCode(): Int {
         return -473341372;
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else {
            return other is Route.Explore;
         }
      }
   }

   @StabilityInferred(parameters = 1)
   public data object History : Route {
      public override fun toString(): String {
         return "History";
      }

      public override fun hashCode(): Int {
         return 1762741317;
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else {
            return other is Route.History;
         }
      }
   }

   @StabilityInferred(parameters = 1)
   public data object Home : Route {
      public override fun toString(): String {
         return "Home";
      }

      public override fun hashCode(): Int {
         return 935006926;
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else {
            return other is Route.Home;
         }
      }
   }

   @StabilityInferred(parameters = 1)
   public data class Library(tab: Int = 0) : Route {
      public final val tab: Int

      init {
         this.tab = tab;
      }

      public operator fun component1(): Int {
         return this.tab;
      }

      public fun copy(tab: Int = this.tab): com.auralys.desktop.Route.Library {
         return new Route.Library(tab);
      }

      public override fun toString(): String {
         return "Library(tab=${this.tab})";
      }

      public override fun hashCode(): Int {
         return Integer.hashCode(this.tab);
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else if (other !is Route.Library) {
            return false;
         } else {
            return this.tab == (other as Route.Library).tab;
         }
      }

      fun Library() {
         this(0, 1, null);
      }
   }

   @StabilityInferred(parameters = 1)
   public data object Liked : Route {
      public override fun toString(): String {
         return "Liked";
      }

      public override fun hashCode(): Int {
         return -1076042850;
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else {
            return other is Route.Liked;
         }
      }
   }

   @StabilityInferred(parameters = 1)
   public data class Local(id: String) : Route {
      public final val id: String

      init {
         this.id = id;
      }

      public operator fun component1(): String {
         return this.id;
      }

      public fun copy(id: String = this.id): com.auralys.desktop.Route.Local {
         return new Route.Local(id);
      }

      public override fun toString(): String {
         return "Local(id=${this.id})";
      }

      public override fun hashCode(): Int {
         return this.id.hashCode();
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else if (other !is Route.Local) {
            return false;
         } else {
            return this.id == (other as Route.Local).id;
         }
      }
   }

   @StabilityInferred(parameters = 1)
   public data class Mood(browseId: String, params: String?, title: String) : Route {
      public final val browseId: String
      public final val params: String?
      public final val title: String

      init {
         this.browseId = browseId;
         this.params = params;
         this.title = title;
      }

      public operator fun component1(): String {
         return this.browseId;
      }

      public operator fun component2(): String? {
         return this.params;
      }

      public operator fun component3(): String {
         return this.title;
      }

      public fun copy(browseId: String = this.browseId, params: String? = this.params, title: String = this.title): com.auralys.desktop.Route.Mood {
         return new Route.Mood(browseId, params, title);
      }

      public override fun toString(): String {
         return "Mood(browseId=${this.browseId}, params=${this.params}, title=${this.title})";
      }

      public override fun hashCode(): Int {
         return (this.browseId.hashCode() * 31 + (if (this.params == null) 0 else this.params.hashCode())) * 31 + this.title.hashCode();
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else if (other !is Route.Mood) {
            return false;
         } else {
            val var2: Route.Mood = other as Route.Mood;
            if (!(this.browseId == (other as Route.Mood).browseId)) {
               return false;
            } else if (!(this.params == var2.params)) {
               return false;
            } else {
               return this.title == var2.title;
            }
         }
      }
   }

   @StabilityInferred(parameters = 1)
   public data class Playlist(id: String) : Route {
      public final val id: String

      init {
         this.id = id;
      }

      public operator fun component1(): String {
         return this.id;
      }

      public fun copy(id: String = this.id): com.auralys.desktop.Route.Playlist {
         return new Route.Playlist(id);
      }

      public override fun toString(): String {
         return "Playlist(id=${this.id})";
      }

      public override fun hashCode(): Int {
         return this.id.hashCode();
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else if (other !is Route.Playlist) {
            return false;
         } else {
            return this.id == (other as Route.Playlist).id;
         }
      }
   }

   @StabilityInferred(parameters = 0)
   public data class Poster(songs: List<PosterSong>) : Route {
      public final val songs: List<PosterSong>

      init {
         this.songs = songs;
      }

      public operator fun component1(): List<PosterSong> {
         return this.songs;
      }

      public fun copy(songs: List<PosterSong> = this.songs): com.auralys.desktop.Route.Poster {
         return new Route.Poster(songs);
      }

      public override fun toString(): String {
         return "Poster(songs=${this.songs})";
      }

      public override fun hashCode(): Int {
         return this.songs.hashCode();
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else if (other !is Route.Poster) {
            return false;
         } else {
            return this.songs == (other as Route.Poster).songs;
         }
      }
   }

   @StabilityInferred(parameters = 1)
   public data object Recap : Route {
      public override fun toString(): String {
         return "Recap";
      }

      public override fun hashCode(): Int {
         return -1070628688;
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else {
            return other is Route.Recap;
         }
      }
   }

   @StabilityInferred(parameters = 1)
   public data object Search : Route {
      public override fun toString(): String {
         return "Search";
      }

      public override fun hashCode(): Int {
         return 1198834647;
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else {
            return other is Route.Search;
         }
      }
   }

   @StabilityInferred(parameters = 1)
   public data class Settings(section: Int = 0) : Route {
      public final val section: Int

      init {
         this.section = section;
      }

      public operator fun component1(): Int {
         return this.section;
      }

      public fun copy(section: Int = this.section): com.auralys.desktop.Route.Settings {
         return new Route.Settings(section);
      }

      public override fun toString(): String {
         return "Settings(section=${this.section})";
      }

      public override fun hashCode(): Int {
         return Integer.hashCode(this.section);
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else if (other !is Route.Settings) {
            return false;
         } else {
            return this.section == (other as Route.Settings).section;
         }
      }

      fun Settings() {
         this(0, 1, null);
      }
   }

   @StabilityInferred(parameters = 1)
   public data object Stats : Route {
      public override fun toString(): String {
         return "Stats";
      }

      public override fun hashCode(): Int {
         return -1069259632;
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else {
            return other is Route.Stats;
         }
      }
   }
}
