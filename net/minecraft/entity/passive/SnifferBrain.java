/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.Activity;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.LookTarget;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.WalkTarget;
/*     */ import net.minecraft.entity.ai.brain.sensor.Sensor;
/*     */ import net.minecraft.entity.ai.brain.sensor.SensorType;
/*     */ import net.minecraft.entity.ai.brain.task.BreedTask;
/*     */ import net.minecraft.entity.ai.brain.task.FleeTask;
/*     */ import net.minecraft.entity.ai.brain.task.GoToLookTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.LookAtMobTask;
/*     */ import net.minecraft.entity.ai.brain.task.MoveToTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.MultiTickTask;
/*     */ import net.minecraft.entity.ai.brain.task.RandomTask;
/*     */ import net.minecraft.entity.ai.brain.task.StayAboveWaterTask;
/*     */ import net.minecraft.entity.ai.brain.task.StrollTask;
/*     */ import net.minecraft.entity.ai.brain.task.TemptTask;
/*     */ import net.minecraft.entity.ai.brain.task.TickCooldownTask;
/*     */ import net.minecraft.entity.ai.brain.task.UpdateLookControlTask;
/*     */ import net.minecraft.entity.ai.brain.task.WaitTask;
/*     */ import net.minecraft.entity.mob.PathAwareEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.Unit;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import org.slf4j.Logger;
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
/*     */ public class SnifferBrain
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final int field_42676 = 6;
/*     */   static final List<SensorType<? extends Sensor<? super SnifferEntity>>> SENSORS = (List<SensorType<? extends Sensor<? super SnifferEntity>>>)ImmutableList.of(SensorType.NEAREST_LIVING_ENTITIES, SensorType.HURT_BY, SensorType.NEAREST_PLAYERS, SensorType.SNIFFER_TEMPTATIONS);
/*     */   static final List<MemoryModuleType<?>> MEMORY_MODULES = (List<MemoryModuleType<?>>)ImmutableList.of(MemoryModuleType.LOOK_TARGET, MemoryModuleType.WALK_TARGET, MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE, MemoryModuleType.PATH, MemoryModuleType.IS_PANICKING, MemoryModuleType.SNIFFER_SNIFFING_TARGET, MemoryModuleType.SNIFFER_DIGGING, MemoryModuleType.SNIFFER_HAPPY, MemoryModuleType.SNIFF_COOLDOWN, MemoryModuleType.SNIFFER_EXPLORED_POSITIONS, MemoryModuleType.VISIBLE_MOBS, MemoryModuleType.BREED_TARGET, (Object[])new MemoryModuleType[] { MemoryModuleType.TEMPTING_PLAYER, MemoryModuleType.TEMPTATION_COOLDOWN_TICKS, MemoryModuleType.IS_TEMPTED });
/*     */   private static final int SNIFF_COOLDOWN_EXPIRY = 9600;
/*     */   private static final float field_42678 = 1.0F;
/*     */   private static final float FLEE_SPEED = 2.0F;
/*     */   private static final float field_42680 = 1.25F;
/*     */   private static final float field_44476 = 1.25F;
/*     */   
/*     */   public static Predicate<ItemStack> getTemptItemPredicate() {
/*  73 */     return stack -> stack.isIn(ItemTags.SNIFFER_FOOD);
/*     */   }
/*     */   
/*     */   protected static Brain<?> create(Brain<SnifferEntity> brain) {
/*  77 */     addCoreActivities(brain);
/*  78 */     addIdleActivities(brain);
/*  79 */     addSniffActivities(brain);
/*  80 */     addDigActivities(brain);
/*  81 */     brain.setCoreActivities(Set.of(Activity.CORE));
/*  82 */     brain.setDefaultActivity(Activity.IDLE);
/*  83 */     brain.resetPossibleActivities();
/*  84 */     return brain;
/*     */   }
/*     */   
/*     */   static SnifferEntity stopDiggingOrSniffing(SnifferEntity sniffer) {
/*  88 */     sniffer.getBrain().forget(MemoryModuleType.SNIFFER_DIGGING);
/*  89 */     sniffer.getBrain().forget(MemoryModuleType.SNIFFER_SNIFFING_TARGET);
/*  90 */     return sniffer.startState(SnifferEntity.State.IDLING);
/*     */   }
/*     */   
/*     */   private static void addCoreActivities(Brain<SnifferEntity> brain) {
/*  94 */     brain.setTaskList(Activity.CORE, 0, ImmutableList.of(new StayAboveWaterTask(0.8F), new FleeTask<SnifferEntity>(2.0F) {
/*     */             protected void run(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) {
/*  96 */               SnifferBrain.stopDiggingOrSniffing(snifferEntity);
/*  97 */               super.run(serverWorld, snifferEntity, l);
/*     */             }
/*     */           }new MoveToTargetTask(500, 700), new TickCooldownTask(MemoryModuleType.TEMPTATION_COOLDOWN_TICKS)));
/*     */   }
/*     */   
/*     */   private static void addSniffActivities(Brain<SnifferEntity> brain) {
/* 103 */     brain.setTaskList(Activity.SNIFF, 
/*     */         
/* 105 */         ImmutableList.of(Pair.of(Integer.valueOf(0), new SearchingTask())), 
/* 106 */         Set.of(
/* 107 */           Pair.of(MemoryModuleType.IS_PANICKING, MemoryModuleState.VALUE_ABSENT), 
/* 108 */           Pair.of(MemoryModuleType.SNIFFER_SNIFFING_TARGET, MemoryModuleState.VALUE_PRESENT), 
/* 109 */           Pair.of(MemoryModuleType.WALK_TARGET, MemoryModuleState.VALUE_PRESENT)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addDigActivities(Brain<SnifferEntity> brain) {
/* 115 */     brain.setTaskList(Activity.DIG, 
/*     */         
/* 117 */         ImmutableList.of(Pair.of(Integer.valueOf(0), new DiggingTask(160, 180)), Pair.of(Integer.valueOf(0), new FinishDiggingTask(40))), 
/* 118 */         Set.of(
/* 119 */           Pair.of(MemoryModuleType.IS_PANICKING, MemoryModuleState.VALUE_ABSENT), 
/* 120 */           Pair.of(MemoryModuleType.WALK_TARGET, MemoryModuleState.VALUE_ABSENT), 
/* 121 */           Pair.of(MemoryModuleType.SNIFFER_DIGGING, MemoryModuleState.VALUE_PRESENT)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addIdleActivities(Brain<SnifferEntity> brain) {
/* 127 */     brain.setTaskList(Activity.IDLE, ImmutableList.of(
/*     */ 
/*     */           
/* 130 */           Pair.of(Integer.valueOf(0), new BreedTask(EntityType.SNIFFER)
/*     */             {
/*     */               protected void run(ServerWorld serverWorld, AnimalEntity animalEntity, long l) {
/* 133 */                 SnifferBrain.stopDiggingOrSniffing((SnifferEntity)animalEntity);
/* 134 */                 super.run(serverWorld, animalEntity, l);
/*     */               }
/* 137 */             }), Pair.of(Integer.valueOf(1), new TemptTask(sniffer -> Float.valueOf(1.25F), sniffer -> Double.valueOf(sniffer.isBaby() ? 2.5D : 3.5D))
/*     */             {
/*     */               protected void run(ServerWorld serverWorld, PathAwareEntity pathAwareEntity, long l) {
/* 140 */                 SnifferBrain.stopDiggingOrSniffing((SnifferEntity)pathAwareEntity);
/* 141 */                 super.run(serverWorld, pathAwareEntity, l);
/*     */               }
/* 144 */             }), Pair.of(Integer.valueOf(2), new UpdateLookControlTask(45, 90)), 
/* 145 */           Pair.of(Integer.valueOf(3), new FeelHappyTask(40, 100)), 
/*     */ 
/*     */ 
/*     */           
/* 149 */           Pair.of(Integer.valueOf(4), new RandomTask((List)ImmutableList.of(
/* 150 */                 Pair.of(GoToLookTargetTask.create(1.0F, 3), Integer.valueOf(2)), 
/* 151 */                 Pair.of(new ScentingTask(40, 80), Integer.valueOf(1)), 
/* 152 */                 Pair.of(new SniffingTask(40, 80), Integer.valueOf(1)), 
/* 153 */                 Pair.of(LookAtMobTask.create(EntityType.PLAYER, 6.0F), Integer.valueOf(1)), 
/* 154 */                 Pair.of(StrollTask.create(1.0F), Integer.valueOf(1)), 
/* 155 */                 Pair.of(new WaitTask(5, 20), Integer.valueOf(2)))))), 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 160 */         Set.of(Pair.of(MemoryModuleType.SNIFFER_DIGGING, MemoryModuleState.VALUE_ABSENT)));
/*     */   }
/*     */ 
/*     */   
/*     */   static void updateActivities(SnifferEntity sniffer) {
/* 165 */     sniffer.getBrain().resetPossibleActivities((List)ImmutableList.of(Activity.DIG, Activity.SNIFF, Activity.IDLE));
/*     */   }
/*     */   
/*     */   private static class DiggingTask
/*     */     extends MultiTickTask<SnifferEntity>
/*     */   {
/*     */     DiggingTask(int minRunTime, int maxRunTime) {
/* 172 */       super(Map.of(MemoryModuleType.IS_PANICKING, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.WALK_TARGET, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.SNIFFER_DIGGING, MemoryModuleState.VALUE_PRESENT, MemoryModuleType.SNIFF_COOLDOWN, MemoryModuleState.VALUE_ABSENT), minRunTime, maxRunTime);
/*     */     }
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
/*     */     protected boolean shouldRun(ServerWorld serverWorld, SnifferEntity snifferEntity) {
/* 187 */       return snifferEntity.canTryToDig();
/*     */     }
/*     */     
/*     */     protected boolean shouldKeepRunning(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) {
/* 191 */       return (snifferEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.SNIFFER_DIGGING).isPresent() && snifferEntity.canDig() && !snifferEntity.isInLove());
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void run(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) {
/* 197 */       snifferEntity.startState(SnifferEntity.State.DIGGING);
/*     */     }
/*     */     
/*     */     protected void finishRunning(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) {
/* 201 */       boolean bl = isTimeLimitExceeded(l);
/* 202 */       if (bl) {
/* 203 */         snifferEntity.getBrain().remember(MemoryModuleType.SNIFF_COOLDOWN, Unit.INSTANCE, 9600L);
/*     */       } else {
/* 205 */         SnifferBrain.stopDiggingOrSniffing(snifferEntity);
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private static class FeelHappyTask extends MultiTickTask<SnifferEntity> {
/*     */     FeelHappyTask(int minRunTime, int maxRunTime) {
/* 212 */       super(Map.of(MemoryModuleType.SNIFFER_HAPPY, MemoryModuleState.VALUE_PRESENT), minRunTime, maxRunTime);
/*     */     }
/*     */     
/*     */     protected boolean shouldKeepRunning(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) {
/* 216 */       return true;
/*     */     }
/*     */     
/*     */     protected void run(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) {
/* 220 */       snifferEntity.startState(SnifferEntity.State.FEELING_HAPPY);
/*     */     }
/*     */     
/*     */     protected void finishRunning(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) {
/* 224 */       snifferEntity.startState(SnifferEntity.State.IDLING);
/* 225 */       snifferEntity.getBrain().forget(MemoryModuleType.SNIFFER_HAPPY);
/*     */     }
/*     */   }
/*     */   
/*     */   private static class FinishDiggingTask
/*     */     extends MultiTickTask<SnifferEntity>
/*     */   {
/*     */     FinishDiggingTask(int runTime) {
/* 233 */       super(Map.of(MemoryModuleType.IS_PANICKING, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.WALK_TARGET, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.SNIFFER_DIGGING, MemoryModuleState.VALUE_PRESENT, MemoryModuleType.SNIFF_COOLDOWN, MemoryModuleState.VALUE_PRESENT), runTime, runTime);
/*     */     }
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
/*     */     protected boolean shouldRun(ServerWorld serverWorld, SnifferEntity snifferEntity) {
/* 248 */       return true;
/*     */     }
/*     */     
/*     */     protected boolean shouldKeepRunning(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) {
/* 252 */       return snifferEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.SNIFFER_DIGGING).isPresent();
/*     */     }
/*     */     
/*     */     protected void run(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) {
/* 256 */       snifferEntity.startState(SnifferEntity.State.RISING);
/*     */     }
/*     */     
/*     */     protected void finishRunning(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) {
/* 260 */       boolean bl = isTimeLimitExceeded(l);
/* 261 */       snifferEntity.startState(SnifferEntity.State.IDLING).finishDigging(bl);
/* 262 */       snifferEntity.getBrain().forget(MemoryModuleType.SNIFFER_DIGGING);
/* 263 */       snifferEntity.getBrain().remember(MemoryModuleType.SNIFFER_HAPPY, Boolean.valueOf(true));
/*     */     }
/*     */   }
/*     */   
/*     */   private static class ScentingTask
/*     */     extends MultiTickTask<SnifferEntity>
/*     */   {
/*     */     ScentingTask(int minRunTime, int maxRunTime) {
/* 271 */       super(Map.of(MemoryModuleType.IS_PANICKING, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.SNIFFER_DIGGING, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.SNIFFER_SNIFFING_TARGET, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.SNIFFER_HAPPY, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.BREED_TARGET, MemoryModuleState.VALUE_ABSENT), minRunTime, maxRunTime);
/*     */     }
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
/*     */     protected boolean shouldRun(ServerWorld serverWorld, SnifferEntity snifferEntity) {
/* 288 */       return !snifferEntity.isTempted();
/*     */     }
/*     */     
/*     */     protected boolean shouldKeepRunning(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) {
/* 292 */       return true;
/*     */     }
/*     */     
/*     */     protected void run(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) {
/* 296 */       snifferEntity.startState(SnifferEntity.State.SCENTING);
/*     */     }
/*     */     
/*     */     protected void finishRunning(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) {
/* 300 */       snifferEntity.startState(SnifferEntity.State.IDLING);
/*     */     }
/*     */   }
/*     */   
/*     */   private static class SearchingTask
/*     */     extends MultiTickTask<SnifferEntity>
/*     */   {
/*     */     SearchingTask() {
/* 308 */       super(Map.of(MemoryModuleType.WALK_TARGET, MemoryModuleState.VALUE_PRESENT, MemoryModuleType.IS_PANICKING, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.SNIFFER_SNIFFING_TARGET, MemoryModuleState.VALUE_PRESENT), 600);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     protected boolean shouldRun(ServerWorld serverWorld, SnifferEntity snifferEntity) {
/* 320 */       return snifferEntity.canTryToDig();
/*     */     }
/*     */     
/*     */     protected boolean shouldKeepRunning(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) {
/* 324 */       if (!snifferEntity.canTryToDig()) {
/* 325 */         snifferEntity.startState(SnifferEntity.State.IDLING);
/* 326 */         return false;
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 331 */       Optional<BlockPos> optional = snifferEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.WALK_TARGET).map(WalkTarget::getLookTarget).map(LookTarget::getBlockPos);
/* 332 */       Optional<BlockPos> optional2 = snifferEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.SNIFFER_SNIFFING_TARGET);
/* 333 */       return (optional.isEmpty() || optional2.isEmpty()) ? false : ((BlockPos)optional2.get()).equals(optional.get());
/*     */     }
/*     */ 
/*     */     
/*     */     protected void run(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) {
/* 338 */       snifferEntity.startState(SnifferEntity.State.SEARCHING);
/*     */     }
/*     */     
/*     */     protected void finishRunning(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) {
/* 342 */       if (snifferEntity.canDig() && snifferEntity.canTryToDig()) {
/* 343 */         snifferEntity.getBrain().remember(MemoryModuleType.SNIFFER_DIGGING, Boolean.valueOf(true));
/*     */       }
/*     */       
/* 346 */       snifferEntity.getBrain().forget(MemoryModuleType.WALK_TARGET);
/* 347 */       snifferEntity.getBrain().forget(MemoryModuleType.SNIFFER_SNIFFING_TARGET);
/*     */     }
/*     */   }
/*     */   
/*     */   private static class SniffingTask
/*     */     extends MultiTickTask<SnifferEntity>
/*     */   {
/*     */     SniffingTask(int minRunTime, int maxRunTime) {
/* 355 */       super(Map.of(MemoryModuleType.WALK_TARGET, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.SNIFFER_SNIFFING_TARGET, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.SNIFF_COOLDOWN, MemoryModuleState.VALUE_ABSENT), minRunTime, maxRunTime);
/*     */     }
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
/*     */     protected boolean shouldRun(ServerWorld serverWorld, SnifferEntity snifferEntity) {
/* 368 */       return (!snifferEntity.isBaby() && snifferEntity.canTryToDig());
/*     */     }
/*     */     
/*     */     protected boolean shouldKeepRunning(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) {
/* 372 */       return snifferEntity.canTryToDig();
/*     */     }
/*     */     
/*     */     protected void run(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) {
/* 376 */       snifferEntity.startState(SnifferEntity.State.SNIFFING);
/*     */     }
/*     */     
/*     */     protected void finishRunning(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) {
/* 380 */       boolean bl = isTimeLimitExceeded(l);
/* 381 */       snifferEntity.startState(SnifferEntity.State.IDLING);
/* 382 */       if (bl)
/* 383 */         snifferEntity.findSniffingTargetPos().ifPresent(pos -> {
/*     */               snifferEntity.getBrain().remember(MemoryModuleType.SNIFFER_SNIFFING_TARGET, pos);
/*     */               snifferEntity.getBrain().remember(MemoryModuleType.WALK_TARGET, new WalkTarget(pos, 1.25F, 0));
/*     */             }); 
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\SnifferBrain.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */