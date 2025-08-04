/*    */ package net.minecraft.stat;
/*    */ import java.text.DecimalFormat;
/*    */ import java.text.DecimalFormatSymbols;
/*    */ import java.text.NumberFormat;
/*    */ import java.util.Locale;
/*    */ import java.util.Objects;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public interface StatFormatter {
/*    */   public static final DecimalFormat DECIMAL_FORMAT;
/* 11 */   public static final StatFormatter DEFAULT = NumberFormat.getIntegerInstance(Locale.US)::format; public static final StatFormatter DIVIDE_BY_TEN; static { DECIMAL_FORMAT = (DecimalFormat)Util.make(new DecimalFormat("########0.00"), decimalFormat -> decimalFormat.setDecimalFormatSymbols(DecimalFormatSymbols.getInstance(Locale.ROOT))); Objects.requireNonNull(NumberFormat.getIntegerInstance(Locale.US)); }
/*    */    public static final StatFormatter DISTANCE; public static final StatFormatter TIME;
/*    */   static {
/* 14 */     DIVIDE_BY_TEN = (i -> DECIMAL_FORMAT.format(i * 0.1D)); DISTANCE = (cm -> { double d = cm / 100.0D; double e = d / 1000.0D; return (e > 0.5D) ? (DECIMAL_FORMAT.format(e) + " km") : ((d > 0.5D) ? (DECIMAL_FORMAT.format(d) + " m") : ("" + cm + " cm")); }); TIME = (ticks -> {
/*    */         double d = ticks / 20.0D;
/*    */         double e = d / 60.0D;
/*    */         double f = e / 60.0D;
/*    */         double g = f / 24.0D;
/*    */         double h = g / 365.0D;
/*    */         return (h > 0.5D) ? (DECIMAL_FORMAT.format(h) + " y") : ((g > 0.5D) ? (DECIMAL_FORMAT.format(g) + " d") : ((f > 0.5D) ? (DECIMAL_FORMAT.format(f) + " h") : ((e > 0.5D) ? (DECIMAL_FORMAT.format(e) + " min") : ("" + d + " s"))));
/*    */       });
/*    */   }
/*    */   
/*    */   String format(int paramInt);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\stat\StatFormatter.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */