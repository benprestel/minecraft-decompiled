/*    */ package net.minecraft.world.gen.feature;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.registry.Registerable;
/*    */ import net.minecraft.registry.RegistryEntryLookup;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.world.gen.placementmodifier.BiomePlacementModifier;
/*    */ import net.minecraft.world.gen.placementmodifier.CountPlacementModifier;
/*    */ import net.minecraft.world.gen.placementmodifier.NoiseBasedCountPlacementModifier;
/*    */ import net.minecraft.world.gen.placementmodifier.PlacementModifier;
/*    */ import net.minecraft.world.gen.placementmodifier.RarityFilterPlacementModifier;
/*    */ import net.minecraft.world.gen.placementmodifier.SquarePlacementModifier;
/*    */ 
/*    */ public class OceanPlacedFeatures {
/*    */   public static final RegistryKey<PlacedFeature> SEAGRASS_WARM = PlacedFeatures.of("seagrass_warm");
/*    */   public static final RegistryKey<PlacedFeature> SEAGRASS_NORMAL = PlacedFeatures.of("seagrass_normal");
/*    */   public static final RegistryKey<PlacedFeature> SEAGRASS_COLD = PlacedFeatures.of("seagrass_cold");
/*    */   public static final RegistryKey<PlacedFeature> SEAGRASS_RIVER = PlacedFeatures.of("seagrass_river");
/*    */   public static final RegistryKey<PlacedFeature> SEAGRASS_SWAMP = PlacedFeatures.of("seagrass_swamp");
/*    */   public static final RegistryKey<PlacedFeature> SEAGRASS_DEEP_WARM = PlacedFeatures.of("seagrass_deep_warm");
/*    */   public static final RegistryKey<PlacedFeature> SEAGRASS_DEEP = PlacedFeatures.of("seagrass_deep");
/*    */   public static final RegistryKey<PlacedFeature> SEAGRASS_DEEP_COLD = PlacedFeatures.of("seagrass_deep_cold");
/*    */   public static final RegistryKey<PlacedFeature> SEA_PICKLE = PlacedFeatures.of("sea_pickle");
/*    */   public static final RegistryKey<PlacedFeature> KELP_COLD = PlacedFeatures.of("kelp_cold");
/*    */   public static final RegistryKey<PlacedFeature> KELP_WARM = PlacedFeatures.of("kelp_warm");
/*    */   public static final RegistryKey<PlacedFeature> WARM_OCEAN_VEGETATION = PlacedFeatures.of("warm_ocean_vegetation");
/*    */   
/*    */   private static List<PlacementModifier> seagrassModifiers(int count) {
/* 31 */     return (List)List.of(SquarePlacementModifier.of(), PlacedFeatures.OCEAN_FLOOR_WG_HEIGHTMAP, CountPlacementModifier.of(count), BiomePlacementModifier.of());
/*    */   }
/*    */   
/*    */   public static void bootstrap(Registerable<PlacedFeature> featureRegisterable) {
/* 35 */     RegistryEntryLookup<ConfiguredFeature<?, ?>> registryEntryLookup = featureRegisterable.getRegistryLookup(RegistryKeys.CONFIGURED_FEATURE);
/* 36 */     RegistryEntry.Reference<ConfiguredFeature<?, ?>> reference = registryEntryLookup.getOrThrow(OceanConfiguredFeatures.SEAGRASS_SHORT);
/* 37 */     RegistryEntry.Reference<ConfiguredFeature<?, ?>> reference2 = registryEntryLookup.getOrThrow(OceanConfiguredFeatures.SEAGRASS_SLIGHTLY_LESS_SHORT);
/* 38 */     RegistryEntry.Reference<ConfiguredFeature<?, ?>> reference3 = registryEntryLookup.getOrThrow(OceanConfiguredFeatures.SEAGRASS_MID);
/* 39 */     RegistryEntry.Reference<ConfiguredFeature<?, ?>> reference4 = registryEntryLookup.getOrThrow(OceanConfiguredFeatures.SEAGRASS_TALL);
/* 40 */     RegistryEntry.Reference<ConfiguredFeature<?, ?>> reference5 = registryEntryLookup.getOrThrow(OceanConfiguredFeatures.SEA_PICKLE);
/* 41 */     RegistryEntry.Reference<ConfiguredFeature<?, ?>> reference6 = registryEntryLookup.getOrThrow(OceanConfiguredFeatures.KELP);
/* 42 */     RegistryEntry.Reference<ConfiguredFeature<?, ?>> reference7 = registryEntryLookup.getOrThrow(OceanConfiguredFeatures.WARM_OCEAN_VEGETATION);
/* 43 */     PlacedFeatures.register(featureRegisterable, SEAGRASS_WARM, (RegistryEntry<ConfiguredFeature<?, ?>>)reference, seagrassModifiers(80));
/* 44 */     PlacedFeatures.register(featureRegisterable, SEAGRASS_NORMAL, (RegistryEntry<ConfiguredFeature<?, ?>>)reference, seagrassModifiers(48));
/* 45 */     PlacedFeatures.register(featureRegisterable, SEAGRASS_COLD, (RegistryEntry<ConfiguredFeature<?, ?>>)reference, seagrassModifiers(32));
/* 46 */     PlacedFeatures.register(featureRegisterable, SEAGRASS_RIVER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference2, seagrassModifiers(48));
/* 47 */     PlacedFeatures.register(featureRegisterable, SEAGRASS_SWAMP, (RegistryEntry<ConfiguredFeature<?, ?>>)reference3, seagrassModifiers(64));
/* 48 */     PlacedFeatures.register(featureRegisterable, SEAGRASS_DEEP_WARM, (RegistryEntry<ConfiguredFeature<?, ?>>)reference4, seagrassModifiers(80));
/* 49 */     PlacedFeatures.register(featureRegisterable, SEAGRASS_DEEP, (RegistryEntry<ConfiguredFeature<?, ?>>)reference4, seagrassModifiers(48));
/* 50 */     PlacedFeatures.register(featureRegisterable, SEAGRASS_DEEP_COLD, (RegistryEntry<ConfiguredFeature<?, ?>>)reference4, seagrassModifiers(40));
/* 51 */     PlacedFeatures.register(featureRegisterable, SEA_PICKLE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference5, new PlacementModifier[] {
/*    */ 
/*    */ 
/*    */           
/* 55 */           (PlacementModifier)RarityFilterPlacementModifier.of(16), 
/* 56 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.OCEAN_FLOOR_WG_HEIGHTMAP, 
/*    */           
/* 58 */           (PlacementModifier)BiomePlacementModifier.of()
/*    */         });
/* 60 */     PlacedFeatures.register(featureRegisterable, KELP_COLD, (RegistryEntry<ConfiguredFeature<?, ?>>)reference6, new PlacementModifier[] {
/*    */ 
/*    */ 
/*    */           
/* 64 */           (PlacementModifier)NoiseBasedCountPlacementModifier.of(120, 80.0D, 0.0D), 
/* 65 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.OCEAN_FLOOR_WG_HEIGHTMAP, 
/*    */           
/* 67 */           (PlacementModifier)BiomePlacementModifier.of()
/*    */         });
/* 69 */     PlacedFeatures.register(featureRegisterable, KELP_WARM, (RegistryEntry<ConfiguredFeature<?, ?>>)reference6, new PlacementModifier[] {
/*    */ 
/*    */ 
/*    */           
/* 73 */           (PlacementModifier)NoiseBasedCountPlacementModifier.of(80, 80.0D, 0.0D), 
/* 74 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.OCEAN_FLOOR_WG_HEIGHTMAP, 
/*    */           
/* 76 */           (PlacementModifier)BiomePlacementModifier.of()
/*    */         });
/* 78 */     PlacedFeatures.register(featureRegisterable, WARM_OCEAN_VEGETATION, (RegistryEntry<ConfiguredFeature<?, ?>>)reference7, new PlacementModifier[] {
/*    */ 
/*    */ 
/*    */           
/* 82 */           (PlacementModifier)NoiseBasedCountPlacementModifier.of(20, 400.0D, 0.0D), 
/* 83 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.OCEAN_FLOOR_WG_HEIGHTMAP, 
/*    */           
/* 85 */           (PlacementModifier)BiomePlacementModifier.of()
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\OceanPlacedFeatures.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */