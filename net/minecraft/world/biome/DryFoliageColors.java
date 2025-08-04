/*    */ package net.minecraft.world.biome;
/*    */ 
/*    */ public class DryFoliageColors {
/*    */   public static final int DEFAULT = -10732494;
/*    */   private static int[] colorMap = new int[65536];
/*    */   
/*    */   public static void setColorMap(int[] pixels) {
/*  8 */     colorMap = pixels;
/*    */   }
/*    */   
/*    */   public static int getColor(double temperature, double downfall) {
/* 12 */     return BiomeColors.getColor(temperature, downfall, colorMap, -10732494);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\DryFoliageColors.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */