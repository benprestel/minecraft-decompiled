/*     */ package net.minecraft.world.gen.carver;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.chunk.Chunk;
/*     */ import net.minecraft.world.gen.chunk.AquiferSampler;
/*     */ 
/*     */ public class CaveCarver extends Carver<CaveCarverConfig> {
/*     */   public CaveCarver(Codec<CaveCarverConfig> codec) {
/*  17 */     super(codec);
/*     */   }
/*     */   
/*     */   public boolean shouldCarve(CaveCarverConfig caveCarverConfig, Random random) {
/*  21 */     return (random.nextFloat() <= caveCarverConfig.probability);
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
/*     */   public boolean carve(CarverContext carverContext, CaveCarverConfig caveCarverConfig, Chunk chunk, Function<BlockPos, RegistryEntry<Biome>> function, Random random, AquiferSampler aquiferSampler, ChunkPos chunkPos, CarvingMask carvingMask) {
/*  34 */     int i = ChunkSectionPos.getBlockCoord(getBranchFactor() * 2 - 1);
/*  35 */     int j = random.nextInt(random.nextInt(random.nextInt(getMaxCaveCount()) + 1) + 1);
/*     */     
/*  37 */     for (int k = 0; k < j; k++) {
/*  38 */       double d = chunkPos.getOffsetX(random.nextInt(16));
/*  39 */       double e = caveCarverConfig.y.get(random, carverContext);
/*  40 */       double f = chunkPos.getOffsetZ(random.nextInt(16));
/*  41 */       double g = caveCarverConfig.horizontalRadiusMultiplier.get(random);
/*  42 */       double h = caveCarverConfig.verticalRadiusMultiplier.get(random);
/*  43 */       double l = caveCarverConfig.floorLevel.get(random);
/*     */       
/*  45 */       Carver.SkipPredicate skipPredicate = (contextx, scaledRelativeX, scaledRelativeY, scaledRelativeZ, y) -> isPositionExcluded(scaledRelativeX, scaledRelativeY, scaledRelativeZ, d);
/*     */       
/*  47 */       int m = 1;
/*  48 */       if (random.nextInt(4) == 0) {
/*  49 */         double n = caveCarverConfig.yScale.get(random);
/*  50 */         float o = 1.0F + random.nextFloat() * 6.0F;
/*  51 */         carveCave(carverContext, caveCarverConfig, chunk, function, aquiferSampler, d, e, f, o, n, carvingMask, skipPredicate);
/*  52 */         m += random.nextInt(4);
/*     */       } 
/*     */       
/*  55 */       for (int p = 0; p < m; p++) {
/*  56 */         float q = random.nextFloat() * 6.2831855F;
/*  57 */         float o = (random.nextFloat() - 0.5F) / 4.0F;
/*  58 */         float r = getTunnelSystemWidth(random);
/*  59 */         int s = i - random.nextInt(i / 4);
/*  60 */         int t = 0;
/*  61 */         carveTunnels(carverContext, caveCarverConfig, chunk, function, random.nextLong(), aquiferSampler, d, e, f, g, h, r, q, o, 0, s, getTunnelSystemHeightWidthRatio(), carvingMask, skipPredicate);
/*     */       } 
/*     */     } 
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
/*  85 */     return true;
/*     */   }
/*     */   
/*     */   protected int getMaxCaveCount() {
/*  89 */     return 15;
/*     */   }
/*     */   
/*     */   protected float getTunnelSystemWidth(Random random) {
/*  93 */     float f = random.nextFloat() * 2.0F + random.nextFloat();
/*  94 */     if (random.nextInt(10) == 0) {
/*  95 */       f *= random.nextFloat() * random.nextFloat() * 3.0F + 1.0F;
/*     */     }
/*     */     
/*  98 */     return f;
/*     */   }
/*     */   
/*     */   protected double getTunnelSystemHeightWidthRatio() {
/* 102 */     return 1.0D;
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
/*     */   protected void carveCave(CarverContext context, CaveCarverConfig config, Chunk chunk, Function<BlockPos, RegistryEntry<Biome>> posToBiome, AquiferSampler aquiferSampler, double d, double e, double f, float g, double h, CarvingMask mask, Carver.SkipPredicate skipPredicate) {
/* 119 */     double i = 1.5D + (MathHelper.sin(1.5707964F) * g);
/* 120 */     double j = i * h;
/* 121 */     carveRegion(context, config, chunk, posToBiome, aquiferSampler, d + 1.0D, e, f, i, j, mask, skipPredicate);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void carveTunnels(CarverContext context, CaveCarverConfig config, Chunk chunk, Function<BlockPos, RegistryEntry<Biome>> posToBiome, long seed, AquiferSampler aquiferSampler, double x, double y, double z, double horizontalScale, double verticalScale, float width, float yaw, float pitch, int branchStartIndex, int branchCount, double yawPitchRatio, CarvingMask mask, Carver.SkipPredicate skipPredicate) {
/* 145 */     Random random = Random.create(seed);
/* 146 */     int i = random.nextInt(branchCount / 2) + branchCount / 4;
/* 147 */     boolean bl = (random.nextInt(6) == 0);
/* 148 */     float f = 0.0F;
/* 149 */     float g = 0.0F;
/*     */     
/* 151 */     for (int j = branchStartIndex; j < branchCount; j++) {
/* 152 */       double d = 1.5D + (MathHelper.sin(3.1415927F * j / branchCount) * width);
/* 153 */       double e = d * yawPitchRatio;
/* 154 */       float h = MathHelper.cos(pitch);
/* 155 */       x += (MathHelper.cos(yaw) * h);
/* 156 */       y += MathHelper.sin(pitch);
/* 157 */       z += (MathHelper.sin(yaw) * h);
/* 158 */       pitch *= bl ? 0.92F : 0.7F;
/* 159 */       pitch += g * 0.1F;
/* 160 */       yaw += f * 0.1F;
/* 161 */       g *= 0.9F;
/* 162 */       f *= 0.75F;
/* 163 */       g += (random.nextFloat() - random.nextFloat()) * random.nextFloat() * 2.0F;
/* 164 */       f += (random.nextFloat() - random.nextFloat()) * random.nextFloat() * 4.0F;
/* 165 */       if (j == i && width > 1.0F) {
/* 166 */         carveTunnels(context, config, chunk, posToBiome, random.nextLong(), aquiferSampler, x, y, z, horizontalScale, verticalScale, random.nextFloat() * 0.5F + 0.5F, yaw - 1.5707964F, pitch / 3.0F, j, branchCount, 1.0D, mask, skipPredicate);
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
/* 187 */         carveTunnels(context, config, chunk, posToBiome, random.nextLong(), aquiferSampler, x, y, z, horizontalScale, verticalScale, random.nextFloat() * 0.5F + 0.5F, yaw + 1.5707964F, pitch / 3.0F, j, branchCount, 1.0D, mask, skipPredicate);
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
/*     */         return;
/*     */       } 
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
/* 211 */       if (random.nextInt(4) != 0) {
/* 212 */         if (!canCarveBranch(chunk.getPos(), x, z, j, branchCount, width)) {
/*     */           return;
/*     */         }
/*     */         
/* 216 */         carveRegion(context, config, chunk, posToBiome, aquiferSampler, x, y, z, d * horizontalScale, e * verticalScale, mask, skipPredicate);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean isPositionExcluded(double scaledRelativeX, double scaledRelativeY, double scaledRelativeZ, double floorY) {
/* 222 */     return (scaledRelativeY <= floorY) ? true : ((scaledRelativeX * scaledRelativeX + scaledRelativeY * scaledRelativeY + scaledRelativeZ * scaledRelativeZ >= 1.0D));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\carver\CaveCarver.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */