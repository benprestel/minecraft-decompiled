/*    */ package net.minecraft.entity.ai.brain.sensor;
/*    */ 
/*    */ import com.google.common.collect.ImmutableSet;
/*    */ import com.google.common.collect.Iterables;
/*    */ import java.util.Collection;
/*    */ import java.util.List;
/*    */ import java.util.Objects;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.mob.WardenEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public class WardenAttackablesSensor extends NearestLivingEntitiesSensor<WardenEntity> {
/*    */   public Set<MemoryModuleType<?>> getOutputMemoryModules() {
/* 19 */     return (Set<MemoryModuleType<?>>)ImmutableSet.copyOf(Iterables.concat(super.getOutputMemoryModules(), List.of(MemoryModuleType.NEAREST_ATTACKABLE)));
/*    */   }
/*    */   
/*    */   protected void sense(ServerWorld serverWorld, WardenEntity wardenEntity) {
/* 23 */     super.sense(serverWorld, wardenEntity);
/* 24 */     findNearestTarget(wardenEntity, entityx -> (entityx.getType() == EntityType.PLAYER))
/* 25 */       .or(() -> findNearestTarget(wardenEntity, ()))
/* 26 */       .ifPresentOrElse(entityx -> wardenEntity.getBrain().remember(MemoryModuleType.NEAREST_ATTACKABLE, entityx), () -> wardenEntity.getBrain().forget(MemoryModuleType.NEAREST_ATTACKABLE));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static Optional<LivingEntity> findNearestTarget(WardenEntity warden, Predicate<LivingEntity> targetPredicate) {
/* 37 */     Objects.requireNonNull(warden); return warden.getBrain().getOptionalRegisteredMemory(MemoryModuleType.MOBS).stream().flatMap(Collection::stream).filter(warden::isValidTarget)
/* 38 */       .filter(targetPredicate)
/* 39 */       .findFirst();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\sensor\WardenAttackablesSensor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */