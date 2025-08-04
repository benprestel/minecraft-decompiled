/*      */ package net.minecraft.world.biome.source.util;
/*      */ 
/*      */ import com.mojang.datafixers.util.Pair;
/*      */ import java.util.List;
/*      */ import java.util.function.Consumer;
/*      */ import net.minecraft.SharedConstants;
/*      */ import net.minecraft.registry.BuiltinRegistries;
/*      */ import net.minecraft.registry.RegistryKey;
/*      */ import net.minecraft.registry.RegistryKeys;
/*      */ import net.minecraft.registry.RegistryWrapper;
/*      */ import net.minecraft.registry.entry.RegistryEntry;
/*      */ import net.minecraft.util.annotation.Debug;
/*      */ import net.minecraft.util.function.ToFloatFunction;
/*      */ import net.minecraft.util.math.Spline;
/*      */ import net.minecraft.world.biome.Biome;
/*      */ import net.minecraft.world.biome.BiomeKeys;
/*      */ import net.minecraft.world.gen.densityfunction.DensityFunction;
/*      */ import net.minecraft.world.gen.densityfunction.DensityFunctionTypes;
/*      */ import net.minecraft.world.gen.densityfunction.DensityFunctions;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public final class VanillaBiomeParameters
/*      */ {
/*      */   private static final float MAX_VALLEY_WEIRDNESS = 0.05F;
/*      */   private static final float MAX_LOW_WEIRDNESS = 0.26666668F;
/*      */   public static final float MAX_MID_WEIRDNESS = 0.4F;
/*      */   private static final float MAX_SECOND_HIGH_WEIRDNESS = 0.93333334F;
/*      */   private static final float field_34501 = 0.1F;
/*      */   public static final float MAX_HIGH_WEIRDNESS = 0.56666666F;
/*      */   private static final float MAX_PEAK_WEIRDNESS = 0.7666667F;
/*      */   public static final float field_35042 = -0.11F;
/*      */   public static final float field_35043 = 0.03F;
/*      */   public static final float field_35044 = 0.3F;
/*      */   public static final float field_35045 = -0.78F;
/*      */   public static final float field_35046 = -0.375F;
/*      */   private static final float field_39134 = -0.225F;
/*      */   private static final float field_39135 = 0.9F;
/*      */   private final MultiNoiseUtil.ParameterRange defaultParameter = MultiNoiseUtil.ParameterRange.of(-1.0F, 1.0F);
/*      */   private final MultiNoiseUtil.ParameterRange[] temperatureParameters = new MultiNoiseUtil.ParameterRange[] { MultiNoiseUtil.ParameterRange.of(-1.0F, -0.45F), MultiNoiseUtil.ParameterRange.of(-0.45F, -0.15F), MultiNoiseUtil.ParameterRange.of(-0.15F, 0.2F), MultiNoiseUtil.ParameterRange.of(0.2F, 0.55F), MultiNoiseUtil.ParameterRange.of(0.55F, 1.0F) };
/*      */   private final MultiNoiseUtil.ParameterRange[] humidityParameters = new MultiNoiseUtil.ParameterRange[] { MultiNoiseUtil.ParameterRange.of(-1.0F, -0.35F), MultiNoiseUtil.ParameterRange.of(-0.35F, -0.1F), MultiNoiseUtil.ParameterRange.of(-0.1F, 0.1F), MultiNoiseUtil.ParameterRange.of(0.1F, 0.3F), MultiNoiseUtil.ParameterRange.of(0.3F, 1.0F) };
/*      */   private final MultiNoiseUtil.ParameterRange[] erosionParameters = new MultiNoiseUtil.ParameterRange[] { MultiNoiseUtil.ParameterRange.of(-1.0F, -0.78F), MultiNoiseUtil.ParameterRange.of(-0.78F, -0.375F), MultiNoiseUtil.ParameterRange.of(-0.375F, -0.2225F), MultiNoiseUtil.ParameterRange.of(-0.2225F, 0.05F), MultiNoiseUtil.ParameterRange.of(0.05F, 0.45F), MultiNoiseUtil.ParameterRange.of(0.45F, 0.55F), MultiNoiseUtil.ParameterRange.of(0.55F, 1.0F) };
/*      */   private final MultiNoiseUtil.ParameterRange frozenTemperature = this.temperatureParameters[0];
/*      */   private final MultiNoiseUtil.ParameterRange nonFrozenTemperatureParameters = MultiNoiseUtil.ParameterRange.combine(this.temperatureParameters[1], this.temperatureParameters[4]);
/*      */   private final MultiNoiseUtil.ParameterRange mushroomFieldsContinentalness = MultiNoiseUtil.ParameterRange.of(-1.2F, -1.05F);
/*      */   private final MultiNoiseUtil.ParameterRange deepOceanContinentalness = MultiNoiseUtil.ParameterRange.of(-1.05F, -0.455F);
/*      */   private final MultiNoiseUtil.ParameterRange oceanContinentalness = MultiNoiseUtil.ParameterRange.of(-0.455F, -0.19F);
/*      */   private final MultiNoiseUtil.ParameterRange coastContinentalness = MultiNoiseUtil.ParameterRange.of(-0.19F, -0.11F);
/*      */   private final MultiNoiseUtil.ParameterRange riverContinentalness = MultiNoiseUtil.ParameterRange.of(-0.11F, 0.55F);
/*      */   private final MultiNoiseUtil.ParameterRange nearInlandContinentalness = MultiNoiseUtil.ParameterRange.of(-0.11F, 0.03F);
/*      */   private final MultiNoiseUtil.ParameterRange midInlandContinentalness = MultiNoiseUtil.ParameterRange.of(0.03F, 0.3F);
/*      */   private final MultiNoiseUtil.ParameterRange farInlandContinentalness = MultiNoiseUtil.ParameterRange.of(0.3F, 1.0F);
/*      */   private final RegistryKey<Biome>[][] oceanBiomes = new RegistryKey[][] { { BiomeKeys.DEEP_FROZEN_OCEAN, BiomeKeys.DEEP_COLD_OCEAN, BiomeKeys.DEEP_OCEAN, BiomeKeys.DEEP_LUKEWARM_OCEAN, BiomeKeys.WARM_OCEAN }, { BiomeKeys.FROZEN_OCEAN, BiomeKeys.COLD_OCEAN, BiomeKeys.OCEAN, BiomeKeys.LUKEWARM_OCEAN, BiomeKeys.WARM_OCEAN } };
/*      */   private final RegistryKey<Biome>[][] commonBiomes = new RegistryKey[][] { { BiomeKeys.SNOWY_PLAINS, BiomeKeys.SNOWY_PLAINS, BiomeKeys.SNOWY_PLAINS, BiomeKeys.SNOWY_TAIGA, BiomeKeys.TAIGA }, { BiomeKeys.PLAINS, BiomeKeys.PLAINS, BiomeKeys.FOREST, BiomeKeys.TAIGA, BiomeKeys.OLD_GROWTH_SPRUCE_TAIGA }, { BiomeKeys.FLOWER_FOREST, BiomeKeys.PLAINS, BiomeKeys.FOREST, BiomeKeys.BIRCH_FOREST, BiomeKeys.DARK_FOREST }, { BiomeKeys.SAVANNA, BiomeKeys.SAVANNA, BiomeKeys.FOREST, BiomeKeys.JUNGLE, BiomeKeys.JUNGLE }, { BiomeKeys.DESERT, BiomeKeys.DESERT, BiomeKeys.DESERT, BiomeKeys.DESERT, BiomeKeys.DESERT } };
/*      */   private final RegistryKey<Biome>[][] uncommonBiomes = new RegistryKey[][] { { BiomeKeys.ICE_SPIKES, null, BiomeKeys.SNOWY_TAIGA, null, null }, { null, null, null, null, BiomeKeys.OLD_GROWTH_PINE_TAIGA }, { BiomeKeys.SUNFLOWER_PLAINS, null, null, BiomeKeys.OLD_GROWTH_BIRCH_FOREST, null }, { null, null, BiomeKeys.PLAINS, BiomeKeys.SPARSE_JUNGLE, BiomeKeys.BAMBOO_JUNGLE }, { null, null, null, null, null } };
/*      */   private final RegistryKey<Biome>[][] nearMountainBiomes = new RegistryKey[][] { { BiomeKeys.SNOWY_PLAINS, BiomeKeys.SNOWY_PLAINS, BiomeKeys.SNOWY_PLAINS, BiomeKeys.SNOWY_TAIGA, BiomeKeys.SNOWY_TAIGA }, { BiomeKeys.MEADOW, BiomeKeys.MEADOW, BiomeKeys.FOREST, BiomeKeys.TAIGA, BiomeKeys.OLD_GROWTH_SPRUCE_TAIGA }, { BiomeKeys.MEADOW, BiomeKeys.MEADOW, BiomeKeys.MEADOW, BiomeKeys.MEADOW, BiomeKeys.PALE_GARDEN }, { BiomeKeys.SAVANNA_PLATEAU, BiomeKeys.SAVANNA_PLATEAU, BiomeKeys.FOREST, BiomeKeys.FOREST, BiomeKeys.JUNGLE }, { BiomeKeys.BADLANDS, BiomeKeys.BADLANDS, BiomeKeys.BADLANDS, BiomeKeys.WOODED_BADLANDS, BiomeKeys.WOODED_BADLANDS } };
/*      */   private final RegistryKey<Biome>[][] specialNearMountainBiomes = new RegistryKey[][] { { BiomeKeys.ICE_SPIKES, null, null, null, null }, { BiomeKeys.CHERRY_GROVE, null, BiomeKeys.MEADOW, BiomeKeys.MEADOW, BiomeKeys.OLD_GROWTH_PINE_TAIGA }, { BiomeKeys.CHERRY_GROVE, BiomeKeys.CHERRY_GROVE, BiomeKeys.FOREST, BiomeKeys.BIRCH_FOREST, null }, { null, null, null, null, null }, { BiomeKeys.ERODED_BADLANDS, BiomeKeys.ERODED_BADLANDS, null, null, null } };
/*      */   private final RegistryKey<Biome>[][] windsweptBiomes = new RegistryKey[][] { { BiomeKeys.WINDSWEPT_GRAVELLY_HILLS, BiomeKeys.WINDSWEPT_GRAVELLY_HILLS, BiomeKeys.WINDSWEPT_HILLS, BiomeKeys.WINDSWEPT_FOREST, BiomeKeys.WINDSWEPT_FOREST }, { BiomeKeys.WINDSWEPT_GRAVELLY_HILLS, BiomeKeys.WINDSWEPT_GRAVELLY_HILLS, BiomeKeys.WINDSWEPT_HILLS, BiomeKeys.WINDSWEPT_FOREST, BiomeKeys.WINDSWEPT_FOREST }, { BiomeKeys.WINDSWEPT_HILLS, BiomeKeys.WINDSWEPT_HILLS, BiomeKeys.WINDSWEPT_HILLS, BiomeKeys.WINDSWEPT_FOREST, BiomeKeys.WINDSWEPT_FOREST }, { null, null, null, null, null }, { null, null, null, null, null } };
/*      */   
/*      */   public List<MultiNoiseUtil.NoiseHypercube> getSpawnSuitabilityNoises() {
/*  113 */     MultiNoiseUtil.ParameterRange parameterRange = MultiNoiseUtil.ParameterRange.of(0.0F);
/*  114 */     float f = 0.16F;
/*  115 */     return List.of(new MultiNoiseUtil.NoiseHypercube(this.defaultParameter, this.defaultParameter, 
/*      */ 
/*      */ 
/*      */           
/*  119 */           MultiNoiseUtil.ParameterRange.combine(this.riverContinentalness, this.defaultParameter), this.defaultParameter, parameterRange, 
/*      */ 
/*      */           
/*  122 */           MultiNoiseUtil.ParameterRange.of(-1.0F, -0.16F), 0L), new MultiNoiseUtil.NoiseHypercube(this.defaultParameter, this.defaultParameter, 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  128 */           MultiNoiseUtil.ParameterRange.combine(this.riverContinentalness, this.defaultParameter), this.defaultParameter, parameterRange, 
/*      */ 
/*      */           
/*  131 */           MultiNoiseUtil.ParameterRange.of(0.16F, 1.0F), 0L));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void writeOverworldBiomeParameters(Consumer<Pair<MultiNoiseUtil.NoiseHypercube, RegistryKey<Biome>>> parameters) {
/*  141 */     if (SharedConstants.DEBUG_BIOME_SOURCE) {
/*  142 */       writeDebug(parameters); return;
/*      */     } 
/*  144 */     writeOceanBiomes(parameters);
/*  145 */     writeLandBiomes(parameters);
/*  146 */     writeCaveBiomes(parameters);
/*      */   }
/*      */ 
/*      */   
/*      */   private void writeDebug(Consumer<Pair<MultiNoiseUtil.NoiseHypercube, RegistryKey<Biome>>> parameters) {
/*  151 */     RegistryWrapper.WrapperLookup wrapperLookup = BuiltinRegistries.createWrapperLookup();
/*  152 */     RegistryWrapper.Impl impl = wrapperLookup.getOrThrow(RegistryKeys.DENSITY_FUNCTION);
/*      */     
/*  154 */     DensityFunctionTypes.Spline.DensityFunctionWrapper densityFunctionWrapper = new DensityFunctionTypes.Spline.DensityFunctionWrapper((RegistryEntry)impl.getOrThrow(DensityFunctions.CONTINENTS_OVERWORLD));
/*      */ 
/*      */     
/*  157 */     DensityFunctionTypes.Spline.DensityFunctionWrapper densityFunctionWrapper2 = new DensityFunctionTypes.Spline.DensityFunctionWrapper((RegistryEntry)impl.getOrThrow(DensityFunctions.EROSION_OVERWORLD));
/*      */ 
/*      */     
/*  160 */     DensityFunctionTypes.Spline.DensityFunctionWrapper densityFunctionWrapper3 = new DensityFunctionTypes.Spline.DensityFunctionWrapper((RegistryEntry)impl.getOrThrow(DensityFunctions.RIDGES_FOLDED_OVERWORLD));
/*      */     
/*  162 */     parameters.accept(Pair.of(MultiNoiseUtil.createNoiseHypercube(this.defaultParameter, this.defaultParameter, this.defaultParameter, this.defaultParameter, MultiNoiseUtil.ParameterRange.of(0.0F), this.defaultParameter, 0.01F), BiomeKeys.PLAINS));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  177 */     Spline<?, ?> spline = VanillaTerrainParametersCreator.createContinentalOffsetSpline(densityFunctionWrapper2, densityFunctionWrapper3, -0.15F, 0.0F, 0.0F, 0.1F, 0.0F, -0.03F, false, false, ToFloatFunction.IDENTITY); if (spline instanceof Spline.Implementation) {
/*      */       Spline.Implementation<?, ?> implementation = (Spline.Implementation<?, ?>)spline;
/*  179 */       RegistryKey<Biome> registryKey = BiomeKeys.DESERT;
/*      */       
/*  181 */       for (float f : implementation.locations()) {
/*  182 */         parameters.accept(Pair.of(MultiNoiseUtil.createNoiseHypercube(this.defaultParameter, this.defaultParameter, this.defaultParameter, MultiNoiseUtil.ParameterRange.of(f), MultiNoiseUtil.ParameterRange.of(0.0F), this.defaultParameter, 0.0F), registryKey));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  196 */         registryKey = (registryKey == BiomeKeys.DESERT) ? BiomeKeys.BADLANDS : BiomeKeys.DESERT;
/*      */       } 
/*      */     } 
/*      */     
/*  200 */     Spline<?, ?> spline2 = VanillaTerrainParametersCreator.createOffsetSpline(densityFunctionWrapper, densityFunctionWrapper2, densityFunctionWrapper3, false); if (spline2 instanceof Spline.Implementation) { Spline.Implementation<?, ?> implementation2 = (Spline.Implementation<?, ?>)spline2;
/*      */ 
/*      */       
/*  203 */       for (float f : implementation2.locations()) {
/*  204 */         parameters.accept(Pair.of(MultiNoiseUtil.createNoiseHypercube(this.defaultParameter, this.defaultParameter, MultiNoiseUtil.ParameterRange.of(f), this.defaultParameter, MultiNoiseUtil.ParameterRange.of(0.0F), this.defaultParameter, 0.0F), BiomeKeys.SNOWY_TAIGA));
/*      */       } }
/*      */   
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void writeOceanBiomes(Consumer<Pair<MultiNoiseUtil.NoiseHypercube, RegistryKey<Biome>>> parameters) {
/*  227 */     writeBiomeParameters(parameters, this.defaultParameter, this.defaultParameter, this.mushroomFieldsContinentalness, this.defaultParameter, this.defaultParameter, 0.0F, BiomeKeys.MUSHROOM_FIELDS);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  238 */     for (int i = 0; i < this.temperatureParameters.length; i++) {
/*  239 */       MultiNoiseUtil.ParameterRange parameterRange = this.temperatureParameters[i];
/*  240 */       writeBiomeParameters(parameters, parameterRange, this.defaultParameter, this.deepOceanContinentalness, this.defaultParameter, this.defaultParameter, 0.0F, this.oceanBiomes[0][i]);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  250 */       writeBiomeParameters(parameters, parameterRange, this.defaultParameter, this.oceanContinentalness, this.defaultParameter, this.defaultParameter, 0.0F, this.oceanBiomes[1][i]);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void writeLandBiomes(Consumer<Pair<MultiNoiseUtil.NoiseHypercube, RegistryKey<Biome>>> parameters) {
/*  261 */     writeMidBiomes(parameters, MultiNoiseUtil.ParameterRange.of(-1.0F, -0.93333334F));
/*  262 */     writeHighBiomes(parameters, MultiNoiseUtil.ParameterRange.of(-0.93333334F, -0.7666667F));
/*  263 */     writePeakBiomes(parameters, MultiNoiseUtil.ParameterRange.of(-0.7666667F, -0.56666666F));
/*  264 */     writeHighBiomes(parameters, MultiNoiseUtil.ParameterRange.of(-0.56666666F, -0.4F));
/*  265 */     writeMidBiomes(parameters, MultiNoiseUtil.ParameterRange.of(-0.4F, -0.26666668F));
/*  266 */     writeLowBiomes(parameters, MultiNoiseUtil.ParameterRange.of(-0.26666668F, -0.05F));
/*  267 */     writeValleyBiomes(parameters, MultiNoiseUtil.ParameterRange.of(-0.05F, 0.05F));
/*  268 */     writeLowBiomes(parameters, MultiNoiseUtil.ParameterRange.of(0.05F, 0.26666668F));
/*  269 */     writeMidBiomes(parameters, MultiNoiseUtil.ParameterRange.of(0.26666668F, 0.4F));
/*  270 */     writeHighBiomes(parameters, MultiNoiseUtil.ParameterRange.of(0.4F, 0.56666666F));
/*  271 */     writePeakBiomes(parameters, MultiNoiseUtil.ParameterRange.of(0.56666666F, 0.7666667F));
/*  272 */     writeHighBiomes(parameters, MultiNoiseUtil.ParameterRange.of(0.7666667F, 0.93333334F));
/*  273 */     writeMidBiomes(parameters, MultiNoiseUtil.ParameterRange.of(0.93333334F, 1.0F));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void writePeakBiomes(Consumer<Pair<MultiNoiseUtil.NoiseHypercube, RegistryKey<Biome>>> parameters, MultiNoiseUtil.ParameterRange weirdness) {
/*  284 */     for (int i = 0; i < this.temperatureParameters.length; i++) {
/*  285 */       MultiNoiseUtil.ParameterRange parameterRange = this.temperatureParameters[i];
/*      */       
/*  287 */       for (int j = 0; j < this.humidityParameters.length; j++) {
/*  288 */         MultiNoiseUtil.ParameterRange parameterRange2 = this.humidityParameters[j];
/*  289 */         RegistryKey<Biome> registryKey = getRegularBiome(i, j, weirdness);
/*  290 */         RegistryKey<Biome> registryKey2 = getBadlandsOrRegularBiome(i, j, weirdness);
/*  291 */         RegistryKey<Biome> registryKey3 = getMountainStartBiome(i, j, weirdness);
/*  292 */         RegistryKey<Biome> registryKey4 = getNearMountainBiome(i, j, weirdness);
/*  293 */         RegistryKey<Biome> registryKey5 = getWindsweptOrRegularBiome(i, j, weirdness);
/*  294 */         RegistryKey<Biome> registryKey6 = getBiomeOrWindsweptSavanna(i, j, weirdness, registryKey5);
/*  295 */         RegistryKey<Biome> registryKey7 = getPeakBiome(i, j, weirdness);
/*  296 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, MultiNoiseUtil.ParameterRange.combine(this.coastContinentalness, this.farInlandContinentalness), this.erosionParameters[0], weirdness, 0.0F, registryKey7);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  306 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, MultiNoiseUtil.ParameterRange.combine(this.coastContinentalness, this.nearInlandContinentalness), this.erosionParameters[1], weirdness, 0.0F, registryKey3);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  316 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, MultiNoiseUtil.ParameterRange.combine(this.midInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[1], weirdness, 0.0F, registryKey7);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  326 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, MultiNoiseUtil.ParameterRange.combine(this.coastContinentalness, this.nearInlandContinentalness), MultiNoiseUtil.ParameterRange.combine(this.erosionParameters[2], this.erosionParameters[3]), weirdness, 0.0F, registryKey);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  336 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, MultiNoiseUtil.ParameterRange.combine(this.midInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[2], weirdness, 0.0F, registryKey4);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  346 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, this.midInlandContinentalness, this.erosionParameters[3], weirdness, 0.0F, registryKey2);
/*      */ 
/*      */         
/*  349 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, this.farInlandContinentalness, this.erosionParameters[3], weirdness, 0.0F, registryKey4);
/*      */ 
/*      */         
/*  352 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, MultiNoiseUtil.ParameterRange.combine(this.coastContinentalness, this.farInlandContinentalness), this.erosionParameters[4], weirdness, 0.0F, registryKey);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  362 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, MultiNoiseUtil.ParameterRange.combine(this.coastContinentalness, this.nearInlandContinentalness), this.erosionParameters[5], weirdness, 0.0F, registryKey6);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  372 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, MultiNoiseUtil.ParameterRange.combine(this.midInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[5], weirdness, 0.0F, registryKey5);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  382 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, MultiNoiseUtil.ParameterRange.combine(this.coastContinentalness, this.farInlandContinentalness), this.erosionParameters[6], weirdness, 0.0F, registryKey);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void writeHighBiomes(Consumer<Pair<MultiNoiseUtil.NoiseHypercube, RegistryKey<Biome>>> parameters, MultiNoiseUtil.ParameterRange weirdness) {
/*  404 */     for (int i = 0; i < this.temperatureParameters.length; i++) {
/*  405 */       MultiNoiseUtil.ParameterRange parameterRange = this.temperatureParameters[i];
/*      */       
/*  407 */       for (int j = 0; j < this.humidityParameters.length; j++) {
/*  408 */         MultiNoiseUtil.ParameterRange parameterRange2 = this.humidityParameters[j];
/*  409 */         RegistryKey<Biome> registryKey = getRegularBiome(i, j, weirdness);
/*  410 */         RegistryKey<Biome> registryKey2 = getBadlandsOrRegularBiome(i, j, weirdness);
/*  411 */         RegistryKey<Biome> registryKey3 = getMountainStartBiome(i, j, weirdness);
/*  412 */         RegistryKey<Biome> registryKey4 = getNearMountainBiome(i, j, weirdness);
/*  413 */         RegistryKey<Biome> registryKey5 = getWindsweptOrRegularBiome(i, j, weirdness);
/*  414 */         RegistryKey<Biome> registryKey6 = getBiomeOrWindsweptSavanna(i, j, weirdness, registryKey);
/*  415 */         RegistryKey<Biome> registryKey7 = getMountainSlopeBiome(i, j, weirdness);
/*  416 */         RegistryKey<Biome> registryKey8 = getPeakBiome(i, j, weirdness);
/*  417 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, this.coastContinentalness, MultiNoiseUtil.ParameterRange.combine(this.erosionParameters[0], this.erosionParameters[1]), weirdness, 0.0F, registryKey);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  427 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, this.nearInlandContinentalness, this.erosionParameters[0], weirdness, 0.0F, registryKey7);
/*      */ 
/*      */         
/*  430 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, MultiNoiseUtil.ParameterRange.combine(this.midInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[0], weirdness, 0.0F, registryKey8);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  440 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, this.nearInlandContinentalness, this.erosionParameters[1], weirdness, 0.0F, registryKey3);
/*      */ 
/*      */         
/*  443 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, MultiNoiseUtil.ParameterRange.combine(this.midInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[1], weirdness, 0.0F, registryKey7);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  453 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, MultiNoiseUtil.ParameterRange.combine(this.coastContinentalness, this.nearInlandContinentalness), MultiNoiseUtil.ParameterRange.combine(this.erosionParameters[2], this.erosionParameters[3]), weirdness, 0.0F, registryKey);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  463 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, MultiNoiseUtil.ParameterRange.combine(this.midInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[2], weirdness, 0.0F, registryKey4);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  473 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, this.midInlandContinentalness, this.erosionParameters[3], weirdness, 0.0F, registryKey2);
/*      */ 
/*      */         
/*  476 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, this.farInlandContinentalness, this.erosionParameters[3], weirdness, 0.0F, registryKey4);
/*      */ 
/*      */         
/*  479 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, MultiNoiseUtil.ParameterRange.combine(this.coastContinentalness, this.farInlandContinentalness), this.erosionParameters[4], weirdness, 0.0F, registryKey);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  489 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, MultiNoiseUtil.ParameterRange.combine(this.coastContinentalness, this.nearInlandContinentalness), this.erosionParameters[5], weirdness, 0.0F, registryKey6);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  499 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, MultiNoiseUtil.ParameterRange.combine(this.midInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[5], weirdness, 0.0F, registryKey5);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  509 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, MultiNoiseUtil.ParameterRange.combine(this.coastContinentalness, this.farInlandContinentalness), this.erosionParameters[6], weirdness, 0.0F, registryKey);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void writeMidBiomes(Consumer<Pair<MultiNoiseUtil.NoiseHypercube, RegistryKey<Biome>>> parameters, MultiNoiseUtil.ParameterRange weirdness) {
/*  530 */     writeBiomeParameters(parameters, this.defaultParameter, this.defaultParameter, this.coastContinentalness, MultiNoiseUtil.ParameterRange.combine(this.erosionParameters[0], this.erosionParameters[2]), weirdness, 0.0F, BiomeKeys.STONY_SHORE);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  540 */     writeBiomeParameters(parameters, MultiNoiseUtil.ParameterRange.combine(this.temperatureParameters[1], this.temperatureParameters[2]), this.defaultParameter, MultiNoiseUtil.ParameterRange.combine(this.nearInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[6], weirdness, 0.0F, BiomeKeys.SWAMP);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  550 */     writeBiomeParameters(parameters, MultiNoiseUtil.ParameterRange.combine(this.temperatureParameters[3], this.temperatureParameters[4]), this.defaultParameter, MultiNoiseUtil.ParameterRange.combine(this.nearInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[6], weirdness, 0.0F, BiomeKeys.MANGROVE_SWAMP);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  561 */     for (int i = 0; i < this.temperatureParameters.length; i++) {
/*  562 */       MultiNoiseUtil.ParameterRange parameterRange = this.temperatureParameters[i];
/*      */       
/*  564 */       for (int j = 0; j < this.humidityParameters.length; j++) {
/*  565 */         MultiNoiseUtil.ParameterRange parameterRange2 = this.humidityParameters[j];
/*  566 */         RegistryKey<Biome> registryKey = getRegularBiome(i, j, weirdness);
/*  567 */         RegistryKey<Biome> registryKey2 = getBadlandsOrRegularBiome(i, j, weirdness);
/*  568 */         RegistryKey<Biome> registryKey3 = getMountainStartBiome(i, j, weirdness);
/*  569 */         RegistryKey<Biome> registryKey4 = getWindsweptOrRegularBiome(i, j, weirdness);
/*  570 */         RegistryKey<Biome> registryKey5 = getNearMountainBiome(i, j, weirdness);
/*  571 */         RegistryKey<Biome> registryKey6 = getShoreBiome(i, j);
/*  572 */         RegistryKey<Biome> registryKey7 = getBiomeOrWindsweptSavanna(i, j, weirdness, registryKey);
/*  573 */         RegistryKey<Biome> registryKey8 = getErodedShoreBiome(i, j, weirdness);
/*  574 */         RegistryKey<Biome> registryKey9 = getMountainSlopeBiome(i, j, weirdness);
/*  575 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, MultiNoiseUtil.ParameterRange.combine(this.nearInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[0], weirdness, 0.0F, registryKey9);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  585 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, MultiNoiseUtil.ParameterRange.combine(this.nearInlandContinentalness, this.midInlandContinentalness), this.erosionParameters[1], weirdness, 0.0F, registryKey3);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  595 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, this.farInlandContinentalness, this.erosionParameters[1], weirdness, 0.0F, (i == 0) ? registryKey9 : registryKey5);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  605 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, this.nearInlandContinentalness, this.erosionParameters[2], weirdness, 0.0F, registryKey);
/*      */ 
/*      */         
/*  608 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, this.midInlandContinentalness, this.erosionParameters[2], weirdness, 0.0F, registryKey2);
/*      */ 
/*      */         
/*  611 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, this.farInlandContinentalness, this.erosionParameters[2], weirdness, 0.0F, registryKey5);
/*      */ 
/*      */         
/*  614 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, MultiNoiseUtil.ParameterRange.combine(this.coastContinentalness, this.nearInlandContinentalness), this.erosionParameters[3], weirdness, 0.0F, registryKey);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  624 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, MultiNoiseUtil.ParameterRange.combine(this.midInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[3], weirdness, 0.0F, registryKey2);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  634 */         if (weirdness.max() < 0L) {
/*  635 */           writeBiomeParameters(parameters, parameterRange, parameterRange2, this.coastContinentalness, this.erosionParameters[4], weirdness, 0.0F, registryKey6);
/*  636 */           writeBiomeParameters(parameters, parameterRange, parameterRange2, MultiNoiseUtil.ParameterRange.combine(this.nearInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[4], weirdness, 0.0F, registryKey);
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         }
/*      */         else {
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  647 */           writeBiomeParameters(parameters, parameterRange, parameterRange2, MultiNoiseUtil.ParameterRange.combine(this.coastContinentalness, this.farInlandContinentalness), this.erosionParameters[4], weirdness, 0.0F, registryKey);
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  659 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, this.coastContinentalness, this.erosionParameters[5], weirdness, 0.0F, registryKey8);
/*  660 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, this.nearInlandContinentalness, this.erosionParameters[5], weirdness, 0.0F, registryKey7);
/*      */ 
/*      */         
/*  663 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, MultiNoiseUtil.ParameterRange.combine(this.midInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[5], weirdness, 0.0F, registryKey4);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  673 */         if (weirdness.max() < 0L) {
/*  674 */           writeBiomeParameters(parameters, parameterRange, parameterRange2, this.coastContinentalness, this.erosionParameters[6], weirdness, 0.0F, registryKey6);
/*      */         } else {
/*  676 */           writeBiomeParameters(parameters, parameterRange, parameterRange2, this.coastContinentalness, this.erosionParameters[6], weirdness, 0.0F, registryKey);
/*      */         } 
/*      */         
/*  679 */         if (i == 0) {
/*  680 */           writeBiomeParameters(parameters, parameterRange, parameterRange2, MultiNoiseUtil.ParameterRange.combine(this.nearInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[6], weirdness, 0.0F, registryKey);
/*      */         }
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void writeLowBiomes(Consumer<Pair<MultiNoiseUtil.NoiseHypercube, RegistryKey<Biome>>> parameters, MultiNoiseUtil.ParameterRange weirdness) {
/*  703 */     writeBiomeParameters(parameters, this.defaultParameter, this.defaultParameter, this.coastContinentalness, MultiNoiseUtil.ParameterRange.combine(this.erosionParameters[0], this.erosionParameters[2]), weirdness, 0.0F, BiomeKeys.STONY_SHORE);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  713 */     writeBiomeParameters(parameters, MultiNoiseUtil.ParameterRange.combine(this.temperatureParameters[1], this.temperatureParameters[2]), this.defaultParameter, MultiNoiseUtil.ParameterRange.combine(this.nearInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[6], weirdness, 0.0F, BiomeKeys.SWAMP);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  723 */     writeBiomeParameters(parameters, MultiNoiseUtil.ParameterRange.combine(this.temperatureParameters[3], this.temperatureParameters[4]), this.defaultParameter, MultiNoiseUtil.ParameterRange.combine(this.nearInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[6], weirdness, 0.0F, BiomeKeys.MANGROVE_SWAMP);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  734 */     for (int i = 0; i < this.temperatureParameters.length; i++) {
/*  735 */       MultiNoiseUtil.ParameterRange parameterRange = this.temperatureParameters[i];
/*      */       
/*  737 */       for (int j = 0; j < this.humidityParameters.length; j++) {
/*  738 */         MultiNoiseUtil.ParameterRange parameterRange2 = this.humidityParameters[j];
/*  739 */         RegistryKey<Biome> registryKey = getRegularBiome(i, j, weirdness);
/*  740 */         RegistryKey<Biome> registryKey2 = getBadlandsOrRegularBiome(i, j, weirdness);
/*  741 */         RegistryKey<Biome> registryKey3 = getMountainStartBiome(i, j, weirdness);
/*  742 */         RegistryKey<Biome> registryKey4 = getShoreBiome(i, j);
/*  743 */         RegistryKey<Biome> registryKey5 = getBiomeOrWindsweptSavanna(i, j, weirdness, registryKey);
/*  744 */         RegistryKey<Biome> registryKey6 = getErodedShoreBiome(i, j, weirdness);
/*  745 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, this.nearInlandContinentalness, MultiNoiseUtil.ParameterRange.combine(this.erosionParameters[0], this.erosionParameters[1]), weirdness, 0.0F, registryKey2);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  755 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, MultiNoiseUtil.ParameterRange.combine(this.midInlandContinentalness, this.farInlandContinentalness), MultiNoiseUtil.ParameterRange.combine(this.erosionParameters[0], this.erosionParameters[1]), weirdness, 0.0F, registryKey3);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  765 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, this.nearInlandContinentalness, MultiNoiseUtil.ParameterRange.combine(this.erosionParameters[2], this.erosionParameters[3]), weirdness, 0.0F, registryKey);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  775 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, MultiNoiseUtil.ParameterRange.combine(this.midInlandContinentalness, this.farInlandContinentalness), MultiNoiseUtil.ParameterRange.combine(this.erosionParameters[2], this.erosionParameters[3]), weirdness, 0.0F, registryKey2);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  785 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, this.coastContinentalness, MultiNoiseUtil.ParameterRange.combine(this.erosionParameters[3], this.erosionParameters[4]), weirdness, 0.0F, registryKey4);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  795 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, MultiNoiseUtil.ParameterRange.combine(this.nearInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[4], weirdness, 0.0F, registryKey);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  805 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, this.coastContinentalness, this.erosionParameters[5], weirdness, 0.0F, registryKey6);
/*  806 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, this.nearInlandContinentalness, this.erosionParameters[5], weirdness, 0.0F, registryKey5);
/*      */ 
/*      */         
/*  809 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, MultiNoiseUtil.ParameterRange.combine(this.midInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[5], weirdness, 0.0F, registryKey);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  819 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, this.coastContinentalness, this.erosionParameters[6], weirdness, 0.0F, registryKey4);
/*  820 */         if (i == 0) {
/*  821 */           writeBiomeParameters(parameters, parameterRange, parameterRange2, MultiNoiseUtil.ParameterRange.combine(this.nearInlandContinentalness, this.farInlandContinentalness), this.erosionParameters[6], weirdness, 0.0F, registryKey);
/*      */         }
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void writeValleyBiomes(Consumer<Pair<MultiNoiseUtil.NoiseHypercube, RegistryKey<Biome>>> parameters, MultiNoiseUtil.ParameterRange weirdness) {
/*  846 */     writeBiomeParameters(parameters, this.frozenTemperature, this.defaultParameter, this.coastContinentalness, MultiNoiseUtil.ParameterRange.combine(this.erosionParameters[0], this.erosionParameters[1]), weirdness, 0.0F, (weirdness.max() < 0L) ? BiomeKeys.STONY_SHORE : BiomeKeys.FROZEN_RIVER);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  856 */     writeBiomeParameters(parameters, this.nonFrozenTemperatureParameters, this.defaultParameter, this.coastContinentalness, MultiNoiseUtil.ParameterRange.combine(this.erosionParameters[0], this.erosionParameters[1]), weirdness, 0.0F, (weirdness.max() < 0L) ? BiomeKeys.STONY_SHORE : BiomeKeys.RIVER);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  866 */     writeBiomeParameters(parameters, this.frozenTemperature, this.defaultParameter, this.nearInlandContinentalness, MultiNoiseUtil.ParameterRange.combine(this.erosionParameters[0], this.erosionParameters[1]), weirdness, 0.0F, BiomeKeys.FROZEN_RIVER);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  876 */     writeBiomeParameters(parameters, this.nonFrozenTemperatureParameters, this.defaultParameter, this.nearInlandContinentalness, MultiNoiseUtil.ParameterRange.combine(this.erosionParameters[0], this.erosionParameters[1]), weirdness, 0.0F, BiomeKeys.RIVER);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  886 */     writeBiomeParameters(parameters, this.frozenTemperature, this.defaultParameter, MultiNoiseUtil.ParameterRange.combine(this.coastContinentalness, this.farInlandContinentalness), MultiNoiseUtil.ParameterRange.combine(this.erosionParameters[2], this.erosionParameters[5]), weirdness, 0.0F, BiomeKeys.FROZEN_RIVER);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  896 */     writeBiomeParameters(parameters, this.nonFrozenTemperatureParameters, this.defaultParameter, MultiNoiseUtil.ParameterRange.combine(this.coastContinentalness, this.farInlandContinentalness), MultiNoiseUtil.ParameterRange.combine(this.erosionParameters[2], this.erosionParameters[5]), weirdness, 0.0F, BiomeKeys.RIVER);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  906 */     writeBiomeParameters(parameters, this.frozenTemperature, this.defaultParameter, this.coastContinentalness, this.erosionParameters[6], weirdness, 0.0F, BiomeKeys.FROZEN_RIVER);
/*      */ 
/*      */     
/*  909 */     writeBiomeParameters(parameters, this.nonFrozenTemperatureParameters, this.defaultParameter, this.coastContinentalness, this.erosionParameters[6], weirdness, 0.0F, BiomeKeys.RIVER);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  919 */     writeBiomeParameters(parameters, MultiNoiseUtil.ParameterRange.combine(this.temperatureParameters[1], this.temperatureParameters[2]), this.defaultParameter, MultiNoiseUtil.ParameterRange.combine(this.riverContinentalness, this.farInlandContinentalness), this.erosionParameters[6], weirdness, 0.0F, BiomeKeys.SWAMP);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  929 */     writeBiomeParameters(parameters, MultiNoiseUtil.ParameterRange.combine(this.temperatureParameters[3], this.temperatureParameters[4]), this.defaultParameter, MultiNoiseUtil.ParameterRange.combine(this.riverContinentalness, this.farInlandContinentalness), this.erosionParameters[6], weirdness, 0.0F, BiomeKeys.MANGROVE_SWAMP);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  939 */     writeBiomeParameters(parameters, this.frozenTemperature, this.defaultParameter, MultiNoiseUtil.ParameterRange.combine(this.riverContinentalness, this.farInlandContinentalness), this.erosionParameters[6], weirdness, 0.0F, BiomeKeys.FROZEN_RIVER);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  950 */     for (int i = 0; i < this.temperatureParameters.length; i++) {
/*  951 */       MultiNoiseUtil.ParameterRange parameterRange = this.temperatureParameters[i];
/*      */       
/*  953 */       for (int j = 0; j < this.humidityParameters.length; j++) {
/*  954 */         MultiNoiseUtil.ParameterRange parameterRange2 = this.humidityParameters[j];
/*  955 */         RegistryKey<Biome> registryKey = getBadlandsOrRegularBiome(i, j, weirdness);
/*  956 */         writeBiomeParameters(parameters, parameterRange, parameterRange2, MultiNoiseUtil.ParameterRange.combine(this.midInlandContinentalness, this.farInlandContinentalness), MultiNoiseUtil.ParameterRange.combine(this.erosionParameters[0], this.erosionParameters[1]), weirdness, 0.0F, registryKey);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void writeCaveBiomes(Consumer<Pair<MultiNoiseUtil.NoiseHypercube, RegistryKey<Biome>>> parameters) {
/*  981 */     writeCaveBiomeParameters(parameters, this.defaultParameter, this.defaultParameter, MultiNoiseUtil.ParameterRange.of(0.8F, 1.0F), this.defaultParameter, this.defaultParameter, 0.0F, BiomeKeys.DRIPSTONE_CAVES);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  991 */     writeCaveBiomeParameters(parameters, this.defaultParameter, MultiNoiseUtil.ParameterRange.of(0.7F, 1.0F), this.defaultParameter, this.defaultParameter, this.defaultParameter, 0.0F, BiomeKeys.LUSH_CAVES);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1001 */     writeDeepDarkParameters(parameters, this.defaultParameter, this.defaultParameter, this.defaultParameter, MultiNoiseUtil.ParameterRange.combine(this.erosionParameters[0], this.erosionParameters[1]), this.defaultParameter, 0.0F, BiomeKeys.DEEP_DARK);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private RegistryKey<Biome> getRegularBiome(int temperature, int humidity, MultiNoiseUtil.ParameterRange weirdness) {
/* 1021 */     if (weirdness.max() < 0L) {
/* 1022 */       return this.commonBiomes[temperature][humidity];
/*      */     }
/* 1024 */     RegistryKey<Biome> registryKey = this.uncommonBiomes[temperature][humidity];
/* 1025 */     return (registryKey == null) ? this.commonBiomes[temperature][humidity] : registryKey;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private RegistryKey<Biome> getBadlandsOrRegularBiome(int temperature, int humidity, MultiNoiseUtil.ParameterRange weirdness) {
/* 1035 */     return (temperature == 4) ? getBadlandsBiome(humidity, weirdness) : getRegularBiome(temperature, humidity, weirdness);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private RegistryKey<Biome> getMountainStartBiome(int temperature, int humidity, MultiNoiseUtil.ParameterRange weirdness) {
/* 1045 */     return (temperature == 0) ? getMountainSlopeBiome(temperature, humidity, weirdness) : getBadlandsOrRegularBiome(temperature, humidity, weirdness);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private RegistryKey<Biome> getBiomeOrWindsweptSavanna(int temperature, int humidity, MultiNoiseUtil.ParameterRange weirdness, RegistryKey<Biome> biomeKey) {
/* 1056 */     return (temperature > 1 && humidity < 4 && weirdness.max() >= 0L) ? BiomeKeys.WINDSWEPT_SAVANNA : biomeKey;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private RegistryKey<Biome> getErodedShoreBiome(int temperature, int humidity, MultiNoiseUtil.ParameterRange weirdness) {
/* 1070 */     RegistryKey<Biome> registryKey = (weirdness.max() >= 0L) ? getRegularBiome(temperature, humidity, weirdness) : getShoreBiome(temperature, humidity);
/* 1071 */     return getBiomeOrWindsweptSavanna(temperature, humidity, weirdness, registryKey);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private RegistryKey<Biome> getShoreBiome(int temperature, int humidity) {
/* 1078 */     if (temperature == 0) {
/* 1079 */       return BiomeKeys.SNOWY_BEACH;
/*      */     }
/* 1081 */     return (temperature == 4) ? BiomeKeys.DESERT : BiomeKeys.BEACH;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private RegistryKey<Biome> getBadlandsBiome(int humidity, MultiNoiseUtil.ParameterRange weirdness) {
/* 1089 */     if (humidity < 2) {
/* 1090 */       return (weirdness.max() < 0L) ? BiomeKeys.BADLANDS : BiomeKeys.ERODED_BADLANDS;
/*      */     }
/* 1092 */     return (humidity < 3) ? BiomeKeys.BADLANDS : BiomeKeys.WOODED_BADLANDS;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private RegistryKey<Biome> getNearMountainBiome(int temperature, int humidity, MultiNoiseUtil.ParameterRange weirdness) {
/* 1105 */     if (weirdness.max() >= 0L) {
/* 1106 */       RegistryKey<Biome> registryKey = this.specialNearMountainBiomes[temperature][humidity];
/* 1107 */       if (registryKey != null) {
/* 1108 */         return registryKey;
/*      */       }
/*      */     } 
/*      */     
/* 1112 */     return this.nearMountainBiomes[temperature][humidity];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private RegistryKey<Biome> getPeakBiome(int temperature, int humidity, MultiNoiseUtil.ParameterRange weirdness) {
/* 1119 */     if (temperature <= 2) {
/* 1120 */       return (weirdness.max() < 0L) ? BiomeKeys.JAGGED_PEAKS : BiomeKeys.FROZEN_PEAKS;
/*      */     }
/* 1122 */     return (temperature == 3) ? BiomeKeys.STONY_PEAKS : getBadlandsBiome(humidity, weirdness);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private RegistryKey<Biome> getMountainSlopeBiome(int temperature, int humidity, MultiNoiseUtil.ParameterRange weirdness) {
/* 1132 */     if (temperature >= 3) {
/* 1133 */       return getNearMountainBiome(temperature, humidity, weirdness);
/*      */     }
/* 1135 */     return (humidity <= 1) ? BiomeKeys.SNOWY_SLOPES : BiomeKeys.GROVE;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private RegistryKey<Biome> getWindsweptOrRegularBiome(int temperature, int humidity, MultiNoiseUtil.ParameterRange weirdness) {
/* 1145 */     RegistryKey<Biome> registryKey = this.windsweptBiomes[temperature][humidity];
/* 1146 */     return (registryKey == null) ? getRegularBiome(temperature, humidity, weirdness) : registryKey;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void writeBiomeParameters(Consumer<Pair<MultiNoiseUtil.NoiseHypercube, RegistryKey<Biome>>> parameters, MultiNoiseUtil.ParameterRange temperature, MultiNoiseUtil.ParameterRange humidity, MultiNoiseUtil.ParameterRange continentalness, MultiNoiseUtil.ParameterRange erosion, MultiNoiseUtil.ParameterRange weirdness, float offset, RegistryKey<Biome> biome) {
/* 1159 */     parameters.accept(Pair.of(MultiNoiseUtil.createNoiseHypercube(temperature, humidity, continentalness, erosion, MultiNoiseUtil.ParameterRange.of(0.0F), weirdness, offset), biome));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1164 */     parameters.accept(Pair.of(MultiNoiseUtil.createNoiseHypercube(temperature, humidity, continentalness, erosion, MultiNoiseUtil.ParameterRange.of(1.0F), weirdness, offset), biome));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void writeCaveBiomeParameters(Consumer<Pair<MultiNoiseUtil.NoiseHypercube, RegistryKey<Biome>>> parameters, MultiNoiseUtil.ParameterRange temperature, MultiNoiseUtil.ParameterRange humidity, MultiNoiseUtil.ParameterRange continentalness, MultiNoiseUtil.ParameterRange erosion, MultiNoiseUtil.ParameterRange weirdness, float offset, RegistryKey<Biome> biome) {
/* 1181 */     parameters.accept(Pair.of(MultiNoiseUtil.createNoiseHypercube(temperature, humidity, continentalness, erosion, MultiNoiseUtil.ParameterRange.of(0.2F, 0.9F), weirdness, offset), biome));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void writeDeepDarkParameters(Consumer<Pair<MultiNoiseUtil.NoiseHypercube, RegistryKey<Biome>>> parameters, MultiNoiseUtil.ParameterRange temperature, MultiNoiseUtil.ParameterRange humidity, MultiNoiseUtil.ParameterRange continentalness, MultiNoiseUtil.ParameterRange erosion, MultiNoiseUtil.ParameterRange weirdness, float offset, RegistryKey<Biome> biome) {
/* 1199 */     parameters.accept(Pair.of(MultiNoiseUtil.createNoiseHypercube(temperature, humidity, continentalness, erosion, MultiNoiseUtil.ParameterRange.of(1.1F), weirdness, offset), biome));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inDeepDarkParameters(DensityFunction erosion, DensityFunction depth, DensityFunction.NoisePos pos) {
/* 1207 */     return (erosion.sample(pos) < -0.22499999403953552D && depth.sample(pos) > 0.8999999761581421D);
/*      */   }
/*      */   
/*      */   public static String getPeaksValleysDescription(double weirdness) {
/* 1211 */     if (weirdness < DensityFunctions.getPeaksValleysNoise(0.05F))
/* 1212 */       return "Valley"; 
/* 1213 */     if (weirdness < DensityFunctions.getPeaksValleysNoise(0.26666668F))
/* 1214 */       return "Low"; 
/* 1215 */     if (weirdness < DensityFunctions.getPeaksValleysNoise(0.4F)) {
/* 1216 */       return "Mid";
/*      */     }
/* 1218 */     return (weirdness < DensityFunctions.getPeaksValleysNoise(0.56666666F)) ? "High" : "Peak";
/*      */   }
/*      */ 
/*      */   
/*      */   public String getContinentalnessDescription(double continentalness) {
/* 1223 */     double d = MultiNoiseUtil.toLong((float)continentalness);
/* 1224 */     if (d < this.mushroomFieldsContinentalness.max())
/* 1225 */       return "Mushroom fields"; 
/* 1226 */     if (d < this.deepOceanContinentalness.max())
/* 1227 */       return "Deep ocean"; 
/* 1228 */     if (d < this.oceanContinentalness.max())
/* 1229 */       return "Ocean"; 
/* 1230 */     if (d < this.coastContinentalness.max())
/* 1231 */       return "Coast"; 
/* 1232 */     if (d < this.nearInlandContinentalness.max()) {
/* 1233 */       return "Near inland";
/*      */     }
/* 1235 */     return (d < this.midInlandContinentalness.max()) ? "Mid inland" : "Far inland";
/*      */   }
/*      */ 
/*      */   
/*      */   public String getErosionDescription(double erosion) {
/* 1240 */     return getNoiseRangeIndex(erosion, this.erosionParameters);
/*      */   }
/*      */   
/*      */   public String getTemperatureDescription(double temperature) {
/* 1244 */     return getNoiseRangeIndex(temperature, this.temperatureParameters);
/*      */   }
/*      */   
/*      */   public String getHumidityDescription(double humidity) {
/* 1248 */     return getNoiseRangeIndex(humidity, this.humidityParameters);
/*      */   }
/*      */   
/*      */   private static String getNoiseRangeIndex(double noisePoint, MultiNoiseUtil.ParameterRange[] noiseRanges) {
/* 1252 */     double d = MultiNoiseUtil.toLong((float)noisePoint);
/*      */     
/* 1254 */     for (int i = 0; i < noiseRanges.length; i++) {
/* 1255 */       if (d < noiseRanges[i].max()) {
/* 1256 */         return "" + i;
/*      */       }
/*      */     } 
/*      */     
/* 1260 */     return "?";
/*      */   }
/*      */   
/*      */   @Debug
/*      */   public MultiNoiseUtil.ParameterRange[] getTemperatureParameters() {
/* 1265 */     return this.temperatureParameters;
/*      */   }
/*      */   
/*      */   @Debug
/*      */   public MultiNoiseUtil.ParameterRange[] getHumidityParameters() {
/* 1270 */     return this.humidityParameters;
/*      */   }
/*      */   
/*      */   @Debug
/*      */   public MultiNoiseUtil.ParameterRange[] getErosionParameters() {
/* 1275 */     return this.erosionParameters;
/*      */   }
/*      */ 
/*      */   
/*      */   @Debug
/*      */   public MultiNoiseUtil.ParameterRange[] getContinentalnessParameters() {
/* 1281 */     return new MultiNoiseUtil.ParameterRange[] { this.mushroomFieldsContinentalness, this.deepOceanContinentalness, this.oceanContinentalness, this.coastContinentalness, this.nearInlandContinentalness, this.midInlandContinentalness, this.farInlandContinentalness };
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Debug
/*      */   public MultiNoiseUtil.ParameterRange[] getPeaksValleysParameters() {
/* 1293 */     return new MultiNoiseUtil.ParameterRange[] {
/* 1294 */         MultiNoiseUtil.ParameterRange.of(-2.0F, DensityFunctions.getPeaksValleysNoise(0.05F)), 
/* 1295 */         MultiNoiseUtil.ParameterRange.of(DensityFunctions.getPeaksValleysNoise(0.05F), DensityFunctions.getPeaksValleysNoise(0.26666668F)), 
/* 1296 */         MultiNoiseUtil.ParameterRange.of(DensityFunctions.getPeaksValleysNoise(0.26666668F), DensityFunctions.getPeaksValleysNoise(0.4F)), 
/* 1297 */         MultiNoiseUtil.ParameterRange.of(DensityFunctions.getPeaksValleysNoise(0.4F), DensityFunctions.getPeaksValleysNoise(0.56666666F)), 
/* 1298 */         MultiNoiseUtil.ParameterRange.of(DensityFunctions.getPeaksValleysNoise(0.56666666F), 2.0F)
/*      */       };
/*      */   }
/*      */   
/*      */   @Debug
/*      */   public MultiNoiseUtil.ParameterRange[] getWeirdnessParameters() {
/* 1304 */     return new MultiNoiseUtil.ParameterRange[] { MultiNoiseUtil.ParameterRange.of(-2.0F, 0.0F), MultiNoiseUtil.ParameterRange.of(0.0F, 2.0F) };
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\sourc\\util\VanillaBiomeParameters.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */