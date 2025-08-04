/*    */ package net.minecraft.world.biome;
/*    */ 
/*    */ public class FoliageColors {
/*    */   public static final int SPRUCE = -10380959;
/*    */   public static final int BIRCH = -8345771;
/*    */   public static final int DEFAULT = -12012264;
/*    */   public static final int MANGROVE = -7158200;
/*    */   private static int[] colorMap = new int[65536];
/*    */   
/*    */   public static void setColorMap(int[] pixels) {
/* 11 */     colorMap = pixels;
/*    */   }
/*    */   
/*    */   public static int getColor(double temperature, double downfall) {
/* 15 */     return BiomeColors.getColor(temperature, downfall, colorMap, -12012264);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\FoliageColors.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */