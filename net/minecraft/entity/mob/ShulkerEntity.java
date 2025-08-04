/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.MovementType;
/*     */ import net.minecraft.entity.PositionInterpolator;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.control.BodyControl;
/*     */ import net.minecraft.entity.ai.control.LookControl;
/*     */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.LookAroundGoal;
/*     */ import net.minecraft.entity.ai.goal.LookAtEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.RevengeGoal;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributeModifier;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.passive.GolemEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.projectile.ShulkerBulletEntity;
/*     */ import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
/*     */ import net.minecraft.predicate.entity.EntityPredicates;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.DamageTypeTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.DyeColor;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.TypeFilter;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Vector3f;
/*     */ import org.joml.Vector3fc;
/*     */ 
/*     */ public class ShulkerEntity extends GolemEntity implements Monster {
/*     */   private static final Identifier COVERED_ARMOR_MODIFIER_ID = Identifier.ofVanilla("covered");
/*     */   private static final EntityAttributeModifier COVERED_ARMOR_BONUS = new EntityAttributeModifier(COVERED_ARMOR_MODIFIER_ID, 20.0D, EntityAttributeModifier.Operation.ADD_VALUE);
/*     */   protected static final TrackedData<Direction> ATTACHED_FACE = DataTracker.registerData(ShulkerEntity.class, TrackedDataHandlerRegistry.FACING);
/*     */   protected static final TrackedData<Byte> PEEK_AMOUNT = DataTracker.registerData(ShulkerEntity.class, TrackedDataHandlerRegistry.BYTE);
/*     */   protected static final TrackedData<Byte> COLOR = DataTracker.registerData(ShulkerEntity.class, TrackedDataHandlerRegistry.BYTE);
/*     */   private static final int field_30487 = 6;
/*     */   private static final byte field_30488 = 16;
/*     */   private static final byte field_30489 = 16;
/*     */   private static final int field_30490 = 8;
/*     */   private static final int field_30491 = 8;
/*     */   private static final int field_30492 = 5;
/*     */   private static final float field_30493 = 0.05F;
/*     */   private static final byte DEFAULT_PEEK = 0;
/*     */   private static final Direction DEFAULT_ATTACHED_FACE = Direction.DOWN;
/*     */   static final Vector3f SOUTH_VECTOR;
/*     */   private static final float field_48343 = 3.0F;
/*     */   private float lastOpenProgress;
/*     */   private float openProgress;
/*     */   @Nullable
/*     */   private BlockPos lastAttachedBlock;
/*     */   private int teleportLerpTimer;
/*     */   private static final float field_30494 = 1.0F;
/*     */   
/*     */   public ShulkerEntity(EntityType<? extends ShulkerEntity> entityType, World world) {
/*  91 */     super(entityType, world);
/*  92 */     this.experiencePoints = 5;
/*  93 */     this.lookControl = new ShulkerLookControl(this, (MobEntity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/*  98 */     this.goalSelector.add(1, (Goal)new LookAtEntityGoal((MobEntity)this, PlayerEntity.class, 8.0F, 0.02F, true));
/*  99 */     this.goalSelector.add(4, new ShootBulletGoal(this));
/* 100 */     this.goalSelector.add(7, new PeekGoal(this));
/* 101 */     this.goalSelector.add(8, (Goal)new LookAroundGoal((MobEntity)this));
/* 102 */     this.targetSelector.add(1, (Goal)(new RevengeGoal((PathAwareEntity)this, new Class[] { getClass() })).setGroupRevenge(new Class[0]));
/* 103 */     this.targetSelector.add(2, (Goal)new TargetPlayerGoal(this, this));
/* 104 */     this.targetSelector.add(3, (Goal)new TargetOtherTeamGoal(this));
/*     */   }
/*     */ 
/*     */   
/*     */   protected Entity.MoveEffect getMoveEffect() {
/* 109 */     return Entity.MoveEffect.NONE;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundCategory getSoundCategory() {
/* 114 */     return SoundCategory.HOSTILE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 119 */     return SoundEvents.ENTITY_SHULKER_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   public void playAmbientSound() {
/* 124 */     if (!isClosed()) {
/* 125 */       super.playAmbientSound();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 131 */     return SoundEvents.ENTITY_SHULKER_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 136 */     return isClosed() ? SoundEvents.ENTITY_SHULKER_HURT_CLOSED : SoundEvents.ENTITY_SHULKER_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 141 */     super.initDataTracker(builder);
/* 142 */     builder.add(ATTACHED_FACE, DEFAULT_ATTACHED_FACE);
/* 143 */     builder.add(PEEK_AMOUNT, Byte.valueOf((byte)0));
/* 144 */     builder.add(COLOR, Byte.valueOf((byte)16));
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createShulkerAttributes() {
/* 148 */     return MobEntity.createMobAttributes().add(EntityAttributes.MAX_HEALTH, 30.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected BodyControl createBodyControl() {
/* 153 */     return new ShulkerBodyControl((MobEntity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 158 */     super.readCustomData(view);
/* 159 */     setAttachedFace(view.read("AttachFace", Direction.INDEX_CODEC).orElse(DEFAULT_ATTACHED_FACE));
/* 160 */     this.dataTracker.set(PEEK_AMOUNT, Byte.valueOf(view.getByte("Peek", (byte)0)));
/* 161 */     this.dataTracker.set(COLOR, Byte.valueOf(view.getByte("Color", (byte)16)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 166 */     super.writeCustomData(view);
/* 167 */     view.put("AttachFace", Direction.INDEX_CODEC, getAttachedFace());
/* 168 */     view.putByte("Peek", ((Byte)this.dataTracker.get(PEEK_AMOUNT)).byteValue());
/* 169 */     view.putByte("Color", ((Byte)this.dataTracker.get(COLOR)).byteValue());
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 174 */     super.tick();
/* 175 */     if (!(getWorld()).isClient && !hasVehicle() && !canStay(getBlockPos(), getAttachedFace())) {
/* 176 */       tryAttachOrTeleport();
/*     */     }
/*     */     
/* 179 */     if (tickOpenProgress()) {
/* 180 */       moveEntities();
/*     */     }
/*     */     
/* 183 */     if ((getWorld()).isClient) {
/* 184 */       if (this.teleportLerpTimer > 0) {
/* 185 */         this.teleportLerpTimer--;
/*     */       } else {
/* 187 */         this.lastAttachedBlock = null;
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private void tryAttachOrTeleport() {
/* 193 */     Direction direction = findAttachSide(getBlockPos());
/* 194 */     if (direction != null) {
/* 195 */       setAttachedFace(direction);
/*     */     } else {
/* 197 */       tryTeleport();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected Box calculateDefaultBoundingBox(Vec3d pos) {
/* 203 */     float f = getExtraLength(this.openProgress);
/* 204 */     Direction direction = getAttachedFace().getOpposite();
/* 205 */     return calculateBoundingBox(getScale(), direction, f, pos);
/*     */   }
/*     */   
/*     */   private static float getExtraLength(float openProgress) {
/* 209 */     return 0.5F - MathHelper.sin((0.5F + openProgress) * 3.1415927F) * 0.5F;
/*     */   }
/*     */   
/*     */   private boolean tickOpenProgress() {
/* 213 */     this.lastOpenProgress = this.openProgress;
/* 214 */     float f = getPeekAmount() * 0.01F;
/* 215 */     if (this.openProgress == f) {
/* 216 */       return false;
/*     */     }
/* 218 */     if (this.openProgress > f) {
/* 219 */       this.openProgress = MathHelper.clamp(this.openProgress - 0.05F, f, 1.0F);
/*     */     } else {
/* 221 */       this.openProgress = MathHelper.clamp(this.openProgress + 0.05F, 0.0F, f);
/*     */     } 
/*     */     
/* 224 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private void moveEntities() {
/* 229 */     refreshPosition();
/* 230 */     float f = getExtraLength(this.openProgress);
/* 231 */     float g = getExtraLength(this.lastOpenProgress);
/* 232 */     Direction direction = getAttachedFace().getOpposite();
/* 233 */     float h = (f - g) * getScale();
/* 234 */     if (h <= 0.0F) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 239 */     List<Entity> list = getWorld().getOtherEntities((Entity)this, calculateBoundingBox(getScale(), direction, g, f, getPos()), EntityPredicates.EXCEPT_SPECTATOR.and(entity -> !entity.isConnectedThroughVehicle((Entity)this)));
/*     */     for (Entity entity : list) {
/* 241 */       if (!(entity instanceof ShulkerEntity) && !entity.noClip) {
/* 242 */         entity.move(MovementType.SHULKER, new Vec3d((h * direction.getOffsetX()), (h * direction.getOffsetY()), (h * direction.getOffsetZ())));
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static Box calculateBoundingBox(float scale, Direction facing, float extraLength, Vec3d pos) {
/* 249 */     return calculateBoundingBox(scale, facing, -1.0F, extraLength, pos);
/*     */   }
/*     */   
/*     */   public static Box calculateBoundingBox(float scale, Direction facing, float lastExtraLength, float extraLength, Vec3d pos) {
/* 253 */     Box box = new Box(-scale * 0.5D, 0.0D, -scale * 0.5D, scale * 0.5D, scale, scale * 0.5D);
/* 254 */     double d = Math.max(lastExtraLength, extraLength);
/* 255 */     double e = Math.min(lastExtraLength, extraLength);
/*     */     
/* 257 */     Box box2 = box.stretch(facing.getOffsetX() * d * scale, facing.getOffsetY() * d * scale, facing.getOffsetZ() * d * scale).shrink(-facing.getOffsetX() * (1.0D + e) * scale, -facing.getOffsetY() * (1.0D + e) * scale, -facing.getOffsetZ() * (1.0D + e) * scale);
/* 258 */     return box2.offset(pos.x, pos.y, pos.z);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean startRiding(Entity entity, boolean force) {
/* 263 */     if (getWorld().isClient()) {
/* 264 */       this.lastAttachedBlock = null;
/* 265 */       this.teleportLerpTimer = 0;
/*     */     } 
/*     */     
/* 268 */     setAttachedFace(Direction.DOWN);
/* 269 */     return super.startRiding(entity, force);
/*     */   }
/*     */ 
/*     */   
/*     */   public void stopRiding() {
/* 274 */     super.stopRiding();
/* 275 */     if ((getWorld()).isClient) {
/* 276 */       this.lastAttachedBlock = getBlockPos();
/*     */     }
/*     */     
/* 279 */     this.lastBodyYaw = 0.0F;
/* 280 */     this.bodyYaw = 0.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 286 */     setYaw(0.0F);
/* 287 */     this.headYaw = getYaw();
/* 288 */     resetPosition();
/* 289 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */ 
/*     */   
/*     */   public void move(MovementType type, Vec3d movement) {
/* 294 */     if (type == MovementType.SHULKER_BOX) {
/* 295 */       tryTeleport();
/*     */     } else {
/* 297 */       super.move(type, movement);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3d getVelocity() {
/* 303 */     return Vec3d.ZERO;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVelocity(Vec3d velocity) {}
/*     */ 
/*     */   
/*     */   public void setPosition(double x, double y, double z) {
/* 312 */     BlockPos blockPos = getBlockPos();
/* 313 */     if (hasVehicle()) {
/* 314 */       super.setPosition(x, y, z);
/*     */     } else {
/* 316 */       super.setPosition(MathHelper.floor(x) + 0.5D, MathHelper.floor(y + 0.5D), MathHelper.floor(z) + 0.5D);
/*     */     } 
/*     */     
/* 319 */     if (this.age == 0)
/* 320 */       return;  BlockPos blockPos2 = getBlockPos();
/* 321 */     if (!blockPos2.equals(blockPos)) {
/* 322 */       this.dataTracker.set(PEEK_AMOUNT, Byte.valueOf((byte)0));
/* 323 */       this.velocityDirty = true;
/* 324 */       if ((getWorld()).isClient && !hasVehicle() && !blockPos2.equals(this.lastAttachedBlock)) {
/* 325 */         this.lastAttachedBlock = blockPos;
/* 326 */         this.teleportLerpTimer = 6;
/* 327 */         this.lastRenderX = getX();
/* 328 */         this.lastRenderY = getY();
/* 329 */         this.lastRenderZ = getZ();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected Direction findAttachSide(BlockPos pos) {
/* 337 */     for (Direction direction : Direction.values()) {
/* 338 */       if (canStay(pos, direction)) {
/* 339 */         return direction;
/*     */       }
/*     */     } 
/*     */     
/* 343 */     return null;
/*     */   }
/*     */   
/*     */   boolean canStay(BlockPos pos, Direction direction) {
/* 347 */     if (isInvalidPosition(pos)) {
/* 348 */       return false;
/*     */     }
/* 350 */     Direction direction2 = direction.getOpposite();
/* 351 */     if (!getWorld().isDirectionSolid(pos.offset(direction), (Entity)this, direction2)) {
/* 352 */       return false;
/*     */     }
/* 354 */     Box box = calculateBoundingBox(getScale(), direction2, 1.0F, pos.toBottomCenterPos()).contract(1.0E-6D);
/* 355 */     return getWorld().isSpaceEmpty((Entity)this, box);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean isInvalidPosition(BlockPos pos) {
/* 361 */     BlockState blockState = getWorld().getBlockState(pos);
/* 362 */     if (blockState.isAir()) {
/* 363 */       return false;
/*     */     }
/* 365 */     boolean bl = (blockState.isOf(Blocks.MOVING_PISTON) && pos.equals(getBlockPos()));
/* 366 */     return !bl;
/*     */   }
/*     */   
/*     */   protected boolean tryTeleport()
/*     */   {
/* 371 */     if (isAiDisabled() || !isAlive())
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
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 398 */       return false; }  BlockPos blockPos = getBlockPos(); for (int i = 0; i < 5; i++) {
/*     */       BlockPos blockPos2 = blockPos.add(MathHelper.nextBetween(this.random, -8, 8), MathHelper.nextBetween(this.random, -8, 8), MathHelper.nextBetween(this.random, -8, 8)); if (blockPos2.getY() > getWorld().getBottomY() && getWorld().isAir(blockPos2) && getWorld().getWorldBorder().contains(blockPos2) && getWorld().isSpaceEmpty((Entity)this, (new Box(blockPos2)).contract(1.0E-6D))) {
/*     */         Direction direction = findAttachSide(blockPos2); if (direction != null) {
/*     */           detach(); setAttachedFace(direction); playSound(SoundEvents.ENTITY_SHULKER_TELEPORT, 1.0F, 1.0F); setPosition(blockPos2.getX() + 0.5D, blockPos2.getY(), blockPos2.getZ() + 0.5D); getWorld().emitGameEvent((RegistryEntry)GameEvent.TELEPORT, blockPos, GameEvent.Emitter.of((Entity)this)); this.dataTracker.set(PEEK_AMOUNT, Byte.valueOf((byte)0)); setTarget(null); return true;
/*     */         } 
/*     */       } 
/* 404 */     }  return false; } public PositionInterpolator getInterpolator() { return null; }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 409 */     if (isClosed()) {
/* 410 */       Entity entity = source.getSource();
/* 411 */       if (entity instanceof net.minecraft.entity.projectile.PersistentProjectileEntity) {
/* 412 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 416 */     if (super.damage(world, source, amount)) {
/*     */ 
/*     */       
/* 419 */       if (getHealth() < getMaxHealth() * 0.5D && this.random.nextInt(4) == 0) {
/* 420 */         tryTeleport();
/* 421 */       } else if (source.isIn(DamageTypeTags.IS_PROJECTILE)) {
/* 422 */         Entity entity = source.getSource();
/* 423 */         if (entity != null && entity.getType() == EntityType.SHULKER_BULLET) {
/* 424 */           spawnNewShulker();
/*     */         }
/*     */       } 
/*     */       
/* 428 */       return true;
/*     */     } 
/*     */     return false;
/*     */   }
/*     */   private boolean isClosed() {
/* 433 */     return (getPeekAmount() == 0);
/*     */   }
/*     */   
/*     */   private void spawnNewShulker() {
/* 437 */     Vec3d vec3d = getPos();
/* 438 */     Box box = getBoundingBox();
/* 439 */     if (isClosed() || !tryTeleport())
/* 440 */       return;  int i = getWorld().getEntitiesByType((TypeFilter)EntityType.SHULKER, box.expand(8.0D), Entity::isAlive).size();
/* 441 */     float f = (i - 1) / 5.0F;
/* 442 */     if ((getWorld()).random.nextFloat() < f)
/* 443 */       return;  ShulkerEntity shulkerEntity = (ShulkerEntity)EntityType.SHULKER.create(getWorld(), SpawnReason.BREEDING);
/* 444 */     if (shulkerEntity != null) {
/* 445 */       shulkerEntity.setColor(getColorOptional());
/* 446 */       shulkerEntity.refreshPositionAfterTeleport(vec3d);
/* 447 */       getWorld().spawnEntity((Entity)shulkerEntity);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isCollidable(@Nullable Entity entity) {
/* 455 */     return isAlive();
/*     */   }
/*     */   
/*     */   public Direction getAttachedFace() {
/* 459 */     return (Direction)this.dataTracker.get(ATTACHED_FACE);
/*     */   }
/*     */   
/*     */   private void setAttachedFace(Direction face) {
/* 463 */     this.dataTracker.set(ATTACHED_FACE, face);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/* 468 */     if (ATTACHED_FACE.equals(data)) {
/* 469 */       setBoundingBox(calculateBoundingBox());
/*     */     }
/*     */     
/* 472 */     super.onTrackedDataSet(data);
/*     */   }
/*     */   
/*     */   private int getPeekAmount() {
/* 476 */     return ((Byte)this.dataTracker.get(PEEK_AMOUNT)).byteValue();
/*     */   }
/*     */   
/*     */   void setPeekAmount(int peekAmount) {
/* 480 */     if (!(getWorld()).isClient) {
/* 481 */       getAttributeInstance(EntityAttributes.ARMOR).removeModifier(COVERED_ARMOR_MODIFIER_ID);
/* 482 */       if (peekAmount == 0) {
/* 483 */         getAttributeInstance(EntityAttributes.ARMOR).addPersistentModifier(COVERED_ARMOR_BONUS);
/* 484 */         playSound(SoundEvents.ENTITY_SHULKER_CLOSE, 1.0F, 1.0F);
/* 485 */         emitGameEvent((RegistryEntry)GameEvent.CONTAINER_CLOSE);
/*     */       } else {
/* 487 */         playSound(SoundEvents.ENTITY_SHULKER_OPEN, 1.0F, 1.0F);
/* 488 */         emitGameEvent((RegistryEntry)GameEvent.CONTAINER_OPEN);
/*     */       } 
/*     */     } 
/*     */     
/* 492 */     this.dataTracker.set(PEEK_AMOUNT, Byte.valueOf((byte)peekAmount));
/*     */   }
/*     */   
/*     */   public float getOpenProgress(float tickProgress) {
/* 496 */     return MathHelper.lerp(tickProgress, this.lastOpenProgress, this.openProgress);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onSpawnPacket(EntitySpawnS2CPacket packet) {
/* 501 */     super.onSpawnPacket(packet);
/* 502 */     this.bodyYaw = 0.0F;
/* 503 */     this.lastBodyYaw = 0.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxLookPitchChange() {
/* 508 */     return 180;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxHeadRotation() {
/* 513 */     return 180;
/*     */   }
/*     */ 
/*     */   
/*     */   public void pushAwayFrom(Entity entity) {}
/*     */   
/*     */   @Nullable
/*     */   public Vec3d getRenderPositionOffset(float tickProgress)
/*     */   {
/* 522 */     if (this.lastAttachedBlock == null || this.teleportLerpTimer <= 0)
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 532 */       return null; }  double d = (this.teleportLerpTimer - tickProgress) / 6.0D; d *= d;
/*     */     d *= getScale();
/*     */     BlockPos blockPos = getBlockPos();
/*     */     double e = (blockPos.getX() - this.lastAttachedBlock.getX()) * d;
/*     */     double f = (blockPos.getY() - this.lastAttachedBlock.getY()) * d;
/*     */     double g = (blockPos.getZ() - this.lastAttachedBlock.getZ()) * d;
/* 538 */     return new Vec3d(-e, -f, -g); } protected float clampScale(float scale) { return Math.min(scale, 3.0F); }
/*     */ 
/*     */   
/*     */   private void setColor(Optional<DyeColor> color) {
/* 542 */     this.dataTracker.set(COLOR, color.<Byte>map(color -> Byte.valueOf((byte)color.getIndex())).orElse(Byte.valueOf((byte)16)));
/*     */   }
/*     */   
/*     */   public Optional<DyeColor> getColorOptional() {
/* 546 */     return Optional.ofNullable(getColor());
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public DyeColor getColor() {
/* 551 */     byte b = ((Byte)this.dataTracker.get(COLOR)).byteValue();
/* 552 */     return (b == 16 || b > 15) ? null : DyeColor.byIndex(b);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public <T> T get(ComponentType<? extends T> type)
/*     */   {
/* 558 */     return (T)((type == DataComponentTypes.SHULKER_COLOR) ? castComponentValue(type, getColor()) : super.get(type));
/*     */   } static { SOUTH_VECTOR = (Vector3f)Util.make(() -> { Vec3i vec3i = Direction.SOUTH.getVector(); return (Supplier)new Vector3f(vec3i.getX(), vec3i.getY(), vec3i.getZ()); }); } private class PeekGoal extends Goal {
/*     */     private int counter; PeekGoal(ShulkerEntity shulkerEntity) {} public boolean canStart() { return (this.field_7353.getTarget() == null && ShulkerEntity.method_36654(this.field_7353).nextInt(toGoalTicks(40)) == 0 && this.field_7353.canStay(this.field_7353.getBlockPos(), this.field_7353.getAttachedFace())); } public boolean shouldContinue() { return (this.field_7353.getTarget() == null && this.counter > 0); } public void start() { this.counter = getTickCount(20 * (1 + ShulkerEntity.method_7118(this.field_7353).nextInt(3))); this.field_7353.setPeekAmount(30); }
/*     */     public void stop() { if (this.field_7353.getTarget() == null) this.field_7353.setPeekAmount(0);  }
/*     */     public void tick() { this.counter--; } }
/* 563 */   protected void copyComponentsFrom(ComponentsAccess from) { copyComponentFrom(from, DataComponentTypes.SHULKER_COLOR);
/* 564 */     super.copyComponentsFrom(from); }
/*     */   private class ShootBulletGoal extends Goal {
/*     */     private int counter;
/*     */     public ShootBulletGoal(ShulkerEntity shulkerEntity) { setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK)); }
/*     */     public boolean canStart() { LivingEntity livingEntity = this.field_7348.getTarget(); return (livingEntity == null || !livingEntity.isAlive()) ? false : (!(this.field_7348.getWorld().getDifficulty() == Difficulty.PEACEFUL)); }
/* 569 */     public void start() { this.counter = 20; this.field_7348.setPeekAmount(100); } public void stop() { this.field_7348.setPeekAmount(0); } public boolean shouldRunEveryTick() { return true; } public void tick() { if (this.field_7348.getWorld().getDifficulty() == Difficulty.PEACEFUL) return;  this.counter--; LivingEntity livingEntity = this.field_7348.getTarget(); if (livingEntity == null) return;  this.field_7348.getLookControl().lookAt((Entity)livingEntity, 180.0F, 180.0F); double d = this.field_7348.squaredDistanceTo((Entity)livingEntity); if (d < 400.0D) { if (this.counter <= 0) { this.counter = 20 + ShulkerEntity.method_36655(this.field_7348).nextInt(10) * 20 / 2; this.field_7348.getWorld().spawnEntity((Entity)new ShulkerBulletEntity(this.field_7348.getWorld(), (LivingEntity)this.field_7348, (Entity)livingEntity, this.field_7348.getAttachedFace().getAxis())); this.field_7348.playSound(SoundEvents.ENTITY_SHULKER_SHOOT, 2.0F, (ShulkerEntity.method_7112(this.field_7348).nextFloat() - ShulkerEntity.method_36656(this.field_7348).nextFloat()) * 0.2F + 1.0F); }  } else { this.field_7348.setTarget(null); }  super.tick(); } } protected <T> boolean setApplicableComponent(ComponentType<T> type, T value) { if (type == DataComponentTypes.SHULKER_COLOR) {
/* 570 */       setColor(Optional.of((DyeColor)castComponentValue(DataComponentTypes.SHULKER_COLOR, value)));
/* 571 */       return true;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 756 */     return super.setApplicableComponent(type, value); } private static class ShulkerBodyControl extends BodyControl { public ShulkerBodyControl(MobEntity mobEntity) { super(mobEntity); } public void tick() {} } private class ShulkerLookControl extends LookControl { public ShulkerLookControl(ShulkerEntity shulkerEntity, MobEntity entity) { super(entity); } protected void clampHeadYaw() {} protected Optional<Float> getTargetYaw() { Direction direction = this.field_33766.getAttachedFace().getOpposite(); Vector3f vector3f = direction.getRotationQuaternion().transform(new Vector3f((Vector3fc)ShulkerEntity.SOUTH_VECTOR)); Vec3i vec3i = direction.getVector(); Vector3f vector3f2 = new Vector3f(vec3i.getX(), vec3i.getY(), vec3i.getZ()); vector3f2.cross((Vector3fc)vector3f); double d = this.x - this.entity.getX(); double e = this.y - this.entity.getEyeY(); double f = this.z - this.entity.getZ(); Vector3f vector3f3 = new Vector3f((float)d, (float)e, (float)f); float g = vector3f2.dot((Vector3fc)vector3f3); float h = vector3f.dot((Vector3fc)vector3f3); return (Math.abs(g) > 1.0E-5F || Math.abs(h) > 1.0E-5F) ? Optional.<Float>of(Float.valueOf((float)(MathHelper.atan2(-g, h) * 57.2957763671875D))) : Optional.<Float>empty(); } protected Optional<Float> getTargetPitch() { return Optional.of(Float.valueOf(0.0F)); } } private static class TargetOtherTeamGoal extends ActiveTargetGoal<LivingEntity> { public TargetOtherTeamGoal(ShulkerEntity shulker) { super((MobEntity)shulker, LivingEntity.class, 10, true, false, (entity, world) -> entity instanceof Monster); } public boolean canStart() { return (this.mob.getScoreboardTeam() == null) ? false : super.canStart(); } protected Box getSearchBox(double distance) { Direction direction = ((ShulkerEntity)this.mob).getAttachedFace(); if (direction.getAxis() == Direction.Axis.X) return this.mob.getBoundingBox().expand(4.0D, distance, distance);  if (direction.getAxis() == Direction.Axis.Z) return this.mob.getBoundingBox().expand(distance, distance, 4.0D);  return this.mob.getBoundingBox().expand(distance, 4.0D, distance); } } private class TargetPlayerGoal extends ActiveTargetGoal<PlayerEntity> { protected Box getSearchBox(double distance) { Direction direction = ((ShulkerEntity)this.mob).getAttachedFace(); if (direction.getAxis() == Direction.Axis.X) return this.mob.getBoundingBox().expand(4.0D, distance, distance);  if (direction.getAxis() == Direction.Axis.Z) return this.mob.getBoundingBox().expand(distance, distance, 4.0D);  return this.mob.getBoundingBox().expand(distance, 4.0D, distance); }
/*     */ 
/*     */     
/*     */     public TargetPlayerGoal(ShulkerEntity shulkerEntity, ShulkerEntity shulker) {
/*     */       super((MobEntity)shulker, PlayerEntity.class, true);
/*     */     }
/*     */     
/*     */     public boolean canStart() {
/*     */       return (this.field_7351.getWorld().getDifficulty() == Difficulty.PEACEFUL) ? false : super.canStart();
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\ShulkerEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */