/*     */ package net.minecraft.world.gen.feature;
/*     */ 
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.registry.Registerable;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.intprovider.ConstantIntProvider;
/*     */ import net.minecraft.util.math.intprovider.IntProvider;
/*     */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.gen.YOffset;
/*     */ import net.minecraft.world.gen.blockpredicate.BlockPredicate;
/*     */ import net.minecraft.world.gen.heightprovider.HeightProvider;
/*     */ import net.minecraft.world.gen.heightprovider.UniformHeightProvider;
/*     */ import net.minecraft.world.gen.heightprovider.VeryBiasedToBottomHeightProvider;
/*     */ import net.minecraft.world.gen.placementmodifier.BiomePlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.BlockFilterPlacementModifier;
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
/*     */ public class MiscPlacedFeatures
/*     */ {
/*     */   public static final RegistryKey<PlacedFeature> ICE_SPIKE = PlacedFeatures.of("ice_spike");
/*     */   public static final RegistryKey<PlacedFeature> ICE_PATCH = PlacedFeatures.of("ice_patch");
/*     */   public static final RegistryKey<PlacedFeature> FOREST_ROCK = PlacedFeatures.of("forest_rock");
/*     */   public static final RegistryKey<PlacedFeature> ICEBERG_PACKED = PlacedFeatures.of("iceberg_packed");
/*     */   public static final RegistryKey<PlacedFeature> ICEBERG_BLUE = PlacedFeatures.of("iceberg_blue");
/*     */   public static final RegistryKey<PlacedFeature> BLUE_ICE = PlacedFeatures.of("blue_ice");
/*     */   public static final RegistryKey<PlacedFeature> LAKE_LAVA_UNDERGROUND = PlacedFeatures.of("lake_lava_underground");
/*     */   public static final RegistryKey<PlacedFeature> LAKE_LAVA_SURFACE = PlacedFeatures.of("lake_lava_surface");
/*     */   public static final RegistryKey<PlacedFeature> DISK_CLAY = PlacedFeatures.of("disk_clay");
/*     */   
/*     */   public static void bootstrap(Registerable<PlacedFeature> featureRegisterable) {
/*  50 */     RegistryEntryLookup<ConfiguredFeature<?, ?>> registryEntryLookup = featureRegisterable.getRegistryLookup(RegistryKeys.CONFIGURED_FEATURE);
/*  51 */     RegistryEntry.Reference reference1 = registryEntryLookup.getOrThrow(MiscConfiguredFeatures.ICE_SPIKE);
/*  52 */     RegistryEntry.Reference reference2 = registryEntryLookup.getOrThrow(MiscConfiguredFeatures.ICE_PATCH);
/*  53 */     RegistryEntry.Reference reference3 = registryEntryLookup.getOrThrow(MiscConfiguredFeatures.FOREST_ROCK);
/*  54 */     RegistryEntry.Reference reference4 = registryEntryLookup.getOrThrow(MiscConfiguredFeatures.ICEBERG_PACKED);
/*  55 */     RegistryEntry.Reference reference5 = registryEntryLookup.getOrThrow(MiscConfiguredFeatures.ICEBERG_BLUE);
/*  56 */     RegistryEntry.Reference reference6 = registryEntryLookup.getOrThrow(MiscConfiguredFeatures.BLUE_ICE);
/*  57 */     RegistryEntry.Reference reference7 = registryEntryLookup.getOrThrow(MiscConfiguredFeatures.LAKE_LAVA);
/*  58 */     RegistryEntry.Reference reference8 = registryEntryLookup.getOrThrow(MiscConfiguredFeatures.DISK_CLAY);
/*  59 */     RegistryEntry.Reference reference9 = registryEntryLookup.getOrThrow(MiscConfiguredFeatures.DISK_GRAVEL);
/*  60 */     RegistryEntry.Reference reference10 = registryEntryLookup.getOrThrow(MiscConfiguredFeatures.DISK_SAND);
/*  61 */     RegistryEntry.Reference reference11 = registryEntryLookup.getOrThrow(MiscConfiguredFeatures.DISK_GRASS);
/*  62 */     RegistryEntry.Reference reference12 = registryEntryLookup.getOrThrow(MiscConfiguredFeatures.FREEZE_TOP_LAYER);
/*  63 */     RegistryEntry.Reference reference13 = registryEntryLookup.getOrThrow(MiscConfiguredFeatures.VOID_START_PLATFORM);
/*  64 */     RegistryEntry.Reference reference14 = registryEntryLookup.getOrThrow(MiscConfiguredFeatures.DESERT_WELL);
/*  65 */     RegistryEntry.Reference reference15 = registryEntryLookup.getOrThrow(MiscConfiguredFeatures.SPRING_LAVA_OVERWORLD);
/*  66 */     RegistryEntry.Reference reference16 = registryEntryLookup.getOrThrow(MiscConfiguredFeatures.SPRING_LAVA_FROZEN);
/*  67 */     RegistryEntry.Reference reference17 = registryEntryLookup.getOrThrow(MiscConfiguredFeatures.SPRING_WATER);
/*  68 */     PlacedFeatures.register(featureRegisterable, ICE_SPIKE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference1, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/*  72 */           (PlacementModifier)CountPlacementModifier.of(3), 
/*  73 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/*  75 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/*  77 */     PlacedFeatures.register(featureRegisterable, ICE_PATCH, (RegistryEntry<ConfiguredFeature<?, ?>>)reference2, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/*  81 */           (PlacementModifier)CountPlacementModifier.of(2), 
/*  82 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/*  84 */           (PlacementModifier)RandomOffsetPlacementModifier.vertically((IntProvider)ConstantIntProvider.create(-1)), 
/*  85 */           (PlacementModifier)BlockFilterPlacementModifier.of(BlockPredicate.matchingBlocks(new Block[] { Blocks.SNOW_BLOCK
/*  86 */               })), (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/*  88 */     PlacedFeatures.register(featureRegisterable, FOREST_ROCK, (RegistryEntry<ConfiguredFeature<?, ?>>)reference3, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/*  92 */           (PlacementModifier)CountPlacementModifier.of(2), 
/*  93 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/*  95 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/*  97 */     PlacedFeatures.register(featureRegisterable, ICEBERG_BLUE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference5, new PlacementModifier[] {
/*  98 */           (PlacementModifier)RarityFilterPlacementModifier.of(200), (PlacementModifier)SquarePlacementModifier.of(), (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 100 */     PlacedFeatures.register(featureRegisterable, ICEBERG_PACKED, (RegistryEntry<ConfiguredFeature<?, ?>>)reference4, new PlacementModifier[] {
/* 101 */           (PlacementModifier)RarityFilterPlacementModifier.of(16), (PlacementModifier)SquarePlacementModifier.of(), (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 103 */     PlacedFeatures.register(featureRegisterable, BLUE_ICE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference6, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 107 */           (PlacementModifier)CountPlacementModifier.of((IntProvider)UniformIntProvider.create(0, 19)), 
/* 108 */           (PlacementModifier)SquarePlacementModifier.of(), 
/* 109 */           (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.fixed(30), YOffset.fixed(61)), 
/* 110 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 112 */     PlacedFeatures.register(featureRegisterable, LAKE_LAVA_UNDERGROUND, (RegistryEntry<ConfiguredFeature<?, ?>>)reference7, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 116 */           (PlacementModifier)RarityFilterPlacementModifier.of(9), 
/* 117 */           (PlacementModifier)SquarePlacementModifier.of(), 
/* 118 */           (PlacementModifier)HeightRangePlacementModifier.of((HeightProvider)UniformHeightProvider.create(YOffset.fixed(0), YOffset.getTop())), 
/* 119 */           (PlacementModifier)EnvironmentScanPlacementModifier.of(Direction.DOWN, 
/* 120 */             BlockPredicate.bothOf(BlockPredicate.not(BlockPredicate.IS_AIR), BlockPredicate.insideWorldBounds((Vec3i)new BlockPos(0, -5, 0))), 32), 
/*     */           
/* 122 */           (PlacementModifier)SurfaceThresholdFilterPlacementModifier.of(Heightmap.Type.OCEAN_FLOOR_WG, -2147483648, -5), 
/* 123 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 125 */     PlacedFeatures.register(featureRegisterable, LAKE_LAVA_SURFACE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference7, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 129 */           (PlacementModifier)RarityFilterPlacementModifier.of(200), 
/* 130 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.WORLD_SURFACE_WG_HEIGHTMAP, 
/*     */           
/* 132 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 134 */     PlacedFeatures.register(featureRegisterable, DISK_CLAY, (RegistryEntry<ConfiguredFeature<?, ?>>)reference8, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 138 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.OCEAN_FLOOR_WG_HEIGHTMAP, 
/*     */           
/* 140 */           (PlacementModifier)BlockFilterPlacementModifier.of(BlockPredicate.matchingFluids(new Fluid[] { (Fluid)Fluids.WATER
/* 141 */               })), (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 143 */     PlacedFeatures.register(featureRegisterable, DISK_GRAVEL, (RegistryEntry<ConfiguredFeature<?, ?>>)reference9, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 147 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.OCEAN_FLOOR_WG_HEIGHTMAP, 
/*     */           
/* 149 */           (PlacementModifier)BlockFilterPlacementModifier.of(BlockPredicate.matchingFluids(new Fluid[] { (Fluid)Fluids.WATER
/* 150 */               })), (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 152 */     PlacedFeatures.register(featureRegisterable, DISK_SAND, (RegistryEntry<ConfiguredFeature<?, ?>>)reference10, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 156 */           (PlacementModifier)CountPlacementModifier.of(3), 
/* 157 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.OCEAN_FLOOR_WG_HEIGHTMAP, 
/*     */           
/* 159 */           (PlacementModifier)BlockFilterPlacementModifier.of(BlockPredicate.matchingFluids(new Fluid[] { (Fluid)Fluids.WATER
/* 160 */               })), (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 162 */     PlacedFeatures.register(featureRegisterable, DISK_GRASS, (RegistryEntry<ConfiguredFeature<?, ?>>)reference11, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 166 */           (PlacementModifier)CountPlacementModifier.of(1), 
/* 167 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.OCEAN_FLOOR_WG_HEIGHTMAP, 
/*     */           
/* 169 */           (PlacementModifier)RandomOffsetPlacementModifier.vertically((IntProvider)ConstantIntProvider.create(-1)), 
/* 170 */           (PlacementModifier)BlockFilterPlacementModifier.of(BlockPredicate.matchingBlocks(new Block[] { Blocks.MUD
/* 171 */               })), (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 173 */     PlacedFeatures.register(featureRegisterable, FREEZE_TOP_LAYER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference12, new PlacementModifier[] { (PlacementModifier)BiomePlacementModifier.of() });
/* 174 */     PlacedFeatures.register(featureRegisterable, VOID_START_PLATFORM, (RegistryEntry<ConfiguredFeature<?, ?>>)reference13, new PlacementModifier[] { (PlacementModifier)BiomePlacementModifier.of() });
/* 175 */     PlacedFeatures.register(featureRegisterable, DESERT_WELL, (RegistryEntry<ConfiguredFeature<?, ?>>)reference14, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 179 */           (PlacementModifier)RarityFilterPlacementModifier.of(1000), 
/* 180 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 182 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 184 */     PlacedFeatures.register(featureRegisterable, SPRING_LAVA, (RegistryEntry<ConfiguredFeature<?, ?>>)reference15, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 188 */           (PlacementModifier)CountPlacementModifier.of(20), 
/* 189 */           (PlacementModifier)SquarePlacementModifier.of(), 
/* 190 */           (PlacementModifier)HeightRangePlacementModifier.of((HeightProvider)VeryBiasedToBottomHeightProvider.create(YOffset.getBottom(), YOffset.belowTop(8), 8)), 
/* 191 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 193 */     PlacedFeatures.register(featureRegisterable, SPRING_LAVA_FROZEN, (RegistryEntry<ConfiguredFeature<?, ?>>)reference16, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 197 */           (PlacementModifier)CountPlacementModifier.of(20), 
/* 198 */           (PlacementModifier)SquarePlacementModifier.of(), 
/* 199 */           (PlacementModifier)HeightRangePlacementModifier.of((HeightProvider)VeryBiasedToBottomHeightProvider.create(YOffset.getBottom(), YOffset.belowTop(8), 8)), 
/* 200 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 202 */     PlacedFeatures.register(featureRegisterable, SPRING_WATER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference17, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 206 */           (PlacementModifier)CountPlacementModifier.of(25), 
/* 207 */           (PlacementModifier)SquarePlacementModifier.of(), 
/* 208 */           (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.getBottom(), YOffset.fixed(192)), 
/* 209 */           (PlacementModifier)BiomePlacementModifier.of() });
/*     */   }
/*     */   
/*     */   public static final RegistryKey<PlacedFeature> DISK_GRAVEL = PlacedFeatures.of("disk_gravel");
/*     */   public static final RegistryKey<PlacedFeature> DISK_SAND = PlacedFeatures.of("disk_sand");
/*     */   public static final RegistryKey<PlacedFeature> DISK_GRASS = PlacedFeatures.of("disk_grass");
/*     */   public static final RegistryKey<PlacedFeature> FREEZE_TOP_LAYER = PlacedFeatures.of("freeze_top_layer");
/*     */   public static final RegistryKey<PlacedFeature> VOID_START_PLATFORM = PlacedFeatures.of("void_start_platform");
/*     */   public static final RegistryKey<PlacedFeature> DESERT_WELL = PlacedFeatures.of("desert_well");
/*     */   public static final RegistryKey<PlacedFeature> SPRING_LAVA = PlacedFeatures.of("spring_lava");
/*     */   public static final RegistryKey<PlacedFeature> SPRING_LAVA_FROZEN = PlacedFeatures.of("spring_lava_frozen");
/*     */   public static final RegistryKey<PlacedFeature> SPRING_WATER = PlacedFeatures.of("spring_water");
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\MiscPlacedFeatures.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */