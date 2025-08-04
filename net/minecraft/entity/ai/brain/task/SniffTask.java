/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import java.util.Map;
/*    */ import java.util.Objects;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityPose;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.mob.WardenBrain;
/*    */ import net.minecraft.entity.mob.WardenEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ 
/*    */ public class SniffTask<E extends WardenEntity>
/*    */   extends MultiTickTask<E> {
/*    */   public SniffTask(int runTime) {
/* 19 */     super((Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(MemoryModuleType.IS_SNIFFING, MemoryModuleState.VALUE_PRESENT, MemoryModuleType.ATTACK_TARGET, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.WALK_TARGET, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.LOOK_TARGET, MemoryModuleState.REGISTERED, MemoryModuleType.NEAREST_ATTACKABLE, MemoryModuleState.REGISTERED, MemoryModuleType.DISTURBANCE_LOCATION, MemoryModuleState.REGISTERED, MemoryModuleType.SNIFF_COOLDOWN, MemoryModuleState.REGISTERED), runTime);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static final double HORIZONTAL_RADIUS = 6.0D;
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static final double VERTICAL_RADIUS = 20.0D;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected boolean shouldKeepRunning(ServerWorld serverWorld, E wardenEntity, long l) {
/* 39 */     return true;
/*    */   }
/*    */   
/*    */   protected void run(ServerWorld serverWorld, E wardenEntity, long l) {
/* 43 */     wardenEntity.playSound(SoundEvents.ENTITY_WARDEN_SNIFF, 5.0F, 1.0F);
/*    */   }
/*    */   
/*    */   protected void finishRunning(ServerWorld serverWorld, E wardenEntity, long l) {
/* 47 */     if (wardenEntity.isInPose(EntityPose.SNIFFING)) {
/* 48 */       wardenEntity.setPose(EntityPose.STANDING);
/*    */     }
/*    */     
/* 51 */     wardenEntity.getBrain().forget(MemoryModuleType.IS_SNIFFING);
/* 52 */     Objects.requireNonNull(wardenEntity); wardenEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.NEAREST_ATTACKABLE).filter(wardenEntity::isValidTarget).ifPresent(target -> {
/*    */           if (wardenEntity.isInRange((Entity)target, 6.0D, 20.0D))
/*    */             wardenEntity.increaseAngerAt((Entity)target); 
/*    */           if (!wardenEntity.getBrain().hasMemoryModule(MemoryModuleType.DISTURBANCE_LOCATION))
/*    */             WardenBrain.lookAtDisturbance(wardenEntity, target.getBlockPos()); 
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\SniffTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */