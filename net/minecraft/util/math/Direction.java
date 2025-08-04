/*     */ package net.minecraft.util.math;
/*     */ 
/*     */ import com.google.common.collect.Iterators;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.Comparator;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.function.IntFunction;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.function.ValueLists;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import org.jetbrains.annotations.Contract;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Matrix4fc;
/*     */ import org.joml.Quaternionf;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public enum Direction
/*     */   implements StringIdentifiable
/*     */ {
/*  51 */   DOWN(0, 1, -1, "down", AxisDirection.NEGATIVE, Axis.Y, new Vec3i(0, -1, 0)), UP(1, 0, -1, "up", AxisDirection.POSITIVE, Axis.Y, new Vec3i(0, 1, 0)), NORTH(2, 3, 2, "north", AxisDirection.NEGATIVE, Axis.Z, new Vec3i(0, 0, -1)), SOUTH(3, 2, 0, "south", AxisDirection.POSITIVE, Axis.Z, new Vec3i(0, 0, 1)), WEST(4, 5, 1, "west", AxisDirection.NEGATIVE, Axis.X, new Vec3i(-1, 0, 0)), EAST(5, 4, 3, "east", AxisDirection.POSITIVE, Axis.X, new Vec3i(1, 0, 0)); public static final StringIdentifiable.EnumCodec<Direction> CODEC; public static final Codec<Direction> VERTICAL_CODEC; public static final IntFunction<Direction> INDEX_TO_VALUE_FUNCTION; public static final PacketCodec<ByteBuf, Direction> PACKET_CODEC; @Deprecated public static final Codec<Direction> INDEX_CODEC; @Deprecated public static final Codec<Direction> HORIZONTAL_QUARTER_TURNS_CODEC; private final int index; private final int oppositeIndex; private final int horizontalQuarterTurns; private final String id; private final Axis axis; private final AxisDirection direction; private final Vec3i vec3i; private final Vec3d doubleVector; private final Vector3fc floatVector; private static final Direction[] ALL; private static final Direction[] VALUES; private static final Direction[] HORIZONTAL; static { CODEC = StringIdentifiable.createCodec(Direction::values); VERTICAL_CODEC = CODEC.validate(Direction::validateVertical); INDEX_TO_VALUE_FUNCTION = ValueLists.createIndexToValueFunction(Direction::getIndex, (Object[])values(), ValueLists.OutOfBoundsHandling.WRAP); PACKET_CODEC = PacketCodecs.indexed(INDEX_TO_VALUE_FUNCTION, Direction::getIndex); INDEX_CODEC = Codec.BYTE.xmap(Direction::byIndex, direction -> Byte.valueOf((byte)direction.getIndex()));
/*     */ 
/*     */     
/*  54 */     HORIZONTAL_QUARTER_TURNS_CODEC = Codec.BYTE.xmap(Direction::fromHorizontalQuarterTurns, direction -> Byte.valueOf((byte)direction.getHorizontalQuarterTurns())); ALL = values();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  66 */     VALUES = (Direction[])Arrays.<Direction>stream(ALL).sorted(Comparator.comparingInt(direction -> direction.index)).toArray(i -> new Direction[i]);
/*     */ 
/*     */ 
/*     */     
/*  70 */     HORIZONTAL = (Direction[])Arrays.<Direction>stream(ALL).filter(direction -> direction.getAxis().isHorizontal()).sorted(Comparator.comparingInt(direction -> direction.horizontalQuarterTurns)).toArray(i -> new Direction[i]); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Direction(int index, int oppositeIndex, int horizontalQuarterTurns, String id, AxisDirection direction, Axis axis, Vec3i vector) {
/*  82 */     this.index = index;
/*  83 */     this.horizontalQuarterTurns = horizontalQuarterTurns;
/*  84 */     this.oppositeIndex = oppositeIndex;
/*  85 */     this.id = id;
/*  86 */     this.axis = axis;
/*  87 */     this.direction = direction;
/*  88 */     this.vec3i = vector;
/*  89 */     this.doubleVector = Vec3d.of(vector);
/*  90 */     this.floatVector = (Vector3fc)new Vector3f(vector.getX(), vector.getY(), vector.getZ());
/*     */   }
/*     */   
/*     */   public static Direction[] getEntityFacingOrder(Entity entity) {
/*  94 */     float f = entity.getPitch(1.0F) * 0.017453292F;
/*  95 */     float g = -entity.getYaw(1.0F) * 0.017453292F;
/*  96 */     float h = MathHelper.sin(f);
/*  97 */     float i = MathHelper.cos(f);
/*  98 */     float j = MathHelper.sin(g);
/*  99 */     float k = MathHelper.cos(g);
/* 100 */     boolean bl = (j > 0.0F);
/* 101 */     boolean bl2 = (h < 0.0F);
/* 102 */     boolean bl3 = (k > 0.0F);
/* 103 */     float l = bl ? j : -j;
/* 104 */     float m = bl2 ? -h : h;
/* 105 */     float n = bl3 ? k : -k;
/* 106 */     float o = l * i;
/* 107 */     float p = n * i;
/* 108 */     Direction direction = bl ? EAST : WEST;
/* 109 */     Direction direction2 = bl2 ? UP : DOWN;
/* 110 */     Direction direction3 = bl3 ? SOUTH : NORTH;
/* 111 */     if (l > n) {
/* 112 */       if (m > o) {
/* 113 */         return listClosest(direction2, direction, direction3);
/*     */       }
/* 115 */       return (p > m) ? listClosest(direction, direction3, direction2) : listClosest(direction, direction2, direction3);
/*     */     } 
/* 117 */     if (m > p) {
/* 118 */       return listClosest(direction2, direction3, direction);
/*     */     }
/* 120 */     return (o > m) ? listClosest(direction3, direction, direction2) : listClosest(direction3, direction2, direction);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Direction[] listClosest(Direction first, Direction second, Direction third) {
/* 128 */     return new Direction[] { first, second, third, third.getOpposite(), second.getOpposite(), first.getOpposite() };
/*     */   }
/*     */   
/*     */   public static Direction transform(Matrix4fc matrix, Direction direction) {
/* 132 */     Vector3f vector3f = matrix.transformDirection(direction.floatVector, new Vector3f());
/* 133 */     return getFacing(vector3f.x(), vector3f.y(), vector3f.z());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Collection<Direction> shuffle(Random random) {
/* 140 */     return Util.copyShuffled((Object[])values(), random);
/*     */   }
/*     */   
/*     */   public static Stream<Direction> stream() {
/* 144 */     return Stream.of(ALL);
/*     */   }
/*     */   
/*     */   public static float getHorizontalDegreesOrThrow(Direction direction) {
/* 148 */     switch (direction.ordinal()) { case 2: 
/*     */       case 3: 
/*     */       case 4:
/*     */       
/*     */       case 5:
/* 153 */        }  throw new IllegalStateException("No y-Rot for vertical axis: " + String.valueOf(direction));
/*     */   }
/*     */ 
/*     */   
/*     */   public Quaternionf getRotationQuaternion() {
/* 158 */     switch (ordinal()) { default: throw new MatchException(null, null);case 0: case 1: case 2: case 3: case 4: case 5: break; }  return (
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 164 */       new Quaternionf()).rotationXYZ(1.5707964F, 0.0F, -1.5707964F);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getIndex() {
/* 169 */     return this.index;
/*     */   }
/*     */   
/*     */   public int getHorizontalQuarterTurns() {
/* 173 */     return this.horizontalQuarterTurns;
/*     */   }
/*     */   
/*     */   public AxisDirection getDirection() {
/* 177 */     return this.direction;
/*     */   }
/*     */   
/*     */   public static Direction getLookDirectionForAxis(Entity entity, Axis axis) {
/* 181 */     switch (axis.ordinal()) { default: throw new MatchException(null, null);case 0: return 
/* 182 */           EAST.pointsTo(entity.getYaw(1.0F)) ? EAST : WEST;
/*     */       case 2:
/* 184 */         return SOUTH.pointsTo(entity.getYaw(1.0F)) ? SOUTH : NORTH;
/*     */       case 1:
/*     */         break; }
/*     */     
/*     */     return (entity.getPitch(1.0F) < 0.0F) ? UP : DOWN; } public Direction getOpposite() {
/* 189 */     return byIndex(this.oppositeIndex);
/*     */   }
/*     */   
/*     */   public Direction rotateClockwise(Axis axis) {
/* 193 */     switch (axis.ordinal()) { default: throw new MatchException(null, null);case 0: return 
/* 194 */           (this == WEST || this == EAST) ? this : rotateXClockwise();
/* 195 */       case 1: return (this == UP || this == DOWN) ? this : rotateYClockwise();
/* 196 */       case 2: break; }  return (this == NORTH || this == SOUTH) ? this : rotateZClockwise();
/*     */   }
/*     */ 
/*     */   
/*     */   public Direction rotateCounterclockwise(Axis axis) {
/* 201 */     switch (axis.ordinal()) { default: throw new MatchException(null, null);case 0: return 
/* 202 */           (this == WEST || this == EAST) ? this : rotateXCounterclockwise();
/* 203 */       case 1: return (this == UP || this == DOWN) ? this : rotateYCounterclockwise();
/* 204 */       case 2: break; }  return (this == NORTH || this == SOUTH) ? this : rotateZCounterclockwise();
/*     */   }
/*     */ 
/*     */   
/*     */   public Direction rotateYClockwise() {
/* 209 */     switch (ordinal()) { case 2: 
/*     */       case 5: 
/*     */       case 3:
/*     */       
/*     */       case 4:
/* 214 */        }  throw new IllegalStateException("Unable to get Y-rotated facing of " + String.valueOf(this));
/*     */   }
/*     */ 
/*     */   
/*     */   private Direction rotateXClockwise() {
/* 219 */     switch (ordinal()) { case 1: 
/*     */       case 2: 
/*     */       case 0:
/*     */       
/*     */       case 3:
/* 224 */        }  throw new IllegalStateException("Unable to get X-rotated facing of " + String.valueOf(this));
/*     */   }
/*     */ 
/*     */   
/*     */   private Direction rotateXCounterclockwise() {
/* 229 */     switch (ordinal()) { case 1: 
/*     */       case 3: 
/*     */       case 0:
/*     */       
/*     */       case 2:
/* 234 */        }  throw new IllegalStateException("Unable to get X-rotated facing of " + String.valueOf(this));
/*     */   }
/*     */ 
/*     */   
/*     */   private Direction rotateZClockwise() {
/* 239 */     switch (ordinal()) { case 1: 
/*     */       case 5: 
/*     */       case 0: 
/* 242 */       case 4:  }  throw new IllegalStateException("Unable to get Z-rotated facing of " + String.valueOf(this));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Direction rotateZCounterclockwise() {
/* 249 */     switch (ordinal()) { case 1: 
/*     */       case 4: 
/*     */       case 0: 
/* 252 */       case 5:  }  throw new IllegalStateException("Unable to get Z-rotated facing of " + String.valueOf(this));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Direction rotateYCounterclockwise() {
/* 259 */     switch (ordinal()) { case 2: 
/*     */       case 5: 
/*     */       case 3:
/*     */       
/*     */       case 4:
/* 264 */        }  throw new IllegalStateException("Unable to get CCW facing of " + String.valueOf(this));
/*     */   }
/*     */ 
/*     */   
/*     */   public int getOffsetX() {
/* 269 */     return this.vec3i.getX();
/*     */   }
/*     */   
/*     */   public int getOffsetY() {
/* 273 */     return this.vec3i.getY();
/*     */   }
/*     */   
/*     */   public int getOffsetZ() {
/* 277 */     return this.vec3i.getZ();
/*     */   }
/*     */   
/*     */   public Vector3f getUnitVector() {
/* 281 */     return new Vector3f(this.floatVector);
/*     */   }
/*     */   
/*     */   public String getId() {
/* 285 */     return this.id;
/*     */   }
/*     */   
/*     */   public Axis getAxis() {
/* 289 */     return this.axis;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Direction byId(@Nullable String id) {
/* 298 */     return (Direction)CODEC.byId(id);
/*     */   }
/*     */   
/*     */   public static Direction byIndex(int index) {
/* 302 */     return VALUES[MathHelper.abs(index % VALUES.length)];
/*     */   }
/*     */   
/*     */   public static Direction fromHorizontalQuarterTurns(int quarterTurns) {
/* 306 */     return HORIZONTAL[MathHelper.abs(quarterTurns % HORIZONTAL.length)];
/*     */   }
/*     */   
/*     */   public static Direction fromHorizontalDegrees(double angle) {
/* 310 */     return fromHorizontalQuarterTurns(MathHelper.floor(angle / 90.0D + 0.5D) & 0x3);
/*     */   }
/*     */   
/*     */   public static Direction from(Axis axis, AxisDirection direction) {
/* 314 */     switch (axis.ordinal()) { default: throw new MatchException(null, null);case 0: return 
/* 315 */           (direction == AxisDirection.POSITIVE) ? EAST : WEST;
/* 316 */       case 1: return (direction == AxisDirection.POSITIVE) ? UP : DOWN;
/* 317 */       case 2: break; }  return (direction == AxisDirection.POSITIVE) ? SOUTH : NORTH;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getPositiveHorizontalDegrees() {
/* 322 */     return ((this.horizontalQuarterTurns & 0x3) * 90);
/*     */   }
/*     */   
/*     */   public static Direction random(Random random) {
/* 326 */     return (Direction)Util.getRandom((Object[])ALL, random);
/*     */   }
/*     */   
/*     */   public static Direction getFacing(double x, double y, double z) {
/* 330 */     return getFacing((float)x, (float)y, (float)z);
/*     */   }
/*     */   
/*     */   public static Direction getFacing(float x, float y, float z) {
/* 334 */     Direction direction = NORTH;
/* 335 */     float f = Float.MIN_VALUE;
/*     */     
/* 337 */     for (Direction direction2 : ALL) {
/* 338 */       float g = x * direction2.vec3i.getX() + y * direction2.vec3i.getY() + z * direction2.vec3i.getZ();
/* 339 */       if (g > f) {
/* 340 */         f = g;
/* 341 */         direction = direction2;
/*     */       } 
/*     */     } 
/*     */     
/* 345 */     return direction;
/*     */   }
/*     */   
/*     */   public static Direction getFacing(Vec3d vec) {
/* 349 */     return getFacing(vec.x, vec.y, vec.z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   @Contract("_,_,_,!null->!null;_,_,_,_->_")
/*     */   public static Direction fromVector(int x, int y, int z, @Nullable Direction fallback) {
/* 358 */     int i = Math.abs(x);
/* 359 */     int j = Math.abs(y);
/* 360 */     int k = Math.abs(z);
/* 361 */     if (i > k && i > j)
/* 362 */       return (x < 0) ? WEST : EAST; 
/* 363 */     if (k > i && k > j)
/* 364 */       return (z < 0) ? NORTH : SOUTH; 
/* 365 */     if (j > i && j > k) {
/* 366 */       return (y < 0) ? DOWN : UP;
/*     */     }
/* 368 */     return fallback;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   @Contract("_,!null->!null;_,_->_")
/*     */   public static Direction fromVector(Vec3i vec, @Nullable Direction fallback) {
/* 375 */     return fromVector(vec.getX(), vec.getY(), vec.getZ(), fallback);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 379 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public String asString() {
/* 384 */     return this.id;
/*     */   }
/*     */   
/*     */   private static DataResult<Direction> validateVertical(Direction direction) {
/* 388 */     return direction.getAxis().isVertical() ? DataResult.success(direction) : DataResult.error(() -> "Expected a vertical direction");
/*     */   }
/*     */   
/*     */   public static Direction get(AxisDirection direction, Axis axis) {
/* 392 */     for (Direction direction2 : ALL) {
/* 393 */       if (direction2.getDirection() == direction && direction2.getAxis() == axis) {
/* 394 */         return direction2;
/*     */       }
/*     */     } 
/*     */     
/* 398 */     throw new IllegalArgumentException("No such direction: " + String.valueOf(direction) + " " + String.valueOf(axis));
/*     */   }
/*     */   
/*     */   public Vec3i getVector() {
/* 402 */     return this.vec3i;
/*     */   }
/*     */   
/*     */   public Vec3d getDoubleVector() {
/* 406 */     return this.doubleVector;
/*     */   }
/*     */   
/*     */   public Vector3fc getFloatVector() {
/* 410 */     return this.floatVector;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean pointsTo(float yaw) {
/* 421 */     float f = yaw * 0.017453292F;
/* 422 */     float g = -MathHelper.sin(f);
/* 423 */     float h = MathHelper.cos(f);
/* 424 */     return (this.vec3i.getX() * g + this.vec3i.getZ() * h > 0.0F);
/*     */   }
/*     */   
/*     */   public enum Axis
/*     */     implements StringIdentifiable, Predicate<Direction> {
/*     */     X("x") {
/*     */       public int choose(int x, int y, int z) {
/* 431 */         return x;
/*     */       }
/*     */ 
/*     */       
/*     */       public boolean choose(boolean x, boolean y, boolean z) {
/* 436 */         return x;
/*     */       }
/*     */ 
/*     */       
/*     */       public double choose(double x, double y, double z) {
/* 441 */         return x;
/*     */       }
/*     */ 
/*     */       
/*     */       public Direction getPositiveDirection() {
/* 446 */         return Direction.EAST;
/*     */       }
/*     */ 
/*     */       
/*     */       public Direction getNegativeDirection() {
/* 451 */         return Direction.WEST;
/*     */       }
/*     */     },
/*     */     Y("y")
/*     */     {
/*     */       public int choose(int x, int y, int z) {
/* 457 */         return y;
/*     */       }
/*     */ 
/*     */       
/*     */       public double choose(double x, double y, double z) {
/* 462 */         return y;
/*     */       }
/*     */ 
/*     */       
/*     */       public boolean choose(boolean x, boolean y, boolean z) {
/* 467 */         return y;
/*     */       }
/*     */ 
/*     */       
/*     */       public Direction getPositiveDirection() {
/* 472 */         return Direction.UP;
/*     */       }
/*     */ 
/*     */       
/*     */       public Direction getNegativeDirection() {
/* 477 */         return Direction.DOWN;
/*     */       }
/*     */     },
/*     */     Z("z")
/*     */     {
/*     */       public int choose(int x, int y, int z) {
/* 483 */         return z;
/*     */       }
/*     */ 
/*     */       
/*     */       public double choose(double x, double y, double z) {
/* 488 */         return z;
/*     */       }
/*     */ 
/*     */       
/*     */       public boolean choose(boolean x, boolean y, boolean z) {
/* 493 */         return z;
/*     */       }
/*     */ 
/*     */       
/*     */       public Direction getPositiveDirection() {
/* 498 */         return Direction.SOUTH;
/*     */       }
/*     */ 
/*     */       
/*     */       public Direction getNegativeDirection() {
/* 503 */         return Direction.NORTH;
/*     */       }
/*     */     };
/*     */     
/*     */     public static final Axis[] VALUES = values();
/*     */     public static final StringIdentifiable.EnumCodec<Axis> CODEC = StringIdentifiable.createCodec(Axis::values);
/*     */     private final String id;
/*     */     
/*     */     Axis(String id) {
/* 512 */       this.id = id;
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     public static Axis fromId(String id) {
/* 517 */       return (Axis)CODEC.byId(id);
/*     */     }
/*     */     
/*     */     public String getId() {
/* 521 */       return this.id;
/*     */     }
/*     */     
/*     */     public boolean isVertical() {
/* 525 */       return (this == Y);
/*     */     }
/*     */     
/*     */     public boolean isHorizontal() {
/* 529 */       return (this == X || this == Z);
/*     */     }
/*     */     
/*     */     public abstract Direction getPositiveDirection();
/*     */     
/*     */     public abstract Direction getNegativeDirection();
/*     */     
/*     */     public Direction[] getDirections() {
/* 537 */       return new Direction[] { getPositiveDirection(), getNegativeDirection() };
/*     */     }
/*     */     
/*     */     public String toString() {
/* 541 */       return this.id;
/*     */     }
/*     */     
/*     */     public static Axis pickRandomAxis(Random random) {
/* 545 */       return (Axis)Util.getRandom((Object[])VALUES, random);
/*     */     }
/*     */     
/*     */     public boolean test(@Nullable Direction direction) {
/* 549 */       return (direction != null && direction.getAxis() == this);
/*     */     }
/*     */     
/*     */     public Direction.Type getType() {
/* 553 */       switch (ordinal()) { default: throw new MatchException(null, null);case 0: case 2: case 1: break; }  return 
/*     */         
/* 555 */         Direction.Type.VERTICAL;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public String asString() {
/* 561 */       return this.id;
/*     */     }
/*     */     public abstract int choose(int param1Int1, int param1Int2, int param1Int3);
/*     */     public abstract double choose(double param1Double1, double param1Double2, double param1Double3);
/*     */     public abstract boolean choose(boolean param1Boolean1, boolean param1Boolean2, boolean param1Boolean3);
/*     */     static {  } }
/*     */   enum null {
/*     */     public int choose(int x, int y, int z) { return x; }
/*     */     public boolean choose(boolean x, boolean y, boolean z) { return x; }
/*     */     public double choose(double x, double y, double z) { return x; }
/*     */     public Direction getPositiveDirection() { return Direction.EAST; }
/*     */     public Direction getNegativeDirection() { return Direction.WEST; }
/*     */   }
/*     */   enum null {
/*     */     public int choose(int x, int y, int z) { return y; }
/*     */     public double choose(double x, double y, double z) { return y; } public boolean choose(boolean x, boolean y, boolean z) { return y; } public Direction getPositiveDirection() { return Direction.UP; } public Direction getNegativeDirection() { return Direction.DOWN; }
/*     */   } enum null {
/*     */     public int choose(int x, int y, int z) { return z; } public double choose(double x, double y, double z) { return z; } public boolean choose(boolean x, boolean y, boolean z) { return z; } public Direction getPositiveDirection() { return Direction.SOUTH; } public Direction getNegativeDirection() { return Direction.NORTH; }
/* 579 */   } public enum AxisDirection { POSITIVE(1, "Towards positive"), NEGATIVE(-1, "Towards negative"); AxisDirection(int offset, String description) { this.offset = offset;
/* 580 */       this.description = description; }
/*     */     
/*     */     private final int offset; private final String description;
/*     */     public int offset() {
/* 584 */       return this.offset;
/*     */     }
/*     */     
/*     */     public String getDescription() {
/* 588 */       return this.description;
/*     */     }
/*     */     
/*     */     public String toString() {
/* 592 */       return this.description;
/*     */     }
/*     */     
/*     */     public AxisDirection getOpposite() {
/* 596 */       return (this == POSITIVE) ? NEGATIVE : POSITIVE;
/*     */     } }
/*     */ 
/*     */   
/*     */   public enum Type
/*     */     implements Iterable<Direction>, Predicate<Direction> {
/*     */     HORIZONTAL((String)new Direction[] { Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST }, new Direction.Axis[] { Direction.Axis.X, Direction.Axis.Z }),
/*     */     VERTICAL((String)new Direction[] { Direction.UP, Direction.DOWN }, new Direction.Axis[] { Direction.Axis.Y });
/*     */     private final Direction[] facingArray;
/*     */     private final Direction.Axis[] axisArray;
/*     */     
/*     */     Type(Direction[] facingArray, Direction.Axis[] axisArray) {
/* 608 */       this.facingArray = facingArray;
/* 609 */       this.axisArray = axisArray;
/*     */     }
/*     */     
/*     */     public Direction random(Random random) {
/* 613 */       return (Direction)Util.getRandom((Object[])this.facingArray, random);
/*     */     }
/*     */     
/*     */     public Direction.Axis randomAxis(Random random) {
/* 617 */       return (Direction.Axis)Util.getRandom((Object[])this.axisArray, random);
/*     */     }
/*     */     
/*     */     public boolean test(@Nullable Direction direction) {
/* 621 */       return (direction != null && direction.getAxis().getType() == this);
/*     */     }
/*     */     
/*     */     public Iterator<Direction> iterator() {
/* 625 */       return (Iterator<Direction>)Iterators.forArray((Object[])this.facingArray);
/*     */     }
/*     */     
/*     */     public Stream<Direction> stream() {
/* 629 */       return Arrays.stream(this.facingArray);
/*     */     }
/*     */     
/*     */     public List<Direction> getShuffled(Random random) {
/* 633 */       return Util.copyShuffled((Object[])this.facingArray, random);
/*     */     }
/*     */     
/*     */     public int getFacingCount() {
/* 637 */       return this.facingArray.length;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\Direction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */