/*     */ package net.minecraft.util.math;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import org.joml.Vector3f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Vec3d
/*     */   implements Position
/*     */ {
/*     */   public static final Codec<Vec3d> CODEC;
/*     */   
/*     */   public static final PacketCodec<ByteBuf, Vec3d> PACKET_CODEC = new PacketCodec<ByteBuf, Vec3d>()
/*     */     {
/*     */       public Vec3d decode(ByteBuf byteBuf) {
/*  34 */         return PacketByteBuf.readVec3d(byteBuf);
/*     */       }
/*     */       
/*     */       public void encode(ByteBuf byteBuf, Vec3d vec3d) {
/*  38 */         PacketByteBuf.writeVec3d(byteBuf, vec3d);
/*     */       }
/*     */     };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final Vec3d ZERO = new Vec3d(0.0D, 0.0D, 0.0D);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final double x;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final double y;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final double z;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Vec3d unpackRgb(int rgb) {
/*  67 */     double d = (rgb >> 16 & 0xFF) / 255.0D;
/*  68 */     double e = (rgb >> 8 & 0xFF) / 255.0D;
/*  69 */     double f = (rgb & 0xFF) / 255.0D;
/*  70 */     return new Vec3d(d, e, f);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Vec3d of(Vec3i vec) {
/*  77 */     return new Vec3d(vec.getX(), vec.getY(), vec.getZ());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Vec3d add(Vec3i vec, double deltaX, double deltaY, double deltaZ) {
/*  85 */     return new Vec3d(vec.getX() + deltaX, vec.getY() + deltaY, vec.getZ() + deltaZ);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Vec3d ofCenter(Vec3i vec) {
/*  92 */     return add(vec, 0.5D, 0.5D, 0.5D);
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
/*     */   public static Vec3d ofBottomCenter(Vec3i vec) {
/* 105 */     return add(vec, 0.5D, 0.0D, 0.5D);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Vec3d ofCenter(Vec3i vec, double deltaY) {
/* 116 */     return add(vec, 0.5D, deltaY, 0.5D);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3d(double x, double y, double z) {
/* 123 */     this.x = x;
/* 124 */     this.y = y;
/* 125 */     this.z = z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3d(Vector3f vec) {
/* 132 */     this(vec.x(), vec.y(), vec.z());
/*     */   }
/*     */   
/*     */   public Vec3d(Vec3i vec) {
/* 136 */     this(vec.getX(), vec.getY(), vec.getZ());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3d relativize(Vec3d vec) {
/* 146 */     return new Vec3d(vec.x - this.x, vec.y - this.y, vec.z - this.z);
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
/*     */   public Vec3d normalize() {
/* 159 */     double d = Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
/* 160 */     return (d < 9.999999747378752E-6D) ? ZERO : new Vec3d(this.x / d, this.y / d, this.z / d);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double dotProduct(Vec3d vec) {
/* 167 */     return this.x * vec.x + this.y * vec.y + this.z * vec.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3d crossProduct(Vec3d vec) {
/* 174 */     return new Vec3d(this.y * vec.z - this.z * vec.y, this.z * vec.x - this.x * vec.z, this.x * vec.y - this.y * vec.x);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3d subtract(Vec3d vec) {
/* 185 */     return subtract(vec.x, vec.y, vec.z);
/*     */   }
/*     */   
/*     */   public Vec3d subtract(double value) {
/* 189 */     return subtract(value, value, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3d subtract(double x, double y, double z) {
/* 199 */     return add(-x, -y, -z);
/*     */   }
/*     */   
/*     */   public Vec3d add(double value) {
/* 203 */     return add(value, value, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3d add(Vec3d vec) {
/* 212 */     return add(vec.x, vec.y, vec.z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3d add(double x, double y, double z) {
/* 221 */     return new Vec3d(this.x + x, this.y + y, this.z + z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isInRange(Position pos, double radius) {
/* 229 */     return (squaredDistanceTo(pos.getX(), pos.getY(), pos.getZ()) < radius * radius);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double distanceTo(Vec3d vec) {
/* 238 */     double d = vec.x - this.x;
/* 239 */     double e = vec.y - this.y;
/* 240 */     double f = vec.z - this.z;
/* 241 */     return Math.sqrt(d * d + e * e + f * f);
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
/*     */   public double squaredDistanceTo(Vec3d vec) {
/* 253 */     double d = vec.x - this.x;
/* 254 */     double e = vec.y - this.y;
/* 255 */     double f = vec.z - this.z;
/* 256 */     return d * d + e * e + f * f;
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
/*     */   public double squaredDistanceTo(double x, double y, double z) {
/* 268 */     double d = x - this.x;
/* 269 */     double e = y - this.y;
/* 270 */     double f = z - this.z;
/* 271 */     return d * d + e * e + f * f;
/*     */   }
/*     */   
/*     */   public boolean isWithinRangeOf(Vec3d vec, double horizontalRange, double verticalRange) {
/* 275 */     double d = vec.getX() - this.x;
/* 276 */     double e = vec.getY() - this.y;
/* 277 */     double f = vec.getZ() - this.z;
/* 278 */     return (MathHelper.squaredHypot(d, f) < MathHelper.square(horizontalRange) && Math.abs(e) < verticalRange);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3d multiply(double value) {
/* 289 */     return multiply(value, value, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3d negate() {
/* 296 */     return multiply(-1.0D);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3d multiply(Vec3d vec) {
/* 307 */     return multiply(vec.x, vec.y, vec.z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3d multiply(double x, double y, double z) {
/* 318 */     return new Vec3d(this.x * x, this.y * y, this.z * z);
/*     */   }
/*     */   
/*     */   public Vec3d getHorizontal() {
/* 322 */     return new Vec3d(this.x, 0.0D, this.z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3d addRandom(Random random, float multiplier) {
/* 329 */     return add(((random.nextFloat() - 0.5F) * multiplier), ((random.nextFloat() - 0.5F) * multiplier), ((random.nextFloat() - 0.5F) * multiplier));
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
/*     */   public double length() {
/* 341 */     return Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double lengthSquared() {
/* 352 */     return this.x * this.x + this.y * this.y + this.z * this.z;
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
/*     */   public double horizontalLength() {
/* 365 */     return Math.sqrt(this.x * this.x + this.z * this.z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double horizontalLengthSquared() {
/* 376 */     return this.x * this.x + this.z * this.z;
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 380 */     if (this == o)
/* 381 */       return true; 
/* 382 */     if (!(o instanceof Vec3d))
/* 383 */       return false;  Vec3d vec3d = (Vec3d)o;
/* 384 */     if (Double.compare(vec3d.x, this.x) != 0) {
/* 385 */       return false;
/*     */     }
/* 387 */     return (Double.compare(vec3d.y, this.y) != 0) ? false : ((Double.compare(vec3d.z, this.z) == 0));
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 392 */     long l = Double.doubleToLongBits(this.x);
/* 393 */     i = (int)(l ^ l >>> 32L);
/* 394 */     l = Double.doubleToLongBits(this.y);
/* 395 */     i = 31 * i + (int)(l ^ l >>> 32L);
/* 396 */     l = Double.doubleToLongBits(this.z);
/* 397 */     return 31 * i + (int)(l ^ l >>> 32L);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 401 */     return "(" + this.x + ", " + this.y + ", " + this.z + ")";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3d lerp(Vec3d to, double delta) {
/* 411 */     return new Vec3d(MathHelper.lerp(delta, this.x, to.x), MathHelper.lerp(delta, this.y, to.y), MathHelper.lerp(delta, this.z, to.z));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3d rotateX(float angle) {
/* 420 */     float f = MathHelper.cos(angle);
/* 421 */     float g = MathHelper.sin(angle);
/* 422 */     double d = this.x;
/* 423 */     double e = this.y * f + this.z * g;
/* 424 */     double h = this.z * f - this.y * g;
/* 425 */     return new Vec3d(d, e, h);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3d rotateY(float angle) {
/* 434 */     float f = MathHelper.cos(angle);
/* 435 */     float g = MathHelper.sin(angle);
/* 436 */     double d = this.x * f + this.z * g;
/* 437 */     double e = this.y;
/* 438 */     double h = this.z * f - this.x * g;
/* 439 */     return new Vec3d(d, e, h);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3d rotateZ(float angle) {
/* 448 */     float f = MathHelper.cos(angle);
/* 449 */     float g = MathHelper.sin(angle);
/* 450 */     double d = this.x * f + this.y * g;
/* 451 */     double e = this.y * f - this.x * g;
/* 452 */     double h = this.z;
/* 453 */     return new Vec3d(d, e, h);
/*     */   }
/*     */   
/*     */   public Vec3d rotateYClockwise() {
/* 457 */     return new Vec3d(-this.z, this.y, this.x);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Vec3d fromPolar(Vec2f polar) {
/* 468 */     return fromPolar(polar.x, polar.y);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Vec3d fromPolar(float pitch, float yaw) {
/* 477 */     float f = MathHelper.cos(-yaw * 0.017453292F - 3.1415927F);
/* 478 */     float g = MathHelper.sin(-yaw * 0.017453292F - 3.1415927F);
/* 479 */     float h = -MathHelper.cos(-pitch * 0.017453292F);
/* 480 */     float i = MathHelper.sin(-pitch * 0.017453292F);
/* 481 */     return new Vec3d((g * h), i, (f * h));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3d floorAlongAxes(EnumSet<Direction.Axis> axes) {
/* 488 */     double d = axes.contains(Direction.Axis.X) ? MathHelper.floor(this.x) : this.x;
/* 489 */     double e = axes.contains(Direction.Axis.Y) ? MathHelper.floor(this.y) : this.y;
/* 490 */     double f = axes.contains(Direction.Axis.Z) ? MathHelper.floor(this.z) : this.z;
/* 491 */     return new Vec3d(d, e, f);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double getComponentAlongAxis(Direction.Axis axis) {
/* 498 */     return axis.choose(this.x, this.y, this.z);
/*     */   }
/*     */   
/*     */   public Vec3d withAxis(Direction.Axis axis, double value) {
/* 502 */     double d = (axis == Direction.Axis.X) ? value : this.x;
/* 503 */     double e = (axis == Direction.Axis.Y) ? value : this.y;
/* 504 */     double f = (axis == Direction.Axis.Z) ? value : this.z;
/* 505 */     return new Vec3d(d, e, f);
/*     */   }
/*     */   
/*     */   public Vec3d offset(Direction direction, double value) {
/* 509 */     Vec3i vec3i = direction.getVector();
/* 510 */     return new Vec3d(this.x + value * vec3i.getX(), this.y + value * vec3i.getY(), this.z + value * vec3i.getZ());
/*     */   }
/*     */ 
/*     */   
/*     */   public final double getX() {
/* 515 */     return this.x;
/*     */   }
/*     */ 
/*     */   
/*     */   public final double getY() {
/* 520 */     return this.y;
/*     */   }
/*     */ 
/*     */   
/*     */   public final double getZ() {
/* 525 */     return this.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector3f toVector3f() {
/* 532 */     return new Vector3f((float)this.x, (float)this.y, (float)this.z);
/*     */   }
/*     */   
/*     */   public Vec3d projectOnto(Vec3d vec) {
/* 536 */     return (vec.lengthSquared() == 0.0D) ? vec : vec.multiply(dotProduct(vec)).multiply(1.0D / vec.lengthSquared());
/*     */   }
/*     */   
/*     */   static {
/*     */     CODEC = Codec.DOUBLE.listOf().comapFlatMap(coordinates -> Util.decodeFixedLengthList(coordinates, 3).map(()), vec -> List.of(Double.valueOf(vec.getX()), Double.valueOf(vec.getY()), Double.valueOf(vec.getZ())));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\Vec3d.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */