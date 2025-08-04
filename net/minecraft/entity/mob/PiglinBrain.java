/*     */ package net.minecraft.entity.mob;
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import net.minecraft.component.type.AttributeModifierSlot;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.FuzzyTargeting;
/*     */ import net.minecraft.entity.ai.brain.Activity;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.sensor.Sensor;
/*     */ import net.minecraft.entity.ai.brain.task.AdmireItemTask;
/*     */ import net.minecraft.entity.ai.brain.task.AdmireItemTimeLimitTask;
/*     */ import net.minecraft.entity.ai.brain.task.AttackTask;
/*     */ import net.minecraft.entity.ai.brain.task.CrossbowAttackTask;
/*     */ import net.minecraft.entity.ai.brain.task.DefeatTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.FindEntityTask;
/*     */ import net.minecraft.entity.ai.brain.task.FindInteractionTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.ForgetAngryAtTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.ForgetAttackTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.ForgetTask;
/*     */ import net.minecraft.entity.ai.brain.task.GoToLookTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.GoToRememberedPositionTask;
/*     */ import net.minecraft.entity.ai.brain.task.HuntFinishTask;
/*     */ import net.minecraft.entity.ai.brain.task.HuntHoglinTask;
/*     */ import net.minecraft.entity.ai.brain.task.LookAtMobTask;
/*     */ import net.minecraft.entity.ai.brain.task.LookAtMobWithIntervalTask;
/*     */ import net.minecraft.entity.ai.brain.task.MeleeAttackTask;
/*     */ import net.minecraft.entity.ai.brain.task.MemoryTransferTask;
/*     */ import net.minecraft.entity.ai.brain.task.MoveToTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.OpenDoorsTask;
/*     */ import net.minecraft.entity.ai.brain.task.RandomTask;
/*     */ import net.minecraft.entity.ai.brain.task.RangedApproachTask;
/*     */ import net.minecraft.entity.ai.brain.task.RemoveOffHandItemTask;
/*     */ import net.minecraft.entity.ai.brain.task.RidingTask;
/*     */ import net.minecraft.entity.ai.brain.task.SingleTickTask;
/*     */ import net.minecraft.entity.ai.brain.task.StartRidingTask;
/*     */ import net.minecraft.entity.ai.brain.task.StrollTask;
/*     */ import net.minecraft.entity.ai.brain.task.TargetUtil;
/*     */ import net.minecraft.entity.ai.brain.task.Task;
/*     */ import net.minecraft.entity.ai.brain.task.TaskRunnable;
/*     */ import net.minecraft.entity.ai.brain.task.TaskTriggerer;
/*     */ import net.minecraft.entity.ai.brain.task.Tasks;
/*     */ import net.minecraft.entity.ai.brain.task.UpdateAttackTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.UpdateLookControlTask;
/*     */ import net.minecraft.entity.ai.brain.task.WaitTask;
/*     */ import net.minecraft.entity.ai.brain.task.WalkTowardsFuzzyPosTask;
/*     */ import net.minecraft.entity.ai.brain.task.WalkTowardsNearestVisibleWantedItemTask;
/*     */ import net.minecraft.entity.ai.brain.task.WantNewItemTask;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.loot.context.LootContextParameters;
/*     */ import net.minecraft.loot.context.LootContextTypes;
/*     */ import net.minecraft.loot.context.LootWorldContext;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.TimeHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.GameRules;
/*     */ 
/*     */ public class PiglinBrain {
/*     */   public static final int field_30565 = 8;
/*     */   public static final int field_30566 = 4;
/*     */   public static final Item BARTERING_ITEM = Items.GOLD_INGOT;
/*     */   private static final int field_30567 = 16;
/*     */   private static final int field_30568 = 600;
/*     */   private static final int field_30569 = 119;
/*     */   private static final int field_30570 = 9;
/*     */   private static final int field_30571 = 200;
/*     */   private static final int field_30572 = 200;
/*     */   private static final int field_30573 = 300;
/*     */   protected static final UniformIntProvider HUNT_MEMORY_DURATION = TimeHelper.betweenSeconds(30, 120);
/*     */   private static final int AVOID_TARGET_EXPIRY = 100;
/*     */   private static final int ADMIRING_DISABLED_EXPIRY = 400;
/*     */   private static final int field_30576 = 8;
/*     */   private static final UniformIntProvider MEMORY_TRANSFER_TASK_DURATION = TimeHelper.betweenSeconds(10, 40);
/*     */   private static final UniformIntProvider RIDE_TARGET_MEMORY_DURATION = TimeHelper.betweenSeconds(10, 30);
/*     */   private static final UniformIntProvider AVOID_MEMORY_DURATION = TimeHelper.betweenSeconds(5, 20);
/*     */   private static final int field_30577 = 20;
/*     */   private static final int field_30578 = 200;
/*     */   private static final int field_30579 = 12;
/*     */   private static final int field_30580 = 8;
/*     */   private static final int field_30581 = 14;
/*     */   private static final int field_30582 = 8;
/*     */   private static final int field_30583 = 5;
/*     */   private static final float CROSSBOW_ATTACK_FORWARD_MOVEMENT = 0.75F;
/*     */   private static final int field_30585 = 6;
/*     */   private static final UniformIntProvider GO_TO_ZOMBIFIED_MEMORY_DURATION = TimeHelper.betweenSeconds(5, 7);
/*     */   private static final UniformIntProvider GO_TO_NEMESIS_MEMORY_DURATION = TimeHelper.betweenSeconds(5, 7);
/*     */   private static final float field_30557 = 0.1F;
/*     */   private static final float field_30558 = 1.0F;
/*     */   private static final float field_30559 = 1.0F;
/*     */   private static final float START_RIDING_SPEED = 0.8F;
/*     */   private static final float field_30561 = 1.0F;
/*     */   private static final float field_30562 = 1.0F;
/*     */   private static final float field_30563 = 0.6F;
/*     */   private static final float field_30564 = 0.6F;
/*     */   
/*     */   protected static Brain<?> create(PiglinEntity piglin, Brain<PiglinEntity> brain) {
/* 119 */     addCoreActivities(brain);
/* 120 */     addIdleActivities(brain);
/* 121 */     addAdmireItemActivities(brain);
/* 122 */     addFightActivities(piglin, brain);
/* 123 */     addCelebrateActivities(brain);
/* 124 */     addAvoidActivities(brain);
/* 125 */     addRideActivities(brain);
/* 126 */     brain.setCoreActivities((Set)ImmutableSet.of(Activity.CORE));
/* 127 */     brain.setDefaultActivity(Activity.IDLE);
/* 128 */     brain.resetPossibleActivities();
/* 129 */     return brain;
/*     */   }
/*     */   
/*     */   protected static void setHuntedRecently(PiglinEntity piglin, Random random) {
/* 133 */     int i = HUNT_MEMORY_DURATION.get(random);
/* 134 */     piglin.getBrain().remember(MemoryModuleType.HUNTED_RECENTLY, Boolean.valueOf(true), i);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addCoreActivities(Brain<PiglinEntity> brain) {
/* 141 */     brain.setTaskList(Activity.CORE, 0, ImmutableList.of(new UpdateLookControlTask(45, 90), new MoveToTargetTask(), 
/*     */ 
/*     */           
/* 144 */           OpenDoorsTask.create(), 
/* 145 */           goToNemesisTask(), 
/* 146 */           makeFleeFromZombifiedPiglinTask(), 
/* 147 */           RemoveOffHandItemTask.create(), 
/* 148 */           AdmireItemTask.create(119), 
/* 149 */           DefeatTargetTask.create(300, PiglinBrain::isHuntingTarget), 
/* 150 */           ForgetAngryAtTargetTask.create()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addIdleActivities(Brain<PiglinEntity> brain) {
/* 159 */     brain.setTaskList(Activity.IDLE, 10, ImmutableList.of(
/* 160 */           LookAtMobTask.create(PiglinBrain::isGoldHoldingPlayer, 14.0F), 
/* 161 */           UpdateAttackTargetTask.create((world, target) -> target.isAdult(), PiglinBrain::getPreferredTarget), 
/* 162 */           TaskTriggerer.runIf(PiglinEntity::canHunt, HuntHoglinTask.create()), 
/* 163 */           makeGoToSoulFireTask(), 
/* 164 */           makeRememberRideableHoglinTask(), 
/* 165 */           makeRandomFollowTask(), 
/* 166 */           makeRandomWanderTask(), 
/* 167 */           FindInteractionTargetTask.create(EntityType.PLAYER, 4)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addFightActivities(PiglinEntity piglin, Brain<PiglinEntity> brain) {
/* 176 */     brain.setTaskList(Activity.FIGHT, 10, ImmutableList.of(
/* 177 */           ForgetAttackTargetTask.create((world, target) -> !isPreferredAttackTarget(world, piglinEntity, target)), 
/* 178 */           TaskTriggerer.runIf(PiglinBrain::isHoldingCrossbow, AttackTask.create(5, 0.75F)), 
/* 179 */           RangedApproachTask.create(1.0F), 
/* 180 */           MeleeAttackTask.create(20), new CrossbowAttackTask(), 
/*     */           
/* 182 */           HuntFinishTask.create(), 
/* 183 */           ForgetTask.create(PiglinBrain::getNearestZombifiedPiglin, MemoryModuleType.ATTACK_TARGET)), MemoryModuleType.ATTACK_TARGET);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addCelebrateActivities(Brain<PiglinEntity> brain) {
/* 193 */     brain.setTaskList(Activity.CELEBRATE, 10, ImmutableList.of(
/* 194 */           makeGoToSoulFireTask(), 
/* 195 */           LookAtMobTask.create(PiglinBrain::isGoldHoldingPlayer, 14.0F), 
/* 196 */           UpdateAttackTargetTask.create((world, target) -> target.isAdult(), PiglinBrain::getPreferredTarget), 
/* 197 */           TaskTriggerer.runIf(piglin -> !piglin.isDancing(), WalkTowardsFuzzyPosTask.create(MemoryModuleType.CELEBRATE_LOCATION, 2, 1.0F)), 
/* 198 */           TaskTriggerer.runIf(PiglinEntity::isDancing, WalkTowardsFuzzyPosTask.create(MemoryModuleType.CELEBRATE_LOCATION, 4, 0.6F)), new RandomTask(
/*     */             
/* 200 */             (List)ImmutableList.of(Pair.of(LookAtMobTask.create(EntityType.PIGLIN, 8.0F), Integer.valueOf(1)), Pair.of(StrollTask.create(0.6F, 2, 1), Integer.valueOf(1)), Pair.of(new WaitTask(10, 20), Integer.valueOf(1))))), MemoryModuleType.CELEBRATE_LOCATION);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addAdmireItemActivities(Brain<PiglinEntity> brain) {
/* 211 */     brain.setTaskList(Activity.ADMIRE_ITEM, 10, ImmutableList.of(
/* 212 */           WalkTowardsNearestVisibleWantedItemTask.create(PiglinBrain::doesNotHaveGoldInOffHand, 1.0F, true, 9), 
/* 213 */           WantNewItemTask.create(9), 
/* 214 */           AdmireItemTimeLimitTask.create(200, 200)), MemoryModuleType.ADMIRING_ITEM);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addAvoidActivities(Brain<PiglinEntity> brain) {
/* 224 */     brain.setTaskList(Activity.AVOID, 10, ImmutableList.of(
/* 225 */           GoToRememberedPositionTask.createEntityBased(MemoryModuleType.AVOID_TARGET, 1.0F, 12, true), 
/* 226 */           makeRandomFollowTask(), 
/* 227 */           makeRandomWanderTask(), 
/* 228 */           ForgetTask.create(PiglinBrain::shouldRunAwayFromHoglins, MemoryModuleType.AVOID_TARGET)), MemoryModuleType.AVOID_TARGET);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addRideActivities(Brain<PiglinEntity> brain) {
/* 238 */     brain.setTaskList(Activity.RIDE, 10, ImmutableList.of(
/* 239 */           StartRidingTask.create(0.8F), 
/* 240 */           LookAtMobTask.create(PiglinBrain::isGoldHoldingPlayer, 8.0F), 
/* 241 */           TaskTriggerer.runIf(
/* 242 */             (TaskRunnable)TaskTriggerer.predicate(Entity::hasVehicle), 
/* 243 */             (TaskRunnable)Tasks.pickRandomly(
/* 244 */               (List)ImmutableList.builder()
/* 245 */               .addAll((Iterable)makeFollowTasks())
/* 246 */               .add(Pair.of(TaskTriggerer.predicate(piglin -> true), Integer.valueOf(1)))
/* 247 */               .build())), 
/*     */ 
/*     */           
/* 250 */           RidingTask.create(8, PiglinBrain::canRide)), MemoryModuleType.RIDE_TARGET);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static ImmutableList<Pair<SingleTickTask<LivingEntity>, Integer>> makeFollowTasks() {
/* 257 */     return ImmutableList.of(
/* 258 */         Pair.of(LookAtMobTask.create(EntityType.PLAYER, 8.0F), Integer.valueOf(1)), Pair.of(LookAtMobTask.create(EntityType.PIGLIN, 8.0F), Integer.valueOf(1)), Pair.of(LookAtMobTask.create(8.0F), Integer.valueOf(1)));
/*     */   }
/*     */ 
/*     */   
/*     */   private static RandomTask<LivingEntity> makeRandomFollowTask() {
/* 263 */     return new RandomTask(
/* 264 */         (List)ImmutableList.builder().addAll((Iterable)makeFollowTasks()).add(Pair.of(new WaitTask(30, 60), Integer.valueOf(1))).build());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static RandomTask<PiglinEntity> makeRandomWanderTask() {
/* 270 */     return new RandomTask((List)ImmutableList.of(
/* 271 */           Pair.of(StrollTask.create(0.6F), Integer.valueOf(2)), 
/* 272 */           Pair.of(FindEntityTask.create(EntityType.PIGLIN, 8, MemoryModuleType.INTERACTION_TARGET, 0.6F, 2), Integer.valueOf(2)), 
/* 273 */           Pair.of(TaskTriggerer.runIf(PiglinBrain::canWander, GoToLookTargetTask.create(0.6F, 3)), Integer.valueOf(2)), 
/* 274 */           Pair.of(new WaitTask(30, 60), Integer.valueOf(1))));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static Task<PathAwareEntity> makeGoToSoulFireTask() {
/* 280 */     return GoToRememberedPositionTask.createPosBased(MemoryModuleType.NEAREST_REPELLENT, 1.0F, 8, false);
/*     */   }
/*     */   
/*     */   private static Task<PiglinEntity> goToNemesisTask() {
/* 284 */     return MemoryTransferTask.create(PiglinEntity::isBaby, MemoryModuleType.NEAREST_VISIBLE_NEMESIS, MemoryModuleType.AVOID_TARGET, GO_TO_NEMESIS_MEMORY_DURATION);
/*     */   }
/*     */ 
/*     */   
/*     */   private static Task<PiglinEntity> makeFleeFromZombifiedPiglinTask() {
/* 289 */     return MemoryTransferTask.create(PiglinBrain::getNearestZombifiedPiglin, MemoryModuleType.NEAREST_VISIBLE_ZOMBIFIED, MemoryModuleType.AVOID_TARGET, GO_TO_ZOMBIFIED_MEMORY_DURATION);
/*     */   }
/*     */ 
/*     */   
/*     */   protected static void tickActivities(PiglinEntity piglin) {
/* 294 */     Brain<PiglinEntity> brain = piglin.getBrain();
/* 295 */     Activity activity = brain.getFirstPossibleNonCoreActivity().orElse(null);
/* 296 */     brain.resetPossibleActivities((List)ImmutableList.of(Activity.ADMIRE_ITEM, Activity.FIGHT, Activity.AVOID, Activity.CELEBRATE, Activity.RIDE, Activity.IDLE));
/* 297 */     Activity activity2 = brain.getFirstPossibleNonCoreActivity().orElse(null);
/* 298 */     if (activity != activity2) {
/* 299 */       Objects.requireNonNull(piglin); getCurrentActivitySound(piglin).ifPresent(piglin::playSound);
/*     */     } 
/*     */     
/* 302 */     piglin.setAttacking(brain.hasMemoryModule(MemoryModuleType.ATTACK_TARGET));
/* 303 */     if (!brain.hasMemoryModule(MemoryModuleType.RIDE_TARGET) && canRideHoglin(piglin)) {
/* 304 */       piglin.stopRiding();
/*     */     }
/*     */     
/* 307 */     if (!brain.hasMemoryModule(MemoryModuleType.CELEBRATE_LOCATION)) {
/* 308 */       brain.forget(MemoryModuleType.DANCING);
/*     */     }
/*     */     
/* 311 */     piglin.setDancing(brain.hasMemoryModule(MemoryModuleType.DANCING));
/*     */   }
/*     */   
/*     */   private static boolean canRideHoglin(PiglinEntity piglin) {
/* 315 */     if (!piglin.isBaby()) {
/* 316 */       return false;
/*     */     }
/* 318 */     Entity entity = piglin.getVehicle();
/* 319 */     return ((entity instanceof PiglinEntity && ((PiglinEntity)entity).isBaby()) || (entity instanceof HoglinEntity && ((HoglinEntity)entity).isBaby()));
/*     */   }
/*     */   
/*     */   protected static void loot(ServerWorld world, PiglinEntity piglin, ItemEntity itemEntity) {
/*     */     ItemStack itemStack;
/* 324 */     stopWalking(piglin);
/*     */     
/* 326 */     if (itemEntity.getStack().isOf(Items.GOLD_NUGGET)) {
/* 327 */       piglin.sendPickup((Entity)itemEntity, itemEntity.getStack().getCount());
/* 328 */       itemStack = itemEntity.getStack();
/* 329 */       itemEntity.discard();
/*     */     } else {
/* 331 */       piglin.sendPickup((Entity)itemEntity, 1);
/* 332 */       itemStack = getItemFromStack(itemEntity);
/*     */     } 
/*     */     
/* 335 */     if (isGoldenItem(itemStack)) {
/* 336 */       piglin.getBrain().forget(MemoryModuleType.TIME_TRYING_TO_REACH_ADMIRE_ITEM);
/* 337 */       swapItemWithOffHand(world, piglin, itemStack);
/* 338 */       setAdmiringItem(piglin); return;
/* 339 */     }  if (isFood(itemStack) && !hasAteRecently(piglin)) {
/* 340 */       setEatenRecently(piglin); return;
/*     */     } 
/* 342 */     boolean bl = !piglin.tryEquip(world, itemStack).equals(ItemStack.EMPTY);
/* 343 */     if (bl)
/* 344 */       return;  barterItem(piglin, itemStack);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void swapItemWithOffHand(ServerWorld world, PiglinEntity piglin, ItemStack stack) {
/* 350 */     if (hasItemInOffHand(piglin)) {
/* 351 */       piglin.dropStack(world, piglin.getStackInHand(Hand.OFF_HAND));
/*     */     }
/*     */     
/* 354 */     piglin.equipToOffHand(stack);
/*     */   }
/*     */   
/*     */   private static ItemStack getItemFromStack(ItemEntity stack) {
/* 358 */     ItemStack itemStack = stack.getStack();
/* 359 */     ItemStack itemStack2 = itemStack.split(1);
/* 360 */     if (itemStack.isEmpty()) {
/* 361 */       stack.discard();
/*     */     } else {
/* 363 */       stack.setStack(itemStack);
/*     */     } 
/*     */     
/* 366 */     return itemStack2;
/*     */   }
/*     */   
/*     */   protected static void consumeOffHandItem(ServerWorld world, PiglinEntity piglin, boolean barter) {
/* 370 */     ItemStack itemStack = piglin.getStackInHand(Hand.OFF_HAND);
/* 371 */     piglin.setStackInHand(Hand.OFF_HAND, ItemStack.EMPTY);
/* 372 */     if (piglin.isAdult()) {
/* 373 */       boolean bl = acceptsForBarter(itemStack);
/* 374 */       if (barter && bl) {
/* 375 */         doBarter(piglin, getBarteredItem(piglin));
/* 376 */       } else if (!bl) {
/* 377 */         boolean bl2 = !piglin.tryEquip(world, itemStack).isEmpty();
/* 378 */         if (!bl2) {
/* 379 */           barterItem(piglin, itemStack);
/*     */         }
/*     */       } 
/*     */     } else {
/* 383 */       boolean bl = !piglin.tryEquip(world, itemStack).isEmpty();
/* 384 */       if (!bl) {
/* 385 */         ItemStack itemStack2 = piglin.getMainHandStack();
/* 386 */         if (isGoldenItem(itemStack2)) {
/* 387 */           barterItem(piglin, itemStack2);
/*     */         } else {
/* 389 */           doBarter(piglin, Collections.singletonList(itemStack2));
/*     */         } 
/*     */         
/* 392 */         piglin.equipToMainHand(itemStack);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   protected static void pickupItemWithOffHand(ServerWorld world, PiglinEntity piglin) {
/* 398 */     if (isAdmiringItem(piglin) && !piglin.getOffHandStack().isEmpty()) {
/* 399 */       piglin.dropStack(world, piglin.getOffHandStack());
/* 400 */       piglin.setStackInHand(Hand.OFF_HAND, ItemStack.EMPTY);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void barterItem(PiglinEntity piglin, ItemStack stack) {
/* 405 */     ItemStack itemStack = piglin.addItem(stack);
/* 406 */     dropBarteredItem(piglin, Collections.singletonList(itemStack));
/*     */   }
/*     */   
/*     */   private static void doBarter(PiglinEntity piglin, List<ItemStack> items) {
/* 410 */     Optional<PlayerEntity> optional = piglin.getBrain().getOptionalRegisteredMemory(MemoryModuleType.NEAREST_VISIBLE_PLAYER);
/* 411 */     if (optional.isPresent()) {
/* 412 */       dropBarteredItem(piglin, optional.get(), items);
/*     */     } else {
/* 414 */       dropBarteredItem(piglin, items);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void dropBarteredItem(PiglinEntity piglin, List<ItemStack> items) {
/* 419 */     drop(piglin, items, findGround(piglin));
/*     */   }
/*     */   
/*     */   private static void dropBarteredItem(PiglinEntity piglin, PlayerEntity player, List<ItemStack> items) {
/* 423 */     drop(piglin, items, player.getPos());
/*     */   }
/*     */   
/*     */   private static void drop(PiglinEntity piglin, List<ItemStack> items, Vec3d pos) {
/* 427 */     if (!items.isEmpty()) {
/* 428 */       piglin.swingHand(Hand.OFF_HAND);
/*     */       
/* 430 */       for (ItemStack itemStack : items) {
/* 431 */         TargetUtil.give(piglin, itemStack, pos.add(0.0D, 1.0D, 0.0D));
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private static List<ItemStack> getBarteredItem(PiglinEntity piglin) {
/* 437 */     LootTable lootTable = piglin.getWorld().getServer().getReloadableRegistries().getLootTable(LootTables.PIGLIN_BARTERING_GAMEPLAY);
/* 438 */     return (List<ItemStack>)lootTable.generateLoot((new LootWorldContext.Builder((ServerWorld)piglin.getWorld()))
/* 439 */         .add(LootContextParameters.THIS_ENTITY, piglin).build(LootContextTypes.BARTER));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean isHuntingTarget(LivingEntity piglin, LivingEntity target) {
/* 445 */     return (target.getType() != EntityType.HOGLIN) ? false : ((Random.create(piglin.getWorld().getTime()).nextFloat() < 0.1F));
/*     */   }
/*     */   
/*     */   protected static boolean canGather(PiglinEntity piglin, ItemStack stack) {
/* 449 */     if (piglin.isBaby() && stack.isIn(ItemTags.IGNORED_BY_PIGLIN_BABIES))
/* 450 */       return false; 
/* 451 */     if (stack.isIn(ItemTags.PIGLIN_REPELLENTS))
/* 452 */       return false; 
/* 453 */     if (hasBeenHitByPlayer(piglin) && piglin.getBrain().hasMemoryModule(MemoryModuleType.ATTACK_TARGET))
/* 454 */       return false; 
/* 455 */     if (acceptsForBarter(stack)) {
/* 456 */       return doesNotHaveGoldInOffHand(piglin);
/*     */     }
/* 458 */     boolean bl = piglin.canInsertIntoInventory(stack);
/* 459 */     if (stack.isOf(Items.GOLD_NUGGET))
/* 460 */       return bl; 
/* 461 */     if (isFood(stack)) {
/* 462 */       return (!hasAteRecently(piglin) && bl);
/*     */     }
/* 464 */     return isGoldenItem(stack) ? ((doesNotHaveGoldInOffHand(piglin) && bl)) : piglin.canEquipStack(stack);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected static boolean isGoldenItem(ItemStack stack) {
/* 470 */     return stack.isIn(ItemTags.PIGLIN_LOVED);
/*     */   }
/*     */   
/*     */   private static boolean canRide(PiglinEntity piglin, Entity ridden) {
/* 474 */     if (ridden instanceof MobEntity) { MobEntity mobEntity = (MobEntity)ridden;
/*     */       
/* 476 */       return (!mobEntity.isBaby() || 
/* 477 */         !mobEntity.isAlive() || 
/* 478 */         hasBeenHurt(piglin) || 
/* 479 */         hasBeenHurt(mobEntity) || (mobEntity instanceof PiglinEntity && mobEntity
/* 480 */         .getVehicle() == null)); }
/*     */     
/*     */     return false;
/*     */   } private static boolean isPreferredAttackTarget(ServerWorld world, PiglinEntity piglin, LivingEntity target) {
/* 484 */     return getPreferredTarget(world, piglin).filter(preferredTarget -> (preferredTarget == livingEntity)).isPresent();
/*     */   }
/*     */   
/*     */   private static boolean getNearestZombifiedPiglin(PiglinEntity piglin) {
/* 488 */     Brain<PiglinEntity> brain = piglin.getBrain();
/* 489 */     if (brain.hasMemoryModule(MemoryModuleType.NEAREST_VISIBLE_ZOMBIFIED)) {
/* 490 */       LivingEntity livingEntity = brain.getOptionalRegisteredMemory(MemoryModuleType.NEAREST_VISIBLE_ZOMBIFIED).get();
/* 491 */       return piglin.isInRange((Entity)livingEntity, 6.0D);
/*     */     } 
/* 493 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private static Optional<? extends LivingEntity> getPreferredTarget(ServerWorld world, PiglinEntity piglin) {
/* 498 */     Brain<PiglinEntity> brain = piglin.getBrain();
/* 499 */     if (getNearestZombifiedPiglin(piglin)) {
/* 500 */       return Optional.empty();
/*     */     }
/* 502 */     Optional<LivingEntity> optional = TargetUtil.getEntity(piglin, MemoryModuleType.ANGRY_AT);
/* 503 */     if (optional.isPresent() && Sensor.testAttackableTargetPredicateIgnoreVisibility(world, piglin, optional.get())) {
/* 504 */       return optional;
/*     */     }
/* 506 */     if (brain.hasMemoryModule(MemoryModuleType.UNIVERSAL_ANGER)) {
/* 507 */       Optional<PlayerEntity> optional1 = brain.getOptionalRegisteredMemory(MemoryModuleType.NEAREST_VISIBLE_TARGETABLE_PLAYER);
/* 508 */       if (optional1.isPresent()) {
/* 509 */         return (Optional)optional1;
/*     */       }
/*     */     } 
/*     */     
/* 513 */     Optional<MobEntity> optional2 = brain.getOptionalRegisteredMemory(MemoryModuleType.NEAREST_VISIBLE_NEMESIS);
/* 514 */     if (optional2.isPresent()) {
/* 515 */       return (Optional)optional2;
/*     */     }
/* 517 */     Optional<PlayerEntity> optional3 = brain.getOptionalRegisteredMemory(MemoryModuleType.NEAREST_TARGETABLE_PLAYER_NOT_WEARING_GOLD);
/* 518 */     return (Optional<? extends LivingEntity>)((optional3.isPresent() && Sensor.testAttackableTargetPredicate(world, piglin, (LivingEntity)optional3.get())) ? optional3 : Optional.empty());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void onGuardedBlockInteracted(ServerWorld world, PlayerEntity player, boolean blockOpen) {
/* 525 */     List<PiglinEntity> list = player.getWorld().getNonSpectatingEntities(PiglinEntity.class, player.getBoundingBox().expand(16.0D));
/* 526 */     list.stream().filter(PiglinBrain::hasIdleActivity).filter(piglin -> (!bl || TargetUtil.isVisibleInMemory(piglin, (LivingEntity)playerEntity))).forEach(nearbyPiglin -> {
/*     */           if (serverWorld.getGameRules().getBoolean(GameRules.UNIVERSAL_ANGER)) {
/*     */             becomeAngryWithPlayer(serverWorld, nearbyPiglin, (LivingEntity)playerEntity);
/*     */           } else {
/*     */             becomeAngryWith(serverWorld, nearbyPiglin, (LivingEntity)playerEntity);
/*     */           } 
/*     */         });
/*     */   }
/*     */   
/*     */   public static ActionResult playerInteract(ServerWorld world, PiglinEntity piglin, PlayerEntity player, Hand hand) {
/* 536 */     ItemStack itemStack = player.getStackInHand(hand);
/* 537 */     if (isWillingToTrade(piglin, itemStack)) {
/* 538 */       ItemStack itemStack2 = itemStack.splitUnlessCreative(1, (LivingEntity)player);
/* 539 */       swapItemWithOffHand(world, piglin, itemStack2);
/* 540 */       setAdmiringItem(piglin);
/* 541 */       stopWalking(piglin);
/* 542 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/* 544 */     return (ActionResult)ActionResult.PASS;
/*     */   }
/*     */ 
/*     */   
/*     */   protected static boolean isWillingToTrade(PiglinEntity piglin, ItemStack nearbyItems) {
/* 549 */     return (!hasBeenHitByPlayer(piglin) && !isAdmiringItem(piglin) && piglin.isAdult() && acceptsForBarter(nearbyItems));
/*     */   }
/*     */   
/*     */   protected static void onAttacked(ServerWorld world, PiglinEntity piglin, LivingEntity attacker) {
/* 553 */     if (attacker instanceof PiglinEntity)
/* 554 */       return;  if (hasItemInOffHand(piglin)) {
/* 555 */       consumeOffHandItem(world, piglin, false);
/*     */     }
/*     */     
/* 558 */     Brain<PiglinEntity> brain = piglin.getBrain();
/* 559 */     brain.forget(MemoryModuleType.CELEBRATE_LOCATION);
/* 560 */     brain.forget(MemoryModuleType.DANCING);
/* 561 */     brain.forget(MemoryModuleType.ADMIRING_ITEM);
/* 562 */     if (attacker instanceof PlayerEntity) {
/* 563 */       brain.remember(MemoryModuleType.ADMIRING_DISABLED, Boolean.valueOf(true), 400L);
/*     */     }
/*     */     
/* 566 */     getAvoiding(piglin).ifPresent(avoiding -> {
/*     */           if (avoiding.getType() != livingEntity.getType()) {
/*     */             brain.forget(MemoryModuleType.AVOID_TARGET);
/*     */           }
/*     */         });
/* 571 */     if (piglin.isBaby()) {
/* 572 */       brain.remember(MemoryModuleType.AVOID_TARGET, attacker, 100L);
/* 573 */       if (Sensor.testAttackableTargetPredicateIgnoreVisibility(world, piglin, attacker))
/* 574 */         angerAtCloserTargets(world, piglin, attacker);  return;
/*     */     } 
/* 576 */     if (attacker.getType() == EntityType.HOGLIN && hasOutnumberedHoglins(piglin)) {
/* 577 */       runAwayFrom(piglin, attacker);
/* 578 */       groupRunAwayFrom(piglin, attacker); return;
/*     */     } 
/* 580 */     tryRevenge(world, piglin, attacker);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected static void tryRevenge(ServerWorld world, AbstractPiglinEntity piglin, LivingEntity target) {
/* 586 */     if (piglin.getBrain().hasActivity(Activity.AVOID))
/* 587 */       return;  if (!Sensor.testAttackableTargetPredicateIgnoreVisibility(world, piglin, target))
/* 588 */       return;  if (TargetUtil.isNewTargetTooFar(piglin, target, 4.0D))
/* 589 */       return;  if (target.getType() == EntityType.PLAYER && world.getGameRules().getBoolean(GameRules.UNIVERSAL_ANGER)) {
/* 590 */       becomeAngryWithPlayer(world, piglin, target);
/* 591 */       angerNearbyPiglins(world, piglin);
/*     */     } else {
/* 593 */       becomeAngryWith(world, piglin, target);
/* 594 */       angerAtCloserTargets(world, piglin, target);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<SoundEvent> getCurrentActivitySound(PiglinEntity piglin) {
/* 602 */     return piglin.getBrain().getFirstPossibleNonCoreActivity().map(activity -> getSound(piglinEntity, activity));
/*     */   }
/*     */   
/*     */   private static SoundEvent getSound(PiglinEntity piglin, Activity activity) {
/* 606 */     if (activity == Activity.FIGHT)
/* 607 */       return SoundEvents.ENTITY_PIGLIN_ANGRY; 
/* 608 */     if (piglin.shouldZombify())
/* 609 */       return SoundEvents.ENTITY_PIGLIN_RETREAT; 
/* 610 */     if (activity == Activity.AVOID && hasTargetToAvoid(piglin))
/* 611 */       return SoundEvents.ENTITY_PIGLIN_RETREAT; 
/* 612 */     if (activity == Activity.ADMIRE_ITEM)
/* 613 */       return SoundEvents.ENTITY_PIGLIN_ADMIRING_ITEM; 
/* 614 */     if (activity == Activity.CELEBRATE)
/* 615 */       return SoundEvents.ENTITY_PIGLIN_CELEBRATE; 
/* 616 */     if (hasPlayerHoldingWantedItemNearby(piglin)) {
/* 617 */       return SoundEvents.ENTITY_PIGLIN_JEALOUS;
/*     */     }
/* 619 */     return hasSoulFireNearby(piglin) ? SoundEvents.ENTITY_PIGLIN_RETREAT : SoundEvents.ENTITY_PIGLIN_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean hasTargetToAvoid(PiglinEntity piglin) {
/* 624 */     Brain<PiglinEntity> brain = piglin.getBrain();
/* 625 */     if (!brain.hasMemoryModule(MemoryModuleType.AVOID_TARGET))
/* 626 */       return false; 
/* 627 */     return ((LivingEntity)brain.getOptionalRegisteredMemory(MemoryModuleType.AVOID_TARGET).get()).isInRange((Entity)piglin, 12.0D);
/*     */   }
/*     */   
/*     */   protected static List<AbstractPiglinEntity> getNearbyVisiblePiglins(PiglinEntity piglin) {
/* 631 */     return (List<AbstractPiglinEntity>)piglin.getBrain().getOptionalRegisteredMemory(MemoryModuleType.NEAREST_VISIBLE_ADULT_PIGLINS).orElse(ImmutableList.of());
/*     */   }
/*     */   
/*     */   private static List<AbstractPiglinEntity> getNearbyPiglins(AbstractPiglinEntity piglin) {
/* 635 */     return (List<AbstractPiglinEntity>)piglin.getBrain().getOptionalRegisteredMemory(MemoryModuleType.NEARBY_ADULT_PIGLINS).orElse(ImmutableList.of());
/*     */   }
/*     */   
/*     */   public static boolean isWearingPiglinSafeArmor(LivingEntity entity) {
/* 639 */     for (EquipmentSlot equipmentSlot : AttributeModifierSlot.ARMOR) {
/* 640 */       if (entity.getEquippedStack(equipmentSlot).isIn(ItemTags.PIGLIN_SAFE_ARMOR)) {
/* 641 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 645 */     return false;
/*     */   }
/*     */   
/*     */   private static void stopWalking(PiglinEntity piglin) {
/* 649 */     piglin.getBrain().forget(MemoryModuleType.WALK_TARGET);
/* 650 */     piglin.getNavigation().stop();
/*     */   }
/*     */   
/*     */   private static Task<LivingEntity> makeRememberRideableHoglinTask() {
/* 654 */     LookAtMobWithIntervalTask.Interval interval = new LookAtMobWithIntervalTask.Interval(MEMORY_TRANSFER_TASK_DURATION);
/*     */     
/* 656 */     return MemoryTransferTask.create(entity -> (entity.isBaby() && interval.shouldRun((entity.getWorld()).random)), MemoryModuleType.NEAREST_VISIBLE_BABY_HOGLIN, MemoryModuleType.RIDE_TARGET, RIDE_TARGET_MEMORY_DURATION);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected static void angerAtCloserTargets(ServerWorld world, AbstractPiglinEntity piglin, LivingEntity target) {
/* 664 */     getNearbyPiglins(piglin).forEach(nearbyPiglin -> {
/*     */           if (livingEntity.getType() == EntityType.HOGLIN && (!nearbyPiglin.canHunt() || !((HoglinEntity)livingEntity).canBeHunted()))
/*     */             return; 
/*     */           angerAtIfCloser(serverWorld, nearbyPiglin, livingEntity);
/*     */         });
/*     */   }
/*     */   
/*     */   protected static void angerNearbyPiglins(ServerWorld world, AbstractPiglinEntity piglin) {
/* 672 */     getNearbyPiglins(piglin).forEach(nearbyPiglin -> getNearestDetectedPlayer(nearbyPiglin).ifPresent(()));
/*     */   }
/*     */   
/*     */   protected static void becomeAngryWith(ServerWorld world, AbstractPiglinEntity piglin, LivingEntity target) {
/* 676 */     if (!Sensor.testAttackableTargetPredicateIgnoreVisibility(world, piglin, target))
/* 677 */       return;  piglin.getBrain().forget(MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE);
/* 678 */     piglin.getBrain().remember(MemoryModuleType.ANGRY_AT, target.getUuid(), 600L);
/* 679 */     if (target.getType() == EntityType.HOGLIN && piglin.canHunt()) {
/* 680 */       rememberHunting(piglin);
/*     */     }
/*     */     
/* 683 */     if (target.getType() == EntityType.PLAYER && world.getGameRules().getBoolean(GameRules.UNIVERSAL_ANGER)) {
/* 684 */       piglin.getBrain().remember(MemoryModuleType.UNIVERSAL_ANGER, Boolean.valueOf(true), 600L);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private static void becomeAngryWithPlayer(ServerWorld world, AbstractPiglinEntity piglin, LivingEntity target) {
/* 690 */     Optional<PlayerEntity> optional = getNearestDetectedPlayer(piglin);
/* 691 */     if (optional.isPresent()) {
/* 692 */       becomeAngryWith(world, piglin, (LivingEntity)optional.get());
/*     */     } else {
/* 694 */       becomeAngryWith(world, piglin, target);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void angerAtIfCloser(ServerWorld world, AbstractPiglinEntity piglin, LivingEntity target) {
/* 699 */     Optional<LivingEntity> optional = getAngryAt(piglin);
/* 700 */     LivingEntity livingEntity = TargetUtil.getCloserEntity(piglin, optional, target);
/* 701 */     if (optional.isPresent() && optional.get() == livingEntity)
/* 702 */       return;  becomeAngryWith(world, piglin, livingEntity);
/*     */   }
/*     */ 
/*     */   
/*     */   private static Optional<LivingEntity> getAngryAt(AbstractPiglinEntity piglin) {
/* 707 */     return TargetUtil.getEntity(piglin, MemoryModuleType.ANGRY_AT);
/*     */   }
/*     */   
/*     */   public static Optional<LivingEntity> getAvoiding(PiglinEntity piglin) {
/* 711 */     if (piglin.getBrain().hasMemoryModule(MemoryModuleType.AVOID_TARGET))
/* 712 */       return piglin.getBrain().getOptionalRegisteredMemory(MemoryModuleType.AVOID_TARGET); 
/* 713 */     return Optional.empty();
/*     */   }
/*     */   
/*     */   public static Optional<PlayerEntity> getNearestDetectedPlayer(AbstractPiglinEntity piglin) {
/* 717 */     if (piglin.getBrain().hasMemoryModule(MemoryModuleType.NEAREST_VISIBLE_TARGETABLE_PLAYER))
/* 718 */       return piglin.getBrain().getOptionalRegisteredMemory(MemoryModuleType.NEAREST_VISIBLE_TARGETABLE_PLAYER); 
/* 719 */     return Optional.empty();
/*     */   }
/*     */   
/*     */   private static void groupRunAwayFrom(PiglinEntity piglin, LivingEntity target) {
/* 723 */     getNearbyVisiblePiglins(piglin).stream()
/*     */       
/* 725 */       .filter(nearbyVisiblePiglin -> nearbyVisiblePiglin instanceof PiglinEntity)
/* 726 */       .forEach(piglinx -> runAwayFromClosestTarget((PiglinEntity)piglinx, livingEntity));
/*     */   }
/*     */   
/*     */   private static void runAwayFromClosestTarget(PiglinEntity piglin, LivingEntity target) {
/* 730 */     Brain<PiglinEntity> brain = piglin.getBrain();
/* 731 */     LivingEntity livingEntity = target; livingEntity = TargetUtil.getCloserEntity(piglin, brain.getOptionalRegisteredMemory(MemoryModuleType.AVOID_TARGET), livingEntity);
/* 732 */     livingEntity = TargetUtil.getCloserEntity(piglin, brain.getOptionalRegisteredMemory(MemoryModuleType.ATTACK_TARGET), livingEntity);
/* 733 */     runAwayFrom(piglin, livingEntity);
/*     */   }
/*     */   
/*     */   private static boolean shouldRunAwayFromHoglins(PiglinEntity piglin) {
/* 737 */     Brain<PiglinEntity> brain = piglin.getBrain();
/* 738 */     if (!brain.hasMemoryModule(MemoryModuleType.AVOID_TARGET)) {
/* 739 */       return true;
/*     */     }
/* 741 */     LivingEntity livingEntity = brain.getOptionalRegisteredMemory(MemoryModuleType.AVOID_TARGET).get();
/* 742 */     EntityType<?> entityType = livingEntity.getType();
/* 743 */     if (entityType == EntityType.HOGLIN) {
/* 744 */       return hasNoAdvantageAgainstHoglins(piglin);
/*     */     }
/* 746 */     return isZombified(entityType) ? (!brain.hasMemoryModuleWithValue(MemoryModuleType.NEAREST_VISIBLE_ZOMBIFIED, livingEntity)) : false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean hasNoAdvantageAgainstHoglins(PiglinEntity piglin) {
/* 752 */     return !hasOutnumberedHoglins(piglin);
/*     */   }
/*     */   
/*     */   private static boolean hasOutnumberedHoglins(PiglinEntity piglins) {
/* 756 */     int i = ((Integer)piglins.getBrain().getOptionalRegisteredMemory(MemoryModuleType.VISIBLE_ADULT_PIGLIN_COUNT).orElse(Integer.valueOf(0))).intValue() + 1;
/* 757 */     int j = ((Integer)piglins.getBrain().getOptionalRegisteredMemory(MemoryModuleType.VISIBLE_ADULT_HOGLIN_COUNT).orElse(Integer.valueOf(0))).intValue();
/* 758 */     return (j > i);
/*     */   }
/*     */   
/*     */   private static void runAwayFrom(PiglinEntity piglin, LivingEntity target) {
/* 762 */     piglin.getBrain().forget(MemoryModuleType.ANGRY_AT);
/* 763 */     piglin.getBrain().forget(MemoryModuleType.ATTACK_TARGET);
/* 764 */     piglin.getBrain().forget(MemoryModuleType.WALK_TARGET);
/* 765 */     piglin.getBrain().remember(MemoryModuleType.AVOID_TARGET, target, AVOID_MEMORY_DURATION.get((piglin.getWorld()).random));
/* 766 */     rememberHunting(piglin);
/*     */   }
/*     */   
/*     */   protected static void rememberHunting(AbstractPiglinEntity piglin) {
/* 770 */     piglin.getBrain().remember(MemoryModuleType.HUNTED_RECENTLY, Boolean.valueOf(true), HUNT_MEMORY_DURATION.get((piglin.getWorld()).random));
/*     */   }
/*     */   
/*     */   private static void setEatenRecently(PiglinEntity piglin) {
/* 774 */     piglin.getBrain().remember(MemoryModuleType.ATE_RECENTLY, Boolean.valueOf(true), 200L);
/*     */   }
/*     */   
/*     */   private static Vec3d findGround(PiglinEntity piglin) {
/* 778 */     Vec3d vec3d = FuzzyTargeting.find(piglin, 4, 2);
/* 779 */     return (vec3d == null) ? piglin.getPos() : vec3d;
/*     */   }
/*     */   
/*     */   private static boolean hasAteRecently(PiglinEntity piglin) {
/* 783 */     return piglin.getBrain().hasMemoryModule(MemoryModuleType.ATE_RECENTLY);
/*     */   }
/*     */   
/*     */   protected static boolean hasIdleActivity(AbstractPiglinEntity piglin) {
/* 787 */     return piglin.getBrain().hasActivity(Activity.IDLE);
/*     */   }
/*     */   
/*     */   private static boolean isHoldingCrossbow(LivingEntity piglin) {
/* 791 */     return piglin.isHolding(Items.CROSSBOW);
/*     */   }
/*     */   
/*     */   private static void setAdmiringItem(LivingEntity entity) {
/* 795 */     entity.getBrain().remember(MemoryModuleType.ADMIRING_ITEM, Boolean.valueOf(true), 119L);
/*     */   }
/*     */   
/*     */   private static boolean isAdmiringItem(PiglinEntity entity) {
/* 799 */     return entity.getBrain().hasMemoryModule(MemoryModuleType.ADMIRING_ITEM);
/*     */   }
/*     */   
/*     */   private static boolean acceptsForBarter(ItemStack stack) {
/* 803 */     return stack.isOf(BARTERING_ITEM);
/*     */   }
/*     */   
/*     */   private static boolean isFood(ItemStack stack) {
/* 807 */     return stack.isIn(ItemTags.PIGLIN_FOOD);
/*     */   }
/*     */   
/*     */   private static boolean hasSoulFireNearby(PiglinEntity piglin) {
/* 811 */     return piglin.getBrain().hasMemoryModule(MemoryModuleType.NEAREST_REPELLENT);
/*     */   }
/*     */   
/*     */   private static boolean hasPlayerHoldingWantedItemNearby(LivingEntity entity) {
/* 815 */     return entity.getBrain().hasMemoryModule(MemoryModuleType.NEAREST_PLAYER_HOLDING_WANTED_ITEM);
/*     */   }
/*     */   
/*     */   private static boolean canWander(LivingEntity piglin) {
/* 819 */     return !hasPlayerHoldingWantedItemNearby(piglin);
/*     */   }
/*     */   
/*     */   public static boolean isGoldHoldingPlayer(LivingEntity target) {
/* 823 */     return (target.getType() == EntityType.PLAYER && target.isHolding(PiglinBrain::isGoldenItem));
/*     */   }
/*     */   
/*     */   private static boolean hasBeenHitByPlayer(PiglinEntity piglin) {
/* 827 */     return piglin.getBrain().hasMemoryModule(MemoryModuleType.ADMIRING_DISABLED);
/*     */   }
/*     */   
/*     */   private static boolean hasBeenHurt(LivingEntity piglin) {
/* 831 */     return piglin.getBrain().hasMemoryModule(MemoryModuleType.HURT_BY);
/*     */   }
/*     */   
/*     */   private static boolean hasItemInOffHand(PiglinEntity piglin) {
/* 835 */     return !piglin.getOffHandStack().isEmpty();
/*     */   }
/*     */   
/*     */   private static boolean doesNotHaveGoldInOffHand(PiglinEntity piglin) {
/* 839 */     return (piglin.getOffHandStack().isEmpty() || !isGoldenItem(piglin.getOffHandStack()));
/*     */   }
/*     */   
/*     */   public static boolean isZombified(EntityType<?> entityType) {
/* 843 */     return (entityType == EntityType.ZOMBIFIED_PIGLIN || entityType == EntityType.ZOGLIN);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\PiglinBrain.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */