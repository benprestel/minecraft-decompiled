/*    */ package net.minecraft.util.math;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.ints.Int2DoubleRBTreeMap;
/*    */ import it.unimi.dsi.fastutil.ints.Int2DoubleSortedMap;
/*    */ import it.unimi.dsi.fastutil.ints.Int2DoubleSortedMaps;
/*    */ import java.util.Comparator;
/*    */ import java.util.Map;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Quantiles
/*    */ {
/*    */   public static final com.google.common.math.Quantiles.ScaleAndIndexes QUANTILE_POINTS = com.google.common.math.Quantiles.scale(100).indexes(new int[] { 50, 75, 90, 99 });
/*    */   
/*    */   public static Map<Integer, Double> create(long[] values) {
/* 18 */     return (values.length == 0) ? Map.<Integer, Double>of() : reverseMap(QUANTILE_POINTS.compute(values));
/*    */   }
/*    */   
/*    */   public static Map<Integer, Double> create(double[] values) {
/* 22 */     return (values.length == 0) ? Map.<Integer, Double>of() : reverseMap(QUANTILE_POINTS.compute(values));
/*    */   }
/*    */   
/*    */   private static Map<Integer, Double> reverseMap(Map<Integer, Double> map) {
/* 26 */     Int2DoubleSortedMap int2DoubleSortedMap = (Int2DoubleSortedMap)Util.make(new Int2DoubleRBTreeMap(Comparator.reverseOrder()), reversedMap -> reversedMap.putAll(map));
/* 27 */     return (Map<Integer, Double>)Int2DoubleSortedMaps.unmodifiable(int2DoubleSortedMap);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\Quantiles.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */