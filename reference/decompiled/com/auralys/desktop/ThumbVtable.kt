package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nTaskbarThumbsWin32.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskbarThumbsWin32.kt\ncom/auralys/desktop/ThumbVtable\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,553:1\n1#2:554\n*E\n"])
public object ThumbVtable {
   public final val ORDER: List<String> =
      CollectionsKt.listOf(
         new java.lang.String[]{
            "QueryInterface",
            "AddRef",
            "Release",
            "HrInit",
            "AddTab",
            "DeleteTab",
            "ActivateTab",
            "SetActiveAlt",
            "MarkFullscreenWindow",
            "SetProgressValue",
            "SetProgressState",
            "RegisterTab",
            "UnregisterTab",
            "SetTabOrder",
            "SetTabActive",
            "ThumbBarAddButtons",
            "ThumbBarUpdateButtons",
            "ThumbBarSetImageList",
            "SetOverlayIcon",
            "SetThumbnailTooltip",
            "SetThumbnailClip"
         }
      )
      public final val RELEASE: Int = INSTANCE.slot("Release")
   public final val HR_INIT: Int = INSTANCE.slot("HrInit")
   public final val ADD_BUTTONS: Int = INSTANCE.slot("ThumbBarAddButtons")
   public final val UPDATE_BUTTONS: Int = INSTANCE.slot("ThumbBarUpdateButtons")

   public fun slot(name: String): Int {
      val var2: Int = ORDER.indexOf(name);
      if (var2 < 0) {
         throw new IllegalArgumentException(("unknown ITaskbarList3 method $name").toString());
      } else {
         return var2;
      }
   }
}
