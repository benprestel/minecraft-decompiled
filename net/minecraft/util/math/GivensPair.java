/*    */ package net.minecraft.util.math;
/*    */ 
/*    */ import org.joml.Math;
/*    */ import org.joml.Matrix3f;
/*    */ import org.joml.Quaternionf;
/*    */ 
/*    */ public final class GivensPair
/*    */   extends Record {
/*    */   private final float sinHalf;
/*    */   
/*    */   public static GivensPair normalize(float a, float b) {
/* 12 */     float f = Math.invsqrt(a * a + b * b);
/* 13 */     return new GivensPair(f * a, f * b); } private final float cosHalf; public GivensPair(float f, float g) {
/*    */     this.sinHalf = f;
/*    */     this.cosHalf = g;
/*    */   } public static GivensPair fromAngle(float radians) {
/* 17 */     float f = Math.sin(radians / 2.0F);
/* 18 */     float g = Math.cosFromSin(f, radians / 2.0F);
/* 19 */     return new GivensPair(f, g);
/*    */   }
/*    */   
/*    */   public GivensPair negateSin() {
/* 23 */     return new GivensPair(-this.sinHalf, this.cosHalf);
/*    */   }
/*    */   
/*    */   public Quaternionf setXRotation(Quaternionf quaternionf) {
/* 27 */     return quaternionf.set(this.sinHalf, 0.0F, 0.0F, this.cosHalf);
/*    */   }
/*    */   
/*    */   public Quaternionf setYRotation(Quaternionf quaternionf) {
/* 31 */     return quaternionf.set(0.0F, this.sinHalf, 0.0F, this.cosHalf);
/*    */   }
/*    */   
/*    */   public Quaternionf setZRotation(Quaternionf quaternionf) {
/* 35 */     return quaternionf.set(0.0F, 0.0F, this.sinHalf, this.cosHalf);
/*    */   }
/*    */   
/*    */   public float cosDouble() {
/* 39 */     return this.cosHalf * this.cosHalf - this.sinHalf * this.sinHalf;
/*    */   }
/*    */   
/*    */   public float sinDouble() {
/* 43 */     return 2.0F * this.sinHalf * this.cosHalf;
/*    */   }
/*    */   
/*    */   public Matrix3f setRotationX(Matrix3f matrix3f) {
/* 47 */     matrix3f.m01 = 0.0F;
/* 48 */     matrix3f.m02 = 0.0F;
/* 49 */     matrix3f.m10 = 0.0F;
/* 50 */     matrix3f.m20 = 0.0F;
/* 51 */     float f = cosDouble();
/* 52 */     float g = sinDouble();
/* 53 */     matrix3f.m11 = f;
/* 54 */     matrix3f.m22 = f;
/* 55 */     matrix3f.m12 = g;
/* 56 */     matrix3f.m21 = -g;
/* 57 */     matrix3f.m00 = 1.0F;
/* 58 */     return matrix3f;
/*    */   }
/*    */   
/*    */   public Matrix3f setRotationY(Matrix3f matrix3f) {
/* 62 */     matrix3f.m01 = 0.0F;
/* 63 */     matrix3f.m10 = 0.0F;
/* 64 */     matrix3f.m12 = 0.0F;
/* 65 */     matrix3f.m21 = 0.0F;
/* 66 */     float f = cosDouble();
/* 67 */     float g = sinDouble();
/* 68 */     matrix3f.m00 = f;
/* 69 */     matrix3f.m22 = f;
/* 70 */     matrix3f.m02 = -g;
/* 71 */     matrix3f.m20 = g;
/* 72 */     matrix3f.m11 = 1.0F;
/* 73 */     return matrix3f;
/*    */   }
/*    */   
/*    */   public Matrix3f setRotationZ(Matrix3f matrix3f) {
/* 77 */     matrix3f.m02 = 0.0F;
/* 78 */     matrix3f.m12 = 0.0F;
/* 79 */     matrix3f.m20 = 0.0F;
/* 80 */     matrix3f.m21 = 0.0F;
/* 81 */     float f = cosDouble();
/* 82 */     float g = sinDouble();
/* 83 */     matrix3f.m00 = f;
/* 84 */     matrix3f.m11 = f;
/* 85 */     matrix3f.m01 = g;
/* 86 */     matrix3f.m10 = -g;
/* 87 */     matrix3f.m22 = 1.0F;
/* 88 */     return matrix3f;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/math/GivensPair;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/math/GivensPair;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/math/GivensPair;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/math/GivensPair;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/math/GivensPair;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/math/GivensPair;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public float sinHalf() {
/*    */     return this.sinHalf;
/*    */   }
/*    */   
/*    */   public float cosHalf() {
/*    */     return this.cosHalf;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\GivensPair.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */