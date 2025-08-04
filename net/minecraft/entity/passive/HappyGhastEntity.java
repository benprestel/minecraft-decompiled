/*     */ package net.minecraft.entity.passive;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.Leashable;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.control.BodyControl;
/*     */ import net.minecraft.entity.ai.control.FlightMoveControl;
/*     */ import net.minecraft.entity.ai.control.LookControl;
/*     */ import net.minecraft.entity.ai.control.MoveControl;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.SwimGoal;
/*     */ import net.minecraft.entity.ai.goal.TemptGoal;
/*     */ import net.minecraft.entity.ai.pathing.BirdNavigation;
/*     */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.mob.GhastEntity;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.EntityPositionSyncS2CPacket;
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
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec2f;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.profiler.Profiler;
/*     */ import net.minecraft.util.profiler.Profilers;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class HappyGhastEntity extends AnimalEntity {
/*     */   public static final float field_59681 = 0.2375F;
/*     */   public static final int field_59682 = 16;
/*     */   public static final int field_59683 = 32;
/*     */   public static final int field_59684 = 64;
/*     */   public static final int field_59685 = 16;
/*     */   public static final int field_59686 = 20;
/*     */   public static final int field_59687 = 600;
/*  64 */   private static final TrackedData<Boolean> HAS_ROPES = DataTracker.registerData(HappyGhastEntity.class, TrackedDataHandlerRegistry.BOOLEAN); public static final int field_59688 = 4; private static final int field_61061 = 60; private static final int field_60551 = 10; public static final float field_59689 = 2.0F; public static final Predicate<ItemStack> FOOD_PREDICATE; private int ropeRemovalTimer; private int stillTimeout; private static final TrackedData<Boolean> STAYING_STILL = DataTracker.registerData(HappyGhastEntity.class, TrackedDataHandlerRegistry.BOOLEAN); private static final float field_60550 = 1.0F; static { FOOD_PREDICATE = (stack -> stack.isIn(ItemTags.HAPPY_GHAST_FOOD)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HappyGhastEntity(EntityType<? extends HappyGhastEntity> entityType, World world) {
/*  72 */     super((EntityType)entityType, world); this.ropeRemovalTimer = 0;
/*  73 */     this.moveControl = (MoveControl)new GhastEntity.GhastMoveControl((MobEntity)this, true, this::method_72227);
/*  74 */     this.lookControl = new HappyGhastLookControl(this);
/*     */   }
/*     */   
/*     */   private void setStillTimeout(int stillTimeout) {
/*  78 */     if (this.stillTimeout <= 0 && stillTimeout > 0) { World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/*  79 */         updateTrackedPosition(getX(), getY(), getZ());
/*  80 */         (serverWorld.getChunkManager()).chunkLoadingManager.sendToOtherNearbyPlayers((Entity)this, (Packet)EntityPositionSyncS2CPacket.create((Entity)this)); }
/*     */        }
/*     */     
/*  83 */     this.stillTimeout = stillTimeout;
/*  84 */     syncStayingStill();
/*     */   }
/*     */   
/*     */   private EntityNavigation createGhastlingNavigation(World world) {
/*  88 */     return (EntityNavigation)new GhastlingNavigation(this, world);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/*  93 */     this.goalSelector.add(3, (Goal)new HappyGhastSwimGoal(this));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  98 */     this.goalSelector.add(4, (Goal)new TemptGoal.HappyGhastTemptGoal((MobEntity)this, 1.0D, stack -> (isWearingBodyArmor() || isBaby()) ? FOOD_PREDICATE.test(stack) : stack.isIn(ItemTags.HAPPY_GHAST_TEMPT_ITEMS), false, 7.0D));
/*     */ 
/*     */     
/* 101 */     this.goalSelector.add(5, (Goal)new GhastEntity.FlyRandomlyGoal((MobEntity)this, 16));
/*     */   }
/*     */   
/*     */   private void initAdultHappyGhast() {
/* 105 */     this.moveControl = (MoveControl)new GhastEntity.GhastMoveControl((MobEntity)this, true, this::method_72227);
/* 106 */     this.lookControl = new HappyGhastLookControl(this);
/* 107 */     this.navigation = createNavigation(getWorld());
/* 108 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 109 */       clearGoals(goal -> true);
/* 110 */       initGoals();
/* 111 */       this.brain.stopAllTasks(serverWorld, (LivingEntity)this);
/* 112 */       this.brain.forgetAll(); }
/*     */   
/*     */   }
/*     */   
/*     */   private void initGhastling() {
/* 117 */     this.moveControl = (MoveControl)new FlightMoveControl((MobEntity)this, 180, true);
/* 118 */     this.lookControl = new LookControl((MobEntity)this);
/* 119 */     this.navigation = createGhastlingNavigation(getWorld());
/* 120 */     setStillTimeout(0);
/* 121 */     clearGoals(goal -> true);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onGrowUp() {
/* 126 */     if (isBaby()) {
/* 127 */       initGhastling();
/*     */     } else {
/* 129 */       initAdultHappyGhast();
/*     */     } 
/*     */     
/* 132 */     super.onGrowUp();
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createHappyGhastAttributes() {
/* 136 */     return AnimalEntity.createAnimalAttributes()
/* 137 */       .add(EntityAttributes.MAX_HEALTH, 20.0D)
/* 138 */       .add(EntityAttributes.TEMPT_RANGE, 16.0D)
/* 139 */       .add(EntityAttributes.FLYING_SPEED, 0.05D)
/* 140 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.05D)
/* 141 */       .add(EntityAttributes.FOLLOW_RANGE, 16.0D)
/* 142 */       .add(EntityAttributes.CAMERA_DISTANCE, 8.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected float clampScale(float scale) {
/* 147 */     return Math.min(scale, 1.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void fall(double heightDifference, boolean onGround, BlockState state, BlockPos landedPosition) {}
/*     */ 
/*     */   
/*     */   public boolean isClimbing() {
/* 156 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void travel(Vec3d movementInput) {
/* 161 */     float f = (float)getAttributeValue(EntityAttributes.FLYING_SPEED) * 5.0F / 3.0F;
/* 162 */     travelFlying(movementInput, f, f, f);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getPathfindingFavor(BlockPos pos, WorldView world) {
/* 167 */     if (!world.isAir(pos)) {
/* 168 */       return 0.0F;
/*     */     }
/* 170 */     return (world.isAir(pos.down()) && !world.isAir(pos.down(2))) ? 10.0F : 5.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canBreatheInWater() {
/* 176 */     return isBaby() ? true : super.canBreatheInWater();
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean shouldFollowLeash() {
/* 181 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void playStepSound(BlockPos pos, BlockState state) {}
/*     */ 
/*     */   
/*     */   public float getSoundPitch() {
/* 190 */     return 1.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundCategory getSoundCategory() {
/* 195 */     return SoundCategory.NEUTRAL;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMinAmbientSoundDelay() {
/* 200 */     int i = super.getMinAmbientSoundDelay();
/* 201 */     return hasPassengers() ? (i * 6) : i;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 206 */     return isBaby() ? SoundEvents.ENTITY_GHASTLING_AMBIENT : SoundEvents.ENTITY_HAPPY_GHAST_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 211 */     return isBaby() ? SoundEvents.ENTITY_GHASTLING_HURT : SoundEvents.ENTITY_HAPPY_GHAST_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 216 */     return isBaby() ? SoundEvents.ENTITY_GHASTLING_DEATH : SoundEvents.ENTITY_HAPPY_GHAST_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getLimitPerChunk() {
/* 221 */     return 1;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
/* 227 */     return (PassiveEntity)EntityType.HAPPY_GHAST.create((World)world, SpawnReason.BREEDING);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canEat() {
/* 232 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getScaleFactor() {
/* 237 */     return isBaby() ? 0.2375F : 1.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isBreedingItem(ItemStack stack) {
/* 242 */     return FOOD_PREDICATE.test(stack);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canUseSlot(EquipmentSlot slot) {
/* 247 */     return (slot == EquipmentSlot.BODY) ? ((isAlive() && !isBaby())) : super.canUseSlot(slot);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canDispenserEquipSlot(EquipmentSlot slot) {
/* 252 */     return (slot == EquipmentSlot.BODY);
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult interactMob(PlayerEntity player, Hand hand) {
/* 257 */     if (isBaby()) {
/* 258 */       return super.interactMob(player, hand);
/*     */     }
/* 260 */     ItemStack itemStack = player.getStackInHand(hand);
/* 261 */     if (!itemStack.isEmpty()) {
/* 262 */       ActionResult actionResult = itemStack.useOnEntity(player, (LivingEntity)this, hand);
/* 263 */       if (actionResult.isAccepted()) {
/* 264 */         return actionResult;
/*     */       }
/*     */     } 
/*     */     
/* 268 */     if (isWearingBodyArmor() && !player.shouldCancelInteraction()) {
/* 269 */       addPassenger(player);
/* 270 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/* 272 */     return super.interactMob(player, hand);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void addPassenger(PlayerEntity player) {
/* 278 */     if (!(getWorld()).isClient) {
/* 279 */       player.startRiding((Entity)this);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void addPassenger(Entity passenger) {
/* 285 */     if (!hasPassengers()) {
/* 286 */       getWorld().playSound(null, getX(), getY(), getZ(), SoundEvents.ENTITY_HAPPY_GHAST_HARNESS_GOGGLES_DOWN, getSoundCategory(), 1.0F, 1.0F);
/*     */     }
/*     */ 
/*     */     
/* 290 */     super.addPassenger(passenger);
/* 291 */     if (!(getWorld()).isClient) {
/* 292 */       if (!hasPlayerOnTop()) {
/* 293 */         setStillTimeout(0);
/* 294 */       } else if (this.stillTimeout > 10) {
/* 295 */         setStillTimeout(10);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void removePassenger(Entity passenger) {
/* 302 */     super.removePassenger(passenger);
/* 303 */     if (!(getWorld()).isClient) {
/* 304 */       setStillTimeout(10);
/*     */     }
/*     */     
/* 307 */     if (!hasPassengers()) {
/* 308 */       clearPositionTarget();
/* 309 */       getWorld().playSound(null, getX(), getY(), getZ(), SoundEvents.ENTITY_HAPPY_GHAST_HARNESS_GOGGLES_UP, getSoundCategory(), 1.0F, 1.0F);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean canAddPassenger(Entity passenger) {
/* 316 */     return (getPassengerList().size() < 4);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public LivingEntity getControllingPassenger() {
/* 322 */     Entity entity = getFirstPassenger(); if (isWearingBodyArmor() && !method_72227() && entity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)entity;
/* 323 */       return (LivingEntity)playerEntity; }
/* 324 */      return super.getControllingPassenger();
/*     */   }
/*     */ 
/*     */   
/*     */   protected Vec3d getControlledMovementInput(PlayerEntity controllingPlayer, Vec3d movementInput) {
/* 329 */     float f = controllingPlayer.sidewaysSpeed;
/* 330 */     float g = 0.0F;
/* 331 */     float h = 0.0F;
/* 332 */     if (controllingPlayer.forwardSpeed != 0.0F) {
/* 333 */       float i = MathHelper.cos(controllingPlayer.getPitch() * 0.017453292F);
/* 334 */       float j = -MathHelper.sin(controllingPlayer.getPitch() * 0.017453292F);
/* 335 */       if (controllingPlayer.forwardSpeed < 0.0F) {
/* 336 */         i *= -0.5F;
/* 337 */         j *= -0.5F;
/*     */       } 
/*     */       
/* 340 */       h = j;
/* 341 */       g = i;
/*     */     } 
/*     */     
/* 344 */     if (controllingPlayer.isJumping()) {
/* 345 */       h += 0.5F;
/*     */     }
/*     */     
/* 348 */     return (new Vec3d(f, h, g)).multiply(3.9000000953674316D * getAttributeValue(EntityAttributes.FLYING_SPEED));
/*     */   }
/*     */   
/*     */   protected Vec2f getGhastRotation(LivingEntity controllingEntity) {
/* 352 */     return new Vec2f(controllingEntity.getPitch() * 0.5F, controllingEntity.getYaw());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void tickControlled(PlayerEntity controllingPlayer, Vec3d movementInput) {
/* 357 */     super.tickControlled(controllingPlayer, movementInput);
/* 358 */     Vec2f vec2f = getGhastRotation((LivingEntity)controllingPlayer);
/* 359 */     float f = getYaw();
/* 360 */     float g = MathHelper.wrapDegrees(vec2f.y - f);
/* 361 */     float h = 0.08F;
/* 362 */     f += g * 0.08F;
/* 363 */     setRotation(f, vec2f.x);
/* 364 */     this.lastYaw = this.bodyYaw = this.headYaw = f;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Brain.Profile<HappyGhastEntity> createBrainProfile() {
/* 369 */     return HappyGhastBrain.createBrainProfile();
/*     */   }
/*     */ 
/*     */   
/*     */   protected Brain<?> deserializeBrain(Dynamic<?> dynamic) {
/* 374 */     return HappyGhastBrain.create(createBrainProfile().deserialize(dynamic));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void mobTick(ServerWorld world) {
/* 379 */     if (isBaby()) {
/* 380 */       Profiler profiler = Profilers.get();
/* 381 */       profiler.push("happyGhastBrain");
/* 382 */       this.brain.tick(world, (LivingEntity)this);
/* 383 */       profiler.pop();
/* 384 */       profiler.push("happyGhastActivityUpdate");
/* 385 */       HappyGhastBrain.updateActivities(this);
/* 386 */       profiler.pop();
/*     */     } 
/*     */     
/* 389 */     updatePositionTarget();
/* 390 */     super.mobTick(world);
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 395 */     super.tick();
/* 396 */     if (getWorld().isClient())
/* 397 */       return;  if (this.ropeRemovalTimer > 0) {
/* 398 */       this.ropeRemovalTimer--;
/*     */     }
/*     */     
/* 401 */     setHasRopes((this.ropeRemovalTimer > 0));
/* 402 */     if (this.stillTimeout > 0) {
/* 403 */       if (this.age > 60) {
/* 404 */         this.stillTimeout--;
/*     */       }
/*     */       
/* 407 */       setStillTimeout(this.stillTimeout);
/*     */     } 
/*     */     
/* 410 */     if (hasPlayerOnTop()) {
/* 411 */       setStillTimeout(10);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/* 418 */     if (!(getWorld()).isClient) {
/* 419 */       setAlwaysSyncAbsolute(method_72227());
/*     */     }
/*     */     
/* 422 */     super.tickMovement();
/* 423 */     tickRegeneration();
/*     */   }
/*     */   
/*     */   private int getUpdatedPositionTargetRange() {
/* 427 */     return (!isBaby() && getEquippedStack(EquipmentSlot.BODY).isEmpty()) ? 64 : 32;
/*     */   }
/*     */   
/*     */   private void updatePositionTarget() {
/* 431 */     if (isLeashed() || hasPassengers())
/* 432 */       return;  int i = getUpdatedPositionTargetRange();
/* 433 */     if (hasPositionTarget() && getPositionTarget().isWithinDistance((Vec3i)getBlockPos(), (i + 16)) && i == getPositionTargetRange())
/* 434 */       return;  setPositionTarget(getBlockPos(), i);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void tickRegeneration() {
/* 440 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (isAlive() && this.deathTime == 0 && getMaxHealth() != getHealth()) {
/* 441 */         boolean bl = (serverWorld.getDimension().natural() && (isAtCloudHeight() || serverWorld.getPrecipitation(getBlockPos()) != Biome.Precipitation.NONE));
/*     */         
/* 443 */         if (this.age % (bl ? 20 : 600) == 0)
/* 444 */           heal(1.0F); 
/*     */         return;
/*     */       }  }
/*     */   
/*     */   }
/*     */   
/*     */   protected void sendAiDebugData() {
/* 451 */     super.sendAiDebugData();
/* 452 */     DebugInfoSender.sendBrainDebugData((LivingEntity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 457 */     super.initDataTracker(builder);
/* 458 */     builder.add(HAS_ROPES, Boolean.valueOf(false));
/* 459 */     builder.add(STAYING_STILL, Boolean.valueOf(false));
/*     */   }
/*     */   
/*     */   private void setHasRopes(boolean hasRopes) {
/* 463 */     this.dataTracker.set(HAS_ROPES, Boolean.valueOf(hasRopes));
/*     */   }
/*     */   
/*     */   public boolean hasRopes() {
/* 467 */     return ((Boolean)this.dataTracker.get(HAS_ROPES)).booleanValue();
/*     */   }
/*     */   
/*     */   private void syncStayingStill() {
/* 471 */     this.dataTracker.set(STAYING_STILL, Boolean.valueOf((this.stillTimeout > 0)));
/*     */   }
/*     */   
/*     */   public boolean isStayingStill() {
/* 475 */     return ((Boolean)this.dataTracker.get(STAYING_STILL)).booleanValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasQuadLeashAttachmentPoints() {
/* 480 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3d[] getHeldQuadLeashOffsets() {
/* 485 */     return Leashable.createQuadLeashOffsets((Entity)this, -0.03125D, 0.4375D, 0.46875D, 0.03125D);
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3d getLeashOffset() {
/* 490 */     return Vec3d.ZERO;
/*     */   }
/*     */ 
/*     */   
/*     */   public double getElasticLeashDistance() {
/* 495 */     return 10.0D;
/*     */   }
/*     */ 
/*     */   
/*     */   public double getLeashSnappingDistance() {
/* 500 */     return 16.0D;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onLongLeashTick() {
/* 505 */     super.onLongLeashTick();
/* 506 */     getMoveControl().setWaiting();
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickHeldLeash(Leashable leashedEntity) {
/* 511 */     if (leashedEntity.canUseQuadLeashAttachmentPoint()) {
/* 512 */       this.ropeRemovalTimer = 5;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeCustomData(WriteView view) {
/* 518 */     super.writeCustomData(view);
/* 519 */     view.putInt("still_timeout", this.stillTimeout);
/*     */   }
/*     */ 
/*     */   
/*     */   public void readCustomData(ReadView view) {
/* 524 */     super.readCustomData(view);
/* 525 */     setStillTimeout(view.getInt("still_timeout", 0));
/*     */   }
/*     */   
/*     */   public boolean method_72227() {
/* 529 */     return (isStayingStill() || this.stillTimeout > 0);
/*     */   }
/*     */   
/*     */   private boolean hasPlayerOnTop() {
/* 533 */     Box box = getBoundingBox();
/* 534 */     Box box2 = new Box(box.minX - 1.0D, box.maxY - 9.999999747378752E-6D, box.minZ - 1.0D, box.maxX + 1.0D, box.maxY + box.getLengthY() / 2.0D, box.maxZ + 1.0D);
/*     */     
/* 536 */     for (PlayerEntity playerEntity : getWorld().getPlayers()) {
/* 537 */       if (playerEntity.isSpectator())
/* 538 */         continue;  Entity entity = playerEntity.getRootVehicle();
/* 539 */       if (!(entity instanceof HappyGhastEntity) && box2.contains(entity.getPos())) {
/* 540 */         return true;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 545 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected BodyControl createBodyControl() {
/* 550 */     return new HappyGhastBodyControl(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isCollidable(@Nullable Entity entity) {
/* 555 */     if (isBaby() || !isAlive())
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 562 */       return false;
/*     */     }
/*     */     if (getWorld().isClient() && entity instanceof PlayerEntity && (entity.getPos()).y >= (getBoundingBox()).maxY)
/*     */       return true; 
/*     */     return (hasPassengers() && entity instanceof HappyGhastEntity) ? true : method_72227();
/*     */   }
/*     */   
/*     */   private static class GhastlingNavigation
/*     */     extends BirdNavigation
/*     */   {
/*     */     public GhastlingNavigation(HappyGhastEntity entity, World world) {
/* 573 */       super((MobEntity)entity, world);
/* 574 */       setCanOpenDoors(false);
/* 575 */       setCanSwim(true);
/* 576 */       setMaxFollowRange(48.0F);
/*     */     }
/*     */ 
/*     */     
/*     */     protected boolean canPathDirectlyThrough(Vec3d origin, Vec3d target) {
/* 581 */       return doesNotCollide(this.entity, origin, target, false);
/*     */     }
/*     */   }
/*     */   
/*     */   private class HappyGhastBodyControl extends BodyControl {
/*     */     public HappyGhastBodyControl(HappyGhastEntity happyGhastEntity) {
/* 587 */       super((MobEntity)happyGhastEntity);
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 592 */       if (this.field_59692.hasPassengers()) {
/* 593 */         this.field_59692.headYaw = this.field_59692.getYaw();
/* 594 */         this.field_59692.bodyYaw = this.field_59692.headYaw;
/*     */       } 
/*     */       
/* 597 */       super.tick();
/*     */     }
/*     */   }
/*     */   
/*     */   private class HappyGhastLookControl extends LookControl {
/*     */     HappyGhastLookControl(HappyGhastEntity happyGhastEntity) {
/* 603 */       super((MobEntity)happyGhastEntity);
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 608 */       if (this.field_59694.method_72227()) {
/* 609 */         float f = getYawToSubtract(this.field_59694.getYaw());
/* 610 */         this.field_59694.setYaw(this.field_59694.getYaw() - f);
/* 611 */         this.field_59694.setHeadYaw(this.field_59694.getYaw()); return;
/* 612 */       }  if (this.lookAtTimer > 0) {
/* 613 */         this.lookAtTimer--;
/* 614 */         double d = this.x - this.field_59694.getX();
/* 615 */         double e = this.z - this.field_59694.getZ();
/* 616 */         this.field_59694.setYaw(-((float)MathHelper.atan2(d, e)) * 57.295776F);
/* 617 */         this.field_59694.bodyYaw = this.field_59694.getYaw();
/* 618 */         this.field_59694.headYaw = this.field_59694.bodyYaw; return;
/*     */       } 
/* 620 */       GhastEntity.updateYaw(this.entity);
/*     */     }
/*     */ 
/*     */     
/*     */     public static float getYawToSubtract(float yaw) {
/* 625 */       float f = yaw % 90.0F;
/* 626 */       if (f >= 45.0F) {
/* 627 */         f -= 90.0F;
/*     */       }
/*     */       
/* 630 */       if (f < -45.0F) {
/* 631 */         f += 90.0F;
/*     */       }
/*     */       
/* 634 */       return f;
/*     */     }
/*     */   }
/*     */   
/*     */   private class HappyGhastSwimGoal extends SwimGoal {
/*     */     public HappyGhastSwimGoal(HappyGhastEntity happyGhastEntity) {
/* 640 */       super((MobEntity)happyGhastEntity);
/*     */     }
/*     */     
/*     */     public boolean canStart()
/*     */     {
/* 645 */       return (!this.field_59693.method_72227() && super.canStart()); } } public boolean isFlyingVehicle() { return !isBaby(); }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\HappyGhastEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */