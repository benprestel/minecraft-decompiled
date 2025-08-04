package net.minecraft.world.gen.feature.util;

import it.unimi.dsi.fastutil.objects.Object2IntMap;
import org.apache.commons.lang3.mutable.MutableInt;

final class Features extends Record {
  private final Object2IntMap<FeatureDebugLogger.FeatureData> featureData;
  
  private final MutableInt chunksWithFeatures;
  
  Features(Object2IntMap<FeatureDebugLogger.FeatureData> object2IntMap, MutableInt mutableInt) {
    this.featureData = object2IntMap;
    this.chunksWithFeatures = mutableInt;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/feature/util/FeatureDebugLogger$Features;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/world/gen/feature/util/FeatureDebugLogger$Features;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/feature/util/FeatureDebugLogger$Features;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/world/gen/feature/util/FeatureDebugLogger$Features;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/feature/util/FeatureDebugLogger$Features;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/world/gen/feature/util/FeatureDebugLogger$Features;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public Object2IntMap<FeatureDebugLogger.FeatureData> featureData() {
    return this.featureData;
  }
  
  public MutableInt chunksWithFeatures() {
    return this.chunksWithFeatures;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\featur\\util\FeatureDebugLogger$Features.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */