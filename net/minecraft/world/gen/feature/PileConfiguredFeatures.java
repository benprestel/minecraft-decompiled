/*    */ package net.minecraft.world.gen.feature;
/*    */ 
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.registry.Registerable;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.util.collection.Pool;
/*    */ import net.minecraft.world.gen.stateprovider.BlockStateProvider;
/*    */ import net.minecraft.world.gen.stateprovider.PillarBlockStateProvider;
/*    */ import net.minecraft.world.gen.stateprovider.WeightedBlockStateProvider;
/*    */ 
/*    */ public class PileConfiguredFeatures
/*    */ {
/*    */   public static final RegistryKey<ConfiguredFeature<?, ?>> PILE_HAY = ConfiguredFeatures.of("pile_hay");
/*    */   public static final RegistryKey<ConfiguredFeature<?, ?>> PILE_MELON = ConfiguredFeatures.of("pile_melon");
/*    */   public static final RegistryKey<ConfiguredFeature<?, ?>> PILE_SNOW = ConfiguredFeatures.of("pile_snow");
/*    */   public static final RegistryKey<ConfiguredFeature<?, ?>> PILE_ICE = ConfiguredFeatures.of("pile_ice");
/*    */   public static final RegistryKey<ConfiguredFeature<?, ?>> PILE_PUMPKIN = ConfiguredFeatures.of("pile_pumpkin");
/*    */   
/*    */   public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> featureRegisterable) {
/* 20 */     ConfiguredFeatures.register(featureRegisterable, PILE_HAY, Feature.BLOCK_PILE, new BlockPileFeatureConfig((BlockStateProvider)new PillarBlockStateProvider(Blocks.HAY_BLOCK)));
/* 21 */     ConfiguredFeatures.register(featureRegisterable, PILE_MELON, Feature.BLOCK_PILE, new BlockPileFeatureConfig((BlockStateProvider)BlockStateProvider.of(Blocks.MELON)));
/* 22 */     ConfiguredFeatures.register(featureRegisterable, PILE_SNOW, Feature.BLOCK_PILE, new BlockPileFeatureConfig((BlockStateProvider)BlockStateProvider.of(Blocks.SNOW)));
/* 23 */     ConfiguredFeatures.register(featureRegisterable, PILE_ICE, Feature.BLOCK_PILE, new BlockPileFeatureConfig((BlockStateProvider)new WeightedBlockStateProvider(
/*    */ 
/*    */ 
/*    */ 
/*    */             
/* 28 */             Pool.builder().add(Blocks.BLUE_ICE.getDefaultState(), 1).add(Blocks.PACKED_ICE.getDefaultState(), 5))));
/*    */ 
/*    */     
/* 31 */     ConfiguredFeatures.register(featureRegisterable, PILE_PUMPKIN, Feature.BLOCK_PILE, new BlockPileFeatureConfig((BlockStateProvider)new WeightedBlockStateProvider(
/*    */ 
/*    */ 
/*    */ 
/*    */             
/* 36 */             Pool.builder().add(Blocks.PUMPKIN.getDefaultState(), 19).add(Blocks.JACK_O_LANTERN.getDefaultState(), 1))));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\PileConfiguredFeatures.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */