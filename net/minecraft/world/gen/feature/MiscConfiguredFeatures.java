/*     */ package net.minecraft.world.gen.feature;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.registry.Registerable;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.intprovider.IntProvider;
/*     */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*     */ import net.minecraft.world.gen.blockpredicate.BlockPredicate;
/*     */ import net.minecraft.world.gen.stateprovider.BlockStateProvider;
/*     */ import net.minecraft.world.gen.stateprovider.PredicatedStateProvider;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MiscConfiguredFeatures
/*     */ {
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ICE_SPIKE = ConfiguredFeatures.of("ice_spike");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ICE_PATCH = ConfiguredFeatures.of("ice_patch");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> FOREST_ROCK = ConfiguredFeatures.of("forest_rock");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ICEBERG_PACKED = ConfiguredFeatures.of("iceberg_packed");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ICEBERG_BLUE = ConfiguredFeatures.of("iceberg_blue");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> BLUE_ICE = ConfiguredFeatures.of("blue_ice");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> LAKE_LAVA = ConfiguredFeatures.of("lake_lava");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> DISK_CLAY = ConfiguredFeatures.of("disk_clay");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> DISK_GRAVEL = ConfiguredFeatures.of("disk_gravel");
/*     */   
/*     */   public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> featureRegisterable) {
/*  37 */     ConfiguredFeatures.register(featureRegisterable, ICE_SPIKE, Feature.ICE_SPIKE);
/*  38 */     ConfiguredFeatures.register(featureRegisterable, ICE_PATCH, Feature.DISK, new DiskFeatureConfig(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  43 */           PredicatedStateProvider.of(Blocks.PACKED_ICE), 
/*  44 */           BlockPredicate.matchingBlocks(List.of(Blocks.DIRT, Blocks.GRASS_BLOCK, Blocks.PODZOL, Blocks.COARSE_DIRT, Blocks.MYCELIUM, Blocks.SNOW_BLOCK, Blocks.ICE)), 
/*  45 */           (IntProvider)UniformIntProvider.create(2, 3), 1));
/*     */ 
/*     */ 
/*     */     
/*  49 */     ConfiguredFeatures.register(featureRegisterable, FOREST_ROCK, Feature.FOREST_ROCK, new SingleStateFeatureConfig(Blocks.MOSSY_COBBLESTONE.getDefaultState()));
/*  50 */     ConfiguredFeatures.register(featureRegisterable, ICEBERG_PACKED, Feature.ICEBERG, new SingleStateFeatureConfig(Blocks.PACKED_ICE.getDefaultState()));
/*  51 */     ConfiguredFeatures.register(featureRegisterable, ICEBERG_BLUE, Feature.ICEBERG, new SingleStateFeatureConfig(Blocks.BLUE_ICE.getDefaultState()));
/*  52 */     ConfiguredFeatures.register(featureRegisterable, BLUE_ICE, Feature.BLUE_ICE);
/*  53 */     ConfiguredFeatures.register(featureRegisterable, LAKE_LAVA, Feature.LAKE, new LakeFeature.Config(
/*     */ 
/*     */ 
/*     */           
/*  57 */           (BlockStateProvider)BlockStateProvider.of(Blocks.LAVA.getDefaultState()), (BlockStateProvider)BlockStateProvider.of(Blocks.STONE.getDefaultState())));
/*     */     
/*  59 */     ConfiguredFeatures.register(featureRegisterable, DISK_CLAY, Feature.DISK, new DiskFeatureConfig(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  64 */           PredicatedStateProvider.of(Blocks.CLAY), BlockPredicate.matchingBlocks(List.of(Blocks.DIRT, Blocks.CLAY)), (IntProvider)UniformIntProvider.create(2, 3), 1));
/*     */ 
/*     */     
/*  67 */     ConfiguredFeatures.register(featureRegisterable, DISK_GRAVEL, Feature.DISK, new DiskFeatureConfig(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  72 */           PredicatedStateProvider.of(Blocks.GRAVEL), BlockPredicate.matchingBlocks(List.of(Blocks.DIRT, Blocks.GRASS_BLOCK)), (IntProvider)UniformIntProvider.create(2, 5), 2));
/*     */ 
/*     */     
/*  75 */     ConfiguredFeatures.register(featureRegisterable, DISK_SAND, Feature.DISK, new DiskFeatureConfig(new PredicatedStateProvider(
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*  81 */             (BlockStateProvider)BlockStateProvider.of(Blocks.SAND), 
/*  82 */             List.of(new PredicatedStateProvider.Rule(BlockPredicate.matchingBlocks(Direction.DOWN.getVector(), new Block[] { Blocks.AIR }), (BlockStateProvider)BlockStateProvider.of(Blocks.SANDSTONE)))), 
/*     */           
/*  84 */           BlockPredicate.matchingBlocks(List.of(Blocks.DIRT, Blocks.GRASS_BLOCK)), 
/*  85 */           (IntProvider)UniformIntProvider.create(2, 6), 2));
/*     */ 
/*     */ 
/*     */     
/*  89 */     ConfiguredFeatures.register(featureRegisterable, FREEZE_TOP_LAYER, Feature.FREEZE_TOP_LAYER);
/*  90 */     ConfiguredFeatures.register(featureRegisterable, DISK_GRASS, Feature.DISK, new DiskFeatureConfig(new PredicatedStateProvider(
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*  96 */             (BlockStateProvider)BlockStateProvider.of(Blocks.DIRT), 
/*  97 */             List.of(new PredicatedStateProvider.Rule(
/*     */ 
/*     */                 
/* 100 */                 BlockPredicate.not(BlockPredicate.eitherOf(BlockPredicate.solid(Direction.UP.getVector()), BlockPredicate.matchingFluids(Direction.UP.getVector(), new Fluid[] { (Fluid)Fluids.WATER
/*     */                       
/* 102 */                       }))), (BlockStateProvider)BlockStateProvider.of(Blocks.GRASS_BLOCK)))), 
/*     */ 
/*     */ 
/*     */           
/* 106 */           BlockPredicate.matchingBlocks(List.of(Blocks.DIRT, Blocks.MUD)), 
/* 107 */           (IntProvider)UniformIntProvider.create(2, 6), 2));
/*     */ 
/*     */ 
/*     */     
/* 111 */     ConfiguredFeatures.register(featureRegisterable, BONUS_CHEST, Feature.BONUS_CHEST);
/* 112 */     ConfiguredFeatures.register(featureRegisterable, VOID_START_PLATFORM, Feature.VOID_START_PLATFORM);
/* 113 */     ConfiguredFeatures.register(featureRegisterable, DESERT_WELL, Feature.DESERT_WELL);
/* 114 */     ConfiguredFeatures.register(featureRegisterable, SPRING_LAVA_OVERWORLD, Feature.SPRING_FEATURE, new SpringFeatureConfig(Fluids.LAVA
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 119 */           .getDefaultState(), true, 4, 1, 
/*     */ 
/*     */ 
/*     */           
/* 123 */           (RegistryEntryList<Block>)RegistryEntryList.of(Block::getRegistryEntry, (Object[])new Block[] { Blocks.STONE, Blocks.GRANITE, Blocks.DIORITE, Blocks.ANDESITE, Blocks.DEEPSLATE, Blocks.TUFF, Blocks.CALCITE, Blocks.DIRT })));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 128 */     ConfiguredFeatures.register(featureRegisterable, SPRING_LAVA_FROZEN, Feature.SPRING_FEATURE, new SpringFeatureConfig(Fluids.LAVA
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 133 */           .getDefaultState(), true, 4, 1, (RegistryEntryList<Block>)RegistryEntryList.of(Block::getRegistryEntry, (Object[])new Block[] { Blocks.SNOW_BLOCK, Blocks.POWDER_SNOW, Blocks.PACKED_ICE })));
/*     */ 
/*     */     
/* 136 */     ConfiguredFeatures.register(featureRegisterable, SPRING_WATER, Feature.SPRING_FEATURE, new SpringFeatureConfig(Fluids.WATER
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 141 */           .getDefaultState(), true, 4, 1, 
/*     */ 
/*     */ 
/*     */           
/* 145 */           (RegistryEntryList<Block>)RegistryEntryList.of(Block::getRegistryEntry, (Object[])new Block[] { 
/*     */               Blocks.STONE, Blocks.GRANITE, Blocks.DIORITE, Blocks.ANDESITE, Blocks.DEEPSLATE, Blocks.TUFF, Blocks.CALCITE, Blocks.DIRT, Blocks.SNOW_BLOCK, Blocks.POWDER_SNOW, 
/*     */               Blocks.PACKED_ICE })));
/*     */   }
/*     */   
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> DISK_SAND = ConfiguredFeatures.of("disk_sand");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> FREEZE_TOP_LAYER = ConfiguredFeatures.of("freeze_top_layer");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> DISK_GRASS = ConfiguredFeatures.of("disk_grass");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> BONUS_CHEST = ConfiguredFeatures.of("bonus_chest");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> VOID_START_PLATFORM = ConfiguredFeatures.of("void_start_platform");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> DESERT_WELL = ConfiguredFeatures.of("desert_well");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> SPRING_LAVA_OVERWORLD = ConfiguredFeatures.of("spring_lava_overworld");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> SPRING_LAVA_FROZEN = ConfiguredFeatures.of("spring_lava_frozen");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> SPRING_WATER = ConfiguredFeatures.of("spring_water");
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\MiscConfiguredFeatures.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */