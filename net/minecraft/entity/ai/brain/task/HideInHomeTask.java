/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Position;
/*    */ import net.minecraft.world.poi.PointOfInterestStorage;
/*    */ 
/*    */ public class HideInHomeTask {
/*    */   public static SingleTickTask<LivingEntity> create(int maxDistance, float walkSpeed, int preferredDistance) {
/* 13 */     return TaskTriggerer.task(context -> context.group(context.queryMemoryAbsent(MemoryModuleType.WALK_TARGET), context.queryMemoryOptional(MemoryModuleType.HOME), context.queryMemoryOptional(MemoryModuleType.HIDING_PLACE), context.queryMemoryOptional(MemoryModuleType.PATH), context.queryMemoryOptional(MemoryModuleType.LOOK_TARGET), context.queryMemoryOptional(MemoryModuleType.BREED_TARGET), context.queryMemoryOptional(MemoryModuleType.INTERACTION_TARGET)).apply(context, ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\HideInHomeTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */