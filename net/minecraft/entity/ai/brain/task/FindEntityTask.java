/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.EntityLookTarget;
/*    */ import net.minecraft.entity.ai.brain.LivingTargetCache;
/*    */ import net.minecraft.entity.ai.brain.LookTarget;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
/*    */ import net.minecraft.entity.ai.brain.WalkTarget;
/*    */ 
/*    */ public class FindEntityTask {
/*    */   public static <T extends LivingEntity> Task<LivingEntity> create(EntityType<? extends T> type, int maxDistance, MemoryModuleType<T> targetModule, float speed, int completionRange) {
/* 16 */     return create(type, maxDistance, entity -> true, entity -> true, targetModule, speed, completionRange);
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
/*    */   public static <E extends LivingEntity, T extends LivingEntity> Task<E> create(EntityType<? extends T> type, int maxDistance, Predicate<E> entityPredicate, Predicate<T> targetPredicate, MemoryModuleType<T> targetModule, float speed, int completionRange) {
/* 28 */     int i = maxDistance * maxDistance;
/* 29 */     Predicate<LivingEntity> predicate = entity -> (entityType.equals(entity.getType()) && predicate.test(entity));
/*    */     
/* 31 */     return TaskTriggerer.task(context -> context.group(context.queryMemoryOptional(memoryModuleType), context.queryMemoryOptional(MemoryModuleType.LOOK_TARGET), context.queryMemoryAbsent(MemoryModuleType.WALK_TARGET), context.queryMemoryValue(MemoryModuleType.VISIBLE_MOBS)).apply(context, ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\FindEntityTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */