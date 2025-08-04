package net.minecraft.registry.tag;

import java.util.List;
import java.util.Map;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;

public final class RegistryTags<T> extends Record {
  private final RegistryKey<? extends Registry<T>> key;
  
  final Map<TagKey<T>, List<RegistryEntry<T>>> tags;
  
  public RegistryTags(RegistryKey<? extends Registry<T>> registryKey, Map<TagKey<T>, List<RegistryEntry<T>>> map) {
    this.key = registryKey;
    this.tags = map;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/registry/tag/TagGroupLoader$RegistryTags;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/registry/tag/TagGroupLoader$RegistryTags;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	7	0	this	Lnet/minecraft/registry/tag/TagGroupLoader$RegistryTags<TT;>;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/tag/TagGroupLoader$RegistryTags;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/registry/tag/TagGroupLoader$RegistryTags;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	7	0	this	Lnet/minecraft/registry/tag/TagGroupLoader$RegistryTags<TT;>;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/registry/tag/TagGroupLoader$RegistryTags;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/registry/tag/TagGroupLoader$RegistryTags;
    //   0	8	1	object	Ljava/lang/Object;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	8	0	this	Lnet/minecraft/registry/tag/TagGroupLoader$RegistryTags<TT;>;
  }
  
  public RegistryKey<? extends Registry<T>> key() {
    return this.key;
  }
  
  public Map<TagKey<T>, List<RegistryEntry<T>>> tags() {
    return this.tags;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\tag\TagGroupLoader$RegistryTags.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */