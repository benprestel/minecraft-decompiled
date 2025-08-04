/*    */ package net.minecraft.util.math;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import java.util.List;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Vec2f
/*    */ {
/*    */   public static final Vec2f ZERO = new Vec2f(0.0F, 0.0F);
/*    */   public static final Vec2f SOUTH_EAST_UNIT = new Vec2f(1.0F, 1.0F);
/*    */   public static final Vec2f EAST_UNIT = new Vec2f(1.0F, 0.0F);
/*    */   public static final Vec2f WEST_UNIT = new Vec2f(-1.0F, 0.0F);
/*    */   public static final Vec2f SOUTH_UNIT = new Vec2f(0.0F, 1.0F);
/*    */   public static final Vec2f NORTH_UNIT = new Vec2f(0.0F, -1.0F);
/*    */   public static final Vec2f MAX_SOUTH_EAST = new Vec2f(Float.MAX_VALUE, Float.MAX_VALUE);
/*    */   public static final Vec2f MIN_SOUTH_EAST = new Vec2f(Float.MIN_VALUE, Float.MIN_VALUE);
/*    */   public static final Codec<Vec2f> CODEC;
/*    */   public final float x;
/*    */   public final float y;
/*    */   
/*    */   public Vec2f(float x, float y) {
/* 26 */     this.x = x;
/* 27 */     this.y = y;
/*    */   }
/*    */   
/*    */   public Vec2f multiply(float value) {
/* 31 */     return new Vec2f(this.x * value, this.y * value);
/*    */   }
/*    */   
/*    */   public float dot(Vec2f vec) {
/* 35 */     return this.x * vec.x + this.y * vec.y;
/*    */   }
/*    */   
/*    */   public Vec2f add(Vec2f vec) {
/* 39 */     return new Vec2f(this.x + vec.x, this.y + vec.y);
/*    */   }
/*    */   
/*    */   public Vec2f add(float value) {
/* 43 */     return new Vec2f(this.x + value, this.y + value);
/*    */   }
/*    */   
/*    */   public boolean equals(Vec2f other) {
/* 47 */     return (this.x == other.x && this.y == other.y);
/*    */   }
/*    */   
/*    */   public Vec2f normalize() {
/* 51 */     float f = MathHelper.sqrt(this.x * this.x + this.y * this.y);
/* 52 */     return (f < 1.0E-4F) ? ZERO : new Vec2f(this.x / f, this.y / f);
/*    */   }
/*    */   
/*    */   public float length() {
/* 56 */     return MathHelper.sqrt(this.x * this.x + this.y * this.y);
/*    */   }
/*    */   
/*    */   public float lengthSquared() {
/* 60 */     return this.x * this.x + this.y * this.y;
/*    */   }
/*    */   
/*    */   public float distanceSquared(Vec2f vec) {
/* 64 */     float f = vec.x - this.x;
/* 65 */     float g = vec.y - this.y;
/* 66 */     return f * f + g * g;
/*    */   }
/*    */   
/*    */   public Vec2f negate() {
/* 70 */     return new Vec2f(-this.x, -this.y);
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = Codec.FLOAT.listOf().comapFlatMap(rawList -> Util.decodeFixedLengthList(rawList, 2).map(()), vec -> List.of(Float.valueOf(vec.x), Float.valueOf(vec.y)));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\Vec2f.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */