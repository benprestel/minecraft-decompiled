/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.BiFunction;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ 
/*    */ public class RandomFeatureConfig implements FeatureConfig {
/*    */   static {
/* 11 */     CODEC = RecordCodecBuilder.create(instance -> instance.apply2(RandomFeatureConfig::new, (App)RandomFeatureEntry.CODEC.listOf().fieldOf("features").forGetter(()), (App)PlacedFeature.REGISTRY_CODEC.fieldOf("default").forGetter(())));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final Codec<RandomFeatureConfig> CODEC;
/*    */   
/*    */   public final List<RandomFeatureEntry> features;
/*    */   public final RegistryEntry<PlacedFeature> defaultFeature;
/*    */   
/*    */   public RandomFeatureConfig(List<RandomFeatureEntry> features, RegistryEntry<PlacedFeature> defaultFeature) {
/* 21 */     this.features = features;
/* 22 */     this.defaultFeature = defaultFeature;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Stream<ConfiguredFeature<?, ?>> getDecoratedFeatures() {
/* 28 */     return Stream.concat(this.features.stream().flatMap(entry -> ((PlacedFeature)entry.feature.value()).getDecoratedFeatures()), ((PlacedFeature)this.defaultFeature.value()).getDecoratedFeatures());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\RandomFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */