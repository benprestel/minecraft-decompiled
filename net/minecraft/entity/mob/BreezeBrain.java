/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.Activity;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.sensor.Sensor;
/*     */ import net.minecraft.entity.ai.brain.sensor.SensorType;
/*     */ import net.minecraft.entity.ai.brain.task.BreezeJumpTask;
/*     */ import net.minecraft.entity.ai.brain.task.BreezeShootIfStuckTask;
/*     */ import net.minecraft.entity.ai.brain.task.BreezeShootTask;
/*     */ import net.minecraft.entity.ai.brain.task.BreezeSlideTowardsTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.ForgetAttackTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.MoveToTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.RandomTask;
/*     */ import net.minecraft.entity.ai.brain.task.StayAboveWaterTask;
/*     */ import net.minecraft.entity.ai.brain.task.StrollTask;
/*     */ import net.minecraft.entity.ai.brain.task.UpdateAttackTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.UpdateLookControlTask;
/*     */ import net.minecraft.entity.ai.brain.task.WaitTask;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.Unit;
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
/*     */ public class BreezeBrain
/*     */ {
/*     */   public static final float field_47283 = 0.6F;
/*     */   public static final float field_47284 = 4.0F;
/*     */   public static final float field_47285 = 8.0F;
/*     */   public static final float field_47286 = 24.0F;
/*     */   static final List<SensorType<? extends Sensor<? super BreezeEntity>>> SENSORS = (List<SensorType<? extends Sensor<? super BreezeEntity>>>)ImmutableList.of(SensorType.NEAREST_LIVING_ENTITIES, SensorType.HURT_BY, SensorType.NEAREST_PLAYERS, SensorType.BREEZE_ATTACK_ENTITY_SENSOR);
/*     */   static final List<MemoryModuleType<?>> MEMORY_MODULES = (List<MemoryModuleType<?>>)ImmutableList.of(MemoryModuleType.LOOK_TARGET, MemoryModuleType.VISIBLE_MOBS, MemoryModuleType.NEAREST_ATTACKABLE, MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE, MemoryModuleType.ATTACK_TARGET, MemoryModuleType.WALK_TARGET, MemoryModuleType.BREEZE_JUMP_COOLDOWN, MemoryModuleType.BREEZE_JUMP_INHALING, MemoryModuleType.BREEZE_SHOOT, MemoryModuleType.BREEZE_SHOOT_CHARGING, MemoryModuleType.BREEZE_SHOOT_RECOVER, MemoryModuleType.BREEZE_SHOOT_COOLDOWN, (Object[])new MemoryModuleType[] { MemoryModuleType.BREEZE_JUMP_TARGET, MemoryModuleType.BREEZE_LEAVING_WATER, MemoryModuleType.HURT_BY, MemoryModuleType.HURT_BY_ENTITY, MemoryModuleType.PATH });
/*     */   private static final int TIME_BEFORE_FORGETTING_TARGET = 100;
/*     */   
/*     */   protected static Brain<?> create(BreezeEntity breeze, Brain<BreezeEntity> brain) {
/*  62 */     addCoreTasks(brain);
/*  63 */     addIdleTasks(brain);
/*  64 */     addFightTasks(breeze, brain);
/*  65 */     brain.setCoreActivities(Set.of(Activity.CORE));
/*  66 */     brain.setDefaultActivity(Activity.FIGHT);
/*  67 */     brain.resetPossibleActivities();
/*  68 */     return brain;
/*     */   }
/*     */   
/*     */   private static void addCoreTasks(Brain<BreezeEntity> brain) {
/*  72 */     brain.setTaskList(Activity.CORE, 0, ImmutableList.of(new StayAboveWaterTask(0.8F), new UpdateLookControlTask(45, 90)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addIdleTasks(Brain<BreezeEntity> brain) {
/*  78 */     brain.setTaskList(Activity.IDLE, ImmutableList.of(
/*  79 */           Pair.of(Integer.valueOf(0), UpdateAttackTargetTask.create((world, breeze) -> breeze.getBrain().getOptionalRegisteredMemory(MemoryModuleType.NEAREST_ATTACKABLE))), 
/*  80 */           Pair.of(Integer.valueOf(1), UpdateAttackTargetTask.create((world, breeze) -> breeze.getHurtBy())), 
/*  81 */           Pair.of(Integer.valueOf(2), new SlideAroundTask(20, 40)), 
/*  82 */           Pair.of(Integer.valueOf(3), new RandomTask((List)ImmutableList.of(Pair.of(new WaitTask(20, 100), Integer.valueOf(1)), Pair.of(StrollTask.create(0.6F), Integer.valueOf(2)))))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addFightTasks(BreezeEntity breeze, Brain<BreezeEntity> brain) {
/*  91 */     Objects.requireNonNull(Sensor.hasTargetBeenAttackableRecently(breeze, 100).negate()); brain.setTaskList(Activity.FIGHT, ImmutableList.of(Pair.of(Integer.valueOf(0), ForgetAttackTargetTask.create(Sensor.hasTargetBeenAttackableRecently(breeze, 100).negate()::test)), 
/*  92 */           Pair.of(Integer.valueOf(1), new BreezeShootTask()), 
/*  93 */           Pair.of(Integer.valueOf(2), new BreezeJumpTask()), 
/*  94 */           Pair.of(Integer.valueOf(3), new BreezeShootIfStuckTask()), 
/*  95 */           Pair.of(Integer.valueOf(4), new BreezeSlideTowardsTargetTask())), 
/*     */         
/*  97 */         (Set)ImmutableSet.of(
/*  98 */           Pair.of(MemoryModuleType.ATTACK_TARGET, MemoryModuleState.VALUE_PRESENT), Pair.of(MemoryModuleType.WALK_TARGET, MemoryModuleState.VALUE_ABSENT)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static void updateActivities(BreezeEntity breeze) {
/* 104 */     breeze.getBrain().resetPossibleActivities((List)ImmutableList.of(Activity.FIGHT, Activity.IDLE));
/*     */   }
/*     */   
/*     */   public static class SlideAroundTask extends MoveToTargetTask {
/*     */     @VisibleForTesting
/*     */     public SlideAroundTask(int i, int j) {
/* 110 */       super(i, j);
/*     */     }
/*     */ 
/*     */     
/*     */     protected void run(ServerWorld serverWorld, MobEntity mobEntity, long l) {
/* 115 */       super.run(serverWorld, mobEntity, l);
/* 116 */       mobEntity.playSoundIfNotSilent(SoundEvents.ENTITY_BREEZE_SLIDE);
/* 117 */       mobEntity.setPose(EntityPose.SLIDING);
/*     */     }
/*     */ 
/*     */     
/*     */     protected void finishRunning(ServerWorld serverWorld, MobEntity mobEntity, long l) {
/* 122 */       super.finishRunning(serverWorld, mobEntity, l);
/* 123 */       mobEntity.setPose(EntityPose.STANDING);
/* 124 */       if (mobEntity.getBrain().hasMemoryModule(MemoryModuleType.ATTACK_TARGET))
/* 125 */         mobEntity.getBrain().remember(MemoryModuleType.BREEZE_SHOOT, Unit.INSTANCE, 60L); 
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\BreezeBrain.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */