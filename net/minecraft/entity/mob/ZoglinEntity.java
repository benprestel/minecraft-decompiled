/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.brain.Activity;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.LivingTargetCache;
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
/*     */ import net.minecraft.entity.ai.brain.task.StrollTask;
/*     */ import net.minecraft.entity.ai.brain.task.TargetUtil;
/*     */ import net.minecraft.entity.ai.brain.task.TaskTriggerer;
/*     */ import net.minecraft.entity.ai.brain.task.UpdateAttackTargetTask;
/*     */ import net.minecraft.entity.ai.brain.task.UpdateLookControlTask;
/*     */ import net.minecraft.entity.ai.brain.task.WaitTask;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.server.network.DebugInfoSender;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*     */ import net.minecraft.util.profiler.Profiler;
/*     */ import net.minecraft.util.profiler.Profilers;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ZoglinEntity
/*     */   extends HostileEntity
/*     */   implements Hoglin
/*     */ {
/*     */   private static final TrackedData<Boolean> BABY = DataTracker.registerData(ZoglinEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final int field_30514 = 40;
/*     */   private static final int field_30505 = 1;
/*     */   private static final float DEFAULT_KNOCKBACK_RESISTANCE = 0.6F;
/*     */   private static final int DEFAULT_ATTACK_DAMAGE = 6;
/*     */   private static final float BABY_ATTACK_DAMAGE = 0.5F;
/*     */   private static final int ADULT_MELEE_ATTACK_COOLDOWN = 40;
/*     */   private static final int BABY_MELEE_ATTACK_COOLDOWN = 15;
/*     */   private static final int ATTACK_TARGET_DURATION = 200;
/*     */   private static final float DEFAULT_MOVEMENT_SPEED = 0.3F;
/*     */   private static final float field_30513 = 0.4F;
/*     */   private static final boolean DEFAULT_IS_BABY = false;
/*     */   private int movementCooldownTicks;
/*     */   protected static final ImmutableList<? extends SensorType<? extends Sensor<? super ZoglinEntity>>> USED_SENSORS = ImmutableList.of(SensorType.NEAREST_LIVING_ENTITIES, SensorType.NEAREST_PLAYERS);
/*     */   protected static final ImmutableList<? extends MemoryModuleType<?>> USED_MEMORY_MODULES = ImmutableList.of(MemoryModuleType.MOBS, MemoryModuleType.VISIBLE_MOBS, MemoryModuleType.NEAREST_VISIBLE_PLAYER, MemoryModuleType.NEAREST_VISIBLE_TARGETABLE_PLAYER, MemoryModuleType.LOOK_TARGET, MemoryModuleType.WALK_TARGET, MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE, MemoryModuleType.PATH, MemoryModuleType.ATTACK_TARGET, MemoryModuleType.ATTACK_COOLING_DOWN);
/*     */   
/*     */   public ZoglinEntity(EntityType<? extends ZoglinEntity> entityType, World world) {
/*  86 */     super((EntityType)entityType, world);
/*  87 */     this.experiencePoints = 5;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Brain.Profile<ZoglinEntity> createBrainProfile() {
/*  92 */     return Brain.createProfile((Collection)USED_MEMORY_MODULES, (Collection)USED_SENSORS);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Brain<?> deserializeBrain(Dynamic<?> dynamic) {
/*  97 */     Brain<ZoglinEntity> brain = createBrainProfile().deserialize(dynamic);
/*  98 */     addCoreTasks(brain);
/*  99 */     addIdleTasks(brain);
/* 100 */     addFightTasks(brain);
/* 101 */     brain.setCoreActivities((Set)ImmutableSet.of(Activity.CORE));
/* 102 */     brain.setDefaultActivity(Activity.IDLE);
/* 103 */     brain.resetPossibleActivities();
/* 104 */     return brain;
/*     */   }
/*     */   
/*     */   private static void addCoreTasks(Brain<ZoglinEntity> brain) {
/* 108 */     brain.setTaskList(Activity.CORE, 0, ImmutableList.of(new UpdateLookControlTask(45, 90), new MoveToTargetTask()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addIdleTasks(Brain<ZoglinEntity> brain) {
/* 115 */     brain.setTaskList(Activity.IDLE, 10, ImmutableList.of(
/* 116 */           UpdateAttackTargetTask.create((world, target) -> target.getHoglinTarget(world)), 
/* 117 */           LookAtMobWithIntervalTask.follow(8.0F, UniformIntProvider.create(30, 60)), new RandomTask(
/* 118 */             (List)ImmutableList.of(Pair.of(StrollTask.create(0.4F), Integer.valueOf(2)), Pair.of(GoToLookTargetTask.create(0.4F, 3), Integer.valueOf(2)), Pair.of(new WaitTask(30, 60), Integer.valueOf(1))))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addFightTasks(Brain<ZoglinEntity> brain) {
/* 127 */     brain.setTaskList(Activity.FIGHT, 10, ImmutableList.of(
/* 128 */           RangedApproachTask.create(1.0F), 
/* 129 */           TaskTriggerer.runIf(ZoglinEntity::isAdult, MeleeAttackTask.create(40)), 
/* 130 */           TaskTriggerer.runIf(ZoglinEntity::isBaby, MeleeAttackTask.create(15)), 
/* 131 */           ForgetAttackTargetTask.create()), MemoryModuleType.ATTACK_TARGET);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Optional<? extends LivingEntity> getHoglinTarget(ServerWorld world) {
/* 139 */     return ((LivingTargetCache)getBrain().getOptionalRegisteredMemory(MemoryModuleType.VISIBLE_MOBS).orElse(LivingTargetCache.empty())).findFirst(target -> shouldAttack(serverWorld, target));
/*     */   }
/*     */   
/*     */   private boolean shouldAttack(ServerWorld world, LivingEntity target) {
/* 143 */     EntityType<?> entityType = target.getType();
/* 144 */     return (entityType != EntityType.ZOGLIN && entityType != EntityType.CREEPER && Sensor.testAttackableTargetPredicate(world, this, target));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 149 */     super.initDataTracker(builder);
/* 150 */     builder.add(BABY, Boolean.valueOf(false));
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/* 155 */     super.onTrackedDataSet(data);
/* 156 */     if (BABY.equals(data)) {
/* 157 */       calculateDimensions();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 164 */     if (world.getRandom().nextFloat() < 0.2F) {
/* 165 */       setBaby(true);
/*     */     }
/*     */     
/* 168 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createZoglinAttributes() {
/* 172 */     return HostileEntity.createHostileAttributes()
/* 173 */       .add(EntityAttributes.MAX_HEALTH, 40.0D)
/* 174 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.30000001192092896D)
/* 175 */       .add(EntityAttributes.KNOCKBACK_RESISTANCE, 0.6000000238418579D)
/* 176 */       .add(EntityAttributes.ATTACK_KNOCKBACK, 1.0D)
/* 177 */       .add(EntityAttributes.ATTACK_DAMAGE, 6.0D);
/*     */   }
/*     */   
/*     */   public boolean isAdult() {
/* 181 */     return !isBaby();
/*     */   }
/*     */   
/*     */   public boolean tryAttack(ServerWorld world, Entity target) {
/*     */     LivingEntity livingEntity;
/* 186 */     if (target instanceof LivingEntity) { livingEntity = (LivingEntity)target;
/*     */        }
/*     */     
/*     */     else
/*     */     
/*     */     { 
/* 192 */       return false; }
/*     */     
/*     */     this.movementCooldownTicks = 10;
/*     */     world.sendEntityStatus((Entity)this, (byte)4);
/*     */     playSound(SoundEvents.ENTITY_ZOGLIN_ATTACK);
/*     */     return Hoglin.tryAttack(world, this, livingEntity); } public boolean canBeLeashed() {
/* 198 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void knockback(LivingEntity target) {
/* 203 */     if (!isBaby()) {
/* 204 */       Hoglin.knockback(this, target);
/*     */     }
/*     */   }
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/*     */     LivingEntity livingEntity;
/* 210 */     boolean bl = super.damage(world, source, amount);
/* 211 */     if (bl) { Entity entity = source.getAttacker(); if (entity instanceof LivingEntity) { livingEntity = (LivingEntity)entity;
/*     */         
/*     */          }
/*     */       
/*     */       else
/*     */       
/*     */       { 
/* 218 */         return bl; }  } else { return bl; }
/*     */     
/*     */     if (canTarget(livingEntity) && !TargetUtil.isNewTargetTooFar(this, livingEntity, 4.0D))
/*     */       setAttackTarget(livingEntity); 
/*     */     return true; } private void setAttackTarget(LivingEntity entity) {
/* 223 */     this.brain.forget(MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE);
/* 224 */     this.brain.remember(MemoryModuleType.ATTACK_TARGET, entity, 200L);
/*     */   }
/*     */ 
/*     */   
/*     */   public Brain<ZoglinEntity> getBrain() {
/* 229 */     return super.getBrain();
/*     */   }
/*     */   
/*     */   protected void tickBrain() {
/* 233 */     Activity activity = this.brain.getFirstPossibleNonCoreActivity().orElse(null);
/* 234 */     this.brain.resetPossibleActivities((List)ImmutableList.of(Activity.FIGHT, Activity.IDLE));
/* 235 */     Activity activity2 = this.brain.getFirstPossibleNonCoreActivity().orElse(null);
/* 236 */     if (activity2 == Activity.FIGHT && activity != Activity.FIGHT) {
/* 237 */       playAngrySound();
/*     */     }
/*     */     
/* 240 */     setAttacking(this.brain.hasMemoryModule(MemoryModuleType.ATTACK_TARGET));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void mobTick(ServerWorld world) {
/* 245 */     Profiler profiler = Profilers.get();
/* 246 */     profiler.push("zoglinBrain");
/* 247 */     getBrain().tick(world, this);
/* 248 */     profiler.pop();
/* 249 */     tickBrain();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBaby(boolean baby) {
/* 254 */     getDataTracker().set(BABY, Boolean.valueOf(baby));
/* 255 */     if (!(getWorld()).isClient && baby) {
/* 256 */       getAttributeInstance(EntityAttributes.ATTACK_DAMAGE).setBaseValue(0.5D);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isBaby() {
/* 262 */     return ((Boolean)getDataTracker().get(BABY)).booleanValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/* 267 */     if (this.movementCooldownTicks > 0) {
/* 268 */       this.movementCooldownTicks--;
/*     */     }
/*     */     
/* 271 */     super.tickMovement();
/*     */   }
/*     */ 
/*     */   
/*     */   public void handleStatus(byte status) {
/* 276 */     if (status == 4) {
/* 277 */       this.movementCooldownTicks = 10;
/* 278 */       playSound(SoundEvents.ENTITY_ZOGLIN_ATTACK);
/*     */     } else {
/* 280 */       super.handleStatus(status);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMovementCooldownTicks() {
/* 286 */     return this.movementCooldownTicks;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 291 */     if ((getWorld()).isClient) {
/* 292 */       return null;
/*     */     }
/* 294 */     return this.brain.hasMemoryModule(MemoryModuleType.ATTACK_TARGET) ? SoundEvents.ENTITY_ZOGLIN_ANGRY : SoundEvents.ENTITY_ZOGLIN_AMBIENT;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 300 */     return SoundEvents.ENTITY_ZOGLIN_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 305 */     return SoundEvents.ENTITY_ZOGLIN_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playStepSound(BlockPos pos, BlockState state) {
/* 310 */     playSound(SoundEvents.ENTITY_ZOGLIN_STEP, 0.15F, 1.0F);
/*     */   }
/*     */   
/*     */   protected void playAngrySound() {
/* 314 */     playSound(SoundEvents.ENTITY_ZOGLIN_ANGRY);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public LivingEntity getTarget() {
/* 320 */     return getTargetInBrain();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void sendAiDebugData() {
/* 325 */     super.sendAiDebugData();
/* 326 */     DebugInfoSender.sendBrainDebugData(this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 331 */     super.writeCustomData(view);
/* 332 */     view.putBoolean("IsBaby", isBaby());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 337 */     super.readCustomData(view);
/* 338 */     setBaby(view.getBoolean("IsBaby", false));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\ZoglinEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */