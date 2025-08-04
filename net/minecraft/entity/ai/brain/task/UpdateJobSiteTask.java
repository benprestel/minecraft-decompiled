/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
/*    */ import net.minecraft.entity.passive.VillagerEntity;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.GlobalPos;
/*    */ import net.minecraft.util.math.Position;
/*    */ import net.minecraft.village.VillagerProfession;
/*    */ 
/*    */ public class UpdateJobSiteTask {
/*    */   public static Task<VillagerEntity> create() {
/* 15 */     return TaskTriggerer.task(context -> context.group(context.queryMemoryValue(MemoryModuleType.POTENTIAL_JOB_SITE), context.queryMemoryOptional(MemoryModuleType.JOB_SITE)).apply(context, ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\UpdateJobSiteTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */