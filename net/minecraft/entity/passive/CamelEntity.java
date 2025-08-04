/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.component.type.EquippableComponent;
/*     */ import net.minecraft.entity.AnimationState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityDimensions;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.Leashable;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.control.BodyControl;
/*     */ import net.minecraft.entity.ai.control.LookControl;
/*     */ import net.minecraft.entity.ai.control.MoveControl;
/*     */ import net.minecraft.entity.ai.pathing.MobNavigation;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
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
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec2f;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.profiler.Profiler;
/*     */ import net.minecraft.util.profiler.Profilers;
/*     */ import net.minecraft.world.BlockRenderView;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CamelEntity
/*     */   extends AbstractHorseEntity
/*     */ {
/*     */   public static final float field_45127 = 0.45F;
/*     */   public static final int field_40132 = 55;
/*     */   public static final int field_41764 = 30;
/*     */   private static final float field_40146 = 0.1F;
/*     */   private static final float field_40147 = 1.4285F;
/*     */   private static final float field_40148 = 22.2222F;
/*     */   private static final int field_43388 = 5;
/*     */   private static final int field_40149 = 40;
/*     */   private static final int field_40133 = 52;
/*     */   private static final int field_40134 = 80;
/*     */   private static final float field_40135 = 1.43F;
/*     */   
/*     */   public CamelEntity(EntityType<? extends CamelEntity> entityType, World world) {
/*  83 */     super((EntityType)entityType, world); this.sittingTransitionAnimationState = new AnimationState(); this.sittingAnimationState = new AnimationState(); this.standingTransitionAnimationState = new AnimationState(); this.idlingAnimationState = new AnimationState(); this.dashingAnimationState = new AnimationState(); this.dashCooldown = 0; this.idleAnimationCooldown = 0;
/*  84 */     this.moveControl = new CamelMoveControl(this);
/*  85 */     this.lookControl = new CamelLookControl(this);
/*  86 */     MobNavigation mobNavigation = (MobNavigation)getNavigation();
/*  87 */     mobNavigation.setCanSwim(true);
/*  88 */     mobNavigation.setCanWalkOverFences(true);
/*     */   }
/*     */   private static final long DEFAULT_LAST_POSE_TICK = 0L; public static final TrackedData<Boolean> DASHING = DataTracker.registerData(CamelEntity.class, TrackedDataHandlerRegistry.BOOLEAN); public static final TrackedData<Long> LAST_POSE_TICK = DataTracker.registerData(CamelEntity.class, TrackedDataHandlerRegistry.LONG); public final AnimationState sittingTransitionAnimationState; public final AnimationState sittingAnimationState; public final AnimationState standingTransitionAnimationState; public final AnimationState idlingAnimationState; public final AnimationState dashingAnimationState; private static final EntityDimensions SITTING_DIMENSIONS = EntityDimensions.changing(EntityType.CAMEL.getWidth(), EntityType.CAMEL.getHeight() - 1.43F).withEyeHeight(0.845F); private int dashCooldown; private int idleAnimationCooldown;
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/*  93 */     super.writeCustomData(view);
/*  94 */     view.putLong("LastPoseTick", ((Long)this.dataTracker.get(LAST_POSE_TICK)).longValue());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/*  99 */     super.readCustomData(view);
/* 100 */     long l = view.getLong("LastPoseTick", 0L);
/* 101 */     if (l < 0L) {
/* 102 */       setPose(EntityPose.SITTING);
/*     */     }
/*     */     
/* 105 */     setLastPoseTick(l);
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createCamelAttributes() {
/* 109 */     return createBaseHorseAttributes()
/* 110 */       .add(EntityAttributes.MAX_HEALTH, 32.0D)
/* 111 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.09000000357627869D)
/* 112 */       .add(EntityAttributes.JUMP_STRENGTH, 0.41999998688697815D)
/* 113 */       .add(EntityAttributes.STEP_HEIGHT, 1.5D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 118 */     super.initDataTracker(builder);
/* 119 */     builder.add(DASHING, Boolean.valueOf(false));
/* 120 */     builder.add(LAST_POSE_TICK, Long.valueOf(0L));
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 125 */     CamelBrain.initialize(this, world.getRandom());
/* 126 */     initLastPoseTick(world.toServerWorld().getTime());
/* 127 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */   
/*     */   public static boolean canSpawn(EntityType<CamelEntity> type, WorldAccess world, SpawnReason reason, BlockPos pos, Random random) {
/* 131 */     return (world.getBlockState(pos.down()).isIn(BlockTags.CAMELS_SPAWNABLE_ON) && isLightLevelValidForNaturalSpawn((BlockRenderView)world, pos));
/*     */   }
/*     */ 
/*     */   
/*     */   protected Brain.Profile<CamelEntity> createBrainProfile() {
/* 136 */     return CamelBrain.createBrainProfile();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void initGoals() {}
/*     */ 
/*     */   
/*     */   protected Brain<?> deserializeBrain(Dynamic<?> dynamic) {
/* 145 */     return CamelBrain.create(createBrainProfile().deserialize(dynamic));
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions getBaseDimensions(EntityPose pose) {
/* 150 */     return (pose == EntityPose.SITTING) ? SITTING_DIMENSIONS.scaled(getScaleFactor()) : super.getBaseDimensions(pose);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void mobTick(ServerWorld world) {
/* 155 */     Profiler profiler = Profilers.get();
/* 156 */     profiler.push("camelBrain");
/* 157 */     Brain<?> brain = getBrain();
/* 158 */     brain.tick(world, (LivingEntity)this);
/* 159 */     profiler.pop();
/* 160 */     profiler.push("camelActivityUpdate");
/* 161 */     CamelBrain.updateActivities(this);
/* 162 */     profiler.pop();
/* 163 */     super.mobTick(world);
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 168 */     super.tick();
/* 169 */     if (isDashing() && this.dashCooldown < 50 && (isOnGround() || isInFluid() || hasVehicle())) {
/* 170 */       setDashing(false);
/*     */     }
/*     */     
/* 173 */     if (this.dashCooldown > 0) {
/* 174 */       this.dashCooldown--;
/* 175 */       if (this.dashCooldown == 0) {
/* 176 */         getWorld().playSound(null, getBlockPos(), SoundEvents.ENTITY_CAMEL_DASH_READY, SoundCategory.NEUTRAL, 1.0F, 1.0F);
/*     */       }
/*     */     } 
/*     */     
/* 180 */     if (getWorld().isClient()) {
/* 181 */       updateAnimations();
/*     */     }
/*     */     
/* 184 */     if (isStationary()) {
/* 185 */       clampHeadYaw();
/*     */     }
/*     */     
/* 188 */     if (isSitting() && isTouchingWater()) {
/* 189 */       setStanding();
/*     */     }
/*     */   }
/*     */   
/*     */   private void updateAnimations() {
/* 194 */     if (this.idleAnimationCooldown <= 0) {
/* 195 */       this.idleAnimationCooldown = this.random.nextInt(40) + 80;
/* 196 */       this.idlingAnimationState.start(this.age);
/*     */     } else {
/* 198 */       this.idleAnimationCooldown--;
/*     */     } 
/*     */     
/* 201 */     if (shouldUpdateSittingAnimations()) {
/* 202 */       this.standingTransitionAnimationState.stop();
/* 203 */       this.dashingAnimationState.stop();
/* 204 */       if (shouldPlaySittingTransitionAnimation()) {
/* 205 */         this.sittingTransitionAnimationState.startIfNotRunning(this.age);
/* 206 */         this.sittingAnimationState.stop();
/*     */       } else {
/* 208 */         this.sittingTransitionAnimationState.stop();
/* 209 */         this.sittingAnimationState.startIfNotRunning(this.age);
/*     */       } 
/*     */     } else {
/* 212 */       this.sittingTransitionAnimationState.stop();
/* 213 */       this.sittingAnimationState.stop();
/* 214 */       this.dashingAnimationState.setRunning(isDashing(), this.age);
/* 215 */       this.standingTransitionAnimationState.setRunning((isChangingPose() && getTimeSinceLastPoseTick() >= 0L), this.age);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void updateLimbs(float posDelta) {
/*     */     float f;
/* 222 */     if (getPose() == EntityPose.STANDING && !this.dashingAnimationState.isRunning()) {
/* 223 */       f = Math.min(posDelta * 6.0F, 1.0F);
/*     */     } else {
/* 225 */       f = 0.0F;
/*     */     } 
/*     */     
/* 228 */     this.limbAnimator.updateLimbs(f, 0.2F, isBaby() ? 3.0F : 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public void travel(Vec3d movementInput) {
/* 233 */     if (isStationary() && isOnGround()) {
/* 234 */       setVelocity(getVelocity().multiply(0.0D, 1.0D, 0.0D));
/* 235 */       movementInput = movementInput.multiply(0.0D, 1.0D, 0.0D);
/*     */     } 
/*     */     
/* 238 */     super.travel(movementInput);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void tickControlled(PlayerEntity controllingPlayer, Vec3d movementInput) {
/* 243 */     super.tickControlled(controllingPlayer, movementInput);
/* 244 */     if (controllingPlayer.forwardSpeed > 0.0F && isSitting() && !isChangingPose()) {
/* 245 */       startStanding();
/*     */     }
/*     */   }
/*     */   
/*     */   public boolean isStationary() {
/* 250 */     return (isSitting() || isChangingPose());
/*     */   }
/*     */ 
/*     */   
/*     */   protected float getSaddledSpeed(PlayerEntity controllingPlayer) {
/* 255 */     float f = (controllingPlayer.isSprinting() && getJumpCooldown() == 0) ? 0.1F : 0.0F;
/* 256 */     return (float)getAttributeValue(EntityAttributes.MOVEMENT_SPEED) + f;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Vec2f getControlledRotation(LivingEntity controllingPassenger) {
/* 261 */     return isStationary() ? new Vec2f(getPitch(), getYaw()) : super.getControlledRotation(controllingPassenger);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Vec3d getControlledMovementInput(PlayerEntity controllingPlayer, Vec3d movementInput) {
/* 266 */     return isStationary() ? Vec3d.ZERO : super.getControlledMovementInput(controllingPlayer, movementInput);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canJump() {
/* 271 */     return (!isStationary() && super.canJump());
/*     */   }
/*     */ 
/*     */   
/*     */   public void setJumpStrength(int strength) {
/* 276 */     if (!hasSaddleEquipped() || this.dashCooldown > 0 || !isOnGround())
/* 277 */       return;  super.setJumpStrength(strength);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canSprintAsVehicle() {
/* 283 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void jump(float strength, Vec3d movementInput) {
/* 288 */     double d = getJumpVelocity();
/* 289 */     addVelocityInternal(getRotationVector().multiply(1.0D, 0.0D, 1.0D).normalize()
/*     */ 
/*     */ 
/*     */         
/* 293 */         .multiply((22.2222F * strength) * getAttributeValue(EntityAttributes.MOVEMENT_SPEED) * getVelocityMultiplier())
/* 294 */         .add(0.0D, (1.4285F * strength) * d, 0.0D));
/*     */     
/* 296 */     this.dashCooldown = 55;
/* 297 */     setDashing(true);
/* 298 */     this.velocityDirty = true;
/*     */   }
/*     */   
/*     */   public boolean isDashing() {
/* 302 */     return ((Boolean)this.dataTracker.get(DASHING)).booleanValue();
/*     */   }
/*     */   
/*     */   public void setDashing(boolean dashing) {
/* 306 */     this.dataTracker.set(DASHING, Boolean.valueOf(dashing));
/*     */   }
/*     */ 
/*     */   
/*     */   public void startJumping(int height) {
/* 311 */     playSound(SoundEvents.ENTITY_CAMEL_DASH);
/* 312 */     emitGameEvent((RegistryEntry)GameEvent.ENTITY_ACTION);
/* 313 */     setDashing(true);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void stopJumping() {}
/*     */ 
/*     */   
/*     */   public int getJumpCooldown() {
/* 322 */     return this.dashCooldown;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 327 */     return SoundEvents.ENTITY_CAMEL_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 332 */     return SoundEvents.ENTITY_CAMEL_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 337 */     return SoundEvents.ENTITY_CAMEL_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playStepSound(BlockPos pos, BlockState state) {
/* 342 */     if (state.isIn(BlockTags.CAMEL_SAND_STEP_SOUND_BLOCKS)) {
/* 343 */       playSound(SoundEvents.ENTITY_CAMEL_STEP_SAND, 1.0F, 1.0F);
/*     */     } else {
/* 345 */       playSound(SoundEvents.ENTITY_CAMEL_STEP, 1.0F, 1.0F);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isBreedingItem(ItemStack stack) {
/* 351 */     return stack.isIn(ItemTags.CAMEL_FOOD);
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult interactMob(PlayerEntity player, Hand hand) {
/* 356 */     ItemStack itemStack = player.getStackInHand(hand);
/* 357 */     if (player.shouldCancelInteraction() && !isBaby()) {
/* 358 */       openInventory(player);
/* 359 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/* 361 */     ActionResult actionResult = itemStack.useOnEntity(player, (LivingEntity)this, hand);
/* 362 */     if (actionResult.isAccepted())
/* 363 */       return actionResult; 
/* 364 */     if (isBreedingItem(itemStack)) {
/* 365 */       return interactHorse(player, itemStack);
/*     */     }
/* 367 */     if (getPassengerList().size() < 2 && !isBaby()) {
/* 368 */       putPlayerOnBack(player);
/*     */     }
/*     */     
/* 371 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void onLongLeashTick() {
/* 378 */     super.onLongLeashTick();
/* 379 */     if (isSitting() && !isChangingPose() && canChangePose()) {
/* 380 */       startStanding();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3d[] getQuadLeashOffsets() {
/* 386 */     return Leashable.createQuadLeashOffsets((Entity)this, 0.02D, 0.48D, 0.25D, 0.82D);
/*     */   }
/*     */   
/*     */   public boolean canChangePose() {
/* 390 */     return wouldNotSuffocateInPose(isSitting() ? EntityPose.STANDING : EntityPose.SITTING);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean receiveFood(PlayerEntity player, ItemStack item) {
/* 395 */     if (!isBreedingItem(item)) {
/* 396 */       return false;
/*     */     }
/* 398 */     boolean bl = (getHealth() < getMaxHealth());
/* 399 */     if (bl) {
/* 400 */       heal(2.0F);
/*     */     }
/*     */     
/* 403 */     boolean bl2 = (isTame() && getBreedingAge() == 0 && canEat());
/* 404 */     if (bl2) {
/* 405 */       lovePlayer(player);
/*     */     }
/*     */     
/* 408 */     boolean bl3 = isBaby();
/* 409 */     if (bl3) {
/* 410 */       getWorld().addParticleClient((ParticleEffect)ParticleTypes.HAPPY_VILLAGER, getParticleX(1.0D), getRandomBodyY() + 0.5D, getParticleZ(1.0D), 0.0D, 0.0D, 0.0D);
/* 411 */       if (!(getWorld()).isClient) {
/* 412 */         growUp(10);
/*     */       }
/*     */     } 
/*     */     
/* 416 */     if (bl || bl2 || bl3) {
/*     */ 
/*     */       
/* 419 */       if (!isSilent()) {
/* 420 */         SoundEvent soundEvent = getEatSound();
/* 421 */         if (soundEvent != null) {
/* 422 */           getWorld().playSound(null, getX(), getY(), getZ(), soundEvent, getSoundCategory(), 1.0F, 1.0F + (this.random.nextFloat() - this.random.nextFloat()) * 0.2F);
/*     */         }
/*     */       } 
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
/* 436 */       emitGameEvent((RegistryEntry)GameEvent.EAT);
/* 437 */       return true;
/*     */     } 
/*     */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean shouldAmbientStand() {
/* 444 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canBreedWith(AnimalEntity other) {
/* 449 */     if (other != this && other instanceof CamelEntity) { CamelEntity camelEntity = (CamelEntity)other; if (canBreed() && camelEntity.canBreed()); }  return false;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public CamelEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) {
/* 454 */     return (CamelEntity)EntityType.CAMEL.create((World)serverWorld, SpawnReason.BREEDING);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected SoundEvent getEatSound() {
/* 460 */     return SoundEvents.ENTITY_CAMEL_EAT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void applyDamage(ServerWorld world, DamageSource source, float amount) {
/* 465 */     setStanding();
/* 466 */     super.applyDamage(world, source, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Vec3d getPassengerAttachmentPos(Entity passenger, EntityDimensions dimensions, float scaleFactor) {
/* 471 */     int i = Math.max(getPassengerList().indexOf(passenger), 0);
/* 472 */     boolean bl = (i == 0);
/* 473 */     float f = 0.5F;
/* 474 */     float g = (float)(isRemoved() ? 0.009999999776482582D : getPassengerAttachmentY(bl, 0.0F, dimensions, scaleFactor));
/* 475 */     if (getPassengerList().size() > 1) {
/* 476 */       if (!bl) {
/* 477 */         f = -0.7F;
/*     */       }
/*     */       
/* 480 */       if (passenger instanceof AnimalEntity) {
/* 481 */         f += 0.2F;
/*     */       }
/*     */     } 
/*     */     
/* 485 */     return (new Vec3d(0.0D, g, (f * scaleFactor))).rotateY(-getYaw() * 0.017453292F);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getScaleFactor() {
/* 490 */     return isBaby() ? 0.45F : 1.0F;
/*     */   }
/*     */   
/*     */   private double getPassengerAttachmentY(boolean primaryPassenger, float tickProgress, EntityDimensions dimensions, float scaleFactor) {
/* 494 */     double d = (dimensions.height() - 0.375F * scaleFactor);
/* 495 */     float f = scaleFactor * 1.43F;
/* 496 */     float g = f - scaleFactor * 0.2F;
/* 497 */     float h = f - g;
/* 498 */     boolean bl = isChangingPose();
/* 499 */     boolean bl2 = isSitting();
/* 500 */     if (bl) {
/* 501 */       int j; float k; int i = bl2 ? 40 : 52;
/*     */ 
/*     */       
/* 504 */       if (bl2) {
/* 505 */         j = 28;
/* 506 */         k = primaryPassenger ? 0.5F : 0.1F;
/*     */       } else {
/* 508 */         j = primaryPassenger ? 24 : 32;
/* 509 */         k = primaryPassenger ? 0.6F : 0.35F;
/*     */       } 
/*     */       
/* 512 */       float l = MathHelper.clamp((float)getTimeSinceLastPoseTick() + tickProgress, 0.0F, i);
/* 513 */       boolean bl3 = (l < j);
/* 514 */       float m = bl3 ? (l / j) : ((l - j) / (i - j));
/* 515 */       float n = f - k * g;
/* 516 */       d += bl2 ? MathHelper.lerp(m, bl3 ? f : n, bl3 ? n : h) : MathHelper.lerp(m, bl3 ? (h - f) : (h - n), bl3 ? (h - n) : 0.0F);
/*     */     } 
/*     */     
/* 519 */     if (bl2 && !bl) {
/* 520 */       d += h;
/*     */     }
/*     */     
/* 523 */     return d;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3d getLeashOffset(float tickProgress) {
/* 528 */     EntityDimensions entityDimensions = getDimensions(getPose());
/* 529 */     float f = getScaleFactor();
/* 530 */     return new Vec3d(0.0D, getPassengerAttachmentY(true, tickProgress, entityDimensions, f) - (0.2F * f), (entityDimensions.width() * 0.56F));
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxHeadRotation() {
/* 535 */     return 30;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canAddPassenger(Entity passenger) {
/* 540 */     return (getPassengerList().size() <= 2);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void sendAiDebugData() {
/* 545 */     super.sendAiDebugData();
/* 546 */     DebugInfoSender.sendBrainDebugData((LivingEntity)this);
/*     */   }
/*     */   
/*     */   public boolean isSitting() {
/* 550 */     return (((Long)this.dataTracker.get(LAST_POSE_TICK)).longValue() < 0L);
/*     */   }
/*     */   
/*     */   public boolean shouldUpdateSittingAnimations() {
/* 554 */     return (((getTimeSinceLastPoseTick() < 0L)) != isSitting());
/*     */   }
/*     */   
/*     */   public boolean isChangingPose() {
/* 558 */     long l = getTimeSinceLastPoseTick();
/* 559 */     return (l < (isSitting() ? 40L : 52L));
/*     */   }
/*     */   
/*     */   private boolean shouldPlaySittingTransitionAnimation() {
/* 563 */     return (isSitting() && getTimeSinceLastPoseTick() < 40L && getTimeSinceLastPoseTick() >= 0L);
/*     */   }
/*     */   
/*     */   public void startSitting() {
/* 567 */     if (isSitting())
/* 568 */       return;  playSound(SoundEvents.ENTITY_CAMEL_SIT);
/* 569 */     setPose(EntityPose.SITTING);
/* 570 */     emitGameEvent((RegistryEntry)GameEvent.ENTITY_ACTION);
/* 571 */     setLastPoseTick(-getWorld().getTime());
/*     */   }
/*     */ 
/*     */   
/*     */   public void startStanding() {
/* 576 */     if (!isSitting())
/* 577 */       return;  playSound(SoundEvents.ENTITY_CAMEL_STAND);
/* 578 */     setPose(EntityPose.STANDING);
/* 579 */     emitGameEvent((RegistryEntry)GameEvent.ENTITY_ACTION);
/* 580 */     setLastPoseTick(getWorld().getTime());
/*     */   }
/*     */ 
/*     */   
/*     */   public void setStanding() {
/* 585 */     setPose(EntityPose.STANDING);
/* 586 */     emitGameEvent((RegistryEntry)GameEvent.ENTITY_ACTION);
/* 587 */     initLastPoseTick(getWorld().getTime());
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public void setLastPoseTick(long lastPoseTick) {
/* 592 */     this.dataTracker.set(LAST_POSE_TICK, Long.valueOf(lastPoseTick));
/*     */   }
/*     */   
/*     */   private void initLastPoseTick(long time) {
/* 596 */     setLastPoseTick(Math.max(0L, time - 52L - 1L));
/*     */   }
/*     */   
/*     */   public long getTimeSinceLastPoseTick() {
/* 600 */     return getWorld().getTime() - Math.abs(((Long)this.dataTracker.get(LAST_POSE_TICK)).longValue());
/*     */   }
/*     */ 
/*     */   
/*     */   protected RegistryEntry<SoundEvent> getEquipSound(EquipmentSlot slot, ItemStack stack, EquippableComponent equippableComponent) {
/* 605 */     return (RegistryEntry<SoundEvent>)((slot == EquipmentSlot.SADDLE) ? SoundEvents.ENTITY_CAMEL_SADDLE : super.getEquipSound(slot, stack, equippableComponent));
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/* 610 */     if (!this.firstUpdate && DASHING.equals(data)) {
/* 611 */       this.dashCooldown = (this.dashCooldown == 0) ? 55 : this.dashCooldown;
/*     */     }
/*     */     
/* 614 */     super.onTrackedDataSet(data);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isTame() {
/* 619 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void openInventory(PlayerEntity player) {
/* 624 */     if (!(getWorld()).isClient) {
/* 625 */       player.openHorseInventory(this, (Inventory)this.items);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected BodyControl createBodyControl() {
/* 631 */     return new CamelBodyControl(this, this);
/*     */   }
/*     */   
/*     */   private class CamelBodyControl extends BodyControl {
/*     */     public CamelBodyControl(CamelEntity camelEntity, CamelEntity camel) {
/* 636 */       super((MobEntity)camel);
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 641 */       if (!this.field_40151.isStationary())
/* 642 */         super.tick(); 
/*     */     }
/*     */   }
/*     */   
/*     */   private class CamelLookControl
/*     */     extends LookControl {
/*     */     CamelLookControl(CamelEntity camelEntity) {
/* 649 */       super((MobEntity)camelEntity);
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 654 */       if (!this.field_46091.hasControllingPassenger())
/* 655 */         super.tick(); 
/*     */     }
/*     */   }
/*     */   
/*     */   private class CamelMoveControl
/*     */     extends MoveControl {
/*     */     public CamelMoveControl(CamelEntity camelEntity) {
/* 662 */       super((MobEntity)camelEntity);
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 667 */       if (this.state == MoveControl.State.MOVE_TO && !this.field_42978.isLeashed() && this.field_42978.isSitting() && !this.field_42978.isChangingPose() && this.field_42978.canChangePose())
/*     */       {
/*     */ 
/*     */ 
/*     */         
/* 672 */         this.field_42978.startStanding();
/*     */       }
/*     */       
/* 675 */       super.tick();
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\CamelEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */