/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class WalkTowardsFuzzyPosTask {
/*    */   private static BlockPos fuzz(MobEntity mob, BlockPos pos) {
/* 10 */     Random random = (mob.getWorld()).random;
/* 11 */     return pos.add(fuzz(random), 0, fuzz(random));
/*    */   }
/*    */   
/*    */   private static int fuzz(Random random) {
/* 15 */     return random.nextInt(3) - 1;
/*    */   }
/*    */ 
/*    */   
/*    */   public static <E extends MobEntity> SingleTickTask<E> create(MemoryModuleType<BlockPos> posModule, int completionRange, float speed) {
/* 20 */     return (SingleTickTask)TaskTriggerer.task(context -> context.group(context.queryMemoryValue(memoryModuleType), context.queryMemoryAbsent(MemoryModuleType.ATTACK_TARGET), context.queryMemoryAbsent(MemoryModuleType.WALK_TARGET), context.queryMemoryOptional(MemoryModuleType.LOOK_TARGET)).apply(context, ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\WalkTowardsFuzzyPosTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */