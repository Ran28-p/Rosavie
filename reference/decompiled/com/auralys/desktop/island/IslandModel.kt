package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nIslandModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IslandModel.kt\ncom/auralys/desktop/island/IslandModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,341:1\n1#2:342\n*E\n"])
public class IslandModel(clock: () -> Long) {
   private final val clock: () -> Long

   public final var config: IslandConfig
      private set

   public final var facts: IslandFacts
      private set

   public final var expanded: Boolean
      private set

   public final var pinned: Boolean
      private set

   public final var page: IslandPage
      private set

   public final var menuOpen: Boolean
      private set

   public final var hovering: Boolean
      private set

   public final var hiddenUntilNextSong: Boolean
      private set

   public final var toast: com.auralys.desktop.island.IslandModel.Toast?
      private set

   public final var songKey: String?
      private set

   private final var openAt: Long
   private final var closeAt: Long
   private final var volumeUntil: Long
   private final var menuUntil: Long
   private final var pausedSince: Long

   public final val toastActive: Boolean
      public final get() {
         val var10000: Boolean;
         if (this.toast != null) {
            val it: IslandModel.Toast = this.toast;
            var10000 = (this.clock.invoke() as java.lang.Number).longValue() < it.getUntilMs();
         } else {
            var10000 = false;
         }

         return var10000;
      }


   public final val volumeActive: Boolean
      public final get() {
         return (this.clock.invoke() as java.lang.Number).longValue() < this.volumeUntil;
      }


   public final val volumeInline: Boolean
      public final get() {
         return this.expanded && this.getVolumeActive();
      }


   public final val forceTitle: Boolean
      public final get() {
         return this.getToastActive()
            && (if (this.toast != null) this.toast.getKind() else null) === IslandToastKind.SONG
            && this.config.getStyle() === IslandStyle.SATU_BARIS
            && this.facts.getHasSong();
      }


   public final val surface: IslandSurface
      public final get() {
         if (this.suppressed()) {
            return IslandSurface.NONE;
         } else {
            var var10000: IslandSurface;
            if (this.menuOpen) {
               var10000 = IslandSurface.MENU;
            } else if (this.expanded && this.facts.getHasSong()) {
               var10000 = if (this.page === IslandPage.LYRICS) IslandSurface.LYRICS else IslandSurface.MUSIC;
            } else if (this.getVolumeActive()) {
               var10000 = IslandSurface.VOLUME;
            } else if (this.getForceTitle()) {
               var10000 = IslandSurface.LINE;
            } else if (this.getToastActive()) {
               var10000 = IslandSurface.TOAST;
            } else if (!this.facts.getHasSong()) {
               var10000 = IslandSurface.NONE;
            } else {
               switch (IslandModel.WhenMappings.$EnumSwitchMapping$0[this.config.getStyle().ordinal()]) {
                  case 1:
                     var10000 = IslandSurface.COMPACT;
                     break;
                  case 2:
                     var10000 = IslandSurface.LINE;
                     break;
                  case 3:
                     var10000 = IslandSurface.HOTZONE;
                     break;
                  default:
                     throw new NoWhenBranchMatchedException();
               }
            }

            return var10000;
         }
      }


   init {
      this.clock = clock;
      this.config = new IslandConfig(
         false,
         null,
         false,
         false,
         0,
         false,
         false,
         false,
         null,
         false,
         false,
         null,
         0,
         0,
         0,
         0,
         0,
         0L,
         0L,
         0,
         false,
         false,
         false,
         false,
         false,
         false,
         false,
         null,
         null,
         null,
         0,
         false,
         false,
         false,
         false,
         false,
         0,
         0,
         0,
         false,
         -1,
         255,
         null
      );
      this.facts = new IslandFacts(false, false, false, false, false, 31, null);
      this.page = IslandPage.MUSIC;
      this.openAt = java.lang.Long.MAX_VALUE;
      this.closeAt = java.lang.Long.MAX_VALUE;
      this.menuUntil = java.lang.Long.MAX_VALUE;
   }

   private fun pausedTooLong(): Boolean {
      return this.config.getPauseHideSec() > 0
         && this.pausedSince > 0L
         && (this.clock.invoke() as java.lang.Number).longValue() - this.pausedSince >= this.config.getPauseHideSec() * 1000L;
   }

   private fun suppressed(): Boolean {
      return !this.config.getEnabled()
         || this.facts.getFailed()
         || this.hiddenUntilNextSong
         || this.config.getHideFullscreen() && this.facts.getFullscreen()
         || this.config.getHideWhenAppActive() && this.facts.getAppActive()
         || this.config.getOnlyPlaying() && !this.facts.getPlaying()
         || this.pausedTooLong();
   }

   public fun setConfig(c: IslandConfig) {
      val styleChanged: Boolean = c.getStyle() != this.config.getStyle();
      this.config = c;
      if (!c.getEnabled()) {
         this.collapse();
      }

      if (styleChanged) {
         this.hiddenUntilNextSong = false;
      }
   }

   public fun setFacts(f: IslandFacts) {
      val wasPaused: Boolean = this.pausedSince > 0L;
      this.facts = f;
      if (!f.getHasSong() || f.getPlaying()) {
         this.pausedSince = 0L;
      } else if (!wasPaused) {
         this.pausedSince = (this.clock.invoke() as java.lang.Number).longValue();
      }

      if (!f.getHasSong()) {
         this.collapse();
      }
   }

   public fun hoverEnter() {
      this.hovering = true;
      this.closeAt = java.lang.Long.MAX_VALUE;
      if (this.config.getOpenOnHover()
         && !this.expanded
         && !this.menuOpen
         && this.getSurface() != IslandSurface.NONE
         && this.facts.getHasSong()
         && this.openAt == java.lang.Long.MAX_VALUE) {
         this.openAt = (this.clock.invoke() as java.lang.Number).longValue() + this.config.getOpenMs();
      }
   }

   public fun hoverLeave() {
      this.hovering = false;
      this.openAt = java.lang.Long.MAX_VALUE;
      if (this.menuOpen || this.expanded && !this.pinned) {
         this.closeAt = (this.clock.invoke() as java.lang.Number).longValue() + this.config.getCloseMs();
      }
   }

   public fun bodyClick() {
      if (!this.menuOpen) {
         if (this.facts.getHasSong()) {
            if (!this.expanded) {
               this.open();
            } else {
               this.pinned = !this.pinned;
               if (!this.pinned && !this.hovering) {
                  this.closeAt = (this.clock.invoke() as java.lang.Number).longValue() + this.config.getCloseMs();
               } else if (this.pinned) {
                  this.closeAt = java.lang.Long.MAX_VALUE;
               }
            }
         }
      }
   }

   private fun open() {
      this.expanded = true;
      this.openAt = java.lang.Long.MAX_VALUE;
      this.closeAt = java.lang.Long.MAX_VALUE;
   }

   public fun collapse() {
      this.expanded = false;
      this.pinned = false;
      this.menuOpen = false;
      this.openAt = java.lang.Long.MAX_VALUE;
      this.closeAt = java.lang.Long.MAX_VALUE;
      this.menuUntil = java.lang.Long.MAX_VALUE;
   }

   public fun setPage(p: IslandPage) {
      this.page = p;
   }

   public fun toggleLyrics() {
      this.page = if (this.page === IslandPage.LYRICS) IslandPage.MUSIC else IslandPage.LYRICS;
   }

   public fun songChanged(key: String?) {
      if (!(key == this.songKey)) {
         this.songKey = key;
         if (key != null) {
            this.hiddenUntilNextSong = false;
            this.showToast(IslandToastKind.SONG, "");
         }
      }
   }

   private fun toastWanted(kind: IslandToastKind): Boolean {
      var var10000: Boolean;
      switch (IslandModel.WhenMappings.$EnumSwitchMapping$1[kind.ordinal()]) {
         case 1:
            var10000 = this.config.getToastSong();
            break;
         case 2:
            var10000 = this.config.getToastSleep();
            break;
         case 3:
            var10000 = this.config.getToastDownload();
            break;
         case 4:
            var10000 = this.config.getToastSync();
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      return var10000;
   }

   public fun showToast(kind: IslandToastKind, text: String) {
      if (this.toastWanted(kind)) {
         val ms: Long = if (kind === IslandToastKind.SLEEP) 4000L else 3000L;
         this.toast = new IslandModel.Toast(kind, text, (this.clock.invoke() as java.lang.Number).longValue() + ms);
      }
   }

   public fun dismissToast() {
      this.toast = null;
   }

   public fun volumeChanged() {
      if (this.config.getToastVolume()) {
         this.volumeUntil = (this.clock.invoke() as java.lang.Number).longValue() + 1400L;
      }
   }

   public fun openMenu() {
      if (this.facts.getHasSong() || this.getSurface() != IslandSurface.NONE) {
         this.menuOpen = true;
         this.openAt = java.lang.Long.MAX_VALUE;
         this.menuUntil = (this.clock.invoke() as java.lang.Number).longValue() + 6000L;
         this.closeAt = if (this.hovering) java.lang.Long.MAX_VALUE else (this.clock.invoke() as java.lang.Number).longValue() + this.config.getCloseMs();
      }
   }

   public fun closeMenu() {
      this.menuOpen = false;
      this.menuUntil = java.lang.Long.MAX_VALUE;
      if (this.expanded && !this.pinned && !this.hovering) {
         this.closeAt = (this.clock.invoke() as java.lang.Number).longValue() + this.config.getCloseMs();
      }
   }

   public fun hideUntilNextSong() {
      this.hiddenUntilNextSong = true;
      this.collapse();
   }

   public fun tick(): Boolean {
      val t: Long = (this.clock.invoke() as java.lang.Number).longValue();
      val before: IslandSurface = this.getSurface();
      if (this.openAt <= t) {
         this.openAt = java.lang.Long.MAX_VALUE;
         if (this.hovering && this.facts.getHasSong() && !this.menuOpen) {
            this.open();
         }
      }

      if (this.closeAt <= t) {
         this.closeAt = java.lang.Long.MAX_VALUE;
         if (this.menuOpen) {
            this.menuOpen = false;
            this.menuUntil = java.lang.Long.MAX_VALUE;
         }

         if (!this.pinned) {
            this.expanded = false;
         }
      }

      if (this.menuOpen && this.menuUntil <= t) {
         this.closeMenu();
      }

      if (this.toast != null) {
         if (this.toast.getUntilMs() <= t) {
            this.toast = null;
         }
      }

      return before != this.getSurface();
   }

   public fun nextDeadline(): Long {
      var var9: Long = java.lang.Long.MAX_VALUE;
      val t: Long = (this.clock.invoke() as java.lang.Number).longValue();
      if (this.openAt != java.lang.Long.MAX_VALUE) {
         var9 = Math.min(java.lang.Long.MAX_VALUE, this.openAt);
      }

      if (this.closeAt != java.lang.Long.MAX_VALUE) {
         var9 = Math.min(var9, this.closeAt);
      }

      if (this.menuOpen && this.menuUntil != java.lang.Long.MAX_VALUE) {
         var9 = Math.min(var9, this.menuUntil);
      }

      if (this.toast != null) {
         val it: IslandModel.Toast = this.toast;
         if (this.toast.getUntilMs() > t) {
            var9 = Math.min(var9, it.getUntilMs());
         }
      }

      if (this.volumeUntil > t) {
         var9 = Math.min(var9, this.volumeUntil);
      }

      if (this.config.getPauseHideSec() > 0 && this.pausedSince > 0L) {
         val at: Long = this.pausedSince + this.config.getPauseHideSec() * 1000L;
         if (at > t) {
            var9 = Math.min(var9, at);
         }
      }

      return var9;
   }

   public companion object {
      public const val HOVER_OPEN_MS: Long
      public const val HOVER_CLOSE_MS: Long
      public const val TOAST_MS: Long
      public const val SLEEP_TOAST_MS: Long
      public const val VOLUME_MS: Long
      public const val MENU_IDLE_MS: Long
      public const val NEVER: Long
   }

   @StabilityInferred(parameters = 1)
   public class Toast(kind: IslandToastKind, text: String, untilMs: Long) {
      public final val kind: IslandToastKind
      public final val text: String
      public final val untilMs: Long

      init {
         this.kind = kind;
         this.text = text;
         this.untilMs = untilMs;
      }
   }
}
