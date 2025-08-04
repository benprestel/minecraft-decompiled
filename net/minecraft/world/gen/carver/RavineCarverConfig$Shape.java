/*    */ package net.minecraft.world.gen.carver;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function6;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ import net.minecraft.util.math.floatprovider.FloatProvider;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Shape
/*    */ {
/*    */   public static final Codec<Shape> CODEC;
/*    */   public final FloatProvider distanceFactor;
/*    */   public final FloatProvider thickness;
/*    */   public final int widthSmoothness;
/*    */   public final FloatProvider horizontalRadiusFactor;
/*    */   public final float verticalRadiusDefaultFactor;
/*    */   public final float verticalRadiusCenterFactor;
/*    */   
/*    */   static {
/* 45 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)FloatProvider.VALUE_CODEC.fieldOf("distance_factor").forGetter(()), (App)FloatProvider.VALUE_CODEC.fieldOf("thickness").forGetter(()), (App)Codecs.NON_NEGATIVE_INT.fieldOf("width_smoothness").forGetter(()), (App)FloatProvider.VALUE_CODEC.fieldOf("horizontal_radius_factor").forGetter(()), (App)Codec.FLOAT.fieldOf("vertical_radius_default_factor").forGetter(()), (App)Codec.FLOAT.fieldOf("vertical_radius_center_factor").forGetter(())).apply((Applicative)instance, Shape::new));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Shape(FloatProvider distanceFactor, FloatProvider thickness, int widthSmoothness, FloatProvider horizontalRadiusFactor, float verticalRadiusDefaultFactor, float verticalRadiusCenterFactor) {
/* 70 */     this.widthSmoothness = widthSmoothness;
/* 71 */     this.horizontalRadiusFactor = horizontalRadiusFactor;
/* 72 */     this.verticalRadiusDefaultFactor = verticalRadiusDefaultFactor;
/* 73 */     this.verticalRadiusCenterFactor = verticalRadiusCenterFactor;
/* 74 */     this.distanceFactor = distanceFactor;
/* 75 */     this.thickness = thickness;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\carver\RavineCarverConfig$Shape.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */