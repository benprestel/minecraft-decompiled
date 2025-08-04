/*     */ package net.minecraft.entity.boss;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.RangedAttackMob;
/*     */ import net.minecraft.entity.ai.TargetPredicate;
/*     */ import net.minecraft.entity.ai.control.FlightMoveControl;
/*     */ import net.minecraft.entity.ai.control.MoveControl;
/*     */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.FlyGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.LookAroundGoal;
/*     */ import net.minecraft.entity.ai.goal.LookAtEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.ProjectileAttackGoal;
/*     */ import net.minecraft.entity.ai.goal.RevengeGoal;
/*     */ import net.minecraft.entity.ai.pathing.BirdNavigation;
/*     */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.entity.mob.HostileEntity;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.mob.PathAwareEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.projectile.WitherSkullEntity;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.particle.TintedParticleEffect;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.DamageTypeTags;
/*     */ import net.minecraft.registry.tag.EntityTypeTags;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import net.minecraft.world.GameRules;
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
/*     */ 
/*     */ 
/*     */ public class WitherEntity
/*     */   extends HostileEntity
/*     */   implements RangedAttackMob
/*     */ {
/*  74 */   private static final TrackedData<Integer> TRACKED_ENTITY_ID_1 = DataTracker.registerData(WitherEntity.class, TrackedDataHandlerRegistry.INTEGER); private static final TrackedData<Integer> TRACKED_ENTITY_ID_2 = DataTracker.registerData(WitherEntity.class, TrackedDataHandlerRegistry.INTEGER); private static final TrackedData<Integer> TRACKED_ENTITY_ID_3 = DataTracker.registerData(WitherEntity.class, TrackedDataHandlerRegistry.INTEGER); private static final List<TrackedData<Integer>> TRACKED_ENTITY_IDS = (List<TrackedData<Integer>>)ImmutableList.of(TRACKED_ENTITY_ID_1, TRACKED_ENTITY_ID_2, TRACKED_ENTITY_ID_3); private static final int ON_SUMMONED_INVUL_TIMER = 220; private static final int DEFAULT_INVUL_TIMER = 0; private final float[] sideHeadPitches; private final float[] sideHeadYaws; private final float[] lastSideHeadPitches; private final float[] lastSideHeadYaws; private static final TrackedData<Integer> INVUL_TIMER = DataTracker.registerData(WitherEntity.class, TrackedDataHandlerRegistry.INTEGER); private final int[] skullCooldowns; private final int[] chargedSkullCooldowns; private int blockBreakingCooldown; private final ServerBossBar bossBar; private static final TargetPredicate.EntityPredicate CAN_ATTACK_PREDICATE; private static final TargetPredicate HEAD_TARGET_PREDICATE = TargetPredicate.createAttackable().setBaseMaxDistance(20.0D).setPredicate(CAN_ATTACK_PREDICATE); static { CAN_ATTACK_PREDICATE = ((entity, world) -> (!entity.getType().isIn(EntityTypeTags.WITHER_FRIENDS) && entity.isMobOrPlayer())); }
/*     */ 
/*     */ 
/*     */   
/*     */   public WitherEntity(EntityType<? extends WitherEntity> entityType, World world) {
/*  79 */     super(entityType, world); this.sideHeadPitches = new float[2]; this.sideHeadYaws = new float[2]; this.lastSideHeadPitches = new float[2]; this.lastSideHeadYaws = new float[2]; this.skullCooldowns = new int[2]; this.chargedSkullCooldowns = new int[2]; this.bossBar = (ServerBossBar)(new ServerBossBar(getDisplayName(), BossBar.Color.PURPLE, BossBar.Style.PROGRESS)).setDarkenSky(true);
/*  80 */     this.moveControl = (MoveControl)new FlightMoveControl((MobEntity)this, 10, false);
/*  81 */     setHealth(getMaxHealth());
/*  82 */     this.experiencePoints = 50;
/*     */   }
/*     */ 
/*     */   
/*     */   protected EntityNavigation createNavigation(World world) {
/*  87 */     BirdNavigation birdNavigation = new BirdNavigation((MobEntity)this, world);
/*  88 */     birdNavigation.setCanOpenDoors(false);
/*  89 */     birdNavigation.setCanSwim(true);
/*  90 */     return (EntityNavigation)birdNavigation;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/*  95 */     this.goalSelector.add(0, new DescendAtHalfHealthGoal(this));
/*  96 */     this.goalSelector.add(2, (Goal)new ProjectileAttackGoal(this, 1.0D, 40, 20.0F));
/*  97 */     this.goalSelector.add(5, (Goal)new FlyGoal((PathAwareEntity)this, 1.0D));
/*  98 */     this.goalSelector.add(6, (Goal)new LookAtEntityGoal((MobEntity)this, PlayerEntity.class, 8.0F));
/*  99 */     this.goalSelector.add(7, (Goal)new LookAroundGoal((MobEntity)this));
/* 100 */     this.targetSelector.add(1, (Goal)new RevengeGoal((PathAwareEntity)this, new Class[0]));
/* 101 */     this.targetSelector.add(2, (Goal)new ActiveTargetGoal((MobEntity)this, LivingEntity.class, 0, false, false, CAN_ATTACK_PREDICATE));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 106 */     super.initDataTracker(builder);
/* 107 */     builder.add(TRACKED_ENTITY_ID_1, Integer.valueOf(0));
/* 108 */     builder.add(TRACKED_ENTITY_ID_2, Integer.valueOf(0));
/* 109 */     builder.add(TRACKED_ENTITY_ID_3, Integer.valueOf(0));
/* 110 */     builder.add(INVUL_TIMER, Integer.valueOf(0));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 115 */     super.writeCustomData(view);
/* 116 */     view.putInt("Invul", getInvulnerableTimer());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 121 */     super.readCustomData(view);
/* 122 */     setInvulTimer(view.getInt("Invul", 0));
/* 123 */     if (hasCustomName()) {
/* 124 */       this.bossBar.setName(getDisplayName());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCustomName(@Nullable Text name) {
/* 130 */     super.setCustomName(name);
/* 131 */     this.bossBar.setName(getDisplayName());
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 136 */     return SoundEvents.ENTITY_WITHER_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 141 */     return SoundEvents.ENTITY_WITHER_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 146 */     return SoundEvents.ENTITY_WITHER_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/* 151 */     Vec3d vec3d = getVelocity().multiply(1.0D, 0.6D, 1.0D);
/* 152 */     if (!(getWorld()).isClient && getTrackedEntityId(0) > 0) {
/* 153 */       Entity entity = getWorld().getEntityById(getTrackedEntityId(0));
/* 154 */       if (entity != null) {
/* 155 */         double d = vec3d.y;
/* 156 */         if (getY() < entity.getY() || (!shouldRenderOverlay() && getY() < entity.getY() + 5.0D)) {
/* 157 */           d = Math.max(0.0D, d);
/* 158 */           d += 0.3D - d * 0.6000000238418579D;
/*     */         } 
/*     */         
/* 161 */         vec3d = new Vec3d(vec3d.x, d, vec3d.z);
/* 162 */         Vec3d vec3d2 = new Vec3d(entity.getX() - getX(), 0.0D, entity.getZ() - getZ());
/* 163 */         if (vec3d2.horizontalLengthSquared() > 9.0D) {
/* 164 */           Vec3d vec3d3 = vec3d2.normalize();
/* 165 */           vec3d = vec3d.add(vec3d3.x * 0.3D - vec3d.x * 0.6D, 0.0D, vec3d3.z * 0.3D - vec3d.z * 0.6D);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 170 */     setVelocity(vec3d);
/* 171 */     if (vec3d.horizontalLengthSquared() > 0.05D) {
/* 172 */       setYaw((float)MathHelper.atan2(vec3d.z, vec3d.x) * 57.295776F - 90.0F);
/*     */     }
/*     */     
/* 175 */     super.tickMovement();
/*     */     int i;
/* 177 */     for (i = 0; i < 2; i++) {
/* 178 */       this.lastSideHeadYaws[i] = this.sideHeadYaws[i];
/* 179 */       this.lastSideHeadPitches[i] = this.sideHeadPitches[i];
/*     */     } 
/*     */     
/* 182 */     for (i = 0; i < 2; i++) {
/* 183 */       int k = getTrackedEntityId(i + 1);
/* 184 */       Entity entity2 = null;
/* 185 */       if (k > 0) {
/* 186 */         entity2 = getWorld().getEntityById(k);
/*     */       }
/*     */       
/* 189 */       if (entity2 != null) {
/* 190 */         double e = getHeadX(i + 1);
/* 191 */         double f = getHeadY(i + 1);
/* 192 */         double g = getHeadZ(i + 1);
/* 193 */         double h = entity2.getX() - e;
/* 194 */         double d1 = entity2.getEyeY() - f;
/* 195 */         double l = entity2.getZ() - g;
/* 196 */         double m = Math.sqrt(h * h + l * l);
/* 197 */         float n = (float)(MathHelper.atan2(l, h) * 57.2957763671875D) - 90.0F;
/* 198 */         float o = (float)-(MathHelper.atan2(d1, m) * 57.2957763671875D);
/* 199 */         this.sideHeadPitches[i] = getNextAngle(this.sideHeadPitches[i], o, 40.0F);
/* 200 */         this.sideHeadYaws[i] = getNextAngle(this.sideHeadYaws[i], n, 10.0F);
/*     */       } else {
/* 202 */         this.sideHeadYaws[i] = getNextAngle(this.sideHeadYaws[i], this.bodyYaw, 10.0F);
/*     */       } 
/*     */     } 
/*     */     
/* 206 */     boolean bl = shouldRenderOverlay();
/*     */     
/* 208 */     for (int j = 0; j < 3; j++) {
/* 209 */       double p = getHeadX(j);
/* 210 */       double q = getHeadY(j);
/* 211 */       double r = getHeadZ(j);
/* 212 */       float s = 0.3F * getScale();
/* 213 */       getWorld().addParticleClient((ParticleEffect)ParticleTypes.SMOKE, p + this.random.nextGaussian() * s, q + this.random.nextGaussian() * s, r + this.random.nextGaussian() * s, 0.0D, 0.0D, 0.0D);
/*     */ 
/*     */ 
/*     */       
/* 217 */       if (bl && (getWorld()).random.nextInt(4) == 0) {
/* 218 */         getWorld().addParticleClient((ParticleEffect)TintedParticleEffect.create(ParticleTypes.ENTITY_EFFECT, 0.7F, 0.7F, 0.5F), p + this.random.nextGaussian() * s, q + this.random.nextGaussian() * s, r + this.random.nextGaussian() * s, 0.0D, 0.0D, 0.0D);
/*     */       }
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
/* 231 */     if (getInvulnerableTimer() > 0) {
/* 232 */       float t = 3.3F * getScale();
/*     */       
/* 234 */       for (int u = 0; u < 3; u++) {
/* 235 */         getWorld().addParticleClient((ParticleEffect)TintedParticleEffect.create(ParticleTypes.ENTITY_EFFECT, 0.7F, 0.7F, 0.9F), getX() + this.random.nextGaussian(), getY() + (this.random.nextFloat() * t), getZ() + this.random.nextGaussian(), 0.0D, 0.0D, 0.0D);
/*     */       }
/*     */     } 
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
/*     */   
/*     */   protected void mobTick(ServerWorld world) {
/* 251 */     if (getInvulnerableTimer() > 0) {
/* 252 */       int j = getInvulnerableTimer() - 1;
/* 253 */       this.bossBar.setPercent(1.0F - j / 220.0F);
/* 254 */       if (j <= 0) {
/* 255 */         world.createExplosion((Entity)this, getX(), getEyeY(), getZ(), 7.0F, false, World.ExplosionSourceType.MOB);
/* 256 */         if (!isSilent()) {
/* 257 */           world.syncGlobalEvent(1023, getBlockPos(), 0);
/*     */         }
/*     */       } 
/*     */       
/* 261 */       setInvulTimer(j);
/* 262 */       if (this.age % 10 == 0)
/* 263 */         heal(10.0F); 
/*     */       return;
/*     */     } 
/* 266 */     super.mobTick(world);
/*     */     
/* 268 */     for (int i = 1; i < 3; i++) {
/* 269 */       if (this.age >= this.skullCooldowns[i - 1]) {
/* 270 */         this.skullCooldowns[i - 1] = this.age + 10 + this.random.nextInt(10);
/* 271 */         this.chargedSkullCooldowns[i - 1] = this.chargedSkullCooldowns[i - 1] + 1; if ((world.getDifficulty() == Difficulty.NORMAL || world.getDifficulty() == Difficulty.HARD) && this.chargedSkullCooldowns[i - 1] > 15) {
/* 272 */           float f = 10.0F;
/* 273 */           float g = 5.0F;
/* 274 */           double d = MathHelper.nextDouble(this.random, getX() - 10.0D, getX() + 10.0D);
/* 275 */           double e = MathHelper.nextDouble(this.random, getY() - 5.0D, getY() + 5.0D);
/* 276 */           double h = MathHelper.nextDouble(this.random, getZ() - 10.0D, getZ() + 10.0D);
/* 277 */           shootSkullAt(i + 1, d, e, h, true);
/* 278 */           this.chargedSkullCooldowns[i - 1] = 0;
/*     */         } 
/*     */         
/* 281 */         int j = getTrackedEntityId(i);
/* 282 */         if (j > 0)
/* 283 */         { LivingEntity livingEntity = (LivingEntity)world.getEntityById(j);
/* 284 */           if (livingEntity == null || !canTarget(livingEntity) || squaredDistanceTo((Entity)livingEntity) > 900.0D || !canSee((Entity)livingEntity))
/*     */           
/*     */           { 
/*     */ 
/*     */             
/* 289 */             setTrackedEntityId(i, 0); }
/*     */           else { shootSkullAt(i + 1, livingEntity); this.skullCooldowns[i - 1] = this.age + 40 + this.random.nextInt(20); this.chargedSkullCooldowns[i - 1] = 0; }
/*     */            }
/* 292 */         else { List<LivingEntity> list = world.getTargets(LivingEntity.class, HEAD_TARGET_PREDICATE, (LivingEntity)this, getBoundingBox().expand(20.0D, 8.0D, 20.0D));
/* 293 */           if (!list.isEmpty()) {
/* 294 */             LivingEntity livingEntity2 = list.get(this.random.nextInt(list.size()));
/* 295 */             setTrackedEntityId(i, livingEntity2.getId());
/*     */           }  }
/*     */       
/*     */       } 
/*     */     } 
/*     */     
/* 301 */     if (getTarget() != null) {
/* 302 */       setTrackedEntityId(0, getTarget().getId());
/*     */     } else {
/* 304 */       setTrackedEntityId(0, 0);
/*     */     } 
/*     */     
/* 307 */     if (this.blockBreakingCooldown > 0) {
/* 308 */       this.blockBreakingCooldown--;
/* 309 */       if (this.blockBreakingCooldown == 0 && world.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING)) {
/* 310 */         boolean bl = false;
/* 311 */         int j = MathHelper.floor(getWidth() / 2.0F + 1.0F);
/* 312 */         int k = MathHelper.floor(getHeight());
/*     */         
/* 314 */         for (BlockPos blockPos : BlockPos.iterate(getBlockX() - j, getBlockY(), getBlockZ() - j, getBlockX() + j, getBlockY() + k, getBlockZ() + j)) {
/*     */ 
/*     */           
/* 317 */           BlockState blockState = world.getBlockState(blockPos);
/* 318 */           if (canDestroy(blockState)) {
/* 319 */             bl = (world.breakBlock(blockPos, true, (Entity)this) || bl);
/*     */           }
/*     */         } 
/*     */         
/* 323 */         if (bl) {
/* 324 */           world.syncWorldEvent(null, 1022, getBlockPos(), 0);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 329 */     if (this.age % 20 == 0) {
/* 330 */       heal(1.0F);
/*     */     }
/*     */     
/* 333 */     this.bossBar.setPercent(getHealth() / getMaxHealth());
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean canDestroy(BlockState block) {
/* 338 */     return (!block.isAir() && !block.isIn(BlockTags.WITHER_IMMUNE));
/*     */   }
/*     */   
/*     */   public void onSummoned() {
/* 342 */     setInvulTimer(220);
/* 343 */     this.bossBar.setPercent(0.0F);
/* 344 */     setHealth(getMaxHealth() / 3.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void slowMovement(BlockState state, Vec3d multiplier) {}
/*     */ 
/*     */   
/*     */   public void onStartedTrackingBy(ServerPlayerEntity player) {
/* 353 */     super.onStartedTrackingBy(player);
/* 354 */     this.bossBar.addPlayer(player);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onStoppedTrackingBy(ServerPlayerEntity player) {
/* 359 */     super.onStoppedTrackingBy(player);
/* 360 */     this.bossBar.removePlayer(player);
/*     */   }
/*     */   
/*     */   private double getHeadX(int headIndex) {
/* 364 */     if (headIndex <= 0) {
/* 365 */       return getX();
/*     */     }
/* 367 */     float f = (this.bodyYaw + (180 * (headIndex - 1))) * 0.017453292F;
/* 368 */     float g = MathHelper.cos(f);
/* 369 */     return getX() + g * 1.3D * getScale();
/*     */   }
/*     */ 
/*     */   
/*     */   private double getHeadY(int headIndex) {
/* 374 */     float f = (headIndex <= 0) ? 3.0F : 2.2F;
/* 375 */     return getY() + (f * getScale());
/*     */   }
/*     */   
/*     */   private double getHeadZ(int headIndex) {
/* 379 */     if (headIndex <= 0) {
/* 380 */       return getZ();
/*     */     }
/* 382 */     float f = (this.bodyYaw + (180 * (headIndex - 1))) * 0.017453292F;
/* 383 */     float g = MathHelper.sin(f);
/* 384 */     return getZ() + g * 1.3D * getScale();
/*     */   }
/*     */ 
/*     */   
/*     */   private float getNextAngle(float lastAngle, float desiredAngle, float maxDifference) {
/* 389 */     float f = MathHelper.wrapDegrees(desiredAngle - lastAngle);
/* 390 */     if (f > maxDifference) {
/* 391 */       f = maxDifference;
/*     */     }
/*     */     
/* 394 */     if (f < -maxDifference) {
/* 395 */       f = -maxDifference;
/*     */     }
/*     */     
/* 398 */     return lastAngle + f;
/*     */   }
/*     */   
/*     */   private void shootSkullAt(int headIndex, LivingEntity target) {
/* 402 */     shootSkullAt(headIndex, target.getX(), target.getY() + target.getStandingEyeHeight() * 0.5D, target.getZ(), (headIndex == 0 && this.random.nextFloat() < 0.001F));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void shootSkullAt(int headIndex, double targetX, double targetY, double targetZ, boolean charged) {
/* 408 */     if (!isSilent()) {
/* 409 */       getWorld().syncWorldEvent(null, 1024, getBlockPos(), 0);
/*     */     }
/*     */     
/* 412 */     double d = getHeadX(headIndex);
/* 413 */     double e = getHeadY(headIndex);
/* 414 */     double f = getHeadZ(headIndex);
/* 415 */     double g = targetX - d;
/* 416 */     double h = targetY - e;
/* 417 */     double i = targetZ - f;
/* 418 */     Vec3d vec3d = new Vec3d(g, h, i);
/* 419 */     WitherSkullEntity witherSkullEntity = new WitherSkullEntity(getWorld(), (LivingEntity)this, vec3d.normalize());
/* 420 */     witherSkullEntity.setOwner((Entity)this);
/* 421 */     if (charged) {
/* 422 */       witherSkullEntity.setCharged(true);
/*     */     }
/*     */     
/* 425 */     witherSkullEntity.setPosition(d, e, f);
/* 426 */     getWorld().spawnEntity((Entity)witherSkullEntity);
/*     */   }
/*     */ 
/*     */   
/*     */   public void shootAt(LivingEntity target, float pullProgress) {
/* 431 */     shootSkullAt(0, target);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 436 */     if (isInvulnerableTo(world, source))
/* 437 */       return false; 
/* 438 */     if (source.isIn(DamageTypeTags.WITHER_IMMUNE_TO) || source.getAttacker() instanceof WitherEntity)
/* 439 */       return false; 
/* 440 */     if (getInvulnerableTimer() > 0 && !source.isIn(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
/* 441 */       return false;
/*     */     }
/* 443 */     if (shouldRenderOverlay()) {
/* 444 */       Entity entity1 = source.getSource();
/* 445 */       if (entity1 instanceof net.minecraft.entity.projectile.PersistentProjectileEntity || entity1 instanceof net.minecraft.entity.projectile.WindChargeEntity) {
/* 446 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 450 */     Entity entity = source.getAttacker();
/* 451 */     if (entity != null && entity.getType().isIn(EntityTypeTags.WITHER_FRIENDS)) {
/* 452 */       return false;
/*     */     }
/* 454 */     if (this.blockBreakingCooldown <= 0) {
/* 455 */       this.blockBreakingCooldown = 20;
/*     */     }
/*     */     
/* 458 */     for (int i = 0; i < this.chargedSkullCooldowns.length; i++) {
/* 459 */       this.chargedSkullCooldowns[i] = this.chargedSkullCooldowns[i] + 3;
/*     */     }
/*     */     
/* 462 */     return super.damage(world, source, amount);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void dropEquipment(ServerWorld world, DamageSource source, boolean causedByPlayer) {
/* 469 */     super.dropEquipment(world, source, causedByPlayer);
/* 470 */     ItemEntity itemEntity = dropItem(world, (ItemConvertible)Items.NETHER_STAR);
/* 471 */     if (itemEntity != null) {
/* 472 */       itemEntity.setCovetedItem();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void checkDespawn() {
/* 478 */     if (getWorld().getDifficulty() == Difficulty.PEACEFUL && isDisallowedInPeaceful()) {
/* 479 */       discard(); return;
/*     */     } 
/* 481 */     this.despawnCounter = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean addStatusEffect(StatusEffectInstance effect, @Nullable Entity source) {
/* 487 */     return false;
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createWitherAttributes() {
/* 491 */     return HostileEntity.createHostileAttributes()
/* 492 */       .add(EntityAttributes.MAX_HEALTH, 300.0D)
/* 493 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.6000000238418579D)
/* 494 */       .add(EntityAttributes.FLYING_SPEED, 0.6000000238418579D)
/* 495 */       .add(EntityAttributes.FOLLOW_RANGE, 40.0D)
/* 496 */       .add(EntityAttributes.ARMOR, 4.0D);
/*     */   }
/*     */   
/*     */   public float[] getSideHeadYaws() {
/* 500 */     return this.sideHeadYaws;
/*     */   }
/*     */   
/*     */   public float[] getSideHeadPitches() {
/* 504 */     return this.sideHeadPitches;
/*     */   }
/*     */   
/*     */   public int getInvulnerableTimer() {
/* 508 */     return ((Integer)this.dataTracker.get(INVUL_TIMER)).intValue();
/*     */   }
/*     */   
/*     */   public void setInvulTimer(int ticks) {
/* 512 */     this.dataTracker.set(INVUL_TIMER, Integer.valueOf(ticks));
/*     */   }
/*     */   
/*     */   public int getTrackedEntityId(int headIndex) {
/* 516 */     return ((Integer)this.dataTracker.get(TRACKED_ENTITY_IDS.get(headIndex))).intValue();
/*     */   }
/*     */   
/*     */   public void setTrackedEntityId(int headIndex, int id) {
/* 520 */     this.dataTracker.set(TRACKED_ENTITY_IDS.get(headIndex), Integer.valueOf(id));
/*     */   }
/*     */   
/*     */   public boolean shouldRenderOverlay() {
/* 524 */     return (getHealth() <= getMaxHealth() / 2.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canStartRiding(Entity entity) {
/* 529 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canUsePortals(boolean allowVehicles) {
/* 534 */     return false;
/*     */   }
/*     */   
/*     */   public boolean canHaveStatusEffect(StatusEffectInstance effect)
/*     */   {
/* 539 */     if (effect.equals(StatusEffects.WITHER)) return false;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 549 */     return super.canHaveStatusEffect(effect); } private class DescendAtHalfHealthGoal extends Goal { public DescendAtHalfHealthGoal(WitherEntity witherEntity) { setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.JUMP, Goal.Control.LOOK)); } public boolean canStart() { return (this.field_7096.getInvulnerableTimer() > 0); }
/*     */      }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\boss\WitherEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */