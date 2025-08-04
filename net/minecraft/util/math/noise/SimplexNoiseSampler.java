/*     */ package net.minecraft.util.math.noise;
/*     */ 
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.Random;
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
/*     */ public class SimplexNoiseSampler
/*     */ {
/*     */   protected static final int[][] GRADIENTS = new int[][] { 
/*     */       { 1, 1, 0 }, { -1, 1, 0 }, { 1, -1, 0 }, { -1, -1, 0 }, { 1, 0, 1 }, { -1, 0, 1 }, { 1, 0, -1 }, { -1, 0, -1 }, { 0, 1, 1 }, { 0, -1, 1 }, 
/*     */       { 0, 1, -1 }, { 0, -1, -1 }, { 1, 1, 0 }, { 0, -1, 1 }, { -1, 1, 0 }, { 0, -1, -1 } };
/*     */   private static final double SQRT_3 = Math.sqrt(3.0D);
/*     */   private static final double SKEW_FACTOR_2D = 0.5D * (SQRT_3 - 1.0D);
/*     */   private static final double UNSKEW_FACTOR_2D = (3.0D - SQRT_3) / 6.0D;
/*     */   private final int[] permutation;
/*     */   public final double originX;
/*     */   public final double originY;
/*     */   public final double originZ;
/*     */   
/*     */   public SimplexNoiseSampler(Random random) {
/*  34 */     this.permutation = new int[512]; this.originX = random.nextDouble() * 256.0D;
/*  35 */     this.originY = random.nextDouble() * 256.0D;
/*  36 */     this.originZ = random.nextDouble() * 256.0D;
/*     */     
/*     */     int i;
/*     */     
/*  40 */     for (i = 0; i < 256; ) { this.permutation[i] = i; i++; }
/*     */ 
/*     */     
/*  43 */     for (i = 0; i < 256; i++) {
/*  44 */       int j = random.nextInt(256 - i);
/*  45 */       int k = this.permutation[i];
/*  46 */       this.permutation[i] = this.permutation[j + i];
/*  47 */       this.permutation[j + i] = k;
/*     */     } 
/*     */   }
/*     */   
/*     */   private int map(int input) {
/*  52 */     return this.permutation[input & 0xFF];
/*     */   }
/*     */   
/*     */   protected static double dot(int[] gradient, double x, double y, double z) {
/*  56 */     return gradient[0] * x + gradient[1] * y + gradient[2] * z;
/*     */   }
/*     */   
/*     */   private double grad(int hash, double x, double y, double z, double distance) {
/*  60 */     double e, d = distance - x * x - y * y - z * z;
/*     */     
/*  62 */     if (d < 0.0D) {
/*  63 */       e = 0.0D;
/*     */     } else {
/*  65 */       d *= d;
/*  66 */       e = d * d * dot(GRADIENTS[hash], x, y, z);
/*     */     } 
/*     */     
/*  69 */     return e;
/*     */   }
/*     */   public double sample(double x, double y) {
/*     */     int l, m;
/*  73 */     double d = (x + y) * SKEW_FACTOR_2D;
/*  74 */     int i = MathHelper.floor(x + d);
/*  75 */     int j = MathHelper.floor(y + d);
/*  76 */     double e = (i + j) * UNSKEW_FACTOR_2D;
/*  77 */     double f = i - e;
/*  78 */     double g = j - e;
/*  79 */     double h = x - f;
/*  80 */     double k = y - g;
/*     */ 
/*     */     
/*  83 */     if (h > k) {
/*  84 */       l = 1;
/*  85 */       m = 0;
/*     */     } else {
/*  87 */       l = 0;
/*  88 */       m = 1;
/*     */     } 
/*     */     
/*  91 */     double n = h - l + UNSKEW_FACTOR_2D;
/*  92 */     double o = k - m + UNSKEW_FACTOR_2D;
/*  93 */     double p = h - 1.0D + 2.0D * UNSKEW_FACTOR_2D;
/*  94 */     double q = k - 1.0D + 2.0D * UNSKEW_FACTOR_2D;
/*  95 */     int r = i & 0xFF;
/*  96 */     int s = j & 0xFF;
/*  97 */     int t = map(r + map(s)) % 12;
/*  98 */     int u = map(r + l + map(s + m)) % 12;
/*  99 */     int v = map(r + 1 + map(s + 1)) % 12;
/* 100 */     double w = grad(t, h, k, 0.0D, 0.5D);
/* 101 */     double z = grad(u, n, o, 0.0D, 0.5D);
/* 102 */     double aa = grad(v, p, q, 0.0D, 0.5D);
/* 103 */     return 70.0D * (w + z + aa);
/*     */   }
/*     */   public double sample(double x, double y, double z) {
/*     */     int q, r, s, t, u, v;
/* 107 */     double d = 0.3333333333333333D;
/* 108 */     double e = (x + y + z) * 0.3333333333333333D;
/* 109 */     int i = MathHelper.floor(x + e);
/* 110 */     int j = MathHelper.floor(y + e);
/* 111 */     int k = MathHelper.floor(z + e);
/* 112 */     double f = 0.16666666666666666D;
/* 113 */     double g = (i + j + k) * 0.16666666666666666D;
/* 114 */     double h = i - g;
/* 115 */     double l = j - g;
/* 116 */     double m = k - g;
/* 117 */     double n = x - h;
/* 118 */     double o = y - l;
/* 119 */     double p = z - m;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 126 */     if (n >= o) {
/* 127 */       if (o >= p) {
/* 128 */         q = 1;
/* 129 */         r = 0;
/* 130 */         s = 0;
/* 131 */         t = 1;
/* 132 */         u = 1;
/* 133 */         v = 0;
/* 134 */       } else if (n >= p) {
/* 135 */         q = 1;
/* 136 */         r = 0;
/* 137 */         s = 0;
/* 138 */         t = 1;
/* 139 */         u = 0;
/* 140 */         v = 1;
/*     */       } else {
/* 142 */         q = 0;
/* 143 */         r = 0;
/* 144 */         s = 1;
/* 145 */         t = 1;
/* 146 */         u = 0;
/* 147 */         v = 1;
/*     */       } 
/* 149 */     } else if (o < p) {
/* 150 */       q = 0;
/* 151 */       r = 0;
/* 152 */       s = 1;
/* 153 */       t = 0;
/* 154 */       u = 1;
/* 155 */       v = 1;
/* 156 */     } else if (n < p) {
/* 157 */       q = 0;
/* 158 */       r = 1;
/* 159 */       s = 0;
/* 160 */       t = 0;
/* 161 */       u = 1;
/* 162 */       v = 1;
/*     */     } else {
/* 164 */       q = 0;
/* 165 */       r = 1;
/* 166 */       s = 0;
/* 167 */       t = 1;
/* 168 */       u = 1;
/* 169 */       v = 0;
/*     */     } 
/*     */     
/* 172 */     double w = n - q + 0.16666666666666666D;
/* 173 */     double aa = o - r + 0.16666666666666666D;
/* 174 */     double ab = p - s + 0.16666666666666666D;
/* 175 */     double ac = n - t + 0.3333333333333333D;
/* 176 */     double ad = o - u + 0.3333333333333333D;
/* 177 */     double ae = p - v + 0.3333333333333333D;
/* 178 */     double af = n - 1.0D + 0.5D;
/* 179 */     double ag = o - 1.0D + 0.5D;
/* 180 */     double ah = p - 1.0D + 0.5D;
/* 181 */     int ai = i & 0xFF;
/* 182 */     int aj = j & 0xFF;
/* 183 */     int ak = k & 0xFF;
/* 184 */     int al = map(ai + map(aj + map(ak))) % 12;
/* 185 */     int am = map(ai + q + map(aj + r + map(ak + s))) % 12;
/* 186 */     int an = map(ai + t + map(aj + u + map(ak + v))) % 12;
/* 187 */     int ao = map(ai + 1 + map(aj + 1 + map(ak + 1))) % 12;
/* 188 */     double ap = grad(al, n, o, p, 0.6D);
/* 189 */     double aq = grad(am, w, aa, ab, 0.6D);
/* 190 */     double ar = grad(an, ac, ad, ae, 0.6D);
/* 191 */     double as = grad(ao, af, ag, ah, 0.6D);
/* 192 */     return 32.0D * (ap + aq + ar + as);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\noise\SimplexNoiseSampler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */