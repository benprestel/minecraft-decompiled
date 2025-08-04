/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.math.floatprovider.FloatProvider;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ 
/*    */ public class LargeDripstoneFeatureConfig implements FeatureConfig {
/*    */   static {
/* 10 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.intRange(1, 512).fieldOf("floor_to_ceiling_search_range").orElse(Integer.valueOf(30)).forGetter(()), (App)IntProvider.createValidatingCodec(1, 60).fieldOf("column_radius").forGetter(()), (App)FloatProvider.createValidatedCodec(0.0F, 20.0F).fieldOf("height_scale").forGetter(()), (App)Codec.floatRange(0.1F, 1.0F).fieldOf("max_column_radius_to_cave_height_ratio").forGetter(()), (App)FloatProvider.createValidatedCodec(0.1F, 10.0F).fieldOf("stalactite_bluntness").forGetter(()), (App)FloatProvider.createValidatedCodec(0.1F, 10.0F).fieldOf("stalagmite_bluntness").forGetter(()), (App)FloatProvider.createValidatedCodec(0.0F, 2.0F).fieldOf("wind_speed").forGetter(()), (App)Codec.intRange(0, 100).fieldOf("min_radius_for_wind").forGetter(()), (App)Codec.floatRange(0.0F, 5.0F).fieldOf("min_bluntness_for_wind").forGetter(())).apply((Applicative)instance, LargeDripstoneFeatureConfig::new));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final Codec<LargeDripstoneFeatureConfig> CODEC;
/*    */ 
/*    */   
/*    */   public final int floorToCeilingSearchRange;
/*    */ 
/*    */   
/*    */   public final IntProvider columnRadius;
/*    */ 
/*    */   
/*    */   public final FloatProvider heightScale;
/*    */ 
/*    */   
/*    */   public final float maxColumnRadiusToCaveHeightRatio;
/*    */ 
/*    */   
/*    */   public final FloatProvider stalactiteBluntness;
/*    */ 
/*    */   
/*    */   public final FloatProvider stalagmiteBluntness;
/*    */ 
/*    */   
/*    */   public final FloatProvider windSpeed;
/*    */   
/*    */   public final int minRadiusForWind;
/*    */   
/*    */   public final float minBluntnessForWind;
/*    */ 
/*    */   
/*    */   public LargeDripstoneFeatureConfig(int floorToCeilingSearchRange, IntProvider columnRadius, FloatProvider heightScale, float maxColumnRadiusToCaveHeightRatio, FloatProvider stalactiteBluntness, FloatProvider stalagmiteBluntness, FloatProvider windSpeed, int minRadiusForWind, float minBluntnessForWind) {
/* 44 */     this.floorToCeilingSearchRange = floorToCeilingSearchRange;
/* 45 */     this.columnRadius = columnRadius;
/* 46 */     this.heightScale = heightScale;
/* 47 */     this.maxColumnRadiusToCaveHeightRatio = maxColumnRadiusToCaveHeightRatio;
/* 48 */     this.stalactiteBluntness = stalactiteBluntness;
/* 49 */     this.stalagmiteBluntness = stalagmiteBluntness;
/* 50 */     this.windSpeed = windSpeed;
/* 51 */     this.minRadiusForWind = minRadiusForWind;
/* 52 */     this.minBluntnessForWind = minBluntnessForWind;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\LargeDripstoneFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */