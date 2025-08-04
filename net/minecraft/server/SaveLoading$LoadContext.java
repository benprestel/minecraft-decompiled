package net.minecraft.server;

import net.minecraft.registry.DynamicRegistryManager;

public final class LoadContext<D> extends Record {
  final D extraData;
  
  final DynamicRegistryManager.Immutable dimensionsRegistryManager;
  
  public LoadContext(D object, DynamicRegistryManager.Immutable immutable) {
    this.extraData = object;
    this.dimensionsRegistryManager = immutable;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/server/SaveLoading$LoadContext;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/server/SaveLoading$LoadContext;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	7	0	this	Lnet/minecraft/server/SaveLoading$LoadContext<TD;>;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/SaveLoading$LoadContext;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/server/SaveLoading$LoadContext;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	7	0	this	Lnet/minecraft/server/SaveLoading$LoadContext<TD;>;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/server/SaveLoading$LoadContext;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/server/SaveLoading$LoadContext;
    //   0	8	1	object	Ljava/lang/Object;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	8	0	this	Lnet/minecraft/server/SaveLoading$LoadContext<TD;>;
  }
  
  public D extraData() {
    return this.extraData;
  }
  
  public DynamicRegistryManager.Immutable dimensionsRegistryManager() {
    return this.dimensionsRegistryManager;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\SaveLoading$LoadContext.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */