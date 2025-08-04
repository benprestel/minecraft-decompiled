/*   */ package net.minecraft.world.biome.source;
/*   */ 
/*   */ public class SeedMixer {
/*   */   private static final long field_29842 = 6364136223846793005L;
/*   */   private static final long field_29843 = 1442695040888963407L;
/*   */   
/*   */   public static long mixSeed(long seed, long salt) {
/* 8 */     seed *= seed * 6364136223846793005L + 1442695040888963407L;
/* 9 */     seed += salt; return seed;
/*   */   }
/*   */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\source\SeedMixer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */