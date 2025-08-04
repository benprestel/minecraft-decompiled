/*    */ package net.minecraft.entity.ai.brain.sensor;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class VillagerHostilesSensor
/*    */   extends NearestVisibleLivingEntitySensor
/*    */ {
/*    */   private static final ImmutableMap<EntityType<?>, Float> SQUARED_DISTANCES_FOR_DANGER = ImmutableMap.builder().put(EntityType.DROWNED, Float.valueOf(8.0F)).put(EntityType.EVOKER, Float.valueOf(12.0F)).put(EntityType.HUSK, Float.valueOf(8.0F)).put(EntityType.ILLUSIONER, Float.valueOf(12.0F)).put(EntityType.PILLAGER, Float.valueOf(15.0F)).put(EntityType.RAVAGER, Float.valueOf(12.0F)).put(EntityType.VEX, Float.valueOf(8.0F)).put(EntityType.VINDICATOR, Float.valueOf(10.0F)).put(EntityType.ZOGLIN, Float.valueOf(10.0F)).put(EntityType.ZOMBIE, Float.valueOf(8.0F)).put(EntityType.ZOMBIE_VILLAGER, Float.valueOf(8.0F)).build();
/*    */   
/*    */   protected boolean matches(ServerWorld world, LivingEntity entity, LivingEntity target) {
/* 26 */     return (isHostile(target) && isCloseEnoughForDanger(entity, target));
/*    */   }
/*    */   
/*    */   private boolean isCloseEnoughForDanger(LivingEntity villager, LivingEntity target) {
/* 30 */     float f = ((Float)SQUARED_DISTANCES_FOR_DANGER.get(target.getType())).floatValue();
/* 31 */     return (target.squaredDistanceTo((Entity)villager) <= (f * f));
/*    */   }
/*    */ 
/*    */   
/*    */   protected MemoryModuleType<LivingEntity> getOutputMemoryModule() {
/* 36 */     return MemoryModuleType.NEAREST_HOSTILE;
/*    */   }
/*    */   
/*    */   private boolean isHostile(LivingEntity entity) {
/* 40 */     return SQUARED_DISTANCES_FOR_DANGER.containsKey(entity.getType());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\sensor\VillagerHostilesSensor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */