/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import java.util.Map;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.Brain;
/*    */ import net.minecraft.entity.ai.brain.EntityLookTarget;
/*    */ import net.minecraft.entity.ai.brain.LookTarget;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.ai.brain.WalkTarget;
/*    */ import net.minecraft.entity.mob.PathAwareEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.Util;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ 
/*    */ public class TemptTask
/*    */   extends MultiTickTask<PathAwareEntity> {
/*    */   public static final int TEMPTATION_COOLDOWN_TICKS = 100;
/*    */   public static final double DEFAULT_STOP_DISTANCE = 2.5D;
/*    */   public static final double LARGE_ENTITY_STOP_DISTANCE = 3.5D;
/*    */   
/*    */   public TemptTask(Function<LivingEntity, Float> speed) {
/* 28 */     this(speed, entity -> Double.valueOf(2.5D));
/*    */   }
/*    */   private final Function<LivingEntity, Float> speed; private final Function<LivingEntity, Double> stopDistanceGetter; private final boolean useEyeHeight;
/*    */   public TemptTask(Function<LivingEntity, Float> speed, Function<LivingEntity, Double> stopDistanceGetter) {
/* 32 */     this(speed, stopDistanceGetter, false);
/*    */   }
/*    */   
/*    */   public TemptTask(Function<LivingEntity, Float> speed, Function<LivingEntity, Double> stopDistanceGetter, boolean useEyeHeight) {
/* 36 */     super((Map<MemoryModuleType<?>, MemoryModuleState>)Util.make(() -> {
/*    */             ImmutableMap.Builder<MemoryModuleType<?>, MemoryModuleState> builder = ImmutableMap.builder();
/*    */             builder.put(MemoryModuleType.LOOK_TARGET, MemoryModuleState.REGISTERED);
/*    */             builder.put(MemoryModuleType.WALK_TARGET, MemoryModuleState.REGISTERED);
/*    */             builder.put(MemoryModuleType.TEMPTATION_COOLDOWN_TICKS, MemoryModuleState.VALUE_ABSENT);
/*    */             builder.put(MemoryModuleType.IS_TEMPTED, MemoryModuleState.VALUE_ABSENT);
/*    */             builder.put(MemoryModuleType.TEMPTING_PLAYER, MemoryModuleState.VALUE_PRESENT);
/*    */             builder.put(MemoryModuleType.BREED_TARGET, MemoryModuleState.VALUE_ABSENT);
/*    */             builder.put(MemoryModuleType.IS_PANICKING, MemoryModuleState.VALUE_ABSENT);
/*    */             return builder.build();
/*    */           }));
/* 47 */     this.speed = speed;
/* 48 */     this.stopDistanceGetter = stopDistanceGetter;
/* 49 */     this.useEyeHeight = useEyeHeight;
/*    */   }
/*    */   
/*    */   protected float getSpeed(PathAwareEntity entity) {
/* 53 */     return ((Float)this.speed.apply(entity)).floatValue();
/*    */   }
/*    */   
/*    */   private Optional<PlayerEntity> getTemptingPlayer(PathAwareEntity entity) {
/* 57 */     return entity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.TEMPTING_PLAYER);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean isTimeLimitExceeded(long time) {
/* 62 */     return false;
/*    */   }
/*    */   
/*    */   protected boolean shouldKeepRunning(ServerWorld serverWorld, PathAwareEntity pathAwareEntity, long l) {
/* 66 */     return (getTemptingPlayer(pathAwareEntity).isPresent() && !pathAwareEntity.getBrain().hasMemoryModule(MemoryModuleType.BREED_TARGET) && !pathAwareEntity.getBrain().hasMemoryModule(MemoryModuleType.IS_PANICKING));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void run(ServerWorld serverWorld, PathAwareEntity pathAwareEntity, long l) {
/* 72 */     pathAwareEntity.getBrain().remember(MemoryModuleType.IS_TEMPTED, Boolean.valueOf(true));
/*    */   }
/*    */   
/*    */   protected void finishRunning(ServerWorld serverWorld, PathAwareEntity pathAwareEntity, long l) {
/* 76 */     Brain<?> brain = pathAwareEntity.getBrain();
/* 77 */     brain.remember(MemoryModuleType.TEMPTATION_COOLDOWN_TICKS, Integer.valueOf(100));
/* 78 */     brain.forget(MemoryModuleType.IS_TEMPTED);
/* 79 */     brain.forget(MemoryModuleType.WALK_TARGET);
/* 80 */     brain.forget(MemoryModuleType.LOOK_TARGET);
/*    */   }
/*    */   
/*    */   protected void keepRunning(ServerWorld serverWorld, PathAwareEntity pathAwareEntity, long l) {
/* 84 */     PlayerEntity playerEntity = getTemptingPlayer(pathAwareEntity).get();
/* 85 */     Brain<?> brain = pathAwareEntity.getBrain();
/* 86 */     brain.remember(MemoryModuleType.LOOK_TARGET, new EntityLookTarget((Entity)playerEntity, true));
/* 87 */     double d = ((Double)this.stopDistanceGetter.apply(pathAwareEntity)).doubleValue();
/* 88 */     if (pathAwareEntity.squaredDistanceTo((Entity)playerEntity) < MathHelper.square(d)) {
/* 89 */       brain.forget(MemoryModuleType.WALK_TARGET);
/*    */     } else {
/* 91 */       brain.remember(MemoryModuleType.WALK_TARGET, new WalkTarget((LookTarget)new EntityLookTarget((Entity)playerEntity, this.useEyeHeight, this.useEyeHeight), getSpeed(pathAwareEntity), 2));
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\TemptTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */