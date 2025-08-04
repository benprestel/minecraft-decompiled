/*    */ package net.minecraft.util;
/*    */ 
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CubicSampler
/*    */ {
/*    */   private static final int FIRST_SEGMENT_OFFSET = 2;
/*    */   private static final int NUM_SEGMENTS = 6;
/*    */   private static final double[] DENSITY_CURVE = new double[] { 0.0D, 1.0D, 4.0D, 6.0D, 4.0D, 1.0D, 0.0D };
/*    */   
/*    */   public static Vec3d sampleColor(Vec3d pos, RgbFetcher rgbFetcher) {
/* 15 */     int i = MathHelper.floor(pos.getX());
/* 16 */     int j = MathHelper.floor(pos.getY());
/* 17 */     int k = MathHelper.floor(pos.getZ());
/* 18 */     double d = pos.getX() - i;
/* 19 */     double e = pos.getY() - j;
/* 20 */     double f = pos.getZ() - k;
/* 21 */     double g = 0.0D;
/* 22 */     vec3d = Vec3d.ZERO;
/*    */     
/* 24 */     for (int l = 0; l < 6; l++) {
/* 25 */       double h = MathHelper.lerp(d, DENSITY_CURVE[l + 1], DENSITY_CURVE[l]);
/* 26 */       int m = i - 2 + l;
/*    */       
/* 28 */       for (int n = 0; n < 6; n++) {
/* 29 */         double o = MathHelper.lerp(e, DENSITY_CURVE[n + 1], DENSITY_CURVE[n]);
/* 30 */         int p = j - 2 + n;
/*    */         
/* 32 */         for (int q = 0; q < 6; q++) {
/* 33 */           double r = MathHelper.lerp(f, DENSITY_CURVE[q + 1], DENSITY_CURVE[q]);
/* 34 */           int s = k - 2 + q;
/* 35 */           double t = h * o * r;
/* 36 */           g += t;
/* 37 */           vec3d = vec3d.add(rgbFetcher.fetch(m, p, s).multiply(t));
/*    */         } 
/*    */       } 
/*    */     } 
/*    */     
/* 42 */     return vec3d.multiply(1.0D / g);
/*    */   }
/*    */   
/*    */   @FunctionalInterface
/*    */   public static interface RgbFetcher {
/*    */     Vec3d fetch(int param1Int1, int param1Int2, int param1Int3);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\CubicSampler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */