/*     */ package net.minecraft.world.biome.source;
/*     */ 
/*     */ import com.google.common.base.Suppliers;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.google.common.collect.Sets;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.List;
/*     */ import java.util.Set;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.SharedConstants;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.biome.source.util.MultiNoiseUtil;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class BiomeSource
/*     */   implements BiomeSupplier {
/*     */   public static final Codec<BiomeSource> CODEC = Registries.BIOME_SOURCE.getCodec().dispatchStable(BiomeSource::getCodec, Function.identity());
/*  31 */   private final Supplier<Set<RegistryEntry<Biome>>> biomes = (Supplier<Set<RegistryEntry<Biome>>>)Suppliers.memoize(() -> (Set)biomeStream().distinct().collect(ImmutableSet.toImmutableSet()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Set<RegistryEntry<Biome>> getBiomes() {
/*  42 */     return this.biomes.get();
/*     */   }
/*     */   
/*     */   public Set<RegistryEntry<Biome>> getBiomesInArea(int x, int y, int z, int radius, MultiNoiseUtil.MultiNoiseSampler sampler) {
/*  46 */     int i = BiomeCoords.fromBlock(x - radius);
/*  47 */     int j = BiomeCoords.fromBlock(y - radius);
/*  48 */     int k = BiomeCoords.fromBlock(z - radius);
/*  49 */     int l = BiomeCoords.fromBlock(x + radius);
/*  50 */     int m = BiomeCoords.fromBlock(y + radius);
/*  51 */     int n = BiomeCoords.fromBlock(z + radius);
/*  52 */     int o = l - i + 1;
/*  53 */     int p = m - j + 1;
/*  54 */     int q = n - k + 1;
/*  55 */     Set<RegistryEntry<Biome>> set = Sets.newHashSet();
/*     */     
/*  57 */     for (int r = 0; r < q; r++) {
/*  58 */       for (int s = 0; s < o; s++) {
/*  59 */         for (int t = 0; t < p; t++) {
/*  60 */           int u = i + s;
/*  61 */           int v = j + t;
/*  62 */           int w = k + r;
/*  63 */           set.add(getBiome(u, v, w, sampler));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  68 */     return set;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Pair<BlockPos, RegistryEntry<Biome>> locateBiome(int x, int y, int z, int radius, Predicate<RegistryEntry<Biome>> predicate, Random random, MultiNoiseUtil.MultiNoiseSampler noiseSampler) {
/*  75 */     return locateBiome(x, y, z, radius, 1, predicate, random, false, noiseSampler);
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
/*     */   @Nullable
/*     */   public Pair<BlockPos, RegistryEntry<Biome>> locateBiome(BlockPos origin, int radius, int horizontalBlockCheckInterval, int verticalBlockCheckInterval, Predicate<RegistryEntry<Biome>> predicate, MultiNoiseUtil.MultiNoiseSampler noiseSampler, WorldView world) {
/*  88 */     Set<RegistryEntry<Biome>> set = (Set<RegistryEntry<Biome>>)getBiomes().stream().filter(predicate).collect(Collectors.toUnmodifiableSet());
/*  89 */     if (set.isEmpty()) {
/*  90 */       return null;
/*     */     }
/*  92 */     int i = Math.floorDiv(radius, horizontalBlockCheckInterval);
/*  93 */     int[] is = MathHelper.stream(origin.getY(), world.getBottomY() + 1, world.getTopYInclusive() + 1, verticalBlockCheckInterval).toArray();
/*     */     
/*  95 */     for (BlockPos.Mutable mutable : BlockPos.iterateInSquare(BlockPos.ORIGIN, i, Direction.EAST, Direction.SOUTH)) {
/*  96 */       int j = origin.getX() + mutable.getX() * horizontalBlockCheckInterval;
/*  97 */       int k = origin.getZ() + mutable.getZ() * horizontalBlockCheckInterval;
/*  98 */       int l = BiomeCoords.fromBlock(j);
/*  99 */       int m = BiomeCoords.fromBlock(k);
/*     */       
/* 101 */       for (int n : is) {
/* 102 */         int o = BiomeCoords.fromBlock(n);
/* 103 */         RegistryEntry<Biome> registryEntry = getBiome(l, o, m, noiseSampler);
/* 104 */         if (set.contains(registryEntry)) {
/* 105 */           return Pair.of(new BlockPos(j, n, k), registryEntry);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 110 */     return null;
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
/*     */   @Nullable
/*     */   public Pair<BlockPos, RegistryEntry<Biome>> locateBiome(int x, int y, int z, int radius, int blockCheckInterval, Predicate<RegistryEntry<Biome>> predicate, Random random, boolean bl, MultiNoiseUtil.MultiNoiseSampler noiseSampler) {
/* 126 */     int i = BiomeCoords.fromBlock(x);
/* 127 */     int j = BiomeCoords.fromBlock(z);
/* 128 */     int k = BiomeCoords.fromBlock(radius);
/* 129 */     int l = BiomeCoords.fromBlock(y);
/* 130 */     Pair<BlockPos, RegistryEntry<Biome>> pair = null;
/* 131 */     int m = 0;
/* 132 */     int n = bl ? 0 : k; int o;
/* 133 */     for (o = n; o <= k; o += blockCheckInterval) {
/*     */       int p;
/*     */       
/* 136 */       for (p = SharedConstants.DEBUG_BIOME_SOURCE ? 0 : -o; p <= o; p += blockCheckInterval) {
/* 137 */         boolean bl2 = (Math.abs(p) == o);
/*     */         int q;
/* 139 */         for (q = -o; q <= o; q += blockCheckInterval) {
/* 140 */           if (bl) {
/* 141 */             boolean bl3 = (Math.abs(q) == o);
/* 142 */             if (!bl3 && !bl2) {
/*     */               continue;
/*     */             }
/*     */           } 
/*     */           
/* 147 */           int r = i + q;
/* 148 */           int s = j + p;
/* 149 */           RegistryEntry<Biome> registryEntry = getBiome(r, l, s, noiseSampler);
/* 150 */           if (predicate.test(registryEntry)) {
/* 151 */             if (pair == null || random.nextInt(m + 1) == 0) {
/* 152 */               BlockPos blockPos = new BlockPos(BiomeCoords.toBlock(r), y, BiomeCoords.toBlock(s));
/* 153 */               if (bl) {
/* 154 */                 return Pair.of(blockPos, registryEntry);
/*     */               }
/*     */               
/* 157 */               pair = Pair.of(blockPos, registryEntry);
/*     */             } 
/*     */             
/* 160 */             m++;
/*     */           } 
/*     */           
/*     */           continue;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 168 */     return pair;
/*     */   }
/*     */   
/*     */   public void addDebugInfo(List<String> info, BlockPos pos, MultiNoiseUtil.MultiNoiseSampler noiseSampler) {}
/*     */   
/*     */   protected abstract MapCodec<? extends BiomeSource> getCodec();
/*     */   
/*     */   protected abstract Stream<RegistryEntry<Biome>> biomeStream();
/*     */   
/*     */   public abstract RegistryEntry<Biome> getBiome(int paramInt1, int paramInt2, int paramInt3, MultiNoiseUtil.MultiNoiseSampler paramMultiNoiseSampler);
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\source\BiomeSource.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */