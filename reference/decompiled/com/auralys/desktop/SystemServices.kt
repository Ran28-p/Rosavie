package com.auralys.desktop

import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.State
import androidx.compose.runtime.internal.StabilityInferred
import com.metrolist.innertube.models.SongItem
import java.awt.SystemTray
import javax.swing.SwingUtilities
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nSystemHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SystemHost.kt\ncom/auralys/desktop/SystemServices\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,174:1\n85#2:175\n117#2,2:176\n1#3:178\n*S KotlinDebug\n*F\n+ 1 SystemHost.kt\ncom/auralys/desktop/SystemServices\n*L\n45#1:175\n45#1:176,2\n*E\n"])
public object SystemServices {
   public final var island: IslandToggle = StoreIslandToggle.INSTANCE as IslandToggle
      internal set

   private final var player: PlayerController?
   private final var actions: PlayerActions?
   private final var quitApp: () -> Unit = SystemServices::quitApp$lambda$0
   private final var started: Boolean
   private final var hotkeys: HotkeyService?
   private final var power: KeepAwake?
   private final val trayLazy: Lazy<TrayController> = LazyKt.lazy(SystemServices::trayLazy$lambda$0)

   public final val tray: TrayController
      public final get() {
         return trayLazy.getValue() as TrayController;
      }


   public final var conflicts: List<String> by SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null)
      public final get() {
         return (conflicts$delegate as State).getValue() as MutableList<java.lang.String>;
      }

      public final set(<set-?>) {
         conflicts$delegate.setValue(var1);
      }


   public fun trayExpected(): Boolean {
      val var1: SystemServices = this;

      var `$this$trayExpected_u24lambda_u240`: SystemServices;
      try {
         `$this$trayExpected_u24lambda_u240` = var1;
         `$this$trayExpected_u24lambda_u240` = (SystemServices)Result.constructor-impl(Store.INSTANCE.getSettings().getTrayIcon() && SystemTray.isSupported());
      } catch (var4: java.lang.Throwable) {
         `$this$trayExpected_u24lambda_u240` = (SystemServices)Result.constructor-impl(ResultKt.createFailure(var4));
      }

      return (if (Result.isFailure-impl(`$this$trayExpected_u24lambda_u240`)) false else `$this$trayExpected_u24lambda_u240`) as java.lang.Boolean;
   }

   public fun closeRequested(quit: () -> Unit) {
      val s: Settings = Store.INSTANCE.getSettings();
      if (!s.getTrayIcon() || !s.getCloseToTray() || !this.getTray().getActive() || !WindowControl.hide$default(WindowControl.INSTANCE, 0L, 1, null)) {
         quit.invoke();
      }
   }

   public fun start(p: PlayerController, quit: () -> Unit) {
      if (!started) {
         started = true;
         player = p;
         quitApp = quit;
         WindowControl.INSTANCE.setTrayActive(SystemServices::start$lambda$0);
         val a: ControllerActions = new ControllerActions(p);
         actions = a;
         val var4: HotkeyService = new HotkeyService(
            new Win32HotkeyApi(), a, SystemServices::start$lambda$1, SystemServices::start$lambda$2, SystemServices::start$lambda$3, 0L, 0L, 96, null
         );
         var4.setOnConflictsChanged(SystemServices::start$lambda$4$0);
         hotkeys = var4;
         power = new KeepAwake(new Win32Power());
      }
   }

   public fun snapshot(p: PlayerController): com.auralys.desktop.SystemServices.Snap {
      val s: Settings = Store.INSTANCE.getSettings();
      val song: SongItem = p.getCurrent();
      val isl: IslandToggle = island;
      return new SystemServices.Snap(
         song != null,
         p.getPlaying(),
         if (song != null) song.getTitle() else null,
         if (song != null) ComponentsKt.artistsOf(song) else null,
         s.getMediaKeys(),
         s.getGlobalHotkeys(),
         s.getTrayIcon(),
         s.getKeepAwake(),
         isl.getAvailable(),
         isl.getAvailable() && isl.getEnabled()
      );
   }

   public fun apply(s: com.auralys.desktop.SystemServices.Snap) {
      if (hotkeys != null) {
         hotkeys.sync(s.getMedia(), s.getGlobal(), s.getHasSong());
      }

      this.getTray().setWanted(s.getTrayIcon());
      this.getTray().update(new TrayState(s.getHasSong(), s.getPlaying(), s.getTitle(), s.getArtist(), s.getIslandAvailable(), s.getIslandOn()));
      if (power != null) {
         power.update(s.getKeepAwake() && s.getPlaying());
      }
   }

   public fun tick(n: Int) {
      this.getTray().tick();
      WindowControl.guard$default(WindowControl.INSTANCE, System.currentTimeMillis(), 0L, 2, null);
      if (n % 8 == 0) {
         if (hotkeys != null) {
            hotkeys.retryFailed();
         }
      }
   }

   private fun handleTray(c: TrayCommand) {
      if (actions != null) {
         val a: PlayerActions = actions;
         switch (SystemServices.WhenMappings.$EnumSwitchMapping$0[c.ordinal()]) {
            case 1:
               a.playPause();
               break;
            case 2:
               a.previous();
               break;
            case 3:
               a.next();
               break;
            case 4:
               WindowControl.INSTANCE.show();
               break;
            case 5:
               val var3: IslandToggle = island;
               val var10000: IslandToggle = if (island.getAvailable()) var3 else null;
               if (var10000 != null) {
                  var10000.setEnabled(!var10000.getEnabled());
               }
               break;
            case 6:
               quitApp.invoke();
               break;
            default:
               throw new NoWhenBranchMatchedException();
         }
      }
   }

   public fun stop() {
      var t: SystemServices = this;

      try {
         var var10: SystemServices = t;
         val var10000: Unit;
         if (hotkeys != null) {
            hotkeys.stop();
            var10000 = Unit.INSTANCE;
         } else {
            var10000 = null;
         }

         var10 = (SystemServices)Result.constructor-impl(var10000);
      } catch (var7: java.lang.Throwable) {
         val `$this$stop_u24lambda_u241`: Any = Result.constructor-impl(ResultKt.createFailure(var7));
      }

      t = this;

      try {
         var var13: SystemServices = t;
         val var22: Unit;
         if (power != null) {
            power.stop();
            var22 = Unit.INSTANCE;
         } else {
            var22 = null;
         }

         var13 = (SystemServices)Result.constructor-impl(var22);
      } catch (var6: java.lang.Throwable) {
         val var12: Any = Result.constructor-impl(ResultKt.createFailure(var6));
      }

      if (trayLazy.isInitialized()) {
         val var15: Thread = new Thread(SystemServices::stop$lambda$2, "auralys-tray-stop");
         var15.setDaemon(true);
         val var9: Thread = var15;
         var15.start();
         val var16: SystemServices = this;

         try {
            var var19: SystemServices = var16;
            var9.join(500L);
            var19 = (SystemServices)Result.constructor-impl(Unit.INSTANCE);
         } catch (var5: java.lang.Throwable) {
            val var18: Any = Result.constructor-impl(ResultKt.createFailure(var5));
         }
      }
   }

   @JvmStatic
   fun `quitApp$lambda$0`(): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `trayLazy$lambda$0$0`(it: java.lang.String): Unit {
      Diag.INSTANCE.log(it);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `trayLazy$lambda$0$1`(): Long {
      return System.currentTimeMillis();
   }

   @JvmStatic
   fun `trayLazy$lambda$0$2`(): Unit {
      WindowControl.INSTANCE.toggle();
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `trayLazy$lambda$0$3`(it: TrayCommand): Unit {
      INSTANCE.handleTray(it);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `trayLazy$lambda$0`(): TrayController {
      return new TrayController(
         new AwtTrayApi(),
         SystemServices::trayLazy$lambda$0$0,
         SystemServices::trayLazy$lambda$0$1,
         SystemServices::trayLazy$lambda$0$2,
         SystemServices::trayLazy$lambda$0$3,
         0L,
         32,
         null
      );
   }

   @JvmStatic
   fun `start$lambda$0`(): Boolean {
      return INSTANCE.getTray().getActive();
   }

   @JvmStatic
   fun `start$lambda$1`(): Long {
      return System.nanoTime() / 1000000;
   }

   @JvmStatic
   fun `start$lambda$2$0`(`$tmp0`: Function0) {
      `$tmp0`.invoke();
   }

   @JvmStatic
   fun `start$lambda$2`(r: Function0): Unit {
      SwingUtilities.invokeLater(SystemServices::start$lambda$2$0);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `start$lambda$3`(it: java.lang.String): Unit {
      Diag.INSTANCE.log(it);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `start$lambda$4$0`(`$svc`: HotkeyService): Unit {
      INSTANCE.setConflicts(`$svc`.getConflicts());
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `stop$lambda$2`() {
      val var0: SystemServices = INSTANCE;

      try {
         var0.getTray().stop();
         val var4: Any = Result.constructor-impl(Unit.INSTANCE);
      } catch (var3: java.lang.Throwable) {
         val `$this$stop_u24lambda_u242_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var3));
      }
   }

   @StabilityInferred(parameters = 1)
   public data class Snap(hasSong: Boolean,
      playing: Boolean,
      title: String?,
      artist: String?,
      media: Boolean,
      global: Boolean,
      trayIcon: Boolean,
      keepAwake: Boolean,
      islandAvailable: Boolean,
      islandOn: Boolean
   ) {
      public final val hasSong: Boolean
      public final val playing: Boolean
      public final val title: String?
      public final val artist: String?
      public final val media: Boolean
      public final val global: Boolean
      public final val trayIcon: Boolean
      public final val keepAwake: Boolean
      public final val islandAvailable: Boolean
      public final val islandOn: Boolean

      init {
         this.hasSong = hasSong;
         this.playing = playing;
         this.title = title;
         this.artist = artist;
         this.media = media;
         this.global = global;
         this.trayIcon = trayIcon;
         this.keepAwake = keepAwake;
         this.islandAvailable = islandAvailable;
         this.islandOn = islandOn;
      }

      public operator fun component1(): Boolean {
         return this.hasSong;
      }

      public operator fun component2(): Boolean {
         return this.playing;
      }

      public operator fun component3(): String? {
         return this.title;
      }

      public operator fun component4(): String? {
         return this.artist;
      }

      public operator fun component5(): Boolean {
         return this.media;
      }

      public operator fun component6(): Boolean {
         return this.global;
      }

      public operator fun component7(): Boolean {
         return this.trayIcon;
      }

      public operator fun component8(): Boolean {
         return this.keepAwake;
      }

      public operator fun component9(): Boolean {
         return this.islandAvailable;
      }

      public operator fun component10(): Boolean {
         return this.islandOn;
      }

      public fun copy(
         hasSong: Boolean = this.hasSong,
         playing: Boolean = this.playing,
         title: String? = this.title,
         artist: String? = this.artist,
         media: Boolean = this.media,
         global: Boolean = this.global,
         trayIcon: Boolean = this.trayIcon,
         keepAwake: Boolean = this.keepAwake,
         islandAvailable: Boolean = this.islandAvailable,
         islandOn: Boolean = this.islandOn
      ): com.auralys.desktop.SystemServices.Snap {
         return new SystemServices.Snap(hasSong, playing, title, artist, media, global, trayIcon, keepAwake, islandAvailable, islandOn);
      }

      public override fun toString(): String {
         return "Snap(hasSong=${this.hasSong}, playing=${this.playing}, title=${this.title}, artist=${this.artist}, media=${this.media}, global=${this.global}, trayIcon=${this.trayIcon}, keepAwake=${this.keepAwake}, islandAvailable=${this.islandAvailable}, islandOn=${this.islandOn})";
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
                                                                                 java.lang.Boolean.hashCode(this.hasSong) * 31
                                                                                    + java.lang.Boolean.hashCode(this.playing)
                                                                              )
                                                                              * 31
                                                                           + (if (this.title == null) 0 else this.title.hashCode())
                                                                     )
                                                                     * 31
                                                                  + (if (this.artist == null) 0 else this.artist.hashCode())
                                                            )
                                                            * 31
                                                         + java.lang.Boolean.hashCode(this.media)
                                                   )
                                                   * 31
                                                + java.lang.Boolean.hashCode(this.global)
                                          )
                                          * 31
                                       + java.lang.Boolean.hashCode(this.trayIcon)
                                 )
                                 * 31
                              + java.lang.Boolean.hashCode(this.keepAwake)
                        )
                        * 31
                     + java.lang.Boolean.hashCode(this.islandAvailable)
               )
               * 31
            + java.lang.Boolean.hashCode(this.islandOn);
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else if (other !is SystemServices.Snap) {
            return false;
         } else {
            val var2: SystemServices.Snap = other as SystemServices.Snap;
            if (this.hasSong != (other as SystemServices.Snap).hasSong) {
               return false;
            } else if (this.playing != var2.playing) {
               return false;
            } else if (!(this.title == var2.title)) {
               return false;
            } else if (!(this.artist == var2.artist)) {
               return false;
            } else if (this.media != var2.media) {
               return false;
            } else if (this.global != var2.global) {
               return false;
            } else if (this.trayIcon != var2.trayIcon) {
               return false;
            } else if (this.keepAwake != var2.keepAwake) {
               return false;
            } else if (this.islandAvailable != var2.islandAvailable) {
               return false;
            } else {
               return this.islandOn == var2.islandOn;
            }
         }
      }
   }
}
