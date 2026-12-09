package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.auralys.desktop.Engine.Callbacks

@StabilityInferred(parameters = 0)
internal class PcmTrack(source: PcmSource, cb: Callbacks, measuredLufs: Double?, trimHead: Boolean, depth: Int) {
   public final val source: PcmSource
   public final val cb: Callbacks
   public final val measuredLufs: Double?
   public final val rate: Int
   public final val durationMs: Long
   public final val feeder: BlockFeeder
   public final val gain: TrackGain

   public final var target: Double
      internal set

   public final var accept: () -> Boolean
      internal set

   public final var closed: Boolean
      internal set

   public final var started: Boolean
      private set

   public final var finished: Boolean
      internal set

   private final var drained: Boolean
   private final var cl: FloatArray
   private final var cr: FloatArray
   private final var cLen: Int
   private final var pos: Double
   private final var leadApplied: Boolean

   public final var baseMs: Double
      internal set

   public final var consumed: Double
      internal set

   init {
      this.source = source;
      this.cb = cb;
      this.measuredLufs = measuredLufs;
      this.rate = this.source.getSampleRate();
      this.durationMs = this.source.getDurationMs();
      this.feeder = new BlockFeeder(this.source, depth, trimHead);
      this.gain = new TrackGain(this.rate, 0.0, 2, null);
      this.target = 1.0;
      this.accept = PcmTrack::accept$lambda$0;
      this.cl = new float[3];
      this.cr = new float[3];
      this.cLen = 3;
      this.pos = 3.0;
   }

   public fun start() {
      if (!this.started) {
         this.started = true;
         this.feeder.start();
      }
   }

   public fun close() {
      this.closed = true;
      if (this.started) {
         this.feeder.shutdown();
      }

      this.source.close();
   }

   public fun plannedEndFrame(): Long {
      return Math.min(this.feeder.getEndAtFrame(), this.durationMs * (long)this.rate / (long)1000);
   }

   public fun takenFrames(): Double {
      return this.baseMs * this.rate / 1000.0 + this.consumed;
   }

   public fun seekTo(ms: Long) {
      this.baseMs = this.feeder.seek(ms);
      this.consumed = 0.0;
      this.cl = new float[3];
      this.cr = new float[3];
      this.cLen = 3;
      this.pos = 3.0;
      this.leadApplied = true;
      this.finished = false;
      this.drained = false;
   }

   public fun continueFrom(old: PcmTrack) {
      this.cl = old.cl;
      this.cr = old.cr;
      this.cLen = old.cLen;
      this.pos = old.pos;
   }

   public fun read(outL: FloatArray, outR: FloatArray, from: Int, want: Int, speed: Double, s: PcmSession): Int {
      if (this.finished) {
         return 0;
      } else {
         var n: Int = 0;
         var p: Double = this.pos;
         var l: FloatArray = this.cl;
         var r: FloatArray = this.cr;
         var len: Int = this.cLen;

         while (n < want) {
            val i0: Int = (int)p;
            val t: Float = (float)(p - (int)p);
            if (i0 > len - 3) {
               if (s.stoppedNow$AuralysDesktop_app() || s.seekPending$AuralysDesktop_app()) {
                  break;
               }

               if (!this.drained) {
                  this.pos = p;
                  if (this.refill(s)) {
                     p = this.pos;
                     l = this.cl;
                     r = this.cr;
                     len = this.cLen;
                     continue;
                  }

                  this.drained = true;
               }

               if (t != 0.0F || i0 >= len) {
                  this.finished = true;
                  break;
               }

               outL[from + n] = l[i0];
               outR[from + n] = r[i0];
               n++;
               p += speed;
            } else {
               val k: Int = from + n;
               outL[from + n] = if (t == 0.0F) l[i0] else PcmEngineKt.access$cubic(l[i0 - 1], l[i0], l[i0 + 1], l[i0 + 2], t);
               outR[k] = if (t == 0.0F) r[i0] else PcmEngineKt.access$cubic(r[i0 - 1], r[i0], r[i0 + 1], r[i0 + 2], t);
               n++;
               p += speed;
            }
         }

         this.pos = p;
         this.consumed += n * speed;
         return n;
      }
   }

   private fun refill(s: PcmSession): Boolean {
      var b: PcmBlock = null;
      val spins: Int = 0;

      while (b == null) {
         if (s.stoppedNow$AuralysDesktop_app()) {
            return false;
         }

         if (s.seekPending$AuralysDesktop_app()) {
            return true;
         }

         b = this.feeder.poll(20L);
         if (b == null && this.feeder.isDrained()) {
            return false;
         }

         if (b == null) {
            if (++spins > 400) {
               return false;
            }
         }
      }

      if (!this.leadApplied) {
         this.leadApplied = true;
         this.baseMs = this.baseMs + this.feeder.getLeadMs();
      }

      val nl: FloatArray = new float[3 + b.getFrames()];
      val nr: FloatArray = new float[3 + b.getFrames()];
      nl[0] = this.cl[this.cLen - 3];
      nl[1] = this.cl[this.cLen - 2];
      nl[2] = this.cl[this.cLen - 1];
      nr[0] = this.cr[this.cLen - 3];
      nr[1] = this.cr[this.cLen - 2];
      nr[2] = this.cr[this.cLen - 1];
      System.arraycopy(b.getLeft(), 0, nl, 3, b.getFrames());
      System.arraycopy(b.getRight(), 0, nr, 3, b.getFrames());
      this.pos = this.pos - (this.cLen - 3);
      this.cl = nl;
      this.cr = nr;
      this.cLen = nl.length;
      return true;
   }

   @JvmStatic
   fun `accept$lambda$0`(): Boolean {
      return true;
   }
}
