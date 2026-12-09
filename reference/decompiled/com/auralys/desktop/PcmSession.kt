package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.auralys.desktop.Engine.Callbacks
import com.sun.jna.Pointer
import java.util.concurrent.atomic.AtomicReference
import javax.sound.sampled.AudioFormat
import javax.sound.sampled.AudioSystem
import javax.sound.sampled.SourceDataLine
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.jvm.internal.Ref.BooleanRef
import kotlin.jvm.internal.Ref.DoubleRef
import kotlin.jvm.internal.Ref.ObjectRef

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nPcmEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PcmEngine.kt\ncom/auralys/desktop/PcmSession\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,897:1\n1#2:898\n*E\n"])
public class PcmSession(source: PcmSource,
   fx: Fx,
   volume: Double,
   gain: Double,
   eq: List<Float>,
   cb: Callbacks,
   measuredLufs: Double? = null,
   trimHead: Boolean = false,
   lineFactory: ((AudioFormat) -> SourceDataLine)? = null
) : Thread("auralys-audio") {
   public final var fx: Fx
      internal set

   public final var volume: Double
      internal set

   public final var gain: Double
      internal set

   private final val lineFactory: ((AudioFormat) -> SourceDataLine)?

   public final var paused: Boolean
      internal set

   public final var fade: Double
      internal set

   private final var stopped: Boolean
   private final var seekTarget: Long
   private final var finished: Boolean
   public final val rate: Int
   private final var chain: Chain
   private final var spare: Chain?
   private final var eqNow: List<Float>
   internal final var lastFade: IntArray?
   private final val depth: Int
   private final var cur: PcmTrack
   private final val nextSlot: AtomicReference<PcmTrack?>
   private final val limiter: LoudnessEngine

   init {
      this.fx = fx;
      this.volume = volume;
      this.gain = gain;
      this.lineFactory = lineFactory;
      this.fade = 1.0;
      this.seekTarget = -1L;
      this.rate = source.getSampleRate();
      this.chain = new Chain(this.rate, eq);
      this.eqNow = eq;
      this.depth = if (Quality.INSTANCE.getLevel() >= 1) 64 else 24;
      this.cur = new PcmTrack(source, cb, measuredLufs, trimHead, this.depth);
      this.nextSlot = new AtomicReference<>(null);
      this.limiter = new LoudnessEngine(this.rate, 0.0, 0.0, 0.0, 14, null);
      this.setDaemon(true);
      this.setPriority(10);
   }

   internal fun firstTrack(): PcmTrack {
      return this.cur;
   }

   internal fun newTrack(source: PcmSource, cb: Callbacks, measuredLufs: Double?, trimHead: Boolean): PcmTrack {
      return new PcmTrack(source, cb, measuredLufs, trimHead, this.depth);
   }

   internal fun stoppedNow(): Boolean {
      return this.stopped;
   }

   internal fun seekPending(): Boolean {
      return this.seekTarget >= 0L;
   }

   public fun setEq(gains: List<Float>) {
      this.eqNow = gains;
      this.chain.getEqualizer().set(gains);
      if (this.spare != null) {
         val var10000: Equalizer = this.spare.getEqualizer();
         if (var10000 != null) {
            var10000.set(gains);
         }
      }
   }

   public fun requestSeek(ms: Long) {
      this.seekTarget = ms;
   }

   public fun shutdown() {
      this.stopped = true;
      this.interrupt();
   }

   internal fun offerNext(t: PcmTrack): Boolean {
      if (t.getRate() == this.rate && !this.stopped && !this.finished) {
         var var10000: PcmTrack = this.nextSlot.getAndSet(t);
         if (var10000 != null) {
            var10000.close();
         }

         if (!this.finished && !this.stopped) {
            return true;
         } else {
            var10000 = this.nextSlot.getAndSet(null);
            if (var10000 != null) {
               var10000.close();
            }

            return false;
         }
      } else {
         return false;
      }
   }

   internal fun cancelNext() {
      val var10000: PcmTrack = this.nextSlot.getAndSet(null);
      if (var10000 != null) {
         var10000.close();
      }
   }

   private fun joinNext(): Boolean {
      val var10000: PcmTrack = this.nextSlot.get();
      if (var10000 == null) {
         return false;
      } else if (!var10000.getAccept().invoke() as java.lang.Boolean) {
         if (this.nextSlot.compareAndSet(var10000, null)) {
            var10000.close();
         }

         return false;
      } else if (!this.nextSlot.compareAndSet(var10000, null)) {
         return false;
      } else {
         val old: PcmTrack = this.cur;
         var10000.getGain().snap(old.getGain().getGain());
         var10000.continueFrom(old);
         this.cur = var10000;
         var10000.start();
         old.close();
         return true;
      }
   }

   public override fun run() {
      label789: {
         val format: AudioFormat = new AudioFormat(this.rate, 16, 2, true, false);
         val bufferSeconds: DoubleRef = new DoubleRef();
         var var10001: Double;
         switch (Quality.INSTANCE.getLevel()) {
            case 1:
               var10001 = 0.6;
               break;
            case 2:
               var10001 = 0.8;
               break;
            default:
               var10001 = 0.4;
         }

         bufferSeconds.element = var10001;
         val attempt: Int = 0;

         var var86: SourceDataLine;
         while (true) {
            try {
               var86 = run$open(this, format, bufferSeconds);
               break;
            } catch (var73: Exception) {
               if (!this.stopped) {
                  if (++attempt < 5) {
                     try {
                        Thread.sleep(100L * (long)attempt);
                        continue;
                     } catch (var69: InterruptedException) {
                        this.cur.close();
                        this.cleanup();
                        return;
                     }
                  }
               }

               this.cur.close();
               this.cleanup();
               if (!this.stopped) {
                  this.cur.getCb().getOnError().invoke(Errors.friendly$default(Errors.INSTANCE, var73, null, 2, null));
               }

               return;
            }
         }

         val mm: Pointer = WinTune.INSTANCE.enterAudioThread("Pro Audio");
         WinTune.INSTANCE.timerBegin();
         var timerHeld: Boolean = true;
         var underruns: Int = 0;
         var shortWrites: Int = 0;
         val reopens: Int = 0;
         val startedAt: Long = System.nanoTime();
         this.cur.start();
         val firstCb: Engine.Callbacks = this.cur.getCb();
         firstCb.getOnReady().invoke(this.cur.getDurationMs());
         val cbNow: ObjectRef = new ObjectRef();
         cbNow.element = firstCb;
         val audible: ObjectRef = new ObjectRef();
         audible.element = this.cur;
         val pendingTrack: ObjectRef = new ObjectRef();
         var pendingMark: Long = 0L;
         val playingFlag: BooleanRef = new BooleanRef();
         val chunk: Int = 1024;
         val outL: FloatArray = new float[1024];
         val outR: FloatArray = new float[1024];
         val bytes: ByteArray = new byte[1024 * 4];
         var lastReport: Long = 0L;
         var lastGain: Float = (float)(this.volume * this.gain * this.fade);
         var ended: Boolean = false;
         var tailLeft: Int = this.limiter.getLookaheadFrames();
         var written: Int = 0;
         var writtenOut: Long = 0L;
         this.cur.setTarget(run$targetFor(this.cur));
         this.cur.getGain().snap(this.cur.getTarget());
         var prefStamp: Long = System.nanoTime();
         val tmpL: FloatArray = new float[1024];
         val tmpR: FloatArray = new float[1024];
         val fadeTrack: ObjectRef = new ObjectRef();
         var fadePos: Int = 0;
         var fadeTotal: Int = 0;

         label790: {
            label791: {
               try {
                  try {
                     while (!this.stopped) {
                        val e: Long = this.seekTarget;
                        if (this.seekTarget >= 0L) {
                           this.seekTarget = -1L;
                           run$finishFade(fadeTrack, this);
                           val var152: PcmTrack = pendingTrack.element as PcmTrack;
                           if (pendingTrack.element as PcmTrack != null) {
                              run$startAudible(audible, cbNow, pendingTrack, var152);
                           }

                           var86.stop();
                           var86.flush();
                           this.cur.seekTo(e);
                           this.chain.clearForSeek();
                           this.limiter.reset();
                           ended = false;
                           tailLeft = this.limiter.getLookaheadFrames();
                           written = 0;
                           writtenOut = 0L;
                        }

                        if (ended && tailLeft <= 0) {
                           break;
                        }

                        if (this.paused) {
                           if (var86.isRunning()) {
                              var86.stop();
                           }

                           run$announce(playingFlag, cbNow, false);
                           if (timerHeld) {
                              WinTune.INSTANCE.timerEnd();
                              timerHeld = false;
                           }

                           Thread.sleep(40L);
                        } else {
                           if (!timerHeld) {
                              WinTune.INSTANCE.timerBegin();
                              timerHeld = true;
                           }

                           val var97: Fx = this.fx;
                           val var100: Double = this.fx.getSpeed();
                           val var102: Long = System.nanoTime();
                           if (var102 - prefStamp > 400000000L) {
                              prefStamp = var102;
                              Engine.INSTANCE.syncPrefs();
                              this.cur.setTarget(run$targetFor(this.cur));
                              val var154: PcmTrack = this.nextSlot.get();
                              if (var154 != null) {
                                 var154.setTarget(run$targetFor(var154));
                              }
                           }

                           var var156: PcmTrack = this.nextSlot.get();
                           if (var156 != null) {
                              if (!var156.getStarted() && this.cur.getFeeder().getEnded()) {
                                 var156.start();
                              }
                           }

                           val xMs: Int = Engine.INSTANCE.getCrossfadeMs();
                           if (fadeTrack.element == null && xMs > 0 && !ended && !this.cur.getFinished()) {
                              val produced: PcmTrack = this.nextSlot.get();
                              if (produced != null) {
                                 val var105: Long = (long)this.rate * xMs / 1000;
                                 val ft: Long = (long)((this.cur.plannedEndFrame() - this.cur.takenFrames()) / var100);
                                 if (ft <= var105 + this.rate * 2L && !produced.getStarted()) {
                                    produced.start();
                                 }

                                 val g1: Int = Crossfade.INSTANCE.length(var105, ft, this.cur.plannedEndFrame(), produced.plannedEndFrame(), var100, this.rate);
                                 if (g1 > 0 && ft <= g1) {
                                    if (!produced.getAccept().invoke() as java.lang.Boolean) {
                                       if (this.nextSlot.compareAndSet(produced, null)) {
                                          produced.close();
                                       }
                                    } else if (this.nextSlot.compareAndSet(produced, null)) {
                                       var var158: Chain = this.spare;
                                       if (this.spare == null) {
                                          val total: Chain = new Chain(this.rate, this.eqNow);
                                          this.spare = total;
                                          var158 = total;
                                       }

                                       var158.reset();
                                       var158.copyPhaseFrom(this.chain);
                                       produced.start();
                                       produced.setTarget(run$targetFor(produced));
                                       produced.getGain().snap(produced.getTarget());
                                       this.lastFade = new int[]{(int)this.cur.takenFrames(), g1};
                                       fadeTrack.element = produced;
                                       fadePos = 0;
                                       fadeTotal = g1;
                                       var156 = pendingTrack.element as PcmTrack;
                                       if (pendingTrack.element as PcmTrack != null) {
                                          run$startAudible(audible, cbNow, pendingTrack, var156);
                                       }

                                       pendingTrack.element = produced;
                                       pendingMark = writtenOut + this.limiter.getLookaheadFrames();
                                    }
                                 }
                              }
                           }

                           var var103: Int = 0;
                           var var106: Int = -1;
                           val var108: PcmTrack = this.cur;
                           val var109: PcmTrack = fadeTrack.element as PcmTrack;
                           if (fadeTrack.element as PcmTrack != null) {
                              val limiting: Int = if (this.cur.getFinished()) 0 else this.cur.read(outL, outR, 0, chunk, var100, this);
                              val var112: Int = var109.read(tmpL, tmpR, 0, chunk, var100, this);
                              if (!this.stopped && this.seekTarget < 0L) {
                                 for (int k = gotA; k < chunk; k++) {
                                    outL[var115] = 0.0F;
                                    outR[var115] = 0.0F;
                                 }

                                 for (int k = gotB; k < chunk; k++) {
                                    tmpL[var116] = 0.0F;
                                    tmpR[var116] = 0.0F;
                                 }

                                 var103 = chunk;
                              }
                           } else {
                              while (!ended && produced < chunk) {
                                 var103 += this.cur.read(outL, outR, var103, chunk - var103, var100, this);
                                 if (var103 >= chunk || this.stopped || this.seekTarget >= 0L || var106 >= 0) {
                                    break;
                                 }

                                 if (!this.joinNext()) {
                                    ended = true;
                                    break;
                                 }

                                 this.cur.setTarget(run$targetFor(this.cur));
                                 var106 = var103;
                              }
                           }

                           if (this.stopped) {
                              break;
                           }

                           if (this.seekTarget < 0L) {
                              if (ended) {
                                 val var110: Int = Math.min(chunk - var103, tailLeft);

                                 for (int k = 0; k < pad; k++) {
                                    outL[var103 + var113] = 0.0F;
                                    outR[var103 + var113] = 0.0F;
                                 }

                                 var103 += var110;
                                 tailLeft -= var110;
                              }

                              if (var103 != 0) {
                                 this.chain.process(outL, outR, var103, var97);
                                 if (var109 != null) {
                                    if (this.spare != null) {
                                       this.spare.process(tmpL, tmpR, var103, var97);
                                    }

                                    this.cur.getGain().apply(outL, outR, 0, var103, this.cur.getTarget());
                                    var109.getGain().apply(tmpL, tmpR, 0, var103, var109.getTarget());
                                    Crossfade.INSTANCE.mixInto(outL, outR, tmpL, tmpR, var103, fadePos, fadeTotal);
                                    fadePos += var103;
                                 } else if (var106 > 0) {
                                    var108.getGain().apply(outL, outR, 0, var106, var108.getTarget());
                                    this.cur.getGain().apply(outL, outR, var106, var103 - var106, this.cur.getTarget());
                                 } else {
                                    this.cur.getGain().apply(outL, outR, 0, var103, this.cur.getTarget());
                                 }

                                 val var111: Boolean = Engine.INSTANCE.getNormalizeOn()
                                    || Math.abs(this.cur.getGain().getGain() - 1.0) > 0.001
                                    || var106 > 0 && Math.abs(var108.getGain().getGain() - 1.0) > 0.001
                                    || var109 != null && Math.abs(var109.getGain().getGain() - 1.0) > 0.001;
                                 this.limiter.process(outL, outR, var103, 1.0F, var111);
                                 val var114: Float = (float)(this.volume * this.gain * this.fade);
                                 var var117: Float = 0.0F;
                                 var var118: Int = 0;
                                 var var122: Int = 0;

                                 for (int var126 = produced; i < var126; i++) {
                                    val `$this$run_u24lambda_u247`: Float = if (var111)
                                       RangesKt.coerceIn(outL[var122] * (lastGain + (var114 - lastGain) * (float)(var122 + 1) / (float)var103), -1.0F, 1.0F)
                                       else
                                       Reverb.Companion.softLimit(outL[var122] * (lastGain + (var114 - lastGain) * (float)(var122 + 1) / (float)var103));
                                    val queued: Float = if (var111)
                                       RangesKt.coerceIn(outR[var122] * (lastGain + (var114 - lastGain) * (float)(var122 + 1) / (float)var103), -1.0F, 1.0F)
                                       else
                                       Reverb.Companion.softLimit(outR[var122] * (lastGain + (var114 - lastGain) * (float)(var122 + 1) / (float)var103));
                                    var117 += `$this$run_u24lambda_u247` * `$this$run_u24lambda_u247` + queued * queued;
                                    val var59: Int = (int)(`$this$run_u24lambda_u247` * 32767.0F);
                                    val pt: Int = (int)(queued * 32767.0F);
                                    bytes[var118++] = (byte)var59;
                                    bytes[var118++] = (byte)(var59 shr 8);
                                    bytes[var118++] = (byte)pt;
                                    bytes[var118++] = (byte)(pt shr 8);
                                 }

                                 lastGain = var114;
                                 Engine.INSTANCE
                                    .setLevel(Engine.INSTANCE.getLevel() * 0.6F + (float)Math.sqrt((double)(var117 / (float)(var103 * 2))) * 0.4F * 2.4F);
                                 if (written > 8 && var86.isRunning() && var86.available() >= var86.getBufferSize() - 256) {
                                    underruns++;
                                    if (System.nanoTime() - startedAt > 3000000000L) {
                                       Engine.INSTANCE.setUnderruns(Engine.INSTANCE.getUnderruns() + 1);
                                    }

                                    var86.stop();
                                    written = 0;
                                    if (underruns >= 2 && bufferSeconds.element < 1.5) {
                                       bufferSeconds.element = RangesKt.coerceAtMost(bufferSeconds.element * (double)2, 1.6);
                                       val var124: PcmSession = this;

                                       try {
                                          var var128: PcmSession = var124;
                                          var86.flush();
                                          var86.close();
                                          var86 = run$open(this, format, bufferSeconds);
                                          var128 = (PcmSession)Result.constructor-impl(Unit.INSTANCE);
                                       } catch (var68: java.lang.Throwable) {
                                          val var127: Any = Result.constructor-impl(ResultKt.createFailure(var68));
                                       }
                                    }
                                 }

                                 var122 = var103 * 4;
                                 var var130: Int = var86.write(bytes, 0, var103 * 4);
                                 if (var130 < var122 && !this.stopped && !var86.isRunning()) {
                                    var86.start();
                                    run$announce(playingFlag, cbNow, true);
                                    var130 += var86.write(bytes, var130, var122 - var130);
                                 }

                                 written++;
                                 if (var106 >= 0) {
                                    var156 = pendingTrack.element as PcmTrack;
                                    if (pendingTrack.element as PcmTrack != null) {
                                       run$startAudible(audible, cbNow, pendingTrack, var156);
                                    }

                                    pendingTrack.element = this.cur;
                                    pendingMark = writtenOut + var106 + this.limiter.getLookaheadFrames();
                                 }

                                 writtenOut += var103;
                                 if (fadeTrack.element != null && fadePos >= fadeTotal) {
                                    run$finishFade(fadeTrack, this);
                                 }

                                 if (var130 < var122 && !this.stopped) {
                                    if (++shortWrites >= 3) {
                                       shortWrites = 0;
                                       if (++reopens > 3) {
                                          throw new IllegalStateException("Perangkat suara terputus");
                                       }

                                       val var134: PcmSession = this;

                                       try {
                                          var var137: PcmSession = var134;
                                          var86.stop();
                                          var86.flush();
                                          var86.close();
                                          var137 = (PcmSession)Result.constructor-impl(Unit.INSTANCE);
                                       } catch (var67: java.lang.Throwable) {
                                          val var136: Any = Result.constructor-impl(ResultKt.createFailure(var67));
                                       }

                                       var86 = run$open(this, format, bufferSeconds);
                                       written = 0;
                                       writtenOut = 0L;
                                       var156 = pendingTrack.element as PcmTrack;
                                       if (pendingTrack.element as PcmTrack != null) {
                                          run$startAudible(audible, cbNow, pendingTrack, var156);
                                       }
                                    }
                                 } else {
                                    shortWrites = 0;
                                 }

                                 if (!var86.isRunning()
                                    && written >= 4
                                    && (this.cur.getFeeder().queued() >= 6 || this.cur.getFeeder().getEnded() || System.nanoTime() - startedAt > 1500000000L)) {
                                    var86.start();
                                    run$announce(playingFlag, cbNow, true);
                                 }

                                 val var135: Long = System.nanoTime();
                                 if (var135 - lastReport > 70000000L) {
                                    lastReport = var135;
                                    val var142: Double = (var86.getBufferSize() - var86.available()) / 4.0;
                                    val var145: PcmTrack = pendingTrack.element as PcmTrack;
                                    if (pendingTrack.element as PcmTrack != null && writtenOut - var142 >= pendingMark) {
                                       run$startAudible(audible, cbNow, pendingTrack, var145);
                                    }

                                    if (pendingTrack.element == null) {
                                       val ms: Double = (audible.element as PcmTrack).getBaseMs()
                                          + ((audible.element as PcmTrack).getConsumed() - var142 * var100) * 1000.0 / this.rate;
                                       (cbNow.element as Engine.Callbacks).getOnTime().invoke(RangesKt.coerceAtLeast((long)ms, 0L));
                                    }
                                 }
                              }
                           }
                        }
                     }

                     if (!this.stopped && ended) {
                        if (!var86.isRunning()) {
                           var86.start();
                        }

                        var86.drain();
                        val var166: PcmTrack = pendingTrack.element as PcmTrack;
                        if (pendingTrack.element as PcmTrack != null) {
                           run$startAudible(audible, cbNow, pendingTrack, var166);
                        }

                        run$announce(playingFlag, cbNow, false);
                        (cbNow.element as Engine.Callbacks).getOnTime().invoke((audible.element as PcmTrack).getDurationMs());
                        (cbNow.element as Engine.Callbacks).getOnEnd().invoke();
                     }
                     break label790;
                  } catch (var70: InterruptedException) {
                  } catch (var71: java.lang.Throwable) {
                     if (!this.stopped) {
                        (cbNow.element as Engine.Callbacks).getOnError().invoke(Errors.friendly$default(Errors.INSTANCE, var71, null, 2, null));
                     }
                     break label791;
                  }
               } catch (var72: java.lang.Throwable) {
                  val var170: PcmTrack = fadeTrack.element as PcmTrack;
                  if (fadeTrack.element as PcmTrack != null) {
                     var170.close();
                  }

                  this.cur.close();
                  this.cleanup();

                  try {
                     var86.stop();
                     var86.flush();
                     var86.close();
                     val var94: Any = Result.constructor-impl(Unit.INSTANCE);
                  } catch (var63: java.lang.Throwable) {
                     val `$this$run_u24lambda_u2410`: Any = Result.constructor-impl(ResultKt.createFailure(var63));
                  }

                  Engine.INSTANCE.setLevel(0.0F);
                  if (timerHeld) {
                     WinTune.INSTANCE.timerEnd();
                  }

                  WinTune.INSTANCE.leaveAudioThread(mm);
               }

               val var150: PcmTrack = fadeTrack.element as PcmTrack;
               if (fadeTrack.element as PcmTrack != null) {
                  var150.close();
               }

               this.cur.close();
               this.cleanup();

               try {
                  var86.stop();
                  var86.flush();
                  var86.close();
                  val var90: Any = Result.constructor-impl(Unit.INSTANCE);
               } catch (var65: java.lang.Throwable) {
                  val var89: Any = Result.constructor-impl(ResultKt.createFailure(var65));
               }

               Engine.INSTANCE.setLevel(0.0F);
               if (timerHeld) {
                  WinTune.INSTANCE.timerEnd();
               }

               WinTune.INSTANCE.leaveAudioThread(mm);
               return;
            }

            val var10000: PcmTrack = fadeTrack.element as PcmTrack;
            if (fadeTrack.element as PcmTrack != null) {
               var10000.close();
            }

            this.cur.close();
            this.cleanup();

            try {
               var86.stop();
               var86.flush();
               var86.close();
               val var88: Any = Result.constructor-impl(Unit.INSTANCE);
            } catch (var64: java.lang.Throwable) {
               val `$this$run_u24lambda_u2410`: Any = Result.constructor-impl(ResultKt.createFailure(var64));
            }

            Engine.INSTANCE.setLevel(0.0F);
            if (timerHeld) {
               WinTune.INSTANCE.timerEnd();
            }

            WinTune.INSTANCE.leaveAudioThread(mm);
            return;
         }

         val var168: PcmTrack = fadeTrack.element as PcmTrack;
         if (fadeTrack.element as PcmTrack != null) {
            var168.close();
         }

         this.cur.close();
         this.cleanup();
         val var87: PcmSession = this;

         try {
            var var92: PcmSession = var87;
            var86.stop();
            var86.flush();
            var86.close();
            var92 = (PcmSession)Result.constructor-impl(Unit.INSTANCE);
         } catch (var66: java.lang.Throwable) {
            val var91: Any = Result.constructor-impl(ResultKt.createFailure(var66));
         }

         Engine.INSTANCE.setLevel(0.0F);
         if (timerHeld) {
            WinTune.INSTANCE.timerEnd();
         }

         WinTune.INSTANCE.leaveAudioThread(mm);
      }
   }

   private fun cleanup() {
      this.finished = true;
      val var10000: PcmTrack = this.nextSlot.getAndSet(null);
      if (var10000 != null) {
         var10000.close();
      }
   }

   @JvmStatic
   fun `run$open`(`this$0`: PcmSession, format: AudioFormat, bufferSeconds: DoubleRef): SourceDataLine {
      var var10000: SourceDataLine;
      label11: {
         if (`this$0`.lineFactory != null) {
            var10000 = `this$0`.lineFactory.invoke(format) as SourceDataLine;
            if (var10000 != null) {
               break label11;
            }
         }

         var10000 = AudioSystem.getSourceDataLine(format);
      }

      var10000.open(format, (int)((double)(`this$0`.rate * 4) * bufferSeconds.element) and -4);
      return var10000;
   }

   @JvmStatic
   fun `run$announce`(playingFlag: BooleanRef, cbNow: ObjectRef<Engine.Callbacks>, p: Boolean) {
      if (p != playingFlag.element) {
         playingFlag.element = p;
         (cbNow.element as Engine.Callbacks).getOnPlaying().invoke(p);
      }
   }

   @JvmStatic
   fun `run$startAudible`(audible: ObjectRef<PcmTrack>, cbNow: ObjectRef<Engine.Callbacks>, pendingTrack: ObjectRef<PcmTrack>, t: PcmTrack) {
      audible.element = t;
      cbNow.element = t.getCb();
      pendingTrack.element = null;
      t.getCb().getOnStart().invoke(t.getDurationMs());
   }

   @JvmStatic
   fun `run$targetFor`(t: PcmTrack): Double {
      return if (Engine.INSTANCE.getNormalizeOn()) LoudnessRule.INSTANCE.linearFor(t.getMeasuredLufs(), Engine.INSTANCE.getTargetLufs()) else 1.0;
   }

   @JvmStatic
   fun `run$finishFade`(fadeTrack: ObjectRef<PcmTrack>, `this$0`: PcmSession) {
      val var10000: PcmTrack = fadeTrack.element as PcmTrack;
      if (fadeTrack.element as PcmTrack != null) {
         val old: PcmTrack = `this$0`.cur;
         `this$0`.cur = var10000;
         fadeTrack.element = null;
         old.close();
         val oldChain: Chain = `this$0`.chain;
         var var10001: Chain = `this$0`.spare;
         if (`this$0`.spare == null) {
            var10001 = `this$0`.chain;
         }

         `this$0`.chain = var10001;
         `this$0`.spare = oldChain;
      }
   }
}
