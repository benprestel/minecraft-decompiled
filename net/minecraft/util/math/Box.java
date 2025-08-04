/*     */ package net.minecraft.util.math;
/*     */ 
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Vector3f;
/*     */ import org.joml.Vector3fc;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Box
/*     */ {
/*     */   private static final double EPSILON = 1.0E-7D;
/*     */   public final double minX;
/*     */   public final double minY;
/*     */   public final double minZ;
/*     */   public final double maxX;
/*     */   public final double maxY;
/*     */   public final double maxZ;
/*     */   
/*     */   public Box(double x1, double y1, double z1, double x2, double y2, double z2) {
/*  32 */     this.minX = Math.min(x1, x2);
/*  33 */     this.minY = Math.min(y1, y2);
/*  34 */     this.minZ = Math.min(z1, z2);
/*  35 */     this.maxX = Math.max(x1, x2);
/*  36 */     this.maxY = Math.max(y1, y2);
/*  37 */     this.maxZ = Math.max(z1, z2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Box(BlockPos pos) {
/*  44 */     this(pos.getX(), pos.getY(), pos.getZ(), (pos.getX() + 1), (pos.getY() + 1), (pos.getZ() + 1));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Box(Vec3d pos1, Vec3d pos2) {
/*  51 */     this(pos1.x, pos1.y, pos1.z, pos2.x, pos2.y, pos2.z);
/*     */   }
/*     */   
/*     */   public static Box from(BlockBox mutable) {
/*  55 */     return new Box(mutable.getMinX(), mutable.getMinY(), mutable.getMinZ(), (mutable.getMaxX() + 1), (mutable.getMaxY() + 1), (mutable.getMaxZ() + 1));
/*     */   }
/*     */   
/*     */   public static Box from(Vec3d pos) {
/*  59 */     return new Box(pos.x, pos.y, pos.z, pos.x + 1.0D, pos.y + 1.0D, pos.z + 1.0D);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Box enclosing(BlockPos pos1, BlockPos pos2) {
/*  68 */     return new Box(Math.min(pos1.getX(), pos2.getX()), Math.min(pos1.getY(), pos2.getY()), Math.min(pos1.getZ(), pos2.getZ()), (Math.max(pos1.getX(), pos2.getX()) + 1), (Math.max(pos1.getY(), pos2.getY()) + 1), (Math.max(pos1.getZ(), pos2.getZ()) + 1));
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
/*     */   public Box withMinX(double minX) {
/*  82 */     return new Box(minX, this.minY, this.minZ, this.maxX, this.maxY, this.maxZ);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Box withMinY(double minY) {
/*  90 */     return new Box(this.minX, minY, this.minZ, this.maxX, this.maxY, this.maxZ);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Box withMinZ(double minZ) {
/*  98 */     return new Box(this.minX, this.minY, minZ, this.maxX, this.maxY, this.maxZ);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Box withMaxX(double maxX) {
/* 106 */     return new Box(this.minX, this.minY, this.minZ, maxX, this.maxY, this.maxZ);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Box withMaxY(double maxY) {
/* 114 */     return new Box(this.minX, this.minY, this.minZ, this.maxX, maxY, this.maxZ);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Box withMaxZ(double maxZ) {
/* 122 */     return new Box(this.minX, this.minY, this.minZ, this.maxX, this.maxY, maxZ);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double getMin(Direction.Axis axis) {
/* 129 */     return axis.choose(this.minX, this.minY, this.minZ);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double getMax(Direction.Axis axis) {
/* 136 */     return axis.choose(this.maxX, this.maxY, this.maxZ);
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 140 */     if (this == o)
/* 141 */       return true; 
/* 142 */     if (!(o instanceof Box))
/* 143 */       return false;  Box box = (Box)o;
/* 144 */     if (Double.compare(box.minX, this.minX) != 0)
/* 145 */       return false; 
/* 146 */     if (Double.compare(box.minY, this.minY) != 0)
/* 147 */       return false; 
/* 148 */     if (Double.compare(box.minZ, this.minZ) != 0)
/* 149 */       return false; 
/* 150 */     if (Double.compare(box.maxX, this.maxX) != 0) {
/* 151 */       return false;
/*     */     }
/* 153 */     return (Double.compare(box.maxY, this.maxY) != 0) ? false : ((Double.compare(box.maxZ, this.maxZ) == 0));
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 158 */     long l = Double.doubleToLongBits(this.minX);
/* 159 */     i = (int)(l ^ l >>> 32L);
/* 160 */     l = Double.doubleToLongBits(this.minY);
/* 161 */     i = 31 * i + (int)(l ^ l >>> 32L);
/* 162 */     l = Double.doubleToLongBits(this.minZ);
/* 163 */     i = 31 * i + (int)(l ^ l >>> 32L);
/* 164 */     l = Double.doubleToLongBits(this.maxX);
/* 165 */     i = 31 * i + (int)(l ^ l >>> 32L);
/* 166 */     l = Double.doubleToLongBits(this.maxY);
/* 167 */     i = 31 * i + (int)(l ^ l >>> 32L);
/* 168 */     l = Double.doubleToLongBits(this.maxZ);
/* 169 */     return 31 * i + (int)(l ^ l >>> 32L);
/*     */   }
/*     */   
/*     */   public Box shrink(double x, double y, double z) {
/* 173 */     double d = this.minX;
/* 174 */     double e = this.minY;
/* 175 */     double f = this.minZ;
/* 176 */     double g = this.maxX;
/* 177 */     double h = this.maxY;
/* 178 */     double i = this.maxZ;
/* 179 */     if (x < 0.0D) {
/* 180 */       d -= x;
/* 181 */     } else if (x > 0.0D) {
/* 182 */       g -= x;
/*     */     } 
/*     */     
/* 185 */     if (y < 0.0D) {
/* 186 */       e -= y;
/* 187 */     } else if (y > 0.0D) {
/* 188 */       h -= y;
/*     */     } 
/*     */     
/* 191 */     if (z < 0.0D) {
/* 192 */       f -= z;
/* 193 */     } else if (z > 0.0D) {
/* 194 */       i -= z;
/*     */     } 
/*     */     
/* 197 */     return new Box(d, e, f, g, h, i);
/*     */   }
/*     */   
/*     */   public Box stretch(Vec3d scale) {
/* 201 */     return stretch(scale.x, scale.y, scale.z);
/*     */   }
/*     */   
/*     */   public Box stretch(double x, double y, double z) {
/* 205 */     double d = this.minX;
/* 206 */     double e = this.minY;
/* 207 */     double f = this.minZ;
/* 208 */     double g = this.maxX;
/* 209 */     double h = this.maxY;
/* 210 */     double i = this.maxZ;
/* 211 */     if (x < 0.0D) {
/* 212 */       d += x;
/* 213 */     } else if (x > 0.0D) {
/* 214 */       g += x;
/*     */     } 
/*     */     
/* 217 */     if (y < 0.0D) {
/* 218 */       e += y;
/* 219 */     } else if (y > 0.0D) {
/* 220 */       h += y;
/*     */     } 
/*     */     
/* 223 */     if (z < 0.0D) {
/* 224 */       f += z;
/* 225 */     } else if (z > 0.0D) {
/* 226 */       i += z;
/*     */     } 
/*     */     
/* 229 */     return new Box(d, e, f, g, h, i);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Box expand(double x, double y, double z) {
/* 236 */     double d = this.minX - x;
/* 237 */     double e = this.minY - y;
/* 238 */     double f = this.minZ - z;
/* 239 */     double g = this.maxX + x;
/* 240 */     double h = this.maxY + y;
/* 241 */     double i = this.maxZ + z;
/* 242 */     return new Box(d, e, f, g, h, i);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Box expand(double value) {
/* 249 */     return expand(value, value, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Box intersection(Box box) {
/* 256 */     double d = Math.max(this.minX, box.minX);
/* 257 */     double e = Math.max(this.minY, box.minY);
/* 258 */     double f = Math.max(this.minZ, box.minZ);
/* 259 */     double g = Math.min(this.maxX, box.maxX);
/* 260 */     double h = Math.min(this.maxY, box.maxY);
/* 261 */     double i = Math.min(this.maxZ, box.maxZ);
/* 262 */     return new Box(d, e, f, g, h, i);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Box union(Box box) {
/* 269 */     double d = Math.min(this.minX, box.minX);
/* 270 */     double e = Math.min(this.minY, box.minY);
/* 271 */     double f = Math.min(this.minZ, box.minZ);
/* 272 */     double g = Math.max(this.maxX, box.maxX);
/* 273 */     double h = Math.max(this.maxY, box.maxY);
/* 274 */     double i = Math.max(this.maxZ, box.maxZ);
/* 275 */     return new Box(d, e, f, g, h, i);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Box offset(double x, double y, double z) {
/* 283 */     return new Box(this.minX + x, this.minY + y, this.minZ + z, this.maxX + x, this.maxY + y, this.maxZ + z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Box offset(BlockPos blockPos) {
/* 294 */     return new Box(this.minX + blockPos.getX(), this.minY + blockPos.getY(), this.minZ + blockPos.getZ(), this.maxX + blockPos.getX(), this.maxY + blockPos.getY(), this.maxZ + blockPos.getZ());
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
/*     */   public Box offset(Vec3d vec) {
/* 310 */     return offset(vec.x, vec.y, vec.z);
/*     */   }
/*     */   
/*     */   public Box offset(Vector3f offset) {
/* 314 */     return offset(offset.x, offset.y, offset.z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean intersects(Box box) {
/* 321 */     return intersects(box.minX, box.minY, box.minZ, box.maxX, box.maxY, box.maxZ);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean intersects(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
/* 328 */     return (this.minX < maxX && this.maxX > minX && this.minY < maxY && this.maxY > minY && this.minZ < maxZ && this.maxZ > minZ);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean intersects(Vec3d pos1, Vec3d pos2) {
/* 336 */     return intersects(Math.min(pos1.x, pos2.x), Math.min(pos1.y, pos2.y), Math.min(pos1.z, pos2.z), Math.max(pos1.x, pos2.x), Math.max(pos1.y, pos2.y), Math.max(pos1.z, pos2.z));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean contains(BlockPos pos) {
/* 342 */     return intersects(pos.getX(), pos.getY(), pos.getZ(), (pos.getX() + 1), (pos.getY() + 1), (pos.getZ() + 1));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean contains(Vec3d pos) {
/* 349 */     return contains(pos.x, pos.y, pos.z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean contains(double x, double y, double z) {
/* 356 */     return (x >= this.minX && x < this.maxX && y >= this.minY && y < this.maxY && z >= this.minZ && z < this.maxZ);
/*     */   }
/*     */   
/*     */   public double getAverageSideLength() {
/* 360 */     double d = getLengthX();
/* 361 */     double e = getLengthY();
/* 362 */     double f = getLengthZ();
/* 363 */     return (d + e + f) / 3.0D;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double getLengthX() {
/* 370 */     return this.maxX - this.minX;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double getLengthY() {
/* 377 */     return this.maxY - this.minY;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double getLengthZ() {
/* 384 */     return this.maxZ - this.minZ;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Box contract(double x, double y, double z) {
/* 391 */     return expand(-x, -y, -z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Box contract(double value) {
/* 398 */     return expand(-value);
/*     */   }
/*     */   
/*     */   public Optional<Vec3d> raycast(Vec3d from, Vec3d to) {
/* 402 */     return raycast(this.minX, this.minY, this.minZ, this.maxX, this.maxY, this.maxZ, from, to);
/*     */   }
/*     */   
/*     */   public static Optional<Vec3d> raycast(double minX, double minY, double minZ, double maxX, double maxY, double maxZ, Vec3d from, Vec3d to) {
/* 406 */     double[] ds = { 1.0D };
/* 407 */     double d = to.x - from.x;
/* 408 */     double e = to.y - from.y;
/* 409 */     double f = to.z - from.z;
/* 410 */     Direction direction = traceCollisionSide(minX, minY, minZ, maxX, maxY, maxZ, from, ds, null, d, e, f);
/* 411 */     if (direction == null) {
/* 412 */       return Optional.empty();
/*     */     }
/* 414 */     double g = ds[0];
/* 415 */     return Optional.of(from.add(g * d, g * e, g * f));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static BlockHitResult raycast(Iterable<Box> boxes, Vec3d from, Vec3d to, BlockPos pos) {
/* 421 */     double[] ds = { 1.0D };
/* 422 */     Direction direction = null;
/* 423 */     double d = to.x - from.x;
/* 424 */     double e = to.y - from.y;
/* 425 */     double f = to.z - from.z;
/*     */     
/* 427 */     for (Box box : boxes) {
/* 428 */       direction = traceCollisionSide(box.offset(pos), from, ds, direction, d, e, f);
/*     */     }
/*     */     
/* 431 */     if (direction == null) {
/* 432 */       return null;
/*     */     }
/* 434 */     double g = ds[0];
/* 435 */     return new BlockHitResult(from.add(g * d, g * e, g * f), direction, pos, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private static Direction traceCollisionSide(Box box, Vec3d intersectingVector, double[] traceDistanceResult, @Nullable Direction approachDirection, double deltaX, double deltaY, double deltaZ) {
/* 444 */     return traceCollisionSide(box.minX, box.minY, box.minZ, box.maxX, box.maxY, box.maxZ, intersectingVector, traceDistanceResult, approachDirection, deltaX, deltaY, deltaZ);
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
/*     */   @Nullable
/*     */   private static Direction traceCollisionSide(double minX, double minY, double minZ, double maxX, double maxY, double maxZ, Vec3d intersectingVector, double[] traceDistanceResult, @Nullable Direction approachDirection, double deltaX, double deltaY, double deltaZ) {
/* 463 */     if (deltaX > 1.0E-7D) {
/*     */       
/* 465 */       approachDirection = traceCollisionSide(traceDistanceResult, approachDirection, deltaX, deltaY, deltaZ, minX, minY, maxY, minZ, maxZ, Direction.WEST, intersectingVector.x, intersectingVector.y, intersectingVector.z);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 480 */     else if (deltaX < -1.0E-7D) {
/*     */       
/* 482 */       approachDirection = traceCollisionSide(traceDistanceResult, approachDirection, deltaX, deltaY, deltaZ, maxX, minY, maxY, minZ, maxZ, Direction.EAST, intersectingVector.x, intersectingVector.y, intersectingVector.z);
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
/* 499 */     if (deltaY > 1.0E-7D) {
/*     */       
/* 501 */       approachDirection = traceCollisionSide(traceDistanceResult, approachDirection, deltaY, deltaZ, deltaX, minY, minZ, maxZ, minX, maxX, Direction.DOWN, intersectingVector.y, intersectingVector.z, intersectingVector.x);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 516 */     else if (deltaY < -1.0E-7D) {
/*     */       
/* 518 */       approachDirection = traceCollisionSide(traceDistanceResult, approachDirection, deltaY, deltaZ, deltaX, maxY, minZ, maxZ, minX, maxX, Direction.UP, intersectingVector.y, intersectingVector.z, intersectingVector.x);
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
/* 535 */     if (deltaZ > 1.0E-7D) {
/*     */       
/* 537 */       approachDirection = traceCollisionSide(traceDistanceResult, approachDirection, deltaZ, deltaX, deltaY, minZ, minX, maxX, minY, maxY, Direction.NORTH, intersectingVector.z, intersectingVector.x, intersectingVector.y);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 552 */     else if (deltaZ < -1.0E-7D) {
/*     */       
/* 554 */       approachDirection = traceCollisionSide(traceDistanceResult, approachDirection, deltaZ, deltaX, deltaY, maxZ, minX, maxX, minY, maxY, Direction.SOUTH, intersectingVector.z, intersectingVector.x, intersectingVector.y);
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
/* 571 */     return approachDirection;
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
/*     */   @Nullable
/*     */   private static Direction traceCollisionSide(double[] traceDistanceResult, @Nullable Direction approachDirection, double deltaX, double deltaY, double deltaZ, double begin, double minX, double maxX, double minZ, double maxZ, Direction resultDirection, double startX, double startY, double startZ) {
/* 591 */     double d = (begin - startX) / deltaX;
/* 592 */     double e = startY + d * deltaY;
/* 593 */     double f = startZ + d * deltaZ;
/* 594 */     if (0.0D < d && d < traceDistanceResult[0] && minX - 1.0E-7D < e && e < maxX + 1.0E-7D && minZ - 1.0E-7D < f && f < maxZ + 1.0E-7D) {
/* 595 */       traceDistanceResult[0] = d;
/* 596 */       return resultDirection;
/*     */     } 
/* 598 */     return approachDirection;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean collides(Vec3d pos, List<Box> boundingBoxes) {
/* 603 */     Vec3d vec3d = getCenter();
/* 604 */     Vec3d vec3d2 = vec3d.add(pos);
/*     */     
/* 606 */     for (Box box : boundingBoxes) {
/* 607 */       Box box2 = box.expand(getLengthX() * 0.5D, getLengthY() * 0.5D, getLengthZ() * 0.5D);
/* 608 */       if (box2.contains(vec3d2) || box2.contains(vec3d)) {
/* 609 */         return true;
/*     */       }
/*     */       
/* 612 */       if (box2.raycast(vec3d, vec3d2).isPresent()) {
/* 613 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 617 */     return false;
/*     */   }
/*     */   
/*     */   public double squaredMagnitude(Vec3d pos) {
/* 621 */     double d = Math.max(Math.max(this.minX - pos.x, pos.x - this.maxX), 0.0D);
/* 622 */     double e = Math.max(Math.max(this.minY - pos.y, pos.y - this.maxY), 0.0D);
/* 623 */     double f = Math.max(Math.max(this.minZ - pos.z, pos.z - this.maxZ), 0.0D);
/* 624 */     return MathHelper.squaredMagnitude(d, e, f);
/*     */   }
/*     */   
/*     */   public double squaredMagnitude(Box other) {
/* 628 */     double d = Math.max(Math.max(this.minX - other.maxX, other.minX - this.maxX), 0.0D);
/* 629 */     double e = Math.max(Math.max(this.minY - other.maxY, other.minY - this.maxY), 0.0D);
/* 630 */     double f = Math.max(Math.max(this.minZ - other.maxZ, other.minZ - this.maxZ), 0.0D);
/* 631 */     return MathHelper.squaredMagnitude(d, e, f);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 635 */     return "AABB[" + this.minX + ", " + this.minY + ", " + this.minZ + "] -> [" + this.maxX + ", " + this.maxY + ", " + this.maxZ + "]";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isNaN() {
/* 643 */     return (Double.isNaN(this.minX) || Double.isNaN(this.minY) || Double.isNaN(this.minZ) || Double.isNaN(this.maxX) || Double.isNaN(this.maxY) || Double.isNaN(this.maxZ));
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
/*     */   public Vec3d getCenter() {
/* 655 */     return new Vec3d(MathHelper.lerp(0.5D, this.minX, this.maxX), MathHelper.lerp(0.5D, this.minY, this.maxY), MathHelper.lerp(0.5D, this.minZ, this.maxZ));
/*     */   }
/*     */   
/*     */   public Vec3d getHorizontalCenter() {
/* 659 */     return new Vec3d(MathHelper.lerp(0.5D, this.minX, this.maxX), this.minY, MathHelper.lerp(0.5D, this.minZ, this.maxZ));
/*     */   }
/*     */   
/*     */   public Vec3d getMinPos() {
/* 663 */     return new Vec3d(this.minX, this.minY, this.minZ);
/*     */   }
/*     */   
/*     */   public Vec3d getMaxPos() {
/* 667 */     return new Vec3d(this.maxX, this.maxY, this.maxZ);
/*     */   }
/*     */   
/*     */   public static Box of(Vec3d center, double dx, double dy, double dz) {
/* 671 */     return new Box(center.x - dx / 2.0D, center.y - dy / 2.0D, center.z - dz / 2.0D, center.x + dx / 2.0D, center.y + dy / 2.0D, center.z + dz / 2.0D);
/*     */   }
/*     */   
/*     */   public static class Builder {
/*     */     private float minX = Float.POSITIVE_INFINITY;
/*     */     private float minY = Float.POSITIVE_INFINITY;
/*     */     private float minZ = Float.POSITIVE_INFINITY;
/*     */     private float maxX = Float.NEGATIVE_INFINITY;
/*     */     private float maxY = Float.NEGATIVE_INFINITY;
/*     */     private float maxZ = Float.NEGATIVE_INFINITY;
/*     */     
/*     */     public void encompass(Vector3fc vec) {
/* 683 */       this.minX = Math.min(this.minX, vec.x());
/* 684 */       this.minY = Math.min(this.minY, vec.y());
/* 685 */       this.minZ = Math.min(this.minZ, vec.z());
/* 686 */       this.maxX = Math.max(this.maxX, vec.x());
/* 687 */       this.maxY = Math.max(this.maxY, vec.y());
/* 688 */       this.maxZ = Math.max(this.maxZ, vec.z());
/*     */     }
/*     */     
/*     */     public Box build() {
/* 692 */       return new Box(this.minX, this.minY, this.minZ, this.maxX, this.maxY, this.maxZ);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\Box.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */