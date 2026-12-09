package com.auralys.desktop.island

import androidx.compose.runtime.FloatState
import androidx.compose.runtime.IntState
import androidx.compose.runtime.LongState
import androidx.compose.runtime.PrimitiveSnapshotStateKt
import androidx.compose.runtime.SnapshotIntStateKt
import androidx.compose.runtime.SnapshotLongStateKt
import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.Stable
import androidx.compose.runtime.State
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import com.auralys.desktop.island.IslandInk.Wash
import kotlin.jvm.internal.SourceDebugExtension

@Stable
@SourceDebugExtension(["SMAP\nIslandUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IslandUi.kt\ncom/auralys/desktop/island/IslandUiState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 4 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 5 SnapshotLongState.kt\nandroidx/compose/runtime/SnapshotLongStateKt__SnapshotLongStateKt\n*L\n1#1,972:1\n85#2:973\n117#2,2:974\n85#2:976\n117#2,2:977\n85#2:979\n117#2,2:980\n85#2:985\n117#2,2:986\n85#2:988\n117#2,2:989\n85#2:991\n117#2,2:992\n85#2:994\n117#2,2:995\n85#2:997\n117#2,2:998\n85#2:1000\n117#2,2:1001\n85#2:1003\n117#2,2:1004\n85#2:1006\n117#2,2:1007\n85#2:1024\n117#2,2:1025\n85#2:1042\n117#2,2:1043\n85#2:1045\n117#2,2:1046\n85#2:1048\n117#2,2:1049\n85#2:1051\n117#2,2:1052\n85#2:1054\n117#2,2:1055\n85#2:1060\n117#2,2:1061\n85#2:1063\n117#2,2:1064\n85#2:1069\n117#2,2:1070\n85#2:1072\n117#2,2:1073\n85#2:1075\n117#2,2:1076\n85#2:1078\n117#2,2:1079\n78#3:982\n111#3,2:983\n78#3:1039\n111#3,2:1040\n80#4:1009\n113#4,2:1010\n80#4:1018\n113#4,2:1019\n80#4:1021\n113#4,2:1022\n80#4:1027\n113#4,2:1028\n80#4:1030\n113#4,2:1031\n80#4:1033\n113#4,2:1034\n80#4:1036\n113#4,2:1037\n80#4:1057\n113#4,2:1058\n80#4:1066\n113#4,2:1067\n79#5:1012\n112#5,2:1013\n79#5:1015\n112#5,2:1016\n*S KotlinDebug\n*F\n+ 1 IslandUi.kt\ncom/auralys/desktop/island/IslandUiState\n*L\n97#1:973\n97#1:974,2\n98#1:976\n98#1:977,2\n102#1:979\n102#1:980,2\n105#1:985\n105#1:986,2\n106#1:988\n106#1:989,2\n107#1:991\n107#1:992,2\n108#1:994\n108#1:995,2\n109#1:997\n109#1:998,2\n110#1:1000\n110#1:1001,2\n113#1:1003\n113#1:1004,2\n116#1:1006\n116#1:1007,2\n125#1:1024\n125#1:1025,2\n136#1:1042\n136#1:1043,2\n137#1:1045\n137#1:1046,2\n138#1:1048\n138#1:1049,2\n139#1:1051\n139#1:1052,2\n140#1:1054\n140#1:1055,2\n143#1:1060\n143#1:1061,2\n144#1:1063\n144#1:1064,2\n146#1:1069\n146#1:1070,2\n147#1:1072\n147#1:1073,2\n148#1:1075\n148#1:1076,2\n149#1:1078\n149#1:1079,2\n103#1:982\n103#1:983,2\n135#1:1039\n135#1:1040,2\n119#1:1009\n119#1:1010,2\n123#1:1018\n123#1:1019,2\n124#1:1021\n124#1:1022,2\n128#1:1027\n128#1:1028,2\n129#1:1030\n129#1:1031,2\n130#1:1033\n130#1:1034,2\n133#1:1036\n133#1:1037,2\n141#1:1057\n141#1:1058,2\n145#1:1066\n145#1:1067,2\n121#1:1012\n121#1:1013,2\n122#1:1015\n122#1:1016,2\n*E\n"])
public class IslandUiState {
   public final var surface: IslandSurface by SnapshotStateKt.mutableStateOf$default(IslandSurface.COMPACT, null, 2, null)
      public final get() {
         return (this.surface$delegate as State).getValue() as IslandSurface;
      }

      public final set(<set-?>) {
         this.surface$delegate.setValue(var1);
      }


   public final var visible: Boolean by SnapshotStateKt.mutableStateOf$default(false, null, 2, null)
      public final get() {
         return (this.visible$delegate as State).getValue() as java.lang.Boolean;
      }

      public final set(<set-?>) {
         this.visible$delegate.setValue(var1);
      }


   public final var entered: Boolean
      internal set

   public final var floating: Boolean by SnapshotStateKt.mutableStateOf$default(false, null, 2, null)
      public final get() {
         return (this.floating$delegate as State).getValue() as java.lang.Boolean;
      }

      public final set(<set-?>) {
         this.floating$delegate.setValue(var1);
      }


   public final var perf: Int by SnapshotIntStateKt.mutableIntStateOf(0)
      public final get() {
         return (this.perf$delegate as IntState).getIntValue();
      }

      public final set(<set-?>) {
         this.perf$delegate.setIntValue(var1);
      }


   public final var title: String by SnapshotStateKt.mutableStateOf$default("", null, 2, null)
      public final get() {
         return (this.title$delegate as State).getValue() as java.lang.String;
      }

      public final set(<set-?>) {
         this.title$delegate.setValue(var1);
      }


   public final var artist: String by SnapshotStateKt.mutableStateOf$default("", null, 2, null)
      public final get() {
         return (this.artist$delegate as State).getValue() as java.lang.String;
      }

      public final set(<set-?>) {
         this.artist$delegate.setValue(var1);
      }


   public final var cover: ImageBitmap? by SnapshotStateKt.mutableStateOf$default(null, null, 2, null)
      public final get() {
         return (this.cover$delegate as State).getValue() as ImageBitmap;
      }

      public final set(<set-?>) {
         this.cover$delegate.setValue(var1);
      }


   public final var wash: Wash? by SnapshotStateKt.mutableStateOf$default(null, null, 2, null)
      public final get() {
         return (this.wash$delegate as State).getValue() as IslandInk.Wash;
      }

      public final set(<set-?>) {
         this.wash$delegate.setValue(var1);
      }


   public final var playing: Boolean by SnapshotStateKt.mutableStateOf$default(false, null, 2, null)
      public final get() {
         return (this.playing$delegate as State).getValue() as java.lang.Boolean;
      }

      public final set(<set-?>) {
         this.playing$delegate.setValue(var1);
      }


   public final var liked: Boolean by SnapshotStateKt.mutableStateOf$default(false, null, 2, null)
      public final get() {
         return (this.liked$delegate as State).getValue() as java.lang.Boolean;
      }

      public final set(<set-?>) {
         this.liked$delegate.setValue(var1);
      }


   public final var cfg: IslandConfig by SnapshotStateKt.mutableStateOf$default(
      new IslandConfig(
         false,
         null,
         false,
         false,
         0,
         false,
         false,
         false,
         null,
         false,
         false,
         null,
         0,
         0,
         0,
         0,
         0,
         0L,
         0L,
         0,
         false,
         false,
         false,
         false,
         false,
         false,
         false,
         null,
         null,
         null,
         0,
         false,
         false,
         false,
         false,
         false,
         0,
         0,
         0,
         false,
         -1,
         255,
         null
      ),
      null,
      2,
      null
   )
      public final get() {
         return (this.cfg$delegate as State).getValue() as IslandConfig;
      }

      public final set(<set-?>) {
         this.cfg$delegate.setValue(var1);
      }


   public final var coverTint: Color? by SnapshotStateKt.mutableStateOf$default(null, null, 2, null)
      public final get() {
         return (this.coverTint$delegate as State).getValue() as Color;
      }

      public final set(<set-?>) {
         this.coverTint$delegate.setValue(var1);
      }


   public final var spin: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0F)
      public final get() {
         return (this.spin$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.spin$delegate.setFloatValue(var1);
      }


   public final var positionMs: Long by SnapshotLongStateKt.mutableLongStateOf(0L)
      public final get() {
         return (this.positionMs$delegate as LongState).getLongValue();
      }

      public final set(<set-?>) {
         this.positionMs$delegate.setLongValue(var1);
      }


   public final var durationMs: Long by SnapshotLongStateKt.mutableLongStateOf(0L)
      public final get() {
         return (this.durationMs$delegate as LongState).getLongValue();
      }

      public final set(<set-?>) {
         this.durationMs$delegate.setLongValue(var1);
      }


   public final var barsPhase: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0F)
      public final get() {
         return (this.barsPhase$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.barsPhase$delegate.setFloatValue(var1);
      }


   public final var sweep: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0F)
      public final get() {
         return (this.sweep$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.sweep$delegate.setFloatValue(var1);
      }


   public final var sweepOn: Boolean by SnapshotStateKt.mutableStateOf$default(true, null, 2, null)
      public final get() {
         return (this.sweepOn$delegate as State).getValue() as java.lang.Boolean;
      }

      public final set(<set-?>) {
         this.sweepOn$delegate.setValue(var1);
      }


   public final var marquee: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0F)
      public final get() {
         return (this.marquee$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.marquee$delegate.setFloatValue(var1);
      }


   public final var titleOverflowMusicPx: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0F)
      public final get() {
         return (this.titleOverflowMusicPx$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.titleOverflowMusicPx$delegate.setFloatValue(var1);
      }


   public final var titleOverflowLyricsPx: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0F)
      public final get() {
         return (this.titleOverflowLyricsPx$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.titleOverflowLyricsPx$delegate.setFloatValue(var1);
      }


   public final var seekPreview: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(-1.0F)
      public final get() {
         return (this.seekPreview$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.seekPreview$delegate.setFloatValue(var1);
      }


   public final var lineKey: Int by SnapshotIntStateKt.mutableIntStateOf(-1)
      public final get() {
         return (this.lineKey$delegate as IntState).getIntValue();
      }

      public final set(<set-?>) {
         this.lineKey$delegate.setIntValue(var1);
      }


   public final var lines: List<String> by SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null)
      public final get() {
         return (this.lines$delegate as State).getValue() as MutableList<java.lang.String>;
      }

      public final set(<set-?>) {
         this.lines$delegate.setValue(var1);
      }


   public final var hasLines: Boolean by SnapshotStateKt.mutableStateOf$default(false, null, 2, null)
      public final get() {
         return (this.hasLines$delegate as State).getValue() as java.lang.Boolean;
      }

      public final set(<set-?>) {
         this.hasLines$delegate.setValue(var1);
      }


   public final var curLine: String by SnapshotStateKt.mutableStateOf$default("", null, 2, null)
      public final get() {
         return (this.curLine$delegate as State).getValue() as java.lang.String;
      }

      public final set(<set-?>) {
         this.curLine$delegate.setValue(var1);
      }


   public final var curRtl: Boolean by SnapshotStateKt.mutableStateOf$default(false, null, 2, null)
      public final get() {
         return (this.curRtl$delegate as State).getValue() as java.lang.Boolean;
      }

      public final set(<set-?>) {
         this.curRtl$delegate.setValue(var1);
      }


   public final var lyricNote: String by SnapshotStateKt.mutableStateOf$default("", null, 2, null)
      public final get() {
         return (this.lyricNote$delegate as State).getValue() as java.lang.String;
      }

      public final set(<set-?>) {
         this.lyricNote$delegate.setValue(var1);
      }


   public final var lineWidthDp: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(124.0F)
      public final get() {
         return (this.lineWidthDp$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.lineWidthDp$delegate.setFloatValue(var1);
      }


   public final var toastKind: IslandToastKind by SnapshotStateKt.mutableStateOf$default(IslandToastKind.SONG, null, 2, null)
      public final get() {
         return (this.toastKind$delegate as State).getValue() as IslandToastKind;
      }

      public final set(<set-?>) {
         this.toastKind$delegate.setValue(var1);
      }


   public final var toastText: String by SnapshotStateKt.mutableStateOf$default("", null, 2, null)
      public final get() {
         return (this.toastText$delegate as State).getValue() as java.lang.String;
      }

      public final set(<set-?>) {
         this.toastText$delegate.setValue(var1);
      }


   public final var volume: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(0.8F)
      public final get() {
         return (this.volume$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.volume$delegate.setFloatValue(var1);
      }


   public final var volumeInline: Boolean by SnapshotStateKt.mutableStateOf$default(false, null, 2, null)
      public final get() {
         return (this.volumeInline$delegate as State).getValue() as java.lang.Boolean;
      }

      public final set(<set-?>) {
         this.volumeInline$delegate.setValue(var1);
      }


   public final var forceTitle: Boolean by SnapshotStateKt.mutableStateOf$default(false, null, 2, null)
      public final get() {
         return (this.forceTitle$delegate as State).getValue() as java.lang.Boolean;
      }

      public final set(<set-?>) {
         this.forceTitle$delegate.setValue(var1);
      }


   public final var pinned: Boolean by SnapshotStateKt.mutableStateOf$default(false, null, 2, null)
      public final get() {
         return (this.pinned$delegate as State).getValue() as java.lang.Boolean;
      }

      public final set(<set-?>) {
         this.pinned$delegate.setValue(var1);
      }


   public final var page: IslandPage by SnapshotStateKt.mutableStateOf$default(IslandPage.MUSIC, null, 2, null)
      public final get() {
         return (this.page$delegate as State).getValue() as IslandPage;
      }

      public final set(<set-?>) {
         this.page$delegate.setValue(var1);
      }

}
