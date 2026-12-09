package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public object PosterStyleEdit {
   public fun value(state: PosterState, s: CardSlider): Float {
      var var10000: Float;
      switch (PosterStyleEdit.WhenMappings.$EnumSwitchMapping$0[s.ordinal()]) {
         case 1:
            var10000 = state.getCardPerspective();
            break;
         case 2:
            var10000 = state.getCardThickness();
            break;
         case 3:
            var10000 = state.getCardFrost();
            break;
         case 4:
            var10000 = state.getCardOpacity();
            break;
         case 5:
            var10000 = state.getCardCorner();
            break;
         case 6:
            var10000 = state.getCardGloss();
            break;
         case 7:
            var10000 = state.getCardDof();
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      return var10000;
   }

   public fun setSlider(state: PosterState, s: CardSlider, v: Float) {
      val x: Float = RangesKt.coerceIn(v, 0.0F, 1.0F);
      switch (PosterStyleEdit.WhenMappings.$EnumSwitchMapping$0[s.ordinal()]) {
         case 1:
            state.setCardPerspective(x);
            break;
         case 2:
            state.setCardThickness(x);
            break;
         case 3:
            state.setCardFrost(x);
            break;
         case 4:
            state.setCardOpacity(x);
            break;
         case 5:
            state.setCardCorner(x);
            break;
         case 6:
            state.setCardGloss(x);
            break;
         case 7:
            state.setCardDof(x);
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      if (s === CardSlider.KACA_BURAM || s === CardSlider.KEKERUHAN || s === CardSlider.PANTULAN) {
         state.setMaterialCustom(true);
      }
   }

   public fun value(state: PosterState, s: ShadowSlider): Float {
      var var10000: Float;
      switch (PosterStyleEdit.WhenMappings.$EnumSwitchMapping$1[s.ordinal()]) {
         case 1:
            var10000 = state.getShadowStrength();
            break;
         case 2:
            var10000 = state.getShadowBlur();
            break;
         case 3:
            var10000 = state.getShadowDistance();
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      return var10000;
   }

   public fun setSlider(state: PosterState, s: ShadowSlider, v: Float) {
      val x: Float = RangesKt.coerceIn(v, 0.0F, 1.0F);
      switch (PosterStyleEdit.WhenMappings.$EnumSwitchMapping$1[s.ordinal()]) {
         case 1:
            state.setShadowStrength(x);
            break;
         case 2:
            state.setShadowBlur(x);
            break;
         case 3:
            state.setShadowDistance(x);
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   public fun setShadowAngle(state: PosterState, degrees: Float) {
      var d: Float = degrees % 360.0F;
      if (degrees % 360.0F < 0.0F) {
         d += 360.0F;
      }

      state.setShadowAngle(d);
   }

   public fun setShadowTone(state: PosterState, t: ShadowTone) {
      state.setShadowTone(t);
   }

   public fun setMaterial(state: PosterState, m: CardMaterial) {
      state.applyMaterial(m);
      state.setMaterialCustom(false);
   }

   public fun isLit(state: PosterState, m: CardMaterial): Boolean {
      return !state.getMaterialCustom() && state.getMaterial() === m;
   }

   public fun reset(state: PosterState) {
      val d: PosterState = new PosterState();
      this.setMaterial(state, d.getMaterial());
      state.setCardPerspective(d.getCardPerspective());
      state.setCardThickness(d.getCardThickness());
      state.setCardCorner(d.getCardCorner());
      state.setCardDof(d.getCardDof());
      state.setShadowStrength(d.getShadowStrength());
      state.setShadowBlur(d.getShadowBlur());
      state.setShadowDistance(d.getShadowDistance());
      state.setShadowAngle(d.getShadowAngle());
      state.setShadowTone(d.getShadowTone());
   }
}
