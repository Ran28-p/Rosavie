package com.auralys.desktop.poster

import androidx.compose.runtime.IntState
import androidx.compose.runtime.SnapshotIntStateKt
import androidx.compose.runtime.internal.StabilityInferred
import java.util.Arrays
import java.util.HashMap
import java.util.Map.Entry
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nPosterModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PosterModel.kt\ncom/auralys/desktop/poster/PosterPhoto\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n*L\n1#1,547:1\n78#2:548\n111#2,2:549\n*S KotlinDebug\n*F\n+ 1 PosterModel.kt\ncom/auralys/desktop/poster/PosterPhoto\n*L\n142#1:548\n142#1:549,2\n*E\n"])
public class PosterPhoto(photo: Photo, alpha: ByteArray) {
   public final val photo: Photo

   public final val w: Int
      public final get() {
         return this.photo.getW();
      }


   public final val h: Int
      public final get() {
         return this.photo.getH();
      }


   public final val alpha: ByteArray
   private final val original: ByteArray

   public final var version: Int
      public final get() {
         return (this.version$delegate as IntState).getIntValue();
      }

      public final set(<set-?>) {
         this.version$delegate.setIntValue(var1);
      }


   private final val undoStack: ArrayDeque<com.auralys.desktop.poster.PosterPhoto.Stroke>
   private final var current: com.auralys.desktop.poster.PosterPhoto.Stroke?

   public final val canUndo: Boolean
      public final get() {
         return !(this.undoStack as java.util.Collection).isEmpty();
      }


   private final val dirtyLog: ArrayDeque<com.auralys.desktop.poster.PosterPhoto.Dirty>

   init {
      this.photo = photo;
      this.alpha = alpha;
      val var10001: ByteArray = Arrays.copyOf(alpha, alpha.length);
      this.original = var10001;
      this.version$delegate = SnapshotIntStateKt.mutableIntStateOf(0);
      this.undoStack = new ArrayDeque();
      this.dirtyLog = new ArrayDeque();
   }

   public fun originalMask(): ByteArray {
      val var10000: ByteArray = Arrays.copyOf(this.original, this.original.length);
      return var10000;
   }

   public fun beginStroke() {
      this.current = new PosterPhoto.Stroke(new HashMap<>());
   }

   public fun endStroke() {
      if (this.current != null) {
         val s: PosterPhoto.Stroke = this.current;
         this.current = null;
         if (!s.getTiles().isEmpty()) {
            this.undoStack.addLast(s);

            while (this.undoStack.size() > 30) {
               this.undoStack.removeFirst();
            }
         }
      }
   }

   public fun dab(cx: Float, cy: Float, radius: Float, hardness: Float, restore: Boolean) {
      if (!(radius < 0.5F)) {
         val x0: Int = Math.max(0, (int)(cx - radius));
         val x1: Int = Math.min(this.getW() - 1, (int)(cx + radius) + 1);
         val y0: Int = Math.max(0, (int)(cy - radius));
         val y1: Int = Math.min(this.getH() - 1, (int)(cy + radius) + 1);
         if (x0 <= x1 && y0 <= y1) {
            this.saveTiles(x0, y0, x1, y1);
            val hard: Float = RangesKt.coerceIn(hardness, 0.0F, 0.99F);
            var y: Int = y0;
            if (y0 <= y1) {
               while (true) {
                  val dy: Float = y - cy;
                  var x: Int = x0;
                  if (x0 <= x1) {
                     while (true) {
                        val d: Float = (float)Math.sqrt((double)(((float)x - cx) * ((float)x - cx) + dy * dy)) / radius;
                        if (!(d >= 1.0F)) {
                           val t: Float = (if (d <= hard) 1.0F else 1.0F - (d - hard) / (1.0F - hard))
                              * (if (d <= hard) 1.0F else 1.0F - (d - hard) / (1.0F - hard))
                              * (3.0F - 2.0F * (if (d <= hard) 1.0F else 1.0F - (d - hard) / (1.0F - hard)));
                           val i: Int = y * this.getW() + x;
                           this.alpha[i] = (byte)RangesKt.coerceIn(
                              (int)(
                                 (
                                       if (restore)
                                          (float)(this.alpha[i] and 255) + (float)(255 - (this.alpha[i] and 255)) * t
                                          else
                                          (float)(this.alpha[i] and 255) * (1.0F - t)
                                    )
                                    + 0.5F
                              ),
                              0,
                              255
                           );
                        }

                        if (x == x1) {
                           break;
                        }

                        x++;
                     }
                  }

                  if (y == y1) {
                     break;
                  }

                  y++;
               }
            }

            this.logDirty(x0, y0, x1 + 1, y1 + 1);
            this.setVersion(this.getVersion() + 1);
         }
      }
   }

   public fun undo(): Boolean {
      val var10000: PosterPhoto.Stroke = this.undoStack.removeLastOrNull() as PosterPhoto.Stroke;
      if (var10000 == null) {
         return false;
      } else {
         var ux0: Int = Integer.MAX_VALUE;
         var uy0: Int = Integer.MAX_VALUE;
         var ux1: Int = 0;
         var uy1: Int = 0;

         for (Entry var7 : var10000.getTiles().entrySet()) {
            val key: Int = (var7.getKey() as java.lang.Number).intValue();
            val data: ByteArray = var7.getValue() as ByteArray;
            val tx: Int = key and '\uffff';
            val ty: Int = key ushr 16;
            val x0: Int = tx * 64;
            val y0: Int = ty * 64;
            val tw: Int = Math.min(64, this.getW() - x0);
            val th: Int = Math.min(64, this.getH() - y0);

            for (int yy = 0; yy < th; yy++) {
               System.arraycopy(data, yy * tw, this.alpha, (y0 + yy) * this.getW() + x0, tw);
            }

            ux0 = Math.min(ux0, x0);
            uy0 = Math.min(uy0, y0);
            ux1 = Math.max(ux1, x0 + tw);
            uy1 = Math.max(uy1, y0 + th);
         }

         if (ux0 < ux1) {
            this.logDirty(ux0, uy0, ux1, uy1);
         }

         this.setVersion(this.getVersion() + 1);
         return true;
      }
   }

   public fun resetMask() {
      System.arraycopy(this.original, 0, this.alpha, 0, this.alpha.length);
      this.undoStack.clear();
      this.current = null;
      this.logDirty(0, 0, this.getW(), this.getH());
      this.setVersion(this.getVersion() + 1);
   }

   public fun setMask(src: ByteArray) {
      System.arraycopy(src, 0, this.alpha, 0, Math.min(src.length, this.alpha.length));
      System.arraycopy(this.alpha, 0, this.original, 0, this.alpha.length);
      this.undoStack.clear();
      this.current = null;
      this.logDirty(0, 0, this.getW(), this.getH());
      this.setVersion(this.getVersion() + 1);
   }

   private fun logDirty(x0: Int, y0: Int, x1: Int, y1: Int) {
      this.dirtyLog.addLast(new PosterPhoto.Dirty(this.getVersion() + 1, x0, y0, x1, y1));

      while (this.dirtyLog.size() > 512) {
         this.dirtyLog.removeFirst();
      }
   }

   public fun dirtySince(since: Int): IntArray? {
      if (since >= this.getVersion()) {
         return new int[0];
      } else {
         val var10000: PosterPhoto.Dirty = this.dirtyLog.firstOrNull() as PosterPhoto.Dirty;
         if (var10000 == null) {
            return null;
         } else if (var10000.getVersion() > since + 1) {
            return null;
         } else {
            var x0: Int = Integer.MAX_VALUE;
            var y0: Int = Integer.MAX_VALUE;
            var x1: Int = 0;
            var y1: Int = 0;

            for (PosterPhoto.Dirty d : this.dirtyLog) {
               if (d.getVersion() > since) {
                  x0 = Math.min(x0, d.getX0());
                  y0 = Math.min(y0, d.getY0());
                  x1 = Math.max(x1, d.getX1());
                  y1 = Math.max(y1, d.getY1());
               }
            }

            return if (x0 < x1 && y0 < y1) new int[]{x0, y0, x1, y1} else null;
         }
      }
   }

   private fun saveTiles(x0: Int, y0: Int, x1: Int, y1: Int) {
      if (this.current != null) {
         val s: PosterPhoto.Stroke = this.current;
         var ty: Int = y0 / 64;
         val var7: Int = y1 / 64;
         if (ty <= y1 / 64) {
            while (true) {
               var tx: Int = x0 / 64;
               val var9: Int = x1 / 64;
               if (tx <= x1 / 64) {
                  while (true) {
                     val key: Int = ty shl 16 or tx;
                     if (!s.getTiles().containsKey(ty shl 16 or tx)) {
                        val px: Int = tx * 64;
                        val py: Int = ty * 64;
                        val tw: Int = Math.min(64, this.getW() - px);
                        val th: Int = Math.min(64, this.getH() - py);
                        val copy: ByteArray = new byte[tw * th];

                        for (int yy = 0; yy < th; yy++) {
                           System.arraycopy(this.alpha, (py + yy) * this.getW() + px, copy, yy * tw, tw);
                        }

                        s.getTiles().put(key, copy);
                     }

                     if (tx == var9) {
                        break;
                     }

                     tx++;
                  }
               }

               if (ty == var7) {
                  break;
               }

               ty++;
            }
         }
      }
   }

   private companion object {
      public const val TILE: Int
   }

   private class Dirty(version: Int, x0: Int, y0: Int, x1: Int, y1: Int) {
      public final val version: Int
      public final val x0: Int
      public final val y0: Int
      public final val x1: Int
      public final val y1: Int

      init {
         this.version = version;
         this.x0 = x0;
         this.y0 = y0;
         this.x1 = x1;
         this.y1 = y1;
      }
   }

   private class Stroke(tiles: HashMap<Int, ByteArray>) {
      public final val tiles: HashMap<Int, ByteArray>

      init {
         this.tiles = tiles;
      }
   }
}
