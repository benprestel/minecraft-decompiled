/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import java.util.EnumSet;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.MovementType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.TargetPredicate;
/*     */ import net.minecraft.entity.ai.control.LookControl;
/*     */ import net.minecraft.entity.ai.control.MoveControl;
/*     */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.GoToWalkTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.LookAroundGoal;
/*     */ import net.minecraft.entity.ai.goal.LookAtEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.WanderAroundGoal;
/*     */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeType;
/*     */ import net.minecraft.entity.ai.pathing.SwimNavigation;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.damage.DamageTypes;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.tag.DamageTypeTags;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class GuardianEntity
/*     */   extends HostileEntity
/*     */ {
/*     */   protected static final int WARMUP_TIME = 80;
/*     */   private static final TrackedData<Boolean> SPIKES_RETRACTED = DataTracker.registerData(GuardianEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final TrackedData<Integer> BEAM_TARGET_ID = DataTracker.registerData(GuardianEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   private float tailAngle;
/*     */   private float lastTailAngle;
/*     */   private float spikesExtensionRate;
/*     */   private float spikesExtension;
/*     */   private float lastSpikesExtension;
/*     */   @Nullable
/*     */   private LivingEntity cachedBeamTarget;
/*     */   private int beamTicks;
/*     */   private boolean flopping;
/*     */   @Nullable
/*     */   protected WanderAroundGoal wanderGoal;
/*     */   
/*     */   public GuardianEntity(EntityType<? extends GuardianEntity> entityType, World world) {
/*  65 */     super((EntityType)entityType, world);
/*  66 */     this.experiencePoints = 10;
/*  67 */     setPathfindingPenalty(PathNodeType.WATER, 0.0F);
/*  68 */     this.moveControl = new GuardianMoveControl(this);
/*  69 */     this.tailAngle = this.random.nextFloat();
/*  70 */     this.lastTailAngle = this.tailAngle;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/*  75 */     GoToWalkTargetGoal goToWalkTargetGoal = new GoToWalkTargetGoal(this, 1.0D);
/*  76 */     this.wanderGoal = new WanderAroundGoal(this, 1.0D, 80);
/*  77 */     this.goalSelector.add(4, new FireBeamGoal(this));
/*  78 */     this.goalSelector.add(5, (Goal)goToWalkTargetGoal);
/*  79 */     this.goalSelector.add(7, (Goal)this.wanderGoal);
/*  80 */     this.goalSelector.add(8, (Goal)new LookAtEntityGoal(this, PlayerEntity.class, 8.0F));
/*  81 */     this.goalSelector.add(8, (Goal)new LookAtEntityGoal(this, GuardianEntity.class, 12.0F, 0.01F));
/*  82 */     this.goalSelector.add(9, (Goal)new LookAroundGoal(this));
/*  83 */     this.wanderGoal.setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK));
/*  84 */     goToWalkTargetGoal.setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK));
/*  85 */     this.targetSelector.add(1, (Goal)new ActiveTargetGoal(this, LivingEntity.class, 10, true, false, new GuardianTargetPredicate(this)));
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createGuardianAttributes() {
/*  89 */     return HostileEntity.createHostileAttributes()
/*  90 */       .add(EntityAttributes.ATTACK_DAMAGE, 6.0D)
/*  91 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.5D)
/*  92 */       .add(EntityAttributes.MAX_HEALTH, 30.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected EntityNavigation createNavigation(World world) {
/*  97 */     return (EntityNavigation)new SwimNavigation(this, world);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 102 */     super.initDataTracker(builder);
/* 103 */     builder.add(SPIKES_RETRACTED, Boolean.valueOf(false));
/* 104 */     builder.add(BEAM_TARGET_ID, Integer.valueOf(0));
/*     */   }
/*     */   
/*     */   public boolean areSpikesRetracted() {
/* 108 */     return ((Boolean)this.dataTracker.get(SPIKES_RETRACTED)).booleanValue();
/*     */   }
/*     */   
/*     */   void setSpikesRetracted(boolean retracted) {
/* 112 */     this.dataTracker.set(SPIKES_RETRACTED, Boolean.valueOf(retracted));
/*     */   }
/*     */   
/*     */   public int getWarmupTime() {
/* 116 */     return 80;
/*     */   }
/*     */   
/*     */   void setBeamTarget(int entityId) {
/* 120 */     this.dataTracker.set(BEAM_TARGET_ID, Integer.valueOf(entityId));
/*     */   }
/*     */   
/*     */   public boolean hasBeamTarget() {
/* 124 */     return (((Integer)this.dataTracker.get(BEAM_TARGET_ID)).intValue() != 0);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public LivingEntity getBeamTarget() {
/* 129 */     if (!hasBeamTarget())
/* 130 */       return null; 
/* 131 */     if ((getWorld()).isClient) {
/* 132 */       if (this.cachedBeamTarget != null) {
/* 133 */         return this.cachedBeamTarget;
/*     */       }
/* 135 */       Entity entity = getWorld().getEntityById(((Integer)this.dataTracker.get(BEAM_TARGET_ID)).intValue());
/* 136 */       if (entity instanceof LivingEntity) {
/* 137 */         this.cachedBeamTarget = (LivingEntity)entity;
/* 138 */         return this.cachedBeamTarget;
/*     */       } 
/* 140 */       return null;
/*     */     } 
/*     */ 
/*     */     
/* 144 */     return getTarget();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/* 150 */     super.onTrackedDataSet(data);
/* 151 */     if (BEAM_TARGET_ID.equals(data)) {
/* 152 */       this.beamTicks = 0;
/* 153 */       this.cachedBeamTarget = null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMinAmbientSoundDelay() {
/* 159 */     return 160;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 164 */     return isTouchingWater() ? SoundEvents.ENTITY_GUARDIAN_AMBIENT : SoundEvents.ENTITY_GUARDIAN_AMBIENT_LAND;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 169 */     return isTouchingWater() ? SoundEvents.ENTITY_GUARDIAN_HURT : SoundEvents.ENTITY_GUARDIAN_HURT_LAND;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 174 */     return isTouchingWater() ? SoundEvents.ENTITY_GUARDIAN_DEATH : SoundEvents.ENTITY_GUARDIAN_DEATH_LAND;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Entity.MoveEffect getMoveEffect() {
/* 179 */     return Entity.MoveEffect.EVENTS;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getPathfindingFavor(BlockPos pos, WorldView world) {
/* 184 */     return world.getFluidState(pos).isIn(FluidTags.WATER) ? (10.0F + world.getPhototaxisFavor(pos)) : super.getPathfindingFavor(pos, world);
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/* 189 */     if (isAlive()) {
/* 190 */       if ((getWorld()).isClient) {
/* 191 */         this.lastTailAngle = this.tailAngle;
/* 192 */         if (!isTouchingWater()) {
/* 193 */           this.spikesExtensionRate = 2.0F;
/* 194 */           Vec3d vec3d = getVelocity();
/* 195 */           if (vec3d.y > 0.0D && this.flopping && !isSilent()) {
/* 196 */             getWorld().playSoundClient(getX(), getY(), getZ(), getFlopSound(), getSoundCategory(), 1.0F, 1.0F, false);
/*     */           }
/*     */           
/* 199 */           this.flopping = (vec3d.y < 0.0D && getWorld().isTopSolid(getBlockPos().down(), (Entity)this));
/* 200 */         } else if (areSpikesRetracted()) {
/* 201 */           if (this.spikesExtensionRate < 0.5F) {
/* 202 */             this.spikesExtensionRate = 4.0F;
/*     */           } else {
/* 204 */             this.spikesExtensionRate += (0.5F - this.spikesExtensionRate) * 0.1F;
/*     */           } 
/*     */         } else {
/* 207 */           this.spikesExtensionRate += (0.125F - this.spikesExtensionRate) * 0.2F;
/*     */         } 
/*     */         
/* 210 */         this.tailAngle += this.spikesExtensionRate;
/* 211 */         this.lastSpikesExtension = this.spikesExtension;
/* 212 */         if (!isTouchingWater()) {
/* 213 */           this.spikesExtension = this.random.nextFloat();
/* 214 */         } else if (areSpikesRetracted()) {
/* 215 */           this.spikesExtension += (0.0F - this.spikesExtension) * 0.25F;
/*     */         } else {
/* 217 */           this.spikesExtension += (1.0F - this.spikesExtension) * 0.06F;
/*     */         } 
/*     */         
/* 220 */         if (areSpikesRetracted() && isTouchingWater()) {
/* 221 */           Vec3d vec3d = getRotationVec(0.0F);
/*     */           
/* 223 */           for (int i = 0; i < 2; i++) {
/* 224 */             getWorld().addParticleClient((ParticleEffect)ParticleTypes.BUBBLE, getParticleX(0.5D) - vec3d.x * 1.5D, getRandomBodyY() - vec3d.y * 1.5D, getParticleZ(0.5D) - vec3d.z * 1.5D, 0.0D, 0.0D, 0.0D);
/*     */           }
/*     */         } 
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
/* 237 */         if (hasBeamTarget()) {
/* 238 */           if (this.beamTicks < getWarmupTime()) {
/* 239 */             this.beamTicks++;
/*     */           }
/*     */           
/* 242 */           LivingEntity livingEntity = getBeamTarget();
/* 243 */           if (livingEntity != null) {
/* 244 */             getLookControl().lookAt((Entity)livingEntity, 90.0F, 90.0F);
/* 245 */             getLookControl().tick();
/* 246 */             double d = getBeamProgress(0.0F);
/* 247 */             double e = livingEntity.getX() - getX();
/* 248 */             double f = livingEntity.getBodyY(0.5D) - getEyeY();
/* 249 */             double g = livingEntity.getZ() - getZ();
/* 250 */             double h = Math.sqrt(e * e + f * f + g * g);
/* 251 */             e /= h;
/* 252 */             f /= h;
/* 253 */             g /= h;
/* 254 */             double j = this.random.nextDouble();
/*     */             
/* 256 */             while (j < h) {
/* 257 */               j += 1.8D - d + this.random.nextDouble() * (1.7D - d);
/* 258 */               getWorld().addParticleClient((ParticleEffect)ParticleTypes.BUBBLE, getX() + e * j, getEyeY() + f * j, getZ() + g * j, 0.0D, 0.0D, 0.0D);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 264 */       if (isTouchingWater()) {
/* 265 */         setAir(300);
/* 266 */       } else if (isOnGround()) {
/* 267 */         setVelocity(getVelocity().add(((this.random.nextFloat() * 2.0F - 1.0F) * 0.4F), 0.5D, ((this.random.nextFloat() * 2.0F - 1.0F) * 0.4F)));
/* 268 */         setYaw(this.random.nextFloat() * 360.0F);
/* 269 */         setOnGround(false);
/* 270 */         this.velocityDirty = true;
/*     */       } 
/*     */       
/* 273 */       if (hasBeamTarget()) {
/* 274 */         setYaw(this.headYaw);
/*     */       }
/*     */     } 
/*     */     
/* 278 */     super.tickMovement();
/*     */   }
/*     */   
/*     */   protected SoundEvent getFlopSound() {
/* 282 */     return SoundEvents.ENTITY_GUARDIAN_FLOP;
/*     */   }
/*     */   
/*     */   public float getTailAngle(float tickProgress) {
/* 286 */     return MathHelper.lerp(tickProgress, this.lastTailAngle, this.tailAngle);
/*     */   }
/*     */   
/*     */   public float getSpikesExtension(float tickProgress) {
/* 290 */     return MathHelper.lerp(tickProgress, this.lastSpikesExtension, this.spikesExtension);
/*     */   }
/*     */   
/*     */   public float getBeamProgress(float tickProgress) {
/* 294 */     return (this.beamTicks + tickProgress) / getWarmupTime();
/*     */   }
/*     */   
/*     */   public float getBeamTicks() {
/* 298 */     return this.beamTicks;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canSpawn(WorldView world) {
/* 303 */     return world.doesNotIntersectEntities((Entity)this);
/*     */   }
/*     */   
/*     */   public static boolean canSpawn(EntityType<? extends GuardianEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
/* 307 */     return ((random.nextInt(20) == 0 || !world.isSkyVisibleAllowingSea(pos)) && world
/* 308 */       .getDifficulty() != Difficulty.PEACEFUL && (
/* 309 */       SpawnReason.isAnySpawner(spawnReason) || world.getFluidState(pos).isIn(FluidTags.WATER)) && world
/* 310 */       .getFluidState(pos.down()).isIn(FluidTags.WATER));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 315 */     if (!areSpikesRetracted() && !source.isIn(DamageTypeTags.AVOIDS_GUARDIAN_THORNS) && !source.isOf(DamageTypes.THORNS)) { Entity entity = source.getSource(); if (entity instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity;
/*     */ 
/*     */ 
/*     */         
/* 319 */         livingEntity.damage(world, getDamageSources().thorns((Entity)this), 2.0F); }
/*     */        }
/*     */     
/* 322 */     if (this.wanderGoal != null) {
/* 323 */       this.wanderGoal.ignoreChanceOnce();
/*     */     }
/*     */     
/* 326 */     return super.damage(world, source, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxLookPitchChange() {
/* 331 */     return 180;
/*     */   }
/*     */ 
/*     */   
/*     */   public void travel(Vec3d movementInput) {
/* 336 */     if (isTouchingWater()) {
/* 337 */       updateVelocity(0.1F, movementInput);
/* 338 */       move(MovementType.SELF, getVelocity());
/* 339 */       setVelocity(getVelocity().multiply(0.9D));
/* 340 */       if (!areSpikesRetracted() && getTarget() == null) {
/* 341 */         setVelocity(getVelocity().add(0.0D, -0.005D, 0.0D));
/*     */       }
/*     */     } else {
/* 344 */       super.travel(movementInput);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static class FireBeamGoal extends Goal {
/*     */     private final GuardianEntity guardian;
/*     */     private int beamTicks;
/*     */     private final boolean elder;
/*     */     
/*     */     public FireBeamGoal(GuardianEntity guardian) {
/* 354 */       this.guardian = guardian;
/* 355 */       this.elder = guardian instanceof ElderGuardianEntity;
/* 356 */       setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK));
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 361 */       LivingEntity livingEntity = this.guardian.getTarget();
/* 362 */       return (livingEntity != null && livingEntity.isAlive());
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldContinue() {
/* 367 */       return (super.shouldContinue() && (this.elder || (this.guardian.getTarget() != null && this.guardian.squaredDistanceTo((Entity)this.guardian.getTarget()) > 9.0D)));
/*     */     }
/*     */ 
/*     */     
/*     */     public void start() {
/* 372 */       this.beamTicks = -10;
/* 373 */       this.guardian.getNavigation().stop();
/* 374 */       LivingEntity livingEntity = this.guardian.getTarget();
/* 375 */       if (livingEntity != null) {
/* 376 */         this.guardian.getLookControl().lookAt((Entity)livingEntity, 90.0F, 90.0F);
/*     */       }
/*     */       
/* 379 */       this.guardian.velocityDirty = true;
/*     */     }
/*     */ 
/*     */     
/*     */     public void stop() {
/* 384 */       this.guardian.setBeamTarget(0);
/* 385 */       this.guardian.setTarget((LivingEntity)null);
/* 386 */       this.guardian.wanderGoal.ignoreChanceOnce();
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldRunEveryTick() {
/* 391 */       return true;
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 396 */       LivingEntity livingEntity = this.guardian.getTarget();
/* 397 */       if (livingEntity == null)
/* 398 */         return;  this.guardian.getNavigation().stop();
/* 399 */       this.guardian.getLookControl().lookAt((Entity)livingEntity, 90.0F, 90.0F);
/* 400 */       if (!this.guardian.canSee((Entity)livingEntity)) {
/* 401 */         this.guardian.setTarget((LivingEntity)null); return;
/*     */       } 
/* 403 */       this.beamTicks++;
/* 404 */       if (this.beamTicks == 0) {
/* 405 */         this.guardian.setBeamTarget(livingEntity.getId());
/* 406 */         if (!this.guardian.isSilent()) {
/* 407 */           this.guardian.getWorld().sendEntityStatus((Entity)this.guardian, (byte)21);
/*     */         }
/* 409 */       } else if (this.beamTicks >= this.guardian.getWarmupTime()) {
/* 410 */         float f = 1.0F;
/* 411 */         if (this.guardian.getWorld().getDifficulty() == Difficulty.HARD) {
/* 412 */           f += 2.0F;
/*     */         }
/*     */         
/* 415 */         if (this.elder) {
/* 416 */           f += 2.0F;
/*     */         }
/*     */         
/* 419 */         ServerWorld serverWorld = getServerWorld((Entity)this.guardian);
/* 420 */         livingEntity.damage(serverWorld, this.guardian.getDamageSources().indirectMagic((Entity)this.guardian, (Entity)this.guardian), f);
/* 421 */         this.guardian.tryAttack(serverWorld, (Entity)livingEntity);
/* 422 */         this.guardian.setTarget((LivingEntity)null);
/*     */       } 
/*     */       
/* 425 */       super.tick();
/*     */     }
/*     */   }
/*     */   
/*     */   private static class GuardianMoveControl
/*     */     extends MoveControl
/*     */   {
/*     */     private final GuardianEntity guardian;
/*     */     
/*     */     public GuardianMoveControl(GuardianEntity guardian) {
/* 435 */       super(guardian);
/* 436 */       this.guardian = guardian;
/*     */     }
/*     */     
/*     */     public void tick()
/*     */     {
/* 441 */       if (this.state != MoveControl.State.MOVE_TO || this.guardian.getNavigation().isIdle()) {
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
/* 474 */         this.guardian.setMovementSpeed(0.0F);
/* 475 */         this.guardian.setSpikesRetracted(false); return;
/*     */       }  Vec3d vec3d = new Vec3d(this.targetX - this.guardian.getX(), this.targetY - this.guardian.getY(), this.targetZ - this.guardian.getZ()); double d = vec3d.length(); double e = vec3d.x / d; double f = vec3d.y / d; double g = vec3d.z / d; float h = (float)(MathHelper.atan2(vec3d.z, vec3d.x) * 57.2957763671875D) - 90.0F; this.guardian.setYaw(wrapDegrees(this.guardian.getYaw(), h, 90.0F)); this.guardian.bodyYaw = this.guardian.getYaw(); float i = (float)(this.speed * this.guardian.getAttributeValue(EntityAttributes.MOVEMENT_SPEED)); float j = MathHelper.lerp(0.125F, this.guardian.getMovementSpeed(), i); this.guardian.setMovementSpeed(j); double k = Math.sin((this.guardian.age + this.guardian.getId()) * 0.5D) * 0.05D; double l = Math.cos((this.guardian.getYaw() * 0.017453292F)); double m = Math.sin((this.guardian.getYaw() * 0.017453292F)); double n = Math.sin((this.guardian.age + this.guardian.getId()) * 0.75D) * 0.05D; this.guardian.setVelocity(this.guardian.getVelocity().add(k * l, n * (m + l) * 0.25D + j * f * 0.1D, k * m)); LookControl lookControl = this.guardian.getLookControl(); double o = this.guardian.getX() + e * 2.0D; double p = this.guardian.getEyeY() + f / d; double q = this.guardian.getZ() + g * 2.0D; double r = lookControl.getLookX(); double s = lookControl.getLookY();
/*     */       double t = lookControl.getLookZ();
/*     */       if (!lookControl.isLookingAtSpecificPosition()) {
/*     */         r = o;
/*     */         s = p;
/*     */         t = q;
/*     */       } 
/*     */       this.guardian.getLookControl().lookAt(MathHelper.lerp(0.125D, r, o), MathHelper.lerp(0.125D, s, p), MathHelper.lerp(0.125D, t, q), 10.0F, 40.0F);
/* 484 */       this.guardian.setSpikesRetracted(true); } } private static class GuardianTargetPredicate implements TargetPredicate.EntityPredicate { public GuardianTargetPredicate(GuardianEntity owner) { this.owner = owner; }
/*     */     
/*     */     private final GuardianEntity owner;
/*     */     
/*     */     public boolean test(@Nullable LivingEntity livingEntity, ServerWorld serverWorld) {
/* 489 */       return ((livingEntity instanceof PlayerEntity || livingEntity instanceof net.minecraft.entity.passive.SquidEntity || livingEntity instanceof net.minecraft.entity.passive.AxolotlEntity) && livingEntity.squaredDistanceTo((Entity)this.owner) > 9.0D);
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\GuardianEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */