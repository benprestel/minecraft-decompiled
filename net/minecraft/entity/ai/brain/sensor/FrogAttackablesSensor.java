/*    */ package net.minecraft.entity.ai.brain.sensor;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.UUID;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.passive.FrogEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public class FrogAttackablesSensor extends NearestVisibleLivingEntitySensor {
/*    */   public static final float RANGE = 10.0F;
/*    */   
/*    */   protected boolean matches(ServerWorld world, LivingEntity entity, LivingEntity target) {
/* 16 */     if (!entity.getBrain().hasMemoryModule(MemoryModuleType.HAS_HUNTING_COOLDOWN) && 
/* 17 */       Sensor.testAttackableTargetPredicate(world, entity, target) && 
/* 18 */       FrogEntity.isValidFrogFood(target) && 
/* 19 */       !isTargetUnreachable(entity, target))
/* 20 */       return target.isInRange((Entity)entity, 10.0D); 
/* 21 */     return false;
/*    */   }
/*    */   
/*    */   private boolean isTargetUnreachable(LivingEntity entity, LivingEntity target) {
/* 25 */     List<UUID> list = entity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.UNREACHABLE_TONGUE_TARGETS).orElseGet(java.util.ArrayList::new);
/* 26 */     return list.contains(target.getUuid());
/*    */   }
/*    */ 
/*    */   
/*    */   protected MemoryModuleType<LivingEntity> getOutputMemoryModule() {
/* 31 */     return MemoryModuleType.NEAREST_ATTACKABLE;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\sensor\FrogAttackablesSensor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */