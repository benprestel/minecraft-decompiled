/*    */ package net.minecraft.entity.ai.brain.sensor;
/*    */ 
/*    */ import com.google.common.collect.ImmutableSet;
/*    */ import java.util.Set;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.Unit;
/*    */ 
/*    */ public class IsInWaterSensor
/*    */   extends Sensor<LivingEntity> {
/*    */   public Set<MemoryModuleType<?>> getOutputMemoryModules() {
/* 13 */     return (Set<MemoryModuleType<?>>)ImmutableSet.of(MemoryModuleType.IS_IN_WATER);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void sense(ServerWorld world, LivingEntity entity) {
/* 18 */     if (entity.isTouchingWater()) {
/* 19 */       entity.getBrain().remember(MemoryModuleType.IS_IN_WATER, Unit.INSTANCE);
/*    */     } else {
/* 21 */       entity.getBrain().forget(MemoryModuleType.IS_IN_WATER);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\sensor\IsInWaterSensor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */