/*     */ package net.minecraft.world.biome.source;
/*     */ 
/*     */ import com.google.common.hash.Hashing;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ 
/*     */ public class BiomeAccess {
/*     */   public static final int CHUNK_CENTER_OFFSET = BiomeCoords.fromBlock(8);
/*     */   private static final int field_34466 = 2;
/*     */   private static final int field_34467 = 4;
/*     */   private static final int field_34468 = 3;
/*     */   private final Storage storage;
/*     */   private final long seed;
/*     */   
/*     */   public BiomeAccess(Storage storage, long seed) {
/*  18 */     this.storage = storage;
/*  19 */     this.seed = seed;
/*     */   }
/*     */   
/*     */   public static long hashSeed(long seed) {
/*  23 */     return Hashing.sha256().hashLong(seed).asLong();
/*     */   }
/*     */   
/*     */   public BiomeAccess withSource(Storage storage) {
/*  27 */     return new BiomeAccess(storage, this.seed);
/*     */   }
/*     */   
/*     */   public RegistryEntry<Biome> getBiome(BlockPos pos) {
/*  31 */     int i = pos.getX() - 2;
/*  32 */     int j = pos.getY() - 2;
/*  33 */     int k = pos.getZ() - 2;
/*  34 */     int l = i >> 2;
/*  35 */     int m = j >> 2;
/*  36 */     int n = k >> 2;
/*  37 */     double d = (i & 0x3) / 4.0D;
/*  38 */     double e = (j & 0x3) / 4.0D;
/*  39 */     double f = (k & 0x3) / 4.0D;
/*  40 */     int o = 0;
/*  41 */     double g = Double.POSITIVE_INFINITY;
/*     */     int p;
/*  43 */     for (p = 0; p < 8; p++) {
/*  44 */       boolean bl = ((p & 0x4) == 0);
/*  45 */       boolean bl2 = ((p & 0x2) == 0);
/*  46 */       boolean bl3 = ((p & 0x1) == 0);
/*  47 */       int q = bl ? l : (l + 1);
/*  48 */       int r = bl2 ? m : (m + 1);
/*  49 */       int s = bl3 ? n : (n + 1);
/*  50 */       double h = bl ? d : (d - 1.0D);
/*  51 */       double t = bl2 ? e : (e - 1.0D);
/*  52 */       double u = bl3 ? f : (f - 1.0D);
/*  53 */       double v = method_38106(this.seed, q, r, s, h, t, u);
/*  54 */       if (g > v) {
/*  55 */         o = p;
/*  56 */         g = v;
/*     */       } 
/*     */     } 
/*     */     
/*  60 */     p = ((o & 0x4) == 0) ? l : (l + 1);
/*  61 */     int w = ((o & 0x2) == 0) ? m : (m + 1);
/*  62 */     int x = ((o & 0x1) == 0) ? n : (n + 1);
/*  63 */     return this.storage.getBiomeForNoiseGen(p, w, x);
/*     */   }
/*     */   
/*     */   public RegistryEntry<Biome> getBiomeForNoiseGen(double x, double y, double z) {
/*  67 */     int i = BiomeCoords.fromBlock(MathHelper.floor(x));
/*  68 */     int j = BiomeCoords.fromBlock(MathHelper.floor(y));
/*  69 */     int k = BiomeCoords.fromBlock(MathHelper.floor(z));
/*  70 */     return getBiomeForNoiseGen(i, j, k);
/*     */   }
/*     */   
/*     */   public RegistryEntry<Biome> getBiomeForNoiseGen(BlockPos pos) {
/*  74 */     int i = BiomeCoords.fromBlock(pos.getX());
/*  75 */     int j = BiomeCoords.fromBlock(pos.getY());
/*  76 */     int k = BiomeCoords.fromBlock(pos.getZ());
/*  77 */     return getBiomeForNoiseGen(i, j, k);
/*     */   }
/*     */   
/*     */   public RegistryEntry<Biome> getBiomeForNoiseGen(int biomeX, int biomeY, int biomeZ) {
/*  81 */     return this.storage.getBiomeForNoiseGen(biomeX, biomeY, biomeZ);
/*     */   }
/*     */   
/*     */   private static double method_38106(long l, int i, int j, int k, double d, double e, double f) {
/*  85 */     long m = l; m = SeedMixer.mixSeed(m, i);
/*  86 */     m = SeedMixer.mixSeed(m, j);
/*  87 */     m = SeedMixer.mixSeed(m, k);
/*  88 */     m = SeedMixer.mixSeed(m, i);
/*  89 */     m = SeedMixer.mixSeed(m, j);
/*  90 */     m = SeedMixer.mixSeed(m, k);
/*  91 */     double g = method_38108(m);
/*  92 */     m = SeedMixer.mixSeed(m, l);
/*  93 */     double h = method_38108(m);
/*  94 */     m = SeedMixer.mixSeed(m, l);
/*  95 */     double n = method_38108(m);
/*  96 */     return MathHelper.square(f + n) + MathHelper.square(e + h) + MathHelper.square(d + g);
/*     */   }
/*     */   
/*     */   private static double method_38108(long l) {
/* 100 */     double d = Math.floorMod(l >> 24L, 1024) / 1024.0D;
/* 101 */     return (d - 0.5D) * 0.9D;
/*     */   }
/*     */   
/*     */   public static interface Storage {
/*     */     RegistryEntry<Biome> getBiomeForNoiseGen(int param1Int1, int param1Int2, int param1Int3);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\source\BiomeAccess.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */