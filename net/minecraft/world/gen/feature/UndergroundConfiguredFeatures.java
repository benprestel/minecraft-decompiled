/*     */ package net.minecraft.world.gen.feature;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.CaveVines;
/*     */ import net.minecraft.block.CaveVinesHeadBlock;
/*     */ import net.minecraft.block.MultifaceGrowthBlock;
/*     */ import net.minecraft.block.SmallDripleafBlock;
/*     */ import net.minecraft.registry.Registerable;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.structure.processor.StructureProcessorList;
/*     */ import net.minecraft.structure.processor.StructureProcessorLists;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.collection.Pool;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.VerticalSurfaceType;
/*     */ import net.minecraft.util.math.floatprovider.ClampedNormalFloatProvider;
/*     */ import net.minecraft.util.math.floatprovider.FloatProvider;
/*     */ import net.minecraft.util.math.floatprovider.UniformFloatProvider;
/*     */ import net.minecraft.util.math.intprovider.ConstantIntProvider;
/*     */ import net.minecraft.util.math.intprovider.IntProvider;
/*     */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*     */ import net.minecraft.util.math.intprovider.WeightedListIntProvider;
/*     */ import net.minecraft.world.gen.blockpredicate.BlockPredicate;
/*     */ import net.minecraft.world.gen.placementmodifier.EnvironmentScanPlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.PlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.RandomOffsetPlacementModifier;
/*     */ import net.minecraft.world.gen.stateprovider.BlockStateProvider;
/*     */ import net.minecraft.world.gen.stateprovider.RandomizedIntBlockStateProvider;
/*     */ import net.minecraft.world.gen.stateprovider.WeightedBlockStateProvider;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UndergroundConfiguredFeatures
/*     */ {
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> MONSTER_ROOM = ConfiguredFeatures.of("monster_room");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> FOSSIL_COAL = ConfiguredFeatures.of("fossil_coal");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> FOSSIL_DIAMONDS = ConfiguredFeatures.of("fossil_diamonds");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> DRIPSTONE_CLUSTER = ConfiguredFeatures.of("dripstone_cluster");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> LARGE_DRIPSTONE = ConfiguredFeatures.of("large_dripstone");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> POINTED_DRIPSTONE = ConfiguredFeatures.of("pointed_dripstone");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> UNDERWATER_MAGMA = ConfiguredFeatures.of("underwater_magma");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> GLOW_LICHEN = ConfiguredFeatures.of("glow_lichen");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ROOTED_AZALEA_TREE = ConfiguredFeatures.of("rooted_azalea_tree");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> CAVE_VINE = ConfiguredFeatures.of("cave_vine");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> CAVE_VINE_IN_MOSS = ConfiguredFeatures.of("cave_vine_in_moss");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> MOSS_VEGETATION = ConfiguredFeatures.of("moss_vegetation");
/*     */   
/*     */   private static RegistryEntry<PlacedFeature> createBigDripleafFeature(Direction direction) {
/*  65 */     return PlacedFeatures.createEntry(Feature.BLOCK_COLUMN, new BlockColumnFeatureConfig(
/*     */ 
/*     */           
/*  68 */           List.of(
/*  69 */             BlockColumnFeatureConfig.createLayer((IntProvider)new WeightedListIntProvider(
/*  70 */                 Pool.builder().add(UniformIntProvider.create(0, 4), 2).add(ConstantIntProvider.create(0), 1).build()), 
/*  71 */               (BlockStateProvider)BlockStateProvider.of((BlockState)Blocks.BIG_DRIPLEAF_STEM.getDefaultState().with((Property)Properties.HORIZONTAL_FACING, (Comparable)direction))), 
/*     */             
/*  73 */             BlockColumnFeatureConfig.createLayer(
/*  74 */               (IntProvider)ConstantIntProvider.create(1), (BlockStateProvider)BlockStateProvider.of((BlockState)Blocks.BIG_DRIPLEAF.getDefaultState().with((Property)Properties.HORIZONTAL_FACING, (Comparable)direction)))), Direction.UP, BlockPredicate.IS_AIR_OR_WATER, true), new PlacementModifier[0]);
/*     */   }
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> MOSS_PATCH = ConfiguredFeatures.of("moss_patch"); public static final RegistryKey<ConfiguredFeature<?, ?>> MOSS_PATCH_BONEMEAL = ConfiguredFeatures.of("moss_patch_bonemeal"); public static final RegistryKey<ConfiguredFeature<?, ?>> DRIPLEAF = ConfiguredFeatures.of("dripleaf"); public static final RegistryKey<ConfiguredFeature<?, ?>> CLAY_WITH_DRIPLEAVES = ConfiguredFeatures.of("clay_with_dripleaves"); public static final RegistryKey<ConfiguredFeature<?, ?>> CLAY_POOL_WITH_DRIPLEAVES = ConfiguredFeatures.of("clay_pool_with_dripleaves"); public static final RegistryKey<ConfiguredFeature<?, ?>> LUSH_CAVES_CLAY = ConfiguredFeatures.of("lush_caves_clay");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> MOSS_PATCH_CEILING = ConfiguredFeatures.of("moss_patch_ceiling");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> SPORE_BLOSSOM = ConfiguredFeatures.of("spore_blossom");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> AMETHYST_GEODE = ConfiguredFeatures.of("amethyst_geode");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> SCULK_PATCH_DEEP_DARK = ConfiguredFeatures.of("sculk_patch_deep_dark");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> SCULK_PATCH_ANCIENT_CITY = ConfiguredFeatures.of("sculk_patch_ancient_city");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> SCULK_VEIN = ConfiguredFeatures.of("sculk_vein");
/*     */   
/*     */   private static RegistryEntry<PlacedFeature> createSmallDripleafFeature() {
/*  85 */     return PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig((BlockStateProvider)new WeightedBlockStateProvider(
/*     */ 
/*     */ 
/*     */             
/*  89 */             Pool.builder()
/*  90 */             .add(Blocks.SMALL_DRIPLEAF.getDefaultState().with((Property)SmallDripleafBlock.FACING, (Comparable)Direction.EAST), 1)
/*  91 */             .add(Blocks.SMALL_DRIPLEAF.getDefaultState().with((Property)SmallDripleafBlock.FACING, (Comparable)Direction.WEST), 1)
/*  92 */             .add(Blocks.SMALL_DRIPLEAF.getDefaultState().with((Property)SmallDripleafBlock.FACING, (Comparable)Direction.NORTH), 1)
/*  93 */             .add(Blocks.SMALL_DRIPLEAF.getDefaultState().with((Property)SmallDripleafBlock.FACING, (Comparable)Direction.SOUTH), 1))), new PlacementModifier[0]);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> featureRegisterable) {
/* 100 */     RegistryEntryLookup<ConfiguredFeature<?, ?>> registryEntryLookup = featureRegisterable.getRegistryLookup(RegistryKeys.CONFIGURED_FEATURE);
/* 101 */     RegistryEntryLookup<StructureProcessorList> registryEntryLookup2 = featureRegisterable.getRegistryLookup(RegistryKeys.PROCESSOR_LIST);
/* 102 */     ConfiguredFeatures.register(featureRegisterable, MONSTER_ROOM, Feature.MONSTER_ROOM);
/* 103 */     List<Identifier> list = List.of(
/* 104 */         Identifier.ofVanilla("fossil/spine_1"), 
/* 105 */         Identifier.ofVanilla("fossil/spine_2"), 
/* 106 */         Identifier.ofVanilla("fossil/spine_3"), 
/* 107 */         Identifier.ofVanilla("fossil/spine_4"), 
/* 108 */         Identifier.ofVanilla("fossil/skull_1"), 
/* 109 */         Identifier.ofVanilla("fossil/skull_2"), 
/* 110 */         Identifier.ofVanilla("fossil/skull_3"), 
/* 111 */         Identifier.ofVanilla("fossil/skull_4"));
/*     */     
/* 113 */     List<Identifier> list2 = List.of(
/* 114 */         Identifier.ofVanilla("fossil/spine_1_coal"), 
/* 115 */         Identifier.ofVanilla("fossil/spine_2_coal"), 
/* 116 */         Identifier.ofVanilla("fossil/spine_3_coal"), 
/* 117 */         Identifier.ofVanilla("fossil/spine_4_coal"), 
/* 118 */         Identifier.ofVanilla("fossil/skull_1_coal"), 
/* 119 */         Identifier.ofVanilla("fossil/skull_2_coal"), 
/* 120 */         Identifier.ofVanilla("fossil/skull_3_coal"), 
/* 121 */         Identifier.ofVanilla("fossil/skull_4_coal"));
/*     */     
/* 123 */     RegistryEntry.Reference reference = registryEntryLookup2.getOrThrow(StructureProcessorLists.FOSSIL_ROT);
/* 124 */     ConfiguredFeatures.register(featureRegisterable, FOSSIL_COAL, Feature.FOSSIL, new FossilFeatureConfig(list, list2, (RegistryEntry<StructureProcessorList>)reference, (RegistryEntry<StructureProcessorList>)registryEntryLookup2
/*     */ 
/*     */ 
/*     */           
/* 128 */           .getOrThrow(StructureProcessorLists.FOSSIL_COAL), 4));
/*     */     
/* 130 */     ConfiguredFeatures.register(featureRegisterable, FOSSIL_DIAMONDS, Feature.FOSSIL, new FossilFeatureConfig(list, list2, (RegistryEntry<StructureProcessorList>)reference, (RegistryEntry<StructureProcessorList>)registryEntryLookup2
/*     */ 
/*     */ 
/*     */           
/* 134 */           .getOrThrow(StructureProcessorLists.FOSSIL_DIAMONDS), 4));
/*     */     
/* 136 */     ConfiguredFeatures.register(featureRegisterable, DRIPSTONE_CLUSTER, Feature.DRIPSTONE_CLUSTER, new DripstoneClusterFeatureConfig(12, 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 142 */           (IntProvider)UniformIntProvider.create(3, 6), 
/* 143 */           (IntProvider)UniformIntProvider.create(2, 8), 1, 3, 
/*     */ 
/*     */           
/* 146 */           (IntProvider)UniformIntProvider.create(2, 4), 
/* 147 */           (FloatProvider)UniformFloatProvider.create(0.3F, 0.7F), 
/* 148 */           (FloatProvider)ClampedNormalFloatProvider.create(0.1F, 0.3F, 0.1F, 0.9F), 0.1F, 3, 8));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 154 */     ConfiguredFeatures.register(featureRegisterable, LARGE_DRIPSTONE, Feature.LARGE_DRIPSTONE, new LargeDripstoneFeatureConfig(30, 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 160 */           (IntProvider)UniformIntProvider.create(3, 19), 
/* 161 */           (FloatProvider)UniformFloatProvider.create(0.4F, 2.0F), 0.33F, 
/*     */           
/* 163 */           (FloatProvider)UniformFloatProvider.create(0.3F, 0.9F), 
/* 164 */           (FloatProvider)UniformFloatProvider.create(0.4F, 1.0F), 
/* 165 */           (FloatProvider)UniformFloatProvider.create(0.0F, 0.3F), 4, 0.6F));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 175 */     ConfiguredFeatures.register(featureRegisterable, POINTED_DRIPSTONE, Feature.SIMPLE_RANDOM_SELECTOR, new SimpleRandomFeatureConfig((RegistryEntryList<PlacedFeature>)RegistryEntryList.of(new RegistryEntry[] {
/* 176 */               PlacedFeatures.createEntry(Feature.POINTED_DRIPSTONE, new SmallDripstoneFeatureConfig(0.2F, 0.7F, 0.5F, 0.5F), new PlacementModifier[] {
/*     */ 
/*     */                   
/* 179 */                   (PlacementModifier)EnvironmentScanPlacementModifier.of(Direction.DOWN, BlockPredicate.solid(), BlockPredicate.IS_AIR_OR_WATER, 12), 
/* 180 */                   (PlacementModifier)RandomOffsetPlacementModifier.vertically((IntProvider)ConstantIntProvider.create(1))
/*     */                 
/* 182 */                 }), PlacedFeatures.createEntry(Feature.POINTED_DRIPSTONE, new SmallDripstoneFeatureConfig(0.2F, 0.7F, 0.5F, 0.5F), new PlacementModifier[] {
/*     */ 
/*     */                   
/* 185 */                   (PlacementModifier)EnvironmentScanPlacementModifier.of(Direction.UP, BlockPredicate.solid(), BlockPredicate.IS_AIR_OR_WATER, 12), 
/* 186 */                   (PlacementModifier)RandomOffsetPlacementModifier.vertically((IntProvider)ConstantIntProvider.create(-1))
/*     */                 })
/*     */             })));
/*     */ 
/*     */     
/* 191 */     ConfiguredFeatures.register(featureRegisterable, UNDERWATER_MAGMA, Feature.UNDERWATER_MAGMA, new UnderwaterMagmaFeatureConfig(5, 1, 0.5F));
/* 192 */     MultifaceGrowthBlock multifaceGrowthBlock = (MultifaceGrowthBlock)Blocks.GLOW_LICHEN;
/* 193 */     ConfiguredFeatures.register(featureRegisterable, GLOW_LICHEN, Feature.MULTIFACE_GROWTH, new MultifaceGrowthFeatureConfig(multifaceGrowthBlock, 20, false, true, true, 0.5F, 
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
/* 204 */           (RegistryEntryList<Block>)RegistryEntryList.of(Block::getRegistryEntry, (Object[])new Block[] { Blocks.STONE, Blocks.ANDESITE, Blocks.DIORITE, Blocks.GRANITE, Blocks.DRIPSTONE_BLOCK, Blocks.CALCITE, Blocks.TUFF, Blocks.DEEPSLATE })));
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
/* 217 */     ConfiguredFeatures.register(featureRegisterable, ROOTED_AZALEA_TREE, Feature.ROOT_SYSTEM, new RootSystemFeatureConfig(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 222 */           PlacedFeatures.createEntry((RegistryEntry<ConfiguredFeature<?, ?>>)registryEntryLookup.getOrThrow(TreeConfiguredFeatures.AZALEA_TREE), new PlacementModifier[0]), 3, 3, BlockTags.AZALEA_ROOT_REPLACEABLE, 
/*     */ 
/*     */ 
/*     */           
/* 226 */           (BlockStateProvider)BlockStateProvider.of(Blocks.ROOTED_DIRT), 20, 100, 3, 2, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 231 */           (BlockStateProvider)BlockStateProvider.of(Blocks.HANGING_ROOTS), 20, 2, 
/*     */ 
/*     */           
/* 234 */           BlockPredicate.bothOf(
/* 235 */             BlockPredicate.eitherOf(
/* 236 */               BlockPredicate.matchingBlocks(List.of(Blocks.AIR, Blocks.CAVE_AIR, Blocks.VOID_AIR)), BlockPredicate.matchingBlockTag(BlockTags.REPLACEABLE_BY_TREES)), 
/*     */             
/* 238 */             BlockPredicate.matchingBlockTag(Direction.DOWN.getVector(), BlockTags.AZALEA_GROWS_ON))));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 243 */     WeightedBlockStateProvider weightedBlockStateProvider = new WeightedBlockStateProvider(Pool.builder().add(Blocks.CAVE_VINES_PLANT.getDefaultState(), 4).add(Blocks.CAVE_VINES_PLANT.getDefaultState().with((Property)CaveVines.BERRIES, Boolean.valueOf(true)), 1));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 250 */     RandomizedIntBlockStateProvider randomizedIntBlockStateProvider = new RandomizedIntBlockStateProvider((BlockStateProvider)new WeightedBlockStateProvider(Pool.builder().add(Blocks.CAVE_VINES.getDefaultState(), 4).add(Blocks.CAVE_VINES.getDefaultState().with((Property)CaveVines.BERRIES, Boolean.valueOf(true)), 1)), CaveVinesHeadBlock.AGE, (IntProvider)UniformIntProvider.create(23, 25));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 257 */     ConfiguredFeatures.register(featureRegisterable, CAVE_VINE, Feature.BLOCK_COLUMN, new BlockColumnFeatureConfig(List.of(
/* 258 */             BlockColumnFeatureConfig.createLayer((IntProvider)new WeightedListIntProvider(
/*     */                 
/* 260 */                 Pool.builder()
/* 261 */                 .add(UniformIntProvider.create(0, 19), 2)
/* 262 */                 .add(UniformIntProvider.create(0, 2), 3)
/* 263 */                 .add(UniformIntProvider.create(0, 6), 10)
/* 264 */                 .build()), (BlockStateProvider)weightedBlockStateProvider), 
/*     */ 
/*     */ 
/*     */             
/* 268 */             BlockColumnFeatureConfig.createLayer((IntProvider)ConstantIntProvider.create(1), (BlockStateProvider)randomizedIntBlockStateProvider)), Direction.DOWN, BlockPredicate.IS_AIR, true));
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
/* 280 */     ConfiguredFeatures.register(featureRegisterable, CAVE_VINE_IN_MOSS, Feature.BLOCK_COLUMN, new BlockColumnFeatureConfig(List.of(
/* 281 */             BlockColumnFeatureConfig.createLayer((IntProvider)new WeightedListIntProvider(
/* 282 */                 Pool.builder().add(UniformIntProvider.create(0, 3), 5).add(UniformIntProvider.create(1, 7), 1).build()), (BlockStateProvider)weightedBlockStateProvider), 
/*     */ 
/*     */             
/* 285 */             BlockColumnFeatureConfig.createLayer((IntProvider)ConstantIntProvider.create(1), (BlockStateProvider)randomizedIntBlockStateProvider)), Direction.DOWN, BlockPredicate.IS_AIR, true));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 292 */     ConfiguredFeatures.register(featureRegisterable, MOSS_VEGETATION, Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig((BlockStateProvider)new WeightedBlockStateProvider(
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 298 */             Pool.builder()
/* 299 */             .add(Blocks.FLOWERING_AZALEA.getDefaultState(), 4)
/* 300 */             .add(Blocks.AZALEA.getDefaultState(), 7)
/* 301 */             .add(Blocks.MOSS_CARPET.getDefaultState(), 25)
/* 302 */             .add(Blocks.SHORT_GRASS.getDefaultState(), 50)
/* 303 */             .add(Blocks.TALL_GRASS.getDefaultState(), 10))));
/*     */ 
/*     */ 
/*     */     
/* 307 */     ConfiguredFeatures.register(featureRegisterable, MOSS_PATCH, Feature.VEGETATION_PATCH, new VegetationPatchFeatureConfig(BlockTags.MOSS_REPLACEABLE, 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 313 */           (BlockStateProvider)BlockStateProvider.of(Blocks.MOSS_BLOCK), 
/* 314 */           PlacedFeatures.createEntry((RegistryEntry<ConfiguredFeature<?, ?>>)registryEntryLookup.getOrThrow(MOSS_VEGETATION), new PlacementModifier[0]), VerticalSurfaceType.FLOOR, 
/*     */           
/* 316 */           (IntProvider)ConstantIntProvider.create(1), 0.0F, 5, 0.8F, 
/*     */ 
/*     */ 
/*     */           
/* 320 */           (IntProvider)UniformIntProvider.create(4, 7), 0.3F));
/*     */ 
/*     */ 
/*     */     
/* 324 */     ConfiguredFeatures.register(featureRegisterable, MOSS_PATCH_BONEMEAL, Feature.VEGETATION_PATCH, new VegetationPatchFeatureConfig(BlockTags.MOSS_REPLACEABLE, 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 330 */           (BlockStateProvider)BlockStateProvider.of(Blocks.MOSS_BLOCK), 
/* 331 */           PlacedFeatures.createEntry((RegistryEntry<ConfiguredFeature<?, ?>>)registryEntryLookup.getOrThrow(MOSS_VEGETATION), new PlacementModifier[0]), VerticalSurfaceType.FLOOR, 
/*     */           
/* 333 */           (IntProvider)ConstantIntProvider.create(1), 0.0F, 5, 0.6F, 
/*     */ 
/*     */ 
/*     */           
/* 337 */           (IntProvider)UniformIntProvider.create(1, 2), 0.75F));
/*     */ 
/*     */ 
/*     */     
/* 341 */     ConfiguredFeatures.register(featureRegisterable, DRIPLEAF, Feature.SIMPLE_RANDOM_SELECTOR, new SimpleRandomFeatureConfig(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 346 */           (RegistryEntryList<PlacedFeature>)RegistryEntryList.of(new RegistryEntry[] {
/* 347 */               createSmallDripleafFeature(), 
/* 348 */               createBigDripleafFeature(Direction.EAST), 
/* 349 */               createBigDripleafFeature(Direction.WEST), 
/* 350 */               createBigDripleafFeature(Direction.SOUTH), 
/* 351 */               createBigDripleafFeature(Direction.NORTH)
/*     */             })));
/*     */ 
/*     */     
/* 355 */     ConfiguredFeatures.register(featureRegisterable, CLAY_WITH_DRIPLEAVES, Feature.VEGETATION_PATCH, new VegetationPatchFeatureConfig(BlockTags.LUSH_GROUND_REPLACEABLE, 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 361 */           (BlockStateProvider)BlockStateProvider.of(Blocks.CLAY), 
/* 362 */           PlacedFeatures.createEntry((RegistryEntry<ConfiguredFeature<?, ?>>)registryEntryLookup.getOrThrow(DRIPLEAF), new PlacementModifier[0]), VerticalSurfaceType.FLOOR, 
/*     */           
/* 364 */           (IntProvider)ConstantIntProvider.create(3), 0.8F, 2, 0.05F, 
/*     */ 
/*     */ 
/*     */           
/* 368 */           (IntProvider)UniformIntProvider.create(4, 7), 0.7F));
/*     */ 
/*     */ 
/*     */     
/* 372 */     ConfiguredFeatures.register(featureRegisterable, CLAY_POOL_WITH_DRIPLEAVES, Feature.WATERLOGGED_VEGETATION_PATCH, new VegetationPatchFeatureConfig(BlockTags.LUSH_GROUND_REPLACEABLE, 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 378 */           (BlockStateProvider)BlockStateProvider.of(Blocks.CLAY), 
/* 379 */           PlacedFeatures.createEntry((RegistryEntry<ConfiguredFeature<?, ?>>)registryEntryLookup.getOrThrow(DRIPLEAF), new PlacementModifier[0]), VerticalSurfaceType.FLOOR, 
/*     */           
/* 381 */           (IntProvider)ConstantIntProvider.create(3), 0.8F, 5, 0.1F, 
/*     */ 
/*     */ 
/*     */           
/* 385 */           (IntProvider)UniformIntProvider.create(4, 7), 0.7F));
/*     */ 
/*     */ 
/*     */     
/* 389 */     ConfiguredFeatures.register(featureRegisterable, LUSH_CAVES_CLAY, Feature.RANDOM_BOOLEAN_SELECTOR, new RandomBooleanFeatureConfig(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 394 */           PlacedFeatures.createEntry((RegistryEntry<ConfiguredFeature<?, ?>>)registryEntryLookup.getOrThrow(CLAY_WITH_DRIPLEAVES), new PlacementModifier[0]), 
/* 395 */           PlacedFeatures.createEntry((RegistryEntry<ConfiguredFeature<?, ?>>)registryEntryLookup.getOrThrow(CLAY_POOL_WITH_DRIPLEAVES), new PlacementModifier[0])));
/*     */ 
/*     */     
/* 398 */     ConfiguredFeatures.register(featureRegisterable, MOSS_PATCH_CEILING, Feature.VEGETATION_PATCH, new VegetationPatchFeatureConfig(BlockTags.MOSS_REPLACEABLE, 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 404 */           (BlockStateProvider)BlockStateProvider.of(Blocks.MOSS_BLOCK), 
/* 405 */           PlacedFeatures.createEntry((RegistryEntry<ConfiguredFeature<?, ?>>)registryEntryLookup.getOrThrow(CAVE_VINE_IN_MOSS), new PlacementModifier[0]), VerticalSurfaceType.CEILING, 
/*     */           
/* 407 */           (IntProvider)UniformIntProvider.create(1, 2), 0.0F, 5, 0.08F, 
/*     */ 
/*     */ 
/*     */           
/* 411 */           (IntProvider)UniformIntProvider.create(4, 7), 0.3F));
/*     */ 
/*     */ 
/*     */     
/* 415 */     ConfiguredFeatures.register(featureRegisterable, SPORE_BLOSSOM, Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig(
/* 416 */           (BlockStateProvider)BlockStateProvider.of(Blocks.SPORE_BLOSSOM)));
/*     */     
/* 418 */     ConfiguredFeatures.register(featureRegisterable, AMETHYST_GEODE, Feature.GEODE, new GeodeFeatureConfig(new GeodeLayerConfig(
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 424 */             (BlockStateProvider)BlockStateProvider.of(Blocks.AIR), 
/* 425 */             (BlockStateProvider)BlockStateProvider.of(Blocks.AMETHYST_BLOCK), 
/* 426 */             (BlockStateProvider)BlockStateProvider.of(Blocks.BUDDING_AMETHYST), 
/* 427 */             (BlockStateProvider)BlockStateProvider.of(Blocks.CALCITE), 
/* 428 */             (BlockStateProvider)BlockStateProvider.of(Blocks.SMOOTH_BASALT), 
/* 429 */             List.of(Blocks.SMALL_AMETHYST_BUD
/* 430 */               .getDefaultState(), Blocks.MEDIUM_AMETHYST_BUD
/* 431 */               .getDefaultState(), Blocks.LARGE_AMETHYST_BUD
/* 432 */               .getDefaultState(), Blocks.AMETHYST_CLUSTER
/* 433 */               .getDefaultState()), BlockTags.FEATURES_CANNOT_REPLACE, BlockTags.GEODE_INVALID_BLOCKS), new GeodeLayerThicknessConfig(1.7D, 2.2D, 3.2D, 4.2D), new GeodeCrackConfig(0.95D, 2.0D, 2), 0.35D, 0.083D, true, 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 443 */           (IntProvider)UniformIntProvider.create(4, 6), 
/* 444 */           (IntProvider)UniformIntProvider.create(3, 4), 
/* 445 */           (IntProvider)UniformIntProvider.create(1, 2), -16, 16, 0.05D, 1));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 452 */     ConfiguredFeatures.register(featureRegisterable, SCULK_PATCH_DEEP_DARK, Feature.SCULK_PATCH, new SculkPatchFeatureConfig(10, 32, 64, 0, 1, 
/* 453 */           (IntProvider)ConstantIntProvider.create(0), 0.5F));
/*     */     
/* 455 */     ConfiguredFeatures.register(featureRegisterable, SCULK_PATCH_ANCIENT_CITY, Feature.SCULK_PATCH, new SculkPatchFeatureConfig(10, 32, 64, 0, 1, 
/* 456 */           (IntProvider)UniformIntProvider.create(1, 3), 0.5F));
/*     */     
/* 458 */     MultifaceGrowthBlock multifaceGrowthBlock2 = (MultifaceGrowthBlock)Blocks.SCULK_VEIN;
/* 459 */     ConfiguredFeatures.register(featureRegisterable, SCULK_VEIN, Feature.MULTIFACE_GROWTH, new MultifaceGrowthFeatureConfig(multifaceGrowthBlock2, 20, true, true, true, 1.0F, 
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
/* 470 */           (RegistryEntryList<Block>)RegistryEntryList.of(Block::getRegistryEntry, (Object[])new Block[] { Blocks.STONE, Blocks.ANDESITE, Blocks.DIORITE, Blocks.GRANITE, Blocks.DRIPSTONE_BLOCK, Blocks.CALCITE, Blocks.TUFF, Blocks.DEEPSLATE })));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\UndergroundConfiguredFeatures.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */