/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ 
/*    */ public class UnderwaterMagmaFeatureConfig implements FeatureConfig {
/*    */   static {
/*  8 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.intRange(0, 512).fieldOf("floor_search_range").forGetter(()), (App)Codec.intRange(0, 64).fieldOf("placement_radius_around_floor").forGetter(()), (App)Codec.floatRange(0.0F, 1.0F).fieldOf("placement_probability_per_valid_position").forGetter(())).apply((Applicative)instance, UnderwaterMagmaFeatureConfig::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final Codec<UnderwaterMagmaFeatureConfig> CODEC;
/*    */   
/*    */   public final int floorSearchRange;
/*    */   
/*    */   public final int placementRadiusAroundFloor;
/*    */   public final float placementProbabilityPerValidPosition;
/*    */   
/*    */   public UnderwaterMagmaFeatureConfig(int minDistanceBelowSurface, int floorSearchRange, float placementProbabilityPerValidPosition) {
/* 20 */     this.floorSearchRange = minDistanceBelowSurface;
/* 21 */     this.placementRadiusAroundFloor = floorSearchRange;
/* 22 */     this.placementProbabilityPerValidPosition = placementProbabilityPerValidPosition;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\UnderwaterMagmaFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */