package net.minecraft.resource;

import java.util.List;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.text.Text;

public final class Metadata extends Record {
  final Text description;
  
  private final ResourcePackCompatibility compatibility;
  
  private final FeatureSet requestedFeatures;
  
  private final List<String> overlays;
  
  public Metadata(Text text, ResourcePackCompatibility resourcePackCompatibility, FeatureSet featureSet, List<String> list) {
    this.description = text;
    this.compatibility = resourcePackCompatibility;
    this.requestedFeatures = featureSet;
    this.overlays = list;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/resource/ResourcePackProfile$Metadata;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/resource/ResourcePackProfile$Metadata;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/resource/ResourcePackProfile$Metadata;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/resource/ResourcePackProfile$Metadata;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/resource/ResourcePackProfile$Metadata;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/resource/ResourcePackProfile$Metadata;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public Text description() {
    return this.description;
  }
  
  public ResourcePackCompatibility compatibility() {
    return this.compatibility;
  }
  
  public FeatureSet requestedFeatures() {
    return this.requestedFeatures;
  }
  
  public List<String> overlays() {
    return this.overlays;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\ResourcePackProfile$Metadata.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */