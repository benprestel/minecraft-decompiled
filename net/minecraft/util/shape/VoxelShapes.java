/*     */ package net.minecraft.util.shape;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.google.common.math.DoubleMath;
/*     */ import com.google.common.math.IntMath;
/*     */ import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
/*     */ import it.unimi.dsi.fastutil.doubles.DoubleList;
/*     */ import java.util.Arrays;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.block.enums.BlockFace;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.function.BooleanBiFunction;
/*     */ import net.minecraft.util.math.AxisCycleDirection;
/*     */ import net.minecraft.util.math.AxisRotation;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.DirectionTransformation;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class VoxelShapes
/*     */ {
/*     */   public static final double MIN_SIZE = 1.0E-7D;
/*     */   public static final double field_31881 = 1.0E-6D;
/*     */   private static final VoxelShape FULL_CUBE;
/*     */   private static final Vec3d BLOCK_CENTER = new Vec3d(0.5D, 0.5D, 0.5D);
/*     */   public static final VoxelShape UNBOUNDED = cuboid(Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY);
/*     */   private static final VoxelShape EMPTY = new ArrayVoxelShape(new BitSetVoxelSet(0, 0, 0), (DoubleList)new DoubleArrayList(new double[] { 0.0D }, ), (DoubleList)new DoubleArrayList(new double[] { 0.0D }, ), (DoubleList)new DoubleArrayList(new double[] { 0.0D }));
/*     */   
/*     */   public static VoxelShape empty() {
/*  39 */     return EMPTY;
/*     */   }
/*     */   
/*     */   public static VoxelShape fullCube() {
/*  43 */     return FULL_CUBE;
/*     */   }
/*     */   
/*     */   public static VoxelShape cuboid(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
/*  47 */     if (minX > maxX || minY > maxY || minZ > maxZ)
/*     */     {
/*     */       
/*  50 */       throw new IllegalArgumentException("The min values need to be smaller or equals to the max values"); } 
/*     */     return cuboidUnchecked(minX, minY, minZ, maxX, maxY, maxZ);
/*     */   }
/*     */   
/*     */   public static VoxelShape cuboidUnchecked(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
/*  55 */     if (maxX - minX < 1.0E-7D || maxY - minY < 1.0E-7D || maxZ - minZ < 1.0E-7D)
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
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  86 */       return empty(); }  int i = findRequiredBitResolution(minX, maxX); int j = findRequiredBitResolution(minY, maxY); int k = findRequiredBitResolution(minZ, maxZ); if (i < 0 || j < 0 || k < 0)
/*     */       return new ArrayVoxelShape(FULL_CUBE.voxels, (DoubleList)DoubleArrayList.wrap(new double[] { minX, maxX }, ), (DoubleList)DoubleArrayList.wrap(new double[] { minY, maxY }, ), (DoubleList)DoubleArrayList.wrap(new double[] { minZ, maxZ }));  if (i == 0 && j == 0 && k == 0)
/*     */       return fullCube();  int l = 1 << i; int m = 1 << j;
/*     */     int n = 1 << k;
/*     */     BitSetVoxelSet bitSetVoxelSet = BitSetVoxelSet.create(l, m, n, (int)Math.round(minX * l), (int)Math.round(minY * m), (int)Math.round(minZ * n), (int)Math.round(maxX * l), (int)Math.round(maxY * m), (int)Math.round(maxZ * n));
/*  91 */     return new SimpleVoxelShape(bitSetVoxelSet); } public static VoxelShape cuboid(Box box) { return cuboidUnchecked(box.minX, box.minY, box.minZ, box.maxX, box.maxY, box.maxZ); }
/*     */ 
/*     */   
/*     */   @VisibleForTesting
/*     */   protected static int findRequiredBitResolution(double min, double max) {
/*  96 */     if (min < -1.0E-7D || max > 1.0000001D)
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
/* 110 */       return -1; }  for (int i = 0; i <= 3; i++) {
/*     */       int j = 1 << i; double d = min * j; double e = max * j; boolean bl = (Math.abs(d - Math.round(d)) < 1.0E-7D * j); boolean bl2 = (Math.abs(e - Math.round(e)) < 1.0E-7D * j);
/*     */       if (bl && bl2)
/*     */         return i; 
/*     */     } 
/* 115 */     return -1; } protected static long lcm(int a, int b) { return a * (b / IntMath.gcd(a, b)); }
/*     */ 
/*     */   
/*     */   public static VoxelShape union(VoxelShape first, VoxelShape second) {
/* 119 */     return combineAndSimplify(first, second, BooleanBiFunction.OR);
/*     */   }
/*     */   
/*     */   public static VoxelShape union(VoxelShape first, VoxelShape... others) {
/* 123 */     return Arrays.<VoxelShape>stream(others).reduce(first, VoxelShapes::union);
/*     */   }
/*     */   
/*     */   public static VoxelShape combineAndSimplify(VoxelShape first, VoxelShape second, BooleanBiFunction function) {
/* 127 */     return combine(first, second, function).simplify();
/*     */   }
/*     */   
/*     */   public static VoxelShape combine(VoxelShape one, VoxelShape two, BooleanBiFunction function) {
/* 131 */     if (function.apply(false, false))
/* 132 */       throw (IllegalArgumentException)Util.getFatalOrPause(new IllegalArgumentException()); 
/* 133 */     if (one == two) {
/* 134 */       return function.apply(true, true) ? one : empty();
/*     */     }
/* 136 */     boolean bl = function.apply(true, false);
/* 137 */     boolean bl2 = function.apply(false, true);
/* 138 */     if (one.isEmpty())
/* 139 */       return bl2 ? two : empty(); 
/* 140 */     if (two.isEmpty()) {
/* 141 */       return bl ? one : empty();
/*     */     }
/* 143 */     PairList pairList = createListPair(1, one.getPointPositions(Direction.Axis.X), two.getPointPositions(Direction.Axis.X), bl, bl2);
/* 144 */     PairList pairList2 = createListPair(pairList.size() - 1, one.getPointPositions(Direction.Axis.Y), two.getPointPositions(Direction.Axis.Y), bl, bl2);
/*     */     
/* 146 */     PairList pairList3 = createListPair((pairList.size() - 1) * (pairList2.size() - 1), one.getPointPositions(Direction.Axis.Z), two.getPointPositions(Direction.Axis.Z), bl, bl2);
/*     */     
/* 148 */     BitSetVoxelSet bitSetVoxelSet = BitSetVoxelSet.combine(one.voxels, two.voxels, pairList, pairList2, pairList3, function);
/* 149 */     if (pairList instanceof FractionalPairList && pairList2 instanceof FractionalPairList && pairList3 instanceof FractionalPairList)
/* 150 */       return new SimpleVoxelShape(bitSetVoxelSet); 
/* 151 */     return new ArrayVoxelShape(bitSetVoxelSet, pairList.getPairs(), pairList2.getPairs(), pairList3.getPairs());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean matchesAnywhere(VoxelShape shape1, VoxelShape shape2, BooleanBiFunction predicate) {
/* 157 */     if (predicate.apply(false, false)) {
/* 158 */       throw (IllegalArgumentException)Util.getFatalOrPause(new IllegalArgumentException());
/*     */     }
/* 160 */     boolean bl = shape1.isEmpty();
/* 161 */     boolean bl2 = shape2.isEmpty();
/* 162 */     if (bl || bl2)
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
/* 187 */       return predicate.apply(!bl, !bl2); }  if (shape1 == shape2)
/*     */       return predicate.apply(true, true);  boolean bl3 = predicate.apply(true, false); boolean bl4 = predicate.apply(false, true); for (Direction.Axis axis : AxisCycleDirection.AXES) {
/*     */       if (shape1.getMax(axis) < shape2.getMin(axis) - 1.0E-7D)
/*     */         return (bl3 || bl4);  if (shape2.getMax(axis) < shape1.getMin(axis) - 1.0E-7D)
/*     */         return (bl3 || bl4); 
/*     */     }  PairList pairList = createListPair(1, shape1.getPointPositions(Direction.Axis.X), shape2.getPointPositions(Direction.Axis.X), bl3, bl4); PairList pairList2 = createListPair(pairList.size() - 1, shape1.getPointPositions(Direction.Axis.Y), shape2.getPointPositions(Direction.Axis.Y), bl3, bl4); PairList pairList3 = createListPair((pairList.size() - 1) * (pairList2.size() - 1), shape1.getPointPositions(Direction.Axis.Z), shape2.getPointPositions(Direction.Axis.Z), bl3, bl4);
/* 193 */     return matchesAnywhere(pairList, pairList2, pairList3, shape1.voxels, shape2.voxels, predicate); } private static boolean matchesAnywhere(PairList mergedX, PairList mergedY, PairList mergedZ, VoxelSet shape1, VoxelSet shape2, BooleanBiFunction predicate) { return !mergedX.forEachPair((x1, x2, index1) -> pairList.forEachPair(())); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static double calculateMaxOffset(Direction.Axis axis, Box box, Iterable<VoxelShape> shapes, double maxDist) {
/* 203 */     for (VoxelShape voxelShape : shapes) {
/* 204 */       if (Math.abs(maxDist) < 1.0E-7D) {
/* 205 */         return 0.0D;
/*     */       }
/*     */       
/* 208 */       maxDist = voxelShape.calculateMaxDistance(axis, box, maxDist);
/*     */     } 
/*     */     
/* 211 */     return maxDist;
/*     */   }
/*     */   
/*     */   public static boolean isSideCovered(VoxelShape shape, VoxelShape neighbor, Direction direction) {
/* 215 */     if (shape == fullCube() && neighbor == fullCube())
/* 216 */       return true; 
/* 217 */     if (neighbor.isEmpty()) {
/* 218 */       return false;
/*     */     }
/* 220 */     Direction.Axis axis = direction.getAxis();
/* 221 */     Direction.AxisDirection axisDirection = direction.getDirection();
/* 222 */     VoxelShape voxelShape = (axisDirection == Direction.AxisDirection.POSITIVE) ? shape : neighbor;
/* 223 */     VoxelShape voxelShape2 = (axisDirection == Direction.AxisDirection.POSITIVE) ? neighbor : shape;
/* 224 */     BooleanBiFunction booleanBiFunction = (axisDirection == Direction.AxisDirection.POSITIVE) ? BooleanBiFunction.ONLY_FIRST : BooleanBiFunction.ONLY_SECOND;
/* 225 */     return (DoubleMath.fuzzyEquals(voxelShape.getMax(axis), 1.0D, 1.0E-7D) && 
/* 226 */       DoubleMath.fuzzyEquals(voxelShape2.getMin(axis), 0.0D, 1.0E-7D) && 
/*     */       
/* 228 */       !matchesAnywhere(new SlicedVoxelShape(voxelShape, axis, voxelShape.voxels.getSize(axis) - 1), new SlicedVoxelShape(voxelShape2, axis, 0), booleanBiFunction));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean adjacentSidesCoverSquare(VoxelShape one, VoxelShape two, Direction direction) {
/* 234 */     if (one == fullCube() || two == fullCube())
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
/* 253 */       return true; }  Direction.Axis axis = direction.getAxis(); Direction.AxisDirection axisDirection = direction.getDirection(); VoxelShape voxelShape = (axisDirection == Direction.AxisDirection.POSITIVE) ? one : two; VoxelShape voxelShape2 = (axisDirection == Direction.AxisDirection.POSITIVE) ? two : one;
/*     */     if (!DoubleMath.fuzzyEquals(voxelShape.getMax(axis), 1.0D, 1.0E-7D))
/*     */       voxelShape = empty(); 
/*     */     if (!DoubleMath.fuzzyEquals(voxelShape2.getMin(axis), 0.0D, 1.0E-7D))
/*     */       voxelShape2 = empty(); 
/* 258 */     return !matchesAnywhere(fullCube(), combine(new SlicedVoxelShape(voxelShape, axis, voxelShape.voxels.getSize(axis) - 1), new SlicedVoxelShape(voxelShape2, axis, 0), BooleanBiFunction.OR), BooleanBiFunction.ONLY_FIRST); } public static boolean unionCoversFullCube(VoxelShape one, VoxelShape two) { if (one == fullCube() || two == fullCube()) {
/* 259 */       return true;
/*     */     }
/* 261 */     return (one.isEmpty() && two.isEmpty()) ? false : (!matchesAnywhere(fullCube(), combine(one, two, BooleanBiFunction.OR), BooleanBiFunction.ONLY_FIRST)); }
/*     */ 
/*     */ 
/*     */   
/*     */   @VisibleForTesting
/*     */   protected static PairList createListPair(int size, DoubleList first, DoubleList second, boolean includeFirst, boolean includeSecond) {
/* 267 */     int i = first.size() - 1;
/* 268 */     int j = second.size() - 1;
/* 269 */     if (first instanceof FractionalDoubleList && second instanceof FractionalDoubleList) {
/* 270 */       long l = lcm(i, j);
/* 271 */       if (size * l <= 256L) {
/* 272 */         return new FractionalPairList(i, j);
/*     */       }
/*     */     } 
/*     */     
/* 276 */     if (first.getDouble(i) < second.getDouble(0) - 1.0E-7D)
/* 277 */       return new DisjointPairList(first, second, false); 
/* 278 */     if (second.getDouble(j) < first.getDouble(0) - 1.0E-7D) {
/* 279 */       return new DisjointPairList(second, first, true);
/*     */     }
/* 281 */     return (PairList)((i == j && Objects.equals(first, second)) ? new IdentityPairList(first) : new SimplePairList(first, second, includeFirst, includeSecond));
/*     */   }
/*     */ 
/*     */   
/*     */   public static VoxelShape transform(VoxelShape shape, DirectionTransformation transformation) {
/* 286 */     return transform(shape, transformation, BLOCK_CENTER);
/*     */   }
/*     */   
/*     */   public static VoxelShape transform(VoxelShape shape, DirectionTransformation transformation, Vec3d anchor) {
/* 290 */     if (transformation == DirectionTransformation.IDENTITY) {
/* 291 */       return shape;
/*     */     }
/* 293 */     VoxelSet voxelSet = shape.voxels.transform(transformation);
/* 294 */     if (shape instanceof SimpleVoxelShape && BLOCK_CENTER.equals(anchor)) {
/* 295 */       return new SimpleVoxelShape(voxelSet);
/*     */     }
/* 297 */     Direction.Axis axis = transformation.map(Direction.Axis.X);
/* 298 */     Direction.Axis axis2 = transformation.map(Direction.Axis.Y);
/* 299 */     Direction.Axis axis3 = transformation.map(Direction.Axis.Z);
/* 300 */     DoubleList doubleList = shape.getPointPositions(axis);
/* 301 */     DoubleList doubleList2 = shape.getPointPositions(axis2);
/* 302 */     DoubleList doubleList3 = shape.getPointPositions(axis3);
/* 303 */     boolean bl = transformation.shouldFlipDirection(axis);
/* 304 */     boolean bl2 = transformation.shouldFlipDirection(axis2);
/* 305 */     boolean bl3 = transformation.shouldFlipDirection(axis3);
/* 306 */     boolean bl4 = axis.choose(bl, bl2, bl3);
/* 307 */     boolean bl5 = axis2.choose(bl, bl2, bl3);
/* 308 */     boolean bl6 = axis3.choose(bl, bl2, bl3);
/* 309 */     return new ArrayVoxelShape(voxelSet, 
/*     */         
/* 311 */         transform(doubleList, bl4, anchor.getComponentAlongAxis(axis), anchor.x), 
/* 312 */         transform(doubleList2, bl5, anchor.getComponentAlongAxis(axis2), anchor.y), 
/* 313 */         transform(doubleList3, bl6, anchor.getComponentAlongAxis(axis3), anchor.z));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @VisibleForTesting
/*     */   static DoubleList transform(DoubleList pointPositions, boolean flip, double component, double anchor) {
/* 321 */     if (!flip && component == anchor) {
/* 322 */       return pointPositions;
/*     */     }
/* 324 */     int i = pointPositions.size();
/* 325 */     DoubleArrayList doubleArrayList = new DoubleArrayList(i);
/* 326 */     int j = flip ? -1 : 1;
/*     */     int k;
/* 328 */     for (k = flip ? (i - 1) : 0; k >= 0 && k < i; k += j) {
/* 329 */       doubleArrayList.add(anchor + j * (pointPositions.getDouble(k) - component));
/*     */     }
/*     */     
/* 332 */     return (DoubleList)doubleArrayList;
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean equal(VoxelShape shape1, VoxelShape shape2) {
/* 337 */     return !matchesAnywhere(shape1, shape2, BooleanBiFunction.NOT_SAME);
/*     */   }
/*     */   
/*     */   public static Map<Direction.Axis, VoxelShape> createHorizontalAxisShapeMap(VoxelShape shape) {
/* 341 */     return createHorizontalAxisShapeMap(shape, BLOCK_CENTER);
/*     */   }
/*     */ 
/*     */   
/*     */   public static Map<Direction.Axis, VoxelShape> createHorizontalAxisShapeMap(VoxelShape shape, Vec3d anchor) {
/* 346 */     return Maps.newEnumMap(Map.of(Direction.Axis.Z, shape, Direction.Axis.X, transform(shape, DirectionTransformation.fromRotations(AxisRotation.R0, AxisRotation.R90), anchor)));
/*     */   }
/*     */ 
/*     */   
/*     */   public static Map<Direction.Axis, VoxelShape> createAxisShapeMap(VoxelShape shape) {
/* 351 */     return createAxisShapeMap(shape, BLOCK_CENTER);
/*     */   }
/*     */ 
/*     */   
/*     */   public static Map<Direction.Axis, VoxelShape> createAxisShapeMap(VoxelShape shape, Vec3d anchor) {
/* 356 */     return Maps.newEnumMap(Map.of(Direction.Axis.Z, shape, Direction.Axis.X, 
/*     */ 
/*     */ 
/*     */           
/* 360 */           transform(shape, DirectionTransformation.fromRotations(AxisRotation.R0, AxisRotation.R90), anchor), Direction.Axis.Y, 
/*     */           
/* 362 */           transform(shape, DirectionTransformation.fromRotations(AxisRotation.R90, AxisRotation.R0), anchor)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Map<Direction, VoxelShape> createHorizontalFacingShapeMap(VoxelShape shape) {
/* 368 */     return createHorizontalFacingShapeMap(shape, BLOCK_CENTER);
/*     */   }
/*     */ 
/*     */   
/*     */   public static Map<Direction, VoxelShape> createHorizontalFacingShapeMap(VoxelShape shape, Vec3d anchor) {
/* 373 */     return Maps.newEnumMap(Map.of(Direction.NORTH, shape, Direction.EAST, 
/*     */ 
/*     */ 
/*     */           
/* 377 */           transform(shape, DirectionTransformation.fromRotations(AxisRotation.R0, AxisRotation.R90), anchor), Direction.SOUTH, 
/*     */           
/* 379 */           transform(shape, DirectionTransformation.fromRotations(AxisRotation.R0, AxisRotation.R180), anchor), Direction.WEST, 
/*     */           
/* 381 */           transform(shape, DirectionTransformation.fromRotations(AxisRotation.R0, AxisRotation.R270), anchor)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Map<Direction, VoxelShape> createFacingShapeMap(VoxelShape shape) {
/* 387 */     return createFacingShapeMap(shape, BLOCK_CENTER);
/*     */   }
/*     */ 
/*     */   
/*     */   public static Map<Direction, VoxelShape> createFacingShapeMap(VoxelShape shape, Vec3d anchor) {
/* 392 */     return Maps.newEnumMap(Map.of(Direction.NORTH, shape, Direction.EAST, 
/*     */ 
/*     */ 
/*     */           
/* 396 */           transform(shape, DirectionTransformation.fromRotations(AxisRotation.R0, AxisRotation.R90), anchor), Direction.SOUTH, 
/*     */           
/* 398 */           transform(shape, DirectionTransformation.fromRotations(AxisRotation.R0, AxisRotation.R180), anchor), Direction.WEST, 
/*     */           
/* 400 */           transform(shape, DirectionTransformation.fromRotations(AxisRotation.R0, AxisRotation.R270), anchor), Direction.UP, 
/*     */           
/* 402 */           transform(shape, DirectionTransformation.fromRotations(AxisRotation.R270, AxisRotation.R0), anchor), Direction.DOWN, 
/*     */           
/* 404 */           transform(shape, DirectionTransformation.fromRotations(AxisRotation.R90, AxisRotation.R0), anchor)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Map<BlockFace, Map<Direction, VoxelShape>> createBlockFaceHorizontalFacingShapeMap(VoxelShape shape) {
/* 410 */     return Map.of(BlockFace.WALL, 
/*     */         
/* 412 */         createHorizontalFacingShapeMap(shape), BlockFace.FLOOR, 
/*     */         
/* 414 */         createHorizontalFacingShapeMap(transform(shape, DirectionTransformation.fromRotations(AxisRotation.R270, AxisRotation.R0))), BlockFace.CEILING, 
/*     */         
/* 416 */         createHorizontalFacingShapeMap(transform(shape, DirectionTransformation.fromRotations(AxisRotation.R90, AxisRotation.R180))));
/*     */   }
/*     */   
/*     */   static {
/*     */     FULL_CUBE = (VoxelShape)Util.make(() -> {
/*     */           VoxelSet voxelSet = new BitSetVoxelSet(1, 1, 1);
/*     */           voxelSet.set(0, 0, 0);
/*     */           return (Supplier)new SimpleVoxelShape(voxelSet);
/*     */         });
/*     */   }
/*     */   
/*     */   public static interface BoxConsumer {
/*     */     void consume(double param1Double1, double param1Double2, double param1Double3, double param1Double4, double param1Double5, double param1Double6);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\shape\VoxelShapes.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */