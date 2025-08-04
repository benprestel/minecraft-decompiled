/*    */ package net.minecraft.world.biome;
/*    */ 
/*    */ public class GrassColors {
/*    */   private static int[] colorMap = new int[65536];
/*    */   
/*    */   public static void setColorMap(int[] map) {
/*  7 */     colorMap = map;
/*    */   }
/*    */   
/*    */   public static int getColor(double temperature, double downfall) {
/* 11 */     return BiomeColors.getColor(temperature, downfall, colorMap, -65281);
/*    */   }
/*    */   
/*    */   public static int getDefaultColor() {
/* 15 */     return getColor(0.5D, 1.0D);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\GrassColors.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */