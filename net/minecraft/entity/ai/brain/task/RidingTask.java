/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import java.util.function.BiPredicate;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public class RidingTask {
/*    */   public static <E extends LivingEntity> Task<E> create(int range, BiPredicate<E, Entity> alternativeRideCondition) {
/* 11 */     return TaskTriggerer.task(context -> context.group(context.queryMemoryOptional(MemoryModuleType.RIDE_TARGET)).apply(context, ()));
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static boolean canRideTarget(LivingEntity entity, Entity vehicle, int range) {
/* 31 */     return (vehicle.isAlive() && vehicle.isInRange((Entity)entity, range) && vehicle.getWorld() == entity.getWorld());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\RidingTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */