package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.graphics.ImageBitmap
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nPosterEdit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PosterEdit.kt\ncom/auralys/desktop/poster/PosterEdit\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,172:1\n3076#2,3:173\n*S KotlinDebug\n*F\n+ 1 PosterEdit.kt\ncom/auralys/desktop/poster/PosterEdit\n*L\n159#1:173,3\n*E\n"])
public object PosterEdit {
   public const val MIN_CARD_SCALE: Float = 0.3F
   public const val MAX_CARD_SCALE: Float = 1.8F
   public const val MIN_PHOTO_ZOOM: Float = 0.5F
   public const val MAX_PHOTO_ZOOM: Float = 3.0F
   public const val WHEEL_STEP: Float = 1.08F
   private const val CARD_OVERSHOOT: Float = 120.0F
   public const val HANDLE_RADIUS: Float = 46.0F

   public fun hitCard(poses: List<CardPose>, x: Float, y: Float): Int {
      return PosterGeometry.INSTANCE.hitCard(poses, x, y);
   }

   public fun inside(p: CardPose, x: Float, y: Float): Boolean {
      return PosterGeometry.INSTANCE.hit(p, x, y);
   }

   public fun moved(p: CardPose, dx: Float, dy: Float): CardPose {
      return CardPose.copy$default(
         p, RangesKt.coerceIn(p.getX() + dx, -120.0F, 1200.0F), RangesKt.coerceIn(p.getY() + dy, -120.0F, 2040.0F), 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 124, null
      );
   }

   public fun sized(p: CardPose, notches: Float): CardPose {
      return CardPose.copy$default(
         p, 0.0F, 0.0F, RangesKt.coerceIn(p.getScale() * (float)Math.pow((double)1.08F, (double)notches), 0.3F, 1.8F), 0.0F, 0.0F, 0.0F, 0.0F, 123, null
      );
   }

   public fun panLimit(photoW: Int, photoH: Int, zoom: Float): Pair<Float, Float> {
      val f: Float = PosterPhotoGeometry.INSTANCE.scale(photoW, photoH, zoom);
      return TuplesKt.to(Math.abs((float)photoW * f - (float)1080) / 2.0F, Math.abs((float)photoH * f - (float)1920) / 2.0F);
   }

   public fun clampPan(photoW: Int, photoH: Int, zoom: Float, panX: Float, panY: Float): Pair<Float, Float> {
      val var6: Pair = this.panLimit(photoW, photoH, zoom);
      val mx: Float = (var6.component1() as java.lang.Number).floatValue();
      val my: Float = (var6.component2() as java.lang.Number).floatValue();
      return TuplesKt.to(RangesKt.coerceIn(panX, -mx, mx), RangesKt.coerceIn(panY, -my, my));
   }

   public fun fitZoom(photoW: Int, photoH: Int): Float {
      val a: Float = 1080.0F / RangesKt.coerceAtLeast(photoW, 1);
      val b: Float = 1920.0F / RangesKt.coerceAtLeast(photoH, 1);
      return RangesKt.coerceIn(Math.min(a, b) / Math.max(a, b), 0.5F, 3.0F);
   }

   public fun zoomedPhoto(photoW: Int, photoH: Int, zoom: Float, panX: Float, panY: Float, cx: Float, cy: Float, notches: Float): Triple<Float, Float, Float> {
      val z: Float = RangesKt.coerceIn(zoom * (float)Math.pow((double)1.08F, (double)notches), 0.5F, 3.0F);
      val var13: Pair = this.clampPan(
         photoW, photoH, z, (cx - 540.0F) * (1.0F - z / zoom) + panX * (z / zoom), (cy - 960.0F) * (1.0F - z / zoom) + panY * (z / zoom)
      );
      return new Triple(z, (var13.component1() as java.lang.Number).floatValue(), (var13.component2() as java.lang.Number).floatValue());
   }

   public fun removeStickersWithKey(state: PosterState, key: String) {
      var any: Boolean = false;
      var var4: Int = (state.getStickers() as java.util.Collection).size() + -1;
      if (0 <= var4) {
         do {
            val i: Int = var4--;
            if ((state.getStickers().get(i) as PosterSticker).getImageKey() == key) {
               state.getStickers().remove(i);
               any = true;
            }
         } while (0 <= var4);
      }

      if (any) {
         state.setSelectedSticker(-1);
      }
   }

   public fun normalizeDegrees(degrees: Float): Float {
      var d: Float = degrees % 360.0F;
      if (degrees % 360.0F > 180.0F) {
         d -= 360.0F;
      }

      if (d <= -180.0F) {
         d += 360.0F;
      }

      return d;
   }

   public fun hitSticker(stickers: List<PosterSticker>, x: Float, y: Float, images: Map<String, ImageBitmap>? = null): Int {
      return PosterGeometry.INSTANCE.hitSticker(stickers, x, y, images);
   }

   public fun stickerHandle(s: PosterSticker, aspect: Float = 1.0F): Pair<Float, Float> {
      return PosterGeometry.INSTANCE.stickerHandle(s, aspect);
   }

   public fun onStickerHandle(s: PosterSticker, x: Float, y: Float, aspect: Float = 1.0F): Boolean {
      val var5: Pair = this.stickerHandle(s, aspect);
      return (float)Math.hypot(
            (double)(x - (var5.component1() as java.lang.Number).floatValue()), (double)(y - (var5.component2() as java.lang.Number).floatValue())
         )
         <= 46.0F;
   }

   public fun movedSticker(s: PosterSticker, dx: Float, dy: Float): PosterSticker {
      return PosterSticker.copy$default(
         s, 0, null, RangesKt.coerceIn(s.getX() + dx, 0.0F, 1080.0F), RangesKt.coerceIn(s.getY() + dy, 0.0F, 1920.0F), 0.0F, 0.0F, false, null, 243, null
      );
   }

   public fun sizedSticker(s: PosterSticker, notches: Float): PosterSticker {
      return PosterSticker.copy$default(
         s, 0, null, 0.0F, 0.0F, RangesKt.coerceIn(s.getScale() * (float)Math.pow((double)1.08F, (double)notches), 0.25F, 4.0F), 0.0F, false, null, 239, null
      );
   }

   public fun draggedHandle(s: PosterSticker, x: Float, y: Float, aspect: Float = 1.0F): PosterSticker {
      val a: Float = RangesKt.coerceIn(aspect, 0.02F, 50.0F);
      return PosterSticker.copy$default(
         s,
         0,
         null,
         0.0F,
         0.0F,
         RangesKt.coerceIn(
            (float)Math.hypot((double)(x - s.getX()), (double)(y - s.getY()))
               / (120.0F * (float)Math.hypot((double)(if (a >= 1.0F) 1.0F else a), (double)(if (a >= 1.0F) 1.0F / a else 1.0F))),
            0.25F,
            4.0F
         ),
         this.normalizeDegrees(
            (float)Math.toDegrees(Math.atan2((double)(y - s.getY()), (double)(x - s.getX())))
               - (float)Math.toDegrees(Math.atan2((double)(if (a >= 1.0F) 1.0F / a else 1.0F), (double)(if (a >= 1.0F) 1.0F else a)))
         ),
         false,
         null,
         207,
         null
      );
   }

   public fun moveSong(state: PosterState, i: Int, delta: Int) {
      val j: Int = i + delta;
      if (0 <= i && i < (state.getSongs() as java.util.Collection).size() && 0 <= i + delta && i + delta < (state.getSongs() as java.util.Collection).size()) {
         val a: PosterSong = state.getSongs().get(i) as PosterSong;
         state.getSongs().set(i, state.getSongs().get(j));
         state.getSongs().set(j, a);
         val sel: Int = state.getSelected();
         if (sel == i) {
            state.setSelected(j);
         } else if (sel == j) {
            state.setSelected(i);
         }
      }
   }

   public fun removeSong(state: PosterState, i: Int): Boolean {
      if (state.getSongs().size() > 1 && 0 <= i && i < (state.getSongs() as java.util.Collection).size()) {
         val untouched: Boolean = state.getPoses().toList() == PosterLayouts.INSTANCE.poses(state.getLayout(), state.getSongs().size());
         val id: java.lang.String = (state.getSongs().get(i) as PosterSong).getId();
         state.getSongs().remove(i);
         if (0 <= i && i < (state.getPoses() as java.util.Collection).size()) {
            state.getPoses().remove(i);
         }

         val sel: java.lang.Iterable = state.getSongs() as java.lang.Iterable;
         var var10000: Boolean;
         if (sel is java.util.Collection && (sel as java.util.Collection).isEmpty()) {
            var10000 = true;
         } else {
            val var7: java.util.Iterator = sel.iterator();

            while (true) {
               if (!var7.hasNext()) {
                  var10000 = true;
                  break;
               }

               if ((var7.next() as PosterSong).getId() == id) {
                  var10000 = false;
                  break;
               }
            }
         }

         if (var10000) {
            state.getCovers().remove(id);
            state.getTints().remove(id);
         }

         val var11: Int = state.getSelected();
         state.setSelected(if (var11 == i) -1 else (if (var11 > i) var11 - 1 else var11));
         if (untouched) {
            state.applyLayout(state.getLayout());
         }

         return true;
      } else {
         return false;
      }
   }

   public fun layoutPose(state: PosterState, i: Int): CardPose? {
      return CollectionsKt.getOrNull(PosterLayouts.INSTANCE.poses(state.getLayout(), state.getSongs().size()), i) as CardPose;
   }
}
