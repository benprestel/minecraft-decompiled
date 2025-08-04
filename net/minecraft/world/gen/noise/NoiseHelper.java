/*    */ package net.minecraft.world.gen.noise;
/*    */ 
/*    */ import java.util.Locale;
/*    */ 
/*    */ public class NoiseHelper {
/*    */   public static double method_35479(double d, double e) {
/*  7 */     return d + Math.sin(Math.PI * d) * e / Math.PI;
/*    */   }
/*    */   
/*    */   public static void appendDebugInfo(StringBuilder builder, double originX, double originY, double originZ, byte[] permutation) {
/* 11 */     builder.append(String.format(Locale.ROOT, "xo=%.3f, yo=%.3f, zo=%.3f, p0=%d, p255=%d", new Object[] { Float.valueOf((float)originX), Float.valueOf((float)originY), Float.valueOf((float)originZ), Byte.valueOf(permutation[0]), Byte.valueOf(permutation[255]) }));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static void appendDebugInfo(StringBuilder builder, double originX, double originY, double originZ, int[] permutation) {
/* 17 */     builder.append(String.format(Locale.ROOT, "xo=%.3f, yo=%.3f, zo=%.3f, p0=%d, p255=%d", new Object[] { Float.valueOf((float)originX), Float.valueOf((float)originY), Float.valueOf((float)originZ), Integer.valueOf(permutation[0]), Integer.valueOf(permutation[255]) }));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\noise\NoiseHelper.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */