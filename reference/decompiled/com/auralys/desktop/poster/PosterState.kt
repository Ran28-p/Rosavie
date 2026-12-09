package com.auralys.desktop.poster

import androidx.compose.runtime.FloatState
import androidx.compose.runtime.IntState
import androidx.compose.runtime.PrimitiveSnapshotStateKt
import androidx.compose.runtime.SnapshotIntStateKt
import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.State
import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.snapshots.SnapshotStateMap
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nPosterModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PosterModel.kt\ncom/auralys/desktop/poster/PosterState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 4 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n*L\n1#1,547:1\n85#2:548\n117#2,2:549\n85#2:551\n117#2,2:552\n85#2:554\n117#2,2:555\n85#2:563\n117#2,2:564\n85#2:581\n117#2,2:582\n85#2:584\n117#2,2:585\n85#2:587\n117#2,2:588\n85#2:623\n117#2,2:624\n85#2:629\n117#2,2:630\n85#2:650\n117#2,2:651\n78#3:557\n111#3,2:558\n78#3:626\n111#3,2:627\n80#4:560\n113#4,2:561\n80#4:566\n113#4,2:567\n80#4:569\n113#4,2:570\n80#4:572\n113#4,2:573\n80#4:575\n113#4,2:576\n80#4:578\n113#4,2:579\n80#4:590\n113#4,2:591\n80#4:593\n113#4,2:594\n80#4:596\n113#4,2:597\n80#4:599\n113#4,2:600\n80#4:602\n113#4,2:603\n80#4:605\n113#4,2:606\n80#4:608\n113#4,2:609\n80#4:611\n113#4,2:612\n80#4:614\n113#4,2:615\n80#4:617\n113#4,2:618\n80#4:620\n113#4,2:621\n80#4:632\n113#4,2:633\n80#4:635\n113#4,2:636\n80#4:638\n113#4,2:639\n80#4:641\n113#4,2:642\n80#4:644\n113#4,2:645\n80#4:647\n113#4,2:648\n*S KotlinDebug\n*F\n+ 1 PosterModel.kt\ncom/auralys/desktop/poster/PosterState\n*L\n311#1:548\n311#1:549,2\n314#1:551\n314#1:552,2\n315#1:554\n315#1:555,2\n327#1:563\n327#1:564,2\n341#1:581\n341#1:582,2\n346#1:584\n346#1:585,2\n349#1:587\n349#1:588,2\n377#1:623\n377#1:624,2\n442#1:629\n442#1:630,2\n463#1:650\n463#1:651,2\n321#1:557\n321#1:558,2\n407#1:626\n407#1:627,2\n324#1:560\n324#1:561,2\n330#1:566\n330#1:567,2\n333#1:569\n333#1:570,2\n336#1:572\n336#1:573,2\n337#1:575\n337#1:576,2\n338#1:578\n338#1:579,2\n352#1:590\n352#1:591,2\n355#1:593\n355#1:594,2\n358#1:596\n358#1:597,2\n361#1:599\n361#1:600,2\n364#1:602\n364#1:603,2\n367#1:605\n367#1:606,2\n370#1:608\n370#1:609,2\n373#1:611\n373#1:612,2\n374#1:614\n374#1:615,2\n375#1:617\n375#1:618,2\n376#1:620\n376#1:621,2\n445#1:632\n445#1:633,2\n448#1:635\n448#1:636,2\n451#1:638\n451#1:639,2\n454#1:641\n454#1:642,2\n457#1:644\n457#1:645,2\n460#1:647\n460#1:648,2\n*E\n"])
public class PosterState {
   public final val songs: SnapshotStateList<PosterSong> = SnapshotStateKt.mutableStateListOf()
   public final val covers: SnapshotStateMap<String, ImageBitmap> = SnapshotStateKt.mutableStateMapOf()
   public final val tints: SnapshotStateMap<String, Color> = SnapshotStateKt.mutableStateMapOf()

   public final var photo: PosterPhoto? by SnapshotStateKt.mutableStateOf$default(null, null, 2, null)
      public final get() {
         return (this.photo$delegate as State).getValue() as PosterPhoto;
      }

      public final set(<set-?>) {
         this.photo$delegate.setValue(var1);
      }


   public final var cutout: CutoutPhase by SnapshotStateKt.mutableStateOf$default(CutoutPhase.NONE, null, 2, null)
      public final get() {
         return (this.cutout$delegate as State).getValue() as CutoutPhase;
      }

      public final set(<set-?>) {
         this.cutout$delegate.setValue(var1);
      }


   public final var layout: PosterLayout by SnapshotStateKt.mutableStateOf$default(PosterLayout.ORBIT, null, 2, null)
      public final get() {
         return (this.layout$delegate as State).getValue() as PosterLayout;
      }

      public final set(<set-?>) {
         this.layout$delegate.setValue(var1);
      }


   public final val poses: SnapshotStateList<CardPose> = SnapshotStateKt.mutableStateListOf()

   public final var selected: Int by SnapshotIntStateKt.mutableIntStateOf(-1)
      public final get() {
         return (this.selected$delegate as IntState).getIntValue();
      }

      public final set(<set-?>) {
         this.selected$delegate.setIntValue(var1);
      }


   public final var glow: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(0.6F)
      public final get() {
         return (this.glow$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.glow$delegate.setFloatValue(var1);
      }


   public final var glowTint: Color? by SnapshotStateKt.mutableStateOf$default(null, null, 2, null)
      public final get() {
         return (this.glowTint$delegate as State).getValue() as Color;
      }

      public final set(<set-?>) {
         this.glowTint$delegate.setValue(var1);
      }


   public final var dim: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(0.12F)
      public final get() {
         return (this.dim$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.dim$delegate.setFloatValue(var1);
      }


   public final var blur: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0F)
      public final get() {
         return (this.blur$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.blur$delegate.setFloatValue(var1);
      }


   public final var photoZoom: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(1.0F)
      public final get() {
         return (this.photoZoom$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.photoZoom$delegate.setFloatValue(var1);
      }


   public final var photoPanX: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0F)
      public final get() {
         return (this.photoPanX$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.photoPanX$delegate.setFloatValue(var1);
      }


   public final var photoPanY: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0F)
      public final get() {
         return (this.photoPanY$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.photoPanY$delegate.setFloatValue(var1);
      }


   public final var showMark: Boolean by SnapshotStateKt.mutableStateOf$default(true, null, 2, null)
      public final get() {
         return (this.showMark$delegate as State).getValue() as java.lang.Boolean;
      }

      public final set(<set-?>) {
         this.showMark$delegate.setValue(var1);
      }


   public final var material: CardMaterial by SnapshotStateKt.mutableStateOf$default(CardMaterial.ASAP, null, 2, null)
      public final get() {
         return (this.material$delegate as State).getValue() as CardMaterial;
      }

      public final set(<set-?>) {
         this.material$delegate.setValue(var1);
      }


   public final var materialCustom: Boolean by SnapshotStateKt.mutableStateOf$default(false, null, 2, null)
      public final get() {
         return (this.materialCustom$delegate as State).getValue() as java.lang.Boolean;
      }

      public final set(<set-?>) {
         this.materialCustom$delegate.setValue(var1);
      }


   public final var cardPerspective: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(0.5F)
      public final get() {
         return (this.cardPerspective$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.cardPerspective$delegate.setFloatValue(var1);
      }


   public final var cardThickness: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(0.4F)
      public final get() {
         return (this.cardThickness$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.cardThickness$delegate.setFloatValue(var1);
      }


   public final var cardFrost: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(0.6F)
      public final get() {
         return (this.cardFrost$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.cardFrost$delegate.setFloatValue(var1);
      }


   public final var cardOpacity: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(0.85F)
      public final get() {
         return (this.cardOpacity$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.cardOpacity$delegate.setFloatValue(var1);
      }


   public final var cardCorner: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(0.5F)
      public final get() {
         return (this.cardCorner$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.cardCorner$delegate.setFloatValue(var1);
      }


   public final var cardGloss: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(0.5F)
      public final get() {
         return (this.cardGloss$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.cardGloss$delegate.setFloatValue(var1);
      }


   public final var cardDof: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(0.25F)
      public final get() {
         return (this.cardDof$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.cardDof$delegate.setFloatValue(var1);
      }


   public final var shadowStrength: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(0.6F)
      public final get() {
         return (this.shadowStrength$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.shadowStrength$delegate.setFloatValue(var1);
      }


   public final var shadowBlur: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(0.5F)
      public final get() {
         return (this.shadowBlur$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.shadowBlur$delegate.setFloatValue(var1);
      }


   public final var shadowDistance: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(0.5F)
      public final get() {
         return (this.shadowDistance$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.shadowDistance$delegate.setFloatValue(var1);
      }


   public final var shadowAngle: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(115.0F)
      public final get() {
         return (this.shadowAngle$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.shadowAngle$delegate.setFloatValue(var1);
      }


   public final var shadowTone: ShadowTone by SnapshotStateKt.mutableStateOf$default(ShadowTone.NETRAL, null, 2, null)
      public final get() {
         return (this.shadowTone$delegate as State).getValue() as ShadowTone;
      }

      public final set(<set-?>) {
         this.shadowTone$delegate.setValue(var1);
      }


   public final val stickers: SnapshotStateList<PosterSticker> = SnapshotStateKt.mutableStateListOf()
   public final val stickerImages: SnapshotStateMap<String, ImageBitmap> = SnapshotStateKt.mutableStateMapOf()

   public final var selectedSticker: Int by SnapshotIntStateKt.mutableIntStateOf(-1)
      public final get() {
         return (this.selectedSticker$delegate as IntState).getIntValue();
      }

      public final set(<set-?>) {
         this.selectedSticker$delegate.setIntValue(var1);
      }


   private final var nextStickerId: Int = 1

   public final var grade: PosterGrade by SnapshotStateKt.mutableStateOf$default(PosterGrade.HANGAT, null, 2, null)
      public final get() {
         return (this.grade$delegate as State).getValue() as PosterGrade;
      }

      public final set(<set-?>) {
         this.grade$delegate.setValue(var1);
      }


   public final var fxBloom: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(0.55F)
      public final get() {
         return (this.fxBloom$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.fxBloom$delegate.setFloatValue(var1);
      }


   public final var fxLeak: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(0.7F)
      public final get() {
         return (this.fxLeak$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.fxLeak$delegate.setFloatValue(var1);
      }


   public final var fxStreak: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(0.6F)
      public final get() {
         return (this.fxStreak$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.fxStreak$delegate.setFloatValue(var1);
      }


   public final var fxSparkle: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(0.6F)
      public final get() {
         return (this.fxSparkle$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.fxSparkle$delegate.setFloatValue(var1);
      }


   public final var fxGrain: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0F)
      public final get() {
         return (this.fxGrain$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.fxGrain$delegate.setFloatValue(var1);
      }


   public final var fxRim: Float by PrimitiveSnapshotStateKt.mutableFloatStateOf(0.8F)
      public final get() {
         return (this.fxRim$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.fxRim$delegate.setFloatValue(var1);
      }


   public final var preset: PosterFxPreset? by SnapshotStateKt.mutableStateOf$default(PosterFxPreset.SINEMA, null, 2, null)
      public final get() {
         return (this.preset$delegate as State).getValue() as PosterFxPreset;
      }

      public final set(<set-?>) {
         this.preset$delegate.setValue(var1);
      }


   public fun applyMaterial(m: CardMaterial) {
      switch (PosterState.WhenMappings.$EnumSwitchMapping$0[m.ordinal()]) {
         case 1:
            this.setGlass(0.6F, 0.85F, 0.5F);
            break;
         case 2:
            this.setGlass(0.35F, 0.45F, 0.7F);
            break;
         case 3:
            this.setGlass(0.8F, 0.7F, 0.4F);
            break;
         case 4:
            this.setGlass(0.1F, 0.97F, 0.3F);
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      this.setMaterial(m);
   }

   private fun setGlass(frost: Float, opacity: Float, gloss: Float) {
      this.setCardFrost(frost);
      this.setCardOpacity(opacity);
      this.setCardGloss(gloss);
   }

   public fun addSticker(kind: StickerKind, imageKey: String? = null): Int {
      if (this.stickers.size() >= 30) {
         return -1;
      } else if (kind != StickerKind.CUSTOM || imageKey != null && this.stickerImages.containsKey(imageKey)) {
         val n: Int = this.stickers.size();
         this.stickers
            .add(
               new PosterSticker(
                  this.nextStickerId++, kind, 540.0F + (float)(n % 5 - 2) * 48.0F, 780.0F + (float)(n % 5) * 36.0F, 0.0F, 0.0F, false, imageKey, 112, null
               )
            );
         this.setSelected(-1);
         this.setSelectedSticker(CollectionsKt.getLastIndex(this.stickers as java.util.List));
         return CollectionsKt.getLastIndex(this.stickers as java.util.List);
      } else {
         return -1;
      }
   }

   public fun removeSticker(index: Int) {
      if (0 <= index && index < (this.stickers as java.util.Collection).size()) {
         this.stickers.remove(index);
         this.setSelectedSticker(-1);
      }
   }

   public fun duplicateSticker(index: Int): Int {
      val var10000: PosterSticker = CollectionsKt.getOrNull(this.stickers as java.util.List, index) as PosterSticker;
      if (var10000 == null) {
         return -1;
      } else if (this.stickers.size() >= 30) {
         return -1;
      } else {
         this.stickers
            .add(
               PosterSticker.copy$default(
                  var10000,
                  this.nextStickerId++,
                  null,
                  RangesKt.coerceAtMost(var10000.getX() + 56.0F, 1060.0F),
                  RangesKt.coerceAtMost(var10000.getY() + 56.0F, 1900.0F),
                  0.0F,
                  0.0F,
                  false,
                  null,
                  242,
                  null
               )
            );
         this.setSelected(-1);
         this.setSelectedSticker(CollectionsKt.getLastIndex(this.stickers as java.util.List));
         return CollectionsKt.getLastIndex(this.stickers as java.util.List);
      }
   }

   public fun applyPreset(p: PosterFxPreset) {
      switch (PosterState.WhenMappings.$EnumSwitchMapping$1[p.ordinal()]) {
         case 1:
            this.setFx(PosterGrade.HANGAT, 0.55F, 0.7F, 0.6F, 0.6F, 0.0F, 0.8F);
            break;
         case 2:
            this.setFx(PosterGrade.FILM, 0.35F, 0.5F, 0.25F, 0.3F, 0.5F, 0.4F);
            break;
         case 3:
            this.setFx(PosterGrade.ASLI, 0.15F, 0.2F, 0.0F, 0.25F, 0.0F, 0.3F);
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      this.setPreset(p);
   }

   private fun setFx(g: PosterGrade, bloom: Float, leak: Float, streak: Float, sparkle: Float, grain: Float, rim: Float) {
      this.setGrade(g);
      this.setFxBloom(bloom);
      this.setFxLeak(leak);
      this.setFxStreak(streak);
      this.setFxSparkle(sparkle);
      this.setFxGrain(grain);
      this.setFxRim(rim);
   }

   public fun setSongs(list: List<PosterSong>) {
      this.songs.clear();
      this.songs.addAll(CollectionsKt.take(list, 5));
      this.applyLayout(this.getLayout());
   }

   public fun applyLayout(l: PosterLayout) {
      this.setLayout(l);
      this.poses.clear();
      this.poses.addAll(PosterLayouts.INSTANCE.poses(l, this.songs.size()));
      this.setSelected(-1);
   }
}
