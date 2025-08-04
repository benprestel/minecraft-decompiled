/*     */ package net.minecraft.entity.ai.brain.task;
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import net.minecraft.block.BedBlock;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnGroup;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.passive.PassiveEntity;
/*     */ import net.minecraft.entity.passive.VillagerEntity;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.village.VillagerProfession;
/*     */ import net.minecraft.village.raid.Raid;
/*     */ import net.minecraft.world.poi.PointOfInterestTypes;
/*     */ 
/*     */ public class VillagerTaskListProvider {
/*     */   private static final float JOB_WALKING_SPEED = 0.4F;
/*     */   public static final int field_48329 = 5;
/*     */   
/*     */   public static ImmutableList<Pair<Integer, ? extends Task<? super VillagerEntity>>> createCoreTasks(RegistryEntry<VillagerProfession> profession, float speed) {
/*  32 */     return ImmutableList.of(
/*  33 */         Pair.of(Integer.valueOf(0), new StayAboveWaterTask<>(0.8F)), 
/*  34 */         Pair.of(Integer.valueOf(0), OpenDoorsTask.create()), 
/*  35 */         Pair.of(Integer.valueOf(0), new UpdateLookControlTask(45, 90)), 
/*  36 */         Pair.of(Integer.valueOf(0), new PanicTask()), 
/*  37 */         Pair.of(Integer.valueOf(0), WakeUpTask.create()), 
/*  38 */         Pair.of(Integer.valueOf(0), HideWhenBellRingsTask.create()), 
/*  39 */         Pair.of(Integer.valueOf(0), StartRaidTask.create()), 
/*  40 */         Pair.of(Integer.valueOf(0), ForgetCompletedPointOfInterestTask.create(((VillagerProfession)profession.value()).heldWorkstation(), MemoryModuleType.JOB_SITE)), 
/*  41 */         Pair.of(Integer.valueOf(0), ForgetCompletedPointOfInterestTask.create(((VillagerProfession)profession.value()).acquirableWorkstation(), MemoryModuleType.POTENTIAL_JOB_SITE)), 
/*  42 */         Pair.of(Integer.valueOf(1), new MoveToTargetTask()), 
/*  43 */         Pair.of(Integer.valueOf(2), WorkStationCompetitionTask.create()), 
/*  44 */         Pair.of(Integer.valueOf(3), new FollowCustomerTask(speed)), (Object[])new Pair[] {
/*  45 */           Pair.of(Integer.valueOf(5), WalkTowardsNearestVisibleWantedItemTask.create(speed, false, 4)), 
/*     */ 
/*     */ 
/*     */           
/*  49 */           Pair.of(Integer.valueOf(6), FindPointOfInterestTask.create(((VillagerProfession)profession.value()).acquirableWorkstation(), MemoryModuleType.JOB_SITE, MemoryModuleType.POTENTIAL_JOB_SITE, true, Optional.empty(), (world, pos) -> true)), 
/*     */ 
/*     */           
/*  52 */           Pair.of(Integer.valueOf(7), new WalkTowardsJobSiteTask(speed)), 
/*  53 */           Pair.of(Integer.valueOf(8), TakeJobSiteTask.create(speed)), 
/*     */ 
/*     */ 
/*     */           
/*  57 */           Pair.of(Integer.valueOf(10), FindPointOfInterestTask.create(poiType -> poiType.matchesKey(PointOfInterestTypes.HOME), MemoryModuleType.HOME, false, Optional.of(Byte.valueOf((byte)14)), VillagerTaskListProvider::isUnoccupiedBedAt)), 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  62 */           Pair.of(Integer.valueOf(10), FindPointOfInterestTask.create(poiType -> poiType.matchesKey(PointOfInterestTypes.MEETING), MemoryModuleType.MEETING_POINT, true, Optional.of(Byte.valueOf((byte)14)))), 
/*     */           
/*  64 */           Pair.of(Integer.valueOf(10), UpdateJobSiteTask.create()), 
/*  65 */           Pair.of(Integer.valueOf(10), LoseJobOnSiteLossTask.create()) });
/*     */   }
/*     */   public static final int field_48330 = 2; public static final float field_48331 = 0.5F;
/*     */   
/*     */   private static boolean isUnoccupiedBedAt(ServerWorld world, BlockPos pos) {
/*  70 */     BlockState blockState = world.getBlockState(pos);
/*  71 */     return (blockState.isIn(BlockTags.BEDS) && !((Boolean)blockState.get((Property)BedBlock.OCCUPIED)).booleanValue());
/*     */   }
/*     */   
/*     */   public static ImmutableList<Pair<Integer, ? extends Task<? super VillagerEntity>>> createWorkTasks(RegistryEntry<VillagerProfession> profession, float speed) {
/*     */     VillagerWorkTask villagerWorkTask;
/*  76 */     if (profession.matchesKey(VillagerProfession.FARMER)) {
/*  77 */       villagerWorkTask = new FarmerWorkTask();
/*     */     } else {
/*  79 */       villagerWorkTask = new VillagerWorkTask();
/*     */     } 
/*     */     
/*  82 */     return ImmutableList.of(
/*  83 */         createBusyFollowTask(), 
/*     */ 
/*     */ 
/*     */         
/*  87 */         Pair.of(Integer.valueOf(5), new RandomTask<>((List<Pair<? extends Task<? super LivingEntity>, Integer>>)ImmutableList.of(
/*  88 */               Pair.of(villagerWorkTask, Integer.valueOf(7)), 
/*  89 */               Pair.of(GoAroundTask.create(MemoryModuleType.JOB_SITE, 0.4F, 4), Integer.valueOf(2)), 
/*  90 */               Pair.of(GoToPosTask.create(MemoryModuleType.JOB_SITE, 0.4F, 1, 10), Integer.valueOf(5)), 
/*  91 */               Pair.of(GoToSecondaryPositionTask.create(MemoryModuleType.SECONDARY_JOB_SITE, speed, 1, 6, MemoryModuleType.JOB_SITE), Integer.valueOf(5)), 
/*  92 */               Pair.of(new FarmerVillagerTask(), Integer.valueOf(profession.matchesKey(VillagerProfession.FARMER) ? 2 : 5)), 
/*  93 */               Pair.of(new BoneMealTask(), Integer.valueOf(profession.matchesKey(VillagerProfession.FARMER) ? 4 : 7))))), 
/*     */ 
/*     */ 
/*     */         
/*  97 */         Pair.of(Integer.valueOf(10), new HoldTradeOffersTask(400, 1600)), 
/*  98 */         Pair.of(Integer.valueOf(10), FindInteractionTargetTask.create(EntityType.PLAYER, 4)), 
/*  99 */         Pair.of(Integer.valueOf(2), VillagerWalkTowardsTask.create(MemoryModuleType.JOB_SITE, speed, 9, 100, 1200)), 
/* 100 */         Pair.of(Integer.valueOf(3), new GiveGiftsToHeroTask(100)), 
/* 101 */         Pair.of(Integer.valueOf(99), ScheduleActivityTask.create()));
/*     */   }
/*     */ 
/*     */   
/*     */   public static ImmutableList<Pair<Integer, ? extends Task<? super VillagerEntity>>> createPlayTasks(float speed) {
/* 106 */     return ImmutableList.of(
/* 107 */         Pair.of(Integer.valueOf(0), new MoveToTargetTask(80, 120)), 
/* 108 */         createFreeFollowTask(), 
/* 109 */         Pair.of(Integer.valueOf(5), PlayWithVillagerBabiesTask.create()), 
/* 110 */         Pair.of(Integer.valueOf(5), new RandomTask<>(
/*     */ 
/*     */             
/* 113 */             (Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(MemoryModuleType.VISIBLE_VILLAGER_BABIES, MemoryModuleState.VALUE_ABSENT), 
/* 114 */             (List<Pair<? extends Task<? super LivingEntity>, Integer>>)ImmutableList.of(
/* 115 */               Pair.of(FindEntityTask.create(EntityType.VILLAGER, 8, MemoryModuleType.INTERACTION_TARGET, speed, 2), Integer.valueOf(2)), 
/* 116 */               Pair.of(FindEntityTask.create(EntityType.CAT, 8, MemoryModuleType.INTERACTION_TARGET, speed, 2), Integer.valueOf(1)), 
/* 117 */               Pair.of(GoToPointOfInterestTask.create(speed), Integer.valueOf(1)), 
/* 118 */               Pair.of(GoToLookTargetTask.create(speed, 2), Integer.valueOf(1)), 
/* 119 */               Pair.of(new JumpInBedTask(speed), Integer.valueOf(2)), 
/* 120 */               Pair.of(new WaitTask(20, 40), Integer.valueOf(2))))), 
/*     */ 
/*     */ 
/*     */         
/* 124 */         Pair.of(Integer.valueOf(99), ScheduleActivityTask.create()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ImmutableList<Pair<Integer, ? extends Task<? super VillagerEntity>>> createRestTasks(RegistryEntry<VillagerProfession> registryEntry, float speed) {
/* 131 */     return ImmutableList.of(
/* 132 */         Pair.of(Integer.valueOf(2), VillagerWalkTowardsTask.create(MemoryModuleType.HOME, speed, 1, 150, 1200)), 
/* 133 */         Pair.of(Integer.valueOf(3), ForgetCompletedPointOfInterestTask.create(poiType -> poiType.matchesKey(PointOfInterestTypes.HOME), MemoryModuleType.HOME)), 
/* 134 */         Pair.of(Integer.valueOf(3), new SleepTask()), 
/* 135 */         Pair.of(Integer.valueOf(5), new RandomTask<>(
/*     */ 
/*     */             
/* 138 */             (Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(MemoryModuleType.HOME, MemoryModuleState.VALUE_ABSENT), 
/* 139 */             (List<Pair<? extends Task<? super LivingEntity>, Integer>>)ImmutableList.of(
/* 140 */               Pair.of(GoToHomeTask.create(speed), Integer.valueOf(1)), 
/* 141 */               Pair.of(GoIndoorsTask.create(speed), Integer.valueOf(4)), 
/* 142 */               Pair.of(GoToCloserPointOfInterestTask.create(speed, 4), Integer.valueOf(2)), 
/* 143 */               Pair.of(new WaitTask(20, 40), Integer.valueOf(2))))), 
/*     */ 
/*     */ 
/*     */         
/* 147 */         createBusyFollowTask(), 
/* 148 */         Pair.of(Integer.valueOf(99), ScheduleActivityTask.create()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ImmutableList<Pair<Integer, ? extends Task<? super VillagerEntity>>> createMeetTasks(RegistryEntry<VillagerProfession> registryEntry, float speed) {
/* 155 */     return ImmutableList.of(
/*     */         
/* 157 */         Pair.of(Integer.valueOf(2), Tasks.pickRandomly((List<Pair<? extends TaskRunnable<? super LivingEntity>, Integer>>)ImmutableList.of(Pair.of(GoAroundTask.create(MemoryModuleType.MEETING_POINT, 0.4F, 40), Integer.valueOf(2)), Pair.of(MeetVillagerTask.create(), Integer.valueOf(2))))), 
/*     */         
/* 159 */         Pair.of(Integer.valueOf(10), new HoldTradeOffersTask(400, 1600)), 
/* 160 */         Pair.of(Integer.valueOf(10), FindInteractionTargetTask.create(EntityType.PLAYER, 4)), 
/* 161 */         Pair.of(Integer.valueOf(2), VillagerWalkTowardsTask.create(MemoryModuleType.MEETING_POINT, speed, 6, 100, 200)), 
/* 162 */         Pair.of(Integer.valueOf(3), new GiveGiftsToHeroTask(100)), 
/* 163 */         Pair.of(Integer.valueOf(3), ForgetCompletedPointOfInterestTask.create(poiType -> poiType.matchesKey(PointOfInterestTypes.MEETING), MemoryModuleType.MEETING_POINT)), 
/* 164 */         Pair.of(Integer.valueOf(3), new CompositeTask<>(
/*     */ 
/*     */             
/* 167 */             (Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(), 
/* 168 */             (Set<MemoryModuleType<?>>)ImmutableSet.of(MemoryModuleType.INTERACTION_TARGET), CompositeTask.Order.ORDERED, CompositeTask.RunMode.RUN_ONE, 
/*     */ 
/*     */             
/* 171 */             (List<Pair<? extends Task<? super LivingEntity>, Integer>>)ImmutableList.of(Pair.of(new GatherItemsVillagerTask(), Integer.valueOf(1))))), 
/*     */ 
/*     */         
/* 174 */         createFreeFollowTask(), 
/* 175 */         Pair.of(Integer.valueOf(99), ScheduleActivityTask.create()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ImmutableList<Pair<Integer, ? extends Task<? super VillagerEntity>>> createIdleTasks(RegistryEntry<VillagerProfession> registryEntry, float speed) {
/* 182 */     return ImmutableList.of(
/*     */ 
/*     */ 
/*     */         
/* 186 */         Pair.of(Integer.valueOf(2), new RandomTask<>((List<Pair<? extends Task<? super LivingEntity>, Integer>>)ImmutableList.of(
/* 187 */               Pair.of(FindEntityTask.create(EntityType.VILLAGER, 8, MemoryModuleType.INTERACTION_TARGET, speed, 2), Integer.valueOf(2)), 
/*     */               
/* 189 */               Pair.of(FindEntityTask.create(EntityType.VILLAGER, 8, PassiveEntity::isReadyToBreed, PassiveEntity::isReadyToBreed, MemoryModuleType.BREED_TARGET, speed, 2), Integer.valueOf(1)), 
/*     */               
/* 191 */               Pair.of(FindEntityTask.create(EntityType.CAT, 8, MemoryModuleType.INTERACTION_TARGET, speed, 2), Integer.valueOf(1)), 
/* 192 */               Pair.of(GoToPointOfInterestTask.create(speed), Integer.valueOf(1)), 
/* 193 */               Pair.of(GoToLookTargetTask.create(speed, 2), Integer.valueOf(1)), 
/* 194 */               Pair.of(new JumpInBedTask(speed), Integer.valueOf(1)), 
/* 195 */               Pair.of(new WaitTask(30, 60), Integer.valueOf(1))))), 
/*     */ 
/*     */ 
/*     */         
/* 199 */         Pair.of(Integer.valueOf(3), new GiveGiftsToHeroTask(100)), 
/* 200 */         Pair.of(Integer.valueOf(3), FindInteractionTargetTask.create(EntityType.PLAYER, 4)), 
/* 201 */         Pair.of(Integer.valueOf(3), new HoldTradeOffersTask(400, 1600)), 
/* 202 */         Pair.of(Integer.valueOf(3), new CompositeTask<>(
/*     */ 
/*     */             
/* 205 */             (Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(), 
/* 206 */             (Set<MemoryModuleType<?>>)ImmutableSet.of(MemoryModuleType.INTERACTION_TARGET), CompositeTask.Order.ORDERED, CompositeTask.RunMode.RUN_ONE, 
/*     */ 
/*     */             
/* 209 */             (List<Pair<? extends Task<? super LivingEntity>, Integer>>)ImmutableList.of(Pair.of(new GatherItemsVillagerTask(), Integer.valueOf(1))))), 
/*     */ 
/*     */         
/* 212 */         Pair.of(Integer.valueOf(3), new CompositeTask<>(
/*     */ 
/*     */             
/* 215 */             (Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(), 
/* 216 */             (Set<MemoryModuleType<?>>)ImmutableSet.of(MemoryModuleType.BREED_TARGET), CompositeTask.Order.ORDERED, CompositeTask.RunMode.RUN_ONE, 
/*     */ 
/*     */             
/* 219 */             (List<Pair<? extends Task<? super LivingEntity>, Integer>>)ImmutableList.of(Pair.of(new VillagerBreedTask(), Integer.valueOf(1))))), 
/*     */ 
/*     */         
/* 222 */         createFreeFollowTask(), 
/* 223 */         Pair.of(Integer.valueOf(99), ScheduleActivityTask.create()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ImmutableList<Pair<Integer, ? extends Task<? super VillagerEntity>>> createPanicTasks(RegistryEntry<VillagerProfession> registryEntry, float speed) {
/* 230 */     float f = speed * 1.5F;
/* 231 */     return ImmutableList.of(
/* 232 */         Pair.of(Integer.valueOf(0), StopPanickingTask.create()), 
/* 233 */         Pair.of(Integer.valueOf(1), GoToRememberedPositionTask.createEntityBased(MemoryModuleType.NEAREST_HOSTILE, f, 6, false)), 
/* 234 */         Pair.of(Integer.valueOf(1), GoToRememberedPositionTask.createEntityBased(MemoryModuleType.HURT_BY_ENTITY, f, 6, false)), 
/* 235 */         Pair.of(Integer.valueOf(3), GoToPointOfInterestTask.create(f, 2, 2)), 
/* 236 */         createBusyFollowTask());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ImmutableList<Pair<Integer, ? extends Task<? super VillagerEntity>>> createPreRaidTasks(RegistryEntry<VillagerProfession> registryEntry, float speed) {
/* 243 */     return ImmutableList.of(
/* 244 */         Pair.of(Integer.valueOf(0), RingBellTask.create()), 
/*     */ 
/*     */ 
/*     */         
/* 248 */         Pair.of(Integer.valueOf(0), Tasks.pickRandomly((List<Pair<? extends TaskRunnable<? super LivingEntity>, Integer>>)ImmutableList.of(
/* 249 */               Pair.of(VillagerWalkTowardsTask.create(MemoryModuleType.MEETING_POINT, speed * 1.5F, 2, 150, 200), Integer.valueOf(6)), 
/* 250 */               Pair.of(GoToPointOfInterestTask.create(speed * 1.5F), Integer.valueOf(2))))), 
/*     */ 
/*     */ 
/*     */         
/* 254 */         createBusyFollowTask(), 
/* 255 */         Pair.of(Integer.valueOf(99), EndRaidTask.create()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ImmutableList<Pair<Integer, ? extends Task<? super VillagerEntity>>> createRaidTasks(RegistryEntry<VillagerProfession> registryEntry, float speed) {
/* 262 */     return ImmutableList.of(
/*     */ 
/*     */         
/* 265 */         Pair.of(Integer.valueOf(0), TaskTriggerer.runIf(
/* 266 */             TaskTriggerer.predicate(VillagerTaskListProvider::wonRaid), 
/* 267 */             Tasks.pickRandomly((List<Pair<? extends TaskRunnable<? super LivingEntity>, Integer>>)ImmutableList.of(Pair.of(SeekSkyTask.create(speed), Integer.valueOf(5)), Pair.of(GoToPointOfInterestTask.create(speed * 1.1F), Integer.valueOf(2)))))), 
/*     */ 
/*     */         
/* 270 */         Pair.of(Integer.valueOf(0), new CelebrateRaidWinTask(600, 600)), 
/* 271 */         Pair.of(Integer.valueOf(2), TaskTriggerer.runIf(TaskTriggerer.predicate(VillagerTaskListProvider::hasActiveRaid), HideInHomeTask.create(24, speed * 1.4F, 1))), 
/* 272 */         createBusyFollowTask(), 
/* 273 */         Pair.of(Integer.valueOf(99), EndRaidTask.create()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ImmutableList<Pair<Integer, ? extends Task<? super VillagerEntity>>> createHideTasks(RegistryEntry<VillagerProfession> registryEntry, float speed) {
/* 280 */     int i = 2;
/* 281 */     return ImmutableList.of(Pair.of(Integer.valueOf(0), ForgetBellRingTask.create(15, 3)), Pair.of(Integer.valueOf(1), HideInHomeTask.create(32, speed * 1.25F, 2)), createBusyFollowTask());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Pair<Integer, Task<LivingEntity>> createFreeFollowTask() {
/* 288 */     return Pair.of(Integer.valueOf(5), new RandomTask<>((List<Pair<? extends Task<? super LivingEntity>, Integer>>)ImmutableList.of(
/* 289 */             Pair.of(LookAtMobTask.create(EntityType.CAT, 8.0F), Integer.valueOf(8)), 
/* 290 */             Pair.of(LookAtMobTask.create(EntityType.VILLAGER, 8.0F), Integer.valueOf(2)), 
/* 291 */             Pair.of(LookAtMobTask.create(EntityType.PLAYER, 8.0F), Integer.valueOf(2)), 
/* 292 */             Pair.of(LookAtMobTask.create(SpawnGroup.CREATURE, 8.0F), Integer.valueOf(1)), 
/* 293 */             Pair.of(LookAtMobTask.create(SpawnGroup.WATER_CREATURE, 8.0F), Integer.valueOf(1)), 
/* 294 */             Pair.of(LookAtMobTask.create(SpawnGroup.AXOLOTLS, 8.0F), Integer.valueOf(1)), 
/* 295 */             Pair.of(LookAtMobTask.create(SpawnGroup.UNDERGROUND_WATER_CREATURE, 8.0F), Integer.valueOf(1)), 
/* 296 */             Pair.of(LookAtMobTask.create(SpawnGroup.WATER_AMBIENT, 8.0F), Integer.valueOf(1)), 
/* 297 */             Pair.of(LookAtMobTask.create(SpawnGroup.MONSTER, 8.0F), Integer.valueOf(1)), 
/* 298 */             Pair.of(new WaitTask(30, 60), Integer.valueOf(2)))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Pair<Integer, Task<LivingEntity>> createBusyFollowTask() {
/* 308 */     return Pair.of(Integer.valueOf(5), new RandomTask<>((List<Pair<? extends Task<? super LivingEntity>, Integer>>)ImmutableList.of(
/* 309 */             Pair.of(LookAtMobTask.create(EntityType.VILLAGER, 8.0F), Integer.valueOf(2)), Pair.of(LookAtMobTask.create(EntityType.PLAYER, 8.0F), Integer.valueOf(2)), Pair.of(new WaitTask(30, 60), Integer.valueOf(8)))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean hasActiveRaid(ServerWorld world, LivingEntity entity) {
/* 316 */     Raid raid = world.getRaidAt(entity.getBlockPos());
/* 317 */     return (raid != null && raid.isActive() && !raid.hasWon() && !raid.hasLost());
/*     */   }
/*     */   
/*     */   private static boolean wonRaid(ServerWorld world, LivingEntity entity) {
/* 321 */     Raid raid = world.getRaidAt(entity.getBlockPos());
/* 322 */     return (raid != null && raid.hasWon());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\VillagerTaskListProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */