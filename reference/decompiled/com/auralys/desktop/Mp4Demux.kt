package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.io.File
import java.io.RandomAccessFile
import java.nio.ByteBuffer
import java.util.ArrayList
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.jvm.internal.Ref.IntRef

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nMp4.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Mp4.kt\ncom/auralys/desktop/Mp4Demux\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,327:1\n777#2:328\n873#2,2:329\n296#2:331\n297#2:333\n296#2,2:334\n296#2,2:336\n1#3:332\n*S KotlinDebug\n*F\n+ 1 Mp4.kt\ncom/auralys/desktop/Mp4Demux\n*L\n88#1:328\n88#1:329,2\n88#1:331\n88#1:333\n104#1:334,2\n85#1:336,2\n*E\n"])
public class Mp4Demux private constructor(raf: RandomAccessFile) : AutoCloseable {
   private final val raf: RandomAccessFile
   public final val config: ByteArray
   public final val timescale: Int

   public final var durationMs: Long
      private set

   private final var offsets: LongArray
   private final var sizes: IntArray
   private final var frameDelta: Int
   private final var index: Int

   init {
      this.raf = raf;
      this.offsets = new long[0];
      this.sizes = new int[0];
      this.frameDelta = 1024;
      var pos: Long = 0L;
      var moov: ByteArray = null;
      val fragments: ArrayList = new ArrayList();
      val total: Long = this.raf.length();

      while (pos + 8 <= total) {
         this.raf.seek(pos);
         var m: Long = this.raf.readInt() and 4294967295L;
         val trak: ByteArray = new byte[4];
         this.raf.readFully(trak);
         var mdia: Long = 8L;
         if (m == 1L) {
            m = this.raf.readLong();
            mdia = 16L;
         }

         if (m == 0L) {
            m = total - pos;
         }

         if (m < mdia) {
            break;
         }

         val version: java.lang.String = new java.lang.String(trak, Charsets.ISO_8859_1);
         if (version == "moov" && moov == null) {
            moov = new byte[(int)(m - mdia)];
            this.raf.readFully(moov);
         } else if (version == "moof" && m < 4000000L) {
            val var55: ByteArray = new byte[(int)(m - mdia)];
            this.raf.readFully(var55);
            fragments.add(TuplesKt.to(pos, var55));
         }

         pos += m;
      }

      if (moov == null) {
         throw new IllegalStateException("Bukan file MP4 yang valid".toString());
      } else {
         val var44: ByteBuffer = ByteBuffer.wrap(moov);
         val root: Mp4Demux.Box = new Mp4Demux.Box("moov", -8, var44.capacity());
         val mdhd: java.lang.Iterable = _init_$kids(var44, root.getData(), root.getEnd());
         val `element$iv`: java.util.Collection = new ArrayList();

         for (Object element$iv$iv : $this$filter$iv) {
            if ((entryStart as Mp4Demux.Box).getType() == "trak") {
               `element$iv`.add(entryStart);
            }
         }

         val var56: java.util.Iterator = (`element$iv` as java.util.List).iterator();

         var var10000: Any;
         while (true) {
            if (var56.hasNext()) {
               label288: {
                  var59 = var56.next();
                  var10000 = _init_$find(var44, var59 as Mp4Demux.Box, "mdia");
                  val var71: Mp4Demux.Box;
                  if ((var71 = if (var10000 != null) _init_$find(var44, (Mp4Demux.Box)var10000, "hdlr") else null) != null) {
                     var p: Int = 0;

                     val found: ByteArray;
                     for (found = new byte[4]; p < 4; p++) {
                        found[p] = var44.get(var71.getData() + 8 + p);
                     }

                     if (new java.lang.String(found, Charsets.ISO_8859_1) == "soun") {
                        var106 = true;
                        break label288;
                     }
                  }

                  var106 = false;
               }

               if (!var106) {
                  continue;
               }

               var10000 = (Mp4Demux.Box)var59;
               break;
            }

            var10000 = null;
            break;
         }

         var10000 = var10000;
         if (var10000 == null) {
            throw new IllegalStateException("Tidak ada trek audio".toString());
         } else {
            var10000 = _init_$find(var44, (Mp4Demux.Box)var10000, "mdia");
            if (var10000 == null) {
               throw new IllegalStateException("mdia".toString());
            } else {
               var10000 = _init_$find(var44, (Mp4Demux.Box)var10000, "mdhd");
               if (var10000 == null) {
                  throw new IllegalStateException("mdhd".toString());
               } else {
                  val var53: Int = var44.get(((Mp4Demux.Box)var10000).getData());
                  this.timescale = if (var53 == 1)
                     var44.getInt(((Mp4Demux.Box)var10000).getData() + 20)
                     else
                     var44.getInt(((Mp4Demux.Box)var10000).getData() + 12);
                  this.durationMs = (
                        if (var53 == 1)
                           var44.getLong(((Mp4Demux.Box)var10000).getData() + 24)
                           else
                           var44.getInt(((Mp4Demux.Box)var10000).getData() + 16) and 4294967295L
                     )
                     * 1000
                     / this.timescale;
                  var var10001: Mp4Demux.Box = _init_$find(var44, (Mp4Demux.Box)var10000, "minf");
                  if (var10001 == null) {
                     throw new IllegalStateException("minf".toString());
                  } else {
                     var10000 = _init_$find(var44, var10001, "stbl");
                     if (var10000 == null) {
                        throw new IllegalStateException("stbl".toString());
                     } else {
                        var10000 = _init_$find(var44, (Mp4Demux.Box)var10000, "stsd");
                        if (var10000 == null) {
                           throw new IllegalStateException("stsd".toString());
                        } else {
                           val constSize: java.util.Iterator = _init_$kids(
                                 var44, ((Mp4Demux.Box)var10000).getData() + 8 + 8 + 28, ((Mp4Demux.Box)var10000).getEnd()
                              )
                              .iterator();

                           while (true) {
                              if (constSize.hasNext()) {
                                 val count: Any = constSize.next();
                                 if (!((count as Mp4Demux.Box).getType() == "esds")) {
                                    continue;
                                 }

                                 var10000 = count;
                                 break;
                              }

                              var10000 = null;
                              break;
                           }

                           var10000 = var10000 as Mp4Demux.Box;
                           if (var10000 as Mp4Demux.Box == null) {
                              throw new IllegalStateException("esds".toString());
                           } else {
                              val var72: Mp4Demux.Box = var10000;
                              val var74: IntRef = new IntRef();
                              var74.element = var10000.getData() + 4;
                              var var77: ByteArray = null;

                              while (p.element < esds.getEnd() && found == null) {
                                 val var79: Int = var44.get(var74.element++) and 255;
                                 val var82: Int = _init_$descSize(var44, var74);
                                 switch (tag) {
                                    case 3:
                                       var74.element += 2;
                                       val var88: Int = var44.get(var74.element++);
                                       if ((var88 and 128) != 0) {
                                          var74.element += 2;
                                       }

                                       if ((var88 and 64) != 0) {
                                          var74.element = var74.element + 1 + (var44.get(var74.element) and 255);
                                       }

                                       if ((var88 and 32) != 0) {
                                          var74.element += 2;
                                       }
                                       break;
                                    case 4:
                                       var74.element += 13;
                                       break;
                                    case 5:
                                       var var87: Int = 0;

                                       val var90: ByteArray;
                                       for (var90 = new byte[len]; var87 < len; var87++) {
                                          var90[var87] = var44.get(var74.element + var87);
                                       }

                                       var77 = var90;
                                       var74.element += var82;
                                       break;
                                    default:
                                       var74.element += var82;
                                 }
                              }

                              if (var77 == null) {
                                 throw new IllegalStateException("Konfigurasi AAC tidak ditemukan".toString());
                              } else {
                                 this.config = var77;
                                 var10000 = _init_$find(var44, (Mp4Demux.Box)var10000, "stsz");
                                 if (var10000 == null) {
                                    throw new IllegalStateException("stsz".toString());
                                 } else {
                                    val var80: Mp4Demux.Box = var10000;
                                    val var83: Int = var44.getInt(var10000.getData() + 4);
                                    val var85: Int = var44.getInt(var10000.getData() + 8);
                                    val var89: Boolean = var85 == 0 && !fragments.isEmpty();
                                    if (var89) {
                                       this.readFragments(fragments);
                                    }

                                    var var115: Mp4Demux = this;
                                    val var120: IntArray;
                                    if (var89) {
                                       var120 = this.sizes;
                                    } else {
                                       var var92: Int = 0;

                                       val stscCount: IntArray;
                                       for (stscCount = new int[count]; var92 < count; var92++) {
                                          stscCount[var92] = if (var83 != 0) var83 else var44.getInt(var80.getData() + 12 + var92 * 4);
                                       }

                                       var115 = this;
                                       var120 = stscCount;
                                    }

                                    var115.sizes = var120;
                                    var10000 = _init_$find(var44, (Mp4Demux.Box)var10000, "stsc");
                                    if (var10000 == null) {
                                       throw new IllegalStateException("stsc".toString());
                                    } else {
                                       val var93: Mp4Demux.Box = var10000;
                                       val var94: Int = if (var89) 0 else var44.getInt(var10000.getData() + 4);
                                       var perChunk: Int = 0;

                                       val co: IntArray;
                                       for (co = new int[stscCount]; perChunk < stscCount; perChunk++) {
                                          co[perChunk] = var44.getInt(var93.getData() + 8 + perChunk * 12);
                                       }

                                       val firstChunk: IntArray = co;
                                       var var97: Int = 0;

                                       val co64: IntArray;
                                       for (co64 = new int[stscCount]; var97 < stscCount; var97++) {
                                          co64[var97] = var44.getInt(var93.getData() + 12 + var97 * 12);
                                       }

                                       val var96: IntArray = co64;
                                       val var98: Mp4Demux.Box = _init_$find(var44, (Mp4Demux.Box)var10000, "stco");
                                       val var99: Mp4Demux.Box = if (var98 == null) _init_$find(var44, (Mp4Demux.Box)var10000, "co64") else null;
                                       val var117: Int;
                                       if (var89) {
                                          var117 = 0;
                                       } else {
                                          var10001 = var98;
                                          if (var98 == null) {
                                             var10001 = var99;
                                             if (var99 == null) {
                                                throw new IllegalStateException("stco".toString());
                                             }
                                          }

                                          var117 = var44.getInt(var10001.getData() + 4);
                                       }

                                       val chunks: Int = var117;
                                       if (!var89) {
                                          this.offsets = new long[var85];
                                       }

                                       var sample: Int = 0;

                                       for (int c = 0; c < chunks; c++) {
                                          var n: Int = var96[0];

                                          for (int k = 0; k < stscCount; k++) {
                                             if (firstChunk[it] <= c + 1) {
                                                n = var96[it];
                                             }
                                          }

                                          var var103: Long = _init_$chunkOffset(var98, var44, var99, c);

                                          for (int var38 = 0; var38 < n; var38++) {
                                             if (sample < var85) {
                                                this.offsets[sample] = var103;
                                                var103 += this.sizes[sample];
                                                sample++;
                                             }
                                          }
                                       }

                                       var10000 = _init_$find(var44, (Mp4Demux.Box)var10000, "stts");
                                       if (var10000 != null) {
                                          if (var44.getInt(var10000.getData() + 4) > 0) {
                                             this.frameDelta = RangesKt.coerceAtLeast(var44.getInt(var10000.getData() + 12), 1);
                                          }
                                       }

                                       if (var89) {
                                          this.durationMs = (long)this.offsets.length * this.frameDelta * 1000 / this.timescale;
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private fun readFragments(fragments: List<Pair<Long, ByteArray>>) {
      val offs: ArrayList = new ArrayList();
      val szs: ArrayList = new ArrayList();

      for (Pair var5 : fragments) {
         val moofPos: Long = (var5.component1() as java.lang.Number).longValue();
         val body: ByteArray = var5.component2() as ByteArray;
         val b: ByteBuffer = ByteBuffer.wrap(body);
         var p: Int = 0;

         while (p + 8 <= body.length) {
            val size: Int = b.getInt(p);
            if (size < 8) {
               break;
            }

            var defaultSize: Int = 0;

            val base: ByteArray;
            for (base = new byte[4]; defaultSize < 4; defaultSize++) {
               base[defaultSize] = b.get(p + 4 + defaultSize);
            }

            if (new java.lang.String(base, Charsets.ISO_8859_1) == "traf") {
               defaultSize = 0;
               var var32: Long = moofPos;
               var q: Int = p + 8;
               val end: Int = p + size;

               while (q + 8 <= end) {
                  val cs: Int = b.getInt(q);
                  if (cs < 8) {
                     break;
                  }

                  var flags: Int = 0;

                  val count: ByteArray;
                  for (count = new byte[4]; flags < 4; flags++) {
                     count[flags] = b.get(q + 4 + flags);
                  }

                  val ct: java.lang.String = new java.lang.String(count, Charsets.ISO_8859_1);
                  if (ct == "tfhd") {
                     flags = b.getInt(q + 8) and 16777215;
                     var var38: Int = q + 16;
                     if ((flags and 1) != 0) {
                        var32 = b.getLong(var38);
                        var38 += 8;
                     }

                     if ((flags and 2) != 0) {
                        var38 += 4;
                     }

                     if ((flags and 8) != 0) {
                        var38 += 4;
                     }

                     if ((flags and 16) != 0) {
                        defaultSize = b.getInt(var38);
                     }
                  } else if (ct == "trun") {
                     flags = b.getInt(q + 8) and 16777215;
                     val var37: Int = b.getInt(q + 12);
                     var var39: Int = q + 16;
                     var dataOffset: Int = 0;
                     if ((flags and 1) != 0) {
                        dataOffset = b.getInt(var39);
                        var39 += 4;
                     }

                     if ((flags and 4) != 0) {
                        var39 += 4;
                     }

                     var var40: Long = var32 + dataOffset;

                     for (int var23 = 0; var23 < count; var23++) {
                        if ((flags and 256) != 0) {
                           var39 += 4;
                        }

                        var sz: Int = defaultSize;
                        if ((flags and 512) != 0) {
                           sz = b.getInt(var39);
                           var39 += 4;
                        }

                        if ((flags and 1024) != 0) {
                           var39 += 4;
                        }

                        if ((flags and 2048) != 0) {
                           var39 += 4;
                        }

                        offs.add(var40);
                        szs.add(sz);
                        var40 += sz;
                     }
                  }

                  q += cs;
               }
            }

            p += size;
         }
      }

      this.offsets = CollectionsKt.toLongArray(offs);
      this.sizes = CollectionsKt.toIntArray(szs);
   }

   public fun readFrame(): ByteArray? {
      if (this.index >= this.sizes.length) {
         return null;
      } else {
         this.raf.seek(this.offsets[this.index]);
         val frame: ByteArray = new byte[this.sizes[this.index]];
         this.raf.readFully(frame);
         val var2: Int = this.index++;
         return frame;
      }
   }

   public fun seek(ms: Long): Long {
      this.index = RangesKt.coerceIn((int)(ms * (long)this.timescale / (long)1000 / (long)this.frameDelta), 0, RangesKt.coerceAtLeast(this.sizes.length - 1, 0));
      return (long)this.index * this.frameDelta * 1000 / this.timescale;
   }

   public fun rewind(frames: Int): Int {
      val back: Int = Math.min(frames, this.index);
      this.index -= back;
      return back;
   }

   public override fun close() {
      val var1: Mp4Demux = this;

      try {
         var1.raf.close();
         val var6: Any = Result.constructor-impl(Unit.INSTANCE);
      } catch (var4: java.lang.Throwable) {
         val `$this$close_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var4));
      }
   }

   @JvmStatic
   fun `_init_$kids`(m: ByteBuffer, start: Int, end: Int): MutableList<Mp4Demux.Box> {
      val out: ArrayList = new ArrayList();
      var p: Int = start;

      while (p + 8 <= end) {
         val size: Long = m.getInt(p) and 4294967295L;
         var len: Int = 0;

         val var9: ByteArray;
         for (var9 = new byte[4]; len < 4; len++) {
            var9[len] = m.get(p + 4 + len);
         }

         val type: java.lang.String = new java.lang.String(var9, Charsets.ISO_8859_1);
         val var12: Long = if (size == 0L) end - p else size;
         if ((if (size == 0L) end - p else size) < 8L || p + (if (size == 0L) end - p else size) > end) {
            break;
         }

         out.add(new Mp4Demux.Box(type, p, (int)((long)p + var12)));
         p += (int)var12;
      }

      return out;
   }

   @JvmStatic
   fun `_init_$find`(m: ByteBuffer, parent: Mp4Demux.Box, type: java.lang.String): Mp4Demux.Box {
      val var5: java.util.Iterator = _init_$kids(m, parent.getData(), parent.getEnd()).iterator();

      var var10000: Any;
      while (true) {
         if (var5.hasNext()) {
            val `element$iv`: Any = var5.next();
            if (!((`element$iv` as Mp4Demux.Box).getType() == type)) {
               continue;
            }

            var10000 = `element$iv`;
            break;
         }

         var10000 = null;
         break;
      }

      return var10000 as Mp4Demux.Box;
   }

   @JvmStatic
   fun `_init_$descSize`(m: ByteBuffer, p: IntRef): Int {
      var size: Int = 0;
      val var3: Byte = 4;

      for (int var4 = 0; var4 < var3; var4++) {
         val b: Int = m.get(p.element++) and 255;
         size = size shl 7 or b and 127;
         if ((b and 128) == 0) {
            return size;
         }
      }

      return size;
   }

   @JvmStatic
   fun `_init_$chunkOffset`(co: Mp4Demux.Box, m: ByteBuffer, co64: Mp4Demux.Box, i: Int): Long {
      val var10000: Long;
      if (co != null) {
         var10000 = m.getInt(co.getData() + 8 + i * 4) and 4294967295L;
      } else {
         var10000 = m.getLong(co64.getData() + 8 + i * 8);
      }

      return var10000;
   }

   private class Box(type: String, start: Int, end: Int) {
      public final val type: String
      public final val start: Int
      public final val end: Int

      public final val data: Int
         public final get() {
            return this.start + 8;
         }


      init {
         this.type = type;
         this.start = start;
         this.end = end;
      }
   }

   @SourceDebugExtension(["SMAP\nMp4.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Mp4.kt\ncom/auralys/desktop/Mp4Demux$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,327:1\n1#2:328\n*E\n"])
   public companion object {
      public fun open(file: File): Mp4Demux {
         val handle: RandomAccessFile = new RandomAccessFile(file, "r");

         try {
            return new Mp4Demux(handle, null);
         } catch (var8: java.lang.Throwable) {
            try {
               handle.close();
               val var9: Any = Result.constructor-impl(Unit.INSTANCE);
            } catch (var7: java.lang.Throwable) {
               val `$this$open_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var7));
            }

            throw var8;
         }
      }
   }
}
