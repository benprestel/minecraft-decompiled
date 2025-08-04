/*     */ package net.minecraft.world.gen.feature;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.registry.Registerable;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.world.gen.blockpredicate.BlockPredicate;
/*     */ import net.minecraft.world.gen.placementmodifier.BiomePlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.BlockFilterPlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.CountMultilayerPlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.EnvironmentScanPlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.PlacementModifier;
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
/*     */ public class TreePlacedFeatures
/*     */ {
/*     */   public static final RegistryKey<PlacedFeature> CRIMSON_FUNGI = PlacedFeatures.of("crimson_fungi");
/*     */   public static final RegistryKey<PlacedFeature> WARPED_FUNGI = PlacedFeatures.of("warped_fungi");
/*     */   public static final RegistryKey<PlacedFeature> OAK_CHECKED = PlacedFeatures.of("oak_checked");
/*     */   public static final RegistryKey<PlacedFeature> DARK_OAK_CHECKED = PlacedFeatures.of("dark_oak_checked");
/*     */   public static final RegistryKey<PlacedFeature> PALE_OAK_CHECKED = PlacedFeatures.of("pale_oak_checked");
/*     */   public static final RegistryKey<PlacedFeature> PALE_OAK_CREAKING_CHECKED = PlacedFeatures.of("pale_oak_creaking_checked");
/*     */   public static final RegistryKey<PlacedFeature> BIRCH_CHECKED = PlacedFeatures.of("birch_checked");
/*     */   public static final RegistryKey<PlacedFeature> ACACIA_CHECKED = PlacedFeatures.of("acacia_checked");
/*     */   public static final RegistryKey<PlacedFeature> SPRUCE_CHECKED = PlacedFeatures.of("spruce_checked");
/*     */   public static final RegistryKey<PlacedFeature> MANGROVE_CHECKED = PlacedFeatures.of("mangrove_checked");
/*     */   public static final RegistryKey<PlacedFeature> CHERRY_CHECKED = PlacedFeatures.of("cherry_checked");
/*     */   public static final RegistryKey<PlacedFeature> PINE_ON_SNOW = PlacedFeatures.of("pine_on_snow");
/*     */   public static final RegistryKey<PlacedFeature> SPRUCE_ON_SNOW = PlacedFeatures.of("spruce_on_snow");
/*     */   public static final RegistryKey<PlacedFeature> PINE_CHECKED = PlacedFeatures.of("pine_checked");
/*     */   public static final RegistryKey<PlacedFeature> JUNGLE_TREE = PlacedFeatures.of("jungle_tree");
/*     */   public static final RegistryKey<PlacedFeature> FANCY_OAK_CHECKED = PlacedFeatures.of("fancy_oak_checked");
/*     */   public static final RegistryKey<PlacedFeature> MEGA_JUNGLE_TREE_CHECKED = PlacedFeatures.of("mega_jungle_tree_checked");
/*     */   public static final RegistryKey<PlacedFeature> MEGA_SPRUCE_CHECKED = PlacedFeatures.of("mega_spruce_checked");
/*     */   public static final RegistryKey<PlacedFeature> MEGA_PINE_CHECKED = PlacedFeatures.of("mega_pine_checked");
/*     */   public static final RegistryKey<PlacedFeature> TALL_MANGROVE_CHECKED = PlacedFeatures.of("tall_mangrove_checked");
/*     */   
/*     */   public static void bootstrap(Registerable<PlacedFeature> featureRegisterable) {
/*  62 */     RegistryEntryLookup<ConfiguredFeature<?, ?>> registryEntryLookup = featureRegisterable.getRegistryLookup(RegistryKeys.CONFIGURED_FEATURE);
/*  63 */     RegistryEntry.Reference reference1 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.CRIMSON_FUNGUS);
/*  64 */     RegistryEntry.Reference reference2 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.WARPED_FUNGUS);
/*  65 */     RegistryEntry.Reference reference3 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.OAK);
/*  66 */     RegistryEntry.Reference reference4 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.DARK_OAK);
/*  67 */     RegistryEntry.Reference reference5 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.PALE_OAK);
/*  68 */     RegistryEntry.Reference reference6 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.PALE_OAK_CREAKING);
/*  69 */     RegistryEntry.Reference reference7 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.BIRCH);
/*  70 */     RegistryEntry.Reference reference8 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.ACACIA);
/*  71 */     RegistryEntry.Reference reference9 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.SPRUCE);
/*  72 */     RegistryEntry.Reference reference10 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.MANGROVE);
/*  73 */     RegistryEntry.Reference reference11 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.CHERRY);
/*  74 */     RegistryEntry.Reference reference12 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.PINE);
/*  75 */     RegistryEntry.Reference reference13 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.JUNGLE_TREE);
/*  76 */     RegistryEntry.Reference reference14 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.FANCY_OAK);
/*  77 */     RegistryEntry.Reference reference15 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.MEGA_JUNGLE_TREE);
/*  78 */     RegistryEntry.Reference reference16 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.MEGA_SPRUCE);
/*  79 */     RegistryEntry.Reference reference17 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.MEGA_PINE);
/*  80 */     RegistryEntry.Reference reference18 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.TALL_MANGROVE);
/*  81 */     RegistryEntry.Reference reference19 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.JUNGLE_BUSH);
/*  82 */     RegistryEntry.Reference reference20 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.SUPER_BIRCH_BEES_0002);
/*  83 */     RegistryEntry.Reference reference21 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.SUPER_BIRCH_BEES);
/*  84 */     RegistryEntry.Reference reference22 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.OAK_BEES_0002);
/*  85 */     RegistryEntry.Reference reference23 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.OAK_BEES_002);
/*  86 */     RegistryEntry.Reference reference24 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.BIRCH_BEES_0002);
/*  87 */     RegistryEntry.Reference reference25 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.BIRCH_BEES_0002_LEAF_LITTER);
/*  88 */     RegistryEntry.Reference reference26 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.BIRCH_BEES_002);
/*  89 */     RegistryEntry.Reference reference27 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.FANCY_OAK_BEES_0002);
/*  90 */     RegistryEntry.Reference reference28 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.FANCY_OAK_BEES_002);
/*  91 */     RegistryEntry.Reference reference29 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.FANCY_OAK_BEES);
/*  92 */     RegistryEntry.Reference reference30 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.CHERRY_BEES_005);
/*  93 */     RegistryEntry.Reference reference31 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.OAK_LEAF_LITTER);
/*  94 */     RegistryEntry.Reference reference32 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.DARK_OAK_LEAF_LITTER);
/*  95 */     RegistryEntry.Reference reference33 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.BIRCH_LEAF_LITTER);
/*  96 */     RegistryEntry.Reference reference34 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.FANCY_OAK_LEAF_LITTER);
/*  97 */     RegistryEntry.Reference reference35 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.FALLEN_OAK_TREE);
/*  98 */     RegistryEntry.Reference reference36 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.FALLEN_BIRCH_TREE);
/*  99 */     RegistryEntry.Reference reference37 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.FALLEN_SUPER_BIRCH_TREE);
/* 100 */     RegistryEntry.Reference reference38 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.FALLEN_SPRUCE_TREE);
/* 101 */     RegistryEntry.Reference reference39 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.FALLEN_JUNGLE_TREE);
/* 102 */     PlacedFeatures.register(featureRegisterable, CRIMSON_FUNGI, (RegistryEntry<ConfiguredFeature<?, ?>>)reference1, new PlacementModifier[] { (PlacementModifier)CountMultilayerPlacementModifier.of(8), (PlacementModifier)BiomePlacementModifier.of() });
/* 103 */     PlacedFeatures.register(featureRegisterable, WARPED_FUNGI, (RegistryEntry<ConfiguredFeature<?, ?>>)reference2, new PlacementModifier[] { (PlacementModifier)CountMultilayerPlacementModifier.of(8), (PlacementModifier)BiomePlacementModifier.of() });
/* 104 */     PlacedFeatures.register(featureRegisterable, OAK_CHECKED, (RegistryEntry<ConfiguredFeature<?, ?>>)reference3, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.OAK_SAPLING) });
/* 105 */     PlacedFeatures.register(featureRegisterable, DARK_OAK_CHECKED, (RegistryEntry<ConfiguredFeature<?, ?>>)reference4, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.DARK_OAK_SAPLING) });
/* 106 */     PlacedFeatures.register(featureRegisterable, PALE_OAK_CHECKED, (RegistryEntry<ConfiguredFeature<?, ?>>)reference5, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.PALE_OAK_SAPLING) });
/* 107 */     PlacedFeatures.register(featureRegisterable, PALE_OAK_CREAKING_CHECKED, (RegistryEntry<ConfiguredFeature<?, ?>>)reference6, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.PALE_OAK_SAPLING) });
/* 108 */     PlacedFeatures.register(featureRegisterable, BIRCH_CHECKED, (RegistryEntry<ConfiguredFeature<?, ?>>)reference7, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.BIRCH_SAPLING) });
/* 109 */     PlacedFeatures.register(featureRegisterable, ACACIA_CHECKED, (RegistryEntry<ConfiguredFeature<?, ?>>)reference8, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.ACACIA_SAPLING) });
/* 110 */     PlacedFeatures.register(featureRegisterable, SPRUCE_CHECKED, (RegistryEntry<ConfiguredFeature<?, ?>>)reference9, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING) });
/* 111 */     PlacedFeatures.register(featureRegisterable, MANGROVE_CHECKED, (RegistryEntry<ConfiguredFeature<?, ?>>)reference10, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.MANGROVE_PROPAGULE) });
/* 112 */     PlacedFeatures.register(featureRegisterable, CHERRY_CHECKED, (RegistryEntry<ConfiguredFeature<?, ?>>)reference11, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.CHERRY_SAPLING) });
/* 113 */     BlockPredicate blockPredicate = BlockPredicate.matchingBlocks(Direction.DOWN.getVector(), new Block[] { Blocks.SNOW_BLOCK, Blocks.POWDER_SNOW });
/* 114 */     List<PlacementModifier> list = (List)List.of(
/* 115 */         EnvironmentScanPlacementModifier.of(Direction.UP, BlockPredicate.not(BlockPredicate.matchingBlocks(new Block[] { Blocks.POWDER_SNOW }, )), 8), 
/* 116 */         BlockFilterPlacementModifier.of(blockPredicate));
/*     */     
/* 118 */     PlacedFeatures.register(featureRegisterable, PINE_ON_SNOW, (RegistryEntry<ConfiguredFeature<?, ?>>)reference12, list);
/* 119 */     PlacedFeatures.register(featureRegisterable, SPRUCE_ON_SNOW, (RegistryEntry<ConfiguredFeature<?, ?>>)reference9, list);
/* 120 */     PlacedFeatures.register(featureRegisterable, PINE_CHECKED, (RegistryEntry<ConfiguredFeature<?, ?>>)reference12, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING) });
/* 121 */     PlacedFeatures.register(featureRegisterable, JUNGLE_TREE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference13, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.JUNGLE_SAPLING) });
/* 122 */     PlacedFeatures.register(featureRegisterable, FANCY_OAK_CHECKED, (RegistryEntry<ConfiguredFeature<?, ?>>)reference14, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.OAK_SAPLING) });
/* 123 */     PlacedFeatures.register(featureRegisterable, MEGA_JUNGLE_TREE_CHECKED, (RegistryEntry<ConfiguredFeature<?, ?>>)reference15, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.JUNGLE_SAPLING) });
/* 124 */     PlacedFeatures.register(featureRegisterable, MEGA_SPRUCE_CHECKED, (RegistryEntry<ConfiguredFeature<?, ?>>)reference16, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING) });
/* 125 */     PlacedFeatures.register(featureRegisterable, MEGA_PINE_CHECKED, (RegistryEntry<ConfiguredFeature<?, ?>>)reference17, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING) });
/* 126 */     PlacedFeatures.register(featureRegisterable, TALL_MANGROVE_CHECKED, (RegistryEntry<ConfiguredFeature<?, ?>>)reference18, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.MANGROVE_PROPAGULE) });
/* 127 */     PlacedFeatures.register(featureRegisterable, JUNGLE_BUSH, (RegistryEntry<ConfiguredFeature<?, ?>>)reference19, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.OAK_SAPLING) });
/* 128 */     PlacedFeatures.register(featureRegisterable, SUPER_BIRCH_BEES_0002, (RegistryEntry<ConfiguredFeature<?, ?>>)reference20, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.BIRCH_SAPLING) });
/* 129 */     PlacedFeatures.register(featureRegisterable, SUPER_BIRCH_BEES, (RegistryEntry<ConfiguredFeature<?, ?>>)reference21, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.BIRCH_SAPLING) });
/* 130 */     PlacedFeatures.register(featureRegisterable, OAK_BEES_0002, (RegistryEntry<ConfiguredFeature<?, ?>>)reference22, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.OAK_SAPLING) });
/* 131 */     PlacedFeatures.register(featureRegisterable, OAK_BEES_002, (RegistryEntry<ConfiguredFeature<?, ?>>)reference23, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.OAK_SAPLING) });
/* 132 */     PlacedFeatures.register(featureRegisterable, BIRCH_BEES_0002, (RegistryEntry<ConfiguredFeature<?, ?>>)reference24, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.BIRCH_SAPLING) });
/* 133 */     PlacedFeatures.register(featureRegisterable, BIRCH_BEES_002_LEAF_LITTER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference25, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.BIRCH_SAPLING) });
/* 134 */     PlacedFeatures.register(featureRegisterable, BIRCH_BEES_002, (RegistryEntry<ConfiguredFeature<?, ?>>)reference26, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.BIRCH_SAPLING) });
/* 135 */     PlacedFeatures.register(featureRegisterable, FANCY_OAK_BEES_0002, (RegistryEntry<ConfiguredFeature<?, ?>>)reference27, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.OAK_SAPLING) });
/* 136 */     PlacedFeatures.register(featureRegisterable, FANCY_OAK_BEES_002, (RegistryEntry<ConfiguredFeature<?, ?>>)reference28, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.OAK_SAPLING) });
/* 137 */     PlacedFeatures.register(featureRegisterable, FANCY_OAK_BEES, (RegistryEntry<ConfiguredFeature<?, ?>>)reference29, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.OAK_SAPLING) });
/* 138 */     PlacedFeatures.register(featureRegisterable, CHERRY_BEES_005, (RegistryEntry<ConfiguredFeature<?, ?>>)reference30, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.CHERRY_SAPLING) });
/* 139 */     PlacedFeatures.register(featureRegisterable, OAK_LEAF_LITTER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference31, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.OAK_SAPLING) });
/* 140 */     PlacedFeatures.register(featureRegisterable, DARK_OAK_LEAF_LITTER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference32, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.DARK_OAK_SAPLING) });
/* 141 */     PlacedFeatures.register(featureRegisterable, BIRCH_LEAF_LITTER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference33, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.BIRCH_SAPLING) });
/* 142 */     PlacedFeatures.register(featureRegisterable, FANCY_OAK_LEAF_LITTER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference34, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.OAK_SAPLING) });
/* 143 */     PlacedFeatures.register(featureRegisterable, FALLEN_OAK_TREE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference35, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.OAK_SAPLING) });
/* 144 */     PlacedFeatures.register(featureRegisterable, FALLEN_BIRCH_TREE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference36, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.BIRCH_SAPLING) });
/* 145 */     PlacedFeatures.register(featureRegisterable, FALLEN_SUPER_BIRCH_TREE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference37, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.BIRCH_SAPLING) });
/* 146 */     PlacedFeatures.register(featureRegisterable, FALLEN_SPRUCE_TREE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference38, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING) });
/* 147 */     PlacedFeatures.register(featureRegisterable, FALLEN_JUNGLE_TREE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference39, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.wouldSurvive(Blocks.JUNGLE_SAPLING) });
/*     */   }
/*     */   
/*     */   public static final RegistryKey<PlacedFeature> JUNGLE_BUSH = PlacedFeatures.of("jungle_bush");
/*     */   public static final RegistryKey<PlacedFeature> SUPER_BIRCH_BEES_0002 = PlacedFeatures.of("super_birch_bees_0002");
/*     */   public static final RegistryKey<PlacedFeature> SUPER_BIRCH_BEES = PlacedFeatures.of("super_birch_bees");
/*     */   public static final RegistryKey<PlacedFeature> OAK_BEES_0002 = PlacedFeatures.of("oak_bees_0002_leaf_litter");
/*     */   public static final RegistryKey<PlacedFeature> OAK_BEES_002 = PlacedFeatures.of("oak_bees_002");
/*     */   public static final RegistryKey<PlacedFeature> BIRCH_BEES_0002 = PlacedFeatures.of("birch_bees_0002");
/*     */   public static final RegistryKey<PlacedFeature> BIRCH_BEES_002_LEAF_LITTER = PlacedFeatures.of("birch_bees_0002_leaf_litter");
/*     */   public static final RegistryKey<PlacedFeature> BIRCH_BEES_002 = PlacedFeatures.of("birch_bees_002");
/*     */   public static final RegistryKey<PlacedFeature> FANCY_OAK_BEES_0002 = PlacedFeatures.of("fancy_oak_bees_0002_leaf_litter");
/*     */   public static final RegistryKey<PlacedFeature> FANCY_OAK_BEES_002 = PlacedFeatures.of("fancy_oak_bees_002");
/*     */   public static final RegistryKey<PlacedFeature> FANCY_OAK_BEES = PlacedFeatures.of("fancy_oak_bees");
/*     */   public static final RegistryKey<PlacedFeature> CHERRY_BEES_005 = PlacedFeatures.of("cherry_bees_005");
/*     */   public static final RegistryKey<PlacedFeature> OAK_LEAF_LITTER = PlacedFeatures.of("oak_leaf_litter");
/*     */   public static final RegistryKey<PlacedFeature> DARK_OAK_LEAF_LITTER = PlacedFeatures.of("dark_oak_leaf_litter");
/*     */   public static final RegistryKey<PlacedFeature> BIRCH_LEAF_LITTER = PlacedFeatures.of("birch_leaf_litter");
/*     */   public static final RegistryKey<PlacedFeature> FANCY_OAK_LEAF_LITTER = PlacedFeatures.of("fancy_oak_leaf_litter");
/*     */   public static final RegistryKey<PlacedFeature> FALLEN_OAK_TREE = PlacedFeatures.of("fallen_oak_tree");
/*     */   public static final RegistryKey<PlacedFeature> FALLEN_BIRCH_TREE = PlacedFeatures.of("fallen_birch_tree");
/*     */   public static final RegistryKey<PlacedFeature> FALLEN_SUPER_BIRCH_TREE = PlacedFeatures.of("fallen_super_birch_tree");
/*     */   public static final RegistryKey<PlacedFeature> FALLEN_SPRUCE_TREE = PlacedFeatures.of("fallen_spruce_tree");
/*     */   public static final RegistryKey<PlacedFeature> FALLEN_JUNGLE_TREE = PlacedFeatures.of("fallen_jungle_tree");
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\TreePlacedFeatures.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */