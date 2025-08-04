/*     */ package net.minecraft.util.math.noise;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.gen.noise.NoiseHelper;
/*     */ 
/*     */ public final class PerlinNoiseSampler {
/*     */   private static final float field_31701 = 1.0E-7F;
/*     */   private final byte[] permutation;
/*     */   public final double originX;
/*     */   public final double originY;
/*     */   public final double originZ;
/*     */   
/*     */   public PerlinNoiseSampler(Random random) {
/*  16 */     this.originX = random.nextDouble() * 256.0D;
/*  17 */     this.originY = random.nextDouble() * 256.0D;
/*  18 */     this.originZ = random.nextDouble() * 256.0D;
/*  19 */     this.permutation = new byte[256];
/*     */     int i;
/*  21 */     for (i = 0; i < 256; i++) {
/*  22 */       this.permutation[i] = (byte)i;
/*     */     }
/*     */     
/*  25 */     for (i = 0; i < 256; i++) {
/*  26 */       int j = random.nextInt(256 - i);
/*  27 */       byte b = this.permutation[i];
/*  28 */       this.permutation[i] = this.permutation[i + j];
/*  29 */       this.permutation[i + j] = b;
/*     */     } 
/*     */   }
/*     */   
/*     */   public double sample(double x, double y, double z) {
/*  34 */     return sample(x, y, z, 0.0D, 0.0D);
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public double sample(double x, double y, double z, double yScale, double yMax) {
/*  39 */     double n, d = x + this.originX;
/*  40 */     double e = y + this.originY;
/*  41 */     double f = z + this.originZ;
/*  42 */     int i = MathHelper.floor(d);
/*  43 */     int j = MathHelper.floor(e);
/*  44 */     int k = MathHelper.floor(f);
/*  45 */     double g = d - i;
/*  46 */     double h = e - j;
/*  47 */     double l = f - k;
/*     */     
/*  49 */     if (yScale != 0.0D) {
/*     */       double m;
/*  51 */       if (yMax >= 0.0D && yMax < h) {
/*  52 */         m = yMax;
/*     */       } else {
/*  54 */         m = h;
/*     */       } 
/*     */       
/*  57 */       n = MathHelper.floor(m / yScale + 1.0000000116860974E-7D) * yScale;
/*     */     } else {
/*  59 */       n = 0.0D;
/*     */     } 
/*     */     
/*  62 */     return sample(i, j, k, g, h - n, l, h);
/*     */   }
/*     */   
/*     */   public double sampleDerivative(double x, double y, double z, double[] ds) {
/*  66 */     double d = x + this.originX;
/*  67 */     double e = y + this.originY;
/*  68 */     double f = z + this.originZ;
/*  69 */     int i = MathHelper.floor(d);
/*  70 */     int j = MathHelper.floor(e);
/*  71 */     int k = MathHelper.floor(f);
/*  72 */     double g = d - i;
/*  73 */     double h = e - j;
/*  74 */     double l = f - k;
/*  75 */     return sampleDerivative(i, j, k, g, h, l, ds);
/*     */   }
/*     */   
/*     */   private static double grad(int hash, double x, double y, double z) {
/*  79 */     return SimplexNoiseSampler.dot(SimplexNoiseSampler.GRADIENTS[hash & 0xF], x, y, z);
/*     */   }
/*     */   
/*     */   private int map(int input) {
/*  83 */     return this.permutation[input & 0xFF] & 0xFF;
/*     */   }
/*     */   
/*     */   private double sample(int sectionX, int sectionY, int sectionZ, double localX, double localY, double localZ, double fadeLocalY) {
/*  87 */     int i = map(sectionX);
/*  88 */     int j = map(sectionX + 1);
/*  89 */     int k = map(i + sectionY);
/*  90 */     int l = map(i + sectionY + 1);
/*  91 */     int m = map(j + sectionY);
/*  92 */     int n = map(j + sectionY + 1);
/*  93 */     double d = grad(map(k + sectionZ), localX, localY, localZ);
/*  94 */     double e = grad(map(m + sectionZ), localX - 1.0D, localY, localZ);
/*  95 */     double f = grad(map(l + sectionZ), localX, localY - 1.0D, localZ);
/*  96 */     double g = grad(map(n + sectionZ), localX - 1.0D, localY - 1.0D, localZ);
/*  97 */     double h = grad(map(k + sectionZ + 1), localX, localY, localZ - 1.0D);
/*  98 */     double o = grad(map(m + sectionZ + 1), localX - 1.0D, localY, localZ - 1.0D);
/*  99 */     double p = grad(map(l + sectionZ + 1), localX, localY - 1.0D, localZ - 1.0D);
/* 100 */     double q = grad(map(n + sectionZ + 1), localX - 1.0D, localY - 1.0D, localZ - 1.0D);
/* 101 */     double r = MathHelper.perlinFade(localX);
/* 102 */     double s = MathHelper.perlinFade(fadeLocalY);
/* 103 */     double t = MathHelper.perlinFade(localZ);
/* 104 */     return MathHelper.lerp3(r, s, t, d, e, f, g, h, o, p, q);
/*     */   }
/*     */   
/*     */   private double sampleDerivative(int sectionX, int sectionY, int sectionZ, double localX, double localY, double localZ, double[] ds) {
/* 108 */     int i = map(sectionX);
/* 109 */     int j = map(sectionX + 1);
/* 110 */     int k = map(i + sectionY);
/* 111 */     int l = map(i + sectionY + 1);
/* 112 */     int m = map(j + sectionY);
/* 113 */     int n = map(j + sectionY + 1);
/* 114 */     int o = map(k + sectionZ);
/* 115 */     int p = map(m + sectionZ);
/* 116 */     int q = map(l + sectionZ);
/* 117 */     int r = map(n + sectionZ);
/* 118 */     int s = map(k + sectionZ + 1);
/* 119 */     int t = map(m + sectionZ + 1);
/* 120 */     int u = map(l + sectionZ + 1);
/* 121 */     int v = map(n + sectionZ + 1);
/* 122 */     int[] is = SimplexNoiseSampler.GRADIENTS[o & 0xF];
/* 123 */     int[] js = SimplexNoiseSampler.GRADIENTS[p & 0xF];
/* 124 */     int[] ks = SimplexNoiseSampler.GRADIENTS[q & 0xF];
/* 125 */     int[] ls = SimplexNoiseSampler.GRADIENTS[r & 0xF];
/* 126 */     int[] ms = SimplexNoiseSampler.GRADIENTS[s & 0xF];
/* 127 */     int[] ns = SimplexNoiseSampler.GRADIENTS[t & 0xF];
/* 128 */     int[] os = SimplexNoiseSampler.GRADIENTS[u & 0xF];
/* 129 */     int[] ps = SimplexNoiseSampler.GRADIENTS[v & 0xF];
/* 130 */     double d = SimplexNoiseSampler.dot(is, localX, localY, localZ);
/* 131 */     double e = SimplexNoiseSampler.dot(js, localX - 1.0D, localY, localZ);
/* 132 */     double f = SimplexNoiseSampler.dot(ks, localX, localY - 1.0D, localZ);
/* 133 */     double g = SimplexNoiseSampler.dot(ls, localX - 1.0D, localY - 1.0D, localZ);
/* 134 */     double h = SimplexNoiseSampler.dot(ms, localX, localY, localZ - 1.0D);
/* 135 */     double w = SimplexNoiseSampler.dot(ns, localX - 1.0D, localY, localZ - 1.0D);
/* 136 */     double x = SimplexNoiseSampler.dot(os, localX, localY - 1.0D, localZ - 1.0D);
/* 137 */     double y = SimplexNoiseSampler.dot(ps, localX - 1.0D, localY - 1.0D, localZ - 1.0D);
/* 138 */     double z = MathHelper.perlinFade(localX);
/* 139 */     double aa = MathHelper.perlinFade(localY);
/* 140 */     double ab = MathHelper.perlinFade(localZ);
/* 141 */     double ac = MathHelper.lerp3(z, aa, ab, is[0], js[0], ks[0], ls[0], ms[0], ns[0], os[0], ps[0]);
/* 142 */     double ad = MathHelper.lerp3(z, aa, ab, is[1], js[1], ks[1], ls[1], ms[1], ns[1], os[1], ps[1]);
/* 143 */     double ae = MathHelper.lerp3(z, aa, ab, is[2], js[2], ks[2], ls[2], ms[2], ns[2], os[2], ps[2]);
/* 144 */     double af = MathHelper.lerp2(aa, ab, e - d, g - f, w - h, y - x);
/* 145 */     double ag = MathHelper.lerp2(ab, z, f - d, x - h, g - e, y - w);
/* 146 */     double ah = MathHelper.lerp2(z, aa, h - d, w - e, x - f, y - g);
/* 147 */     double ai = MathHelper.perlinFadeDerivative(localX);
/* 148 */     double aj = MathHelper.perlinFadeDerivative(localY);
/* 149 */     double ak = MathHelper.perlinFadeDerivative(localZ);
/* 150 */     double al = ac + ai * af;
/* 151 */     double am = ad + aj * ag;
/* 152 */     double an = ae + ak * ah;
/* 153 */     ds[0] = ds[0] + al;
/* 154 */     ds[1] = ds[1] + am;
/* 155 */     ds[2] = ds[2] + an;
/* 156 */     return MathHelper.lerp3(z, aa, ab, d, e, f, g, h, w, x, y);
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public void addDebugInfo(StringBuilder info) {
/* 161 */     NoiseHelper.appendDebugInfo(info, this.originX, this.originY, this.originZ, this.permutation);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\noise\PerlinNoiseSampler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */