/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.function.IntFunction;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.NbtComponent;
/*     */ import net.minecraft.entity.Bucketable;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.MovementType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.sensor.Sensor;
/*     */ import net.minecraft.entity.ai.brain.sensor.SensorType;
/*     */ import net.minecraft.entity.ai.control.AquaticMoveControl;
/*     */ import net.minecraft.entity.ai.control.LookControl;
/*     */ import net.minecraft.entity.ai.control.MoveControl;
/*     */ import net.minecraft.entity.ai.control.YawAdjustingLookControl;
/*     */ import net.minecraft.entity.ai.pathing.AmphibiousSwimNavigation;
/*     */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeType;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.ItemUsage;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.network.DebugInfoSender;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.InterpolatedFlipFlop;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.function.ValueLists;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.profiler.Profiler;
/*     */ import net.minecraft.util.profiler.Profilers;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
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
/*     */ public class AxolotlEntity
/*     */   extends AnimalEntity
/*     */   implements Bucketable
/*     */ {
/*     */   public static final int PLAY_DEAD_TICKS = 200;
/*     */   private static final int field_52482 = 10;
/*     */   protected static final ImmutableList<? extends SensorType<? extends Sensor<? super AxolotlEntity>>> SENSORS = ImmutableList.of(SensorType.NEAREST_LIVING_ENTITIES, SensorType.NEAREST_ADULT, SensorType.HURT_BY, SensorType.AXOLOTL_ATTACKABLES, SensorType.AXOLOTL_TEMPTATIONS);
/*     */   protected static final ImmutableList<? extends MemoryModuleType<?>> MEMORY_MODULES = ImmutableList.of(MemoryModuleType.BREED_TARGET, MemoryModuleType.MOBS, MemoryModuleType.VISIBLE_MOBS, MemoryModuleType.NEAREST_VISIBLE_PLAYER, MemoryModuleType.NEAREST_VISIBLE_TARGETABLE_PLAYER, MemoryModuleType.LOOK_TARGET, MemoryModuleType.WALK_TARGET, MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE, MemoryModuleType.PATH, MemoryModuleType.ATTACK_TARGET, MemoryModuleType.ATTACK_COOLING_DOWN, MemoryModuleType.NEAREST_VISIBLE_ADULT, (Object[])new MemoryModuleType[] { MemoryModuleType.HURT_BY_ENTITY, MemoryModuleType.PLAY_DEAD_TICKS, MemoryModuleType.NEAREST_ATTACKABLE, MemoryModuleType.TEMPTING_PLAYER, MemoryModuleType.TEMPTATION_COOLDOWN_TICKS, MemoryModuleType.IS_TEMPTED, MemoryModuleType.HAS_HUNTING_COOLDOWN, MemoryModuleType.IS_PANICKING });
/*     */   private static final TrackedData<Integer> VARIANT = DataTracker.registerData(AxolotlEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   private static final TrackedData<Boolean> PLAYING_DEAD = DataTracker.registerData(AxolotlEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final TrackedData<Boolean> FROM_BUCKET = DataTracker.registerData(AxolotlEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   public static final double BUFF_RANGE = 20.0D;
/*     */   public static final int BLUE_BABY_CHANCE = 1200;
/*     */   private static final int MAX_AIR = 6000;
/*     */   public static final String VARIANT_KEY = "Variant";
/*     */   private static final int HYDRATION_BY_POTION = 1800;
/*     */   private static final int MAX_REGENERATION_BUFF_DURATION = 2400;
/*     */   private static final boolean DEFAULT_FROM_BUCKET = false;
/*     */   public final InterpolatedFlipFlop playingDeadFf;
/*     */   public final InterpolatedFlipFlop inWaterFf;
/*     */   public final InterpolatedFlipFlop onGroundFf;
/*     */   public final InterpolatedFlipFlop isMovingFf;
/*     */   private static final int BUFF_DURATION = 100;
/*     */   
/*     */   public AxolotlEntity(EntityType<? extends AxolotlEntity> entityType, World world) {
/* 150 */     super((EntityType)entityType, world); this.playingDeadFf = new InterpolatedFlipFlop(10, MathHelper::easeInOutSine); this.inWaterFf = new InterpolatedFlipFlop(10, MathHelper::easeInOutSine); this.onGroundFf = new InterpolatedFlipFlop(10, MathHelper::easeInOutSine); this.isMovingFf = new InterpolatedFlipFlop(10, MathHelper::easeInOutSine);
/* 151 */     setPathfindingPenalty(PathNodeType.WATER, 0.0F);
/* 152 */     this.moveControl = (MoveControl)new AxolotlMoveControl(this);
/* 153 */     this.lookControl = (LookControl)new AxolotlLookControl(this, this, 20);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getPathfindingFavor(BlockPos pos, WorldView world) {
/* 158 */     return 0.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 163 */     super.initDataTracker(builder);
/* 164 */     builder.add(VARIANT, Integer.valueOf(0));
/* 165 */     builder.add(PLAYING_DEAD, Boolean.valueOf(false));
/* 166 */     builder.add(FROM_BUCKET, Boolean.valueOf(false));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 171 */     super.writeCustomData(view);
/* 172 */     view.put("Variant", Variant.INDEX_CODEC, getVariant());
/* 173 */     view.putBoolean("FromBucket", isFromBucket());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 178 */     super.readCustomData(view);
/* 179 */     setVariant(view.read("Variant", Variant.INDEX_CODEC).orElse(Variant.DEFAULT));
/* 180 */     setFromBucket(view.getBoolean("FromBucket", false));
/*     */   }
/*     */ 
/*     */   
/*     */   public void playAmbientSound() {
/* 185 */     if (isPlayingDead())
/* 186 */       return;  super.playAmbientSound();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 192 */     boolean bl = false;
/* 193 */     if (spawnReason == SpawnReason.BUCKET) {
/* 194 */       return entityData;
/*     */     }
/* 196 */     Random random = world.getRandom();
/* 197 */     if (entityData instanceof AxolotlData) {
/* 198 */       if (((AxolotlData)entityData).getSpawnedCount() >= 2) {
/* 199 */         bl = true;
/*     */       }
/*     */     } else {
/* 202 */       entityData = new AxolotlData(new Variant[] { Variant.getRandomNatural(random), Variant.getRandomNatural(random) });
/*     */     } 
/*     */     
/* 205 */     setVariant(((AxolotlData)entityData).getRandomVariant(random));
/* 206 */     if (bl) {
/* 207 */       setBreedingAge(-24000);
/*     */     }
/*     */     
/* 210 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void baseTick() {
/* 216 */     int i = getAir();
/* 217 */     super.baseTick();
/* 218 */     if (!isAiDisabled()) { World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 219 */         tickAir(serverWorld, i); }
/*     */        }
/*     */     
/* 222 */     if (getWorld().isClient()) {
/* 223 */       tickClient();
/*     */     }
/*     */   }
/*     */   
/*     */   private void tickClient() {
/*     */     State state;
/* 229 */     if (isPlayingDead()) {
/* 230 */       state = State.PLAYING_DEAD;
/* 231 */     } else if (isTouchingWater()) {
/* 232 */       state = State.IN_WATER;
/* 233 */     } else if (isOnGround()) {
/* 234 */       state = State.ON_GROUND;
/*     */     } else {
/* 236 */       state = State.IN_AIR;
/*     */     } 
/*     */     
/* 239 */     this.playingDeadFf.tick((state == State.PLAYING_DEAD));
/* 240 */     this.inWaterFf.tick((state == State.IN_WATER));
/* 241 */     this.onGroundFf.tick((state == State.ON_GROUND));
/* 242 */     boolean bl = (this.limbAnimator.isLimbMoving() || getPitch() != this.lastPitch || getYaw() != this.lastYaw);
/* 243 */     this.isMovingFf.tick(bl);
/*     */   }
/*     */   
/*     */   protected void tickAir(ServerWorld world, int air) {
/* 247 */     if (isAlive() && !isTouchingWaterOrRain()) {
/* 248 */       setAir(air - 1);
/* 249 */       if (getAir() == -20) {
/* 250 */         setAir(0);
/* 251 */         damage(world, getDamageSources().dryOut(), 2.0F);
/*     */       } 
/*     */     } else {
/* 254 */       setAir(getMaxAir());
/*     */     } 
/*     */   }
/*     */   
/*     */   public void hydrateFromPotion() {
/* 259 */     int i = getAir() + 1800;
/* 260 */     setAir(Math.min(i, getMaxAir()));
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxAir() {
/* 265 */     return 6000;
/*     */   }
/*     */   
/*     */   public Variant getVariant() {
/* 269 */     return Variant.byIndex(((Integer)this.dataTracker.get(VARIANT)).intValue());
/*     */   }
/*     */   
/*     */   private void setVariant(Variant variant) {
/* 273 */     this.dataTracker.set(VARIANT, Integer.valueOf(variant.getIndex()));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T> T get(ComponentType<? extends T> type) {
/* 279 */     return (T)((type == DataComponentTypes.AXOLOTL_VARIANT) ? castComponentValue(type, getVariant()) : super.get(type));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void copyComponentsFrom(ComponentsAccess from) {
/* 284 */     copyComponentFrom(from, DataComponentTypes.AXOLOTL_VARIANT);
/* 285 */     super.copyComponentsFrom(from);
/*     */   }
/*     */ 
/*     */   
/*     */   protected <T> boolean setApplicableComponent(ComponentType<T> type, T value) {
/* 290 */     if (type == DataComponentTypes.AXOLOTL_VARIANT) {
/* 291 */       setVariant((Variant)castComponentValue(DataComponentTypes.AXOLOTL_VARIANT, value));
/* 292 */       return true;
/*     */     } 
/* 294 */     return super.setApplicableComponent(type, value);
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean shouldBabyBeDifferent(Random random) {
/* 299 */     return (random.nextInt(1200) == 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canSpawn(WorldView world) {
/* 304 */     return world.doesNotIntersectEntities((Entity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isPushedByFluids() {
/* 309 */     return false;
/*     */   }
/*     */   
/*     */   public void setPlayingDead(boolean playingDead) {
/* 313 */     this.dataTracker.set(PLAYING_DEAD, Boolean.valueOf(playingDead));
/*     */   }
/*     */   
/*     */   public boolean isPlayingDead() {
/* 317 */     return ((Boolean)this.dataTracker.get(PLAYING_DEAD)).booleanValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isFromBucket() {
/* 322 */     return ((Boolean)this.dataTracker.get(FROM_BUCKET)).booleanValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setFromBucket(boolean fromBucket) {
/* 327 */     this.dataTracker.set(FROM_BUCKET, Boolean.valueOf(fromBucket));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
/* 333 */     AxolotlEntity axolotlEntity = (AxolotlEntity)EntityType.AXOLOTL.create((World)world, SpawnReason.BREEDING);
/* 334 */     if (axolotlEntity != null) {
/*     */       Variant variant;
/* 336 */       if (shouldBabyBeDifferent(this.random)) {
/* 337 */         variant = Variant.getRandomUnnatural(this.random);
/*     */       } else {
/* 339 */         variant = this.random.nextBoolean() ? getVariant() : ((AxolotlEntity)entity).getVariant();
/*     */       } 
/*     */       
/* 342 */       axolotlEntity.setVariant(variant);
/* 343 */       axolotlEntity.setPersistent();
/*     */     } 
/*     */     
/* 346 */     return axolotlEntity;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isBreedingItem(ItemStack stack) {
/* 351 */     return stack.isIn(ItemTags.AXOLOTL_FOOD);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canBeLeashed() {
/* 356 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void mobTick(ServerWorld world) {
/* 361 */     Profiler profiler = Profilers.get();
/* 362 */     profiler.push("axolotlBrain");
/* 363 */     getBrain().tick(world, (LivingEntity)this);
/* 364 */     profiler.pop();
/* 365 */     profiler.push("axolotlActivityUpdate");
/* 366 */     AxolotlBrain.updateActivities(this);
/* 367 */     profiler.pop();
/* 368 */     if (!isAiDisabled()) {
/* 369 */       Optional<Integer> optional = getBrain().getOptionalRegisteredMemory(MemoryModuleType.PLAY_DEAD_TICKS);
/* 370 */       setPlayingDead((optional.isPresent() && ((Integer)optional.get()).intValue() > 0));
/*     */     } 
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createAxolotlAttributes() {
/* 375 */     return AnimalEntity.createAnimalAttributes()
/* 376 */       .add(EntityAttributes.MAX_HEALTH, 14.0D)
/* 377 */       .add(EntityAttributes.MOVEMENT_SPEED, 1.0D)
/* 378 */       .add(EntityAttributes.ATTACK_DAMAGE, 2.0D)
/* 379 */       .add(EntityAttributes.STEP_HEIGHT, 1.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected EntityNavigation createNavigation(World world) {
/* 384 */     return (EntityNavigation)new AmphibiousSwimNavigation((MobEntity)this, world);
/*     */   }
/*     */ 
/*     */   
/*     */   public void playAttackSound() {
/* 389 */     playSound(SoundEvents.ENTITY_AXOLOTL_ATTACK, 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 394 */     float f = getHealth();
/* 395 */     if (!isAiDisabled() && 
/* 396 */       (getWorld()).random.nextInt(3) == 0 && (
/* 397 */       (getWorld()).random.nextInt(3) < amount || f / getMaxHealth() < 0.5F) && amount < f && 
/*     */       
/* 399 */       isTouchingWater() && (source
/* 400 */       .getAttacker() != null || source.getSource() != null) && 
/* 401 */       !isPlayingDead()) {
/* 402 */       this.brain.remember(MemoryModuleType.PLAY_DEAD_TICKS, Integer.valueOf(200));
/*     */     }
/*     */     
/* 405 */     return super.damage(world, source, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxLookPitchChange() {
/* 410 */     return 1;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxHeadRotation() {
/* 415 */     return 1;
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult interactMob(PlayerEntity player, Hand hand) {
/* 420 */     return Bucketable.tryBucket(player, hand, (LivingEntity)this).orElse(super.interactMob(player, hand));
/*     */   }
/*     */ 
/*     */   
/*     */   public void copyDataToStack(ItemStack stack) {
/* 425 */     Bucketable.copyDataToStack((MobEntity)this, stack);
/* 426 */     stack.copy(DataComponentTypes.AXOLOTL_VARIANT, (ComponentsAccess)this);
/* 427 */     NbtComponent.set(DataComponentTypes.BUCKET_ENTITY_DATA, stack, nbt -> {
/*     */           nbt.putInt("Age", getBreedingAge());
/*     */           Brain<?> brain = getBrain();
/*     */           if (brain.hasMemoryModule(MemoryModuleType.HAS_HUNTING_COOLDOWN)) {
/*     */             nbt.putLong("HuntingCooldown", brain.getMemoryExpiry(MemoryModuleType.HAS_HUNTING_COOLDOWN));
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public void copyDataFromNbt(NbtCompound nbt) {
/* 438 */     Bucketable.copyDataFromNbt((MobEntity)this, nbt);
/* 439 */     setBreedingAge(nbt.getInt("Age", 0));
/* 440 */     nbt.getLong("HuntingCooldown").ifPresentOrElse(huntingCooldown -> getBrain().remember(MemoryModuleType.HAS_HUNTING_COOLDOWN, Boolean.valueOf(true), nbtCompound.getLong("HuntingCooldown", 0L)), () -> getBrain().remember(MemoryModuleType.HAS_HUNTING_COOLDOWN, Optional.empty()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ItemStack getBucketItem() {
/* 449 */     return new ItemStack((ItemConvertible)Items.AXOLOTL_BUCKET);
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundEvent getBucketFillSound() {
/* 454 */     return SoundEvents.ITEM_BUCKET_FILL_AXOLOTL;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canTakeDamage() {
/* 459 */     return (!isPlayingDead() && super.canTakeDamage());
/*     */   }
/*     */   
/*     */   public static void appreciatePlayer(ServerWorld world, AxolotlEntity axolotl, LivingEntity target) {
/* 463 */     if (target.isDead()) {
/* 464 */       DamageSource damageSource = target.getRecentDamageSource();
/* 465 */       if (damageSource != null) {
/* 466 */         Entity entity = damageSource.getAttacker();
/* 467 */         if (entity != null && entity.getType() == EntityType.PLAYER) {
/* 468 */           PlayerEntity playerEntity = (PlayerEntity)entity;
/* 469 */           List<PlayerEntity> list = world.getNonSpectatingEntities(PlayerEntity.class, axolotl.getBoundingBox().expand(20.0D));
/* 470 */           if (list.contains(playerEntity)) {
/* 471 */             axolotl.buffPlayer(playerEntity);
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void buffPlayer(PlayerEntity player) {
/* 479 */     StatusEffectInstance statusEffectInstance = player.getStatusEffect(StatusEffects.REGENERATION);
/* 480 */     if (statusEffectInstance == null || statusEffectInstance.isDurationBelow(2399)) {
/* 481 */       int i = (statusEffectInstance != null) ? statusEffectInstance.getDuration() : 0;
/* 482 */       int j = Math.min(2400, 100 + i);
/* 483 */       player.addStatusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, j, 0), (Entity)this);
/*     */     } 
/*     */     
/* 486 */     player.removeStatusEffect(StatusEffects.MINING_FATIGUE);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean cannotDespawn() {
/* 491 */     return (super.cannotDespawn() || isFromBucket());
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 496 */     return SoundEvents.ENTITY_AXOLOTL_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected SoundEvent getDeathSound() {
/* 502 */     return SoundEvents.ENTITY_AXOLOTL_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected SoundEvent getAmbientSound() {
/* 508 */     return isTouchingWater() ? SoundEvents.ENTITY_AXOLOTL_IDLE_WATER : SoundEvents.ENTITY_AXOLOTL_IDLE_AIR;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getSplashSound() {
/* 513 */     return SoundEvents.ENTITY_AXOLOTL_SPLASH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getSwimSound() {
/* 518 */     return SoundEvents.ENTITY_AXOLOTL_SWIM;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Brain.Profile<AxolotlEntity> createBrainProfile() {
/* 523 */     return Brain.createProfile((Collection)MEMORY_MODULES, (Collection)SENSORS);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Brain<?> deserializeBrain(Dynamic<?> dynamic) {
/* 528 */     return AxolotlBrain.create(createBrainProfile().deserialize(dynamic));
/*     */   }
/*     */ 
/*     */   
/*     */   public Brain<AxolotlEntity> getBrain() {
/* 533 */     return super.getBrain();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void sendAiDebugData() {
/* 538 */     super.sendAiDebugData();
/* 539 */     DebugInfoSender.sendBrainDebugData((LivingEntity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public void travel(Vec3d movementInput) {
/* 544 */     if (isTouchingWater()) {
/* 545 */       updateVelocity(getMovementSpeed(), movementInput);
/* 546 */       move(MovementType.SELF, getVelocity());
/* 547 */       setVelocity(getVelocity().multiply(0.9D));
/*     */     } else {
/* 549 */       super.travel(movementInput);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void eat(PlayerEntity player, Hand hand, ItemStack stack) {
/* 555 */     if (stack.isOf(Items.TROPICAL_FISH_BUCKET)) {
/* 556 */       player.setStackInHand(hand, ItemUsage.exchangeStack(stack, player, new ItemStack((ItemConvertible)Items.WATER_BUCKET)));
/*     */     } else {
/* 558 */       super.eat(player, hand, stack);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canImmediatelyDespawn(double distanceSquared) {
/* 564 */     return (!isFromBucket() && !hasCustomName());
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public LivingEntity getTarget() {
/* 570 */     return getTargetInBrain();
/*     */   }
/*     */   
/*     */   public static boolean canSpawn(EntityType<? extends LivingEntity> type, ServerWorldAccess world, SpawnReason reason, BlockPos pos, Random random) {
/* 574 */     return world.getBlockState(pos.down()).isIn(BlockTags.AXOLOTLS_SPAWNABLE_ON);
/*     */   }
/*     */   
/*     */   public static class AxolotlData extends PassiveEntity.PassiveData {
/*     */     public final AxolotlEntity.Variant[] variants;
/*     */     
/*     */     public AxolotlData(AxolotlEntity.Variant... variants) {
/* 581 */       super(false);
/* 582 */       this.variants = variants;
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
/*     */     public AxolotlEntity.Variant getRandomVariant(Random random)
/*     */     {
/* 680 */       return this.variants[random.nextInt(this.variants.length)]; } } private class AxolotlLookControl extends YawAdjustingLookControl { public AxolotlLookControl(AxolotlEntity axolotlEntity, AxolotlEntity axolotl, int yawAdjustThreshold) { super((MobEntity)axolotl, yawAdjustThreshold); } public void tick() { if (!this.field_28339.isPlayingDead()) super.tick();  } } private static class AxolotlMoveControl extends AquaticMoveControl { private final AxolotlEntity axolotl; public AxolotlMoveControl(AxolotlEntity axolotl) { super((MobEntity)axolotl, 85, 10, 0.1F, 0.5F, false); this.axolotl = axolotl; } public void tick() { if (!this.axolotl.isPlayingDead()) super.tick();  } } public enum Variant implements StringIdentifiable { LUCY(0, "lucy", true), WILD(1, "wild", true), GOLD(2, "gold", true), CYAN(3, "cyan", true), BLUE(4, "blue", false); public static final Variant DEFAULT = LUCY; private static final IntFunction<Variant> INDEX_MAPPER = ValueLists.createIndexToValueFunction(Variant::getIndex, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO); public static final PacketCodec<ByteBuf, Variant> PACKET_CODEC = PacketCodecs.indexed(INDEX_MAPPER, Variant::getIndex); public static final Codec<Variant> CODEC = (Codec<Variant>)StringIdentifiable.createCodec(Variant::values); @Deprecated public static final Codec<Variant> INDEX_CODEC = Codec.INT.xmap(INDEX_MAPPER::apply, Variant::getIndex); private final int index; private final String id; private static Variant getRandom(Random random, boolean natural) { Variant[] variants = (Variant[])Arrays.<Variant>stream(values()).filter(variant -> (variant.natural == bl)).toArray(i -> new Variant[i]); return (Variant)Util.getRandom((Object[])variants, random); } private final boolean natural; Variant(int index, String id, boolean natural) { this.index = index; this.id = id; this.natural = natural; } public int getIndex() { return this.index; } public String getId() { return this.id; } public String asString() { return this.id; } public static Variant byIndex(int index) { return INDEX_MAPPER.apply(index); } public static Variant getRandomNatural(Random random) { return getRandom(random, true); } public static Variant getRandomUnnatural(Random random) { return getRandom(random, false); } static {  } } public enum State { PLAYING_DEAD, IN_WATER, ON_GROUND, IN_AIR; }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\AxolotlEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */