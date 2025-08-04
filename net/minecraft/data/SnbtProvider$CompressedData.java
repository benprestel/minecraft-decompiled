package net.minecraft.data;

import com.google.common.hash.HashCode;

final class CompressedData extends Record {
  final String name;
  
  final byte[] bytes;
  
  final HashCode sha1;
  
  CompressedData(String name, byte[] bytes, HashCode hashCode) {
    this.name = name;
    this.bytes = bytes;
    this.sha1 = hashCode;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/data/SnbtProvider$CompressedData;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/data/SnbtProvider$CompressedData;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/data/SnbtProvider$CompressedData;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/data/SnbtProvider$CompressedData;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/data/SnbtProvider$CompressedData;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/data/SnbtProvider$CompressedData;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public String name() {
    return this.name;
  }
  
  public byte[] bytes() {
    return this.bytes;
  }
  
  public HashCode sha1() {
    return this.sha1;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\SnbtProvider$CompressedData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */