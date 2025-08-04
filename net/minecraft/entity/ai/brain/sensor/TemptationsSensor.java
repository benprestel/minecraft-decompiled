/*    */ package net.minecraft.entity.ai.brain.sensor;
/*    */ import com.google.common.collect.ImmutableSet;
/*    */ import java.util.List;
/*    */ import java.util.Set;
/*    */ import java.util.function.Predicate;
/*    */ import java.util.stream.Collectors;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.TargetPredicate;
/*    */ import net.minecraft.entity.ai.brain.Brain;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.attribute.EntityAttributes;
/*    */ import net.minecraft.entity.mob.PathAwareEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.predicate.entity.EntityPredicates;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public class TemptationsSensor extends Sensor<PathAwareEntity> {
/*    */   private static final TargetPredicate TEMPTER_PREDICATE = TargetPredicate.createNonAttackable().ignoreVisibility();
/*    */   
/*    */   public TemptationsSensor(Predicate<ItemStack> predicate) {
/* 24 */     this.predicate = predicate;
/*    */   }
/*    */   private final Predicate<ItemStack> predicate;
/*    */   protected void sense(ServerWorld serverWorld, PathAwareEntity pathAwareEntity) {
/* 28 */     Brain<?> brain = pathAwareEntity.getBrain();
/* 29 */     TargetPredicate targetPredicate = TEMPTER_PREDICATE.copy().setBaseMaxDistance((float)pathAwareEntity.getAttributeValue(EntityAttributes.TEMPT_RANGE));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 36 */     Objects.requireNonNull(pathAwareEntity);
/* 37 */     List<PlayerEntity> list = (List<PlayerEntity>)serverWorld.getPlayers().stream().filter(EntityPredicates.EXCEPT_SPECTATOR).filter(player -> targetPredicate.test(serverWorld, (LivingEntity)pathAwareEntity, (LivingEntity)player)).filter(this::test).filter(playerx -> !pathAwareEntity.hasPassenger((Entity)playerx)).sorted(Comparator.comparingDouble(pathAwareEntity::squaredDistanceTo)).collect(Collectors.toList());
/* 38 */     if (!list.isEmpty()) {
/* 39 */       PlayerEntity playerEntity = list.get(0);
/* 40 */       brain.remember(MemoryModuleType.TEMPTING_PLAYER, playerEntity);
/*    */     } else {
/* 42 */       brain.forget(MemoryModuleType.TEMPTING_PLAYER);
/*    */     } 
/*    */   }
/*    */   
/*    */   private boolean test(PlayerEntity player) {
/* 47 */     return (test(player.getMainHandStack()) || test(player.getOffHandStack()));
/*    */   }
/*    */   
/*    */   private boolean test(ItemStack stack) {
/* 51 */     return this.predicate.test(stack);
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<MemoryModuleType<?>> getOutputMemoryModules() {
/* 56 */     return (Set<MemoryModuleType<?>>)ImmutableSet.of(MemoryModuleType.TEMPTING_PLAYER);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\sensor\TemptationsSensor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */