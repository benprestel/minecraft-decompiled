/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import java.util.Map;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.Activity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.passive.VillagerEntity;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.network.DebugInfoSender;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.GlobalPos;
/*    */ import net.minecraft.world.poi.PointOfInterestStorage;
/*    */ 
/*    */ public class WalkTowardsJobSiteTask extends MultiTickTask<VillagerEntity> {
/*    */   public WalkTowardsJobSiteTask(float speed) {
/* 20 */     super((Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(MemoryModuleType.POTENTIAL_JOB_SITE, MemoryModuleState.VALUE_PRESENT), 1200);
/* 21 */     this.speed = speed;
/*    */   }
/*    */   
/*    */   private static final int RUN_TIME = 1200;
/*    */   
/*    */   protected boolean shouldRun(ServerWorld serverWorld, VillagerEntity villagerEntity) {
/* 27 */     return ((Boolean)villagerEntity.getBrain().getFirstPossibleNonCoreActivity().map(activity -> Boolean.valueOf((activity == Activity.IDLE || activity == Activity.WORK || activity == Activity.PLAY))).orElse(Boolean.valueOf(true))).booleanValue();
/*    */   }
/*    */   final float speed;
/*    */   
/*    */   protected boolean shouldKeepRunning(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/* 32 */     return villagerEntity.getBrain().hasMemoryModule(MemoryModuleType.POTENTIAL_JOB_SITE);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void keepRunning(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/* 37 */     TargetUtil.walkTowards((LivingEntity)villagerEntity, ((GlobalPos)villagerEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.POTENTIAL_JOB_SITE).get()).pos(), this.speed, 1);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void finishRunning(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/* 42 */     Optional<GlobalPos> optional = villagerEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.POTENTIAL_JOB_SITE);
/* 43 */     optional.ifPresent(pos -> {
/*    */           BlockPos blockPos = pos.pos();
/*    */           ServerWorld serverWorld2 = serverWorld.getServer().getWorld(pos.dimension());
/*    */           if (serverWorld2 == null) {
/*    */             return;
/*    */           }
/*    */           PointOfInterestStorage pointOfInterestStorage = serverWorld2.getPointOfInterestStorage();
/*    */           if (pointOfInterestStorage.test(blockPos, ())) {
/*    */             pointOfInterestStorage.releaseTicket(blockPos);
/*    */           }
/*    */           DebugInfoSender.sendPointOfInterest(serverWorld, blockPos);
/*    */         });
/* 55 */     villagerEntity.getBrain().forget(MemoryModuleType.POTENTIAL_JOB_SITE);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\WalkTowardsJobSiteTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */