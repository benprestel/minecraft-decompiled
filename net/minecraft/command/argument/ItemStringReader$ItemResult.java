package net.minecraft.command.argument;

import net.minecraft.component.ComponentChanges;
import net.minecraft.item.Item;
import net.minecraft.registry.entry.RegistryEntry;

public final class ItemResult extends Record {
  private final RegistryEntry<Item> item;
  
  private final ComponentChanges components;
  
  public ItemResult(RegistryEntry<Item> registryEntry, ComponentChanges componentChanges) {
    this.item = registryEntry;
    this.components = componentChanges;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/command/argument/ItemStringReader$ItemResult;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/command/argument/ItemStringReader$ItemResult;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/command/argument/ItemStringReader$ItemResult;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/command/argument/ItemStringReader$ItemResult;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/command/argument/ItemStringReader$ItemResult;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/command/argument/ItemStringReader$ItemResult;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public RegistryEntry<Item> item() {
    return this.item;
  }
  
  public ComponentChanges components() {
    return this.components;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\ItemStringReader$ItemResult.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */