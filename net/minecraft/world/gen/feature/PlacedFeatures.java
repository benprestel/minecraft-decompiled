/*     */ package net.minecraft.world.gen.feature;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.registry.Registerable;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.collection.Pool;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.intprovider.ConstantIntProvider;
/*     */ import net.minecraft.util.math.intprovider.IntProvider;
/*     */ import net.minecraft.util.math.intprovider.WeightedListIntProvider;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.gen.YOffset;
/*     */ import net.minecraft.world.gen.blockpredicate.BlockPredicate;
/*     */ import net.minecraft.world.gen.placementmodifier.AbstractConditionalPlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.BlockFilterPlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.CountPlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.HeightRangePlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.HeightmapPlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.PlacementModifier;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PlacedFeatures
/*     */ {
/*     */   public static final PlacementModifier MOTION_BLOCKING_HEIGHTMAP = (PlacementModifier)HeightmapPlacementModifier.of(Heightmap.Type.MOTION_BLOCKING);
/*     */   public static final PlacementModifier MOTION_BLOCKING_NO_LEAVES_HEIGHTMAP = (PlacementModifier)HeightmapPlacementModifier.of(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES);
/*     */   public static final PlacementModifier OCEAN_FLOOR_WG_HEIGHTMAP = (PlacementModifier)HeightmapPlacementModifier.of(Heightmap.Type.OCEAN_FLOOR_WG);
/*     */   public static final PlacementModifier WORLD_SURFACE_WG_HEIGHTMAP = (PlacementModifier)HeightmapPlacementModifier.of(Heightmap.Type.WORLD_SURFACE_WG);
/*     */   public static final PlacementModifier OCEAN_FLOOR_HEIGHTMAP = (PlacementModifier)HeightmapPlacementModifier.of(Heightmap.Type.OCEAN_FLOOR);
/*     */   
/*     */   public static void bootstrap(Registerable<PlacedFeature> featureRegisterable) {
/*  38 */     OceanPlacedFeatures.bootstrap(featureRegisterable);
/*  39 */     UndergroundPlacedFeatures.bootstrap(featureRegisterable);
/*  40 */     EndPlacedFeatures.bootstrap(featureRegisterable);
/*  41 */     MiscPlacedFeatures.bootstrap(featureRegisterable);
/*  42 */     NetherPlacedFeatures.bootstrap(featureRegisterable);
/*  43 */     OrePlacedFeatures.bootstrap(featureRegisterable);
/*  44 */     TreePlacedFeatures.bootstrap(featureRegisterable);
/*  45 */     VegetationPlacedFeatures.bootstrap(featureRegisterable);
/*  46 */     VillagePlacedFeatures.bootstrap(featureRegisterable);
/*     */   }
/*     */   public static final PlacementModifier BOTTOM_TO_TOP_RANGE = (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.getBottom(), YOffset.getTop()); public static final PlacementModifier TEN_ABOVE_AND_BELOW_RANGE = (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.aboveBottom(10), YOffset.belowTop(10)); public static final PlacementModifier EIGHT_ABOVE_AND_BELOW_RANGE = (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.aboveBottom(8), YOffset.belowTop(8)); public static final PlacementModifier FOUR_ABOVE_AND_BELOW_RANGE = (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.aboveBottom(4), YOffset.belowTop(4)); public static final PlacementModifier BOTTOM_TO_120_RANGE = (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.getBottom(), YOffset.fixed(256));
/*     */   public static RegistryKey<PlacedFeature> of(String id) {
/*  50 */     return RegistryKey.of(RegistryKeys.PLACED_FEATURE, Identifier.ofVanilla(id));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void register(Registerable<PlacedFeature> featureRegisterable, RegistryKey<PlacedFeature> key, RegistryEntry<ConfiguredFeature<?, ?>> feature, List<PlacementModifier> modifiers) {
/*  59 */     featureRegisterable.register(key, new PlacedFeature(feature, List.copyOf(modifiers)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void register(Registerable<PlacedFeature> featureRegisterable, RegistryKey<PlacedFeature> key, RegistryEntry<ConfiguredFeature<?, ?>> feature, PlacementModifier... modifiers) {
/*  68 */     register(featureRegisterable, key, feature, List.of(modifiers));
/*     */   }
/*     */   
/*     */   public static PlacementModifier createCountExtraModifier(int count, float extraChance, int extraCount) {
/*  72 */     float f = 1.0F / extraChance;
/*  73 */     if (Math.abs(f - (int)f) > 1.0E-5F) {
/*  74 */       throw new IllegalStateException("Chance data cannot be represented as list weight");
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  79 */     Pool<IntProvider> pool = Pool.builder().add(ConstantIntProvider.create(count), (int)f - 1).add(ConstantIntProvider.create(count + extraCount), 1).build();
/*  80 */     return (PlacementModifier)CountPlacementModifier.of((IntProvider)new WeightedListIntProvider(pool));
/*     */   }
/*     */ 
/*     */   
/*     */   public static AbstractConditionalPlacementModifier isAir() {
/*  85 */     return (AbstractConditionalPlacementModifier)BlockFilterPlacementModifier.of(BlockPredicate.IS_AIR);
/*     */   }
/*     */   
/*     */   public static BlockFilterPlacementModifier wouldSurvive(Block block) {
/*  89 */     return BlockFilterPlacementModifier.of(BlockPredicate.wouldSurvive(block.getDefaultState(), (Vec3i)BlockPos.ORIGIN));
/*     */   }
/*     */   
/*     */   public static RegistryEntry<PlacedFeature> createEntry(RegistryEntry<ConfiguredFeature<?, ?>> feature, PlacementModifier... modifiers) {
/*  93 */     return RegistryEntry.of(new PlacedFeature(feature, List.of(modifiers)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static <FC extends FeatureConfig, F extends Feature<FC>> RegistryEntry<PlacedFeature> createEntry(F feature, FC featureConfig, PlacementModifier... modifiers) {
/*  99 */     return createEntry(RegistryEntry.of(new ConfiguredFeature<>(feature, featureConfig)), modifiers);
/*     */   }
/*     */   
/*     */   public static <FC extends FeatureConfig, F extends Feature<FC>> RegistryEntry<PlacedFeature> createEntry(F feature, FC featureConfig) {
/* 103 */     return createEntry(feature, featureConfig, BlockPredicate.IS_AIR);
/*     */   }
/*     */   
/*     */   public static <FC extends FeatureConfig, F extends Feature<FC>> RegistryEntry<PlacedFeature> createEntry(F feature, FC featureConfig, BlockPredicate predicate) {
/* 107 */     return createEntry(feature, featureConfig, new PlacementModifier[] { (PlacementModifier)BlockFilterPlacementModifier.of(predicate) });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\PlacedFeatures.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */