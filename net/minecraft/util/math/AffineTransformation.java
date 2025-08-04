/*     */ package net.minecraft.util.math;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function4;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import org.apache.commons.lang3.tuple.Triple;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Matrix3f;
/*     */ import org.joml.Matrix4f;
/*     */ import org.joml.Matrix4fc;
/*     */ import org.joml.Quaternionf;
/*     */ import org.joml.Quaternionfc;
/*     */ import org.joml.Vector3f;
/*     */ import org.joml.Vector3fc;
/*     */ 
/*     */ public final class AffineTransformation {
/*     */   private final Matrix4fc matrix;
/*     */   public static final Codec<AffineTransformation> CODEC;
/*     */   private boolean initialized;
/*     */   @Nullable
/*     */   private Vector3f translation;
/*     */   @Nullable
/*     */   private Quaternionf leftRotation;
/*  28 */   public static final Codec<AffineTransformation> ANY_CODEC = Codec.withAlternative(CODEC, Codecs.MATRIX_4F.xmap(AffineTransformation::new, AffineTransformation::getMatrix)); @Nullable private Vector3f scale; @Nullable private Quaternionf rightRotation; private static final AffineTransformation IDENTITY; static { IDENTITY = (AffineTransformation)Util.make(() -> { AffineTransformation affineTransformation = new AffineTransformation((Matrix4fc)new Matrix4f()); affineTransformation.translation = new Vector3f(); affineTransformation.leftRotation = new Quaternionf(); affineTransformation.scale = new Vector3f(1.0F, 1.0F, 1.0F); affineTransformation.rightRotation = new Quaternionf(); affineTransformation.initialized = true; return affineTransformation; }); } static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codecs.VECTOR_3F.fieldOf("translation").forGetter(()), (App)Codecs.ROTATION.fieldOf("left_rotation").forGetter(()), (App)Codecs.VECTOR_3F.fieldOf("scale").forGetter(()), (App)Codecs.ROTATION.fieldOf("right_rotation").forGetter(())).apply((Applicative)instance, AffineTransformation::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AffineTransformation(@Nullable Matrix4fc matrix) {
/*  59 */     if (matrix == null) {
/*  60 */       this.matrix = (Matrix4fc)new Matrix4f();
/*     */     } else {
/*  62 */       this.matrix = matrix;
/*     */     } 
/*     */   }
/*     */   
/*     */   public AffineTransformation(@Nullable Vector3f translation, @Nullable Quaternionf leftRotation, @Nullable Vector3f scale, @Nullable Quaternionf rightRotation) {
/*  67 */     this.matrix = (Matrix4fc)setup(translation, leftRotation, scale, rightRotation);
/*  68 */     this.translation = (translation != null) ? translation : new Vector3f();
/*  69 */     this.leftRotation = (leftRotation != null) ? leftRotation : new Quaternionf();
/*  70 */     this.scale = (scale != null) ? scale : new Vector3f(1.0F, 1.0F, 1.0F);
/*  71 */     this.rightRotation = (rightRotation != null) ? rightRotation : new Quaternionf();
/*  72 */     this.initialized = true;
/*     */   }
/*     */   
/*     */   public static AffineTransformation identity() {
/*  76 */     return IDENTITY;
/*     */   }
/*     */   
/*     */   public AffineTransformation multiply(AffineTransformation other) {
/*  80 */     Matrix4f matrix4f = copyMatrix();
/*  81 */     matrix4f.mul(other.getMatrix());
/*  82 */     return new AffineTransformation((Matrix4fc)matrix4f);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public AffineTransformation invert() {
/*  87 */     if (this == IDENTITY) {
/*  88 */       return this;
/*     */     }
/*  90 */     Matrix4f matrix4f = copyMatrix().invertAffine();
/*  91 */     return matrix4f.isFinite() ? new AffineTransformation((Matrix4fc)matrix4f) : null;
/*     */   }
/*     */ 
/*     */   
/*     */   private void init() {
/*  96 */     if (!this.initialized) {
/*  97 */       float f = 1.0F / this.matrix.m33();
/*  98 */       Triple<Quaternionf, Vector3f, Quaternionf> triple = MatrixUtil.svdDecompose((new Matrix3f(this.matrix)).scale(f));
/*  99 */       this.translation = this.matrix.getTranslation(new Vector3f()).mul(f);
/* 100 */       this.leftRotation = new Quaternionf((Quaternionfc)triple.getLeft());
/* 101 */       this.scale = new Vector3f((Vector3fc)triple.getMiddle());
/* 102 */       this.rightRotation = new Quaternionf((Quaternionfc)triple.getRight());
/* 103 */       this.initialized = true;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static Matrix4f setup(@Nullable Vector3f translation, @Nullable Quaternionf leftRotation, @Nullable Vector3f scale, @Nullable Quaternionf rightRotation) {
/* 110 */     Matrix4f matrix4f = new Matrix4f();
/* 111 */     if (translation != null) {
/* 112 */       matrix4f.translation((Vector3fc)translation);
/*     */     }
/*     */     
/* 115 */     if (leftRotation != null) {
/* 116 */       matrix4f.rotate((Quaternionfc)leftRotation);
/*     */     }
/*     */     
/* 119 */     if (scale != null) {
/* 120 */       matrix4f.scale((Vector3fc)scale);
/*     */     }
/*     */     
/* 123 */     if (rightRotation != null) {
/* 124 */       matrix4f.rotate((Quaternionfc)rightRotation);
/*     */     }
/*     */     
/* 127 */     return matrix4f;
/*     */   }
/*     */   
/*     */   public Matrix4fc getMatrix() {
/* 131 */     return this.matrix;
/*     */   }
/*     */   
/*     */   public Matrix4f copyMatrix() {
/* 135 */     return new Matrix4f(this.matrix);
/*     */   }
/*     */   
/*     */   public Vector3f getTranslation() {
/* 139 */     init();
/* 140 */     return new Vector3f((Vector3fc)this.translation);
/*     */   }
/*     */   
/*     */   public Quaternionf getLeftRotation() {
/* 144 */     init();
/* 145 */     return new Quaternionf((Quaternionfc)this.leftRotation);
/*     */   }
/*     */   
/*     */   public Vector3f getScale() {
/* 149 */     init();
/* 150 */     return new Vector3f((Vector3fc)this.scale);
/*     */   }
/*     */   
/*     */   public Quaternionf getRightRotation() {
/* 154 */     init();
/* 155 */     return new Quaternionf((Quaternionfc)this.rightRotation);
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 159 */     if (this == o)
/* 160 */       return true; 
/* 161 */     if (o == null || getClass() != o.getClass())
/*     */     {
/*     */ 
/*     */       
/* 165 */       return false; } 
/*     */     AffineTransformation affineTransformation = (AffineTransformation)o;
/*     */     return Objects.equals(this.matrix, affineTransformation.matrix);
/*     */   }
/*     */   public int hashCode() {
/* 170 */     return Objects.hash(new Object[] { this.matrix });
/*     */   }
/*     */   
/*     */   public AffineTransformation interpolate(AffineTransformation target, float factor) {
/* 174 */     Vector3f vector3f = getTranslation();
/* 175 */     Quaternionf quaternionf = getLeftRotation();
/* 176 */     Vector3f vector3f2 = getScale();
/* 177 */     Quaternionf quaternionf2 = getRightRotation();
/* 178 */     vector3f.lerp((Vector3fc)target.getTranslation(), factor);
/* 179 */     quaternionf.slerp((Quaternionfc)target.getLeftRotation(), factor);
/* 180 */     vector3f2.lerp((Vector3fc)target.getScale(), factor);
/* 181 */     quaternionf2.slerp((Quaternionfc)target.getRightRotation(), factor);
/* 182 */     return new AffineTransformation(vector3f, quaternionf, vector3f2, quaternionf2);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\AffineTransformation.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */