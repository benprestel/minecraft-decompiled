package net.minecraft.world.gen.feature.util;

import java.util.Optional;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.PlacedFeature;

final class FeatureData extends Record {
  private final ConfiguredFeature<?, ?> feature;
  
  private final Optional<PlacedFeature> topFeature;
  
  FeatureData(ConfiguredFeature<?, ?> configuredFeature, Optional<PlacedFeature> optional) {
    this.feature = configuredFeature;
    this.topFeature = optional;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/feature/util/FeatureDebugLogger$FeatureData;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/world/gen/feature/util/FeatureDebugLogger$FeatureData;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/feature/util/FeatureDebugLogger$FeatureData;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/world/gen/feature/util/FeatureDebugLogger$FeatureData;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/feature/util/FeatureDebugLogger$FeatureData;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/world/gen/feature/util/FeatureDebugLogger$FeatureData;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public ConfiguredFeature<?, ?> feature() {
    return this.feature;
  }
  
  public Optional<PlacedFeature> topFeature() {
    return this.topFeature;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\featur\\util\FeatureDebugLogger$FeatureData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */