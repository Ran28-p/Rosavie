package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.util.ArrayList
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nSystemKeys.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SystemKeys.kt\ncom/auralys/desktop/HotkeyTable\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,384:1\n296#2,2:385\n777#2:387\n873#2,2:388\n*S KotlinDebug\n*F\n+ 1 SystemKeys.kt\ncom/auralys/desktop/HotkeyTable\n*L\n66#1:385,2\n68#1:387\n68#1:388,2\n*E\n"])
public object HotkeyTable {
   public const val MOD_ALT: Int = 1
   public const val MOD_CONTROL: Int = 2
   public const val MOD_NOREPEAT: Int = 16384
   public const val VK_MEDIA_NEXT_TRACK: Int = 176
   public const val VK_MEDIA_PREV_TRACK: Int = 177
   public const val VK_MEDIA_STOP: Int = 178
   public const val VK_MEDIA_PLAY_PAUSE: Int = 179
   public const val VK_SPACE: Int = 32
   public const val VK_LEFT: Int = 37
   public const val VK_UP: Int = 38
   public const val VK_RIGHT: Int = 39
   public const val VK_DOWN: Int = 40
   private const val CA: Int = 3
   public final val all: List<HotkeySpec> =
      CollectionsKt.listOf(
         new HotkeySpec[]{
            new HotkeySpec(1, HotGroup.MEDIA, HotAction.PLAY_PAUSE, "Putar/Jeda", 16384, 179, false),
            new HotkeySpec(2, HotGroup.MEDIA, HotAction.NEXT, "Berikutnya", 16384, 176, false),
            new HotkeySpec(3, HotGroup.MEDIA, HotAction.PREVIOUS, "Sebelumnya", 16384, 177, false),
            new HotkeySpec(4, HotGroup.MEDIA, HotAction.STOP, "Stop", 16384, 178, false),
            new HotkeySpec(10, HotGroup.GLOBAL, HotAction.PLAY_PAUSE, "Ctrl+Alt+Spasi", 16387, 32, false),
            new HotkeySpec(11, HotGroup.GLOBAL, HotAction.NEXT, "Ctrl+Alt+Kanan", 16387, 39, false),
            new HotkeySpec(12, HotGroup.GLOBAL, HotAction.PREVIOUS, "Ctrl+Alt+Kiri", 16387, 37, false),
            new HotkeySpec(13, HotGroup.GLOBAL, HotAction.VOLUME_UP, "Ctrl+Alt+Atas", 3, 38, true),
            new HotkeySpec(14, HotGroup.GLOBAL, HotAction.VOLUME_DOWN, "Ctrl+Alt+Bawah", 3, 40, true)
         }
      )

   public fun byId(id: Int): HotkeySpec? {
      val var4: java.util.Iterator = all.iterator();

      var var10000: Any;
      while (true) {
         if (var4.hasNext()) {
            val `element$iv`: Any = var4.next();
            if ((`element$iv` as HotkeySpec).getId() != id) {
               continue;
            }

            var10000 = `element$iv`;
            break;
         }

         var10000 = null;
         break;
      }

      return var10000 as HotkeySpec;
   }

   public fun wanted(media: Boolean, global: Boolean): List<HotkeySpec> {
      val `$this$filter$iv`: java.lang.Iterable = all;
      val `destination$iv$iv`: java.util.Collection = new ArrayList();

      for (Object element$iv$iv : $this$filter$iv) {
         if ((`element$iv$iv` as HotkeySpec).getGroup() === HotGroup.MEDIA && media || (`element$iv$iv` as HotkeySpec).getGroup() === HotGroup.GLOBAL && global
            )
          {
            `destination$iv$iv`.add(`element$iv$iv`);
         }
      }

      return `destination$iv$iv` as MutableList<HotkeySpec>;
   }
}
