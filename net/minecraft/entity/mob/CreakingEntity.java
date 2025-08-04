/*     */ package net.minecraft.entity.mob;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.CreakingHeartBlock;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.CreakingHeartBlockEntity;
/*     */ import net.minecraft.block.enums.CreakingHeartState;
/*     */ import net.minecraft.entity.AnimationState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.control.BodyControl;
/*     */ import net.minecraft.entity.ai.control.JumpControl;
/*     */ import net.minecraft.entity.ai.control.LookControl;
/*     */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*     */ import net.minecraft.entity.ai.pathing.LandPathNodeMaker;
/*     */ import net.minecraft.entity.ai.pathing.MobNavigation;
/*     */ import net.minecraft.entity.ai.pathing.PathContext;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeMaker;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeNavigator;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeType;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.particle.BlockStateParticleEffect;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.DamageTypeTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.profiler.Profiler;
/*     */ import net.minecraft.util.profiler.Profilers;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class CreakingEntity extends HostileEntity {
/*     */   private static final TrackedData<Boolean> UNROOTED = DataTracker.registerData(CreakingEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final TrackedData<Boolean> ACTIVE = DataTracker.registerData(CreakingEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final TrackedData<Boolean> CRUMBLING = DataTracker.registerData(CreakingEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final TrackedData<Optional<BlockPos>> HOME_POS = DataTracker.registerData(CreakingEntity.class, TrackedDataHandlerRegistry.OPTIONAL_BLOCK_POS);
/*     */   private static final int field_54573 = 15;
/*     */   private static final int field_54574 = 1;
/*     */   private static final float ATTACK_DAMAGE = 3.0F;
/*     */   private static final float field_54576 = 32.0F;
/*     */   private static final float field_54577 = 144.0F;
/*     */   public static final int field_54566 = 40;
/*     */   private static final float field_54578 = 0.4F;
/*     */   public static final float field_54567 = 0.3F;
/*     */   public static final int field_54569 = 16545810;
/*     */   public static final int field_54580 = 6250335;
/*     */   public static final int field_55485 = 8;
/*     */   public static final int field_55486 = 45;
/*     */   private static final int field_55488 = 4;
/*     */   private int attackAnimationTimer;
/*     */   public final AnimationState attackAnimationState;
/*     */   public final AnimationState invulnerableAnimationState;
/*     */   public final AnimationState crumblingAnimationState;
/*     */   private int invulnerableAnimationTimer;
/*     */   private boolean glowingEyesWhileCrumbling;
/*     */   private int nextEyeFlickerTime;
/*     */   private int playerIntersectionTimer;
/*     */   
/*     */   public CreakingEntity(EntityType<? extends CreakingEntity> entityType, World world) {
/*  84 */     super((EntityType)entityType, world); this.attackAnimationState = new AnimationState(); this.invulnerableAnimationState = new AnimationState(); this.crumblingAnimationState = new AnimationState();
/*  85 */     this.lookControl = new CreakingLookControl(this, this);
/*  86 */     this.moveControl = new CreakingMoveControl(this, this);
/*  87 */     this.jumpControl = new CreakingJumpControl(this, this);
/*  88 */     MobNavigation mobNavigation = (MobNavigation)getNavigation();
/*  89 */     mobNavigation.setCanSwim(true);
/*  90 */     this.experiencePoints = 0;
/*     */   }
/*     */   
/*     */   public void initHomePos(BlockPos homePos) {
/*  94 */     setHomePos(homePos);
/*  95 */     setPathfindingPenalty(PathNodeType.DAMAGE_OTHER, 8.0F);
/*  96 */     setPathfindingPenalty(PathNodeType.POWDER_SNOW, 8.0F);
/*  97 */     setPathfindingPenalty(PathNodeType.LAVA, 8.0F);
/*  98 */     setPathfindingPenalty(PathNodeType.DAMAGE_FIRE, 0.0F);
/*  99 */     setPathfindingPenalty(PathNodeType.DANGER_FIRE, 0.0F);
/*     */   }
/*     */   
/*     */   public boolean isTransient() {
/* 103 */     return (getHomePos() != null);
/*     */   }
/*     */ 
/*     */   
/*     */   protected BodyControl createBodyControl() {
/* 108 */     return new CreakingBodyControl(this, this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Brain.Profile<CreakingEntity> createBrainProfile() {
/* 113 */     return CreakingBrain.createBrainProfile();
/*     */   }
/*     */ 
/*     */   
/*     */   protected Brain<?> deserializeBrain(Dynamic<?> dynamic) {
/* 118 */     return CreakingBrain.create(this, createBrainProfile().deserialize(dynamic));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 123 */     super.initDataTracker(builder);
/* 124 */     builder.add(UNROOTED, Boolean.valueOf(true));
/* 125 */     builder.add(ACTIVE, Boolean.valueOf(false));
/* 126 */     builder.add(CRUMBLING, Boolean.valueOf(false));
/* 127 */     builder.add(HOME_POS, Optional.empty());
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createCreakingAttributes() {
/* 131 */     return HostileEntity.createHostileAttributes()
/* 132 */       .add(EntityAttributes.MAX_HEALTH, 1.0D)
/* 133 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.4000000059604645D)
/* 134 */       .add(EntityAttributes.ATTACK_DAMAGE, 3.0D)
/* 135 */       .add(EntityAttributes.FOLLOW_RANGE, 32.0D)
/* 136 */       .add(EntityAttributes.STEP_HEIGHT, 1.0625D);
/*     */   }
/*     */   
/*     */   public boolean isUnrooted() {
/* 140 */     return ((Boolean)this.dataTracker.get(UNROOTED)).booleanValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean tryAttack(ServerWorld world, Entity target) {
/* 145 */     if (!(target instanceof LivingEntity)) {
/* 146 */       return false;
/*     */     }
/* 148 */     this.attackAnimationTimer = 15;
/* 149 */     getWorld().sendEntityStatus((Entity)this, (byte)4);
/* 150 */     return super.tryAttack(world, target);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 156 */     BlockPos blockPos = getHomePos();
/* 157 */     if (blockPos == null || source.isIn(DamageTypeTags.BYPASSES_INVULNERABILITY))
/* 158 */       return super.damage(world, source, amount); 
/* 159 */     if (isInvulnerableTo(world, source) || this.invulnerableAnimationTimer > 0 || isDead())
/*     */     {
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
/* 179 */       return false; }  PlayerEntity playerEntity = becomeAngryAndGetPlayer(source); Entity entity = source.getSource(); if (!(entity instanceof LivingEntity) && !(entity instanceof net.minecraft.entity.projectile.ProjectileEntity) && playerEntity == null)
/*     */       return false;  this.invulnerableAnimationTimer = 8; getWorld().sendEntityStatus((Entity)this, (byte)66); emitGameEvent((RegistryEntry)GameEvent.ENTITY_ACTION); BlockEntity blockEntity = getWorld().getBlockEntity(blockPos); if (blockEntity instanceof CreakingHeartBlockEntity) { CreakingHeartBlockEntity creakingHeartBlockEntity = (CreakingHeartBlockEntity)blockEntity; if (creakingHeartBlockEntity.isPuppet(this)) {
/*     */         if (playerEntity != null)
/*     */           creakingHeartBlockEntity.onPuppetDamage();  playHurtSound(source);
/*     */       }  }
/* 184 */      return true; } public PlayerEntity becomeAngryAndGetPlayer(DamageSource damageSource) { becomeAngry(damageSource);
/* 185 */     return setAttackingPlayer(damageSource); }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isPushable() {
/* 190 */     return (super.isPushable() && isUnrooted());
/*     */   }
/*     */ 
/*     */   
/*     */   public void addVelocity(double deltaX, double deltaY, double deltaZ) {
/* 195 */     if (!isUnrooted())
/* 196 */       return;  super.addVelocity(deltaX, deltaY, deltaZ);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Brain<CreakingEntity> getBrain() {
/* 202 */     return super.getBrain();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void mobTick(ServerWorld world) {
/* 207 */     Profiler profiler = Profilers.get();
/* 208 */     profiler.push("creakingBrain");
/* 209 */     getBrain().tick((ServerWorld)getWorld(), this);
/* 210 */     profiler.pop();
/* 211 */     CreakingBrain.updateActivities(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/* 216 */     if (this.invulnerableAnimationTimer > 0) {
/* 217 */       this.invulnerableAnimationTimer--;
/*     */     }
/*     */     
/* 220 */     if (this.attackAnimationTimer > 0) {
/* 221 */       this.attackAnimationTimer--;
/*     */     }
/*     */     
/* 224 */     if (!(getWorld()).isClient) {
/* 225 */       boolean bl = ((Boolean)this.dataTracker.get(UNROOTED)).booleanValue();
/* 226 */       boolean bl2 = shouldBeUnrooted();
/* 227 */       if (bl2 != bl) {
/* 228 */         emitGameEvent((RegistryEntry)GameEvent.ENTITY_ACTION);
/* 229 */         if (bl2) {
/* 230 */           playSound(SoundEvents.ENTITY_CREAKING_UNFREEZE);
/*     */         } else {
/* 232 */           stopMovement();
/* 233 */           playSound(SoundEvents.ENTITY_CREAKING_FREEZE);
/*     */         } 
/*     */       } 
/*     */       
/* 237 */       this.dataTracker.set(UNROOTED, Boolean.valueOf(bl2));
/*     */     } 
/*     */     
/* 240 */     super.tickMovement();
/*     */   }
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
/*     */   public void tick() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: invokevirtual getWorld : ()Lnet/minecraft/world/World;
/*     */     //   4: getfield isClient : Z
/*     */     //   7: ifne -> 66
/*     */     //   10: aload_0
/*     */     //   11: invokevirtual getHomePos : ()Lnet/minecraft/util/math/BlockPos;
/*     */     //   14: astore_1
/*     */     //   15: aload_1
/*     */     //   16: ifnull -> 66
/*     */     //   19: aload_0
/*     */     //   20: invokevirtual getWorld : ()Lnet/minecraft/world/World;
/*     */     //   23: aload_1
/*     */     //   24: invokevirtual getBlockEntity : (Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/entity/BlockEntity;
/*     */     //   27: astore #4
/*     */     //   29: aload #4
/*     */     //   31: instanceof net/minecraft/block/entity/CreakingHeartBlockEntity
/*     */     //   34: ifeq -> 55
/*     */     //   37: aload #4
/*     */     //   39: checkcast net/minecraft/block/entity/CreakingHeartBlockEntity
/*     */     //   42: astore_3
/*     */     //   43: aload_3
/*     */     //   44: aload_0
/*     */     //   45: invokevirtual isPuppet : (Lnet/minecraft/entity/mob/CreakingEntity;)Z
/*     */     //   48: ifeq -> 55
/*     */     //   51: iconst_1
/*     */     //   52: goto -> 56
/*     */     //   55: iconst_0
/*     */     //   56: istore_2
/*     */     //   57: iload_2
/*     */     //   58: ifne -> 66
/*     */     //   61: aload_0
/*     */     //   62: fconst_0
/*     */     //   63: invokevirtual setHealth : (F)V
/*     */     //   66: aload_0
/*     */     //   67: invokespecial tick : ()V
/*     */     //   70: aload_0
/*     */     //   71: invokevirtual getWorld : ()Lnet/minecraft/world/World;
/*     */     //   74: getfield isClient : Z
/*     */     //   77: ifeq -> 88
/*     */     //   80: aload_0
/*     */     //   81: invokevirtual tickAttackAnimation : ()V
/*     */     //   84: aload_0
/*     */     //   85: invokevirtual updateCrumblingEyeFlicker : ()V
/*     */     //   88: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #245	-> 0
/*     */     //   #246	-> 10
/*     */     //   #247	-> 15
/*     */     //   #248	-> 19
/*     */     //   #250	-> 57
/*     */     //   #251	-> 61
/*     */     //   #256	-> 66
/*     */     //   #257	-> 70
/*     */     //   #258	-> 80
/*     */     //   #259	-> 84
/*     */     //   #261	-> 88
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	89	0	this	Lnet/minecraft/entity/mob/CreakingEntity;
/*     */     //   15	51	1	blockPos	Lnet/minecraft/util/math/BlockPos;
/*     */     //   43	12	3	creakingHeartBlockEntity	Lnet/minecraft/block/entity/CreakingHeartBlockEntity;
/*     */     //   57	9	2	bl	Z
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void updatePostDeath() {
/* 265 */     if (isTransient() && isCrumbling()) {
/* 266 */       this.deathTime++;
/* 267 */       if (!getWorld().isClient() && this.deathTime > 45 && !isRemoved()) {
/* 268 */         finishCrumbling();
/*     */       }
/*     */     } else {
/* 271 */       super.updatePostDeath();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void updateLimbs(float posDelta) {
/* 277 */     float f = Math.min(posDelta * 25.0F, 3.0F);
/* 278 */     this.limbAnimator.updateLimbs(f, 0.4F, 1.0F);
/*     */   }
/*     */   
/*     */   private void tickAttackAnimation() {
/* 282 */     this.attackAnimationState.setRunning((this.attackAnimationTimer > 0), this.age);
/* 283 */     this.invulnerableAnimationState.setRunning((this.invulnerableAnimationTimer > 0), this.age);
/* 284 */     this.crumblingAnimationState.setRunning(isCrumbling(), this.age);
/*     */   }
/*     */   
/*     */   public void finishCrumbling() {
/* 288 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 289 */       Box box = getBoundingBox();
/* 290 */       Vec3d vec3d = box.getCenter();
/* 291 */       double d = box.getLengthX() * 0.3D;
/* 292 */       double e = box.getLengthY() * 0.3D;
/* 293 */       double f = box.getLengthZ() * 0.3D;
/* 294 */       serverWorld.spawnParticles((ParticleEffect)new BlockStateParticleEffect(ParticleTypes.BLOCK_CRUMBLE, Blocks.PALE_OAK_WOOD.getDefaultState()), vec3d.x, vec3d.y, vec3d.z, 100, d, e, f, 0.0D);
/*     */ 
/*     */       
/* 297 */       serverWorld.spawnParticles((ParticleEffect)new BlockStateParticleEffect(ParticleTypes.BLOCK_CRUMBLE, (BlockState)Blocks.CREAKING_HEART.getDefaultState().with((Property)CreakingHeartBlock.ACTIVE, (Comparable)CreakingHeartState.AWAKE)), vec3d.x, vec3d.y, vec3d.z, 10, d, e, f, 0.0D); }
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
/* 310 */     playSound(getDeathSound());
/* 311 */     remove(Entity.RemovalReason.DISCARDED);
/*     */   }
/*     */   
/*     */   public void killFromHeart(DamageSource damageSource) {
/* 315 */     becomeAngryAndGetPlayer(damageSource);
/* 316 */     onDeath(damageSource);
/* 317 */     playSound(SoundEvents.ENTITY_CREAKING_TWITCH);
/*     */   }
/*     */ 
/*     */   
/*     */   public void handleStatus(byte status) {
/* 322 */     if (status == 66) {
/* 323 */       this.invulnerableAnimationTimer = 8;
/* 324 */       playHurtSound(getDamageSources().generic());
/* 325 */     } else if (status == 4) {
/* 326 */       this.attackAnimationTimer = 15;
/* 327 */       playAttackSound();
/*     */     } else {
/* 329 */       super.handleStatus(status);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isFireImmune() {
/* 335 */     return (isTransient() || super.isFireImmune());
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canAddPassenger(Entity passenger) {
/* 340 */     return (!isTransient() && super.canAddPassenger(passenger));
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean couldAcceptPassenger() {
/* 345 */     return (!isTransient() && super.couldAcceptPassenger());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void addPassenger(Entity passenger) {
/* 350 */     if (isTransient()) {
/* 351 */       throw new IllegalStateException("Should never addPassenger without checking couldAcceptPassenger()");
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canUsePortals(boolean allowVehicles) {
/* 357 */     return (!isTransient() && super.canUsePortals(allowVehicles));
/*     */   }
/*     */ 
/*     */   
/*     */   protected EntityNavigation createNavigation(World world) {
/* 362 */     return (EntityNavigation)new CreakingNavigation(this, this, world);
/*     */   }
/*     */   
/*     */   public boolean isStuckWithPlayer() {
/* 366 */     List<PlayerEntity> list = this.brain.getOptionalRegisteredMemory(MemoryModuleType.NEAREST_PLAYERS).orElse(List.of());
/* 367 */     if (list.isEmpty()) {
/* 368 */       this.playerIntersectionTimer = 0;
/* 369 */       return false;
/*     */     } 
/* 371 */     Box box = getBoundingBox();
/*     */     
/* 373 */     for (PlayerEntity playerEntity : list) {
/* 374 */       if (box.contains(playerEntity.getEyePos())) {
/* 375 */         this.playerIntersectionTimer++;
/* 376 */         return (this.playerIntersectionTimer > 4);
/*     */       } 
/*     */     } 
/*     */     
/* 380 */     this.playerIntersectionTimer = 0;
/* 381 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 387 */     super.readCustomData(view);
/* 388 */     view.read("home_pos", BlockPos.CODEC).ifPresent(this::initHomePos);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 393 */     super.writeCustomData(view);
/* 394 */     view.putNullable("home_pos", BlockPos.CODEC, getHomePos());
/*     */   }
/*     */   
/*     */   public void setHomePos(BlockPos pos) {
/* 398 */     this.dataTracker.set(HOME_POS, Optional.of(pos));
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public BlockPos getHomePos() {
/* 403 */     return ((Optional<BlockPos>)this.dataTracker.get(HOME_POS)).orElse(null);
/*     */   }
/*     */   
/*     */   public void setCrumbling() {
/* 407 */     this.dataTracker.set(CRUMBLING, Boolean.valueOf(true));
/*     */   }
/*     */   
/*     */   public boolean isCrumbling() {
/* 411 */     return ((Boolean)this.dataTracker.get(CRUMBLING)).booleanValue();
/*     */   }
/*     */   
/*     */   public boolean hasGlowingEyesWhileCrumbling() {
/* 415 */     return this.glowingEyesWhileCrumbling;
/*     */   }
/*     */   
/*     */   public void updateCrumblingEyeFlicker() {
/* 419 */     if (this.deathTime > this.nextEyeFlickerTime) {
/* 420 */       this.nextEyeFlickerTime = this.deathTime + getRandom().nextBetween(this.glowingEyesWhileCrumbling ? 2 : (this.deathTime / 4), this.glowingEyesWhileCrumbling ? 8 : (this.deathTime / 2));
/*     */       
/* 422 */       this.glowingEyesWhileCrumbling = !this.glowingEyesWhileCrumbling;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void playAttackSound() {
/* 428 */     playSound(SoundEvents.ENTITY_CREAKING_ATTACK);
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 433 */     return isActive() ? null : SoundEvents.ENTITY_CREAKING_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 438 */     return isTransient() ? SoundEvents.ENTITY_CREAKING_SWAY : super.getHurtSound(source);
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 443 */     return SoundEvents.ENTITY_CREAKING_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playStepSound(BlockPos pos, BlockState state) {
/* 448 */     playSound(SoundEvents.ENTITY_CREAKING_STEP, 0.15F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public LivingEntity getTarget() {
/* 454 */     return getTargetInBrain();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void sendAiDebugData() {
/* 459 */     super.sendAiDebugData();
/* 460 */     DebugInfoSender.sendBrainDebugData(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public void takeKnockback(double strength, double x, double z) {
/* 465 */     if (!isUnrooted())
/* 466 */       return;  super.takeKnockback(strength, x, z);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldBeUnrooted() {
/* 471 */     List<PlayerEntity> list = this.brain.getOptionalRegisteredMemory(MemoryModuleType.NEAREST_PLAYERS).orElse(List.of());
/* 472 */     boolean bl = isActive();
/* 473 */     if (list.isEmpty()) {
/* 474 */       if (bl) {
/* 475 */         deactivate();
/*     */       }
/*     */       
/* 478 */       return true;
/*     */     } 
/* 480 */     boolean bl2 = false;
/*     */     
/* 482 */     for (PlayerEntity playerEntity : list) {
/* 483 */       if (!canTarget((LivingEntity)playerEntity) || isTeammate((Entity)playerEntity))
/* 484 */         continue;  bl2 = true;
/* 485 */       if ((!bl || LivingEntity.NOT_WEARING_GAZE_DISGUISE_PREDICATE.test(playerEntity)) && 
/* 486 */         isEntityLookingAtMe((LivingEntity)playerEntity, 0.5D, false, true, new double[] { getEyeY(), getY() + 0.5D * getScale(), (getEyeY() + getY()) / 2.0D })) {
/*     */ 
/*     */         
/* 489 */         if (bl) {
/* 490 */           return false;
/*     */         }
/*     */         
/* 493 */         if (playerEntity.squaredDistanceTo((Entity)this) < 144.0D) {
/* 494 */           activate(playerEntity);
/* 495 */           return false;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 501 */     if (!bl2 && bl) {
/* 502 */       deactivate();
/*     */     }
/*     */     
/* 505 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void activate(PlayerEntity player) {
/* 510 */     getBrain().remember(MemoryModuleType.ATTACK_TARGET, player);
/* 511 */     emitGameEvent((RegistryEntry)GameEvent.ENTITY_ACTION);
/* 512 */     playSound(SoundEvents.ENTITY_CREAKING_ACTIVATE);
/* 513 */     setActive(true);
/*     */   }
/*     */   
/*     */   public void deactivate() {
/* 517 */     getBrain().forget(MemoryModuleType.ATTACK_TARGET);
/* 518 */     emitGameEvent((RegistryEntry)GameEvent.ENTITY_ACTION);
/* 519 */     playSound(SoundEvents.ENTITY_CREAKING_DEACTIVATE);
/* 520 */     setActive(false);
/*     */   }
/*     */   
/*     */   public void setActive(boolean active) {
/* 524 */     this.dataTracker.set(ACTIVE, Boolean.valueOf(active));
/*     */   }
/*     */   
/*     */   public boolean isActive() {
/* 528 */     return ((Boolean)this.dataTracker.get(ACTIVE)).booleanValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public float getPathfindingFavor(BlockPos pos, WorldView world) {
/* 533 */     return 0.0F;
/*     */   }
/*     */   
/*     */   private class CreakingBodyControl extends BodyControl {
/*     */     public CreakingBodyControl(CreakingEntity creakingEntity, CreakingEntity creaking) {
/* 538 */       super(creaking);
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 543 */       if (this.field_54581.isUnrooted())
/* 544 */         super.tick(); 
/*     */     }
/*     */   }
/*     */   
/*     */   private class CreakingJumpControl
/*     */     extends JumpControl {
/*     */     public CreakingJumpControl(CreakingEntity creakingEntity, CreakingEntity creaking) {
/* 551 */       super(creaking);
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 556 */       if (this.field_54582.isUnrooted()) {
/* 557 */         super.tick();
/*     */       } else {
/* 559 */         this.field_54582.setJumping(false);
/*     */       } 
/*     */     } }
/*     */   
/*     */   private class CreakingLandPathNodeMaker extends LandPathNodeMaker {
/*     */     private static final int field_54896 = 1024;
/*     */     
/*     */     CreakingLandPathNodeMaker(CreakingEntity creakingEntity) {}
/*     */     
/*     */     public PathNodeType getDefaultNodeType(PathContext context, int x, int y, int z) {
/* 569 */       BlockPos blockPos = this.field_54591.getHomePos();
/* 570 */       if (blockPos == null) {
/* 571 */         return super.getDefaultNodeType(context, x, y, z);
/*     */       }
/* 573 */       double d = blockPos.getSquaredDistance(new Vec3i(x, y, z));
/* 574 */       return (d > 1024.0D && d >= blockPos.getSquaredDistance((Vec3i)context.getEntityPos())) ? PathNodeType.BLOCKED : super.getDefaultNodeType(context, x, y, z);
/*     */     }
/*     */   }
/*     */   
/*     */   private class CreakingLookControl
/*     */     extends LookControl {
/*     */     public CreakingLookControl(CreakingEntity creakingEntity, CreakingEntity creaking) {
/* 581 */       super(creaking);
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 586 */       if (this.field_54583.isUnrooted())
/* 587 */         super.tick(); 
/*     */     }
/*     */   }
/*     */   
/*     */   private class CreakingMoveControl
/*     */     extends MoveControl {
/*     */     public CreakingMoveControl(CreakingEntity creakingEntity, CreakingEntity creaking) {
/* 594 */       super(creaking);
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 599 */       if (this.field_54584.isUnrooted())
/* 600 */         super.tick(); 
/*     */     }
/*     */   }
/*     */   
/*     */   private class CreakingNavigation
/*     */     extends MobNavigation {
/*     */     CreakingNavigation(CreakingEntity creakingEntity, CreakingEntity creaking, World world) {
/* 607 */       super(creaking, world);
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 612 */       if (this.field_54590.isUnrooted()) {
/* 613 */         super.tick();
/*     */       }
/*     */     }
/*     */ 
/*     */     
/*     */     protected PathNodeNavigator createPathNodeNavigator(int range) {
/* 619 */       this.nodeMaker = (PathNodeMaker)new CreakingEntity.CreakingLandPathNodeMaker(this.field_54590);
/* 620 */       this.nodeMaker.setCanEnterOpenDoors(true);
/* 621 */       return new PathNodeNavigator(this.nodeMaker, range);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\CreakingEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */