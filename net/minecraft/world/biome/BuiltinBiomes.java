/*    */ package net.minecraft.world.biome;
/*    */ 
/*    */ import net.minecraft.registry.Registerable;
/*    */ import net.minecraft.registry.RegistryEntryLookup;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.world.gen.carver.ConfiguredCarver;
/*    */ import net.minecraft.world.gen.feature.PlacedFeature;
/*    */ 
/*    */ public abstract class BuiltinBiomes {
/*    */   public static void bootstrap(Registerable<Biome> biomeRegisterable) {
/* 11 */     RegistryEntryLookup<PlacedFeature> registryEntryLookup = biomeRegisterable.getRegistryLookup(RegistryKeys.PLACED_FEATURE);
/* 12 */     RegistryEntryLookup<ConfiguredCarver<?>> registryEntryLookup2 = biomeRegisterable.getRegistryLookup(RegistryKeys.CONFIGURED_CARVER);
/* 13 */     biomeRegisterable.register(BiomeKeys.THE_VOID, OverworldBiomeCreator.createTheVoid(registryEntryLookup, registryEntryLookup2));
/* 14 */     biomeRegisterable.register(BiomeKeys.PLAINS, OverworldBiomeCreator.createPlains(registryEntryLookup, registryEntryLookup2, false, false, false));
/* 15 */     biomeRegisterable.register(BiomeKeys.SUNFLOWER_PLAINS, OverworldBiomeCreator.createPlains(registryEntryLookup, registryEntryLookup2, true, false, false));
/* 16 */     biomeRegisterable.register(BiomeKeys.SNOWY_PLAINS, OverworldBiomeCreator.createPlains(registryEntryLookup, registryEntryLookup2, false, true, false));
/* 17 */     biomeRegisterable.register(BiomeKeys.ICE_SPIKES, OverworldBiomeCreator.createPlains(registryEntryLookup, registryEntryLookup2, false, true, true));
/* 18 */     biomeRegisterable.register(BiomeKeys.DESERT, OverworldBiomeCreator.createDesert(registryEntryLookup, registryEntryLookup2));
/* 19 */     biomeRegisterable.register(BiomeKeys.SWAMP, OverworldBiomeCreator.createSwamp(registryEntryLookup, registryEntryLookup2));
/* 20 */     biomeRegisterable.register(BiomeKeys.MANGROVE_SWAMP, OverworldBiomeCreator.createMangroveSwamp(registryEntryLookup, registryEntryLookup2));
/* 21 */     biomeRegisterable.register(BiomeKeys.FOREST, OverworldBiomeCreator.createNormalForest(registryEntryLookup, registryEntryLookup2, false, false, false));
/* 22 */     biomeRegisterable.register(BiomeKeys.FLOWER_FOREST, OverworldBiomeCreator.createNormalForest(registryEntryLookup, registryEntryLookup2, false, false, true));
/* 23 */     biomeRegisterable.register(BiomeKeys.BIRCH_FOREST, OverworldBiomeCreator.createNormalForest(registryEntryLookup, registryEntryLookup2, true, false, false));
/* 24 */     biomeRegisterable.register(BiomeKeys.DARK_FOREST, OverworldBiomeCreator.createDenseForest(registryEntryLookup, registryEntryLookup2, false));
/* 25 */     biomeRegisterable.register(BiomeKeys.PALE_GARDEN, OverworldBiomeCreator.createDenseForest(registryEntryLookup, registryEntryLookup2, true));
/* 26 */     biomeRegisterable.register(BiomeKeys.OLD_GROWTH_BIRCH_FOREST, OverworldBiomeCreator.createNormalForest(registryEntryLookup, registryEntryLookup2, true, true, false));
/*    */ 
/*    */     
/* 29 */     biomeRegisterable.register(BiomeKeys.OLD_GROWTH_PINE_TAIGA, OverworldBiomeCreator.createOldGrowthTaiga(registryEntryLookup, registryEntryLookup2, false));
/* 30 */     biomeRegisterable.register(BiomeKeys.OLD_GROWTH_SPRUCE_TAIGA, OverworldBiomeCreator.createOldGrowthTaiga(registryEntryLookup, registryEntryLookup2, true));
/* 31 */     biomeRegisterable.register(BiomeKeys.TAIGA, OverworldBiomeCreator.createTaiga(registryEntryLookup, registryEntryLookup2, false));
/* 32 */     biomeRegisterable.register(BiomeKeys.SNOWY_TAIGA, OverworldBiomeCreator.createTaiga(registryEntryLookup, registryEntryLookup2, true));
/* 33 */     biomeRegisterable.register(BiomeKeys.SAVANNA, OverworldBiomeCreator.createSavanna(registryEntryLookup, registryEntryLookup2, false, false));
/* 34 */     biomeRegisterable.register(BiomeKeys.SAVANNA_PLATEAU, OverworldBiomeCreator.createSavanna(registryEntryLookup, registryEntryLookup2, false, true));
/* 35 */     biomeRegisterable.register(BiomeKeys.WINDSWEPT_HILLS, OverworldBiomeCreator.createWindsweptHills(registryEntryLookup, registryEntryLookup2, false));
/* 36 */     biomeRegisterable.register(BiomeKeys.WINDSWEPT_GRAVELLY_HILLS, OverworldBiomeCreator.createWindsweptHills(registryEntryLookup, registryEntryLookup2, false));
/* 37 */     biomeRegisterable.register(BiomeKeys.WINDSWEPT_FOREST, OverworldBiomeCreator.createWindsweptHills(registryEntryLookup, registryEntryLookup2, true));
/* 38 */     biomeRegisterable.register(BiomeKeys.WINDSWEPT_SAVANNA, OverworldBiomeCreator.createSavanna(registryEntryLookup, registryEntryLookup2, true, false));
/* 39 */     biomeRegisterable.register(BiomeKeys.JUNGLE, OverworldBiomeCreator.createJungle(registryEntryLookup, registryEntryLookup2));
/* 40 */     biomeRegisterable.register(BiomeKeys.SPARSE_JUNGLE, OverworldBiomeCreator.createSparseJungle(registryEntryLookup, registryEntryLookup2));
/* 41 */     biomeRegisterable.register(BiomeKeys.BAMBOO_JUNGLE, OverworldBiomeCreator.createNormalBambooJungle(registryEntryLookup, registryEntryLookup2));
/* 42 */     biomeRegisterable.register(BiomeKeys.BADLANDS, OverworldBiomeCreator.createBadlands(registryEntryLookup, registryEntryLookup2, false));
/* 43 */     biomeRegisterable.register(BiomeKeys.ERODED_BADLANDS, OverworldBiomeCreator.createBadlands(registryEntryLookup, registryEntryLookup2, false));
/* 44 */     biomeRegisterable.register(BiomeKeys.WOODED_BADLANDS, OverworldBiomeCreator.createBadlands(registryEntryLookup, registryEntryLookup2, true));
/* 45 */     biomeRegisterable.register(BiomeKeys.MEADOW, OverworldBiomeCreator.createMeadow(registryEntryLookup, registryEntryLookup2, false));
/* 46 */     biomeRegisterable.register(BiomeKeys.CHERRY_GROVE, OverworldBiomeCreator.createMeadow(registryEntryLookup, registryEntryLookup2, true));
/* 47 */     biomeRegisterable.register(BiomeKeys.GROVE, OverworldBiomeCreator.createGrove(registryEntryLookup, registryEntryLookup2));
/* 48 */     biomeRegisterable.register(BiomeKeys.SNOWY_SLOPES, OverworldBiomeCreator.createSnowySlopes(registryEntryLookup, registryEntryLookup2));
/* 49 */     biomeRegisterable.register(BiomeKeys.FROZEN_PEAKS, OverworldBiomeCreator.createFrozenPeaks(registryEntryLookup, registryEntryLookup2));
/* 50 */     biomeRegisterable.register(BiomeKeys.JAGGED_PEAKS, OverworldBiomeCreator.createJaggedPeaks(registryEntryLookup, registryEntryLookup2));
/* 51 */     biomeRegisterable.register(BiomeKeys.STONY_PEAKS, OverworldBiomeCreator.createStonyPeaks(registryEntryLookup, registryEntryLookup2));
/* 52 */     biomeRegisterable.register(BiomeKeys.RIVER, OverworldBiomeCreator.createRiver(registryEntryLookup, registryEntryLookup2, false));
/* 53 */     biomeRegisterable.register(BiomeKeys.FROZEN_RIVER, OverworldBiomeCreator.createRiver(registryEntryLookup, registryEntryLookup2, true));
/* 54 */     biomeRegisterable.register(BiomeKeys.BEACH, OverworldBiomeCreator.createBeach(registryEntryLookup, registryEntryLookup2, false, false));
/* 55 */     biomeRegisterable.register(BiomeKeys.SNOWY_BEACH, OverworldBiomeCreator.createBeach(registryEntryLookup, registryEntryLookup2, true, false));
/* 56 */     biomeRegisterable.register(BiomeKeys.STONY_SHORE, OverworldBiomeCreator.createBeach(registryEntryLookup, registryEntryLookup2, false, true));
/* 57 */     biomeRegisterable.register(BiomeKeys.WARM_OCEAN, OverworldBiomeCreator.createWarmOcean(registryEntryLookup, registryEntryLookup2));
/* 58 */     biomeRegisterable.register(BiomeKeys.LUKEWARM_OCEAN, OverworldBiomeCreator.createLukewarmOcean(registryEntryLookup, registryEntryLookup2, false));
/* 59 */     biomeRegisterable.register(BiomeKeys.DEEP_LUKEWARM_OCEAN, OverworldBiomeCreator.createLukewarmOcean(registryEntryLookup, registryEntryLookup2, true));
/* 60 */     biomeRegisterable.register(BiomeKeys.OCEAN, OverworldBiomeCreator.createNormalOcean(registryEntryLookup, registryEntryLookup2, false));
/* 61 */     biomeRegisterable.register(BiomeKeys.DEEP_OCEAN, OverworldBiomeCreator.createNormalOcean(registryEntryLookup, registryEntryLookup2, true));
/* 62 */     biomeRegisterable.register(BiomeKeys.COLD_OCEAN, OverworldBiomeCreator.createColdOcean(registryEntryLookup, registryEntryLookup2, false));
/* 63 */     biomeRegisterable.register(BiomeKeys.DEEP_COLD_OCEAN, OverworldBiomeCreator.createColdOcean(registryEntryLookup, registryEntryLookup2, true));
/* 64 */     biomeRegisterable.register(BiomeKeys.FROZEN_OCEAN, OverworldBiomeCreator.createFrozenOcean(registryEntryLookup, registryEntryLookup2, false));
/* 65 */     biomeRegisterable.register(BiomeKeys.DEEP_FROZEN_OCEAN, OverworldBiomeCreator.createFrozenOcean(registryEntryLookup, registryEntryLookup2, true));
/* 66 */     biomeRegisterable.register(BiomeKeys.MUSHROOM_FIELDS, OverworldBiomeCreator.createMushroomFields(registryEntryLookup, registryEntryLookup2));
/* 67 */     biomeRegisterable.register(BiomeKeys.DRIPSTONE_CAVES, OverworldBiomeCreator.createDripstoneCaves(registryEntryLookup, registryEntryLookup2));
/* 68 */     biomeRegisterable.register(BiomeKeys.LUSH_CAVES, OverworldBiomeCreator.createLushCaves(registryEntryLookup, registryEntryLookup2));
/* 69 */     biomeRegisterable.register(BiomeKeys.DEEP_DARK, OverworldBiomeCreator.createDeepDark(registryEntryLookup, registryEntryLookup2));
/* 70 */     biomeRegisterable.register(BiomeKeys.NETHER_WASTES, TheNetherBiomeCreator.createNetherWastes(registryEntryLookup, registryEntryLookup2));
/* 71 */     biomeRegisterable.register(BiomeKeys.WARPED_FOREST, TheNetherBiomeCreator.createWarpedForest(registryEntryLookup, registryEntryLookup2));
/* 72 */     biomeRegisterable.register(BiomeKeys.CRIMSON_FOREST, TheNetherBiomeCreator.createCrimsonForest(registryEntryLookup, registryEntryLookup2));
/* 73 */     biomeRegisterable.register(BiomeKeys.SOUL_SAND_VALLEY, TheNetherBiomeCreator.createSoulSandValley(registryEntryLookup, registryEntryLookup2));
/* 74 */     biomeRegisterable.register(BiomeKeys.BASALT_DELTAS, TheNetherBiomeCreator.createBasaltDeltas(registryEntryLookup, registryEntryLookup2));
/* 75 */     biomeRegisterable.register(BiomeKeys.THE_END, TheEndBiomeCreator.createTheEnd(registryEntryLookup, registryEntryLookup2));
/* 76 */     biomeRegisterable.register(BiomeKeys.END_HIGHLANDS, TheEndBiomeCreator.createEndHighlands(registryEntryLookup, registryEntryLookup2));
/* 77 */     biomeRegisterable.register(BiomeKeys.END_MIDLANDS, TheEndBiomeCreator.createEndMidlands(registryEntryLookup, registryEntryLookup2));
/* 78 */     biomeRegisterable.register(BiomeKeys.SMALL_END_ISLANDS, TheEndBiomeCreator.createSmallEndIslands(registryEntryLookup, registryEntryLookup2));
/* 79 */     biomeRegisterable.register(BiomeKeys.END_BARRENS, TheEndBiomeCreator.createEndBarrens(registryEntryLookup, registryEntryLookup2));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\BuiltinBiomes.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */