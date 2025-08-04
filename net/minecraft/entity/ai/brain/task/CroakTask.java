/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import java.util.Map;
/*    */ import net.minecraft.entity.EntityPose;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.passive.FrogEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public class CroakTask extends MultiTickTask<FrogEntity> {
/*    */   private static final int MAX_RUN_TICK = 60;
/*    */   
/*    */   public CroakTask() {
/* 16 */     super((Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(MemoryModuleType.WALK_TARGET, MemoryModuleState.VALUE_ABSENT), 100);
/*    */   }
/*    */   private static final int RUN_TIME = 100; private int runningTicks;
/*    */   protected boolean shouldRun(ServerWorld serverWorld, FrogEntity frogEntity) {
/* 20 */     return (frogEntity.getPose() == EntityPose.STANDING);
/*    */   }
/*    */   
/*    */   protected boolean shouldKeepRunning(ServerWorld serverWorld, FrogEntity frogEntity, long l) {
/* 24 */     return (this.runningTicks < 60);
/*    */   }
/*    */   
/*    */   protected void run(ServerWorld serverWorld, FrogEntity frogEntity, long l) {
/* 28 */     if (frogEntity.isInFluid())
/* 29 */       return;  frogEntity.setPose(EntityPose.CROAKING);
/* 30 */     this.runningTicks = 0;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void finishRunning(ServerWorld serverWorld, FrogEntity frogEntity, long l) {
/* 35 */     frogEntity.setPose(EntityPose.STANDING);
/*    */   }
/*    */   
/*    */   protected void keepRunning(ServerWorld serverWorld, FrogEntity frogEntity, long l) {
/* 39 */     this.runningTicks++;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\CroakTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */