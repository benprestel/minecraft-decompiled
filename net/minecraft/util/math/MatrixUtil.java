/*     */ package net.minecraft.util.math;
/*     */ 
/*     */ import org.apache.commons.lang3.tuple.Triple;
/*     */ import org.joml.Math;
/*     */ import org.joml.Matrix3f;
/*     */ import org.joml.Matrix3fc;
/*     */ import org.joml.Matrix4f;
/*     */ import org.joml.Matrix4fc;
/*     */ import org.joml.Quaternionf;
/*     */ import org.joml.Quaternionfc;
/*     */ import org.joml.Vector3f;
/*     */ 
/*     */ public class MatrixUtil
/*     */ {
/*     */   private static final float COT_PI_OVER_8 = 3.0F + 2.0F * Math.sqrt(2.0F);
/*     */   private static final GivensPair SIN_COS_PI_OVER_8 = GivensPair.fromAngle(0.7853982F);
/*     */   
/*     */   public static Matrix4f scale(Matrix4f matrix, float scalar) {
/*  19 */     return matrix.set(matrix
/*  20 */         .m00() * scalar, matrix.m01() * scalar, matrix.m02() * scalar, matrix.m03() * scalar, matrix
/*     */ 
/*     */ 
/*     */         
/*  24 */         .m10() * scalar, matrix.m11() * scalar, matrix.m12() * scalar, matrix.m13() * scalar, matrix
/*     */ 
/*     */ 
/*     */         
/*  28 */         .m20() * scalar, matrix.m21() * scalar, matrix.m22() * scalar, matrix.m23() * scalar, matrix
/*     */ 
/*     */ 
/*     */         
/*  32 */         .m30() * scalar, matrix.m31() * scalar, matrix.m32() * scalar, matrix.m33() * scalar);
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
/*     */   private static GivensPair approximateGivensQuaternion(float a11, float a12, float a22) {
/*  49 */     float f = 2.0F * (a11 - a22);
/*  50 */     float g = a12; return (COT_PI_OVER_8 * g * g < f * f) ? GivensPair.normalize(g, f) : SIN_COS_PI_OVER_8;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static GivensPair qrGivensQuaternion(float a1, float a2) {
/*  59 */     float f = (float)Math.hypot(a1, a2);
/*  60 */     float g = (f > 1.0E-6F) ? a2 : 0.0F;
/*  61 */     float h = Math.abs(a1) + Math.max(f, 1.0E-6F);
/*  62 */     if (a1 < 0.0F) {
/*  63 */       float i = g;
/*  64 */       g = h;
/*  65 */       h = i;
/*     */     } 
/*     */     
/*  68 */     return GivensPair.normalize(g, h);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void conjugate(Matrix3f X, Matrix3f A) {
/*  75 */     X.mul((Matrix3fc)A);
/*  76 */     A.transpose();
/*  77 */     A.mul((Matrix3fc)X);
/*  78 */     X.set((Matrix3fc)A);
/*     */   }
/*     */   
/*     */   private static void applyJacobiIteration(Matrix3f AtA, Matrix3f matrix3f, Quaternionf quaternionf, Quaternionf quaternionf2) {
/*  82 */     if (AtA.m01 * AtA.m01 + AtA.m10 * AtA.m10 > 1.0E-6F) {
/*  83 */       GivensPair givensPair = approximateGivensQuaternion(AtA.m00, 0.5F * (AtA.m01 + AtA.m10), AtA.m11);
/*  84 */       Quaternionf quaternionf3 = givensPair.setZRotation(quaternionf);
/*  85 */       quaternionf2.mul((Quaternionfc)quaternionf3);
/*  86 */       givensPair.setRotationZ(matrix3f);
/*  87 */       conjugate(AtA, matrix3f);
/*     */     } 
/*     */     
/*  90 */     if (AtA.m02 * AtA.m02 + AtA.m20 * AtA.m20 > 1.0E-6F) {
/*  91 */       GivensPair givensPair = approximateGivensQuaternion(AtA.m00, 0.5F * (AtA.m02 + AtA.m20), AtA.m22).negateSin();
/*  92 */       Quaternionf quaternionf3 = givensPair.setYRotation(quaternionf);
/*  93 */       quaternionf2.mul((Quaternionfc)quaternionf3);
/*  94 */       givensPair.setRotationY(matrix3f);
/*  95 */       conjugate(AtA, matrix3f);
/*     */     } 
/*     */     
/*  98 */     if (AtA.m12 * AtA.m12 + AtA.m21 * AtA.m21 > 1.0E-6F) {
/*  99 */       GivensPair givensPair = approximateGivensQuaternion(AtA.m11, 0.5F * (AtA.m12 + AtA.m21), AtA.m22);
/* 100 */       Quaternionf quaternionf3 = givensPair.setXRotation(quaternionf);
/* 101 */       quaternionf2.mul((Quaternionfc)quaternionf3);
/* 102 */       givensPair.setRotationX(matrix3f);
/* 103 */       conjugate(AtA, matrix3f);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static Quaternionf applyJacobiIterations(Matrix3f AtA, int numJacobiIterations) {
/* 108 */     Quaternionf quaternionf = new Quaternionf();
/* 109 */     Matrix3f matrix3f = new Matrix3f();
/* 110 */     Quaternionf quaternionf2 = new Quaternionf();
/*     */     
/* 112 */     for (int i = 0; i < numJacobiIterations; i++) {
/* 113 */       applyJacobiIteration(AtA, matrix3f, quaternionf2, quaternionf);
/*     */     }
/*     */     
/* 116 */     quaternionf.normalize();
/* 117 */     return quaternionf;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Triple<Quaternionf, Vector3f, Quaternionf> svdDecompose(Matrix3f A) {
/* 126 */     Matrix3f matrix3f = new Matrix3f((Matrix3fc)A);
/* 127 */     matrix3f.transpose();
/* 128 */     matrix3f.mul((Matrix3fc)A);
/* 129 */     Quaternionf quaternionf = applyJacobiIterations(matrix3f, 5);
/* 130 */     float f = matrix3f.m00;
/* 131 */     float g = matrix3f.m11;
/* 132 */     boolean bl = (f < 1.0E-6D);
/* 133 */     boolean bl2 = (g < 1.0E-6D);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 145 */     Matrix3f matrix3f2 = matrix3f; Matrix3f matrix3f3 = A.rotate((Quaternionfc)quaternionf); Quaternionf quaternionf2 = new Quaternionf(); Quaternionf quaternionf3 = new Quaternionf(); if (bl) { givensPair = qrGivensQuaternion(matrix3f3.m11, -matrix3f3.m10); } else { givensPair = qrGivensQuaternion(matrix3f3.m00, matrix3f3.m01); }  Quaternionf quaternionf4 = givensPair.setZRotation(quaternionf3); Matrix3f matrix3f4 = givensPair.setRotationZ(matrix3f2);
/* 146 */     quaternionf2.mul((Quaternionfc)quaternionf4);
/* 147 */     matrix3f4.transpose().mul((Matrix3fc)matrix3f3);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 156 */     matrix3f2 = matrix3f3; if (bl) { givensPair = qrGivensQuaternion(matrix3f4.m22, -matrix3f4.m20); } else { givensPair = qrGivensQuaternion(matrix3f4.m00, matrix3f4.m02); }  GivensPair givensPair = givensPair.negateSin(); Quaternionf quaternionf5 = givensPair.setYRotation(quaternionf3); Matrix3f matrix3f5 = givensPair.setRotationY(matrix3f2);
/* 157 */     quaternionf2.mul((Quaternionfc)quaternionf5);
/* 158 */     matrix3f5.transpose().mul((Matrix3fc)matrix3f4);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 166 */     matrix3f2 = matrix3f4; if (bl2) { givensPair = qrGivensQuaternion(matrix3f5.m22, -matrix3f5.m21); } else { givensPair = qrGivensQuaternion(matrix3f5.m11, matrix3f5.m12); }  Quaternionf quaternionf6 = givensPair.setXRotation(quaternionf3); Matrix3f matrix3f6 = givensPair.setRotationX(matrix3f2);
/* 167 */     quaternionf2.mul((Quaternionfc)quaternionf6);
/* 168 */     matrix3f6.transpose().mul((Matrix3fc)matrix3f5);
/* 169 */     Vector3f vector3f = new Vector3f(matrix3f6.m00, matrix3f6.m11, matrix3f6.m22);
/* 170 */     return Triple.of(quaternionf2, vector3f, quaternionf.conjugate());
/*     */   }
/*     */   
/*     */   private static boolean isPropertyBitSet(Matrix4fc matrix, int property) {
/* 174 */     return ((matrix.properties() & property) != 0);
/*     */   }
/*     */   
/*     */   public static boolean hasProperty(Matrix4fc matrix, int property) {
/* 178 */     if (isPropertyBitSet(matrix, property))
/* 179 */       return true; 
/* 180 */     if (matrix instanceof Matrix4f) { Matrix4f matrix4f = (Matrix4f)matrix;
/* 181 */       matrix4f.determineProperties();
/* 182 */       return isPropertyBitSet(matrix, property); }
/*     */     
/* 184 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean isIdentity(Matrix4fc matrix) {
/* 189 */     return hasProperty(matrix, 4);
/*     */   }
/*     */   
/*     */   public static boolean isTranslation(Matrix4fc matrix) {
/* 193 */     return hasProperty(matrix, 8);
/*     */   }
/*     */   
/*     */   public static boolean isOrthonormal(Matrix4fc matrix) {
/* 197 */     return hasProperty(matrix, 16);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\MatrixUtil.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */