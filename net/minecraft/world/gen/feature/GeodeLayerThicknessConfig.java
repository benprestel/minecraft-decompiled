/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ 
/*    */ public class GeodeLayerThicknessConfig {
/*  9 */   private static final Codec<Double> RANGE = Codec.doubleRange(0.01D, 50.0D); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)RANGE.fieldOf("filling").orElse(Double.valueOf(1.7D)).forGetter(()), (App)RANGE.fieldOf("inner_layer").orElse(Double.valueOf(2.2D)).forGetter(()), (App)RANGE.fieldOf("middle_layer").orElse(Double.valueOf(3.2D)).forGetter(()), (App)RANGE.fieldOf("outer_layer").orElse(Double.valueOf(4.2D)).forGetter(())).apply((Applicative)instance, GeodeLayerThicknessConfig::new)); }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final Codec<GeodeLayerThicknessConfig> CODEC;
/*    */   
/*    */   public final double filling;
/*    */   
/*    */   public final double innerLayer;
/*    */   
/*    */   public final double middleLayer;
/*    */   public final double outerLayer;
/*    */   
/*    */   public GeodeLayerThicknessConfig(double filling, double innerLayer, double middleLayer, double outerLayer) {
/* 23 */     this.filling = filling;
/* 24 */     this.innerLayer = innerLayer;
/* 25 */     this.middleLayer = middleLayer;
/* 26 */     this.outerLayer = outerLayer;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\GeodeLayerThicknessConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */