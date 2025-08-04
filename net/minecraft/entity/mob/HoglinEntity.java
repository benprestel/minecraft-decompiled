/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import java.util.Collection;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.sensor.Sensor;
/*     */ import net.minecraft.entity.ai.brain.sensor.SensorType;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.conversion.EntityConversionContext;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.entity.passive.AnimalEntity;
/*     */ import net.minecraft.entity.passive.PassiveEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.network.DebugInfoSender;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.profiler.Profiler;
/*     */ import net.minecraft.util.profiler.Profilers;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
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
/*     */ public class HoglinEntity
/*     */   extends AnimalEntity
/*     */   implements Monster, Hoglin
/*     */ {
/*     */   private static final TrackedData<Boolean> BABY = DataTracker.registerData(HoglinEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final int MAX_HEALTH = 40;
/*     */   private static final float MOVEMENT_SPEED = 0.3F;
/*     */   private static final int ATTACK_KNOCKBACK = 1;
/*     */   private static final float KNOCKBACK_RESISTANCE = 0.6F;
/*     */   private static final int ATTACK_DAMAGE = 6;
/*     */   private static final float BABY_ATTACK_DAMAGE = 0.5F;
/*     */   private static final boolean DEFAULT_IS_IMMUNE_TO_ZOMBIFICATION = false;
/*     */   private static final int DEFAULT_TIME_IN_OVERWORLD = 0;
/*     */   private static final boolean DEFAULT_CANNOT_BE_HUNTED = false;
/*     */   public static final int CONVERSION_TIME = 300;
/*     */   private int movementCooldownTicks;
/*     */   private int timeInOverworld;
/*     */   private boolean cannotBeHunted;
/*     */   protected static final ImmutableList<? extends SensorType<? extends Sensor<? super HoglinEntity>>> SENSOR_TYPES = ImmutableList.of(SensorType.NEAREST_LIVING_ENTITIES, SensorType.NEAREST_PLAYERS, SensorType.NEAREST_ADULT, SensorType.HOGLIN_SPECIFIC_SENSOR);
/*     */   protected static final ImmutableList<? extends MemoryModuleType<?>> MEMORY_MODULE_TYPES = ImmutableList.of(MemoryModuleType.BREED_TARGET, MemoryModuleType.MOBS, MemoryModuleType.VISIBLE_MOBS, MemoryModuleType.NEAREST_VISIBLE_PLAYER, MemoryModuleType.NEAREST_VISIBLE_TARGETABLE_PLAYER, MemoryModuleType.LOOK_TARGET, MemoryModuleType.WALK_TARGET, MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE, MemoryModuleType.PATH, MemoryModuleType.ATTACK_TARGET, MemoryModuleType.ATTACK_COOLING_DOWN, MemoryModuleType.NEAREST_VISIBLE_ADULT_PIGLIN, (Object[])new MemoryModuleType[] { MemoryModuleType.AVOID_TARGET, MemoryModuleType.VISIBLE_ADULT_PIGLIN_COUNT, MemoryModuleType.VISIBLE_ADULT_HOGLIN_COUNT, MemoryModuleType.NEAREST_VISIBLE_ADULT_HOGLINS, MemoryModuleType.NEAREST_VISIBLE_ADULT, MemoryModuleType.NEAREST_REPELLENT, MemoryModuleType.PACIFIED, MemoryModuleType.IS_PANICKING });
/*     */   
/*     */   public HoglinEntity(EntityType<? extends HoglinEntity> entityType, World world) {
/*  94 */     super(entityType, world); this.timeInOverworld = 0; this.cannotBeHunted = false;
/*  95 */     this.experiencePoints = 5;
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public void setTimeInOverworld(int timeInOverworld) {
/* 100 */     this.timeInOverworld = timeInOverworld;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canBeLeashed() {
/* 105 */     return true;
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createHoglinAttributes() {
/* 109 */     return HostileEntity.createHostileAttributes()
/* 110 */       .add(EntityAttributes.MAX_HEALTH, 40.0D)
/* 111 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.30000001192092896D)
/* 112 */       .add(EntityAttributes.KNOCKBACK_RESISTANCE, 0.6000000238418579D)
/* 113 */       .add(EntityAttributes.ATTACK_KNOCKBACK, 1.0D)
/* 114 */       .add(EntityAttributes.ATTACK_DAMAGE, 6.0D);
/*     */   }
/*     */   
/*     */   public boolean tryAttack(ServerWorld world, Entity target) {
/*     */     LivingEntity livingEntity;
/* 119 */     if (target instanceof LivingEntity) { livingEntity = (LivingEntity)target;
/*     */       
/*     */        }
/*     */     
/*     */     else
/*     */     
/*     */     { 
/* 126 */       return false; }
/*     */     
/*     */     this.movementCooldownTicks = 10;
/*     */     getWorld().sendEntityStatus((Entity)this, (byte)4);
/*     */     playSound(SoundEvents.ENTITY_HOGLIN_ATTACK);
/*     */     HoglinBrain.onAttacking(this, livingEntity);
/* 132 */     return Hoglin.tryAttack(world, (LivingEntity)this, livingEntity); } protected void knockback(LivingEntity target) { if (isAdult()) {
/* 133 */       Hoglin.knockback((LivingEntity)this, target);
/*     */     } }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 139 */     boolean bl = super.damage(world, source, amount);
/* 140 */     if (bl) { Entity entity = source.getAttacker(); if (entity instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity;
/* 141 */         HoglinBrain.onAttacked(world, this, livingEntity); }
/*     */        }
/*     */     
/* 144 */     return bl;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Brain.Profile<HoglinEntity> createBrainProfile() {
/* 149 */     return Brain.createProfile((Collection)MEMORY_MODULE_TYPES, (Collection)SENSOR_TYPES);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Brain<?> deserializeBrain(Dynamic<?> dynamic) {
/* 154 */     return HoglinBrain.create(createBrainProfile().deserialize(dynamic));
/*     */   }
/*     */ 
/*     */   
/*     */   public Brain<HoglinEntity> getBrain() {
/* 159 */     return super.getBrain();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void mobTick(ServerWorld world) {
/* 164 */     Profiler profiler = Profilers.get();
/* 165 */     profiler.push("hoglinBrain");
/* 166 */     getBrain().tick(world, (LivingEntity)this);
/* 167 */     profiler.pop();
/* 168 */     HoglinBrain.refreshActivities(this);
/* 169 */     if (canConvert()) {
/* 170 */       this.timeInOverworld++;
/* 171 */       if (this.timeInOverworld > 300) {
/* 172 */         playSound(SoundEvents.ENTITY_HOGLIN_CONVERTED_TO_ZOMBIFIED);
/* 173 */         zombify();
/*     */       } 
/*     */     } else {
/* 176 */       this.timeInOverworld = 0;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/* 182 */     if (this.movementCooldownTicks > 0) {
/* 183 */       this.movementCooldownTicks--;
/*     */     }
/*     */     
/* 186 */     super.tickMovement();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onGrowUp() {
/* 191 */     if (isBaby()) {
/* 192 */       this.experiencePoints = 3;
/* 193 */       getAttributeInstance(EntityAttributes.ATTACK_DAMAGE).setBaseValue(0.5D);
/*     */     } else {
/* 195 */       this.experiencePoints = 5;
/* 196 */       getAttributeInstance(EntityAttributes.ATTACK_DAMAGE).setBaseValue(6.0D);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean canSpawn(EntityType<HoglinEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
/* 201 */     return !world.getBlockState(pos.down()).isOf(Blocks.NETHER_WART_BLOCK);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 207 */     if (world.getRandom().nextFloat() < 0.2F) {
/* 208 */       setBaby(true);
/*     */     }
/*     */     
/* 211 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canImmediatelyDespawn(double distanceSquared) {
/* 216 */     return !isPersistent();
/*     */   }
/*     */ 
/*     */   
/*     */   public float getPathfindingFavor(BlockPos pos, WorldView world) {
/* 221 */     if (HoglinBrain.isWarpedFungusAround(this, pos)) {
/* 222 */       return -1.0F;
/*     */     }
/* 224 */     return world.getBlockState(pos.down()).isOf(Blocks.CRIMSON_NYLIUM) ? 10.0F : 0.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ActionResult interactMob(PlayerEntity player, Hand hand) {
/* 230 */     ActionResult actionResult = super.interactMob(player, hand);
/* 231 */     if (actionResult.isAccepted()) {
/* 232 */       setPersistent();
/*     */     }
/*     */     
/* 235 */     return actionResult;
/*     */   }
/*     */ 
/*     */   
/*     */   public void handleStatus(byte status) {
/* 240 */     if (status == 4) {
/* 241 */       this.movementCooldownTicks = 10;
/* 242 */       playSound(SoundEvents.ENTITY_HOGLIN_ATTACK);
/*     */     } else {
/* 244 */       super.handleStatus(status);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMovementCooldownTicks() {
/* 250 */     return this.movementCooldownTicks;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldDropExperience() {
/* 255 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getExperienceToDrop(ServerWorld world) {
/* 260 */     return this.experiencePoints;
/*     */   }
/*     */   
/*     */   private void zombify() {
/* 264 */     convertTo(EntityType.ZOGLIN, EntityConversionContext.create((MobEntity)this, true, false), zoglin -> zoglin.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 200, 0)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isBreedingItem(ItemStack stack) {
/* 273 */     return stack.isIn(ItemTags.HOGLIN_FOOD);
/*     */   }
/*     */   
/*     */   public boolean isAdult() {
/* 277 */     return !isBaby();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 282 */     super.initDataTracker(builder);
/* 283 */     builder.add(BABY, Boolean.valueOf(false));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 288 */     super.writeCustomData(view);
/* 289 */     view.putBoolean("IsImmuneToZombification", isImmuneToZombification());
/* 290 */     view.putInt("TimeInOverworld", this.timeInOverworld);
/* 291 */     view.putBoolean("CannotBeHunted", this.cannotBeHunted);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 296 */     super.readCustomData(view);
/* 297 */     setImmuneToZombification(view.getBoolean("IsImmuneToZombification", false));
/* 298 */     this.timeInOverworld = view.getInt("TimeInOverworld", 0);
/* 299 */     setCannotBeHunted(view.getBoolean("CannotBeHunted", false));
/*     */   }
/*     */   
/*     */   public void setImmuneToZombification(boolean immuneToZombification) {
/* 303 */     getDataTracker().set(BABY, Boolean.valueOf(immuneToZombification));
/*     */   }
/*     */   
/*     */   private boolean isImmuneToZombification() {
/* 307 */     return ((Boolean)getDataTracker().get(BABY)).booleanValue();
/*     */   }
/*     */   
/*     */   public boolean canConvert() {
/* 311 */     return (!getWorld().getDimension().piglinSafe() && !isImmuneToZombification() && !isAiDisabled());
/*     */   }
/*     */   
/*     */   private void setCannotBeHunted(boolean cannotBeHunted) {
/* 315 */     this.cannotBeHunted = cannotBeHunted;
/*     */   }
/*     */   
/*     */   public boolean canBeHunted() {
/* 319 */     return (isAdult() && !this.cannotBeHunted);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
/* 325 */     HoglinEntity hoglinEntity = (HoglinEntity)EntityType.HOGLIN.create((World)world, SpawnReason.BREEDING);
/* 326 */     if (hoglinEntity != null) {
/* 327 */       hoglinEntity.setPersistent();
/*     */     }
/*     */     
/* 330 */     return (PassiveEntity)hoglinEntity;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canEat() {
/* 335 */     return (!HoglinBrain.isNearPlayer(this) && super.canEat());
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundCategory getSoundCategory() {
/* 340 */     return SoundCategory.HOSTILE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 345 */     return (getWorld()).isClient ? null : HoglinBrain.getSoundEvent(this).orElse(null);
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 350 */     return SoundEvents.ENTITY_HOGLIN_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 355 */     return SoundEvents.ENTITY_HOGLIN_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getSwimSound() {
/* 360 */     return SoundEvents.ENTITY_HOSTILE_SWIM;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getSplashSound() {
/* 365 */     return SoundEvents.ENTITY_HOSTILE_SPLASH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playStepSound(BlockPos pos, BlockState state) {
/* 370 */     playSound(SoundEvents.ENTITY_HOGLIN_STEP, 0.15F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void sendAiDebugData() {
/* 375 */     super.sendAiDebugData();
/* 376 */     DebugInfoSender.sendBrainDebugData((LivingEntity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public LivingEntity getTarget() {
/* 382 */     return getTargetInBrain();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\HoglinEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */