/*     */ package net.minecraft.entity.vehicle;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.google.common.collect.UnmodifiableIterator;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.block.AbstractRailBlock;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.PoweredRailBlock;
/*     */ import net.minecraft.block.enums.RailShape;
/*     */ import net.minecraft.entity.Dismounting;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityDimensions;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.MovementType;
/*     */ import net.minecraft.entity.PositionInterpolator;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.resource.featuretoggle.FeatureFlags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockLocating;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.CollisionView;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class AbstractMinecartEntity
/*     */   extends VehicleEntity
/*     */ {
/*     */   private static final Vec3d VILLAGER_PASSENGER_ATTACHMENT_POS = new Vec3d(0.0D, 0.0D, 0.0D);
/*     */   private static final TrackedData<Optional<BlockState>> CUSTOM_BLOCK_STATE = DataTracker.registerData(AbstractMinecartEntity.class, TrackedDataHandlerRegistry.OPTIONAL_BLOCK_STATE);
/*     */   private static final TrackedData<Integer> BLOCK_OFFSET = DataTracker.registerData(AbstractMinecartEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   private static final ImmutableMap<EntityPose, ImmutableList<Integer>> DISMOUNT_FREE_Y_SPACES_NEEDED = ImmutableMap.of(EntityPose.STANDING, ImmutableList.of(Integer.valueOf(0), Integer.valueOf(1), Integer.valueOf(-1)), EntityPose.CROUCHING, ImmutableList.of(Integer.valueOf(0), Integer.valueOf(1), Integer.valueOf(-1)), EntityPose.SWIMMING, ImmutableList.of(Integer.valueOf(0), Integer.valueOf(1)));
/*     */   protected static final float VELOCITY_SLOWDOWN_MULTIPLIER = 0.95F;
/*     */   private static final boolean DEFAULT_YAW_FLIPPED = false;
/*     */   private boolean onRail;
/*     */   private boolean yawFlipped;
/*     */   private final MinecartController controller;
/*     */   private static final Map<RailShape, Pair<Vec3i, Vec3i>> ADJACENT_RAIL_POSITIONS_BY_SHAPE;
/*     */   
/*     */   protected AbstractMinecartEntity(EntityType<?> entityType, World world) {
/*  99 */     super(entityType, world); this.yawFlipped = false;
/* 100 */     this.intersectionChecked = true;
/* 101 */     if (areMinecartImprovementsEnabled(world)) {
/* 102 */       this.controller = new ExperimentalMinecartController(this);
/*     */     } else {
/* 104 */       this.controller = new DefaultMinecartController(this);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected AbstractMinecartEntity(EntityType<?> type, World world, double x, double y, double z) {
/* 109 */     this(type, world);
/* 110 */     initPosition(x, y, z);
/*     */   }
/*     */   
/*     */   public void initPosition(double x, double y, double z) {
/* 114 */     setPosition(x, y, z);
/* 115 */     this.lastX = x;
/* 116 */     this.lastY = y;
/* 117 */     this.lastZ = z;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static <T extends AbstractMinecartEntity> T create(World world, double x, double y, double z, EntityType<T> type, SpawnReason reason, ItemStack stack, @Nullable PlayerEntity player) {
/* 124 */     AbstractMinecartEntity abstractMinecartEntity = (AbstractMinecartEntity)type.create(world, reason);
/* 125 */     if (abstractMinecartEntity != null) {
/* 126 */       abstractMinecartEntity.initPosition(x, y, z);
/* 127 */       EntityType.copier(world, stack, (LivingEntity)player).accept(abstractMinecartEntity);
/* 128 */       MinecartController minecartController = abstractMinecartEntity.getController(); if (minecartController instanceof ExperimentalMinecartController) { ExperimentalMinecartController experimentalMinecartController = (ExperimentalMinecartController)minecartController;
/* 129 */         BlockPos blockPos = abstractMinecartEntity.getRailOrMinecartPos();
/* 130 */         BlockState blockState = world.getBlockState(blockPos);
/* 131 */         experimentalMinecartController.adjustToRail(blockPos, blockState, true); }
/*     */     
/*     */     } 
/*     */     
/* 135 */     return (T)abstractMinecartEntity;
/*     */   }
/*     */   
/*     */   public MinecartController getController() {
/* 139 */     return this.controller;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Entity.MoveEffect getMoveEffect() {
/* 144 */     return Entity.MoveEffect.EVENTS;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 149 */     super.initDataTracker(builder);
/* 150 */     builder.add(CUSTOM_BLOCK_STATE, Optional.empty());
/* 151 */     builder.add(BLOCK_OFFSET, Integer.valueOf(getDefaultBlockOffset()));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean collidesWith(Entity other) {
/* 156 */     return AbstractBoatEntity.canCollide(this, other);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isPushable() {
/* 161 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3d positionInPortal(Direction.Axis portalAxis, BlockLocating.Rectangle portalRect) {
/* 166 */     return LivingEntity.positionInPortal(super.positionInPortal(portalAxis, portalRect));
/*     */   }
/*     */ 
/*     */   
/*     */   protected Vec3d getPassengerAttachmentPos(Entity passenger, EntityDimensions dimensions, float scaleFactor) {
/* 171 */     boolean bl = (passenger instanceof net.minecraft.entity.passive.VillagerEntity || passenger instanceof net.minecraft.entity.passive.WanderingTraderEntity);
/* 172 */     return bl ? VILLAGER_PASSENGER_ATTACHMENT_POS : super.getPassengerAttachmentPos(passenger, dimensions, scaleFactor);
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3d updatePassengerForDismount(LivingEntity passenger) {
/* 177 */     Direction direction = getMovementDirection();
/* 178 */     if (direction.getAxis() == Direction.Axis.Y) {
/* 179 */       return super.updatePassengerForDismount(passenger);
/*     */     }
/* 181 */     int[][] is = Dismounting.getDismountOffsets(direction);
/* 182 */     BlockPos blockPos = getBlockPos();
/* 183 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/* 184 */     ImmutableList<EntityPose> immutableList = passenger.getPoses();
/*     */     
/* 186 */     for (UnmodifiableIterator<EntityPose> unmodifiableIterator1 = immutableList.iterator(); unmodifiableIterator1.hasNext(); ) { EntityPose entityPose = unmodifiableIterator1.next();
/* 187 */       EntityDimensions entityDimensions = passenger.getDimensions(entityPose);
/* 188 */       float f = Math.min(entityDimensions.width(), 1.0F) / 2.0F;
/*     */       
/* 190 */       for (UnmodifiableIterator<Integer> unmodifiableIterator = ((ImmutableList)DISMOUNT_FREE_Y_SPACES_NEEDED.get(entityPose)).iterator(); unmodifiableIterator.hasNext(); ) { int i = ((Integer)unmodifiableIterator.next()).intValue();
/* 191 */         for (int[] js : is) {
/* 192 */           mutable.set(blockPos.getX() + js[0], blockPos.getY() + i, blockPos.getZ() + js[1]);
/*     */           
/* 194 */           double d = getWorld().getDismountHeight(Dismounting.getCollisionShape((BlockView)getWorld(), (BlockPos)mutable), () -> Dismounting.getCollisionShape((BlockView)getWorld(), mutable.down()));
/* 195 */           if (Dismounting.canDismountInBlock(d)) {
/* 196 */             Box box = new Box(-f, 0.0D, -f, f, entityDimensions.height(), f);
/* 197 */             Vec3d vec3d = Vec3d.ofCenter((Vec3i)mutable, d);
/* 198 */             if (Dismounting.canPlaceEntityAt((CollisionView)getWorld(), passenger, box.offset(vec3d))) {
/* 199 */               passenger.setPose(entityPose);
/* 200 */               return vec3d;
/*     */             } 
/*     */           } 
/*     */         }  }
/*     */        }
/*     */ 
/*     */     
/* 207 */     double e = (getBoundingBox()).maxY;
/* 208 */     mutable.set(blockPos.getX(), e, blockPos.getZ());
/*     */     
/* 210 */     for (UnmodifiableIterator<EntityPose> unmodifiableIterator2 = immutableList.iterator(); unmodifiableIterator2.hasNext(); ) { EntityPose entityPose2 = unmodifiableIterator2.next();
/* 211 */       double g = passenger.getDimensions(entityPose2).height();
/* 212 */       int j = MathHelper.ceil(e - mutable.getY() + g);
/* 213 */       double h = Dismounting.getCeilingHeight((BlockPos)mutable, j, pos -> getWorld().getBlockState(pos).getCollisionShape((BlockView)getWorld(), pos));
/* 214 */       if (e + g <= h) {
/* 215 */         passenger.setPose(entityPose2);
/*     */         
/*     */         break;
/*     */       }  }
/*     */     
/* 220 */     return super.updatePassengerForDismount(passenger);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected float getVelocityMultiplier() {
/* 226 */     BlockState blockState = getWorld().getBlockState(getBlockPos());
/* 227 */     return blockState.isIn(BlockTags.RAILS) ? 1.0F : super.getVelocityMultiplier();
/*     */   }
/*     */ 
/*     */   
/*     */   public void animateDamage(float yaw) {
/* 232 */     setDamageWobbleSide(-getDamageWobbleSide());
/* 233 */     setDamageWobbleTicks(10);
/* 234 */     setDamageWobbleStrength(getDamageWobbleStrength() + getDamageWobbleStrength() * 10.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canHit() {
/* 239 */     return !isRemoved();
/*     */   }
/*     */   
/*     */   public static Pair<Vec3i, Vec3i> getAdjacentRailPositionsByShape(RailShape shape) {
/* 243 */     return ADJACENT_RAIL_POSITIONS_BY_SHAPE.get(shape);
/*     */   }
/*     */ 
/*     */   
/*     */   public Direction getMovementDirection() {
/* 248 */     return this.controller.getHorizontalFacing();
/*     */   }
/*     */ 
/*     */   
/*     */   protected double getGravity() {
/* 253 */     return isTouchingWater() ? 0.005D : 0.04D;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 258 */     if (getDamageWobbleTicks() > 0) {
/* 259 */       setDamageWobbleTicks(getDamageWobbleTicks() - 1);
/*     */     }
/*     */     
/* 262 */     if (getDamageWobbleStrength() > 0.0F) {
/* 263 */       setDamageWobbleStrength(getDamageWobbleStrength() - 1.0F);
/*     */     }
/*     */     
/* 266 */     attemptTickInVoid();
/* 267 */     tickPortalTeleportation();
/* 268 */     this.controller.tick();
/* 269 */     updateWaterState();
/* 270 */     if (isInLava()) {
/* 271 */       igniteByLava();
/* 272 */       setOnFireFromLava();
/* 273 */       this.fallDistance *= 0.5D;
/*     */     } 
/*     */     
/* 276 */     this.firstUpdate = false;
/*     */   }
/*     */   
/*     */   public boolean isFirstUpdate() {
/* 280 */     return this.firstUpdate;
/*     */   }
/*     */   
/*     */   public BlockPos getRailOrMinecartPos() {
/* 284 */     int i = MathHelper.floor(getX());
/* 285 */     int j = MathHelper.floor(getY());
/* 286 */     int k = MathHelper.floor(getZ());
/* 287 */     if (areMinecartImprovementsEnabled(getWorld())) {
/* 288 */       double d = getY() - 0.1D - 9.999999747378752E-6D;
/* 289 */       if (getWorld().getBlockState(BlockPos.ofFloored(i, d, k)).isIn(BlockTags.RAILS)) {
/* 290 */         j = MathHelper.floor(d);
/*     */       }
/* 292 */     } else if (getWorld().getBlockState(new BlockPos(i, j - 1, k)).isIn(BlockTags.RAILS)) {
/* 293 */       j--;
/*     */     } 
/*     */     
/* 296 */     return new BlockPos(i, j, k);
/*     */   }
/*     */   
/*     */   protected double getMaxSpeed(ServerWorld world) {
/* 300 */     return this.controller.getMaxSpeed(world);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onActivatorRail(int x, int y, int z, boolean powered) {}
/*     */ 
/*     */   
/*     */   public void lerpPosAndRotation(int step, double x, double y, double z, double yaw, double pitch) {
/* 308 */     super.lerpPosAndRotation(step, x, y, z, yaw, pitch);
/*     */   }
/*     */ 
/*     */   
/*     */   public void applyGravity() {
/* 313 */     super.applyGravity();
/*     */   }
/*     */ 
/*     */   
/*     */   public void refreshPosition() {
/* 318 */     super.refreshPosition();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean updateWaterState() {
/* 323 */     return super.updateWaterState();
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3d getMovement() {
/* 328 */     return this.controller.limitSpeed(super.getMovement());
/*     */   }
/*     */ 
/*     */   
/*     */   public PositionInterpolator getInterpolator() {
/* 333 */     return this.controller.getInterpolator();
/*     */   }
/*     */ 
/*     */   
/*     */   public void onSpawnPacket(EntitySpawnS2CPacket packet) {
/* 338 */     super.onSpawnPacket(packet);
/* 339 */     Vec3d vec3d = getVelocity();
/* 340 */     this.controller.setLerpTargetVelocity(vec3d.x, vec3d.y, vec3d.z);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVelocityClient(double x, double y, double z) {
/* 345 */     this.controller.setLerpTargetVelocity(x, y, z);
/*     */   }
/*     */   
/*     */   protected void moveOnRail(ServerWorld world) {
/* 349 */     this.controller.moveOnRail(world);
/*     */   }
/*     */   
/*     */   protected void moveOffRail(ServerWorld world) {
/* 353 */     double d = getMaxSpeed(world);
/* 354 */     Vec3d vec3d = getVelocity();
/* 355 */     setVelocity(MathHelper.clamp(vec3d.x, -d, d), vec3d.y, MathHelper.clamp(vec3d.z, -d, d));
/* 356 */     if (isOnGround()) {
/* 357 */       setVelocity(getVelocity().multiply(0.5D));
/*     */     }
/*     */     
/* 360 */     move(MovementType.SELF, getVelocity());
/* 361 */     if (!isOnGround()) {
/* 362 */       setVelocity(getVelocity().multiply(0.95D));
/*     */     }
/*     */   }
/*     */   
/*     */   protected double moveAlongTrack(BlockPos pos, RailShape shape, double remainingMovement) {
/* 367 */     return this.controller.moveAlongTrack(pos, shape, remainingMovement);
/*     */   }
/*     */ 
/*     */   
/*     */   public void move(MovementType type, Vec3d movement) {
/* 372 */     if (areMinecartImprovementsEnabled(getWorld())) {
/* 373 */       Vec3d vec3d = getPos().add(movement);
/* 374 */       super.move(type, movement);
/* 375 */       boolean bl = this.controller.handleCollision();
/* 376 */       if (bl) {
/* 377 */         super.move(type, vec3d.subtract(getPos()));
/*     */       }
/*     */       
/* 380 */       if (type.equals(MovementType.PISTON)) {
/* 381 */         this.onRail = false;
/*     */       }
/*     */     } else {
/* 384 */       super.move(type, movement);
/* 385 */       tickBlockCollision();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickBlockCollision() {
/* 391 */     if (areMinecartImprovementsEnabled(getWorld())) {
/* 392 */       super.tickBlockCollision();
/*     */     } else {
/* 394 */       tickBlockCollision(getPos(), getPos());
/* 395 */       clearQueuedCollisionChecks();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isOnRail() {
/* 401 */     return this.onRail;
/*     */   }
/*     */   
/*     */   public void setOnRail(boolean onRail) {
/* 405 */     this.onRail = onRail;
/*     */   }
/*     */   
/*     */   public boolean isYawFlipped() {
/* 409 */     return this.yawFlipped;
/*     */   }
/*     */   
/*     */   public void setYawFlipped(boolean yawFlipped) {
/* 413 */     this.yawFlipped = yawFlipped;
/*     */   }
/*     */   
/*     */   public Vec3d getLaunchDirection(BlockPos railPos) {
/* 417 */     BlockState blockState = getWorld().getBlockState(railPos);
/* 418 */     if (!blockState.isOf(Blocks.POWERED_RAIL) || !((Boolean)blockState.get((Property)PoweredRailBlock.POWERED)).booleanValue())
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
/* 440 */       return Vec3d.ZERO; }  RailShape railShape = (RailShape)blockState.get(((AbstractRailBlock)blockState.getBlock()).getShapeProperty()); if (railShape == RailShape.EAST_WEST) { if (willHitBlockAt(railPos.west()))
/*     */         return new Vec3d(1.0D, 0.0D, 0.0D);  if (willHitBlockAt(railPos.east()))
/*     */         return new Vec3d(-1.0D, 0.0D, 0.0D);  } else if (railShape == RailShape.NORTH_SOUTH) { if (willHitBlockAt(railPos.north()))
/*     */         return new Vec3d(0.0D, 0.0D, 1.0D);  if (willHitBlockAt(railPos.south()))
/*     */         return new Vec3d(0.0D, 0.0D, -1.0D);  }
/* 445 */      return Vec3d.ZERO; } public boolean willHitBlockAt(BlockPos pos) { return getWorld().getBlockState(pos).isSolidBlock((BlockView)getWorld(), pos); }
/*     */ 
/*     */   
/*     */   protected Vec3d applySlowdown(Vec3d velocity) {
/* 449 */     double d = this.controller.getSpeedRetention();
/* 450 */     Vec3d vec3d = velocity.multiply(d, 0.0D, d);
/* 451 */     if (isTouchingWater()) {
/* 452 */       vec3d = vec3d.multiply(0.949999988079071D);
/*     */     }
/*     */     
/* 455 */     return vec3d;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 460 */     setCustomBlockState(view.read("DisplayState", BlockState.CODEC));
/* 461 */     setBlockOffset(view.getInt("DisplayOffset", getDefaultBlockOffset()));
/* 462 */     this.yawFlipped = view.getBoolean("FlippedRotation", false);
/* 463 */     this.firstUpdate = view.getBoolean("HasTicked", false);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 468 */     getCustomBlockState().ifPresent(state -> writeView.put("DisplayState", BlockState.CODEC, state));
/* 469 */     int i = getBlockOffset();
/* 470 */     if (i != getDefaultBlockOffset()) {
/* 471 */       view.putInt("DisplayOffset", i);
/*     */     }
/*     */     
/* 474 */     view.putBoolean("FlippedRotation", this.yawFlipped);
/* 475 */     view.putBoolean("HasTicked", this.firstUpdate);
/*     */   }
/*     */ 
/*     */   
/*     */   public void pushAwayFrom(Entity entity) {
/* 480 */     if ((getWorld()).isClient)
/* 481 */       return;  if (entity.noClip || this.noClip)
/* 482 */       return;  if (hasPassenger(entity))
/* 483 */       return;  double d = entity.getX() - getX();
/* 484 */     double e = entity.getZ() - getZ();
/* 485 */     double f = d * d + e * e;
/* 486 */     if (f >= 9.999999747378752E-5D) {
/* 487 */       f = Math.sqrt(f);
/* 488 */       d /= f;
/* 489 */       e /= f;
/* 490 */       double g = 1.0D / f;
/* 491 */       if (g > 1.0D) {
/* 492 */         g = 1.0D;
/*     */       }
/*     */       
/* 495 */       d *= g;
/* 496 */       e *= g;
/* 497 */       d *= 0.10000000149011612D;
/* 498 */       e *= 0.10000000149011612D;
/* 499 */       d *= 0.5D;
/* 500 */       e *= 0.5D;
/* 501 */       if (entity instanceof AbstractMinecartEntity) { AbstractMinecartEntity abstractMinecartEntity = (AbstractMinecartEntity)entity;
/* 502 */         pushAwayFromMinecart(abstractMinecartEntity, d, e); }
/*     */       else
/* 504 */       { addVelocity(-d, 0.0D, -e);
/* 505 */         entity.addVelocity(d / 4.0D, 0.0D, e / 4.0D); }
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void pushAwayFromMinecart(AbstractMinecartEntity entity, double xDiff, double zDiff) {
/*     */     double d, e;
/* 516 */     if (areMinecartImprovementsEnabled(getWorld())) {
/* 517 */       d = (getVelocity()).x;
/* 518 */       e = (getVelocity()).z;
/*     */     } else {
/* 520 */       d = entity.getX() - getX();
/* 521 */       e = entity.getZ() - getZ();
/*     */     } 
/*     */     
/* 524 */     Vec3d vec3d = (new Vec3d(d, 0.0D, e)).normalize();
/* 525 */     Vec3d vec3d2 = (new Vec3d(MathHelper.cos(getYaw() * 0.017453292F), 0.0D, MathHelper.sin(getYaw() * 0.017453292F))).normalize();
/*     */     
/* 527 */     double f = Math.abs(vec3d.dotProduct(vec3d2));
/* 528 */     if (f < 0.800000011920929D && !areMinecartImprovementsEnabled(getWorld()))
/* 529 */       return;  Vec3d vec3d3 = getVelocity();
/* 530 */     Vec3d vec3d4 = entity.getVelocity();
/* 531 */     if (entity.isSelfPropelling() && !isSelfPropelling()) {
/* 532 */       setVelocity(vec3d3.multiply(0.2D, 1.0D, 0.2D));
/* 533 */       addVelocity(vec3d4.x - xDiff, 0.0D, vec3d4.z - zDiff);
/* 534 */       entity.setVelocity(vec3d4.multiply(0.95D, 1.0D, 0.95D));
/* 535 */     } else if (!entity.isSelfPropelling() && isSelfPropelling()) {
/* 536 */       entity.setVelocity(vec3d4.multiply(0.2D, 1.0D, 0.2D));
/* 537 */       entity.addVelocity(vec3d3.x + xDiff, 0.0D, vec3d3.z + zDiff);
/* 538 */       setVelocity(vec3d3.multiply(0.95D, 1.0D, 0.95D));
/*     */     } else {
/* 540 */       double g = (vec3d4.x + vec3d3.x) / 2.0D;
/* 541 */       double h = (vec3d4.z + vec3d3.z) / 2.0D;
/* 542 */       setVelocity(vec3d3.multiply(0.2D, 1.0D, 0.2D));
/* 543 */       addVelocity(g - xDiff, 0.0D, h - zDiff);
/* 544 */       entity.setVelocity(vec3d4.multiply(0.2D, 1.0D, 0.2D));
/* 545 */       entity.addVelocity(g + xDiff, 0.0D, h + zDiff);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getContainedBlock() {
/* 551 */     return getCustomBlockState().orElseGet(this::getDefaultContainedBlock);
/*     */   }
/*     */   
/*     */   private Optional<BlockState> getCustomBlockState() {
/* 555 */     return (Optional<BlockState>)getDataTracker().get(CUSTOM_BLOCK_STATE);
/*     */   }
/*     */   
/*     */   public BlockState getDefaultContainedBlock() {
/* 559 */     return Blocks.AIR.getDefaultState();
/*     */   }
/*     */   
/*     */   public int getBlockOffset() {
/* 563 */     return ((Integer)getDataTracker().get(BLOCK_OFFSET)).intValue();
/*     */   }
/*     */   
/*     */   public int getDefaultBlockOffset() {
/* 567 */     return 6;
/*     */   }
/*     */   
/*     */   public void setCustomBlockState(Optional<BlockState> customBlockState) {
/* 571 */     getDataTracker().set(CUSTOM_BLOCK_STATE, customBlockState);
/*     */   }
/*     */   
/*     */   public void setBlockOffset(int offset) {
/* 575 */     getDataTracker().set(BLOCK_OFFSET, Integer.valueOf(offset));
/*     */   }
/*     */   
/*     */   public static boolean areMinecartImprovementsEnabled(World world) {
/* 579 */     return world.getEnabledFeatures().contains(FeatureFlags.MINECART_IMPROVEMENTS);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isRideable() {
/* 586 */     return false;
/*     */   }
/*     */   
/*     */   public boolean isSelfPropelling() {
/* 590 */     return false;
/*     */   }
/*     */   
/*     */   public abstract ItemStack getPickBlockStack();
/*     */   
/*     */   static {
/*     */     ADJACENT_RAIL_POSITIONS_BY_SHAPE = Maps.newEnumMap((Map)Util.make(() -> {
/*     */             Vec3i vec3i = Direction.WEST.getVector();
/*     */             Vec3i vec3i2 = Direction.EAST.getVector();
/*     */             Vec3i vec3i3 = Direction.NORTH.getVector();
/*     */             Vec3i vec3i4 = Direction.SOUTH.getVector();
/*     */             Vec3i vec3i5 = vec3i.down();
/*     */             Vec3i vec3i6 = vec3i2.down();
/*     */             Vec3i vec3i7 = vec3i3.down();
/*     */             Vec3i vec3i8 = vec3i4.down();
/*     */             return (Supplier)ImmutableMap.of(RailShape.NORTH_SOUTH, Pair.of(vec3i3, vec3i4), RailShape.EAST_WEST, Pair.of(vec3i, vec3i2), RailShape.ASCENDING_EAST, Pair.of(vec3i5, vec3i2), RailShape.ASCENDING_WEST, Pair.of(vec3i, vec3i6), RailShape.ASCENDING_NORTH, Pair.of(vec3i3, vec3i8), RailShape.ASCENDING_SOUTH, Pair.of(vec3i7, vec3i4), RailShape.SOUTH_EAST, Pair.of(vec3i4, vec3i2), RailShape.SOUTH_WEST, Pair.of(vec3i4, vec3i), RailShape.NORTH_WEST, Pair.of(vec3i3, vec3i), RailShape.NORTH_EAST, Pair.of(vec3i3, vec3i2));
/*     */           }));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\vehicle\AbstractMinecartEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */