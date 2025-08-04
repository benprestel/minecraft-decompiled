/*   */ package net.minecraft.entity.ai.brain.task;
/*   */ import java.util.function.Predicate;
/*   */ import net.minecraft.entity.LivingEntity;
/*   */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*   */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
/*   */ 
/*   */ public class ForgetTask {
/*   */   public static <E extends LivingEntity> Task<E> create(Predicate<E> condition, MemoryModuleType<?> memory) {
/* 9 */     return TaskTriggerer.task(context -> context.group(context.queryMemoryValue(memoryModuleType)).apply(context, ()));
/*   */   }
/*   */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\ForgetTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */