/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import java.util.Map;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.Activity;
/*    */ import net.minecraft.entity.ai.brain.Brain;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.passive.VillagerEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public class PanicTask extends MultiTickTask<VillagerEntity> {
/*    */   public PanicTask() {
/* 13 */     super((Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of());
/*    */   }
/*    */   
/*    */   protected boolean shouldKeepRunning(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/* 17 */     return (wasHurt((LivingEntity)villagerEntity) || isHostileNearby((LivingEntity)villagerEntity));
/*    */   }
/*    */   
/*    */   protected void run(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/* 21 */     if (wasHurt((LivingEntity)villagerEntity) || isHostileNearby((LivingEntity)villagerEntity)) {
/* 22 */       Brain<?> brain = villagerEntity.getBrain();
/* 23 */       if (!brain.hasActivity(Activity.PANIC)) {
/* 24 */         brain.forget(MemoryModuleType.PATH);
/* 25 */         brain.forget(MemoryModuleType.WALK_TARGET);
/* 26 */         brain.forget(MemoryModuleType.LOOK_TARGET);
/* 27 */         brain.forget(MemoryModuleType.BREED_TARGET);
/* 28 */         brain.forget(MemoryModuleType.INTERACTION_TARGET);
/*    */       } 
/*    */       
/* 31 */       brain.doExclusively(Activity.PANIC);
/*    */     } 
/*    */   }
/*    */   
/*    */   protected void keepRunning(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/* 36 */     if (l % 100L == 0L) {
/* 37 */       villagerEntity.summonGolem(serverWorld, l, 3);
/*    */     }
/*    */   }
/*    */   
/*    */   public static boolean isHostileNearby(LivingEntity entity) {
/* 42 */     return entity.getBrain().hasMemoryModule(MemoryModuleType.NEAREST_HOSTILE);
/*    */   }
/*    */   
/*    */   public static boolean wasHurt(LivingEntity entity) {
/* 46 */     return entity.getBrain().hasMemoryModule(MemoryModuleType.HURT_BY);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\PanicTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */