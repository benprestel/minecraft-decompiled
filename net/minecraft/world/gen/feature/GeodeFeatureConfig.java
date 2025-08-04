/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function13;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*    */ 
/*    */ public class GeodeFeatureConfig implements FeatureConfig {
/* 11 */   public static final Codec<Double> RANGE = Codec.doubleRange(0.0D, 1.0D); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)GeodeLayerConfig.CODEC.fieldOf("blocks").forGetter(()), (App)GeodeLayerThicknessConfig.CODEC.fieldOf("layers").forGetter(()), (App)GeodeCrackConfig.CODEC.fieldOf("crack").forGetter(()), (App)RANGE.fieldOf("use_potential_placements_chance").orElse(Double.valueOf(0.35D)).forGetter(()), (App)RANGE.fieldOf("use_alternate_layer0_chance").orElse(Double.valueOf(0.0D)).forGetter(()), (App)Codec.BOOL.fieldOf("placements_require_layer0_alternate").orElse(Boolean.valueOf(true)).forGetter(()), (App)IntProvider.createValidatingCodec(1, 20).fieldOf("outer_wall_distance").orElse(UniformIntProvider.create(4, 5)).forGetter(()), (App)IntProvider.createValidatingCodec(1, 20).fieldOf("distribution_points").orElse(UniformIntProvider.create(3, 4)).forGetter(()), (App)IntProvider.createValidatingCodec(0, 10).fieldOf("point_offset").orElse(UniformIntProvider.create(1, 2)).forGetter(()), (App)Codec.INT.fieldOf("min_gen_offset").orElse(Integer.valueOf(-16)).forGetter(()), (App)Codec.INT.fieldOf("max_gen_offset").orElse(Integer.valueOf(16)).forGetter(()), (App)RANGE.fieldOf("noise_multiplier").orElse(Double.valueOf(0.05D)).forGetter(()), (App)Codec.INT.fieldOf("invalid_blocks_threshold").forGetter(())).apply((Applicative)instance, GeodeFeatureConfig::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static final Codec<GeodeFeatureConfig> CODEC;
/*    */ 
/*    */ 
/*    */   
/*    */   public final GeodeLayerConfig layerConfig;
/*    */ 
/*    */ 
/*    */   
/*    */   public final GeodeLayerThicknessConfig layerThicknessConfig;
/*    */ 
/*    */   
/*    */   public final GeodeCrackConfig crackConfig;
/*    */ 
/*    */   
/*    */   public final double usePotentialPlacementsChance;
/*    */ 
/*    */   
/*    */   public final double useAlternateLayer0Chance;
/*    */ 
/*    */   
/*    */   public final boolean placementsRequireLayer0Alternate;
/*    */ 
/*    */   
/*    */   public final IntProvider outerWallDistance;
/*    */ 
/*    */   
/*    */   public final IntProvider distributionPoints;
/*    */ 
/*    */   
/*    */   public final IntProvider pointOffset;
/*    */ 
/*    */   
/*    */   public final int minGenOffset;
/*    */ 
/*    */   
/*    */   public final int maxGenOffset;
/*    */ 
/*    */   
/*    */   public final double noiseMultiplier;
/*    */ 
/*    */   
/*    */   public final int invalidBlocksThreshold;
/*    */ 
/*    */ 
/*    */   
/*    */   public GeodeFeatureConfig(GeodeLayerConfig layerConfig, GeodeLayerThicknessConfig layerThicknessConfig, GeodeCrackConfig crackConfig, double usePotentialPlacementsChance, double useAlternateLayer0Chance, boolean placementsRequireLayer0Alternate, IntProvider outerWallDistance, IntProvider distributionPoints, IntProvider pointOffset, int maxDistributionPoints, int minPointOffset, double noiseMultiplier, int maxGenOffset) {
/* 63 */     this.layerConfig = layerConfig;
/* 64 */     this.layerThicknessConfig = layerThicknessConfig;
/* 65 */     this.crackConfig = crackConfig;
/* 66 */     this.usePotentialPlacementsChance = usePotentialPlacementsChance;
/* 67 */     this.useAlternateLayer0Chance = useAlternateLayer0Chance;
/* 68 */     this.placementsRequireLayer0Alternate = placementsRequireLayer0Alternate;
/* 69 */     this.outerWallDistance = outerWallDistance;
/* 70 */     this.distributionPoints = distributionPoints;
/* 71 */     this.pointOffset = pointOffset;
/* 72 */     this.minGenOffset = maxDistributionPoints;
/* 73 */     this.maxGenOffset = minPointOffset;
/* 74 */     this.noiseMultiplier = noiseMultiplier;
/* 75 */     this.invalidBlocksThreshold = maxGenOffset;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\GeodeFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */