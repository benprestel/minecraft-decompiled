/*     */ package net.minecraft.world.gen.densityfunction;
/*     */ 
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.registry.Registerable;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
/*     */ import net.minecraft.util.math.noise.InterpolatedNoiseSampler;
/*     */ import net.minecraft.world.biome.source.util.VanillaTerrainParametersCreator;
/*     */ import net.minecraft.world.dimension.DimensionType;
/*     */ import net.minecraft.world.gen.OreVeinSampler;
/*     */ import net.minecraft.world.gen.noise.NoiseParametersKeys;
/*     */ import net.minecraft.world.gen.noise.NoiseRouter;
/*     */ 
/*     */ public class DensityFunctions {
/*     */   public static final float field_37690 = -0.50375F;
/*     */   private static final float field_36614 = 0.08F;
/*     */   private static final double field_36615 = 1.5D;
/*     */   private static final double field_36616 = 1.5D;
/*     */   private static final double field_36617 = 1.5625D;
/*     */   private static final double field_38250 = -0.703125D;
/*     */   public static final int field_37691 = 64;
/*     */   public static final long field_37692 = 4096L;
/*     */   private static final DensityFunction TEN_FUNCTION = DensityFunctionTypes.constant(10.0D);
/*     */   private static final DensityFunction ZERO_FUNCTION = DensityFunctionTypes.zero();
/*     */   private static final RegistryKey<DensityFunction> ZERO = of("zero");
/*     */   private static final RegistryKey<DensityFunction> Y = of("y");
/*     */   private static final RegistryKey<DensityFunction> SHIFT_X = of("shift_x");
/*     */   private static final RegistryKey<DensityFunction> SHIFT_Z = of("shift_z");
/*     */   private static final RegistryKey<DensityFunction> BASE_3D_NOISE_OVERWORLD = of("overworld/base_3d_noise");
/*     */   private static final RegistryKey<DensityFunction> BASE_3D_NOISE_NETHER = of("nether/base_3d_noise");
/*     */   private static final RegistryKey<DensityFunction> BASE_3D_NOISE_END = of("end/base_3d_noise");
/*     */   public static final RegistryKey<DensityFunction> CONTINENTS_OVERWORLD = of("overworld/continents");
/*     */   public static final RegistryKey<DensityFunction> EROSION_OVERWORLD = of("overworld/erosion");
/*     */   public static final RegistryKey<DensityFunction> RIDGES_OVERWORLD = of("overworld/ridges");
/*     */   public static final RegistryKey<DensityFunction> RIDGES_FOLDED_OVERWORLD = of("overworld/ridges_folded");
/*     */   public static final RegistryKey<DensityFunction> OFFSET_OVERWORLD = of("overworld/offset");
/*     */   public static final RegistryKey<DensityFunction> FACTOR_OVERWORLD = of("overworld/factor");
/*     */   public static final RegistryKey<DensityFunction> JAGGEDNESS_OVERWORLD = of("overworld/jaggedness");
/*     */   public static final RegistryKey<DensityFunction> DEPTH_OVERWORLD = of("overworld/depth");
/*     */   private static final RegistryKey<DensityFunction> SLOPED_CHEESE_OVERWORLD = of("overworld/sloped_cheese");
/*     */   public static final RegistryKey<DensityFunction> CONTINENTS_OVERWORLD_LARGE_BIOME = of("overworld_large_biomes/continents");
/*     */   public static final RegistryKey<DensityFunction> EROSION_OVERWORLD_LARGE_BIOME = of("overworld_large_biomes/erosion");
/*     */   private static final RegistryKey<DensityFunction> OFFSET_OVERWORLD_LARGE_BIOME = of("overworld_large_biomes/offset");
/*     */   private static final RegistryKey<DensityFunction> FACTOR_OVERWORLD_LARGE_BIOME = of("overworld_large_biomes/factor");
/*     */   private static final RegistryKey<DensityFunction> JAGGEDNESS_OVERWORLD_LARGE_BIOME = of("overworld_large_biomes/jaggedness");
/*     */   private static final RegistryKey<DensityFunction> DEPTH_OVERWORLD_LARGE_BIOME = of("overworld_large_biomes/depth");
/*     */   private static final RegistryKey<DensityFunction> SLOPED_CHEESE_OVERWORLD_LARGE_BIOME = of("overworld_large_biomes/sloped_cheese");
/*     */   private static final RegistryKey<DensityFunction> OFFSET_OVERWORLD_AMPLIFIED = of("overworld_amplified/offset");
/*     */   private static final RegistryKey<DensityFunction> FACTOR_OVERWORLD_AMPLIFIED = of("overworld_amplified/factor");
/*     */   private static final RegistryKey<DensityFunction> JAGGEDNESS_OVERWORLD_AMPLIFIED = of("overworld_amplified/jaggedness");
/*     */   private static final RegistryKey<DensityFunction> DEPTH_OVERWORLD_AMPLIFIED = of("overworld_amplified/depth");
/*     */   private static final RegistryKey<DensityFunction> SLOPED_CHEESE_OVERWORLD_AMPLIFIED = of("overworld_amplified/sloped_cheese");
/*     */   private static final RegistryKey<DensityFunction> SLOPED_CHEESE_END = of("end/sloped_cheese");
/*     */   private static final RegistryKey<DensityFunction> CAVES_SPAGHETTI_ROUGHNESS_FUNCTION_OVERWORLD = of("overworld/caves/spaghetti_roughness_function");
/*     */   private static final RegistryKey<DensityFunction> CAVES_ENTRANCES_OVERWORLD = of("overworld/caves/entrances");
/*     */   private static final RegistryKey<DensityFunction> CAVES_NOODLE_OVERWORLD = of("overworld/caves/noodle");
/*     */   private static final RegistryKey<DensityFunction> CAVES_PILLARS_OVERWORLD = of("overworld/caves/pillars");
/*     */   private static final RegistryKey<DensityFunction> CAVES_SPAGHETTI_2D_THICKNESS_MODULATOR_OVERWORLD = of("overworld/caves/spaghetti_2d_thickness_modulator");
/*     */   private static final RegistryKey<DensityFunction> CAVES_SPAGHETTI_2D_OVERWORLD = of("overworld/caves/spaghetti_2d");
/*     */   
/*     */   private static RegistryKey<DensityFunction> of(String id) {
/*  66 */     return RegistryKey.of(RegistryKeys.DENSITY_FUNCTION, Identifier.ofVanilla(id));
/*     */   }
/*     */   
/*     */   public static RegistryEntry<? extends DensityFunction> bootstrap(Registerable<DensityFunction> densityFunctionRegisterable) {
/*  70 */     RegistryEntryLookup<DoublePerlinNoiseSampler.NoiseParameters> registryEntryLookup = densityFunctionRegisterable.getRegistryLookup(RegistryKeys.NOISE_PARAMETERS);
/*     */ 
/*     */     
/*  73 */     RegistryEntryLookup<DensityFunction> registryEntryLookup2 = densityFunctionRegisterable.getRegistryLookup(RegistryKeys.DENSITY_FUNCTION);
/*  74 */     densityFunctionRegisterable.register(ZERO, DensityFunctionTypes.zero());
/*  75 */     int i = DimensionType.MIN_HEIGHT * 2;
/*  76 */     int j = DimensionType.MAX_COLUMN_HEIGHT * 2;
/*  77 */     densityFunctionRegisterable.register(Y, DensityFunctionTypes.yClampedGradient(i, j, i, j));
/*     */     
/*  79 */     DensityFunction densityFunction = registerAndGetHolder(densityFunctionRegisterable, SHIFT_X, DensityFunctionTypes.flatCache(DensityFunctionTypes.cache2d(DensityFunctionTypes.shiftA((RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)registryEntryLookup.getOrThrow(NoiseParametersKeys.OFFSET)))));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  84 */     DensityFunction densityFunction2 = registerAndGetHolder(densityFunctionRegisterable, SHIFT_Z, DensityFunctionTypes.flatCache(DensityFunctionTypes.cache2d(DensityFunctionTypes.shiftB((RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)registryEntryLookup.getOrThrow(NoiseParametersKeys.OFFSET)))));
/*     */ 
/*     */ 
/*     */     
/*  88 */     densityFunctionRegisterable.register(BASE_3D_NOISE_OVERWORLD, InterpolatedNoiseSampler.createBase3dNoiseFunction(0.25D, 0.125D, 80.0D, 160.0D, 8.0D));
/*  89 */     densityFunctionRegisterable.register(BASE_3D_NOISE_NETHER, InterpolatedNoiseSampler.createBase3dNoiseFunction(0.25D, 0.375D, 80.0D, 60.0D, 8.0D));
/*  90 */     densityFunctionRegisterable.register(BASE_3D_NOISE_END, InterpolatedNoiseSampler.createBase3dNoiseFunction(0.25D, 0.25D, 80.0D, 160.0D, 4.0D));
/*  91 */     RegistryEntry.Reference reference1 = densityFunctionRegisterable.register(CONTINENTS_OVERWORLD, DensityFunctionTypes.flatCache(DensityFunctionTypes.shiftedNoise(densityFunction, densityFunction2, 0.25D, (RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)registryEntryLookup.getOrThrow(NoiseParametersKeys.CONTINENTALNESS))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  97 */     RegistryEntry.Reference reference2 = densityFunctionRegisterable.register(EROSION_OVERWORLD, DensityFunctionTypes.flatCache(DensityFunctionTypes.shiftedNoise(densityFunction, densityFunction2, 0.25D, (RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)registryEntryLookup.getOrThrow(NoiseParametersKeys.EROSION))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 104 */     DensityFunction densityFunction3 = registerAndGetHolder(densityFunctionRegisterable, RIDGES_OVERWORLD, DensityFunctionTypes.flatCache(DensityFunctionTypes.shiftedNoise(densityFunction, densityFunction2, 0.25D, (RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)registryEntryLookup.getOrThrow(NoiseParametersKeys.RIDGE))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 110 */     densityFunctionRegisterable.register(RIDGES_FOLDED_OVERWORLD, createRidgesFoldedOverworldFunction(densityFunction3));
/* 111 */     DensityFunction densityFunction4 = DensityFunctionTypes.noise((RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)registryEntryLookup.getOrThrow(NoiseParametersKeys.JAGGED), 1500.0D, 0.0D);
/*     */     
/* 113 */     registerSlopedCheeseFunction(densityFunctionRegisterable, registryEntryLookup2, densityFunction4, (RegistryEntry<DensityFunction>)reference1, (RegistryEntry<DensityFunction>)reference2, OFFSET_OVERWORLD, FACTOR_OVERWORLD, JAGGEDNESS_OVERWORLD, DEPTH_OVERWORLD, SLOPED_CHEESE_OVERWORLD, false);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 125 */     RegistryEntry.Reference reference3 = densityFunctionRegisterable.register(CONTINENTS_OVERWORLD_LARGE_BIOME, DensityFunctionTypes.flatCache(DensityFunctionTypes.shiftedNoise(densityFunction, densityFunction2, 0.25D, (RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)registryEntryLookup.getOrThrow(NoiseParametersKeys.CONTINENTALNESS_LARGE))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 131 */     RegistryEntry.Reference reference4 = densityFunctionRegisterable.register(EROSION_OVERWORLD_LARGE_BIOME, DensityFunctionTypes.flatCache(DensityFunctionTypes.shiftedNoise(densityFunction, densityFunction2, 0.25D, (RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)registryEntryLookup.getOrThrow(NoiseParametersKeys.EROSION_LARGE))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 138 */     registerSlopedCheeseFunction(densityFunctionRegisterable, registryEntryLookup2, densityFunction4, (RegistryEntry<DensityFunction>)reference3, (RegistryEntry<DensityFunction>)reference4, OFFSET_OVERWORLD_LARGE_BIOME, FACTOR_OVERWORLD_LARGE_BIOME, JAGGEDNESS_OVERWORLD_LARGE_BIOME, DEPTH_OVERWORLD_LARGE_BIOME, SLOPED_CHEESE_OVERWORLD_LARGE_BIOME, false);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 151 */     registerSlopedCheeseFunction(densityFunctionRegisterable, registryEntryLookup2, densityFunction4, (RegistryEntry<DensityFunction>)reference1, (RegistryEntry<DensityFunction>)reference2, OFFSET_OVERWORLD_AMPLIFIED, FACTOR_OVERWORLD_AMPLIFIED, JAGGEDNESS_OVERWORLD_AMPLIFIED, DEPTH_OVERWORLD_AMPLIFIED, SLOPED_CHEESE_OVERWORLD_AMPLIFIED, true);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 163 */     densityFunctionRegisterable.register(SLOPED_CHEESE_END, DensityFunctionTypes.add(DensityFunctionTypes.endIslands(0L), entryHolder(registryEntryLookup2, BASE_3D_NOISE_END)));
/*     */ 
/*     */     
/* 166 */     densityFunctionRegisterable.register(CAVES_SPAGHETTI_ROUGHNESS_FUNCTION_OVERWORLD, createCavesSpaghettiRoughnessOverworldFunction(registryEntryLookup));
/* 167 */     densityFunctionRegisterable.register(CAVES_SPAGHETTI_2D_THICKNESS_MODULATOR_OVERWORLD, DensityFunctionTypes.cacheOnce(DensityFunctionTypes.noiseInRange((RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)registryEntryLookup.getOrThrow(NoiseParametersKeys.SPAGHETTI_2D_THICKNESS), 2.0D, 1.0D, -0.6D, -1.3D)));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 173 */     densityFunctionRegisterable.register(CAVES_SPAGHETTI_2D_OVERWORLD, createCavesSpaghetti2dOverworldFunction(registryEntryLookup2, registryEntryLookup));
/* 174 */     densityFunctionRegisterable.register(CAVES_ENTRANCES_OVERWORLD, createCavesEntrancesOverworldFunction(registryEntryLookup2, registryEntryLookup));
/* 175 */     densityFunctionRegisterable.register(CAVES_NOODLE_OVERWORLD, createCavesNoodleOverworldFunction(registryEntryLookup2, registryEntryLookup));
/* 176 */     return (RegistryEntry<? extends DensityFunction>)densityFunctionRegisterable.register(CAVES_PILLARS_OVERWORLD, createCavePillarsOverworldFunction(registryEntryLookup));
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
/*     */   private static void registerSlopedCheeseFunction(Registerable<DensityFunction> densityFunctionRegisterable, RegistryEntryLookup<DensityFunction> densityFunctionLookup, DensityFunction jaggedNoise, RegistryEntry<DensityFunction> continents, RegistryEntry<DensityFunction> erosion, RegistryKey<DensityFunction> offsetKey, RegistryKey<DensityFunction> factorKey, RegistryKey<DensityFunction> jaggednessKey, RegistryKey<DensityFunction> depthKey, RegistryKey<DensityFunction> slopedCheeseKey, boolean amplified) {
/* 196 */     DensityFunctionTypes.Spline.DensityFunctionWrapper densityFunctionWrapper = new DensityFunctionTypes.Spline.DensityFunctionWrapper(continents);
/* 197 */     DensityFunctionTypes.Spline.DensityFunctionWrapper densityFunctionWrapper2 = new DensityFunctionTypes.Spline.DensityFunctionWrapper(erosion);
/*     */     
/* 199 */     DensityFunctionTypes.Spline.DensityFunctionWrapper densityFunctionWrapper3 = new DensityFunctionTypes.Spline.DensityFunctionWrapper((RegistryEntry<DensityFunction>)densityFunctionLookup.getOrThrow(RIDGES_OVERWORLD));
/*     */ 
/*     */     
/* 202 */     DensityFunctionTypes.Spline.DensityFunctionWrapper densityFunctionWrapper4 = new DensityFunctionTypes.Spline.DensityFunctionWrapper((RegistryEntry<DensityFunction>)densityFunctionLookup.getOrThrow(RIDGES_FOLDED_OVERWORLD));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 207 */     DensityFunction densityFunction = registerAndGetHolder(densityFunctionRegisterable, offsetKey, applyBlending(
/*     */           
/* 209 */           DensityFunctionTypes.add(DensityFunctionTypes.constant(-0.5037500262260437D), DensityFunctionTypes.spline(VanillaTerrainParametersCreator.createOffsetSpline(densityFunctionWrapper, densityFunctionWrapper2, densityFunctionWrapper4, amplified))), 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 214 */           DensityFunctionTypes.blendOffset()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 220 */     DensityFunction densityFunction2 = registerAndGetHolder(densityFunctionRegisterable, factorKey, applyBlending(
/*     */           
/* 222 */           DensityFunctionTypes.spline(VanillaTerrainParametersCreator.createFactorSpline(densityFunctionWrapper, densityFunctionWrapper2, densityFunctionWrapper3, densityFunctionWrapper4, amplified)), TEN_FUNCTION));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 230 */     DensityFunction densityFunction3 = registerAndGetHolder(densityFunctionRegisterable, depthKey, DensityFunctionTypes.add(DensityFunctionTypes.yClampedGradient(-64, 320, 1.5D, -1.5D), densityFunction));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 235 */     DensityFunction densityFunction4 = registerAndGetHolder(densityFunctionRegisterable, jaggednessKey, applyBlending(
/*     */           
/* 237 */           DensityFunctionTypes.spline(VanillaTerrainParametersCreator.createJaggednessSpline(densityFunctionWrapper, densityFunctionWrapper2, densityFunctionWrapper3, densityFunctionWrapper4, amplified)), ZERO_FUNCTION));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 244 */     DensityFunction densityFunction5 = DensityFunctionTypes.mul(densityFunction4, jaggedNoise.halfNegative());
/* 245 */     DensityFunction densityFunction6 = createInitialDensityFunction(densityFunction2, DensityFunctionTypes.add(densityFunction3, densityFunction5));
/* 246 */     densityFunctionRegisterable.register(slopedCheeseKey, DensityFunctionTypes.add(densityFunction6, entryHolder(densityFunctionLookup, BASE_3D_NOISE_OVERWORLD)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static DensityFunction registerAndGetHolder(Registerable<DensityFunction> densityFunctionRegisterable, RegistryKey<DensityFunction> key, DensityFunction densityFunction) {
/* 252 */     return new DensityFunctionTypes.RegistryEntryHolder((RegistryEntry<DensityFunction>)densityFunctionRegisterable.register(key, densityFunction));
/*     */   }
/*     */   
/*     */   private static DensityFunction entryHolder(RegistryEntryLookup<DensityFunction> densityFunctionRegisterable, RegistryKey<DensityFunction> key) {
/* 256 */     return new DensityFunctionTypes.RegistryEntryHolder((RegistryEntry<DensityFunction>)densityFunctionRegisterable.getOrThrow(key));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static DensityFunction createRidgesFoldedOverworldFunction(DensityFunction input) {
/* 262 */     return DensityFunctionTypes.mul(DensityFunctionTypes.add(DensityFunctionTypes.add(input.abs(), DensityFunctionTypes.constant(-0.6666666666666666D)).abs(), DensityFunctionTypes.constant(-0.3333333333333333D)), DensityFunctionTypes.constant(-3.0D));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float getPeaksValleysNoise(float weirdness) {
/* 269 */     return -(Math.abs(Math.abs(weirdness) - 0.6666667F) - 0.33333334F) * 3.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static DensityFunction createCavesSpaghettiRoughnessOverworldFunction(RegistryEntryLookup<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersLookup) {
/* 275 */     DensityFunction densityFunction = DensityFunctionTypes.noise((RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)noiseParametersLookup.getOrThrow(NoiseParametersKeys.SPAGHETTI_ROUGHNESS));
/*     */     
/* 277 */     DensityFunction densityFunction2 = DensityFunctionTypes.noiseInRange((RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)noiseParametersLookup.getOrThrow(NoiseParametersKeys.SPAGHETTI_ROUGHNESS_MODULATOR), 0.0D, -0.1D);
/*     */ 
/*     */     
/* 280 */     return DensityFunctionTypes.cacheOnce(DensityFunctionTypes.mul(densityFunction2, DensityFunctionTypes.add(densityFunction.abs(), DensityFunctionTypes.constant(-0.4D))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static DensityFunction createCavesEntrancesOverworldFunction(RegistryEntryLookup<DensityFunction> densityFunctionLookup, RegistryEntryLookup<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersLookup) {
/* 288 */     DensityFunction densityFunction = DensityFunctionTypes.cacheOnce(DensityFunctionTypes.noise((RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)noiseParametersLookup.getOrThrow(NoiseParametersKeys.SPAGHETTI_3D_RARITY), 2.0D, 1.0D));
/*     */ 
/*     */     
/* 291 */     DensityFunction densityFunction2 = DensityFunctionTypes.noiseInRange((RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)noiseParametersLookup.getOrThrow(NoiseParametersKeys.SPAGHETTI_3D_THICKNESS), -0.065D, -0.088D);
/*     */ 
/*     */     
/* 294 */     DensityFunction densityFunction3 = DensityFunctionTypes.weirdScaledSampler(densityFunction, (RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)noiseParametersLookup.getOrThrow(NoiseParametersKeys.SPAGHETTI_3D_1), DensityFunctionTypes.WeirdScaledSampler.RarityValueMapper.TYPE1);
/*     */ 
/*     */     
/* 297 */     DensityFunction densityFunction4 = DensityFunctionTypes.weirdScaledSampler(densityFunction, (RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)noiseParametersLookup.getOrThrow(NoiseParametersKeys.SPAGHETTI_3D_2), DensityFunctionTypes.WeirdScaledSampler.RarityValueMapper.TYPE1);
/*     */     
/* 299 */     DensityFunction densityFunction5 = DensityFunctionTypes.add(DensityFunctionTypes.max(densityFunction3, densityFunction4), densityFunction2).clamp(-1.0D, 1.0D);
/* 300 */     DensityFunction densityFunction6 = entryHolder(densityFunctionLookup, CAVES_SPAGHETTI_ROUGHNESS_FUNCTION_OVERWORLD);
/* 301 */     DensityFunction densityFunction7 = DensityFunctionTypes.noise((RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)noiseParametersLookup.getOrThrow(NoiseParametersKeys.CAVE_ENTRANCE), 0.75D, 0.5D);
/* 302 */     DensityFunction densityFunction8 = DensityFunctionTypes.add(
/* 303 */         DensityFunctionTypes.add(densityFunction7, DensityFunctionTypes.constant(0.37D)), DensityFunctionTypes.yClampedGradient(-10, 30, 0.3D, 0.0D));
/*     */     
/* 305 */     return DensityFunctionTypes.cacheOnce(DensityFunctionTypes.min(densityFunction8, DensityFunctionTypes.add(densityFunction6, densityFunction5)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static DensityFunction createCavesNoodleOverworldFunction(RegistryEntryLookup<DensityFunction> densityFunctionLookup, RegistryEntryLookup<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersLookup) {
/* 311 */     DensityFunction densityFunction = entryHolder(densityFunctionLookup, Y);
/* 312 */     int i = -64;
/* 313 */     int j = -60;
/* 314 */     int k = 320;
/*     */     
/* 316 */     DensityFunction densityFunction2 = verticalRangeChoice(densityFunction, DensityFunctionTypes.noise((RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)noiseParametersLookup.getOrThrow(NoiseParametersKeys.NOODLE), 1.0D, 1.0D), -60, 320, -1);
/*     */ 
/*     */     
/* 319 */     DensityFunction densityFunction3 = verticalRangeChoice(densityFunction, DensityFunctionTypes.noiseInRange((RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)noiseParametersLookup.getOrThrow(NoiseParametersKeys.NOODLE_THICKNESS), 1.0D, 1.0D, -0.05D, -0.1D), -60, 320, 0);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 325 */     double d = 2.6666666666666665D;
/*     */     
/* 327 */     DensityFunction densityFunction4 = verticalRangeChoice(densityFunction, DensityFunctionTypes.noise((RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)noiseParametersLookup.getOrThrow(NoiseParametersKeys.NOODLE_RIDGE_A), 2.6666666666666665D, 2.6666666666666665D), -60, 320, 0);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 334 */     DensityFunction densityFunction5 = verticalRangeChoice(densityFunction, DensityFunctionTypes.noise((RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)noiseParametersLookup.getOrThrow(NoiseParametersKeys.NOODLE_RIDGE_B), 2.6666666666666665D, 2.6666666666666665D), -60, 320, 0);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 340 */     DensityFunction densityFunction6 = DensityFunctionTypes.mul(
/* 341 */         DensityFunctionTypes.constant(1.5D), DensityFunctionTypes.max(densityFunction4.abs(), densityFunction5.abs()));
/*     */     
/* 343 */     return DensityFunctionTypes.rangeChoice(densityFunction2, -1000000.0D, 0.0D, 
/* 344 */         DensityFunctionTypes.constant(64.0D), DensityFunctionTypes.add(densityFunction3, densityFunction6));
/*     */   }
/*     */ 
/*     */   
/*     */   private static DensityFunction createCavePillarsOverworldFunction(RegistryEntryLookup<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersLookup) {
/* 349 */     double d = 25.0D;
/* 350 */     double e = 0.3D;
/* 351 */     DensityFunction densityFunction = DensityFunctionTypes.noise((RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)noiseParametersLookup.getOrThrow(NoiseParametersKeys.PILLAR), 25.0D, 0.3D);
/* 352 */     DensityFunction densityFunction2 = DensityFunctionTypes.noiseInRange((RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)noiseParametersLookup.getOrThrow(NoiseParametersKeys.PILLAR_RARENESS), 0.0D, -2.0D);
/* 353 */     DensityFunction densityFunction3 = DensityFunctionTypes.noiseInRange((RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)noiseParametersLookup.getOrThrow(NoiseParametersKeys.PILLAR_THICKNESS), 0.0D, 1.1D);
/* 354 */     DensityFunction densityFunction4 = DensityFunctionTypes.add(DensityFunctionTypes.mul(densityFunction, DensityFunctionTypes.constant(2.0D)), densityFunction2);
/* 355 */     return DensityFunctionTypes.cacheOnce(DensityFunctionTypes.mul(densityFunction4, densityFunction3.cube()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static DensityFunction createCavesSpaghetti2dOverworldFunction(RegistryEntryLookup<DensityFunction> densityFunctionLookup, RegistryEntryLookup<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersLookup) {
/* 361 */     DensityFunction densityFunction = DensityFunctionTypes.noise((RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)noiseParametersLookup.getOrThrow(NoiseParametersKeys.SPAGHETTI_2D_MODULATOR), 2.0D, 1.0D);
/*     */     
/* 363 */     DensityFunction densityFunction2 = DensityFunctionTypes.weirdScaledSampler(densityFunction, (RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)noiseParametersLookup.getOrThrow(NoiseParametersKeys.SPAGHETTI_2D), DensityFunctionTypes.WeirdScaledSampler.RarityValueMapper.TYPE2);
/*     */ 
/*     */     
/* 366 */     DensityFunction densityFunction3 = DensityFunctionTypes.noiseInRange((RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)noiseParametersLookup.getOrThrow(NoiseParametersKeys.SPAGHETTI_2D_ELEVATION), 0.0D, Math.floorDiv(-64, 8), 8.0D);
/*     */     
/* 368 */     DensityFunction densityFunction4 = entryHolder(densityFunctionLookup, CAVES_SPAGHETTI_2D_THICKNESS_MODULATOR_OVERWORLD);
/* 369 */     DensityFunction densityFunction5 = DensityFunctionTypes.add(densityFunction3, DensityFunctionTypes.yClampedGradient(-64, 320, 8.0D, -40.0D)).abs();
/* 370 */     DensityFunction densityFunction6 = DensityFunctionTypes.add(densityFunction5, densityFunction4).cube();
/* 371 */     double d = 0.083D;
/*     */     
/* 373 */     DensityFunction densityFunction7 = DensityFunctionTypes.add(densityFunction2, DensityFunctionTypes.mul(DensityFunctionTypes.constant(0.083D), densityFunction4));
/*     */     
/* 375 */     return DensityFunctionTypes.max(densityFunction7, densityFunction6).clamp(-1.0D, 1.0D);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static DensityFunction createCavesFunction(RegistryEntryLookup<DensityFunction> densityFunctionLookup, RegistryEntryLookup<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersLookup, DensityFunction slopedCheese) {
/* 383 */     DensityFunction densityFunction = entryHolder(densityFunctionLookup, CAVES_SPAGHETTI_2D_OVERWORLD);
/* 384 */     DensityFunction densityFunction2 = entryHolder(densityFunctionLookup, CAVES_SPAGHETTI_ROUGHNESS_FUNCTION_OVERWORLD);
/* 385 */     DensityFunction densityFunction3 = DensityFunctionTypes.noise((RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)noiseParametersLookup.getOrThrow(NoiseParametersKeys.CAVE_LAYER), 8.0D);
/* 386 */     DensityFunction densityFunction4 = DensityFunctionTypes.mul(DensityFunctionTypes.constant(4.0D), densityFunction3.square());
/* 387 */     DensityFunction densityFunction5 = DensityFunctionTypes.noise((RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)noiseParametersLookup.getOrThrow(NoiseParametersKeys.CAVE_CHEESE), 0.6666666666666666D);
/* 388 */     DensityFunction densityFunction6 = DensityFunctionTypes.add(
/* 389 */         DensityFunctionTypes.add(DensityFunctionTypes.constant(0.27D), densityFunction5).clamp(-1.0D, 1.0D), 
/* 390 */         DensityFunctionTypes.add(DensityFunctionTypes.constant(1.5D), DensityFunctionTypes.mul(DensityFunctionTypes.constant(-0.64D), slopedCheese)).clamp(0.0D, 0.5D));
/*     */     
/* 392 */     DensityFunction densityFunction7 = DensityFunctionTypes.add(densityFunction4, densityFunction6);
/*     */     
/* 394 */     DensityFunction densityFunction8 = DensityFunctionTypes.min(DensityFunctionTypes.min(densityFunction7, entryHolder(densityFunctionLookup, CAVES_ENTRANCES_OVERWORLD)), DensityFunctionTypes.add(densityFunction, densityFunction2));
/*     */ 
/*     */     
/* 397 */     DensityFunction densityFunction9 = entryHolder(densityFunctionLookup, CAVES_PILLARS_OVERWORLD);
/*     */     
/* 399 */     DensityFunction densityFunction10 = DensityFunctionTypes.rangeChoice(densityFunction9, -1000000.0D, 0.03D, DensityFunctionTypes.constant(-1000000.0D), densityFunction9);
/*     */     
/* 401 */     return DensityFunctionTypes.max(densityFunction8, densityFunction10);
/*     */   }
/*     */   
/*     */   private static DensityFunction applyBlendDensity(DensityFunction density) {
/* 405 */     DensityFunction densityFunction = DensityFunctionTypes.blendDensity(density);
/* 406 */     return DensityFunctionTypes.mul(DensityFunctionTypes.interpolated(densityFunction), DensityFunctionTypes.constant(0.64D)).squeeze();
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
/*     */   protected static NoiseRouter createSurfaceNoiseRouter(RegistryEntryLookup<DensityFunction> densityFunctionLookup, RegistryEntryLookup<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersLookup, boolean largeBiomes, boolean amplified) {
/* 420 */     DensityFunction densityFunction = DensityFunctionTypes.noise((RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)noiseParametersLookup.getOrThrow(NoiseParametersKeys.AQUIFER_BARRIER), 0.5D);
/* 421 */     DensityFunction densityFunction2 = DensityFunctionTypes.noise((RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)noiseParametersLookup.getOrThrow(NoiseParametersKeys.AQUIFER_FLUID_LEVEL_FLOODEDNESS), 0.67D);
/*     */     
/* 423 */     DensityFunction densityFunction3 = DensityFunctionTypes.noise((RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)noiseParametersLookup.getOrThrow(NoiseParametersKeys.AQUIFER_FLUID_LEVEL_SPREAD), 0.7142857142857143D);
/*     */     
/* 425 */     DensityFunction densityFunction4 = DensityFunctionTypes.noise((RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)noiseParametersLookup.getOrThrow(NoiseParametersKeys.AQUIFER_LAVA));
/* 426 */     DensityFunction densityFunction5 = entryHolder(densityFunctionLookup, SHIFT_X);
/* 427 */     DensityFunction densityFunction6 = entryHolder(densityFunctionLookup, SHIFT_Z);
/*     */     
/* 429 */     DensityFunction densityFunction7 = DensityFunctionTypes.shiftedNoise(densityFunction5, densityFunction6, 0.25D, (RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)noiseParametersLookup.getOrThrow(largeBiomes ? NoiseParametersKeys.TEMPERATURE_LARGE : NoiseParametersKeys.TEMPERATURE));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 435 */     DensityFunction densityFunction8 = DensityFunctionTypes.shiftedNoise(densityFunction5, densityFunction6, 0.25D, (RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)noiseParametersLookup.getOrThrow(largeBiomes ? NoiseParametersKeys.VEGETATION_LARGE : NoiseParametersKeys.VEGETATION));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 441 */     DensityFunction densityFunction9 = entryHolder(densityFunctionLookup, largeBiomes ? FACTOR_OVERWORLD_LARGE_BIOME : (amplified ? FACTOR_OVERWORLD_AMPLIFIED : FACTOR_OVERWORLD));
/*     */ 
/*     */     
/* 444 */     DensityFunction densityFunction10 = entryHolder(densityFunctionLookup, largeBiomes ? DEPTH_OVERWORLD_LARGE_BIOME : (amplified ? DEPTH_OVERWORLD_AMPLIFIED : DEPTH_OVERWORLD));
/*     */     
/* 446 */     DensityFunction densityFunction11 = createInitialDensityFunction(DensityFunctionTypes.cache2d(densityFunction9), densityFunction10);
/*     */     
/* 448 */     DensityFunction densityFunction12 = entryHolder(densityFunctionLookup, largeBiomes ? SLOPED_CHEESE_OVERWORLD_LARGE_BIOME : (amplified ? SLOPED_CHEESE_OVERWORLD_AMPLIFIED : SLOPED_CHEESE_OVERWORLD));
/*     */ 
/*     */     
/* 451 */     DensityFunction densityFunction13 = DensityFunctionTypes.min(densityFunction12, DensityFunctionTypes.mul(DensityFunctionTypes.constant(5.0D), entryHolder(densityFunctionLookup, CAVES_ENTRANCES_OVERWORLD)));
/*     */ 
/*     */     
/* 454 */     DensityFunction densityFunction14 = DensityFunctionTypes.rangeChoice(densityFunction12, -1000000.0D, 1.5625D, densityFunction13, createCavesFunction(densityFunctionLookup, noiseParametersLookup, densityFunction12));
/*     */ 
/*     */     
/* 457 */     DensityFunction densityFunction15 = DensityFunctionTypes.min(applyBlendDensity(applySurfaceSlides(amplified, densityFunction14)), entryHolder(densityFunctionLookup, CAVES_NOODLE_OVERWORLD));
/*     */     
/* 459 */     DensityFunction densityFunction16 = entryHolder(densityFunctionLookup, Y);
/* 460 */     int i = Stream.<OreVeinSampler.VeinType>of(OreVeinSampler.VeinType.values()).mapToInt(veinType -> veinType.minY).min().orElse(-DimensionType.MIN_HEIGHT * 2);
/* 461 */     int j = Stream.<OreVeinSampler.VeinType>of(OreVeinSampler.VeinType.values()).mapToInt(veinType -> veinType.maxY).max().orElse(-DimensionType.MIN_HEIGHT * 2);
/*     */     
/* 463 */     DensityFunction densityFunction17 = verticalRangeChoice(densityFunction16, DensityFunctionTypes.noise((RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)noiseParametersLookup.getOrThrow(NoiseParametersKeys.ORE_VEININESS), 1.5D, 1.5D), i, j, 0);
/*     */     
/* 465 */     float f = 4.0F;
/*     */     
/* 467 */     DensityFunction densityFunction18 = verticalRangeChoice(densityFunction16, DensityFunctionTypes.noise((RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)noiseParametersLookup.getOrThrow(NoiseParametersKeys.ORE_VEIN_A), 4.0D, 4.0D), i, j, 0).abs();
/*     */ 
/*     */ 
/*     */     
/* 471 */     DensityFunction densityFunction19 = verticalRangeChoice(densityFunction16, DensityFunctionTypes.noise((RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)noiseParametersLookup.getOrThrow(NoiseParametersKeys.ORE_VEIN_B), 4.0D, 4.0D), i, j, 0).abs();
/*     */ 
/*     */ 
/*     */     
/* 475 */     DensityFunction densityFunction20 = DensityFunctionTypes.add(DensityFunctionTypes.constant(-0.07999999821186066D), DensityFunctionTypes.max(densityFunction18, densityFunction19));
/*     */     
/* 477 */     DensityFunction densityFunction21 = DensityFunctionTypes.noise((RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)noiseParametersLookup.getOrThrow(NoiseParametersKeys.ORE_GAP));
/* 478 */     return new NoiseRouter(densityFunction, densityFunction2, densityFunction3, densityFunction4, densityFunction7, densityFunction8, 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 485 */         entryHolder(densityFunctionLookup, largeBiomes ? CONTINENTS_OVERWORLD_LARGE_BIOME : CONTINENTS_OVERWORLD), 
/* 486 */         entryHolder(densityFunctionLookup, largeBiomes ? EROSION_OVERWORLD_LARGE_BIOME : EROSION_OVERWORLD), densityFunction10, 
/*     */         
/* 488 */         entryHolder(densityFunctionLookup, RIDGES_OVERWORLD), 
/* 489 */         applySurfaceSlides(amplified, DensityFunctionTypes.add(densityFunction11, DensityFunctionTypes.constant(-0.703125D)).clamp(-64.0D, 64.0D)), densityFunction15, densityFunction17, densityFunction20, densityFunction21);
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
/*     */   private static NoiseRouter createMultiNoiseDependentNoiseRouter(RegistryEntryLookup<DensityFunction> densityFunctionLookup, RegistryEntryLookup<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersLookup, DensityFunction density) {
/* 502 */     DensityFunction densityFunction = entryHolder(densityFunctionLookup, SHIFT_X);
/* 503 */     DensityFunction densityFunction2 = entryHolder(densityFunctionLookup, SHIFT_Z);
/*     */     
/* 505 */     DensityFunction densityFunction3 = DensityFunctionTypes.shiftedNoise(densityFunction, densityFunction2, 0.25D, (RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)noiseParametersLookup.getOrThrow(NoiseParametersKeys.TEMPERATURE));
/*     */ 
/*     */     
/* 508 */     DensityFunction densityFunction4 = DensityFunctionTypes.shiftedNoise(densityFunction, densityFunction2, 0.25D, (RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters>)noiseParametersLookup.getOrThrow(NoiseParametersKeys.VEGETATION));
/*     */     
/* 510 */     DensityFunction densityFunction5 = applyBlendDensity(density);
/* 511 */     return new NoiseRouter(
/* 512 */         DensityFunctionTypes.zero(), 
/* 513 */         DensityFunctionTypes.zero(), 
/* 514 */         DensityFunctionTypes.zero(), 
/* 515 */         DensityFunctionTypes.zero(), densityFunction3, densityFunction4, 
/*     */ 
/*     */         
/* 518 */         DensityFunctionTypes.zero(), 
/* 519 */         DensityFunctionTypes.zero(), 
/* 520 */         DensityFunctionTypes.zero(), 
/* 521 */         DensityFunctionTypes.zero(), 
/* 522 */         DensityFunctionTypes.zero(), densityFunction5, 
/*     */         
/* 524 */         DensityFunctionTypes.zero(), 
/* 525 */         DensityFunctionTypes.zero(), 
/* 526 */         DensityFunctionTypes.zero());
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
/*     */   private static DensityFunction applySurfaceSlides(boolean amplified, DensityFunction density) {
/* 539 */     return applySlides(density, -64, 384, amplified ? 16 : 80, amplified ? 0 : 64, -0.078125D, 0, 24, amplified ? 0.4D : 0.1171875D);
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
/*     */   private static DensityFunction applyCavesSlides(RegistryEntryLookup<DensityFunction> densityFunctionLookup, int minY, int maxY) {
/* 551 */     return applySlides(entryHolder(densityFunctionLookup, BASE_3D_NOISE_NETHER), minY, maxY, 24, 0, 0.9375D, -8, 24, 2.5D);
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
/*     */   private static DensityFunction applyFloatingIslandsSlides(DensityFunction function, int minY, int maxY) {
/* 563 */     return applySlides(function, minY, maxY, 72, -184, -23.4375D, 4, 32, -0.234375D);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected static NoiseRouter createNetherNoiseRouter(RegistryEntryLookup<DensityFunction> densityFunctionLookup, RegistryEntryLookup<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersLookup) {
/* 574 */     return createMultiNoiseDependentNoiseRouter(densityFunctionLookup, noiseParametersLookup, applyCavesSlides(densityFunctionLookup, 0, 128));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected static NoiseRouter createCavesNoiseRouter(RegistryEntryLookup<DensityFunction> densityFunctionLookup, RegistryEntryLookup<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersLookup) {
/* 585 */     return createMultiNoiseDependentNoiseRouter(densityFunctionLookup, noiseParametersLookup, applyCavesSlides(densityFunctionLookup, -64, 192));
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
/*     */   protected static NoiseRouter createFloatingIslandsNoiseRouter(RegistryEntryLookup<DensityFunction> densityFunctionLookup, RegistryEntryLookup<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersLookup) {
/* 597 */     return createMultiNoiseDependentNoiseRouter(densityFunctionLookup, noiseParametersLookup, applyFloatingIslandsSlides(entryHolder(densityFunctionLookup, BASE_3D_NOISE_END), 0, 256));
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
/*     */   private static DensityFunction applyEndSlides(DensityFunction slopedCheese) {
/* 609 */     return applyFloatingIslandsSlides(slopedCheese, 0, 128);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected static NoiseRouter createEndNoiseRouter(RegistryEntryLookup<DensityFunction> densityFunctionLookup) {
/* 618 */     DensityFunction densityFunction = DensityFunctionTypes.cache2d(DensityFunctionTypes.endIslands(0L));
/* 619 */     DensityFunction densityFunction2 = applyBlendDensity(applyEndSlides(entryHolder(densityFunctionLookup, SLOPED_CHEESE_END)));
/* 620 */     return new NoiseRouter(
/* 621 */         DensityFunctionTypes.zero(), 
/* 622 */         DensityFunctionTypes.zero(), 
/* 623 */         DensityFunctionTypes.zero(), 
/* 624 */         DensityFunctionTypes.zero(), 
/* 625 */         DensityFunctionTypes.zero(), 
/* 626 */         DensityFunctionTypes.zero(), 
/* 627 */         DensityFunctionTypes.zero(), densityFunction, 
/*     */         
/* 629 */         DensityFunctionTypes.zero(), 
/* 630 */         DensityFunctionTypes.zero(), 
/* 631 */         applyEndSlides(DensityFunctionTypes.add(densityFunction, DensityFunctionTypes.constant(-0.703125D))), densityFunction2, 
/*     */         
/* 633 */         DensityFunctionTypes.zero(), 
/* 634 */         DensityFunctionTypes.zero(), 
/* 635 */         DensityFunctionTypes.zero());
/*     */   }
/*     */ 
/*     */   
/*     */   protected static NoiseRouter createMissingNoiseRouter() {
/* 640 */     return new NoiseRouter(
/* 641 */         DensityFunctionTypes.zero(), 
/* 642 */         DensityFunctionTypes.zero(), 
/* 643 */         DensityFunctionTypes.zero(), 
/* 644 */         DensityFunctionTypes.zero(), 
/* 645 */         DensityFunctionTypes.zero(), 
/* 646 */         DensityFunctionTypes.zero(), 
/* 647 */         DensityFunctionTypes.zero(), 
/* 648 */         DensityFunctionTypes.zero(), 
/* 649 */         DensityFunctionTypes.zero(), 
/* 650 */         DensityFunctionTypes.zero(), 
/* 651 */         DensityFunctionTypes.zero(), 
/* 652 */         DensityFunctionTypes.zero(), 
/* 653 */         DensityFunctionTypes.zero(), 
/* 654 */         DensityFunctionTypes.zero(), 
/* 655 */         DensityFunctionTypes.zero());
/*     */   }
/*     */ 
/*     */   
/*     */   private static DensityFunction applyBlending(DensityFunction function, DensityFunction blendOffset) {
/* 660 */     DensityFunction densityFunction = DensityFunctionTypes.lerp(DensityFunctionTypes.blendAlpha(), blendOffset, function);
/* 661 */     return DensityFunctionTypes.flatCache(DensityFunctionTypes.cache2d(densityFunction));
/*     */   }
/*     */   
/*     */   private static DensityFunction createInitialDensityFunction(DensityFunction factor, DensityFunction depth) {
/* 665 */     DensityFunction densityFunction = DensityFunctionTypes.mul(depth, factor);
/* 666 */     return DensityFunctionTypes.mul(DensityFunctionTypes.constant(4.0D), densityFunction.quarterNegative());
/*     */   }
/*     */ 
/*     */   
/*     */   private static DensityFunction verticalRangeChoice(DensityFunction y, DensityFunction whenInRange, int minInclusive, int maxInclusive, int whenOutOfRange) {
/* 671 */     return DensityFunctionTypes.interpolated(DensityFunctionTypes.rangeChoice(y, minInclusive, (maxInclusive + 1), whenInRange, DensityFunctionTypes.constant(whenOutOfRange)));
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static DensityFunction applySlides(DensityFunction density, int minY, int maxY, int topRelativeMinY, int topRelativeMaxY, double topDensity, int bottomRelativeMinY, int bottomRelativeMaxY, double bottomDensity) {
/* 702 */     densityFunction = density; DensityFunction densityFunction2 = DensityFunctionTypes.yClampedGradient(minY + maxY - topRelativeMinY, minY + maxY - topRelativeMaxY, 1.0D, 0.0D); densityFunction = DensityFunctionTypes.lerp(densityFunction2, topDensity, densityFunction);
/* 703 */     DensityFunction densityFunction3 = DensityFunctionTypes.yClampedGradient(minY + bottomRelativeMinY, minY + bottomRelativeMaxY, 0.0D, 1.0D);
/* 704 */     return DensityFunctionTypes.lerp(densityFunction3, bottomDensity, densityFunction);
/*     */   }
/*     */   
/*     */   protected static final class CaveScaler {
/*     */     protected static double scaleCaves(double value) {
/* 709 */       if (value < -0.75D)
/* 710 */         return 0.5D; 
/* 711 */       if (value < -0.5D)
/* 712 */         return 0.75D; 
/* 713 */       if (value < 0.5D) {
/* 714 */         return 1.0D;
/*     */       }
/* 716 */       return (value < 0.75D) ? 2.0D : 3.0D;
/*     */     }
/*     */ 
/*     */     
/*     */     protected static double scaleTunnels(double value) {
/* 721 */       if (value < -0.5D)
/* 722 */         return 0.75D; 
/* 723 */       if (value < 0.0D) {
/* 724 */         return 1.0D;
/*     */       }
/* 726 */       return (value < 0.5D) ? 1.5D : 2.0D;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\densityfunction\DensityFunctions.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */