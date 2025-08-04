/*     */ package net.minecraft.world.gen.feature;
/*     */ 
/*     */ import net.minecraft.registry.Registerable;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.intprovider.ClampedNormalIntProvider;
/*     */ import net.minecraft.util.math.intprovider.ConstantIntProvider;
/*     */ import net.minecraft.util.math.intprovider.IntProvider;
/*     */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.gen.YOffset;
/*     */ import net.minecraft.world.gen.blockpredicate.BlockPredicate;
/*     */ import net.minecraft.world.gen.placementmodifier.BiomePlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.CountPlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.EnvironmentScanPlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.HeightRangePlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.PlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.RandomOffsetPlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.RarityFilterPlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.SquarePlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.SurfaceThresholdFilterPlacementModifier;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UndergroundPlacedFeatures
/*     */ {
/*     */   public static final RegistryKey<PlacedFeature> MONSTER_ROOM = PlacedFeatures.of("monster_room");
/*     */   public static final RegistryKey<PlacedFeature> MONSTER_ROOM_DEEP = PlacedFeatures.of("monster_room_deep");
/*     */   public static final RegistryKey<PlacedFeature> FOSSIL_UPPER = PlacedFeatures.of("fossil_upper");
/*     */   public static final RegistryKey<PlacedFeature> FOSSIL_LOWER = PlacedFeatures.of("fossil_lower");
/*     */   public static final RegistryKey<PlacedFeature> DRIPSTONE_CLUSTER = PlacedFeatures.of("dripstone_cluster");
/*     */   public static final RegistryKey<PlacedFeature> LARGE_DRIPSTONE = PlacedFeatures.of("large_dripstone");
/*     */   public static final RegistryKey<PlacedFeature> POINTED_DRIPSTONE = PlacedFeatures.of("pointed_dripstone");
/*     */   public static final RegistryKey<PlacedFeature> UNDERWATER_MAGMA = PlacedFeatures.of("underwater_magma");
/*     */   public static final RegistryKey<PlacedFeature> GLOW_LICHEN = PlacedFeatures.of("glow_lichen");
/*     */   public static final RegistryKey<PlacedFeature> ROOTED_AZALEA_TREE = PlacedFeatures.of("rooted_azalea_tree");
/*     */   
/*     */   public static void bootstrap(Registerable<PlacedFeature> featureRegisterable) {
/*  47 */     RegistryEntryLookup<ConfiguredFeature<?, ?>> registryEntryLookup = featureRegisterable.getRegistryLookup(RegistryKeys.CONFIGURED_FEATURE);
/*  48 */     RegistryEntry.Reference reference1 = registryEntryLookup.getOrThrow(UndergroundConfiguredFeatures.MONSTER_ROOM);
/*  49 */     RegistryEntry.Reference reference2 = registryEntryLookup.getOrThrow(UndergroundConfiguredFeatures.FOSSIL_COAL);
/*  50 */     RegistryEntry.Reference reference3 = registryEntryLookup.getOrThrow(UndergroundConfiguredFeatures.FOSSIL_DIAMONDS);
/*  51 */     RegistryEntry.Reference reference4 = registryEntryLookup.getOrThrow(UndergroundConfiguredFeatures.DRIPSTONE_CLUSTER);
/*  52 */     RegistryEntry.Reference reference5 = registryEntryLookup.getOrThrow(UndergroundConfiguredFeatures.LARGE_DRIPSTONE);
/*  53 */     RegistryEntry.Reference reference6 = registryEntryLookup.getOrThrow(UndergroundConfiguredFeatures.POINTED_DRIPSTONE);
/*  54 */     RegistryEntry.Reference reference7 = registryEntryLookup.getOrThrow(UndergroundConfiguredFeatures.UNDERWATER_MAGMA);
/*  55 */     RegistryEntry.Reference reference8 = registryEntryLookup.getOrThrow(UndergroundConfiguredFeatures.GLOW_LICHEN);
/*  56 */     RegistryEntry.Reference reference9 = registryEntryLookup.getOrThrow(UndergroundConfiguredFeatures.ROOTED_AZALEA_TREE);
/*  57 */     RegistryEntry.Reference reference10 = registryEntryLookup.getOrThrow(UndergroundConfiguredFeatures.CAVE_VINE);
/*  58 */     RegistryEntry.Reference reference11 = registryEntryLookup.getOrThrow(UndergroundConfiguredFeatures.MOSS_PATCH);
/*  59 */     RegistryEntry.Reference reference12 = registryEntryLookup.getOrThrow(UndergroundConfiguredFeatures.LUSH_CAVES_CLAY);
/*  60 */     RegistryEntry.Reference reference13 = registryEntryLookup.getOrThrow(UndergroundConfiguredFeatures.MOSS_PATCH_CEILING);
/*  61 */     RegistryEntry.Reference reference14 = registryEntryLookup.getOrThrow(UndergroundConfiguredFeatures.SPORE_BLOSSOM);
/*  62 */     RegistryEntry.Reference reference15 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.VINES);
/*  63 */     RegistryEntry.Reference reference16 = registryEntryLookup.getOrThrow(UndergroundConfiguredFeatures.AMETHYST_GEODE);
/*  64 */     RegistryEntry.Reference reference17 = registryEntryLookup.getOrThrow(UndergroundConfiguredFeatures.SCULK_PATCH_DEEP_DARK);
/*  65 */     RegistryEntry.Reference reference18 = registryEntryLookup.getOrThrow(UndergroundConfiguredFeatures.SCULK_PATCH_ANCIENT_CITY);
/*  66 */     RegistryEntry.Reference reference19 = registryEntryLookup.getOrThrow(UndergroundConfiguredFeatures.SCULK_VEIN);
/*  67 */     PlacedFeatures.register(featureRegisterable, MONSTER_ROOM, (RegistryEntry<ConfiguredFeature<?, ?>>)reference1, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/*  71 */           (PlacementModifier)CountPlacementModifier.of(10), 
/*  72 */           (PlacementModifier)SquarePlacementModifier.of(), 
/*  73 */           (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.fixed(0), YOffset.getTop()), 
/*  74 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/*  76 */     PlacedFeatures.register(featureRegisterable, MONSTER_ROOM_DEEP, (RegistryEntry<ConfiguredFeature<?, ?>>)reference1, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/*  80 */           (PlacementModifier)CountPlacementModifier.of(4), 
/*  81 */           (PlacementModifier)SquarePlacementModifier.of(), 
/*  82 */           (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.aboveBottom(6), YOffset.fixed(-1)), 
/*  83 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/*  85 */     PlacedFeatures.register(featureRegisterable, FOSSIL_UPPER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference2, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/*  89 */           (PlacementModifier)RarityFilterPlacementModifier.of(64), 
/*  90 */           (PlacementModifier)SquarePlacementModifier.of(), 
/*  91 */           (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.fixed(0), YOffset.getTop()), 
/*  92 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/*  94 */     PlacedFeatures.register(featureRegisterable, FOSSIL_LOWER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference3, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/*  98 */           (PlacementModifier)RarityFilterPlacementModifier.of(64), 
/*  99 */           (PlacementModifier)SquarePlacementModifier.of(), 
/* 100 */           (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.getBottom(), YOffset.fixed(-8)), 
/* 101 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 103 */     PlacedFeatures.register(featureRegisterable, DRIPSTONE_CLUSTER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference4, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 107 */           (PlacementModifier)CountPlacementModifier.of((IntProvider)UniformIntProvider.create(48, 96)), 
/* 108 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.BOTTOM_TO_120_RANGE, 
/*     */           
/* 110 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 112 */     PlacedFeatures.register(featureRegisterable, LARGE_DRIPSTONE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference5, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 116 */           (PlacementModifier)CountPlacementModifier.of((IntProvider)UniformIntProvider.create(10, 48)), 
/* 117 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.BOTTOM_TO_120_RANGE, 
/*     */           
/* 119 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 121 */     PlacedFeatures.register(featureRegisterable, POINTED_DRIPSTONE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference6, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 125 */           (PlacementModifier)CountPlacementModifier.of((IntProvider)UniformIntProvider.create(192, 256)), 
/* 126 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.BOTTOM_TO_120_RANGE, 
/*     */           
/* 128 */           (PlacementModifier)CountPlacementModifier.of((IntProvider)UniformIntProvider.create(1, 5)), 
/* 129 */           (PlacementModifier)RandomOffsetPlacementModifier.of((IntProvider)ClampedNormalIntProvider.of(0.0F, 3.0F, -10, 10), (IntProvider)ClampedNormalIntProvider.of(0.0F, 0.6F, -2, 2)), 
/* 130 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 132 */     PlacedFeatures.register(featureRegisterable, UNDERWATER_MAGMA, (RegistryEntry<ConfiguredFeature<?, ?>>)reference7, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 136 */           (PlacementModifier)CountPlacementModifier.of((IntProvider)UniformIntProvider.create(44, 52)), 
/* 137 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.BOTTOM_TO_120_RANGE, 
/*     */           
/* 139 */           (PlacementModifier)SurfaceThresholdFilterPlacementModifier.of(Heightmap.Type.OCEAN_FLOOR_WG, -2147483648, -2), 
/* 140 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 142 */     PlacedFeatures.register(featureRegisterable, GLOW_LICHEN, (RegistryEntry<ConfiguredFeature<?, ?>>)reference8, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 146 */           (PlacementModifier)CountPlacementModifier.of((IntProvider)UniformIntProvider.create(104, 157)), PlacedFeatures.BOTTOM_TO_120_RANGE, 
/*     */           
/* 148 */           (PlacementModifier)SquarePlacementModifier.of(), 
/* 149 */           (PlacementModifier)SurfaceThresholdFilterPlacementModifier.of(Heightmap.Type.OCEAN_FLOOR_WG, -2147483648, -13), 
/* 150 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 152 */     PlacedFeatures.register(featureRegisterable, ROOTED_AZALEA_TREE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference9, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 156 */           (PlacementModifier)CountPlacementModifier.of((IntProvider)UniformIntProvider.create(1, 2)), 
/* 157 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.BOTTOM_TO_120_RANGE, 
/*     */           
/* 159 */           (PlacementModifier)EnvironmentScanPlacementModifier.of(Direction.UP, BlockPredicate.solid(), BlockPredicate.IS_AIR, 12), 
/* 160 */           (PlacementModifier)RandomOffsetPlacementModifier.vertically((IntProvider)ConstantIntProvider.create(-1)), 
/* 161 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 163 */     PlacedFeatures.register(featureRegisterable, CAVE_VINES, (RegistryEntry<ConfiguredFeature<?, ?>>)reference10, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 167 */           (PlacementModifier)CountPlacementModifier.of(188), 
/* 168 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.BOTTOM_TO_120_RANGE, 
/*     */           
/* 170 */           (PlacementModifier)EnvironmentScanPlacementModifier.of(Direction.UP, BlockPredicate.hasSturdyFace(Direction.DOWN), BlockPredicate.IS_AIR, 12), 
/* 171 */           (PlacementModifier)RandomOffsetPlacementModifier.vertically((IntProvider)ConstantIntProvider.create(-1)), 
/* 172 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 174 */     PlacedFeatures.register(featureRegisterable, LUSH_CAVES_VEGETATION, (RegistryEntry<ConfiguredFeature<?, ?>>)reference11, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 178 */           (PlacementModifier)CountPlacementModifier.of(125), 
/* 179 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.BOTTOM_TO_120_RANGE, 
/*     */           
/* 181 */           (PlacementModifier)EnvironmentScanPlacementModifier.of(Direction.DOWN, BlockPredicate.solid(), BlockPredicate.IS_AIR, 12), 
/* 182 */           (PlacementModifier)RandomOffsetPlacementModifier.vertically((IntProvider)ConstantIntProvider.create(1)), 
/* 183 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 185 */     PlacedFeatures.register(featureRegisterable, LUSH_CAVES_CLAY, (RegistryEntry<ConfiguredFeature<?, ?>>)reference12, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 189 */           (PlacementModifier)CountPlacementModifier.of(62), 
/* 190 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.BOTTOM_TO_120_RANGE, 
/*     */           
/* 192 */           (PlacementModifier)EnvironmentScanPlacementModifier.of(Direction.DOWN, BlockPredicate.solid(), BlockPredicate.IS_AIR, 12), 
/* 193 */           (PlacementModifier)RandomOffsetPlacementModifier.vertically((IntProvider)ConstantIntProvider.create(1)), 
/* 194 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 196 */     PlacedFeatures.register(featureRegisterable, LUSH_CAVES_CEILING_VEGETATION, (RegistryEntry<ConfiguredFeature<?, ?>>)reference13, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 200 */           (PlacementModifier)CountPlacementModifier.of(125), 
/* 201 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.BOTTOM_TO_120_RANGE, 
/*     */           
/* 203 */           (PlacementModifier)EnvironmentScanPlacementModifier.of(Direction.UP, BlockPredicate.solid(), BlockPredicate.IS_AIR, 12), 
/* 204 */           (PlacementModifier)RandomOffsetPlacementModifier.vertically((IntProvider)ConstantIntProvider.create(-1)), 
/* 205 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 207 */     PlacedFeatures.register(featureRegisterable, SPORE_BLOSSOM, (RegistryEntry<ConfiguredFeature<?, ?>>)reference14, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 211 */           (PlacementModifier)CountPlacementModifier.of(25), 
/* 212 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.BOTTOM_TO_120_RANGE, 
/*     */           
/* 214 */           (PlacementModifier)EnvironmentScanPlacementModifier.of(Direction.UP, BlockPredicate.solid(), BlockPredicate.IS_AIR, 12), 
/* 215 */           (PlacementModifier)RandomOffsetPlacementModifier.vertically((IntProvider)ConstantIntProvider.create(-1)), 
/* 216 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 218 */     PlacedFeatures.register(featureRegisterable, CLASSIC_VINES_CAVE_FEATURE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference15, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 222 */           (PlacementModifier)CountPlacementModifier.of(256), 
/* 223 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.BOTTOM_TO_120_RANGE, 
/*     */           
/* 225 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 227 */     PlacedFeatures.register(featureRegisterable, AMETHYST_GEODE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference16, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 231 */           (PlacementModifier)RarityFilterPlacementModifier.of(24), 
/* 232 */           (PlacementModifier)SquarePlacementModifier.of(), 
/* 233 */           (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.aboveBottom(6), YOffset.fixed(30)), 
/* 234 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 236 */     PlacedFeatures.register(featureRegisterable, SCULK_PATCH_DEEP_DARK, (RegistryEntry<ConfiguredFeature<?, ?>>)reference17, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 240 */           (PlacementModifier)CountPlacementModifier.of((IntProvider)ConstantIntProvider.create(256)), 
/* 241 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.BOTTOM_TO_120_RANGE, 
/*     */           
/* 243 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 245 */     PlacedFeatures.register(featureRegisterable, SCULK_PATCH_ANCIENT_CITY, (RegistryEntry<ConfiguredFeature<?, ?>>)reference18, new PlacementModifier[0]);
/* 246 */     PlacedFeatures.register(featureRegisterable, SCULK_VEIN, (RegistryEntry<ConfiguredFeature<?, ?>>)reference19, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 250 */           (PlacementModifier)CountPlacementModifier.of((IntProvider)UniformIntProvider.create(204, 250)), 
/* 251 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.BOTTOM_TO_120_RANGE, 
/*     */           
/* 253 */           (PlacementModifier)BiomePlacementModifier.of() });
/*     */   }
/*     */   
/*     */   public static final RegistryKey<PlacedFeature> CAVE_VINES = PlacedFeatures.of("cave_vines");
/*     */   public static final RegistryKey<PlacedFeature> LUSH_CAVES_VEGETATION = PlacedFeatures.of("lush_caves_vegetation");
/*     */   public static final RegistryKey<PlacedFeature> LUSH_CAVES_CLAY = PlacedFeatures.of("lush_caves_clay");
/*     */   public static final RegistryKey<PlacedFeature> LUSH_CAVES_CEILING_VEGETATION = PlacedFeatures.of("lush_caves_ceiling_vegetation");
/*     */   public static final RegistryKey<PlacedFeature> SPORE_BLOSSOM = PlacedFeatures.of("spore_blossom");
/*     */   public static final RegistryKey<PlacedFeature> CLASSIC_VINES_CAVE_FEATURE = PlacedFeatures.of("classic_vines_cave_feature");
/*     */   public static final RegistryKey<PlacedFeature> AMETHYST_GEODE = PlacedFeatures.of("amethyst_geode");
/*     */   public static final RegistryKey<PlacedFeature> SCULK_PATCH_DEEP_DARK = PlacedFeatures.of("sculk_patch_deep_dark");
/*     */   public static final RegistryKey<PlacedFeature> SCULK_PATCH_ANCIENT_CITY = PlacedFeatures.of("sculk_patch_ancient_city");
/*     */   public static final RegistryKey<PlacedFeature> SCULK_VEIN = PlacedFeatures.of("sculk_vein");
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\UndergroundPlacedFeatures.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */