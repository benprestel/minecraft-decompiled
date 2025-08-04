/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.Activity;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.sensor.Sensor;
/*     */ import net.minecraft.entity.ai.brain.sensor.SensorType;
/*     */ import net.minecraft.entity.ai.brain.task.BreedTask;
/*     */ import net.minecraft.entity.ai.brain.task.FleeTask;
/*     */ import net.minecraft.entity.ai.brain.task.GoToLookTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.LookAroundTask;
/*     */ import net.minecraft.entity.ai.brain.task.LookAtMobWithIntervalTask;
/*     */ import net.minecraft.entity.ai.brain.task.MoveToTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.MultiTickTask;
/*     */ import net.minecraft.entity.ai.brain.task.RandomTask;
/*     */ import net.minecraft.entity.ai.brain.task.StayAboveWaterTask;
/*     */ import net.minecraft.entity.ai.brain.task.StrollTask;
/*     */ import net.minecraft.entity.ai.brain.task.TaskTriggerer;
/*     */ import net.minecraft.entity.ai.brain.task.TemptTask;
/*     */ import net.minecraft.entity.ai.brain.task.TickCooldownTask;
/*     */ import net.minecraft.entity.ai.brain.task.UpdateLookControlTask;
/*     */ import net.minecraft.entity.ai.brain.task.WaitTask;
/*     */ import net.minecraft.entity.ai.brain.task.WalkTowardsEntityTask;
/*     */ import net.minecraft.entity.mob.PathAwareEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.intprovider.IntProvider;
/*     */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*     */ import net.minecraft.util.math.random.Random;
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
/*     */ public class CamelBrain
/*     */ {
/*     */   private static final float WALK_SPEED = 4.0F;
/*     */   private static final float field_40153 = 2.0F;
/*     */   private static final float field_40154 = 2.5F;
/*     */   private static final float field_40155 = 2.5F;
/*     */   private static final float BREED_SPEED = 1.0F;
/*     */   private static final UniformIntProvider WALK_TOWARD_ADULT_RANGE = UniformIntProvider.create(5, 16);
/*     */   private static final ImmutableList<SensorType<? extends Sensor<? super CamelEntity>>> SENSORS = ImmutableList.of(SensorType.NEAREST_LIVING_ENTITIES, SensorType.HURT_BY, SensorType.CAMEL_TEMPTATIONS, SensorType.NEAREST_ADULT);
/*     */   private static final ImmutableList<MemoryModuleType<?>> MEMORY_MODULES = ImmutableList.of(MemoryModuleType.IS_PANICKING, MemoryModuleType.HURT_BY, MemoryModuleType.HURT_BY_ENTITY, MemoryModuleType.WALK_TARGET, MemoryModuleType.LOOK_TARGET, MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE, MemoryModuleType.PATH, MemoryModuleType.VISIBLE_MOBS, MemoryModuleType.TEMPTING_PLAYER, MemoryModuleType.TEMPTATION_COOLDOWN_TICKS, MemoryModuleType.GAZE_COOLDOWN_TICKS, MemoryModuleType.IS_TEMPTED, (Object[])new MemoryModuleType[] { MemoryModuleType.BREED_TARGET, MemoryModuleType.NEAREST_VISIBLE_ADULT });
/*     */   
/*     */   protected static void initialize(CamelEntity camel, Random random) {}
/*     */   
/*     */   public static Brain.Profile<CamelEntity> createBrainProfile() {
/*  68 */     return Brain.createProfile((Collection)MEMORY_MODULES, (Collection)SENSORS);
/*     */   }
/*     */   
/*     */   protected static Brain<?> create(Brain<CamelEntity> brain) {
/*  72 */     addCoreActivities(brain);
/*  73 */     addIdleActivities(brain);
/*  74 */     brain.setCoreActivities((Set)ImmutableSet.of(Activity.CORE));
/*  75 */     brain.setDefaultActivity(Activity.IDLE);
/*  76 */     brain.resetPossibleActivities();
/*  77 */     return brain;
/*     */   }
/*     */   
/*     */   private static void addCoreActivities(Brain<CamelEntity> brain) {
/*  81 */     brain.setTaskList(Activity.CORE, 0, ImmutableList.of(new StayAboveWaterTask(0.8F), new CamelWalkTask(4.0F), new UpdateLookControlTask(45, 90), new MoveToTargetTask(), new TickCooldownTask(MemoryModuleType.TEMPTATION_COOLDOWN_TICKS), new TickCooldownTask(MemoryModuleType.GAZE_COOLDOWN_TICKS)));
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
/*     */   private static void addIdleActivities(Brain<CamelEntity> brain) {
/*  98 */     brain.setTaskList(Activity.IDLE, ImmutableList.of(
/*  99 */           Pair.of(Integer.valueOf(0), LookAtMobWithIntervalTask.follow(EntityType.PLAYER, 6.0F, UniformIntProvider.create(30, 60))), 
/* 100 */           Pair.of(Integer.valueOf(1), new BreedTask(EntityType.CAMEL)), 
/*     */ 
/*     */ 
/*     */           
/* 104 */           Pair.of(Integer.valueOf(2), new RandomTask((List)ImmutableList.of(
/* 105 */                 Pair.of(new TemptTask(entity -> Float.valueOf(2.5F), entity -> Double.valueOf(entity.isBaby() ? 2.5D : 3.5D)), Integer.valueOf(1)), 
/* 106 */                 Pair.of(TaskTriggerer.runIf(Predicate.not(CamelEntity::isStationary), WalkTowardsEntityTask.createNearestVisibleAdult(WALK_TOWARD_ADULT_RANGE, 2.5F)), Integer.valueOf(1))))), 
/*     */ 
/*     */ 
/*     */           
/* 110 */           Pair.of(Integer.valueOf(3), new LookAroundTask((IntProvider)UniformIntProvider.create(150, 250), 30.0F, 0.0F, 0.0F)), 
/* 111 */           Pair.of(Integer.valueOf(4), new RandomTask(
/*     */ 
/*     */               
/* 114 */               (Map)ImmutableMap.of(MemoryModuleType.WALK_TARGET, MemoryModuleState.VALUE_ABSENT), 
/* 115 */               (List)ImmutableList.of(
/* 116 */                 Pair.of(TaskTriggerer.runIf(Predicate.not(CamelEntity::isStationary), StrollTask.create(2.0F)), Integer.valueOf(1)), 
/* 117 */                 Pair.of(TaskTriggerer.runIf(Predicate.not(CamelEntity::isStationary), GoToLookTargetTask.create(2.0F, 3)), Integer.valueOf(1)), 
/* 118 */                 Pair.of(new SitOrStandTask(20), Integer.valueOf(1)), 
/* 119 */                 Pair.of(new WaitTask(30, 60), Integer.valueOf(1)))))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void updateActivities(CamelEntity camel) {
/* 128 */     camel.getBrain().resetPossibleActivities((List)ImmutableList.of(Activity.IDLE));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static class CamelWalkTask
/*     */     extends FleeTask<CamelEntity>
/*     */   {
/*     */     public CamelWalkTask(float f) {
/* 137 */       super(f);
/*     */     }
/*     */     
/*     */     protected void run(ServerWorld serverWorld, CamelEntity camelEntity, long l) {
/* 141 */       camelEntity.setStanding();
/* 142 */       super.run(serverWorld, camelEntity, l);
/*     */     }
/*     */   }
/*     */   
/*     */   public static class SitOrStandTask extends MultiTickTask<CamelEntity> {
/*     */     private final int lastTimeSinceLastPoseTick;
/*     */     
/*     */     public SitOrStandTask(int lastPoseSecondsDelta) {
/* 150 */       super((Map)ImmutableMap.of());
/* 151 */       this.lastTimeSinceLastPoseTick = lastPoseSecondsDelta * 20;
/*     */     }
/*     */     
/*     */     protected boolean shouldRun(ServerWorld serverWorld, CamelEntity camelEntity) {
/* 155 */       return (!camelEntity.isTouchingWater() && camelEntity
/* 156 */         .getTimeSinceLastPoseTick() >= this.lastTimeSinceLastPoseTick && 
/* 157 */         !camelEntity.isLeashed() && camelEntity
/* 158 */         .isOnGround() && 
/* 159 */         !camelEntity.hasControllingPassenger() && camelEntity
/* 160 */         .canChangePose());
/*     */     }
/*     */     
/*     */     protected void run(ServerWorld serverWorld, CamelEntity camelEntity, long l) {
/* 164 */       if (camelEntity.isSitting()) {
/* 165 */         camelEntity.startStanding();
/* 166 */       } else if (!camelEntity.isPanicking()) {
/* 167 */         camelEntity.startSitting();
/*     */       }  } } public static Predicate<ItemStack> getTemptItemPredicate() {
/* 169 */     return stack -> stack.isIn(ItemTags.CAMEL_FOOD);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\CamelBrain.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */