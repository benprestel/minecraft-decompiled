/*     */ package net.minecraft.util.math;
/*     */ 
/*     */ import com.google.common.base.MoreObjects;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.stream.IntStream;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.util.Util;
/*     */ import org.jetbrains.annotations.Unmodifiable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/*     */ public class Vec3i
/*     */   implements Comparable<Vec3i>
/*     */ {
/*     */   public static final Codec<Vec3i> CODEC;
/*     */   public static final PacketCodec<ByteBuf, Vec3i> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.VAR_INT, Vec3i::getX, PacketCodecs.VAR_INT, Vec3i::getY, PacketCodecs.VAR_INT, Vec3i::getZ, Vec3i::new);
/*     */   public static final Vec3i ZERO = new Vec3i(0, 0, 0);
/*     */   private int x;
/*     */   private int y;
/*     */   private int z;
/*     */   
/*     */   public static Codec<Vec3i> createOffsetCodec(int maxAbsValue) {
/*  45 */     return CODEC.validate(vec -> 
/*  46 */         (Math.abs(vec.getX()) < i && Math.abs(vec.getY()) < i && Math.abs(vec.getZ()) < i) ? DataResult.success(vec) : DataResult.error(()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3i(int x, int y, int z) {
/*  53 */     this.x = x;
/*  54 */     this.y = y;
/*  55 */     this.z = z;
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/*  59 */     if (this == o)
/*  60 */       return true; 
/*  61 */     if (!(o instanceof Vec3i))
/*  62 */       return false;  Vec3i vec3i = (Vec3i)o;
/*  63 */     if (getX() != vec3i.getX()) {
/*  64 */       return false;
/*     */     }
/*  66 */     return (getY() != vec3i.getY()) ? false : (!(getZ() != vec3i.getZ()));
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  71 */     return (getY() + getZ() * 31) * 31 + getX();
/*     */   }
/*     */   
/*     */   public int compareTo(Vec3i vec3i) {
/*  75 */     if (getY() == vec3i.getY()) {
/*  76 */       return (getZ() == vec3i.getZ()) ? (getX() - vec3i.getX()) : (getZ() - vec3i.getZ());
/*     */     }
/*  78 */     return getY() - vec3i.getY();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getX() {
/*  83 */     return this.x;
/*     */   }
/*     */   
/*     */   public int getY() {
/*  87 */     return this.y;
/*     */   }
/*     */   
/*     */   public int getZ() {
/*  91 */     return this.z;
/*     */   }
/*     */   
/*     */   protected Vec3i setX(int x) {
/*  95 */     this.x = x;
/*  96 */     return this;
/*     */   }
/*     */   
/*     */   protected Vec3i setY(int y) {
/* 100 */     this.y = y;
/* 101 */     return this;
/*     */   }
/*     */   
/*     */   protected Vec3i setZ(int z) {
/* 105 */     this.z = z;
/* 106 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3i add(int x, int y, int z) {
/* 116 */     return (x == 0 && y == 0 && z == 0) ? this : new Vec3i(getX() + x, getY() + y, getZ() + z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3i add(Vec3i vec) {
/* 126 */     return add(vec.getX(), vec.getY(), vec.getZ());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3i subtract(Vec3i vec) {
/* 136 */     return add(-vec.getX(), -vec.getY(), -vec.getZ());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3i multiply(int scale) {
/* 145 */     if (scale == 1) {
/* 146 */       return this;
/*     */     }
/* 148 */     return (scale == 0) ? ZERO : new Vec3i(getX() * scale, getY() * scale, getZ() * scale);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3i up() {
/* 156 */     return up(1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3i up(int distance) {
/* 165 */     return offset(Direction.UP, distance);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3i down() {
/* 172 */     return down(1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3i down(int distance) {
/* 181 */     return offset(Direction.DOWN, distance);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3i north() {
/* 188 */     return north(1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3i north(int distance) {
/* 197 */     return offset(Direction.NORTH, distance);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3i south() {
/* 204 */     return south(1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3i south(int distance) {
/* 213 */     return offset(Direction.SOUTH, distance);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3i west() {
/* 220 */     return west(1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3i west(int distance) {
/* 229 */     return offset(Direction.WEST, distance);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3i east() {
/* 236 */     return east(1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3i east(int distance) {
/* 245 */     return offset(Direction.EAST, distance);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3i offset(Direction direction) {
/* 252 */     return offset(direction, 1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3i offset(Direction direction, int distance) {
/* 261 */     if (distance == 0) {
/* 262 */       return this;
/*     */     }
/* 264 */     return new Vec3i(getX() + direction.getOffsetX() * distance, getY() + direction.getOffsetY() * distance, getZ() + direction.getOffsetZ() * distance);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3i offset(Direction.Axis axis, int distance) {
/* 274 */     if (distance == 0) {
/* 275 */       return this;
/*     */     }
/* 277 */     int i = (axis == Direction.Axis.X) ? distance : 0;
/* 278 */     int j = (axis == Direction.Axis.Y) ? distance : 0;
/* 279 */     int k = (axis == Direction.Axis.Z) ? distance : 0;
/* 280 */     return new Vec3i(getX() + i, getY() + j, getZ() + k);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3i crossProduct(Vec3i vec) {
/* 286 */     return new Vec3i(getY() * vec.getZ() - getZ() * vec.getY(), getZ() * vec.getX() - getX() * vec.getZ(), getX() * vec.getY() - getY() * vec.getX());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isWithinDistance(Vec3i vec, double distance) {
/* 296 */     return (getSquaredDistance(vec) < MathHelper.square(distance));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isWithinDistance(Position pos, double distance) {
/* 303 */     return (getSquaredDistance(pos) < MathHelper.square(distance));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double getSquaredDistance(Vec3i vec) {
/* 313 */     return getSquaredDistance(vec.getX(), vec.getY(), vec.getZ());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double getSquaredDistance(Position pos) {
/* 320 */     return getSquaredDistanceFromCenter(pos.getX(), pos.getY(), pos.getZ());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double getSquaredDistanceFromCenter(double x, double y, double z) {
/* 329 */     double d = getX() + 0.5D - x;
/* 330 */     double e = getY() + 0.5D - y;
/* 331 */     double f = getZ() + 0.5D - z;
/* 332 */     return d * d + e * e + f * f;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double getSquaredDistance(double x, double y, double z) {
/* 340 */     double d = getX() - x;
/* 341 */     double e = getY() - y;
/* 342 */     double f = getZ() - z;
/* 343 */     return d * d + e * e + f * f;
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
/*     */   public int getManhattanDistance(Vec3i vec) {
/* 355 */     float f = Math.abs(vec.getX() - getX());
/* 356 */     float g = Math.abs(vec.getY() - getY());
/* 357 */     float h = Math.abs(vec.getZ() - getZ());
/* 358 */     return (int)(f + g + h);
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
/*     */   public int getChebyshevDistance(Vec3i vec) {
/* 370 */     int i = Math.abs(getX() - vec.getX());
/* 371 */     int j = Math.abs(getY() - vec.getY());
/* 372 */     int k = Math.abs(getZ() - vec.getZ());
/* 373 */     return Math.max(Math.max(i, j), k);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getComponentAlongAxis(Direction.Axis axis) {
/* 380 */     return axis.choose(this.x, this.y, this.z);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 384 */     return MoreObjects.toStringHelper(this).add("x", getX()).add("y", getY()).add("z", getZ()).toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toShortString() {
/* 391 */     return "" + getX() + ", " + getX() + ", " + getY();
/*     */   }
/*     */   
/*     */   static {
/*     */     CODEC = Codec.INT_STREAM.comapFlatMap(stream -> Util.decodeFixedLengthArray(stream, 3).map(()), vec -> IntStream.of(new int[] { vec.getX(), vec.getY(), vec.getZ() }));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\Vec3i.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */