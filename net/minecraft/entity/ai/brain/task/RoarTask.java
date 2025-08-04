/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import java.util.Map;
/*    */ import java.util.Objects;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityPose;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.Brain;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.mob.WardenBrain;
/*    */ import net.minecraft.entity.mob.WardenEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.util.Unit;
/*    */ 
/*    */ public class RoarTask extends MultiTickTask<WardenEntity> {
/*    */   private static final int SOUND_DELAY = 25;
/*    */   
/*    */   public RoarTask() {
/* 22 */     super((Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(MemoryModuleType.ROAR_TARGET, MemoryModuleState.VALUE_PRESENT, MemoryModuleType.ATTACK_TARGET, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.ROAR_SOUND_COOLDOWN, MemoryModuleState.REGISTERED, MemoryModuleType.ROAR_SOUND_DELAY, MemoryModuleState.REGISTERED), WardenBrain.ROAR_DURATION);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static final int ANGER_INCREASE = 20;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected void run(ServerWorld serverWorld, WardenEntity wardenEntity, long l) {
/* 36 */     Brain<WardenEntity> brain = wardenEntity.getBrain();
/* 37 */     brain.remember(MemoryModuleType.ROAR_SOUND_DELAY, Unit.INSTANCE, 25L);
/* 38 */     brain.forget(MemoryModuleType.WALK_TARGET);
/* 39 */     LivingEntity livingEntity = wardenEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.ROAR_TARGET).get();
/* 40 */     TargetUtil.lookAt((LivingEntity)wardenEntity, livingEntity);
/* 41 */     wardenEntity.setPose(EntityPose.ROARING);
/* 42 */     wardenEntity.increaseAngerAt((Entity)livingEntity, 20, false);
/*    */   }
/*    */   
/*    */   protected boolean shouldKeepRunning(ServerWorld serverWorld, WardenEntity wardenEntity, long l) {
/* 46 */     return true;
/*    */   }
/*    */   
/*    */   protected void keepRunning(ServerWorld serverWorld, WardenEntity wardenEntity, long l) {
/* 50 */     if (wardenEntity.getBrain().hasMemoryModule(MemoryModuleType.ROAR_SOUND_DELAY) || wardenEntity.getBrain().hasMemoryModule(MemoryModuleType.ROAR_SOUND_COOLDOWN))
/*    */       return; 
/* 52 */     wardenEntity.getBrain().remember(MemoryModuleType.ROAR_SOUND_COOLDOWN, Unit.INSTANCE, (WardenBrain.ROAR_DURATION - 25));
/* 53 */     wardenEntity.playSound(SoundEvents.ENTITY_WARDEN_ROAR, 3.0F, 1.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void finishRunning(ServerWorld serverWorld, WardenEntity wardenEntity, long l) {
/* 58 */     if (wardenEntity.isInPose(EntityPose.ROARING)) {
/* 59 */       wardenEntity.setPose(EntityPose.STANDING);
/*    */     }
/*    */     
/* 62 */     Objects.requireNonNull(wardenEntity); wardenEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.ROAR_TARGET).ifPresent(wardenEntity::updateAttackTarget);
/* 63 */     wardenEntity.getBrain().forget(MemoryModuleType.ROAR_TARGET);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\RoarTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */