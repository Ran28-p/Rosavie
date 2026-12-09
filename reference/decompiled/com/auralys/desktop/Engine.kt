package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.io.File
import java.util.ArrayList
import java.util.concurrent.atomic.AtomicInteger
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nAudio.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Audio.kt\ncom/auralys/desktop/Engine\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,480:1\n1#2:481\n*E\n"])
public object Engine {
   public final var level: Float
      internal set

   public final var underruns: Int
      internal set

   public final var mode: String = "-"
      internal set

   public final var normalizeOn: Boolean = true
      internal set

   public final var targetLufs: Double = LoudnessLevel.Companion.getDEFAULT().getTargetLufs()
      internal set

   public final var crossfadeMs: Int
      internal set

   private final var session: PcmSession?
   private final var fallback: FxEngine?
   private final var volume: Double = 0.8
   private final var gain: Double = 1.0
   private final var fade: Double = 1.0
   private final var fx: Fx = new Fx(0.0F, 0.0F, false, false, 15, null)
   private final var eqGains: List<Float>
   private final val ticket: AtomicInteger

   public fun syncPrefs() {
      val s: Settings = Store.INSTANCE.getSettings();
      normalizeOn = s.getNormalize();
      targetLufs = LoudnessLevel.Companion.parse(s.getLoudnessLevel()).getTargetLufs();
      crossfadeMs = RangesKt.coerceIn(s.getCrossfadeSec(), 0, 12) * 1000;
   }

   public fun load(
      file: File,
      volume: Double,
      gain: Double,
      fx: Fx,
      eq: List<Float>,
      cb: com.auralys.desktop.Engine.Callbacks,
      current: () -> Boolean = Engine::load$lambda$0,
      measuredLufs: Double? = null
   ) {
      label63: {
         val mine: Int = ticket.incrementAndGet();
         this.syncPrefs();
         synchronized (this) {
            volume = volume;
            gain = gain;
            fx = fx;
            eqGains = eq;
            fade = 1.0;
            INSTANCE.release();
         }

         var failure: Any = null;

         var var14: Mp4Source;
         try {
            var14 = new Mp4Source(file);
         } catch (var23: java.lang.Throwable) {
            failure = var23;
            var14 = null;
         }

         val var30: Mp4Source = var14;
         synchronized (this){} // $VF: monitorenter 

         label59: {
            try {
               if (ticket.get() != mine || !current.invoke() as java.lang.Boolean) {
                  if (var30 != null) {
                     var30.close();
                  }
                  break label59;
               }

               if (var30 != null) {
                  mode = "pcm";
                  val skip: Boolean = Store.INSTANCE.getSettings().getSkipSilence();
                  val it: PcmSession = new PcmSession(var30, fx, volume, gain, eqGains, cb, measuredLufs, skip, null, 256, null);
                  it.start();
                  if (skip) {
                     SilenceScan.INSTANCE.submit(it.firstTrack$AuralysDesktop_app(), Engine::load$lambda$2$0$0);
                  }

                  session = it;
               } else {
                  Diag.INSTANCE
                     .log(
                        "The own decoder could not open ${file.getName()} (${if (failure != null)
                           "${(failure.getClass()::class).getSimpleName()}: ${failure.getMessage()}"
                           else
                           null}); trying JavaFX."
                     );
                  mode = "javafx";
                  val var32: FxEngine = new FxEngine();
                  var32.load(file, volume * gain, (double)fx.getSpeed(), cb);
                  fallback = var32;
               }
            } catch (var25: java.lang.Throwable) {
               // $VF: monitorexit
            }

            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   public fun queueNext(file: File, cb: com.auralys.desktop.Engine.Callbacks, measuredLufs: Double?, accept: () -> Boolean): Boolean {
      var var22: PcmSession;
      synchronized (this) {
         if (session != null) {
            val ok: PcmSession = session;
            var22 = if (session.isAlive()) ok else null;
         } else {
            var22 = null;
         }

         var22 = var22;
      }

      if (var22 == null) {
         return false;
      } else {
         val s: PcmSession = var22;
         val skip: Boolean = Store.INSTANCE.getSettings().getSkipSilence();

         var var17: Mp4Source;
         try {
            var17 = new Mp4Source(file);
         } catch (var13: java.lang.Throwable) {
            return false;
         }

         if (var17.getSampleRate() != var22.getRate()) {
            var17.close();
            return false;
         } else {
            val var18: PcmTrack = var22.newTrack$AuralysDesktop_app(var17, cb, measuredLufs, skip);
            var18.setAccept(accept);
            val var23: Boolean;
            synchronized (this) {
               var23 = session === s && s.offerNext$AuralysDesktop_app(var18);
            }

            if (!var23) {
               var18.close();
               return false;
            } else {
               if (skip) {
                  SilenceScan.INSTANCE.submit(var18, Engine::queueNext$lambda$2);
               }

               return true;
            }
         }
      }
   }

   public fun cancelNext() {
      synchronized (this) {
         if (session != null) {
            session.cancelNext$AuralysDesktop_app();
         }
      }
   }

   private fun release() {
      if (session != null) {
         session.shutdown();
      }

      session = null;
      if (fallback != null) {
         fallback.stop();
      }

      fallback = null;
   }

   @Synchronized
   public fun isAlive(): Boolean {
      return session != null && session.isAlive() || fallback != null;
   }

   @Synchronized
   public fun play() {
      if (session != null) {
         session.setPaused(false);
      }

      if (fallback != null) {
         fallback.play();
      }
   }

   @Synchronized
   public fun pause() {
      if (session != null) {
         session.setPaused(true);
      }

      if (fallback != null) {
         fallback.pause();
      }
   }

   @Synchronized
   public fun seek(ms: Long) {
      if (session != null) {
         session.requestSeek(ms);
      }

      if (fallback != null) {
         fallback.seek(ms);
      }
   }

   @Synchronized
   public fun setVolume(v: Double) {
      volume = v;
      if (session != null) {
         session.setVolume(v);
      }

      if (fallback != null) {
         fallback.setVolume(v * gain * fade);
      }
   }

   @Synchronized
   public fun setGain(g: Double) {
      gain = g;
      if (session != null) {
         session.setGain(g);
      }

      if (fallback != null) {
         fallback.setVolume(volume * g * fade);
      }
   }

   @Synchronized
   public fun setFade(f: Double) {
      fade = f;
      if (session != null) {
         session.setFade(f);
      }

      if (fallback != null) {
         fallback.setVolume(volume * gain * f);
      }
   }

   @Synchronized
   public fun setFx(newFx: Fx) {
      fx = newFx;
      if (session != null) {
         session.setFx(newFx);
      }

      if (fallback != null) {
         fallback.setRate((double)newFx.getSpeed());
      }
   }

   @Synchronized
   public fun setEq(gains: List<Float>) {
      eqGains = gains;
      if (session != null) {
         session.setEq(gains);
      }
   }

   @Synchronized
   public fun stop() {
      ticket.incrementAndGet();
      this.release();
   }

   public fun dbToGain(db: Double): Double {
      return Math.pow(10.0, db / 20.0);
   }

   @JvmStatic
   fun `load$lambda$2$0$0`(`$file`: File): PcmSource {
      return new Mp4Source(`$file`);
   }

   @JvmStatic
   fun `load$lambda$0`(): Boolean {
      return true;
   }

   @JvmStatic
   fun `queueNext$lambda$2`(`$file`: File): PcmSource {
      return new Mp4Source(`$file`);
   }

   @JvmStatic
   fun {
      val var0: Byte = 10;
      val var1: ArrayList = new ArrayList(10);

      for (int var2 = 0; var2 < var0; var2++) {
         var1.add(0.0F);
      }

      eqGains = var1;
      ticket = new AtomicInteger();
   }

   @StabilityInferred(parameters = 1)
   public class Callbacks(onReady: (Long) -> Unit,
      onTime: (Long) -> Unit,
      onPlaying: (Boolean) -> Unit,
      onEnd: () -> Unit,
      onError: (String) -> Unit,
      onStart: (Long) -> Unit = Engine.Callbacks::_init_$lambda$0
   ) {
      public final val onReady: (Long) -> Unit
      public final val onTime: (Long) -> Unit
      public final val onPlaying: (Boolean) -> Unit
      public final val onEnd: () -> Unit
      public final val onError: (String) -> Unit
      public final val onStart: (Long) -> Unit

      init {
         this.onReady = onReady;
         this.onTime = onTime;
         this.onPlaying = onPlaying;
         this.onEnd = onEnd;
         this.onError = onError;
         this.onStart = onStart;
      }

      @JvmStatic
      fun `_init_$lambda$0`(it: Long): Unit {
         return Unit.INSTANCE;
      }
   }
}
