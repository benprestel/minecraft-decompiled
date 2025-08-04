/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.Activity;
/*    */ import net.minecraft.entity.ai.brain.Brain;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.village.raid.Raid;
/*    */ 
/*    */ public class StartRaidTask {
/*    */   public static Task<LivingEntity> create() {
/* 10 */     return TaskTriggerer.task(context -> context.point(()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\StartRaidTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */