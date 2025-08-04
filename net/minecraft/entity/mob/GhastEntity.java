/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import java.util.EnumSet;
/*     */ import java.util.function.BooleanSupplier;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.control.MoveControl;
/*     */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.projectile.FireballEntity;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.DamageTypeTags;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class GhastEntity extends MobEntity implements Monster {
/*     */   private static final TrackedData<Boolean> SHOOTING = DataTracker.registerData(GhastEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   
/*     */   public GhastEntity(EntityType<? extends GhastEntity> entityType, World world) {
/*  50 */     super((EntityType)entityType, world); this.fireballStrength = 1;
/*  51 */     this.experiencePoints = 5;
/*  52 */     this.moveControl = new GhastMoveControl(this, false, () -> false);
/*     */   }
/*     */   private static final byte DEFAULT_FIREBALL_STRENGTH = 1; private int fireballStrength;
/*     */   
/*     */   protected void initGoals() {
/*  57 */     this.goalSelector.add(5, new FlyRandomlyGoal(this));
/*  58 */     this.goalSelector.add(7, new LookAtTargetGoal(this));
/*  59 */     this.goalSelector.add(7, new ShootFireballGoal(this));
/*  60 */     this.targetSelector.add(1, (Goal)new ActiveTargetGoal(this, PlayerEntity.class, 10, true, false, (entity, world) -> (Math.abs(entity.getY() - getY()) <= 4.0D)));
/*     */   }
/*     */   
/*     */   public boolean isShooting() {
/*  64 */     return ((Boolean)this.dataTracker.get(SHOOTING)).booleanValue();
/*     */   }
/*     */   
/*     */   public void setShooting(boolean shooting) {
/*  68 */     this.dataTracker.set(SHOOTING, Boolean.valueOf(shooting));
/*     */   }
/*     */   
/*     */   public int getFireballStrength() {
/*  72 */     return this.fireballStrength;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isDisallowedInPeaceful() {
/*  77 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean isFireballFromPlayer(DamageSource damageSource) {
/*  87 */     return (damageSource.getSource() instanceof FireballEntity && damageSource.getAttacker() instanceof PlayerEntity);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isInvulnerableTo(ServerWorld world, DamageSource source) {
/*  92 */     return ((isInvulnerable() && !source.isIn(DamageTypeTags.BYPASSES_INVULNERABILITY)) || (
/*  93 */       !isFireballFromPlayer(source) && super.isInvulnerableTo(world, source)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void fall(double heightDifference, boolean onGround, BlockState state, BlockPos landedPosition) {}
/*     */ 
/*     */   
/*     */   public boolean isClimbing() {
/* 102 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void travel(Vec3d movementInput) {
/* 107 */     travelFlying(movementInput, 0.02F);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 112 */     if (isFireballFromPlayer(source)) {
/* 113 */       super.damage(world, source, 1000.0F);
/* 114 */       return true;
/*     */     } 
/* 116 */     return isInvulnerableTo(world, source) ? false : super.damage(world, source, amount);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 122 */     super.initDataTracker(builder);
/* 123 */     builder.add(SHOOTING, Boolean.valueOf(false));
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createGhastAttributes() {
/* 127 */     return MobEntity.createMobAttributes()
/* 128 */       .add(EntityAttributes.MAX_HEALTH, 10.0D)
/* 129 */       .add(EntityAttributes.FOLLOW_RANGE, 100.0D)
/* 130 */       .add(EntityAttributes.CAMERA_DISTANCE, 8.0D)
/* 131 */       .add(EntityAttributes.FLYING_SPEED, 0.06D);
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundCategory getSoundCategory() {
/* 136 */     return SoundCategory.HOSTILE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 141 */     return SoundEvents.ENTITY_GHAST_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 146 */     return SoundEvents.ENTITY_GHAST_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 151 */     return SoundEvents.ENTITY_GHAST_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected float getSoundVolume() {
/* 156 */     return 5.0F;
/*     */   }
/*     */   
/*     */   public static boolean canSpawn(EntityType<GhastEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
/* 160 */     return (world.getDifficulty() != Difficulty.PEACEFUL && random.nextInt(20) == 0 && canMobSpawn((EntityType)type, world, spawnReason, pos, random));
/*     */   }
/*     */ 
/*     */   
/*     */   public int getLimitPerChunk() {
/* 165 */     return 1;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 170 */     super.writeCustomData(view);
/* 171 */     view.putByte("ExplosionPower", (byte)this.fireballStrength);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 176 */     super.readCustomData(view);
/* 177 */     this.fireballStrength = view.getByte("ExplosionPower", (byte)1);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasQuadLeashAttachmentPoints() {
/* 182 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public double getElasticLeashDistance() {
/* 187 */     return 10.0D;
/*     */   }
/*     */ 
/*     */   
/*     */   public double getLeashSnappingDistance() {
/* 192 */     return 16.0D;
/*     */   }
/*     */   
/*     */   public static void updateYaw(MobEntity ghast) {
/* 196 */     if (ghast.getTarget() == null) {
/* 197 */       Vec3d vec3d = ghast.getVelocity();
/* 198 */       ghast.setYaw(-((float)MathHelper.atan2(vec3d.x, vec3d.z)) * 57.295776F);
/* 199 */       ghast.bodyYaw = ghast.getYaw();
/*     */     } else {
/* 201 */       LivingEntity livingEntity = ghast.getTarget();
/* 202 */       double d = 64.0D;
/* 203 */       if (livingEntity.squaredDistanceTo((Entity)ghast) < 4096.0D) {
/* 204 */         double e = livingEntity.getX() - ghast.getX();
/* 205 */         double f = livingEntity.getZ() - ghast.getZ();
/* 206 */         ghast.setYaw(-((float)MathHelper.atan2(e, f)) * 57.295776F);
/* 207 */         ghast.bodyYaw = ghast.getYaw();
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static class FlyRandomlyGoal extends Goal {
/*     */     private static final int field_59707 = 64;
/*     */     private final MobEntity ghast;
/*     */     private final int blockCheckDistance;
/*     */     
/*     */     public FlyRandomlyGoal(MobEntity ghast) {
/* 218 */       this(ghast, 0);
/*     */     }
/*     */     
/*     */     public FlyRandomlyGoal(MobEntity ghast, int blockCheckDistance) {
/* 222 */       this.ghast = ghast;
/* 223 */       this.blockCheckDistance = blockCheckDistance;
/* 224 */       setControls(EnumSet.of(Goal.Control.MOVE));
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 229 */       MoveControl moveControl = this.ghast.getMoveControl();
/* 230 */       if (!moveControl.isMoving()) {
/* 231 */         return true;
/*     */       }
/* 233 */       double d = moveControl.getTargetX() - this.ghast.getX();
/* 234 */       double e = moveControl.getTargetY() - this.ghast.getY();
/* 235 */       double f = moveControl.getTargetZ() - this.ghast.getZ();
/* 236 */       double g = d * d + e * e + f * f;
/* 237 */       return (g < 1.0D || g > 3600.0D);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean shouldContinue() {
/* 243 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public void start() {
/* 248 */       Vec3d vec3d = locateTarget(this.ghast, this.blockCheckDistance);
/* 249 */       this.ghast.getMoveControl().moveTo(vec3d.getX(), vec3d.getY(), vec3d.getZ(), 1.0D);
/*     */     }
/*     */     
/*     */     public static Vec3d locateTarget(MobEntity ghast, int blockCheckDistance) {
/* 253 */       World world = ghast.getWorld();
/* 254 */       Random random = ghast.getRandom();
/* 255 */       Vec3d vec3d = ghast.getPos();
/* 256 */       Vec3d vec3d2 = null;
/*     */       
/* 258 */       for (int i = 0; i < 64; i++) {
/* 259 */         vec3d2 = getTargetPos(ghast, vec3d, random);
/* 260 */         if (vec3d2 != null && isTargetValid(world, vec3d2, blockCheckDistance)) {
/* 261 */           return vec3d2;
/*     */         }
/*     */       } 
/*     */       
/* 265 */       if (vec3d2 == null) {
/* 266 */         vec3d2 = addRandom(vec3d, random);
/*     */       }
/*     */       
/* 269 */       BlockPos blockPos = BlockPos.ofFloored((Position)vec3d2);
/* 270 */       int j = world.getTopY(Heightmap.Type.MOTION_BLOCKING, blockPos.getX(), blockPos.getZ());
/* 271 */       if (j < blockPos.getY() && j > world.getBottomY()) {
/* 272 */         vec3d2 = new Vec3d(vec3d2.getX(), ghast.getY() - Math.abs(ghast.getY() - vec3d2.getY()), vec3d2.getZ());
/*     */       }
/*     */       
/* 275 */       return vec3d2;
/*     */     }
/*     */     
/*     */     private static boolean isTargetValid(World world, Vec3d pos, int blockCheckDistance) {
/* 279 */       if (blockCheckDistance <= 0) {
/* 280 */         return true;
/*     */       }
/* 282 */       BlockPos blockPos = BlockPos.ofFloored((Position)pos);
/* 283 */       if (!world.getBlockState(blockPos).isAir()) {
/* 284 */         return false;
/*     */       }
/* 286 */       for (Direction direction : Direction.values()) {
/* 287 */         for (int i = 1; i < blockCheckDistance; i++) {
/* 288 */           BlockPos blockPos2 = blockPos.offset(direction, i);
/* 289 */           if (!world.getBlockState(blockPos2).isAir()) {
/* 290 */             return true;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 295 */       return false;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private static Vec3d addRandom(Vec3d pos, Random random) {
/* 301 */       double d = pos.getX() + ((random.nextFloat() * 2.0F - 1.0F) * 16.0F);
/* 302 */       double e = pos.getY() + ((random.nextFloat() * 2.0F - 1.0F) * 16.0F);
/* 303 */       double f = pos.getZ() + ((random.nextFloat() * 2.0F - 1.0F) * 16.0F);
/* 304 */       return new Vec3d(d, e, f);
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     private static Vec3d getTargetPos(MobEntity ghast, Vec3d pos, Random random) {
/* 309 */       Vec3d vec3d = addRandom(pos, random);
/* 310 */       return (ghast.hasPositionTarget() && !ghast.isInPositionTargetRange(vec3d)) ? null : vec3d;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class GhastMoveControl extends MoveControl {
/*     */     private final MobEntity ghast;
/*     */     private int collisionCheckCooldown;
/*     */     private final boolean happy;
/*     */     private final BooleanSupplier shouldStayStill;
/*     */     
/*     */     public GhastMoveControl(MobEntity ghast, boolean happy, BooleanSupplier shouldStayStill) {
/* 321 */       super(ghast);
/* 322 */       this.ghast = ghast;
/* 323 */       this.happy = happy;
/* 324 */       this.shouldStayStill = shouldStayStill;
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 329 */       if (this.shouldStayStill.getAsBoolean()) {
/* 330 */         this.state = MoveControl.State.WAIT;
/* 331 */         this.ghast.stopMovement();
/*     */       } 
/*     */       
/* 334 */       if (this.state != MoveControl.State.MOVE_TO)
/* 335 */         return;  if (this.collisionCheckCooldown-- <= 0) {
/* 336 */         this.collisionCheckCooldown += this.ghast.getRandom().nextInt(5) + 2;
/* 337 */         Vec3d vec3d = new Vec3d(this.targetX - this.ghast.getX(), this.targetY - this.ghast.getY(), this.targetZ - this.ghast.getZ());
/* 338 */         if (willCollide(vec3d)) {
/* 339 */           this.ghast.setVelocity(this.ghast.getVelocity().add(vec3d.normalize().multiply(this.ghast.getAttributeValue(EntityAttributes.FLYING_SPEED) * 5.0D / 3.0D)));
/*     */         } else {
/* 341 */           this.state = MoveControl.State.WAIT;
/*     */         } 
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     private boolean willCollide(Vec3d movement) {
/* 348 */       Box box = this.ghast.getBoundingBox();
/* 349 */       Box box2 = box.offset(movement);
/* 350 */       if (this.happy) {
/* 351 */         for (BlockPos blockPos : BlockPos.iterate(box2.expand(1.0D))) {
/* 352 */           if (!canPassThrough((BlockView)this.ghast.getWorld(), (Vec3d)null, (Vec3d)null, blockPos, false, false)) {
/* 353 */             return false;
/*     */           }
/*     */         } 
/*     */       }
/*     */       
/* 358 */       boolean bl = this.ghast.isTouchingWater();
/* 359 */       boolean bl2 = this.ghast.isInLava();
/* 360 */       Vec3d vec3d = this.ghast.getPos();
/* 361 */       Vec3d vec3d2 = vec3d.add(movement);
/*     */       
/* 363 */       return BlockView.collectCollisionsBetween(vec3d, vec3d2, box2, (pos, version) -> box.contains(pos) ? true : canPassThrough((BlockView)this.ghast.getWorld(), vec3d, vec3d2, pos, bl, bl2));
/*     */     }
/*     */ 
/*     */     
/*     */     private boolean canPassThrough(BlockView world, @Nullable Vec3d oldPos, @Nullable Vec3d newPos, BlockPos blockPos, boolean waterAllowed, boolean lavaAllowed) {
/* 368 */       BlockState blockState = world.getBlockState(blockPos);
/* 369 */       if (blockState.isAir()) {
/* 370 */         return true;
/*     */       }
/* 372 */       boolean bl = (oldPos != null && newPos != null);
/* 373 */       boolean bl2 = bl ? (!this.ghast.collides(oldPos, newPos, blockState.getCollisionShape(world, blockPos).offset(new Vec3d((Vec3i)blockPos)).getBoundingBoxes())) : blockState.getCollisionShape(world, blockPos).isEmpty();
/*     */ 
/*     */       
/* 376 */       if (!this.happy)
/* 377 */         return bl2; 
/* 378 */       if (blockState.isIn(BlockTags.HAPPY_GHAST_AVOIDS)) {
/* 379 */         return false;
/*     */       }
/* 381 */       FluidState fluidState = world.getFluidState(blockPos);
/* 382 */       if (!fluidState.isEmpty() && (!bl || this.ghast.collidesWithFluid(fluidState, blockPos, oldPos, newPos))) {
/* 383 */         if (fluidState.isIn(FluidTags.WATER)) {
/* 384 */           return waterAllowed;
/*     */         }
/*     */         
/* 387 */         if (fluidState.isIn(FluidTags.LAVA)) {
/* 388 */           return lavaAllowed;
/*     */         }
/*     */       } 
/*     */       
/* 392 */       return bl2;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class LookAtTargetGoal
/*     */     extends Goal
/*     */   {
/*     */     private final MobEntity ghast;
/*     */     
/*     */     public LookAtTargetGoal(MobEntity ghast) {
/* 402 */       this.ghast = ghast;
/* 403 */       setControls(EnumSet.of(Goal.Control.LOOK));
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 408 */       return true;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldRunEveryTick() {
/* 413 */       return true;
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 418 */       GhastEntity.updateYaw(this.ghast);
/*     */     }
/*     */   }
/*     */   
/*     */   private static class ShootFireballGoal extends Goal {
/*     */     private final GhastEntity ghast;
/*     */     public int cooldown;
/*     */     
/*     */     public ShootFireballGoal(GhastEntity ghast) {
/* 427 */       this.ghast = ghast;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 432 */       return (this.ghast.getTarget() != null);
/*     */     }
/*     */ 
/*     */     
/*     */     public void start() {
/* 437 */       this.cooldown = 0;
/*     */     }
/*     */ 
/*     */     
/*     */     public void stop() {
/* 442 */       this.ghast.setShooting(false);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldRunEveryTick() {
/* 447 */       return true;
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 452 */       LivingEntity livingEntity = this.ghast.getTarget();
/* 453 */       if (livingEntity == null)
/* 454 */         return;  double d = 64.0D;
/* 455 */       if (livingEntity.squaredDistanceTo((Entity)this.ghast) < 4096.0D && this.ghast.canSee((Entity)livingEntity)) {
/* 456 */         World world = this.ghast.getWorld();
/* 457 */         this.cooldown++;
/* 458 */         if (this.cooldown == 10 && !this.ghast.isSilent()) {
/* 459 */           world.syncWorldEvent(null, 1015, this.ghast.getBlockPos(), 0);
/*     */         }
/*     */         
/* 462 */         if (this.cooldown == 20) {
/* 463 */           double e = 4.0D;
/* 464 */           Vec3d vec3d = this.ghast.getRotationVec(1.0F);
/* 465 */           double f = livingEntity.getX() - this.ghast.getX() + vec3d.x * 4.0D;
/* 466 */           double g = livingEntity.getBodyY(0.5D) - 0.5D + this.ghast.getBodyY(0.5D);
/* 467 */           double h = livingEntity.getZ() - this.ghast.getZ() + vec3d.z * 4.0D;
/* 468 */           Vec3d vec3d2 = new Vec3d(f, g, h);
/* 469 */           if (!this.ghast.isSilent()) {
/* 470 */             world.syncWorldEvent(null, 1016, this.ghast.getBlockPos(), 0);
/*     */           }
/*     */           
/* 473 */           FireballEntity fireballEntity = new FireballEntity(world, this.ghast, vec3d2.normalize(), this.ghast.getFireballStrength());
/* 474 */           fireballEntity.setPosition(this.ghast.getX() + vec3d.x * 4.0D, this.ghast.getBodyY(0.5D) + 0.5D, fireballEntity.getZ() + vec3d.z * 4.0D);
/* 475 */           world.spawnEntity((Entity)fireballEntity);
/* 476 */           this.cooldown = -40;
/*     */         } 
/* 478 */       } else if (this.cooldown > 0) {
/* 479 */         this.cooldown--;
/*     */       } 
/*     */       
/* 482 */       this.ghast.setShooting((this.cooldown > 10));
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\GhastEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */