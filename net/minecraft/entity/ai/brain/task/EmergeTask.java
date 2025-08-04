/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import java.util.Map;
/*    */ import net.minecraft.entity.EntityPose;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.mob.WardenEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ 
/*    */ public class EmergeTask<E extends WardenEntity> extends MultiTickTask<E> {
/*    */   public EmergeTask(int duration) {
/* 15 */     super((Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(MemoryModuleType.IS_EMERGING, MemoryModuleState.VALUE_PRESENT, MemoryModuleType.WALK_TARGET, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.LOOK_TARGET, MemoryModuleState.REGISTERED), duration);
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
/*    */   protected boolean shouldKeepRunning(ServerWorld serverWorld, E wardenEntity, long l) {
/* 27 */     return true;
/*    */   }
/*    */   
/*    */   protected void run(ServerWorld serverWorld, E wardenEntity, long l) {
/* 31 */     wardenEntity.setPose(EntityPose.EMERGING);
/* 32 */     wardenEntity.playSound(SoundEvents.ENTITY_WARDEN_EMERGE, 5.0F, 1.0F);
/*    */   }
/*    */   
/*    */   protected void finishRunning(ServerWorld serverWorld, E wardenEntity, long l) {
/* 36 */     if (wardenEntity.isInPose(EntityPose.EMERGING))
/* 37 */       wardenEntity.setPose(EntityPose.STANDING); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\EmergeTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */