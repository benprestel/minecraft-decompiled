/*     */ package net.minecraft.util.math.random;
/*     */ 
/*     */ import java.util.function.LongFunction;
/*     */ 
/*     */ public class ChunkRandom extends CheckedRandom {
/*     */   private final Random baseRandom;
/*     */   private int sampleCount;
/*     */   
/*     */   public ChunkRandom(Random baseRandom) {
/*  10 */     super(0L);
/*  11 */     this.baseRandom = baseRandom;
/*     */   }
/*     */   
/*     */   public int getSampleCount() {
/*  15 */     return this.sampleCount;
/*     */   }
/*     */ 
/*     */   
/*     */   public Random split() {
/*  20 */     return this.baseRandom.split();
/*     */   }
/*     */ 
/*     */   
/*     */   public RandomSplitter nextSplitter() {
/*  25 */     return this.baseRandom.nextSplitter();
/*     */   }
/*     */ 
/*     */   
/*     */   public int next(int bits) {
/*  30 */     this.sampleCount++;
/*  31 */     Random random = this.baseRandom; if (random instanceof CheckedRandom) { CheckedRandom checkedRandom = (CheckedRandom)random; return checkedRandom.next(bits); }  return (int)(this.baseRandom.nextLong() >>> 64 - bits);
/*     */   }
/*     */ 
/*     */   
/*     */   public synchronized void setSeed(long seed) {
/*  36 */     if (this.baseRandom == null)
/*  37 */       return;  this.baseRandom.setSeed(seed);
/*     */   }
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
/*     */   public long setPopulationSeed(long worldSeed, int blockX, int blockZ) {
/*  55 */     setSeed(worldSeed);
/*  56 */     long l = nextLong() | 0x1L;
/*  57 */     long m = nextLong() | 0x1L;
/*  58 */     long n = blockX * l + blockZ * m ^ worldSeed;
/*  59 */     setSeed(n);
/*  60 */     return n;
/*     */   }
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
/*     */   public void setDecoratorSeed(long populationSeed, int index, int step) {
/*  76 */     long l = populationSeed + index + (10000 * step);
/*  77 */     setSeed(l);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCarverSeed(long worldSeed, int chunkX, int chunkZ) {
/*  88 */     setSeed(worldSeed);
/*  89 */     long l = nextLong();
/*  90 */     long m = nextLong();
/*  91 */     long n = chunkX * l ^ chunkZ * m ^ worldSeed;
/*  92 */     setSeed(n);
/*     */   }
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
/*     */   public void setRegionSeed(long worldSeed, int regionX, int regionZ, int salt) {
/* 107 */     long l = regionX * 341873128712L + regionZ * 132897987541L + worldSeed + salt;
/* 108 */     setSeed(l);
/*     */   }
/*     */   
/*     */   public static Random getSlimeRandom(int chunkX, int chunkZ, long worldSeed, long scrambler) {
/* 112 */     return Random.create(worldSeed + (chunkX * chunkX * 4987142) + (chunkX * 5947611) + (chunkZ * chunkZ) * 4392871L + (chunkZ * 389711) ^ scrambler);
/*     */   }
/*     */   
/*     */   public enum RandomProvider
/*     */   {
/*     */     LEGACY((String)CheckedRandom::new),
/*     */     XOROSHIRO((String)Xoroshiro128PlusPlusRandom::new);
/*     */     private final LongFunction<Random> provider;
/*     */     
/*     */     RandomProvider(LongFunction<Random> provider) {
/* 122 */       this.provider = provider;
/*     */     }
/*     */     
/*     */     public Random create(long seed) {
/* 126 */       return this.provider.apply(seed);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\random\ChunkRandom.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */