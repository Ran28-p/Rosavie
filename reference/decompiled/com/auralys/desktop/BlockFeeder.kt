package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.sun.jna.Pointer
import java.util.concurrent.ArrayBlockingQueue
import java.util.concurrent.TimeUnit

@StabilityInferred(parameters = 0)
internal class BlockFeeder(source: PcmSource, depth: Int, trimHead: Boolean) : Thread("auralys-decode") {
   private final val source: PcmSource
   private final val queue: ArrayBlockingQueue<PcmBlock>
   private final val lock: Object
   private final val rate: Int
   private final var generation: Int
   private final var stopped: Boolean

   public final var ended: Boolean
      private set

   public final var leadMs: Long
      private set

   public final var endAtFrame: Long
      internal set

   private final var headDone: Boolean
   private final var leadFrames: Long
   private final var posFrames: Long

   public final val isDrained: Boolean
      public final get() {
         return this.ended && this.queue.isEmpty();
      }


   init {
      this.source = source;
      this.queue = new ArrayBlockingQueue<>(depth);
      this.lock = new Object();
      this.rate = this.source.getSampleRate();
      this.endAtFrame = java.lang.Long.MAX_VALUE;
      this.headDone = !trimHead;
      this.setDaemon(true);
      this.setPriority(10);
   }

   public fun poll(waitMs: Long): PcmBlock? {
      return this.queue.poll(waitMs, TimeUnit.MILLISECONDS);
   }

   public fun queued(): Int {
      return this.queue.size();
   }

   public fun seek(ms: Long): Long {
      synchronized (this.lock) {
         val var6: Int = this.generation++;
         this.queue.clear();
         this.ended = false;
         this.headDone = true;
         val reached: Long = this.source.seek(ms);
         this.posFrames = reached * this.rate / 1000;
         return reached;
      }
   }

   public fun shutdown() {
      this.stopped = true;
      this.interrupt();
   }

   private fun readOne(): PcmBlock? {
      var end: PcmBlock;
      try {
         end = this.source.next();
      } catch (var11: Exception) {
         end = null;
      }

      var b: PcmBlock = end;
      if (!this.headDone) {
         val var12: Long = (long)this.rate * 2500 / 1000;
         val whole: Int = this.rate * 10 / 1000;

         while (b != null) {
            val out: Int = Silence.firstLoud$default(Silence.INSTANCE, b, 0, 2, null);
            val room: Long = var12 - this.leadFrames;
            if (out == 0 || var12 - this.leadFrames <= 0L) {
               break;
            }

            if (out >= 0 || b.getFrames() > room) {
               val var16: Long = if (out >= 0) RangesKt.coerceIn((long)(out - whole), 0L, room) else room;
               if (var16 > 0L) {
                  this.leadFrames += var16;
                  this.posFrames += var16;
                  b = PcmEngineKt.access$dropFirst(b, (int)var16);
               }
               break;
            }

            this.leadFrames = this.leadFrames + b.getFrames();
            this.posFrames = this.posFrames + b.getFrames();

            var cut: PcmBlock;
            try {
               cut = this.source.next();
            } catch (var10: Exception) {
               cut = null;
            }

            b = cut;
         }

         this.headDone = true;
         this.leadMs = this.leadFrames * 1000 / this.rate;
      }

      if (b == null) {
         return null;
      } else {
         val var13: Long = this.endAtFrame;
         if (this.posFrames >= this.endAtFrame) {
            return null;
         } else {
            val var14: Int = b.getFrames();
            val var15: PcmBlock = if (this.posFrames + var14 > var13) PcmEngineKt.access$takeFirst(b, (int)(var13 - this.posFrames)) else b;
            this.posFrames += var14;
            return var15;
         }
      }
   }

   public override fun run() {
      label119: {
         val mm: Pointer = WinTune.INSTANCE.enterAudioThread("Audio");

         label120: {
            try {
               try {
                  while (true) {
                     if (this.stopped) {
                        break label120;
                     }

                     var block: Any = null;
                     val var18: Int;
                     synchronized (this.lock) {
                        var18 = this.generation;
                        if (!this.ended) {
                           var var8: PcmBlock;
                           try {
                              var8 = this.readOne();
                           } catch (var10: Exception) {
                              var8 = null;
                           }

                           block = var8;
                        }
                     }

                     val b: PcmBlock = (PcmBlock)block;
                     if (block == null) {
                        if (!this.ended) {
                           this.ended = true;
                        }

                        Thread.sleep(15L);
                     } else {
                        while (!this.stopped && var18 == this.generation && !this.queue.offer(b, 20L, TimeUnit.MILLISECONDS)) {
                        }
                     }
                  }
               } catch (var12: InterruptedException) {
               }
            } catch (var13: java.lang.Throwable) {
               WinTune.INSTANCE.leaveAudioThread(mm);
            }

            WinTune.INSTANCE.leaveAudioThread(mm);
            return;
         }

         WinTune.INSTANCE.leaveAudioThread(mm);
      }
   }
}
