/*    */ package net.minecraft.util.math.random;
/*    */ 
/*    */ public interface BaseRandom
/*    */   extends Random {
/*    */   public static final float FLOAT_MULTIPLIER = 5.9604645E-8F;
/*    */   public static final double DOUBLE_MULTIPLIER = 1.1102230246251565E-16D;
/*    */   
/*    */   int next(int paramInt);
/*    */   
/*    */   default int nextInt() {
/* 11 */     return next(32);
/*    */   }
/*    */   default int nextInt(int bound) {
/*    */     int i;
/*    */     int j;
/* 16 */     if (bound <= 0)
/* 17 */       throw new IllegalArgumentException("Bound must be positive"); 
/* 18 */     if ((bound & bound - 1) == 0) {
/* 19 */       return (int)(bound * next(31) >> 31L);
/*    */     }
/*    */ 
/*    */     
/*    */     do {
/* 24 */       i = next(31);
/* 25 */       j = i % bound;
/* 26 */     } while (i - j + bound - 1 < 0);
/*    */     
/* 28 */     return j;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   default long nextLong() {
/* 34 */     int i = next(32);
/* 35 */     int j = next(32);
/* 36 */     long l = i << 32L;
/* 37 */     return l + j;
/*    */   }
/*    */ 
/*    */   
/*    */   default boolean nextBoolean() {
/* 42 */     return (next(1) != 0);
/*    */   }
/*    */ 
/*    */   
/*    */   default float nextFloat() {
/* 47 */     return next(24) * 5.9604645E-8F;
/*    */   }
/*    */ 
/*    */   
/*    */   default double nextDouble() {
/* 52 */     int i = next(26);
/* 53 */     int j = next(27);
/* 54 */     long l = (i << 27L) + j;
/* 55 */     return l * 1.1102230246251565E-16D;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\random\BaseRandom.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */