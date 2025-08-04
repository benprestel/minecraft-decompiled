/*    */ package net.minecraft.entity.ai.brain.sensor;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.registry.tag.EntityTypeTags;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public class AxolotlAttackablesSensor extends NearestVisibleLivingEntitySensor {
/*    */   public static final float TARGET_RANGE = 8.0F;
/*    */   
/*    */   protected boolean matches(ServerWorld world, LivingEntity entity, LivingEntity target) {
/* 13 */     return (isInRange(entity, target) && target.isTouchingWater() && (
/*    */       
/* 15 */       isAlwaysHostileTo(target) || canHunt(entity, target)) && 
/* 16 */       Sensor.testAttackableTargetPredicate(world, entity, target));
/*    */   }
/*    */   
/*    */   private boolean canHunt(LivingEntity axolotl, LivingEntity target) {
/* 20 */     return (!axolotl.getBrain().hasMemoryModule(MemoryModuleType.HAS_HUNTING_COOLDOWN) && target.getType().isIn(EntityTypeTags.AXOLOTL_HUNT_TARGETS));
/*    */   }
/*    */   
/*    */   private boolean isAlwaysHostileTo(LivingEntity axolotl) {
/* 24 */     return axolotl.getType().isIn(EntityTypeTags.AXOLOTL_ALWAYS_HOSTILES);
/*    */   }
/*    */   
/*    */   private boolean isInRange(LivingEntity axolotl, LivingEntity target) {
/* 28 */     return (target.squaredDistanceTo((Entity)axolotl) <= 64.0D);
/*    */   }
/*    */ 
/*    */   
/*    */   protected MemoryModuleType<LivingEntity> getOutputMemoryModule() {
/* 33 */     return MemoryModuleType.NEAREST_ATTACKABLE;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\sensor\AxolotlAttackablesSensor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */