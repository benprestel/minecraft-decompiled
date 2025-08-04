/*   */ package net.minecraft.resource.featuretoggle;
/*   */ 
/*   */ public class FeatureFlag {
/*   */   final FeatureUniverse universe;
/*   */   final long mask;
/*   */   
/*   */   FeatureFlag(FeatureUniverse universe, int id) {
/* 8 */     this.universe = universe;
/* 9 */     this.mask = 1L << id;
/*   */   }
/*   */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\featuretoggle\FeatureFlag.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */