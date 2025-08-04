/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.SpawnGroup;
/*    */ import net.minecraft.entity.ai.brain.LivingTargetCache;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public class LookAtMobTask {
/*    */   public static Task<LivingEntity> create(SpawnGroup spawnGroup, float maxDistance) {
/* 15 */     return create(entity -> spawnGroup.equals(entity.getType().getSpawnGroup()), maxDistance);
/*    */   }
/*    */   
/*    */   public static SingleTickTask<LivingEntity> create(EntityType<?> type, float maxDistance) {
/* 19 */     return create(entity -> entityType.equals(entity.getType()), maxDistance);
/*    */   }
/*    */   
/*    */   public static SingleTickTask<LivingEntity> create(float maxDistance) {
/* 23 */     return create(entity -> true, maxDistance);
/*    */   }
/*    */   
/*    */   public static SingleTickTask<LivingEntity> create(Predicate<LivingEntity> predicate, float maxDistance) {
/* 27 */     float f = maxDistance * maxDistance;
/*    */     
/* 29 */     return TaskTriggerer.task(context -> context.group(context.queryMemoryAbsent(MemoryModuleType.LOOK_TARGET), context.queryMemoryValue(MemoryModuleType.VISIBLE_MOBS)).apply(context, ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\LookAtMobTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */