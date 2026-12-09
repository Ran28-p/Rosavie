package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.io.File
import java.util.Arrays
import kotlin.jvm.internal.SourceDebugExtension
import net.sourceforge.jaad.aac.Decoder
import net.sourceforge.jaad.aac.SampleBuffer

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nMp4.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Mp4.kt\ncom/auralys/desktop/Mp4Source\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,327:1\n1#2:328\n*E\n"])
public class Mp4Source(file: File) : PcmSource {
   private final val demux: Mp4Demux
   private final val decoder: Decoder
   private final val buffer: SampleBuffer
   public open val durationMs: Long
   public open val sampleRate: Int
   private final var first: PcmBlock?
   private final var debugCount: Int

   public final var skippedFrames: Int
      private set

   public final val configHex: String
      public final get() {
         return ArraysKt.joinToString$default(this.demux.getConfig(), "", null, null, 0, null, Mp4Source::_get_configHex_$lambda$0, 30, null);
      }


   init {
      this.demux = Mp4Demux.Companion.open(file);
      val var7: Mp4Source = this;

      var firstBlock: Decoder;
      var var10000: Mp4Source;
      try {
         var10000 = var7;
         firstBlock = new Decoder(this.demux.getConfig());
      } catch (var10: java.lang.Throwable) {
         this.demux.close();
         throw var10;
      }

      var10000.decoder = firstBlock;
      val var12: SampleBuffer = new SampleBuffer();
      var12.setBigEndian(false);
      this.buffer = var12;
      this.durationMs = this.demux.getDurationMs();

      var `$this$buffer_u24lambda_u240`: PcmBlock;
      try {
         val var14: PcmBlock = this.decodeNext();
         if (var14 == null) {
            throw new IllegalStateException("File audio kosong".toString());
         }

         `$this$buffer_u24lambda_u240` = var14;
      } catch (var11: java.lang.Throwable) {
         this.demux.close();
         throw var11;
      }

      this.first = `$this$buffer_u24lambda_u240`;
      val var13: Int = this.buffer.getSampleRate();
      val var9: Boolean = var13.intValue() > 0;
      this.sampleRate = if ((if (var9) var13 else null) != null) if (var9) var13 else null else '걄';
   }

   private fun decodeNext(): PcmBlock? {
      while (true) {
         val var10000: ByteArray = this.demux.readFrame();
         if (var10000 == null) {
            return null;
         }

         val frame: ByteArray = var10000;

         try {
            this.decoder.decodeFrame(frame, this.buffer);
         } catch (var11: Exception) {
            val channels: Int = this.skippedFrames++;
            if (this.debugCount++ < 3) {
               System.out
                  .println(
                     "decode error: $var11 (frame ${var10000.length} bytes, config ${ArraysKt.joinToString$default(
                        this.demux.getConfig(), null, null, null, 0, null, Mp4Source::decodeNext$lambda$0, 31, null
                     )})"
                  );
            }
            continue;
         }

         val bytes: ByteArray = this.buffer.getData();
         val var13: Int = RangesKt.coerceAtLeast(this.buffer.getChannels(), 1);
         val frames: Int = bytes.length / (2 * var13);
         if (bytes.length / (2 * var13) > 0) {
            val l: FloatArray = new float[frames];
            val r: FloatArray = new float[frames];
            var p: Int = 0;

            for (int i = 0; i < frames; i++) {
               val left: Float = (short)(bytes[p] and 255 or bytes[p + 1] shl 8) / 32768.0F;
               var right: Float = (short)(bytes[p] and 255 or bytes[p + 1] shl 8) / 32768.0F;
               if (var13 >= 2) {
                  right = (short)(bytes[p + 2] and 255 or bytes[p + 3] shl 8) / 32768.0F;
               }

               l[i] = left;
               r[i] = right;
               p += 2 * var13;
            }

            return new PcmBlock(frames, l, r);
         }
      }
   }

   public override fun next(): PcmBlock? {
      if (this.first != null) {
         val it: PcmBlock = this.first;
         this.first = null;
         return it;
      } else {
         return this.decodeNext();
      }
   }

   public override fun seek(ms: Long): Long {
      this.first = null;
      val reached: Long = this.demux.seek(ms);
      val var5: Int = this.demux.rewind(2);

      for (int var6 = 0; var6 < var5; var6++) {
         this.decodeNext();
      }

      return reached;
   }

   public override fun close() {
      this.demux.close();
   }

   @JvmStatic
   fun `_get_configHex_$lambda$0`(it: Byte): java.lang.CharSequence {
      val var2: Array<Any> = new Object[]{it};
      val var10000: java.lang.String = java.lang.String.format("%02x", Arrays.copyOf(var2, var2.length));
      return var10000;
   }

   @JvmStatic
   fun `decodeNext$lambda$0`(it: Byte): java.lang.CharSequence {
      val var2: Array<Any> = new Object[]{it};
      val var10000: java.lang.String = java.lang.String.format("%02x", Arrays.copyOf(var2, var2.length));
      return var10000;
   }
}
