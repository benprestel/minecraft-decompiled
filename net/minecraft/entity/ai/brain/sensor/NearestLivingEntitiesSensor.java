/*    */ package net.minecraft.entity.ai.brain.sensor;
/*    */ 
/*    */ import com.google.common.collect.ImmutableSet;
/*    */ import java.util.Comparator;
/*    */ import java.util.List;
/*    */ import java.util.Objects;
/*    */ import java.util.Set;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.Brain;
/*    */ import net.minecraft.entity.ai.brain.LivingTargetCache;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.attribute.EntityAttributes;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.Box;
/*    */ 
/*    */ public class NearestLivingEntitiesSensor<T extends LivingEntity> extends Sensor<T> {
/*    */   protected void sense(ServerWorld world, T entity) {
/* 18 */     double d = entity.getAttributeValue(EntityAttributes.FOLLOW_RANGE);
/* 19 */     Box box = entity.getBoundingBox().expand(d, d, d);
/* 20 */     List<LivingEntity> list = world.getEntitiesByClass(LivingEntity.class, box, e -> (e != livingEntity && e.isAlive()));
/* 21 */     Objects.requireNonNull(entity); list.sort(Comparator.comparingDouble(entity::squaredDistanceTo));
/* 22 */     Brain<?> brain = entity.getBrain();
/* 23 */     brain.remember(MemoryModuleType.MOBS, list);
/* 24 */     brain.remember(MemoryModuleType.VISIBLE_MOBS, new LivingTargetCache(world, (LivingEntity)entity, list));
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<MemoryModuleType<?>> getOutputMemoryModules() {
/* 29 */     return (Set<MemoryModuleType<?>>)ImmutableSet.of(MemoryModuleType.MOBS, MemoryModuleType.VISIBLE_MOBS);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\sensor\NearestLivingEntitiesSensor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */