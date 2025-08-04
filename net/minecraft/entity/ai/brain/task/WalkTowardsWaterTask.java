/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import net.minecraft.block.ShapeContext;
/*    */ import net.minecraft.entity.ai.brain.BlockPosLookTarget;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
/*    */ import net.minecraft.entity.mob.PathAwareEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.world.BlockView;
/*    */ import org.apache.commons.lang3.mutable.MutableLong;
/*    */ 
/*    */ public class WalkTowardsWaterTask {
/*    */   public static Task<PathAwareEntity> create(int range, float speed) {
/* 16 */     MutableLong mutableLong = new MutableLong(0L);
/*    */     
/* 18 */     return TaskTriggerer.task(context -> context.group(context.queryMemoryAbsent(MemoryModuleType.ATTACK_TARGET), context.queryMemoryAbsent(MemoryModuleType.WALK_TARGET), context.queryMemoryOptional(MemoryModuleType.LOOK_TARGET)).apply(context, ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\WalkTowardsWaterTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */