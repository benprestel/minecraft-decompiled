/*     */ package net.minecraft.world.gen.noise;
/*     */ 
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
/*     */ import net.minecraft.util.math.noise.InterpolatedNoiseSampler;
/*     */ import net.minecraft.util.math.random.CheckedRandom;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.gen.densityfunction.DensityFunction;
/*     */ import net.minecraft.world.gen.densityfunction.DensityFunctionTypes;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class LegacyNoiseDensityFunctionVisitor
/*     */   implements DensityFunction.DensityFunctionVisitor
/*     */ {
/*     */   private final Map<DensityFunction, DensityFunction> cache = new HashMap<>();
/*     */   
/*     */   LegacyNoiseDensityFunctionVisitor(NoiseConfig noiseConfig, long l, boolean bl) {}
/*     */   
/*     */   private Random createRandom(long seed) {
/*  65 */     return (Random)new CheckedRandom(this.field_38264 + seed);
/*     */   }
/*     */ 
/*     */   
/*     */   public DensityFunction.Noise apply(DensityFunction.Noise noiseDensityFunction) {
/*  70 */     RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters> registryEntry = noiseDensityFunction.noiseData();
/*  71 */     if (this.field_38265) {
/*  72 */       if (registryEntry.matchesKey(NoiseParametersKeys.TEMPERATURE)) {
/*     */         
/*  74 */         DoublePerlinNoiseSampler doublePerlinNoiseSampler1 = DoublePerlinNoiseSampler.createLegacy(createRandom(0L), new DoublePerlinNoiseSampler.NoiseParameters(-7, 1.0D, new double[] { 1.0D }));
/*     */         
/*  76 */         return new DensityFunction.Noise(registryEntry, doublePerlinNoiseSampler1);
/*     */       } 
/*     */       
/*  79 */       if (registryEntry.matchesKey(NoiseParametersKeys.VEGETATION)) {
/*     */         
/*  81 */         DoublePerlinNoiseSampler doublePerlinNoiseSampler1 = DoublePerlinNoiseSampler.createLegacy(createRandom(1L), new DoublePerlinNoiseSampler.NoiseParameters(-7, 1.0D, new double[] { 1.0D }));
/*     */         
/*  83 */         return new DensityFunction.Noise(registryEntry, doublePerlinNoiseSampler1);
/*     */       } 
/*     */       
/*  86 */       if (registryEntry.matchesKey(NoiseParametersKeys.OFFSET)) {
/*     */         
/*  88 */         DoublePerlinNoiseSampler doublePerlinNoiseSampler1 = DoublePerlinNoiseSampler.create(this.field_38266.randomDeriver.split(NoiseParametersKeys.OFFSET.getValue()), new DoublePerlinNoiseSampler.NoiseParameters(0, 0.0D, new double[0]));
/*     */         
/*  90 */         return new DensityFunction.Noise(registryEntry, doublePerlinNoiseSampler1);
/*     */       } 
/*     */     } 
/*     */     
/*  94 */     DoublePerlinNoiseSampler doublePerlinNoiseSampler = this.field_38266.getOrCreateSampler(registryEntry.getKey().orElseThrow());
/*     */ 
/*     */     
/*  97 */     return new DensityFunction.Noise(registryEntry, doublePerlinNoiseSampler);
/*     */   }
/*     */   
/*     */   private DensityFunction applyNotCached(DensityFunction densityFunction) {
/* 101 */     if (densityFunction instanceof InterpolatedNoiseSampler) { InterpolatedNoiseSampler interpolatedNoiseSampler = (InterpolatedNoiseSampler)densityFunction;
/* 102 */       Random random = this.field_38265 ? createRandom(0L) : this.field_38266.randomDeriver.split(Identifier.ofVanilla("terrain"));
/* 103 */       return (DensityFunction)interpolatedNoiseSampler.copyWithRandom(random); }
/*     */     
/* 105 */     return (DensityFunction)((densityFunction instanceof DensityFunctionTypes.EndIslands) ? new DensityFunctionTypes.EndIslands(this.field_38264) : densityFunction);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public DensityFunction apply(DensityFunction densityFunction) {
/* 111 */     return this.cache.computeIfAbsent(densityFunction, this::applyNotCached);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\noise\NoiseConfig$LegacyNoiseDensityFunctionVisitor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */