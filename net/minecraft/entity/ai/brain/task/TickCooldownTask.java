/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import java.util.Map;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public class TickCooldownTask
/*    */   extends MultiTickTask<LivingEntity> {
/*    */   public TickCooldownTask(MemoryModuleType<Integer> cooldownModule) {
/* 14 */     super((Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(cooldownModule, MemoryModuleState.VALUE_PRESENT));
/* 15 */     this.cooldownModule = cooldownModule;
/*    */   }
/*    */   private final MemoryModuleType<Integer> cooldownModule;
/*    */   private Optional<Integer> getRemainingCooldownTicks(LivingEntity entity) {
/* 19 */     return entity.getBrain().getOptionalRegisteredMemory(this.cooldownModule);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean isTimeLimitExceeded(long time) {
/* 24 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean shouldKeepRunning(ServerWorld world, LivingEntity entity, long time) {
/* 29 */     Optional<Integer> optional = getRemainingCooldownTicks(entity);
/* 30 */     return (optional.isPresent() && ((Integer)optional.get()).intValue() > 0);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void keepRunning(ServerWorld world, LivingEntity entity, long time) {
/* 35 */     Optional<Integer> optional = getRemainingCooldownTicks(entity);
/* 36 */     entity.getBrain().remember(this.cooldownModule, Integer.valueOf(((Integer)optional.get()).intValue() - 1));
/*    */   }
/*    */ 
/*    */   
/*    */   protected void finishRunning(ServerWorld world, LivingEntity entity, long time) {
/* 41 */     entity.getBrain().forget(this.cooldownModule);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\TickCooldownTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */