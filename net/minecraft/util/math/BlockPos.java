/*     */ package net.minecraft.util.math;
/*     */ 
/*     */ import com.google.common.collect.AbstractIterator;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*     */ import java.util.ArrayDeque;
/*     */ import java.util.Iterator;
/*     */ import java.util.Optional;
/*     */ import java.util.Queue;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.stream.IntStream;
/*     */ import java.util.stream.Stream;
/*     */ import java.util.stream.StreamSupport;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import org.apache.commons.lang3.Validate;
/*     */ import org.apache.commons.lang3.tuple.Pair;
/*     */ import org.jetbrains.annotations.Unmodifiable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Unmodifiable
/*     */ public class BlockPos
/*     */   extends Vec3i
/*     */ {
/*     */   public static final Codec<BlockPos> CODEC;
/*     */   
/*     */   public static final PacketCodec<ByteBuf, BlockPos> PACKET_CODEC = new PacketCodec<ByteBuf, BlockPos>()
/*     */     {
/*     */       public BlockPos decode(ByteBuf byteBuf) {
/*  48 */         return PacketByteBuf.readBlockPos(byteBuf);
/*     */       }
/*     */       
/*     */       public void encode(ByteBuf byteBuf, BlockPos blockPos) {
/*  52 */         PacketByteBuf.writeBlockPos(byteBuf, blockPos);
/*     */       }
/*     */     };
/*     */ 
/*     */   
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   
/*     */   public static final BlockPos ORIGIN = new BlockPos(0, 0, 0);
/*     */   public static final int SIZE_BITS_XZ = 1 + MathHelper.floorLog2(MathHelper.smallestEncompassingPowerOfTwo(30000000));
/*     */   public static final int SIZE_BITS_Y = 64 - 2 * SIZE_BITS_XZ;
/*     */   private static final long BITS_X = (1L << SIZE_BITS_XZ) - 1L;
/*     */   private static final long BITS_Y = (1L << SIZE_BITS_Y) - 1L;
/*     */   private static final long BITS_Z = (1L << SIZE_BITS_XZ) - 1L;
/*     */   private static final int field_33083 = 0;
/*     */   private static final int BIT_SHIFT_Z = SIZE_BITS_Y;
/*     */   private static final int BIT_SHIFT_X = SIZE_BITS_Y + SIZE_BITS_XZ;
/*     */   public static final int MAX_XZ = (1 << SIZE_BITS_XZ) / 2 - 1;
/*     */   
/*     */   public BlockPos(int i, int j, int k) {
/*  71 */     super(i, j, k);
/*     */   }
/*     */   
/*     */   public BlockPos(Vec3i pos) {
/*  75 */     this(pos.getX(), pos.getY(), pos.getZ());
/*     */   }
/*     */   
/*     */   public static long offset(long value, Direction direction) {
/*  79 */     return add(value, direction.getOffsetX(), direction.getOffsetY(), direction.getOffsetZ());
/*     */   }
/*     */   
/*     */   public static long add(long value, int x, int y, int z) {
/*  83 */     return asLong(unpackLongX(value) + x, unpackLongY(value) + y, unpackLongZ(value) + z);
/*     */   }
/*     */   
/*     */   public static int unpackLongX(long packedPos) {
/*  87 */     return (int)(packedPos << 64 - BIT_SHIFT_X - SIZE_BITS_XZ >> 64 - SIZE_BITS_XZ);
/*     */   }
/*     */   
/*     */   public static int unpackLongY(long packedPos) {
/*  91 */     return (int)(packedPos << 64 - SIZE_BITS_Y >> 64 - SIZE_BITS_Y);
/*     */   }
/*     */   
/*     */   public static int unpackLongZ(long packedPos) {
/*  95 */     return (int)(packedPos << 64 - BIT_SHIFT_Z - SIZE_BITS_XZ >> 64 - SIZE_BITS_XZ);
/*     */   }
/*     */   
/*     */   public static BlockPos fromLong(long packedPos) {
/*  99 */     return new BlockPos(unpackLongX(packedPos), unpackLongY(packedPos), unpackLongZ(packedPos));
/*     */   }
/*     */   
/*     */   public static BlockPos ofFloored(double x, double y, double z) {
/* 103 */     return new BlockPos(MathHelper.floor(x), MathHelper.floor(y), MathHelper.floor(z));
/*     */   }
/*     */   
/*     */   public static BlockPos ofFloored(Position pos) {
/* 107 */     return ofFloored(pos.getX(), pos.getY(), pos.getZ());
/*     */   }
/*     */   
/*     */   public static BlockPos min(BlockPos a, BlockPos b) {
/* 111 */     return new BlockPos(Math.min(a.getX(), b.getX()), Math.min(a.getY(), b.getY()), Math.min(a.getZ(), b.getZ()));
/*     */   }
/*     */   
/*     */   public static BlockPos max(BlockPos a, BlockPos b) {
/* 115 */     return new BlockPos(Math.max(a.getX(), b.getX()), Math.max(a.getY(), b.getY()), Math.max(a.getZ(), b.getZ()));
/*     */   }
/*     */   
/*     */   public long asLong() {
/* 119 */     return asLong(getX(), getY(), getZ());
/*     */   }
/*     */   
/*     */   public static long asLong(int x, int y, int z) {
/* 123 */     long l = 0L;
/* 124 */     l |= (x & BITS_X) << BIT_SHIFT_X;
/* 125 */     l |= (y & BITS_Y) << 0L;
/* 126 */     l |= (z & BITS_Z) << BIT_SHIFT_Z; return l;
/*     */   }
/*     */   
/*     */   public static long removeChunkSectionLocalY(long y) {
/* 130 */     return y & 0xFFFFFFFFFFFFFFF0L;
/*     */   }
/*     */   
/*     */   public BlockPos add(int i, int j, int k) {
/* 134 */     return (i == 0 && j == 0 && k == 0) ? this : new BlockPos(getX() + i, getY() + j, getZ() + k);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3d toCenterPos() {
/* 143 */     return Vec3d.ofCenter(this);
/*     */   }
/*     */   
/*     */   public Vec3d toBottomCenterPos() {
/* 147 */     return Vec3d.ofBottomCenter(this);
/*     */   }
/*     */   
/*     */   public BlockPos add(Vec3i vec3i) {
/* 151 */     return add(vec3i.getX(), vec3i.getY(), vec3i.getZ());
/*     */   }
/*     */   
/*     */   public BlockPos subtract(Vec3i vec3i) {
/* 155 */     return add(-vec3i.getX(), -vec3i.getY(), -vec3i.getZ());
/*     */   }
/*     */   
/*     */   public BlockPos multiply(int i) {
/* 159 */     if (i == 1) {
/* 160 */       return this;
/*     */     }
/* 162 */     return (i == 0) ? ORIGIN : new BlockPos(getX() * i, getY() * i, getZ() * i);
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockPos up() {
/* 167 */     return offset(Direction.UP);
/*     */   }
/*     */   
/*     */   public BlockPos up(int distance) {
/* 171 */     return offset(Direction.UP, distance);
/*     */   }
/*     */   
/*     */   public BlockPos down() {
/* 175 */     return offset(Direction.DOWN);
/*     */   }
/*     */   
/*     */   public BlockPos down(int i) {
/* 179 */     return offset(Direction.DOWN, i);
/*     */   }
/*     */   
/*     */   public BlockPos north() {
/* 183 */     return offset(Direction.NORTH);
/*     */   }
/*     */   
/*     */   public BlockPos north(int distance) {
/* 187 */     return offset(Direction.NORTH, distance);
/*     */   }
/*     */   
/*     */   public BlockPos south() {
/* 191 */     return offset(Direction.SOUTH);
/*     */   }
/*     */   
/*     */   public BlockPos south(int distance) {
/* 195 */     return offset(Direction.SOUTH, distance);
/*     */   }
/*     */   
/*     */   public BlockPos west() {
/* 199 */     return offset(Direction.WEST);
/*     */   }
/*     */   
/*     */   public BlockPos west(int distance) {
/* 203 */     return offset(Direction.WEST, distance);
/*     */   }
/*     */   
/*     */   public BlockPos east() {
/* 207 */     return offset(Direction.EAST);
/*     */   }
/*     */   
/*     */   public BlockPos east(int distance) {
/* 211 */     return offset(Direction.EAST, distance);
/*     */   }
/*     */   
/*     */   public BlockPos offset(Direction direction) {
/* 215 */     return new BlockPos(getX() + direction.getOffsetX(), getY() + direction.getOffsetY(), getZ() + direction.getOffsetZ());
/*     */   }
/*     */   
/*     */   public BlockPos offset(Direction direction, int i) {
/* 219 */     if (i == 0)
/* 220 */       return this; 
/* 221 */     return new BlockPos(getX() + direction.getOffsetX() * i, getY() + direction.getOffsetY() * i, getZ() + direction.getOffsetZ() * i);
/*     */   }
/*     */   
/*     */   public BlockPos offset(Direction.Axis axis, int i) {
/* 225 */     if (i == 0) {
/* 226 */       return this;
/*     */     }
/* 228 */     int j = (axis == Direction.Axis.X) ? i : 0;
/* 229 */     int k = (axis == Direction.Axis.Y) ? i : 0;
/* 230 */     int l = (axis == Direction.Axis.Z) ? i : 0;
/* 231 */     return new BlockPos(getX() + j, getY() + k, getZ() + l);
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockPos rotate(BlockRotation rotation) {
/* 236 */     switch (null.field_11006[rotation.ordinal()])
/*     */     
/*     */     { default:
/* 239 */         return this;
/*     */       case 2:
/* 241 */         return new BlockPos(-getZ(), getY(), getX());
/*     */       case 3:
/* 243 */         return new BlockPos(-getX(), getY(), -getZ());
/*     */       case 4:
/* 245 */         break; }  return new BlockPos(getZ(), getY(), -getX());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BlockPos crossProduct(Vec3i pos) {
/* 251 */     return new BlockPos(getY() * pos.getZ() - getZ() * pos.getY(), getZ() * pos.getX() - getX() * pos.getZ(), getX() * pos.getY() - getY() * pos.getX());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BlockPos withY(int y) {
/* 258 */     return new BlockPos(getX(), y, getZ());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BlockPos toImmutable() {
/* 269 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Mutable mutableCopy() {
/* 279 */     return new Mutable(getX(), getY(), getZ());
/*     */   }
/*     */   
/*     */   public Vec3d clampToWithin(Vec3d pos) {
/* 283 */     return new Vec3d(
/* 284 */         MathHelper.clamp(pos.x, (getX() + 1.0E-5F), getX() + 1.0D - 9.999999747378752E-6D), 
/* 285 */         MathHelper.clamp(pos.y, (getY() + 1.0E-5F), getY() + 1.0D - 9.999999747378752E-6D), 
/* 286 */         MathHelper.clamp(pos.z, (getZ() + 1.0E-5F), getZ() + 1.0D - 9.999999747378752E-6D));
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
/*     */   public static Iterable<BlockPos> iterateRandomly(Random random, int count, BlockPos around, int range) {
/* 302 */     return iterateRandomly(random, count, around.getX() - range, around.getY() - range, around.getZ() - range, around.getX() + range, around.getY() + range, around.getZ() + range);
/*     */   }
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public static Stream<BlockPos> streamSouthEastSquare(BlockPos pos) {
/* 308 */     return Stream.of(new BlockPos[] { pos, pos.south(), pos.east(), pos.south().east() });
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
/*     */   public static Iterable<BlockPos> iterateRandomly(Random random, int count, int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
/* 326 */     int i = maxX - minX + 1;
/* 327 */     int j = maxY - minY + 1;
/* 328 */     int k = maxZ - minZ + 1;
/* 329 */     return () -> new AbstractIterator<BlockPos>(i, j, random, k, l, m, n, o) { final BlockPos.Mutable pos = new BlockPos.Mutable(); int remaining = this.field_48407;
/*     */ 
/*     */ 
/*     */         
/*     */         protected BlockPos computeNext() {
/* 334 */           if (this.remaining <= 0) {
/* 335 */             return (BlockPos)endOfData();
/*     */           }
/* 337 */           BlockPos blockPos = this.pos.set(this.field_48408 + this.field_48409.nextInt(this.field_48410), this.field_48411 + this.field_48409.nextInt(this.field_48412), this.field_48413 + this.field_48409.nextInt(this.field_48414));
/* 338 */           this.remaining--;
/* 339 */           return blockPos;
/*     */         } }
/*     */       ;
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
/*     */   public static Iterable<BlockPos> iterateOutwards(BlockPos center, int rangeX, int rangeY, int rangeZ) {
/* 363 */     int i = rangeX + rangeY + rangeZ;
/* 364 */     int j = center.getX();
/* 365 */     int k = center.getY();
/* 366 */     int l = center.getZ();
/* 367 */     return () -> new AbstractIterator<BlockPos>(i, j, k, l, m, n, o) { private final BlockPos.Mutable pos = new BlockPos.Mutable();
/*     */         
/*     */         private int manhattanDistance;
/*     */         private int limitX;
/*     */         private int limitY;
/*     */         private int dx;
/*     */         private int dy;
/*     */         private boolean swapZ;
/*     */         
/*     */         protected BlockPos computeNext() {
/* 377 */           if (this.swapZ) {
/* 378 */             this.swapZ = false;
/* 379 */             this.pos.setZ(this.field_48415 - this.pos.getZ() - this.field_48415);
/* 380 */             return this.pos;
/*     */           } 
/*     */           BlockPos blockPos;
/* 383 */           for (blockPos = null; blockPos == null; this.dy++) {
/* 384 */             if (this.dy > this.limitY) {
/* 385 */               this.dx++;
/* 386 */               if (this.dx > this.limitX) {
/* 387 */                 this.manhattanDistance++;
/* 388 */                 if (this.manhattanDistance > this.field_48416) {
/* 389 */                   return (BlockPos)endOfData();
/*     */                 }
/*     */                 
/* 392 */                 this.limitX = Math.min(this.field_48417, this.manhattanDistance);
/* 393 */                 this.dx = -this.limitX;
/*     */               } 
/*     */               
/* 396 */               this.limitY = Math.min(this.field_48418, this.manhattanDistance - Math.abs(this.dx));
/* 397 */               this.dy = -this.limitY;
/*     */             } 
/*     */             
/* 400 */             int i = this.dx;
/* 401 */             int j = this.dy;
/* 402 */             int k = this.manhattanDistance - Math.abs(i) - Math.abs(j);
/* 403 */             if (k <= this.field_48419) {
/* 404 */               this.swapZ = (k != 0);
/* 405 */               blockPos = this.pos.set(this.field_48420 + i, this.field_48421 + j, this.field_48415 + k);
/*     */             } 
/*     */           } 
/*     */           
/* 409 */           return blockPos;
/*     */         } }
/*     */       ;
/*     */   }
/*     */ 
/*     */   
/*     */   public static Optional<BlockPos> findClosest(BlockPos pos, int horizontalRange, int verticalRange, Predicate<BlockPos> condition) {
/* 416 */     for (BlockPos blockPos : iterateOutwards(pos, horizontalRange, verticalRange, horizontalRange)) {
/* 417 */       if (condition.test(blockPos)) {
/* 418 */         return Optional.of(blockPos);
/*     */       }
/*     */     } 
/*     */     
/* 422 */     return Optional.empty();
/*     */   }
/*     */   
/*     */   public static Stream<BlockPos> streamOutwards(BlockPos center, int maxX, int maxY, int maxZ) {
/* 426 */     return StreamSupport.stream(iterateOutwards(center, maxX, maxY, maxZ).spliterator(), false);
/*     */   }
/*     */   
/*     */   public static Iterable<BlockPos> iterate(Box box) {
/* 430 */     BlockPos blockPos = ofFloored(box.minX, box.minY, box.minZ);
/* 431 */     BlockPos blockPos2 = ofFloored(box.maxX, box.maxY, box.maxZ);
/* 432 */     return iterate(blockPos, blockPos2);
/*     */   }
/*     */   
/*     */   public static Iterable<BlockPos> iterate(BlockPos start, BlockPos end) {
/* 436 */     return iterate(
/* 437 */         Math.min(start.getX(), end.getX()), 
/* 438 */         Math.min(start.getY(), end.getY()), 
/* 439 */         Math.min(start.getZ(), end.getZ()), 
/* 440 */         Math.max(start.getX(), end.getX()), 
/* 441 */         Math.max(start.getY(), end.getY()), 
/* 442 */         Math.max(start.getZ(), end.getZ()));
/*     */   }
/*     */ 
/*     */   
/*     */   public static Stream<BlockPos> stream(BlockPos start, BlockPos end) {
/* 447 */     return StreamSupport.stream(iterate(start, end).spliterator(), false);
/*     */   }
/*     */   
/*     */   public static Stream<BlockPos> stream(BlockBox box) {
/* 451 */     return stream(
/* 452 */         Math.min(box.getMinX(), box.getMaxX()), 
/* 453 */         Math.min(box.getMinY(), box.getMaxY()), 
/* 454 */         Math.min(box.getMinZ(), box.getMaxZ()), 
/* 455 */         Math.max(box.getMinX(), box.getMaxX()), 
/* 456 */         Math.max(box.getMinY(), box.getMaxY()), 
/* 457 */         Math.max(box.getMinZ(), box.getMaxZ()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Stream<BlockPos> stream(Box box) {
/* 463 */     return stream(MathHelper.floor(box.minX), MathHelper.floor(box.minY), MathHelper.floor(box.minZ), MathHelper.floor(box.maxX), MathHelper.floor(box.maxY), MathHelper.floor(box.maxZ));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Stream<BlockPos> stream(int startX, int startY, int startZ, int endX, int endY, int endZ) {
/* 473 */     return StreamSupport.stream(iterate(startX, startY, startZ, endX, endY, endZ).spliterator(), false);
/*     */   }
/*     */   
/*     */   public static Iterable<BlockPos> iterate(int startX, int startY, int startZ, int endX, int endY, int endZ) {
/* 477 */     int i = endX - startX + 1;
/* 478 */     int j = endY - startY + 1;
/* 479 */     int k = endZ - startZ + 1;
/* 480 */     int l = i * j * k;
/* 481 */     return () -> new AbstractIterator<BlockPos>(i, j, k, l, m, n) { private final BlockPos.Mutable pos = new BlockPos.Mutable();
/*     */         
/*     */         private int index;
/*     */         
/*     */         protected BlockPos computeNext() {
/* 486 */           if (this.index == this.field_48428) {
/* 487 */             return (BlockPos)endOfData();
/*     */           }
/* 489 */           int i = this.index % this.field_48429;
/* 490 */           int j = this.index / this.field_48429;
/* 491 */           int k = j % this.field_48430;
/* 492 */           int l = j / this.field_48430;
/* 493 */           this.index++;
/* 494 */           return this.pos.set(this.field_48431 + i, this.field_48432 + k, this.field_48433 + l);
/*     */         } }
/*     */       ;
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
/*     */   public static Iterable<Mutable> iterateInSquare(BlockPos center, int radius, Direction firstDirection, Direction secondDirection) {
/* 517 */     Validate.validState((firstDirection.getAxis() != secondDirection.getAxis()), "The two directions cannot be on the same axis", new Object[0]);
/* 518 */     return () -> new AbstractIterator<Mutable>(direction, direction2, blockPos, i) { private final Direction[] directions = new Direction[] { this.field_48436, this.field_48437, this.field_48436.getOpposite(), this.field_48437.getOpposite() }; private final BlockPos.Mutable pos = this.field_48438.mutableCopy().move(this.field_48437); private final int maxDirectionChanges = 4 * this.field_48439; private int directionChangeCount = -1; private int maxSteps; private int steps; private int currentX = this.pos.getX(); private int currentY = this.pos.getY(); private int currentZ = this.pos.getZ();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         protected BlockPos.Mutable computeNext() {
/* 530 */           this.pos.set(this.currentX, this.currentY, this.currentZ).move(this.directions[(this.directionChangeCount + 4) % 4]);
/* 531 */           this.currentX = this.pos.getX();
/* 532 */           this.currentY = this.pos.getY();
/* 533 */           this.currentZ = this.pos.getZ();
/* 534 */           if (this.steps >= this.maxSteps) {
/* 535 */             if (this.directionChangeCount >= this.maxDirectionChanges) {
/* 536 */               return (BlockPos.Mutable)endOfData();
/*     */             }
/*     */             
/* 539 */             this.directionChangeCount++;
/* 540 */             this.steps = 0;
/* 541 */             this.maxSteps = this.directionChangeCount / 2 + 1;
/*     */           } 
/*     */           
/* 544 */           this.steps++;
/* 545 */           return this.pos;
/*     */         } }
/*     */       ;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static {
/*     */     CODEC = Codec.INT_STREAM.comapFlatMap(stream -> Util.decodeFixedLengthArray(stream, 3).map(()), pos -> IntStream.of(new int[] { pos.getX(), pos.getY(), pos.getZ() })).stable();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public enum IterationState
/*     */   {
/*     */     ACCEPT, SKIP, STOP;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int iterateRecursively(BlockPos pos, int maxDepth, int maxIterations, BiConsumer<BlockPos, Consumer<BlockPos>> nextQueuer, Function<BlockPos, IterationState> callback) {
/* 569 */     Queue<Pair<BlockPos, Integer>> queue = new ArrayDeque<>();
/* 570 */     LongOpenHashSet longOpenHashSet = new LongOpenHashSet();
/* 571 */     queue.add(Pair.of(pos, Integer.valueOf(0)));
/* 572 */     int i = 0;
/*     */     
/* 574 */     while (!queue.isEmpty()) {
/* 575 */       Pair<BlockPos, Integer> pair = queue.poll();
/* 576 */       BlockPos blockPos = (BlockPos)pair.getLeft();
/* 577 */       int j = ((Integer)pair.getRight()).intValue();
/* 578 */       long l = blockPos.asLong();
/* 579 */       if (!longOpenHashSet.add(l))
/* 580 */         continue;  IterationState iterationState = callback.apply(blockPos);
/* 581 */       if (iterationState == IterationState.SKIP)
/* 582 */         continue;  if (iterationState == IterationState.STOP) {
/*     */         break;
/*     */       }
/*     */       
/* 586 */       if (++i >= maxIterations) {
/* 587 */         return i;
/*     */       }
/*     */       
/* 590 */       if (j >= maxDepth)
/* 591 */         continue;  nextQueuer.accept(blockPos, queuedPos -> queue.add(Pair.of(queuedPos, Integer.valueOf(i + 1))));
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
/* 754 */     return i; } public static class Mutable extends BlockPos { public BlockPos toImmutable() { return new BlockPos(this); }
/*     */ 
/*     */     
/*     */     public Mutable() {
/*     */       this(0, 0, 0);
/*     */     }
/*     */     
/*     */     public Mutable(int i, int j, int k) {
/*     */       super(i, j, k);
/*     */     }
/*     */     
/*     */     public Mutable(double x, double y, double z) {
/*     */       this(MathHelper.floor(x), MathHelper.floor(y), MathHelper.floor(z));
/*     */     }
/*     */     
/*     */     public BlockPos add(int i, int j, int k) {
/*     */       return super.add(i, j, k).toImmutable();
/*     */     }
/*     */     
/*     */     public BlockPos multiply(int i) {
/*     */       return super.multiply(i).toImmutable();
/*     */     }
/*     */     
/*     */     public BlockPos offset(Direction direction, int i) {
/*     */       return super.offset(direction, i).toImmutable();
/*     */     }
/*     */     
/*     */     public BlockPos offset(Direction.Axis axis, int i) {
/*     */       return super.offset(axis, i).toImmutable();
/*     */     }
/*     */     
/*     */     public BlockPos rotate(BlockRotation rotation) {
/*     */       return super.rotate(rotation).toImmutable();
/*     */     }
/*     */     
/*     */     public Mutable set(int x, int y, int z) {
/*     */       setX(x);
/*     */       setY(y);
/*     */       setZ(z);
/*     */       return this;
/*     */     }
/*     */     
/*     */     public Mutable set(double x, double y, double z) {
/*     */       return set(MathHelper.floor(x), MathHelper.floor(y), MathHelper.floor(z));
/*     */     }
/*     */     
/*     */     public Mutable set(Vec3i pos) {
/*     */       return set(pos.getX(), pos.getY(), pos.getZ());
/*     */     }
/*     */     
/*     */     public Mutable set(long pos) {
/*     */       return set(unpackLongX(pos), unpackLongY(pos), unpackLongZ(pos));
/*     */     }
/*     */     
/*     */     public Mutable set(AxisCycleDirection axis, int x, int y, int z) {
/*     */       return set(axis.choose(x, y, z, Direction.Axis.X), axis.choose(x, y, z, Direction.Axis.Y), axis.choose(x, y, z, Direction.Axis.Z));
/*     */     }
/*     */     
/*     */     public Mutable set(Vec3i pos, Direction direction) {
/*     */       return set(pos.getX() + direction.getOffsetX(), pos.getY() + direction.getOffsetY(), pos.getZ() + direction.getOffsetZ());
/*     */     }
/*     */     
/*     */     public Mutable set(Vec3i pos, int x, int y, int z) {
/*     */       return set(pos.getX() + x, pos.getY() + y, pos.getZ() + z);
/*     */     }
/*     */     
/*     */     public Mutable set(Vec3i vec1, Vec3i vec2) {
/*     */       return set(vec1.getX() + vec2.getX(), vec1.getY() + vec2.getY(), vec1.getZ() + vec2.getZ());
/*     */     }
/*     */     
/*     */     public Mutable move(Direction direction) {
/*     */       return move(direction, 1);
/*     */     }
/*     */     
/*     */     public Mutable move(Direction direction, int distance) {
/*     */       return set(getX() + direction.getOffsetX() * distance, getY() + direction.getOffsetY() * distance, getZ() + direction.getOffsetZ() * distance);
/*     */     }
/*     */     
/*     */     public Mutable move(int dx, int dy, int dz) {
/*     */       return set(getX() + dx, getY() + dy, getZ() + dz);
/*     */     }
/*     */     
/*     */     public Mutable move(Vec3i vec) {
/*     */       return set(getX() + vec.getX(), getY() + vec.getY(), getZ() + vec.getZ());
/*     */     }
/*     */     
/*     */     public Mutable clamp(Direction.Axis axis, int min, int max) {
/*     */       switch (BlockPos.null.field_23955[axis.ordinal()]) {
/*     */         case 1:
/*     */           return set(MathHelper.clamp(getX(), min, max), getY(), getZ());
/*     */         case 2:
/*     */           return set(getX(), MathHelper.clamp(getY(), min, max), getZ());
/*     */         case 3:
/*     */           return set(getX(), getY(), MathHelper.clamp(getZ(), min, max));
/*     */       } 
/*     */       throw new IllegalStateException("Unable to clamp axis " + String.valueOf(axis));
/*     */     }
/*     */     
/*     */     public Mutable setX(int i) {
/*     */       super.setX(i);
/*     */       return this;
/*     */     }
/*     */     
/*     */     public Mutable setY(int i) {
/*     */       super.setY(i);
/*     */       return this;
/*     */     }
/*     */     
/*     */     public Mutable setZ(int i) {
/*     */       super.setZ(i);
/*     */       return this;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\BlockPos.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */