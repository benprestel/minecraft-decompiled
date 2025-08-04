/*    */ package net.minecraft.entity.ai.brain.sensor;
/*    */ 
/*    */ import com.google.common.collect.ImmutableSet;
/*    */ import com.google.common.collect.Lists;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.Brain;
/*    */ import net.minecraft.entity.ai.brain.LivingTargetCache;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.mob.HoglinEntity;
/*    */ import net.minecraft.entity.mob.PiglinEntity;
/*    */ import net.minecraft.registry.tag.BlockTags;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public class HoglinSpecificSensor
/*    */   extends Sensor<HoglinEntity>
/*    */ {
/*    */   public Set<MemoryModuleType<?>> getOutputMemoryModules() {
/* 22 */     return (Set<MemoryModuleType<?>>)ImmutableSet.of(MemoryModuleType.VISIBLE_MOBS, MemoryModuleType.NEAREST_REPELLENT, MemoryModuleType.NEAREST_VISIBLE_ADULT_PIGLIN, MemoryModuleType.NEAREST_VISIBLE_ADULT_HOGLINS, MemoryModuleType.VISIBLE_ADULT_PIGLIN_COUNT, MemoryModuleType.VISIBLE_ADULT_HOGLIN_COUNT, (Object[])new MemoryModuleType[0]);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected void sense(ServerWorld serverWorld, HoglinEntity hoglinEntity) {
/* 32 */     Brain<?> brain = hoglinEntity.getBrain();
/* 33 */     brain.remember(MemoryModuleType.NEAREST_REPELLENT, findNearestWarpedFungus(serverWorld, hoglinEntity));
/* 34 */     Optional<PiglinEntity> optional = Optional.empty();
/* 35 */     int i = 0;
/* 36 */     List<HoglinEntity> list = Lists.newArrayList();
/* 37 */     LivingTargetCache livingTargetCache = brain.getOptionalRegisteredMemory(MemoryModuleType.VISIBLE_MOBS).orElse(LivingTargetCache.empty());
/*    */ 
/*    */     
/* 40 */     for (LivingEntity livingEntity : livingTargetCache.iterate(livingEntity -> (!livingEntity.isBaby() && (livingEntity instanceof PiglinEntity || livingEntity instanceof HoglinEntity)))) {
/*    */       
/* 42 */       if (livingEntity instanceof PiglinEntity) { PiglinEntity piglinEntity = (PiglinEntity)livingEntity;
/* 43 */         i++;
/* 44 */         if (optional.isEmpty()) {
/* 45 */           optional = Optional.of(piglinEntity);
/*    */         } }
/*    */ 
/*    */       
/* 49 */       if (livingEntity instanceof HoglinEntity) { HoglinEntity hoglinEntity2 = (HoglinEntity)livingEntity;
/* 50 */         list.add(hoglinEntity2); }
/*    */     
/*    */     } 
/*    */     
/* 54 */     brain.remember(MemoryModuleType.NEAREST_VISIBLE_ADULT_PIGLIN, optional);
/* 55 */     brain.remember(MemoryModuleType.NEAREST_VISIBLE_ADULT_HOGLINS, list);
/* 56 */     brain.remember(MemoryModuleType.VISIBLE_ADULT_PIGLIN_COUNT, Integer.valueOf(i));
/* 57 */     brain.remember(MemoryModuleType.VISIBLE_ADULT_HOGLIN_COUNT, Integer.valueOf(list.size()));
/*    */   }
/*    */   
/*    */   private Optional<BlockPos> findNearestWarpedFungus(ServerWorld world, HoglinEntity hoglin) {
/* 61 */     return BlockPos.findClosest(hoglin.getBlockPos(), 8, 4, pos -> serverWorld.getBlockState(pos).isIn(BlockTags.HOGLIN_REPELLENTS));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\sensor\HoglinSpecificSensor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */