/*    */ package net.minecraft.entity.ai.brain.sensor;
/*    */ 
/*    */ import com.google.common.collect.ImmutableSet;
/*    */ import java.util.Objects;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.LivingTargetCache;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public class NearestVisibleAdultSensor extends Sensor<LivingEntity> {
/*    */   public Set<MemoryModuleType<?>> getOutputMemoryModules() {
/* 14 */     return (Set<MemoryModuleType<?>>)ImmutableSet.of(MemoryModuleType.NEAREST_VISIBLE_ADULT, MemoryModuleType.VISIBLE_MOBS);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void sense(ServerWorld world, LivingEntity entity) {
/* 19 */     entity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.VISIBLE_MOBS).ifPresent(targetCache -> find(livingEntity, targetCache));
/*    */   }
/*    */   
/*    */   protected void find(LivingEntity entity, LivingTargetCache targetCache) {
/* 23 */     Objects.requireNonNull(LivingEntity.class); Optional<LivingEntity> optional = targetCache.findFirst(target -> (target.getType() == livingEntity.getType() && !target.isBaby())).map(LivingEntity.class::cast);
/* 24 */     entity.getBrain().remember(MemoryModuleType.NEAREST_VISIBLE_ADULT, optional);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\sensor\NearestVisibleAdultSensor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */