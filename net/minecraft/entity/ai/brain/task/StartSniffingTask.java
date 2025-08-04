/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import net.minecraft.entity.EntityPose;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.Unit;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*    */ 
/*    */ public class StartSniffingTask {
/*    */   public static Task<LivingEntity> create() {
/* 15 */     return TaskTriggerer.task(context -> context.group(context.queryMemoryOptional(MemoryModuleType.IS_SNIFFING), context.queryMemoryOptional(MemoryModuleType.WALK_TARGET), context.queryMemoryAbsent(MemoryModuleType.SNIFF_COOLDOWN), context.queryMemoryValue(MemoryModuleType.NEAREST_ATTACKABLE), context.queryMemoryAbsent(MemoryModuleType.DISTURBANCE_LOCATION)).apply(context, ()));
/*    */   }
/*    */   
/*    */   private static final IntProvider COOLDOWN = (IntProvider)UniformIntProvider.create(100, 200);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\StartSniffingTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */