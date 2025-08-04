/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
/*    */ import net.minecraft.fluid.Fluid;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ 
/*    */ public class LayFrogSpawnTask {
/*    */   public static Task<LivingEntity> create(Block frogSpawn) {
/* 17 */     return TaskTriggerer.task(context -> context.group(context.queryMemoryAbsent(MemoryModuleType.ATTACK_TARGET), context.queryMemoryValue(MemoryModuleType.WALK_TARGET), context.queryMemoryValue(MemoryModuleType.IS_PREGNANT)).apply(context, ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\LayFrogSpawnTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */