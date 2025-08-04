/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import com.google.common.collect.ImmutableSet;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.Set;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ 
/*    */ public class RandomTask<E extends LivingEntity> extends CompositeTask<E> {
/*    */   public RandomTask(List<Pair<? extends Task<? super E>, Integer>> tasks) {
/* 14 */     this((Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(), tasks);
/*    */   }
/*    */   
/*    */   public RandomTask(Map<MemoryModuleType<?>, MemoryModuleState> requiredMemoryState, List<Pair<? extends Task<? super E>, Integer>> tasks) {
/* 18 */     super(requiredMemoryState, (Set<MemoryModuleType<?>>)ImmutableSet.of(), CompositeTask.Order.SHUFFLED, CompositeTask.RunMode.RUN_ONE, tasks);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\RandomTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */