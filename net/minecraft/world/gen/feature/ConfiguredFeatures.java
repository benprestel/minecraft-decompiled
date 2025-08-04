/*    */ package net.minecraft.world.gen.feature;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.registry.Registerable;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.gen.blockpredicate.BlockPredicate;
/*    */ 
/*    */ public class ConfiguredFeatures {
/*    */   public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> featureRegisterable) {
/* 15 */     OceanConfiguredFeatures.bootstrap(featureRegisterable);
/* 16 */     UndergroundConfiguredFeatures.bootstrap(featureRegisterable);
/* 17 */     EndConfiguredFeatures.bootstrap(featureRegisterable);
/* 18 */     MiscConfiguredFeatures.bootstrap(featureRegisterable);
/* 19 */     NetherConfiguredFeatures.bootstrap(featureRegisterable);
/* 20 */     OreConfiguredFeatures.bootstrap(featureRegisterable);
/* 21 */     PileConfiguredFeatures.bootstrap(featureRegisterable);
/* 22 */     TreeConfiguredFeatures.bootstrap(featureRegisterable);
/* 23 */     VegetationConfiguredFeatures.bootstrap(featureRegisterable);
/*    */   }
/*    */   
/*    */   private static BlockPredicate createBlockPredicate(List<Block> validGround) {
/*    */     BlockPredicate blockPredicate;
/* 28 */     if (!validGround.isEmpty()) {
/* 29 */       blockPredicate = BlockPredicate.bothOf(BlockPredicate.IS_AIR, BlockPredicate.matchingBlocks(Direction.DOWN.getVector(), validGround));
/*    */     } else {
/* 31 */       blockPredicate = BlockPredicate.IS_AIR;
/*    */     } 
/*    */     
/* 34 */     return blockPredicate;
/*    */   }
/*    */   
/*    */   public static RandomPatchFeatureConfig createRandomPatchFeatureConfig(int tries, RegistryEntry<PlacedFeature> feature) {
/* 38 */     return new RandomPatchFeatureConfig(tries, 7, 3, feature);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static <FC extends FeatureConfig, F extends Feature<FC>> RandomPatchFeatureConfig createRandomPatchFeatureConfig(F feature, FC config, List<Block> predicateBlocks, int tries) {
/* 44 */     return createRandomPatchFeatureConfig(tries, PlacedFeatures.createEntry(feature, config, createBlockPredicate(predicateBlocks)));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static <FC extends FeatureConfig, F extends Feature<FC>> RandomPatchFeatureConfig createRandomPatchFeatureConfig(F feature, FC config, List<Block> predicateBlocks) {
/* 50 */     return createRandomPatchFeatureConfig(feature, config, predicateBlocks, 96);
/*    */   }
/*    */   
/*    */   public static <FC extends FeatureConfig, F extends Feature<FC>> RandomPatchFeatureConfig createRandomPatchFeatureConfig(F feature, FC config) {
/* 54 */     return createRandomPatchFeatureConfig(feature, config, List.of(), 96);
/*    */   }
/*    */   
/*    */   public static RegistryKey<ConfiguredFeature<?, ?>> of(String id) {
/* 58 */     return RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.ofVanilla(id));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static void register(Registerable<ConfiguredFeature<?, ?>> registerable, RegistryKey<ConfiguredFeature<?, ?>> key, Feature<DefaultFeatureConfig> feature) {
/* 64 */     register(registerable, key, feature, FeatureConfig.DEFAULT);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static <FC extends FeatureConfig, F extends Feature<FC>> void register(Registerable<ConfiguredFeature<?, ?>> registerable, RegistryKey<ConfiguredFeature<?, ?>> key, F feature, FC config) {
/* 70 */     registerable.register(key, new ConfiguredFeature<>(feature, config));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\ConfiguredFeatures.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */