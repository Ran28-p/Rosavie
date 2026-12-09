package com.auralys.desktop.island

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.input.pointer.PointerButton
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.DensityKt
import com.auralys.desktop.LyricLine
import com.auralys.desktop.LyricsState
import com.auralys.desktop.Store
import java.lang.runtime.SwitchBootstraps
import java.util.ArrayList
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.coroutines.Dispatchers

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nIslandCore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IslandCore.kt\ncom/auralys/desktop/island/IslandCore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,987:1\n1745#2:988\n1820#2,3:989\n1#3:992\n*S KotlinDebug\n*F\n+ 1 IslandCore.kt\ncom/auralys/desktop/island/IslandCore\n*L\n466#1:988\n466#1:989,3\n*E\n"])
public class IslandCore(clockMs: () -> Long,
   sink: IslandSink,
   env: IslandEnv,
   source: IslandSource,
   act: IslandActions,
   perf: () -> Int,
   wake: () -> Unit = IslandCore::_init_$lambda$0,
   loadCover: (String) -> Unit = IslandCore::_init_$lambda$1,
   nanoClock: () -> Long = IslandCore::_init_$lambda$2
) {
   private final val clockMs: () -> Long
   private final val sink: IslandSink
   private final val env: IslandEnv
   private final val source: IslandSource
   public final val act: IslandActions
   private final val perf: () -> Int
   private final val wake: () -> Unit
   private final val loadCover: (String) -> Unit
   private final val nanoClock: () -> Long
   public final val model: IslandModel
   public final val ui: IslandUiState
   private final var composeThread: IslandThreadDispatcher

   public final var minFrameMs: Long
      internal set

   public final val box: BoxPx?
      public final get() {
         return this.curBox;
      }


   public final var frames: Long
      private set

   public final var wakes: Long
      private set

   public final var skipped: Long
      private set

   public final var pushes: Long
      private set

   public final var geometryChanges: Long
      private set

   public final var lastFrameNanos: Long
      private set

   public final var nonMonotonic: Long
      private set

   public final var opens: Int
      private set

   public final var closes: Int
      private set

   private final var scene: IslandScene?
   private final var dirty: Boolean
   private final var nextFrameAt: Long
   private final var shown: Boolean
   private final var hideAt: Long
   private final var scale: Float
   private final var floatingSeen: Boolean
   private final var curBox: BoxPx?
   private final var curW: Int
   private final var curH: Int
   private final var holdUntil: Long
   private final var shrinkPending: Boolean
   private final var lastSurface: IslandSurface
   private final var prevShown: IslandSurface
   private final var morphUntil: Long
   private final var monitor: MonitorPx?
   private final var monitorAt: Long
   private final var progressAt: Long
   private final var barsAt: Long
   private final var lyricAt: Long
   private final var marqueeAt: Long
   private final var marqueeT0: Long
   private final var factPollAt: Long
   private final var cursorPollAt: Long
   private final var coverUrl: String?
   private final var lines: List<LyricLine>
   private final var lyricsSeen: LyricsState?
   private final var lastVolume: Float
   private final var lastShownLine: String
   private final var tracking: Boolean
   private final var enterClockAt: Long
   private final var rebuilds: Int
   private final var skipEntrance: Boolean
   internal final var breakNextScene: Boolean
   internal final var legacyUnconfined: Boolean

   public final var onAnomaly: (String) -> Unit
      internal set

   public final val sceneRebuilds: Int
      public final get() {
         return this.rebuilds;
      }


   private final var awayAt: Long

   public final val overButton: Boolean
      public final get() {
         return this.act.getOverButton() > 0;
      }


   private final var wheelSongAt: Long
   private final var spinAt: Long
   private final var spinLast: Long
   private final var barsLast: Long

   public final val surfaceBinds: Int
      public final get() {
         return if (this.scene != null) this.scene.getBinds() else 0;
      }


   init {
      this.clockMs = clockMs;
      this.sink = sink;
      this.env = env;
      this.source = source;
      this.act = act;
      this.perf = perf;
      this.wake = wake;
      this.loadCover = loadCover;
      this.nanoClock = nanoClock;
      this.model = new IslandModel(this.clockMs);
      this.ui = new IslandUiState();
      this.composeThread = new IslandThreadDispatcher(IslandCore::composeThread$lambda$0);
      this.minFrameMs = 15L;
      this.hideAt = java.lang.Long.MAX_VALUE;
      this.scale = 1.0F;
      this.lastSurface = IslandSurface.NONE;
      this.prevShown = IslandSurface.NONE;
      this.progressAt = java.lang.Long.MAX_VALUE;
      this.barsAt = java.lang.Long.MAX_VALUE;
      this.lyricAt = java.lang.Long.MAX_VALUE;
      this.marqueeAt = java.lang.Long.MAX_VALUE;
      this.factPollAt = java.lang.Long.MAX_VALUE;
      this.cursorPollAt = java.lang.Long.MAX_VALUE;
      this.lines = CollectionsKt.emptyList();
      this.lastVolume = -1.0F;
      this.lastShownLine = "";
      this.onAnomaly = IslandCore::onAnomaly$lambda$0;
      this.refreshTheme();
      this.act.setToggleLyrics(IslandCore::_init_$lambda$3);
      this.act.setHideUntilNext(IslandCore::_init_$lambda$4);
      this.act.setSeekFraction(IslandCore::_init_$lambda$5);
      this.act.setMenuSettings(IslandCore::_init_$lambda$6);
      this.act.setBodyTap(IslandCore::_init_$lambda$7);
      this.awayAt = java.lang.Long.MAX_VALUE;
      this.wheelSongAt = -1000000L;
      this.spinAt = java.lang.Long.MAX_VALUE;
   }

   private fun changed() {
      this.dirty = true;
      this.wake.invoke();
   }

   public fun forceFrame() {
      this.dirty = true;
      this.nextFrameAt = 0L;
   }

   public fun setConfig(c: IslandConfig) {
      this.model.setConfig(c);
      IslandMetrics.INSTANCE.setTopOffsetDp((float)c.getTopOffsetDp());
      IslandMetrics.INSTANCE.setFlareFactor(c.getFlareFactor());
      this.ui.setCfg(c);
      this.refreshTheme();
      this.spinAt = (this.clockMs.invoke() as java.lang.Number).longValue();
      this.spinLast = (this.clockMs.invoke() as java.lang.Number).longValue();
      this.marqueeAt = (this.clockMs.invoke() as java.lang.Number).longValue();
      this.barsAt = (this.clockMs.invoke() as java.lang.Number).longValue();
      this.lyricAt = (this.clockMs.invoke() as java.lang.Number).longValue();
      this.lastShownLine = "";
      this.refreshLineWidth();
      this.refreshTitleOverflow();
      this.ui.setFloating(c.getFloating());
      this.monitor = null;
      this.holdUntil = 0L;
      this.refreshFactPoll();
      this.changed();
   }

   public fun setAppActive(active: Boolean) {
      if (active) {
         this.awayAt = java.lang.Long.MAX_VALUE;
         if (this.model.getFacts().getAppActive()) {
            return;
         }

         this.model.setFacts(IslandFacts.copy$default(this.model.getFacts(), false, false, true, false, false, 27, null));
         this.changed();
      } else {
         if (!this.model.getFacts().getAppActive() || this.awayAt != java.lang.Long.MAX_VALUE) {
            return;
         }

         this.awayAt = (this.clockMs.invoke() as java.lang.Number).longValue() + 220L;
         this.wake.invoke();
      }
   }

   public fun setFailed() {
      this.model.setFacts(IslandFacts.copy$default(this.model.getFacts(), false, false, false, false, true, 15, null));
      this.changed();
   }

   public fun showToast(kind: IslandToastKind, text: String) {
      this.model.showToast(kind, text);
      this.changed();
   }

   public fun displayChanged() {
      this.monitor = null;
      this.changed();
   }

   public fun setCover(url: String, bmp: ImageBitmap?, tint: Color?) {
      if (url == this.coverUrl) {
         this.ui.setCover(bmp);
         this.ui.setCoverTint-Y2TPw74(tint);
         this.refreshTheme();
         this.ui.setWash(IslandInk.INSTANCE.washFor-0Yiz4hI(IslandTheme.INSTANCE.getP().getLight(), tint));
         this.changed();
      }
   }

   private fun refreshTheme() {
      val c: IslandConfig = this.ui.getCfg();
      val p: IslandPalette = IslandPalettes.INSTANCE.resolve-t9lfQc4(c.getTheme(), c.getAppDark(), this.ui.getCoverTint-QN2ZGVo());
      IslandTheme.INSTANCE.setP(p);
      IslandTheme.INSTANCE.setAccent-8_81llA(IslandPalettes.INSTANCE.accent-HVXsYX8(c.getAccent(), p, this.ui.getCoverTint-QN2ZGVo(), c.getOpacityPct()));
      if (this.ui.getWash() != null) {
         this.ui.setWash(IslandInk.INSTANCE.washFor-0Yiz4hI(p.getLight(), this.ui.getCoverTint-QN2ZGVo()));
      }

      this.dirty = true;
   }

   public fun sourceChanged() {
      val has: Boolean = this.source.getHasSong();
      this.model.setFacts(IslandFacts.copy$default(this.model.getFacts(), has, this.source.getPlaying(), false, false, false, 28, null));
      this.model.songChanged(if (has) this.source.getSongKey() else null);
      val titleChanged: Boolean = !(this.ui.getTitle() == this.source.getTitle()) || !(this.ui.getArtist() == this.source.getArtist());
      this.ui.setTitle(this.source.getTitle());
      this.ui.setArtist(this.source.getArtist());
      this.ui.setPlaying(this.source.getPlaying());
      this.ui.setLiked(this.source.getLiked());
      this.ui.setDurationMs(this.source.getDurationMs());
      val v: Float = this.source.getVolume();
      if (this.lastVolume >= 0.0F && this.abs(v - this.lastVolume) > 5.0E-4F) {
         this.model.volumeChanged();
      }

      this.lastVolume = v;
      this.ui.setVolume(v);
      val url: java.lang.String = this.source.getCoverUrl();
      if (!(url == this.coverUrl)) {
         this.coverUrl = url;
         this.ui.setCover(null);
         this.ui.setWash(null);
         if (url != null) {
            this.loadCover.invoke(url);
         } else if (this.ui.getCoverTint-QN2ZGVo() != null) {
            this.ui.setCoverTint-Y2TPw74(null);
            this.refreshTheme();
         }
      }

      if (this.ui.getWash() != null) {
         val var10000: IslandInk.Wash = this.ui.getWash();
         if ((var10000 != null && var10000.getLight()) != IslandTheme.INSTANCE.getP().getLight()) {
            this.ui.setWash(IslandInk.INSTANCE.washFor-0Yiz4hI(IslandTheme.INSTANCE.getP().getLight(), this.ui.getCoverTint-QN2ZGVo()));
         }
      }

      if (this.lyricsSeen != this.source.getLyrics()) {
         this.lyricsSeen = this.source.getLyrics();
         val `$i$f$map`: LyricsState = this.source.getLyrics();
         var var10001: java.util.List = if ((`$i$f$map` as? LyricsState.Synced) != null) (`$i$f$map` as? LyricsState.Synced).getLines() else null;
         if (var10001 == null) {
            var10001 = CollectionsKt.emptyList();
         }

         this.lines = var10001;
         val t: java.lang.Iterable = this.lines;
         val var14: IslandUiState = this.ui;
         val `destination$iv$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(t, 10));

         for (Object item$iv$iv : t) {
            `destination$iv$iv`.add((`item$iv$iv` as LyricLine).getText());
         }

         var14.setLines(`destination$iv$iv` as MutableList<java.lang.String>);
         this.ui.setHasLines(!this.lines.isEmpty());
         this.ui.setLineKey(-2);
      }

      if (titleChanged) {
         this.refreshTitleOverflow();
         this.marqueeT0 = (this.clockMs.invoke() as java.lang.Number).longValue();
      }

      this.ui.setPositionMs(this.source.positionMs());
      this.refreshFactPoll();
      val var16: Long = (this.clockMs.invoke() as java.lang.Number).longValue();
      this.progressAt = var16;
      this.lyricAt = var16;
      this.barsAt = var16;
      this.marqueeAt = var16;
      this.spinAt = var16;
      this.spinLast = var16;
      this.changed();
   }

   public fun inRegion(x: Float, y: Float): Boolean {
      val w: Int = this.curW;
      if (this.curW == 0) {
         return false;
      } else {
         val floating: Boolean = this.model.getConfig().getFloating();
         val now: Long = (this.clockMs.invoke() as java.lang.Number).longValue();
         if (IslandHit.INSTANCE.rect(this.ui.getSurface(), this.ui.getLineWidthDp(), this.scale, floating, w).contains(x, y)) {
            return true;
         } else {
            return now < this.morphUntil
               && this.prevShown != IslandSurface.NONE
               && IslandHit.INSTANCE.rect(this.prevShown, this.ui.getLineWidthDp(), this.scale, floating, w).contains(x, y);
         }
      }
   }

   private fun setHover(inside: Boolean) {
      if (inside != this.tracking) {
         this.tracking = inside;
         if (inside) {
            this.model.hoverEnter();
         } else {
            if (this.scene != null) {
               IslandScene.pointer-JPwWaeU$default(this.scene, PointerEventType.Companion.getExit-7fucELk(), -10.0F, -10.0F, null, false, 0.0F, 56, null);
            }

            this.model.hoverLeave();
            this.act.setOverButton(0);
         }

         this.changed();
      }
   }

   public fun pointerMove(x: Float, y: Float) {
      if (this.scene != null) {
         IslandScene.pointer-JPwWaeU$default(this.scene, PointerEventType.Companion.getMove-7fucELk(), x, y, null, false, 0.0F, 56, null);
      }

      this.setHover(this.inRegion(x, y));
   }

   public fun pointerLeave() {
      val c: IntArray = this.env.cursor();
      val b: BoxPx = this.curBox;
      if (c == null || this.curBox == null || !this.inRegion((float)(c[0] - this.curBox.getX()), (float)(c[1] - b.getY()))) {
         this.setHover(false);
      }
   }

   public fun leftDown(x: Float, y: Float) {
      if (this.scene != null) {
         IslandScene.pointer-JPwWaeU$default(
            this.scene,
            PointerEventType.Companion.getPress-7fucELk(),
            x,
            y,
            PointerButton.box-impl(PointerButton.Companion.getPrimary-UOkNmuc()),
            true,
            0.0F,
            32,
            null
         );
      }

      this.changed();
   }

   public fun leftUp(x: Float, y: Float) {
      if (this.scene != null) {
         IslandScene.pointer-JPwWaeU$default(
            this.scene,
            PointerEventType.Companion.getRelease-7fucELk(),
            x,
            y,
            PointerButton.box-impl(PointerButton.Companion.getPrimary-UOkNmuc()),
            false,
            0.0F,
            32,
            null
         );
      }

      this.changed();
   }

   public fun middleDown() {
      switch (this.model.getConfig().getClickMid()) {
         case 1:
            this.act.getNext().invoke();
         case 2:
            break;
         default:
            this.act.getToggle().invoke();
      }
   }

   public fun rightDown() {
      this.model.openMenu();
      this.changed();
   }

   public fun wheel(steps: Int) {
      if (steps != 0) {
         switch (this.model.getConfig().getWheel()) {
            case 1:
               val now: Long = (this.clockMs.invoke() as java.lang.Number).longValue();
               if (now - this.wheelSongAt >= 450L) {
                  this.wheelSongAt = now;
                  if (steps > 0) {
                     this.act.getPrevious().invoke();
                  } else {
                     this.act.getNext().invoke();
                  }
               }

               return;
            case 2:
               return;
            default:
               val v: Float = RangesKt.coerceIn(this.ui.getVolume() + (float)steps * 0.05F, 0.0F, 1.0F);
               this.ui.setVolume(v);
               this.lastVolume = v;
               this.model.volumeChanged();
               this.act.getSetVolume().invoke(v);
               this.changed();
         }
      }
   }

   private fun refreshFactPoll() {
      val want: Boolean = this.model.getConfig().getEnabled()
         && this.model.getConfig().getHideFullscreen()
         && this.model.getFacts().getHasSong()
         && !this.model.getFacts().getFailed();
      if (want && this.factPollAt == java.lang.Long.MAX_VALUE) {
         this.factPollAt = (this.clockMs.invoke() as java.lang.Number).longValue() + 2000L;
      } else if (!want) {
         this.factPollAt = java.lang.Long.MAX_VALUE;
      }
   }

   private fun barsLiveNow(s: IslandSurface, playing: Boolean): Boolean {
      return (s === IslandSurface.COMPACT || s === IslandSurface.MUSIC)
         && this.ui.getCfg().getShowBars()
         && this.ui.getCfg().getBars() != IslandBarsStyle.MATI
         && playing
         && (this.perf.invoke() as java.lang.Number).intValue() < 2;
   }

   private fun tickBars(now: Long) {
      val dt: Long = if (this.barsLast == 0L) 67L else RangesKt.coerceIn(now - this.barsLast, 0L, 150L);
      this.ui.setBarsPhase(this.ui.getBarsPhase() + 0.55F * (float)dt / 67.0F);
      this.barsLast = now;
      this.dirty = true;
   }

   private fun sweepIntervalMs(): Long {
      var var10000: Long;
      switch (((java.lang.Number)this.perf.invoke()).intValue()) {
         case 0:
            var10000 = 33L;
            break;
         case 1:
            var10000 = 50L;
            break;
         default:
            var10000 = 100L;
      }

      return var10000;
   }

   private fun abs(f: Float): Float {
      return if (f < 0.0F) -f else f;
   }

   private fun refreshTitleOverflow() {
      val d: Density = DensityKt.Density$default(this.scale, 0.0F, 2, null);
      val var10000: IslandText = IslandText.INSTANCE;
      val noCover: java.lang.CharSequence = this.ui.getTitle();
      val natural: Int = var10000.naturalPx((if (noCover.length() == 0) "Auralys" else noCover) as java.lang.String, IslandUiKt.getIslandTitleStyle(), d);
      val var6: Boolean = !this.ui.getCfg().getShowCover();
      this.ui.setTitleOverflowMusicPx(Math.max(0.0F, (float)natural - (294.0F + (if (var6) 78.0F else 0.0F)) * this.scale));
      this.ui.setTitleOverflowLyricsPx(Math.max(0.0F, (float)natural - (190.0F + (if (var6) 68.0F else 0.0F)) * this.scale));
   }

   private fun rebuildLyrics() {
      if (this.lines.isEmpty()) {
         this.ui.setCurLine("");
         this.ui.setCurRtl(false);
         this.ui.setSweep(1.0F);
         val var13: IslandUiState = this.ui;
         var var10001: java.lang.String;
         switch (SwitchBootstraps.typeSwitch<"typeSwitch",LyricsState.Loading,LyricsState.Plain>(this.source.getLyrics(), 0)) {
            case 0:
               var10001 = "Memuat lirik...";
               break;
            case 1:
               var10001 = "Lirik lagu ini belum bertanda waktu.";
               break;
            default:
               var10001 = "Lagu ini belum punya lirik berjalan.";
         }

         var13.setLyricNote(var10001);
         if (this.ui.getLineKey() != -1) {
            this.ui.setLineKey(-1);
         }

         this.refreshLineWidth();
         this.dirty = true;
      } else {
         val pos: Long = this.source.positionMs() + this.source.getLyricOffsetMs();
         var lo: Int = 0;
         var hi: Int = this.lines.size() - 1;
         var idx: Int = -1;

         while (lo <= hi) {
            val line: Int = lo + hi ushr 1;
            if (this.lines.get(lo + hi ushr 1).getMs() <= pos + 120) {
               idx = line;
               lo = line + 1;
            } else {
               hi = line - 1;
            }
         }

         if (idx != this.ui.getLineKey()) {
            this.ui.setCurLine(if (idx >= 0) this.lines.get(idx).getText() else "");
            this.ui.setCurRtl(IslandText.INSTANCE.isRtl(this.ui.getCurLine()));
            this.ui.setLineKey(idx);
            this.refreshLineWidth();
            this.dirty = true;
         }

         this.ui.setSweepOn(Store.INSTANCE.getSettings().getLyricsSweep());
         if (idx >= 0) {
            val var12: LyricLine = this.lines.get(idx);
            val var10000: LyricLine = CollectionsKt.getOrNull(this.lines, idx + 1) as LyricLine;
            val next: Long = if (var10000 != null) var10000.getMs() else var12.getMs() + 4000;
            val p: Float = RangesKt.coerceIn(
               (float)(pos - var12.getMs())
                  / (float)RangesKt.coerceAtLeast(
                     (
                           if (var12.getEndMs() > var12.getMs())
                              Math.min(next, var12.getEndMs())
                              else
                              Math.min(next, var12.getMs() + Math.max(1600L, (long)var12.getText().length() * 95L))
                        )
                        - var12.getMs(),
                     1L
                  ),
               0.0F,
               1.0F
            );
            if (this.abs(p - this.ui.getSweep()) > 0.001F) {
               this.ui.setSweep(p);
               this.dirty = true;
            }
         } else if (this.ui.getSweep() != 0.0F) {
            this.ui.setSweep(0.0F);
            this.dirty = true;
         }
      }
   }

   private fun refreshLineWidth() {
      val shown: java.lang.String = if (!this.model.getForceTitle() && !StringsKt.isBlank(this.ui.getCurLine()) && this.ui.getCfg().getShowLyric())
         this.ui.getCurLine()
         else
         IslandUiKt.islandTitleLine(this.ui.getTitle(), this.ui.getArtist(), this.ui.getCfg().getShowArtist());
      if (!(shown == this.lastShownLine) || !(this.ui.getLineWidthDp() > 0.0F)) {
         this.lastShownLine = shown;
         this.ui.setLineWidthDp(IslandText.INSTANCE.capsuleDp(shown, IslandUiKt.getIslandCapsuleStyle(), DensityKt.Density$default(this.scale, 0.0F, 2, null)));
      }
   }

   private fun resolveMonitor(now: Long, force: Boolean = false): MonitorPx {
      if (this.monitor != null && !force && now - this.monitorAt < 2000L) {
         return this.monitor;
      } else {
         val m: MonitorPx = this.env.monitor(this.model.getConfig().getCursorScreen());
         this.monitor = m;
         this.monitorAt = now;
         return m;
      }
   }

   private fun pollCursor() {
      val var10000: IntArray = this.env.cursor();
      if (var10000 != null) {
         if (this.curBox != null) {
            val b: BoxPx = this.curBox;
            val inside: Boolean = this.inRegion((float)(var10000[0] - this.curBox.getX()), (float)(var10000[1] - b.getY()));
            if (this.tracking && !inside) {
               this.setHover(false);
            } else if (!this.tracking && inside && (this.model.getExpanded() || this.model.getMenuOpen())) {
               this.setHover(true);
            }
         }
      }
   }

   public fun advance(): Boolean {
      val now: Int = this.wakes++;
      this.composeThread.drain();
      val var8: Long = (this.clockMs.invoke() as java.lang.Number).longValue();
      if (this.factPollAt <= var8) {
         this.factPollAt = var8 + 2000L;
         val beforeOpen: Boolean = this.model.getConfig().getHideFullscreen() && this.env.fullscreen();
         if (beforeOpen != this.model.getFacts().getFullscreen()) {
            this.model.setFacts(IslandFacts.copy$default(this.model.getFacts(), false, false, false, beforeOpen, false, 23, null));
            this.dirty = true;
         }

         this.monitor = null;
      }

      if (this.cursorPollAt <= var8) {
         this.cursorPollAt = java.lang.Long.MAX_VALUE;
         this.pollCursor();
      }

      if (this.awayAt <= var8) {
         this.awayAt = java.lang.Long.MAX_VALUE;
         if (this.model.getFacts().getAppActive()) {
            this.model.setFacts(IslandFacts.copy$default(this.model.getFacts(), false, false, false, false, false, 27, null));
            this.dirty = true;
         }
      }

      val var9: Boolean = this.model.getExpanded();
      this.model.tick();
      if (this.model.getExpanded() != var9) {
         if (this.model.getExpanded()) {
            val s: Int = this.opens++;
         } else {
            val var10: Int = this.closes++;
         }
      }

      val var11: IslandSurface = this.model.getSurface();
      if (var11 != this.lastSurface) {
         if (var11 != IslandSurface.NONE) {
            if (this.lastSurface != IslandSurface.NONE) {
               this.prevShown = this.lastSurface;
               this.morphUntil = var8 + 560L;
            }

            if (IslandMetrics.INSTANCE.boxClass(var11) != IslandMetrics.INSTANCE.boxClass(this.lastSurface)) {
               this.holdUntil = var8 + 560L;
            }

            this.ui.setSurface(var11);
            if (this.lastSurface === IslandSurface.NONE) {
               this.shown = true;
               this.hideAt = java.lang.Long.MAX_VALUE;
               this.prevShown = IslandSurface.NONE;
               this.ui.setPositionMs(this.source.positionMs());
               this.rebuildLyrics();
               this.ui.setEntered(false);
               this.enterClockAt = 0L;
            }

            if (var11 === IslandSurface.MUSIC || var11 === IslandSurface.LYRICS) {
               this.marqueeT0 = var8;
            }

            this.refreshLineWidth();
            this.ui.setVisible(true);
         } else {
            this.ui.setVisible(false);
            this.hideAt = var8 + 300L;
         }

         this.lastSurface = var11;
         this.dirty = true;
         this.progressAt = var8;
         this.lyricAt = var8;
         this.barsAt = var8;
         this.marqueeAt = var8;
         this.spinAt = var8;
         this.spinLast = var8;
      }

      val var10000: IslandModel.Toast = this.model.getToast();
      if (var10000 != null) {
         this.ui.setToastKind(var10000.getKind());
         this.ui.setToastText(var10000.getText());
      }

      if (this.ui.getPinned() != this.model.getPinned()) {
         this.ui.setPinned(this.model.getPinned());
      }

      if (this.ui.getPage() != this.model.getPage()) {
         this.ui.setPage(this.model.getPage());
      }

      if (this.ui.getVolumeInline() != this.model.getVolumeInline()) {
         this.ui.setVolumeInline(this.model.getVolumeInline());
         this.dirty = true;
      }

      if (this.ui.getForceTitle() != this.model.getForceTitle()) {
         this.ui.setForceTitle(this.model.getForceTitle());
         this.refreshLineWidth();
         this.dirty = true;
      }

      if (this.ui.getPerf() != (this.perf.invoke() as java.lang.Number).intValue()) {
         this.ui.setPerf((this.perf.invoke() as java.lang.Number).intValue());
      }

      if (this.ui.getFloating() != this.model.getConfig().getFloating()) {
         this.ui.setFloating(this.model.getConfig().getFloating());
      }

      if (this.hideAt <= var8) {
         this.hideAt = java.lang.Long.MAX_VALUE;
         this.shown = false;
         if (this.tracking) {
            this.tracking = false;
            this.model.hoverLeave();
            this.act.setOverButton(0);
         }

         this.sink.hide();
      }

      if (!this.shown) {
         this.dirty = false;
         return false;
      } else {
         val wantPoll: Boolean = this.tracking || this.model.getExpanded() || this.model.getMenuOpen();
         if (wantPoll && this.cursorPollAt == java.lang.Long.MAX_VALUE) {
            this.cursorPollAt = var8 + 100L;
         } else if (!wantPoll) {
            this.cursorPollAt = java.lang.Long.MAX_VALUE;
         }

         this.runTimers(var8, var11);
         if (this.enterClockAt != 0L && !this.ui.getEntered() && var8 - this.enterClockAt >= 2500L) {
            this.rescueEntrance(var8);
         }

         return this.renderIfWanted(var8);
      }
   }

   private fun rescueEntrance(now: Long) {
      this.enterClockAt = 0L;
      if (this.rebuilds >= 3) {
         this.onAnomaly.invoke("island: the entrance still did not finish after ${this.rebuilds} rebuilds; giving up");
      } else {
         val var3: Int = this.rebuilds++;
         this.onAnomaly
            .invoke(
               "island: the entrance did not finish within 2500 ms (surface ${this.ui.getSurface()}, ${this.frames} frames drawn); the picture is made again without it (attempt ${this.rebuilds})"
            );
         if (this.scene != null) {
            this.scene.close();
         }

         this.scene = null;
         this.composeThread.close();
         this.composeThread = new IslandThreadDispatcher(IslandCore::rescueEntrance$lambda$0);
         this.skipEntrance = true;
         this.dirty = true;
      }
   }

   private fun runTimers(now: Long, s: IslandSurface) {
      val expanded: Boolean = s === IslandSurface.MUSIC || s === IslandSurface.LYRICS;
      val playing: Boolean = this.ui.getPlaying();
      if (this.progressAt <= now) {
         if (expanded) {
            if (this.ui.getSeekPreview() < 0.0F) {
               this.ui.setPositionMs(this.source.positionMs());
            }

            this.ui.setDurationMs(this.source.getDurationMs());
            this.dirty = true;
            this.progressAt = if (playing) now + 250 else java.lang.Long.MAX_VALUE;
         } else {
            this.progressAt = java.lang.Long.MAX_VALUE;
         }
      }

      if (this.spinAt <= now) {
         val over: IslandConfig = this.ui.getCfg();
         if (over.getCover() === IslandCoverShape.PIRINGAN
            && over.getShowCover()
            && playing
            && (this.perf.invoke() as java.lang.Number).intValue() < 2
            && over.getAnim() != 0
            && over.getAppAnimations()
            && (s === IslandSurface.COMPACT || s === IslandSurface.LINE || expanded)) {
            if (this.spinLast == 0L) {
               this.spinLast = now;
            }

            this.ui.setSpin(IslandSpin.INSTANCE.advance(this.ui.getSpin(), now - this.spinLast, over.getSpinSpeed()));
            this.spinLast = now;
            this.dirty = true;
            this.spinAt = now + (if ((this.perf.invoke() as java.lang.Number).intValue() == 0) 33 else 50);
            if (this.barsLiveNow(s, playing)) {
               this.tickBars(now);
            }
         } else {
            this.spinAt = java.lang.Long.MAX_VALUE;
            this.spinLast = 0L;
            if (this.barsAt == java.lang.Long.MAX_VALUE) {
               this.barsAt = now;
            }
         }
      }

      if (this.barsAt <= now) {
         if (this.barsLiveNow(s, playing)) {
            if (this.spinAt != java.lang.Long.MAX_VALUE) {
               this.barsAt = java.lang.Long.MAX_VALUE;
            } else {
               this.tickBars(now);
               this.barsAt = now + 67;
            }
         } else {
            this.barsAt = java.lang.Long.MAX_VALUE;
            this.barsLast = 0L;
         }
      }

      if (this.lyricAt <= now) {
         if (s === IslandSurface.LYRICS || (s === IslandSurface.LINE || s === IslandSurface.MUSIC) && this.ui.getCfg().getShowLyric()) {
            this.rebuildLyrics();
            if (!this.lines.isEmpty() && playing) {
               val var16: Int = this.ui.getLineKey();
               this.lyricAt = now
                  + (
                     if (this.ui.getSweepOn() && var16 >= 0 && !StringsKt.isBlank(this.ui.getCurLine()) && (var16 < 0 || !(this.ui.getSweep() >= 0.999F)))
                        this.sweepIntervalMs()
                        else
                        300L
                  );
            } else {
               this.lyricAt = java.lang.Long.MAX_VALUE;
            }
         } else {
            this.lyricAt = java.lang.Long.MAX_VALUE;
         }
      }

      if (this.marqueeAt <= now) {
         val var15: Float = if (s === IslandSurface.MUSIC) this.ui.getTitleOverflowMusicPx() else this.ui.getTitleOverflowLyricsPx();
         if (expanded && var15 > 1.0F && (this.perf.invoke() as java.lang.Number).intValue() < 2) {
            val var17: Long = IslandMarquee.INSTANCE.travelMs(var15 / this.scale);
            val var18: Long = now - this.marqueeT0;
            val ph: Float = IslandMarquee.INSTANCE.phase(now - this.marqueeT0, var17);
            if (ph != this.ui.getMarquee()) {
               this.ui.setMarquee(ph);
               this.dirty = true;
            }

            val rest: Long = IslandMarquee.INSTANCE.restLeftMs(var18, var17);
            this.marqueeAt = if (rest > 0L) now + rest else now + 50;
         } else {
            if (this.ui.getMarquee() != 0.0F) {
               this.ui.setMarquee(0.0F);
               this.dirty = true;
            }

            this.marqueeAt = java.lang.Long.MAX_VALUE;
         }
      }
   }

   private fun renderIfWanted(now: Long): Boolean {
      val mon: MonitorPx = resolveMonitor$default(this, now, false, 2, null);
      val sc: Float = IslandPlacement.fitScale$default(
         IslandPlacement.INSTANCE, IslandPlacement.INSTANCE.scaleFor(mon.getDpi(), this.model.getConfig().getScale()), mon.getWidth(), 0.0F, 4, null
      );
      val floating: Boolean = this.model.getConfig().getFloating();
      if (this.scale != sc || this.floatingSeen != floating) {
         this.scale = sc;
         this.floatingSeen = floating;
         this.lastShownLine = "";
         this.refreshLineWidth();
         this.refreshTitleOverflow();
      }

      val var6: Pair = IslandPlacement.INSTANCE.boxSize(this.ui.getSurface(), sc, floating);
      val tw: Int = (var6.component1() as java.lang.Number).intValue();
      val th: Int = (var6.component2() as java.lang.Number).intValue();
      this.shrinkPending = this.curW > 0 && now < this.holdUntil && (tw < this.curW || th < this.curH);
      val w: Int = if (this.shrinkPending) Math.max(tw, this.curW) else tw;
      val h: Int = if (this.shrinkPending) Math.max(th, this.curH) else th;
      val box: BoxPx = IslandPlacement.INSTANCE.place(mon, w, h);
      val sizeChanged: Boolean = w != this.curW || h != this.curH;
      var sceneNew: Boolean = false;
      if (this.scene == null) {
         val moved: IslandPixels = this.sink.prepare(w, h);
         val sc2: Boolean = this.ui.getVisible();
         if (!this.skipEntrance) {
            this.ui.setVisible(false);
         }

         this.scene = new IslandScene(
            sc,
            w,
            h,
            IslandCore::renderIfWanted$lambda$0,
            if (this.legacyUnconfined) Dispatchers.getUnconfined() else this.composeThread,
            ComposableLambdaKt.composableLambdaInstance(776692488, true, IslandCore::renderIfWanted$lambda$1) as (Composer?, Int?) -> Unit
         );
         var var10000: IslandScene = this.scene;
         var10000.bind(moved, w, h);
         this.ui.setVisible(sc2);
         this.skipEntrance = false;
         if (this.breakNextScene) {
            this.breakNextScene = false;
            var10000 = this.scene;
            var10000.breakForTest$AuralysDesktop_app();
         }

         sceneNew = true;
      } else if (sizeChanged) {
         var var29: IslandScene = this.scene;
         var29.setDensity(sc);
         var29 = this.scene;
         var29.bind(this.sink.prepare(w, h), w, h);
      } else {
         val var31: IslandScene = this.scene;
         var31.setDensity(sc);
      }

      this.curW = w;
      this.curH = h;
      val var22: Boolean = !(this.curBox == box);
      val var32: IslandScene = this.scene;
      if (!this.dirty && !var32.hasInvalidations() && !sizeChanged && !var22 && !sceneNew) {
         return false;
      } else if (now < this.nextFrameAt && !sizeChanged && !sceneNew && !var22) {
         return false;
      } else {
         this.dirty = false;
         var nanos: Long = (this.nanoClock.invoke() as java.lang.Number).longValue();
         if (nanos <= this.lastFrameNanos) {
            val pushed: Int = this.nonMonotonic++;
            nanos = this.lastFrameNanos + 1L;
         }

         this.lastFrameNanos = nanos;
         var32.render(nanos);
         val var24: Int = this.frames++;
         if (this.enterClockAt == 0L && !this.ui.getEntered()) {
            this.enterClockAt = now;
         }

         if (this.sink.present(box)) {
            var var20: Int = this.pushes++;
            if (var22) {
               var20 = this.geometryChanges++;
            }

            this.curBox = box;
         } else {
            val var27: Int = this.skipped++;
         }

         this.nextFrameAt = now + this.minFrameMs;
         if (var32.hasInvalidations()) {
            this.dirty = true;
         }

         return true;
      }
   }

   public fun nextWake(): Long {
      var t: Long = Math.min(this.model.nextDeadline(), this.factPollAt);
      if (this.composeThread.hasWork()) {
         t = Math.min(t, (this.clockMs.invoke() as java.lang.Number).longValue());
      }

      if (this.hideAt != java.lang.Long.MAX_VALUE) {
         t = Math.min(t, this.hideAt);
      }

      if (this.awayAt != java.lang.Long.MAX_VALUE) {
         t = Math.min(t, this.awayAt);
      }

      if (this.cursorPollAt != java.lang.Long.MAX_VALUE) {
         t = Math.min(t, this.cursorPollAt);
      }

      if (this.shown) {
         if (this.enterClockAt != 0L && !this.ui.getEntered()) {
            t = Math.min(t, this.enterClockAt + 2500L);
         }

         t = Math.min(t, Math.min(Math.min(this.progressAt, this.barsAt), Math.min(this.lyricAt, Math.min(this.marqueeAt, this.spinAt))));
         if (this.dirty || this.scene != null && this.scene.hasInvalidations()) {
            t = Math.min(t, Math.max(this.nextFrameAt, (this.clockMs.invoke() as java.lang.Number).longValue()));
         }

         if (this.shrinkPending) {
            t = Math.min(t, this.holdUntil);
         }
      } else if (this.dirty) {
         t = Math.min(t, (this.clockMs.invoke() as java.lang.Number).longValue());
      }

      return t;
   }

   public fun wantsVsync(): Boolean {
      return this.shown && this.scene != null && this.scene.hasInvalidations();
   }

   public fun wantsFineTimer(): Boolean {
      return this.shown
         && (
            this.barsAt != java.lang.Long.MAX_VALUE
               || this.lyricAt != java.lang.Long.MAX_VALUE
               || this.marqueeAt != java.lang.Long.MAX_VALUE
               || this.progressAt != java.lang.Long.MAX_VALUE
               || this.spinAt != java.lang.Long.MAX_VALUE
               || this.dirty
               || this.scene != null && this.scene.hasInvalidations()
         );
   }

   public fun close() {
      if (this.scene != null) {
         this.scene.close();
      }

      this.scene = null;
      this.composeThread.close();
      this.shown = false;
   }

   @JvmStatic
   fun `_init_$lambda$0`(): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `_init_$lambda$1`(it: java.lang.String): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `_init_$lambda$2`(`$clockMs`: Function0): Long {
      return (`$clockMs`.invoke() as java.lang.Number).longValue() * 1000000L;
   }

   @JvmStatic
   fun `composeThread$lambda$0`(`this$0`: IslandCore): Unit {
      `this$0`.wake.invoke();
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `onAnomaly$lambda$0`(it: java.lang.String): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `_init_$lambda$3`(`this$0`: IslandCore): Unit {
      `this$0`.model.toggleLyrics();
      `this$0`.changed();
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `_init_$lambda$4`(`this$0`: IslandCore): Unit {
      `this$0`.model.hideUntilNextSong();
      `this$0`.changed();
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `_init_$lambda$5`(`this$0`: IslandCore, f: Float): Unit {
      val d: Long = `this$0`.source.getDurationMs();
      if (d > 0L) {
         val ms: Long = (long)(f * (float)d);
         `this$0`.ui.setPositionMs((long)(f * (float)d));
         `this$0`.act.getSeekTo().invoke(ms);
         `this$0`.progressAt = (`this$0`.clockMs.invoke() as java.lang.Number).longValue() + 250;
         `this$0`.changed();
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `_init_$lambda$6`(`this$0`: IslandCore): Unit {
      `this$0`.model.closeMenu();
      `this$0`.act.getOpenSettings().invoke();
      `this$0`.changed();
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `_init_$lambda$7`(`this$0`: IslandCore): Unit {
      switch (this$0.model.getConfig().getOpenOnHover() ? this$0.model.getConfig().getClickLeft() : 0) {
         case 1:
            `this$0`.act.getToggle().invoke();
            break;
         case 2:
            `this$0`.act.getOpenApp().invoke();
            break;
         default:
            `this$0`.model.bodyClick();
      }

      `this$0`.changed();
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `rescueEntrance$lambda$0`(`this$0`: IslandCore): Unit {
      `this$0`.wake.invoke();
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `renderIfWanted$lambda$0`(`this$0`: IslandCore): Unit {
      `this$0`.wake.invoke();
      return Unit.INSTANCE;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = 776692488, startOffset = 37194, endOffset = 37217)
   @JvmStatic
   fun `renderIfWanted$lambda$1`(`this$0`: IslandCore, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C907@37196L19:IslandCore.kt#n2ylkx");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(776692488, `$changed`, -1, "com.auralys.desktop.island.IslandCore.renderIfWanted.<anonymous> (IslandCore.kt:907)");
         }

         IslandUiKt.IslandRoot(`this$0`.ui, `this$0`.act, `$composer`, IslandActions.$stable shl 3);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   public companion object {
      public const val NEVER: Long
      public const val SHRINK_HOLD_MS: Long
      public const val FADE_OUT_MS: Long
      public const val APP_AWAY_MS: Long
      public const val FACT_POLL_MS: Long
      public const val CURSOR_POLL_MS: Long
      public const val ENTER_WATCHDOG_MS: Long
      public const val MAX_REBUILDS: Int
      public const val WHEEL_SONG_GAP_MS: Long
   }
}
