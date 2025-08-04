/*     */ package net.minecraft.world.border;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.serialization.DynamicLike;
/*     */ import java.util.Arrays;
/*     */ import java.util.Comparator;
/*     */ import java.util.List;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.function.BooleanBiFunction;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class WorldBorder
/*     */ {
/*     */   public static final double STATIC_AREA_SIZE = 5.9999968E7D;
/*     */   public static final double MAX_CENTER_COORDINATES = 2.9999984E7D;
/*     */   private final List<WorldBorderListener> listeners = Lists.newArrayList();
/*     */   private double damagePerBlock = 0.2D;
/*     */   private double safeZone = 5.0D;
/*     */   private int warningTime = 15;
/*     */   
/*     */   public boolean contains(BlockPos pos) {
/*  36 */     return contains(pos.getX(), pos.getZ());
/*     */   }
/*     */   private int warningBlocks = 5; private double centerX; private double centerZ; int maxRadius = 29999984; private Area area = new StaticArea(this, 5.9999968E7D); public static final Properties DEFAULT_BORDER = new Properties(0.0D, 0.0D, 0.2D, 5.0D, 5, 15, 5.9999968E7D, 0L, 0.0D);
/*     */   public boolean contains(Vec3d pos) {
/*  40 */     return contains(pos.x, pos.z);
/*     */   }
/*     */   
/*     */   public boolean contains(ChunkPos chunkPos) {
/*  44 */     return (contains(chunkPos.getStartX(), chunkPos.getStartZ()) && contains(chunkPos.getEndX(), chunkPos.getEndZ()));
/*     */   }
/*     */   
/*     */   public boolean contains(Box box) {
/*  48 */     return contains(box.minX, box.minZ, box.maxX - 9.999999747378752E-6D, box.maxZ - 9.999999747378752E-6D);
/*     */   }
/*     */   
/*     */   private boolean contains(double minX, double minZ, double maxX, double maxZ) {
/*  52 */     return (contains(minX, minZ) && contains(maxX, maxZ));
/*     */   }
/*     */   
/*     */   public boolean contains(double x, double z) {
/*  56 */     return contains(x, z, 0.0D);
/*     */   }
/*     */   
/*     */   public boolean contains(double x, double z, double margin) {
/*  60 */     return (x >= getBoundWest() - margin && x < getBoundEast() + margin && z >= getBoundNorth() - margin && z < getBoundSouth() + margin);
/*     */   }
/*     */   
/*     */   public BlockPos clampFloored(BlockPos pos) {
/*  64 */     return clampFloored(pos.getX(), pos.getY(), pos.getZ());
/*     */   }
/*     */   
/*     */   public BlockPos clampFloored(Vec3d pos) {
/*  68 */     return clampFloored(pos.getX(), pos.getY(), pos.getZ());
/*     */   }
/*     */   
/*     */   public BlockPos clampFloored(double x, double y, double z) {
/*  72 */     return BlockPos.ofFloored((Position)clamp(x, y, z));
/*     */   }
/*     */   
/*     */   public Vec3d clamp(Vec3d pos) {
/*  76 */     return clamp(pos.x, pos.y, pos.z);
/*     */   }
/*     */   
/*     */   public Vec3d clamp(double x, double y, double z) {
/*  80 */     return new Vec3d(
/*  81 */         MathHelper.clamp(x, getBoundWest(), getBoundEast() - 9.999999747378752E-6D), y, MathHelper.clamp(z, getBoundNorth(), getBoundSouth() - 9.999999747378752E-6D));
/*     */   }
/*     */ 
/*     */   
/*     */   public double getDistanceInsideBorder(Entity entity) {
/*  86 */     return getDistanceInsideBorder(entity.getX(), entity.getZ());
/*     */   }
/*     */   
/*     */   public VoxelShape asVoxelShape() {
/*  90 */     return this.area.asVoxelShape();
/*     */   }
/*     */   
/*     */   public double getDistanceInsideBorder(double x, double z) {
/*  94 */     double d = z - getBoundNorth();
/*  95 */     double e = getBoundSouth() - z;
/*  96 */     double f = x - getBoundWest();
/*  97 */     double g = getBoundEast() - x;
/*  98 */     double h = Math.min(f, g);
/*  99 */     h = Math.min(h, d);
/* 100 */     return Math.min(h, e);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<DistanceFromCamera> calculateDistancesFromCamera(double x, double z) {
/* 108 */     DistanceFromCamera[] distanceFromCameras = { new DistanceFromCamera(Direction.NORTH, z - getBoundNorth()), new DistanceFromCamera(Direction.SOUTH, getBoundSouth() - z), new DistanceFromCamera(Direction.WEST, x - getBoundWest()), new DistanceFromCamera(Direction.EAST, getBoundEast() - x) };
/*     */     
/* 110 */     return Arrays.<DistanceFromCamera>stream(distanceFromCameras).sorted(Comparator.comparingDouble(distanceFromCamera -> distanceFromCamera.distance)).toList();
/*     */   }
/*     */   
/*     */   public boolean canCollide(Entity entity, Box box) {
/* 114 */     double d = Math.max(MathHelper.absMax(box.getLengthX(), box.getLengthZ()), 1.0D);
/* 115 */     return (getDistanceInsideBorder(entity) < d * 2.0D && contains(entity.getX(), entity.getZ(), d));
/*     */   }
/*     */   
/*     */   public WorldBorderStage getStage() {
/* 119 */     return this.area.getStage();
/*     */   }
/*     */   
/*     */   public double getBoundWest() {
/* 123 */     return this.area.getBoundWest();
/*     */   }
/*     */   
/*     */   public double getBoundNorth() {
/* 127 */     return this.area.getBoundNorth();
/*     */   }
/*     */   
/*     */   public double getBoundEast() {
/* 131 */     return this.area.getBoundEast();
/*     */   }
/*     */   
/*     */   public double getBoundSouth() {
/* 135 */     return this.area.getBoundSouth();
/*     */   }
/*     */   
/*     */   public double getCenterX() {
/* 139 */     return this.centerX;
/*     */   }
/*     */   
/*     */   public double getCenterZ() {
/* 143 */     return this.centerZ;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCenter(double x, double z) {
/* 151 */     this.centerX = x;
/* 152 */     this.centerZ = z;
/* 153 */     this.area.onCenterChanged();
/*     */     
/* 155 */     for (WorldBorderListener worldBorderListener : getListeners()) {
/* 156 */       worldBorderListener.onCenterChanged(this, x, z);
/*     */     }
/*     */   }
/*     */   
/*     */   public double getSize() {
/* 161 */     return this.area.getSize();
/*     */   }
/*     */   
/*     */   public long getSizeLerpTime() {
/* 165 */     return this.area.getSizeLerpTime();
/*     */   }
/*     */   
/*     */   public double getSizeLerpTarget() {
/* 169 */     return this.area.getSizeLerpTarget();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSize(double size) {
/* 177 */     this.area = new StaticArea(this, size);
/*     */     
/* 179 */     for (WorldBorderListener worldBorderListener : getListeners()) {
/* 180 */       worldBorderListener.onSizeChange(this, size);
/*     */     }
/*     */   }
/*     */   
/*     */   public void interpolateSize(double fromSize, double toSize, long time) {
/* 185 */     this.area = (fromSize == toSize) ? new StaticArea(this, toSize) : new MovingArea(this, fromSize, toSize, time);
/*     */     
/* 187 */     for (WorldBorderListener worldBorderListener : getListeners()) {
/* 188 */       worldBorderListener.onInterpolateSize(this, fromSize, toSize, time);
/*     */     }
/*     */   }
/*     */   
/*     */   protected List<WorldBorderListener> getListeners() {
/* 193 */     return Lists.newArrayList(this.listeners);
/*     */   }
/*     */   
/*     */   public void addListener(WorldBorderListener listener) {
/* 197 */     this.listeners.add(listener);
/*     */   }
/*     */   
/*     */   public void removeListener(WorldBorderListener listener) {
/* 201 */     this.listeners.remove(listener);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMaxRadius(int maxRadius) {
/* 208 */     this.maxRadius = maxRadius;
/* 209 */     this.area.onMaxRadiusChanged();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getMaxRadius() {
/* 218 */     return this.maxRadius;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double getSafeZone() {
/* 227 */     return this.safeZone;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSafeZone(double safeZone) {
/* 234 */     this.safeZone = safeZone;
/*     */     
/* 236 */     for (WorldBorderListener worldBorderListener : getListeners()) {
/* 237 */       worldBorderListener.onSafeZoneChanged(this, safeZone);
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
/*     */   public double getDamagePerBlock() {
/* 251 */     return this.damagePerBlock;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDamagePerBlock(double damagePerBlock) {
/* 258 */     this.damagePerBlock = damagePerBlock;
/*     */     
/* 260 */     for (WorldBorderListener worldBorderListener : getListeners()) {
/* 261 */       worldBorderListener.onDamagePerBlockChanged(this, damagePerBlock);
/*     */     }
/*     */   }
/*     */   
/*     */   public double getShrinkingSpeed() {
/* 266 */     return this.area.getShrinkingSpeed();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getWarningTime() {
/* 277 */     return this.warningTime;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setWarningTime(int warningTime) {
/* 284 */     this.warningTime = warningTime;
/*     */     
/* 286 */     for (WorldBorderListener worldBorderListener : getListeners()) {
/* 287 */       worldBorderListener.onWarningTimeChanged(this, warningTime);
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
/*     */   public int getWarningBlocks() {
/* 299 */     return this.warningBlocks;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setWarningBlocks(int warningBlocks) {
/* 306 */     this.warningBlocks = warningBlocks;
/*     */     
/* 308 */     for (WorldBorderListener worldBorderListener : getListeners()) {
/* 309 */       worldBorderListener.onWarningBlocksChanged(this, warningBlocks);
/*     */     }
/*     */   }
/*     */   
/*     */   public void tick() {
/* 314 */     this.area = this.area.getAreaInstance();
/*     */   }
/*     */   
/*     */   public Properties write() {
/* 318 */     return new Properties(this);
/*     */   }
/*     */   
/*     */   public void load(Properties properties) {
/* 322 */     setCenter(properties.getCenterX(), properties.getCenterZ());
/* 323 */     setDamagePerBlock(properties.getDamagePerBlock());
/* 324 */     setSafeZone(properties.getSafeZone());
/* 325 */     setWarningBlocks(properties.getWarningBlocks());
/* 326 */     setWarningTime(properties.getWarningTime());
/* 327 */     if (properties.getSizeLerpTime() > 0L) {
/* 328 */       interpolateSize(properties.getSize(), properties.getSizeLerpTarget(), properties.getSizeLerpTime());
/*     */     } else {
/* 330 */       setSize(properties.getSize());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private class MovingArea
/*     */     implements Area
/*     */   {
/*     */     private final double oldSize;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private final double newSize;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private final long timeEnd;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private final long timeStart;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private final double timeDuration;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     MovingArea(WorldBorder worldBorder, double oldSize, double newSize, long timeDuration) {
/* 373 */       this.oldSize = oldSize;
/* 374 */       this.newSize = newSize;
/* 375 */       this.timeDuration = timeDuration;
/* 376 */       this.timeStart = Util.getMeasuringTimeMs();
/* 377 */       this.timeEnd = this.timeStart + timeDuration;
/*     */     }
/*     */ 
/*     */     
/*     */     public double getBoundWest() {
/* 382 */       return MathHelper.clamp(this.field_12743.getCenterX() - getSize() / 2.0D, -this.field_12743.maxRadius, this.field_12743.maxRadius);
/*     */     }
/*     */ 
/*     */     
/*     */     public double getBoundNorth() {
/* 387 */       return MathHelper.clamp(this.field_12743.getCenterZ() - getSize() / 2.0D, -this.field_12743.maxRadius, this.field_12743.maxRadius);
/*     */     }
/*     */ 
/*     */     
/*     */     public double getBoundEast() {
/* 392 */       return MathHelper.clamp(this.field_12743.getCenterX() + getSize() / 2.0D, -this.field_12743.maxRadius, this.field_12743.maxRadius);
/*     */     }
/*     */ 
/*     */     
/*     */     public double getBoundSouth() {
/* 397 */       return MathHelper.clamp(this.field_12743.getCenterZ() + getSize() / 2.0D, -this.field_12743.maxRadius, this.field_12743.maxRadius);
/*     */     }
/*     */ 
/*     */     
/*     */     public double getSize() {
/* 402 */       double d = (Util.getMeasuringTimeMs() - this.timeStart) / this.timeDuration;
/* 403 */       return (d < 1.0D) ? MathHelper.lerp(d, this.oldSize, this.newSize) : this.newSize;
/*     */     }
/*     */ 
/*     */     
/*     */     public double getShrinkingSpeed() {
/* 408 */       return Math.abs(this.oldSize - this.newSize) / (this.timeEnd - this.timeStart);
/*     */     }
/*     */ 
/*     */     
/*     */     public long getSizeLerpTime() {
/* 413 */       return this.timeEnd - Util.getMeasuringTimeMs();
/*     */     }
/*     */ 
/*     */     
/*     */     public double getSizeLerpTarget() {
/* 418 */       return this.newSize;
/*     */     }
/*     */ 
/*     */     
/*     */     public WorldBorderStage getStage() {
/* 423 */       return (this.newSize < this.oldSize) ? WorldBorderStage.SHRINKING : WorldBorderStage.GROWING;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void onCenterChanged() {}
/*     */ 
/*     */ 
/*     */     
/*     */     public void onMaxRadiusChanged() {}
/*     */ 
/*     */     
/*     */     public WorldBorder.Area getAreaInstance() {
/* 436 */       return (WorldBorder.Area)((getSizeLerpTime() <= 0L) ? new WorldBorder.StaticArea(this.field_12743, this.newSize) : this);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public VoxelShape asVoxelShape() {
/* 443 */       return VoxelShapes.combineAndSimplify(VoxelShapes.UNBOUNDED, VoxelShapes.cuboid(
/* 444 */             Math.floor(getBoundWest()), Double.NEGATIVE_INFINITY, Math.floor(getBoundNorth()), 
/*     */ 
/*     */             
/* 447 */             Math.ceil(getBoundEast()), Double.POSITIVE_INFINITY, Math.ceil(getBoundSouth())), BooleanBiFunction.ONLY_FIRST);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static class Properties
/*     */   {
/*     */     private final double centerX;
/*     */ 
/*     */     
/*     */     private final double centerZ;
/*     */ 
/*     */     
/*     */     private final double damagePerBlock;
/*     */ 
/*     */     
/*     */     private final double safeZone;
/*     */     
/*     */     private final int warningBlocks;
/*     */     
/*     */     private final int warningTime;
/*     */     
/*     */     private final double size;
/*     */     
/*     */     private final long sizeLerpTime;
/*     */     
/*     */     private final double sizeLerpTarget;
/*     */ 
/*     */     
/*     */     Properties(double centerX, double centerZ, double damagePerBlock, double safeZone, int warningBlocks, int warningTime, double size, long sizeLerpTime, double sizeLerpTarget) {
/* 478 */       this.centerX = centerX;
/* 479 */       this.centerZ = centerZ;
/* 480 */       this.damagePerBlock = damagePerBlock;
/* 481 */       this.safeZone = safeZone;
/* 482 */       this.warningBlocks = warningBlocks;
/* 483 */       this.warningTime = warningTime;
/* 484 */       this.size = size;
/* 485 */       this.sizeLerpTime = sizeLerpTime;
/* 486 */       this.sizeLerpTarget = sizeLerpTarget;
/*     */     }
/*     */     
/*     */     Properties(WorldBorder worldBorder) {
/* 490 */       this.centerX = worldBorder.getCenterX();
/* 491 */       this.centerZ = worldBorder.getCenterZ();
/* 492 */       this.damagePerBlock = worldBorder.getDamagePerBlock();
/* 493 */       this.safeZone = worldBorder.getSafeZone();
/* 494 */       this.warningBlocks = worldBorder.getWarningBlocks();
/* 495 */       this.warningTime = worldBorder.getWarningTime();
/* 496 */       this.size = worldBorder.getSize();
/* 497 */       this.sizeLerpTime = worldBorder.getSizeLerpTime();
/* 498 */       this.sizeLerpTarget = worldBorder.getSizeLerpTarget();
/*     */     }
/*     */     
/*     */     public double getCenterX() {
/* 502 */       return this.centerX;
/*     */     }
/*     */     
/*     */     public double getCenterZ() {
/* 506 */       return this.centerZ;
/*     */     }
/*     */     
/*     */     public double getDamagePerBlock() {
/* 510 */       return this.damagePerBlock;
/*     */     }
/*     */     
/*     */     public double getSafeZone() {
/* 514 */       return this.safeZone;
/*     */     }
/*     */     
/*     */     public int getWarningBlocks() {
/* 518 */       return this.warningBlocks;
/*     */     }
/*     */     
/*     */     public int getWarningTime() {
/* 522 */       return this.warningTime;
/*     */     }
/*     */     
/*     */     public double getSize() {
/* 526 */       return this.size;
/*     */     }
/*     */     
/*     */     public long getSizeLerpTime() {
/* 530 */       return this.sizeLerpTime;
/*     */     }
/*     */     
/*     */     public double getSizeLerpTarget() {
/* 534 */       return this.sizeLerpTarget;
/*     */     }
/*     */     
/*     */     public static Properties fromDynamic(DynamicLike<?> dynamic, Properties properties) {
/* 538 */       double d = MathHelper.clamp(dynamic.get("BorderCenterX").asDouble(properties.centerX), -2.9999984E7D, 2.9999984E7D);
/* 539 */       double e = MathHelper.clamp(dynamic.get("BorderCenterZ").asDouble(properties.centerZ), -2.9999984E7D, 2.9999984E7D);
/* 540 */       double f = dynamic.get("BorderSize").asDouble(properties.size);
/* 541 */       long l = dynamic.get("BorderSizeLerpTime").asLong(properties.sizeLerpTime);
/* 542 */       double g = dynamic.get("BorderSizeLerpTarget").asDouble(properties.sizeLerpTarget);
/* 543 */       double h = dynamic.get("BorderSafeZone").asDouble(properties.safeZone);
/* 544 */       double i = dynamic.get("BorderDamagePerBlock").asDouble(properties.damagePerBlock);
/* 545 */       int j = dynamic.get("BorderWarningBlocks").asInt(properties.warningBlocks);
/* 546 */       int k = dynamic.get("BorderWarningTime").asInt(properties.warningTime);
/* 547 */       return new Properties(d, e, i, h, j, k, f, l, g);
/*     */     }
/*     */     
/*     */     public void writeNbt(NbtCompound nbt) {
/* 551 */       nbt.putDouble("BorderCenterX", this.centerX);
/* 552 */       nbt.putDouble("BorderCenterZ", this.centerZ);
/* 553 */       nbt.putDouble("BorderSize", this.size);
/* 554 */       nbt.putLong("BorderSizeLerpTime", this.sizeLerpTime);
/* 555 */       nbt.putDouble("BorderSafeZone", this.safeZone);
/* 556 */       nbt.putDouble("BorderDamagePerBlock", this.damagePerBlock);
/* 557 */       nbt.putDouble("BorderSizeLerpTarget", this.sizeLerpTarget);
/* 558 */       nbt.putDouble("BorderWarningBlocks", this.warningBlocks);
/* 559 */       nbt.putDouble("BorderWarningTime", this.warningTime);
/*     */     }
/*     */   }
/*     */   
/*     */   private class StaticArea implements Area {
/*     */     private final double size;
/*     */     private double boundWest;
/*     */     private double boundNorth;
/*     */     private double boundEast;
/*     */     private double boundSouth;
/*     */     private VoxelShape shape;
/*     */     
/*     */     public StaticArea(WorldBorder worldBorder, double size) {
/* 572 */       this.size = size;
/* 573 */       recalculateBounds();
/*     */     }
/*     */ 
/*     */     
/*     */     public double getBoundWest() {
/* 578 */       return this.boundWest;
/*     */     }
/*     */ 
/*     */     
/*     */     public double getBoundEast() {
/* 583 */       return this.boundEast;
/*     */     }
/*     */ 
/*     */     
/*     */     public double getBoundNorth() {
/* 588 */       return this.boundNorth;
/*     */     }
/*     */ 
/*     */     
/*     */     public double getBoundSouth() {
/* 593 */       return this.boundSouth;
/*     */     }
/*     */ 
/*     */     
/*     */     public double getSize() {
/* 598 */       return this.size;
/*     */     }
/*     */ 
/*     */     
/*     */     public WorldBorderStage getStage() {
/* 603 */       return WorldBorderStage.STATIONARY;
/*     */     }
/*     */ 
/*     */     
/*     */     public double getShrinkingSpeed() {
/* 608 */       return 0.0D;
/*     */     }
/*     */ 
/*     */     
/*     */     public long getSizeLerpTime() {
/* 613 */       return 0L;
/*     */     }
/*     */ 
/*     */     
/*     */     public double getSizeLerpTarget() {
/* 618 */       return this.size;
/*     */     }
/*     */     
/*     */     private void recalculateBounds() {
/* 622 */       this.boundWest = MathHelper.clamp(this.field_12748.getCenterX() - this.size / 2.0D, -this.field_12748.maxRadius, this.field_12748.maxRadius);
/* 623 */       this.boundNorth = MathHelper.clamp(this.field_12748.getCenterZ() - this.size / 2.0D, -this.field_12748.maxRadius, this.field_12748.maxRadius);
/*     */ 
/*     */       
/* 626 */       this.boundEast = MathHelper.clamp(this.field_12748.getCenterX() + this.size / 2.0D, -this.field_12748.maxRadius, this.field_12748.maxRadius);
/* 627 */       this.boundSouth = MathHelper.clamp(this.field_12748.getCenterZ() + this.size / 2.0D, -this.field_12748.maxRadius, this.field_12748.maxRadius);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 632 */       this.shape = VoxelShapes.combineAndSimplify(VoxelShapes.UNBOUNDED, VoxelShapes.cuboid(
/* 633 */             Math.floor(getBoundWest()), Double.NEGATIVE_INFINITY, Math.floor(getBoundNorth()), 
/*     */ 
/*     */             
/* 636 */             Math.ceil(getBoundEast()), Double.POSITIVE_INFINITY, Math.ceil(getBoundSouth())), BooleanBiFunction.ONLY_FIRST);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void onMaxRadiusChanged() {
/* 646 */       recalculateBounds();
/*     */     }
/*     */ 
/*     */     
/*     */     public void onCenterChanged() {
/* 651 */       recalculateBounds();
/*     */     }
/*     */ 
/*     */     
/*     */     public WorldBorder.Area getAreaInstance() {
/* 656 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public VoxelShape asVoxelShape() {
/* 661 */       return this.shape;
/*     */     }
/*     */   }
/*     */   
/*     */   private static interface Area {
/*     */     double getBoundWest();
/*     */     
/*     */     double getBoundEast();
/*     */     
/*     */     double getBoundNorth();
/*     */     
/*     */     double getBoundSouth();
/*     */     
/*     */     double getSize();
/*     */     
/*     */     double getShrinkingSpeed();
/*     */     
/*     */     long getSizeLerpTime();
/*     */     
/*     */     double getSizeLerpTarget();
/*     */     
/*     */     WorldBorderStage getStage();
/*     */     
/*     */     void onMaxRadiusChanged();
/*     */     
/*     */     void onCenterChanged();
/*     */     
/*     */     Area getAreaInstance();
/*     */     
/*     */     VoxelShape asVoxelShape();
/*     */   }
/*     */   
/*     */   public static final class DistanceFromCamera extends Record {
/*     */     private final Direction direction;
/*     */     final double distance;
/*     */     
/*     */     public DistanceFromCamera(Direction direction, double d) {
/*     */       this.direction = direction;
/*     */       this.distance = d;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/border/WorldBorder$DistanceFromCamera;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/border/WorldBorder$DistanceFromCamera;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/border/WorldBorder$DistanceFromCamera;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/border/WorldBorder$DistanceFromCamera;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/border/WorldBorder$DistanceFromCamera;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/border/WorldBorder$DistanceFromCamera;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public Direction direction() {
/*     */       return this.direction;
/*     */     }
/*     */     
/*     */     public double distance() {
/*     */       return this.distance;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\border\WorldBorder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */