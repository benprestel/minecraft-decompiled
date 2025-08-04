/*     */ package net.minecraft.world.biome;
/*     */ 
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnGroup;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.sound.BiomeMoodSound;
/*     */ import net.minecraft.sound.MusicSound;
/*     */ import net.minecraft.sound.MusicType;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.gen.GenerationStep;
/*     */ import net.minecraft.world.gen.carver.ConfiguredCarver;
/*     */ import net.minecraft.world.gen.carver.ConfiguredCarvers;
/*     */ import net.minecraft.world.gen.feature.DefaultBiomeFeatures;
/*     */ import net.minecraft.world.gen.feature.MiscPlacedFeatures;
/*     */ import net.minecraft.world.gen.feature.OceanPlacedFeatures;
/*     */ import net.minecraft.world.gen.feature.PlacedFeature;
/*     */ import net.minecraft.world.gen.feature.VegetationPlacedFeatures;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class OverworldBiomeCreator
/*     */ {
/*     */   protected static final int DEFAULT_WATER_COLOR = 4159204;
/*     */   protected static final int DEFAULT_WATER_FOG_COLOR = 329011;
/*     */   private static final int DEFAULT_FOG_COLOR = 12638463;
/*     */   
/*     */   public static int getSkyColor(float temperature) {
/*  31 */     float f = temperature; f /= 3.0F;
/*  32 */     f = MathHelper.clamp(f, -1.0F, 1.0F);
/*  33 */     return MathHelper.hsvToRgb(0.62222224F - f * 0.05F, 0.5F + f * 0.1F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   private static final int DEFAULT_DRY_FOLIAGE_COLOR = 8082228;
/*     */   
/*     */   @Nullable
/*     */   private static final MusicSound DEFAULT_MUSIC = null;
/*     */   public static final int SWAMP_SKELETON_WEIGHT = 70;
/*     */   
/*     */   private static Biome createBiome(boolean precipitation, float temperature, float downfall, SpawnSettings.Builder spawnSettings, GenerationSettings.LookupBackedBuilder generationSettings, @Nullable MusicSound music) {
/*  44 */     return createBiome(precipitation, temperature, downfall, 4159204, 329011, null, null, null, spawnSettings, generationSettings, music);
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
/*     */   private static Biome createBiome(boolean precipitation, float temperature, float downfall, int waterColor, int waterFogColor, @Nullable Integer grassColor, @Nullable Integer foliageColor, @Nullable Integer dryFoliageColor, SpawnSettings.Builder spawnSettings, GenerationSettings.LookupBackedBuilder generationSettings, @Nullable MusicSound music) {
/*  66 */     BiomeEffects.Builder builder = (new BiomeEffects.Builder()).waterColor(waterColor).waterFogColor(waterFogColor).fogColor(12638463).skyColor(getSkyColor(temperature)).moodSound(BiomeMoodSound.CAVE).music(music);
/*  67 */     if (grassColor != null) {
/*  68 */       builder.grassColor(grassColor.intValue());
/*     */     }
/*     */     
/*  71 */     if (foliageColor != null) {
/*  72 */       builder.foliageColor(foliageColor.intValue());
/*     */     }
/*     */     
/*  75 */     if (dryFoliageColor != null) {
/*  76 */       builder.dryFoliageColor(dryFoliageColor.intValue());
/*     */     }
/*     */     
/*  79 */     return (new Biome.Builder())
/*  80 */       .precipitation(precipitation)
/*  81 */       .temperature(temperature)
/*  82 */       .downfall(downfall)
/*  83 */       .effects(builder.build())
/*  84 */       .spawnSettings(spawnSettings.build())
/*  85 */       .generationSettings(generationSettings.build())
/*  86 */       .build();
/*     */   }
/*     */   
/*     */   private static void addBasicFeatures(GenerationSettings.LookupBackedBuilder generationSettings) {
/*  90 */     DefaultBiomeFeatures.addLandCarvers(generationSettings);
/*  91 */     DefaultBiomeFeatures.addAmethystGeodes(generationSettings);
/*  92 */     DefaultBiomeFeatures.addDungeons(generationSettings);
/*  93 */     DefaultBiomeFeatures.addMineables(generationSettings);
/*  94 */     DefaultBiomeFeatures.addSprings(generationSettings);
/*  95 */     DefaultBiomeFeatures.addFrozenTopLayer(generationSettings);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Biome createOldGrowthTaiga(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, boolean spruce) {
/* 101 */     SpawnSettings.Builder builder = new SpawnSettings.Builder();
/* 102 */     DefaultBiomeFeatures.addFarmAnimals(builder);
/* 103 */     builder.spawn(SpawnGroup.CREATURE, 8, new SpawnSettings.SpawnEntry(EntityType.WOLF, 4, 4));
/* 104 */     builder.spawn(SpawnGroup.CREATURE, 4, new SpawnSettings.SpawnEntry(EntityType.RABBIT, 2, 3));
/* 105 */     builder.spawn(SpawnGroup.CREATURE, 8, new SpawnSettings.SpawnEntry(EntityType.FOX, 2, 4));
/* 106 */     if (spruce) {
/* 107 */       DefaultBiomeFeatures.addBatsAndMonsters(builder);
/*     */     } else {
/* 109 */       DefaultBiomeFeatures.addCaveMobs(builder);
/* 110 */       DefaultBiomeFeatures.addMonsters(builder, 100, 25, 100, false);
/*     */     } 
/*     */     
/* 113 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup);
/* 114 */     addBasicFeatures(lookupBackedBuilder);
/* 115 */     DefaultBiomeFeatures.addMossyRocks(lookupBackedBuilder);
/* 116 */     DefaultBiomeFeatures.addLargeFerns(lookupBackedBuilder);
/* 117 */     DefaultBiomeFeatures.addDefaultOres(lookupBackedBuilder);
/* 118 */     DefaultBiomeFeatures.addDefaultDisks(lookupBackedBuilder);
/* 119 */     lookupBackedBuilder.feature(GenerationStep.Feature.VEGETAL_DECORATION, spruce ? VegetationPlacedFeatures.TREES_OLD_GROWTH_SPRUCE_TAIGA : VegetationPlacedFeatures.TREES_OLD_GROWTH_PINE_TAIGA);
/*     */ 
/*     */ 
/*     */     
/* 123 */     DefaultBiomeFeatures.addDefaultFlowers(lookupBackedBuilder);
/* 124 */     DefaultBiomeFeatures.addGiantTaigaGrass(lookupBackedBuilder);
/* 125 */     DefaultBiomeFeatures.addDefaultMushrooms(lookupBackedBuilder);
/* 126 */     DefaultBiomeFeatures.addDefaultVegetation(lookupBackedBuilder, true);
/* 127 */     DefaultBiomeFeatures.addSweetBerryBushes(lookupBackedBuilder);
/* 128 */     MusicSound musicSound = MusicType.createIngameMusic((RegistryEntry)SoundEvents.MUSIC_OVERWORLD_OLD_GROWTH_TAIGA);
/* 129 */     return createBiome(true, spruce ? 0.25F : 0.3F, 0.8F, builder, lookupBackedBuilder, musicSound);
/*     */   }
/*     */   
/*     */   public static Biome createSparseJungle(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) {
/* 133 */     SpawnSettings.Builder builder = new SpawnSettings.Builder();
/* 134 */     DefaultBiomeFeatures.addJungleMobs(builder);
/* 135 */     builder.spawn(SpawnGroup.CREATURE, 8, new SpawnSettings.SpawnEntry(EntityType.WOLF, 2, 4));
/*     */     
/* 137 */     return createJungleFeatures(featureLookup, carverLookup, 0.8F, false, true, false, builder, MusicType.createIngameMusic((RegistryEntry)SoundEvents.MUSIC_OVERWORLD_SPARSE_JUNGLE));
/*     */   }
/*     */ 
/*     */   
/*     */   public static Biome createJungle(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) {
/* 142 */     SpawnSettings.Builder builder = new SpawnSettings.Builder();
/* 143 */     DefaultBiomeFeatures.addJungleMobs(builder);
/* 144 */     builder.spawn(SpawnGroup.CREATURE, 40, new SpawnSettings.SpawnEntry(EntityType.PARROT, 1, 2))
/* 145 */       .spawn(SpawnGroup.MONSTER, 2, new SpawnSettings.SpawnEntry(EntityType.OCELOT, 1, 3))
/* 146 */       .spawn(SpawnGroup.CREATURE, 1, new SpawnSettings.SpawnEntry(EntityType.PANDA, 1, 2));
/* 147 */     return createJungleFeatures(featureLookup, carverLookup, 0.9F, false, false, true, builder, MusicType.createIngameMusic((RegistryEntry)SoundEvents.MUSIC_OVERWORLD_JUNGLE));
/*     */   }
/*     */   
/*     */   public static Biome createNormalBambooJungle(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) {
/* 151 */     SpawnSettings.Builder builder = new SpawnSettings.Builder();
/* 152 */     DefaultBiomeFeatures.addJungleMobs(builder);
/* 153 */     builder.spawn(SpawnGroup.CREATURE, 40, new SpawnSettings.SpawnEntry(EntityType.PARROT, 1, 2))
/* 154 */       .spawn(SpawnGroup.CREATURE, 80, new SpawnSettings.SpawnEntry(EntityType.PANDA, 1, 2))
/* 155 */       .spawn(SpawnGroup.MONSTER, 2, new SpawnSettings.SpawnEntry(EntityType.OCELOT, 1, 1));
/*     */     
/* 157 */     return createJungleFeatures(featureLookup, carverLookup, 0.9F, true, false, true, builder, MusicType.createIngameMusic((RegistryEntry)SoundEvents.MUSIC_OVERWORLD_BAMBOO_JUNGLE));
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
/*     */   private static Biome createJungleFeatures(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, float depth, boolean bamboo, boolean sparse, boolean unmodified, SpawnSettings.Builder spawnSettings, MusicSound music) {
/* 171 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup);
/* 172 */     addBasicFeatures(lookupBackedBuilder);
/* 173 */     DefaultBiomeFeatures.addDefaultOres(lookupBackedBuilder);
/* 174 */     DefaultBiomeFeatures.addDefaultDisks(lookupBackedBuilder);
/* 175 */     if (bamboo) {
/* 176 */       DefaultBiomeFeatures.addBambooJungleTrees(lookupBackedBuilder);
/*     */     } else {
/* 178 */       if (unmodified) {
/* 179 */         DefaultBiomeFeatures.addBamboo(lookupBackedBuilder);
/*     */       }
/*     */       
/* 182 */       if (sparse) {
/* 183 */         DefaultBiomeFeatures.addSparseJungleTrees(lookupBackedBuilder);
/*     */       } else {
/* 185 */         DefaultBiomeFeatures.addJungleTrees(lookupBackedBuilder);
/*     */       } 
/*     */     } 
/*     */     
/* 189 */     DefaultBiomeFeatures.addExtraDefaultFlowers(lookupBackedBuilder);
/* 190 */     DefaultBiomeFeatures.addJungleGrass(lookupBackedBuilder);
/* 191 */     DefaultBiomeFeatures.addDefaultMushrooms(lookupBackedBuilder);
/* 192 */     DefaultBiomeFeatures.addDefaultVegetation(lookupBackedBuilder, true);
/* 193 */     DefaultBiomeFeatures.addVines(lookupBackedBuilder);
/* 194 */     if (sparse) {
/* 195 */       DefaultBiomeFeatures.addSparseMelons(lookupBackedBuilder);
/*     */     } else {
/* 197 */       DefaultBiomeFeatures.addMelons(lookupBackedBuilder);
/*     */     } 
/*     */     
/* 200 */     return createBiome(true, 0.95F, depth, spawnSettings, lookupBackedBuilder, music);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Biome createWindsweptHills(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, boolean forest) {
/* 206 */     SpawnSettings.Builder builder = new SpawnSettings.Builder();
/* 207 */     DefaultBiomeFeatures.addFarmAnimals(builder);
/* 208 */     builder.spawn(SpawnGroup.CREATURE, 5, new SpawnSettings.SpawnEntry(EntityType.LLAMA, 4, 6));
/* 209 */     DefaultBiomeFeatures.addBatsAndMonsters(builder);
/* 210 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup);
/* 211 */     addBasicFeatures(lookupBackedBuilder);
/* 212 */     DefaultBiomeFeatures.addDefaultOres(lookupBackedBuilder);
/* 213 */     DefaultBiomeFeatures.addDefaultDisks(lookupBackedBuilder);
/* 214 */     if (forest) {
/* 215 */       DefaultBiomeFeatures.addWindsweptForestTrees(lookupBackedBuilder);
/*     */     } else {
/* 217 */       DefaultBiomeFeatures.addWindsweptHillsTrees(lookupBackedBuilder);
/*     */     } 
/*     */     
/* 220 */     DefaultBiomeFeatures.addBushes(lookupBackedBuilder);
/* 221 */     DefaultBiomeFeatures.addDefaultFlowers(lookupBackedBuilder);
/* 222 */     DefaultBiomeFeatures.addDefaultGrass(lookupBackedBuilder);
/* 223 */     DefaultBiomeFeatures.addDefaultMushrooms(lookupBackedBuilder);
/* 224 */     DefaultBiomeFeatures.addDefaultVegetation(lookupBackedBuilder, true);
/* 225 */     DefaultBiomeFeatures.addEmeraldOre(lookupBackedBuilder);
/* 226 */     DefaultBiomeFeatures.addInfestedStone(lookupBackedBuilder);
/* 227 */     return createBiome(true, 0.2F, 0.3F, builder, lookupBackedBuilder, DEFAULT_MUSIC);
/*     */   }
/*     */   
/*     */   public static Biome createDesert(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) {
/* 231 */     SpawnSettings.Builder builder = new SpawnSettings.Builder();
/* 232 */     DefaultBiomeFeatures.addDesertMobs(builder);
/* 233 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup);
/* 234 */     DefaultBiomeFeatures.addFossils(lookupBackedBuilder);
/* 235 */     addBasicFeatures(lookupBackedBuilder);
/* 236 */     DefaultBiomeFeatures.addDefaultOres(lookupBackedBuilder);
/* 237 */     DefaultBiomeFeatures.addDefaultDisks(lookupBackedBuilder);
/* 238 */     DefaultBiomeFeatures.addDefaultFlowers(lookupBackedBuilder);
/* 239 */     DefaultBiomeFeatures.addDefaultGrass(lookupBackedBuilder);
/* 240 */     DefaultBiomeFeatures.addDesertDryVegetation(lookupBackedBuilder);
/* 241 */     DefaultBiomeFeatures.addDefaultMushrooms(lookupBackedBuilder);
/* 242 */     DefaultBiomeFeatures.addDesertVegetation(lookupBackedBuilder);
/* 243 */     DefaultBiomeFeatures.addDesertFeatures(lookupBackedBuilder);
/* 244 */     return createBiome(false, 2.0F, 0.0F, builder, lookupBackedBuilder, MusicType.createIngameMusic((RegistryEntry)SoundEvents.MUSIC_OVERWORLD_DESERT));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Biome createPlains(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, boolean sunflower, boolean snowy, boolean iceSpikes) {
/* 250 */     SpawnSettings.Builder builder = new SpawnSettings.Builder();
/* 251 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup);
/* 252 */     addBasicFeatures(lookupBackedBuilder);
/* 253 */     if (snowy) {
/* 254 */       builder.creatureSpawnProbability(0.07F);
/* 255 */       DefaultBiomeFeatures.addSnowyMobs(builder);
/* 256 */       if (iceSpikes) {
/* 257 */         lookupBackedBuilder.feature(GenerationStep.Feature.SURFACE_STRUCTURES, MiscPlacedFeatures.ICE_SPIKE);
/* 258 */         lookupBackedBuilder.feature(GenerationStep.Feature.SURFACE_STRUCTURES, MiscPlacedFeatures.ICE_PATCH);
/*     */       } 
/*     */     } else {
/* 261 */       DefaultBiomeFeatures.addPlainsMobs(builder);
/* 262 */       DefaultBiomeFeatures.addPlainsTallGrass(lookupBackedBuilder);
/* 263 */       if (sunflower) {
/* 264 */         lookupBackedBuilder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_SUNFLOWER);
/*     */       } else {
/* 266 */         DefaultBiomeFeatures.addBushes(lookupBackedBuilder);
/*     */       } 
/*     */     } 
/*     */     
/* 270 */     DefaultBiomeFeatures.addDefaultOres(lookupBackedBuilder);
/* 271 */     DefaultBiomeFeatures.addDefaultDisks(lookupBackedBuilder);
/* 272 */     if (snowy) {
/* 273 */       DefaultBiomeFeatures.addSnowySpruceTrees(lookupBackedBuilder);
/* 274 */       DefaultBiomeFeatures.addDefaultFlowers(lookupBackedBuilder);
/* 275 */       DefaultBiomeFeatures.addDefaultGrass(lookupBackedBuilder);
/*     */     } else {
/* 277 */       DefaultBiomeFeatures.addPlainsFeatures(lookupBackedBuilder);
/*     */     } 
/*     */     
/* 280 */     DefaultBiomeFeatures.addDefaultMushrooms(lookupBackedBuilder);
/* 281 */     DefaultBiomeFeatures.addDefaultVegetation(lookupBackedBuilder, true);
/* 282 */     float f = snowy ? 0.0F : 0.8F;
/* 283 */     return createBiome(true, f, snowy ? 0.5F : 0.4F, builder, lookupBackedBuilder, DEFAULT_MUSIC);
/*     */   }
/*     */   
/*     */   public static Biome createMushroomFields(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) {
/* 287 */     SpawnSettings.Builder builder = new SpawnSettings.Builder();
/* 288 */     DefaultBiomeFeatures.addMushroomMobs(builder);
/* 289 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup);
/* 290 */     addBasicFeatures(lookupBackedBuilder);
/* 291 */     DefaultBiomeFeatures.addDefaultOres(lookupBackedBuilder);
/* 292 */     DefaultBiomeFeatures.addDefaultDisks(lookupBackedBuilder);
/* 293 */     DefaultBiomeFeatures.addMushroomFieldsFeatures(lookupBackedBuilder);
/* 294 */     DefaultBiomeFeatures.addDefaultVegetation(lookupBackedBuilder, true);
/* 295 */     return createBiome(true, 0.9F, 1.0F, builder, lookupBackedBuilder, DEFAULT_MUSIC);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Biome createSavanna(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, boolean windswept, boolean plateau) {
/* 301 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup);
/* 302 */     addBasicFeatures(lookupBackedBuilder);
/* 303 */     if (!windswept) {
/* 304 */       DefaultBiomeFeatures.addSavannaTallGrass(lookupBackedBuilder);
/*     */     }
/*     */     
/* 307 */     DefaultBiomeFeatures.addDefaultOres(lookupBackedBuilder);
/* 308 */     DefaultBiomeFeatures.addDefaultDisks(lookupBackedBuilder);
/* 309 */     if (windswept) {
/* 310 */       DefaultBiomeFeatures.addExtraSavannaTrees(lookupBackedBuilder);
/* 311 */       DefaultBiomeFeatures.addDefaultFlowers(lookupBackedBuilder);
/* 312 */       DefaultBiomeFeatures.addWindsweptSavannaGrass(lookupBackedBuilder);
/*     */     } else {
/* 314 */       DefaultBiomeFeatures.addSavannaTrees(lookupBackedBuilder);
/* 315 */       DefaultBiomeFeatures.addExtraDefaultFlowers(lookupBackedBuilder);
/* 316 */       DefaultBiomeFeatures.addSavannaGrass(lookupBackedBuilder);
/*     */     } 
/*     */     
/* 319 */     DefaultBiomeFeatures.addDefaultMushrooms(lookupBackedBuilder);
/* 320 */     DefaultBiomeFeatures.addDefaultVegetation(lookupBackedBuilder, true);
/* 321 */     SpawnSettings.Builder builder = new SpawnSettings.Builder();
/* 322 */     DefaultBiomeFeatures.addFarmAnimals(builder);
/* 323 */     builder.spawn(SpawnGroup.CREATURE, 1, new SpawnSettings.SpawnEntry(EntityType.HORSE, 2, 6))
/* 324 */       .spawn(SpawnGroup.CREATURE, 1, new SpawnSettings.SpawnEntry(EntityType.DONKEY, 1, 1))
/* 325 */       .spawn(SpawnGroup.CREATURE, 10, new SpawnSettings.SpawnEntry(EntityType.ARMADILLO, 2, 3));
/* 326 */     DefaultBiomeFeatures.addBatsAndMonsters(builder);
/* 327 */     if (plateau) {
/* 328 */       builder.spawn(SpawnGroup.CREATURE, 8, new SpawnSettings.SpawnEntry(EntityType.LLAMA, 4, 4));
/* 329 */       builder.spawn(SpawnGroup.CREATURE, 8, new SpawnSettings.SpawnEntry(EntityType.WOLF, 4, 8));
/*     */     } 
/*     */     
/* 332 */     return createBiome(false, 2.0F, 0.0F, builder, lookupBackedBuilder, DEFAULT_MUSIC);
/*     */   }
/*     */   
/*     */   public static Biome createBadlands(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, boolean plateau) {
/* 336 */     SpawnSettings.Builder builder = new SpawnSettings.Builder();
/* 337 */     DefaultBiomeFeatures.addFarmAnimals(builder);
/* 338 */     DefaultBiomeFeatures.addBatsAndMonsters(builder);
/* 339 */     builder.spawn(SpawnGroup.CREATURE, 6, new SpawnSettings.SpawnEntry(EntityType.ARMADILLO, 1, 2));
/* 340 */     builder.creatureSpawnProbability(0.03F);
/* 341 */     if (plateau) {
/* 342 */       builder.spawn(SpawnGroup.CREATURE, 2, new SpawnSettings.SpawnEntry(EntityType.WOLF, 4, 8));
/* 343 */       builder.creatureSpawnProbability(0.04F);
/*     */     } 
/*     */     
/* 346 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup);
/* 347 */     addBasicFeatures(lookupBackedBuilder);
/* 348 */     DefaultBiomeFeatures.addDefaultOres(lookupBackedBuilder);
/* 349 */     DefaultBiomeFeatures.addExtraGoldOre(lookupBackedBuilder);
/* 350 */     DefaultBiomeFeatures.addDefaultDisks(lookupBackedBuilder);
/* 351 */     if (plateau) {
/* 352 */       DefaultBiomeFeatures.addBadlandsPlateauTrees(lookupBackedBuilder);
/*     */     }
/*     */     
/* 355 */     DefaultBiomeFeatures.addBadlandsGrass(lookupBackedBuilder);
/* 356 */     DefaultBiomeFeatures.addDefaultMushrooms(lookupBackedBuilder);
/* 357 */     DefaultBiomeFeatures.addBadlandsVegetation(lookupBackedBuilder);
/* 358 */     return (new Biome.Builder())
/* 359 */       .precipitation(false)
/* 360 */       .temperature(2.0F)
/* 361 */       .downfall(0.0F)
/* 362 */       .effects((new BiomeEffects.Builder())
/*     */         
/* 364 */         .waterColor(4159204)
/* 365 */         .waterFogColor(329011)
/* 366 */         .fogColor(12638463)
/* 367 */         .skyColor(getSkyColor(2.0F))
/* 368 */         .foliageColor(10387789)
/* 369 */         .grassColor(9470285)
/* 370 */         .moodSound(BiomeMoodSound.CAVE)
/* 371 */         .music(MusicType.createIngameMusic((RegistryEntry)SoundEvents.MUSIC_OVERWORLD_BADLANDS))
/* 372 */         .build())
/*     */       
/* 374 */       .spawnSettings(builder.build())
/* 375 */       .generationSettings(lookupBackedBuilder.build())
/* 376 */       .build();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static Biome createOcean(SpawnSettings.Builder spawnSettings, int waterColor, int waterFogColor, GenerationSettings.LookupBackedBuilder generationSettings) {
/* 382 */     return createBiome(true, 0.5F, 0.5F, waterColor, waterFogColor, null, null, null, spawnSettings, generationSettings, DEFAULT_MUSIC);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static GenerationSettings.LookupBackedBuilder createOceanGenerationSettings(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) {
/* 388 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup);
/* 389 */     addBasicFeatures(lookupBackedBuilder);
/* 390 */     DefaultBiomeFeatures.addDefaultOres(lookupBackedBuilder);
/* 391 */     DefaultBiomeFeatures.addDefaultDisks(lookupBackedBuilder);
/* 392 */     DefaultBiomeFeatures.addWaterBiomeOakTrees(lookupBackedBuilder);
/* 393 */     DefaultBiomeFeatures.addDefaultFlowers(lookupBackedBuilder);
/* 394 */     DefaultBiomeFeatures.addDefaultGrass(lookupBackedBuilder);
/* 395 */     DefaultBiomeFeatures.addDefaultMushrooms(lookupBackedBuilder);
/* 396 */     DefaultBiomeFeatures.addDefaultVegetation(lookupBackedBuilder, true);
/* 397 */     return lookupBackedBuilder;
/*     */   }
/*     */   
/*     */   public static Biome createColdOcean(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, boolean deep) {
/* 401 */     SpawnSettings.Builder builder = new SpawnSettings.Builder();
/* 402 */     DefaultBiomeFeatures.addOceanMobs(builder, 3, 4, 15);
/* 403 */     builder.spawn(SpawnGroup.WATER_AMBIENT, 15, new SpawnSettings.SpawnEntry(EntityType.SALMON, 1, 5));
/* 404 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = createOceanGenerationSettings(featureLookup, carverLookup);
/* 405 */     lookupBackedBuilder.feature(GenerationStep.Feature.VEGETAL_DECORATION, deep ? OceanPlacedFeatures.SEAGRASS_DEEP_COLD : OceanPlacedFeatures.SEAGRASS_COLD);
/* 406 */     DefaultBiomeFeatures.addKelp(lookupBackedBuilder);
/* 407 */     return createOcean(builder, 4020182, 329011, lookupBackedBuilder);
/*     */   }
/*     */   
/*     */   public static Biome createNormalOcean(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, boolean deep) {
/* 411 */     SpawnSettings.Builder builder = new SpawnSettings.Builder();
/* 412 */     DefaultBiomeFeatures.addOceanMobs(builder, 1, 4, 10);
/* 413 */     builder.spawn(SpawnGroup.WATER_CREATURE, 1, new SpawnSettings.SpawnEntry(EntityType.DOLPHIN, 1, 2));
/* 414 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = createOceanGenerationSettings(featureLookup, carverLookup);
/* 415 */     lookupBackedBuilder.feature(GenerationStep.Feature.VEGETAL_DECORATION, deep ? OceanPlacedFeatures.SEAGRASS_DEEP : OceanPlacedFeatures.SEAGRASS_NORMAL);
/* 416 */     DefaultBiomeFeatures.addKelp(lookupBackedBuilder);
/* 417 */     return createOcean(builder, 4159204, 329011, lookupBackedBuilder);
/*     */   }
/*     */   
/*     */   public static Biome createLukewarmOcean(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, boolean deep) {
/* 421 */     SpawnSettings.Builder builder = new SpawnSettings.Builder();
/* 422 */     if (deep) {
/* 423 */       DefaultBiomeFeatures.addOceanMobs(builder, 8, 4, 8);
/*     */     } else {
/* 425 */       DefaultBiomeFeatures.addOceanMobs(builder, 10, 2, 15);
/*     */     } 
/*     */     
/* 428 */     builder.spawn(SpawnGroup.WATER_AMBIENT, 5, new SpawnSettings.SpawnEntry(EntityType.PUFFERFISH, 1, 3))
/* 429 */       .spawn(SpawnGroup.WATER_AMBIENT, 25, new SpawnSettings.SpawnEntry(EntityType.TROPICAL_FISH, 8, 8))
/* 430 */       .spawn(SpawnGroup.WATER_CREATURE, 2, new SpawnSettings.SpawnEntry(EntityType.DOLPHIN, 1, 2));
/* 431 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = createOceanGenerationSettings(featureLookup, carverLookup);
/* 432 */     lookupBackedBuilder.feature(GenerationStep.Feature.VEGETAL_DECORATION, deep ? OceanPlacedFeatures.SEAGRASS_DEEP_WARM : OceanPlacedFeatures.SEAGRASS_WARM);
/* 433 */     DefaultBiomeFeatures.addLessKelp(lookupBackedBuilder);
/* 434 */     return createOcean(builder, 4566514, 267827, lookupBackedBuilder);
/*     */   }
/*     */   
/*     */   public static Biome createWarmOcean(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) {
/* 438 */     SpawnSettings.Builder builder = (new SpawnSettings.Builder()).spawn(SpawnGroup.WATER_AMBIENT, 15, new SpawnSettings.SpawnEntry(EntityType.PUFFERFISH, 1, 3));
/* 439 */     DefaultBiomeFeatures.addWarmOceanMobs(builder, 10, 4);
/*     */ 
/*     */ 
/*     */     
/* 443 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = createOceanGenerationSettings(featureLookup, carverLookup).feature(GenerationStep.Feature.VEGETAL_DECORATION, OceanPlacedFeatures.WARM_OCEAN_VEGETATION).feature(GenerationStep.Feature.VEGETAL_DECORATION, OceanPlacedFeatures.SEAGRASS_WARM).feature(GenerationStep.Feature.VEGETAL_DECORATION, OceanPlacedFeatures.SEA_PICKLE);
/* 444 */     return createOcean(builder, 4445678, 270131, lookupBackedBuilder);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Biome createFrozenOcean(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, boolean deep) {
/* 451 */     SpawnSettings.Builder builder = (new SpawnSettings.Builder()).spawn(SpawnGroup.WATER_CREATURE, 1, new SpawnSettings.SpawnEntry(EntityType.SQUID, 1, 4)).spawn(SpawnGroup.WATER_AMBIENT, 15, new SpawnSettings.SpawnEntry(EntityType.SALMON, 1, 5)).spawn(SpawnGroup.CREATURE, 1, new SpawnSettings.SpawnEntry(EntityType.POLAR_BEAR, 1, 2));
/* 452 */     DefaultBiomeFeatures.addBatsAndMonsters(builder);
/* 453 */     builder.spawn(SpawnGroup.MONSTER, 5, new SpawnSettings.SpawnEntry(EntityType.DROWNED, 1, 1));
/* 454 */     float f = deep ? 0.5F : 0.0F;
/* 455 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup);
/* 456 */     DefaultBiomeFeatures.addIcebergs(lookupBackedBuilder);
/* 457 */     addBasicFeatures(lookupBackedBuilder);
/* 458 */     DefaultBiomeFeatures.addBlueIce(lookupBackedBuilder);
/* 459 */     DefaultBiomeFeatures.addDefaultOres(lookupBackedBuilder);
/* 460 */     DefaultBiomeFeatures.addDefaultDisks(lookupBackedBuilder);
/* 461 */     DefaultBiomeFeatures.addWaterBiomeOakTrees(lookupBackedBuilder);
/* 462 */     DefaultBiomeFeatures.addDefaultFlowers(lookupBackedBuilder);
/* 463 */     DefaultBiomeFeatures.addDefaultGrass(lookupBackedBuilder);
/* 464 */     DefaultBiomeFeatures.addDefaultMushrooms(lookupBackedBuilder);
/* 465 */     DefaultBiomeFeatures.addDefaultVegetation(lookupBackedBuilder, true);
/* 466 */     return (new Biome.Builder())
/* 467 */       .precipitation(true)
/* 468 */       .temperature(f)
/* 469 */       .temperatureModifier(Biome.TemperatureModifier.FROZEN)
/* 470 */       .downfall(0.5F)
/* 471 */       .effects((new BiomeEffects.Builder())
/* 472 */         .waterColor(3750089).waterFogColor(329011).fogColor(12638463).skyColor(getSkyColor(f)).moodSound(BiomeMoodSound.CAVE).build())
/*     */       
/* 474 */       .spawnSettings(builder.build())
/* 475 */       .generationSettings(lookupBackedBuilder.build())
/* 476 */       .build();
/*     */   }
/*     */ 
/*     */   
/*     */   public static Biome createNormalForest(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, boolean birch, boolean oldGrowth, boolean flower) {
/*     */     MusicSound musicSound;
/* 482 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup);
/* 483 */     addBasicFeatures(lookupBackedBuilder);
/*     */     
/* 485 */     if (flower) {
/* 486 */       musicSound = MusicType.createIngameMusic((RegistryEntry)SoundEvents.MUSIC_OVERWORLD_FLOWER_FOREST);
/* 487 */       lookupBackedBuilder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.FLOWER_FOREST_FLOWERS);
/*     */     } else {
/* 489 */       musicSound = MusicType.createIngameMusic((RegistryEntry)SoundEvents.MUSIC_OVERWORLD_FOREST);
/* 490 */       DefaultBiomeFeatures.addForestFlowers(lookupBackedBuilder);
/*     */     } 
/*     */     
/* 493 */     DefaultBiomeFeatures.addDefaultOres(lookupBackedBuilder);
/* 494 */     DefaultBiomeFeatures.addDefaultDisks(lookupBackedBuilder);
/* 495 */     if (flower) {
/* 496 */       lookupBackedBuilder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.TREES_FLOWER_FOREST);
/* 497 */       lookupBackedBuilder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.FLOWER_FLOWER_FOREST);
/* 498 */       DefaultBiomeFeatures.addDefaultGrass(lookupBackedBuilder);
/*     */     } else {
/* 500 */       if (birch) {
/* 501 */         DefaultBiomeFeatures.addBirchForestWildflowers(lookupBackedBuilder);
/* 502 */         if (oldGrowth) {
/* 503 */           DefaultBiomeFeatures.addTallBirchTrees(lookupBackedBuilder);
/*     */         } else {
/* 505 */           DefaultBiomeFeatures.addBirchTrees(lookupBackedBuilder);
/*     */         } 
/*     */       } else {
/* 508 */         DefaultBiomeFeatures.addForestTrees(lookupBackedBuilder);
/*     */       } 
/*     */       
/* 511 */       DefaultBiomeFeatures.addBushes(lookupBackedBuilder);
/* 512 */       DefaultBiomeFeatures.addDefaultFlowers(lookupBackedBuilder);
/* 513 */       DefaultBiomeFeatures.addForestGrass(lookupBackedBuilder);
/*     */     } 
/*     */     
/* 516 */     DefaultBiomeFeatures.addDefaultMushrooms(lookupBackedBuilder);
/* 517 */     DefaultBiomeFeatures.addDefaultVegetation(lookupBackedBuilder, true);
/* 518 */     SpawnSettings.Builder builder = new SpawnSettings.Builder();
/* 519 */     DefaultBiomeFeatures.addFarmAnimals(builder);
/* 520 */     DefaultBiomeFeatures.addBatsAndMonsters(builder);
/* 521 */     if (flower) {
/* 522 */       builder.spawn(SpawnGroup.CREATURE, 4, new SpawnSettings.SpawnEntry(EntityType.RABBIT, 2, 3));
/* 523 */     } else if (!birch) {
/* 524 */       builder.spawn(SpawnGroup.CREATURE, 5, new SpawnSettings.SpawnEntry(EntityType.WOLF, 4, 4));
/*     */     } 
/*     */     
/* 527 */     float f = birch ? 0.6F : 0.7F;
/* 528 */     return createBiome(true, f, birch ? 0.6F : 0.8F, builder, lookupBackedBuilder, musicSound);
/*     */   }
/*     */   
/*     */   public static Biome createTaiga(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, boolean snowy) {
/* 532 */     SpawnSettings.Builder builder = new SpawnSettings.Builder();
/* 533 */     DefaultBiomeFeatures.addFarmAnimals(builder);
/* 534 */     builder.spawn(SpawnGroup.CREATURE, 8, new SpawnSettings.SpawnEntry(EntityType.WOLF, 4, 4))
/* 535 */       .spawn(SpawnGroup.CREATURE, 4, new SpawnSettings.SpawnEntry(EntityType.RABBIT, 2, 3))
/* 536 */       .spawn(SpawnGroup.CREATURE, 8, new SpawnSettings.SpawnEntry(EntityType.FOX, 2, 4));
/* 537 */     DefaultBiomeFeatures.addBatsAndMonsters(builder);
/* 538 */     float f = snowy ? -0.5F : 0.25F;
/* 539 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup);
/* 540 */     addBasicFeatures(lookupBackedBuilder);
/* 541 */     DefaultBiomeFeatures.addLargeFerns(lookupBackedBuilder);
/* 542 */     DefaultBiomeFeatures.addDefaultOres(lookupBackedBuilder);
/* 543 */     DefaultBiomeFeatures.addDefaultDisks(lookupBackedBuilder);
/* 544 */     DefaultBiomeFeatures.addTaigaTrees(lookupBackedBuilder);
/* 545 */     DefaultBiomeFeatures.addDefaultFlowers(lookupBackedBuilder);
/* 546 */     DefaultBiomeFeatures.addTaigaGrass(lookupBackedBuilder);
/* 547 */     DefaultBiomeFeatures.addDefaultVegetation(lookupBackedBuilder, true);
/* 548 */     if (snowy) {
/* 549 */       DefaultBiomeFeatures.addSweetBerryBushesSnowy(lookupBackedBuilder);
/*     */     } else {
/* 551 */       DefaultBiomeFeatures.addSweetBerryBushes(lookupBackedBuilder);
/*     */     } 
/*     */     
/* 554 */     return createBiome(true, f, snowy ? 0.4F : 0.8F, snowy ? 4020182 : 4159204, 329011, null, null, null, builder, lookupBackedBuilder, DEFAULT_MUSIC);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Biome createDenseForest(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, boolean paleGarden) {
/* 560 */     SpawnSettings.Builder builder = new SpawnSettings.Builder();
/* 561 */     if (!paleGarden) {
/* 562 */       DefaultBiomeFeatures.addFarmAnimals(builder);
/*     */     }
/*     */     
/* 565 */     DefaultBiomeFeatures.addBatsAndMonsters(builder);
/* 566 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup);
/* 567 */     addBasicFeatures(lookupBackedBuilder);
/* 568 */     lookupBackedBuilder.feature(GenerationStep.Feature.VEGETAL_DECORATION, paleGarden ? VegetationPlacedFeatures.PALE_GARDEN_VEGETATION : VegetationPlacedFeatures.DARK_FOREST_VEGETATION);
/*     */ 
/*     */     
/* 571 */     if (!paleGarden) {
/* 572 */       DefaultBiomeFeatures.addForestFlowers(lookupBackedBuilder);
/*     */     } else {
/* 574 */       lookupBackedBuilder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PALE_MOSS_PATCH);
/* 575 */       lookupBackedBuilder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PALE_GARDEN_FLOWERS);
/*     */     } 
/*     */     
/* 578 */     DefaultBiomeFeatures.addDefaultOres(lookupBackedBuilder);
/* 579 */     DefaultBiomeFeatures.addDefaultDisks(lookupBackedBuilder);
/* 580 */     if (!paleGarden) {
/* 581 */       DefaultBiomeFeatures.addDefaultFlowers(lookupBackedBuilder);
/*     */     } else {
/* 583 */       lookupBackedBuilder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.FLOWER_PALE_GARDEN);
/*     */     } 
/*     */     
/* 586 */     DefaultBiomeFeatures.addForestGrass(lookupBackedBuilder);
/* 587 */     if (!paleGarden) {
/* 588 */       DefaultBiomeFeatures.addDefaultMushrooms(lookupBackedBuilder);
/* 589 */       DefaultBiomeFeatures.addLeafLitter(lookupBackedBuilder);
/*     */     } 
/*     */     
/* 592 */     DefaultBiomeFeatures.addDefaultVegetation(lookupBackedBuilder, true);
/* 593 */     return (new Biome.Builder())
/* 594 */       .precipitation(true)
/* 595 */       .temperature(0.7F)
/* 596 */       .downfall(0.8F)
/* 597 */       .effects(paleGarden ? (
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 609 */         new BiomeEffects.Builder()).waterColor(7768221).waterFogColor(5597568).fogColor(8484720).skyColor(12171705).grassColor(7832178).foliageColor(8883574).dryFoliageColor(10528412).moodSound(BiomeMoodSound.CAVE).noMusic().build() : (
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 619 */         new BiomeEffects.Builder()).waterColor(4159204).waterFogColor(329011).fogColor(12638463).skyColor(getSkyColor(0.7F)).dryFoliageColor(8082228).grassColorModifier(BiomeEffects.GrassColorModifier.DARK_FOREST).moodSound(BiomeMoodSound.CAVE).music(MusicType.createIngameMusic((RegistryEntry)SoundEvents.MUSIC_OVERWORLD_FOREST)).build())
/*     */       
/* 621 */       .spawnSettings(builder.build())
/* 622 */       .generationSettings(lookupBackedBuilder.build())
/* 623 */       .build();
/*     */   }
/*     */   
/*     */   public static Biome createSwamp(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) {
/* 627 */     SpawnSettings.Builder builder = new SpawnSettings.Builder();
/* 628 */     DefaultBiomeFeatures.addFarmAnimals(builder);
/* 629 */     DefaultBiomeFeatures.addBatsAndMonsters(builder, 70);
/* 630 */     builder.spawn(SpawnGroup.MONSTER, 1, new SpawnSettings.SpawnEntry(EntityType.SLIME, 1, 1));
/* 631 */     builder.spawn(SpawnGroup.MONSTER, 30, new SpawnSettings.SpawnEntry(EntityType.BOGGED, 4, 4));
/* 632 */     builder.spawn(SpawnGroup.CREATURE, 10, new SpawnSettings.SpawnEntry(EntityType.FROG, 2, 5));
/* 633 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup);
/* 634 */     DefaultBiomeFeatures.addFossils(lookupBackedBuilder);
/* 635 */     addBasicFeatures(lookupBackedBuilder);
/* 636 */     DefaultBiomeFeatures.addDefaultOres(lookupBackedBuilder);
/* 637 */     DefaultBiomeFeatures.addClayDisk(lookupBackedBuilder);
/* 638 */     DefaultBiomeFeatures.addSwampFeatures(lookupBackedBuilder);
/* 639 */     DefaultBiomeFeatures.addDefaultMushrooms(lookupBackedBuilder);
/* 640 */     DefaultBiomeFeatures.addSwampVegetation(lookupBackedBuilder);
/* 641 */     lookupBackedBuilder.feature(GenerationStep.Feature.VEGETAL_DECORATION, OceanPlacedFeatures.SEAGRASS_SWAMP);
/* 642 */     MusicSound musicSound = MusicType.createIngameMusic((RegistryEntry)SoundEvents.MUSIC_OVERWORLD_SWAMP);
/* 643 */     return (new Biome.Builder())
/* 644 */       .precipitation(true)
/* 645 */       .temperature(0.8F)
/* 646 */       .downfall(0.9F)
/* 647 */       .effects((new BiomeEffects.Builder())
/*     */         
/* 649 */         .waterColor(6388580)
/* 650 */         .waterFogColor(2302743)
/* 651 */         .fogColor(12638463)
/* 652 */         .skyColor(getSkyColor(0.8F))
/* 653 */         .foliageColor(6975545)
/* 654 */         .dryFoliageColor(8082228)
/* 655 */         .grassColorModifier(BiomeEffects.GrassColorModifier.SWAMP)
/* 656 */         .moodSound(BiomeMoodSound.CAVE)
/* 657 */         .music(musicSound)
/* 658 */         .build())
/*     */       
/* 660 */       .spawnSettings(builder.build())
/* 661 */       .generationSettings(lookupBackedBuilder.build())
/* 662 */       .build();
/*     */   }
/*     */   
/*     */   public static Biome createMangroveSwamp(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) {
/* 666 */     SpawnSettings.Builder builder = new SpawnSettings.Builder();
/* 667 */     DefaultBiomeFeatures.addBatsAndMonsters(builder, 70);
/* 668 */     builder.spawn(SpawnGroup.MONSTER, 1, new SpawnSettings.SpawnEntry(EntityType.SLIME, 1, 1));
/* 669 */     builder.spawn(SpawnGroup.MONSTER, 30, new SpawnSettings.SpawnEntry(EntityType.BOGGED, 4, 4));
/* 670 */     builder.spawn(SpawnGroup.CREATURE, 10, new SpawnSettings.SpawnEntry(EntityType.FROG, 2, 5));
/* 671 */     builder.spawn(SpawnGroup.WATER_AMBIENT, 25, new SpawnSettings.SpawnEntry(EntityType.TROPICAL_FISH, 8, 8));
/* 672 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup);
/* 673 */     DefaultBiomeFeatures.addFossils(lookupBackedBuilder);
/* 674 */     addBasicFeatures(lookupBackedBuilder);
/* 675 */     DefaultBiomeFeatures.addDefaultOres(lookupBackedBuilder);
/* 676 */     DefaultBiomeFeatures.addGrassAndClayDisks(lookupBackedBuilder);
/* 677 */     DefaultBiomeFeatures.addMangroveSwampFeatures(lookupBackedBuilder);
/* 678 */     DefaultBiomeFeatures.addMangroveSwampAquaticFeatures(lookupBackedBuilder);
/* 679 */     MusicSound musicSound = MusicType.createIngameMusic((RegistryEntry)SoundEvents.MUSIC_OVERWORLD_SWAMP);
/* 680 */     return (new Biome.Builder())
/* 681 */       .precipitation(true)
/* 682 */       .temperature(0.8F)
/* 683 */       .downfall(0.9F)
/* 684 */       .effects((new BiomeEffects.Builder())
/*     */         
/* 686 */         .waterColor(3832426)
/* 687 */         .waterFogColor(5077600)
/* 688 */         .fogColor(12638463)
/* 689 */         .skyColor(getSkyColor(0.8F))
/* 690 */         .foliageColor(9285927)
/* 691 */         .dryFoliageColor(8082228)
/* 692 */         .grassColorModifier(BiomeEffects.GrassColorModifier.SWAMP)
/* 693 */         .moodSound(BiomeMoodSound.CAVE)
/* 694 */         .music(musicSound)
/* 695 */         .build())
/*     */       
/* 697 */       .spawnSettings(builder.build())
/* 698 */       .generationSettings(lookupBackedBuilder.build())
/* 699 */       .build();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Biome createRiver(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, boolean frozen) {
/* 705 */     SpawnSettings.Builder builder = (new SpawnSettings.Builder()).spawn(SpawnGroup.WATER_CREATURE, 2, new SpawnSettings.SpawnEntry(EntityType.SQUID, 1, 4)).spawn(SpawnGroup.WATER_AMBIENT, 5, new SpawnSettings.SpawnEntry(EntityType.SALMON, 1, 5));
/* 706 */     DefaultBiomeFeatures.addBatsAndMonsters(builder);
/* 707 */     builder.spawn(SpawnGroup.MONSTER, frozen ? 1 : 100, new SpawnSettings.SpawnEntry(EntityType.DROWNED, 1, 1));
/* 708 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup);
/* 709 */     addBasicFeatures(lookupBackedBuilder);
/* 710 */     DefaultBiomeFeatures.addDefaultOres(lookupBackedBuilder);
/* 711 */     DefaultBiomeFeatures.addDefaultDisks(lookupBackedBuilder);
/* 712 */     DefaultBiomeFeatures.addWaterBiomeOakTrees(lookupBackedBuilder);
/* 713 */     DefaultBiomeFeatures.addBushes(lookupBackedBuilder);
/* 714 */     DefaultBiomeFeatures.addDefaultFlowers(lookupBackedBuilder);
/* 715 */     DefaultBiomeFeatures.addDefaultGrass(lookupBackedBuilder);
/* 716 */     DefaultBiomeFeatures.addDefaultMushrooms(lookupBackedBuilder);
/* 717 */     DefaultBiomeFeatures.addDefaultVegetation(lookupBackedBuilder, true);
/* 718 */     if (!frozen) {
/* 719 */       lookupBackedBuilder.feature(GenerationStep.Feature.VEGETAL_DECORATION, OceanPlacedFeatures.SEAGRASS_RIVER);
/*     */     }
/*     */     
/* 722 */     float f = frozen ? 0.0F : 0.5F;
/* 723 */     return createBiome(true, f, 0.5F, frozen ? 3750089 : 4159204, 329011, null, null, null, builder, lookupBackedBuilder, DEFAULT_MUSIC);
/*     */   }
/*     */ 
/*     */   
/*     */   public static Biome createBeach(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, boolean snowy, boolean stony) {
/*     */     float f;
/* 729 */     SpawnSettings.Builder builder = new SpawnSettings.Builder();
/* 730 */     boolean bl = (!stony && !snowy);
/* 731 */     if (bl) {
/* 732 */       builder.spawn(SpawnGroup.CREATURE, 5, new SpawnSettings.SpawnEntry(EntityType.TURTLE, 2, 5));
/*     */     }
/*     */     
/* 735 */     DefaultBiomeFeatures.addBatsAndMonsters(builder);
/* 736 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup);
/* 737 */     addBasicFeatures(lookupBackedBuilder);
/* 738 */     DefaultBiomeFeatures.addDefaultOres(lookupBackedBuilder);
/* 739 */     DefaultBiomeFeatures.addDefaultDisks(lookupBackedBuilder);
/* 740 */     DefaultBiomeFeatures.addDefaultFlowers(lookupBackedBuilder);
/* 741 */     DefaultBiomeFeatures.addDefaultGrass(lookupBackedBuilder);
/* 742 */     DefaultBiomeFeatures.addDefaultMushrooms(lookupBackedBuilder);
/* 743 */     DefaultBiomeFeatures.addDefaultVegetation(lookupBackedBuilder, true);
/*     */     
/* 745 */     if (snowy) {
/* 746 */       f = 0.05F;
/* 747 */     } else if (stony) {
/* 748 */       f = 0.2F;
/*     */     } else {
/* 750 */       f = 0.8F;
/*     */     } 
/*     */     
/* 753 */     return createBiome(true, f, bl ? 0.4F : 0.3F, snowy ? 4020182 : 4159204, 329011, null, null, null, builder, lookupBackedBuilder, DEFAULT_MUSIC);
/*     */   }
/*     */   
/*     */   public static Biome createTheVoid(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) {
/* 757 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup);
/* 758 */     lookupBackedBuilder.feature(GenerationStep.Feature.TOP_LAYER_MODIFICATION, MiscPlacedFeatures.VOID_START_PLATFORM);
/* 759 */     return createBiome(false, 0.5F, 0.5F, new SpawnSettings.Builder(), lookupBackedBuilder, DEFAULT_MUSIC);
/*     */   }
/*     */   
/*     */   public static Biome createMeadow(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup, boolean cherryGrove) {
/* 763 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup);
/* 764 */     SpawnSettings.Builder builder = new SpawnSettings.Builder();
/* 765 */     builder.spawn(SpawnGroup.CREATURE, 1, new SpawnSettings.SpawnEntry(cherryGrove ? EntityType.PIG : EntityType.DONKEY, 1, 2))
/* 766 */       .spawn(SpawnGroup.CREATURE, 2, new SpawnSettings.SpawnEntry(EntityType.RABBIT, 2, 6))
/* 767 */       .spawn(SpawnGroup.CREATURE, 2, new SpawnSettings.SpawnEntry(EntityType.SHEEP, 2, 4));
/* 768 */     DefaultBiomeFeatures.addBatsAndMonsters(builder);
/* 769 */     addBasicFeatures(lookupBackedBuilder);
/* 770 */     DefaultBiomeFeatures.addPlainsTallGrass(lookupBackedBuilder);
/* 771 */     DefaultBiomeFeatures.addDefaultOres(lookupBackedBuilder);
/* 772 */     DefaultBiomeFeatures.addDefaultDisks(lookupBackedBuilder);
/* 773 */     if (cherryGrove) {
/* 774 */       DefaultBiomeFeatures.addCherryGroveFeatures(lookupBackedBuilder);
/*     */     } else {
/* 776 */       DefaultBiomeFeatures.addMeadowFlowers(lookupBackedBuilder);
/*     */     } 
/*     */     
/* 779 */     DefaultBiomeFeatures.addEmeraldOre(lookupBackedBuilder);
/* 780 */     DefaultBiomeFeatures.addInfestedStone(lookupBackedBuilder);
/* 781 */     MusicSound musicSound = MusicType.createIngameMusic(cherryGrove ? (RegistryEntry)SoundEvents.MUSIC_OVERWORLD_CHERRY_GROVE : (RegistryEntry)SoundEvents.MUSIC_OVERWORLD_MEADOW);
/* 782 */     if (cherryGrove)
/* 783 */       return createBiome(true, 0.5F, 0.8F, 6141935, 6141935, Integer.valueOf(11983713), Integer.valueOf(11983713), null, builder, lookupBackedBuilder, musicSound); 
/* 784 */     return createBiome(true, 0.5F, 0.8F, 937679, 329011, null, null, null, builder, lookupBackedBuilder, musicSound);
/*     */   }
/*     */   
/*     */   public static Biome createFrozenPeaks(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) {
/* 788 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup);
/* 789 */     SpawnSettings.Builder builder = new SpawnSettings.Builder();
/* 790 */     builder.spawn(SpawnGroup.CREATURE, 5, new SpawnSettings.SpawnEntry(EntityType.GOAT, 1, 3));
/* 791 */     DefaultBiomeFeatures.addBatsAndMonsters(builder);
/* 792 */     addBasicFeatures(lookupBackedBuilder);
/* 793 */     DefaultBiomeFeatures.addFrozenLavaSpring(lookupBackedBuilder);
/* 794 */     DefaultBiomeFeatures.addDefaultOres(lookupBackedBuilder);
/* 795 */     DefaultBiomeFeatures.addDefaultDisks(lookupBackedBuilder);
/* 796 */     DefaultBiomeFeatures.addEmeraldOre(lookupBackedBuilder);
/* 797 */     DefaultBiomeFeatures.addInfestedStone(lookupBackedBuilder);
/* 798 */     MusicSound musicSound = MusicType.createIngameMusic((RegistryEntry)SoundEvents.MUSIC_OVERWORLD_FROZEN_PEAKS);
/* 799 */     return createBiome(true, -0.7F, 0.9F, builder, lookupBackedBuilder, musicSound);
/*     */   }
/*     */   
/*     */   public static Biome createJaggedPeaks(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) {
/* 803 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup);
/* 804 */     SpawnSettings.Builder builder = new SpawnSettings.Builder();
/* 805 */     builder.spawn(SpawnGroup.CREATURE, 5, new SpawnSettings.SpawnEntry(EntityType.GOAT, 1, 3));
/* 806 */     DefaultBiomeFeatures.addBatsAndMonsters(builder);
/* 807 */     addBasicFeatures(lookupBackedBuilder);
/* 808 */     DefaultBiomeFeatures.addFrozenLavaSpring(lookupBackedBuilder);
/* 809 */     DefaultBiomeFeatures.addDefaultOres(lookupBackedBuilder);
/* 810 */     DefaultBiomeFeatures.addDefaultDisks(lookupBackedBuilder);
/* 811 */     DefaultBiomeFeatures.addEmeraldOre(lookupBackedBuilder);
/* 812 */     DefaultBiomeFeatures.addInfestedStone(lookupBackedBuilder);
/* 813 */     MusicSound musicSound = MusicType.createIngameMusic((RegistryEntry)SoundEvents.MUSIC_OVERWORLD_JAGGED_PEAKS);
/* 814 */     return createBiome(true, -0.7F, 0.9F, builder, lookupBackedBuilder, musicSound);
/*     */   }
/*     */   
/*     */   public static Biome createStonyPeaks(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) {
/* 818 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup);
/* 819 */     SpawnSettings.Builder builder = new SpawnSettings.Builder();
/* 820 */     DefaultBiomeFeatures.addBatsAndMonsters(builder);
/* 821 */     addBasicFeatures(lookupBackedBuilder);
/* 822 */     DefaultBiomeFeatures.addDefaultOres(lookupBackedBuilder);
/* 823 */     DefaultBiomeFeatures.addDefaultDisks(lookupBackedBuilder);
/* 824 */     DefaultBiomeFeatures.addEmeraldOre(lookupBackedBuilder);
/* 825 */     DefaultBiomeFeatures.addInfestedStone(lookupBackedBuilder);
/* 826 */     MusicSound musicSound = MusicType.createIngameMusic((RegistryEntry)SoundEvents.MUSIC_OVERWORLD_STONY_PEAKS);
/* 827 */     return createBiome(true, 1.0F, 0.3F, builder, lookupBackedBuilder, musicSound);
/*     */   }
/*     */   
/*     */   public static Biome createSnowySlopes(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) {
/* 831 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup);
/* 832 */     SpawnSettings.Builder builder = new SpawnSettings.Builder();
/* 833 */     builder.spawn(SpawnGroup.CREATURE, 4, new SpawnSettings.SpawnEntry(EntityType.RABBIT, 2, 3))
/* 834 */       .spawn(SpawnGroup.CREATURE, 5, new SpawnSettings.SpawnEntry(EntityType.GOAT, 1, 3));
/* 835 */     DefaultBiomeFeatures.addBatsAndMonsters(builder);
/* 836 */     addBasicFeatures(lookupBackedBuilder);
/* 837 */     DefaultBiomeFeatures.addFrozenLavaSpring(lookupBackedBuilder);
/* 838 */     DefaultBiomeFeatures.addDefaultOres(lookupBackedBuilder);
/* 839 */     DefaultBiomeFeatures.addDefaultDisks(lookupBackedBuilder);
/* 840 */     DefaultBiomeFeatures.addDefaultVegetation(lookupBackedBuilder, false);
/* 841 */     DefaultBiomeFeatures.addEmeraldOre(lookupBackedBuilder);
/* 842 */     DefaultBiomeFeatures.addInfestedStone(lookupBackedBuilder);
/* 843 */     MusicSound musicSound = MusicType.createIngameMusic((RegistryEntry)SoundEvents.MUSIC_OVERWORLD_SNOWY_SLOPES);
/* 844 */     return createBiome(true, -0.3F, 0.9F, builder, lookupBackedBuilder, musicSound);
/*     */   }
/*     */   
/*     */   public static Biome createGrove(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) {
/* 848 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup);
/* 849 */     SpawnSettings.Builder builder = new SpawnSettings.Builder();
/* 850 */     builder.spawn(SpawnGroup.CREATURE, 1, new SpawnSettings.SpawnEntry(EntityType.WOLF, 1, 1))
/* 851 */       .spawn(SpawnGroup.CREATURE, 8, new SpawnSettings.SpawnEntry(EntityType.RABBIT, 2, 3))
/* 852 */       .spawn(SpawnGroup.CREATURE, 4, new SpawnSettings.SpawnEntry(EntityType.FOX, 2, 4));
/* 853 */     DefaultBiomeFeatures.addBatsAndMonsters(builder);
/* 854 */     addBasicFeatures(lookupBackedBuilder);
/* 855 */     DefaultBiomeFeatures.addFrozenLavaSpring(lookupBackedBuilder);
/* 856 */     DefaultBiomeFeatures.addDefaultOres(lookupBackedBuilder);
/* 857 */     DefaultBiomeFeatures.addDefaultDisks(lookupBackedBuilder);
/* 858 */     DefaultBiomeFeatures.addGroveTrees(lookupBackedBuilder);
/* 859 */     DefaultBiomeFeatures.addDefaultVegetation(lookupBackedBuilder, false);
/* 860 */     DefaultBiomeFeatures.addEmeraldOre(lookupBackedBuilder);
/* 861 */     DefaultBiomeFeatures.addInfestedStone(lookupBackedBuilder);
/* 862 */     MusicSound musicSound = MusicType.createIngameMusic((RegistryEntry)SoundEvents.MUSIC_OVERWORLD_GROVE);
/* 863 */     return createBiome(true, -0.2F, 0.8F, builder, lookupBackedBuilder, musicSound);
/*     */   }
/*     */   
/*     */   public static Biome createLushCaves(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) {
/* 867 */     SpawnSettings.Builder builder = new SpawnSettings.Builder();
/* 868 */     builder.spawn(SpawnGroup.AXOLOTLS, 10, new SpawnSettings.SpawnEntry(EntityType.AXOLOTL, 4, 6));
/* 869 */     builder.spawn(SpawnGroup.WATER_AMBIENT, 25, new SpawnSettings.SpawnEntry(EntityType.TROPICAL_FISH, 8, 8));
/* 870 */     DefaultBiomeFeatures.addBatsAndMonsters(builder);
/* 871 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup);
/* 872 */     addBasicFeatures(lookupBackedBuilder);
/* 873 */     DefaultBiomeFeatures.addPlainsTallGrass(lookupBackedBuilder);
/* 874 */     DefaultBiomeFeatures.addDefaultOres(lookupBackedBuilder);
/* 875 */     DefaultBiomeFeatures.addClayOre(lookupBackedBuilder);
/* 876 */     DefaultBiomeFeatures.addDefaultDisks(lookupBackedBuilder);
/* 877 */     DefaultBiomeFeatures.addLushCavesDecoration(lookupBackedBuilder);
/* 878 */     MusicSound musicSound = MusicType.createIngameMusic((RegistryEntry)SoundEvents.MUSIC_OVERWORLD_LUSH_CAVES);
/* 879 */     return createBiome(true, 0.5F, 0.5F, builder, lookupBackedBuilder, musicSound);
/*     */   }
/*     */   
/*     */   public static Biome createDripstoneCaves(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) {
/* 883 */     SpawnSettings.Builder builder = new SpawnSettings.Builder();
/* 884 */     DefaultBiomeFeatures.addDripstoneCaveMobs(builder);
/* 885 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup);
/* 886 */     addBasicFeatures(lookupBackedBuilder);
/* 887 */     DefaultBiomeFeatures.addPlainsTallGrass(lookupBackedBuilder);
/* 888 */     DefaultBiomeFeatures.addDefaultOres(lookupBackedBuilder, true);
/* 889 */     DefaultBiomeFeatures.addDefaultDisks(lookupBackedBuilder);
/* 890 */     DefaultBiomeFeatures.addPlainsFeatures(lookupBackedBuilder);
/* 891 */     DefaultBiomeFeatures.addDefaultMushrooms(lookupBackedBuilder);
/* 892 */     DefaultBiomeFeatures.addDefaultVegetation(lookupBackedBuilder, false);
/* 893 */     DefaultBiomeFeatures.addDripstone(lookupBackedBuilder);
/* 894 */     MusicSound musicSound = MusicType.createIngameMusic((RegistryEntry)SoundEvents.MUSIC_OVERWORLD_DRIPSTONE_CAVES);
/* 895 */     return createBiome(true, 0.8F, 0.4F, builder, lookupBackedBuilder, musicSound);
/*     */   }
/*     */   
/*     */   public static Biome createDeepDark(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) {
/* 899 */     SpawnSettings.Builder builder = new SpawnSettings.Builder();
/* 900 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup);
/* 901 */     lookupBackedBuilder.carver(ConfiguredCarvers.CAVE);
/* 902 */     lookupBackedBuilder.carver(ConfiguredCarvers.CAVE_EXTRA_UNDERGROUND);
/* 903 */     lookupBackedBuilder.carver(ConfiguredCarvers.CANYON);
/* 904 */     DefaultBiomeFeatures.addAmethystGeodes(lookupBackedBuilder);
/* 905 */     DefaultBiomeFeatures.addDungeons(lookupBackedBuilder);
/* 906 */     DefaultBiomeFeatures.addMineables(lookupBackedBuilder);
/* 907 */     DefaultBiomeFeatures.addFrozenTopLayer(lookupBackedBuilder);
/* 908 */     DefaultBiomeFeatures.addPlainsTallGrass(lookupBackedBuilder);
/* 909 */     DefaultBiomeFeatures.addDefaultOres(lookupBackedBuilder);
/* 910 */     DefaultBiomeFeatures.addDefaultDisks(lookupBackedBuilder);
/* 911 */     DefaultBiomeFeatures.addPlainsFeatures(lookupBackedBuilder);
/* 912 */     DefaultBiomeFeatures.addDefaultMushrooms(lookupBackedBuilder);
/* 913 */     DefaultBiomeFeatures.addDefaultVegetation(lookupBackedBuilder, false);
/* 914 */     DefaultBiomeFeatures.addSculk(lookupBackedBuilder);
/* 915 */     MusicSound musicSound = MusicType.createIngameMusic((RegistryEntry)SoundEvents.MUSIC_OVERWORLD_DEEP_DARK);
/* 916 */     return createBiome(true, 0.8F, 0.4F, builder, lookupBackedBuilder, musicSound);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\OverworldBiomeCreator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */