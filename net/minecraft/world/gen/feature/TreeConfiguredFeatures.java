/*     */ package net.minecraft.world.gen.feature;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.OptionalInt;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.MushroomBlock;
/*     */ import net.minecraft.block.PropaguleBlock;
/*     */ import net.minecraft.registry.Registerable;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.collection.Pool;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.intprovider.ConstantIntProvider;
/*     */ import net.minecraft.util.math.intprovider.IntProvider;
/*     */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*     */ import net.minecraft.util.math.intprovider.WeightedListIntProvider;
/*     */ import net.minecraft.world.gen.blockpredicate.BlockPredicate;
/*     */ import net.minecraft.world.gen.feature.size.FeatureSize;
/*     */ import net.minecraft.world.gen.feature.size.ThreeLayersFeatureSize;
/*     */ import net.minecraft.world.gen.feature.size.TwoLayersFeatureSize;
/*     */ import net.minecraft.world.gen.foliage.AcaciaFoliagePlacer;
/*     */ import net.minecraft.world.gen.foliage.BlobFoliagePlacer;
/*     */ import net.minecraft.world.gen.foliage.BushFoliagePlacer;
/*     */ import net.minecraft.world.gen.foliage.CherryFoliagePlacer;
/*     */ import net.minecraft.world.gen.foliage.DarkOakFoliagePlacer;
/*     */ import net.minecraft.world.gen.foliage.FoliagePlacer;
/*     */ import net.minecraft.world.gen.foliage.JungleFoliagePlacer;
/*     */ import net.minecraft.world.gen.foliage.LargeOakFoliagePlacer;
/*     */ import net.minecraft.world.gen.foliage.MegaPineFoliagePlacer;
/*     */ import net.minecraft.world.gen.foliage.PineFoliagePlacer;
/*     */ import net.minecraft.world.gen.foliage.RandomSpreadFoliagePlacer;
/*     */ import net.minecraft.world.gen.foliage.SpruceFoliagePlacer;
/*     */ import net.minecraft.world.gen.root.AboveRootPlacement;
/*     */ import net.minecraft.world.gen.root.MangroveRootPlacement;
/*     */ import net.minecraft.world.gen.root.MangroveRootPlacer;
/*     */ import net.minecraft.world.gen.stateprovider.BlockStateProvider;
/*     */ import net.minecraft.world.gen.stateprovider.RandomizedIntBlockStateProvider;
/*     */ import net.minecraft.world.gen.stateprovider.WeightedBlockStateProvider;
/*     */ import net.minecraft.world.gen.treedecorator.AlterGroundTreeDecorator;
/*     */ import net.minecraft.world.gen.treedecorator.AttachedToLeavesTreeDecorator;
/*     */ import net.minecraft.world.gen.treedecorator.AttachedToLogsTreeDecorator;
/*     */ import net.minecraft.world.gen.treedecorator.BeehiveTreeDecorator;
/*     */ import net.minecraft.world.gen.treedecorator.CocoaTreeDecorator;
/*     */ import net.minecraft.world.gen.treedecorator.CreakingHeartTreeDecorator;
/*     */ import net.minecraft.world.gen.treedecorator.LeavesVineTreeDecorator;
/*     */ import net.minecraft.world.gen.treedecorator.PaleMossTreeDecorator;
/*     */ import net.minecraft.world.gen.treedecorator.PlaceOnGroundTreeDecorator;
/*     */ import net.minecraft.world.gen.treedecorator.TreeDecorator;
/*     */ import net.minecraft.world.gen.treedecorator.TrunkVineTreeDecorator;
/*     */ import net.minecraft.world.gen.trunk.BendingTrunkPlacer;
/*     */ import net.minecraft.world.gen.trunk.CherryTrunkPlacer;
/*     */ import net.minecraft.world.gen.trunk.DarkOakTrunkPlacer;
/*     */ import net.minecraft.world.gen.trunk.ForkingTrunkPlacer;
/*     */ import net.minecraft.world.gen.trunk.GiantTrunkPlacer;
/*     */ import net.minecraft.world.gen.trunk.LargeOakTrunkPlacer;
/*     */ import net.minecraft.world.gen.trunk.MegaJungleTrunkPlacer;
/*     */ import net.minecraft.world.gen.trunk.StraightTrunkPlacer;
/*     */ import net.minecraft.world.gen.trunk.TrunkPlacer;
/*     */ import net.minecraft.world.gen.trunk.UpwardsBranchingTrunkPlacer;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TreeConfiguredFeatures
/*     */ {
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> CRIMSON_FUNGUS = ConfiguredFeatures.of("crimson_fungus");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> CRIMSON_FUNGUS_PLANTED = ConfiguredFeatures.of("crimson_fungus_planted");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> WARPED_FUNGUS = ConfiguredFeatures.of("warped_fungus");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> WARPED_FUNGUS_PLANTED = ConfiguredFeatures.of("warped_fungus_planted");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> HUGE_BROWN_MUSHROOM = ConfiguredFeatures.of("huge_brown_mushroom");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> HUGE_RED_MUSHROOM = ConfiguredFeatures.of("huge_red_mushroom");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> OAK = ConfiguredFeatures.of("oak");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> DARK_OAK = ConfiguredFeatures.of("dark_oak");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> PALE_OAK = ConfiguredFeatures.of("pale_oak");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> PALE_OAK_BONEMEAL = ConfiguredFeatures.of("pale_oak_bonemeal");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> PALE_OAK_CREAKING = ConfiguredFeatures.of("pale_oak_creaking");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> BIRCH = ConfiguredFeatures.of("birch");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> ACACIA = ConfiguredFeatures.of("acacia");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> SPRUCE = ConfiguredFeatures.of("spruce");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> PINE = ConfiguredFeatures.of("pine");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> JUNGLE_TREE = ConfiguredFeatures.of("jungle_tree");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> FANCY_OAK = ConfiguredFeatures.of("fancy_oak");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> JUNGLE_TREE_NO_VINE = ConfiguredFeatures.of("jungle_tree_no_vine");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> MEGA_JUNGLE_TREE = ConfiguredFeatures.of("mega_jungle_tree");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> MEGA_SPRUCE = ConfiguredFeatures.of("mega_spruce");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> MEGA_PINE = ConfiguredFeatures.of("mega_pine");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> SUPER_BIRCH_BEES_0002 = ConfiguredFeatures.of("super_birch_bees_0002");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> SUPER_BIRCH_BEES = ConfiguredFeatures.of("super_birch_bees");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> SWAMP_OAK = ConfiguredFeatures.of("swamp_oak");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> JUNGLE_BUSH = ConfiguredFeatures.of("jungle_bush");
/*     */   
/*     */   private static TreeFeatureConfig.Builder builder(Block log, Block leaves, int baseHeight, int firstRandomHeight, int secondRandomHeight, int radius) {
/* 117 */     return new TreeFeatureConfig.Builder(
/* 118 */         (BlockStateProvider)BlockStateProvider.of(log), (TrunkPlacer)new StraightTrunkPlacer(baseHeight, firstRandomHeight, secondRandomHeight), 
/*     */         
/* 120 */         (BlockStateProvider)BlockStateProvider.of(leaves), (FoliagePlacer)new BlobFoliagePlacer(
/* 121 */           (IntProvider)ConstantIntProvider.create(radius), (IntProvider)ConstantIntProvider.create(0), 3), (FeatureSize)new TwoLayersFeatureSize(1, 0, 1));
/*     */   }
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> AZALEA_TREE = ConfiguredFeatures.of("azalea_tree"); public static final RegistryKey<ConfiguredFeature<?, ?>> MANGROVE = ConfiguredFeatures.of("mangrove"); public static final RegistryKey<ConfiguredFeature<?, ?>> TALL_MANGROVE = ConfiguredFeatures.of("tall_mangrove"); public static final RegistryKey<ConfiguredFeature<?, ?>> CHERRY = ConfiguredFeatures.of("cherry"); public static final RegistryKey<ConfiguredFeature<?, ?>> OAK_BEES_0002 = ConfiguredFeatures.of("oak_bees_0002_leaf_litter"); public static final RegistryKey<ConfiguredFeature<?, ?>> OAK_BEES_002 = ConfiguredFeatures.of("oak_bees_002"); public static final RegistryKey<ConfiguredFeature<?, ?>> OAK_BEES_005 = ConfiguredFeatures.of("oak_bees_005"); public static final RegistryKey<ConfiguredFeature<?, ?>> BIRCH_BEES_0002 = ConfiguredFeatures.of("birch_bees_0002"); public static final RegistryKey<ConfiguredFeature<?, ?>> BIRCH_BEES_0002_LEAF_LITTER = ConfiguredFeatures.of("birch_bees_0002_leaf_litter"); public static final RegistryKey<ConfiguredFeature<?, ?>> BIRCH_BEES_002 = ConfiguredFeatures.of("birch_bees_002"); public static final RegistryKey<ConfiguredFeature<?, ?>> BIRCH_BEES_005 = ConfiguredFeatures.of("birch_bees_005"); public static final RegistryKey<ConfiguredFeature<?, ?>> FANCY_OAK_BEES_0002 = ConfiguredFeatures.of("fancy_oak_bees_0002_leaf_litter"); public static final RegistryKey<ConfiguredFeature<?, ?>> FANCY_OAK_BEES_002 = ConfiguredFeatures.of("fancy_oak_bees_002"); public static final RegistryKey<ConfiguredFeature<?, ?>> FANCY_OAK_BEES_005 = ConfiguredFeatures.of("fancy_oak_bees_005"); public static final RegistryKey<ConfiguredFeature<?, ?>> FANCY_OAK_BEES = ConfiguredFeatures.of("fancy_oak_bees"); public static final RegistryKey<ConfiguredFeature<?, ?>> CHERRY_BEES_005 = ConfiguredFeatures.of("cherry_bees_005"); public static final RegistryKey<ConfiguredFeature<?, ?>> OAK_LEAF_LITTER = ConfiguredFeatures.of("oak_leaf_litter"); public static final RegistryKey<ConfiguredFeature<?, ?>> DARK_OAK_LEAF_LITTER = ConfiguredFeatures.of("dark_oak_leaf_litter"); public static final RegistryKey<ConfiguredFeature<?, ?>> BIRCH_LEAF_LITTER = ConfiguredFeatures.of("birch_leaf_litter"); public static final RegistryKey<ConfiguredFeature<?, ?>> FANCY_OAK_LEAF_LITTER = ConfiguredFeatures.of("fancy_oak_leaf_litter"); public static final RegistryKey<ConfiguredFeature<?, ?>> FALLEN_OAK_TREE = ConfiguredFeatures.of("fallen_oak_tree"); public static final RegistryKey<ConfiguredFeature<?, ?>> FALLEN_JUNGLE_TREE = ConfiguredFeatures.of("fallen_jungle_tree"); public static final RegistryKey<ConfiguredFeature<?, ?>> FALLEN_SPRUCE_TREE = ConfiguredFeatures.of("fallen_spruce_tree"); public static final RegistryKey<ConfiguredFeature<?, ?>> FALLEN_BIRCH_TREE = ConfiguredFeatures.of("fallen_birch_tree");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> FALLEN_SUPER_BIRCH_TREE = ConfiguredFeatures.of("fallen_super_birch_tree");
/*     */   
/*     */   private static TreeFeatureConfig.Builder oak() {
/* 127 */     return builder(Blocks.OAK_LOG, Blocks.OAK_LEAVES, 4, 2, 0, 2).ignoreVines();
/*     */   }
/*     */   
/*     */   private static TreeFeatureConfig.Builder darkOak() {
/* 131 */     return new TreeFeatureConfig.Builder(
/* 132 */         (BlockStateProvider)BlockStateProvider.of(Blocks.DARK_OAK_LOG), (TrunkPlacer)new DarkOakTrunkPlacer(6, 2, 1), 
/*     */         
/* 134 */         (BlockStateProvider)BlockStateProvider.of(Blocks.DARK_OAK_LEAVES), (FoliagePlacer)new DarkOakFoliagePlacer(
/* 135 */           (IntProvider)ConstantIntProvider.create(0), (IntProvider)ConstantIntProvider.create(0)), (FeatureSize)new ThreeLayersFeatureSize(1, 1, 0, 1, 2, 
/* 136 */           OptionalInt.empty()));
/*     */   }
/*     */ 
/*     */   
/*     */   private static FallenTreeFeatureConfig.Builder fallenOak() {
/* 141 */     return fallen(Blocks.OAK_LOG, 4, 7).stumpDecorators((List<TreeDecorator>)ImmutableList.of(TrunkVineTreeDecorator.INSTANCE));
/*     */   }
/*     */   
/*     */   private static FallenTreeFeatureConfig.Builder fallenBirch(int maxLength) {
/* 145 */     return fallen(Blocks.BIRCH_LOG, 5, maxLength);
/*     */   }
/*     */   
/*     */   private static FallenTreeFeatureConfig.Builder fallenJungle() {
/* 149 */     return fallen(Blocks.JUNGLE_LOG, 4, 11).stumpDecorators((List<TreeDecorator>)ImmutableList.of(TrunkVineTreeDecorator.INSTANCE));
/*     */   }
/*     */   
/*     */   private static FallenTreeFeatureConfig.Builder fallenSpruce() {
/* 153 */     return fallen(Blocks.SPRUCE_LOG, 6, 10);
/*     */   }
/*     */   
/*     */   private static FallenTreeFeatureConfig.Builder fallen(Block log, int minLength, int maxLength) {
/* 157 */     return (new FallenTreeFeatureConfig.Builder((BlockStateProvider)BlockStateProvider.of(log), (IntProvider)UniformIntProvider.create(minLength, maxLength)))
/*     */       
/* 159 */       .logDecorators((List<TreeDecorator>)ImmutableList.of(new AttachedToLogsTreeDecorator(0.1F, (BlockStateProvider)new WeightedBlockStateProvider(
/*     */ 
/*     */               
/* 162 */               Pool.builder().add(Blocks.RED_MUSHROOM.getDefaultState(), 2).add(Blocks.BROWN_MUSHROOM.getDefaultState(), 1)), 
/* 163 */             List.of(Direction.UP))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static TreeFeatureConfig.Builder birch() {
/* 170 */     return builder(Blocks.BIRCH_LOG, Blocks.BIRCH_LEAVES, 5, 2, 0, 2).ignoreVines();
/*     */   }
/*     */   
/*     */   private static TreeFeatureConfig.Builder superBirch() {
/* 174 */     return builder(Blocks.BIRCH_LOG, Blocks.BIRCH_LEAVES, 5, 2, 6, 2).ignoreVines();
/*     */   }
/*     */   
/*     */   private static TreeFeatureConfig.Builder jungle() {
/* 178 */     return builder(Blocks.JUNGLE_LOG, Blocks.JUNGLE_LEAVES, 4, 8, 0, 2);
/*     */   }
/*     */   
/*     */   private static TreeFeatureConfig.Builder fancyOak() {
/* 182 */     return (new TreeFeatureConfig.Builder(
/* 183 */         (BlockStateProvider)BlockStateProvider.of(Blocks.OAK_LOG), (TrunkPlacer)new LargeOakTrunkPlacer(3, 11, 0), 
/*     */         
/* 185 */         (BlockStateProvider)BlockStateProvider.of(Blocks.OAK_LEAVES), (FoliagePlacer)new LargeOakFoliagePlacer(
/* 186 */           (IntProvider)ConstantIntProvider.create(2), (IntProvider)ConstantIntProvider.create(4), 4), (FeatureSize)new TwoLayersFeatureSize(0, 0, 0, 
/* 187 */           OptionalInt.of(4))))
/*     */       
/* 189 */       .ignoreVines();
/*     */   }
/*     */   
/*     */   private static TreeFeatureConfig.Builder cherry() {
/* 193 */     return (new TreeFeatureConfig.Builder(
/* 194 */         (BlockStateProvider)BlockStateProvider.of(Blocks.CHERRY_LOG), (TrunkPlacer)new CherryTrunkPlacer(7, 1, 0, (IntProvider)new WeightedListIntProvider(
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 200 */             Pool.builder().add(ConstantIntProvider.create(1), 1).add(ConstantIntProvider.create(2), 1).add(ConstantIntProvider.create(3), 1).build()), 
/*     */           
/* 202 */           (IntProvider)UniformIntProvider.create(2, 4), 
/* 203 */           UniformIntProvider.create(-4, -3), 
/* 204 */           (IntProvider)UniformIntProvider.create(-1, 0)), 
/*     */         
/* 206 */         (BlockStateProvider)BlockStateProvider.of(Blocks.CHERRY_LEAVES), (FoliagePlacer)new CherryFoliagePlacer(
/* 207 */           (IntProvider)ConstantIntProvider.create(4), (IntProvider)ConstantIntProvider.create(0), (IntProvider)ConstantIntProvider.create(5), 0.25F, 0.5F, 0.16666667F, 0.33333334F), (FeatureSize)new TwoLayersFeatureSize(1, 0, 2)))
/*     */ 
/*     */       
/* 210 */       .ignoreVines();
/*     */   }
/*     */   
/*     */   public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> featureRegisterable) {
/* 214 */     RegistryEntryLookup<Block> registryEntryLookup = featureRegisterable.getRegistryLookup(RegistryKeys.BLOCK);
/*     */     
/* 216 */     BlockPredicate blockPredicate = BlockPredicate.matchingBlocks(new Block[] { Blocks.OAK_SAPLING, Blocks.SPRUCE_SAPLING, Blocks.BIRCH_SAPLING, Blocks.JUNGLE_SAPLING, Blocks.ACACIA_SAPLING, Blocks.CHERRY_SAPLING, Blocks.DARK_OAK_SAPLING, Blocks.PALE_OAK_SAPLING, Blocks.MANGROVE_PROPAGULE, Blocks.DANDELION, Blocks.TORCHFLOWER, Blocks.POPPY, Blocks.BLUE_ORCHID, Blocks.ALLIUM, Blocks.AZURE_BLUET, Blocks.RED_TULIP, Blocks.ORANGE_TULIP, Blocks.WHITE_TULIP, Blocks.PINK_TULIP, Blocks.OXEYE_DAISY, Blocks.CORNFLOWER, Blocks.WITHER_ROSE, Blocks.LILY_OF_THE_VALLEY, Blocks.BROWN_MUSHROOM, Blocks.RED_MUSHROOM, Blocks.WHEAT, Blocks.SUGAR_CANE, Blocks.ATTACHED_PUMPKIN_STEM, Blocks.ATTACHED_MELON_STEM, Blocks.PUMPKIN_STEM, Blocks.MELON_STEM, Blocks.LILY_PAD, Blocks.NETHER_WART, Blocks.COCOA, Blocks.CARROTS, Blocks.POTATOES, Blocks.CHORUS_PLANT, Blocks.CHORUS_FLOWER, Blocks.TORCHFLOWER_CROP, Blocks.PITCHER_CROP, Blocks.BEETROOTS, Blocks.SWEET_BERRY_BUSH, Blocks.WARPED_FUNGUS, Blocks.CRIMSON_FUNGUS, Blocks.WEEPING_VINES, Blocks.WEEPING_VINES_PLANT, Blocks.TWISTING_VINES, Blocks.TWISTING_VINES_PLANT, Blocks.CAVE_VINES, Blocks.CAVE_VINES_PLANT, Blocks.SPORE_BLOSSOM, Blocks.AZALEA, Blocks.FLOWERING_AZALEA, Blocks.MOSS_CARPET, Blocks.PINK_PETALS, Blocks.WILDFLOWERS, Blocks.BIG_DRIPLEAF, Blocks.BIG_DRIPLEAF_STEM, Blocks.SMALL_DRIPLEAF });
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
/* 276 */     ConfiguredFeatures.register(featureRegisterable, CRIMSON_FUNGUS, Feature.HUGE_FUNGUS, new HugeFungusFeatureConfig(Blocks.CRIMSON_NYLIUM
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 281 */           .getDefaultState(), Blocks.CRIMSON_STEM
/* 282 */           .getDefaultState(), Blocks.NETHER_WART_BLOCK
/* 283 */           .getDefaultState(), Blocks.SHROOMLIGHT
/* 284 */           .getDefaultState(), blockPredicate, false));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 289 */     ConfiguredFeatures.register(featureRegisterable, CRIMSON_FUNGUS_PLANTED, Feature.HUGE_FUNGUS, new HugeFungusFeatureConfig(Blocks.CRIMSON_NYLIUM
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 294 */           .getDefaultState(), Blocks.CRIMSON_STEM
/* 295 */           .getDefaultState(), Blocks.NETHER_WART_BLOCK
/* 296 */           .getDefaultState(), Blocks.SHROOMLIGHT
/* 297 */           .getDefaultState(), blockPredicate, true));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 302 */     ConfiguredFeatures.register(featureRegisterable, WARPED_FUNGUS, Feature.HUGE_FUNGUS, new HugeFungusFeatureConfig(Blocks.WARPED_NYLIUM
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 307 */           .getDefaultState(), Blocks.WARPED_STEM
/* 308 */           .getDefaultState(), Blocks.WARPED_WART_BLOCK
/* 309 */           .getDefaultState(), Blocks.SHROOMLIGHT
/* 310 */           .getDefaultState(), blockPredicate, false));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 315 */     ConfiguredFeatures.register(featureRegisterable, WARPED_FUNGUS_PLANTED, Feature.HUGE_FUNGUS, new HugeFungusFeatureConfig(Blocks.WARPED_NYLIUM
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 320 */           .getDefaultState(), Blocks.WARPED_STEM
/* 321 */           .getDefaultState(), Blocks.WARPED_WART_BLOCK
/* 322 */           .getDefaultState(), Blocks.SHROOMLIGHT
/* 323 */           .getDefaultState(), blockPredicate, true));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 328 */     ConfiguredFeatures.register(featureRegisterable, HUGE_BROWN_MUSHROOM, Feature.HUGE_BROWN_MUSHROOM, new HugeMushroomFeatureConfig(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 333 */           (BlockStateProvider)BlockStateProvider.of((BlockState)((BlockState)Blocks.BROWN_MUSHROOM_BLOCK.getDefaultState().with((Property)MushroomBlock.UP, Boolean.valueOf(true))).with((Property)MushroomBlock.DOWN, Boolean.valueOf(false))), 
/* 334 */           (BlockStateProvider)BlockStateProvider.of((BlockState)((BlockState)Blocks.MUSHROOM_STEM.getDefaultState().with((Property)MushroomBlock.UP, Boolean.valueOf(false))).with((Property)MushroomBlock.DOWN, Boolean.valueOf(false))), 3));
/*     */ 
/*     */ 
/*     */     
/* 338 */     ConfiguredFeatures.register(featureRegisterable, HUGE_RED_MUSHROOM, Feature.HUGE_RED_MUSHROOM, new HugeMushroomFeatureConfig(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 343 */           (BlockStateProvider)BlockStateProvider.of((BlockState)Blocks.RED_MUSHROOM_BLOCK.getDefaultState().with((Property)MushroomBlock.DOWN, Boolean.valueOf(false))), 
/* 344 */           (BlockStateProvider)BlockStateProvider.of((BlockState)((BlockState)Blocks.MUSHROOM_STEM.getDefaultState().with((Property)MushroomBlock.UP, Boolean.valueOf(false))).with((Property)MushroomBlock.DOWN, Boolean.valueOf(false))), 2));
/*     */ 
/*     */ 
/*     */     
/* 348 */     BeehiveTreeDecorator beehiveTreeDecorator = new BeehiveTreeDecorator(0.002F);
/* 349 */     BeehiveTreeDecorator beehiveTreeDecorator2 = new BeehiveTreeDecorator(0.01F);
/* 350 */     BeehiveTreeDecorator beehiveTreeDecorator3 = new BeehiveTreeDecorator(0.02F);
/* 351 */     BeehiveTreeDecorator beehiveTreeDecorator4 = new BeehiveTreeDecorator(0.05F);
/* 352 */     BeehiveTreeDecorator beehiveTreeDecorator5 = new BeehiveTreeDecorator(1.0F);
/*     */     
/* 354 */     PlaceOnGroundTreeDecorator placeOnGroundTreeDecorator = new PlaceOnGroundTreeDecorator(96, 4, 2, (BlockStateProvider)new WeightedBlockStateProvider(VegetationConfiguredFeatures.leafLitter(1, 3)));
/*     */ 
/*     */     
/* 357 */     PlaceOnGroundTreeDecorator placeOnGroundTreeDecorator2 = new PlaceOnGroundTreeDecorator(150, 2, 2, (BlockStateProvider)new WeightedBlockStateProvider(VegetationConfiguredFeatures.leafLitter(1, 4)));
/*     */     
/* 359 */     ConfiguredFeatures.register(featureRegisterable, OAK, Feature.TREE, oak().build());
/* 360 */     ConfiguredFeatures.register(featureRegisterable, DARK_OAK, Feature.TREE, darkOak().ignoreVines().build());
/* 361 */     ConfiguredFeatures.register(featureRegisterable, PALE_OAK, Feature.TREE, (new TreeFeatureConfig.Builder(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 366 */           (BlockStateProvider)BlockStateProvider.of(Blocks.PALE_OAK_LOG), (TrunkPlacer)new DarkOakTrunkPlacer(6, 2, 1), 
/*     */           
/* 368 */           (BlockStateProvider)BlockStateProvider.of(Blocks.PALE_OAK_LEAVES), (FoliagePlacer)new DarkOakFoliagePlacer(
/* 369 */             (IntProvider)ConstantIntProvider.create(0), (IntProvider)ConstantIntProvider.create(0)), (FeatureSize)new ThreeLayersFeatureSize(1, 1, 0, 1, 2, 
/* 370 */             OptionalInt.empty())))
/*     */         
/* 372 */         .decorators((List<TreeDecorator>)ImmutableList.of(new PaleMossTreeDecorator(0.15F, 0.4F, 0.8F)))
/* 373 */         .ignoreVines()
/* 374 */         .build());
/*     */     
/* 376 */     ConfiguredFeatures.register(featureRegisterable, PALE_OAK_BONEMEAL, Feature.TREE, (new TreeFeatureConfig.Builder(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 381 */           (BlockStateProvider)BlockStateProvider.of(Blocks.PALE_OAK_LOG), (TrunkPlacer)new DarkOakTrunkPlacer(6, 2, 1), 
/*     */           
/* 383 */           (BlockStateProvider)BlockStateProvider.of(Blocks.PALE_OAK_LEAVES), (FoliagePlacer)new DarkOakFoliagePlacer(
/* 384 */             (IntProvider)ConstantIntProvider.create(0), (IntProvider)ConstantIntProvider.create(0)), (FeatureSize)new ThreeLayersFeatureSize(1, 1, 0, 1, 2, 
/* 385 */             OptionalInt.empty())))
/*     */         
/* 387 */         .ignoreVines()
/* 388 */         .build());
/*     */     
/* 390 */     ConfiguredFeatures.register(featureRegisterable, PALE_OAK_CREAKING, Feature.TREE, (new TreeFeatureConfig.Builder(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 395 */           (BlockStateProvider)BlockStateProvider.of(Blocks.PALE_OAK_LOG), (TrunkPlacer)new DarkOakTrunkPlacer(6, 2, 1), 
/*     */           
/* 397 */           (BlockStateProvider)BlockStateProvider.of(Blocks.PALE_OAK_LEAVES), (FoliagePlacer)new DarkOakFoliagePlacer(
/* 398 */             (IntProvider)ConstantIntProvider.create(0), (IntProvider)ConstantIntProvider.create(0)), (FeatureSize)new ThreeLayersFeatureSize(1, 1, 0, 1, 2, 
/* 399 */             OptionalInt.empty())))
/*     */         
/* 401 */         .decorators((List<TreeDecorator>)ImmutableList.of(new PaleMossTreeDecorator(0.15F, 0.4F, 0.8F), new CreakingHeartTreeDecorator(1.0F)))
/* 402 */         .ignoreVines()
/* 403 */         .build());
/*     */     
/* 405 */     ConfiguredFeatures.register(featureRegisterable, BIRCH, Feature.TREE, birch().build());
/* 406 */     ConfiguredFeatures.register(featureRegisterable, ACACIA, Feature.TREE, (new TreeFeatureConfig.Builder(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 411 */           (BlockStateProvider)BlockStateProvider.of(Blocks.ACACIA_LOG), (TrunkPlacer)new ForkingTrunkPlacer(5, 2, 2), 
/*     */           
/* 413 */           (BlockStateProvider)BlockStateProvider.of(Blocks.ACACIA_LEAVES), (FoliagePlacer)new AcaciaFoliagePlacer(
/* 414 */             (IntProvider)ConstantIntProvider.create(2), (IntProvider)ConstantIntProvider.create(0)), (FeatureSize)new TwoLayersFeatureSize(1, 0, 2)))
/*     */ 
/*     */         
/* 417 */         .ignoreVines()
/* 418 */         .build());
/*     */     
/* 420 */     ConfiguredFeatures.register(featureRegisterable, CHERRY, Feature.TREE, cherry().build());
/* 421 */     ConfiguredFeatures.register(featureRegisterable, CHERRY_BEES_005, Feature.TREE, cherry().decorators((List)List.of(beehiveTreeDecorator4)).build());
/* 422 */     ConfiguredFeatures.register(featureRegisterable, SPRUCE, Feature.TREE, (new TreeFeatureConfig.Builder(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 427 */           (BlockStateProvider)BlockStateProvider.of(Blocks.SPRUCE_LOG), (TrunkPlacer)new StraightTrunkPlacer(5, 2, 1), 
/*     */           
/* 429 */           (BlockStateProvider)BlockStateProvider.of(Blocks.SPRUCE_LEAVES), (FoliagePlacer)new SpruceFoliagePlacer(
/* 430 */             (IntProvider)UniformIntProvider.create(2, 3), (IntProvider)UniformIntProvider.create(0, 2), (IntProvider)UniformIntProvider.create(1, 2)), (FeatureSize)new TwoLayersFeatureSize(2, 0, 2)))
/*     */ 
/*     */         
/* 433 */         .ignoreVines()
/* 434 */         .build());
/*     */     
/* 436 */     ConfiguredFeatures.register(featureRegisterable, PINE, Feature.TREE, (new TreeFeatureConfig.Builder(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 441 */           (BlockStateProvider)BlockStateProvider.of(Blocks.SPRUCE_LOG), (TrunkPlacer)new StraightTrunkPlacer(6, 4, 0), 
/*     */           
/* 443 */           (BlockStateProvider)BlockStateProvider.of(Blocks.SPRUCE_LEAVES), (FoliagePlacer)new PineFoliagePlacer(
/* 444 */             (IntProvider)ConstantIntProvider.create(1), (IntProvider)ConstantIntProvider.create(1), (IntProvider)UniformIntProvider.create(3, 4)), (FeatureSize)new TwoLayersFeatureSize(2, 0, 2)))
/*     */ 
/*     */         
/* 447 */         .ignoreVines()
/* 448 */         .build());
/*     */     
/* 450 */     ConfiguredFeatures.register(featureRegisterable, JUNGLE_TREE, Feature.TREE, 
/*     */ 
/*     */ 
/*     */         
/* 454 */         jungle()
/* 455 */         .decorators((List<TreeDecorator>)ImmutableList.of(new CocoaTreeDecorator(0.2F), TrunkVineTreeDecorator.INSTANCE, new LeavesVineTreeDecorator(0.25F)))
/* 456 */         .ignoreVines()
/* 457 */         .build());
/*     */     
/* 459 */     ConfiguredFeatures.register(featureRegisterable, FANCY_OAK, Feature.TREE, fancyOak().build());
/* 460 */     ConfiguredFeatures.register(featureRegisterable, JUNGLE_TREE_NO_VINE, Feature.TREE, jungle().ignoreVines().build());
/* 461 */     ConfiguredFeatures.register(featureRegisterable, MEGA_JUNGLE_TREE, Feature.TREE, (new TreeFeatureConfig.Builder(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 466 */           (BlockStateProvider)BlockStateProvider.of(Blocks.JUNGLE_LOG), (TrunkPlacer)new MegaJungleTrunkPlacer(10, 2, 19), 
/*     */           
/* 468 */           (BlockStateProvider)BlockStateProvider.of(Blocks.JUNGLE_LEAVES), (FoliagePlacer)new JungleFoliagePlacer(
/* 469 */             (IntProvider)ConstantIntProvider.create(2), (IntProvider)ConstantIntProvider.create(0), 2), (FeatureSize)new TwoLayersFeatureSize(1, 1, 2)))
/*     */ 
/*     */         
/* 472 */         .decorators((List<TreeDecorator>)ImmutableList.of(TrunkVineTreeDecorator.INSTANCE, new LeavesVineTreeDecorator(0.25F)))
/* 473 */         .build());
/*     */     
/* 475 */     ConfiguredFeatures.register(featureRegisterable, MEGA_SPRUCE, Feature.TREE, (new TreeFeatureConfig.Builder(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 480 */           (BlockStateProvider)BlockStateProvider.of(Blocks.SPRUCE_LOG), (TrunkPlacer)new GiantTrunkPlacer(13, 2, 14), 
/*     */           
/* 482 */           (BlockStateProvider)BlockStateProvider.of(Blocks.SPRUCE_LEAVES), (FoliagePlacer)new MegaPineFoliagePlacer(
/* 483 */             (IntProvider)ConstantIntProvider.create(0), (IntProvider)ConstantIntProvider.create(0), (IntProvider)UniformIntProvider.create(13, 17)), (FeatureSize)new TwoLayersFeatureSize(1, 1, 2)))
/*     */ 
/*     */         
/* 486 */         .decorators((List<TreeDecorator>)ImmutableList.of(new AlterGroundTreeDecorator((BlockStateProvider)BlockStateProvider.of(Blocks.PODZOL))))
/* 487 */         .build());
/*     */     
/* 489 */     ConfiguredFeatures.register(featureRegisterable, MEGA_PINE, Feature.TREE, (new TreeFeatureConfig.Builder(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 494 */           (BlockStateProvider)BlockStateProvider.of(Blocks.SPRUCE_LOG), (TrunkPlacer)new GiantTrunkPlacer(13, 2, 14), 
/*     */           
/* 496 */           (BlockStateProvider)BlockStateProvider.of(Blocks.SPRUCE_LEAVES), (FoliagePlacer)new MegaPineFoliagePlacer(
/* 497 */             (IntProvider)ConstantIntProvider.create(0), (IntProvider)ConstantIntProvider.create(0), (IntProvider)UniformIntProvider.create(3, 7)), (FeatureSize)new TwoLayersFeatureSize(1, 1, 2)))
/*     */ 
/*     */         
/* 500 */         .decorators((List<TreeDecorator>)ImmutableList.of(new AlterGroundTreeDecorator((BlockStateProvider)BlockStateProvider.of(Blocks.PODZOL))))
/* 501 */         .build());
/*     */     
/* 503 */     ConfiguredFeatures.register(featureRegisterable, SUPER_BIRCH_BEES_0002, Feature.TREE, superBirch().decorators((List<TreeDecorator>)ImmutableList.of(beehiveTreeDecorator)).build());
/* 504 */     ConfiguredFeatures.register(featureRegisterable, SUPER_BIRCH_BEES, Feature.TREE, superBirch().decorators((List<TreeDecorator>)ImmutableList.of(beehiveTreeDecorator5)).build());
/* 505 */     ConfiguredFeatures.register(featureRegisterable, SWAMP_OAK, Feature.TREE, 
/*     */ 
/*     */ 
/*     */         
/* 509 */         builder(Blocks.OAK_LOG, Blocks.OAK_LEAVES, 5, 3, 0, 3).decorators((List<TreeDecorator>)ImmutableList.of(new LeavesVineTreeDecorator(0.25F))).build());
/*     */     
/* 511 */     ConfiguredFeatures.register(featureRegisterable, JUNGLE_BUSH, Feature.TREE, (new TreeFeatureConfig.Builder(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 516 */           (BlockStateProvider)BlockStateProvider.of(Blocks.JUNGLE_LOG), (TrunkPlacer)new StraightTrunkPlacer(1, 0, 0), 
/*     */           
/* 518 */           (BlockStateProvider)BlockStateProvider.of(Blocks.OAK_LEAVES), (FoliagePlacer)new BushFoliagePlacer(
/* 519 */             (IntProvider)ConstantIntProvider.create(2), (IntProvider)ConstantIntProvider.create(1), 2), (FeatureSize)new TwoLayersFeatureSize(0, 0, 0)))
/*     */ 
/*     */         
/* 522 */         .build());
/*     */     
/* 524 */     ConfiguredFeatures.register(featureRegisterable, AZALEA_TREE, Feature.TREE, (new TreeFeatureConfig.Builder(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 529 */           (BlockStateProvider)BlockStateProvider.of(Blocks.OAK_LOG), (TrunkPlacer)new BendingTrunkPlacer(4, 2, 0, 3, 
/* 530 */             (IntProvider)UniformIntProvider.create(1, 2)), (BlockStateProvider)new WeightedBlockStateProvider(
/*     */             
/* 532 */             Pool.builder().add(Blocks.AZALEA_LEAVES.getDefaultState(), 3).add(Blocks.FLOWERING_AZALEA_LEAVES.getDefaultState(), 1)), (FoliagePlacer)new RandomSpreadFoliagePlacer(
/*     */             
/* 534 */             (IntProvider)ConstantIntProvider.create(3), (IntProvider)ConstantIntProvider.create(0), (IntProvider)ConstantIntProvider.create(2), 50), (FeatureSize)new TwoLayersFeatureSize(1, 0, 1)))
/*     */ 
/*     */         
/* 537 */         .dirtProvider((BlockStateProvider)BlockStateProvider.of(Blocks.ROOTED_DIRT))
/* 538 */         .forceDirt()
/* 539 */         .build());
/*     */     
/* 541 */     ConfiguredFeatures.register(featureRegisterable, MANGROVE, Feature.TREE, (new TreeFeatureConfig.Builder(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 546 */           (BlockStateProvider)BlockStateProvider.of(Blocks.MANGROVE_LOG), (TrunkPlacer)new UpwardsBranchingTrunkPlacer(2, 1, 4, 
/*     */             
/* 548 */             (IntProvider)UniformIntProvider.create(1, 4), 0.5F, (IntProvider)UniformIntProvider.create(0, 1), (RegistryEntryList)registryEntryLookup.getOrThrow(BlockTags.MANGROVE_LOGS_CAN_GROW_THROUGH)), 
/*     */           
/* 550 */           (BlockStateProvider)BlockStateProvider.of(Blocks.MANGROVE_LEAVES), (FoliagePlacer)new RandomSpreadFoliagePlacer(
/* 551 */             (IntProvider)ConstantIntProvider.create(3), (IntProvider)ConstantIntProvider.create(0), (IntProvider)ConstantIntProvider.create(2), 70), 
/* 552 */           (Optional)Optional.of(new MangroveRootPlacer(
/*     */               
/* 554 */               (IntProvider)UniformIntProvider.create(1, 3), 
/* 555 */               (BlockStateProvider)BlockStateProvider.of(Blocks.MANGROVE_ROOTS), 
/* 556 */               Optional.of(new AboveRootPlacement((BlockStateProvider)BlockStateProvider.of(Blocks.MOSS_CARPET), 0.5F)), new MangroveRootPlacement((RegistryEntryList)registryEntryLookup
/*     */                 
/* 558 */                 .getOrThrow(BlockTags.MANGROVE_ROOTS_CAN_GROW_THROUGH), 
/* 559 */                 (RegistryEntryList)RegistryEntryList.of(Block::getRegistryEntry, (Object[])new Block[] { Blocks.MUD, Blocks.MUDDY_MANGROVE_ROOTS
/* 560 */                   }), (BlockStateProvider)BlockStateProvider.of(Blocks.MUDDY_MANGROVE_ROOTS), 8, 15, 0.2F))), (FeatureSize)new TwoLayersFeatureSize(2, 0, 2)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 570 */         .decorators((List)List.of(new LeavesVineTreeDecorator(0.125F), new AttachedToLeavesTreeDecorator(0.14F, 1, 0, (BlockStateProvider)new RandomizedIntBlockStateProvider(
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 577 */                 (BlockStateProvider)BlockStateProvider.of((BlockState)Blocks.MANGROVE_PROPAGULE.getDefaultState().with((Property)PropaguleBlock.HANGING, Boolean.valueOf(true))), PropaguleBlock.AGE, 
/*     */                 
/* 579 */                 (IntProvider)UniformIntProvider.create(0, 4)), 2, 
/*     */ 
/*     */               
/* 582 */               List.of(Direction.DOWN)), beehiveTreeDecorator2))
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 587 */         .ignoreVines()
/* 588 */         .build());
/*     */     
/* 590 */     ConfiguredFeatures.register(featureRegisterable, TALL_MANGROVE, Feature.TREE, (new TreeFeatureConfig.Builder(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 595 */           (BlockStateProvider)BlockStateProvider.of(Blocks.MANGROVE_LOG), (TrunkPlacer)new UpwardsBranchingTrunkPlacer(4, 1, 9, 
/*     */             
/* 597 */             (IntProvider)UniformIntProvider.create(1, 6), 0.5F, (IntProvider)UniformIntProvider.create(0, 1), (RegistryEntryList)registryEntryLookup.getOrThrow(BlockTags.MANGROVE_LOGS_CAN_GROW_THROUGH)), 
/*     */           
/* 599 */           (BlockStateProvider)BlockStateProvider.of(Blocks.MANGROVE_LEAVES), (FoliagePlacer)new RandomSpreadFoliagePlacer(
/* 600 */             (IntProvider)ConstantIntProvider.create(3), (IntProvider)ConstantIntProvider.create(0), (IntProvider)ConstantIntProvider.create(2), 70), 
/* 601 */           (Optional)Optional.of(new MangroveRootPlacer(
/*     */               
/* 603 */               (IntProvider)UniformIntProvider.create(3, 7), 
/* 604 */               (BlockStateProvider)BlockStateProvider.of(Blocks.MANGROVE_ROOTS), 
/* 605 */               Optional.of(new AboveRootPlacement((BlockStateProvider)BlockStateProvider.of(Blocks.MOSS_CARPET), 0.5F)), new MangroveRootPlacement((RegistryEntryList)registryEntryLookup
/*     */                 
/* 607 */                 .getOrThrow(BlockTags.MANGROVE_ROOTS_CAN_GROW_THROUGH), 
/* 608 */                 (RegistryEntryList)RegistryEntryList.of(Block::getRegistryEntry, (Object[])new Block[] { Blocks.MUD, Blocks.MUDDY_MANGROVE_ROOTS
/* 609 */                   }), (BlockStateProvider)BlockStateProvider.of(Blocks.MUDDY_MANGROVE_ROOTS), 8, 15, 0.2F))), (FeatureSize)new TwoLayersFeatureSize(3, 0, 2)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 619 */         .decorators((List)List.of(new LeavesVineTreeDecorator(0.125F), new AttachedToLeavesTreeDecorator(0.14F, 1, 0, (BlockStateProvider)new RandomizedIntBlockStateProvider(
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 626 */                 (BlockStateProvider)BlockStateProvider.of((BlockState)Blocks.MANGROVE_PROPAGULE.getDefaultState().with((Property)PropaguleBlock.HANGING, Boolean.valueOf(true))), PropaguleBlock.AGE, 
/*     */                 
/* 628 */                 (IntProvider)UniformIntProvider.create(0, 4)), 2, 
/*     */ 
/*     */               
/* 631 */               List.of(Direction.DOWN)), beehiveTreeDecorator2))
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 636 */         .ignoreVines()
/* 637 */         .build());
/*     */     
/* 639 */     ConfiguredFeatures.register(featureRegisterable, OAK_BEES_0002, Feature.TREE, 
/*     */ 
/*     */ 
/*     */         
/* 643 */         oak().decorators((List)List.of(beehiveTreeDecorator, placeOnGroundTreeDecorator, placeOnGroundTreeDecorator2)).build());
/*     */     
/* 645 */     ConfiguredFeatures.register(featureRegisterable, OAK_BEES_002, Feature.TREE, oak().decorators((List)List.of(beehiveTreeDecorator3)).build());
/* 646 */     ConfiguredFeatures.register(featureRegisterable, OAK_BEES_005, Feature.TREE, oak().decorators((List)List.of(beehiveTreeDecorator4)).build());
/* 647 */     ConfiguredFeatures.register(featureRegisterable, BIRCH_BEES_0002, Feature.TREE, birch().decorators((List)List.of(beehiveTreeDecorator)).build());
/* 648 */     ConfiguredFeatures.register(featureRegisterable, BIRCH_BEES_0002_LEAF_LITTER, Feature.TREE, 
/*     */ 
/*     */ 
/*     */         
/* 652 */         birch().decorators((List)List.of(beehiveTreeDecorator, placeOnGroundTreeDecorator, placeOnGroundTreeDecorator2)).build());
/*     */     
/* 654 */     ConfiguredFeatures.register(featureRegisterable, BIRCH_BEES_002, Feature.TREE, birch().decorators((List)List.of(beehiveTreeDecorator3)).build());
/* 655 */     ConfiguredFeatures.register(featureRegisterable, BIRCH_BEES_005, Feature.TREE, birch().decorators((List)List.of(beehiveTreeDecorator4)).build());
/* 656 */     ConfiguredFeatures.register(featureRegisterable, FANCY_OAK_BEES_0002, Feature.TREE, 
/*     */ 
/*     */ 
/*     */         
/* 660 */         fancyOak().decorators((List)List.of(beehiveTreeDecorator, placeOnGroundTreeDecorator, placeOnGroundTreeDecorator2)).build());
/*     */     
/* 662 */     ConfiguredFeatures.register(featureRegisterable, FANCY_OAK_BEES_002, Feature.TREE, fancyOak().decorators((List)List.of(beehiveTreeDecorator3)).build());
/* 663 */     ConfiguredFeatures.register(featureRegisterable, FANCY_OAK_BEES_005, Feature.TREE, fancyOak().decorators((List)List.of(beehiveTreeDecorator4)).build());
/* 664 */     ConfiguredFeatures.register(featureRegisterable, FANCY_OAK_BEES, Feature.TREE, fancyOak().decorators((List)List.of(beehiveTreeDecorator5)).build());
/* 665 */     ConfiguredFeatures.register(featureRegisterable, OAK_LEAF_LITTER, Feature.TREE, 
/* 666 */         oak().decorators((List<TreeDecorator>)ImmutableList.of(placeOnGroundTreeDecorator, placeOnGroundTreeDecorator2)).build());
/*     */     
/* 668 */     ConfiguredFeatures.register(featureRegisterable, DARK_OAK_LEAF_LITTER, Feature.TREE, 
/*     */ 
/*     */ 
/*     */         
/* 672 */         darkOak().ignoreVines().decorators((List<TreeDecorator>)ImmutableList.of(placeOnGroundTreeDecorator, placeOnGroundTreeDecorator2)).build());
/*     */     
/* 674 */     ConfiguredFeatures.register(featureRegisterable, BIRCH_LEAF_LITTER, Feature.TREE, 
/* 675 */         birch().decorators((List<TreeDecorator>)ImmutableList.of(placeOnGroundTreeDecorator, placeOnGroundTreeDecorator2)).build());
/*     */     
/* 677 */     ConfiguredFeatures.register(featureRegisterable, FANCY_OAK_LEAF_LITTER, Feature.TREE, 
/* 678 */         fancyOak().decorators((List)List.of(placeOnGroundTreeDecorator, placeOnGroundTreeDecorator2)).build());
/*     */     
/* 680 */     ConfiguredFeatures.register(featureRegisterable, FALLEN_OAK_TREE, Feature.FALLEN_TREE, fallenOak().build());
/* 681 */     ConfiguredFeatures.register(featureRegisterable, FALLEN_BIRCH_TREE, Feature.FALLEN_TREE, fallenBirch(8).build());
/* 682 */     ConfiguredFeatures.register(featureRegisterable, FALLEN_SUPER_BIRCH_TREE, Feature.FALLEN_TREE, fallenBirch(15).build());
/* 683 */     ConfiguredFeatures.register(featureRegisterable, FALLEN_JUNGLE_TREE, Feature.FALLEN_TREE, fallenJungle().build());
/* 684 */     ConfiguredFeatures.register(featureRegisterable, FALLEN_SPRUCE_TREE, Feature.FALLEN_TREE, fallenSpruce().build());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\TreeConfiguredFeatures.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */