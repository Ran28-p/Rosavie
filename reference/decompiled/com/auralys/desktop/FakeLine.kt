package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.io.ByteArrayOutputStream
import javax.sound.sampled.AudioFormat
import javax.sound.sampled.Control
import javax.sound.sampled.LineListener
import javax.sound.sampled.SourceDataLine
import javax.sound.sampled.Control.Type
import javax.sound.sampled.Line.Info

@StabilityInferred(parameters = 0)
internal class FakeLine(speedFactor: Double = 20.0) : SourceDataLine {
   private final val speedFactor: Double
   private final val captured: ByteArrayOutputStream
   private final var fmt: AudioFormat?
   private final var bufBytes: Int
   private final var running: Boolean
   private final var queuedFrames: Double
   private final var lastNs: Long
   private final var open: Boolean

   init {
      this.speedFactor = speedFactor;
      this.captured = new ByteArrayOutputStream();
      this.lastNs = System.nanoTime();
   }

   @Synchronized
   private fun tick() {
      val now: Long = System.nanoTime();
      if (this.running) {
         this.queuedFrames = RangesKt.coerceAtLeast(this.queuedFrames - (double)(now - this.lastNs) / 1.0E9 * (double)'걄' * this.speedFactor, 0.0);
      }

      this.lastNs = now;
   }

   @Synchronized
   public fun bytes(): ByteArray {
      val var10000: ByteArray = this.captured.toByteArray();
      return var10000;
   }

   public override fun open(format: AudioFormat, bufferSize: Int) {
      this.fmt = format;
      this.bufBytes = bufferSize;
      this.open = true;
   }

   public override fun open(format: AudioFormat) {
      this.open(format, 16384);
   }

   public override fun open() {
      this.open(new AudioFormat(44100.0F, 16, 2, true, false), 16384);
   }

   public override fun write(b: ByteArray, off: Int, len: Int): Int {
      var done: Int = 0;
      val deadline: Long = System.nanoTime() + 10000000000L;

      while (done < len) {
         val var14: Int;
         synchronized (this) {
            this.tick();
            var14 = this.bufBytes - (int)(this.queuedFrames * 4);
         }

         if (var14 < 4) {
            if (!this.running) {
               return done;
            }

            if (System.nanoTime() > deadline) {
               return done;
            }

            Thread.sleep(1L);
         } else {
            val n: Int = Math.min(var14 and -4, len - done) and -4;
            synchronized (this) {
               this.captured.write(b, off + done, n);
               this.queuedFrames += n / 4.0;
            }

            done += n;
         }
      }

      return done;
   }

   @Synchronized
   public override fun drain() {
      this.queuedFrames = 0.0;
   }

   @Synchronized
   public override fun flush() {
      this.queuedFrames = 0.0;
   }

   @Synchronized
   public override fun start() {
      this.tick();
      this.running = true;
   }

   @Synchronized
   public override fun stop() {
      this.tick();
      this.running = false;
   }

   public override fun isRunning(): Boolean {
      return this.running;
   }

   public override fun isActive(): Boolean {
      return this.running;
   }

   public override fun getFormat(): AudioFormat? {
      return this.fmt;
   }

   public override fun getBufferSize(): Int {
      return this.bufBytes;
   }

   @Synchronized
   public override fun available(): Int {
      this.tick();
      return this.bufBytes - (int)(this.queuedFrames * 4);
   }

   public override fun getFramePosition(): Int {
      return 0;
   }

   public override fun getLongFramePosition(): Long {
      return 0L;
   }

   public override fun getMicrosecondPosition(): Long {
      return 0L;
   }

   public override fun getLevel(): Float {
      return -1.0F;
   }

   public override fun getLineInfo(): Info? {
      return null;
   }

   public override fun close() {
      this.open = false;
   }

   public override fun isOpen(): Boolean {
      return this.open;
   }

   public override fun getControls(): Array<Control> {
      return new Control[0];
   }

   public override fun isControlSupported(control: Type?): Boolean {
      return false;
   }

   public override fun getControl(control: Type?): Control {
      throw new IllegalArgumentException("no controls");
   }

   public override fun addLineListener(listener: LineListener?) {
   }

   public override fun removeLineListener(listener: LineListener?) {
   }

   fun FakeLine() {
      this(0.0, 1, null);
   }
}
