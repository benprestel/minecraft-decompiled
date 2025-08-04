/*     */ package net.minecraft.entity.ai.brain.sensor;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.google.common.collect.Lists;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.CampfireBlock;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.LivingTargetCache;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.mob.AbstractPiglinEntity;
/*     */ import net.minecraft.entity.mob.HoglinEntity;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.mob.PiglinBrain;
/*     */ import net.minecraft.entity.mob.PiglinBruteEntity;
/*     */ import net.minecraft.entity.mob.PiglinEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PiglinSpecificSensor
/*     */   extends Sensor<LivingEntity>
/*     */ {
/*     */   public Set<MemoryModuleType<?>> getOutputMemoryModules() {
/*  33 */     return (Set<MemoryModuleType<?>>)ImmutableSet.of(MemoryModuleType.VISIBLE_MOBS, MemoryModuleType.MOBS, MemoryModuleType.NEAREST_VISIBLE_NEMESIS, MemoryModuleType.NEAREST_TARGETABLE_PLAYER_NOT_WEARING_GOLD, MemoryModuleType.NEAREST_PLAYER_HOLDING_WANTED_ITEM, MemoryModuleType.NEAREST_VISIBLE_HUNTABLE_HOGLIN, (Object[])new MemoryModuleType[] { MemoryModuleType.NEAREST_VISIBLE_BABY_HOGLIN, MemoryModuleType.NEAREST_VISIBLE_ADULT_PIGLINS, MemoryModuleType.NEARBY_ADULT_PIGLINS, MemoryModuleType.VISIBLE_ADULT_PIGLIN_COUNT, MemoryModuleType.VISIBLE_ADULT_HOGLIN_COUNT, MemoryModuleType.NEAREST_REPELLENT });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void sense(ServerWorld world, LivingEntity entity) {
/*  50 */     Brain<?> brain = entity.getBrain();
/*  51 */     brain.remember(MemoryModuleType.NEAREST_REPELLENT, findPiglinRepellent(world, entity));
/*  52 */     Optional<MobEntity> optional = Optional.empty();
/*  53 */     Optional<HoglinEntity> optional2 = Optional.empty();
/*  54 */     Optional<HoglinEntity> optional3 = Optional.empty();
/*  55 */     Optional<PiglinEntity> optional4 = Optional.empty();
/*  56 */     Optional<LivingEntity> optional5 = Optional.empty();
/*  57 */     Optional<PlayerEntity> optional6 = Optional.empty();
/*  58 */     Optional<PlayerEntity> optional7 = Optional.empty();
/*  59 */     int i = 0;
/*  60 */     List<AbstractPiglinEntity> list = Lists.newArrayList();
/*  61 */     List<AbstractPiglinEntity> list2 = Lists.newArrayList();
/*  62 */     LivingTargetCache livingTargetCache = brain.getOptionalRegisteredMemory(MemoryModuleType.VISIBLE_MOBS).orElse(LivingTargetCache.empty());
/*     */     
/*  64 */     for (LivingEntity livingEntity : livingTargetCache.iterate(livingEntity -> true)) {
/*  65 */       if (livingEntity instanceof HoglinEntity) { HoglinEntity hoglinEntity = (HoglinEntity)livingEntity;
/*  66 */         if (hoglinEntity.isBaby() && optional3.isEmpty()) {
/*  67 */           optional3 = Optional.of(hoglinEntity); continue;
/*  68 */         }  if (hoglinEntity.isAdult()) {
/*  69 */           i++;
/*  70 */           if (optional2.isEmpty() && hoglinEntity.canBeHunted())
/*  71 */             optional2 = Optional.of(hoglinEntity); 
/*     */         }  continue; }
/*     */       
/*  74 */       if (livingEntity instanceof PiglinBruteEntity) { PiglinBruteEntity piglinBruteEntity = (PiglinBruteEntity)livingEntity;
/*  75 */         list.add(piglinBruteEntity); continue; }
/*  76 */        if (livingEntity instanceof PiglinEntity) { PiglinEntity piglinEntity = (PiglinEntity)livingEntity;
/*  77 */         if (piglinEntity.isBaby() && optional4.isEmpty()) {
/*  78 */           optional4 = Optional.of(piglinEntity); continue;
/*  79 */         }  if (piglinEntity.isAdult())
/*  80 */           list.add(piglinEntity);  continue; }
/*     */       
/*  82 */       if (livingEntity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)livingEntity;
/*  83 */         if (optional6.isEmpty() && !PiglinBrain.isWearingPiglinSafeArmor((LivingEntity)playerEntity) && entity.canTarget(livingEntity)) {
/*  84 */           optional6 = Optional.of(playerEntity);
/*     */         }
/*     */         
/*  87 */         if (optional7.isEmpty() && !playerEntity.isSpectator() && PiglinBrain.isGoldHoldingPlayer((LivingEntity)playerEntity))
/*  88 */           optional7 = Optional.of(playerEntity);  continue; }
/*     */       
/*  90 */       if (optional.isEmpty() && (livingEntity instanceof net.minecraft.entity.mob.WitherSkeletonEntity || livingEntity instanceof net.minecraft.entity.boss.WitherEntity)) {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  95 */         optional = Optional.of((MobEntity)livingEntity); continue;
/*     */       }  if (optional5.isEmpty() && PiglinBrain.isZombified(livingEntity.getType()))
/*     */         optional5 = Optional.of(livingEntity); 
/*     */     } 
/*  99 */     List<LivingEntity> list3 = (List<LivingEntity>)brain.getOptionalRegisteredMemory(MemoryModuleType.MOBS).orElse(ImmutableList.of()); for (LivingEntity livingEntity2 : list3) {
/* 100 */       if (livingEntity2 instanceof AbstractPiglinEntity) { AbstractPiglinEntity abstractPiglinEntity = (AbstractPiglinEntity)livingEntity2; if (abstractPiglinEntity.isAdult()) {
/* 101 */           list2.add(abstractPiglinEntity);
/*     */         } }
/*     */     
/*     */     } 
/* 105 */     brain.remember(MemoryModuleType.NEAREST_VISIBLE_NEMESIS, optional);
/* 106 */     brain.remember(MemoryModuleType.NEAREST_VISIBLE_HUNTABLE_HOGLIN, optional2);
/* 107 */     brain.remember(MemoryModuleType.NEAREST_VISIBLE_BABY_HOGLIN, optional3);
/* 108 */     brain.remember(MemoryModuleType.NEAREST_VISIBLE_ZOMBIFIED, optional5);
/* 109 */     brain.remember(MemoryModuleType.NEAREST_TARGETABLE_PLAYER_NOT_WEARING_GOLD, optional6);
/* 110 */     brain.remember(MemoryModuleType.NEAREST_PLAYER_HOLDING_WANTED_ITEM, optional7);
/* 111 */     brain.remember(MemoryModuleType.NEARBY_ADULT_PIGLINS, list2);
/* 112 */     brain.remember(MemoryModuleType.NEAREST_VISIBLE_ADULT_PIGLINS, list);
/* 113 */     brain.remember(MemoryModuleType.VISIBLE_ADULT_PIGLIN_COUNT, Integer.valueOf(list.size()));
/* 114 */     brain.remember(MemoryModuleType.VISIBLE_ADULT_HOGLIN_COUNT, Integer.valueOf(i));
/*     */   }
/*     */   
/*     */   private static Optional<BlockPos> findPiglinRepellent(ServerWorld world, LivingEntity entity) {
/* 118 */     return BlockPos.findClosest(entity.getBlockPos(), 8, 4, pos -> isPiglinRepellent(serverWorld, pos));
/*     */   }
/*     */   
/*     */   private static boolean isPiglinRepellent(ServerWorld world, BlockPos pos) {
/* 122 */     BlockState blockState = world.getBlockState(pos);
/* 123 */     boolean bl = blockState.isIn(BlockTags.PIGLIN_REPELLENTS);
/* 124 */     return (bl && blockState.isOf(Blocks.SOUL_CAMPFIRE)) ? CampfireBlock.isLitCampfire(blockState) : bl;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\sensor\PiglinSpecificSensor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */