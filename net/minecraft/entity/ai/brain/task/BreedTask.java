/*     */ package net.minecraft.entity.ai.brain.task;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.LivingTargetCache;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.passive.AnimalEntity;
/*     */ import net.minecraft.entity.passive.PassiveEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ 
/*     */ public class BreedTask extends MultiTickTask<AnimalEntity> {
/*     */   private static final int MAX_RANGE = 3;
/*     */   private static final int MIN_BREED_TIME = 60;
/*     */   private static final int RUN_TIME = 110;
/*     */   private final EntityType<? extends AnimalEntity> targetType;
/*     */   
/*     */   public BreedTask(EntityType<? extends AnimalEntity> targetType) {
/*  25 */     this(targetType, 1.0F, 2);
/*     */   }
/*     */   private final float speed; private final int approachDistance; private static final int DEFAULT_APPROACH_DISTANCE = 2; private long breedTime;
/*     */   public BreedTask(EntityType<? extends AnimalEntity> targetType, float speed, int approachDistance) {
/*  29 */     super(
/*  30 */         (Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(MemoryModuleType.VISIBLE_MOBS, MemoryModuleState.VALUE_PRESENT, MemoryModuleType.BREED_TARGET, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.WALK_TARGET, MemoryModuleState.REGISTERED, MemoryModuleType.LOOK_TARGET, MemoryModuleState.REGISTERED, MemoryModuleType.IS_PANICKING, MemoryModuleState.VALUE_ABSENT), 110);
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
/*  44 */     this.targetType = targetType;
/*  45 */     this.speed = speed;
/*  46 */     this.approachDistance = approachDistance;
/*     */   }
/*     */   
/*     */   protected boolean shouldRun(ServerWorld serverWorld, AnimalEntity animalEntity) {
/*  50 */     return (animalEntity.isInLove() && findBreedTarget(animalEntity).isPresent());
/*     */   }
/*     */   
/*     */   protected void run(ServerWorld serverWorld, AnimalEntity animalEntity, long l) {
/*  54 */     AnimalEntity animalEntity2 = findBreedTarget(animalEntity).get();
/*  55 */     animalEntity.getBrain().remember(MemoryModuleType.BREED_TARGET, animalEntity2);
/*  56 */     animalEntity2.getBrain().remember(MemoryModuleType.BREED_TARGET, animalEntity);
/*  57 */     TargetUtil.lookAtAndWalkTowardsEachOther((LivingEntity)animalEntity, (LivingEntity)animalEntity2, this.speed, this.approachDistance);
/*  58 */     int i = 60 + animalEntity.getRandom().nextInt(50);
/*  59 */     this.breedTime = l + i;
/*     */   }
/*     */   
/*     */   protected boolean shouldKeepRunning(ServerWorld serverWorld, AnimalEntity animalEntity, long l) {
/*  63 */     if (!hasBreedTarget(animalEntity)) {
/*  64 */       return false;
/*     */     }
/*  66 */     AnimalEntity animalEntity2 = getBreedTarget(animalEntity);
/*  67 */     return (animalEntity2.isAlive() && animalEntity
/*  68 */       .canBreedWith(animalEntity2) && 
/*  69 */       TargetUtil.canSee(animalEntity.getBrain(), (LivingEntity)animalEntity2) && l <= this.breedTime && 
/*     */       
/*  71 */       !animalEntity.isPanicking() && !animalEntity2.isPanicking());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void keepRunning(ServerWorld serverWorld, AnimalEntity animalEntity, long l) {
/*  77 */     AnimalEntity animalEntity2 = getBreedTarget(animalEntity);
/*  78 */     TargetUtil.lookAtAndWalkTowardsEachOther((LivingEntity)animalEntity, (LivingEntity)animalEntity2, this.speed, this.approachDistance);
/*  79 */     if (!animalEntity.isInRange((Entity)animalEntity2, 3.0D))
/*  80 */       return;  if (l >= this.breedTime) {
/*  81 */       animalEntity.breed(serverWorld, animalEntity2);
/*  82 */       animalEntity.getBrain().forget(MemoryModuleType.BREED_TARGET);
/*  83 */       animalEntity2.getBrain().forget(MemoryModuleType.BREED_TARGET);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void finishRunning(ServerWorld serverWorld, AnimalEntity animalEntity, long l) {
/*  89 */     animalEntity.getBrain().forget(MemoryModuleType.BREED_TARGET);
/*  90 */     animalEntity.getBrain().forget(MemoryModuleType.WALK_TARGET);
/*  91 */     animalEntity.getBrain().forget(MemoryModuleType.LOOK_TARGET);
/*  92 */     this.breedTime = 0L;
/*     */   }
/*     */   
/*     */   private AnimalEntity getBreedTarget(AnimalEntity animal) {
/*  96 */     return animal.getBrain().getOptionalRegisteredMemory(MemoryModuleType.BREED_TARGET).get();
/*     */   }
/*     */   
/*     */   private boolean hasBreedTarget(AnimalEntity animal) {
/* 100 */     Brain<?> brain = animal.getBrain();
/* 101 */     return (brain.hasMemoryModule(MemoryModuleType.BREED_TARGET) && ((PassiveEntity)brain
/* 102 */       .getOptionalRegisteredMemory(MemoryModuleType.BREED_TARGET).get()).getType() == this.targetType);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Optional<? extends AnimalEntity> findBreedTarget(AnimalEntity animal) {
/* 113 */     Objects.requireNonNull(AnimalEntity.class); return ((LivingTargetCache)animal.getBrain().getOptionalRegisteredMemory(MemoryModuleType.VISIBLE_MOBS).get()).findFirst(entity -> { // Byte code:
/*     */           //   0: aload_2
/*     */           //   1: invokevirtual getType : ()Lnet/minecraft/entity/EntityType;
/*     */           //   4: aload_0
/*     */           //   5: getfield targetType : Lnet/minecraft/entity/EntityType;
/*     */           //   8: if_acmpne -> 42
/*     */           //   11: aload_2
/*     */           //   12: instanceof net/minecraft/entity/passive/AnimalEntity
/*     */           //   15: ifeq -> 42
/*     */           //   18: aload_2
/*     */           //   19: checkcast net/minecraft/entity/passive/AnimalEntity
/*     */           //   22: astore_3
/*     */           //   23: aload_1
/*     */           //   24: aload_3
/*     */           //   25: invokevirtual canBreedWith : (Lnet/minecraft/entity/passive/AnimalEntity;)Z
/*     */           //   28: ifeq -> 42
/*     */           //   31: aload_3
/*     */           //   32: invokevirtual isPanicking : ()Z
/*     */           //   35: ifne -> 42
/*     */           //   38: iconst_1
/*     */           //   39: goto -> 43
/*     */           //   42: iconst_0
/*     */           //   43: ireturn
/*     */           // Line number table:
/*     */           //   Java source line number -> byte code offset
/*     */           //   #110	-> 0
/*     */           //   #108	-> 1
/*     */           //   #110	-> 25
/*     */           // Local variable table:
/*     */           //   start	length	slot	name	descriptor
/*     */           //   0	44	0	this	Lnet/minecraft/entity/ai/brain/task/BreedTask;
/*     */           //   0	44	1	animalEntity	Lnet/minecraft/entity/passive/AnimalEntity;
/*     */           //   0	44	2	entity	Lnet/minecraft/entity/LivingEntity;
/* 113 */           //   23	19	3	animalEntity2	Lnet/minecraft/entity/passive/AnimalEntity; }).map(AnimalEntity.class::cast);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\BreedTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */