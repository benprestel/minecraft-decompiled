/*    */ package net.minecraft.entity.ai.brain.sensor;
/*    */ import com.google.common.collect.ImmutableSet;
/*    */ import java.util.Comparator;
/*    */ import java.util.List;
/*    */ import java.util.Objects;
/*    */ import java.util.Set;
/*    */ import java.util.stream.Collectors;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.Brain;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.attribute.EntityAttributes;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.predicate.entity.EntityPredicates;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public class NearestPlayersSensor extends Sensor<LivingEntity> {
/*    */   public Set<MemoryModuleType<?>> getOutputMemoryModules() {
/* 20 */     return (Set<MemoryModuleType<?>>)ImmutableSet.of(MemoryModuleType.NEAREST_PLAYERS, MemoryModuleType.NEAREST_VISIBLE_PLAYER, MemoryModuleType.NEAREST_VISIBLE_TARGETABLE_PLAYER, MemoryModuleType.NEAREST_VISIBLE_TARGETABLE_PLAYERS);
/*    */   }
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
/*    */   protected void sense(ServerWorld world, LivingEntity entity) {
/* 33 */     Objects.requireNonNull(entity);
/* 34 */     List<PlayerEntity> list = (List<PlayerEntity>)world.getPlayers().stream().filter(EntityPredicates.EXCEPT_SPECTATOR).filter(player -> livingEntity.isInRange((Entity)player, getFollowRange(livingEntity))).sorted(Comparator.comparingDouble(entity::squaredDistanceTo)).collect(Collectors.toList());
/* 35 */     Brain<?> brain = entity.getBrain();
/* 36 */     brain.remember(MemoryModuleType.NEAREST_PLAYERS, list);
/* 37 */     List<PlayerEntity> list2 = (List<PlayerEntity>)list.stream().filter(player -> testTargetPredicate(serverWorld, livingEntity, (LivingEntity)player)).collect(Collectors.toList());
/* 38 */     brain.remember(MemoryModuleType.NEAREST_VISIBLE_PLAYER, list2.isEmpty() ? null : list2.get(0));
/* 39 */     List<PlayerEntity> list3 = list2.stream().filter(player -> testAttackableTargetPredicate(serverWorld, livingEntity, (LivingEntity)player)).toList();
/* 40 */     brain.remember(MemoryModuleType.NEAREST_VISIBLE_TARGETABLE_PLAYERS, list3);
/* 41 */     brain.remember(MemoryModuleType.NEAREST_VISIBLE_TARGETABLE_PLAYER, list3.isEmpty() ? null : list3.get(0));
/*    */   }
/*    */   
/*    */   protected double getFollowRange(LivingEntity entity) {
/* 45 */     return entity.getAttributeValue(EntityAttributes.FOLLOW_RANGE);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\sensor\NearestPlayersSensor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */