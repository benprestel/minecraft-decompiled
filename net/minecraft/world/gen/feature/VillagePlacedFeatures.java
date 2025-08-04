/*    */ package net.minecraft.world.gen.feature;
/*    */ 
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.registry.Registerable;
/*    */ import net.minecraft.registry.RegistryEntryLookup;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.world.gen.placementmodifier.PlacementModifier;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class VillagePlacedFeatures
/*    */ {
/*    */   public static final RegistryKey<PlacedFeature> PILE_HAY = PlacedFeatures.of("pile_hay");
/*    */   public static final RegistryKey<PlacedFeature> PILE_MELON = PlacedFeatures.of("pile_melon");
/*    */   public static final RegistryKey<PlacedFeature> PILE_SNOW = PlacedFeatures.of("pile_snow");
/*    */   public static final RegistryKey<PlacedFeature> PILE_ICE = PlacedFeatures.of("pile_ice");
/*    */   public static final RegistryKey<PlacedFeature> PILE_PUMPKIN = PlacedFeatures.of("pile_pumpkin");
/*    */   public static final RegistryKey<PlacedFeature> OAK = PlacedFeatures.of("oak");
/*    */   
/*    */   public static void bootstrap(Registerable<PlacedFeature> featureRegisterable) {
/* 26 */     RegistryEntryLookup<ConfiguredFeature<?, ?>> registryEntryLookup = featureRegisterable.getRegistryLookup(RegistryKeys.CONFIGURED_FEATURE);
/* 27 */     RegistryEntry.Reference reference1 = registryEntryLookup.getOrThrow(PileConfiguredFeatures.PILE_HAY);
/* 28 */     RegistryEntry.Reference reference2 = registryEntryLookup.getOrThrow(PileConfiguredFeatures.PILE_MELON);
/* 29 */     RegistryEntry.Reference reference3 = registryEntryLookup.getOrThrow(PileConfiguredFeatures.PILE_SNOW);
/* 30 */     RegistryEntry.Reference reference4 = registryEntryLookup.getOrThrow(PileConfiguredFeatures.PILE_ICE);
/* 31 */     RegistryEntry.Reference reference5 = registryEntryLookup.getOrThrow(PileConfiguredFeatures.PILE_PUMPKIN);
/* 32 */     RegistryEntry.Reference reference6 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.OAK);
/* 33 */     RegistryEntry.Reference reference7 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.ACACIA);
/* 34 */     RegistryEntry.Reference reference8 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.SPRUCE);
/* 35 */     RegistryEntry.Reference reference9 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.PINE);
/* 36 */     RegistryEntry.Reference reference10 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.PATCH_CACTUS);
/* 37 */     RegistryEntry.Reference reference11 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.FLOWER_PLAIN);
/* 38 */     RegistryEntry.Reference reference12 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.PATCH_TAIGA_GRASS);
/* 39 */     RegistryEntry.Reference reference13 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.PATCH_BERRY_BUSH);
/* 40 */     PlacedFeatures.register(featureRegisterable, PILE_HAY, (RegistryEntry<ConfiguredFeature<?, ?>>)reference1, new PlacementModifier[0]);
/* 41 */     PlacedFeatures.register(featureRegisterable, PILE_MELON, (RegistryEntry<ConfiguredFeature<?, ?>>)reference2, new PlacementModifier[0]);
/* 42 */     PlacedFeatures.register(featureRegisterable, PILE_SNOW, (RegistryEntry<ConfiguredFeature<?, ?>>)reference3, new PlacementModifier[0]);
/* 43 */     PlacedFeatures.register(featureRegisterable, PILE_ICE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference4, new PlacementModifier[0]);
/* 44 */     PlacedFeatures.register(featureRegisterable, PILE_PUMPKIN, (RegistryEntry<ConfiguredFeature<?, ?>>)reference5, new PlacementModifier[0]);
/* 45 */     PlacedFeatures.register(featureRegisterable, OAK, (RegistryEntry<ConfiguredFeature<?, ?>>)reference6, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.OAK_SAPLING) });
/* 46 */     PlacedFeatures.register(featureRegisterable, ACACIA, (RegistryEntry<ConfiguredFeature<?, ?>>)reference7, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.ACACIA_SAPLING) });
/* 47 */     PlacedFeatures.register(featureRegisterable, SPRUCE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference8, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING) });
/* 48 */     PlacedFeatures.register(featureRegisterable, PINE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference9, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING) });
/* 49 */     PlacedFeatures.register(featureRegisterable, PATCH_CACTUS, (RegistryEntry<ConfiguredFeature<?, ?>>)reference10, new PlacementModifier[0]);
/* 50 */     PlacedFeatures.register(featureRegisterable, FLOWER_PLAIN, (RegistryEntry<ConfiguredFeature<?, ?>>)reference11, new PlacementModifier[0]);
/* 51 */     PlacedFeatures.register(featureRegisterable, PATCH_TAIGA_GRASS, (RegistryEntry<ConfiguredFeature<?, ?>>)reference12, new PlacementModifier[0]);
/* 52 */     PlacedFeatures.register(featureRegisterable, PATCH_BERRY_BUSH, (RegistryEntry<ConfiguredFeature<?, ?>>)reference13, new PlacementModifier[0]);
/*    */   }
/*    */   
/*    */   public static final RegistryKey<PlacedFeature> ACACIA = PlacedFeatures.of("acacia");
/*    */   public static final RegistryKey<PlacedFeature> SPRUCE = PlacedFeatures.of("spruce");
/*    */   public static final RegistryKey<PlacedFeature> PINE = PlacedFeatures.of("pine");
/*    */   public static final RegistryKey<PlacedFeature> PATCH_CACTUS = PlacedFeatures.of("patch_cactus");
/*    */   public static final RegistryKey<PlacedFeature> FLOWER_PLAIN = PlacedFeatures.of("flower_plain");
/*    */   public static final RegistryKey<PlacedFeature> PATCH_TAIGA_GRASS = PlacedFeatures.of("patch_taiga_grass");
/*    */   public static final RegistryKey<PlacedFeature> PATCH_BERRY_BUSH = PlacedFeatures.of("patch_berry_bush");
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\VillagePlacedFeatures.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */