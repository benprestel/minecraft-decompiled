/*    */ package net.minecraft.world.gen.carver;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.datafixers.util.Function6;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.util.math.floatprovider.FloatProvider;
/*    */ import net.minecraft.world.gen.heightprovider.HeightProvider;
/*    */ 
/*    */ public class RavineCarverConfig extends CarverConfig {
/*    */   static {
/* 14 */     RAVINE_CODEC = RecordCodecBuilder.create(instance -> instance.group((App)CarverConfig.CONFIG_CODEC.forGetter(()), (App)FloatProvider.VALUE_CODEC.fieldOf("vertical_rotation").forGetter(()), (App)Shape.CODEC.fieldOf("shape").forGetter(())).apply((Applicative)instance, RavineCarverConfig::new));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static final Codec<RavineCarverConfig> RAVINE_CODEC;
/*    */ 
/*    */ 
/*    */   
/*    */   public final FloatProvider verticalRotation;
/*    */ 
/*    */ 
/*    */   
/*    */   public final Shape shape;
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public RavineCarverConfig(float probability, HeightProvider y, FloatProvider yScale, YOffset lavaLevel, CarverDebugConfig debugConfig, RegistryEntryList<Block> replaceable, FloatProvider verticalRotation, Shape shape) {
/* 34 */     super(probability, y, yScale, lavaLevel, debugConfig, replaceable);
/* 35 */     this.verticalRotation = verticalRotation;
/* 36 */     this.shape = shape;
/*    */   }
/*    */   
/*    */   public RavineCarverConfig(CarverConfig config, FloatProvider verticalRotation, Shape shape) {
/* 40 */     this(config.probability, config.y, config.yScale, config.lavaLevel, config.debugConfig, config.replaceable, verticalRotation, shape);
/*    */   }
/*    */   public static class Shape { public static final Codec<Shape> CODEC; public final FloatProvider distanceFactor; public final FloatProvider thickness;
/*    */     
/*    */     static {
/* 45 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)FloatProvider.VALUE_CODEC.fieldOf("distance_factor").forGetter(()), (App)FloatProvider.VALUE_CODEC.fieldOf("thickness").forGetter(()), (App)Codecs.NON_NEGATIVE_INT.fieldOf("width_smoothness").forGetter(()), (App)FloatProvider.VALUE_CODEC.fieldOf("horizontal_radius_factor").forGetter(()), (App)Codec.FLOAT.fieldOf("vertical_radius_default_factor").forGetter(()), (App)Codec.FLOAT.fieldOf("vertical_radius_center_factor").forGetter(())).apply((Applicative)instance, Shape::new));
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     public final int widthSmoothness;
/*    */ 
/*    */ 
/*    */     
/*    */     public final FloatProvider horizontalRadiusFactor;
/*    */ 
/*    */ 
/*    */     
/*    */     public final float verticalRadiusDefaultFactor;
/*    */ 
/*    */ 
/*    */     
/*    */     public final float verticalRadiusCenterFactor;
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     public Shape(FloatProvider distanceFactor, FloatProvider thickness, int widthSmoothness, FloatProvider horizontalRadiusFactor, float verticalRadiusDefaultFactor, float verticalRadiusCenterFactor) {
/* 70 */       this.widthSmoothness = widthSmoothness;
/* 71 */       this.horizontalRadiusFactor = horizontalRadiusFactor;
/* 72 */       this.verticalRadiusDefaultFactor = verticalRadiusDefaultFactor;
/* 73 */       this.verticalRadiusCenterFactor = verticalRadiusCenterFactor;
/* 74 */       this.distanceFactor = distanceFactor;
/* 75 */       this.thickness = thickness;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\carver\RavineCarverConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */