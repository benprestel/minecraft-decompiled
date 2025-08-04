/*     */ package net.minecraft.world.gen.carver;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.chunk.Chunk;
/*     */ import net.minecraft.world.gen.chunk.AquiferSampler;
/*     */ 
/*     */ public class RavineCarver extends Carver<RavineCarverConfig> {
/*     */   public RavineCarver(Codec<RavineCarverConfig> codec) {
/*  16 */     super(codec);
/*     */   }
/*     */   
/*     */   public boolean shouldCarve(RavineCarverConfig ravineCarverConfig, Random random) {
/*  20 */     return (random.nextFloat() <= ravineCarverConfig.probability);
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
/*     */   public boolean carve(CarverContext carverContext, RavineCarverConfig ravineCarverConfig, Chunk chunk, Function<BlockPos, RegistryEntry<Biome>> function, Random random, AquiferSampler aquiferSampler, ChunkPos chunkPos, CarvingMask carvingMask) {
/*  33 */     int i = (getBranchFactor() * 2 - 1) * 16;
/*  34 */     double d = chunkPos.getOffsetX(random.nextInt(16));
/*  35 */     int j = ravineCarverConfig.y.get(random, carverContext);
/*  36 */     double e = chunkPos.getOffsetZ(random.nextInt(16));
/*  37 */     float f = random.nextFloat() * 6.2831855F;
/*  38 */     float g = ravineCarverConfig.verticalRotation.get(random);
/*  39 */     double h = ravineCarverConfig.yScale.get(random);
/*  40 */     float k = ravineCarverConfig.shape.thickness.get(random);
/*  41 */     int l = (int)(i * ravineCarverConfig.shape.distanceFactor.get(random));
/*  42 */     int m = 0;
/*  43 */     carveRavine(carverContext, ravineCarverConfig, chunk, function, random.nextLong(), aquiferSampler, d, j, e, k, f, g, 0, l, h, carvingMask);
/*  44 */     return true;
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
/*     */   private void carveRavine(CarverContext context, RavineCarverConfig config, Chunk chunk, Function<BlockPos, RegistryEntry<Biome>> posToBiome, long seed, AquiferSampler aquiferSampler, double x, double y, double z, float width, float yaw, float pitch, int branchStartIndex, int branchCount, double yawPitchRatio, CarvingMask mask) {
/*  65 */     Random random = Random.create(seed);
/*  66 */     float[] fs = createHorizontalStretchFactors(context, config, random);
/*  67 */     float f = 0.0F;
/*  68 */     float g = 0.0F;
/*     */     
/*  70 */     for (int i = branchStartIndex; i < branchCount; i++) {
/*  71 */       double d = 1.5D + (MathHelper.sin(i * 3.1415927F / branchCount) * width);
/*  72 */       double e = d * yawPitchRatio;
/*  73 */       d *= config.shape.horizontalRadiusFactor.get(random);
/*  74 */       e = getVerticalScale(config, random, e, branchCount, i);
/*  75 */       float h = MathHelper.cos(pitch);
/*  76 */       float j = MathHelper.sin(pitch);
/*  77 */       x += (MathHelper.cos(yaw) * h);
/*  78 */       y += j;
/*  79 */       z += (MathHelper.sin(yaw) * h);
/*  80 */       pitch *= 0.7F;
/*  81 */       pitch += g * 0.05F;
/*  82 */       yaw += f * 0.05F;
/*  83 */       g *= 0.8F;
/*  84 */       f *= 0.5F;
/*  85 */       g += (random.nextFloat() - random.nextFloat()) * random.nextFloat() * 2.0F;
/*  86 */       f += (random.nextFloat() - random.nextFloat()) * random.nextFloat() * 4.0F;
/*  87 */       if (random.nextInt(4) != 0) {
/*  88 */         if (!canCarveBranch(chunk.getPos(), x, z, i, branchCount, width)) {
/*     */           return;
/*     */         }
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
/* 104 */         carveRegion(context, config, chunk, posToBiome, aquiferSampler, x, y, z, d, e, mask, (contextx, scaledRelativeX, scaledRelativeY, scaledRelativeZ, yx) -> isPositionExcluded(contextx, fs, scaledRelativeX, scaledRelativeY, scaledRelativeZ, yx));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private float[] createHorizontalStretchFactors(CarverContext context, RavineCarverConfig config, Random random) {
/* 113 */     int i = context.getHeight();
/* 114 */     float[] fs = new float[i];
/* 115 */     float f = 1.0F;
/*     */     
/* 117 */     for (int j = 0; j < i; j++) {
/* 118 */       if (j == 0 || random.nextInt(config.shape.widthSmoothness) == 0) {
/* 119 */         f = 1.0F + random.nextFloat() * random.nextFloat();
/*     */       }
/*     */       
/* 122 */       fs[j] = f * f;
/*     */     } 
/*     */     
/* 125 */     return fs;
/*     */   }
/*     */   
/*     */   private double getVerticalScale(RavineCarverConfig config, Random random, double pitch, float branchCount, float branchIndex) {
/* 129 */     float f = 1.0F - MathHelper.abs(0.5F - branchIndex / branchCount) * 2.0F;
/* 130 */     float g = config.shape.verticalRadiusDefaultFactor + config.shape.verticalRadiusCenterFactor * f;
/* 131 */     return g * pitch * MathHelper.nextBetween(random, 0.75F, 1.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean isPositionExcluded(CarverContext context, float[] horizontalStretchFactors, double scaledRelativeX, double scaledRelativeY, double scaledRelativeZ, int y) {
/* 137 */     int i = y - context.getMinY();
/* 138 */     return ((scaledRelativeX * scaledRelativeX + scaledRelativeZ * scaledRelativeZ) * horizontalStretchFactors[i - 1] + scaledRelativeY * scaledRelativeY / 6.0D >= 1.0D);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\carver\RavineCarver.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */