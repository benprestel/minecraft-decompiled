/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityPose;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.mob.WardenEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ 
/*    */ public class DigTask<E extends WardenEntity> extends MultiTickTask<E> {
/*    */   public DigTask(int duration) {
/* 14 */     super((Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(MemoryModuleType.ATTACK_TARGET, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.WALK_TARGET, MemoryModuleState.VALUE_ABSENT), duration);
/*    */   }
/*    */   
/*    */   protected boolean shouldKeepRunning(ServerWorld serverWorld, E wardenEntity, long l) {
/* 18 */     return (wardenEntity.getRemovalReason() == null);
/*    */   }
/*    */   
/*    */   protected boolean shouldRun(ServerWorld serverWorld, E wardenEntity) {
/* 22 */     return (wardenEntity.isOnGround() || wardenEntity.isTouchingWater() || wardenEntity.isInLava());
/*    */   }
/*    */   
/*    */   protected void run(ServerWorld serverWorld, E wardenEntity, long l) {
/* 26 */     if (wardenEntity.isOnGround()) {
/* 27 */       wardenEntity.setPose(EntityPose.DIGGING);
/* 28 */       wardenEntity.playSound(SoundEvents.ENTITY_WARDEN_DIG, 5.0F, 1.0F);
/*    */     } else {
/* 30 */       wardenEntity.playSound(SoundEvents.ENTITY_WARDEN_AGITATED, 5.0F, 1.0F);
/* 31 */       finishRunning(serverWorld, wardenEntity, l);
/*    */     } 
/*    */   }
/*    */   
/*    */   protected void finishRunning(ServerWorld serverWorld, E wardenEntity, long l) {
/* 36 */     if (wardenEntity.getRemovalReason() == null)
/* 37 */       wardenEntity.remove(Entity.RemovalReason.DISCARDED); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\DigTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */