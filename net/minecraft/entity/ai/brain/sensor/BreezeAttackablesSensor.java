/*    */ package net.minecraft.entity.ai.brain.sensor;
/*    */ 
/*    */ import com.google.common.collect.ImmutableSet;
/*    */ import com.google.common.collect.Iterables;
/*    */ import java.util.Collection;
/*    */ import java.util.List;
/*    */ import java.util.Set;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.mob.BreezeEntity;
/*    */ import net.minecraft.predicate.entity.EntityPredicates;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public class BreezeAttackablesSensor extends NearestLivingEntitiesSensor<BreezeEntity> {
/*    */   public Set<MemoryModuleType<?>> getOutputMemoryModules() {
/* 16 */     return (Set<MemoryModuleType<?>>)ImmutableSet.copyOf(Iterables.concat(super.getOutputMemoryModules(), List.of(MemoryModuleType.NEAREST_ATTACKABLE)));
/*    */   }
/*    */   
/*    */   protected void sense(ServerWorld serverWorld, BreezeEntity breezeEntity) {
/* 20 */     super.sense(serverWorld, breezeEntity);
/* 21 */     breezeEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.MOBS).stream()
/*    */ 
/*    */       
/* 24 */       .flatMap(Collection::stream)
/* 25 */       .filter(EntityPredicates.EXCEPT_CREATIVE_OR_SPECTATOR)
/* 26 */       .filter(target -> Sensor.testAttackableTargetPredicate(serverWorld, (LivingEntity)breezeEntity, target)).findFirst()
/*    */       
/* 28 */       .ifPresentOrElse(target -> breezeEntity.getBrain().remember(MemoryModuleType.NEAREST_ATTACKABLE, target), () -> breezeEntity.getBrain().forget(MemoryModuleType.NEAREST_ATTACKABLE));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\sensor\BreezeAttackablesSensor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */