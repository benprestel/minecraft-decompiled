/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
/*    */ import net.minecraft.entity.ai.brain.WalkTarget;
/*    */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*    */ 
/*    */ public class WalkTowardsEntityTask {
/*    */   public static SingleTickTask<LivingEntity> createNearestVisibleAdult(UniformIntProvider executionRange, float speed) {
/* 12 */     return create(executionRange, entity -> Float.valueOf(f), MemoryModuleType.NEAREST_VISIBLE_ADULT, false);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static SingleTickTask<LivingEntity> create(UniformIntProvider executionRange, Function<LivingEntity, Float> speed, MemoryModuleType<? extends LivingEntity> targetType, boolean eyeHeight) {
/* 19 */     return TaskTriggerer.task(context -> context.group(context.queryMemoryValue(memoryModuleType), context.queryMemoryOptional(MemoryModuleType.LOOK_TARGET), context.queryMemoryAbsent(MemoryModuleType.WALK_TARGET)).apply(context, ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\WalkTowardsEntityTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */