/*     */ package net.minecraft.entity.ai.pathing;
/*     */ 
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import java.util.Set;
/*     */ import java.util.stream.Collector;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.network.DebugInfoSender;
/*     */ import net.minecraft.util.hit.HitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.profiler.Profiler;
/*     */ import net.minecraft.util.profiler.Profilers;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.RaycastContext;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.chunk.ChunkCache;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class EntityNavigation
/*     */ {
/*     */   private static final int RECALCULATE_COOLDOWN = 20;
/*     */   private static final int field_41545 = 100;
/*     */   private static final float field_41546 = 0.25F;
/*     */   protected final MobEntity entity;
/*     */   protected final World world;
/*     */   @Nullable
/*     */   protected Path currentPath;
/*     */   protected double speed;
/*     */   protected int tickCount;
/*     */   protected int pathStartTime;
/*     */   protected Vec3d pathStartPos;
/*     */   protected Vec3i lastNodePosition;
/*     */   protected long currentNodeMs;
/*     */   protected long lastActiveTickMs;
/*     */   protected double currentNodeTimeout;
/*     */   protected float nodeReachProximity;
/*     */   protected boolean inRecalculationCooldown;
/*     */   protected long lastRecalculateTime;
/*     */   protected PathNodeMaker nodeMaker;
/*     */   @Nullable
/*     */   private BlockPos currentTarget;
/*     */   private int currentDistance;
/*     */   private float rangeMultiplier;
/*     */   private final PathNodeNavigator pathNodeNavigator;
/*     */   private boolean nearPathStartPos;
/*     */   private float maxFollowRange;
/*     */   
/*     */   public EntityNavigation(MobEntity entity, World world) {
/*  58 */     this.pathStartPos = Vec3d.ZERO; this.lastNodePosition = Vec3i.ZERO; this.nodeReachProximity = 0.5F; this.rangeMultiplier = 1.0F; this.maxFollowRange = 16.0F; this.entity = entity;
/*  59 */     this.world = world;
/*  60 */     this.pathNodeNavigator = createPathNodeNavigator(MathHelper.floor(entity.getAttributeBaseValue(EntityAttributes.FOLLOW_RANGE) * 16.0D));
/*     */   }
/*     */   
/*     */   public void updateRange() {
/*  64 */     int i = MathHelper.floor(getMaxFollowRange() * 16.0F);
/*  65 */     this.pathNodeNavigator.setRange(i);
/*     */   }
/*     */   
/*     */   public void setMaxFollowRange(float maxFollowRange) {
/*  69 */     this.maxFollowRange = maxFollowRange;
/*  70 */     updateRange();
/*     */   }
/*     */   
/*     */   private float getMaxFollowRange() {
/*  74 */     return Math.max((float)this.entity.getAttributeValue(EntityAttributes.FOLLOW_RANGE), this.maxFollowRange);
/*     */   }
/*     */   
/*     */   public void resetRangeMultiplier() {
/*  78 */     this.rangeMultiplier = 1.0F;
/*     */   }
/*     */   
/*     */   public void setRangeMultiplier(float rangeMultiplier) {
/*  82 */     this.rangeMultiplier = rangeMultiplier;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public BlockPos getTargetPos() {
/*  87 */     return this.currentTarget;
/*     */   }
/*     */   
/*     */   protected abstract PathNodeNavigator createPathNodeNavigator(int paramInt);
/*     */   
/*     */   public void setSpeed(double speed) {
/*  93 */     this.speed = speed;
/*     */   }
/*     */   
/*     */   public void recalculatePath() {
/*  97 */     if (this.world.getTime() - this.lastRecalculateTime > 20L) {
/*  98 */       if (this.currentTarget != null) {
/*  99 */         this.currentPath = null;
/* 100 */         this.currentPath = findPathTo(this.currentTarget, this.currentDistance);
/* 101 */         this.lastRecalculateTime = this.world.getTime();
/* 102 */         this.inRecalculationCooldown = false;
/*     */       } 
/*     */     } else {
/* 105 */       this.inRecalculationCooldown = true;
/*     */     } 
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public final Path findPathTo(double x, double y, double z, int distance) {
/* 111 */     return findPathTo(BlockPos.ofFloored(x, y, z), distance);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Path findPathToAny(Stream<BlockPos> positions, int distance) {
/* 116 */     return findPathTo(positions.collect((Collector)Collectors.toSet()), 8, false, distance);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Path findPathTo(Set<BlockPos> positions, int distance) {
/* 121 */     return findPathTo(positions, 8, false, distance);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Path findPathTo(BlockPos target, int distance) {
/* 126 */     return findPathTo((Set<BlockPos>)ImmutableSet.of(target), 8, false, distance);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Path findPathTo(BlockPos target, int minDistance, int maxDistance) {
/* 131 */     return findPathToAny((Set<BlockPos>)ImmutableSet.of(target), 8, false, minDistance, maxDistance);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Path findPathTo(Entity entity, int distance) {
/* 136 */     return findPathTo((Set<BlockPos>)ImmutableSet.of(entity.getBlockPos()), 16, true, distance);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   protected Path findPathTo(Set<BlockPos> positions, int range, boolean useHeadPos, int distance) {
/* 141 */     return findPathToAny(positions, range, useHeadPos, distance, getMaxFollowRange());
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   protected Path findPathToAny(Set<BlockPos> positions, int range, boolean useHeadPos, int distance, float followRange) {
/* 146 */     if (positions.isEmpty())
/* 147 */       return null; 
/* 148 */     if (this.entity.getY() < this.world.getBottomY())
/* 149 */       return null; 
/* 150 */     if (!isAtValidPosition())
/* 151 */       return null; 
/* 152 */     if (this.currentPath != null && !this.currentPath.isFinished() && positions.contains(this.currentTarget)) {
/* 153 */       return this.currentPath;
/*     */     }
/* 155 */     Profiler profiler = Profilers.get();
/* 156 */     profiler.push("pathfind");
/* 157 */     BlockPos blockPos = useHeadPos ? this.entity.getBlockPos().up() : this.entity.getBlockPos();
/* 158 */     int i = (int)(followRange + range);
/* 159 */     ChunkCache chunkCache = new ChunkCache(this.world, blockPos.add(-i, -i, -i), blockPos.add(i, i, i));
/* 160 */     Path path = this.pathNodeNavigator.findPathToAny(chunkCache, this.entity, positions, followRange, distance, this.rangeMultiplier);
/* 161 */     profiler.pop();
/* 162 */     if (path != null && path.getTarget() != null) {
/* 163 */       this.currentTarget = path.getTarget();
/* 164 */       this.currentDistance = distance;
/* 165 */       resetNode();
/*     */     } 
/*     */     
/* 168 */     return path;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean startMovingTo(double x, double y, double z, double speed) {
/* 173 */     return startMovingAlong(findPathTo(x, y, z, 1), speed);
/*     */   }
/*     */   
/*     */   public boolean startMovingTo(double x, double y, double z, int distance, double speed) {
/* 177 */     return startMovingAlong(findPathTo(x, y, z, distance), speed);
/*     */   }
/*     */   
/*     */   public boolean startMovingTo(Entity entity, double speed) {
/* 181 */     Path path = findPathTo(entity, 1);
/* 182 */     return (path != null && startMovingAlong(path, speed));
/*     */   }
/*     */   
/*     */   public boolean startMovingAlong(@Nullable Path path, double speed) {
/* 186 */     if (path == null) {
/* 187 */       this.currentPath = null;
/* 188 */       return false;
/*     */     } 
/* 190 */     if (!path.equalsPath(this.currentPath)) {
/* 191 */       this.currentPath = path;
/*     */     }
/*     */     
/* 194 */     if (isIdle()) {
/* 195 */       return false;
/*     */     }
/* 197 */     adjustPath();
/* 198 */     if (this.currentPath.getLength() <= 0) {
/* 199 */       return false;
/*     */     }
/* 201 */     this.speed = speed;
/* 202 */     Vec3d vec3d = getPos();
/* 203 */     this.pathStartTime = this.tickCount;
/* 204 */     this.pathStartPos = vec3d;
/* 205 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Path getCurrentPath() {
/* 213 */     return this.currentPath;
/*     */   }
/*     */   
/*     */   public void tick() {
/* 217 */     this.tickCount++;
/* 218 */     if (this.inRecalculationCooldown) {
/* 219 */       recalculatePath();
/*     */     }
/*     */     
/* 222 */     if (isIdle())
/* 223 */       return;  if (isAtValidPosition()) {
/* 224 */       continueFollowingPath();
/* 225 */     } else if (this.currentPath != null && !this.currentPath.isFinished()) {
/* 226 */       Vec3d vec3d1 = getPos();
/* 227 */       Vec3d vec3d2 = this.currentPath.getNodePosition((Entity)this.entity);
/* 228 */       if (vec3d1.y > vec3d2.y && !this.entity.isOnGround() && MathHelper.floor(vec3d1.x) == MathHelper.floor(vec3d2.x) && MathHelper.floor(vec3d1.z) == MathHelper.floor(vec3d2.z))
/*     */       {
/*     */ 
/*     */         
/* 232 */         this.currentPath.next();
/*     */       }
/*     */     } 
/*     */     
/* 236 */     DebugInfoSender.sendPathfindingData(this.world, this.entity, this.currentPath, this.nodeReachProximity);
/* 237 */     if (isIdle())
/* 238 */       return;  Vec3d vec3d = this.currentPath.getNodePosition((Entity)this.entity);
/* 239 */     this.entity.getMoveControl().moveTo(vec3d.x, adjustTargetY(vec3d), vec3d.z, this.speed);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected double adjustTargetY(Vec3d pos) {
/* 245 */     BlockPos blockPos = BlockPos.ofFloored((Position)pos);
/* 246 */     return this.world.getBlockState(blockPos.down()).isAir() ? pos.y : LandPathNodeMaker.getFeetY((BlockView)this.world, blockPos);
/*     */   }
/*     */   
/*     */   protected void continueFollowingPath() {
/* 250 */     Vec3d vec3d = getPos();
/* 251 */     this.nodeReachProximity = (this.entity.getWidth() > 0.75F) ? (this.entity.getWidth() / 2.0F) : (0.75F - this.entity.getWidth() / 2.0F);
/* 252 */     BlockPos blockPos = this.currentPath.getCurrentNodePos();
/* 253 */     double d = Math.abs(this.entity.getX() - blockPos.getX() + 0.5D);
/* 254 */     double e = Math.abs(this.entity.getY() - blockPos.getY());
/* 255 */     double f = Math.abs(this.entity.getZ() - blockPos.getZ() + 0.5D);
/* 256 */     boolean bl = (d < this.nodeReachProximity && f < this.nodeReachProximity && e < 1.0D);
/* 257 */     if (bl || (canJumpToNext((this.currentPath.getCurrentNode()).type) && shouldJumpToNextNode(vec3d))) {
/* 258 */       this.currentPath.next();
/*     */     }
/*     */     
/* 261 */     checkTimeouts(vec3d);
/*     */   }
/*     */   
/*     */   private boolean shouldJumpToNextNode(Vec3d currentPos) {
/* 265 */     if (this.currentPath.getCurrentNodeIndex() + 1 >= this.currentPath.getLength()) {
/* 266 */       return false;
/*     */     }
/* 268 */     Vec3d vec3d = Vec3d.ofBottomCenter((Vec3i)this.currentPath.getCurrentNodePos());
/* 269 */     if (!currentPos.isInRange((Position)vec3d, 2.0D))
/* 270 */       return false; 
/* 271 */     if (canPathDirectlyThrough(currentPos, this.currentPath.getNodePosition((Entity)this.entity))) {
/* 272 */       return true;
/*     */     }
/* 274 */     Vec3d vec3d2 = Vec3d.ofBottomCenter((Vec3i)this.currentPath.getNodePos(this.currentPath.getCurrentNodeIndex() + 1));
/* 275 */     Vec3d vec3d3 = vec3d.subtract(currentPos);
/* 276 */     Vec3d vec3d4 = vec3d2.subtract(currentPos);
/* 277 */     double d = vec3d3.lengthSquared();
/* 278 */     double e = vec3d4.lengthSquared();
/* 279 */     boolean bl = (e < d);
/* 280 */     boolean bl2 = (d < 0.5D);
/* 281 */     if (bl || bl2) {
/*     */ 
/*     */       
/* 284 */       Vec3d vec3d5 = vec3d3.normalize();
/* 285 */       Vec3d vec3d6 = vec3d4.normalize();
/* 286 */       return (vec3d6.dotProduct(vec3d5) < 0.0D);
/*     */     } 
/*     */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void checkTimeouts(Vec3d currentPos) {
/* 293 */     if (this.tickCount - this.pathStartTime > 100) {
/* 294 */       float f = (this.entity.getMovementSpeed() >= 1.0F) ? this.entity.getMovementSpeed() : (this.entity.getMovementSpeed() * this.entity.getMovementSpeed());
/* 295 */       float g = f * 100.0F * 0.25F;
/* 296 */       if (currentPos.squaredDistanceTo(this.pathStartPos) < (g * g)) {
/* 297 */         this.nearPathStartPos = true;
/* 298 */         stop();
/*     */       } else {
/* 300 */         this.nearPathStartPos = false;
/*     */       } 
/*     */       
/* 303 */       this.pathStartTime = this.tickCount;
/* 304 */       this.pathStartPos = currentPos;
/*     */     } 
/*     */     
/* 307 */     if (this.currentPath != null && !this.currentPath.isFinished()) {
/* 308 */       BlockPos blockPos = this.currentPath.getCurrentNodePos();
/* 309 */       long l = this.world.getTime();
/* 310 */       if (blockPos.equals(this.lastNodePosition)) {
/* 311 */         this.currentNodeMs += l - this.lastActiveTickMs;
/*     */       } else {
/* 313 */         this.lastNodePosition = (Vec3i)blockPos;
/* 314 */         double d = currentPos.distanceTo(Vec3d.ofBottomCenter(this.lastNodePosition));
/* 315 */         this.currentNodeTimeout = (this.entity.getMovementSpeed() > 0.0F) ? (d / this.entity.getMovementSpeed() * 20.0D) : 0.0D;
/*     */       } 
/*     */       
/* 318 */       if (this.currentNodeTimeout > 0.0D && this.currentNodeMs > this.currentNodeTimeout * 3.0D) {
/* 319 */         resetNodeAndStop();
/*     */       }
/*     */       
/* 322 */       this.lastActiveTickMs = l;
/*     */     } 
/*     */   }
/*     */   
/*     */   private void resetNodeAndStop() {
/* 327 */     resetNode();
/* 328 */     stop();
/*     */   }
/*     */   
/*     */   private void resetNode() {
/* 332 */     this.lastNodePosition = Vec3i.ZERO;
/* 333 */     this.currentNodeMs = 0L;
/* 334 */     this.currentNodeTimeout = 0.0D;
/* 335 */     this.nearPathStartPos = false;
/*     */   }
/*     */   
/*     */   public boolean isIdle() {
/* 339 */     return (this.currentPath == null || this.currentPath.isFinished());
/*     */   }
/*     */   
/*     */   public boolean isFollowingPath() {
/* 343 */     return !isIdle();
/*     */   }
/*     */   
/*     */   public void stop() {
/* 347 */     this.currentPath = null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected abstract Vec3d getPos();
/*     */ 
/*     */ 
/*     */   
/*     */   protected abstract boolean isAtValidPosition();
/*     */ 
/*     */ 
/*     */   
/*     */   protected void adjustPath() {
/* 361 */     if (this.currentPath == null)
/* 362 */       return;  for (int i = 0; i < this.currentPath.getLength(); i++) {
/* 363 */       PathNode pathNode = this.currentPath.getNode(i);
/* 364 */       PathNode pathNode2 = (i + 1 < this.currentPath.getLength()) ? this.currentPath.getNode(i + 1) : null;
/* 365 */       BlockState blockState = this.world.getBlockState(new BlockPos(pathNode.x, pathNode.y, pathNode.z));
/* 366 */       if (blockState.isIn(BlockTags.CAULDRONS)) {
/* 367 */         this.currentPath.setNode(i, pathNode.copyWithNewPosition(pathNode.x, pathNode.y + 1, pathNode.z));
/* 368 */         if (pathNode2 != null && pathNode.y >= pathNode2.y) {
/* 369 */           this.currentPath.setNode(i + 1, pathNode.copyWithNewPosition(pathNode2.x, pathNode.y + 1, pathNode2.z));
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathDirectlyThrough(Vec3d origin, Vec3d target) {
/* 377 */     return false;
/*     */   }
/*     */   
/*     */   public boolean canJumpToNext(PathNodeType nodeType) {
/* 381 */     return (nodeType != PathNodeType.DANGER_FIRE && nodeType != PathNodeType.DANGER_OTHER && nodeType != PathNodeType.WALKABLE_DOOR);
/*     */   }
/*     */   
/*     */   protected static boolean doesNotCollide(MobEntity entity, Vec3d startPos, Vec3d entityPos, boolean includeFluids) {
/* 385 */     Vec3d vec3d = new Vec3d(entityPos.x, entityPos.y + entity.getHeight() * 0.5D, entityPos.z);
/* 386 */     return (entity.getWorld().raycast(new RaycastContext(startPos, vec3d, RaycastContext.ShapeType.COLLIDER, includeFluids ? RaycastContext.FluidHandling.ANY : RaycastContext.FluidHandling.NONE, (Entity)entity)).getType() == HitResult.Type.MISS);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isValidPosition(BlockPos pos) {
/* 397 */     BlockPos blockPos = pos.down();
/* 398 */     return this.world.getBlockState(blockPos).isOpaqueFullCube();
/*     */   }
/*     */   
/*     */   public PathNodeMaker getNodeMaker() {
/* 402 */     return this.nodeMaker;
/*     */   }
/*     */   
/*     */   public void setCanSwim(boolean canSwim) {
/* 406 */     this.nodeMaker.setCanSwim(canSwim);
/*     */   }
/*     */   
/*     */   public boolean canSwim() {
/* 410 */     return this.nodeMaker.canSwim();
/*     */   }
/*     */   
/*     */   public boolean shouldRecalculatePath(BlockPos pos) {
/* 414 */     if (this.inRecalculationCooldown)
/* 415 */       return false; 
/* 416 */     if (this.currentPath == null || this.currentPath.isFinished() || this.currentPath.getLength() == 0)
/*     */     {
/*     */ 
/*     */ 
/*     */       
/* 421 */       return false; } 
/*     */     PathNode pathNode = this.currentPath.getEnd();
/*     */     Vec3d vec3d = new Vec3d((pathNode.x + this.entity.getX()) / 2.0D, (pathNode.y + this.entity.getY()) / 2.0D, (pathNode.z + this.entity.getZ()) / 2.0D);
/*     */     return pos.isWithinDistance((Position)vec3d, (this.currentPath.getLength() - this.currentPath.getCurrentNodeIndex()));
/*     */   } public float getNodeReachProximity() {
/* 426 */     return this.nodeReachProximity;
/*     */   }
/*     */   
/*     */   public boolean isNearPathStartPos() {
/* 430 */     return this.nearPathStartPos;
/*     */   }
/*     */   
/*     */   public abstract boolean canControlOpeningDoors();
/*     */   
/*     */   public void setCanOpenDoors(boolean canOpenDoors) {
/* 436 */     this.nodeMaker.setCanOpenDoors(canOpenDoors);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\pathing\EntityNavigation.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */