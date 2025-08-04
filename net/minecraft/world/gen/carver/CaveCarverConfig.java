/*    */ package net.minecraft.world.gen.carver;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.util.math.floatprovider.FloatProvider;
/*    */ import net.minecraft.world.gen.YOffset;
/*    */ import net.minecraft.world.gen.heightprovider.HeightProvider;
/*    */ 
/*    */ public class CaveCarverConfig extends CarverConfig {
/*    */   static {
/* 13 */     CAVE_CODEC = RecordCodecBuilder.create(instance -> instance.group((App)CarverConfig.CONFIG_CODEC.forGetter(()), (App)FloatProvider.VALUE_CODEC.fieldOf("horizontal_radius_multiplier").forGetter(()), (App)FloatProvider.VALUE_CODEC.fieldOf("vertical_radius_multiplier").forGetter(()), (App)FloatProvider.createValidatedCodec(-1.0F, 1.0F).fieldOf("floor_level").forGetter(())).apply((Applicative)instance, CaveCarverConfig::new));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static final Codec<CaveCarverConfig> CAVE_CODEC;
/*    */ 
/*    */ 
/*    */   
/*    */   public final FloatProvider horizontalRadiusMultiplier;
/*    */ 
/*    */ 
/*    */   
/*    */   public final FloatProvider verticalRadiusMultiplier;
/*    */ 
/*    */ 
/*    */   
/*    */   final FloatProvider floorLevel;
/*    */ 
/*    */ 
/*    */   
/*    */   public CaveCarverConfig(float probability, HeightProvider y, FloatProvider yScale, YOffset lavaLevel, CarverDebugConfig debugConfig, RegistryEntryList<Block> replaceable, FloatProvider horizontalRadiusMultiplier, FloatProvider verticalRadiusMultiplier, FloatProvider floorLevel) {
/* 36 */     super(probability, y, yScale, lavaLevel, debugConfig, replaceable);
/* 37 */     this.horizontalRadiusMultiplier = horizontalRadiusMultiplier;
/* 38 */     this.verticalRadiusMultiplier = verticalRadiusMultiplier;
/* 39 */     this.floorLevel = floorLevel;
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
/*    */   public CaveCarverConfig(float probability, HeightProvider y, FloatProvider yScale, YOffset lavaLevel, RegistryEntryList<Block> replaceable, FloatProvider horizontalRadiusMultiplier, FloatProvider verticalRadiusMultiplier, FloatProvider floorLevel) {
/* 52 */     this(probability, y, yScale, lavaLevel, CarverDebugConfig.DEFAULT, replaceable, horizontalRadiusMultiplier, verticalRadiusMultiplier, floorLevel);
/*    */   }
/*    */ 
/*    */   
/*    */   public CaveCarverConfig(CarverConfig config, FloatProvider horizontalRadiusMultiplier, FloatProvider verticalRadiusMultiplier, FloatProvider floorLevel) {
/* 57 */     this(config.probability, config.y, config.yScale, config.lavaLevel, config.debugConfig, config.replaceable, horizontalRadiusMultiplier, verticalRadiusMultiplier, floorLevel);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\carver\CaveCarverConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */