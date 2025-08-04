/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import java.util.Map;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.Brain;
/*    */ import net.minecraft.entity.ai.brain.EntityLookTarget;
/*    */ import net.minecraft.entity.ai.brain.LookTarget;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.ai.brain.WalkTarget;
/*    */ import net.minecraft.entity.passive.VillagerEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public class FollowCustomerTask extends MultiTickTask<VillagerEntity> {
/*    */   public FollowCustomerTask(float speed) {
/* 17 */     super(
/* 18 */         (Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(MemoryModuleType.WALK_TARGET, MemoryModuleState.REGISTERED, MemoryModuleType.LOOK_TARGET, MemoryModuleState.REGISTERED), 2147483647);
/*    */     
/* 20 */     this.speed = speed;
/*    */   }
/*    */   private final float speed;
/*    */   protected boolean shouldRun(ServerWorld serverWorld, VillagerEntity villagerEntity) {
/* 24 */     PlayerEntity playerEntity = villagerEntity.getCustomer();
/* 25 */     return (villagerEntity.isAlive() && playerEntity != null && 
/*    */       
/* 27 */       !villagerEntity.isTouchingWater() && !villagerEntity.velocityModified && villagerEntity
/*    */       
/* 29 */       .squaredDistanceTo((Entity)playerEntity) <= 16.0D && playerEntity.currentScreenHandler != null);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean shouldKeepRunning(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/* 34 */     return shouldRun(serverWorld, villagerEntity);
/*    */   }
/*    */   
/*    */   protected void run(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/* 38 */     update(villagerEntity);
/*    */   }
/*    */   
/*    */   protected void finishRunning(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/* 42 */     Brain<?> brain = villagerEntity.getBrain();
/* 43 */     brain.forget(MemoryModuleType.WALK_TARGET);
/* 44 */     brain.forget(MemoryModuleType.LOOK_TARGET);
/*    */   }
/*    */   
/*    */   protected void keepRunning(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/* 48 */     update(villagerEntity);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean isTimeLimitExceeded(long time) {
/* 53 */     return false;
/*    */   }
/*    */   
/*    */   private void update(VillagerEntity villager) {
/* 57 */     Brain<?> brain = villager.getBrain();
/* 58 */     brain.remember(MemoryModuleType.WALK_TARGET, new WalkTarget((LookTarget)new EntityLookTarget((Entity)villager.getCustomer(), false), this.speed, 2));
/* 59 */     brain.remember(MemoryModuleType.LOOK_TARGET, new EntityLookTarget((Entity)villager.getCustomer(), true));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\FollowCustomerTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */