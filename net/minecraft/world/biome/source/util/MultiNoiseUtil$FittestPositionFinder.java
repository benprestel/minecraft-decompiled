/*     */ package net.minecraft.world.biome.source.util;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.biome.source.BiomeCoords;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class FittestPositionFinder
/*     */ {
/*     */   private static final long field_54705 = 2048L;
/*     */   Result bestResult;
/*     */   
/*     */   FittestPositionFinder(List<MultiNoiseUtil.NoiseHypercube> noises, MultiNoiseUtil.MultiNoiseSampler sampler) {
/* 160 */     this.bestResult = calculateFitness(noises, sampler, 0, 0);
/* 161 */     findFittest(noises, sampler, 2048.0F, 512.0F);
/* 162 */     findFittest(noises, sampler, 512.0F, 32.0F);
/*     */   }
/*     */   
/*     */   private void findFittest(List<MultiNoiseUtil.NoiseHypercube> noises, MultiNoiseUtil.MultiNoiseSampler sampler, float maxDistance, float step) {
/* 166 */     float f = 0.0F;
/* 167 */     float g = step;
/* 168 */     BlockPos blockPos = this.bestResult.location();
/*     */     
/* 170 */     while (g <= maxDistance) {
/* 171 */       int i = blockPos.getX() + (int)(Math.sin(f) * g);
/* 172 */       int j = blockPos.getZ() + (int)(Math.cos(f) * g);
/* 173 */       Result result = calculateFitness(noises, sampler, i, j);
/* 174 */       if (result.fitness() < this.bestResult.fitness()) {
/* 175 */         this.bestResult = result;
/*     */       }
/*     */       
/* 178 */       f += step / g;
/* 179 */       if (f > 6.283185307179586D) {
/* 180 */         f = 0.0F;
/* 181 */         g += step;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static Result calculateFitness(List<MultiNoiseUtil.NoiseHypercube> noises, MultiNoiseUtil.MultiNoiseSampler sampler, int x, int z) {
/* 189 */     MultiNoiseUtil.NoiseValuePoint noiseValuePoint = sampler.sample(BiomeCoords.fromBlock(x), 0, BiomeCoords.fromBlock(z));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 196 */     MultiNoiseUtil.NoiseValuePoint noiseValuePoint2 = new MultiNoiseUtil.NoiseValuePoint(noiseValuePoint.temperatureNoise(), noiseValuePoint.humidityNoise(), noiseValuePoint.continentalnessNoise(), noiseValuePoint.erosionNoise(), 0L, noiseValuePoint.weirdnessNoise());
/*     */     
/* 198 */     long l = Long.MAX_VALUE;
/*     */     
/* 200 */     for (MultiNoiseUtil.NoiseHypercube noiseHypercube : noises) {
/* 201 */       l = Math.min(l, noiseHypercube.getSquaredDistance(noiseValuePoint2));
/*     */     }
/*     */     
/* 204 */     long m = MathHelper.square(x) + MathHelper.square(z);
/* 205 */     long n = l * MathHelper.square(2048L) + m;
/* 206 */     return new Result(new BlockPos(x, 0, z), n);
/*     */   }
/*     */   
/*     */   private static final class Result extends Record {
/*     */     private final BlockPos location;
/*     */     private final long fitness;
/*     */     
/*     */     Result(BlockPos blockPos, long l) {
/*     */       this.location = blockPos;
/*     */       this.fitness = l;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$FittestPositionFinder$Result;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$FittestPositionFinder$Result;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$FittestPositionFinder$Result;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$FittestPositionFinder$Result;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$FittestPositionFinder$Result;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/biome/source/util/MultiNoiseUtil$FittestPositionFinder$Result;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public BlockPos location() {
/*     */       return this.location;
/*     */     }
/*     */     
/*     */     public long fitness() {
/*     */       return this.fitness;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\sourc\\util\MultiNoiseUtil$FittestPositionFinder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */