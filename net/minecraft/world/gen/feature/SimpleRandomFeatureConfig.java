/*    */ package net.minecraft.world.gen.feature;
/*    */ import java.util.function.Function;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ 
/*    */ public class SimpleRandomFeatureConfig implements FeatureConfig {
/*    */   public static final Codec<SimpleRandomFeatureConfig> CODEC;
/*    */   
/*    */   static {
/* 11 */     CODEC = Codecs.nonEmptyEntryList(PlacedFeature.LIST_CODEC).fieldOf("features").xmap(SimpleRandomFeatureConfig::new, config -> config.features).codec();
/*    */   }
/*    */   public final RegistryEntryList<PlacedFeature> features;
/*    */   
/*    */   public SimpleRandomFeatureConfig(RegistryEntryList<PlacedFeature> features) {
/* 16 */     this.features = features;
/*    */   }
/*    */ 
/*    */   
/*    */   public Stream<ConfiguredFeature<?, ?>> getDecoratedFeatures() {
/* 21 */     return this.features.stream().flatMap(feature -> ((PlacedFeature)feature.value()).getDecoratedFeatures());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\SimpleRandomFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */