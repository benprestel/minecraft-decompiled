/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.Activity;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.sensor.Sensor;
/*     */ import net.minecraft.entity.ai.brain.task.BreedTask;
/*     */ import net.minecraft.entity.ai.brain.task.ForgetAttackTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.ForgetTask;
/*     */ import net.minecraft.entity.ai.brain.task.GoToLookTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.GoToRememberedPositionTask;
/*     */ import net.minecraft.entity.ai.brain.task.LookAtMobWithIntervalTask;
/*     */ import net.minecraft.entity.ai.brain.task.MeleeAttackTask;
/*     */ import net.minecraft.entity.ai.brain.task.MoveToTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.PacifyTask;
/*     */ import net.minecraft.entity.ai.brain.task.RandomTask;
/*     */ import net.minecraft.entity.ai.brain.task.RangedApproachTask;
/*     */ import net.minecraft.entity.ai.brain.task.StrollTask;
/*     */ import net.minecraft.entity.ai.brain.task.TargetUtil;
/*     */ import net.minecraft.entity.ai.brain.task.TaskTriggerer;
/*     */ import net.minecraft.entity.ai.brain.task.UpdateAttackTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.UpdateLookControlTask;
/*     */ import net.minecraft.entity.ai.brain.task.WaitTask;
/*     */ import net.minecraft.entity.ai.brain.task.WalkTowardsEntityTask;
/*     */ import net.minecraft.entity.passive.PassiveEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.TimeHelper;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class HoglinBrain
/*     */ {
/*     */   public static final int field_30533 = 8;
/*     */   public static final int field_30534 = 4;
/*     */   private static final UniformIntProvider AVOID_MEMORY_DURATION = TimeHelper.betweenSeconds(5, 20);
/*     */   private static final int field_30535 = 200;
/*     */   private static final int field_30536 = 8;
/*     */   private static final int field_30537 = 15;
/*     */   private static final int ADULT_MELEE_ATTACK_COOLDOWN = 40;
/*     */   
/*     */   protected static Brain<?> create(Brain<HoglinEntity> brain) {
/*  58 */     addCoreTasks(brain);
/*  59 */     addIdleTasks(brain);
/*  60 */     addFightTasks(brain);
/*  61 */     addAvoidTasks(brain);
/*  62 */     brain.setCoreActivities((Set)ImmutableSet.of(Activity.CORE));
/*  63 */     brain.setDefaultActivity(Activity.IDLE);
/*  64 */     brain.resetPossibleActivities();
/*  65 */     return brain;
/*     */   }
/*     */   private static final int BABY_MELEE_ATTACK_COOLDOWN = 15; private static final int field_30540 = 200; private static final UniformIntProvider WALK_TOWARD_CLOSEST_ADULT_RANGE = UniformIntProvider.create(5, 16); private static final float field_30541 = 1.0F; private static final float AVOID_TARGET_SPEED = 1.3F; private static final float field_30543 = 0.6F; private static final float field_30544 = 0.4F; private static final float field_30545 = 0.6F;
/*     */   private static void addCoreTasks(Brain<HoglinEntity> brain) {
/*  69 */     brain.setTaskList(Activity.CORE, 0, ImmutableList.of(new UpdateLookControlTask(45, 90), new MoveToTargetTask()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addIdleTasks(Brain<HoglinEntity> brain) {
/*  76 */     brain.setTaskList(Activity.IDLE, 10, ImmutableList.of(
/*  77 */           PacifyTask.create(MemoryModuleType.NEAREST_REPELLENT, 200), new BreedTask(EntityType.HOGLIN, 0.6F, 2), 
/*     */           
/*  79 */           GoToRememberedPositionTask.createPosBased(MemoryModuleType.NEAREST_REPELLENT, 1.0F, 8, true), 
/*  80 */           UpdateAttackTargetTask.create(HoglinBrain::getNearestVisibleTargetablePlayer), 
/*  81 */           TaskTriggerer.runIf(HoglinEntity::isAdult, GoToRememberedPositionTask.createEntityBased(MemoryModuleType.NEAREST_VISIBLE_ADULT_PIGLIN, 0.4F, 8, false)), 
/*  82 */           LookAtMobWithIntervalTask.follow(8.0F, UniformIntProvider.create(30, 60)), 
/*  83 */           WalkTowardsEntityTask.createNearestVisibleAdult(WALK_TOWARD_CLOSEST_ADULT_RANGE, 0.6F), 
/*  84 */           makeRandomWalkTask()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addFightTasks(Brain<HoglinEntity> brain) {
/*  93 */     brain.setTaskList(Activity.FIGHT, 10, ImmutableList.of(
/*  94 */           PacifyTask.create(MemoryModuleType.NEAREST_REPELLENT, 200), new BreedTask(EntityType.HOGLIN, 0.6F, 2), 
/*     */           
/*  96 */           RangedApproachTask.create(1.0F), 
/*  97 */           TaskTriggerer.runIf(HoglinEntity::isAdult, MeleeAttackTask.create(40)), 
/*  98 */           TaskTriggerer.runIf(PassiveEntity::isBaby, MeleeAttackTask.create(15)), 
/*  99 */           ForgetAttackTargetTask.create(), 
/* 100 */           ForgetTask.create(HoglinBrain::hasBreedTarget, MemoryModuleType.ATTACK_TARGET)), MemoryModuleType.ATTACK_TARGET);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addAvoidTasks(Brain<HoglinEntity> brain) {
/* 110 */     brain.setTaskList(Activity.AVOID, 10, ImmutableList.of(
/* 111 */           GoToRememberedPositionTask.createEntityBased(MemoryModuleType.AVOID_TARGET, 1.3F, 15, false), 
/* 112 */           makeRandomWalkTask(), 
/* 113 */           LookAtMobWithIntervalTask.follow(8.0F, UniformIntProvider.create(30, 60)), 
/* 114 */           ForgetTask.create(HoglinBrain::isLoneAdult, MemoryModuleType.AVOID_TARGET)), MemoryModuleType.AVOID_TARGET);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static RandomTask<HoglinEntity> makeRandomWalkTask() {
/* 122 */     return new RandomTask((List)ImmutableList.of(Pair.of(StrollTask.create(0.4F), Integer.valueOf(2)), Pair.of(GoToLookTargetTask.create(0.4F, 3), Integer.valueOf(2)), Pair.of(new WaitTask(30, 60), Integer.valueOf(1))));
/*     */   }
/*     */ 
/*     */   
/*     */   protected static void refreshActivities(HoglinEntity hoglin) {
/* 127 */     Brain<HoglinEntity> brain = hoglin.getBrain();
/* 128 */     Activity activity = brain.getFirstPossibleNonCoreActivity().orElse(null);
/* 129 */     brain.resetPossibleActivities((List)ImmutableList.of(Activity.FIGHT, Activity.AVOID, Activity.IDLE));
/* 130 */     Activity activity2 = brain.getFirstPossibleNonCoreActivity().orElse(null);
/* 131 */     if (activity != activity2) {
/* 132 */       Objects.requireNonNull(hoglin); getSoundEvent(hoglin).ifPresent(hoglin::playSound);
/*     */     } 
/*     */     
/* 135 */     hoglin.setAttacking(brain.hasMemoryModule(MemoryModuleType.ATTACK_TARGET));
/*     */   }
/*     */   
/*     */   protected static void onAttacking(HoglinEntity hoglin, LivingEntity target) {
/* 139 */     if (hoglin.isBaby())
/* 140 */       return;  if (target.getType() == EntityType.PIGLIN && hasMoreHoglinsAround(hoglin)) {
/* 141 */       avoid(hoglin, target);
/* 142 */       askAdultsToAvoid(hoglin, target); return;
/*     */     } 
/* 144 */     askAdultsForHelp(hoglin, target);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void askAdultsToAvoid(HoglinEntity hoglin, LivingEntity target) {
/* 150 */     getAdultHoglinsAround(hoglin).forEach(hoglinx -> avoidEnemy(hoglinx, livingEntity));
/*     */   }
/*     */ 
/*     */   
/*     */   private static void avoidEnemy(HoglinEntity hoglin, LivingEntity target) {
/* 155 */     LivingEntity livingEntity = target; Brain<HoglinEntity> brain = hoglin.getBrain(); livingEntity = TargetUtil.getCloserEntity((LivingEntity)hoglin, brain.getOptionalRegisteredMemory(MemoryModuleType.AVOID_TARGET), livingEntity);
/* 156 */     livingEntity = TargetUtil.getCloserEntity((LivingEntity)hoglin, brain.getOptionalRegisteredMemory(MemoryModuleType.ATTACK_TARGET), livingEntity);
/* 157 */     avoid(hoglin, livingEntity);
/*     */   }
/*     */   
/*     */   private static void avoid(HoglinEntity hoglin, LivingEntity target) {
/* 161 */     hoglin.getBrain().forget(MemoryModuleType.ATTACK_TARGET);
/* 162 */     hoglin.getBrain().forget(MemoryModuleType.WALK_TARGET);
/* 163 */     hoglin.getBrain().remember(MemoryModuleType.AVOID_TARGET, target, AVOID_MEMORY_DURATION.get((hoglin.getWorld()).random));
/*     */   }
/*     */   
/*     */   private static Optional<? extends LivingEntity> getNearestVisibleTargetablePlayer(ServerWorld world, HoglinEntity hoglin) {
/* 167 */     if (isNearPlayer(hoglin) || hasBreedTarget(hoglin))
/*     */     {
/* 169 */       return Optional.empty(); } 
/*     */     return hoglin.getBrain().getOptionalRegisteredMemory(MemoryModuleType.NEAREST_VISIBLE_TARGETABLE_PLAYER);
/*     */   }
/*     */   static boolean isWarpedFungusAround(HoglinEntity hoglin, BlockPos pos) {
/* 173 */     Optional<BlockPos> optional = hoglin.getBrain().getOptionalRegisteredMemory(MemoryModuleType.NEAREST_REPELLENT);
/* 174 */     return (optional.isPresent() && ((BlockPos)optional.get()).isWithinDistance((Vec3i)pos, 8.0D));
/*     */   }
/*     */   
/*     */   private static boolean isLoneAdult(HoglinEntity hoglin) {
/* 178 */     return (hoglin.isAdult() && !hasMoreHoglinsAround(hoglin));
/*     */   }
/*     */   
/*     */   private static boolean hasMoreHoglinsAround(HoglinEntity hoglin) {
/* 182 */     if (hoglin.isBaby()) {
/* 183 */       return false;
/*     */     }
/* 185 */     int i = ((Integer)hoglin.getBrain().getOptionalRegisteredMemory(MemoryModuleType.VISIBLE_ADULT_PIGLIN_COUNT).orElse(Integer.valueOf(0))).intValue();
/* 186 */     int j = ((Integer)hoglin.getBrain().getOptionalRegisteredMemory(MemoryModuleType.VISIBLE_ADULT_HOGLIN_COUNT).orElse(Integer.valueOf(0))).intValue() + 1;
/* 187 */     return (i > j);
/*     */   }
/*     */ 
/*     */   
/*     */   protected static void onAttacked(ServerWorld world, HoglinEntity hoglin, LivingEntity attacker) {
/* 192 */     Brain<HoglinEntity> brain = hoglin.getBrain();
/* 193 */     brain.forget(MemoryModuleType.PACIFIED);
/* 194 */     brain.forget(MemoryModuleType.BREED_TARGET);
/* 195 */     if (hoglin.isBaby()) {
/* 196 */       avoidEnemy(hoglin, attacker); return;
/*     */     } 
/* 198 */     targetEnemy(world, hoglin, attacker);
/*     */   }
/*     */ 
/*     */   
/*     */   private static void targetEnemy(ServerWorld world, HoglinEntity hoglin, LivingEntity target) {
/* 203 */     if (hoglin.getBrain().hasActivity(Activity.AVOID) && target.getType() == EntityType.PIGLIN)
/* 204 */       return;  if (target.getType() == EntityType.HOGLIN)
/* 205 */       return;  if (TargetUtil.isNewTargetTooFar((LivingEntity)hoglin, target, 4.0D))
/* 206 */       return;  if (!Sensor.testAttackableTargetPredicate(world, (LivingEntity)hoglin, target))
/* 207 */       return;  setAttackTarget(hoglin, target);
/* 208 */     askAdultsForHelp(hoglin, target);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void setAttackTarget(HoglinEntity hoglin, LivingEntity target) {
/* 216 */     Brain<HoglinEntity> brain = hoglin.getBrain();
/* 217 */     brain.forget(MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE);
/* 218 */     brain.forget(MemoryModuleType.BREED_TARGET);
/* 219 */     brain.remember(MemoryModuleType.ATTACK_TARGET, target, 200L);
/*     */   }
/*     */   
/*     */   private static void askAdultsForHelp(HoglinEntity hoglin, LivingEntity target) {
/* 223 */     getAdultHoglinsAround(hoglin).forEach(hoglinx -> setAttackTargetIfCloser(hoglinx, livingEntity));
/*     */   }
/*     */   
/*     */   private static void setAttackTargetIfCloser(HoglinEntity hoglin, LivingEntity targetCandidate) {
/* 227 */     if (isNearPlayer(hoglin))
/* 228 */       return;  Optional<LivingEntity> optional = hoglin.getBrain().getOptionalRegisteredMemory(MemoryModuleType.ATTACK_TARGET);
/* 229 */     LivingEntity livingEntity = TargetUtil.getCloserEntity((LivingEntity)hoglin, optional, targetCandidate);
/* 230 */     setAttackTarget(hoglin, livingEntity);
/*     */   }
/*     */ 
/*     */   
/*     */   public static Optional<SoundEvent> getSoundEvent(HoglinEntity hoglin) {
/* 235 */     return hoglin.getBrain().getFirstPossibleNonCoreActivity().map(activity -> getSoundEvent(hoglinEntity, activity));
/*     */   }
/*     */   
/*     */   private static SoundEvent getSoundEvent(HoglinEntity hoglin, Activity activity) {
/* 239 */     if (activity == Activity.AVOID || hoglin.canConvert())
/* 240 */       return SoundEvents.ENTITY_HOGLIN_RETREAT; 
/* 241 */     if (activity == Activity.FIGHT) {
/* 242 */       return SoundEvents.ENTITY_HOGLIN_ANGRY;
/*     */     }
/* 244 */     return hasNearestRepellent(hoglin) ? SoundEvents.ENTITY_HOGLIN_RETREAT : SoundEvents.ENTITY_HOGLIN_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   private static List<HoglinEntity> getAdultHoglinsAround(HoglinEntity hoglin) {
/* 249 */     return (List<HoglinEntity>)hoglin.getBrain().getOptionalRegisteredMemory(MemoryModuleType.NEAREST_VISIBLE_ADULT_HOGLINS).orElse(ImmutableList.of());
/*     */   }
/*     */   
/*     */   private static boolean hasNearestRepellent(HoglinEntity hoglin) {
/* 253 */     return hoglin.getBrain().hasMemoryModule(MemoryModuleType.NEAREST_REPELLENT);
/*     */   }
/*     */   
/*     */   private static boolean hasBreedTarget(HoglinEntity hoglin) {
/* 257 */     return hoglin.getBrain().hasMemoryModule(MemoryModuleType.BREED_TARGET);
/*     */   }
/*     */   
/*     */   protected static boolean isNearPlayer(HoglinEntity hoglin) {
/* 261 */     return hoglin.getBrain().hasMemoryModule(MemoryModuleType.PACIFIED);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\HoglinBrain.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */