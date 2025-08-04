/*    */ package net.minecraft.entity.ai.brain.sensor;
/*    */ 
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import com.google.common.collect.ImmutableSet;
/*    */ import com.google.common.collect.Lists;
/*    */ import java.util.List;
/*    */ import java.util.Objects;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.Brain;
/*    */ import net.minecraft.entity.ai.brain.LivingTargetCache;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.mob.AbstractPiglinEntity;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public class PiglinBruteSpecificSensor
/*    */   extends Sensor<LivingEntity>
/*    */ {
/*    */   public Set<MemoryModuleType<?>> getOutputMemoryModules() {
/* 22 */     return (Set<MemoryModuleType<?>>)ImmutableSet.of(MemoryModuleType.VISIBLE_MOBS, MemoryModuleType.NEAREST_VISIBLE_NEMESIS, MemoryModuleType.NEARBY_ADULT_PIGLINS);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void sense(ServerWorld world, LivingEntity entity) {
/* 27 */     Brain<?> brain = entity.getBrain();
/* 28 */     List<AbstractPiglinEntity> list = Lists.newArrayList();
/* 29 */     LivingTargetCache livingTargetCache = brain.getOptionalRegisteredMemory(MemoryModuleType.VISIBLE_MOBS).orElse(LivingTargetCache.empty());
/*    */     
/* 31 */     Objects.requireNonNull(MobEntity.class); Optional<MobEntity> optional = livingTargetCache.findFirst(visibleEntity -> (visibleEntity instanceof net.minecraft.entity.mob.WitherSkeletonEntity || visibleEntity instanceof net.minecraft.entity.boss.WitherEntity)).map(MobEntity.class::cast);
/*    */ 
/*    */ 
/*    */     
/* 35 */     List<LivingEntity> list2 = (List<LivingEntity>)brain.getOptionalRegisteredMemory(MemoryModuleType.MOBS).orElse(ImmutableList.of()); for (LivingEntity livingEntity : list2) {
/* 36 */       if (livingEntity instanceof AbstractPiglinEntity && ((AbstractPiglinEntity)livingEntity).isAdult()) {
/* 37 */         list.add((AbstractPiglinEntity)livingEntity);
/*    */       }
/*    */     } 
/*    */     
/* 41 */     brain.remember(MemoryModuleType.NEAREST_VISIBLE_NEMESIS, optional);
/* 42 */     brain.remember(MemoryModuleType.NEARBY_ADULT_PIGLINS, list);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\sensor\PiglinBruteSpecificSensor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */