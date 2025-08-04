/*     */ package net.minecraft.world.gen.noise;
/*     */ 
/*     */ import net.minecraft.registry.Registerable;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
/*     */ 
/*     */ public class BuiltinNoiseParameters
/*     */ {
/*     */   @Deprecated
/*     */   public static final DoublePerlinNoiseSampler.NoiseParameters OFFSET = new DoublePerlinNoiseSampler.NoiseParameters(-3, 1.0D, new double[] { 1.0D, 1.0D, 0.0D });
/*     */   
/*     */   public static void bootstrap(Registerable<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersRegisterable) {
/*  13 */     register(noiseParametersRegisterable, 0, NoiseParametersKeys.TEMPERATURE, NoiseParametersKeys.VEGETATION, NoiseParametersKeys.CONTINENTALNESS, NoiseParametersKeys.EROSION);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  21 */     register(noiseParametersRegisterable, -2, NoiseParametersKeys.TEMPERATURE_LARGE, NoiseParametersKeys.VEGETATION_LARGE, NoiseParametersKeys.CONTINENTALNESS_LARGE, NoiseParametersKeys.EROSION_LARGE);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  28 */     register(noiseParametersRegisterable, NoiseParametersKeys.RIDGE, -7, 1.0D, new double[] { 2.0D, 1.0D, 0.0D, 0.0D, 0.0D });
/*  29 */     noiseParametersRegisterable.register(NoiseParametersKeys.OFFSET, OFFSET);
/*  30 */     register(noiseParametersRegisterable, NoiseParametersKeys.AQUIFER_BARRIER, -3, 1.0D, new double[0]);
/*  31 */     register(noiseParametersRegisterable, NoiseParametersKeys.AQUIFER_FLUID_LEVEL_FLOODEDNESS, -7, 1.0D, new double[0]);
/*  32 */     register(noiseParametersRegisterable, NoiseParametersKeys.AQUIFER_LAVA, -1, 1.0D, new double[0]);
/*  33 */     register(noiseParametersRegisterable, NoiseParametersKeys.AQUIFER_FLUID_LEVEL_SPREAD, -5, 1.0D, new double[0]);
/*  34 */     register(noiseParametersRegisterable, NoiseParametersKeys.PILLAR, -7, 1.0D, new double[] { 1.0D });
/*  35 */     register(noiseParametersRegisterable, NoiseParametersKeys.PILLAR_RARENESS, -8, 1.0D, new double[0]);
/*  36 */     register(noiseParametersRegisterable, NoiseParametersKeys.PILLAR_THICKNESS, -8, 1.0D, new double[0]);
/*  37 */     register(noiseParametersRegisterable, NoiseParametersKeys.SPAGHETTI_2D, -7, 1.0D, new double[0]);
/*  38 */     register(noiseParametersRegisterable, NoiseParametersKeys.SPAGHETTI_2D_ELEVATION, -8, 1.0D, new double[0]);
/*  39 */     register(noiseParametersRegisterable, NoiseParametersKeys.SPAGHETTI_2D_MODULATOR, -11, 1.0D, new double[0]);
/*  40 */     register(noiseParametersRegisterable, NoiseParametersKeys.SPAGHETTI_2D_THICKNESS, -11, 1.0D, new double[0]);
/*  41 */     register(noiseParametersRegisterable, NoiseParametersKeys.SPAGHETTI_3D_1, -7, 1.0D, new double[0]);
/*  42 */     register(noiseParametersRegisterable, NoiseParametersKeys.SPAGHETTI_3D_2, -7, 1.0D, new double[0]);
/*  43 */     register(noiseParametersRegisterable, NoiseParametersKeys.SPAGHETTI_3D_RARITY, -11, 1.0D, new double[0]);
/*  44 */     register(noiseParametersRegisterable, NoiseParametersKeys.SPAGHETTI_3D_THICKNESS, -8, 1.0D, new double[0]);
/*  45 */     register(noiseParametersRegisterable, NoiseParametersKeys.SPAGHETTI_ROUGHNESS, -5, 1.0D, new double[0]);
/*  46 */     register(noiseParametersRegisterable, NoiseParametersKeys.SPAGHETTI_ROUGHNESS_MODULATOR, -8, 1.0D, new double[0]);
/*  47 */     register(noiseParametersRegisterable, NoiseParametersKeys.CAVE_ENTRANCE, -7, 0.4D, new double[] { 0.5D, 1.0D });
/*  48 */     register(noiseParametersRegisterable, NoiseParametersKeys.CAVE_LAYER, -8, 1.0D, new double[0]);
/*  49 */     register(noiseParametersRegisterable, NoiseParametersKeys.CAVE_CHEESE, -8, 0.5D, new double[] { 1.0D, 2.0D, 1.0D, 2.0D, 1.0D, 0.0D, 2.0D, 0.0D });
/*  50 */     register(noiseParametersRegisterable, NoiseParametersKeys.ORE_VEININESS, -8, 1.0D, new double[0]);
/*  51 */     register(noiseParametersRegisterable, NoiseParametersKeys.ORE_VEIN_A, -7, 1.0D, new double[0]);
/*  52 */     register(noiseParametersRegisterable, NoiseParametersKeys.ORE_VEIN_B, -7, 1.0D, new double[0]);
/*  53 */     register(noiseParametersRegisterable, NoiseParametersKeys.ORE_GAP, -5, 1.0D, new double[0]);
/*  54 */     register(noiseParametersRegisterable, NoiseParametersKeys.NOODLE, -8, 1.0D, new double[0]);
/*  55 */     register(noiseParametersRegisterable, NoiseParametersKeys.NOODLE_THICKNESS, -8, 1.0D, new double[0]);
/*  56 */     register(noiseParametersRegisterable, NoiseParametersKeys.NOODLE_RIDGE_A, -7, 1.0D, new double[0]);
/*  57 */     register(noiseParametersRegisterable, NoiseParametersKeys.NOODLE_RIDGE_B, -7, 1.0D, new double[0]);
/*  58 */     register(noiseParametersRegisterable, NoiseParametersKeys.JAGGED, -16, 1.0D, new double[] { 1.0D, 1.0D, 1.0D, 1.0D, 1.0D, 1.0D, 1.0D, 1.0D, 1.0D, 1.0D, 1.0D, 1.0D, 1.0D, 1.0D, 1.0D });
/*  59 */     register(noiseParametersRegisterable, NoiseParametersKeys.SURFACE, -6, 1.0D, new double[] { 1.0D, 1.0D });
/*  60 */     register(noiseParametersRegisterable, NoiseParametersKeys.SURFACE_SECONDARY, -6, 1.0D, new double[] { 1.0D, 0.0D, 1.0D });
/*  61 */     register(noiseParametersRegisterable, NoiseParametersKeys.CLAY_BANDS_OFFSET, -8, 1.0D, new double[0]);
/*  62 */     register(noiseParametersRegisterable, NoiseParametersKeys.BADLANDS_PILLAR, -2, 1.0D, new double[] { 1.0D, 1.0D, 1.0D });
/*  63 */     register(noiseParametersRegisterable, NoiseParametersKeys.BADLANDS_PILLAR_ROOF, -8, 1.0D, new double[0]);
/*  64 */     register(noiseParametersRegisterable, NoiseParametersKeys.BADLANDS_SURFACE, -6, 1.0D, new double[] { 1.0D, 1.0D });
/*  65 */     register(noiseParametersRegisterable, NoiseParametersKeys.ICEBERG_PILLAR, -6, 1.0D, new double[] { 1.0D, 1.0D, 1.0D });
/*  66 */     register(noiseParametersRegisterable, NoiseParametersKeys.ICEBERG_PILLAR_ROOF, -3, 1.0D, new double[0]);
/*  67 */     register(noiseParametersRegisterable, NoiseParametersKeys.ICEBERG_SURFACE, -6, 1.0D, new double[] { 1.0D, 1.0D });
/*  68 */     register(noiseParametersRegisterable, NoiseParametersKeys.SURFACE_SWAMP, -2, 1.0D, new double[0]);
/*  69 */     register(noiseParametersRegisterable, NoiseParametersKeys.CALCITE, -9, 1.0D, new double[] { 1.0D, 1.0D, 1.0D });
/*  70 */     register(noiseParametersRegisterable, NoiseParametersKeys.GRAVEL, -8, 1.0D, new double[] { 1.0D, 1.0D, 1.0D });
/*  71 */     register(noiseParametersRegisterable, NoiseParametersKeys.POWDER_SNOW, -6, 1.0D, new double[] { 1.0D, 1.0D, 1.0D });
/*  72 */     register(noiseParametersRegisterable, NoiseParametersKeys.PACKED_ICE, -7, 1.0D, new double[] { 1.0D, 1.0D, 1.0D });
/*  73 */     register(noiseParametersRegisterable, NoiseParametersKeys.ICE, -4, 1.0D, new double[] { 1.0D, 1.0D, 1.0D });
/*  74 */     register(noiseParametersRegisterable, NoiseParametersKeys.SOUL_SAND_LAYER, -8, 1.0D, new double[] { 1.0D, 1.0D, 1.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.013333333333333334D });
/*  75 */     register(noiseParametersRegisterable, NoiseParametersKeys.GRAVEL_LAYER, -8, 1.0D, new double[] { 1.0D, 1.0D, 1.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.013333333333333334D });
/*  76 */     register(noiseParametersRegisterable, NoiseParametersKeys.PATCH, -5, 1.0D, new double[] { 0.0D, 0.0D, 0.0D, 0.0D, 0.013333333333333334D });
/*  77 */     register(noiseParametersRegisterable, NoiseParametersKeys.NETHERRACK, -3, 1.0D, new double[] { 0.0D, 0.0D, 0.35D });
/*  78 */     register(noiseParametersRegisterable, NoiseParametersKeys.NETHER_WART, -3, 1.0D, new double[] { 0.0D, 0.0D, 0.9D });
/*  79 */     register(noiseParametersRegisterable, NoiseParametersKeys.NETHER_STATE_SELECTOR, -4, 1.0D, new double[0]);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void register(Registerable<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersRegisterable, int octaveOffset, RegistryKey<DoublePerlinNoiseSampler.NoiseParameters> temperatureKey, RegistryKey<DoublePerlinNoiseSampler.NoiseParameters> vegetationKey, RegistryKey<DoublePerlinNoiseSampler.NoiseParameters> continentalnessKey, RegistryKey<DoublePerlinNoiseSampler.NoiseParameters> erosionKey) {
/*  90 */     register(noiseParametersRegisterable, temperatureKey, -10 + octaveOffset, 1.5D, new double[] { 0.0D, 1.0D, 0.0D, 0.0D, 0.0D });
/*  91 */     register(noiseParametersRegisterable, vegetationKey, -8 + octaveOffset, 1.0D, new double[] { 1.0D, 0.0D, 0.0D, 0.0D, 0.0D });
/*  92 */     register(noiseParametersRegisterable, continentalnessKey, -9 + octaveOffset, 1.0D, new double[] { 1.0D, 2.0D, 2.0D, 2.0D, 1.0D, 1.0D, 1.0D, 1.0D });
/*  93 */     register(noiseParametersRegisterable, erosionKey, -9 + octaveOffset, 1.0D, new double[] { 1.0D, 0.0D, 1.0D, 1.0D });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void register(Registerable<DoublePerlinNoiseSampler.NoiseParameters> noiseParametersRegisterable, RegistryKey<DoublePerlinNoiseSampler.NoiseParameters> key, int firstOctave, double firstAmplitude, double... amplitudes) {
/* 103 */     noiseParametersRegisterable.register(key, new DoublePerlinNoiseSampler.NoiseParameters(firstOctave, firstAmplitude, amplitudes));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\noise\BuiltinNoiseParameters.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */