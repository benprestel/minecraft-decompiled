/*     */ package net.minecraft.world.gen.feature;
/*     */ 
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnGroup;
/*     */ import net.minecraft.world.biome.GenerationSettings;
/*     */ import net.minecraft.world.biome.SpawnSettings;
/*     */ import net.minecraft.world.gen.GenerationStep;
/*     */ import net.minecraft.world.gen.carver.ConfiguredCarvers;
/*     */ 
/*     */ public class DefaultBiomeFeatures {
/*     */   public static void addLandCarvers(GenerationSettings.LookupBackedBuilder builder) {
/*  12 */     builder.carver(ConfiguredCarvers.CAVE);
/*  13 */     builder.carver(ConfiguredCarvers.CAVE_EXTRA_UNDERGROUND);
/*  14 */     builder.carver(ConfiguredCarvers.CANYON);
/*  15 */     builder.feature(GenerationStep.Feature.LAKES, MiscPlacedFeatures.LAKE_LAVA_UNDERGROUND);
/*  16 */     builder.feature(GenerationStep.Feature.LAKES, MiscPlacedFeatures.LAKE_LAVA_SURFACE);
/*     */   }
/*     */   
/*     */   public static void addDungeons(GenerationSettings.LookupBackedBuilder builder) {
/*  20 */     builder.feature(GenerationStep.Feature.UNDERGROUND_STRUCTURES, UndergroundPlacedFeatures.MONSTER_ROOM);
/*  21 */     builder.feature(GenerationStep.Feature.UNDERGROUND_STRUCTURES, UndergroundPlacedFeatures.MONSTER_ROOM_DEEP);
/*     */   }
/*     */   
/*     */   public static void addMineables(GenerationSettings.LookupBackedBuilder builder) {
/*  25 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, OrePlacedFeatures.ORE_DIRT);
/*  26 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, OrePlacedFeatures.ORE_GRAVEL);
/*  27 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, OrePlacedFeatures.ORE_GRANITE_UPPER);
/*  28 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, OrePlacedFeatures.ORE_GRANITE_LOWER);
/*  29 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, OrePlacedFeatures.ORE_DIORITE_UPPER);
/*  30 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, OrePlacedFeatures.ORE_DIORITE_LOWER);
/*  31 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, OrePlacedFeatures.ORE_ANDESITE_UPPER);
/*  32 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, OrePlacedFeatures.ORE_ANDESITE_LOWER);
/*  33 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, OrePlacedFeatures.ORE_TUFF);
/*  34 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, UndergroundPlacedFeatures.GLOW_LICHEN);
/*     */   }
/*     */   
/*     */   public static void addDripstone(GenerationSettings.LookupBackedBuilder builder) {
/*  38 */     builder.feature(GenerationStep.Feature.LOCAL_MODIFICATIONS, UndergroundPlacedFeatures.LARGE_DRIPSTONE);
/*  39 */     builder.feature(GenerationStep.Feature.UNDERGROUND_DECORATION, UndergroundPlacedFeatures.DRIPSTONE_CLUSTER);
/*  40 */     builder.feature(GenerationStep.Feature.UNDERGROUND_DECORATION, UndergroundPlacedFeatures.POINTED_DRIPSTONE);
/*     */   }
/*     */   
/*     */   public static void addSculk(GenerationSettings.LookupBackedBuilder builder) {
/*  44 */     builder.feature(GenerationStep.Feature.UNDERGROUND_DECORATION, UndergroundPlacedFeatures.SCULK_VEIN);
/*  45 */     builder.feature(GenerationStep.Feature.UNDERGROUND_DECORATION, UndergroundPlacedFeatures.SCULK_PATCH_DEEP_DARK);
/*     */   }
/*     */   
/*     */   public static void addDefaultOres(GenerationSettings.LookupBackedBuilder builder) {
/*  49 */     addDefaultOres(builder, false);
/*     */   }
/*     */   
/*     */   public static void addDefaultOres(GenerationSettings.LookupBackedBuilder builder, boolean largeCopperOreBlob) {
/*  53 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, OrePlacedFeatures.ORE_COAL_UPPER);
/*  54 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, OrePlacedFeatures.ORE_COAL_LOWER);
/*  55 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, OrePlacedFeatures.ORE_IRON_UPPER);
/*  56 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, OrePlacedFeatures.ORE_IRON_MIDDLE);
/*  57 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, OrePlacedFeatures.ORE_IRON_SMALL);
/*  58 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, OrePlacedFeatures.ORE_GOLD);
/*  59 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, OrePlacedFeatures.ORE_GOLD_LOWER);
/*  60 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, OrePlacedFeatures.ORE_REDSTONE);
/*  61 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, OrePlacedFeatures.ORE_REDSTONE_LOWER);
/*  62 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, OrePlacedFeatures.ORE_DIAMOND);
/*  63 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, OrePlacedFeatures.ORE_DIAMOND_MEDIUM);
/*  64 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, OrePlacedFeatures.ORE_DIAMOND_LARGE);
/*  65 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, OrePlacedFeatures.ORE_DIAMOND_BURIED);
/*  66 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, OrePlacedFeatures.ORE_LAPIS);
/*  67 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, OrePlacedFeatures.ORE_LAPIS_BURIED);
/*  68 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, largeCopperOreBlob ? OrePlacedFeatures.ORE_COPPER_LARGE : OrePlacedFeatures.ORE_COPPER);
/*  69 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, UndergroundPlacedFeatures.UNDERWATER_MAGMA);
/*     */   }
/*     */   
/*     */   public static void addExtraGoldOre(GenerationSettings.LookupBackedBuilder builder) {
/*  73 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, OrePlacedFeatures.ORE_GOLD_EXTRA);
/*     */   }
/*     */   
/*     */   public static void addEmeraldOre(GenerationSettings.LookupBackedBuilder builder) {
/*  77 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, OrePlacedFeatures.ORE_EMERALD);
/*     */   }
/*     */   
/*     */   public static void addInfestedStone(GenerationSettings.LookupBackedBuilder builder) {
/*  81 */     builder.feature(GenerationStep.Feature.UNDERGROUND_DECORATION, OrePlacedFeatures.ORE_INFESTED);
/*     */   }
/*     */   
/*     */   public static void addDefaultDisks(GenerationSettings.LookupBackedBuilder builder) {
/*  85 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, MiscPlacedFeatures.DISK_SAND);
/*  86 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, MiscPlacedFeatures.DISK_CLAY);
/*  87 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, MiscPlacedFeatures.DISK_GRAVEL);
/*     */   }
/*     */   
/*     */   public static void addClayDisk(GenerationSettings.LookupBackedBuilder builder) {
/*  91 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, MiscPlacedFeatures.DISK_CLAY);
/*     */   }
/*     */   
/*     */   public static void addGrassAndClayDisks(GenerationSettings.LookupBackedBuilder builder) {
/*  95 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, MiscPlacedFeatures.DISK_GRASS);
/*  96 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, MiscPlacedFeatures.DISK_CLAY);
/*     */   }
/*     */   
/*     */   public static void addMossyRocks(GenerationSettings.LookupBackedBuilder builder) {
/* 100 */     builder.feature(GenerationStep.Feature.LOCAL_MODIFICATIONS, MiscPlacedFeatures.FOREST_ROCK);
/*     */   }
/*     */   
/*     */   public static void addLargeFerns(GenerationSettings.LookupBackedBuilder builder) {
/* 104 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_LARGE_FERN);
/*     */   }
/*     */   
/*     */   public static void addBushes(GenerationSettings.LookupBackedBuilder builder) {
/* 108 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_BUSH);
/*     */   }
/*     */   
/*     */   public static void addSweetBerryBushesSnowy(GenerationSettings.LookupBackedBuilder builder) {
/* 112 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_BERRY_RARE);
/*     */   }
/*     */   
/*     */   public static void addSweetBerryBushes(GenerationSettings.LookupBackedBuilder builder) {
/* 116 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_BERRY_COMMON);
/*     */   }
/*     */   
/*     */   public static void addBamboo(GenerationSettings.LookupBackedBuilder builder) {
/* 120 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.BAMBOO_LIGHT);
/*     */   }
/*     */   
/*     */   public static void addBambooJungleTrees(GenerationSettings.LookupBackedBuilder builder) {
/* 124 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.BAMBOO);
/* 125 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.BAMBOO_VEGETATION);
/*     */   }
/*     */   
/*     */   public static void addTaigaTrees(GenerationSettings.LookupBackedBuilder builder) {
/* 129 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.TREES_TAIGA);
/*     */   }
/*     */   
/*     */   public static void addGroveTrees(GenerationSettings.LookupBackedBuilder builder) {
/* 133 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.TREES_GROVE);
/*     */   }
/*     */   
/*     */   public static void addWaterBiomeOakTrees(GenerationSettings.LookupBackedBuilder builder) {
/* 137 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.TREES_WATER);
/*     */   }
/*     */   
/*     */   public static void addBirchTrees(GenerationSettings.LookupBackedBuilder builder) {
/* 141 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.TREES_BIRCH);
/*     */   }
/*     */   
/*     */   public static void addForestTrees(GenerationSettings.LookupBackedBuilder builder) {
/* 145 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.TREES_BIRCH_AND_OAK);
/*     */   }
/*     */   
/*     */   public static void addTallBirchTrees(GenerationSettings.LookupBackedBuilder builder) {
/* 149 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.BIRCH_TALL);
/*     */   }
/*     */   
/*     */   public static void addBirchForestWildflowers(GenerationSettings.LookupBackedBuilder builder) {
/* 153 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.WILDFLOWERS_BIRCH_FOREST);
/*     */   }
/*     */   
/*     */   public static void addSavannaTrees(GenerationSettings.LookupBackedBuilder builder) {
/* 157 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.TREES_SAVANNA);
/*     */   }
/*     */   
/*     */   public static void addExtraSavannaTrees(GenerationSettings.LookupBackedBuilder builder) {
/* 161 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.TREES_WINDSWEPT_SAVANNA);
/*     */   }
/*     */   
/*     */   public static void addLushCavesDecoration(GenerationSettings.LookupBackedBuilder builder) {
/* 165 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, UndergroundPlacedFeatures.LUSH_CAVES_CEILING_VEGETATION);
/* 166 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, UndergroundPlacedFeatures.CAVE_VINES);
/* 167 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, UndergroundPlacedFeatures.LUSH_CAVES_CLAY);
/* 168 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, UndergroundPlacedFeatures.LUSH_CAVES_VEGETATION);
/* 169 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, UndergroundPlacedFeatures.ROOTED_AZALEA_TREE);
/* 170 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, UndergroundPlacedFeatures.SPORE_BLOSSOM);
/* 171 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, UndergroundPlacedFeatures.CLASSIC_VINES_CAVE_FEATURE);
/*     */   }
/*     */   
/*     */   public static void addClayOre(GenerationSettings.LookupBackedBuilder builder) {
/* 175 */     builder.feature(GenerationStep.Feature.UNDERGROUND_ORES, OrePlacedFeatures.ORE_CLAY);
/*     */   }
/*     */   
/*     */   public static void addWindsweptHillsTrees(GenerationSettings.LookupBackedBuilder builder) {
/* 179 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.TREES_WINDSWEPT_HILLS);
/*     */   }
/*     */   
/*     */   public static void addWindsweptForestTrees(GenerationSettings.LookupBackedBuilder builder) {
/* 183 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.TREES_WINDSWEPT_FOREST);
/*     */   }
/*     */   
/*     */   public static void addJungleTrees(GenerationSettings.LookupBackedBuilder builder) {
/* 187 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.TREES_JUNGLE);
/*     */   }
/*     */   
/*     */   public static void addSparseJungleTrees(GenerationSettings.LookupBackedBuilder builder) {
/* 191 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.TREES_SPARSE_JUNGLE);
/*     */   }
/*     */   
/*     */   public static void addBadlandsPlateauTrees(GenerationSettings.LookupBackedBuilder builder) {
/* 195 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.TREES_BADLANDS);
/*     */   }
/*     */   
/*     */   public static void addSnowySpruceTrees(GenerationSettings.LookupBackedBuilder builder) {
/* 199 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.TREES_SNOWY);
/*     */   }
/*     */   
/*     */   public static void addJungleGrass(GenerationSettings.LookupBackedBuilder builder) {
/* 203 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_GRASS_JUNGLE);
/*     */   }
/*     */   
/*     */   public static void addSavannaTallGrass(GenerationSettings.LookupBackedBuilder builder) {
/* 207 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_TALL_GRASS);
/*     */   }
/*     */   
/*     */   public static void addWindsweptSavannaGrass(GenerationSettings.LookupBackedBuilder builder) {
/* 211 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_GRASS_NORMAL);
/*     */   }
/*     */   
/*     */   public static void addSavannaGrass(GenerationSettings.LookupBackedBuilder builder) {
/* 215 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_GRASS_SAVANNA);
/*     */   }
/*     */   
/*     */   public static void addBadlandsGrass(GenerationSettings.LookupBackedBuilder builder) {
/* 219 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_GRASS_BADLANDS);
/* 220 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_DRY_GRASS_BADLANDS);
/* 221 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_DEAD_BUSH_BADLANDS);
/*     */   }
/*     */   
/*     */   public static void addForestFlowers(GenerationSettings.LookupBackedBuilder builder) {
/* 225 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.FOREST_FLOWERS);
/*     */   }
/*     */   
/*     */   public static void addForestGrass(GenerationSettings.LookupBackedBuilder builder) {
/* 229 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_GRASS_FOREST);
/*     */   }
/*     */   
/*     */   public static void addSwampFeatures(GenerationSettings.LookupBackedBuilder builder) {
/* 233 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.TREES_SWAMP);
/* 234 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.FLOWER_SWAMP);
/* 235 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_GRASS_NORMAL);
/* 236 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_DEAD_BUSH);
/* 237 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_WATERLILY);
/* 238 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.BROWN_MUSHROOM_SWAMP);
/* 239 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.RED_MUSHROOM_SWAMP);
/*     */   }
/*     */   
/*     */   public static void addMangroveSwampFeatures(GenerationSettings.LookupBackedBuilder builder) {
/* 243 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.TREES_MANGROVE);
/* 244 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_GRASS_NORMAL);
/* 245 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_DEAD_BUSH);
/* 246 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_WATERLILY);
/*     */   }
/*     */   
/*     */   public static void addMushroomFieldsFeatures(GenerationSettings.LookupBackedBuilder builder) {
/* 250 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.MUSHROOM_ISLAND_VEGETATION);
/* 251 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.BROWN_MUSHROOM_TAIGA);
/* 252 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.RED_MUSHROOM_TAIGA);
/*     */   }
/*     */   
/*     */   public static void addPlainsFeatures(GenerationSettings.LookupBackedBuilder builder) {
/* 256 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.TREES_PLAINS);
/* 257 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.FLOWER_PLAIN);
/* 258 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_GRASS_PLAIN);
/*     */   }
/*     */   
/*     */   public static void addDesertDryVegetation(GenerationSettings.LookupBackedBuilder builder) {
/* 262 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_DRY_GRASS_DESERT);
/* 263 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_DEAD_BUSH_2);
/*     */   }
/*     */   
/*     */   public static void addGiantTaigaGrass(GenerationSettings.LookupBackedBuilder builder) {
/* 267 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_GRASS_TAIGA);
/* 268 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_DEAD_BUSH);
/* 269 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.BROWN_MUSHROOM_OLD_GROWTH);
/* 270 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.RED_MUSHROOM_OLD_GROWTH);
/*     */   }
/*     */   
/*     */   public static void addDefaultFlowers(GenerationSettings.LookupBackedBuilder builder) {
/* 274 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.FLOWER_DEFAULT);
/*     */   }
/*     */   
/*     */   public static void addCherryGroveFeatures(GenerationSettings.LookupBackedBuilder builder) {
/* 278 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_GRASS_PLAIN);
/* 279 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.FLOWER_CHERRY);
/* 280 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.TREES_CHERRY);
/*     */   }
/*     */   
/*     */   public static void addMeadowFlowers(GenerationSettings.LookupBackedBuilder builder) {
/* 284 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_GRASS_MEADOW);
/* 285 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.FLOWER_MEADOW);
/* 286 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.TREES_MEADOW);
/* 287 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.WILDFLOWERS_MEADOW);
/*     */   }
/*     */   
/*     */   public static void addExtraDefaultFlowers(GenerationSettings.LookupBackedBuilder builder) {
/* 291 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.FLOWER_WARM);
/*     */   }
/*     */   
/*     */   public static void addDefaultGrass(GenerationSettings.LookupBackedBuilder builder) {
/* 295 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_GRASS_BADLANDS);
/*     */   }
/*     */   
/*     */   public static void addTaigaGrass(GenerationSettings.LookupBackedBuilder builder) {
/* 299 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_GRASS_TAIGA_2);
/* 300 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.BROWN_MUSHROOM_TAIGA);
/* 301 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.RED_MUSHROOM_TAIGA);
/*     */   }
/*     */   
/*     */   public static void addPlainsTallGrass(GenerationSettings.LookupBackedBuilder builder) {
/* 305 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_TALL_GRASS_2);
/*     */   }
/*     */   
/*     */   public static void addDefaultMushrooms(GenerationSettings.LookupBackedBuilder builder) {
/* 309 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.BROWN_MUSHROOM_NORMAL);
/* 310 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.RED_MUSHROOM_NORMAL);
/*     */   }
/*     */   
/*     */   public static void addDefaultVegetation(GenerationSettings.LookupBackedBuilder builder, boolean includeNearWater) {
/* 314 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_PUMPKIN);
/* 315 */     if (includeNearWater) {
/* 316 */       builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_SUGAR_CANE);
/* 317 */       builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_FIREFLY_BUSH_NEAR_WATER);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void addLeafLitter(GenerationSettings.LookupBackedBuilder builder) {
/* 322 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_LEAF_LITTER);
/*     */   }
/*     */   
/*     */   public static void addBadlandsVegetation(GenerationSettings.LookupBackedBuilder builder) {
/* 326 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_SUGAR_CANE_BADLANDS);
/* 327 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_PUMPKIN);
/* 328 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_CACTUS_DECORATED);
/* 329 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_FIREFLY_BUSH_NEAR_WATER);
/*     */   }
/*     */   
/*     */   public static void addMelons(GenerationSettings.LookupBackedBuilder builder) {
/* 333 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_MELON);
/*     */   }
/*     */   
/*     */   public static void addSparseMelons(GenerationSettings.LookupBackedBuilder builder) {
/* 337 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_MELON_SPARSE);
/*     */   }
/*     */   
/*     */   public static void addVines(GenerationSettings.LookupBackedBuilder builder) {
/* 341 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.VINES);
/*     */   }
/*     */   
/*     */   public static void addDesertVegetation(GenerationSettings.LookupBackedBuilder builder) {
/* 345 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_SUGAR_CANE_DESERT);
/* 346 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_PUMPKIN);
/* 347 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_CACTUS_DESERT);
/*     */   }
/*     */   
/*     */   public static void addSwampVegetation(GenerationSettings.LookupBackedBuilder builder) {
/* 351 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_SUGAR_CANE_SWAMP);
/* 352 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_PUMPKIN);
/* 353 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_FIREFLY_BUSH);
/* 354 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_FIREFLY_BUSH_NEAR_WATER_SWAMP);
/*     */   }
/*     */   
/*     */   public static void addMangroveSwampAquaticFeatures(GenerationSettings.LookupBackedBuilder builder) {
/* 358 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, OceanPlacedFeatures.SEAGRASS_SWAMP);
/* 359 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, VegetationPlacedFeatures.PATCH_FIREFLY_BUSH_NEAR_WATER);
/*     */   }
/*     */   
/*     */   public static void addDesertFeatures(GenerationSettings.LookupBackedBuilder builder) {
/* 363 */     builder.feature(GenerationStep.Feature.SURFACE_STRUCTURES, MiscPlacedFeatures.DESERT_WELL);
/*     */   }
/*     */   
/*     */   public static void addFossils(GenerationSettings.LookupBackedBuilder builder) {
/* 367 */     builder.feature(GenerationStep.Feature.UNDERGROUND_STRUCTURES, UndergroundPlacedFeatures.FOSSIL_UPPER);
/* 368 */     builder.feature(GenerationStep.Feature.UNDERGROUND_STRUCTURES, UndergroundPlacedFeatures.FOSSIL_LOWER);
/*     */   }
/*     */   
/*     */   public static void addKelp(GenerationSettings.LookupBackedBuilder builder) {
/* 372 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, OceanPlacedFeatures.KELP_COLD);
/*     */   }
/*     */   
/*     */   public static void addLessKelp(GenerationSettings.LookupBackedBuilder builder) {
/* 376 */     builder.feature(GenerationStep.Feature.VEGETAL_DECORATION, OceanPlacedFeatures.KELP_WARM);
/*     */   }
/*     */   
/*     */   public static void addSprings(GenerationSettings.LookupBackedBuilder builder) {
/* 380 */     builder.feature(GenerationStep.Feature.FLUID_SPRINGS, MiscPlacedFeatures.SPRING_WATER);
/* 381 */     builder.feature(GenerationStep.Feature.FLUID_SPRINGS, MiscPlacedFeatures.SPRING_LAVA);
/*     */   }
/*     */   
/*     */   public static void addFrozenLavaSpring(GenerationSettings.LookupBackedBuilder builder) {
/* 385 */     builder.feature(GenerationStep.Feature.FLUID_SPRINGS, MiscPlacedFeatures.SPRING_LAVA_FROZEN);
/*     */   }
/*     */   
/*     */   public static void addIcebergs(GenerationSettings.LookupBackedBuilder builder) {
/* 389 */     builder.feature(GenerationStep.Feature.LOCAL_MODIFICATIONS, MiscPlacedFeatures.ICEBERG_PACKED);
/* 390 */     builder.feature(GenerationStep.Feature.LOCAL_MODIFICATIONS, MiscPlacedFeatures.ICEBERG_BLUE);
/*     */   }
/*     */   
/*     */   public static void addBlueIce(GenerationSettings.LookupBackedBuilder builder) {
/* 394 */     builder.feature(GenerationStep.Feature.SURFACE_STRUCTURES, MiscPlacedFeatures.BLUE_ICE);
/*     */   }
/*     */   
/*     */   public static void addFrozenTopLayer(GenerationSettings.LookupBackedBuilder builder) {
/* 398 */     builder.feature(GenerationStep.Feature.TOP_LAYER_MODIFICATION, MiscPlacedFeatures.FREEZE_TOP_LAYER);
/*     */   }
/*     */   
/*     */   public static void addNetherMineables(GenerationSettings.LookupBackedBuilder builder) {
/* 402 */     builder.feature(GenerationStep.Feature.UNDERGROUND_DECORATION, OrePlacedFeatures.ORE_GRAVEL_NETHER);
/* 403 */     builder.feature(GenerationStep.Feature.UNDERGROUND_DECORATION, OrePlacedFeatures.ORE_BLACKSTONE);
/* 404 */     builder.feature(GenerationStep.Feature.UNDERGROUND_DECORATION, OrePlacedFeatures.ORE_GOLD_NETHER);
/* 405 */     builder.feature(GenerationStep.Feature.UNDERGROUND_DECORATION, OrePlacedFeatures.ORE_QUARTZ_NETHER);
/* 406 */     addAncientDebris(builder);
/*     */   }
/*     */   
/*     */   public static void addAncientDebris(GenerationSettings.LookupBackedBuilder builder) {
/* 410 */     builder.feature(GenerationStep.Feature.UNDERGROUND_DECORATION, OrePlacedFeatures.ORE_ANCIENT_DEBRIS_LARGE);
/* 411 */     builder.feature(GenerationStep.Feature.UNDERGROUND_DECORATION, OrePlacedFeatures.ORE_DEBRIS_SMALL);
/*     */   }
/*     */   
/*     */   public static void addAmethystGeodes(GenerationSettings.LookupBackedBuilder builder) {
/* 415 */     builder.feature(GenerationStep.Feature.LOCAL_MODIFICATIONS, UndergroundPlacedFeatures.AMETHYST_GEODE);
/*     */   }
/*     */   
/*     */   public static void addFarmAnimals(SpawnSettings.Builder builder) {
/* 419 */     builder.spawn(SpawnGroup.CREATURE, 12, new SpawnSettings.SpawnEntry(EntityType.SHEEP, 4, 4));
/* 420 */     builder.spawn(SpawnGroup.CREATURE, 10, new SpawnSettings.SpawnEntry(EntityType.PIG, 4, 4));
/* 421 */     builder.spawn(SpawnGroup.CREATURE, 10, new SpawnSettings.SpawnEntry(EntityType.CHICKEN, 4, 4));
/* 422 */     builder.spawn(SpawnGroup.CREATURE, 8, new SpawnSettings.SpawnEntry(EntityType.COW, 4, 4));
/*     */   }
/*     */   
/*     */   public static void addCaveMobs(SpawnSettings.Builder builder) {
/* 426 */     builder.spawn(SpawnGroup.AMBIENT, 10, new SpawnSettings.SpawnEntry(EntityType.BAT, 8, 8));
/* 427 */     builder.spawn(SpawnGroup.UNDERGROUND_WATER_CREATURE, 10, new SpawnSettings.SpawnEntry(EntityType.GLOW_SQUID, 4, 6));
/*     */   }
/*     */   
/*     */   public static void addBatsAndMonsters(SpawnSettings.Builder builder) {
/* 431 */     addBatsAndMonsters(builder, 100);
/*     */   }
/*     */   
/*     */   public static void addBatsAndMonsters(SpawnSettings.Builder builder, int skeletonWeight) {
/* 435 */     addCaveMobs(builder);
/* 436 */     addMonsters(builder, 95, 5, skeletonWeight, false);
/*     */   }
/*     */   
/*     */   public static void addOceanMobs(SpawnSettings.Builder builder, int squidWeight, int squidMaxGroupSize, int codWeight) {
/* 440 */     builder.spawn(SpawnGroup.WATER_CREATURE, squidWeight, new SpawnSettings.SpawnEntry(EntityType.SQUID, 1, squidMaxGroupSize));
/* 441 */     builder.spawn(SpawnGroup.WATER_AMBIENT, codWeight, new SpawnSettings.SpawnEntry(EntityType.COD, 3, 6));
/* 442 */     addBatsAndMonsters(builder);
/* 443 */     builder.spawn(SpawnGroup.MONSTER, 5, new SpawnSettings.SpawnEntry(EntityType.DROWNED, 1, 1));
/*     */   }
/*     */   
/*     */   public static void addWarmOceanMobs(SpawnSettings.Builder builder, int squidWeight, int squidMinGroupSize) {
/* 447 */     builder.spawn(SpawnGroup.WATER_CREATURE, squidWeight, new SpawnSettings.SpawnEntry(EntityType.SQUID, squidMinGroupSize, 4));
/* 448 */     builder.spawn(SpawnGroup.WATER_AMBIENT, 25, new SpawnSettings.SpawnEntry(EntityType.TROPICAL_FISH, 8, 8));
/* 449 */     builder.spawn(SpawnGroup.WATER_CREATURE, 2, new SpawnSettings.SpawnEntry(EntityType.DOLPHIN, 1, 2));
/* 450 */     builder.spawn(SpawnGroup.MONSTER, 5, new SpawnSettings.SpawnEntry(EntityType.DROWNED, 1, 1));
/* 451 */     addBatsAndMonsters(builder);
/*     */   }
/*     */   
/*     */   public static void addPlainsMobs(SpawnSettings.Builder builder) {
/* 455 */     addFarmAnimals(builder);
/* 456 */     builder.spawn(SpawnGroup.CREATURE, 5, new SpawnSettings.SpawnEntry(EntityType.HORSE, 2, 6));
/* 457 */     builder.spawn(SpawnGroup.CREATURE, 1, new SpawnSettings.SpawnEntry(EntityType.DONKEY, 1, 3));
/* 458 */     addBatsAndMonsters(builder);
/*     */   }
/*     */   
/*     */   public static void addSnowyMobs(SpawnSettings.Builder builder) {
/* 462 */     builder.spawn(SpawnGroup.CREATURE, 10, new SpawnSettings.SpawnEntry(EntityType.RABBIT, 2, 3));
/* 463 */     builder.spawn(SpawnGroup.CREATURE, 1, new SpawnSettings.SpawnEntry(EntityType.POLAR_BEAR, 1, 2));
/* 464 */     addCaveMobs(builder);
/* 465 */     addMonsters(builder, 95, 5, 20, false);
/* 466 */     builder.spawn(SpawnGroup.MONSTER, 80, new SpawnSettings.SpawnEntry(EntityType.STRAY, 4, 4));
/*     */   }
/*     */   
/*     */   public static void addDesertMobs(SpawnSettings.Builder builder) {
/* 470 */     builder.spawn(SpawnGroup.CREATURE, 12, new SpawnSettings.SpawnEntry(EntityType.RABBIT, 2, 3));
/* 471 */     builder.spawn(SpawnGroup.CREATURE, 1, new SpawnSettings.SpawnEntry(EntityType.CAMEL, 1, 1));
/* 472 */     addCaveMobs(builder);
/* 473 */     addMonsters(builder, 19, 1, 100, false);
/* 474 */     builder.spawn(SpawnGroup.MONSTER, 80, new SpawnSettings.SpawnEntry(EntityType.HUSK, 4, 4));
/*     */   }
/*     */   
/*     */   public static void addDripstoneCaveMobs(SpawnSettings.Builder builder) {
/* 478 */     addCaveMobs(builder);
/* 479 */     int i = 95;
/* 480 */     addMonsters(builder, 95, 5, 100, false);
/* 481 */     builder.spawn(SpawnGroup.MONSTER, 95, new SpawnSettings.SpawnEntry(EntityType.DROWNED, 4, 4));
/*     */   }
/*     */   
/*     */   public static void addMonsters(SpawnSettings.Builder builder, int zombieWeight, int zombieVillagerWeight, int skeletonWeight, boolean drowned) {
/* 485 */     builder.spawn(SpawnGroup.MONSTER, 100, new SpawnSettings.SpawnEntry(EntityType.SPIDER, 4, 4));
/* 486 */     builder.spawn(SpawnGroup.MONSTER, zombieWeight, new SpawnSettings.SpawnEntry(drowned ? EntityType.DROWNED : EntityType.ZOMBIE, 4, 4));
/* 487 */     builder.spawn(SpawnGroup.MONSTER, zombieVillagerWeight, new SpawnSettings.SpawnEntry(EntityType.ZOMBIE_VILLAGER, 1, 1));
/* 488 */     builder.spawn(SpawnGroup.MONSTER, skeletonWeight, new SpawnSettings.SpawnEntry(EntityType.SKELETON, 4, 4));
/* 489 */     builder.spawn(SpawnGroup.MONSTER, 100, new SpawnSettings.SpawnEntry(EntityType.CREEPER, 4, 4));
/* 490 */     builder.spawn(SpawnGroup.MONSTER, 100, new SpawnSettings.SpawnEntry(EntityType.SLIME, 4, 4));
/* 491 */     builder.spawn(SpawnGroup.MONSTER, 10, new SpawnSettings.SpawnEntry(EntityType.ENDERMAN, 1, 4));
/* 492 */     builder.spawn(SpawnGroup.MONSTER, 5, new SpawnSettings.SpawnEntry(EntityType.WITCH, 1, 1));
/*     */   }
/*     */   
/*     */   public static void addMushroomMobs(SpawnSettings.Builder builder) {
/* 496 */     builder.spawn(SpawnGroup.CREATURE, 8, new SpawnSettings.SpawnEntry(EntityType.MOOSHROOM, 4, 8));
/* 497 */     addCaveMobs(builder);
/*     */   }
/*     */   
/*     */   public static void addJungleMobs(SpawnSettings.Builder builder) {
/* 501 */     addFarmAnimals(builder);
/* 502 */     builder.spawn(SpawnGroup.CREATURE, 10, new SpawnSettings.SpawnEntry(EntityType.CHICKEN, 4, 4));
/* 503 */     addBatsAndMonsters(builder);
/*     */   }
/*     */   
/*     */   public static void addEndMobs(SpawnSettings.Builder builder) {
/* 507 */     builder.spawn(SpawnGroup.MONSTER, 10, new SpawnSettings.SpawnEntry(EntityType.ENDERMAN, 4, 4));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\DefaultBiomeFeatures.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */