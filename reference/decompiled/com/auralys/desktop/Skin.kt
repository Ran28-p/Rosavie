package com.auralys.desktop

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

@Immutable
public class Skin(dark: Boolean,
   bg: Color,
   side: Color,
   sheet: Color,
   sheetAlt: Color,
   sheet3: Color,
   text: Color,
   muted: Color,
   faint: Color,
   onInk: Color,
   hairline: Color,
   hover: Color,
   press: Color,
   select: Color,
   danger: Color
) : Skin(dark, bg, side, sheet, sheetAlt, sheet3, text, muted, faint, onInk, hairline, hover, press, select, danger) {
   public final val dark: Boolean
   public final val bg: Color
   public final val side: Color
   public final val sheet: Color
   public final val sheetAlt: Color
   public final val sheet3: Color
   public final val text: Color
   public final val muted: Color
   public final val faint: Color
   public final val onInk: Color
   public final val hairline: Color
   public final val hover: Color
   public final val press: Color
   public final val select: Color
   public final val danger: Color

   public final val ink: Color
      public final get() {
         return this.text;
      }


   fun Skin(
      dark: Boolean,
      bg: Long,
      side: Long,
      sheet: Long,
      sheetAlt: Long,
      sheet3: Long,
      text: Long,
      muted: Long,
      faint: Long,
      onInk: Long,
      hairline: Long,
      hover: Long,
      press: Long,
      select: Long,
      danger: Long
   ) {
      this.dark = dark;
      this.bg = bg;
      this.side = side;
      this.sheet = sheet;
      this.sheetAlt = sheetAlt;
      this.sheet3 = sheet3;
      this.text = text;
      this.muted = muted;
      this.faint = faint;
      this.onInk = onInk;
      this.hairline = hairline;
      this.hover = hover;
      this.press = press;
      this.select = select;
      this.danger = danger;
   }
}
