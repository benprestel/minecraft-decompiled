/*     */ package net.minecraft.util.math.random;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.mojang.serialization.Codec;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Xoroshiro128PlusPlusRandom
/*     */   implements Random
/*     */ {
/*     */   private static final float FLOAT_MULTIPLIER = 5.9604645E-8F;
/*     */   private static final double DOUBLE_MULTIPLIER = 1.1102230246251565E-16D;
/*     */   public static final Codec<Xoroshiro128PlusPlusRandom> CODEC;
/*     */   private Xoroshiro128PlusPlusRandomImpl implementation;
/*     */   private final GaussianGenerator gaussianGenerator;
/*     */   
/*     */   public Xoroshiro128PlusPlusRandom(long seed) {
/*  21 */     this.gaussianGenerator = new GaussianGenerator(this); this.implementation = new Xoroshiro128PlusPlusRandomImpl(RandomSeed.createXoroshiroSeed(seed));
/*     */   }
/*     */   
/*     */   public Xoroshiro128PlusPlusRandom(RandomSeed.XoroshiroSeed seed) {
/*  25 */     this.gaussianGenerator = new GaussianGenerator(this); this.implementation = new Xoroshiro128PlusPlusRandomImpl(seed);
/*     */   }
/*     */   
/*     */   public Xoroshiro128PlusPlusRandom(long seedLo, long seedHi) {
/*  29 */     this.gaussianGenerator = new GaussianGenerator(this); this.implementation = new Xoroshiro128PlusPlusRandomImpl(seedLo, seedHi);
/*     */   }
/*     */   
/*     */   private Xoroshiro128PlusPlusRandom(Xoroshiro128PlusPlusRandomImpl implementation) {
/*  33 */     this.gaussianGenerator = new GaussianGenerator(this); this.implementation = implementation;
/*     */   }
/*     */ 
/*     */   
/*     */   public Random split() {
/*  38 */     return new Xoroshiro128PlusPlusRandom(this.implementation.next(), this.implementation.next());
/*     */   }
/*     */ 
/*     */   
/*     */   public RandomSplitter nextSplitter() {
/*  43 */     return new Splitter(this.implementation.next(), this.implementation.next());
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSeed(long seed) {
/*  48 */     this.implementation = new Xoroshiro128PlusPlusRandomImpl(RandomSeed.createXoroshiroSeed(seed));
/*  49 */     this.gaussianGenerator.reset();
/*     */   }
/*     */ 
/*     */   
/*     */   public int nextInt() {
/*  54 */     return (int)this.implementation.next();
/*     */   }
/*     */ 
/*     */   
/*     */   public int nextInt(int bound) {
/*  59 */     if (bound <= 0) {
/*  60 */       throw new IllegalArgumentException("Bound must be positive");
/*     */     }
/*  62 */     long l = Integer.toUnsignedLong(nextInt());
/*  63 */     long m = l * bound;
/*  64 */     long n = m & 0xFFFFFFFFL;
/*  65 */     if (n < bound) {
/*  66 */       for (int i = Integer.remainderUnsigned((bound ^ 0xFFFFFFFF) + 1, bound); n < i; n = m & 0xFFFFFFFFL) {
/*  67 */         l = Integer.toUnsignedLong(nextInt());
/*  68 */         m = l * bound;
/*     */       } 
/*     */     }
/*     */     
/*  72 */     long o = m >> 32L;
/*  73 */     return (int)o;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public long nextLong() {
/*  79 */     return this.implementation.next();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean nextBoolean() {
/*  84 */     return ((this.implementation.next() & 0x1L) != 0L);
/*     */   }
/*     */ 
/*     */   
/*     */   public float nextFloat() {
/*  89 */     return (float)next(24) * 5.9604645E-8F;
/*     */   }
/*     */ 
/*     */   
/*     */   public double nextDouble() {
/*  94 */     return next(53) * 1.1102230246251565E-16D;
/*     */   }
/*     */ 
/*     */   
/*     */   public double nextGaussian() {
/*  99 */     return this.gaussianGenerator.next();
/*     */   }
/*     */ 
/*     */   
/*     */   public void skip(int count) {
/* 104 */     for (int i = 0; i < count; i++) {
/* 105 */       this.implementation.next();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private long next(int bits) {
/* 117 */     return this.implementation.next() >>> 64 - bits;
/*     */   }
/*     */   static {
/*     */     CODEC = Xoroshiro128PlusPlusRandomImpl.CODEC.xmap(implementation -> new Xoroshiro128PlusPlusRandom(implementation), random -> random.implementation);
/*     */   }
/*     */   public static class Splitter implements RandomSplitter { private final long seedLo;
/*     */     
/*     */     public Splitter(long seedLo, long seedHi) {
/* 125 */       this.seedLo = seedLo;
/* 126 */       this.seedHi = seedHi;
/*     */     }
/*     */     private final long seedHi;
/*     */     
/*     */     public Random split(int x, int y, int z) {
/* 131 */       long l = MathHelper.hashCode(x, y, z);
/* 132 */       long m = l ^ this.seedLo;
/* 133 */       return new Xoroshiro128PlusPlusRandom(m, this.seedHi);
/*     */     }
/*     */ 
/*     */     
/*     */     public Random split(String seed) {
/* 138 */       RandomSeed.XoroshiroSeed xoroshiroSeed = RandomSeed.createXoroshiroSeed(seed);
/* 139 */       return new Xoroshiro128PlusPlusRandom(xoroshiroSeed.split(this.seedLo, this.seedHi));
/*     */     }
/*     */ 
/*     */     
/*     */     public Random split(long seed) {
/* 144 */       return new Xoroshiro128PlusPlusRandom(seed ^ this.seedLo, seed ^ this.seedHi);
/*     */     }
/*     */ 
/*     */     
/*     */     @VisibleForTesting
/*     */     public void addDebugInfo(StringBuilder info) {
/* 150 */       info.append("seedLo: ").append(this.seedLo).append(", seedHi: ").append(this.seedHi);
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\random\Xoroshiro128PlusPlusRandom.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */