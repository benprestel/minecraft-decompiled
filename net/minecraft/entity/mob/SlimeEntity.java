/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import java.util.EnumSet;
/*     */ import net.minecraft.enchantment.EnchantmentHelper;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityDimensions;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.control.MoveControl;
/*     */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.conversion.EntityConversionContext;
/*     */ import net.minecraft.entity.conversion.EntityConversionType;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.entity.passive.IronGolemEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.tag.BiomeTags;
/*     */ import net.minecraft.scoreboard.Team;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.ChunkRandom;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class SlimeEntity extends MobEntity implements Monster {
/*     */   private static final TrackedData<Integer> SLIME_SIZE = DataTracker.registerData(SlimeEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   public static final int MIN_SIZE = 1;
/*     */   public static final int MAX_SIZE = 127;
/*     */   public static final int field_50136 = 4;
/*     */   private static final boolean DEFAULT_ON_GROUND_LAST_TICK = false;
/*     */   public float targetStretch;
/*     */   public float stretch;
/*     */   public float lastStretch;
/*     */   private boolean onGroundLastTick;
/*     */   
/*     */   public SlimeEntity(EntityType<? extends SlimeEntity> entityType, World world) {
/*  62 */     super((EntityType)entityType, world); this.onGroundLastTick = false;
/*  63 */     reinitDimensions();
/*  64 */     this.moveControl = new SlimeMoveControl(this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/*  69 */     this.goalSelector.add(1, new SwimmingGoal(this));
/*  70 */     this.goalSelector.add(2, new FaceTowardTargetGoal(this));
/*  71 */     this.goalSelector.add(3, new RandomLookGoal(this));
/*  72 */     this.goalSelector.add(5, new MoveGoal(this));
/*  73 */     this.targetSelector.add(1, (Goal)new ActiveTargetGoal(this, PlayerEntity.class, 10, true, false, (target, world) -> (Math.abs(target.getY() - getY()) <= 4.0D)));
/*  74 */     this.targetSelector.add(3, (Goal)new ActiveTargetGoal(this, IronGolemEntity.class, true));
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundCategory getSoundCategory() {
/*  79 */     return SoundCategory.HOSTILE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  84 */     super.initDataTracker(builder);
/*  85 */     builder.add(SLIME_SIZE, Integer.valueOf(1));
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public void setSize(int size, boolean heal) {
/*  90 */     int i = MathHelper.clamp(size, 1, 127);
/*  91 */     this.dataTracker.set(SLIME_SIZE, Integer.valueOf(i));
/*  92 */     refreshPosition();
/*  93 */     calculateDimensions();
/*  94 */     getAttributeInstance(EntityAttributes.MAX_HEALTH).setBaseValue((i * i));
/*  95 */     getAttributeInstance(EntityAttributes.MOVEMENT_SPEED).setBaseValue((0.2F + 0.1F * i));
/*  96 */     getAttributeInstance(EntityAttributes.ATTACK_DAMAGE).setBaseValue(i);
/*  97 */     if (heal) {
/*  98 */       setHealth(getMaxHealth());
/*     */     }
/*     */     
/* 101 */     this.experiencePoints = i;
/*     */   }
/*     */   
/*     */   public int getSize() {
/* 105 */     return ((Integer)this.dataTracker.get(SLIME_SIZE)).intValue();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 110 */     super.writeCustomData(view);
/* 111 */     view.putInt("Size", getSize() - 1);
/* 112 */     view.putBoolean("wasOnGround", this.onGroundLastTick);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 117 */     setSize(view.getInt("Size", 0) + 1, false);
/* 118 */     super.readCustomData(view);
/* 119 */     this.onGroundLastTick = view.getBoolean("wasOnGround", false);
/*     */   }
/*     */   
/*     */   public boolean isSmall() {
/* 123 */     return (getSize() <= 1);
/*     */   }
/*     */   
/*     */   protected ParticleEffect getParticles() {
/* 127 */     return (ParticleEffect)ParticleTypes.ITEM_SLIME;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isDisallowedInPeaceful() {
/* 132 */     return (getSize() > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 137 */     this.lastStretch = this.stretch;
/* 138 */     this.stretch += (this.targetStretch - this.stretch) * 0.5F;
/* 139 */     super.tick();
/* 140 */     if (isOnGround() && !this.onGroundLastTick) {
/* 141 */       float f = getDimensions(getPose()).width() * 2.0F;
/* 142 */       float g = f / 2.0F;
/*     */       
/* 144 */       for (int i = 0; i < f * 16.0F; i++) {
/* 145 */         float h = this.random.nextFloat() * 6.2831855F;
/* 146 */         float j = this.random.nextFloat() * 0.5F + 0.5F;
/* 147 */         float k = MathHelper.sin(h) * g * j;
/* 148 */         float l = MathHelper.cos(h) * g * j;
/* 149 */         getWorld().addParticleClient(getParticles(), getX() + k, getY(), getZ() + l, 0.0D, 0.0D, 0.0D);
/*     */       } 
/*     */       
/* 152 */       playSound(getSquishSound(), getSoundVolume(), ((this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F) / 0.8F);
/* 153 */       this.targetStretch = -0.5F;
/* 154 */     } else if (!isOnGround() && this.onGroundLastTick) {
/* 155 */       this.targetStretch = 1.0F;
/*     */     } 
/*     */     
/* 158 */     this.onGroundLastTick = isOnGround();
/* 159 */     updateStretch();
/*     */   }
/*     */   
/*     */   protected void updateStretch() {
/* 163 */     this.targetStretch *= 0.6F;
/*     */   }
/*     */   
/*     */   protected int getTicksUntilNextJump() {
/* 167 */     return this.random.nextInt(20) + 10;
/*     */   }
/*     */ 
/*     */   
/*     */   public void calculateDimensions() {
/* 172 */     double d = getX();
/* 173 */     double e = getY();
/* 174 */     double f = getZ();
/* 175 */     super.calculateDimensions();
/* 176 */     setPosition(d, e, f);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/* 181 */     if (SLIME_SIZE.equals(data)) {
/* 182 */       calculateDimensions();
/* 183 */       setYaw(this.headYaw);
/* 184 */       this.bodyYaw = this.headYaw;
/* 185 */       if (isTouchingWater() && this.random.nextInt(20) == 0) {
/* 186 */         onSwimmingStart();
/*     */       }
/*     */     } 
/*     */     
/* 190 */     super.onTrackedDataSet(data);
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityType<? extends SlimeEntity> getType() {
/* 195 */     return super.getType();
/*     */   }
/*     */ 
/*     */   
/*     */   public void remove(Entity.RemovalReason reason) {
/* 200 */     int i = getSize();
/* 201 */     if (!(getWorld()).isClient && i > 1 && isDead()) {
/* 202 */       float f = getDimensions(getPose()).width();
/* 203 */       float g = f / 2.0F;
/* 204 */       int j = i / 2;
/* 205 */       int k = 2 + this.random.nextInt(3);
/* 206 */       Team team = getScoreboardTeam();
/*     */       
/* 208 */       for (int l = 0; l < k; l++) {
/* 209 */         float h = ((l % 2) - 0.5F) * g;
/* 210 */         float m = ((l / 2) - 0.5F) * g;
/* 211 */         convertTo(getType(), new EntityConversionContext(EntityConversionType.SPLIT_ON_DEATH, false, false, team), SpawnReason.TRIGGERED, newSlime -> {
/*     */               newSlime.setSize(i, true);
/*     */               
/*     */               newSlime.refreshPositionAndAngles(getX() + f, getY() + 0.5D, getZ() + g, this.random.nextFloat() * 360.0F, 0.0F);
/*     */             });
/*     */       } 
/*     */     } 
/* 218 */     super.remove(reason);
/*     */   }
/*     */ 
/*     */   
/*     */   public void pushAwayFrom(Entity entity) {
/* 223 */     super.pushAwayFrom(entity);
/* 224 */     if (entity instanceof IronGolemEntity && canAttack()) {
/* 225 */       damage((LivingEntity)entity);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void onPlayerCollision(PlayerEntity player) {
/* 231 */     if (canAttack()) {
/* 232 */       damage((LivingEntity)player);
/*     */     }
/*     */   }
/*     */   
/*     */   protected void damage(LivingEntity target) {
/* 237 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (isAlive() && isInAttackRange(target) && canSee((Entity)target)) {
/* 238 */         DamageSource damageSource = getDamageSources().mobAttack(this);
/* 239 */         if (target.damage(serverWorld, damageSource, getDamageAmount())) {
/* 240 */           playSound(SoundEvents.ENTITY_SLIME_ATTACK, 1.0F, (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
/* 241 */           EnchantmentHelper.onTargetDamaged(serverWorld, (Entity)target, damageSource);
/*     */         } 
/*     */       }  }
/*     */   
/*     */   }
/*     */   
/*     */   protected Vec3d getPassengerAttachmentPos(Entity passenger, EntityDimensions dimensions, float scaleFactor) {
/* 248 */     return new Vec3d(0.0D, dimensions.height() - 0.015625D * getSize() * scaleFactor, 0.0D);
/*     */   }
/*     */   
/*     */   protected boolean canAttack() {
/* 252 */     return (!isSmall() && canActVoluntarily());
/*     */   }
/*     */   
/*     */   protected float getDamageAmount() {
/* 256 */     return (float)getAttributeValue(EntityAttributes.ATTACK_DAMAGE);
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 261 */     return isSmall() ? SoundEvents.ENTITY_SLIME_HURT_SMALL : SoundEvents.ENTITY_SLIME_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 266 */     return isSmall() ? SoundEvents.ENTITY_SLIME_DEATH_SMALL : SoundEvents.ENTITY_SLIME_DEATH;
/*     */   }
/*     */   
/*     */   protected SoundEvent getSquishSound() {
/* 270 */     return isSmall() ? SoundEvents.ENTITY_SLIME_SQUISH_SMALL : SoundEvents.ENTITY_SLIME_SQUISH;
/*     */   }
/*     */   
/*     */   public static boolean canSpawn(EntityType<SlimeEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
/* 274 */     if (world.getDifficulty() != Difficulty.PEACEFUL) {
/* 275 */       if (SpawnReason.isAnySpawner(spawnReason)) {
/* 276 */         return canMobSpawn((EntityType)type, world, spawnReason, pos, random);
/*     */       }
/*     */       
/* 279 */       if (world.getBiome(pos).isIn(BiomeTags.ALLOWS_SURFACE_SLIME_SPAWNS) && pos.getY() > 50 && pos.getY() < 70 && random.nextFloat() < 0.5F)
/*     */       {
/*     */ 
/*     */         
/* 283 */         if (random.nextFloat() < world.getMoonSize() && world.getLightLevel(pos) <= random.nextInt(8))
/*     */         {
/* 285 */           return canMobSpawn((EntityType)type, world, spawnReason, pos, random);
/*     */         }
/*     */       }
/* 288 */       if (!(world instanceof StructureWorldAccess)) {
/* 289 */         return false;
/*     */       }
/*     */       
/* 292 */       ChunkPos chunkPos = new ChunkPos(pos);
/* 293 */       boolean bl = (ChunkRandom.getSlimeRandom(chunkPos.x, chunkPos.z, ((StructureWorldAccess)world).getSeed(), 987234911L).nextInt(10) == 0);
/* 294 */       if (random.nextInt(10) == 0 && bl && pos.getY() < 40) {
/* 295 */         return canMobSpawn((EntityType)type, world, spawnReason, pos, random);
/*     */       }
/*     */     } 
/*     */     
/* 299 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected float getSoundVolume() {
/* 304 */     return 0.4F * getSize();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxLookPitchChange() {
/* 309 */     return 0;
/*     */   }
/*     */   
/*     */   protected boolean makesJumpSound() {
/* 313 */     return (getSize() > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public void jump() {
/* 318 */     Vec3d vec3d = getVelocity();
/* 319 */     setVelocity(vec3d.x, getJumpVelocity(), vec3d.z);
/* 320 */     this.velocityDirty = true;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 326 */     Random random = world.getRandom();
/* 327 */     int i = random.nextInt(3);
/* 328 */     if (i < 2 && random.nextFloat() < 0.5F * difficulty.getClampedLocalDifficulty()) {
/* 329 */       i++;
/*     */     }
/*     */     
/* 332 */     int j = 1 << i;
/* 333 */     setSize(j, true);
/* 334 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */   
/*     */   float getJumpSoundPitch() {
/* 338 */     float f = isSmall() ? 1.4F : 0.8F;
/* 339 */     return ((this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F) * f;
/*     */   }
/*     */   
/*     */   protected SoundEvent getJumpSound() {
/* 343 */     return isSmall() ? SoundEvents.ENTITY_SLIME_JUMP_SMALL : SoundEvents.ENTITY_SLIME_JUMP;
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions getBaseDimensions(EntityPose pose) {
/* 348 */     return super.getBaseDimensions(pose).scaled(getSize());
/*     */   }
/*     */   
/*     */   private static class FaceTowardTargetGoal extends Goal {
/*     */     private final SlimeEntity slime;
/*     */     private int ticksLeft;
/*     */     
/*     */     public FaceTowardTargetGoal(SlimeEntity slime) {
/* 356 */       this.slime = slime;
/* 357 */       setControls(EnumSet.of(Goal.Control.LOOK));
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 362 */       LivingEntity livingEntity = this.slime.getTarget();
/* 363 */       if (livingEntity == null) {
/* 364 */         return false;
/*     */       }
/* 366 */       return !this.slime.canTarget(livingEntity) ? false : (this.slime.getMoveControl() instanceof SlimeEntity.SlimeMoveControl);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void start() {
/* 372 */       this.ticksLeft = toGoalTicks(300);
/* 373 */       super.start();
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldContinue() {
/* 378 */       LivingEntity livingEntity = this.slime.getTarget();
/* 379 */       if (livingEntity == null) {
/* 380 */         return false;
/*     */       }
/* 382 */       return !this.slime.canTarget(livingEntity) ? false : (!(--this.ticksLeft <= 0));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean shouldRunEveryTick() {
/* 388 */       return true;
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 393 */       LivingEntity livingEntity = this.slime.getTarget();
/* 394 */       if (livingEntity != null) {
/* 395 */         this.slime.lookAtEntity((Entity)livingEntity, 10.0F, 10.0F);
/*     */       }
/*     */       
/* 398 */       MoveControl moveControl = this.slime.getMoveControl(); if (moveControl instanceof SlimeEntity.SlimeMoveControl) { SlimeEntity.SlimeMoveControl slimeMoveControl = (SlimeEntity.SlimeMoveControl)moveControl;
/* 399 */         slimeMoveControl.look(this.slime.getYaw(), this.slime.canAttack()); }
/*     */     
/*     */     }
/*     */   }
/*     */   
/*     */   private static class MoveGoal extends Goal {
/*     */     private final SlimeEntity slime;
/*     */     
/*     */     public MoveGoal(SlimeEntity slime) {
/* 408 */       this.slime = slime;
/* 409 */       setControls(EnumSet.of(Goal.Control.JUMP, Goal.Control.MOVE));
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 414 */       return !this.slime.hasVehicle();
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 419 */       MoveControl moveControl = this.slime.getMoveControl(); if (moveControl instanceof SlimeEntity.SlimeMoveControl) { SlimeEntity.SlimeMoveControl slimeMoveControl = (SlimeEntity.SlimeMoveControl)moveControl;
/* 420 */         slimeMoveControl.move(1.0D); }
/*     */     
/*     */     }
/*     */   }
/*     */   
/*     */   private static class RandomLookGoal extends Goal {
/*     */     private final SlimeEntity slime;
/*     */     private float targetYaw;
/*     */     private int timer;
/*     */     
/*     */     public RandomLookGoal(SlimeEntity slime) {
/* 431 */       this.slime = slime;
/* 432 */       setControls(EnumSet.of(Goal.Control.LOOK));
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 437 */       return (this.slime.getTarget() == null && (this.slime.isOnGround() || this.slime.isTouchingWater() || this.slime.isInLava() || this.slime.hasStatusEffect(StatusEffects.LEVITATION)) && this.slime.getMoveControl() instanceof SlimeEntity.SlimeMoveControl);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void tick() {
/* 444 */       if (--this.timer <= 0) {
/* 445 */         this.timer = getTickCount(40 + this.slime.getRandom().nextInt(60));
/* 446 */         this.targetYaw = this.slime.getRandom().nextInt(360);
/*     */       } 
/*     */       
/* 449 */       MoveControl moveControl = this.slime.getMoveControl(); if (moveControl instanceof SlimeEntity.SlimeMoveControl) { SlimeEntity.SlimeMoveControl slimeMoveControl = (SlimeEntity.SlimeMoveControl)moveControl;
/* 450 */         slimeMoveControl.look(this.targetYaw, false); }
/*     */     
/*     */     }
/*     */   }
/*     */   
/*     */   private static class SlimeMoveControl extends MoveControl {
/*     */     private float targetYaw;
/*     */     private int ticksUntilJump;
/*     */     private final SlimeEntity slime;
/*     */     private boolean jumpOften;
/*     */     
/*     */     public SlimeMoveControl(SlimeEntity slime) {
/* 462 */       super(slime);
/* 463 */       this.slime = slime;
/* 464 */       this.targetYaw = 180.0F * slime.getYaw() / 3.1415927F;
/*     */     }
/*     */     
/*     */     public void look(float targetYaw, boolean jumpOften) {
/* 468 */       this.targetYaw = targetYaw;
/* 469 */       this.jumpOften = jumpOften;
/*     */     }
/*     */     
/*     */     public void move(double speed) {
/* 473 */       this.speed = speed;
/* 474 */       this.state = MoveControl.State.MOVE_TO;
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 479 */       this.entity.setYaw(wrapDegrees(this.entity.getYaw(), this.targetYaw, 90.0F));
/* 480 */       this.entity.headYaw = this.entity.getYaw();
/* 481 */       this.entity.bodyYaw = this.entity.getYaw();
/* 482 */       if (this.state != MoveControl.State.MOVE_TO) {
/* 483 */         this.entity.setForwardSpeed(0.0F); return;
/*     */       } 
/* 485 */       this.state = MoveControl.State.WAIT;
/* 486 */       if (this.entity.isOnGround()) {
/* 487 */         this.entity.setMovementSpeed((float)(this.speed * this.entity.getAttributeValue(EntityAttributes.MOVEMENT_SPEED)));
/* 488 */         if (this.ticksUntilJump-- <= 0) {
/* 489 */           this.ticksUntilJump = this.slime.getTicksUntilNextJump();
/* 490 */           if (this.jumpOften) {
/* 491 */             this.ticksUntilJump /= 3;
/*     */           }
/*     */           
/* 494 */           this.slime.getJumpControl().setActive();
/* 495 */           if (this.slime.makesJumpSound()) {
/* 496 */             this.slime.playSound(this.slime.getJumpSound(), this.slime.getSoundVolume(), this.slime.getJumpSoundPitch());
/*     */           }
/*     */         } else {
/* 499 */           this.slime.sidewaysSpeed = 0.0F;
/* 500 */           this.slime.forwardSpeed = 0.0F;
/* 501 */           this.entity.setMovementSpeed(0.0F);
/*     */         } 
/*     */       } else {
/* 504 */         this.entity.setMovementSpeed((float)(this.speed * this.entity.getAttributeValue(EntityAttributes.MOVEMENT_SPEED)));
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private static class SwimmingGoal
/*     */     extends Goal {
/*     */     private final SlimeEntity slime;
/*     */     
/*     */     public SwimmingGoal(SlimeEntity slime) {
/* 514 */       this.slime = slime;
/* 515 */       setControls(EnumSet.of(Goal.Control.JUMP, Goal.Control.MOVE));
/* 516 */       slime.getNavigation().setCanSwim(true);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 521 */       return ((this.slime.isTouchingWater() || this.slime.isInLava()) && this.slime.getMoveControl() instanceof SlimeEntity.SlimeMoveControl);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldRunEveryTick() {
/* 526 */       return true;
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 531 */       if (this.slime.getRandom().nextFloat() < 0.8F) {
/* 532 */         this.slime.getJumpControl().setActive();
/*     */       }
/*     */       
/* 535 */       MoveControl moveControl = this.slime.getMoveControl(); if (moveControl instanceof SlimeEntity.SlimeMoveControl) { SlimeEntity.SlimeMoveControl slimeMoveControl = (SlimeEntity.SlimeMoveControl)moveControl;
/* 536 */         slimeMoveControl.move(1.2D); }
/*     */     
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\SlimeEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */