/*    */ package net.minecraft.util.collection;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.function.ToIntFunction;
/*    */ import net.minecraft.util.Util;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Weighting
/*    */ {
/*    */   public static <T> int getWeightSum(List<T> pool, ToIntFunction<T> weightGetter) {
/* 14 */     long l = 0L;
/*    */     
/* 16 */     for (T object : pool) {
/* 17 */       l += weightGetter.applyAsInt(object);
/*    */     }
/*    */     
/* 20 */     if (l > 2147483647L) {
/* 21 */       throw new IllegalArgumentException("Sum of weights must be <= 2147483647");
/*    */     }
/* 23 */     return (int)l;
/*    */   }
/*    */ 
/*    */   
/*    */   public static <T> Optional<T> getRandom(Random random, List<T> pool, int totalWeight, ToIntFunction<T> weightGetter) {
/* 28 */     if (totalWeight < 0)
/* 29 */       throw (IllegalArgumentException)Util.getFatalOrPause(new IllegalArgumentException("Negative total weight in getRandomItem")); 
/* 30 */     if (totalWeight == 0) {
/* 31 */       return Optional.empty();
/*    */     }
/* 33 */     int i = random.nextInt(totalWeight);
/* 34 */     return getAt(pool, i, weightGetter);
/*    */   }
/*    */ 
/*    */   
/*    */   public static <T> Optional<T> getAt(List<T> pool, int totalWeight, ToIntFunction<T> weightGetter) {
/* 39 */     for (T object : pool) {
/* 40 */       totalWeight -= weightGetter.applyAsInt(object);
/* 41 */       if (totalWeight < 0) {
/* 42 */         return Optional.of(object);
/*    */       }
/*    */     } 
/*    */     
/* 46 */     return Optional.empty();
/*    */   }
/*    */   
/*    */   public static <T> Optional<T> getRandom(Random random, List<T> pool, ToIntFunction<T> weightGetter) {
/* 50 */     return getRandom(random, pool, getWeightSum(pool, weightGetter), weightGetter);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\collection\Weighting.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */