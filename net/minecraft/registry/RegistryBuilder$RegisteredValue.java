package net.minecraft.registry;

import com.mojang.serialization.Lifecycle;

final class RegisteredValue<T> extends Record {
  final T value;
  
  private final Lifecycle lifecycle;
  
  RegisteredValue(T object, Lifecycle lifecycle) {
    this.value = object;
    this.lifecycle = lifecycle;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/registry/RegistryBuilder$RegisteredValue;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$RegisteredValue;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$RegisteredValue<TT;>;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/RegistryBuilder$RegisteredValue;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$RegisteredValue;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$RegisteredValue<TT;>;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/registry/RegistryBuilder$RegisteredValue;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/registry/RegistryBuilder$RegisteredValue;
    //   0	8	1	object	Ljava/lang/Object;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	8	0	this	Lnet/minecraft/registry/RegistryBuilder$RegisteredValue<TT;>;
  }
  
  public T value() {
    return this.value;
  }
  
  public Lifecycle lifecycle() {
    return this.lifecycle;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\RegistryBuilder$RegisteredValue.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */