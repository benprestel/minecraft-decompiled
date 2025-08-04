/*    */ package net.minecraft.util.math.random;
/*    */ 
/*    */ import java.util.concurrent.atomic.AtomicLong;
/*    */ 
/*    */ 
/*    */ @Deprecated
/*    */ public class ThreadSafeRandom
/*    */   implements BaseRandom
/*    */ {
/*    */   private static final int INT_BITS = 48;
/*    */   private static final long SEED_MASK = 281474976710655L;
/*    */   private static final long MULTIPLIER = 25214903917L;
/*    */   private static final long INCREMENT = 11L;
/*    */   private final AtomicLong seed;
/*    */   private final GaussianGenerator gaussianGenerator;
/*    */   
/*    */   public ThreadSafeRandom(long seed) {
/* 18 */     this.seed = new AtomicLong(); this.gaussianGenerator = new GaussianGenerator(this); setSeed(seed);
/*    */   }
/*    */ 
/*    */   
/*    */   public Random split() {
/* 23 */     return new ThreadSafeRandom(nextLong());
/*    */   }
/*    */ 
/*    */   
/*    */   public RandomSplitter nextSplitter() {
/* 28 */     return new CheckedRandom.Splitter(nextLong());
/*    */   }
/*    */ 
/*    */   
/*    */   public void setSeed(long seed) {
/* 33 */     this.seed.set((seed ^ 0x5DEECE66DL) & 0xFFFFFFFFFFFFL);
/*    */   }
/*    */ 
/*    */   
/*    */   public int next(int bits) {
/*    */     long l;
/*    */     long m;
/*    */     do {
/* 41 */       l = this.seed.get();
/* 42 */       m = l * 25214903917L + 11L & 0xFFFFFFFFFFFFL;
/* 43 */     } while (!this.seed.compareAndSet(l, m));
/*    */     
/* 45 */     return (int)(m >>> 48 - bits);
/*    */   }
/*    */ 
/*    */   
/*    */   public double nextGaussian() {
/* 50 */     return this.gaussianGenerator.next();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\random\ThreadSafeRandom.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */