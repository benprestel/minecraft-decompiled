/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.LivingTargetCache;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public class AttackTask {
/*    */   public static SingleTickTask<MobEntity> create(int distance, float forwardMovement) {
/* 13 */     return TaskTriggerer.task(context -> context.group(context.queryMemoryAbsent(MemoryModuleType.WALK_TARGET), context.queryMemoryOptional(MemoryModuleType.LOOK_TARGET), context.queryMemoryValue(MemoryModuleType.ATTACK_TARGET), context.queryMemoryValue(MemoryModuleType.VISIBLE_MOBS)).apply(context, ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\AttackTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */