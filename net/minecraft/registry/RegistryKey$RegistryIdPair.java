package net.minecraft.registry;

import net.minecraft.util.Identifier;

final class RegistryIdPair extends Record {
  final Identifier registry;
  
  final Identifier id;
  
  RegistryIdPair(Identifier identifier, Identifier identifier2) {
    this.registry = identifier;
    this.id = identifier2;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/registry/RegistryKey$RegistryIdPair;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/registry/RegistryKey$RegistryIdPair;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/RegistryKey$RegistryIdPair;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/registry/RegistryKey$RegistryIdPair;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/registry/RegistryKey$RegistryIdPair;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/registry/RegistryKey$RegistryIdPair;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public Identifier registry() {
    return this.registry;
  }
  
  public Identifier id() {
    return this.id;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\RegistryKey$RegistryIdPair.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */