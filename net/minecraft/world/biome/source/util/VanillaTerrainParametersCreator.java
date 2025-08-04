/*     */ package net.minecraft.world.biome.source.util;
/*     */ 
/*     */ import net.minecraft.util.function.ToFloatFunction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Spline;
/*     */ import net.minecraft.world.gen.densityfunction.DensityFunctions;
/*     */ 
/*     */ public class VanillaTerrainParametersCreator
/*     */ {
/*     */   private static final float field_38024 = -0.51F;
/*     */   private static final float field_38025 = -0.4F;
/*     */   private static final float field_38026 = 0.1F;
/*     */   private static final float field_38027 = -0.15F;
/*  14 */   private static final ToFloatFunction<Float> IDENTITY = ToFloatFunction.IDENTITY; static { OFFSET_AMPLIFIER = ToFloatFunction.fromFloat(value -> (value < 0.0F) ? value : (value * 2.0F));
/*  15 */     FACTOR_AMPLIFIER = ToFloatFunction.fromFloat(value -> 1.25F - 6.25F / (value + 5.0F));
/*  16 */     JAGGEDNESS_AMPLIFIER = ToFloatFunction.fromFloat(value -> value * 2.0F); }
/*     */ 
/*     */   
/*     */   private static final ToFloatFunction<Float> OFFSET_AMPLIFIER;
/*     */   private static final ToFloatFunction<Float> FACTOR_AMPLIFIER;
/*     */   private static final ToFloatFunction<Float> JAGGEDNESS_AMPLIFIER;
/*     */   
/*     */   public static <C, I extends ToFloatFunction<C>> Spline<C, I> createOffsetSpline(I continents, I erosion, I ridgesFolded, boolean amplified) {
/*  24 */     ToFloatFunction<Float> toFloatFunction = amplified ? OFFSET_AMPLIFIER : IDENTITY;
/*  25 */     Spline<C, I> spline = createContinentalOffsetSpline(erosion, ridgesFolded, -0.15F, 0.0F, 0.0F, 0.1F, 0.0F, -0.03F, false, false, toFloatFunction);
/*  26 */     Spline<C, I> spline2 = createContinentalOffsetSpline(erosion, ridgesFolded, -0.1F, 0.03F, 0.1F, 0.1F, 0.01F, -0.03F, false, false, toFloatFunction);
/*  27 */     Spline<C, I> spline3 = createContinentalOffsetSpline(erosion, ridgesFolded, -0.1F, 0.03F, 0.1F, 0.7F, 0.01F, -0.03F, true, true, toFloatFunction);
/*  28 */     Spline<C, I> spline4 = createContinentalOffsetSpline(erosion, ridgesFolded, -0.05F, 0.03F, 0.1F, 1.0F, 0.01F, 0.01F, true, true, toFloatFunction);
/*  29 */     return Spline.builder((ToFloatFunction)continents, toFloatFunction)
/*  30 */       .add(-1.1F, 0.044F)
/*  31 */       .add(-1.02F, -0.2222F)
/*  32 */       .add(-0.51F, -0.2222F)
/*  33 */       .add(-0.44F, -0.12F)
/*  34 */       .add(-0.18F, -0.12F)
/*  35 */       .add(-0.16F, spline)
/*  36 */       .add(-0.15F, spline)
/*  37 */       .add(-0.1F, spline2)
/*  38 */       .add(0.25F, spline3)
/*  39 */       .add(1.0F, spline4)
/*  40 */       .build();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <C, I extends ToFloatFunction<C>> Spline<C, I> createFactorSpline(I continents, I erosion, I ridges, I ridgesFolded, boolean amplified) {
/*  50 */     ToFloatFunction<Float> toFloatFunction = amplified ? FACTOR_AMPLIFIER : IDENTITY;
/*  51 */     return Spline.builder((ToFloatFunction)continents, IDENTITY)
/*  52 */       .add(-0.19F, 3.95F)
/*  53 */       .add(-0.15F, method_42054(erosion, ridges, ridgesFolded, 6.25F, true, IDENTITY))
/*  54 */       .add(-0.1F, method_42054(erosion, ridges, ridgesFolded, 5.47F, true, toFloatFunction))
/*  55 */       .add(0.03F, method_42054(erosion, ridges, ridgesFolded, 5.08F, true, toFloatFunction))
/*  56 */       .add(0.06F, method_42054(erosion, ridges, ridgesFolded, 4.69F, false, toFloatFunction))
/*  57 */       .build();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <C, I extends ToFloatFunction<C>> Spline<C, I> createJaggednessSpline(I continents, I erosion, I ridges, I ridgesFolded, boolean amplified) {
/*  66 */     ToFloatFunction<Float> toFloatFunction = amplified ? JAGGEDNESS_AMPLIFIER : IDENTITY;
/*  67 */     float f = 0.65F;
/*  68 */     return Spline.builder((ToFloatFunction)continents, toFloatFunction)
/*  69 */       .add(-0.11F, 0.0F)
/*  70 */       .add(0.03F, method_42053(erosion, ridges, ridgesFolded, 1.0F, 0.5F, 0.0F, 0.0F, toFloatFunction))
/*  71 */       .add(0.65F, method_42053(erosion, ridges, ridgesFolded, 1.0F, 1.0F, 1.0F, 0.0F, toFloatFunction))
/*  72 */       .build();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static <C, I extends ToFloatFunction<C>> Spline<C, I> method_42053(I erosion, I ridges, I ridgesFolded, float f, float g, float h, float i, ToFloatFunction<Float> amplifier) {
/*  78 */     float j = -0.5775F;
/*  79 */     Spline<C, I> spline = method_42052(ridges, ridgesFolded, f, h, amplifier);
/*  80 */     Spline<C, I> spline2 = method_42052(ridges, ridgesFolded, g, i, amplifier);
/*  81 */     return Spline.builder((ToFloatFunction)erosion, amplifier).add(-1.0F, spline).add(-0.78F, spline2).add(-0.5775F, spline2).add(-0.375F, 0.0F).build();
/*     */   }
/*     */   
/*     */   private static <C, I extends ToFloatFunction<C>> Spline<C, I> method_42052(I ridges, I ridgesFolded, float f, float g, ToFloatFunction<Float> amplifier) {
/*  85 */     float h = DensityFunctions.getPeaksValleysNoise(0.4F);
/*  86 */     float i = DensityFunctions.getPeaksValleysNoise(0.56666666F);
/*  87 */     float j = (h + i) / 2.0F;
/*  88 */     Spline.Builder<C, I> builder = Spline.builder((ToFloatFunction)ridgesFolded, amplifier);
/*  89 */     builder.add(h, 0.0F);
/*  90 */     if (g > 0.0F) {
/*  91 */       builder.add(j, method_42049(ridges, g, amplifier));
/*     */     } else {
/*  93 */       builder.add(j, 0.0F);
/*     */     } 
/*     */     
/*  96 */     if (f > 0.0F) {
/*  97 */       builder.add(1.0F, method_42049(ridges, f, amplifier));
/*     */     } else {
/*  99 */       builder.add(1.0F, 0.0F);
/*     */     } 
/*     */     
/* 102 */     return builder.build();
/*     */   }
/*     */   
/*     */   private static <C, I extends ToFloatFunction<C>> Spline<C, I> method_42049(I ridges, float f, ToFloatFunction<Float> amplifier) {
/* 106 */     float g = 0.63F * f;
/* 107 */     float h = 0.3F * f;
/* 108 */     return Spline.builder((ToFloatFunction)ridges, amplifier).add(-0.01F, g).add(0.01F, h).build();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static <C, I extends ToFloatFunction<C>> Spline<C, I> method_42054(I erosion, I ridges, I ridgesFolded, float f, boolean bl, ToFloatFunction<Float> amplifier) {
/* 114 */     Spline<C, I> spline = Spline.builder((ToFloatFunction)ridges, amplifier).add(-0.2F, 6.3F).add(0.2F, f).build();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 121 */     Spline.Builder<C, I> builder = Spline.builder((ToFloatFunction)erosion, amplifier).add(-0.6F, spline).add(-0.5F, Spline.builder((ToFloatFunction)ridges, amplifier).add(-0.05F, 6.3F).add(0.05F, 2.67F).build()).add(-0.35F, spline).add(-0.25F, spline).add(-0.1F, Spline.builder((ToFloatFunction)ridges, amplifier).add(-0.05F, 2.67F).add(0.05F, 6.3F).build()).add(0.03F, spline);
/* 122 */     if (bl) {
/* 123 */       Spline<C, I> spline2 = Spline.builder((ToFloatFunction)ridges, amplifier).add(0.0F, f).add(0.1F, 0.625F).build();
/* 124 */       Spline<C, I> spline3 = Spline.builder((ToFloatFunction)ridgesFolded, amplifier).add(-0.9F, f).add(-0.69F, spline2).build();
/* 125 */       builder.add(0.35F, f).add(0.45F, spline3).add(0.55F, spline3).add(0.62F, f);
/*     */     } else {
/* 127 */       Spline<C, I> spline2 = Spline.builder((ToFloatFunction)ridgesFolded, amplifier).add(-0.7F, spline).add(-0.15F, 1.37F).build();
/* 128 */       Spline<C, I> spline3 = Spline.builder((ToFloatFunction)ridgesFolded, amplifier).add(0.45F, spline).add(0.7F, 1.56F).build();
/* 129 */       builder.add(0.05F, spline3).add(0.4F, spline3).add(0.45F, spline2).add(0.55F, spline2).add(0.58F, f);
/*     */     } 
/*     */     
/* 132 */     return builder.build();
/*     */   }
/*     */   
/*     */   private static float method_42047(float f, float g, float h, float i) {
/* 136 */     return (g - f) / (i - h);
/*     */   }
/*     */   
/*     */   private static <C, I extends ToFloatFunction<C>> Spline<C, I> method_42050(I ridgesFolded, float f, boolean bl, ToFloatFunction<Float> amplifier) {
/* 140 */     Spline.Builder<C, I> builder = Spline.builder((ToFloatFunction)ridgesFolded, amplifier);
/* 141 */     float g = -0.7F;
/* 142 */     float h = -1.0F;
/* 143 */     float i = getOffsetValue(-1.0F, f, -0.7F);
/* 144 */     float j = 1.0F;
/* 145 */     float k = getOffsetValue(1.0F, f, -0.7F);
/* 146 */     float l = method_42045(f);
/* 147 */     float m = -0.65F;
/* 148 */     if (-0.65F < l && l < 1.0F) {
/* 149 */       float n = getOffsetValue(-0.65F, f, -0.7F);
/* 150 */       float o = -0.75F;
/* 151 */       float p = getOffsetValue(-0.75F, f, -0.7F);
/* 152 */       float q = method_42047(i, p, -1.0F, -0.75F);
/* 153 */       builder.add(-1.0F, i, q);
/* 154 */       builder.add(-0.75F, p);
/* 155 */       builder.add(-0.65F, n);
/* 156 */       float r = getOffsetValue(l, f, -0.7F);
/* 157 */       float s = method_42047(r, k, l, 1.0F);
/* 158 */       float t = 0.01F;
/* 159 */       builder.add(l - 0.01F, r);
/* 160 */       builder.add(l, r, s);
/* 161 */       builder.add(1.0F, k, s);
/*     */     } else {
/* 163 */       float n = method_42047(i, k, -1.0F, 1.0F);
/* 164 */       if (bl) {
/* 165 */         builder.add(-1.0F, Math.max(0.2F, i));
/* 166 */         builder.add(0.0F, MathHelper.lerp(0.5F, i, k), n);
/*     */       } else {
/* 168 */         builder.add(-1.0F, i, n);
/*     */       } 
/*     */       
/* 171 */       builder.add(1.0F, k, n);
/*     */     } 
/*     */     
/* 174 */     return builder.build();
/*     */   }
/*     */   
/*     */   private static float getOffsetValue(float f, float g, float h) {
/* 178 */     float i = 1.17F;
/* 179 */     float j = 0.46082947F;
/* 180 */     float k = 1.0F - (1.0F - g) * 0.5F;
/* 181 */     float l = 0.5F * (1.0F - g);
/* 182 */     float m = (f + 1.17F) * 0.46082947F;
/* 183 */     float n = m * k - l;
/* 184 */     return (f < h) ? Math.max(n, -0.2222F) : Math.max(n, 0.0F);
/*     */   }
/*     */   
/*     */   private static float method_42045(float f) {
/* 188 */     float g = 1.17F;
/* 189 */     float h = 0.46082947F;
/* 190 */     float i = 1.0F - (1.0F - f) * 0.5F;
/* 191 */     float j = 0.5F * (1.0F - f);
/* 192 */     return j / 0.46082947F * i - 1.17F;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static <C, I extends ToFloatFunction<C>> Spline<C, I> createContinentalOffsetSpline(I erosion, I ridgesFolded, float continentalness, float f, float g, float h, float i, float j, boolean bl, boolean bl2, ToFloatFunction<Float> amplifier) {
/* 198 */     float k = 0.6F;
/* 199 */     float l = 0.5F;
/* 200 */     float m = 0.5F;
/* 201 */     Spline<C, I> spline = method_42050(ridgesFolded, MathHelper.lerp(h, 0.6F, 1.5F), bl2, amplifier);
/* 202 */     Spline<C, I> spline2 = method_42050(ridgesFolded, MathHelper.lerp(h, 0.6F, 1.0F), bl2, amplifier);
/* 203 */     Spline<C, I> spline3 = method_42050(ridgesFolded, h, bl2, amplifier);
/* 204 */     Spline<C, I> spline4 = method_42048(ridgesFolded, continentalness - 0.15F, 0.5F * h, 
/* 205 */         MathHelper.lerp(0.5F, 0.5F, 0.5F) * h, 0.5F * h, 0.6F * h, 0.5F, amplifier);
/*     */     
/* 207 */     Spline<C, I> spline5 = method_42048(ridgesFolded, continentalness, i * h, f * h, 0.5F * h, 0.6F * h, 0.5F, amplifier);
/* 208 */     Spline<C, I> spline6 = method_42048(ridgesFolded, continentalness, i, i, f, g, 0.5F, amplifier);
/* 209 */     Spline<C, I> spline7 = method_42048(ridgesFolded, continentalness, i, i, f, g, 0.5F, amplifier);
/* 210 */     Spline<C, I> spline8 = Spline.builder((ToFloatFunction)ridgesFolded, amplifier).add(-1.0F, continentalness).add(-0.4F, spline6).add(0.0F, g + 0.07F).build();
/* 211 */     Spline<C, I> spline9 = method_42048(ridgesFolded, -0.02F, j, j, f, g, 0.0F, amplifier);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 218 */     Spline.Builder<C, I> builder = Spline.builder((ToFloatFunction)erosion, amplifier).add(-0.85F, spline).add(-0.7F, spline2).add(-0.4F, spline3).add(-0.35F, spline4).add(-0.1F, spline5).add(0.2F, spline6);
/* 219 */     if (bl) {
/* 220 */       builder.add(0.4F, spline7).add(0.45F, spline8).add(0.55F, spline8).add(0.58F, spline7);
/*     */     }
/*     */     
/* 223 */     builder.add(0.7F, spline9);
/* 224 */     return builder.build();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static <C, I extends ToFloatFunction<C>> Spline<C, I> method_42048(I ridgesFolded, float continentalness, float f, float g, float h, float i, float j, ToFloatFunction<Float> amplifier) {
/* 230 */     float k = Math.max(0.5F * (f - continentalness), j);
/* 231 */     float l = 5.0F * (g - f);
/* 232 */     return Spline.builder((ToFloatFunction)ridgesFolded, amplifier)
/* 233 */       .add(-1.0F, continentalness, k)
/* 234 */       .add(-0.4F, f, Math.min(k, l))
/* 235 */       .add(0.0F, g, l)
/* 236 */       .add(0.4F, h, 2.0F * (h - g))
/* 237 */       .add(1.0F, i, 0.7F * (i - h))
/* 238 */       .build();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\sourc\\util\VanillaTerrainParametersCreator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */