package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public data class IslandConfig(enabled: Boolean = true,
   style: IslandStyle = IslandStyle.RINGKAS,
   openOnHover: Boolean = true,
   floating: Boolean = false,
   size: Int = 1,
   cursorScreen: Boolean = false,
   hideWhenAppActive: Boolean = true,
   hideFullscreen: Boolean = true,
   theme: IslandThemeMode = IslandThemeMode.GELAP,
   appDark: Boolean = true,
   appAnimations: Boolean = true,
   cover: IslandCoverShape = IslandCoverShape.BULAT,
   spinSpeed: Int = 1,
   sizePct: Int = 0,
   topOffsetDp: Int = 0,
   flare: Int = 2,
   opacityPct: Int = 100,
   openMs: Long = 120L,
   closeMs: Long = 600L,
   pauseHideSec: Int = 0,
   showCover: Boolean = true,
   showArtist: Boolean = true,
   showProgress: Boolean = true,
   showLyric: Boolean = true,
   showHeart: Boolean = true,
   showBars: Boolean = true,
   showDots: Boolean = true,
   bars: IslandBarsStyle = IslandBarsStyle.BATANG,
   progress: IslandProgressStyle = IslandProgressStyle.TIPIS,
   accent: IslandAccent = IslandAccent.PUTIH,
   anim: Int = 2,
   toastSong: Boolean = true,
   toastVolume: Boolean = true,
   toastSync: Boolean = true,
   toastDownload: Boolean = true,
   toastSleep: Boolean = true,
   clickLeft: Int = 0,
   clickMid: Int = 0,
   wheel: Int = 0,
   onlyPlaying: Boolean = false
) {
   public final val enabled: Boolean
   public final val style: IslandStyle
   public final val openOnHover: Boolean
   public final val floating: Boolean
   public final val size: Int
   public final val cursorScreen: Boolean
   public final val hideWhenAppActive: Boolean
   public final val hideFullscreen: Boolean
   public final val theme: IslandThemeMode
   public final val appDark: Boolean
   public final val appAnimations: Boolean
   public final val cover: IslandCoverShape
   public final val spinSpeed: Int
   public final val sizePct: Int
   public final val topOffsetDp: Int
   public final val flare: Int
   public final val opacityPct: Int
   public final val openMs: Long
   public final val closeMs: Long
   public final val pauseHideSec: Int
   public final val showCover: Boolean
   public final val showArtist: Boolean
   public final val showProgress: Boolean
   public final val showLyric: Boolean
   public final val showHeart: Boolean
   public final val showBars: Boolean
   public final val showDots: Boolean
   public final val bars: IslandBarsStyle
   public final val progress: IslandProgressStyle
   public final val accent: IslandAccent
   public final val anim: Int
   public final val toastSong: Boolean
   public final val toastVolume: Boolean
   public final val toastSync: Boolean
   public final val toastDownload: Boolean
   public final val toastSleep: Boolean
   public final val clickLeft: Int
   public final val clickMid: Int
   public final val wheel: Int
   public final val onlyPlaying: Boolean

   public final val scale: Float
      public final get() {
         var var10000: Float;
         if (70 <= this.sizePct && this.sizePct < 141) {
            var10000 = this.sizePct / 100.0F;
         } else {
            switch (this.size) {
               case 0:
                  var10000 = 0.85F;
                  break;
               case 1:
               default:
                  var10000 = 1.0F;
                  break;
               case 2:
                  var10000 = 1.2F;
            }
         }

         return var10000;
      }


   public final val flareFactor: Float
      public final get() {
         var var10000: Float;
         switch (this.flare) {
            case 0:
               var10000 = 0.45F;
               break;
            case 1:
               var10000 = 0.72F;
               break;
            default:
               var10000 = 1.0F;
         }

         return var10000;
      }


   public final val animStiffnessFactor: Float
      public final get() {
         var var10000: Float;
         switch (this.anim) {
            case 1:
               var10000 = 0.6F;
               break;
            case 2:
            default:
               var10000 = 1.0F;
               break;
            case 3:
               var10000 = 1.8F;
         }

         return var10000;
      }


   init {
      this.enabled = enabled;
      this.style = style;
      this.openOnHover = openOnHover;
      this.floating = floating;
      this.size = size;
      this.cursorScreen = cursorScreen;
      this.hideWhenAppActive = hideWhenAppActive;
      this.hideFullscreen = hideFullscreen;
      this.theme = theme;
      this.appDark = appDark;
      this.appAnimations = appAnimations;
      this.cover = cover;
      this.spinSpeed = spinSpeed;
      this.sizePct = sizePct;
      this.topOffsetDp = topOffsetDp;
      this.flare = flare;
      this.opacityPct = opacityPct;
      this.openMs = openMs;
      this.closeMs = closeMs;
      this.pauseHideSec = pauseHideSec;
      this.showCover = showCover;
      this.showArtist = showArtist;
      this.showProgress = showProgress;
      this.showLyric = showLyric;
      this.showHeart = showHeart;
      this.showBars = showBars;
      this.showDots = showDots;
      this.bars = bars;
      this.progress = progress;
      this.accent = accent;
      this.anim = anim;
      this.toastSong = toastSong;
      this.toastVolume = toastVolume;
      this.toastSync = toastSync;
      this.toastDownload = toastDownload;
      this.toastSleep = toastSleep;
      this.clickLeft = clickLeft;
      this.clickMid = clickMid;
      this.wheel = wheel;
      this.onlyPlaying = onlyPlaying;
   }

   public operator fun component1(): Boolean {
      return this.enabled;
   }

   public operator fun component2(): IslandStyle {
      return this.style;
   }

   public operator fun component3(): Boolean {
      return this.openOnHover;
   }

   public operator fun component4(): Boolean {
      return this.floating;
   }

   public operator fun component5(): Int {
      return this.size;
   }

   public operator fun component6(): Boolean {
      return this.cursorScreen;
   }

   public operator fun component7(): Boolean {
      return this.hideWhenAppActive;
   }

   public operator fun component8(): Boolean {
      return this.hideFullscreen;
   }

   public operator fun component9(): IslandThemeMode {
      return this.theme;
   }

   public operator fun component10(): Boolean {
      return this.appDark;
   }

   public operator fun component11(): Boolean {
      return this.appAnimations;
   }

   public operator fun component12(): IslandCoverShape {
      return this.cover;
   }

   public operator fun component13(): Int {
      return this.spinSpeed;
   }

   public operator fun component14(): Int {
      return this.sizePct;
   }

   public operator fun component15(): Int {
      return this.topOffsetDp;
   }

   public operator fun component16(): Int {
      return this.flare;
   }

   public operator fun component17(): Int {
      return this.opacityPct;
   }

   public operator fun component18(): Long {
      return this.openMs;
   }

   public operator fun component19(): Long {
      return this.closeMs;
   }

   public operator fun component20(): Int {
      return this.pauseHideSec;
   }

   public operator fun component21(): Boolean {
      return this.showCover;
   }

   public operator fun component22(): Boolean {
      return this.showArtist;
   }

   public operator fun component23(): Boolean {
      return this.showProgress;
   }

   public operator fun component24(): Boolean {
      return this.showLyric;
   }

   public operator fun component25(): Boolean {
      return this.showHeart;
   }

   public operator fun component26(): Boolean {
      return this.showBars;
   }

   public operator fun component27(): Boolean {
      return this.showDots;
   }

   public operator fun component28(): IslandBarsStyle {
      return this.bars;
   }

   public operator fun component29(): IslandProgressStyle {
      return this.progress;
   }

   public operator fun component30(): IslandAccent {
      return this.accent;
   }

   public operator fun component31(): Int {
      return this.anim;
   }

   public operator fun component32(): Boolean {
      return this.toastSong;
   }

   public operator fun component33(): Boolean {
      return this.toastVolume;
   }

   public operator fun component34(): Boolean {
      return this.toastSync;
   }

   public operator fun component35(): Boolean {
      return this.toastDownload;
   }

   public operator fun component36(): Boolean {
      return this.toastSleep;
   }

   public operator fun component37(): Int {
      return this.clickLeft;
   }

   public operator fun component38(): Int {
      return this.clickMid;
   }

   public operator fun component39(): Int {
      return this.wheel;
   }

   public operator fun component40(): Boolean {
      return this.onlyPlaying;
   }

   public fun copy(
      enabled: Boolean = this.enabled,
      style: IslandStyle = this.style,
      openOnHover: Boolean = this.openOnHover,
      floating: Boolean = this.floating,
      size: Int = this.size,
      cursorScreen: Boolean = this.cursorScreen,
      hideWhenAppActive: Boolean = this.hideWhenAppActive,
      hideFullscreen: Boolean = this.hideFullscreen,
      theme: IslandThemeMode = this.theme,
      appDark: Boolean = this.appDark,
      appAnimations: Boolean = this.appAnimations,
      cover: IslandCoverShape = this.cover,
      spinSpeed: Int = this.spinSpeed,
      sizePct: Int = this.sizePct,
      topOffsetDp: Int = this.topOffsetDp,
      flare: Int = this.flare,
      opacityPct: Int = this.opacityPct,
      openMs: Long = this.openMs,
      closeMs: Long = this.closeMs,
      pauseHideSec: Int = this.pauseHideSec,
      showCover: Boolean = this.showCover,
      showArtist: Boolean = this.showArtist,
      showProgress: Boolean = this.showProgress,
      showLyric: Boolean = this.showLyric,
      showHeart: Boolean = this.showHeart,
      showBars: Boolean = this.showBars,
      showDots: Boolean = this.showDots,
      bars: IslandBarsStyle = this.bars,
      progress: IslandProgressStyle = this.progress,
      accent: IslandAccent = this.accent,
      anim: Int = this.anim,
      toastSong: Boolean = this.toastSong,
      toastVolume: Boolean = this.toastVolume,
      toastSync: Boolean = this.toastSync,
      toastDownload: Boolean = this.toastDownload,
      toastSleep: Boolean = this.toastSleep,
      clickLeft: Int = this.clickLeft,
      clickMid: Int = this.clickMid,
      wheel: Int = this.wheel,
      onlyPlaying: Boolean = this.onlyPlaying
   ): IslandConfig {
      return new IslandConfig(
         enabled,
         style,
         openOnHover,
         floating,
         size,
         cursorScreen,
         hideWhenAppActive,
         hideFullscreen,
         theme,
         appDark,
         appAnimations,
         cover,
         spinSpeed,
         sizePct,
         topOffsetDp,
         flare,
         opacityPct,
         openMs,
         closeMs,
         pauseHideSec,
         showCover,
         showArtist,
         showProgress,
         showLyric,
         showHeart,
         showBars,
         showDots,
         bars,
         progress,
         accent,
         anim,
         toastSong,
         toastVolume,
         toastSync,
         toastDownload,
         toastSleep,
         clickLeft,
         clickMid,
         wheel,
         onlyPlaying
      );
   }

   public override fun toString(): String {
      return "IslandConfig(enabled=${this.enabled}, style=${this.style}, openOnHover=${this.openOnHover}, floating=${this.floating}, size=${this.size}, cursorScreen=${this.cursorScreen}, hideWhenAppActive=${this.hideWhenAppActive}, hideFullscreen=${this.hideFullscreen}, theme=${this.theme}, appDark=${this.appDark}, appAnimations=${this.appAnimations}, cover=${this.cover}, spinSpeed=${this.spinSpeed}, sizePct=${this.sizePct}, topOffsetDp=${this.topOffsetDp}, flare=${this.flare}, opacityPct=${this.opacityPct}, openMs=${this.openMs}, closeMs=${this.closeMs}, pauseHideSec=${this.pauseHideSec}, showCover=${this.showCover}, showArtist=${this.showArtist}, showProgress=${this.showProgress}, showLyric=${this.showLyric}, showHeart=${this.showHeart}, showBars=${this.showBars}, showDots=${this.showDots}, bars=${this.bars}, progress=${this.progress}, accent=${this.accent}, anim=${this.anim}, toastSong=${this.toastSong}, toastVolume=${this.toastVolume}, toastSync=${this.toastSync}, toastDownload=${this.toastDownload}, toastSleep=${this.toastSleep}, clickLeft=${this.clickLeft}, clickMid=${this.clickMid}, wheel=${this.wheel}, onlyPlaying=${this.onlyPlaying})";
   }

   public override fun hashCode(): Int {
      return (
               (
                        (
                                 (
                                          (
                                                   (
                                                            (
                                                                     (
                                                                              (
                                                                                       (
                                                                                                (
                                                                                                         (
                                                                                                                  (
                                                                                                                           (
                                                                                                                                    (
                                                                                                                                             (
                                                                                                                                                      (
                                                                                                                                                               (
                                                                                                                                                                        (
                                                                                                                                                                                 (
                                                                                                                                                                                          (
                                                                                                                                                                                                   (
                                                                                                                                                                                                            (
                                                                                                                                                                                                                     (
                                                                                                                                                                                                                              (
                                                                                                                                                                                                                                       (
                                                                                                                                                                                                                                                (
                                                                                                                                                                                                                                                         (
                                                                                                                                                                                                                                                                  (
                                                                                                                                                                                                                                                                           (
                                                                                                                                                                                                                                                                                    (
                                                                                                                                                                                                                                                                                             (
                                                                                                                                                                                                                                                                                                      (
                                                                                                                                                                                                                                                                                                               (
                                                                                                                                                                                                                                                                                                                        (
                                                                                                                                                                                                                                                                                                                                 (
                                                                                                                                                                                                                                                                                                                                          (
                                                                                                                                                                                                                                                                                                                                                   (
                                                                                                                                                                                                                                                                                                                                                            java.lang.Boolean.hashCode(
                                                                                                                                                                                                                                                                                                                                                                     this.enabled
                                                                                                                                                                                                                                                                                                                                                                  )
                                                                                                                                                                                                                                                                                                                                                                  * 31
                                                                                                                                                                                                                                                                                                                                                               + this.style
                                                                                                                                                                                                                                                                                                                                                                  .hashCode()
                                                                                                                                                                                                                                                                                                                                                         )
                                                                                                                                                                                                                                                                                                                                                         * 31
                                                                                                                                                                                                                                                                                                                                                      + java.lang.Boolean.hashCode(
                                                                                                                                                                                                                                                                                                                                                         this.openOnHover
                                                                                                                                                                                                                                                                                                                                                      )
                                                                                                                                                                                                                                                                                                                                                )
                                                                                                                                                                                                                                                                                                                                                * 31
                                                                                                                                                                                                                                                                                                                                             + java.lang.Boolean.hashCode(
                                                                                                                                                                                                                                                                                                                                                this.floating
                                                                                                                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                                                                                                                       )
                                                                                                                                                                                                                                                                                                                                       * 31
                                                                                                                                                                                                                                                                                                                                    + Integer.hashCode(
                                                                                                                                                                                                                                                                                                                                       this.size
                                                                                                                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                                                                                                              )
                                                                                                                                                                                                                                                                                                                              * 31
                                                                                                                                                                                                                                                                                                                           + java.lang.Boolean.hashCode(
                                                                                                                                                                                                                                                                                                                              this.cursorScreen
                                                                                                                                                                                                                                                                                                                           )
                                                                                                                                                                                                                                                                                                                     )
                                                                                                                                                                                                                                                                                                                     * 31
                                                                                                                                                                                                                                                                                                                  + java.lang.Boolean.hashCode(
                                                                                                                                                                                                                                                                                                                     this.hideWhenAppActive
                                                                                                                                                                                                                                                                                                                  )
                                                                                                                                                                                                                                                                                                            )
                                                                                                                                                                                                                                                                                                            * 31
                                                                                                                                                                                                                                                                                                         + java.lang.Boolean.hashCode(
                                                                                                                                                                                                                                                                                                            this.hideFullscreen
                                                                                                                                                                                                                                                                                                         )
                                                                                                                                                                                                                                                                                                   )
                                                                                                                                                                                                                                                                                                   * 31
                                                                                                                                                                                                                                                                                                + this.theme
                                                                                                                                                                                                                                                                                                   .hashCode()
                                                                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                                                                          * 31
                                                                                                                                                                                                                                                                                       + java.lang.Boolean.hashCode(
                                                                                                                                                                                                                                                                                          this.appDark
                                                                                                                                                                                                                                                                                       )
                                                                                                                                                                                                                                                                                 )
                                                                                                                                                                                                                                                                                 * 31
                                                                                                                                                                                                                                                                              + java.lang.Boolean.hashCode(
                                                                                                                                                                                                                                                                                 this.appAnimations
                                                                                                                                                                                                                                                                              )
                                                                                                                                                                                                                                                                        )
                                                                                                                                                                                                                                                                        * 31
                                                                                                                                                                                                                                                                     + this.cover
                                                                                                                                                                                                                                                                        .hashCode()
                                                                                                                                                                                                                                                               )
                                                                                                                                                                                                                                                               * 31
                                                                                                                                                                                                                                                            + Integer.hashCode(
                                                                                                                                                                                                                                                               this.spinSpeed
                                                                                                                                                                                                                                                            )
                                                                                                                                                                                                                                                      )
                                                                                                                                                                                                                                                      * 31
                                                                                                                                                                                                                                                   + Integer.hashCode(
                                                                                                                                                                                                                                                      this.sizePct
                                                                                                                                                                                                                                                   )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                             * 31
                                                                                                                                                                                                                                          + Integer.hashCode(
                                                                                                                                                                                                                                             this.topOffsetDp
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                    * 31
                                                                                                                                                                                                                                 + Integer.hashCode(
                                                                                                                                                                                                                                    this.flare
                                                                                                                                                                                                                                 )
                                                                                                                                                                                                                           )
                                                                                                                                                                                                                           * 31
                                                                                                                                                                                                                        + Integer.hashCode(
                                                                                                                                                                                                                           this.opacityPct
                                                                                                                                                                                                                        )
                                                                                                                                                                                                                  )
                                                                                                                                                                                                                  * 31
                                                                                                                                                                                                               + java.lang.Long.hashCode(
                                                                                                                                                                                                                  this.openMs
                                                                                                                                                                                                               )
                                                                                                                                                                                                         )
                                                                                                                                                                                                         * 31
                                                                                                                                                                                                      + java.lang.Long.hashCode(
                                                                                                                                                                                                         this.closeMs
                                                                                                                                                                                                      )
                                                                                                                                                                                                )
                                                                                                                                                                                                * 31
                                                                                                                                                                                             + Integer.hashCode(
                                                                                                                                                                                                this.pauseHideSec
                                                                                                                                                                                             )
                                                                                                                                                                                       )
                                                                                                                                                                                       * 31
                                                                                                                                                                                    + java.lang.Boolean.hashCode(
                                                                                                                                                                                       this.showCover
                                                                                                                                                                                    )
                                                                                                                                                                              )
                                                                                                                                                                              * 31
                                                                                                                                                                           + java.lang.Boolean.hashCode(
                                                                                                                                                                              this.showArtist
                                                                                                                                                                           )
                                                                                                                                                                     )
                                                                                                                                                                     * 31
                                                                                                                                                                  + java.lang.Boolean.hashCode(
                                                                                                                                                                     this.showProgress
                                                                                                                                                                  )
                                                                                                                                                            )
                                                                                                                                                            * 31
                                                                                                                                                         + java.lang.Boolean.hashCode(
                                                                                                                                                            this.showLyric
                                                                                                                                                         )
                                                                                                                                                   )
                                                                                                                                                   * 31
                                                                                                                                                + java.lang.Boolean.hashCode(
                                                                                                                                                   this.showHeart
                                                                                                                                                )
                                                                                                                                          )
                                                                                                                                          * 31
                                                                                                                                       + java.lang.Boolean.hashCode(
                                                                                                                                          this.showBars
                                                                                                                                       )
                                                                                                                                 )
                                                                                                                                 * 31
                                                                                                                              + java.lang.Boolean.hashCode(
                                                                                                                                 this.showDots
                                                                                                                              )
                                                                                                                        )
                                                                                                                        * 31
                                                                                                                     + this.bars.hashCode()
                                                                                                               )
                                                                                                               * 31
                                                                                                            + this.progress.hashCode()
                                                                                                      )
                                                                                                      * 31
                                                                                                   + this.accent.hashCode()
                                                                                             )
                                                                                             * 31
                                                                                          + Integer.hashCode(this.anim)
                                                                                    )
                                                                                    * 31
                                                                                 + java.lang.Boolean.hashCode(this.toastSong)
                                                                           )
                                                                           * 31
                                                                        + java.lang.Boolean.hashCode(this.toastVolume)
                                                                  )
                                                                  * 31
                                                               + java.lang.Boolean.hashCode(this.toastSync)
                                                         )
                                                         * 31
                                                      + java.lang.Boolean.hashCode(this.toastDownload)
                                                )
                                                * 31
                                             + java.lang.Boolean.hashCode(this.toastSleep)
                                       )
                                       * 31
                                    + Integer.hashCode(this.clickLeft)
                              )
                              * 31
                           + Integer.hashCode(this.clickMid)
                     )
                     * 31
                  + Integer.hashCode(this.wheel)
            )
            * 31
         + java.lang.Boolean.hashCode(this.onlyPlaying);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true;
      } else if (other !is IslandConfig) {
         return false;
      } else {
         val var2: IslandConfig = other as IslandConfig;
         if (this.enabled != (other as IslandConfig).enabled) {
            return false;
         } else if (this.style != var2.style) {
            return false;
         } else if (this.openOnHover != var2.openOnHover) {
            return false;
         } else if (this.floating != var2.floating) {
            return false;
         } else if (this.size != var2.size) {
            return false;
         } else if (this.cursorScreen != var2.cursorScreen) {
            return false;
         } else if (this.hideWhenAppActive != var2.hideWhenAppActive) {
            return false;
         } else if (this.hideFullscreen != var2.hideFullscreen) {
            return false;
         } else if (this.theme != var2.theme) {
            return false;
         } else if (this.appDark != var2.appDark) {
            return false;
         } else if (this.appAnimations != var2.appAnimations) {
            return false;
         } else if (this.cover != var2.cover) {
            return false;
         } else if (this.spinSpeed != var2.spinSpeed) {
            return false;
         } else if (this.sizePct != var2.sizePct) {
            return false;
         } else if (this.topOffsetDp != var2.topOffsetDp) {
            return false;
         } else if (this.flare != var2.flare) {
            return false;
         } else if (this.opacityPct != var2.opacityPct) {
            return false;
         } else if (this.openMs != var2.openMs) {
            return false;
         } else if (this.closeMs != var2.closeMs) {
            return false;
         } else if (this.pauseHideSec != var2.pauseHideSec) {
            return false;
         } else if (this.showCover != var2.showCover) {
            return false;
         } else if (this.showArtist != var2.showArtist) {
            return false;
         } else if (this.showProgress != var2.showProgress) {
            return false;
         } else if (this.showLyric != var2.showLyric) {
            return false;
         } else if (this.showHeart != var2.showHeart) {
            return false;
         } else if (this.showBars != var2.showBars) {
            return false;
         } else if (this.showDots != var2.showDots) {
            return false;
         } else if (this.bars != var2.bars) {
            return false;
         } else if (this.progress != var2.progress) {
            return false;
         } else if (this.accent != var2.accent) {
            return false;
         } else if (this.anim != var2.anim) {
            return false;
         } else if (this.toastSong != var2.toastSong) {
            return false;
         } else if (this.toastVolume != var2.toastVolume) {
            return false;
         } else if (this.toastSync != var2.toastSync) {
            return false;
         } else if (this.toastDownload != var2.toastDownload) {
            return false;
         } else if (this.toastSleep != var2.toastSleep) {
            return false;
         } else if (this.clickLeft != var2.clickLeft) {
            return false;
         } else if (this.clickMid != var2.clickMid) {
            return false;
         } else if (this.wheel != var2.wheel) {
            return false;
         } else {
            return this.onlyPlaying == var2.onlyPlaying;
         }
      }
   }

   fun IslandConfig() {
      this(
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
   }
}
