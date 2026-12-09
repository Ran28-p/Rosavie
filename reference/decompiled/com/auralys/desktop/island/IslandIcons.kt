package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.vector.PathParser
import java.util.ArrayList
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nIslandIcons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IslandIcons.kt\ncom/auralys/desktop/island/IslandIcons\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,113:1\n12850#2:114\n13197#2,3:115\n*S KotlinDebug\n*F\n+ 1 IslandIcons.kt\ncom/auralys/desktop/island/IslandIcons\n*L\n27#1:114\n27#1:115,3\n*E\n"])
public object IslandIcons {
   private const val HEART: String =
      "M12 20.2 C5.2 15.4 3 11.8 3 8.9 C3 6.3 5 4.5 7.4 4.5 C9.3 4.5 11 5.5 12 7.1 C13 5.5 14.7 4.5 16.6 4.5 C19 4.5 21 6.3 21 8.9 C21 11.8 18.8 15.4 12 20.2 Z"
      private const val SPEAKER: String =
      "M4.2 9.6 H7.2 L11.6 5.8 C12.1 5.4 12.8 5.7 12.8 6.4 V17.6 C12.8 18.3 12.1 18.6 11.6 18.2 L7.2 14.4 H4.2 A1 1 0 0 1 3.2 13.4 V10.6 A1 1 0 0 1 4.2 9.6 Z"
      private const val ARC1: String = "M15.4 9.2 C16.6 10.6 16.6 13.4 15.4 14.8"
   private const val ARC2: String = "M17.9 6.9 C20.4 9.6 20.4 14.4 17.9 17.1"

   public final val all: Map<IslandIcon, List<com.auralys.desktop.island.IslandIcons.Part>> by LazyKt.lazy(IslandIcons::all_delegate$lambda$0)
      public final get() {
         return all$delegate.getValue() as MutableMap<IslandIcon, MutableList<IslandIcons.Part>>;
      }


   private fun parts(vararg d: Pair<String, Boolean>): List<com.auralys.desktop.island.IslandIcons.Part> {
      val `destination$iv$iv`: java.util.Collection = new ArrayList(d.length);

      for (Object item$iv$iv : d) {
         `destination$iv$iv`.add(
            new IslandIcons.Part(
               PathParser.toPath$default(new PathParser().parsePathString(`item$iv$iv`.component1() as java.lang.String), null, 1, null),
               `item$iv$iv`.component2() as java.lang.Boolean
            )
         );
      }

      return `destination$iv$iv` as MutableList<IslandIcons.Part>;
   }

   public fun volume(v: Float): IslandIcon {
      return if (v <= 0.001F) IslandIcon.VOL_MUTE else (if (v < 0.5F) IslandIcon.VOL_LOW else IslandIcon.VOL_HIGH);
   }

   @JvmStatic
   fun `all_delegate$lambda$0`(): java.util.Map {
      return MapsKt.mapOf(
         new Pair[]{
            TuplesKt.to(
               IslandIcon.PLAY,
               INSTANCE.parts(
                  TuplesKt.to("M8.2 5.9 C8.2 5.1 9.1 4.6 9.8 5 L18.6 10.9 C19.3 11.4 19.3 12.6 18.6 13.1 L9.8 19 C9.1 19.4 8.2 18.9 8.2 18.1 Z", true)
               )
            ),
            TuplesKt.to(
               IslandIcon.PAUSE,
               INSTANCE.parts(
                  TuplesKt.to("M7 5.8 H9.9 A1 1 0 0 1 10.9 6.8 V17.2 A1 1 0 0 1 9.9 18.2 H7 A1 1 0 0 1 6 17.2 V6.8 A1 1 0 0 1 7 5.8 Z", true),
                  TuplesKt.to("M14.1 5.8 H17 A1 1 0 0 1 18 6.8 V17.2 A1 1 0 0 1 17 18.2 H14.1 A1 1 0 0 1 13.1 17.2 V6.8 A1 1 0 0 1 14.1 5.8 Z", true)
               )
            ),
            TuplesKt.to(
               IslandIcon.NEXT,
               INSTANCE.parts(
                  TuplesKt.to("M5 6.3 C5 5.6 5.8 5.2 6.4 5.6 L14.5 11 C15.1 11.4 15.1 12.6 14.5 13 L6.4 18.4 C5.8 18.8 5 18.4 5 17.7 Z", true),
                  TuplesKt.to("M17 5.8 H18.6 A1 1 0 0 1 19.6 6.8 V17.2 A1 1 0 0 1 18.6 18.2 H17 A1 1 0 0 1 16 17.2 V6.8 A1 1 0 0 1 17 5.8 Z", true)
               )
            ),
            TuplesKt.to(
               IslandIcon.HEART,
               INSTANCE.parts(
                  TuplesKt.to(
                     "M12 20.2 C5.2 15.4 3 11.8 3 8.9 C3 6.3 5 4.5 7.4 4.5 C9.3 4.5 11 5.5 12 7.1 C13 5.5 14.7 4.5 16.6 4.5 C19 4.5 21 6.3 21 8.9 C21 11.8 18.8 15.4 12 20.2 Z",
                     false
                  )
               )
            ),
            TuplesKt.to(
               IslandIcon.LYRICS,
               INSTANCE.parts(
                  TuplesKt.to(
                     "M7 4.5 H17 A3.5 3.5 0 0 1 20.5 8 V13 A3.5 3.5 0 0 1 17 16.5 H12.4 L8 20 V16.5 H7 A3.5 3.5 0 0 1 3.5 13 V8 A3.5 3.5 0 0 1 7 4.5 Z", false
                  ),
                  TuplesKt.to("M9.4 9.6 m-1.1 0 a1.1 1.1 0 1 0 2.2 0 a1.1 1.1 0 1 0 -2.2 0 Z", true),
                  TuplesKt.to("M14.6 9.6 m-1.1 0 a1.1 1.1 0 1 0 2.2 0 a1.1 1.1 0 1 0 -2.2 0 Z", true)
               )
            ),
            TuplesKt.to(
               IslandIcon.VOL_MUTE,
               INSTANCE.parts(
                  TuplesKt.to(
                     "M4.2 9.6 H7.2 L11.6 5.8 C12.1 5.4 12.8 5.7 12.8 6.4 V17.6 C12.8 18.3 12.1 18.6 11.6 18.2 L7.2 14.4 H4.2 A1 1 0 0 1 3.2 13.4 V10.6 A1 1 0 0 1 4.2 9.6 Z",
                     true
                  ),
                  TuplesKt.to("M16 9.6 L20.4 14.4 M20.4 9.6 L16 14.4", false)
               )
            ),
            TuplesKt.to(
               IslandIcon.VOL_LOW,
               INSTANCE.parts(
                  TuplesKt.to(
                     "M4.2 9.6 H7.2 L11.6 5.8 C12.1 5.4 12.8 5.7 12.8 6.4 V17.6 C12.8 18.3 12.1 18.6 11.6 18.2 L7.2 14.4 H4.2 A1 1 0 0 1 3.2 13.4 V10.6 A1 1 0 0 1 4.2 9.6 Z",
                     true
                  ),
                  TuplesKt.to("M15.4 9.2 C16.6 10.6 16.6 13.4 15.4 14.8", false)
               )
            ),
            TuplesKt.to(
               IslandIcon.VOL_HIGH,
               INSTANCE.parts(
                  TuplesKt.to(
                     "M4.2 9.6 H7.2 L11.6 5.8 C12.1 5.4 12.8 5.7 12.8 6.4 V17.6 C12.8 18.3 12.1 18.6 11.6 18.2 L7.2 14.4 H4.2 A1 1 0 0 1 3.2 13.4 V10.6 A1 1 0 0 1 4.2 9.6 Z",
                     true
                  ),
                  TuplesKt.to("M15.4 9.2 C16.6 10.6 16.6 13.4 15.4 14.8", false),
                  TuplesKt.to("M17.9 6.9 C20.4 9.6 20.4 14.4 17.9 17.1", false)
               )
            ),
            TuplesKt.to(IslandIcon.CLOSE, INSTANCE.parts(TuplesKt.to("M6.5 6.5 L17.5 17.5 M17.5 6.5 L6.5 17.5", false))),
            TuplesKt.to(
               IslandIcon.EQ,
               INSTANCE.parts(
                  TuplesKt.to("M4.6 12 H7 A1 1 0 0 1 8 13 V18.4 A1 1 0 0 1 7 19.4 H4.6 A1 1 0 0 1 3.6 18.4 V13 A1 1 0 0 1 4.6 12 Z", true),
                  TuplesKt.to("M10.8 5 H13.2 A1 1 0 0 1 14.2 6 V18.4 A1 1 0 0 1 13.2 19.4 H10.8 A1 1 0 0 1 9.8 18.4 V6 A1 1 0 0 1 10.8 5 Z", true),
                  TuplesKt.to("M17 9 H19.4 A1 1 0 0 1 20.4 10 V18.4 A1 1 0 0 1 19.4 19.4 H17 A1 1 0 0 1 16 18.4 V10 A1 1 0 0 1 17 9 Z", true)
               )
            ),
            TuplesKt.to(
               IslandIcon.SETTINGS,
               INSTANCE.parts(
                  TuplesKt.to("M4 7 H9.2 M14.8 7 H20 M4 12 H4.8 M10.4 12 H20 M4 17 H12.2 M17.8 17 H20", false),
                  TuplesKt.to("M12 7 m-2.8 0 a2.8 2.8 0 1 0 5.6 0 a2.8 2.8 0 1 0 -5.6 0 Z", false),
                  TuplesKt.to("M7.6 12 m-2.8 0 a2.8 2.8 0 1 0 5.6 0 a2.8 2.8 0 1 0 -5.6 0 Z", false),
                  TuplesKt.to("M15 17 m-2.8 0 a2.8 2.8 0 1 0 5.6 0 a2.8 2.8 0 1 0 -5.6 0 Z", false)
               )
            ),
            TuplesKt.to(
               IslandIcon.HIDE,
               INSTANCE.parts(
                  TuplesKt.to("M2.8 12 C5 7.8 8.4 5.8 12 5.8 C15.6 5.8 19 7.8 21.2 12 C19 16.2 15.6 18.2 12 18.2 C8.4 18.2 5 16.2 2.8 12 Z", false),
                  TuplesKt.to("M12 12 m-2.5 0 a2.5 2.5 0 1 0 5 0 a2.5 2.5 0 1 0 -5 0 Z", false),
                  TuplesKt.to("M4.6 4.6 L19.4 19.4", false)
               )
            ),
            TuplesKt.to(
               IslandIcon.SYNC,
               INSTANCE.parts(
                  TuplesKt.to("M19 8.4 A7.5 7.5 0 0 0 5.4 9.8 M5 15.6 A7.5 7.5 0 0 0 18.6 14.2", false),
                  TuplesKt.to("M19.4 4.4 V8.6 H15.2 M4.6 19.6 V15.4 H8.8", false)
               )
            ),
            TuplesKt.to(IslandIcon.DOWNLOAD, INSTANCE.parts(TuplesKt.to("M12 4.5 V14 M7.8 10.2 L12 14.4 L16.2 10.2 M5 19 H19", false))),
            TuplesKt.to(IslandIcon.MOON, INSTANCE.parts(TuplesKt.to("M20.2 14.4 A8.4 8.4 0 0 1 9.6 3.8 A8.4 8.4 0 1 0 20.2 14.4 Z", true))),
            TuplesKt.to(
               IslandIcon.NOTE,
               INSTANCE.parts(
                  TuplesKt.to("M9 17.4 V6.6 L19 4.4 V15.2", false),
                  TuplesKt.to("M6.7 17.4 m-2.4 0 a2.4 2.4 0 1 0 4.8 0 a2.4 2.4 0 1 0 -4.8 0 Z", true),
                  TuplesKt.to("M16.7 15.2 m-2.4 0 a2.4 2.4 0 1 0 4.8 0 a2.4 2.4 0 1 0 -4.8 0 Z", true)
               )
            )
         }
      );
   }

   @StabilityInferred(parameters = 0)
   public class Part(path: Path, fill: Boolean) {
      public final val path: Path
      public final val fill: Boolean

      init {
         this.path = path;
         this.fill = fill;
      }
   }
}
