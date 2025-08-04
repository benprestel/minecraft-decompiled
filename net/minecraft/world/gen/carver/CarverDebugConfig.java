/*    */ package net.minecraft.world.gen.carver;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function5;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ 
/*    */ public class CarverDebugConfig
/*    */ {
/* 13 */   public static final CarverDebugConfig DEFAULT = new CarverDebugConfig(false, Blocks.ACACIA_BUTTON.getDefaultState(), Blocks.CANDLE.getDefaultState(), Blocks.ORANGE_STAINED_GLASS.getDefaultState(), Blocks.GLASS.getDefaultState()); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.BOOL.optionalFieldOf("debug_mode", Boolean.valueOf(false)).forGetter(CarverDebugConfig::isDebugMode), (App)BlockState.CODEC.optionalFieldOf("air_state", DEFAULT.getAirState()).forGetter(CarverDebugConfig::getAirState), (App)BlockState.CODEC.optionalFieldOf("water_state", DEFAULT.getAirState()).forGetter(CarverDebugConfig::getWaterState), (App)BlockState.CODEC.optionalFieldOf("lava_state", DEFAULT.getAirState()).forGetter(CarverDebugConfig::getLavaState), (App)BlockState.CODEC.optionalFieldOf("barrier_state", DEFAULT.getAirState()).forGetter(CarverDebugConfig::getBarrierState)).apply((Applicative)instance, CarverDebugConfig::new)); }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final Codec<CarverDebugConfig> CODEC;
/*    */   
/*    */   private final boolean debugMode;
/*    */   
/*    */   private final BlockState airState;
/*    */   
/*    */   private final BlockState waterState;
/*    */   
/*    */   private final BlockState lavaState;
/*    */   private final BlockState barrierState;
/*    */   
/*    */   public static CarverDebugConfig create(boolean debugMode, BlockState airState, BlockState waterState, BlockState lavaState, BlockState barrierState) {
/* 29 */     return new CarverDebugConfig(debugMode, airState, waterState, lavaState, barrierState);
/*    */   }
/*    */   
/*    */   public static CarverDebugConfig create(BlockState airState, BlockState waterState, BlockState lavaState, BlockState barrierState) {
/* 33 */     return new CarverDebugConfig(false, airState, waterState, lavaState, barrierState);
/*    */   }
/*    */   
/*    */   public static CarverDebugConfig create(boolean debugMode, BlockState debugState) {
/* 37 */     return new CarverDebugConfig(debugMode, debugState, DEFAULT.getWaterState(), DEFAULT.getLavaState(), DEFAULT.getBarrierState());
/*    */   }
/*    */   
/*    */   private CarverDebugConfig(boolean debugMode, BlockState airState, BlockState waterState, BlockState lavaState, BlockState barrierState) {
/* 41 */     this.debugMode = debugMode;
/* 42 */     this.airState = airState;
/* 43 */     this.waterState = waterState;
/* 44 */     this.lavaState = lavaState;
/* 45 */     this.barrierState = barrierState;
/*    */   }
/*    */   
/*    */   public boolean isDebugMode() {
/* 49 */     return this.debugMode;
/*    */   }
/*    */   
/*    */   public BlockState getAirState() {
/* 53 */     return this.airState;
/*    */   }
/*    */   
/*    */   public BlockState getWaterState() {
/* 57 */     return this.waterState;
/*    */   }
/*    */   
/*    */   public BlockState getLavaState() {
/* 61 */     return this.lavaState;
/*    */   }
/*    */   
/*    */   public BlockState getBarrierState() {
/* 65 */     return this.barrierState;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\carver\CarverDebugConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */