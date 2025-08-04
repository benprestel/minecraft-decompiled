/*     */ package net.minecraft.util.math.random;
/*     */ 
/*     */ import io.netty.util.internal.ThreadLocalRandom;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface Random
/*     */ {
/*     */   @Deprecated
/*     */   public static final double field_38930 = 2.297D;
/*     */   
/*     */   static Random create() {
/*  36 */     return create(RandomSeed.getSeed());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   static Random createThreadSafe() {
/*  47 */     return new ThreadSafeRandom(RandomSeed.getSeed());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static Random create(long seed) {
/*  55 */     return new CheckedRandom(seed);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static Random createLocal() {
/*  63 */     return new LocalRandom(ThreadLocalRandom.current().nextLong());
/*     */   }
/*     */   
/*     */   Random split();
/*     */   
/*     */   RandomSplitter nextSplitter();
/*     */   
/*     */   void setSeed(long paramLong);
/*     */   
/*     */   int nextInt();
/*     */   
/*     */   int nextInt(int paramInt);
/*     */   
/*     */   default int nextBetween(int min, int max) {
/*  77 */     return nextInt(max - min + 1) + min;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   long nextLong();
/*     */ 
/*     */   
/*     */   boolean nextBoolean();
/*     */ 
/*     */   
/*     */   float nextFloat();
/*     */ 
/*     */   
/*     */   double nextDouble();
/*     */ 
/*     */   
/*     */   double nextGaussian();
/*     */ 
/*     */   
/*     */   default double nextTriangular(double mode, double deviation) {
/*  98 */     return mode + deviation * (nextDouble() - nextDouble());
/*     */   }
/*     */   
/*     */   default float nextTriangular(float mode, float deviation) {
/* 102 */     return mode + deviation * (nextFloat() - nextFloat());
/*     */   }
/*     */   
/*     */   default void skip(int count) {
/* 106 */     for (int i = 0; i < count; i++) {
/* 107 */       nextInt();
/*     */     }
/*     */   }
/*     */   
/*     */   default int nextBetweenExclusive(int min, int max) {
/* 112 */     if (min >= max) {
/* 113 */       throw new IllegalArgumentException("bound - origin is non positive");
/*     */     }
/* 115 */     return min + nextInt(max - min);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\random\Random.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */