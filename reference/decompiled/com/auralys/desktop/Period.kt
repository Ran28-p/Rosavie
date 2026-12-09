package com.auralys.desktop

private class Period(label: String, days: Int?, year: Int?) {
   public final val label: String
   public final val days: Int?
   public final val year: Int?

   init {
      this.label = label;
      this.days = days;
      this.year = year;
   }
}
