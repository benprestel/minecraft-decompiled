/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.Activity;
/*     */ import net.minecraft.entity.ai.brain.BlockPosLookTarget;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
/*     */ import net.minecraft.entity.ai.brain.sensor.Sensor;
/*     */ import net.minecraft.entity.ai.brain.sensor.SensorType;
/*     */ import net.minecraft.entity.ai.brain.task.DigTask;
/*     */ import net.minecraft.entity.ai.brain.task.DismountVehicleTask;
/*     */ import net.minecraft.entity.ai.brain.task.EmergeTask;
/*     */ import net.minecraft.entity.ai.brain.task.FindRoarTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.ForgetAttackTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.LookAtDisturbanceTask;
/*     */ import net.minecraft.entity.ai.brain.task.LookAtMobTask;
/*     */ import net.minecraft.entity.ai.brain.task.MeleeAttackTask;
/*     */ import net.minecraft.entity.ai.brain.task.MoveToTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.RandomTask;
/*     */ import net.minecraft.entity.ai.brain.task.RangedApproachTask;
/*     */ import net.minecraft.entity.ai.brain.task.RoarTask;
/*     */ import net.minecraft.entity.ai.brain.task.SniffTask;
/*     */ import net.minecraft.entity.ai.brain.task.SonicBoomTask;
/*     */ import net.minecraft.entity.ai.brain.task.StartSniffingTask;
/*     */ import net.minecraft.entity.ai.brain.task.StayAboveWaterTask;
/*     */ import net.minecraft.entity.ai.brain.task.StrollTask;
/*     */ import net.minecraft.entity.ai.brain.task.Task;
/*     */ import net.minecraft.entity.ai.brain.task.TaskRunnable;
/*     */ import net.minecraft.entity.ai.brain.task.TaskTriggerer;
/*     */ import net.minecraft.entity.ai.brain.task.UpdateLookControlTask;
/*     */ import net.minecraft.entity.ai.brain.task.WaitTask;
/*     */ import net.minecraft.entity.ai.brain.task.WalkTowardsFuzzyPosTask;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.Unit;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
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
/*     */ 
/*     */ public class WardenBrain
/*     */ {
/*     */   private static final float STROLL_SPEED = 0.5F;
/*     */   private static final float CELEBRATE_TIME = 0.7F;
/*     */   private static final float RANGED_APPROACH_SPEED = 1.2F;
/*     */   private static final int MELEE_ATTACK_INTERVAL = 18;
/*  86 */   private static final int DIG_DURATION = MathHelper.ceil(100.0F); public static final int EMERGE_DURATION = MathHelper.ceil(133.59999F); public static final int ROAR_DURATION = MathHelper.ceil(84.0F); private static final int SNIFF_DURATION = MathHelper.ceil(83.2F); public static final int DIG_COOLDOWN = 1200; private static final List<SensorType<? extends Sensor<? super WardenEntity>>> SENSORS = List.of(SensorType.NEAREST_PLAYERS, SensorType.WARDEN_ENTITY_SENSOR); private static final int field_38181 = 100; private static final List<MemoryModuleType<?>> MEMORY_MODULES = List.of((MemoryModuleType<?>[])new MemoryModuleType[] { MemoryModuleType.MOBS, MemoryModuleType.VISIBLE_MOBS, MemoryModuleType.NEAREST_VISIBLE_PLAYER, MemoryModuleType.NEAREST_VISIBLE_TARGETABLE_PLAYER, MemoryModuleType.NEAREST_VISIBLE_NEMESIS, MemoryModuleType.LOOK_TARGET, MemoryModuleType.WALK_TARGET, MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE, MemoryModuleType.PATH, MemoryModuleType.ATTACK_TARGET, MemoryModuleType.ATTACK_COOLING_DOWN, MemoryModuleType.NEAREST_ATTACKABLE, MemoryModuleType.ROAR_TARGET, MemoryModuleType.DISTURBANCE_LOCATION, MemoryModuleType.RECENT_PROJECTILE, MemoryModuleType.IS_SNIFFING, MemoryModuleType.IS_EMERGING, MemoryModuleType.ROAR_SOUND_DELAY, MemoryModuleType.DIG_COOLDOWN, MemoryModuleType.ROAR_SOUND_COOLDOWN, MemoryModuleType.SNIFF_COOLDOWN, MemoryModuleType.TOUCH_COOLDOWN, MemoryModuleType.VIBRATION_COOLDOWN, MemoryModuleType.SONIC_BOOM_COOLDOWN, MemoryModuleType.SONIC_BOOM_SOUND_COOLDOWN, MemoryModuleType.SONIC_BOOM_SOUND_DELAY }); static { RESET_DIG_COOLDOWN_TASK = (Task<WardenEntity>)TaskTriggerer.task(context -> context.group((App)context.queryMemoryOptional(MemoryModuleType.DIG_COOLDOWN)).apply((Applicative)context, ())); }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final Task<WardenEntity> RESET_DIG_COOLDOWN_TASK;
/*     */ 
/*     */ 
/*     */   
/*     */   public static void updateActivities(WardenEntity warden) {
/*  96 */     warden.getBrain().resetPossibleActivities((List)ImmutableList.of(Activity.EMERGE, Activity.DIG, Activity.ROAR, Activity.FIGHT, Activity.INVESTIGATE, Activity.SNIFF, Activity.IDLE));
/*     */   }
/*     */ 
/*     */   
/*     */   protected static Brain<?> create(WardenEntity warden, Dynamic<?> dynamic) {
/* 101 */     Brain.Profile<WardenEntity> profile = Brain.createProfile(MEMORY_MODULES, SENSORS);
/* 102 */     Brain<WardenEntity> brain = profile.deserialize(dynamic);
/* 103 */     addCoreActivities(brain);
/* 104 */     addEmergeActivities(brain);
/* 105 */     addDigActivities(brain);
/* 106 */     addIdleActivities(brain);
/* 107 */     addRoarActivities(brain);
/* 108 */     addFightActivities(warden, brain);
/* 109 */     addInvestigateActivities(brain);
/* 110 */     addSniffActivities(brain);
/* 111 */     brain.setCoreActivities((Set)ImmutableSet.of(Activity.CORE));
/* 112 */     brain.setDefaultActivity(Activity.IDLE);
/* 113 */     brain.resetPossibleActivities();
/* 114 */     return brain;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addCoreActivities(Brain<WardenEntity> brain) {
/* 121 */     brain.setTaskList(Activity.CORE, 0, ImmutableList.of(new StayAboveWaterTask(0.8F), LookAtDisturbanceTask.create(), new UpdateLookControlTask(45, 90), new MoveToTargetTask()));
/*     */   }
/*     */ 
/*     */   
/*     */   private static void addEmergeActivities(Brain<WardenEntity> brain) {
/* 126 */     brain.setTaskList(Activity.EMERGE, 5, ImmutableList.of(new EmergeTask(EMERGE_DURATION)), MemoryModuleType.IS_EMERGING);
/*     */   }
/*     */   
/*     */   private static void addDigActivities(Brain<WardenEntity> brain) {
/* 130 */     brain.setTaskList(Activity.DIG, ImmutableList.of(
/*     */           
/* 132 */           Pair.of(Integer.valueOf(0), new DismountVehicleTask()), Pair.of(Integer.valueOf(1), new DigTask(DIG_DURATION))), 
/* 133 */         (Set)ImmutableSet.of(
/* 134 */           Pair.of(MemoryModuleType.ROAR_TARGET, MemoryModuleState.VALUE_ABSENT), Pair.of(MemoryModuleType.DIG_COOLDOWN, MemoryModuleState.VALUE_ABSENT)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addIdleActivities(Brain<WardenEntity> brain) {
/* 143 */     brain.setTaskList(Activity.IDLE, 10, ImmutableList.of(
/* 144 */           FindRoarTargetTask.create(WardenEntity::getPrimeSuspect), 
/* 145 */           StartSniffingTask.create(), new RandomTask(
/*     */             
/* 147 */             (Map)ImmutableMap.of(MemoryModuleType.IS_SNIFFING, MemoryModuleState.VALUE_ABSENT), 
/* 148 */             (List)ImmutableList.of(Pair.of(StrollTask.create(0.5F), Integer.valueOf(2)), Pair.of(new WaitTask(30, 60), Integer.valueOf(1))))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addInvestigateActivities(Brain<WardenEntity> brain) {
/* 158 */     brain.setTaskList(Activity.INVESTIGATE, 5, ImmutableList.of(FindRoarTargetTask.create(WardenEntity::getPrimeSuspect), WalkTowardsFuzzyPosTask.create(MemoryModuleType.DISTURBANCE_LOCATION, 2, 0.7F)), MemoryModuleType.DISTURBANCE_LOCATION);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addSniffActivities(Brain<WardenEntity> brain) {
/* 165 */     brain.setTaskList(Activity.SNIFF, 5, ImmutableList.of(FindRoarTargetTask.create(WardenEntity::getPrimeSuspect), new SniffTask(SNIFF_DURATION)), MemoryModuleType.IS_SNIFFING);
/*     */   }
/*     */ 
/*     */   
/*     */   private static void addRoarActivities(Brain<WardenEntity> brain) {
/* 170 */     brain.setTaskList(Activity.ROAR, 10, ImmutableList.of(new RoarTask()), MemoryModuleType.ROAR_TARGET);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addFightActivities(WardenEntity warden, Brain<WardenEntity> brain) {
/* 177 */     brain.setTaskList(Activity.FIGHT, 10, ImmutableList.of(RESET_DIG_COOLDOWN_TASK, 
/*     */ 
/*     */           
/* 180 */           ForgetAttackTargetTask.create((world, target) -> (!wardenEntity.getAngriness().isAngry() || !wardenEntity.isValidTarget((Entity)target)), WardenBrain::removeDeadSuspect, false), 
/*     */           
/* 182 */           LookAtMobTask.create(entity -> isTargeting(wardenEntity, entity), (float)warden.getAttributeValue(EntityAttributes.FOLLOW_RANGE)), 
/* 183 */           RangedApproachTask.create(1.2F), new SonicBoomTask(), 
/*     */           
/* 185 */           MeleeAttackTask.create(18)), MemoryModuleType.ATTACK_TARGET);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean isTargeting(WardenEntity warden, LivingEntity entity) {
/* 192 */     return warden.getBrain().getOptionalRegisteredMemory(MemoryModuleType.ATTACK_TARGET).filter(entityx -> (entityx == livingEntity)).isPresent();
/*     */   }
/*     */   
/*     */   private static void removeDeadSuspect(ServerWorld world, WardenEntity warden, LivingEntity target) {
/* 196 */     if (!warden.isValidTarget((Entity)target)) {
/* 197 */       warden.removeSuspect((Entity)target);
/*     */     }
/*     */     
/* 200 */     resetDigCooldown(warden);
/*     */   }
/*     */   
/*     */   public static void resetDigCooldown(LivingEntity warden) {
/* 204 */     if (warden.getBrain().hasMemoryModule(MemoryModuleType.DIG_COOLDOWN)) {
/* 205 */       warden.getBrain().remember(MemoryModuleType.DIG_COOLDOWN, Unit.INSTANCE, 1200L);
/*     */     }
/*     */   }
/*     */   
/*     */   public static void lookAtDisturbance(WardenEntity warden, BlockPos pos) {
/* 210 */     if (!warden.getWorld().getWorldBorder().contains(pos) || warden
/* 211 */       .getPrimeSuspect().isPresent() || warden
/* 212 */       .getBrain().getOptionalRegisteredMemory(MemoryModuleType.ATTACK_TARGET).isPresent())
/* 213 */       return;  resetDigCooldown(warden);
/* 214 */     warden.getBrain().remember(MemoryModuleType.SNIFF_COOLDOWN, Unit.INSTANCE, 100L);
/* 215 */     warden.getBrain().remember(MemoryModuleType.LOOK_TARGET, new BlockPosLookTarget(pos), 100L);
/* 216 */     warden.getBrain().remember(MemoryModuleType.DISTURBANCE_LOCATION, pos, 100L);
/* 217 */     warden.getBrain().forget(MemoryModuleType.WALK_TARGET);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\WardenBrain.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */