/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.math.floatprovider.FloatProvider;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ 
/*    */ public class DripstoneClusterFeatureConfig implements FeatureConfig {
/*    */   static {
/* 10 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.intRange(1, 512).fieldOf("floor_to_ceiling_search_range").forGetter(()), (App)IntProvider.createValidatingCodec(1, 128).fieldOf("height").forGetter(()), (App)IntProvider.createValidatingCodec(1, 128).fieldOf("radius").forGetter(()), (App)Codec.intRange(0, 64).fieldOf("max_stalagmite_stalactite_height_diff").forGetter(()), (App)Codec.intRange(1, 64).fieldOf("height_deviation").forGetter(()), (App)IntProvider.createValidatingCodec(0, 128).fieldOf("dripstone_block_layer_thickness").forGetter(()), (App)FloatProvider.createValidatedCodec(0.0F, 2.0F).fieldOf("density").forGetter(()), (App)FloatProvider.createValidatedCodec(0.0F, 2.0F).fieldOf("wetness").forGetter(()), (App)Codec.floatRange(0.0F, 1.0F).fieldOf("chance_of_dripstone_column_at_max_distance_from_center").forGetter(()), (App)Codec.intRange(1, 64).fieldOf("max_distance_from_edge_affecting_chance_of_dripstone_column").forGetter(()), (App)Codec.intRange(1, 64).fieldOf("max_distance_from_center_affecting_height_bias").forGetter(())).apply((Applicative)instance, DripstoneClusterFeatureConfig::new));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static final Codec<DripstoneClusterFeatureConfig> CODEC;
/*    */ 
/*    */   
/*    */   public final int floorToCeilingSearchRange;
/*    */ 
/*    */   
/*    */   public final IntProvider height;
/*    */ 
/*    */   
/*    */   public final IntProvider radius;
/*    */ 
/*    */   
/*    */   public final int maxStalagmiteStalactiteHeightDiff;
/*    */ 
/*    */   
/*    */   public final int heightDeviation;
/*    */ 
/*    */   
/*    */   public final IntProvider dripstoneBlockLayerThickness;
/*    */ 
/*    */   
/*    */   public final FloatProvider density;
/*    */ 
/*    */   
/*    */   public final FloatProvider wetness;
/*    */ 
/*    */   
/*    */   public final float chanceOfDripstoneColumnAtMaxDistanceFromCenter;
/*    */ 
/*    */   
/*    */   public final int maxDistanceFromCenterAffectingChanceOfDripstoneColumn;
/*    */ 
/*    */   
/*    */   public final int maxDistanceFromCenterAffectingHeightBias;
/*    */ 
/*    */ 
/*    */   
/*    */   public DripstoneClusterFeatureConfig(int floorToCeilingSearchRange, IntProvider height, IntProvider radius, int maxStalagmiteStalactiteHeightDiff, int heightDeviation, IntProvider dripstoneBlockLayerThickness, FloatProvider density, FloatProvider wetness, float wetnessMean, int maxDistanceFromCenterAffectingChanceOfDripstoneColumn, int maxDistanceFromCenterAffectingHeightBias) {
/* 54 */     this.floorToCeilingSearchRange = floorToCeilingSearchRange;
/* 55 */     this.height = height;
/* 56 */     this.radius = radius;
/* 57 */     this.maxStalagmiteStalactiteHeightDiff = maxStalagmiteStalactiteHeightDiff;
/* 58 */     this.heightDeviation = heightDeviation;
/* 59 */     this.dripstoneBlockLayerThickness = dripstoneBlockLayerThickness;
/* 60 */     this.density = density;
/* 61 */     this.wetness = wetness;
/* 62 */     this.chanceOfDripstoneColumnAtMaxDistanceFromCenter = wetnessMean;
/* 63 */     this.maxDistanceFromCenterAffectingChanceOfDripstoneColumn = maxDistanceFromCenterAffectingChanceOfDripstoneColumn;
/* 64 */     this.maxDistanceFromCenterAffectingHeightBias = maxDistanceFromCenterAffectingHeightBias;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\DripstoneClusterFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */