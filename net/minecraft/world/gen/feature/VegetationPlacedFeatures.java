/*     */ package net.minecraft.world.gen.feature;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import java.util.List;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.registry.Registerable;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.intprovider.ClampedIntProvider;
/*     */ import net.minecraft.util.math.intprovider.IntProvider;
/*     */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*     */ import net.minecraft.world.gen.YOffset;
/*     */ import net.minecraft.world.gen.blockpredicate.BlockPredicate;
/*     */ import net.minecraft.world.gen.placementmodifier.BiomePlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.BlockFilterPlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.CountPlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.HeightRangePlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.NoiseBasedCountPlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.NoiseThresholdCountPlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.PlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.RarityFilterPlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.SquarePlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.SurfaceWaterDepthFilterPlacementModifier;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ public class VegetationPlacedFeatures
/*     */ {
/*     */   public static final RegistryKey<PlacedFeature> BAMBOO_LIGHT = PlacedFeatures.of("bamboo_light");
/*     */   public static final RegistryKey<PlacedFeature> BAMBOO = PlacedFeatures.of("bamboo");
/*     */   public static final RegistryKey<PlacedFeature> VINES = PlacedFeatures.of("vines");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_SUNFLOWER = PlacedFeatures.of("patch_sunflower");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_PUMPKIN = PlacedFeatures.of("patch_pumpkin");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_GRASS_PLAIN = PlacedFeatures.of("patch_grass_plain");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_GRASS_MEADOW = PlacedFeatures.of("patch_grass_meadow");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_GRASS_FOREST = PlacedFeatures.of("patch_grass_forest");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_GRASS_BADLANDS = PlacedFeatures.of("patch_grass_badlands");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_GRASS_SAVANNA = PlacedFeatures.of("patch_grass_savanna");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_GRASS_NORMAL = PlacedFeatures.of("patch_grass_normal");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_GRASS_TAIGA_2 = PlacedFeatures.of("patch_grass_taiga_2");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_GRASS_TAIGA = PlacedFeatures.of("patch_grass_taiga");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_GRASS_JUNGLE = PlacedFeatures.of("patch_grass_jungle");
/*     */   public static final RegistryKey<PlacedFeature> GRASS_BONEMEAL = PlacedFeatures.of("grass_bonemeal");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_DEAD_BUSH_2 = PlacedFeatures.of("patch_dead_bush_2");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_DEAD_BUSH = PlacedFeatures.of("patch_dead_bush");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_DEAD_BUSH_BADLANDS = PlacedFeatures.of("patch_dead_bush_badlands");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_DRY_GRASS_BADLANDS = PlacedFeatures.of("patch_dry_grass_badlands");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_DRY_GRASS_DESERT = PlacedFeatures.of("patch_dry_grass_desert");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_MELON = PlacedFeatures.of("patch_melon");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_MELON_SPARSE = PlacedFeatures.of("patch_melon_sparse");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_BERRY_COMMON = PlacedFeatures.of("patch_berry_common");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_BERRY_RARE = PlacedFeatures.of("patch_berry_rare");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_WATERLILY = PlacedFeatures.of("patch_waterlily");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_TALL_GRASS_2 = PlacedFeatures.of("patch_tall_grass_2");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_TALL_GRASS = PlacedFeatures.of("patch_tall_grass");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_LARGE_FERN = PlacedFeatures.of("patch_large_fern");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_BUSH = PlacedFeatures.of("patch_bush");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_LEAF_LITTER = PlacedFeatures.of("patch_leaf_litter");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_CACTUS_DESERT = PlacedFeatures.of("patch_cactus_desert");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_CACTUS_DECORATED = PlacedFeatures.of("patch_cactus_decorated");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_SUGAR_CANE_SWAMP = PlacedFeatures.of("patch_sugar_cane_swamp");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_SUGAR_CANE_DESERT = PlacedFeatures.of("patch_sugar_cane_desert");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_SUGAR_CANE_BADLANDS = PlacedFeatures.of("patch_sugar_cane_badlands");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_SUGAR_CANE = PlacedFeatures.of("patch_sugar_cane");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_FIREFLY_BUSH = PlacedFeatures.of("patch_firefly_bush_swamp");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_FIREFLY_BUSH_NEAR_WATER_SWAMP = PlacedFeatures.of("patch_firefly_bush_near_water_swamp");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_FIREFLY_BUSH_NEAR_WATER = PlacedFeatures.of("patch_firefly_bush_near_water");
/*     */   public static final RegistryKey<PlacedFeature> BROWN_MUSHROOM_NETHER = PlacedFeatures.of("brown_mushroom_nether");
/*     */   public static final RegistryKey<PlacedFeature> RED_MUSHROOM_NETHER = PlacedFeatures.of("red_mushroom_nether");
/*     */   public static final RegistryKey<PlacedFeature> BROWN_MUSHROOM_NORMAL = PlacedFeatures.of("brown_mushroom_normal");
/*     */   public static final RegistryKey<PlacedFeature> RED_MUSHROOM_NORMAL = PlacedFeatures.of("red_mushroom_normal");
/*     */   public static final RegistryKey<PlacedFeature> BROWN_MUSHROOM_TAIGA = PlacedFeatures.of("brown_mushroom_taiga");
/*     */   public static final RegistryKey<PlacedFeature> RED_MUSHROOM_TAIGA = PlacedFeatures.of("red_mushroom_taiga");
/*     */   
/*     */   public static List<PlacementModifier> modifiers(int count) {
/* 123 */     return (List)List.of(CountPlacementModifier.of(count), SquarePlacementModifier.of(), PlacedFeatures.WORLD_SURFACE_WG_HEIGHTMAP, BiomePlacementModifier.of());
/*     */   }
/*     */   public static final RegistryKey<PlacedFeature> BROWN_MUSHROOM_OLD_GROWTH = PlacedFeatures.of("brown_mushroom_old_growth"); public static final RegistryKey<PlacedFeature> RED_MUSHROOM_OLD_GROWTH = PlacedFeatures.of("red_mushroom_old_growth"); public static final RegistryKey<PlacedFeature> BROWN_MUSHROOM_SWAMP = PlacedFeatures.of("brown_mushroom_swamp"); public static final RegistryKey<PlacedFeature> RED_MUSHROOM_SWAMP = PlacedFeatures.of("red_mushroom_swamp"); public static final RegistryKey<PlacedFeature> FLOWER_WARM = PlacedFeatures.of("flower_warm"); public static final RegistryKey<PlacedFeature> FLOWER_DEFAULT = PlacedFeatures.of("flower_default"); public static final RegistryKey<PlacedFeature> FLOWER_FLOWER_FOREST = PlacedFeatures.of("flower_flower_forest"); public static final RegistryKey<PlacedFeature> FLOWER_SWAMP = PlacedFeatures.of("flower_swamp"); public static final RegistryKey<PlacedFeature> FLOWER_PLAIN = PlacedFeatures.of("flower_plains"); public static final RegistryKey<PlacedFeature> FLOWER_MEADOW = PlacedFeatures.of("flower_meadow"); public static final RegistryKey<PlacedFeature> FLOWER_CHERRY = PlacedFeatures.of("flower_cherry"); public static final RegistryKey<PlacedFeature> FLOWER_PALE_GARDEN = PlacedFeatures.of("flower_pale_garden"); public static final RegistryKey<PlacedFeature> WILDFLOWERS_BIRCH_FOREST = PlacedFeatures.of("wildflowers_birch_forest"); public static final RegistryKey<PlacedFeature> WILDFLOWERS_MEADOW = PlacedFeatures.of("wildflowers_meadow"); public static final RegistryKey<PlacedFeature> TREES_PLAINS = PlacedFeatures.of("trees_plains"); public static final RegistryKey<PlacedFeature> DARK_FOREST_VEGETATION = PlacedFeatures.of("dark_forest_vegetation"); public static final RegistryKey<PlacedFeature> PALE_GARDEN_VEGETATION = PlacedFeatures.of("pale_garden_vegetation"); public static final RegistryKey<PlacedFeature> FLOWER_FOREST_FLOWERS = PlacedFeatures.of("flower_forest_flowers"); public static final RegistryKey<PlacedFeature> FOREST_FLOWERS = PlacedFeatures.of("forest_flowers"); public static final RegistryKey<PlacedFeature> PALE_GARDEN_FLOWERS = PlacedFeatures.of("pale_garden_flowers"); public static final RegistryKey<PlacedFeature> PALE_MOSS_PATCH = PlacedFeatures.of("pale_moss_patch"); public static final RegistryKey<PlacedFeature> TREES_FLOWER_FOREST = PlacedFeatures.of("trees_flower_forest"); public static final RegistryKey<PlacedFeature> TREES_MEADOW = PlacedFeatures.of("trees_meadow"); public static final RegistryKey<PlacedFeature> TREES_CHERRY = PlacedFeatures.of("trees_cherry"); public static final RegistryKey<PlacedFeature> TREES_TAIGA = PlacedFeatures.of("trees_taiga"); public static final RegistryKey<PlacedFeature> TREES_GROVE = PlacedFeatures.of("trees_grove"); public static final RegistryKey<PlacedFeature> TREES_BADLANDS = PlacedFeatures.of("trees_badlands"); public static final RegistryKey<PlacedFeature> TREES_SNOWY = PlacedFeatures.of("trees_snowy"); public static final RegistryKey<PlacedFeature> TREES_SWAMP = PlacedFeatures.of("trees_swamp"); public static final RegistryKey<PlacedFeature> TREES_WINDSWEPT_SAVANNA = PlacedFeatures.of("trees_windswept_savanna"); public static final RegistryKey<PlacedFeature> TREES_SAVANNA = PlacedFeatures.of("trees_savanna"); public static final RegistryKey<PlacedFeature> BIRCH_TALL = PlacedFeatures.of("birch_tall"); public static final RegistryKey<PlacedFeature> TREES_BIRCH = PlacedFeatures.of("trees_birch"); public static final RegistryKey<PlacedFeature> TREES_WINDSWEPT_FOREST = PlacedFeatures.of("trees_windswept_forest"); public static final RegistryKey<PlacedFeature> TREES_WINDSWEPT_HILLS = PlacedFeatures.of("trees_windswept_hills"); public static final RegistryKey<PlacedFeature> TREES_WATER = PlacedFeatures.of("trees_water"); public static final RegistryKey<PlacedFeature> TREES_BIRCH_AND_OAK = PlacedFeatures.of("trees_birch_and_oak_leaf_litter"); public static final RegistryKey<PlacedFeature> TREES_SPARSE_JUNGLE = PlacedFeatures.of("trees_sparse_jungle"); public static final RegistryKey<PlacedFeature> TREES_OLD_GROWTH_SPRUCE_TAIGA = PlacedFeatures.of("trees_old_growth_spruce_taiga"); public static final RegistryKey<PlacedFeature> TREES_OLD_GROWTH_PINE_TAIGA = PlacedFeatures.of("trees_old_growth_pine_taiga"); public static final RegistryKey<PlacedFeature> TREES_JUNGLE = PlacedFeatures.of("trees_jungle"); public static final RegistryKey<PlacedFeature> BAMBOO_VEGETATION = PlacedFeatures.of("bamboo_vegetation"); public static final RegistryKey<PlacedFeature> MUSHROOM_ISLAND_VEGETATION = PlacedFeatures.of("mushroom_island_vegetation"); public static final RegistryKey<PlacedFeature> TREES_MANGROVE = PlacedFeatures.of("trees_mangrove"); private static final PlacementModifier NOT_IN_SURFACE_WATER_MODIFIER = (PlacementModifier)SurfaceWaterDepthFilterPlacementModifier.of(0);
/*     */   private static List<PlacementModifier> mushroomModifiers(int chance, @Nullable PlacementModifier modifier) {
/* 127 */     ImmutableList.Builder<PlacementModifier> builder = ImmutableList.builder();
/* 128 */     if (modifier != null) {
/* 129 */       builder.add(modifier);
/*     */     }
/*     */     
/* 132 */     if (chance != 0) {
/* 133 */       builder.add(RarityFilterPlacementModifier.of(chance));
/*     */     }
/*     */     
/* 136 */     builder.add(SquarePlacementModifier.of());
/* 137 */     builder.add(PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP);
/* 138 */     builder.add(BiomePlacementModifier.of());
/* 139 */     return (List<PlacementModifier>)builder.build();
/*     */   }
/*     */   
/*     */   private static ImmutableList.Builder<PlacementModifier> treeModifiersBuilder(PlacementModifier countModifier) {
/* 143 */     return ImmutableList.builder()
/* 144 */       .add(countModifier)
/* 145 */       .add(SquarePlacementModifier.of())
/* 146 */       .add(NOT_IN_SURFACE_WATER_MODIFIER)
/* 147 */       .add(PlacedFeatures.OCEAN_FLOOR_HEIGHTMAP)
/* 148 */       .add(BiomePlacementModifier.of());
/*     */   }
/*     */   
/*     */   public static List<PlacementModifier> treeModifiers(PlacementModifier modifier) {
/* 152 */     return (List<PlacementModifier>)treeModifiersBuilder(modifier).build();
/*     */   }
/*     */   
/*     */   public static List<PlacementModifier> treeModifiersWithWouldSurvive(PlacementModifier modifier, Block block) {
/* 156 */     return (List<PlacementModifier>)treeModifiersBuilder(modifier).add(BlockFilterPlacementModifier.of(BlockPredicate.wouldSurvive(block.getDefaultState(), (Vec3i)BlockPos.ORIGIN))).build();
/*     */   }
/*     */   
/*     */   public static void bootstrap(Registerable<PlacedFeature> featureRegisterable) {
/* 160 */     RegistryEntryLookup<ConfiguredFeature<?, ?>> registryEntryLookup = featureRegisterable.getRegistryLookup(RegistryKeys.CONFIGURED_FEATURE);
/* 161 */     RegistryEntry.Reference reference1 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.BAMBOO_NO_PODZOL);
/* 162 */     RegistryEntry.Reference reference2 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.BAMBOO_SOME_PODZOL);
/* 163 */     RegistryEntry.Reference reference3 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.VINES);
/* 164 */     RegistryEntry.Reference reference4 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.PATCH_SUNFLOWER);
/* 165 */     RegistryEntry.Reference reference5 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.PATCH_PUMPKIN);
/* 166 */     RegistryEntry.Reference reference6 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.PATCH_GRASS);
/* 167 */     RegistryEntry.Reference reference7 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.PATCH_GRASS_MEADOW);
/* 168 */     RegistryEntry.Reference reference8 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.PATCH_LEAF_LITTER);
/* 169 */     RegistryEntry.Reference reference9 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.PATCH_TAIGA_GRASS);
/* 170 */     RegistryEntry.Reference reference10 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.PATCH_GRASS_JUNGLE);
/* 171 */     RegistryEntry.Reference reference11 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.SINGLE_PIECE_OF_GRASS);
/* 172 */     RegistryEntry.Reference reference12 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.PATCH_DEAD_BUSH);
/* 173 */     RegistryEntry.Reference reference13 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.PATCH_DRY_GRASS);
/* 174 */     RegistryEntry.Reference reference14 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.PATCH_FIREFLY_BUSH);
/* 175 */     RegistryEntry.Reference reference15 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.PATCH_MELON);
/* 176 */     RegistryEntry.Reference reference16 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.PATCH_BERRY_BUSH);
/* 177 */     RegistryEntry.Reference reference17 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.PATCH_WATERLILY);
/* 178 */     RegistryEntry.Reference reference18 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.PATCH_TALL_GRASS);
/* 179 */     RegistryEntry.Reference reference19 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.PATCH_LARGE_FERN);
/* 180 */     RegistryEntry.Reference reference20 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.PATCH_BUSH);
/* 181 */     RegistryEntry.Reference reference21 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.PATCH_CACTUS);
/* 182 */     RegistryEntry.Reference reference22 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.PATCH_SUGAR_CANE);
/* 183 */     RegistryEntry.Reference reference23 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.PATCH_BROWN_MUSHROOM);
/* 184 */     RegistryEntry.Reference reference24 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.PATCH_RED_MUSHROOM);
/* 185 */     RegistryEntry.Reference reference25 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.FLOWER_DEFAULT);
/* 186 */     RegistryEntry.Reference reference26 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.FLOWER_FLOWER_FOREST);
/* 187 */     RegistryEntry.Reference reference27 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.FLOWER_SWAMP);
/* 188 */     RegistryEntry.Reference reference28 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.FLOWER_PLAIN);
/* 189 */     RegistryEntry.Reference reference29 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.FLOWER_MEADOW);
/* 190 */     RegistryEntry.Reference reference30 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.FLOWER_CHERRY);
/* 191 */     RegistryEntry.Reference reference31 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.FLOWER_PALE_GARDEN);
/* 192 */     RegistryEntry.Reference reference32 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.WILDFLOWERS_BIRCH_FOREST);
/* 193 */     RegistryEntry.Reference reference33 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.WILDFLOWERS_MEADOW);
/* 194 */     RegistryEntry.Reference reference34 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.TREES_PLAINS);
/* 195 */     RegistryEntry.Reference reference35 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.DARK_FOREST_VEGETATION);
/* 196 */     RegistryEntry.Reference reference36 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.PALE_GARDEN_VEGETATION);
/* 197 */     RegistryEntry.Reference reference37 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.FOREST_FLOWERS);
/* 198 */     RegistryEntry.Reference reference38 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.PALE_FOREST_FLOWERS);
/* 199 */     RegistryEntry.Reference reference39 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.PALE_MOSS_PATCH);
/* 200 */     RegistryEntry.Reference reference40 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.TREES_FLOWER_FOREST);
/* 201 */     RegistryEntry.Reference reference41 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.MEADOW_TREES);
/* 202 */     RegistryEntry.Reference reference42 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.TREES_TAIGA);
/* 203 */     RegistryEntry.Reference reference43 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.TREES_BADLANDS);
/* 204 */     RegistryEntry.Reference reference44 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.TREES_GROVE);
/* 205 */     RegistryEntry.Reference reference45 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.TREES_SNOWY);
/* 206 */     RegistryEntry.Reference reference46 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.CHERRY_BEES_005);
/* 207 */     RegistryEntry.Reference reference47 = registryEntryLookup.getOrThrow(TreeConfiguredFeatures.SWAMP_OAK);
/* 208 */     RegistryEntry.Reference reference48 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.TREES_SAVANNA);
/* 209 */     RegistryEntry.Reference reference49 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.BIRCH_TALL);
/* 210 */     RegistryEntry.Reference reference50 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.TREES_BIRCH);
/* 211 */     RegistryEntry.Reference reference51 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.TREES_WINDSWEPT_HILLS);
/* 212 */     RegistryEntry.Reference reference52 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.TREES_WATER);
/* 213 */     RegistryEntry.Reference reference53 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.TREES_BIRCH_AND_OAK);
/* 214 */     RegistryEntry.Reference reference54 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.TREES_SPARSE_JUNGLE);
/* 215 */     RegistryEntry.Reference reference55 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.TREES_OLD_GROWTH_SPRUCE_TAIGA);
/* 216 */     RegistryEntry.Reference reference56 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.TREES_OLD_GROWTH_PINE_TAIGA);
/* 217 */     RegistryEntry.Reference reference57 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.TREES_JUNGLE);
/* 218 */     RegistryEntry.Reference reference58 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.BAMBOO_VEGETATION);
/* 219 */     RegistryEntry.Reference reference59 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.MUSHROOM_ISLAND_VEGETATION);
/* 220 */     RegistryEntry.Reference reference60 = registryEntryLookup.getOrThrow(VegetationConfiguredFeatures.MANGROVE_VEGETATION);
/* 221 */     PlacedFeatures.register(featureRegisterable, BAMBOO_LIGHT, (RegistryEntry<ConfiguredFeature<?, ?>>)reference1, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 225 */           (PlacementModifier)RarityFilterPlacementModifier.of(4), 
/* 226 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 228 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 230 */     PlacedFeatures.register(featureRegisterable, BAMBOO, (RegistryEntry<ConfiguredFeature<?, ?>>)reference2, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 234 */           (PlacementModifier)NoiseBasedCountPlacementModifier.of(160, 80.0D, 0.3D), 
/* 235 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.WORLD_SURFACE_WG_HEIGHTMAP, 
/*     */           
/* 237 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 239 */     PlacedFeatures.register(featureRegisterable, VINES, (RegistryEntry<ConfiguredFeature<?, ?>>)reference3, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 243 */           (PlacementModifier)CountPlacementModifier.of(127), 
/* 244 */           (PlacementModifier)SquarePlacementModifier.of(), 
/* 245 */           (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.fixed(64), YOffset.fixed(100)), 
/* 246 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 248 */     PlacedFeatures.register(featureRegisterable, PATCH_SUNFLOWER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference4, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 252 */           (PlacementModifier)RarityFilterPlacementModifier.of(3), 
/* 253 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 255 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 257 */     PlacedFeatures.register(featureRegisterable, PATCH_PUMPKIN, (RegistryEntry<ConfiguredFeature<?, ?>>)reference5, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 261 */           (PlacementModifier)RarityFilterPlacementModifier.of(300), 
/* 262 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 264 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 266 */     PlacedFeatures.register(featureRegisterable, PATCH_GRASS_PLAIN, (RegistryEntry<ConfiguredFeature<?, ?>>)reference6, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 270 */           (PlacementModifier)NoiseThresholdCountPlacementModifier.of(-0.8D, 5, 10), 
/* 271 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.WORLD_SURFACE_WG_HEIGHTMAP, 
/*     */           
/* 273 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 275 */     PlacedFeatures.register(featureRegisterable, PATCH_GRASS_MEADOW, (RegistryEntry<ConfiguredFeature<?, ?>>)reference7, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 279 */           (PlacementModifier)NoiseThresholdCountPlacementModifier.of(-0.8D, 5, 10), 
/* 280 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.WORLD_SURFACE_WG_HEIGHTMAP, 
/*     */           
/* 282 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 284 */     PlacedFeatures.register(featureRegisterable, PATCH_GRASS_FOREST, (RegistryEntry<ConfiguredFeature<?, ?>>)reference6, modifiers(2));
/* 285 */     PlacedFeatures.register(featureRegisterable, PATCH_LEAF_LITTER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference8, modifiers(2));
/* 286 */     PlacedFeatures.register(featureRegisterable, PATCH_GRASS_BADLANDS, (RegistryEntry<ConfiguredFeature<?, ?>>)reference6, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 290 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.WORLD_SURFACE_WG_HEIGHTMAP, 
/*     */           
/* 292 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 294 */     PlacedFeatures.register(featureRegisterable, PATCH_GRASS_SAVANNA, (RegistryEntry<ConfiguredFeature<?, ?>>)reference6, modifiers(20));
/* 295 */     PlacedFeatures.register(featureRegisterable, PATCH_GRASS_NORMAL, (RegistryEntry<ConfiguredFeature<?, ?>>)reference6, modifiers(5));
/* 296 */     PlacedFeatures.register(featureRegisterable, PATCH_GRASS_TAIGA_2, (RegistryEntry<ConfiguredFeature<?, ?>>)reference9, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 300 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.WORLD_SURFACE_WG_HEIGHTMAP, 
/*     */           
/* 302 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 304 */     PlacedFeatures.register(featureRegisterable, PATCH_GRASS_TAIGA, (RegistryEntry<ConfiguredFeature<?, ?>>)reference9, modifiers(7));
/* 305 */     PlacedFeatures.register(featureRegisterable, PATCH_GRASS_JUNGLE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference10, modifiers(25));
/* 306 */     PlacedFeatures.register(featureRegisterable, GRASS_BONEMEAL, (RegistryEntry<ConfiguredFeature<?, ?>>)reference11, new PlacementModifier[] { (PlacementModifier)PlacedFeatures.isAir() });
/* 307 */     PlacedFeatures.register(featureRegisterable, PATCH_DEAD_BUSH_2, (RegistryEntry<ConfiguredFeature<?, ?>>)reference12, modifiers(2));
/* 308 */     PlacedFeatures.register(featureRegisterable, PATCH_DEAD_BUSH, (RegistryEntry<ConfiguredFeature<?, ?>>)reference12, new PlacementModifier[] {
/* 309 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.WORLD_SURFACE_WG_HEIGHTMAP, (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 311 */     PlacedFeatures.register(featureRegisterable, PATCH_DEAD_BUSH_BADLANDS, (RegistryEntry<ConfiguredFeature<?, ?>>)reference12, modifiers(20));
/* 312 */     PlacedFeatures.register(featureRegisterable, PATCH_DRY_GRASS_BADLANDS, (RegistryEntry<ConfiguredFeature<?, ?>>)reference13, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 316 */           (PlacementModifier)RarityFilterPlacementModifier.of(6), 
/* 317 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 319 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 321 */     PlacedFeatures.register(featureRegisterable, PATCH_DRY_GRASS_DESERT, (RegistryEntry<ConfiguredFeature<?, ?>>)reference13, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 325 */           (PlacementModifier)RarityFilterPlacementModifier.of(3), 
/* 326 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 328 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 330 */     PlacedFeatures.register(featureRegisterable, PATCH_MELON, (RegistryEntry<ConfiguredFeature<?, ?>>)reference15, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 334 */           (PlacementModifier)RarityFilterPlacementModifier.of(6), 
/* 335 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 337 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 339 */     PlacedFeatures.register(featureRegisterable, PATCH_MELON_SPARSE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference15, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 343 */           (PlacementModifier)RarityFilterPlacementModifier.of(64), 
/* 344 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 346 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 348 */     PlacedFeatures.register(featureRegisterable, PATCH_BERRY_COMMON, (RegistryEntry<ConfiguredFeature<?, ?>>)reference16, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 352 */           (PlacementModifier)RarityFilterPlacementModifier.of(32), 
/* 353 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.WORLD_SURFACE_WG_HEIGHTMAP, 
/*     */           
/* 355 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 357 */     PlacedFeatures.register(featureRegisterable, PATCH_BERRY_RARE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference16, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 361 */           (PlacementModifier)RarityFilterPlacementModifier.of(384), 
/* 362 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.WORLD_SURFACE_WG_HEIGHTMAP, 
/*     */           
/* 364 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 366 */     PlacedFeatures.register(featureRegisterable, PATCH_WATERLILY, (RegistryEntry<ConfiguredFeature<?, ?>>)reference17, modifiers(4));
/* 367 */     PlacedFeatures.register(featureRegisterable, PATCH_TALL_GRASS_2, (RegistryEntry<ConfiguredFeature<?, ?>>)reference18, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 371 */           (PlacementModifier)NoiseThresholdCountPlacementModifier.of(-0.8D, 0, 7), 
/* 372 */           (PlacementModifier)RarityFilterPlacementModifier.of(32), 
/* 373 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 375 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 377 */     PlacedFeatures.register(featureRegisterable, PATCH_TALL_GRASS, (RegistryEntry<ConfiguredFeature<?, ?>>)reference18, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 381 */           (PlacementModifier)RarityFilterPlacementModifier.of(5), 
/* 382 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 384 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 386 */     PlacedFeatures.register(featureRegisterable, PATCH_LARGE_FERN, (RegistryEntry<ConfiguredFeature<?, ?>>)reference19, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 390 */           (PlacementModifier)RarityFilterPlacementModifier.of(5), 
/* 391 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 393 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 395 */     PlacedFeatures.register(featureRegisterable, PATCH_BUSH, (RegistryEntry<ConfiguredFeature<?, ?>>)reference20, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 399 */           (PlacementModifier)RarityFilterPlacementModifier.of(4), 
/* 400 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 402 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 404 */     PlacedFeatures.register(featureRegisterable, PATCH_CACTUS_DESERT, (RegistryEntry<ConfiguredFeature<?, ?>>)reference21, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 408 */           (PlacementModifier)RarityFilterPlacementModifier.of(6), 
/* 409 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 411 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 413 */     PlacedFeatures.register(featureRegisterable, PATCH_CACTUS_DECORATED, (RegistryEntry<ConfiguredFeature<?, ?>>)reference21, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 417 */           (PlacementModifier)RarityFilterPlacementModifier.of(13), 
/* 418 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 420 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 422 */     PlacedFeatures.register(featureRegisterable, PATCH_SUGAR_CANE_SWAMP, (RegistryEntry<ConfiguredFeature<?, ?>>)reference22, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 426 */           (PlacementModifier)RarityFilterPlacementModifier.of(3), 
/* 427 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 429 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 431 */     PlacedFeatures.register(featureRegisterable, PATCH_SUGAR_CANE_DESERT, (RegistryEntry<ConfiguredFeature<?, ?>>)reference22, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 435 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 437 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 439 */     PlacedFeatures.register(featureRegisterable, PATCH_SUGAR_CANE_BADLANDS, (RegistryEntry<ConfiguredFeature<?, ?>>)reference22, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 443 */           (PlacementModifier)RarityFilterPlacementModifier.of(5), 
/* 444 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 446 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 448 */     PlacedFeatures.register(featureRegisterable, PATCH_SUGAR_CANE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference22, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 452 */           (PlacementModifier)RarityFilterPlacementModifier.of(6), 
/* 453 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 455 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 457 */     PlacedFeatures.register(featureRegisterable, PATCH_FIREFLY_BUSH_NEAR_WATER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference14, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 461 */           (PlacementModifier)CountPlacementModifier.of(2), 
/* 462 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_NO_LEAVES_HEIGHTMAP, 
/*     */           
/* 464 */           (PlacementModifier)BiomePlacementModifier.of(), 
/* 465 */           (PlacementModifier)VegetationConfiguredFeatures.wouldSurviveNearWaterModifier(Blocks.FIREFLY_BUSH)
/*     */         });
/* 467 */     PlacedFeatures.register(featureRegisterable, PATCH_FIREFLY_BUSH_NEAR_WATER_SWAMP, (RegistryEntry<ConfiguredFeature<?, ?>>)reference14, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 471 */           (PlacementModifier)CountPlacementModifier.of(3), 
/* 472 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 474 */           (PlacementModifier)BiomePlacementModifier.of(), 
/* 475 */           (PlacementModifier)VegetationConfiguredFeatures.wouldSurviveNearWaterModifier(Blocks.FIREFLY_BUSH)
/*     */         });
/* 477 */     PlacedFeatures.register(featureRegisterable, PATCH_FIREFLY_BUSH, (RegistryEntry<ConfiguredFeature<?, ?>>)reference14, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 481 */           (PlacementModifier)RarityFilterPlacementModifier.of(8), 
/* 482 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 484 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 486 */     PlacedFeatures.register(featureRegisterable, BROWN_MUSHROOM_NETHER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference23, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 490 */           (PlacementModifier)RarityFilterPlacementModifier.of(2), 
/* 491 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.BOTTOM_TO_TOP_RANGE, 
/*     */           
/* 493 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 495 */     PlacedFeatures.register(featureRegisterable, RED_MUSHROOM_NETHER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference24, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 499 */           (PlacementModifier)RarityFilterPlacementModifier.of(2), 
/* 500 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.BOTTOM_TO_TOP_RANGE, 
/*     */           
/* 502 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 504 */     PlacedFeatures.register(featureRegisterable, BROWN_MUSHROOM_NORMAL, (RegistryEntry<ConfiguredFeature<?, ?>>)reference23, mushroomModifiers(256, null));
/* 505 */     PlacedFeatures.register(featureRegisterable, RED_MUSHROOM_NORMAL, (RegistryEntry<ConfiguredFeature<?, ?>>)reference24, mushroomModifiers(512, null));
/* 506 */     PlacedFeatures.register(featureRegisterable, BROWN_MUSHROOM_TAIGA, (RegistryEntry<ConfiguredFeature<?, ?>>)reference23, mushroomModifiers(4, null));
/* 507 */     PlacedFeatures.register(featureRegisterable, RED_MUSHROOM_TAIGA, (RegistryEntry<ConfiguredFeature<?, ?>>)reference24, mushroomModifiers(256, null));
/* 508 */     PlacedFeatures.register(featureRegisterable, BROWN_MUSHROOM_OLD_GROWTH, (RegistryEntry<ConfiguredFeature<?, ?>>)reference23, mushroomModifiers(4, (PlacementModifier)CountPlacementModifier.of(3)));
/* 509 */     PlacedFeatures.register(featureRegisterable, RED_MUSHROOM_OLD_GROWTH, (RegistryEntry<ConfiguredFeature<?, ?>>)reference24, mushroomModifiers(171, null));
/* 510 */     PlacedFeatures.register(featureRegisterable, BROWN_MUSHROOM_SWAMP, (RegistryEntry<ConfiguredFeature<?, ?>>)reference23, mushroomModifiers(0, (PlacementModifier)CountPlacementModifier.of(2)));
/* 511 */     PlacedFeatures.register(featureRegisterable, RED_MUSHROOM_SWAMP, (RegistryEntry<ConfiguredFeature<?, ?>>)reference24, mushroomModifiers(64, null));
/* 512 */     PlacedFeatures.register(featureRegisterable, FLOWER_WARM, (RegistryEntry<ConfiguredFeature<?, ?>>)reference25, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 516 */           (PlacementModifier)RarityFilterPlacementModifier.of(16), 
/* 517 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 519 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 521 */     PlacedFeatures.register(featureRegisterable, FLOWER_DEFAULT, (RegistryEntry<ConfiguredFeature<?, ?>>)reference25, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 525 */           (PlacementModifier)RarityFilterPlacementModifier.of(32), 
/* 526 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 528 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 530 */     PlacedFeatures.register(featureRegisterable, FLOWER_FLOWER_FOREST, (RegistryEntry<ConfiguredFeature<?, ?>>)reference26, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 534 */           (PlacementModifier)CountPlacementModifier.of(3), 
/* 535 */           (PlacementModifier)RarityFilterPlacementModifier.of(2), 
/* 536 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 538 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 540 */     PlacedFeatures.register(featureRegisterable, FLOWER_SWAMP, (RegistryEntry<ConfiguredFeature<?, ?>>)reference27, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 544 */           (PlacementModifier)RarityFilterPlacementModifier.of(32), 
/* 545 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 547 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 549 */     PlacedFeatures.register(featureRegisterable, FLOWER_PLAIN, (RegistryEntry<ConfiguredFeature<?, ?>>)reference28, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 553 */           (PlacementModifier)NoiseThresholdCountPlacementModifier.of(-0.8D, 15, 4), 
/* 554 */           (PlacementModifier)RarityFilterPlacementModifier.of(32), 
/* 555 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 557 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 559 */     PlacedFeatures.register(featureRegisterable, FLOWER_CHERRY, (RegistryEntry<ConfiguredFeature<?, ?>>)reference30, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 563 */           (PlacementModifier)NoiseThresholdCountPlacementModifier.of(-0.8D, 5, 10), 
/* 564 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 566 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 568 */     PlacedFeatures.register(featureRegisterable, FLOWER_MEADOW, (RegistryEntry<ConfiguredFeature<?, ?>>)reference29, new PlacementModifier[] {
/* 569 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 571 */     PlacedFeatures.register(featureRegisterable, FLOWER_PALE_GARDEN, (RegistryEntry<ConfiguredFeature<?, ?>>)reference31, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 575 */           (PlacementModifier)RarityFilterPlacementModifier.of(32), 
/* 576 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 578 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 580 */     PlacedFeatures.register(featureRegisterable, WILDFLOWERS_BIRCH_FOREST, (RegistryEntry<ConfiguredFeature<?, ?>>)reference32, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 584 */           (PlacementModifier)CountPlacementModifier.of(3), 
/* 585 */           (PlacementModifier)RarityFilterPlacementModifier.of(2), 
/* 586 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 588 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 590 */     PlacedFeatures.register(featureRegisterable, WILDFLOWERS_MEADOW, (RegistryEntry<ConfiguredFeature<?, ?>>)reference33, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 594 */           (PlacementModifier)NoiseThresholdCountPlacementModifier.of(-0.8D, 5, 10), 
/* 595 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 597 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 599 */     SurfaceWaterDepthFilterPlacementModifier surfaceWaterDepthFilterPlacementModifier = SurfaceWaterDepthFilterPlacementModifier.of(0);
/* 600 */     PlacedFeatures.register(featureRegisterable, TREES_PLAINS, (RegistryEntry<ConfiguredFeature<?, ?>>)reference34, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 604 */           PlacedFeatures.createCountExtraModifier(0, 0.05F, 1), 
/* 605 */           (PlacementModifier)SquarePlacementModifier.of(), (PlacementModifier)surfaceWaterDepthFilterPlacementModifier, PlacedFeatures.OCEAN_FLOOR_HEIGHTMAP, 
/*     */ 
/*     */           
/* 608 */           (PlacementModifier)BlockFilterPlacementModifier.of(BlockPredicate.wouldSurvive(Blocks.OAK_SAPLING.getDefaultState(), (Vec3i)BlockPos.ORIGIN)), 
/* 609 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 611 */     PlacedFeatures.register(featureRegisterable, DARK_FOREST_VEGETATION, (RegistryEntry<ConfiguredFeature<?, ?>>)reference35, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 615 */           (PlacementModifier)CountPlacementModifier.of(16), 
/* 616 */           (PlacementModifier)SquarePlacementModifier.of(), (PlacementModifier)surfaceWaterDepthFilterPlacementModifier, PlacedFeatures.OCEAN_FLOOR_HEIGHTMAP, 
/*     */ 
/*     */           
/* 619 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 621 */     PlacedFeatures.register(featureRegisterable, PALE_GARDEN_VEGETATION, (RegistryEntry<ConfiguredFeature<?, ?>>)reference36, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 625 */           (PlacementModifier)CountPlacementModifier.of(16), 
/* 626 */           (PlacementModifier)SquarePlacementModifier.of(), (PlacementModifier)surfaceWaterDepthFilterPlacementModifier, PlacedFeatures.OCEAN_FLOOR_HEIGHTMAP, 
/*     */ 
/*     */           
/* 629 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 631 */     PlacedFeatures.register(featureRegisterable, FLOWER_FOREST_FLOWERS, (RegistryEntry<ConfiguredFeature<?, ?>>)reference37, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 635 */           (PlacementModifier)RarityFilterPlacementModifier.of(7), 
/* 636 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 638 */           (PlacementModifier)CountPlacementModifier.of((IntProvider)ClampedIntProvider.create((IntProvider)UniformIntProvider.create(-1, 3), 0, 3)), 
/* 639 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 641 */     PlacedFeatures.register(featureRegisterable, FOREST_FLOWERS, (RegistryEntry<ConfiguredFeature<?, ?>>)reference37, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 645 */           (PlacementModifier)RarityFilterPlacementModifier.of(7), 
/* 646 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 648 */           (PlacementModifier)CountPlacementModifier.of((IntProvider)ClampedIntProvider.create((IntProvider)UniformIntProvider.create(-3, 1), 0, 1)), 
/* 649 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 651 */     PlacedFeatures.register(featureRegisterable, PALE_GARDEN_FLOWERS, (RegistryEntry<ConfiguredFeature<?, ?>>)reference38, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 655 */           (PlacementModifier)RarityFilterPlacementModifier.of(8), 
/* 656 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_NO_LEAVES_HEIGHTMAP, 
/*     */           
/* 658 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 660 */     PlacedFeatures.register(featureRegisterable, PALE_MOSS_PATCH, (RegistryEntry<ConfiguredFeature<?, ?>>)reference39, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 664 */           (PlacementModifier)CountPlacementModifier.of(1), 
/* 665 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_NO_LEAVES_HEIGHTMAP, 
/*     */           
/* 667 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 669 */     PlacedFeatures.register(featureRegisterable, TREES_FLOWER_FOREST, (RegistryEntry<ConfiguredFeature<?, ?>>)reference40, treeModifiers(PlacedFeatures.createCountExtraModifier(6, 0.1F, 1)));
/* 670 */     PlacedFeatures.register(featureRegisterable, TREES_MEADOW, (RegistryEntry<ConfiguredFeature<?, ?>>)reference41, treeModifiers((PlacementModifier)RarityFilterPlacementModifier.of(100)));
/* 671 */     PlacedFeatures.register(featureRegisterable, TREES_CHERRY, (RegistryEntry<ConfiguredFeature<?, ?>>)reference46, 
/*     */ 
/*     */ 
/*     */         
/* 675 */         treeModifiersWithWouldSurvive(PlacedFeatures.createCountExtraModifier(10, 0.1F, 1), Blocks.CHERRY_SAPLING));
/*     */     
/* 677 */     PlacedFeatures.register(featureRegisterable, TREES_TAIGA, (RegistryEntry<ConfiguredFeature<?, ?>>)reference42, treeModifiers(PlacedFeatures.createCountExtraModifier(10, 0.1F, 1)));
/* 678 */     PlacedFeatures.register(featureRegisterable, TREES_GROVE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference44, treeModifiers(PlacedFeatures.createCountExtraModifier(10, 0.1F, 1)));
/* 679 */     PlacedFeatures.register(featureRegisterable, TREES_BADLANDS, (RegistryEntry<ConfiguredFeature<?, ?>>)reference43, 
/* 680 */         treeModifiersWithWouldSurvive(PlacedFeatures.createCountExtraModifier(5, 0.1F, 1), Blocks.OAK_SAPLING));
/*     */     
/* 682 */     PlacedFeatures.register(featureRegisterable, TREES_SNOWY, (RegistryEntry<ConfiguredFeature<?, ?>>)reference45, 
/* 683 */         treeModifiersWithWouldSurvive(PlacedFeatures.createCountExtraModifier(0, 0.1F, 1), Blocks.SPRUCE_SAPLING));
/*     */     
/* 685 */     PlacedFeatures.register(featureRegisterable, TREES_SWAMP, (RegistryEntry<ConfiguredFeature<?, ?>>)reference47, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 689 */           PlacedFeatures.createCountExtraModifier(2, 0.1F, 1), 
/* 690 */           (PlacementModifier)SquarePlacementModifier.of(), 
/* 691 */           (PlacementModifier)SurfaceWaterDepthFilterPlacementModifier.of(2), PlacedFeatures.OCEAN_FLOOR_HEIGHTMAP, 
/*     */           
/* 693 */           (PlacementModifier)BiomePlacementModifier.of(), 
/* 694 */           (PlacementModifier)BlockFilterPlacementModifier.of(BlockPredicate.wouldSurvive(Blocks.OAK_SAPLING.getDefaultState(), (Vec3i)BlockPos.ORIGIN))
/*     */         });
/* 696 */     PlacedFeatures.register(featureRegisterable, TREES_WINDSWEPT_SAVANNA, (RegistryEntry<ConfiguredFeature<?, ?>>)reference48, treeModifiers(PlacedFeatures.createCountExtraModifier(2, 0.1F, 1)));
/* 697 */     PlacedFeatures.register(featureRegisterable, TREES_SAVANNA, (RegistryEntry<ConfiguredFeature<?, ?>>)reference48, treeModifiers(PlacedFeatures.createCountExtraModifier(1, 0.1F, 1)));
/* 698 */     PlacedFeatures.register(featureRegisterable, BIRCH_TALL, (RegistryEntry<ConfiguredFeature<?, ?>>)reference49, treeModifiers(PlacedFeatures.createCountExtraModifier(10, 0.1F, 1)));
/* 699 */     PlacedFeatures.register(featureRegisterable, TREES_BIRCH, (RegistryEntry<ConfiguredFeature<?, ?>>)reference50, 
/* 700 */         treeModifiersWithWouldSurvive(PlacedFeatures.createCountExtraModifier(10, 0.1F, 1), Blocks.BIRCH_SAPLING));
/*     */     
/* 702 */     PlacedFeatures.register(featureRegisterable, TREES_WINDSWEPT_FOREST, (RegistryEntry<ConfiguredFeature<?, ?>>)reference51, treeModifiers(PlacedFeatures.createCountExtraModifier(3, 0.1F, 1)));
/* 703 */     PlacedFeatures.register(featureRegisterable, TREES_WINDSWEPT_HILLS, (RegistryEntry<ConfiguredFeature<?, ?>>)reference51, treeModifiers(PlacedFeatures.createCountExtraModifier(0, 0.1F, 1)));
/* 704 */     PlacedFeatures.register(featureRegisterable, TREES_WATER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference52, treeModifiers(PlacedFeatures.createCountExtraModifier(0, 0.1F, 1)));
/* 705 */     PlacedFeatures.register(featureRegisterable, TREES_BIRCH_AND_OAK, (RegistryEntry<ConfiguredFeature<?, ?>>)reference53, treeModifiers(PlacedFeatures.createCountExtraModifier(10, 0.1F, 1)));
/* 706 */     PlacedFeatures.register(featureRegisterable, TREES_SPARSE_JUNGLE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference54, treeModifiers(PlacedFeatures.createCountExtraModifier(2, 0.1F, 1)));
/* 707 */     PlacedFeatures.register(featureRegisterable, TREES_OLD_GROWTH_SPRUCE_TAIGA, (RegistryEntry<ConfiguredFeature<?, ?>>)reference55, 
/* 708 */         treeModifiers(PlacedFeatures.createCountExtraModifier(10, 0.1F, 1)));
/*     */     
/* 710 */     PlacedFeatures.register(featureRegisterable, TREES_OLD_GROWTH_PINE_TAIGA, (RegistryEntry<ConfiguredFeature<?, ?>>)reference56, 
/* 711 */         treeModifiers(PlacedFeatures.createCountExtraModifier(10, 0.1F, 1)));
/*     */     
/* 713 */     PlacedFeatures.register(featureRegisterable, TREES_JUNGLE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference57, treeModifiers(PlacedFeatures.createCountExtraModifier(50, 0.1F, 1)));
/* 714 */     PlacedFeatures.register(featureRegisterable, BAMBOO_VEGETATION, (RegistryEntry<ConfiguredFeature<?, ?>>)reference58, treeModifiers(PlacedFeatures.createCountExtraModifier(30, 0.1F, 1)));
/* 715 */     PlacedFeatures.register(featureRegisterable, MUSHROOM_ISLAND_VEGETATION, (RegistryEntry<ConfiguredFeature<?, ?>>)reference59, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 719 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, 
/*     */           
/* 721 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 723 */     PlacedFeatures.register(featureRegisterable, TREES_MANGROVE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference60, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 727 */           (PlacementModifier)CountPlacementModifier.of(25), 
/* 728 */           (PlacementModifier)SquarePlacementModifier.of(), 
/* 729 */           (PlacementModifier)SurfaceWaterDepthFilterPlacementModifier.of(5), PlacedFeatures.OCEAN_FLOOR_HEIGHTMAP, 
/*     */           
/* 731 */           (PlacementModifier)BiomePlacementModifier.of(), 
/* 732 */           (PlacementModifier)BlockFilterPlacementModifier.of(BlockPredicate.wouldSurvive(Blocks.MANGROVE_PROPAGULE.getDefaultState(), (Vec3i)BlockPos.ORIGIN))
/*     */         });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\VegetationPlacedFeatures.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */