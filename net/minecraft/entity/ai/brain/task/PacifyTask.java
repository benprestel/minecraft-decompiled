/*   */ package net.minecraft.entity.ai.brain.task;
/*   */ import net.minecraft.entity.LivingEntity;
/*   */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*   */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
/*   */ import net.minecraft.server.world.ServerWorld;
/*   */ 
/*   */ public class PacifyTask {
/*   */   public static Task<LivingEntity> create(MemoryModuleType<?> requiredMemory, int duration) {
/* 9 */     return TaskTriggerer.task(context -> context.group(context.queryMemoryOptional(MemoryModuleType.ATTACK_TARGET), context.queryMemoryAbsent(MemoryModuleType.PACIFIED), context.queryMemoryValue(memoryModuleType)).apply(context, context.supply((), ())));
/*   */   }
/*   */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\PacifyTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */