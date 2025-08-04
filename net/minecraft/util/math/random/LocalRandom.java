/*    */ package net.minecraft.util.math.random;
/*    */ 
/*    */ 
/*    */ public class LocalRandom
/*    */   implements BaseRandom
/*    */ {
/*    */   private static final int INT_BITS = 48;
/*    */   private static final long SEED_MASK = 281474976710655L;
/*    */   private static final long MULTIPLIER = 25214903917L;
/*    */   private static final long INCREMENT = 11L;
/*    */   private long seed;
/*    */   private final GaussianGenerator gaussianGenerator;
/*    */   
/*    */   public LocalRandom(long seed) {
/* 15 */     this.gaussianGenerator = new GaussianGenerator(this); setSeed(seed);
/*    */   }
/*    */ 
/*    */   
/*    */   public Random split() {
/* 20 */     return new LocalRandom(nextLong());
/*    */   }
/*    */ 
/*    */   
/*    */   public RandomSplitter nextSplitter() {
/* 25 */     return new CheckedRandom.Splitter(nextLong());
/*    */   }
/*    */ 
/*    */   
/*    */   public void setSeed(long seed) {
/* 30 */     this.seed = (seed ^ 0x5DEECE66DL) & 0xFFFFFFFFFFFFL;
/* 31 */     this.gaussianGenerator.reset();
/*    */   }
/*    */ 
/*    */   
/*    */   public int next(int bits) {
/* 36 */     long l = this.seed * 25214903917L + 11L & 0xFFFFFFFFFFFFL;
/* 37 */     this.seed = l;
/* 38 */     return (int)(l >> 48 - bits);
/*    */   }
/*    */ 
/*    */   
/*    */   public double nextGaussian() {
/* 43 */     return this.gaussianGenerator.next();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\random\LocalRandom.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */