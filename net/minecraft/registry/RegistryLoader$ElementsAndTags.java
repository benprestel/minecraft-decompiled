package net.minecraft.registry;

import java.util.List;
import net.minecraft.registry.tag.TagPacketSerializer;

public final class ElementsAndTags extends Record {
  final List<SerializableRegistries.SerializedRegistryEntry> elements;
  
  final TagPacketSerializer.Serialized tags;
  
  public ElementsAndTags(List<SerializableRegistries.SerializedRegistryEntry> list, TagPacketSerializer.Serialized serialized) {
    this.elements = list;
    this.tags = serialized;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/registry/RegistryLoader$ElementsAndTags;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/registry/RegistryLoader$ElementsAndTags;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/RegistryLoader$ElementsAndTags;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/registry/RegistryLoader$ElementsAndTags;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/registry/RegistryLoader$ElementsAndTags;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/registry/RegistryLoader$ElementsAndTags;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public List<SerializableRegistries.SerializedRegistryEntry> elements() {
    return this.elements;
  }
  
  public TagPacketSerializer.Serialized tags() {
    return this.tags;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\RegistryLoader$ElementsAndTags.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */