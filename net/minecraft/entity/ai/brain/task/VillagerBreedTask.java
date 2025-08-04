/*     */ package net.minecraft.entity.ai.brain.task;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.pathing.Path;
/*     */ import net.minecraft.entity.passive.PassiveEntity;
/*     */ import net.minecraft.entity.passive.VillagerEntity;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.network.DebugInfoSender;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.GlobalPos;
/*     */ import net.minecraft.world.poi.PointOfInterestType;
/*     */ import net.minecraft.world.poi.PointOfInterestTypes;
/*     */ 
/*     */ public class VillagerBreedTask extends MultiTickTask<VillagerEntity> {
/*     */   public VillagerBreedTask() {
/*  25 */     super(
/*  26 */         (Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(MemoryModuleType.BREED_TARGET, MemoryModuleState.VALUE_PRESENT, MemoryModuleType.VISIBLE_MOBS, MemoryModuleState.VALUE_PRESENT), 350, 350);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean shouldRun(ServerWorld serverWorld, VillagerEntity villagerEntity) {
/*  31 */     return isReadyToBreed(villagerEntity);
/*     */   }
/*     */   private long breedEndTime;
/*     */   protected boolean shouldKeepRunning(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/*  35 */     return (l <= this.breedEndTime && isReadyToBreed(villagerEntity));
/*     */   }
/*     */   
/*     */   protected void run(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/*  39 */     PassiveEntity passiveEntity = villagerEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.BREED_TARGET).get();
/*  40 */     TargetUtil.lookAtAndWalkTowardsEachOther((LivingEntity)villagerEntity, (LivingEntity)passiveEntity, 0.5F, 2);
/*  41 */     serverWorld.sendEntityStatus((Entity)passiveEntity, (byte)18);
/*  42 */     serverWorld.sendEntityStatus((Entity)villagerEntity, (byte)18);
/*  43 */     int i = 275 + villagerEntity.getRandom().nextInt(50);
/*  44 */     this.breedEndTime = l + i;
/*     */   }
/*     */   
/*     */   protected void keepRunning(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/*  48 */     VillagerEntity villagerEntity2 = villagerEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.BREED_TARGET).get();
/*  49 */     if (villagerEntity.squaredDistanceTo((Entity)villagerEntity2) > 5.0D)
/*  50 */       return;  TargetUtil.lookAtAndWalkTowardsEachOther((LivingEntity)villagerEntity, (LivingEntity)villagerEntity2, 0.5F, 2);
/*  51 */     if (l >= this.breedEndTime) {
/*  52 */       villagerEntity.eatForBreeding();
/*  53 */       villagerEntity2.eatForBreeding();
/*  54 */       goHome(serverWorld, villagerEntity, villagerEntity2);
/*  55 */     } else if (villagerEntity.getRandom().nextInt(35) == 0) {
/*  56 */       serverWorld.sendEntityStatus((Entity)villagerEntity2, (byte)12);
/*  57 */       serverWorld.sendEntityStatus((Entity)villagerEntity, (byte)12);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void goHome(ServerWorld world, VillagerEntity first, VillagerEntity second) {
/*  63 */     Optional<BlockPos> optional = getReachableHome(world, first);
/*  64 */     if (optional.isEmpty()) {
/*  65 */       world.sendEntityStatus((Entity)second, (byte)13);
/*  66 */       world.sendEntityStatus((Entity)first, (byte)13);
/*     */     } else {
/*  68 */       Optional<VillagerEntity> optional2 = createChild(world, first, second);
/*  69 */       if (optional2.isPresent()) {
/*  70 */         setChildHome(world, optional2.get(), optional.get());
/*     */       } else {
/*  72 */         world.getPointOfInterestStorage().releaseTicket(optional.get());
/*  73 */         DebugInfoSender.sendPointOfInterest(world, optional.get());
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void finishRunning(ServerWorld serverWorld, VillagerEntity villagerEntity, long l) {
/*  79 */     villagerEntity.getBrain().forget(MemoryModuleType.BREED_TARGET);
/*     */   }
/*     */   
/*     */   private boolean isReadyToBreed(VillagerEntity villager) {
/*  83 */     Brain<VillagerEntity> brain = villager.getBrain();
/*     */     
/*  85 */     Optional<PassiveEntity> optional = brain.getOptionalRegisteredMemory(MemoryModuleType.BREED_TARGET).filter(passiveEntity -> (passiveEntity.getType() == EntityType.VILLAGER));
/*  86 */     if (optional.isEmpty())
/*  87 */       return false; 
/*  88 */     return (TargetUtil.canSee(brain, MemoryModuleType.BREED_TARGET, EntityType.VILLAGER) && villager
/*  89 */       .isReadyToBreed() && ((PassiveEntity)optional
/*  90 */       .get()).isReadyToBreed());
/*     */   }
/*     */ 
/*     */   
/*     */   private Optional<BlockPos> getReachableHome(ServerWorld world, VillagerEntity villager) {
/*  95 */     return world.getPointOfInterestStorage().getPosition(poiType -> poiType.matchesKey(PointOfInterestTypes.HOME), (poiType, pos) -> canReachHome(villagerEntity, pos, poiType), villager
/*  96 */         .getBlockPos(), 48);
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean canReachHome(VillagerEntity villager, BlockPos pos, RegistryEntry<PointOfInterestType> poiType) {
/* 101 */     Path path = villager.getNavigation().findPathTo(pos, ((PointOfInterestType)poiType.value()).searchDistance());
/* 102 */     return (path != null && path.reachesTarget());
/*     */   }
/*     */   
/*     */   private Optional<VillagerEntity> createChild(ServerWorld world, VillagerEntity parent, VillagerEntity partner) {
/* 106 */     VillagerEntity villagerEntity = parent.createChild(world, (PassiveEntity)partner);
/* 107 */     if (villagerEntity == null) {
/* 108 */       return Optional.empty();
/*     */     }
/* 110 */     parent.setBreedingAge(6000);
/* 111 */     partner.setBreedingAge(6000);
/* 112 */     villagerEntity.setBreedingAge(-24000);
/* 113 */     villagerEntity.refreshPositionAndAngles(parent.getX(), parent.getY(), parent.getZ(), 0.0F, 0.0F);
/* 114 */     world.spawnEntityAndPassengers((Entity)villagerEntity);
/* 115 */     world.sendEntityStatus((Entity)villagerEntity, (byte)12);
/* 116 */     return Optional.of(villagerEntity);
/*     */   }
/*     */ 
/*     */   
/*     */   private void setChildHome(ServerWorld world, VillagerEntity child, BlockPos pos) {
/* 121 */     GlobalPos globalPos = GlobalPos.create(world.getRegistryKey(), pos);
/* 122 */     child.getBrain().remember(MemoryModuleType.HOME, globalPos);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\VillagerBreedTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */