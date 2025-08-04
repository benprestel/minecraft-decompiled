/*    */ package net.minecraft.entity.ai.brain.sensor;
/*    */ 
/*    */ import com.google.common.collect.ImmutableSet;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.LivingTargetCache;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class NearestVisibleLivingEntitySensor
/*    */   extends Sensor<LivingEntity>
/*    */ {
/*    */   public Set<MemoryModuleType<?>> getOutputMemoryModules() {
/* 18 */     return (Set<MemoryModuleType<?>>)ImmutableSet.of(getOutputMemoryModule());
/*    */   }
/*    */ 
/*    */   
/*    */   protected void sense(ServerWorld world, LivingEntity entity) {
/* 23 */     entity.getBrain().remember(getOutputMemoryModule(), getNearestVisibleLivingEntity(world, entity));
/*    */   }
/*    */   
/*    */   private Optional<LivingEntity> getNearestVisibleLivingEntity(ServerWorld world, LivingEntity entity) {
/* 27 */     return getVisibleLivingEntities(entity).flatMap(entities -> entities.findFirst(()));
/*    */   }
/*    */   
/*    */   protected Optional<LivingTargetCache> getVisibleLivingEntities(LivingEntity entity) {
/* 31 */     return entity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.VISIBLE_MOBS);
/*    */   }
/*    */   
/*    */   protected abstract boolean matches(ServerWorld paramServerWorld, LivingEntity paramLivingEntity1, LivingEntity paramLivingEntity2);
/*    */   
/*    */   protected abstract MemoryModuleType<LivingEntity> getOutputMemoryModule();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\sensor\NearestVisibleLivingEntitySensor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */