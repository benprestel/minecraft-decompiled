/*    */ package net.minecraft.entity.ai.brain.sensor;
/*    */ 
/*    */ import com.google.common.collect.ImmutableSet;
/*    */ import java.util.Set;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.Brain;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.damage.DamageSource;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public class HurtBySensor
/*    */   extends Sensor<LivingEntity> {
/*    */   public Set<MemoryModuleType<?>> getOutputMemoryModules() {
/* 15 */     return (Set<MemoryModuleType<?>>)ImmutableSet.of(MemoryModuleType.HURT_BY, MemoryModuleType.HURT_BY_ENTITY);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void sense(ServerWorld world, LivingEntity entity) {
/* 20 */     Brain<?> brain = entity.getBrain();
/* 21 */     DamageSource damageSource = entity.getRecentDamageSource();
/* 22 */     if (damageSource != null) {
/* 23 */       brain.remember(MemoryModuleType.HURT_BY, entity.getRecentDamageSource());
/* 24 */       Entity entity2 = damageSource.getAttacker();
/* 25 */       if (entity2 instanceof LivingEntity) {
/* 26 */         brain.remember(MemoryModuleType.HURT_BY_ENTITY, entity2);
/*    */       }
/*    */     } else {
/* 29 */       brain.forget(MemoryModuleType.HURT_BY);
/*    */     } 
/*    */     
/* 32 */     brain.getOptionalRegisteredMemory(MemoryModuleType.HURT_BY_ENTITY).ifPresent(hurtByEntity -> {
/*    */           if (!hurtByEntity.isAlive() || hurtByEntity.getWorld() != serverWorld)
/*    */             brain.forget(MemoryModuleType.HURT_BY_ENTITY); 
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\sensor\HurtBySensor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */