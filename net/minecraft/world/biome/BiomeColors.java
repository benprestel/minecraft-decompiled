/*   */ package net.minecraft.world.biome;
/*   */ 
/*   */ public interface BiomeColors {
/*   */   static int getColor(double temperature, double downfall, int[] colormap, int fallback) {
/* 5 */     downfall *= temperature;
/* 6 */     int i = (int)((1.0D - temperature) * 255.0D);
/* 7 */     int j = (int)((1.0D - downfall) * 255.0D);
/* 8 */     int k = j << 8 | i;
/* 9 */     return (k >= colormap.length) ? fallback : colormap[k];
/*   */   }
/*   */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\BiomeColors.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */