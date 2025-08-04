/*   */ package net.minecraft.world.gen.feature;
/*   */ 
/*   */ import java.util.stream.Stream;
/*   */ 
/*   */ public interface FeatureConfig {
/*   */   public static final DefaultFeatureConfig DEFAULT = DefaultFeatureConfig.INSTANCE;
/*   */   
/*   */   default Stream<ConfiguredFeature<?, ?>> getDecoratedFeatures() {
/* 9 */     return Stream.empty();
/*   */   }
/*   */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\FeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */