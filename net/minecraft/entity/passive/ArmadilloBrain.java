/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.Activity;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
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
/*     */ import net.minecraft.entity.ai.brain.task.SingleTickTask;
/*     */ import net.minecraft.entity.ai.brain.task.StayAboveWaterTask;
/*     */ import net.minecraft.entity.ai.brain.task.StrollTask;
/*     */ import net.minecraft.entity.ai.brain.task.TaskRunnable;
/*     */ import net.minecraft.entity.ai.brain.task.TaskTriggerer;
/*     */ import net.minecraft.entity.ai.brain.task.TemptTask;
/*     */ import net.minecraft.entity.ai.brain.task.TickCooldownTask;
/*     */ import net.minecraft.entity.ai.brain.task.UpdateLookControlTask;
/*     */ import net.minecraft.entity.ai.brain.task.WaitTask;
/*     */ import net.minecraft.entity.ai.brain.task.WalkTowardsEntityTask;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.mob.PathAwareEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.tag.DamageTypeTags;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.TimeHelper;
/*     */ import net.minecraft.util.math.intprovider.IntProvider;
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
/*     */ public class ArmadilloBrain
/*     */ {
/*     */   private static final float field_47797 = 2.0F;
/*     */   private static final float field_47798 = 1.0F;
/*     */   private static final float field_47799 = 1.25F;
/*     */   private static final float field_47800 = 1.25F;
/*     */   private static final float field_47801 = 1.0F;
/*     */   private static final double field_48338 = 2.0D;
/*     */   private static final double field_48339 = 1.0D;
/*  73 */   private static final UniformIntProvider WALK_TOWARDS_CLOSEST_ADULT_RANGE = UniformIntProvider.create(5, 16); private static final ImmutableList<SensorType<? extends Sensor<? super ArmadilloEntity>>> SENSOR_TYPES = ImmutableList.of(SensorType.NEAREST_LIVING_ENTITIES, SensorType.HURT_BY, SensorType.ARMADILLO_TEMPTATIONS, SensorType.NEAREST_ADULT, SensorType.ARMADILLO_SCARE_DETECTED); private static final ImmutableList<MemoryModuleType<?>> MEMORY_MODULE_TYPES = ImmutableList.of(MemoryModuleType.IS_PANICKING, MemoryModuleType.HURT_BY, MemoryModuleType.HURT_BY_ENTITY, MemoryModuleType.WALK_TARGET, MemoryModuleType.LOOK_TARGET, MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE, MemoryModuleType.PATH, MemoryModuleType.VISIBLE_MOBS, MemoryModuleType.TEMPTING_PLAYER, MemoryModuleType.TEMPTATION_COOLDOWN_TICKS, MemoryModuleType.GAZE_COOLDOWN_TICKS, MemoryModuleType.IS_TEMPTED, (Object[])new MemoryModuleType[] { MemoryModuleType.BREED_TARGET, MemoryModuleType.NEAREST_VISIBLE_ADULT, MemoryModuleType.DANGER_DETECTED_RECENTLY }); static { UNROLL_TASK = TaskTriggerer.task(context -> context.group((App)context.queryMemoryAbsent(MemoryModuleType.DANGER_DETECTED_RECENTLY)).apply((Applicative)context, ())); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final SingleTickTask<ArmadilloEntity> UNROLL_TASK;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Brain.Profile<ArmadilloEntity> createBrainProfile() {
/*  85 */     return Brain.createProfile((Collection)MEMORY_MODULE_TYPES, (Collection)SENSOR_TYPES);
/*     */   }
/*     */   
/*     */   protected static Brain<?> create(Brain<ArmadilloEntity> brain) {
/*  89 */     addCoreActivities(brain);
/*  90 */     addIdleActivities(brain);
/*  91 */     addPanicActivities(brain);
/*  92 */     brain.setCoreActivities(Set.of(Activity.CORE));
/*  93 */     brain.setDefaultActivity(Activity.IDLE);
/*  94 */     brain.resetPossibleActivities();
/*  95 */     return brain;
/*     */   }
/*     */   
/*     */   private static void addCoreActivities(Brain<ArmadilloEntity> brain) {
/*  99 */     brain.setTaskList(Activity.CORE, 0, ImmutableList.of(new StayAboveWaterTask(0.8F), new UnrollAndFleeTask(2.0F), new UpdateLookControlTask(45, 90), new MoveToTargetTask()
/*     */           {
/*     */ 
/*     */             
/*     */             protected boolean shouldRun(ServerWorld serverWorld, MobEntity mobEntity)
/*     */             {
/* 105 */               if (mobEntity instanceof ArmadilloEntity) { ArmadilloEntity armadilloEntity = (ArmadilloEntity)mobEntity; if (armadilloEntity.isNotIdle()) return false;  }  return super.shouldRun(serverWorld, mobEntity);
/*     */             }
/*     */           }new TickCooldownTask(MemoryModuleType.TEMPTATION_COOLDOWN_TICKS), new TickCooldownTask(MemoryModuleType.GAZE_COOLDOWN_TICKS), UNROLL_TASK));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addIdleActivities(Brain<ArmadilloEntity> brain) {
/* 114 */     brain.setTaskList(Activity.IDLE, ImmutableList.of(
/* 115 */           Pair.of(Integer.valueOf(0), LookAtMobWithIntervalTask.follow(EntityType.PLAYER, 6.0F, UniformIntProvider.create(30, 60))), 
/* 116 */           Pair.of(Integer.valueOf(1), new BreedTask(EntityType.ARMADILLO, 1.0F, 1)), 
/*     */ 
/*     */ 
/*     */           
/* 120 */           Pair.of(Integer.valueOf(2), new RandomTask((List)ImmutableList.of(
/* 121 */                 Pair.of(new TemptTask(armadillo -> Float.valueOf(1.25F), armadillo -> Double.valueOf(armadillo.isBaby() ? 1.0D : 2.0D)), Integer.valueOf(1)), 
/* 122 */                 Pair.of(WalkTowardsEntityTask.createNearestVisibleAdult(WALK_TOWARDS_CLOSEST_ADULT_RANGE, 1.25F), Integer.valueOf(1))))), 
/*     */ 
/*     */ 
/*     */           
/* 126 */           Pair.of(Integer.valueOf(3), new LookAroundTask((IntProvider)UniformIntProvider.create(150, 250), 30.0F, 0.0F, 0.0F)), 
/* 127 */           Pair.of(Integer.valueOf(4), new RandomTask(
/*     */ 
/*     */               
/* 130 */               (Map)ImmutableMap.of(MemoryModuleType.WALK_TARGET, MemoryModuleState.VALUE_ABSENT), 
/* 131 */               (List)ImmutableList.of(Pair.of(StrollTask.create(1.0F), Integer.valueOf(1)), Pair.of(GoToLookTargetTask.create(1.0F, 3), Integer.valueOf(1)), Pair.of(new WaitTask(30, 60), Integer.valueOf(1)))))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addPanicActivities(Brain<ArmadilloEntity> brain) {
/* 139 */     brain.setTaskList(Activity.PANIC, ImmutableList.of(
/*     */           
/* 141 */           Pair.of(Integer.valueOf(0), new RollUpTask())), 
/* 142 */         Set.of(Pair.of(MemoryModuleType.DANGER_DETECTED_RECENTLY, MemoryModuleState.VALUE_PRESENT), 
/* 143 */           Pair.of(MemoryModuleType.IS_PANICKING, MemoryModuleState.VALUE_ABSENT)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void updateActivities(ArmadilloEntity armadillo) {
/* 149 */     armadillo.getBrain().resetPossibleActivities((List)ImmutableList.of(Activity.PANIC, Activity.IDLE));
/*     */   }
/*     */ 
/*     */   
/*     */   public static class RollUpTask
/*     */     extends MultiTickTask<ArmadilloEntity>
/*     */   {
/*     */     static final int RUN_TIME_IN_TICKS = 5 * TimeHelper.MINUTE_IN_SECONDS * 20;
/*     */     
/*     */     static final int field_49088 = 5;
/*     */     static final int field_49089 = 75;
/*     */     int ticksUntilPeek;
/*     */     boolean considerPeeking;
/*     */     
/*     */     public RollUpTask() {
/* 164 */       super(Map.of(), RUN_TIME_IN_TICKS); this.ticksUntilPeek = 0;
/*     */     }
/*     */     
/*     */     protected void keepRunning(ServerWorld serverWorld, ArmadilloEntity armadilloEntity, long l) {
/* 168 */       super.keepRunning(serverWorld, (LivingEntity)armadilloEntity, l);
/* 169 */       if (this.ticksUntilPeek > 0) {
/* 170 */         this.ticksUntilPeek--;
/*     */       }
/*     */       
/* 173 */       if (armadilloEntity.shouldSwitchToScaredState()) {
/* 174 */         armadilloEntity.setState(ArmadilloEntity.State.SCARED);
/* 175 */         if (armadilloEntity.isOnGround())
/* 176 */           armadilloEntity.playSoundIfNotSilent(SoundEvents.ENTITY_ARMADILLO_LAND); 
/*     */         return;
/*     */       } 
/* 179 */       ArmadilloEntity.State state = armadilloEntity.getState();
/* 180 */       long m = armadilloEntity.getBrain().getMemoryExpiry(MemoryModuleType.DANGER_DETECTED_RECENTLY);
/* 181 */       boolean bl = (m > 75L);
/* 182 */       if (bl != this.considerPeeking) {
/* 183 */         this.ticksUntilPeek = calculateTicksUntilPeek(armadilloEntity);
/*     */       }
/*     */       
/* 186 */       this.considerPeeking = bl;
/* 187 */       if (state == ArmadilloEntity.State.SCARED) {
/* 188 */         if (this.ticksUntilPeek == 0 && armadilloEntity.isOnGround() && bl) {
/* 189 */           serverWorld.sendEntityStatus((Entity)armadilloEntity, (byte)64);
/* 190 */           this.ticksUntilPeek = calculateTicksUntilPeek(armadilloEntity);
/*     */         } 
/*     */         
/* 193 */         if (m < ArmadilloEntity.State.UNROLLING.getLengthInTicks()) {
/* 194 */           armadilloEntity.playSoundIfNotSilent(SoundEvents.ENTITY_ARMADILLO_UNROLL_START);
/* 195 */           armadilloEntity.setState(ArmadilloEntity.State.UNROLLING);
/*     */         } 
/* 197 */       } else if (state == ArmadilloEntity.State.UNROLLING && m > ArmadilloEntity.State.UNROLLING.getLengthInTicks()) {
/* 198 */         armadilloEntity.setState(ArmadilloEntity.State.SCARED);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     private int calculateTicksUntilPeek(ArmadilloEntity entity) {
/* 204 */       return ArmadilloEntity.State.SCARED.getLengthInTicks() + entity.getRandom().nextBetween(100, 400);
/*     */     }
/*     */     
/*     */     protected boolean shouldRun(ServerWorld serverWorld, ArmadilloEntity armadilloEntity) {
/* 208 */       return armadilloEntity.isOnGround();
/*     */     }
/*     */     
/*     */     protected boolean shouldKeepRunning(ServerWorld serverWorld, ArmadilloEntity armadilloEntity, long l) {
/* 212 */       return armadilloEntity.getState().shouldRunRollUpTask();
/*     */     }
/*     */     
/*     */     protected void run(ServerWorld serverWorld, ArmadilloEntity armadilloEntity, long l) {
/* 216 */       armadilloEntity.startRolling();
/*     */     }
/*     */     
/*     */     protected void finishRunning(ServerWorld serverWorld, ArmadilloEntity armadilloEntity, long l) {
/* 220 */       if (!armadilloEntity.canRollUp())
/* 221 */         armadilloEntity.unroll(); 
/*     */     }
/*     */   }
/*     */   
/*     */   public static class UnrollAndFleeTask
/*     */     extends FleeTask<ArmadilloEntity> {
/*     */     public UnrollAndFleeTask(float f) {
/* 228 */       super(f, entity -> DamageTypeTags.PANIC_ENVIRONMENTAL_CAUSES);
/*     */     }
/*     */     
/*     */     protected void run(ServerWorld serverWorld, ArmadilloEntity armadilloEntity, long l) {
/* 232 */       armadilloEntity.unroll();
/* 233 */       super.run(serverWorld, armadilloEntity, l); } } public static Predicate<ItemStack> getTemptItemPredicate() {
/* 234 */     return stack -> stack.isIn(ItemTags.ARMADILLO_FOOD);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\ArmadilloBrain.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */