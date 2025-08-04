/*    */ package net.minecraft.entity.passive;
/*    */ 
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import java.util.Collection;
/*    */ import java.util.List;
/*    */ import java.util.Set;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.Activity;
/*    */ import net.minecraft.entity.ai.brain.Brain;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.ai.brain.sensor.Sensor;
/*    */ import net.minecraft.entity.ai.brain.sensor.SensorType;
/*    */ import net.minecraft.entity.ai.brain.task.FleeTask;
/*    */ import net.minecraft.entity.ai.brain.task.GoToLookTargetTask;
/*    */ import net.minecraft.entity.ai.brain.task.MoveToTargetTask;
/*    */ import net.minecraft.entity.ai.brain.task.RandomTask;
/*    */ import net.minecraft.entity.ai.brain.task.StayAboveWaterTask;
/*    */ import net.minecraft.entity.ai.brain.task.StrollTask;
/*    */ import net.minecraft.entity.ai.brain.task.TemptTask;
/*    */ import net.minecraft.entity.ai.brain.task.TickCooldownTask;
/*    */ import net.minecraft.entity.ai.brain.task.UpdateLookControlTask;
/*    */ import net.minecraft.entity.ai.brain.task.WalkTowardsEntityTask;
/*    */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class HappyGhastBrain
/*    */ {
/*    */   private static final float field_59695 = 1.0F;
/*    */   private static final float TEMPT_SPEED = 1.25F;
/*    */   private static final float MOVE_TOWARDS_FRIENDLY_ENTITY_SPEED = 1.1F;
/*    */   private static final double field_59698 = 3.0D;
/*    */   private static final UniformIntProvider MOVE_TOWARDS_FRIENDLY_ENTITY_RANGE = UniformIntProvider.create(3, 16);
/*    */   private static final ImmutableList<SensorType<? extends Sensor<? super HappyGhastEntity>>> SENSORS = ImmutableList.of(SensorType.NEAREST_LIVING_ENTITIES, SensorType.HURT_BY, SensorType.HAPPY_GHAST_TEMPTATIONS, SensorType.NEAREST_ADULT_ANY_TYPE, SensorType.NEAREST_PLAYERS);
/*    */   private static final ImmutableList<MemoryModuleType<?>> MEMORY_MODULES = ImmutableList.of(MemoryModuleType.WALK_TARGET, MemoryModuleType.LOOK_TARGET, MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE, MemoryModuleType.PATH, MemoryModuleType.VISIBLE_MOBS, MemoryModuleType.TEMPTING_PLAYER, MemoryModuleType.TEMPTATION_COOLDOWN_TICKS, MemoryModuleType.IS_TEMPTED, MemoryModuleType.BREED_TARGET, MemoryModuleType.IS_PANICKING, MemoryModuleType.HURT_BY, MemoryModuleType.NEAREST_VISIBLE_ADULT, (Object[])new MemoryModuleType[] { MemoryModuleType.NEAREST_PLAYERS, MemoryModuleType.NEAREST_VISIBLE_PLAYER, MemoryModuleType.NEAREST_VISIBLE_TARGETABLE_PLAYER, MemoryModuleType.NEAREST_VISIBLE_TARGETABLE_PLAYERS });
/*    */   
/*    */   public static Brain.Profile<HappyGhastEntity> createBrainProfile() {
/* 53 */     return Brain.createProfile((Collection)MEMORY_MODULES, (Collection)SENSORS);
/*    */   }
/*    */   
/*    */   protected static Brain<?> create(Brain<HappyGhastEntity> brain) {
/* 57 */     addCoreActivities(brain);
/* 58 */     addIdleActivities(brain);
/* 59 */     addPanicActivities(brain);
/* 60 */     brain.setCoreActivities(Set.of(Activity.CORE));
/* 61 */     brain.setDefaultActivity(Activity.IDLE);
/* 62 */     brain.resetPossibleActivities();
/* 63 */     return brain;
/*    */   }
/*    */   
/*    */   private static void addCoreActivities(Brain<HappyGhastEntity> brain) {
/* 67 */     brain.setTaskList(Activity.CORE, 0, ImmutableList.of(new StayAboveWaterTask(0.8F), new FleeTask(2.0F, 0), new UpdateLookControlTask(45, 90), new MoveToTargetTask(), new TickCooldownTask(MemoryModuleType.TEMPTATION_COOLDOWN_TICKS)));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static void addIdleActivities(Brain<HappyGhastEntity> brain) {
/* 83 */     brain.setTaskList(Activity.IDLE, ImmutableList.of(
/* 84 */           Pair.of(Integer.valueOf(1), new TemptTask(entity -> Float.valueOf(1.25F), entity -> Double.valueOf(3.0D), true)), 
/* 85 */           Pair.of(Integer.valueOf(2), WalkTowardsEntityTask.create(MOVE_TOWARDS_FRIENDLY_ENTITY_RANGE, player -> Float.valueOf(1.1F), MemoryModuleType.NEAREST_VISIBLE_PLAYER, true)), 
/* 86 */           Pair.of(Integer.valueOf(3), WalkTowardsEntityTask.create(MOVE_TOWARDS_FRIENDLY_ENTITY_RANGE, adult -> Float.valueOf(1.1F), MemoryModuleType.NEAREST_VISIBLE_ADULT, true)), 
/* 87 */           Pair.of(Integer.valueOf(4), new RandomTask((List)ImmutableList.of(Pair.of(StrollTask.createSolidTargeting(1.0F), Integer.valueOf(1)), Pair.of(GoToLookTargetTask.create(1.0F, 3), Integer.valueOf(1)))))));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private static void addPanicActivities(Brain<HappyGhastEntity> brain) {
/* 93 */     brain.setTaskList(Activity.PANIC, ImmutableList.of(), Set.of(Pair.of(MemoryModuleType.IS_PANICKING, MemoryModuleState.VALUE_PRESENT)));
/*    */   }
/*    */   
/*    */   public static void updateActivities(HappyGhastEntity happyGhast) {
/* 97 */     happyGhast.getBrain().resetPossibleActivities((List)ImmutableList.of(Activity.PANIC, Activity.IDLE));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\HappyGhastBrain.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */