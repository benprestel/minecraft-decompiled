/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public class UpdateAttackTargetTask {
/*    */   public static <E extends MobEntity> Task<E> create(TargetGetter<E> targetGetter) {
/* 11 */     return create((world, entity) -> true, targetGetter);
/*    */   }
/*    */ 
/*    */   
/*    */   public static <E extends MobEntity> Task<E> create(StartCondition<E> condition, TargetGetter<E> targetGetter) {
/* 16 */     return (Task)TaskTriggerer.task(context -> context.group(context.queryMemoryAbsent(MemoryModuleType.ATTACK_TARGET), context.queryMemoryOptional(MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE)).apply(context, ()));
/*    */   }
/*    */   
/*    */   @FunctionalInterface
/*    */   public static interface StartCondition<E> {
/*    */     boolean test(ServerWorld param1ServerWorld, E param1E);
/*    */   }
/*    */   
/*    */   @FunctionalInterface
/*    */   public static interface TargetGetter<E> {
/*    */     Optional<? extends LivingEntity> get(ServerWorld param1ServerWorld, E param1E);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\UpdateAttackTargetTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */