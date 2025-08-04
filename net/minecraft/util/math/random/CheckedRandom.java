/*    */ package net.minecraft.util.math.random;
/*    */ 
/*    */ import com.google.common.annotations.VisibleForTesting;
/*    */ import java.util.concurrent.atomic.AtomicLong;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.thread.LockHelper;
/*    */ 
/*    */ 
/*    */ public class CheckedRandom
/*    */   implements BaseRandom
/*    */ {
/*    */   private static final int INT_BITS = 48;
/*    */   private static final long SEED_MASK = 281474976710655L;
/*    */   private static final long MULTIPLIER = 25214903917L;
/*    */   private static final long INCREMENT = 11L;
/*    */   private final AtomicLong seed;
/*    */   private final GaussianGenerator gaussianGenerator;
/*    */   
/*    */   public CheckedRandom(long seed) {
/* 20 */     this.seed = new AtomicLong(); this.gaussianGenerator = new GaussianGenerator(this); setSeed(seed);
/*    */   }
/*    */ 
/*    */   
/*    */   public Random split() {
/* 25 */     return new CheckedRandom(nextLong());
/*    */   }
/*    */ 
/*    */   
/*    */   public RandomSplitter nextSplitter() {
/* 30 */     return new Splitter(nextLong());
/*    */   }
/*    */ 
/*    */   
/*    */   public void setSeed(long seed) {
/* 35 */     if (!this.seed.compareAndSet(this.seed.get(), (seed ^ 0x5DEECE66DL) & 0xFFFFFFFFFFFFL)) {
/* 36 */       throw LockHelper.crash("LegacyRandomSource", null);
/*    */     }
/* 38 */     this.gaussianGenerator.reset();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int next(int bits) {
/* 44 */     long l = this.seed.get();
/* 45 */     long m = l * 25214903917L + 11L & 0xFFFFFFFFFFFFL;
/* 46 */     if (!this.seed.compareAndSet(l, m)) {
/* 47 */       throw LockHelper.crash("LegacyRandomSource", null);
/*    */     }
/* 49 */     return (int)(m >> 48 - bits);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public double nextGaussian() {
/* 55 */     return this.gaussianGenerator.next();
/*    */   }
/*    */   
/*    */   public static class Splitter implements RandomSplitter {
/*    */     private final long seed;
/*    */     
/*    */     public Splitter(long seed) {
/* 62 */       this.seed = seed;
/*    */     }
/*    */ 
/*    */     
/*    */     public Random split(int x, int y, int z) {
/* 67 */       long l = MathHelper.hashCode(x, y, z);
/* 68 */       long m = l ^ this.seed;
/* 69 */       return new CheckedRandom(m);
/*    */     }
/*    */ 
/*    */     
/*    */     public Random split(String seed) {
/* 74 */       int i = seed.hashCode();
/* 75 */       return new CheckedRandom(i ^ this.seed);
/*    */     }
/*    */ 
/*    */     
/*    */     public Random split(long seed) {
/* 80 */       return new CheckedRandom(seed);
/*    */     }
/*    */ 
/*    */     
/*    */     @VisibleForTesting
/*    */     public void addDebugInfo(StringBuilder info) {
/* 86 */       info.append("LegacyPositionalRandomFactory{").append(this.seed).append("}");
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\random\CheckedRandom.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */