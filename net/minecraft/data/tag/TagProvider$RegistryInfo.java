package net.minecraft.data.tag;

import net.minecraft.registry.RegistryWrapper;

final class RegistryInfo<T> extends Record {
  final RegistryWrapper.WrapperLookup contents;
  
  final TagProvider.TagLookup<T> parent;
  
  RegistryInfo(RegistryWrapper.WrapperLookup wrapperLookup, TagProvider.TagLookup<T> tagLookup) {
    this.contents = wrapperLookup;
    this.parent = tagLookup;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/data/tag/TagProvider$RegistryInfo;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/data/tag/TagProvider$RegistryInfo;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	7	0	this	Lnet/minecraft/data/tag/TagProvider$RegistryInfo<TT;>;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/data/tag/TagProvider$RegistryInfo;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/data/tag/TagProvider$RegistryInfo;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	7	0	this	Lnet/minecraft/data/tag/TagProvider$RegistryInfo<TT;>;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/data/tag/TagProvider$RegistryInfo;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/data/tag/TagProvider$RegistryInfo;
    //   0	8	1	object	Ljava/lang/Object;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	8	0	this	Lnet/minecraft/data/tag/TagProvider$RegistryInfo<TT;>;
  }
  
  public RegistryWrapper.WrapperLookup contents() {
    return this.contents;
  }
  
  public TagProvider.TagLookup<T> parent() {
    return this.parent;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\tag\TagProvider$RegistryInfo.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */