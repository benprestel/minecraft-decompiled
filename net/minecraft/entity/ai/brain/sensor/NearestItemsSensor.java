/*    */ package net.minecraft.entity.ai.brain.sensor;
/*    */ 
/*    */ import com.google.common.collect.ImmutableSet;
/*    */ import java.util.Comparator;
/*    */ import java.util.List;
/*    */ import java.util.Objects;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.ItemEntity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.Brain;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public class NearestItemsSensor extends Sensor<MobEntity> {
/*    */   private static final long HORIZONTAL_RANGE = 32L;
/*    */   
/*    */   public Set<MemoryModuleType<?>> getOutputMemoryModules() {
/* 21 */     return (Set<MemoryModuleType<?>>)ImmutableSet.of(MemoryModuleType.NEAREST_VISIBLE_WANTED_ITEM);
/*    */   }
/*    */   private static final long VERTICAL_RANGE = 16L; public static final int MAX_RANGE = 32;
/*    */   protected void sense(ServerWorld serverWorld, MobEntity mobEntity) {
/* 25 */     Brain<?> brain = mobEntity.getBrain();
/* 26 */     List<ItemEntity> list = serverWorld.getEntitiesByClass(ItemEntity.class, mobEntity.getBoundingBox().expand(32.0D, 16.0D, 32.0D), itemEntity -> true);
/* 27 */     Objects.requireNonNull(mobEntity); list.sort(Comparator.comparingDouble(mobEntity::squaredDistanceTo));
/*    */ 
/*    */ 
/*    */     
/* 31 */     Objects.requireNonNull(mobEntity);
/* 32 */     Optional<ItemEntity> optional = list.stream().filter(itemEntity -> mobEntity.canGather(serverWorld, itemEntity.getStack())).filter(itemEntityx -> itemEntityx.isInRange((Entity)mobEntity, 32.0D)).filter(mobEntity::canSee).findFirst();
/* 33 */     brain.remember(MemoryModuleType.NEAREST_VISIBLE_WANTED_ITEM, optional);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\sensor\NearestItemsSensor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */