package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.SkiaImageAsset_skikoKt
import java.util.IdentityHashMap
import java.util.Map.Entry
import kotlin.jvm.internal.SourceDebugExtension
import org.jetbrains.skia.Image

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nPosterStickers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PosterStickers.kt\ncom/auralys/desktop/poster/StickerImageCache\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,299:1\n460#2,7:300\n*S KotlinDebug\n*F\n+ 1 PosterStickers.kt\ncom/auralys/desktop/poster/StickerImageCache\n*L\n190#1:300,7\n*E\n"])
internal class StickerImageCache : AutoCloseable {
   private final val map: IdentityHashMap<ImageBitmap, Image> = new IdentityHashMap()

   public fun get(bmp: ImageBitmap): Image {
      val `$this$getOrPut$iv`: java.util.Map = this.map;
      val `value$iv`: Any = this.map.get(bmp);
      val var10000: Any;
      if (`value$iv` == null) {
         val var7: Any = Image.Companion.makeFromBitmap(SkiaImageAsset_skikoKt.asSkiaBitmap(bmp));
         `$this$getOrPut$iv`.put(bmp, var7);
         var10000 = var7;
      } else {
         var10000 = `value$iv`;
      }

      return var10000 as Image;
   }

   public fun retainOnly(live: Collection<ImageBitmap>) {
      if (!this.map.isEmpty()) {
         val keep: IdentityHashMap = new IdentityHashMap();

         for (ImageBitmap b : live) {
            keep.put(e, true);
         }

         val var5: java.util.Iterator = this.map.entrySet().iterator();

         while (it.hasNext()) {
            val var10000: Any = var5.next();
            val var6: Entry = var10000 as Entry;
            if (!keep.containsKey((var10000 as Entry).getKey())) {
               (var6.getValue() as Image).close();
               var5.remove();
            }
         }
      }
   }

   public override fun close() {
      for (Image v : this.map.values()) {
         v.close();
      }

      this.map.clear();
   }
}
