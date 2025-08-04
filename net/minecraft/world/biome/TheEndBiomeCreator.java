/*    */ package net.minecraft.world.biome;
/*    */ 
/*    */ import net.minecraft.registry.RegistryEntryLookup;
/*    */ import net.minecraft.sound.BiomeMoodSound;
/*    */ import net.minecraft.world.gen.GenerationStep;
/*    */ import net.minecraft.world.gen.carver.ConfiguredCarver;
/*    */ import net.minecraft.world.gen.feature.DefaultBiomeFeatures;
/*    */ import net.minecraft.world.gen.feature.EndPlacedFeatures;
/*    */ import net.minecraft.world.gen.feature.PlacedFeature;
/*    */ 
/*    */ public class TheEndBiomeCreator {
/*    */   private static Biome createEndBiome(GenerationSettings.LookupBackedBuilder builder) {
/* 13 */     SpawnSettings.Builder builder2 = new SpawnSettings.Builder();
/* 14 */     DefaultBiomeFeatures.addEndMobs(builder2);
/* 15 */     return (new Biome.Builder())
/* 16 */       .precipitation(false)
/* 17 */       .temperature(0.5F)
/* 18 */       .downfall(0.5F)
/* 19 */       .effects((new BiomeEffects.Builder()).waterColor(4159204).waterFogColor(329011).fogColor(10518688).skyColor(0).moodSound(BiomeMoodSound.CAVE).build())
/* 20 */       .spawnSettings(builder2.build())
/* 21 */       .generationSettings(builder.build())
/* 22 */       .build();
/*    */   }
/*    */   
/*    */   public static Biome createEndBarrens(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) {
/* 26 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup);
/* 27 */     return createEndBiome(lookupBackedBuilder);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static Biome createTheEnd(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) {
/* 33 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = (new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup)).feature(GenerationStep.Feature.SURFACE_STRUCTURES, EndPlacedFeatures.END_SPIKE).feature(GenerationStep.Feature.TOP_LAYER_MODIFICATION, EndPlacedFeatures.END_PLATFORM);
/* 34 */     return createEndBiome(lookupBackedBuilder);
/*    */   }
/*    */   
/*    */   public static Biome createEndMidlands(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) {
/* 38 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup);
/* 39 */     return createEndBiome(lookupBackedBuilder);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static Biome createEndHighlands(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) {
/* 45 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = (new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup)).feature(GenerationStep.Feature.SURFACE_STRUCTURES, EndPlacedFeatures.END_GATEWAY_RETURN).feature(GenerationStep.Feature.VEGETAL_DECORATION, EndPlacedFeatures.CHORUS_PLANT);
/* 46 */     return createEndBiome(lookupBackedBuilder);
/*    */   }
/*    */ 
/*    */   
/*    */   public static Biome createSmallEndIslands(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) {
/* 51 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = (new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup)).feature(GenerationStep.Feature.RAW_GENERATION, EndPlacedFeatures.END_ISLAND_DECORATED);
/* 52 */     return createEndBiome(lookupBackedBuilder);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\TheEndBiomeCreator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */