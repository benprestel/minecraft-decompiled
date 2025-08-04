/*     */ package net.minecraft.world.gen.noise;
/*     */ 
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.concurrent.ConcurrentHashMap;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
/*     */ import net.minecraft.util.math.noise.InterpolatedNoiseSampler;
/*     */ import net.minecraft.util.math.random.CheckedRandom;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.math.random.RandomSplitter;
/*     */ import net.minecraft.world.biome.source.util.MultiNoiseUtil;
/*     */ import net.minecraft.world.gen.chunk.ChunkGeneratorSettings;
/*     */ import net.minecraft.world.gen.densityfunction.DensityFunction;
/*     */ import net.minecraft.world.gen.densityfunction.DensityFunctionTypes;
/*     */ import net.minecraft.world.gen.surfacebuilder.SurfaceBuilder;
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class NoiseConfig
/*     */ {
/*     */   final RandomSplitter randomDeriver;
/*     */   private final RegistryEntryLookup<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersRegistry;
/*     */   private final NoiseRouter noiseRouter;
/*     */   private final MultiNoiseUtil.MultiNoiseSampler multiNoiseSampler;
/*     */   private final SurfaceBuilder surfaceBuilder;
/*     */   private final RandomSplitter aquiferRandomDeriver;
/*     */   private final RandomSplitter oreRandomDeriver;
/*     */   private final Map<RegistryKey<DoublePerlinNoiseSampler.NoiseParameters>, DoublePerlinNoiseSampler> noises;
/*     */   private final Map<Identifier, RandomSplitter> randomDerivers;
/*     */   
/*     */   public static NoiseConfig create(RegistryEntryLookup.RegistryLookup registryLookup, RegistryKey<ChunkGeneratorSettings> chunkGeneratorSettingsKey, long legacyWorldSeed) {
/*  37 */     return create((ChunkGeneratorSettings)registryLookup.getOrThrow(RegistryKeys.CHUNK_GENERATOR_SETTINGS).getOrThrow(chunkGeneratorSettingsKey).value(), registryLookup.getOrThrow(RegistryKeys.NOISE_PARAMETERS), legacyWorldSeed);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static NoiseConfig create(ChunkGeneratorSettings chunkGeneratorSettings, RegistryEntryLookup<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersLookup, long legacyWorldSeed) {
/*  46 */     return new NoiseConfig(chunkGeneratorSettings, noiseParametersLookup, legacyWorldSeed);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private NoiseConfig(ChunkGeneratorSettings chunkGeneratorSettings, RegistryEntryLookup<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersLookup, long seed) {
/*  52 */     this.randomDeriver = chunkGeneratorSettings.getRandomProvider().create(seed).nextSplitter();
/*  53 */     this.noiseParametersRegistry = noiseParametersLookup;
/*  54 */     this.aquiferRandomDeriver = this.randomDeriver.split(Identifier.ofVanilla("aquifer")).nextSplitter();
/*  55 */     this.oreRandomDeriver = this.randomDeriver.split(Identifier.ofVanilla("ore")).nextSplitter();
/*  56 */     this.noises = new ConcurrentHashMap<>();
/*  57 */     this.randomDerivers = new ConcurrentHashMap<>();
/*  58 */     this.surfaceBuilder = new SurfaceBuilder(this, chunkGeneratorSettings.defaultBlock(), chunkGeneratorSettings.seaLevel(), this.randomDeriver);
/*  59 */     boolean bl = chunkGeneratorSettings.usesLegacyRandom();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 115 */     this.noiseRouter = chunkGeneratorSettings.noiseRouter().apply(new LegacyNoiseDensityFunctionVisitor(this, seed, bl));
/* 116 */     DensityFunction.DensityFunctionVisitor densityFunctionVisitor = new DensityFunction.DensityFunctionVisitor(this) { private final Map<DensityFunction, DensityFunction> unwrapped = new HashMap<>();
/*     */ 
/*     */         
/*     */         private DensityFunction unwrap(DensityFunction densityFunction) {
/* 120 */           if (densityFunction instanceof DensityFunctionTypes.RegistryEntryHolder) { DensityFunctionTypes.RegistryEntryHolder registryEntryHolder = (DensityFunctionTypes.RegistryEntryHolder)densityFunction;
/* 121 */             return (DensityFunction)registryEntryHolder.function().value(); }
/*     */           
/* 123 */           if (densityFunction instanceof DensityFunctionTypes.Wrapping) { DensityFunctionTypes.Wrapping wrapping = (DensityFunctionTypes.Wrapping)densityFunction; return wrapping.wrapped(); }  return densityFunction;
/*     */         }
/*     */ 
/*     */ 
/*     */         
/*     */         public DensityFunction apply(DensityFunction densityFunction) {
/* 129 */           return this.unwrapped.computeIfAbsent(densityFunction, this::unwrap);
/*     */         } }
/*     */       ;
/* 132 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 139 */       .multiNoiseSampler = new MultiNoiseUtil.MultiNoiseSampler(this.noiseRouter.temperature().apply(densityFunctionVisitor), this.noiseRouter.vegetation().apply(densityFunctionVisitor), this.noiseRouter.continents().apply(densityFunctionVisitor), this.noiseRouter.erosion().apply(densityFunctionVisitor), this.noiseRouter.depth().apply(densityFunctionVisitor), this.noiseRouter.ridges().apply(densityFunctionVisitor), chunkGeneratorSettings.spawnTarget());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public DoublePerlinNoiseSampler getOrCreateSampler(RegistryKey<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersKey) {
/* 145 */     return this.noises.computeIfAbsent(noiseParametersKey, key -> NoiseParametersKeys.createNoiseSampler(this.noiseParametersRegistry, this.randomDeriver, registryKey));
/*     */   }
/*     */   class LegacyNoiseDensityFunctionVisitor implements DensityFunction.DensityFunctionVisitor {
/*     */     private final Map<DensityFunction, DensityFunction> cache = new HashMap<>();
/* 149 */     LegacyNoiseDensityFunctionVisitor(NoiseConfig noiseConfig, long l, boolean bl) {} private Random createRandom(long seed) { return (Random)new CheckedRandom(this.field_38264 + seed); } public DensityFunction.Noise apply(DensityFunction.Noise noiseDensityFunction) { RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters> registryEntry = noiseDensityFunction.noiseData(); if (this.field_38265) { if (registryEntry.matchesKey(NoiseParametersKeys.TEMPERATURE)) { DoublePerlinNoiseSampler doublePerlinNoiseSampler1 = DoublePerlinNoiseSampler.createLegacy(createRandom(0L), new DoublePerlinNoiseSampler.NoiseParameters(-7, 1.0D, new double[] { 1.0D })); return new DensityFunction.Noise(registryEntry, doublePerlinNoiseSampler1); }  if (registryEntry.matchesKey(NoiseParametersKeys.VEGETATION)) { DoublePerlinNoiseSampler doublePerlinNoiseSampler1 = DoublePerlinNoiseSampler.createLegacy(createRandom(1L), new DoublePerlinNoiseSampler.NoiseParameters(-7, 1.0D, new double[] { 1.0D })); return new DensityFunction.Noise(registryEntry, doublePerlinNoiseSampler1); }  if (registryEntry.matchesKey(NoiseParametersKeys.OFFSET)) { DoublePerlinNoiseSampler doublePerlinNoiseSampler1 = DoublePerlinNoiseSampler.create(this.field_38266.randomDeriver.split(NoiseParametersKeys.OFFSET.getValue()), new DoublePerlinNoiseSampler.NoiseParameters(0, 0.0D, new double[0])); return new DensityFunction.Noise(registryEntry, doublePerlinNoiseSampler1); }  }  DoublePerlinNoiseSampler doublePerlinNoiseSampler = this.field_38266.getOrCreateSampler(registryEntry.getKey().orElseThrow()); return new DensityFunction.Noise(registryEntry, doublePerlinNoiseSampler); } private DensityFunction applyNotCached(DensityFunction densityFunction) { if (densityFunction instanceof InterpolatedNoiseSampler) { InterpolatedNoiseSampler interpolatedNoiseSampler = (InterpolatedNoiseSampler)densityFunction; Random random = this.field_38265 ? createRandom(0L) : this.field_38266.randomDeriver.split(Identifier.ofVanilla("terrain")); return (DensityFunction)interpolatedNoiseSampler.copyWithRandom(random); }  return (DensityFunction)((densityFunction instanceof DensityFunctionTypes.EndIslands) ? new DensityFunctionTypes.EndIslands(this.field_38264) : densityFunction); } public DensityFunction apply(DensityFunction densityFunction) { return this.cache.computeIfAbsent(densityFunction, this::applyNotCached); } } public RandomSplitter getOrCreateRandomDeriver(Identifier id) { return this.randomDerivers.computeIfAbsent(id, id2 -> this.randomDeriver.split(identifier).nextSplitter()); }
/*     */ 
/*     */   
/*     */   public NoiseRouter getNoiseRouter() {
/* 153 */     return this.noiseRouter;
/*     */   }
/*     */   
/*     */   public MultiNoiseUtil.MultiNoiseSampler getMultiNoiseSampler() {
/* 157 */     return this.multiNoiseSampler;
/*     */   }
/*     */   
/*     */   public SurfaceBuilder getSurfaceBuilder() {
/* 161 */     return this.surfaceBuilder;
/*     */   }
/*     */   
/*     */   public RandomSplitter getAquiferRandomDeriver() {
/* 165 */     return this.aquiferRandomDeriver;
/*     */   }
/*     */   
/*     */   public RandomSplitter getOreRandomDeriver() {
/* 169 */     return this.oreRandomDeriver;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\noise\NoiseConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */