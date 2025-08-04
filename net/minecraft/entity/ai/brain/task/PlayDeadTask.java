/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import java.util.Map;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.Brain;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.effect.StatusEffectInstance;
/*    */ import net.minecraft.entity.effect.StatusEffects;
/*    */ import net.minecraft.entity.passive.AxolotlEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public class PlayDeadTask extends MultiTickTask<AxolotlEntity> {
/*    */   public PlayDeadTask() {
/* 15 */     super((Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(MemoryModuleType.PLAY_DEAD_TICKS, MemoryModuleState.VALUE_PRESENT, MemoryModuleType.HURT_BY_ENTITY, MemoryModuleState.VALUE_PRESENT), 200);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean shouldRun(ServerWorld serverWorld, AxolotlEntity axolotlEntity) {
/* 20 */     return axolotlEntity.isTouchingWater();
/*    */   }
/*    */   
/*    */   protected boolean shouldKeepRunning(ServerWorld serverWorld, AxolotlEntity axolotlEntity, long l) {
/* 24 */     return (axolotlEntity.isTouchingWater() && axolotlEntity.getBrain().hasMemoryModule(MemoryModuleType.PLAY_DEAD_TICKS));
/*    */   }
/*    */   
/*    */   protected void run(ServerWorld serverWorld, AxolotlEntity axolotlEntity, long l) {
/* 28 */     Brain<AxolotlEntity> brain = axolotlEntity.getBrain();
/* 29 */     brain.forget(MemoryModuleType.WALK_TARGET);
/* 30 */     brain.forget(MemoryModuleType.LOOK_TARGET);
/* 31 */     axolotlEntity.addStatusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 200, 0));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\PlayDeadTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */