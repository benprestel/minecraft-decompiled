/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.LookTarget;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public class UpdateLookControlTask extends MultiTickTask<MobEntity> {
/*    */   public UpdateLookControlTask(int minRunTime, int maxRunTime) {
/* 11 */     super((Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(MemoryModuleType.LOOK_TARGET, MemoryModuleState.VALUE_PRESENT), minRunTime, maxRunTime);
/*    */   }
/*    */   
/*    */   protected boolean shouldKeepRunning(ServerWorld serverWorld, MobEntity mobEntity, long l) {
/* 15 */     return mobEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.LOOK_TARGET).filter(lookTarget -> lookTarget.isSeenBy((LivingEntity)mobEntity)).isPresent();
/*    */   }
/*    */   
/*    */   protected void finishRunning(ServerWorld serverWorld, MobEntity mobEntity, long l) {
/* 19 */     mobEntity.getBrain().forget(MemoryModuleType.LOOK_TARGET);
/*    */   }
/*    */   
/*    */   protected void keepRunning(ServerWorld serverWorld, MobEntity mobEntity, long l) {
/* 23 */     mobEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.LOOK_TARGET).ifPresent(lookTarget -> mobEntity.getLookControl().lookAt(lookTarget.getPos()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\UpdateLookControlTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */