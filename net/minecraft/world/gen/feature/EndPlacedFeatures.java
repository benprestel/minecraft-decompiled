/*    */ package net.minecraft.world.gen.feature;
/*    */ 
/*    */ import net.minecraft.registry.Registerable;
/*    */ import net.minecraft.registry.RegistryEntryLookup;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*    */ import net.minecraft.world.gen.YOffset;
/*    */ import net.minecraft.world.gen.placementmodifier.BiomePlacementModifier;
/*    */ import net.minecraft.world.gen.placementmodifier.CountPlacementModifier;
/*    */ import net.minecraft.world.gen.placementmodifier.FixedPlacementModifier;
/*    */ import net.minecraft.world.gen.placementmodifier.HeightRangePlacementModifier;
/*    */ import net.minecraft.world.gen.placementmodifier.PlacementModifier;
/*    */ import net.minecraft.world.gen.placementmodifier.RandomOffsetPlacementModifier;
/*    */ import net.minecraft.world.gen.placementmodifier.RarityFilterPlacementModifier;
/*    */ import net.minecraft.world.gen.placementmodifier.SquarePlacementModifier;
/*    */ 
/*    */ public class EndPlacedFeatures {
/*    */   public static final RegistryKey<PlacedFeature> END_PLATFORM = PlacedFeatures.of("end_platform");
/*    */   public static final RegistryKey<PlacedFeature> END_SPIKE = PlacedFeatures.of("end_spike");
/*    */   
/*    */   public static void bootstrap(Registerable<PlacedFeature> featureRegisterable) {
/* 27 */     RegistryEntryLookup<ConfiguredFeature<?, ?>> registryEntryLookup = featureRegisterable.getRegistryLookup(RegistryKeys.CONFIGURED_FEATURE);
/* 28 */     RegistryEntry.Reference reference1 = registryEntryLookup.getOrThrow(EndConfiguredFeatures.END_PLATFORM);
/* 29 */     RegistryEntry.Reference reference2 = registryEntryLookup.getOrThrow(EndConfiguredFeatures.END_SPIKE);
/* 30 */     RegistryEntry.Reference reference3 = registryEntryLookup.getOrThrow(EndConfiguredFeatures.END_GATEWAY_RETURN);
/* 31 */     RegistryEntry.Reference reference4 = registryEntryLookup.getOrThrow(EndConfiguredFeatures.CHORUS_PLANT);
/* 32 */     RegistryEntry.Reference reference5 = registryEntryLookup.getOrThrow(EndConfiguredFeatures.END_ISLAND);
/* 33 */     PlacedFeatures.register(featureRegisterable, END_PLATFORM, (RegistryEntry<ConfiguredFeature<?, ?>>)reference1, new PlacementModifier[] {
/* 34 */           (PlacementModifier)FixedPlacementModifier.of(new BlockPos[] { ServerWorld.END_SPAWN_POS.down() }), (PlacementModifier)BiomePlacementModifier.of()
/*    */         });
/* 36 */     PlacedFeatures.register(featureRegisterable, END_SPIKE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference2, new PlacementModifier[] { (PlacementModifier)BiomePlacementModifier.of() });
/* 37 */     PlacedFeatures.register(featureRegisterable, END_GATEWAY_RETURN, (RegistryEntry<ConfiguredFeature<?, ?>>)reference3, new PlacementModifier[] {
/*    */ 
/*    */ 
/*    */           
/* 41 */           (PlacementModifier)RarityFilterPlacementModifier.of(700), 
/* 42 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*    */           
/* 44 */           (PlacementModifier)RandomOffsetPlacementModifier.vertically((IntProvider)UniformIntProvider.create(3, 9)), 
/* 45 */           (PlacementModifier)BiomePlacementModifier.of()
/*    */         });
/* 47 */     PlacedFeatures.register(featureRegisterable, CHORUS_PLANT, (RegistryEntry<ConfiguredFeature<?, ?>>)reference4, new PlacementModifier[] {
/*    */ 
/*    */ 
/*    */           
/* 51 */           (PlacementModifier)CountPlacementModifier.of((IntProvider)UniformIntProvider.create(0, 4)), 
/* 52 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*    */           
/* 54 */           (PlacementModifier)BiomePlacementModifier.of()
/*    */         });
/* 56 */     PlacedFeatures.register(featureRegisterable, END_ISLAND_DECORATED, (RegistryEntry<ConfiguredFeature<?, ?>>)reference5, new PlacementModifier[] {
/*    */ 
/*    */ 
/*    */           
/* 60 */           (PlacementModifier)RarityFilterPlacementModifier.of(14), 
/* 61 */           PlacedFeatures.createCountExtraModifier(1, 0.25F, 1), 
/* 62 */           (PlacementModifier)SquarePlacementModifier.of(), 
/* 63 */           (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.fixed(55), YOffset.fixed(70)), 
/* 64 */           (PlacementModifier)BiomePlacementModifier.of() });
/*    */   }
/*    */   
/*    */   public static final RegistryKey<PlacedFeature> END_GATEWAY_RETURN = PlacedFeatures.of("end_gateway_return");
/*    */   public static final RegistryKey<PlacedFeature> CHORUS_PLANT = PlacedFeatures.of("chorus_plant");
/*    */   public static final RegistryKey<PlacedFeature> END_ISLAND_DECORATED = PlacedFeatures.of("end_island_decorated");
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\EndPlacedFeatures.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */