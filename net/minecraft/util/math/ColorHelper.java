/*     */ package net.minecraft.util.math;
/*     */ 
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
/*     */ public class ColorHelper
/*     */ {
/*     */   public static int getAlpha(int argb) {
/*  16 */     return argb >>> 24;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getRed(int argb) {
/*  25 */     return argb >> 16 & 0xFF;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getGreen(int argb) {
/*  34 */     return argb >> 8 & 0xFF;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getBlue(int argb) {
/*  43 */     return argb & 0xFF;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getArgb(int alpha, int red, int green, int blue) {
/*  50 */     return alpha << 24 | red << 16 | green << 8 | blue;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getArgb(int red, int green, int blue) {
/*  57 */     return getArgb(255, red, green, blue);
/*     */   }
/*     */   
/*     */   public static int getArgb(Vec3d rgb) {
/*  61 */     return getArgb(channelFromFloat((float)rgb.getX()), channelFromFloat((float)rgb.getY()), channelFromFloat((float)rgb.getZ()));
/*     */   }
/*     */   
/*     */   public static int mix(int first, int second) {
/*  65 */     if (first == -1) {
/*  66 */       return second;
/*     */     }
/*  68 */     if (second == -1)
/*  69 */       return first; 
/*  70 */     return getArgb(
/*  71 */         getAlpha(first) * getAlpha(second) / 255, 
/*  72 */         getRed(first) * getRed(second) / 255, 
/*  73 */         getGreen(first) * getGreen(second) / 255, 
/*  74 */         getBlue(first) * getBlue(second) / 255);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int scaleRgb(int argb, float scale) {
/*  80 */     return scaleRgb(argb, scale, scale, scale);
/*     */   }
/*     */   
/*     */   public static int scaleRgb(int argb, float redScale, float greenScale, float blueScale) {
/*  84 */     return getArgb(
/*  85 */         getAlpha(argb), 
/*  86 */         Math.clamp((int)(getRed(argb) * redScale), 0, 255), 
/*  87 */         Math.clamp((int)(getGreen(argb) * greenScale), 0, 255), 
/*  88 */         Math.clamp((int)(getBlue(argb) * blueScale), 0, 255));
/*     */   }
/*     */ 
/*     */   
/*     */   public static int scaleRgb(int argb, int scale) {
/*  93 */     return getArgb(
/*  94 */         getAlpha(argb), 
/*  95 */         Math.clamp(getRed(argb) * scale / 255L, 0, 255), 
/*  96 */         Math.clamp(getGreen(argb) * scale / 255L, 0, 255), 
/*  97 */         Math.clamp(getBlue(argb) * scale / 255L, 0, 255));
/*     */   }
/*     */ 
/*     */   
/*     */   public static int grayscale(int argb) {
/* 102 */     int i = (int)(getRed(argb) * 0.3F + getGreen(argb) * 0.59F + getBlue(argb) * 0.11F);
/* 103 */     return getArgb(i, i, i);
/*     */   }
/*     */   
/*     */   public static int lerp(float delta, int start, int end) {
/* 107 */     int i = MathHelper.lerp(delta, getAlpha(start), getAlpha(end));
/* 108 */     int j = MathHelper.lerp(delta, getRed(start), getRed(end));
/* 109 */     int k = MathHelper.lerp(delta, getGreen(start), getGreen(end));
/* 110 */     int l = MathHelper.lerp(delta, getBlue(start), getBlue(end));
/* 111 */     return getArgb(i, j, k, l);
/*     */   }
/*     */   
/*     */   public static int fullAlpha(int argb) {
/* 115 */     return argb | 0xFF000000;
/*     */   }
/*     */   
/*     */   public static int zeroAlpha(int argb) {
/* 119 */     return argb & 0xFFFFFF;
/*     */   }
/*     */   
/*     */   public static int withAlpha(int alpha, int rgb) {
/* 123 */     return alpha << 24 | rgb & 0xFFFFFF;
/*     */   }
/*     */   
/*     */   public static int withAlpha(float alpha, int color) {
/* 127 */     return channelFromFloat(alpha) << 24 | color & 0xFFFFFF;
/*     */   }
/*     */   
/*     */   public static int getWhite(float alpha) {
/* 131 */     return channelFromFloat(alpha) << 24 | 0xFFFFFF;
/*     */   }
/*     */   
/*     */   public static int fromFloats(float alpha, float red, float green, float blue) {
/* 135 */     return getArgb(channelFromFloat(alpha), channelFromFloat(red), channelFromFloat(green), channelFromFloat(blue));
/*     */   }
/*     */   
/*     */   public static Vector3f toVector(int rgb) {
/* 139 */     float f = getRed(rgb) / 255.0F;
/* 140 */     float g = getGreen(rgb) / 255.0F;
/* 141 */     float h = getBlue(rgb) / 255.0F;
/* 142 */     return new Vector3f(f, g, h);
/*     */   }
/*     */   
/*     */   public static int average(int first, int second) {
/* 146 */     return getArgb((
/* 147 */         getAlpha(first) + getAlpha(second)) / 2, (
/* 148 */         getRed(first) + getRed(second)) / 2, (
/* 149 */         getGreen(first) + getGreen(second)) / 2, (
/* 150 */         getBlue(first) + getBlue(second)) / 2);
/*     */   }
/*     */ 
/*     */   
/*     */   public static int channelFromFloat(float value) {
/* 155 */     return MathHelper.floor(value * 255.0F);
/*     */   }
/*     */   
/*     */   public static float getAlphaFloat(int argb) {
/* 159 */     return floatFromChannel(getAlpha(argb));
/*     */   }
/*     */   
/*     */   public static float getRedFloat(int argb) {
/* 163 */     return floatFromChannel(getRed(argb));
/*     */   }
/*     */   
/*     */   public static float getGreenFloat(int argb) {
/* 167 */     return floatFromChannel(getGreen(argb));
/*     */   }
/*     */   
/*     */   public static float getBlueFloat(int argb) {
/* 171 */     return floatFromChannel(getBlue(argb));
/*     */   }
/*     */   
/*     */   private static float floatFromChannel(int channel) {
/* 175 */     return channel / 255.0F;
/*     */   }
/*     */   
/*     */   public static int toAbgr(int argb) {
/* 179 */     return argb & 0xFF00FF00 | (argb & 0xFF0000) >> 16 | (argb & 0xFF) << 16;
/*     */   }
/*     */   
/*     */   public static int fromAbgr(int abgr) {
/* 183 */     return toAbgr(abgr);
/*     */   }
/*     */   public static int withBrightness(int argb, float brightness) {
/*     */     float g, h;
/* 187 */     int i = getRed(argb);
/* 188 */     int j = getGreen(argb);
/* 189 */     int k = getBlue(argb);
/* 190 */     int l = getAlpha(argb);
/* 191 */     int m = Math.max(Math.max(i, j), k);
/* 192 */     int n = Math.min(Math.min(i, j), k);
/* 193 */     float f = (m - n);
/*     */     
/* 195 */     if (m != 0) {
/* 196 */       g = f / m;
/*     */     } else {
/* 198 */       g = 0.0F;
/*     */     } 
/*     */ 
/*     */     
/* 202 */     if (g == 0.0F) {
/* 203 */       h = 0.0F;
/*     */     } else {
/* 205 */       float f1 = (m - i) / f;
/* 206 */       float f2 = (m - j) / f;
/* 207 */       float f3 = (m - k) / f;
/* 208 */       if (i == m) {
/* 209 */         h = f3 - f2;
/* 210 */       } else if (j == m) {
/* 211 */         h = 2.0F + f1 - f3;
/*     */       } else {
/* 213 */         h = 4.0F + f2 - f1;
/*     */       } 
/*     */       
/* 216 */       h /= 6.0F;
/* 217 */       if (h < 0.0F) {
/* 218 */         h++;
/*     */       }
/*     */     } 
/*     */     
/* 222 */     if (g == 0.0F) {
/* 223 */       i = j = k = Math.round(brightness * 255.0F);
/* 224 */       return getArgb(l, i, j, k);
/*     */     } 
/* 226 */     float o = (h - (float)Math.floor(h)) * 6.0F;
/* 227 */     float p = o - (float)Math.floor(o);
/* 228 */     float q = brightness * (1.0F - g);
/* 229 */     float r = brightness * (1.0F - g * p);
/* 230 */     float s = brightness * (1.0F - g * (1.0F - p));
/* 231 */     switch ((int)o) {
/*     */       case 0:
/* 233 */         i = Math.round(brightness * 255.0F);
/* 234 */         j = Math.round(s * 255.0F);
/* 235 */         k = Math.round(q * 255.0F);
/*     */         break;
/*     */       case 1:
/* 238 */         i = Math.round(r * 255.0F);
/* 239 */         j = Math.round(brightness * 255.0F);
/* 240 */         k = Math.round(q * 255.0F);
/*     */         break;
/*     */       case 2:
/* 243 */         i = Math.round(q * 255.0F);
/* 244 */         j = Math.round(brightness * 255.0F);
/* 245 */         k = Math.round(s * 255.0F);
/*     */         break;
/*     */       case 3:
/* 248 */         i = Math.round(q * 255.0F);
/* 249 */         j = Math.round(r * 255.0F);
/* 250 */         k = Math.round(brightness * 255.0F);
/*     */         break;
/*     */       case 4:
/* 253 */         i = Math.round(s * 255.0F);
/* 254 */         j = Math.round(q * 255.0F);
/* 255 */         k = Math.round(brightness * 255.0F);
/*     */         break;
/*     */       case 5:
/* 258 */         i = Math.round(brightness * 255.0F);
/* 259 */         j = Math.round(q * 255.0F);
/* 260 */         k = Math.round(r * 255.0F);
/*     */         break;
/*     */     } 
/* 263 */     return getArgb(l, i, j, k);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\ColorHelper.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */