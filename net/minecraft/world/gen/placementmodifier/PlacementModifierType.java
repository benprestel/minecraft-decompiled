/*    */ package net.minecraft.world.gen.placementmodifier;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface PlacementModifierType<P extends PlacementModifier>
/*    */ {
/*    */   public static final PlacementModifierType<BlockFilterPlacementModifier> BLOCK_PREDICATE_FILTER = register("block_predicate_filter", BlockFilterPlacementModifier.MODIFIER_CODEC);
/*    */   public static final PlacementModifierType<RarityFilterPlacementModifier> RARITY_FILTER = register("rarity_filter", RarityFilterPlacementModifier.MODIFIER_CODEC);
/*    */   public static final PlacementModifierType<SurfaceThresholdFilterPlacementModifier> SURFACE_RELATIVE_THRESHOLD_FILTER = register("surface_relative_threshold_filter", SurfaceThresholdFilterPlacementModifier.MODIFIER_CODEC);
/*    */   public static final PlacementModifierType<SurfaceWaterDepthFilterPlacementModifier> SURFACE_WATER_DEPTH_FILTER = register("surface_water_depth_filter", SurfaceWaterDepthFilterPlacementModifier.MODIFIER_CODEC);
/*    */   public static final PlacementModifierType<BiomePlacementModifier> BIOME = register("biome", BiomePlacementModifier.MODIFIER_CODEC);
/*    */   public static final PlacementModifierType<CountPlacementModifier> COUNT = register("count", CountPlacementModifier.MODIFIER_CODEC);
/*    */   public static final PlacementModifierType<NoiseBasedCountPlacementModifier> NOISE_BASED_COUNT = register("noise_based_count", NoiseBasedCountPlacementModifier.MODIFIER_CODEC);
/*    */   public static final PlacementModifierType<NoiseThresholdCountPlacementModifier> NOISE_THRESHOLD_COUNT = register("noise_threshold_count", NoiseThresholdCountPlacementModifier.MODIFIER_CODEC);
/*    */   public static final PlacementModifierType<CountMultilayerPlacementModifier> COUNT_ON_EVERY_LAYER = register("count_on_every_layer", CountMultilayerPlacementModifier.MODIFIER_CODEC);
/*    */   public static final PlacementModifierType<EnvironmentScanPlacementModifier> ENVIRONMENT_SCAN = register("environment_scan", EnvironmentScanPlacementModifier.MODIFIER_CODEC);
/*    */   public static final PlacementModifierType<HeightmapPlacementModifier> HEIGHTMAP = register("heightmap", HeightmapPlacementModifier.MODIFIER_CODEC);
/*    */   public static final PlacementModifierType<HeightRangePlacementModifier> HEIGHT_RANGE = register("height_range", HeightRangePlacementModifier.MODIFIER_CODEC);
/*    */   public static final PlacementModifierType<SquarePlacementModifier> IN_SQUARE = register("in_square", SquarePlacementModifier.MODIFIER_CODEC);
/*    */   public static final PlacementModifierType<RandomOffsetPlacementModifier> RANDOM_OFFSET = register("random_offset", RandomOffsetPlacementModifier.MODIFIER_CODEC);
/*    */   public static final PlacementModifierType<FixedPlacementModifier> FIXED_PLACEMENT = register("fixed_placement", FixedPlacementModifier.CODEC);
/*    */   
/*    */   MapCodec<P> codec();
/*    */   
/*    */   private static <P extends PlacementModifier> PlacementModifierType<P> register(String id, MapCodec<P> codec) {
/* 35 */     return (PlacementModifierType<P>)Registry.register(Registries.PLACEMENT_MODIFIER_TYPE, id, () -> mapCodec);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\placementmodifier\PlacementModifierType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */