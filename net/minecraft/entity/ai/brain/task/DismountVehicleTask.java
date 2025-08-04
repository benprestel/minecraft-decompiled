/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public class DismountVehicleTask extends MultiTickTask<LivingEntity> {
/*    */   public DismountVehicleTask() {
/*  9 */     super((Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of());
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean shouldRun(ServerWorld world, LivingEntity entity) {
/* 14 */     return entity.hasVehicle();
/*    */   }
/*    */ 
/*    */   
/*    */   protected void run(ServerWorld world, LivingEntity entity, long time) {
/* 19 */     entity.detach();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\DismountVehicleTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */