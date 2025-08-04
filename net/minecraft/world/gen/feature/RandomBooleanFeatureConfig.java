/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ 
/*    */ public class RandomBooleanFeatureConfig implements FeatureConfig {
/*    */   static {
/* 10 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)PlacedFeature.REGISTRY_CODEC.fieldOf("feature_true").forGetter(()), (App)PlacedFeature.REGISTRY_CODEC.fieldOf("feature_false").forGetter(())).apply((Applicative)instance, RandomBooleanFeatureConfig::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final Codec<RandomBooleanFeatureConfig> CODEC;
/*    */   
/*    */   public final RegistryEntry<PlacedFeature> featureTrue;
/*    */   public final RegistryEntry<PlacedFeature> featureFalse;
/*    */   
/*    */   public RandomBooleanFeatureConfig(RegistryEntry<PlacedFeature> featureTrue, RegistryEntry<PlacedFeature> featureFalse) {
/* 20 */     this.featureTrue = featureTrue;
/* 21 */     this.featureFalse = featureFalse;
/*    */   }
/*    */ 
/*    */   
/*    */   public Stream<ConfiguredFeature<?, ?>> getDecoratedFeatures() {
/* 26 */     return Stream.concat(((PlacedFeature)this.featureTrue.value()).getDecoratedFeatures(), ((PlacedFeature)this.featureFalse.value()).getDecoratedFeatures());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\RandomBooleanFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */