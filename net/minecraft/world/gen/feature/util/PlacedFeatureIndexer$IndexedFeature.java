package net.minecraft.world.gen.feature.util;

import net.minecraft.world.gen.feature.PlacedFeature;

final class IndexedFeature extends Record {
  private final int featureIndex;
  
  private final int step;
  
  private final PlacedFeature feature;
  
  IndexedFeature(int i, int j, PlacedFeature placedFeature) {
    this.featureIndex = i;
    this.step = j;
    this.feature = placedFeature;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/feature/util/PlacedFeatureIndexer$IndexedFeature;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/world/gen/feature/util/PlacedFeatureIndexer$IndexedFeature;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/feature/util/PlacedFeatureIndexer$IndexedFeature;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/world/gen/feature/util/PlacedFeatureIndexer$IndexedFeature;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/feature/util/PlacedFeatureIndexer$IndexedFeature;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/world/gen/feature/util/PlacedFeatureIndexer$IndexedFeature;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public int featureIndex() {
    return this.featureIndex;
  }
  
  public int step() {
    return this.step;
  }
  
  public PlacedFeature feature() {
    return this.feature;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\featur\\util\PlacedFeatureIndexer$IndexedFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */