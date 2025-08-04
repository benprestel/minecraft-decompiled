/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.Activity;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.sensor.Sensor;
/*     */ import net.minecraft.entity.ai.brain.sensor.SensorType;
/*     */ import net.minecraft.entity.ai.brain.task.ForgetAttackTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.GoToLookTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.LookAtMobWithIntervalTask;
/*     */ import net.minecraft.entity.ai.brain.task.MeleeAttackTask;
/*     */ import net.minecraft.entity.ai.brain.task.MoveToTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.RandomTask;
/*     */ import net.minecraft.entity.ai.brain.task.RangedApproachTask;
/*     */ import net.minecraft.entity.ai.brain.task.StayAboveWaterTask;
/*     */ import net.minecraft.entity.ai.brain.task.StrollTask;
/*     */ import net.minecraft.entity.ai.brain.task.UpdateAttackTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.UpdateLookControlTask;
/*     */ import net.minecraft.entity.ai.brain.task.WaitTask;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.intprovider.UniformIntProvider;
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
/*     */ public class CreakingBrain
/*     */ {
/*     */   protected static final ImmutableList<? extends SensorType<? extends Sensor<? super CreakingEntity>>> SENSORS = ImmutableList.of(SensorType.NEAREST_LIVING_ENTITIES, SensorType.NEAREST_PLAYERS);
/*     */   protected static final ImmutableList<? extends MemoryModuleType<?>> MEMORY_MODULES = ImmutableList.of(MemoryModuleType.MOBS, MemoryModuleType.VISIBLE_MOBS, MemoryModuleType.NEAREST_VISIBLE_PLAYER, MemoryModuleType.NEAREST_VISIBLE_TARGETABLE_PLAYER, MemoryModuleType.NEAREST_VISIBLE_TARGETABLE_PLAYERS, MemoryModuleType.LOOK_TARGET, MemoryModuleType.WALK_TARGET, MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE, MemoryModuleType.PATH, MemoryModuleType.ATTACK_TARGET, MemoryModuleType.ATTACK_COOLING_DOWN);
/*     */   
/*     */   static void addCoreTasks(Brain<CreakingEntity> brain) {
/*  50 */     brain.setTaskList(Activity.CORE, 0, ImmutableList.of(new StayAboveWaterTask<CreakingEntity>(0.8F) {
/*     */             protected boolean shouldRun(ServerWorld serverWorld, CreakingEntity creakingEntity) {
/*  52 */               return (creakingEntity.isUnrooted() && super.shouldRun(serverWorld, creakingEntity));
/*     */             }
/*     */           }new UpdateLookControlTask(45, 90), new MoveToTargetTask()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static void addIdleTasks(Brain<CreakingEntity> brain) {
/*  61 */     brain.setTaskList(Activity.IDLE, 10, ImmutableList.of(
/*     */ 
/*     */           
/*  64 */           UpdateAttackTargetTask.create((world, creaking) -> creaking.isActive(), (world, creaking) -> creaking.getBrain().getOptionalRegisteredMemory(MemoryModuleType.NEAREST_VISIBLE_TARGETABLE_PLAYER)), 
/*     */           
/*  66 */           LookAtMobWithIntervalTask.follow(8.0F, UniformIntProvider.create(30, 60)), new RandomTask(
/*  67 */             (List)ImmutableList.of(Pair.of(StrollTask.create(0.3F), Integer.valueOf(2)), Pair.of(GoToLookTargetTask.create(0.3F, 3), Integer.valueOf(2)), Pair.of(new WaitTask(30, 60), Integer.valueOf(1))))));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static void addFightTasks(CreakingEntity creaking, Brain<CreakingEntity> brain) {
/*  73 */     brain.setTaskList(Activity.FIGHT, 10, ImmutableList.of(
/*     */ 
/*     */ 
/*     */           
/*  77 */           RangedApproachTask.create(1.0F), 
/*  78 */           MeleeAttackTask.create(CreakingEntity::isUnrooted, 40), 
/*  79 */           ForgetAttackTargetTask.create((world, target) -> !canTarget(creakingEntity, target))), 
/*     */         
/*  81 */         (Set)ImmutableSet.of(Pair.of(MemoryModuleType.ATTACK_TARGET, MemoryModuleState.VALUE_PRESENT)));
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean canTarget(CreakingEntity creaking, LivingEntity target) {
/*  86 */     Optional<List<PlayerEntity>> optional = creaking.getBrain().getOptionalRegisteredMemory(MemoryModuleType.NEAREST_VISIBLE_TARGETABLE_PLAYERS);
/*  87 */     return ((Boolean)optional.<Boolean>map(players -> { if (livingEntity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)livingEntity; if (players.contains(playerEntity)); }  return Boolean.valueOf(false); }).orElse(Boolean.valueOf(false))).booleanValue();
/*     */   }
/*     */   
/*     */   public static Brain.Profile<CreakingEntity> createBrainProfile() {
/*  91 */     return Brain.createProfile((Collection)MEMORY_MODULES, (Collection)SENSORS);
/*     */   }
/*     */   
/*     */   public static Brain<CreakingEntity> create(CreakingEntity creaking, Brain<CreakingEntity> brain) {
/*  95 */     addCoreTasks(brain);
/*  96 */     addIdleTasks(brain);
/*  97 */     addFightTasks(creaking, brain);
/*  98 */     brain.setCoreActivities((Set)ImmutableSet.of(Activity.CORE));
/*  99 */     brain.setDefaultActivity(Activity.IDLE);
/* 100 */     brain.resetPossibleActivities();
/* 101 */     return brain;
/*     */   }
/*     */   
/*     */   public static void updateActivities(CreakingEntity creaking) {
/* 105 */     if (!creaking.isUnrooted()) {
/* 106 */       creaking.getBrain().resetPossibleActivities();
/*     */     } else {
/* 108 */       creaking.getBrain().resetPossibleActivities((List)ImmutableList.of(Activity.FIGHT, Activity.IDLE));
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\CreakingBrain.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */