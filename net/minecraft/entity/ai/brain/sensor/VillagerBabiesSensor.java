/*    */ package net.minecraft.entity.ai.brain.sensor;
/*    */ 
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import com.google.common.collect.ImmutableSet;
/*    */ import java.util.List;
/*    */ import java.util.Set;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.LivingTargetCache;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public class VillagerBabiesSensor
/*    */   extends Sensor<LivingEntity> {
/*    */   public Set<MemoryModuleType<?>> getOutputMemoryModules() {
/* 16 */     return (Set<MemoryModuleType<?>>)ImmutableSet.of(MemoryModuleType.VISIBLE_VILLAGER_BABIES);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void sense(ServerWorld world, LivingEntity entity) {
/* 21 */     entity.getBrain().remember(MemoryModuleType.VISIBLE_VILLAGER_BABIES, getVisibleVillagerBabies(entity));
/*    */   }
/*    */   
/*    */   private List<LivingEntity> getVisibleVillagerBabies(LivingEntity entities) {
/* 25 */     return (List<LivingEntity>)ImmutableList.copyOf(getVisibleMobs(entities).iterate(this::isVillagerBaby));
/*    */   }
/*    */   
/*    */   private boolean isVillagerBaby(LivingEntity entity) {
/* 29 */     return (entity.getType() == EntityType.VILLAGER && entity.isBaby());
/*    */   }
/*    */   
/*    */   private LivingTargetCache getVisibleMobs(LivingEntity entity) {
/* 33 */     return entity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.VISIBLE_MOBS).orElse(LivingTargetCache.empty());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\sensor\VillagerBabiesSensor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */