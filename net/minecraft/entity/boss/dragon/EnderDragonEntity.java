/*     */ package net.minecraft.entity.boss.dragon;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.util.List;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.enchantment.EnchantmentHelper;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.ExperienceOrbEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.MovementType;
/*     */ import net.minecraft.entity.ai.TargetPredicate;
/*     */ import net.minecraft.entity.ai.pathing.Path;
/*     */ import net.minecraft.entity.ai.pathing.PathMinHeap;
/*     */ import net.minecraft.entity.ai.pathing.PathNode;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.boss.dragon.phase.Phase;
/*     */ import net.minecraft.entity.boss.dragon.phase.PhaseManager;
/*     */ import net.minecraft.entity.boss.dragon.phase.PhaseType;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.decoration.EndCrystalEntity;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.mob.Monster;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.DamageTypeTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.gen.feature.EndPortalFeature;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EnderDragonEntity
/*     */   extends MobEntity
/*     */   implements Monster
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   public static final TrackedData<Integer> PHASE_TYPE = DataTracker.registerData(EnderDragonEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   private static final TargetPredicate CLOSE_PLAYER_PREDICATE = TargetPredicate.createAttackable().setBaseMaxDistance(64.0D);
/*     */   private static final int MAX_HEALTH = 200;
/*     */   private static final int field_30429 = 400;
/*     */   private static final float TAKEOFF_THRESHOLD = 0.25F;
/*     */   private static final String DRAGON_DEATH_TIME_KEY = "DragonDeathTime";
/*     */   private static final String DRAGON_PHASE_KEY = "DragonPhase";
/*     */   private static final int DEFAULT_TICKS_SINCE_DEATH = 0;
/*     */   public final EnderDragonFrameTracker frameTracker;
/*     */   private final EnderDragonPart[] parts;
/*     */   public final EnderDragonPart head;
/*     */   private final EnderDragonPart neck;
/*     */   private final EnderDragonPart body;
/*     */   private final EnderDragonPart tail1;
/*     */   private final EnderDragonPart tail2;
/*     */   private final EnderDragonPart tail3;
/*     */   private final EnderDragonPart rightWing;
/*     */   private final EnderDragonPart leftWing;
/*     */   public float lastWingPosition;
/*     */   public float wingPosition;
/*     */   public boolean slowedDownByBlock;
/*     */   public int ticksSinceDeath;
/*     */   public float yawAcceleration;
/*     */   @Nullable
/*     */   public EndCrystalEntity connectedCrystal;
/*     */   @Nullable
/*     */   private EnderDragonFight fight;
/*     */   private BlockPos fightOrigin;
/*     */   private final PhaseManager phaseManager;
/*     */   private int ticksUntilNextGrowl;
/*     */   private float damageDuringSitting;
/*     */   private final PathNode[] pathNodes;
/*     */   private final int[] pathNodeConnections;
/*     */   private final PathMinHeap pathHeap;
/*     */   
/*     */   public EnderDragonEntity(EntityType<? extends EnderDragonEntity> entityType, World world) {
/* 103 */     super(EntityType.ENDER_DRAGON, world); this.frameTracker = new EnderDragonFrameTracker(); this.ticksSinceDeath = 0; this.fightOrigin = BlockPos.ORIGIN; this.ticksUntilNextGrowl = 100; this.pathNodes = new PathNode[24]; this.pathNodeConnections = new int[24]; this.pathHeap = new PathMinHeap();
/* 104 */     this.head = new EnderDragonPart(this, "head", 1.0F, 1.0F);
/* 105 */     this.neck = new EnderDragonPart(this, "neck", 3.0F, 3.0F);
/* 106 */     this.body = new EnderDragonPart(this, "body", 5.0F, 3.0F);
/* 107 */     this.tail1 = new EnderDragonPart(this, "tail", 2.0F, 2.0F);
/* 108 */     this.tail2 = new EnderDragonPart(this, "tail", 2.0F, 2.0F);
/* 109 */     this.tail3 = new EnderDragonPart(this, "tail", 2.0F, 2.0F);
/* 110 */     this.rightWing = new EnderDragonPart(this, "wing", 4.0F, 2.0F);
/* 111 */     this.leftWing = new EnderDragonPart(this, "wing", 4.0F, 2.0F);
/* 112 */     this.parts = new EnderDragonPart[] { this.head, this.neck, this.body, this.tail1, this.tail2, this.tail3, this.rightWing, this.leftWing };
/* 113 */     setHealth(getMaxHealth());
/* 114 */     this.noClip = true;
/* 115 */     this.phaseManager = new PhaseManager(this);
/*     */   }
/*     */   
/*     */   public void setFight(EnderDragonFight fight) {
/* 119 */     this.fight = fight;
/*     */   }
/*     */   
/*     */   public void setFightOrigin(BlockPos fightOrigin) {
/* 123 */     this.fightOrigin = fightOrigin;
/*     */   }
/*     */   
/*     */   public BlockPos getFightOrigin() {
/* 127 */     return this.fightOrigin;
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createEnderDragonAttributes() {
/* 131 */     return MobEntity.createMobAttributes().add(EntityAttributes.MAX_HEALTH, 200.0D).add(EntityAttributes.CAMERA_DISTANCE, 16.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isFlappingWings() {
/* 136 */     float f = MathHelper.cos(this.wingPosition * 6.2831855F);
/* 137 */     float g = MathHelper.cos(this.lastWingPosition * 6.2831855F);
/* 138 */     return (g <= -0.3F && f >= -0.3F);
/*     */   }
/*     */ 
/*     */   
/*     */   public void addFlapEffects() {
/* 143 */     if ((getWorld()).isClient && !isSilent()) {
/* 144 */       getWorld().playSoundClient(getX(), getY(), getZ(), SoundEvents.ENTITY_ENDER_DRAGON_FLAP, getSoundCategory(), 5.0F, 0.8F + this.random.nextFloat() * 0.3F, false);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 153 */     super.initDataTracker(builder);
/* 154 */     builder.add(PHASE_TYPE, Integer.valueOf(PhaseType.HOVER.getTypeId()));
/*     */   }
/*     */   
/*     */   public void tickMovement() {
/*     */     ServerWorld serverWorld2;
/* 159 */     addAirTravelEffects();
/* 160 */     if ((getWorld()).isClient) {
/* 161 */       setHealth(getHealth());
/* 162 */       if (!isSilent() && !this.phaseManager.getCurrent().isSittingOrHovering() && --this.ticksUntilNextGrowl < 0) {
/* 163 */         getWorld().playSoundClient(getX(), getY(), getZ(), SoundEvents.ENTITY_ENDER_DRAGON_GROWL, getSoundCategory(), 2.5F, 0.8F + this.random.nextFloat() * 0.3F, false);
/*     */ 
/*     */ 
/*     */         
/* 167 */         this.ticksUntilNextGrowl = 200 + this.random.nextInt(200);
/*     */       } 
/*     */     } 
/*     */     
/* 171 */     if (this.fight == null) { World world1 = getWorld(); if (world1 instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world1;
/* 172 */         EnderDragonFight enderDragonFight = serverWorld.getEnderDragonFight();
/* 173 */         if (enderDragonFight != null && getUuid().equals(enderDragonFight.getDragonUuid())) {
/* 174 */           this.fight = enderDragonFight;
/*     */         } }
/*     */        }
/*     */     
/* 178 */     this.lastWingPosition = this.wingPosition;
/* 179 */     if (isDead()) {
/* 180 */       float f = (this.random.nextFloat() - 0.5F) * 8.0F;
/* 181 */       float f1 = (this.random.nextFloat() - 0.5F) * 4.0F;
/* 182 */       float h = (this.random.nextFloat() - 0.5F) * 8.0F;
/* 183 */       getWorld().addParticleClient((ParticleEffect)ParticleTypes.EXPLOSION, getX() + f, getY() + 2.0D + f1, getZ() + h, 0.0D, 0.0D, 0.0D); return;
/*     */     } 
/* 185 */     tickWithEndCrystals();
/* 186 */     Vec3d vec3d = getVelocity();
/* 187 */     float g = 0.2F / ((float)vec3d.horizontalLength() * 10.0F + 1.0F);
/* 188 */     g *= (float)Math.pow(2.0D, vec3d.y);
/* 189 */     if (this.phaseManager.getCurrent().isSittingOrHovering()) {
/* 190 */       this.wingPosition += 0.1F;
/* 191 */     } else if (this.slowedDownByBlock) {
/* 192 */       this.wingPosition += g * 0.5F;
/*     */     } else {
/* 194 */       this.wingPosition += g;
/*     */     } 
/*     */     
/* 197 */     setYaw(MathHelper.wrapDegrees(getYaw()));
/* 198 */     if (isAiDisabled()) {
/* 199 */       this.wingPosition = 0.5F; return;
/*     */     } 
/* 201 */     this.frameTracker.tick(getY(), getYaw());
/* 202 */     World world = getWorld(); if (world instanceof ServerWorld) { serverWorld2 = (ServerWorld)world;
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
/*     */        }
/*     */     
/*     */     else
/*     */     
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
/*     */ 
/*     */ 
/*     */       
/* 251 */       this.interpolator.tick();
/* 252 */       this.phaseManager.getCurrent().clientTick();
/*     */ 
/*     */       
/* 255 */       if (!getWorld().isClient())
/* 256 */         tickBlockCollision();  }  Phase phase = this.phaseManager.getCurrent(); phase.serverTick(serverWorld2); if (this.phaseManager.getCurrent() != phase) { phase = this.phaseManager.getCurrent(); phase.serverTick(serverWorld2); }  Vec3d vec3d2 = phase.getPathTarget(); if (vec3d2 != null) { double d = vec3d2.x - getX(); double e = vec3d2.y - getY(); double i = vec3d2.z - getZ(); double j = d * d + e * e + i * i; float k = phase.getMaxYAcceleration(); double l = Math.sqrt(d * d + i * i); if (l > 0.0D) e = MathHelper.clamp(e / l, -k, k);  setVelocity(getVelocity().add(0.0D, e * 0.01D, 0.0D)); setYaw(MathHelper.wrapDegrees(getYaw())); Vec3d vec3d3 = vec3d2.subtract(getX(), getY(), getZ()).normalize(); Vec3d vec3d4 = (new Vec3d(MathHelper.sin(getYaw() * 0.017453292F), (getVelocity()).y, -MathHelper.cos(getYaw() * 0.017453292F))).normalize(); float m = Math.max(((float)vec3d4.dotProduct(vec3d3) + 0.5F) / 1.5F, 0.0F); if (Math.abs(d) > 9.999999747378752E-6D || Math.abs(i) > 9.999999747378752E-6D) { float f = MathHelper.clamp(MathHelper.wrapDegrees(180.0F - (float)MathHelper.atan2(d, i) * 57.295776F - getYaw()), -50.0F, 50.0F); this.yawAcceleration *= 0.8F; this.yawAcceleration += f * phase.getYawAcceleration(); setYaw(getYaw() + this.yawAcceleration * 0.1F); }  float n = (float)(2.0D / (j + 1.0D)); float o = 0.06F; updateVelocity(0.06F * (m * n + 1.0F - n), new Vec3d(0.0D, 0.0D, -1.0D)); if (this.slowedDownByBlock) { move(MovementType.SELF, getVelocity().multiply(0.800000011920929D)); } else { move(MovementType.SELF, getVelocity()); }  Vec3d vec3d5 = getVelocity().normalize(); double p = 0.8D + 0.15D * (vec3d5.dotProduct(vec3d4) + 1.0D) / 2.0D; setVelocity(getVelocity().multiply(p, 0.9100000262260437D, p)); }  if (!getWorld().isClient()) tickBlockCollision();
/*     */   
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
/*     */   private void movePart(EnderDragonPart enderDragonPart, double dx, double dy, double dz) {
/* 348 */     enderDragonPart.setPosition(getX() + dx, getY() + dy, getZ() + dz);
/*     */   }
/*     */   
/*     */   private float getHeadVerticalMovement() {
/* 352 */     if (this.phaseManager.getCurrent().isSittingOrHovering()) {
/* 353 */       return -1.0F;
/*     */     }
/* 355 */     EnderDragonFrameTracker.Frame frame = this.frameTracker.getFrame(5);
/* 356 */     EnderDragonFrameTracker.Frame frame2 = this.frameTracker.getFrame(0);
/* 357 */     return (float)(frame.y() - frame2.y());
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
/*     */   private void tickWithEndCrystals() {
/* 369 */     if (this.connectedCrystal != null) {
/* 370 */       if (this.connectedCrystal.isRemoved()) {
/* 371 */         this.connectedCrystal = null;
/* 372 */       } else if (this.age % 10 == 0 && getHealth() < getMaxHealth()) {
/* 373 */         setHealth(getHealth() + 1.0F);
/*     */       } 
/*     */     }
/*     */     
/* 377 */     if (this.random.nextInt(10) == 0) {
/* 378 */       List<EndCrystalEntity> list = getWorld().getNonSpectatingEntities(EndCrystalEntity.class, getBoundingBox().expand(32.0D));
/* 379 */       EndCrystalEntity endCrystalEntity = null;
/* 380 */       double d = Double.MAX_VALUE;
/*     */       
/* 382 */       for (EndCrystalEntity endCrystalEntity2 : list) {
/* 383 */         double e = endCrystalEntity2.squaredDistanceTo((Entity)this);
/* 384 */         if (e < d) {
/* 385 */           d = e;
/* 386 */           endCrystalEntity = endCrystalEntity2;
/*     */         } 
/*     */       } 
/*     */       
/* 390 */       this.connectedCrystal = endCrystalEntity;
/*     */     } 
/*     */   }
/*     */   
/*     */   private void launchLivingEntities(ServerWorld world, List<Entity> entities) {
/* 395 */     double d = ((this.body.getBoundingBox()).minX + (this.body.getBoundingBox()).maxX) / 2.0D;
/* 396 */     double e = ((this.body.getBoundingBox()).minZ + (this.body.getBoundingBox()).maxZ) / 2.0D;
/*     */     
/* 398 */     for (Entity entity : entities) {
/* 399 */       if (entity instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity;
/* 400 */         double f = entity.getX() - d;
/* 401 */         double g = entity.getZ() - e;
/* 402 */         double h = Math.max(f * f + g * g, 0.1D);
/* 403 */         entity.addVelocity(f / h * 4.0D, 0.20000000298023224D, g / h * 4.0D);
/* 404 */         if (!this.phaseManager.getCurrent().isSittingOrHovering() && livingEntity.getLastAttackedTime() < entity.age - 2) {
/* 405 */           DamageSource damageSource = getDamageSources().mobAttack((LivingEntity)this);
/* 406 */           entity.damage(world, damageSource, 5.0F);
/* 407 */           EnchantmentHelper.onTargetDamaged(world, entity, damageSource);
/*     */         }  }
/*     */     
/*     */     } 
/*     */   }
/*     */   
/*     */   private void damageLivingEntities(ServerWorld world, List<Entity> entities) {
/* 414 */     for (Entity entity : entities) {
/* 415 */       if (entity instanceof LivingEntity) {
/* 416 */         DamageSource damageSource = getDamageSources().mobAttack((LivingEntity)this);
/* 417 */         entity.damage(world, damageSource, 10.0F);
/* 418 */         EnchantmentHelper.onTargetDamaged(world, entity, damageSource);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private float wrapYawChange(double yawDegrees) {
/* 424 */     return (float)MathHelper.wrapDegrees(yawDegrees);
/*     */   }
/*     */   
/*     */   private boolean destroyBlocks(ServerWorld world, Box box) {
/* 428 */     int i = MathHelper.floor(box.minX);
/* 429 */     int j = MathHelper.floor(box.minY);
/* 430 */     int k = MathHelper.floor(box.minZ);
/* 431 */     int l = MathHelper.floor(box.maxX);
/* 432 */     int m = MathHelper.floor(box.maxY);
/* 433 */     int n = MathHelper.floor(box.maxZ);
/* 434 */     boolean bl = false;
/* 435 */     boolean bl2 = false;
/*     */     
/* 437 */     for (int o = i; o <= l; o++) {
/* 438 */       for (int p = j; p <= m; p++) {
/* 439 */         for (int q = k; q <= n; q++) {
/* 440 */           BlockPos blockPos = new BlockPos(o, p, q);
/* 441 */           BlockState blockState = world.getBlockState(blockPos);
/* 442 */           if (!blockState.isAir() && !blockState.isIn(BlockTags.DRAGON_TRANSPARENT))
/* 443 */             if (!world.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING) || blockState.isIn(BlockTags.DRAGON_IMMUNE)) {
/*     */ 
/*     */               
/* 446 */               bl = true;
/*     */             } else {
/*     */               bl2 = (world.removeBlock(blockPos, false) || bl2);
/*     */             }  
/*     */         } 
/*     */       } 
/*     */     } 
/* 453 */     if (bl2) {
/* 454 */       BlockPos blockPos2 = new BlockPos(i + this.random.nextInt(l - i + 1), j + this.random.nextInt(m - j + 1), k + this.random.nextInt(n - k + 1));
/* 455 */       world.syncWorldEvent(2008, blockPos2, 0);
/*     */     } 
/*     */     
/* 458 */     return bl;
/*     */   }
/*     */   
/*     */   public boolean damagePart(ServerWorld world, EnderDragonPart part, DamageSource source, float amount) {
/* 462 */     if (this.phaseManager.getCurrent().getType() == PhaseType.DYING) {
/* 463 */       return false;
/*     */     }
/* 465 */     amount = this.phaseManager.getCurrent().modifyDamageTaken(source, amount);
/* 466 */     if (part != this.head) {
/* 467 */       amount = amount / 4.0F + Math.min(amount, 1.0F);
/*     */     }
/*     */     
/* 470 */     if (amount < 0.01F) {
/* 471 */       return false;
/*     */     }
/* 473 */     if (source.getAttacker() instanceof PlayerEntity || source.isIn(DamageTypeTags.ALWAYS_HURTS_ENDER_DRAGONS)) {
/* 474 */       float f = getHealth();
/* 475 */       parentDamage(world, source, amount);
/* 476 */       if (isDead() && !this.phaseManager.getCurrent().isSittingOrHovering()) {
/* 477 */         setHealth(1.0F);
/* 478 */         this.phaseManager.setPhase(PhaseType.DYING);
/*     */       } 
/*     */       
/* 481 */       if (this.phaseManager.getCurrent().isSittingOrHovering()) {
/* 482 */         this.damageDuringSitting = this.damageDuringSitting + f - getHealth();
/* 483 */         if (this.damageDuringSitting > 0.25F * getMaxHealth()) {
/* 484 */           this.damageDuringSitting = 0.0F;
/* 485 */           this.phaseManager.setPhase(PhaseType.TAKEOFF);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 490 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 497 */     return damagePart(world, this.body, source, amount);
/*     */   }
/*     */   
/*     */   protected void parentDamage(ServerWorld world, DamageSource source, float amount) {
/* 501 */     super.damage(world, source, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public void kill(ServerWorld world) {
/* 506 */     remove(Entity.RemovalReason.KILLED);
/* 507 */     emitGameEvent((RegistryEntry)GameEvent.ENTITY_DIE);
/* 508 */     if (this.fight != null) {
/* 509 */       this.fight.updateFight(this);
/* 510 */       this.fight.dragonKilled(this);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void updatePostDeath() {
/* 516 */     if (this.fight != null) {
/* 517 */       this.fight.updateFight(this);
/*     */     }
/*     */     
/* 520 */     this.ticksSinceDeath++;
/* 521 */     if (this.ticksSinceDeath >= 180 && this.ticksSinceDeath <= 200) {
/* 522 */       float f = (this.random.nextFloat() - 0.5F) * 8.0F;
/* 523 */       float g = (this.random.nextFloat() - 0.5F) * 4.0F;
/* 524 */       float h = (this.random.nextFloat() - 0.5F) * 8.0F;
/* 525 */       getWorld().addParticleClient((ParticleEffect)ParticleTypes.EXPLOSION_EMITTER, getX() + f, getY() + 2.0D + g, getZ() + h, 0.0D, 0.0D, 0.0D);
/*     */     } 
/*     */     
/* 528 */     int i = 500;
/* 529 */     if (this.fight != null && !this.fight.hasPreviouslyKilled()) {
/* 530 */       i = 12000;
/*     */     }
/*     */     
/* 533 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 534 */       if (this.ticksSinceDeath > 150 && this.ticksSinceDeath % 5 == 0 && serverWorld.getGameRules().getBoolean(GameRules.DO_MOB_LOOT)) {
/* 535 */         ExperienceOrbEntity.spawn(serverWorld, getPos(), MathHelper.floor(i * 0.08F));
/*     */       }
/*     */       
/* 538 */       if (this.ticksSinceDeath == 1 && !isSilent()) {
/* 539 */         serverWorld.syncGlobalEvent(1028, getBlockPos(), 0);
/*     */       } }
/*     */ 
/*     */     
/* 543 */     Vec3d vec3d = new Vec3d(0.0D, 0.10000000149011612D, 0.0D);
/* 544 */     move(MovementType.SELF, vec3d);
/*     */     
/* 546 */     for (EnderDragonPart enderDragonPart : this.parts) {
/* 547 */       enderDragonPart.resetPosition();
/* 548 */       enderDragonPart.setPosition(enderDragonPart.getPos().add(vec3d));
/*     */     } 
/*     */     
/* 551 */     if (this.ticksSinceDeath == 200) { World world1 = getWorld(); if (world1 instanceof ServerWorld) { ServerWorld serverWorld2 = (ServerWorld)world1;
/* 552 */         if (serverWorld2.getGameRules().getBoolean(GameRules.DO_MOB_LOOT)) {
/* 553 */           ExperienceOrbEntity.spawn(serverWorld2, getPos(), MathHelper.floor(i * 0.2F));
/*     */         }
/*     */         
/* 556 */         if (this.fight != null) {
/* 557 */           this.fight.dragonKilled(this);
/*     */         }
/*     */         
/* 560 */         remove(Entity.RemovalReason.KILLED);
/* 561 */         emitGameEvent((RegistryEntry)GameEvent.ENTITY_DIE); }
/*     */        }
/*     */   
/*     */   }
/*     */   public int getNearestPathNodeIndex() {
/* 566 */     if (this.pathNodes[0] == null) {
/* 567 */       for (int i = 0; i < 24; i++) {
/* 568 */         int l, m, j = 5;
/*     */ 
/*     */ 
/*     */         
/* 572 */         int k = i; if (i < 12) { l = MathHelper.floor(60.0F * MathHelper.cos(2.0F * (-3.1415927F + 0.2617994F * k)));
/* 573 */           m = MathHelper.floor(60.0F * MathHelper.sin(2.0F * (-3.1415927F + 0.2617994F * k))); }
/* 574 */         else if (i < 20)
/* 575 */         { k -= 12;
/* 576 */           l = MathHelper.floor(40.0F * MathHelper.cos(2.0F * (-3.1415927F + 0.3926991F * k)));
/* 577 */           m = MathHelper.floor(40.0F * MathHelper.sin(2.0F * (-3.1415927F + 0.3926991F * k)));
/* 578 */           j += 10; }
/*     */         else
/* 580 */         { k -= 20;
/* 581 */           l = MathHelper.floor(20.0F * MathHelper.cos(2.0F * (-3.1415927F + 0.7853982F * k)));
/* 582 */           m = MathHelper.floor(20.0F * MathHelper.sin(2.0F * (-3.1415927F + 0.7853982F * k))); }
/*     */ 
/*     */         
/* 585 */         int n = Math.max(73, getWorld().getTopPosition(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, new BlockPos(l, 0, m)).getY() + j);
/* 586 */         this.pathNodes[i] = new PathNode(l, n, m);
/*     */       } 
/*     */       
/* 589 */       this.pathNodeConnections[0] = 6146;
/* 590 */       this.pathNodeConnections[1] = 8197;
/* 591 */       this.pathNodeConnections[2] = 8202;
/* 592 */       this.pathNodeConnections[3] = 16404;
/* 593 */       this.pathNodeConnections[4] = 32808;
/* 594 */       this.pathNodeConnections[5] = 32848;
/* 595 */       this.pathNodeConnections[6] = 65696;
/* 596 */       this.pathNodeConnections[7] = 131392;
/* 597 */       this.pathNodeConnections[8] = 131712;
/* 598 */       this.pathNodeConnections[9] = 263424;
/* 599 */       this.pathNodeConnections[10] = 526848;
/* 600 */       this.pathNodeConnections[11] = 525313;
/* 601 */       this.pathNodeConnections[12] = 1581057;
/* 602 */       this.pathNodeConnections[13] = 3166214;
/* 603 */       this.pathNodeConnections[14] = 2138120;
/* 604 */       this.pathNodeConnections[15] = 6373424;
/* 605 */       this.pathNodeConnections[16] = 4358208;
/* 606 */       this.pathNodeConnections[17] = 12910976;
/* 607 */       this.pathNodeConnections[18] = 9044480;
/* 608 */       this.pathNodeConnections[19] = 9706496;
/* 609 */       this.pathNodeConnections[20] = 15216640;
/* 610 */       this.pathNodeConnections[21] = 13688832;
/* 611 */       this.pathNodeConnections[22] = 11763712;
/* 612 */       this.pathNodeConnections[23] = 8257536;
/*     */     } 
/*     */     
/* 615 */     return getNearestPathNodeIndex(getX(), getY(), getZ());
/*     */   }
/*     */   
/*     */   public int getNearestPathNodeIndex(double x, double y, double z) {
/* 619 */     float f = 10000.0F;
/* 620 */     int i = 0;
/* 621 */     PathNode pathNode = new PathNode(MathHelper.floor(x), MathHelper.floor(y), MathHelper.floor(z));
/* 622 */     int j = 0;
/* 623 */     if (this.fight == null || this.fight.getAliveEndCrystals() == 0) {
/* 624 */       j = 12;
/*     */     }
/*     */     
/* 627 */     for (int k = j; k < 24; k++) {
/* 628 */       if (this.pathNodes[k] != null) {
/* 629 */         float g = this.pathNodes[k].getSquaredDistance(pathNode);
/* 630 */         if (g < f) {
/* 631 */           f = g;
/* 632 */           i = k;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 637 */     return i;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Path findPath(int from, int to, @Nullable PathNode pathNode) {
/* 642 */     for (int i = 0; i < 24; i++) {
/* 643 */       PathNode pathNode1 = this.pathNodes[i];
/* 644 */       pathNode1.visited = false;
/* 645 */       pathNode1.heapWeight = 0.0F;
/* 646 */       pathNode1.penalizedPathLength = 0.0F;
/* 647 */       pathNode1.distanceToNearestTarget = 0.0F;
/* 648 */       pathNode1.previous = null;
/* 649 */       pathNode1.heapIndex = -1;
/*     */     } 
/*     */     
/* 652 */     PathNode pathNode3 = this.pathNodes[from];
/* 653 */     PathNode pathNode2 = this.pathNodes[to];
/* 654 */     pathNode3.penalizedPathLength = 0.0F;
/* 655 */     pathNode3.distanceToNearestTarget = pathNode3.getDistance(pathNode2);
/* 656 */     pathNode3.heapWeight = pathNode3.distanceToNearestTarget;
/* 657 */     this.pathHeap.clear();
/* 658 */     this.pathHeap.push(pathNode3);
/* 659 */     PathNode pathNode4 = pathNode3;
/* 660 */     int j = 0;
/* 661 */     if (this.fight == null || this.fight.getAliveEndCrystals() == 0) {
/* 662 */       j = 12;
/*     */     }
/*     */     
/* 665 */     while (!this.pathHeap.isEmpty()) {
/* 666 */       PathNode pathNode5 = this.pathHeap.pop();
/* 667 */       if (pathNode5.equals(pathNode2)) {
/* 668 */         if (pathNode != null) {
/* 669 */           pathNode.previous = pathNode2;
/* 670 */           pathNode2 = pathNode;
/*     */         } 
/*     */         
/* 673 */         return getPathOfAllPredecessors(pathNode3, pathNode2);
/*     */       } 
/*     */       
/* 676 */       if (pathNode5.getDistance(pathNode2) < pathNode4.getDistance(pathNode2)) {
/* 677 */         pathNode4 = pathNode5;
/*     */       }
/*     */       
/* 680 */       pathNode5.visited = true;
/* 681 */       int k = 0;
/*     */       int l;
/* 683 */       for (l = 0; l < 24; l++) {
/* 684 */         if (this.pathNodes[l] == pathNode5) {
/* 685 */           k = l;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/* 690 */       for (l = j; l < 24; l++) {
/* 691 */         if ((this.pathNodeConnections[k] & 1 << l) > 0) {
/* 692 */           PathNode pathNode6 = this.pathNodes[l];
/* 693 */           if (!pathNode6.visited) {
/* 694 */             float f = pathNode5.penalizedPathLength + pathNode5.getDistance(pathNode6);
/* 695 */             if (!pathNode6.isInHeap() || f < pathNode6.penalizedPathLength) {
/* 696 */               pathNode6.previous = pathNode5;
/* 697 */               pathNode6.penalizedPathLength = f;
/* 698 */               pathNode6.distanceToNearestTarget = pathNode6.getDistance(pathNode2);
/* 699 */               if (pathNode6.isInHeap()) {
/* 700 */                 this.pathHeap.setNodeWeight(pathNode6, pathNode6.penalizedPathLength + pathNode6.distanceToNearestTarget);
/*     */               } else {
/* 702 */                 pathNode6.heapWeight = pathNode6.penalizedPathLength + pathNode6.distanceToNearestTarget;
/* 703 */                 this.pathHeap.push(pathNode6);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 711 */     if (pathNode4 == pathNode3) {
/* 712 */       return null;
/*     */     }
/* 714 */     LOGGER.debug("Failed to find path from {} to {}", Integer.valueOf(from), Integer.valueOf(to));
/* 715 */     if (pathNode != null) {
/* 716 */       pathNode.previous = pathNode4;
/* 717 */       pathNode4 = pathNode;
/*     */     } 
/*     */     
/* 720 */     return getPathOfAllPredecessors(pathNode3, pathNode4);
/*     */   }
/*     */ 
/*     */   
/*     */   private Path getPathOfAllPredecessors(PathNode unused, PathNode node) {
/* 725 */     List<PathNode> list = Lists.newArrayList();
/* 726 */     PathNode pathNode = node;
/* 727 */     list.add(0, pathNode);
/*     */     
/* 729 */     while (pathNode.previous != null) {
/* 730 */       pathNode = pathNode.previous;
/* 731 */       list.add(0, pathNode);
/*     */     } 
/*     */     
/* 734 */     return new Path(list, new BlockPos(node.x, node.y, node.z), true);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 739 */     super.writeCustomData(view);
/* 740 */     view.putInt("DragonPhase", this.phaseManager.getCurrent().getType().getTypeId());
/* 741 */     view.putInt("DragonDeathTime", this.ticksSinceDeath);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 746 */     super.readCustomData(view);
/* 747 */     view.getOptionalInt("DragonPhase").ifPresent(phase -> this.phaseManager.setPhase(PhaseType.getFromId(phase.intValue())));
/* 748 */     this.ticksSinceDeath = view.getInt("DragonDeathTime", 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public void checkDespawn() {}
/*     */ 
/*     */   
/*     */   public EnderDragonPart[] getBodyParts() {
/* 756 */     return this.parts;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canHit() {
/* 761 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundCategory getSoundCategory() {
/* 766 */     return SoundCategory.HOSTILE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 771 */     return SoundEvents.ENTITY_ENDER_DRAGON_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 776 */     return SoundEvents.ENTITY_ENDER_DRAGON_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected float getSoundVolume() {
/* 781 */     return 5.0F;
/*     */   }
/*     */   public Vec3d getRotationVectorFromPhase(float tickProgress) {
/*     */     Vec3d vec3d;
/* 785 */     Phase phase = this.phaseManager.getCurrent();
/* 786 */     PhaseType<? extends Phase> phaseType = phase.getType();
/*     */     
/* 788 */     if (phaseType == PhaseType.LANDING || phaseType == PhaseType.TAKEOFF) {
/* 789 */       BlockPos blockPos = getWorld().getTopPosition(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, EndPortalFeature.offsetOrigin(this.fightOrigin));
/* 790 */       float f = Math.max((float)Math.sqrt(blockPos.getSquaredDistance((Position)getPos())) / 4.0F, 1.0F);
/* 791 */       float g = 6.0F / f;
/* 792 */       float h = getPitch();
/* 793 */       float i = 1.5F;
/* 794 */       setPitch(-g * 1.5F * 5.0F);
/* 795 */       vec3d = getRotationVec(tickProgress);
/* 796 */       setPitch(h);
/* 797 */     } else if (phase.isSittingOrHovering()) {
/* 798 */       float j = getPitch();
/* 799 */       float f = 1.5F;
/* 800 */       setPitch(-45.0F);
/* 801 */       vec3d = getRotationVec(tickProgress);
/* 802 */       setPitch(j);
/*     */     } else {
/* 804 */       vec3d = getRotationVec(tickProgress);
/*     */     } 
/*     */     
/* 807 */     return vec3d;
/*     */   }
/*     */   
/*     */   public void crystalDestroyed(ServerWorld world, EndCrystalEntity crystal, BlockPos pos, DamageSource source) {
/*     */     PlayerEntity playerEntity2;
/* 812 */     Entity entity = source.getAttacker(); if (entity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)entity;
/* 813 */       playerEntity2 = playerEntity; }
/*     */     else
/* 815 */     { playerEntity2 = world.getClosestPlayer(CLOSE_PLAYER_PREDICATE, pos.getX(), pos.getY(), pos.getZ()); }
/*     */ 
/*     */     
/* 818 */     if (crystal == this.connectedCrystal) {
/* 819 */       damagePart(world, this.head, getDamageSources().explosion((Entity)crystal, (Entity)playerEntity2), 10.0F);
/*     */     }
/*     */     
/* 822 */     this.phaseManager.getCurrent().crystalDestroyed(crystal, pos, source, playerEntity2);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/* 827 */     if (PHASE_TYPE.equals(data) && (getWorld()).isClient) {
/* 828 */       this.phaseManager.setPhase(PhaseType.getFromId(((Integer)getDataTracker().get(PHASE_TYPE)).intValue()));
/*     */     }
/*     */     
/* 831 */     super.onTrackedDataSet(data);
/*     */   }
/*     */   
/*     */   public PhaseManager getPhaseManager() {
/* 835 */     return this.phaseManager;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public EnderDragonFight getFight() {
/* 840 */     return this.fight;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean addStatusEffect(StatusEffectInstance effect, @Nullable Entity source) {
/* 845 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canStartRiding(Entity entity) {
/* 850 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canUsePortals(boolean allowVehicles) {
/* 855 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onSpawnPacket(EntitySpawnS2CPacket packet) {
/* 860 */     super.onSpawnPacket(packet);
/* 861 */     EnderDragonPart[] enderDragonParts = getBodyParts();
/*     */     
/* 863 */     for (int i = 0; i < enderDragonParts.length; i++) {
/* 864 */       enderDragonParts[i].setId(i + packet.getEntityId() + 1);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canTarget(LivingEntity target) {
/* 870 */     return target.canTakeDamage();
/*     */   }
/*     */ 
/*     */   
/*     */   protected float clampScale(float scale) {
/* 875 */     return 1.0F;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\boss\dragon\EnderDragonEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */