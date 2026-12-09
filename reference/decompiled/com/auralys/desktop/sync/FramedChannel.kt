package com.auralys.desktop.sync

import androidx.compose.runtime.internal.StabilityInferred
import java.io.BufferedInputStream
import java.io.BufferedOutputStream
import java.io.EOFException
import java.io.IOException
import java.io.PushbackInputStream
import java.net.Socket
import java.net.SocketTimeoutException
import java.nio.ByteBuffer
import javax.crypto.spec.SecretKeySpec
import kotlin.enums.EnumEntries

@StabilityInferred(parameters = 0)
public class FramedChannel(socket: Socket, key: SecretKeySpec, sendDir: Int) {
   private final val socket: Socket
   private final val key: SecretKeySpec
   private final val sendDir: Int
   private final val recvDir: Int
   private final val input: PushbackInputStream
   private final val output: BufferedOutputStream
   private final var sent: Long
   private final var received: Long

   public final var onFrameSent: ((ByteArray) -> Unit)?
      internal set

   init {
      this.socket = socket;
      this.key = key;
      this.sendDir = sendDir;
      this.recvDir = if (this.sendDir == 2) 1 else 2;
      this.input = new PushbackInputStream(new BufferedInputStream(this.socket.getInputStream(), 65536), 1);
      this.output = new BufferedOutputStream(this.socket.getOutputStream(), 65536);
   }

   public fun send(text: String) {
      val frame: ByteArray = SyncWire.INSTANCE.seal(this.key, this.sendDir, this.sent, text);
      val var3: Int = this.sent++;
      this.writeFrame(frame);
   }

   public fun writeFrame(frame: ByteArray) {
      if (this.onFrameSent != null) {
         this.onFrameSent.invoke(frame);
      }

      this.output.write(ByteBuffer.allocate(4).putInt(frame.length).array());
      this.output.write(frame);
      this.output.flush();
   }

   public fun receive(timeoutMs: Int): String {
      this.socket.setSoTimeout(timeoutMs);
      val head: ByteArray = new byte[4];
      this.readFully(head, true);
      val length: Int = ByteBuffer.wrap(head).getInt();
      if (length >= 28 && length <= 67108864) {
         val frame: ByteArray = new byte[length];
         this.readFully(frame, false);
         val text: java.lang.String = SyncWire.INSTANCE.open(this.key, this.recvDir, this.received, frame);
         val var6: Int = this.received++;
         return text;
      } else {
         throw new SyncAuthException("bad length");
      }
   }

   private fun readFully(buf: ByteArray, allowEofAtStart: Boolean) {
      var off: Int = 0;

      while (off < buf.length) {
         val n: Int = this.input.read(buf, off, buf.length - off);
         if (n < 0) {
            if (off == 0 && allowEofAtStart) {
               throw new SyncClosedException();
            }

            throw new EOFException();
         }

         off += n;
      }
   }

   public fun peek(timeoutMs: Int): com.auralys.desktop.sync.FramedChannel.Peek {
      this.socket.setSoTimeout(timeoutMs);

      var b: FramedChannel.Peek;
      try {
         val var6: Int = this.input.read();
         val var10000: FramedChannel.Peek;
         if (var6 < 0) {
            var10000 = FramedChannel.Peek.CLOSED;
         } else {
            this.input.unread(var6);
            var10000 = FramedChannel.Peek.DATA;
         }

         b = var10000;
      } catch (var4: SocketTimeoutException) {
         b = FramedChannel.Peek.IDLE;
      } catch (var5: IOException) {
         b = FramedChannel.Peek.CLOSED;
      }

      return b;
   }

   public enum class Peek {
      IDLE,
      CLOSED,
      DATA
      @JvmStatic
      fun getEntries(): EnumEntries<FramedChannel.Peek> {
         return $ENTRIES;
      }
   }
}
