/*     */ package net.minecraft.entity.vehicle;
/*     */ import com.mojang.datafixers.util.Function5;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import net.minecraft.block.AbstractRailBlock;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.PoweredRailBlock;
/*     */ import net.minecraft.block.enums.RailShape;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.MovementType;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.predicate.entity.EntityPredicates;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class ExperimentalMinecartController extends MinecartController {
/*     */   public static final int REFRESH_FREQUENCY = 3;
/*     */   public static final double field_52528 = 0.1D;
/*     */   public static final double field_53756 = 0.005D;
/*     */   @Nullable
/*     */   private InterpolatedStep lastReturnedInterpolatedStep;
/*     */   private int lastQueriedTicksToNextRefresh;
/*     */   private float lastQueriedTickProgress;
/*     */   private int ticksToNextRefresh;
/*     */   public final List<Step> stagingLerpSteps;
/*     */   public final List<Step> currentLerpSteps;
/*     */   public double totalWeight;
/*     */   public Step initialStep;
/*     */   
/*     */   public ExperimentalMinecartController(AbstractMinecartEntity abstractMinecartEntity) {
/*  44 */     super(abstractMinecartEntity); this.ticksToNextRefresh = 0; this.stagingLerpSteps = new LinkedList<>(); this.currentLerpSteps = new LinkedList<>(); this.totalWeight = 0.0D; this.initialStep = Step.ZERO;
/*     */   }
/*     */   
/*     */   public void tick() {
/*     */     ServerWorld serverWorld;
/*  49 */     World world = getWorld(); if (world instanceof ServerWorld) { serverWorld = (ServerWorld)world;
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
/*  60 */       tickClient();
/*  61 */       boolean bl = AbstractRailBlock.isRail(getWorld().getBlockState(this.minecart.getRailOrMinecartPos()));
/*  62 */       this.minecart.setOnRail(bl); return; }
/*     */      BlockPos blockPos = this.minecart.getRailOrMinecartPos(); BlockState blockState = getWorld().getBlockState(blockPos); if (this.minecart.isFirstUpdate()) {
/*     */       this.minecart.setOnRail(AbstractRailBlock.isRail(blockState)); adjustToRail(blockPos, blockState, true);
/*     */     } 
/*     */     this.minecart.applyGravity();
/*  67 */     this.minecart.moveOnRail(serverWorld); } private void tickClient() { if (--this.ticksToNextRefresh <= 0) {
/*  68 */       setInitialStep();
/*  69 */       this.currentLerpSteps.clear();
/*  70 */       if (!this.stagingLerpSteps.isEmpty()) {
/*  71 */         this.currentLerpSteps.addAll(this.stagingLerpSteps);
/*  72 */         this.stagingLerpSteps.clear();
/*  73 */         this.totalWeight = 0.0D;
/*     */         
/*  75 */         for (Step step : this.currentLerpSteps) {
/*  76 */           this.totalWeight += step.weight;
/*     */         }
/*     */         
/*  79 */         this.ticksToNextRefresh = (this.totalWeight == 0.0D) ? 0 : 3;
/*     */       } 
/*     */     } 
/*     */     
/*  83 */     if (hasCurrentLerpSteps()) {
/*  84 */       setPos(getLerpedPosition(1.0F));
/*  85 */       setVelocity(getLerpedVelocity(1.0F));
/*  86 */       setPitch(getLerpedPitch(1.0F));
/*  87 */       setYaw(getLerpedYaw(1.0F));
/*     */     }  }
/*     */ 
/*     */   
/*     */   public void setInitialStep() {
/*  92 */     this.initialStep = new Step(getPos(), getVelocity(), getYaw(), getPitch(), 0.0F);
/*     */   }
/*     */   
/*     */   public boolean hasCurrentLerpSteps() {
/*  96 */     return !this.currentLerpSteps.isEmpty();
/*     */   }
/*     */   
/*     */   public float getLerpedPitch(float tickProgress) {
/* 100 */     InterpolatedStep interpolatedStep = getLerpedStep(tickProgress);
/* 101 */     return MathHelper.lerpAngleDegrees(interpolatedStep.partialTicksInStep, interpolatedStep.previousStep.xRot, interpolatedStep.currentStep.xRot);
/*     */   }
/*     */   
/*     */   public float getLerpedYaw(float tickProgress) {
/* 105 */     InterpolatedStep interpolatedStep = getLerpedStep(tickProgress);
/* 106 */     return MathHelper.lerpAngleDegrees(interpolatedStep.partialTicksInStep, interpolatedStep.previousStep.yRot, interpolatedStep.currentStep.yRot);
/*     */   }
/*     */   
/*     */   public Vec3d getLerpedPosition(float tickProgress) {
/* 110 */     InterpolatedStep interpolatedStep = getLerpedStep(tickProgress);
/* 111 */     return MathHelper.lerp(interpolatedStep.partialTicksInStep, interpolatedStep.previousStep.position, interpolatedStep.currentStep.position);
/*     */   }
/*     */   
/*     */   public Vec3d getLerpedVelocity(float tickProgress) {
/* 115 */     InterpolatedStep interpolatedStep = getLerpedStep(tickProgress);
/* 116 */     return MathHelper.lerp(interpolatedStep.partialTicksInStep, interpolatedStep.previousStep.movement, interpolatedStep.currentStep.movement);
/*     */   }
/*     */   
/*     */   private InterpolatedStep getLerpedStep(float tickProgress) {
/* 120 */     if (tickProgress == this.lastQueriedTickProgress && this.ticksToNextRefresh == this.lastQueriedTicksToNextRefresh && this.lastReturnedInterpolatedStep != null)
/*     */     {
/*     */       
/* 123 */       return this.lastReturnedInterpolatedStep;
/*     */     }
/* 125 */     float f = ((3 - this.ticksToNextRefresh) + tickProgress) / 3.0F;
/* 126 */     float g = 0.0F;
/* 127 */     float h = 1.0F;
/* 128 */     boolean bl = false;
/*     */     
/*     */     int i;
/* 131 */     for (i = 0; i < this.currentLerpSteps.size(); i++) {
/* 132 */       float j = ((Step)this.currentLerpSteps.get(i)).weight;
/* 133 */       if (j > 0.0F) {
/* 134 */         g += j;
/* 135 */         if (g >= this.totalWeight * f) {
/* 136 */           float k = g - j;
/* 137 */           h = (float)((f * this.totalWeight - k) / j);
/* 138 */           bl = true;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } 
/* 144 */     if (!bl) {
/* 145 */       i = this.currentLerpSteps.size() - 1;
/*     */     }
/*     */     
/* 148 */     Step step = this.currentLerpSteps.get(i);
/* 149 */     Step step2 = (i > 0) ? this.currentLerpSteps.get(i - 1) : this.initialStep;
/* 150 */     this.lastReturnedInterpolatedStep = new InterpolatedStep(h, step, step2);
/* 151 */     this.lastQueriedTicksToNextRefresh = this.ticksToNextRefresh;
/* 152 */     this.lastQueriedTickProgress = tickProgress;
/* 153 */     return this.lastReturnedInterpolatedStep;
/*     */   }
/*     */   
/*     */   public void adjustToRail(BlockPos pos, BlockState blockState, boolean ignoreWeight) {
/*     */     Vec3d vec3d10;
/* 158 */     if (!AbstractRailBlock.isRail(blockState))
/* 159 */       return;  RailShape railShape = (RailShape)blockState.get(((AbstractRailBlock)blockState.getBlock()).getShapeProperty());
/* 160 */     Pair<Vec3i, Vec3i> pair = AbstractMinecartEntity.getAdjacentRailPositionsByShape(railShape);
/* 161 */     Vec3d vec3d = (new Vec3d((Vec3i)pair.getFirst())).multiply(0.5D);
/* 162 */     Vec3d vec3d2 = (new Vec3d((Vec3i)pair.getSecond())).multiply(0.5D);
/* 163 */     Vec3d vec3d3 = vec3d.getHorizontal();
/* 164 */     Vec3d vec3d4 = vec3d2.getHorizontal();
/* 165 */     if ((getVelocity().length() > 9.999999747378752E-6D && getVelocity().dotProduct(vec3d3) < getVelocity().dotProduct(vec3d4)) || 
/* 166 */       ascends(vec3d4, railShape)) {
/* 167 */       Vec3d vec3d5 = vec3d3;
/* 168 */       vec3d3 = vec3d4;
/* 169 */       vec3d4 = vec3d5;
/*     */     } 
/*     */     
/* 172 */     float f = 180.0F - (float)(Math.atan2(vec3d3.z, vec3d3.x) * 180.0D / Math.PI);
/* 173 */     f += this.minecart.isYawFlipped() ? 180.0F : 0.0F;
/* 174 */     Vec3d vec3d6 = getPos();
/* 175 */     boolean bl = (vec3d.getX() != vec3d2.getX() && vec3d.getZ() != vec3d2.getZ());
/*     */     
/* 177 */     if (bl) {
/* 178 */       Vec3d vec3d1 = vec3d2.subtract(vec3d);
/* 179 */       Vec3d vec3d8 = vec3d6.subtract(pos.toBottomCenterPos()).subtract(vec3d);
/* 180 */       Vec3d vec3d9 = vec3d1.multiply(vec3d1.dotProduct(vec3d8) / vec3d1.dotProduct(vec3d1));
/* 181 */       vec3d10 = pos.toBottomCenterPos().add(vec3d).add(vec3d9);
/* 182 */       f = 180.0F - (float)(Math.atan2(vec3d9.z, vec3d9.x) * 180.0D / Math.PI);
/* 183 */       f += this.minecart.isYawFlipped() ? 180.0F : 0.0F;
/*     */     } else {
/* 185 */       boolean bl2 = ((vec3d.subtract(vec3d2)).x != 0.0D);
/* 186 */       boolean bl3 = ((vec3d.subtract(vec3d2)).z != 0.0D);
/* 187 */       vec3d10 = new Vec3d(bl3 ? (pos.toCenterPos()).x : vec3d6.x, pos.getY(), bl2 ? (pos.toCenterPos()).z : vec3d6.z);
/*     */     } 
/*     */     
/* 190 */     Vec3d vec3d7 = vec3d10.subtract(vec3d6);
/* 191 */     setPos(vec3d6.add(vec3d7));
/* 192 */     float g = 0.0F;
/* 193 */     boolean bl4 = (vec3d.getY() != vec3d2.getY());
/* 194 */     if (bl4) {
/* 195 */       Vec3d vec3d11 = pos.toBottomCenterPos().add(vec3d4);
/* 196 */       double d = vec3d11.distanceTo(getPos());
/* 197 */       setPos(getPos().add(0.0D, d + 0.1D, 0.0D));
/* 198 */       g = this.minecart.isYawFlipped() ? 45.0F : -45.0F;
/*     */     } else {
/* 200 */       setPos(getPos().add(0.0D, 0.1D, 0.0D));
/*     */     } 
/*     */     
/* 203 */     setAngles(f, g);
/* 204 */     double e = vec3d6.distanceTo(getPos());
/* 205 */     if (e > 0.0D)
/*     */     {
/* 207 */       this.stagingLerpSteps.add(new Step(getPos(), getVelocity(), getYaw(), getPitch(), ignoreWeight ? 0.0F : (float)e));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void setAngles(float yaw, float pitch) {
/* 213 */     double d = Math.abs(yaw - getYaw());
/* 214 */     if (d >= 175.0D && d <= 185.0D) {
/* 215 */       this.minecart.setYawFlipped(!this.minecart.isYawFlipped());
/* 216 */       yaw -= 180.0F;
/* 217 */       pitch *= -1.0F;
/*     */     } 
/*     */     
/* 220 */     pitch = Math.clamp(pitch, -45.0F, 45.0F);
/* 221 */     setPitch(pitch % 360.0F);
/* 222 */     setYaw(yaw % 360.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public void moveOnRail(ServerWorld world) {
/* 227 */     MoveIteration moveIteration = new MoveIteration();
/* 228 */     for (; moveIteration.shouldContinue() && this.minecart.isAlive(); 
/* 229 */       moveIteration.initial = false) {
/*     */       
/* 231 */       Vec3d vec3d = getVelocity();
/* 232 */       BlockPos blockPos = this.minecart.getRailOrMinecartPos();
/* 233 */       BlockState blockState = getWorld().getBlockState(blockPos);
/* 234 */       boolean bl = AbstractRailBlock.isRail(blockState);
/* 235 */       if (this.minecart.isOnRail() != bl) {
/* 236 */         this.minecart.setOnRail(bl);
/* 237 */         adjustToRail(blockPos, blockState, false);
/*     */       } 
/*     */       
/* 240 */       if (bl) {
/* 241 */         this.minecart.onLanding();
/* 242 */         this.minecart.resetPosition();
/* 243 */         if (blockState.isOf(Blocks.ACTIVATOR_RAIL)) {
/* 244 */           this.minecart.onActivatorRail(blockPos.getX(), blockPos.getY(), blockPos.getZ(), ((Boolean)blockState.get((Property)PoweredRailBlock.POWERED)).booleanValue());
/*     */         }
/*     */         
/* 247 */         RailShape railShape = (RailShape)blockState.get(((AbstractRailBlock)blockState.getBlock()).getShapeProperty());
/* 248 */         Vec3d vec3d1 = calcNewHorizontalVelocity(world, vec3d.getHorizontal(), moveIteration, blockPos, blockState, railShape);
/* 249 */         if (moveIteration.initial) {
/* 250 */           moveIteration.remainingMovement = vec3d1.horizontalLength();
/*     */         } else {
/* 252 */           moveIteration.remainingMovement += vec3d1.horizontalLength() - vec3d.horizontalLength();
/*     */         } 
/*     */         
/* 255 */         setVelocity(vec3d1);
/* 256 */         moveIteration.remainingMovement = this.minecart.moveAlongTrack(blockPos, railShape, moveIteration.remainingMovement);
/*     */       } else {
/* 258 */         this.minecart.moveOffRail(world);
/* 259 */         moveIteration.remainingMovement = 0.0D;
/*     */       } 
/*     */       
/* 262 */       Vec3d vec3d3 = getPos();
/* 263 */       Vec3d vec3d2 = vec3d3.subtract(this.minecart.getLastRenderPos());
/* 264 */       double d = vec3d2.length();
/* 265 */       if (d > 9.999999747378752E-6D) {
/* 266 */         if (vec3d2.horizontalLengthSquared() > 9.999999747378752E-6D) {
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 271 */           float f = 180.0F - (float)(Math.atan2(vec3d2.z, vec3d2.x) * 180.0D / Math.PI);
/* 272 */           float g = (this.minecart.isOnGround() && !this.minecart.isOnRail()) ? 0.0F : (90.0F - (float)(Math.atan2(vec3d2.horizontalLength(), vec3d2.y) * 180.0D / Math.PI));
/*     */ 
/*     */           
/* 275 */           f += this.minecart.isYawFlipped() ? 180.0F : 0.0F;
/* 276 */           g *= this.minecart.isYawFlipped() ? -1.0F : 1.0F;
/* 277 */           setAngles(f, g);
/*     */         } else if (!this.minecart.isOnRail()) {
/*     */           setPitch(this.minecart.isOnGround() ? 0.0F : MathHelper.lerpAngleDegrees(0.2F, getPitch(), 0.0F));
/*     */         } 
/* 281 */         this.stagingLerpSteps.add(new Step(vec3d3, getVelocity(), getYaw(), getPitch(), (float)Math.min(d, getMaxSpeed(world))));
/* 282 */       } else if (vec3d.horizontalLengthSquared() > 0.0D) {
/* 283 */         this.stagingLerpSteps.add(new Step(vec3d3, getVelocity(), getYaw(), getPitch(), 1.0F));
/*     */       } 
/*     */       
/* 286 */       if (d > 9.999999747378752E-6D || moveIteration.initial) {
/* 287 */         this.minecart.tickBlockCollision();
/* 288 */         this.minecart.tickBlockCollision();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private Vec3d calcNewHorizontalVelocity(ServerWorld world, Vec3d horizontalVelocity, MoveIteration iteration, BlockPos pos, BlockState railState, RailShape railShape) {
/* 296 */     Vec3d vec3d = horizontalVelocity;
/* 297 */     if (!iteration.slopeVelocityApplied) {
/* 298 */       Vec3d vec3d2 = applySlopeVelocity(vec3d, railShape);
/* 299 */       if (vec3d2.horizontalLengthSquared() != vec3d.horizontalLengthSquared()) {
/* 300 */         iteration.slopeVelocityApplied = true;
/* 301 */         vec3d = vec3d2;
/*     */       } 
/*     */     } 
/*     */     
/* 305 */     if (iteration.initial) {
/* 306 */       Vec3d vec3d2 = applyInitialVelocity(vec3d);
/* 307 */       if (vec3d2.horizontalLengthSquared() != vec3d.horizontalLengthSquared()) {
/* 308 */         iteration.decelerated = true;
/* 309 */         vec3d = vec3d2;
/*     */       } 
/*     */     } 
/*     */     
/* 313 */     if (!iteration.decelerated) {
/* 314 */       Vec3d vec3d2 = decelerateFromPoweredRail(vec3d, railState);
/* 315 */       if (vec3d2.horizontalLengthSquared() != vec3d.horizontalLengthSquared()) {
/* 316 */         iteration.decelerated = true;
/* 317 */         vec3d = vec3d2;
/*     */       } 
/*     */     } 
/*     */     
/* 321 */     if (iteration.initial) {
/* 322 */       vec3d = this.minecart.applySlowdown(vec3d);
/* 323 */       if (vec3d.lengthSquared() > 0.0D) {
/* 324 */         double d = Math.min(vec3d.length(), this.minecart.getMaxSpeed(world));
/* 325 */         vec3d = vec3d.normalize().multiply(d);
/*     */       } 
/*     */     } 
/*     */     
/* 329 */     if (!iteration.accelerated) {
/* 330 */       Vec3d vec3d2 = accelerateFromPoweredRail(vec3d, pos, railState);
/* 331 */       if (vec3d2.horizontalLengthSquared() != vec3d.horizontalLengthSquared()) {
/* 332 */         iteration.accelerated = true;
/* 333 */         vec3d = vec3d2;
/*     */       } 
/*     */     } 
/*     */     
/* 337 */     return vec3d;
/*     */   }
/*     */   
/*     */   private Vec3d applySlopeVelocity(Vec3d horizontalVelocity, RailShape railShape) {
/* 341 */     double d = Math.max(0.0078125D, horizontalVelocity.horizontalLength() * 0.02D);
/* 342 */     if (this.minecart.isTouchingWater()) {
/* 343 */       d *= 0.2D;
/*     */     }
/* 345 */     switch (null.field_52538[railShape.ordinal()]) { case 1: case 2: case 3: case 4:  }  return 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 350 */       horizontalVelocity;
/*     */   }
/*     */   
/*     */   private Vec3d applyInitialVelocity(Vec3d horizontalVelocity) {
/*     */     ServerPlayerEntity serverPlayerEntity;
/* 355 */     Entity entity = this.minecart.getFirstPassenger(); if (entity instanceof ServerPlayerEntity) { serverPlayerEntity = (ServerPlayerEntity)entity;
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
/* 367 */       return horizontalVelocity; }
/*     */      Vec3d vec3d = serverPlayerEntity.getInputVelocityForMinecart(); if (vec3d.lengthSquared() > 0.0D) {
/*     */       Vec3d vec3d2 = vec3d.normalize(); double d = horizontalVelocity.horizontalLengthSquared(); if (vec3d2.lengthSquared() > 0.0D && d < 0.01D)
/*     */         return horizontalVelocity.add((new Vec3d(vec3d2.x, 0.0D, vec3d2.z)).normalize().multiply(0.001D)); 
/*     */     } 
/* 372 */     return horizontalVelocity; } private Vec3d decelerateFromPoweredRail(Vec3d velocity, BlockState railState) { if (!railState.isOf(Blocks.POWERED_RAIL) || ((Boolean)railState.get((Property)PoweredRailBlock.POWERED)).booleanValue())
/*     */     {
/*     */       
/* 375 */       return velocity; } 
/*     */     return (velocity.length() < 0.03D) ? Vec3d.ZERO : velocity.multiply(0.5D); }
/*     */ 
/*     */   
/*     */   private Vec3d accelerateFromPoweredRail(Vec3d velocity, BlockPos railPos, BlockState railState) {
/* 380 */     if (!railState.isOf(Blocks.POWERED_RAIL) || !((Boolean)railState.get((Property)PoweredRailBlock.POWERED)).booleanValue())
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 388 */       return velocity; } 
/*     */     if (velocity.length() > 0.01D)
/*     */       return velocity.normalize().multiply(velocity.length() + 0.06D); 
/*     */     Vec3d vec3d = this.minecart.getLaunchDirection(railPos);
/*     */     return (vec3d.lengthSquared() <= 0.0D) ? velocity : vec3d.multiply(velocity.length() + 0.2D);
/*     */   } public double moveAlongTrack(BlockPos blockPos, RailShape railShape, double remainingMovement) {
/* 394 */     if (remainingMovement < 9.999999747378752E-6D) {
/* 395 */       return 0.0D;
/*     */     }
/* 397 */     Vec3d vec3d = getPos();
/* 398 */     Pair<Vec3i, Vec3i> pair = AbstractMinecartEntity.getAdjacentRailPositionsByShape(railShape);
/* 399 */     Vec3i vec3i = (Vec3i)pair.getFirst();
/* 400 */     Vec3i vec3i2 = (Vec3i)pair.getSecond();
/* 401 */     Vec3d vec3d2 = getVelocity().getHorizontal();
/* 402 */     if (vec3d2.length() < 9.999999747378752E-6D) {
/* 403 */       setVelocity(Vec3d.ZERO);
/* 404 */       return 0.0D;
/*     */     } 
/* 406 */     boolean bl = (vec3i.getY() != vec3i2.getY());
/* 407 */     Vec3d vec3d3 = (new Vec3d(vec3i2)).multiply(0.5D).getHorizontal();
/* 408 */     Vec3d vec3d4 = (new Vec3d(vec3i)).multiply(0.5D).getHorizontal();
/* 409 */     if (vec3d2.dotProduct(vec3d4) < vec3d2.dotProduct(vec3d3)) {
/* 410 */       vec3d4 = vec3d3;
/*     */     }
/*     */     
/* 413 */     Vec3d vec3d5 = blockPos.toBottomCenterPos().add(vec3d4).add(0.0D, 0.1D, 0.0D).add(vec3d4.normalize().multiply(9.999999747378752E-6D));
/* 414 */     if (bl && !ascends(vec3d2, railShape)) {
/* 415 */       vec3d5 = vec3d5.add(0.0D, 1.0D, 0.0D);
/*     */     }
/*     */     
/* 418 */     Vec3d vec3d6 = vec3d5.subtract(getPos()).normalize();
/* 419 */     vec3d2 = vec3d6.multiply(vec3d2.length() / vec3d6.horizontalLength());
/* 420 */     Vec3d vec3d7 = vec3d.add(vec3d2.normalize().multiply(remainingMovement * (bl ? MathHelper.SQUARE_ROOT_OF_TWO : 1.0F)));
/* 421 */     if (vec3d.squaredDistanceTo(vec3d5) <= vec3d.squaredDistanceTo(vec3d7)) {
/* 422 */       remainingMovement = vec3d5.subtract(vec3d7).horizontalLength();
/* 423 */       vec3d7 = vec3d5;
/*     */     } else {
/* 425 */       remainingMovement = 0.0D;
/*     */     } 
/*     */     
/* 428 */     this.minecart.move(MovementType.SELF, vec3d7.subtract(vec3d));
/* 429 */     BlockState blockState = getWorld().getBlockState(BlockPos.ofFloored((Position)vec3d7));
/* 430 */     if (bl) {
/* 431 */       if (AbstractRailBlock.isRail(blockState)) {
/* 432 */         RailShape railShape2 = (RailShape)blockState.get(((AbstractRailBlock)blockState.getBlock()).getShapeProperty());
/* 433 */         if (restOnVShapedTrack(railShape, railShape2)) {
/* 434 */           return 0.0D;
/*     */         }
/*     */       } 
/*     */       
/* 438 */       double d = vec3d5.getHorizontal().distanceTo(getPos().getHorizontal());
/* 439 */       double e = vec3d5.y + (ascends(vec3d2, railShape) ? d : -d);
/* 440 */       if ((getPos()).y < e) {
/* 441 */         setPos((getPos()).x, e, (getPos()).z);
/*     */       }
/*     */     } 
/*     */     
/* 445 */     if (getPos().distanceTo(vec3d) < 9.999999747378752E-6D && vec3d7.distanceTo(vec3d) > 9.999999747378752E-6D) {
/* 446 */       setVelocity(Vec3d.ZERO);
/* 447 */       return 0.0D;
/*     */     } 
/* 449 */     setVelocity(vec3d2);
/* 450 */     return remainingMovement;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean restOnVShapedTrack(RailShape currentRailShape, RailShape newRailShape) {
/* 460 */     if (getVelocity().lengthSquared() < 0.005D && newRailShape
/* 461 */       .isAscending() && 
/* 462 */       ascends(getVelocity(), currentRailShape) && 
/* 463 */       !ascends(getVelocity(), newRailShape)) {
/* 464 */       setVelocity(Vec3d.ZERO);
/* 465 */       return true;
/*     */     } 
/* 467 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public double getMaxSpeed(ServerWorld world) {
/* 473 */     return world.getGameRules().getInt(GameRules.MINECART_MAX_SPEED) * (this.minecart.isTouchingWater() ? 0.5D : 1.0D) / 20.0D;
/*     */   }
/*     */   
/*     */   private boolean ascends(Vec3d velocity, RailShape railShape) {
/* 477 */     switch (null.field_52538[railShape.ordinal()]) { case 1: return 
/* 478 */           (velocity.x < 0.0D);
/* 479 */       case 2: return (velocity.x > 0.0D);
/* 480 */       case 3: return (velocity.z > 0.0D);
/* 481 */       case 4: return (velocity.z < 0.0D); }
/*     */     
/*     */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public double getSpeedRetention() {
/* 488 */     return this.minecart.hasPassengers() ? 0.997D : 0.975D;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean handleCollision() {
/* 493 */     boolean bl = pickUpEntities(this.minecart.getBoundingBox().expand(0.2D, 0.0D, 0.2D));
/* 494 */     if (this.minecart.horizontalCollision || this.minecart.verticalCollision) {
/*     */ 
/*     */       
/* 497 */       boolean bl2 = pushAwayFromEntities(this.minecart.getBoundingBox().expand(1.0E-7D));
/* 498 */       return (bl && !bl2);
/*     */     } 
/*     */     return false;
/*     */   }
/*     */   public boolean pickUpEntities(Box box) {
/* 503 */     if (this.minecart.isRideable() && !this.minecart.hasPassengers()) {
/* 504 */       List<Entity> list = getWorld().getOtherEntities(this.minecart, box, EntityPredicates.canBePushedBy(this.minecart));
/* 505 */       if (!list.isEmpty()) {
/* 506 */         for (Entity entity : list) {
/* 507 */           if (!(entity instanceof net.minecraft.entity.player.PlayerEntity) && !(entity instanceof net.minecraft.entity.passive.IronGolemEntity) && !(entity instanceof AbstractMinecartEntity) && !this.minecart.hasPassengers() && !entity.hasVehicle()) {
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 512 */             boolean bl = entity.startRiding(this.minecart);
/* 513 */             if (bl) {
/* 514 */               return true;
/*     */             }
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 521 */     return false;
/*     */   }
/*     */   
/*     */   public boolean pushAwayFromEntities(Box box) {
/* 525 */     boolean bl = false;
/* 526 */     if (this.minecart.isRideable()) {
/* 527 */       List<Entity> list = getWorld().getOtherEntities(this.minecart, box, EntityPredicates.canBePushedBy(this.minecart));
/* 528 */       if (!list.isEmpty()) {
/* 529 */         for (Entity entity : list) {
/* 530 */           if (entity instanceof net.minecraft.entity.player.PlayerEntity || entity instanceof net.minecraft.entity.passive.IronGolemEntity || entity instanceof AbstractMinecartEntity || this.minecart.hasPassengers() || entity.hasVehicle()) {
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 535 */             entity.pushAwayFrom(this.minecart);
/* 536 */             bl = true;
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } else {
/* 541 */       for (Entity entity2 : getWorld().getOtherEntities(this.minecart, box)) {
/* 542 */         if (!this.minecart.hasPassenger(entity2) && entity2.isPushable() && entity2 instanceof AbstractMinecartEntity) {
/* 543 */           entity2.pushAwayFrom(this.minecart);
/* 544 */           bl = true;
/*     */         } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 563 */     return bl; } private static class MoveIteration { double remainingMovement = 0.0D; boolean initial = true; public boolean shouldContinue() { return (this.initial || this.remainingMovement > 9.999999747378752E-6D); }
/*     */ 
/*     */     
/*     */     boolean slopeVelocityApplied = false;
/*     */     boolean decelerated = false;
/*     */     boolean accelerated = false; }
/*     */ 
/*     */   
/*     */   private static final class InterpolatedStep extends Record {
/*     */     final float partialTicksInStep;
/*     */     final ExperimentalMinecartController.Step currentStep;
/*     */     final ExperimentalMinecartController.Step previousStep;
/*     */     
/*     */     InterpolatedStep(float f, ExperimentalMinecartController.Step step, ExperimentalMinecartController.Step step2) {
/*     */       this.partialTicksInStep = f;
/*     */       this.currentStep = step;
/*     */       this.previousStep = step2;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/vehicle/ExperimentalMinecartController$InterpolatedStep;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/vehicle/ExperimentalMinecartController$InterpolatedStep;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/vehicle/ExperimentalMinecartController$InterpolatedStep;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/vehicle/ExperimentalMinecartController$InterpolatedStep;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/vehicle/ExperimentalMinecartController$InterpolatedStep;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/entity/vehicle/ExperimentalMinecartController$InterpolatedStep;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public float partialTicksInStep() {
/*     */       return this.partialTicksInStep;
/*     */     }
/*     */     
/*     */     public ExperimentalMinecartController.Step currentStep() {
/*     */       return this.currentStep;
/*     */     }
/*     */     
/*     */     public ExperimentalMinecartController.Step previousStep() {
/*     */       return this.previousStep;
/*     */     }
/*     */   }
/*     */   
/*     */   public static final class Step extends Record {
/*     */     final Vec3d position;
/*     */     final Vec3d movement;
/*     */     final float yRot;
/*     */     final float xRot;
/*     */     final float weight;
/*     */     public static final PacketCodec<ByteBuf, Step> PACKET_CODEC = PacketCodec.tuple(Vec3d.PACKET_CODEC, Step::position, Vec3d.PACKET_CODEC, Step::movement, PacketCodecs.DEGREES, Step::yRot, PacketCodecs.DEGREES, Step::xRot, PacketCodecs.FLOAT, Step::weight, Step::new);
/*     */     public static Step ZERO = new Step(Vec3d.ZERO, Vec3d.ZERO, 0.0F, 0.0F, 0.0F);
/*     */     
/*     */     public Step(Vec3d vec3d, Vec3d vec3d2, float f, float g, float h) {
/*     */       this.position = vec3d;
/*     */       this.movement = vec3d2;
/*     */       this.yRot = f;
/*     */       this.xRot = g;
/*     */       this.weight = h;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/vehicle/ExperimentalMinecartController$Step;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/vehicle/ExperimentalMinecartController$Step;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/vehicle/ExperimentalMinecartController$Step;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/vehicle/ExperimentalMinecartController$Step;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/vehicle/ExperimentalMinecartController$Step;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/entity/vehicle/ExperimentalMinecartController$Step;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public Vec3d position() {
/*     */       return this.position;
/*     */     }
/*     */     
/*     */     public Vec3d movement() {
/*     */       return this.movement;
/*     */     }
/*     */     
/*     */     public float yRot() {
/*     */       return this.yRot;
/*     */     }
/*     */     
/*     */     public float xRot() {
/*     */       return this.xRot;
/*     */     }
/*     */     
/*     */     public float weight() {
/*     */       return this.weight;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\vehicle\ExperimentalMinecartController.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */