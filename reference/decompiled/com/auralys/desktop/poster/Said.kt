package com.auralys.desktop.poster

private class Said(text: String, error: Boolean, label: String?, action: (() -> Unit)?) {
   public final val text: String
   public final val error: Boolean
   public final val label: String?
   public final val action: (() -> Unit)?

   init {
      this.text = text;
      this.error = error;
      this.label = label;
      this.action = action;
   }
}
