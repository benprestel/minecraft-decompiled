package net.minecraft.registry;

public final class FullPatchesRegistriesPair extends Record {
  private final RegistryWrapper.WrapperLookup full;
  
  private final RegistryWrapper.WrapperLookup patches;
  
  public FullPatchesRegistriesPair(RegistryWrapper.WrapperLookup wrapperLookup, RegistryWrapper.WrapperLookup wrapperLookup2) {
    this.full = wrapperLookup;
    this.patches = wrapperLookup2;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/registry/RegistryBuilder$FullPatchesRegistriesPair;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$FullPatchesRegistriesPair;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/RegistryBuilder$FullPatchesRegistriesPair;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$FullPatchesRegistriesPair;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/registry/RegistryBuilder$FullPatchesRegistriesPair;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/registry/RegistryBuilder$FullPatchesRegistriesPair;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public RegistryWrapper.WrapperLookup full() {
    return this.full;
  }
  
  public RegistryWrapper.WrapperLookup patches() {
    return this.patches;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\RegistryBuilder$FullPatchesRegistriesPair.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */