/*     */ package net.minecraft.world.biome.source.util;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.world.biome.source.BiomeCoords;
/*     */ import net.minecraft.world.gen.densityfunction.DensityFunction;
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
/*     */ public final class MultiNoiseSampler
/*     */   extends Record
/*     */ {
/*     */   private final DensityFunction temperature;
/*     */   private final DensityFunction humidity;
/*     */   private final DensityFunction continentalness;
/*     */   private final DensityFunction erosion;
/*     */   private final DensityFunction depth;
/*     */   private final DensityFunction weirdness;
/*     */   private final List<MultiNoiseUtil.NoiseHypercube> spawnTarget;
/*     */   
/*     */   public MultiNoiseSampler(DensityFunction densityFunction, DensityFunction densityFunction2, DensityFunction densityFunction3, DensityFunction densityFunction4, DensityFunction densityFunction5, DensityFunction densityFunction6, List<MultiNoiseUtil.NoiseHypercube> list) {
/*     */     this.temperature = densityFunction;
/*     */     this.humidity = densityFunction2;
/*     */     this.continentalness = densityFunction3;
/*     */     this.erosion = densityFunction4;
/*     */     this.depth = densityFunction5;
/*     */     this.weirdness = densityFunction6;
/*     */     this.spawnTarget = list;
/*     */   }
/*     */   
/*     */   public MultiNoiseUtil.NoiseValuePoint sample(int x, int y, int z) {
/* 223 */     int i = BiomeCoords.toBlock(x);
/* 224 */     int j = BiomeCoords.toBlock(y);
/* 225 */     int k = BiomeCoords.toBlock(z);
/* 226 */     DensityFunction.UnblendedNoisePos unblendedNoisePos = new DensityFunction.UnblendedNoisePos(i, j, k);
/* 227 */     return MultiNoiseUtil.createNoiseValuePoint(
/* 228 */         (float)this.temperature.sample((DensityFunction.NoisePos)unblendedNoisePos), 
/* 229 */         (float)this.humidity.sample((DensityFunction.NoisePos)unblendedNoisePos), 
/* 230 */         (float)this.continentalness.sample((DensityFunction.NoisePos)unblendedNoisePos), 
/* 231 */         (float)this.erosion.sample((DensityFunction.NoisePos)unblendedNoisePos), 
/* 232 */         (float)this.depth.sample((DensityFunction.NoisePos)unblendedNoisePos), 
/* 233 */         (float)this.weirdness.sample((DensityFunction.NoisePos)unblendedNoisePos));
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockPos findBestSpawnPosition() {
/* 238 */     return this.spawnTarget.isEmpty() ? BlockPos.ORIGIN : MultiNoiseUtil.findFittestPosition(this.spawnTarget, this);
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$MultiNoiseSampler;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$MultiNoiseSampler;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$MultiNoiseSampler;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$MultiNoiseSampler;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$MultiNoiseSampler;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$MultiNoiseSampler;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public DensityFunction temperature() {
/*     */     return this.temperature;
/*     */   }
/*     */   
/*     */   public DensityFunction humidity() {
/*     */     return this.humidity;
/*     */   }
/*     */   
/*     */   public DensityFunction continentalness() {
/*     */     return this.continentalness;
/*     */   }
/*     */   
/*     */   public DensityFunction erosion() {
/*     */     return this.erosion;
/*     */   }
/*     */   
/*     */   public DensityFunction depth() {
/*     */     return this.depth;
/*     */   }
/*     */   
/*     */   public DensityFunction weirdness() {
/*     */     return this.weirdness;
/*     */   }
/*     */   
/*     */   public List<MultiNoiseUtil.NoiseHypercube> spawnTarget() {
/*     */     return this.spawnTarget;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\sourc\\util\MultiNoiseUtil$MultiNoiseSampler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */