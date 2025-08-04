/*     */ package net.minecraft.entity.vehicle;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.collect.UnmodifiableIterator;
/*     */ import java.util.List;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.Dismounting;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityDimensions;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.Leashable;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.MovementType;
/*     */ import net.minecraft.entity.PositionInterpolator;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.passive.AnimalEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.c2s.play.BoatPaddleStateC2SPacket;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.predicate.entity.EntityPredicates;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.EntityTypeTags;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.function.BooleanBiFunction;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockLocating;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.CollisionView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class AbstractBoatEntity
/*     */   extends VehicleEntity implements Leashable {
/*     */   private static final TrackedData<Boolean> LEFT_PADDLE_MOVING = DataTracker.registerData(AbstractBoatEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final TrackedData<Boolean> RIGHT_PADDLE_MOVING = DataTracker.registerData(AbstractBoatEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final TrackedData<Integer> BUBBLE_WOBBLE_TICKS = DataTracker.registerData(AbstractBoatEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   public static final int field_54427 = 0;
/*     */   public static final int field_54445 = 1;
/*     */   private static final int field_54451 = 60;
/*     */   private static final float NEXT_PADDLE_PHASE = 0.3926991F;
/*     */   public static final double EMIT_SOUND_EVENT_PADDLE_ROTATION = 0.7853981852531433D;
/*     */   public static final int field_54447 = 60;
/*     */   private final float[] paddlePhases;
/*     */   private float ticksUnderwater;
/*     */   private float yawVelocity;
/*     */   private final PositionInterpolator interpolator;
/*     */   private boolean pressingLeft;
/*     */   private boolean pressingRight;
/*     */   private boolean pressingForward;
/*     */   private boolean pressingBack;
/*     */   private double waterLevel;
/*     */   private float nearbySlipperiness;
/*     */   private Location location;
/*     */   private Location lastLocation;
/*     */   private double fallVelocity;
/*     */   private boolean onBubbleColumnSurface;
/*     */   private boolean bubbleColumnIsDrag;
/*     */   private float bubbleWobbleStrength;
/*     */   private float bubbleWobble;
/*     */   private float lastBubbleWobble;
/*     */   @Nullable
/*     */   private Leashable.LeashData leashData;
/*     */   private final Supplier<Item> itemSupplier;
/*     */   
/*     */   public AbstractBoatEntity(EntityType<? extends AbstractBoatEntity> type, World world, Supplier<Item> itemSupplier) {
/*  89 */     super(type, world); this.paddlePhases = new float[2]; this.interpolator = new PositionInterpolator(this, 3);
/*  90 */     this.itemSupplier = itemSupplier;
/*  91 */     this.intersectionChecked = true;
/*     */   }
/*     */   
/*     */   public void initPosition(double x, double y, double z) {
/*  95 */     setPosition(x, y, z);
/*  96 */     this.lastX = x;
/*  97 */     this.lastY = y;
/*  98 */     this.lastZ = z;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Entity.MoveEffect getMoveEffect() {
/* 103 */     return Entity.MoveEffect.EVENTS;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 108 */     super.initDataTracker(builder);
/* 109 */     builder.add(LEFT_PADDLE_MOVING, Boolean.valueOf(false));
/* 110 */     builder.add(RIGHT_PADDLE_MOVING, Boolean.valueOf(false));
/* 111 */     builder.add(BUBBLE_WOBBLE_TICKS, Integer.valueOf(0));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean collidesWith(Entity other) {
/* 116 */     return canCollide(this, other);
/*     */   }
/*     */   
/*     */   public static boolean canCollide(Entity entity, Entity other) {
/* 120 */     return ((other.isCollidable(entity) || other.isPushable()) && !entity.isConnectedThroughVehicle(other));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isCollidable(@Nullable Entity entity) {
/* 125 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isPushable() {
/* 130 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3d positionInPortal(Direction.Axis portalAxis, BlockLocating.Rectangle portalRect) {
/* 135 */     return LivingEntity.positionInPortal(super.positionInPortal(portalAxis, portalRect));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected Vec3d getPassengerAttachmentPos(Entity passenger, EntityDimensions dimensions, float scaleFactor) {
/* 142 */     float f = getPassengerHorizontalOffset();
/* 143 */     if (getPassengerList().size() > 1) {
/* 144 */       int i = getPassengerList().indexOf(passenger);
/* 145 */       if (i == 0) {
/* 146 */         f = 0.2F;
/*     */       } else {
/* 148 */         f = -0.6F;
/*     */       } 
/*     */       
/* 151 */       if (passenger instanceof AnimalEntity) {
/* 152 */         f += 0.2F;
/*     */       }
/*     */     } 
/*     */     
/* 156 */     return (new Vec3d(0.0D, getPassengerAttachmentY(dimensions), f)).rotateY(-getYaw() * 0.017453292F);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onBubbleColumnSurfaceCollision(boolean drag, BlockPos pos) {
/* 161 */     if (getWorld() instanceof net.minecraft.server.world.ServerWorld) {
/* 162 */       this.onBubbleColumnSurface = true;
/* 163 */       this.bubbleColumnIsDrag = drag;
/* 164 */       if (getBubbleWobbleTicks() == 0) {
/* 165 */         setBubbleWobbleTicks(60);
/*     */       }
/*     */     } 
/*     */     
/* 169 */     if (!isSubmergedInWater() && this.random.nextInt(100) == 0) {
/* 170 */       getWorld().playSoundClient(getX(), getY(), getZ(), getSplashSound(), getSoundCategory(), 1.0F, 0.8F + 0.4F * this.random.nextFloat(), false);
/*     */       
/* 172 */       getWorld().addParticleClient((ParticleEffect)ParticleTypes.SPLASH, getX() + this.random.nextFloat(), getY() + 0.7D, getZ() + this.random.nextFloat(), 0.0D, 0.0D, 0.0D);
/*     */       
/* 174 */       emitGameEvent((RegistryEntry)GameEvent.SPLASH, (Entity)getControllingPassenger());
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void pushAwayFrom(Entity entity) {
/* 180 */     if (entity instanceof AbstractBoatEntity) {
/* 181 */       if ((entity.getBoundingBox()).minY < (getBoundingBox()).maxY) {
/* 182 */         super.pushAwayFrom(entity);
/*     */       }
/* 184 */     } else if ((entity.getBoundingBox()).minY <= (getBoundingBox()).minY) {
/* 185 */       super.pushAwayFrom(entity);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void animateDamage(float yaw) {
/* 191 */     setDamageWobbleSide(-getDamageWobbleSide());
/* 192 */     setDamageWobbleTicks(10);
/* 193 */     setDamageWobbleStrength(getDamageWobbleStrength() * 11.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canHit() {
/* 198 */     return !isRemoved();
/*     */   }
/*     */ 
/*     */   
/*     */   public PositionInterpolator getInterpolator() {
/* 203 */     return this.interpolator;
/*     */   }
/*     */ 
/*     */   
/*     */   public Direction getMovementDirection() {
/* 208 */     return getHorizontalFacing().rotateYClockwise();
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 213 */     this.lastLocation = this.location;
/* 214 */     this.location = checkLocation();
/* 215 */     if (this.location == Location.UNDER_WATER || this.location == Location.UNDER_FLOWING_WATER) {
/*     */ 
/*     */       
/* 218 */       this.ticksUnderwater++;
/*     */     } else {
/*     */       this.ticksUnderwater = 0.0F;
/* 221 */     }  if (!(getWorld()).isClient && this.ticksUnderwater >= 60.0F) {
/* 222 */       removeAllPassengers();
/*     */     }
/*     */     
/* 225 */     if (getDamageWobbleTicks() > 0) {
/* 226 */       setDamageWobbleTicks(getDamageWobbleTicks() - 1);
/*     */     }
/*     */     
/* 229 */     if (getDamageWobbleStrength() > 0.0F) {
/* 230 */       setDamageWobbleStrength(getDamageWobbleStrength() - 1.0F);
/*     */     }
/*     */     
/* 233 */     super.tick();
/* 234 */     this.interpolator.tick();
/* 235 */     if (isLogicalSideForUpdatingMovement()) {
/* 236 */       if (!(getFirstPassenger() instanceof PlayerEntity)) {
/* 237 */         setPaddlesMoving(false, false);
/*     */       }
/*     */       
/* 240 */       updateVelocity();
/* 241 */       if ((getWorld()).isClient) {
/* 242 */         updatePaddles();
/* 243 */         getWorld().sendPacket((Packet)new BoatPaddleStateC2SPacket(isPaddleMoving(0), isPaddleMoving(1)));
/*     */       } 
/*     */       
/* 246 */       move(MovementType.SELF, getVelocity());
/*     */     } else {
/* 248 */       setVelocity(Vec3d.ZERO);
/*     */     } 
/*     */     
/* 251 */     tickBlockCollision();
/* 252 */     tickBlockCollision();
/* 253 */     handleBubbleColumn();
/*     */     
/* 255 */     for (int i = 0; i <= 1; i++) {
/* 256 */       if (isPaddleMoving(i)) {
/* 257 */         if (!isSilent() && (this.paddlePhases[i] % 6.2831855F) <= 0.7853981852531433D && ((this.paddlePhases[i] + 0.3926991F) % 6.2831855F) >= 0.7853981852531433D) {
/*     */ 
/*     */           
/* 260 */           SoundEvent soundEvent = getPaddleSound();
/* 261 */           if (soundEvent != null) {
/* 262 */             Vec3d vec3d = getRotationVec(1.0F);
/* 263 */             double d = (i == 1) ? -vec3d.z : vec3d.z;
/* 264 */             double e = (i == 1) ? vec3d.x : -vec3d.x;
/* 265 */             getWorld().playSound(null, getX() + d, getY(), getZ() + e, soundEvent, getSoundCategory(), 1.0F, 0.8F + 0.4F * this.random.nextFloat());
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 270 */         this.paddlePhases[i] = this.paddlePhases[i] + 0.3926991F;
/*     */       } else {
/* 272 */         this.paddlePhases[i] = 0.0F;
/*     */       } 
/*     */     } 
/*     */     
/* 276 */     List<Entity> list = getWorld().getOtherEntities(this, getBoundingBox().expand(0.20000000298023224D, -0.009999999776482582D, 0.20000000298023224D), EntityPredicates.canBePushedBy(this));
/* 277 */     if (!list.isEmpty()) {
/* 278 */       boolean bl = (!(getWorld()).isClient && !(getControllingPassenger() instanceof PlayerEntity));
/*     */       
/* 280 */       for (Entity entity : list) {
/* 281 */         if (entity.hasPassenger(this))
/* 282 */           continue;  if (bl && 
/* 283 */           getPassengerList().size() < getMaxPassengers() && 
/* 284 */           !entity.hasVehicle() && 
/* 285 */           isSmallerThanBoat(entity) && entity instanceof LivingEntity && !(entity instanceof net.minecraft.entity.mob.WaterCreatureEntity) && !(entity instanceof PlayerEntity) && !(entity instanceof net.minecraft.entity.mob.CreakingEntity)) {
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 290 */           entity.startRiding(this); continue;
/*     */         } 
/* 292 */         pushAwayFrom(entity);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void handleBubbleColumn() {
/* 300 */     if ((getWorld()).isClient) {
/* 301 */       int i = getBubbleWobbleTicks();
/* 302 */       if (i > 0) {
/* 303 */         this.bubbleWobbleStrength += 0.05F;
/*     */       } else {
/* 305 */         this.bubbleWobbleStrength -= 0.1F;
/*     */       } 
/*     */       
/* 308 */       this.bubbleWobbleStrength = MathHelper.clamp(this.bubbleWobbleStrength, 0.0F, 1.0F);
/* 309 */       this.lastBubbleWobble = this.bubbleWobble;
/* 310 */       this.bubbleWobble = 10.0F * (float)Math.sin(0.5D * this.age) * this.bubbleWobbleStrength;
/*     */     } else {
/* 312 */       if (!this.onBubbleColumnSurface) {
/* 313 */         setBubbleWobbleTicks(0);
/*     */       }
/*     */       
/* 316 */       int i = getBubbleWobbleTicks();
/* 317 */       if (i > 0) {
/* 318 */         setBubbleWobbleTicks(--i);
/* 319 */         int j = 60 - i - 1;
/* 320 */         if (j > 0 && i == 0) {
/* 321 */           setBubbleWobbleTicks(0);
/* 322 */           Vec3d vec3d = getVelocity();
/* 323 */           if (this.bubbleColumnIsDrag) {
/* 324 */             setVelocity(vec3d.add(0.0D, -0.7D, 0.0D));
/* 325 */             removeAllPassengers();
/*     */           } else {
/* 327 */             setVelocity(vec3d.x, hasPassenger(passenger -> passenger instanceof PlayerEntity) ? 2.7D : 0.6D, vec3d.z);
/*     */           } 
/*     */         } 
/*     */         
/* 331 */         this.onBubbleColumnSurface = false;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   protected SoundEvent getPaddleSound() {
/* 338 */     switch (checkLocation().ordinal()) { case 0: case 1: case 2: case 3:  }  return 
/*     */ 
/*     */       
/* 341 */       null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPaddlesMoving(boolean left, boolean right) {
/* 346 */     this.dataTracker.set(LEFT_PADDLE_MOVING, Boolean.valueOf(left));
/* 347 */     this.dataTracker.set(RIGHT_PADDLE_MOVING, Boolean.valueOf(right));
/*     */   }
/*     */   
/*     */   public float lerpPaddlePhase(int paddle, float tickProgress) {
/* 351 */     if (isPaddleMoving(paddle))
/* 352 */       return MathHelper.clampedLerp(this.paddlePhases[paddle] - 0.3926991F, this.paddlePhases[paddle], tickProgress); 
/* 353 */     return 0.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Leashable.LeashData getLeashData() {
/* 359 */     return this.leashData;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLeashData(@Nullable Leashable.LeashData leashData) {
/* 364 */     this.leashData = leashData;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3d getLeashOffset() {
/* 369 */     return new Vec3d(0.0D, (0.88F * getHeight()), (0.64F * getWidth()));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canUseQuadLeashAttachmentPoint() {
/* 374 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3d[] getQuadLeashOffsets() {
/* 379 */     return Leashable.createQuadLeashOffsets(this, 0.0D, 0.64D, 0.382D, 0.88D);
/*     */   }
/*     */   
/*     */   private Location checkLocation() {
/* 383 */     Location location = getUnderWaterLocation();
/* 384 */     if (location != null) {
/* 385 */       this.waterLevel = (getBoundingBox()).maxY;
/* 386 */       return location;
/* 387 */     }  if (checkBoatInWater()) {
/* 388 */       return Location.IN_WATER;
/*     */     }
/* 390 */     float f = getNearbySlipperiness();
/* 391 */     if (f > 0.0F) {
/* 392 */       this.nearbySlipperiness = f;
/* 393 */       return Location.ON_LAND;
/*     */     } 
/* 395 */     return Location.IN_AIR;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getWaterHeightBelow() {
/* 401 */     Box box = getBoundingBox();
/* 402 */     int i = MathHelper.floor(box.minX);
/* 403 */     int j = MathHelper.ceil(box.maxX);
/* 404 */     int k = MathHelper.floor(box.maxY);
/* 405 */     int l = MathHelper.ceil(box.maxY - this.fallVelocity);
/* 406 */     int m = MathHelper.floor(box.minZ);
/* 407 */     int n = MathHelper.ceil(box.maxZ);
/* 408 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */     
/*     */     int o;
/* 411 */     label24: for (o = k; o < l; o++) {
/* 412 */       float f = 0.0F;
/*     */       
/* 414 */       for (int p = i; p < j; p++) {
/* 415 */         for (int q = m; q < n; q++) {
/* 416 */           mutable.set(p, o, q);
/* 417 */           FluidState fluidState = getWorld().getFluidState((BlockPos)mutable);
/* 418 */           if (fluidState.isIn(FluidTags.WATER)) {
/* 419 */             f = Math.max(f, fluidState.getHeight((BlockView)getWorld(), (BlockPos)mutable));
/*     */           }
/*     */           
/* 422 */           if (f >= 1.0F) {
/*     */             continue label24;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 428 */       if (f < 1.0F) {
/* 429 */         return mutable.getY() + f;
/*     */       }
/*     */     } 
/*     */     
/* 433 */     return (l + 1);
/*     */   }
/*     */   
/*     */   public float getNearbySlipperiness() {
/* 437 */     Box box = getBoundingBox();
/* 438 */     Box box2 = new Box(box.minX, box.minY - 0.001D, box.minZ, box.maxX, box.minY, box.maxZ);
/* 439 */     int i = MathHelper.floor(box2.minX) - 1;
/* 440 */     int j = MathHelper.ceil(box2.maxX) + 1;
/* 441 */     int k = MathHelper.floor(box2.minY) - 1;
/* 442 */     int l = MathHelper.ceil(box2.maxY) + 1;
/* 443 */     int m = MathHelper.floor(box2.minZ) - 1;
/* 444 */     int n = MathHelper.ceil(box2.maxZ) + 1;
/* 445 */     VoxelShape voxelShape = VoxelShapes.cuboid(box2);
/* 446 */     float f = 0.0F;
/* 447 */     int o = 0;
/* 448 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */     
/* 450 */     for (int p = i; p < j; p++) {
/* 451 */       for (int q = m; q < n; q++) {
/* 452 */         int r = ((p == i || p == j - 1) ? 1 : 0) + ((q == m || q == n - 1) ? 1 : 0);
/* 453 */         if (r != 2) {
/* 454 */           for (int s = k; s < l; s++) {
/* 455 */             if (r <= 0 || (s != k && s != l - 1)) {
/* 456 */               mutable.set(p, s, q);
/* 457 */               BlockState blockState = getWorld().getBlockState((BlockPos)mutable);
/* 458 */               if (!(blockState.getBlock() instanceof net.minecraft.block.LilyPadBlock) && 
/* 459 */                 VoxelShapes.matchesAnywhere(blockState.getCollisionShape((BlockView)getWorld(), (BlockPos)mutable).offset((Vec3i)mutable), voxelShape, BooleanBiFunction.AND)) {
/* 460 */                 f += blockState.getBlock().getSlipperiness();
/* 461 */                 o++;
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 469 */     return f / o;
/*     */   }
/*     */   private boolean checkBoatInWater() {
/*     */     int i1;
/* 473 */     Box box = getBoundingBox();
/* 474 */     int i = MathHelper.floor(box.minX);
/* 475 */     int j = MathHelper.ceil(box.maxX);
/* 476 */     int k = MathHelper.floor(box.minY);
/* 477 */     int l = MathHelper.ceil(box.minY + 0.001D);
/* 478 */     int m = MathHelper.floor(box.minZ);
/* 479 */     int n = MathHelper.ceil(box.maxZ);
/* 480 */     boolean bl = false;
/* 481 */     this.waterLevel = -1.7976931348623157E308D;
/* 482 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */     
/* 484 */     for (int o = i; o < j; o++) {
/* 485 */       for (int p = k; p < l; p++) {
/* 486 */         for (int q = m; q < n; q++) {
/* 487 */           mutable.set(o, p, q);
/* 488 */           FluidState fluidState = getWorld().getFluidState((BlockPos)mutable);
/* 489 */           if (fluidState.isIn(FluidTags.WATER)) {
/* 490 */             float f = p + fluidState.getHeight((BlockView)getWorld(), (BlockPos)mutable);
/* 491 */             this.waterLevel = Math.max(f, this.waterLevel);
/* 492 */             i1 = bl | ((box.minY < f) ? 1 : 0);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 498 */     return i1;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private Location getUnderWaterLocation() {
/* 503 */     Box box = getBoundingBox();
/* 504 */     double d = box.maxY + 0.001D;
/* 505 */     int i = MathHelper.floor(box.minX);
/* 506 */     int j = MathHelper.ceil(box.maxX);
/* 507 */     int k = MathHelper.floor(box.maxY);
/* 508 */     int l = MathHelper.ceil(d);
/* 509 */     int m = MathHelper.floor(box.minZ);
/* 510 */     int n = MathHelper.ceil(box.maxZ);
/* 511 */     boolean bl = false;
/* 512 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */     
/* 514 */     for (int o = i; o < j; o++) {
/* 515 */       for (int p = k; p < l; p++) {
/* 516 */         for (int q = m; q < n; q++) {
/* 517 */           mutable.set(o, p, q);
/* 518 */           FluidState fluidState = getWorld().getFluidState((BlockPos)mutable);
/* 519 */           if (fluidState.isIn(FluidTags.WATER) && d < (mutable.getY() + fluidState.getHeight((BlockView)getWorld(), (BlockPos)mutable)))
/* 520 */             if (fluidState.isStill()) {
/*     */ 
/*     */ 
/*     */               
/* 524 */               bl = true;
/*     */             } else {
/*     */               return Location.UNDER_FLOWING_WATER;
/*     */             }  
/*     */         } 
/*     */       } 
/* 530 */     }  return bl ? Location.UNDER_WATER : null;
/*     */   }
/*     */ 
/*     */   
/*     */   protected double getGravity() {
/* 535 */     return 0.04D;
/*     */   }
/*     */   
/*     */   private void updateVelocity() {
/* 539 */     double d = -getFinalGravity();
/* 540 */     double e = 0.0D;
/* 541 */     float f = 0.05F;
/* 542 */     if (this.lastLocation == Location.IN_AIR && this.location != Location.IN_AIR && this.location != Location.ON_LAND) {
/*     */ 
/*     */       
/* 545 */       this.waterLevel = getBodyY(1.0D);
/* 546 */       double g = (getWaterHeightBelow() - getHeight()) + 0.101D;
/* 547 */       if (getWorld().isSpaceEmpty(this, getBoundingBox().offset(0.0D, g - getY(), 0.0D))) {
/* 548 */         setPosition(getX(), g, getZ());
/* 549 */         setVelocity(getVelocity().multiply(1.0D, 0.0D, 1.0D));
/* 550 */         this.fallVelocity = 0.0D;
/*     */       } 
/*     */       
/* 553 */       this.location = Location.IN_WATER;
/*     */     } else {
/* 555 */       if (this.location == Location.IN_WATER) {
/* 556 */         e = (this.waterLevel - getY()) / getHeight();
/* 557 */         f = 0.9F;
/* 558 */       } else if (this.location == Location.UNDER_FLOWING_WATER) {
/* 559 */         d = -7.0E-4D;
/* 560 */         f = 0.9F;
/* 561 */       } else if (this.location == Location.UNDER_WATER) {
/* 562 */         e = 0.009999999776482582D;
/* 563 */         f = 0.45F;
/* 564 */       } else if (this.location == Location.IN_AIR) {
/* 565 */         f = 0.9F;
/* 566 */       } else if (this.location == Location.ON_LAND) {
/* 567 */         f = this.nearbySlipperiness;
/* 568 */         if (getControllingPassenger() instanceof PlayerEntity) {
/* 569 */           this.nearbySlipperiness /= 2.0F;
/*     */         }
/*     */       } 
/*     */       
/* 573 */       Vec3d vec3d = getVelocity();
/* 574 */       setVelocity(vec3d.x * f, vec3d.y + d, vec3d.z * f);
/* 575 */       this.yawVelocity *= f;
/* 576 */       if (e > 0.0D) {
/* 577 */         Vec3d vec3d2 = getVelocity();
/* 578 */         setVelocity(vec3d2.x, (vec3d2.y + e * getGravity() / 0.65D) * 0.75D, vec3d2.z);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void updatePaddles() {
/* 584 */     if (!hasPassengers())
/* 585 */       return;  float f = 0.0F;
/* 586 */     if (this.pressingLeft) {
/* 587 */       this.yawVelocity--;
/*     */     }
/*     */     
/* 590 */     if (this.pressingRight) {
/* 591 */       this.yawVelocity++;
/*     */     }
/*     */     
/* 594 */     if (this.pressingRight != this.pressingLeft && !this.pressingForward && !this.pressingBack) {
/* 595 */       f += 0.005F;
/*     */     }
/*     */     
/* 598 */     setYaw(getYaw() + this.yawVelocity);
/* 599 */     if (this.pressingForward) {
/* 600 */       f += 0.04F;
/*     */     }
/*     */     
/* 603 */     if (this.pressingBack) {
/* 604 */       f -= 0.005F;
/*     */     }
/*     */ 
/*     */     
/* 608 */     setVelocity(getVelocity().add((MathHelper.sin(-getYaw() * 0.017453292F) * f), 0.0D, (MathHelper.cos(getYaw() * 0.017453292F) * f)));
/*     */     
/* 610 */     setPaddlesMoving(((this.pressingRight && !this.pressingLeft) || this.pressingForward), ((this.pressingLeft && !this.pressingRight) || this.pressingForward));
/*     */   }
/*     */ 
/*     */   
/*     */   protected float getPassengerHorizontalOffset() {
/* 615 */     return 0.0F;
/*     */   }
/*     */   
/*     */   public boolean isSmallerThanBoat(Entity entity) {
/* 619 */     return (entity.getWidth() < getWidth());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void updatePassengerPosition(Entity passenger, Entity.PositionUpdater positionUpdater) {
/* 624 */     super.updatePassengerPosition(passenger, positionUpdater);
/* 625 */     if (passenger.getType().isIn(EntityTypeTags.CAN_TURN_IN_BOATS))
/* 626 */       return;  passenger.setYaw(passenger.getYaw() + this.yawVelocity);
/* 627 */     passenger.setHeadYaw(passenger.getHeadYaw() + this.yawVelocity);
/* 628 */     clampPassengerYaw(passenger);
/* 629 */     if (passenger instanceof AnimalEntity && getPassengerList().size() == getMaxPassengers()) {
/* 630 */       int i = (passenger.getId() % 2 == 0) ? 90 : 270;
/* 631 */       passenger.setBodyYaw(((AnimalEntity)passenger).bodyYaw + i);
/* 632 */       passenger.setHeadYaw(passenger.getHeadYaw() + i);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3d updatePassengerForDismount(LivingEntity passenger) {
/* 639 */     Vec3d vec3d = getPassengerDismountOffset((getWidth() * MathHelper.SQUARE_ROOT_OF_TWO), passenger.getWidth(), passenger.getYaw());
/* 640 */     double d = getX() + vec3d.x;
/* 641 */     double e = getZ() + vec3d.z;
/* 642 */     BlockPos blockPos = BlockPos.ofFloored(d, (getBoundingBox()).maxY, e);
/* 643 */     BlockPos blockPos2 = blockPos.down();
/* 644 */     if (!getWorld().isWater(blockPos2)) {
/* 645 */       List<Vec3d> list = Lists.newArrayList();
/* 646 */       double f = getWorld().getDismountHeight(blockPos);
/* 647 */       if (Dismounting.canDismountInBlock(f)) {
/* 648 */         list.add(new Vec3d(d, blockPos.getY() + f, e));
/*     */       }
/*     */       
/* 651 */       double g = getWorld().getDismountHeight(blockPos2);
/* 652 */       if (Dismounting.canDismountInBlock(g)) {
/* 653 */         list.add(new Vec3d(d, blockPos2.getY() + g, e));
/*     */       }
/*     */       
/* 656 */       for (UnmodifiableIterator<EntityPose> unmodifiableIterator = passenger.getPoses().iterator(); unmodifiableIterator.hasNext(); ) { EntityPose entityPose = unmodifiableIterator.next();
/* 657 */         for (Vec3d vec3d2 : list) {
/* 658 */           if (Dismounting.canPlaceEntityAt((CollisionView)getWorld(), vec3d2, passenger, entityPose)) {
/* 659 */             passenger.setPose(entityPose);
/* 660 */             return vec3d2;
/*     */           } 
/*     */         }  }
/*     */     
/*     */     } 
/*     */     
/* 666 */     return super.updatePassengerForDismount(passenger);
/*     */   }
/*     */   
/*     */   protected void clampPassengerYaw(Entity passenger) {
/* 670 */     passenger.setBodyYaw(getYaw());
/* 671 */     float f = MathHelper.wrapDegrees(passenger.getYaw() - getYaw());
/* 672 */     float g = MathHelper.clamp(f, -105.0F, 105.0F);
/* 673 */     passenger.lastYaw += g - f;
/* 674 */     passenger.setYaw(passenger.getYaw() + g - f);
/* 675 */     passenger.setHeadYaw(passenger.getYaw());
/*     */   }
/*     */ 
/*     */   
/*     */   public void onPassengerLookAround(Entity passenger) {
/* 680 */     clampPassengerYaw(passenger);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 685 */     writeLeashData(view, this.leashData);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 690 */     readLeashData(view);
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult interact(PlayerEntity player, Hand hand) {
/* 695 */     ActionResult actionResult = super.interact(player, hand);
/* 696 */     if (actionResult != ActionResult.PASS) {
/* 697 */       return actionResult;
/*     */     }
/* 699 */     if (!player.shouldCancelInteraction() && this.ticksUnderwater < 60.0F && ((getWorld()).isClient || player.startRiding(this)))
/*     */     {
/* 701 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     }
/*     */     return (ActionResult)ActionResult.PASS;
/*     */   }
/*     */   
/*     */   public void remove(Entity.RemovalReason reason) {
/* 707 */     if (!(getWorld()).isClient && reason.shouldDestroy() && isLeashed()) {
/* 708 */       detachLeash();
/*     */     }
/*     */     
/* 711 */     super.remove(reason);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void fall(double heightDifference, boolean onGround, BlockState state, BlockPos landedPosition) {
/* 716 */     this.fallVelocity = (getVelocity()).y;
/* 717 */     if (hasVehicle())
/* 718 */       return;  if (onGround) {
/* 719 */       onLanding();
/* 720 */     } else if (!getWorld().getFluidState(getBlockPos().down()).isIn(FluidTags.WATER) && heightDifference < 0.0D) {
/* 721 */       this.fallDistance -= (float)heightDifference;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isPaddleMoving(int paddle) {
/* 727 */     return (((Boolean)this.dataTracker.get((paddle == 0) ? LEFT_PADDLE_MOVING : RIGHT_PADDLE_MOVING)).booleanValue() && getControllingPassenger() != null);
/*     */   }
/*     */   
/*     */   private void setBubbleWobbleTicks(int bubbleWobbleTicks) {
/* 731 */     this.dataTracker.set(BUBBLE_WOBBLE_TICKS, Integer.valueOf(bubbleWobbleTicks));
/*     */   }
/*     */   
/*     */   private int getBubbleWobbleTicks() {
/* 735 */     return ((Integer)this.dataTracker.get(BUBBLE_WOBBLE_TICKS)).intValue();
/*     */   }
/*     */   
/*     */   public float lerpBubbleWobble(float tickProgress) {
/* 739 */     return MathHelper.lerp(tickProgress, this.lastBubbleWobble, this.bubbleWobble);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canAddPassenger(Entity passenger) {
/* 744 */     return (getPassengerList().size() < getMaxPassengers() && !isSubmergedIn(FluidTags.WATER));
/*     */   }
/*     */   
/*     */   protected int getMaxPassengers() {
/* 748 */     return 2;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public LivingEntity getControllingPassenger() {
/* 754 */     Entity entity = getFirstPassenger(); LivingEntity livingEntity = (LivingEntity)entity; return (entity instanceof LivingEntity) ? livingEntity : super.getControllingPassenger();
/*     */   }
/*     */   
/*     */   public void setInputs(boolean pressingLeft, boolean pressingRight, boolean pressingForward, boolean pressingBack) {
/* 758 */     this.pressingLeft = pressingLeft;
/* 759 */     this.pressingRight = pressingRight;
/* 760 */     this.pressingForward = pressingForward;
/* 761 */     this.pressingBack = pressingBack;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isSubmergedInWater() {
/* 766 */     return (this.location == Location.UNDER_WATER || this.location == Location.UNDER_FLOWING_WATER);
/*     */   }
/*     */ 
/*     */   
/*     */   protected final Item asItem() {
/* 771 */     return this.itemSupplier.get();
/*     */   }
/*     */ 
/*     */   
/*     */   public final ItemStack getPickBlockStack() {
/* 776 */     return new ItemStack((ItemConvertible)this.itemSupplier.get());
/*     */   }
/*     */   
/*     */   protected abstract double getPassengerAttachmentY(EntityDimensions paramEntityDimensions);
/*     */   
/*     */   public enum Location {
/*     */     IN_WATER, UNDER_WATER, UNDER_FLOWING_WATER, ON_LAND, IN_AIR;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\vehicle\AbstractBoatEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */