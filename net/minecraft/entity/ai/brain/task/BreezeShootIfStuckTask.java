/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ 
/*    */ import java.util.Map;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.effect.StatusEffects;
/*    */ import net.minecraft.entity.mob.BreezeEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.Unit;
/*    */ 
/*    */ public class BreezeShootIfStuckTask
/*    */   extends MultiTickTask<BreezeEntity> {
/*    */   public BreezeShootIfStuckTask() {
/* 15 */     super(Map.of(MemoryModuleType.ATTACK_TARGET, MemoryModuleState.VALUE_PRESENT, MemoryModuleType.BREEZE_JUMP_INHALING, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.BREEZE_JUMP_TARGET, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.WALK_TARGET, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.BREEZE_SHOOT, MemoryModuleState.VALUE_ABSENT));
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
/*    */ 
/*    */ 
/*    */   
/*    */   protected boolean shouldRun(ServerWorld serverWorld, BreezeEntity breezeEntity) {
/* 30 */     return (breezeEntity.hasVehicle() || breezeEntity.isTouchingWater() || breezeEntity.getStatusEffect(StatusEffects.LEVITATION) != null);
/*    */   }
/*    */   
/*    */   protected boolean shouldKeepRunning(ServerWorld serverWorld, BreezeEntity breezeEntity, long l) {
/* 34 */     return false;
/*    */   }
/*    */   
/*    */   protected void run(ServerWorld serverWorld, BreezeEntity breezeEntity, long l) {
/* 38 */     breezeEntity.getBrain().remember(MemoryModuleType.BREEZE_SHOOT, Unit.INSTANCE, 60L);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\BreezeShootIfStuckTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */