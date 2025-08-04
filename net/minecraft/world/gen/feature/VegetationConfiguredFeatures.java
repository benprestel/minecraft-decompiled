/*     */ package net.minecraft.world.gen.feature;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.FlowerbedBlock;
/*     */ import net.minecraft.block.LeafLitterBlock;
/*     */ import net.minecraft.block.SweetBerryBushBlock;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.registry.Registerable;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.IntProperty;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.collection.Pool;
/*     */ import net.minecraft.util.dynamic.Range;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.VerticalSurfaceType;
/*     */ import net.minecraft.util.math.intprovider.BiasedToBottomIntProvider;
/*     */ import net.minecraft.util.math.intprovider.ConstantIntProvider;
/*     */ import net.minecraft.util.math.intprovider.IntProvider;
/*     */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*     */ import net.minecraft.util.math.intprovider.WeightedListIntProvider;
/*     */ import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
/*     */ import net.minecraft.world.gen.ProbabilityConfig;
/*     */ import net.minecraft.world.gen.blockpredicate.BlockPredicate;
/*     */ import net.minecraft.world.gen.placementmodifier.BlockFilterPlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.PlacementModifier;
/*     */ import net.minecraft.world.gen.stateprovider.BlockStateProvider;
/*     */ import net.minecraft.world.gen.stateprovider.DualNoiseBlockStateProvider;
/*     */ import net.minecraft.world.gen.stateprovider.NoiseBlockStateProvider;
/*     */ import net.minecraft.world.gen.stateprovider.NoiseThresholdBlockStateProvider;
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
/*     */ public class VegetationConfiguredFeatures
/*     */ {
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> BAMBOO_NO_PODZOL = ConfiguredFeatures.of("bamboo_no_podzol");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> BAMBOO_SOME_PODZOL = ConfiguredFeatures.of("bamboo_some_podzol");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> VINES = ConfiguredFeatures.of("vines");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> PATCH_BROWN_MUSHROOM = ConfiguredFeatures.of("patch_brown_mushroom");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> PATCH_RED_MUSHROOM = ConfiguredFeatures.of("patch_red_mushroom");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> PATCH_SUNFLOWER = ConfiguredFeatures.of("patch_sunflower");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> PATCH_PUMPKIN = ConfiguredFeatures.of("patch_pumpkin");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> PATCH_BERRY_BUSH = ConfiguredFeatures.of("patch_berry_bush");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> PATCH_TAIGA_GRASS = ConfiguredFeatures.of("patch_taiga_grass");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> PATCH_GRASS = ConfiguredFeatures.of("patch_grass");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> PATCH_GRASS_MEADOW = ConfiguredFeatures.of("patch_grass_meadow");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> PATCH_GRASS_JUNGLE = ConfiguredFeatures.of("patch_grass_jungle");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> SINGLE_PIECE_OF_GRASS = ConfiguredFeatures.of("single_piece_of_grass");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> PATCH_DEAD_BUSH = ConfiguredFeatures.of("patch_dead_bush");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> PATCH_DRY_GRASS = ConfiguredFeatures.of("patch_dry_grass");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> PATCH_MELON = ConfiguredFeatures.of("patch_melon");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> PATCH_WATERLILY = ConfiguredFeatures.of("patch_waterlily");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> PATCH_TALL_GRASS = ConfiguredFeatures.of("patch_tall_grass");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> PATCH_LARGE_FERN = ConfiguredFeatures.of("patch_large_fern");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> PATCH_BUSH = ConfiguredFeatures.of("patch_bush");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> PATCH_LEAF_LITTER = ConfiguredFeatures.of("patch_leaf_litter");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> PATCH_FIREFLY_BUSH = ConfiguredFeatures.of("patch_firefly_bush");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> PATCH_CACTUS = ConfiguredFeatures.of("patch_cactus");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> PATCH_SUGAR_CANE = ConfiguredFeatures.of("patch_sugar_cane");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> FLOWER_DEFAULT = ConfiguredFeatures.of("flower_default");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> FLOWER_FLOWER_FOREST = ConfiguredFeatures.of("flower_flower_forest");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> FLOWER_SWAMP = ConfiguredFeatures.of("flower_swamp");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> FLOWER_PLAIN = ConfiguredFeatures.of("flower_plain");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> FLOWER_MEADOW = ConfiguredFeatures.of("flower_meadow");
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> FLOWER_CHERRY = ConfiguredFeatures.of("flower_cherry");
/*     */   
/*     */   private static RandomPatchFeatureConfig createRandomPatchFeatureConfig(BlockStateProvider block, int tries) {
/* 104 */     return ConfiguredFeatures.createRandomPatchFeatureConfig(tries, PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig(block)));
/*     */   }
/*     */   public static final RegistryKey<ConfiguredFeature<?, ?>> FLOWER_PALE_GARDEN = ConfiguredFeatures.of("flower_pale_garden"); public static final RegistryKey<ConfiguredFeature<?, ?>> WILDFLOWERS_BIRCH_FOREST = ConfiguredFeatures.of("wildflowers_birch_forest"); public static final RegistryKey<ConfiguredFeature<?, ?>> WILDFLOWERS_MEADOW = ConfiguredFeatures.of("wildflowers_meadow"); public static final RegistryKey<ConfiguredFeature<?, ?>> FOREST_FLOWERS = ConfiguredFeatures.of("forest_flowers"); public static final RegistryKey<ConfiguredFeature<?, ?>> PALE_FOREST_FLOWERS = ConfiguredFeatures.of("pale_forest_flowers"); public static final RegistryKey<ConfiguredFeature<?, ?>> DARK_FOREST_VEGETATION = ConfiguredFeatures.of("dark_forest_vegetation"); public static final RegistryKey<ConfiguredFeature<?, ?>> PALE_GARDEN_VEGETATION = ConfiguredFeatures.of("pale_garden_vegetation"); public static final RegistryKey<ConfiguredFeature<?, ?>> PALE_MOSS_VEGETATION = ConfiguredFeatures.of("pale_moss_vegetation"); public static final RegistryKey<ConfiguredFeature<?, ?>> PALE_MOSS_PATCH = ConfiguredFeatures.of("pale_moss_patch"); public static final RegistryKey<ConfiguredFeature<?, ?>> PALE_MOSS_PATCH_BONEMEAL = ConfiguredFeatures.of("pale_moss_patch_bonemeal"); public static final RegistryKey<ConfiguredFeature<?, ?>> TREES_FLOWER_FOREST = ConfiguredFeatures.of("trees_flower_forest"); public static final RegistryKey<ConfiguredFeature<?, ?>> MEADOW_TREES = ConfiguredFeatures.of("meadow_trees"); public static final RegistryKey<ConfiguredFeature<?, ?>> TREES_TAIGA = ConfiguredFeatures.of("trees_taiga"); public static final RegistryKey<ConfiguredFeature<?, ?>> TREES_BADLANDS = ConfiguredFeatures.of("trees_badlands"); public static final RegistryKey<ConfiguredFeature<?, ?>> TREES_GROVE = ConfiguredFeatures.of("trees_grove"); public static final RegistryKey<ConfiguredFeature<?, ?>> TREES_SAVANNA = ConfiguredFeatures.of("trees_savanna"); public static final RegistryKey<ConfiguredFeature<?, ?>> TREES_SNOWY = ConfiguredFeatures.of("trees_snowy"); public static final RegistryKey<ConfiguredFeature<?, ?>> TREES_BIRCH = ConfiguredFeatures.of("trees_birch"); public static final RegistryKey<ConfiguredFeature<?, ?>> BIRCH_TALL = ConfiguredFeatures.of("birch_tall"); public static final RegistryKey<ConfiguredFeature<?, ?>> TREES_WINDSWEPT_HILLS = ConfiguredFeatures.of("trees_windswept_hills"); public static final RegistryKey<ConfiguredFeature<?, ?>> TREES_WATER = ConfiguredFeatures.of("trees_water"); public static final RegistryKey<ConfiguredFeature<?, ?>> TREES_BIRCH_AND_OAK = ConfiguredFeatures.of("trees_birch_and_oak_leaf_litter"); public static final RegistryKey<ConfiguredFeature<?, ?>> TREES_PLAINS = ConfiguredFeatures.of("trees_plains"); public static final RegistryKey<ConfiguredFeature<?, ?>> TREES_SPARSE_JUNGLE = ConfiguredFeatures.of("trees_sparse_jungle"); public static final RegistryKey<ConfiguredFeature<?, ?>> TREES_OLD_GROWTH_SPRUCE_TAIGA = ConfiguredFeatures.of("trees_old_growth_spruce_taiga"); public static final RegistryKey<ConfiguredFeature<?, ?>> TREES_OLD_GROWTH_PINE_TAIGA = ConfiguredFeatures.of("trees_old_growth_pine_taiga"); public static final RegistryKey<ConfiguredFeature<?, ?>> TREES_JUNGLE = ConfiguredFeatures.of("trees_jungle"); public static final RegistryKey<ConfiguredFeature<?, ?>> BAMBOO_VEGETATION = ConfiguredFeatures.of("bamboo_vegetation"); public static final RegistryKey<ConfiguredFeature<?, ?>> MUSHROOM_ISLAND_VEGETATION = ConfiguredFeatures.of("mushroom_island_vegetation"); public static final RegistryKey<ConfiguredFeature<?, ?>> MANGROVE_VEGETATION = ConfiguredFeatures.of("mangrove_vegetation"); private static final float FALLEN_TREE_RARITY = 80.0F;
/*     */   public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> featureRegisterable) {
/* 108 */     RegistryEntryLookup<ConfiguredFeature<?, ?>> registryEntryLookup = featureRegisterable.getRegistryLookup(RegistryKeys.CONFIGURED_FEATURE);
/* 109 */     RegistryEntry.Reference reference1 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.HUGE_BROWN_MUSHROOM);
/* 110 */     RegistryEntry.Reference reference2 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.HUGE_RED_MUSHROOM);
/* 111 */     RegistryEntry.Reference reference3 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.FANCY_OAK_BEES_005);
/* 112 */     RegistryEntry.Reference reference4 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.OAK_BEES_005);
/* 113 */     RegistryEntry.Reference reference5 = registryEntryLookup.getOrThrow(PATCH_GRASS_JUNGLE);
/* 114 */     RegistryEntryLookup<PlacedFeature> registryEntryLookup2 = featureRegisterable.getRegistryLookup(RegistryKeys.PLACED_FEATURE);
/* 115 */     RegistryEntry.Reference reference6 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.PALE_OAK_CHECKED);
/* 116 */     RegistryEntry.Reference reference7 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.PALE_OAK_CREAKING_CHECKED);
/* 117 */     RegistryEntry.Reference reference8 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.FANCY_OAK_CHECKED);
/* 118 */     RegistryEntry.Reference reference9 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.BIRCH_BEES_002);
/* 119 */     RegistryEntry.Reference reference10 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.FANCY_OAK_BEES_002);
/* 120 */     RegistryEntry.Reference reference11 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.FANCY_OAK_BEES);
/* 121 */     RegistryEntry.Reference reference12 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.PINE_CHECKED);
/* 122 */     RegistryEntry.Reference reference13 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.SPRUCE_CHECKED);
/* 123 */     RegistryEntry.Reference reference14 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.PINE_ON_SNOW);
/* 124 */     RegistryEntry.Reference reference15 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.ACACIA_CHECKED);
/* 125 */     RegistryEntry.Reference reference16 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.SUPER_BIRCH_BEES_0002);
/* 126 */     RegistryEntry.Reference reference17 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.BIRCH_BEES_0002);
/* 127 */     RegistryEntry.Reference reference18 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.BIRCH_BEES_002_LEAF_LITTER);
/* 128 */     RegistryEntry.Reference reference19 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.FANCY_OAK_BEES_0002);
/* 129 */     RegistryEntry.Reference reference20 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.JUNGLE_BUSH);
/* 130 */     RegistryEntry.Reference reference21 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.MEGA_SPRUCE_CHECKED);
/* 131 */     RegistryEntry.Reference reference22 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.MEGA_PINE_CHECKED);
/* 132 */     RegistryEntry.Reference reference23 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.MEGA_JUNGLE_TREE_CHECKED);
/* 133 */     RegistryEntry.Reference reference24 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.TALL_MANGROVE_CHECKED);
/* 134 */     RegistryEntry.Reference reference25 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.OAK_CHECKED);
/* 135 */     RegistryEntry.Reference reference26 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.OAK_BEES_002);
/* 136 */     RegistryEntry.Reference reference27 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.SUPER_BIRCH_BEES);
/* 137 */     RegistryEntry.Reference reference28 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.SPRUCE_ON_SNOW);
/* 138 */     RegistryEntry.Reference reference29 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.OAK_BEES_0002);
/* 139 */     RegistryEntry.Reference reference30 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.JUNGLE_TREE);
/* 140 */     RegistryEntry.Reference reference31 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.MANGROVE_CHECKED);
/* 141 */     RegistryEntry.Reference reference32 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.OAK_LEAF_LITTER);
/* 142 */     RegistryEntry.Reference reference33 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.DARK_OAK_LEAF_LITTER);
/* 143 */     RegistryEntry.Reference reference34 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.BIRCH_LEAF_LITTER);
/* 144 */     RegistryEntry.Reference reference35 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.FANCY_OAK_LEAF_LITTER);
/* 145 */     RegistryEntry.Reference reference36 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.FALLEN_OAK_TREE);
/* 146 */     RegistryEntry.Reference reference37 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.FALLEN_BIRCH_TREE);
/* 147 */     RegistryEntry.Reference reference38 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.FALLEN_SUPER_BIRCH_TREE);
/* 148 */     RegistryEntry.Reference reference39 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.FALLEN_JUNGLE_TREE);
/* 149 */     RegistryEntry.Reference reference40 = registryEntryLookup2.getOrThrow(TreePlacedFeatures.FALLEN_SPRUCE_TREE);
/* 150 */     ConfiguredFeatures.register(featureRegisterable, BAMBOO_NO_PODZOL, Feature.BAMBOO, new ProbabilityConfig(0.0F));
/* 151 */     ConfiguredFeatures.register(featureRegisterable, BAMBOO_SOME_PODZOL, Feature.BAMBOO, new ProbabilityConfig(0.2F));
/* 152 */     ConfiguredFeatures.register(featureRegisterable, VINES, Feature.VINES);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 157 */     ConfiguredFeatures.register(featureRegisterable, PATCH_BROWN_MUSHROOM, Feature.RANDOM_PATCH, ConfiguredFeatures.createRandomPatchFeatureConfig(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig((BlockStateProvider)BlockStateProvider.of(Blocks.BROWN_MUSHROOM))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 163 */     ConfiguredFeatures.register(featureRegisterable, PATCH_RED_MUSHROOM, Feature.RANDOM_PATCH, ConfiguredFeatures.createRandomPatchFeatureConfig(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig((BlockStateProvider)BlockStateProvider.of(Blocks.RED_MUSHROOM))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 169 */     ConfiguredFeatures.register(featureRegisterable, PATCH_SUNFLOWER, Feature.RANDOM_PATCH, ConfiguredFeatures.createRandomPatchFeatureConfig(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig((BlockStateProvider)BlockStateProvider.of(Blocks.SUNFLOWER))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 175 */     ConfiguredFeatures.register(featureRegisterable, PATCH_PUMPKIN, Feature.RANDOM_PATCH, ConfiguredFeatures.createRandomPatchFeatureConfig(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig(
/* 176 */             (BlockStateProvider)BlockStateProvider.of(Blocks.PUMPKIN)), List.of(Blocks.GRASS_BLOCK)));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 183 */     ConfiguredFeatures.register(featureRegisterable, PATCH_BERRY_BUSH, Feature.RANDOM_PATCH, ConfiguredFeatures.createRandomPatchFeatureConfig(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig(
/*     */             
/* 185 */             (BlockStateProvider)BlockStateProvider.of((BlockState)Blocks.SWEET_BERRY_BUSH.getDefaultState().with((Property)SweetBerryBushBlock.AGE, Integer.valueOf(3)))), 
/* 186 */           List.of(Blocks.GRASS_BLOCK)));
/*     */ 
/*     */     
/* 189 */     ConfiguredFeatures.register(featureRegisterable, PATCH_TAIGA_GRASS, Feature.RANDOM_PATCH, 
/*     */ 
/*     */ 
/*     */         
/* 193 */         createRandomPatchFeatureConfig((BlockStateProvider)new WeightedBlockStateProvider(
/* 194 */             Pool.builder().add(Blocks.SHORT_GRASS.getDefaultState(), 1).add(Blocks.FERN.getDefaultState(), 4)), 32));
/*     */ 
/*     */     
/* 197 */     ConfiguredFeatures.register(featureRegisterable, PATCH_GRASS, Feature.RANDOM_PATCH, 
/* 198 */         createRandomPatchFeatureConfig((BlockStateProvider)BlockStateProvider.of(Blocks.SHORT_GRASS), 32));
/*     */     
/* 200 */     ConfiguredFeatures.register(featureRegisterable, PATCH_GRASS_MEADOW, Feature.RANDOM_PATCH, 
/* 201 */         createRandomPatchFeatureConfig((BlockStateProvider)BlockStateProvider.of(Blocks.SHORT_GRASS), 16));
/*     */     
/* 203 */     ConfiguredFeatures.register(featureRegisterable, PATCH_LEAF_LITTER, Feature.RANDOM_PATCH, 
/*     */ 
/*     */ 
/*     */         
/* 207 */         ConfiguredFeatures.createRandomPatchFeatureConfig(32, 
/*     */           
/* 209 */           PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig((BlockStateProvider)new WeightedBlockStateProvider(
/*     */                 
/* 211 */                 leafLitter(1, 3))), 
/* 212 */             BlockPredicate.bothOf(BlockPredicate.IS_AIR, BlockPredicate.matchingBlocks(Direction.DOWN.getVector(), new Block[] { Blocks.GRASS_BLOCK })))));
/*     */ 
/*     */ 
/*     */     
/* 216 */     ConfiguredFeatures.register(featureRegisterable, PATCH_GRASS_JUNGLE, Feature.RANDOM_PATCH, new RandomPatchFeatureConfig(32, 7, 3, 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 224 */           PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig((BlockStateProvider)new WeightedBlockStateProvider(
/*     */ 
/*     */                 
/* 227 */                 Pool.builder().add(Blocks.SHORT_GRASS.getDefaultState(), 3).add(Blocks.FERN.getDefaultState(), 1))), 
/*     */             
/* 229 */             BlockPredicate.bothOf(BlockPredicate.IS_AIR, BlockPredicate.not(BlockPredicate.matchingBlocks(Direction.DOWN.getVector(), new Block[] { Blocks.PODZOL }))))));
/*     */ 
/*     */ 
/*     */     
/* 233 */     ConfiguredFeatures.register(featureRegisterable, SINGLE_PIECE_OF_GRASS, Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig(
/* 234 */           (BlockStateProvider)BlockStateProvider.of(Blocks.SHORT_GRASS.getDefaultState())));
/*     */     
/* 236 */     ConfiguredFeatures.register(featureRegisterable, PATCH_DEAD_BUSH, Feature.RANDOM_PATCH, 
/* 237 */         createRandomPatchFeatureConfig((BlockStateProvider)BlockStateProvider.of(Blocks.DEAD_BUSH), 4));
/*     */     
/* 239 */     ConfiguredFeatures.register(featureRegisterable, PATCH_DRY_GRASS, Feature.RANDOM_PATCH, 
/*     */ 
/*     */ 
/*     */         
/* 243 */         createRandomPatchFeatureConfig((BlockStateProvider)new WeightedBlockStateProvider(
/* 244 */             Pool.builder().add(Blocks.SHORT_DRY_GRASS.getDefaultState(), 1).add(Blocks.TALL_DRY_GRASS.getDefaultState(), 1)), 64));
/*     */ 
/*     */ 
/*     */     
/* 248 */     ConfiguredFeatures.register(featureRegisterable, PATCH_MELON, Feature.RANDOM_PATCH, new RandomPatchFeatureConfig(64, 7, 3, 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 256 */           PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig(
/*     */               
/* 258 */               (BlockStateProvider)BlockStateProvider.of(Blocks.MELON)), 
/* 259 */             BlockPredicate.allOf(new BlockPredicate[] { BlockPredicate.replaceable(), BlockPredicate.noFluid(), BlockPredicate.matchingBlocks(Direction.DOWN.getVector(), new Block[] { Blocks.GRASS_BLOCK }) }))));
/*     */ 
/*     */ 
/*     */     
/* 263 */     ConfiguredFeatures.register(featureRegisterable, PATCH_WATERLILY, Feature.RANDOM_PATCH, new RandomPatchFeatureConfig(10, 7, 3, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 268 */           PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig((BlockStateProvider)BlockStateProvider.of(Blocks.LILY_PAD)))));
/*     */ 
/*     */     
/* 271 */     ConfiguredFeatures.register(featureRegisterable, PATCH_TALL_GRASS, Feature.RANDOM_PATCH, 
/*     */ 
/*     */ 
/*     */         
/* 275 */         ConfiguredFeatures.createRandomPatchFeatureConfig(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig((BlockStateProvider)BlockStateProvider.of(Blocks.TALL_GRASS))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 281 */     ConfiguredFeatures.register(featureRegisterable, PATCH_LARGE_FERN, Feature.RANDOM_PATCH, ConfiguredFeatures.createRandomPatchFeatureConfig(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig((BlockStateProvider)BlockStateProvider.of(Blocks.LARGE_FERN))));
/*     */     
/* 283 */     ConfiguredFeatures.register(featureRegisterable, PATCH_BUSH, Feature.RANDOM_PATCH, new RandomPatchFeatureConfig(24, 5, 3, 
/*     */ 
/*     */ 
/*     */           
/* 287 */           PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig((BlockStateProvider)BlockStateProvider.of(Blocks.BUSH)))));
/*     */     
/* 289 */     ConfiguredFeatures.register(featureRegisterable, PATCH_CACTUS, Feature.RANDOM_PATCH, 
/*     */ 
/*     */ 
/*     */         
/* 293 */         ConfiguredFeatures.createRandomPatchFeatureConfig(10, 
/*     */           
/* 295 */           PlacedFeatures.createEntry(Feature.BLOCK_COLUMN, new BlockColumnFeatureConfig(
/*     */ 
/*     */               
/* 298 */               List.of(
/* 299 */                 BlockColumnFeatureConfig.createLayer((IntProvider)BiasedToBottomIntProvider.create(1, 3), (BlockStateProvider)BlockStateProvider.of(Blocks.CACTUS)), 
/* 300 */                 BlockColumnFeatureConfig.createLayer((IntProvider)new WeightedListIntProvider(
/* 301 */                     Pool.builder().add(ConstantIntProvider.create(0), 3).add(ConstantIntProvider.create(1), 1).build()), 
/* 302 */                   (BlockStateProvider)BlockStateProvider.of(Blocks.CACTUS_FLOWER))), Direction.UP, BlockPredicate.IS_AIR, false), new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 309 */               (PlacementModifier)BlockFilterPlacementModifier.of(
/* 310 */                 BlockPredicate.bothOf(BlockPredicate.IS_AIR, BlockPredicate.wouldSurvive(Blocks.CACTUS.getDefaultState(), (Vec3i)BlockPos.ORIGIN)))
/*     */             })));
/*     */ 
/*     */ 
/*     */     
/* 315 */     ConfiguredFeatures.register(featureRegisterable, PATCH_SUGAR_CANE, Feature.RANDOM_PATCH, new RandomPatchFeatureConfig(20, 4, 0, 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 323 */           PlacedFeatures.createEntry(Feature.BLOCK_COLUMN, 
/*     */             
/* 325 */             BlockColumnFeatureConfig.create((IntProvider)BiasedToBottomIntProvider.create(2, 4), (BlockStateProvider)BlockStateProvider.of(Blocks.SUGAR_CANE)), new PlacementModifier[] {
/* 326 */               (PlacementModifier)wouldSurviveNearWaterModifier(Blocks.SUGAR_CANE)
/*     */             })));
/*     */ 
/*     */     
/* 330 */     ConfiguredFeatures.register(featureRegisterable, PATCH_FIREFLY_BUSH, Feature.RANDOM_PATCH, new RandomPatchFeatureConfig(20, 4, 3, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 335 */           PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig((BlockStateProvider)BlockStateProvider.of(Blocks.FIREFLY_BUSH)))));
/*     */ 
/*     */     
/* 338 */     ConfiguredFeatures.register(featureRegisterable, FLOWER_DEFAULT, Feature.FLOWER, 
/*     */ 
/*     */ 
/*     */         
/* 342 */         createRandomPatchFeatureConfig((BlockStateProvider)new WeightedBlockStateProvider(
/* 343 */             Pool.builder().add(Blocks.POPPY.getDefaultState(), 2).add(Blocks.DANDELION.getDefaultState(), 1)), 64));
/*     */ 
/*     */     
/* 346 */     ConfiguredFeatures.register(featureRegisterable, FLOWER_FLOWER_FOREST, Feature.FLOWER, new RandomPatchFeatureConfig(96, 6, 2, 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 354 */           PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig((BlockStateProvider)new NoiseBlockStateProvider(2345L, new DoublePerlinNoiseSampler.NoiseParameters(0, 1.0D, new double[0]), 0.020833334F, 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 361 */                 List.of(new BlockState[] { 
/* 362 */                     Blocks.DANDELION.getDefaultState(), Blocks.POPPY
/* 363 */                     .getDefaultState(), Blocks.ALLIUM
/* 364 */                     .getDefaultState(), Blocks.AZURE_BLUET
/* 365 */                     .getDefaultState(), Blocks.RED_TULIP
/* 366 */                     .getDefaultState(), Blocks.ORANGE_TULIP
/* 367 */                     .getDefaultState(), Blocks.WHITE_TULIP
/* 368 */                     .getDefaultState(), Blocks.PINK_TULIP
/* 369 */                     .getDefaultState(), Blocks.OXEYE_DAISY
/* 370 */                     .getDefaultState(), Blocks.CORNFLOWER
/* 371 */                     .getDefaultState(), Blocks.LILY_OF_THE_VALLEY
/* 372 */                     .getDefaultState() }))))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 379 */     ConfiguredFeatures.register(featureRegisterable, FLOWER_SWAMP, Feature.FLOWER, new RandomPatchFeatureConfig(64, 6, 2, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 384 */           PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig((BlockStateProvider)BlockStateProvider.of(Blocks.BLUE_ORCHID)))));
/*     */ 
/*     */     
/* 387 */     ConfiguredFeatures.register(featureRegisterable, FLOWER_PLAIN, Feature.FLOWER, new RandomPatchFeatureConfig(64, 6, 2, 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 395 */           PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig((BlockStateProvider)new NoiseThresholdBlockStateProvider(2345L, new DoublePerlinNoiseSampler.NoiseParameters(0, 1.0D, new double[0]), 0.005F, -0.8F, 0.33333334F, Blocks.DANDELION
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 404 */                 .getDefaultState(), 
/* 405 */                 List.of(Blocks.ORANGE_TULIP
/* 406 */                   .getDefaultState(), Blocks.RED_TULIP.getDefaultState(), Blocks.PINK_TULIP.getDefaultState(), Blocks.WHITE_TULIP.getDefaultState()), 
/*     */                 
/* 408 */                 List.of(Blocks.POPPY.getDefaultState(), Blocks.AZURE_BLUET.getDefaultState(), Blocks.OXEYE_DAISY.getDefaultState(), Blocks.CORNFLOWER.getDefaultState()))))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 414 */     ConfiguredFeatures.register(featureRegisterable, FLOWER_MEADOW, Feature.FLOWER, new RandomPatchFeatureConfig(96, 6, 2, 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 422 */           PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig((BlockStateProvider)new DualNoiseBlockStateProvider(new Range(
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                   
/* 432 */                   Integer.valueOf(1), Integer.valueOf(3)), new DoublePerlinNoiseSampler.NoiseParameters(-10, 1.0D, new double[0]), 1.0F, 2345L, new DoublePerlinNoiseSampler.NoiseParameters(-3, 1.0D, new double[0]), 1.0F, List.of(Blocks.TALL_GRASS
/* 433 */                   .getDefaultState(), Blocks.ALLIUM
/* 434 */                   .getDefaultState(), Blocks.POPPY
/* 435 */                   .getDefaultState(), Blocks.AZURE_BLUET
/* 436 */                   .getDefaultState(), Blocks.DANDELION
/* 437 */                   .getDefaultState(), Blocks.CORNFLOWER
/* 438 */                   .getDefaultState(), Blocks.OXEYE_DAISY
/* 439 */                   .getDefaultState(), Blocks.SHORT_GRASS
/* 440 */                   .getDefaultState()))))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 447 */     ConfiguredFeatures.register(featureRegisterable, FLOWER_CHERRY, Feature.FLOWER, new RandomPatchFeatureConfig(96, 6, 2, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 452 */           PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig((BlockStateProvider)new WeightedBlockStateProvider(flowerbed(Blocks.PINK_PETALS))))));
/*     */ 
/*     */     
/* 455 */     ConfiguredFeatures.register(featureRegisterable, WILDFLOWERS_BIRCH_FOREST, Feature.FLOWER, new RandomPatchFeatureConfig(64, 6, 2, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 460 */           PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig((BlockStateProvider)new WeightedBlockStateProvider(flowerbed(Blocks.WILDFLOWERS))))));
/*     */ 
/*     */     
/* 463 */     ConfiguredFeatures.register(featureRegisterable, WILDFLOWERS_MEADOW, Feature.FLOWER, new RandomPatchFeatureConfig(8, 6, 2, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 468 */           PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig((BlockStateProvider)new WeightedBlockStateProvider(flowerbed(Blocks.WILDFLOWERS))))));
/*     */ 
/*     */     
/* 471 */     ConfiguredFeatures.register(featureRegisterable, FLOWER_PALE_GARDEN, Feature.FLOWER, new RandomPatchFeatureConfig(1, 0, 0, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 476 */           PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig((BlockStateProvider)BlockStateProvider.of(Blocks.CLOSED_EYEBLOSSOM), true))));
/*     */ 
/*     */     
/* 479 */     ConfiguredFeatures.register(featureRegisterable, FOREST_FLOWERS, Feature.SIMPLE_RANDOM_SELECTOR, new SimpleRandomFeatureConfig(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 484 */           (RegistryEntryList<PlacedFeature>)RegistryEntryList.of(new RegistryEntry[] {
/* 485 */               PlacedFeatures.createEntry(Feature.RANDOM_PATCH, 
/*     */                 
/* 487 */                 ConfiguredFeatures.createRandomPatchFeatureConfig(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig((BlockStateProvider)BlockStateProvider.of(Blocks.LILAC))), new PlacementModifier[0]), 
/*     */               
/* 489 */               PlacedFeatures.createEntry(Feature.RANDOM_PATCH, 
/*     */                 
/* 491 */                 ConfiguredFeatures.createRandomPatchFeatureConfig(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig((BlockStateProvider)BlockStateProvider.of(Blocks.ROSE_BUSH))), new PlacementModifier[0]), 
/*     */               
/* 493 */               PlacedFeatures.createEntry(Feature.RANDOM_PATCH, 
/*     */                 
/* 495 */                 ConfiguredFeatures.createRandomPatchFeatureConfig(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig((BlockStateProvider)BlockStateProvider.of(Blocks.PEONY))), new PlacementModifier[0]), 
/*     */               
/* 497 */               PlacedFeatures.createEntry(Feature.NO_BONEMEAL_FLOWER, 
/*     */                 
/* 499 */                 ConfiguredFeatures.createRandomPatchFeatureConfig(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig((BlockStateProvider)BlockStateProvider.of(Blocks.LILY_OF_THE_VALLEY))), new PlacementModifier[0])
/*     */             })));
/*     */ 
/*     */ 
/*     */     
/* 504 */     ConfiguredFeatures.register(featureRegisterable, PALE_FOREST_FLOWERS, Feature.RANDOM_PATCH, 
/*     */ 
/*     */ 
/*     */         
/* 508 */         ConfiguredFeatures.createRandomPatchFeatureConfig(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig((BlockStateProvider)BlockStateProvider.of(Blocks.CLOSED_EYEBLOSSOM), true)));
/*     */     
/* 510 */     ConfiguredFeatures.register(featureRegisterable, DARK_FOREST_VEGETATION, Feature.RANDOM_SELECTOR, new RandomFeatureConfig(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 515 */           List.of(new RandomFeatureEntry(
/* 516 */               PlacedFeatures.createEntry((RegistryEntry<ConfiguredFeature<?, ?>>)reference1, new PlacementModifier[0]), 0.025F), new RandomFeatureEntry(
/* 517 */               PlacedFeatures.createEntry((RegistryEntry<ConfiguredFeature<?, ?>>)reference2, new PlacementModifier[0]), 0.05F), new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference33, 0.6666667F), new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference37, 0.0025F), new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference34, 0.2F), new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference36, 0.0125F), new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference35, 0.1F)), (RegistryEntry<PlacedFeature>)reference32));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 527 */     ConfiguredFeatures.register(featureRegisterable, PALE_GARDEN_VEGETATION, Feature.RANDOM_SELECTOR, new RandomFeatureConfig(
/*     */ 
/*     */ 
/*     */           
/* 531 */           List.of(new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference7, 0.1F), new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference6, 0.9F)), (RegistryEntry<PlacedFeature>)reference6));
/*     */     
/* 533 */     ConfiguredFeatures.register(featureRegisterable, PALE_MOSS_VEGETATION, Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig((BlockStateProvider)new WeightedBlockStateProvider(
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 539 */             Pool.builder()
/* 540 */             .add(Blocks.PALE_MOSS_CARPET.getDefaultState(), 25)
/* 541 */             .add(Blocks.SHORT_GRASS.getDefaultState(), 25)
/* 542 */             .add(Blocks.TALL_GRASS.getDefaultState(), 10))));
/*     */ 
/*     */ 
/*     */     
/* 546 */     ConfiguredFeatures.register(featureRegisterable, PALE_MOSS_PATCH, Feature.VEGETATION_PATCH, new VegetationPatchFeatureConfig(BlockTags.MOSS_REPLACEABLE, 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 552 */           (BlockStateProvider)BlockStateProvider.of(Blocks.PALE_MOSS_BLOCK), 
/* 553 */           PlacedFeatures.createEntry((RegistryEntry<ConfiguredFeature<?, ?>>)registryEntryLookup.getOrThrow(PALE_MOSS_VEGETATION), new PlacementModifier[0]), VerticalSurfaceType.FLOOR, 
/*     */           
/* 555 */           (IntProvider)ConstantIntProvider.create(1), 0.0F, 5, 0.3F, 
/*     */ 
/*     */ 
/*     */           
/* 559 */           (IntProvider)UniformIntProvider.create(2, 4), 0.75F));
/*     */ 
/*     */ 
/*     */     
/* 563 */     ConfiguredFeatures.register(featureRegisterable, PALE_MOSS_PATCH_BONEMEAL, Feature.VEGETATION_PATCH, new VegetationPatchFeatureConfig(BlockTags.MOSS_REPLACEABLE, 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 569 */           (BlockStateProvider)BlockStateProvider.of(Blocks.PALE_MOSS_BLOCK), 
/* 570 */           PlacedFeatures.createEntry((RegistryEntry<ConfiguredFeature<?, ?>>)registryEntryLookup.getOrThrow(PALE_MOSS_VEGETATION), new PlacementModifier[0]), VerticalSurfaceType.FLOOR, 
/*     */           
/* 572 */           (IntProvider)ConstantIntProvider.create(1), 0.0F, 5, 0.6F, 
/*     */ 
/*     */ 
/*     */           
/* 576 */           (IntProvider)UniformIntProvider.create(1, 2), 0.75F));
/*     */ 
/*     */ 
/*     */     
/* 580 */     ConfiguredFeatures.register(featureRegisterable, TREES_FLOWER_FOREST, Feature.RANDOM_SELECTOR, new RandomFeatureConfig(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 585 */           List.of(new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference37, 0.0025F), new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference9, 0.2F), new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference10, 0.1F)), (RegistryEntry<PlacedFeature>)reference26));
/*     */ 
/*     */ 
/*     */     
/* 589 */     ConfiguredFeatures.register(featureRegisterable, MEADOW_TREES, Feature.RANDOM_SELECTOR, new RandomFeatureConfig(
/* 590 */           List.of(new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference11, 0.5F)), (RegistryEntry<PlacedFeature>)reference27));
/*     */     
/* 592 */     ConfiguredFeatures.register(featureRegisterable, TREES_TAIGA, Feature.RANDOM_SELECTOR, new RandomFeatureConfig(
/*     */ 
/*     */ 
/*     */           
/* 596 */           List.of(new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference12, 0.33333334F), new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference40, 0.0125F)), (RegistryEntry<PlacedFeature>)reference13));
/*     */     
/* 598 */     ConfiguredFeatures.register(featureRegisterable, TREES_BADLANDS, Feature.RANDOM_SELECTOR, new RandomFeatureConfig(
/*     */ 
/*     */ 
/*     */           
/* 602 */           List.of(new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference36, 0.0125F)), (RegistryEntry<PlacedFeature>)reference32));
/*     */     
/* 604 */     ConfiguredFeatures.register(featureRegisterable, TREES_GROVE, Feature.RANDOM_SELECTOR, new RandomFeatureConfig(
/*     */ 
/*     */ 
/*     */           
/* 608 */           List.of(new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference14, 0.33333334F)), (RegistryEntry<PlacedFeature>)reference28));
/*     */     
/* 610 */     ConfiguredFeatures.register(featureRegisterable, TREES_SAVANNA, Feature.RANDOM_SELECTOR, new RandomFeatureConfig(
/*     */ 
/*     */ 
/*     */           
/* 614 */           List.of(new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference15, 0.8F), new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference36, 0.0125F)), (RegistryEntry<PlacedFeature>)reference25));
/*     */     
/* 616 */     ConfiguredFeatures.register(featureRegisterable, TREES_SNOWY, Feature.RANDOM_SELECTOR, new RandomFeatureConfig(
/*     */ 
/*     */ 
/*     */           
/* 620 */           List.of(new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference40, 0.0125F)), (RegistryEntry<PlacedFeature>)reference13));
/*     */     
/* 622 */     ConfiguredFeatures.register(featureRegisterable, TREES_BIRCH, Feature.RANDOM_SELECTOR, new RandomFeatureConfig(
/*     */ 
/*     */ 
/*     */           
/* 626 */           List.of(new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference37, 0.0125F)), (RegistryEntry<PlacedFeature>)reference17));
/*     */     
/* 628 */     ConfiguredFeatures.register(featureRegisterable, BIRCH_TALL, Feature.RANDOM_SELECTOR, new RandomFeatureConfig(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 633 */           List.of(new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference38, 0.00625F), new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference16, 0.5F), new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference37, 0.0125F)), (RegistryEntry<PlacedFeature>)reference17));
/*     */ 
/*     */ 
/*     */     
/* 637 */     ConfiguredFeatures.register(featureRegisterable, TREES_WINDSWEPT_HILLS, Feature.RANDOM_SELECTOR, new RandomFeatureConfig(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 642 */           List.of(new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference40, 0.008325F), new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference13, 0.666F), new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference8, 0.1F), new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference36, 0.0125F)), (RegistryEntry<PlacedFeature>)reference25));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 651 */     ConfiguredFeatures.register(featureRegisterable, TREES_WATER, Feature.RANDOM_SELECTOR, new RandomFeatureConfig(
/* 652 */           List.of(new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference8, 0.1F)), (RegistryEntry<PlacedFeature>)reference25));
/*     */     
/* 654 */     ConfiguredFeatures.register(featureRegisterable, TREES_BIRCH_AND_OAK, Feature.RANDOM_SELECTOR, new RandomFeatureConfig(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 659 */           List.of(new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference37, 0.0025F), new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference18, 0.2F), new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference19, 0.1F), new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference36, 0.0125F)), (RegistryEntry<PlacedFeature>)reference29));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 668 */     ConfiguredFeatures.register(featureRegisterable, TREES_PLAINS, Feature.RANDOM_SELECTOR, new RandomFeatureConfig(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 673 */           List.of(new RandomFeatureEntry(PlacedFeatures.createEntry((RegistryEntry<ConfiguredFeature<?, ?>>)reference3, new PlacementModifier[0]), 0.33333334F), new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference36, 0.0125F)), 
/* 674 */           PlacedFeatures.createEntry((RegistryEntry<ConfiguredFeature<?, ?>>)reference4, new PlacementModifier[0])));
/*     */ 
/*     */     
/* 677 */     ConfiguredFeatures.register(featureRegisterable, TREES_SPARSE_JUNGLE, Feature.RANDOM_SELECTOR, new RandomFeatureConfig(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 682 */           List.of(new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference8, 0.1F), new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference20, 0.5F), new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference39, 0.0125F)), (RegistryEntry<PlacedFeature>)reference30));
/*     */ 
/*     */ 
/*     */     
/* 686 */     ConfiguredFeatures.register(featureRegisterable, TREES_OLD_GROWTH_SPRUCE_TAIGA, Feature.RANDOM_SELECTOR, new RandomFeatureConfig(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 691 */           List.of(new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference21, 0.33333334F), new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference12, 0.33333334F), new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference40, 0.0125F)), (RegistryEntry<PlacedFeature>)reference13));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 699 */     ConfiguredFeatures.register(featureRegisterable, TREES_OLD_GROWTH_PINE_TAIGA, Feature.RANDOM_SELECTOR, new RandomFeatureConfig(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 704 */           List.of(new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference21, 0.025641026F), new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference22, 0.30769232F), new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference12, 0.33333334F), new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference40, 0.0125F)), (RegistryEntry<PlacedFeature>)reference13));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 713 */     ConfiguredFeatures.register(featureRegisterable, TREES_JUNGLE, Feature.RANDOM_SELECTOR, new RandomFeatureConfig(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 718 */           List.of(new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference8, 0.1F), new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference20, 0.5F), new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference23, 0.33333334F), new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference39, 0.0125F)), (RegistryEntry<PlacedFeature>)reference30));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 727 */     ConfiguredFeatures.register(featureRegisterable, BAMBOO_VEGETATION, Feature.RANDOM_SELECTOR, new RandomFeatureConfig(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 732 */           List.of(new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference8, 0.05F), new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference20, 0.15F), new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference23, 0.7F)), 
/* 733 */           PlacedFeatures.createEntry((RegistryEntry<ConfiguredFeature<?, ?>>)reference5, new PlacementModifier[0])));
/*     */ 
/*     */     
/* 736 */     ConfiguredFeatures.register(featureRegisterable, MUSHROOM_ISLAND_VEGETATION, Feature.RANDOM_BOOLEAN_SELECTOR, new RandomBooleanFeatureConfig(
/*     */ 
/*     */ 
/*     */           
/* 740 */           PlacedFeatures.createEntry((RegistryEntry<ConfiguredFeature<?, ?>>)reference2, new PlacementModifier[0]), PlacedFeatures.createEntry((RegistryEntry<ConfiguredFeature<?, ?>>)reference1, new PlacementModifier[0])));
/*     */     
/* 742 */     ConfiguredFeatures.register(featureRegisterable, MANGROVE_VEGETATION, Feature.RANDOM_SELECTOR, new RandomFeatureConfig(
/*     */ 
/*     */ 
/*     */           
/* 746 */           List.of(new RandomFeatureEntry((RegistryEntry<PlacedFeature>)reference24, 0.85F)), (RegistryEntry<PlacedFeature>)reference31));
/*     */   }
/*     */ 
/*     */   
/*     */   private static Pool.Builder<BlockState> flowerbed(Block flowerbed) {
/* 751 */     return segmentedBlock(flowerbed, 1, 4, FlowerbedBlock.FLOWER_AMOUNT, FlowerbedBlock.HORIZONTAL_FACING);
/*     */   }
/*     */   
/*     */   public static Pool.Builder<BlockState> leafLitter(int min, int max) {
/* 755 */     return segmentedBlock(Blocks.LEAF_LITTER, min, max, LeafLitterBlock.SEGMENT_AMOUNT, LeafLitterBlock.HORIZONTAL_FACING);
/*     */   }
/*     */   
/*     */   private static Pool.Builder<BlockState> segmentedBlock(Block block, int min, int max, IntProperty amountProperty, EnumProperty<Direction> facingProperty) {
/* 759 */     Pool.Builder<BlockState> builder = Pool.builder();
/*     */     
/* 761 */     for (int i = min; i <= max; i++) {
/* 762 */       for (Direction direction : Direction.Type.HORIZONTAL) {
/* 763 */         builder.add(((BlockState)block.getDefaultState().with((Property)amountProperty, Integer.valueOf(i))).with((Property)facingProperty, (Comparable)direction), 1);
/*     */       }
/*     */     } 
/*     */     
/* 767 */     return builder;
/*     */   }
/*     */   
/*     */   public static BlockFilterPlacementModifier wouldSurviveNearWaterModifier(Block block) {
/* 771 */     return BlockFilterPlacementModifier.of(
/* 772 */         BlockPredicate.allOf(new BlockPredicate[] {
/*     */             
/* 774 */             BlockPredicate.IS_AIR, BlockPredicate.wouldSurvive(block.getDefaultState(), (Vec3i)BlockPos.ORIGIN), 
/* 775 */             BlockPredicate.anyOf(new BlockPredicate[] {
/* 776 */                 BlockPredicate.matchingFluids((Vec3i)new BlockPos(1, -1, 0), new Fluid[] { (Fluid)Fluids.WATER, (Fluid)Fluids.FLOWING_WATER
/* 777 */                   }), BlockPredicate.matchingFluids((Vec3i)new BlockPos(-1, -1, 0), new Fluid[] { (Fluid)Fluids.WATER, (Fluid)Fluids.FLOWING_WATER
/* 778 */                   }), BlockPredicate.matchingFluids((Vec3i)new BlockPos(0, -1, 1), new Fluid[] { (Fluid)Fluids.WATER, (Fluid)Fluids.FLOWING_WATER
/* 779 */                   }), BlockPredicate.matchingFluids((Vec3i)new BlockPos(0, -1, -1), new Fluid[] { (Fluid)Fluids.WATER, (Fluid)Fluids.FLOWING_WATER })
/*     */               })
/*     */           }));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\VegetationConfiguredFeatures.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */