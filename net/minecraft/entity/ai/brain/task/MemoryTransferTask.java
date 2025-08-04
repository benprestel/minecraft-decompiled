/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*    */ 
/*    */ public class MemoryTransferTask {
/*    */   public static <E extends LivingEntity, T> Task<E> create(Predicate<E> runPredicate, MemoryModuleType<? extends T> sourceType, MemoryModuleType<T> targetType, UniformIntProvider expiry) {
/* 13 */     return TaskTriggerer.task(context -> context.group(context.queryMemoryValue(memoryModuleType), context.queryMemoryAbsent(memoryModuleType2)).apply(context, ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\MemoryTransferTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */