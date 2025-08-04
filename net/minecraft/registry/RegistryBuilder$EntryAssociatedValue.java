package net.minecraft.registry;

import java.util.Optional;
import net.minecraft.registry.entry.RegistryEntry;

final class EntryAssociatedValue<T> extends Record {
  private final RegistryBuilder.RegisteredValue<T> value;
  
  private final Optional<RegistryEntry.Reference<T>> entry;
  
  EntryAssociatedValue(RegistryBuilder.RegisteredValue<T> registeredValue, Optional<RegistryEntry.Reference<T>> optional) {
    this.value = registeredValue;
    this.entry = optional;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/registry/RegistryBuilder$EntryAssociatedValue;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$EntryAssociatedValue;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$EntryAssociatedValue<TT;>;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/RegistryBuilder$EntryAssociatedValue;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$EntryAssociatedValue;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$EntryAssociatedValue<TT;>;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/registry/RegistryBuilder$EntryAssociatedValue;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/registry/RegistryBuilder$EntryAssociatedValue;
    //   0	8	1	object	Ljava/lang/Object;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	8	0	this	Lnet/minecraft/registry/RegistryBuilder$EntryAssociatedValue<TT;>;
  }
  
  public RegistryBuilder.RegisteredValue<T> value() {
    return this.value;
  }
  
  public Optional<RegistryEntry.Reference<T>> entry() {
    return this.entry;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\RegistryBuilder$EntryAssociatedValue.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */