/*     */ package net.minecraft.util.shape;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.math.DoubleMath;
/*     */ import it.unimi.dsi.fastutil.doubles.DoubleList;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.function.BooleanBiFunction;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.AxisCycleDirection;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class VoxelShape {
/*     */   protected final VoxelSet voxels;
/*     */   @Nullable
/*     */   private VoxelShape[] shapeCache;
/*     */   
/*     */   protected VoxelShape(VoxelSet voxels) {
/*  26 */     this.voxels = voxels;
/*     */   }
/*     */   
/*     */   public double getMin(Direction.Axis axis) {
/*  30 */     int i = this.voxels.getMin(axis);
/*  31 */     return (i >= this.voxels.getSize(axis)) ? Double.POSITIVE_INFINITY : getPointPosition(axis, i);
/*     */   }
/*     */   
/*     */   public double getMax(Direction.Axis axis) {
/*  35 */     int i = this.voxels.getMax(axis);
/*  36 */     return (i <= 0) ? Double.NEGATIVE_INFINITY : getPointPosition(axis, i);
/*     */   }
/*     */   
/*     */   public Box getBoundingBox() {
/*  40 */     if (isEmpty()) {
/*  41 */       throw (UnsupportedOperationException)Util.getFatalOrPause(new UnsupportedOperationException("No bounds for empty shape."));
/*     */     }
/*     */     
/*  44 */     return new Box(getMin(Direction.Axis.X), getMin(Direction.Axis.Y), getMin(Direction.Axis.Z), getMax(Direction.Axis.X), getMax(Direction.Axis.Y), getMax(Direction.Axis.Z));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public VoxelShape asCuboid() {
/*  55 */     if (isEmpty()) {
/*  56 */       return VoxelShapes.empty();
/*     */     }
/*  58 */     return VoxelShapes.cuboid(getMin(Direction.Axis.X), getMin(Direction.Axis.Y), getMin(Direction.Axis.Z), getMax(Direction.Axis.X), getMax(Direction.Axis.Y), getMax(Direction.Axis.Z));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected double getPointPosition(Direction.Axis axis, int index) {
/*  68 */     return getPointPositions(axis).getDouble(index);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/*  74 */     return this.voxels.isEmpty();
/*     */   }
/*     */   
/*     */   public VoxelShape offset(Vec3d vec3d) {
/*  78 */     return offset(vec3d.x, vec3d.y, vec3d.z);
/*     */   }
/*     */   
/*     */   public VoxelShape offset(Vec3i vec) {
/*  82 */     return offset(vec.getX(), vec.getY(), vec.getZ());
/*     */   }
/*     */   
/*     */   public VoxelShape offset(double x, double y, double z) {
/*  86 */     if (isEmpty()) {
/*  87 */       return VoxelShapes.empty();
/*     */     }
/*  89 */     return new ArrayVoxelShape(this.voxels, (DoubleList)new OffsetDoubleList(
/*  90 */           getPointPositions(Direction.Axis.X), x), (DoubleList)new OffsetDoubleList(
/*  91 */           getPointPositions(Direction.Axis.Y), y), (DoubleList)new OffsetDoubleList(
/*  92 */           getPointPositions(Direction.Axis.Z), z));
/*     */   }
/*     */ 
/*     */   
/*     */   public VoxelShape simplify() {
/*  97 */     VoxelShape[] voxelShapes = { VoxelShapes.empty() };
/*  98 */     forEachBox((minX, minY, minZ, maxX, maxY, maxZ) -> voxelShapes[0] = VoxelShapes.combine(voxelShapes[0], VoxelShapes.cuboid(minX, minY, minZ, maxX, maxY, maxZ), BooleanBiFunction.OR));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 103 */     return voxelShapes[0];
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void forEachEdge(VoxelShapes.BoxConsumer consumer) {
/* 109 */     this.voxels.forEachEdge((minX, minY, minZ, maxX, maxY, maxZ) -> boxConsumer.consume(getPointPosition(Direction.Axis.X, minX), getPointPosition(Direction.Axis.Y, minY), getPointPosition(Direction.Axis.Z, minZ), getPointPosition(Direction.Axis.X, maxX), getPointPosition(Direction.Axis.Y, maxY), getPointPosition(Direction.Axis.Z, maxZ)), true);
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
/*     */   public void forEachBox(VoxelShapes.BoxConsumer consumer) {
/* 122 */     DoubleList doubleList = getPointPositions(Direction.Axis.X);
/* 123 */     DoubleList doubleList2 = getPointPositions(Direction.Axis.Y);
/* 124 */     DoubleList doubleList3 = getPointPositions(Direction.Axis.Z);
/*     */ 
/*     */     
/* 127 */     this.voxels.forEachBox((minX, minY, minZ, maxX, maxY, maxZ) -> boxConsumer.consume(doubleList.getDouble(minX), doubleList2.getDouble(minY), doubleList3.getDouble(minZ), doubleList.getDouble(maxX), doubleList2.getDouble(maxY), doubleList3.getDouble(maxZ)), true);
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
/*     */   public List<Box> getBoundingBoxes() {
/* 140 */     List<Box> list = Lists.newArrayList();
/* 141 */     forEachBox((x1, y1, z1, x2, y2, z2) -> list.add(new Box(x1, y1, z1, x2, y2, z2)));
/* 142 */     return list;
/*     */   }
/*     */   
/*     */   public double getStartingCoord(Direction.Axis axis, double from, double to) {
/* 146 */     Direction.Axis axis2 = AxisCycleDirection.FORWARD.cycle(axis);
/* 147 */     Direction.Axis axis3 = AxisCycleDirection.BACKWARD.cycle(axis);
/* 148 */     int i = getCoordIndex(axis2, from);
/* 149 */     int j = getCoordIndex(axis3, to);
/* 150 */     int k = this.voxels.getStartingAxisCoord(axis, i, j);
/* 151 */     return (k >= this.voxels.getSize(axis)) ? Double.POSITIVE_INFINITY : getPointPosition(axis, k);
/*     */   }
/*     */   
/*     */   public double getEndingCoord(Direction.Axis axis, double from, double to) {
/* 155 */     Direction.Axis axis2 = AxisCycleDirection.FORWARD.cycle(axis);
/* 156 */     Direction.Axis axis3 = AxisCycleDirection.BACKWARD.cycle(axis);
/* 157 */     int i = getCoordIndex(axis2, from);
/* 158 */     int j = getCoordIndex(axis3, to);
/* 159 */     int k = this.voxels.getEndingAxisCoord(axis, i, j);
/* 160 */     return (k <= 0) ? Double.NEGATIVE_INFINITY : getPointPosition(axis, k);
/*     */   }
/*     */   
/*     */   protected int getCoordIndex(Direction.Axis axis, double coord) {
/* 164 */     return MathHelper.binarySearch(0, this.voxels.getSize(axis) + 1, i -> (d < getPointPosition(axis, i))) - 1;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public BlockHitResult raycast(Vec3d start, Vec3d end, BlockPos pos) {
/* 169 */     if (isEmpty()) {
/* 170 */       return null;
/*     */     }
/* 172 */     Vec3d vec3d = end.subtract(start);
/* 173 */     if (vec3d.lengthSquared() < 1.0E-7D) {
/* 174 */       return null;
/*     */     }
/* 176 */     Vec3d vec3d2 = start.add(vec3d.multiply(0.001D));
/* 177 */     if (this.voxels.inBoundsAndContains(getCoordIndex(Direction.Axis.X, vec3d2.x - pos.getX()), getCoordIndex(Direction.Axis.Y, vec3d2.y - pos.getY()), getCoordIndex(Direction.Axis.Z, vec3d2.z - pos.getZ())))
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 183 */       return new BlockHitResult(vec3d2, Direction.getFacing(vec3d.x, vec3d.y, vec3d.z).getOpposite(), pos, true); } 
/* 184 */     return Box.raycast(getBoundingBoxes(), start, end, pos);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Optional<Vec3d> getClosestPointTo(Vec3d target) {
/* 193 */     if (isEmpty()) {
/* 194 */       return Optional.empty();
/*     */     }
/* 196 */     Vec3d[] vec3ds = new Vec3d[1];
/* 197 */     forEachBox((minX, minY, minZ, maxX, maxY, maxZ) -> {
/*     */           double d = MathHelper.clamp(vec3d.getX(), minX, maxX);
/*     */           double e = MathHelper.clamp(vec3d.getY(), minY, maxY);
/*     */           double f = MathHelper.clamp(vec3d.getZ(), minZ, maxZ);
/*     */           if (vec3ds[0] == null || vec3d.squaredDistanceTo(d, e, f) < vec3d.squaredDistanceTo(vec3ds[0])) {
/*     */             vec3ds[0] = new Vec3d(d, e, f);
/*     */           }
/*     */         });
/* 205 */     return Optional.of(vec3ds[0]);
/*     */   }
/*     */ 
/*     */   
/*     */   public VoxelShape getFace(Direction facing) {
/* 210 */     if (isEmpty() || this == VoxelShapes.fullCube())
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
/* 224 */       return this; }  if (this.shapeCache != null) {
/*     */       VoxelShape voxelShape1 = this.shapeCache[facing.ordinal()]; if (voxelShape1 != null)
/*     */         return voxelShape1; 
/*     */     } else {
/*     */       this.shapeCache = new VoxelShape[6];
/* 229 */     }  VoxelShape voxelShape = getUncachedFace(facing); this.shapeCache[facing.ordinal()] = voxelShape; return voxelShape; } private VoxelShape getUncachedFace(Direction facing) { Direction.Axis axis = facing.getAxis();
/* 230 */     if (isSquare(axis)) {
/* 231 */       return this;
/*     */     }
/* 233 */     Direction.AxisDirection axisDirection = facing.getDirection();
/* 234 */     int i = getCoordIndex(axis, (axisDirection == Direction.AxisDirection.POSITIVE) ? 0.9999999D : 1.0E-7D);
/* 235 */     SlicedVoxelShape slicedVoxelShape = new SlicedVoxelShape(this, axis, i);
/* 236 */     if (slicedVoxelShape.isEmpty()) {
/* 237 */       return VoxelShapes.empty();
/*     */     }
/* 239 */     return slicedVoxelShape.isCube() ? VoxelShapes.fullCube() : slicedVoxelShape; }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean isCube() {
/* 245 */     for (Direction.Axis axis : Direction.Axis.VALUES) {
/* 246 */       if (!isSquare(axis)) {
/* 247 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 251 */     return true;
/*     */   }
/*     */   
/*     */   private boolean isSquare(Direction.Axis axis) {
/* 255 */     DoubleList doubleList = getPointPositions(axis);
/* 256 */     return (doubleList.size() == 2 && DoubleMath.fuzzyEquals(doubleList.getDouble(0), 0.0D, 1.0E-7D) && DoubleMath.fuzzyEquals(doubleList.getDouble(1), 1.0D, 1.0E-7D));
/*     */   }
/*     */   
/*     */   public double calculateMaxDistance(Direction.Axis axis, Box box, double maxDist) {
/* 260 */     return calculateMaxDistance(AxisCycleDirection.between(axis, Direction.Axis.X), box, maxDist);
/*     */   }
/*     */   
/*     */   protected double calculateMaxDistance(AxisCycleDirection axisCycle, Box box, double maxDist) {
/* 264 */     if (isEmpty())
/* 265 */       return maxDist; 
/* 266 */     if (Math.abs(maxDist) < 1.0E-7D) {
/* 267 */       return 0.0D;
/*     */     }
/* 269 */     AxisCycleDirection axisCycleDirection = axisCycle.opposite();
/* 270 */     Direction.Axis axis = axisCycleDirection.cycle(Direction.Axis.X);
/* 271 */     Direction.Axis axis2 = axisCycleDirection.cycle(Direction.Axis.Y);
/* 272 */     Direction.Axis axis3 = axisCycleDirection.cycle(Direction.Axis.Z);
/* 273 */     double d = box.getMax(axis);
/* 274 */     double e = box.getMin(axis);
/* 275 */     int i = getCoordIndex(axis, e + 1.0E-7D);
/* 276 */     int j = getCoordIndex(axis, d - 1.0E-7D);
/* 277 */     int k = Math.max(0, getCoordIndex(axis2, box.getMin(axis2) + 1.0E-7D));
/* 278 */     int l = Math.min(this.voxels.getSize(axis2), getCoordIndex(axis2, box.getMax(axis2) - 1.0E-7D) + 1);
/* 279 */     int m = Math.max(0, getCoordIndex(axis3, box.getMin(axis3) + 1.0E-7D));
/* 280 */     int n = Math.min(this.voxels.getSize(axis3), getCoordIndex(axis3, box.getMax(axis3) - 1.0E-7D) + 1);
/* 281 */     int o = this.voxels.getSize(axis);
/* 282 */     if (maxDist > 0.0D) {
/* 283 */       for (int p = j + 1; p < o; p++) {
/* 284 */         for (int q = k; q < l; q++) {
/* 285 */           for (int r = m; r < n; r++) {
/* 286 */             if (this.voxels.inBoundsAndContains(axisCycleDirection, p, q, r)) {
/* 287 */               double f = getPointPosition(axis, p) - d;
/* 288 */               if (f >= -1.0E-7D) {
/* 289 */                 maxDist = Math.min(maxDist, f);
/*     */               }
/*     */               
/* 292 */               return maxDist;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/* 297 */     } else if (maxDist < 0.0D) {
/* 298 */       for (int p = i - 1; p >= 0; p--) {
/* 299 */         for (int q = k; q < l; q++) {
/* 300 */           for (int r = m; r < n; r++) {
/* 301 */             if (this.voxels.inBoundsAndContains(axisCycleDirection, p, q, r)) {
/* 302 */               double f = getPointPosition(axis, p + 1) - e;
/* 303 */               if (f <= 1.0E-7D) {
/* 304 */                 maxDist = Math.max(maxDist, f);
/*     */               }
/*     */               
/* 307 */               return maxDist;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 314 */     return maxDist;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 319 */     return super.equals(object);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 323 */     return isEmpty() ? "EMPTY" : ("VoxelShape[" + String.valueOf(getBoundingBox()) + "]");
/*     */   }
/*     */   
/*     */   public abstract DoubleList getPointPositions(Direction.Axis paramAxis);
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\shape\VoxelShape.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */