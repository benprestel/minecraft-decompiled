/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import java.util.Map;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.BlockPosLookTarget;
/*    */ import net.minecraft.entity.ai.brain.Brain;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.passive.VillagerEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.GlobalPos;
/*    */ import net.minecraft.util.math.Position;
/*    */ 
/*    */ public class VillagerWorkTask extends MultiTickTask<VillagerEntity> {
/*    */   private static final int RUN_TIME = 300;
/*    */   
/*    */   public VillagerWorkTask() {
/* 19 */     super((Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(MemoryModuleType.JOB_SITE, MemoryModuleState.VALUE_PRESENT, MemoryModuleType.LOOK_TARGET, MemoryModuleState.REGISTERED));
/*    */   }
/*    */   private static final double MAX_DISTANCE = 1.73D; private long lastCheckedTime;
/*    */   protected boolean shouldRun(ServerWorld serverWorld, VillagerEntity villagerEntity) {
/* 23 */     if (serverWorld.getTime() - this.lastCheckedTime < 300L)
/* 24 */       return false; 
/* 25 */     if (serverWorld.random.nextInt(2) != 0) {
/* 26 */       return false;
/*    */     }
/* 28 */     this.lastCheckedTime = serverWorld.getTime();
/* 29 */     GlobalPos globalPos = villagerEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.JOB_SITE).get();
/* 30 */     return (globalPos.dimension() == serverWorld.getRegistryKey() && globalPos.pos().isWithinDistance((Position)villagerEntity.getPos(), 1.73D));
/*    */   }
/*    */ 
/*    */   
/*    */   protected void run(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/* 35 */     Brain<VillagerEntity> brain = villagerEntity.getBrain();
/* 36 */     brain.remember(MemoryModuleType.LAST_WORKED_AT_POI, Long.valueOf(l));
/* 37 */     brain.getOptionalRegisteredMemory(MemoryModuleType.JOB_SITE).ifPresent(pos -> brain.remember(MemoryModuleType.LOOK_TARGET, new BlockPosLookTarget(pos.pos())));
/*    */     
/* 39 */     villagerEntity.playWorkSound();
/* 40 */     performAdditionalWork(serverWorld, villagerEntity);
/* 41 */     if (villagerEntity.shouldRestock()) {
/* 42 */       villagerEntity.restock();
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   protected void performAdditionalWork(ServerWorld world, VillagerEntity entity) {}
/*    */   
/*    */   protected boolean shouldKeepRunning(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/* 50 */     Optional<GlobalPos> optional = villagerEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.JOB_SITE);
/* 51 */     if (optional.isEmpty()) {
/* 52 */       return false;
/*    */     }
/* 54 */     GlobalPos globalPos = optional.get();
/* 55 */     return (globalPos.dimension() == serverWorld.getRegistryKey() && globalPos.pos().isWithinDistance((Position)villagerEntity.getPos(), 1.73D));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\VillagerWorkTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */