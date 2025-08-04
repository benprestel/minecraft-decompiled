package net.minecraft.data.loottable;

import java.util.function.Function;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.context.ContextType;

public final class LootTypeGenerator extends Record {
  private final Function<RegistryWrapper.WrapperLookup, LootTableGenerator> provider;
  
  final ContextType paramSet;
  
  public LootTypeGenerator(Function<RegistryWrapper.WrapperLookup, LootTableGenerator> function, ContextType contextType) {
    this.provider = function;
    this.paramSet = contextType;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/data/loottable/LootTableProvider$LootTypeGenerator;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/data/loottable/LootTableProvider$LootTypeGenerator;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/data/loottable/LootTableProvider$LootTypeGenerator;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/data/loottable/LootTableProvider$LootTypeGenerator;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/data/loottable/LootTableProvider$LootTypeGenerator;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/data/loottable/LootTableProvider$LootTypeGenerator;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public Function<RegistryWrapper.WrapperLookup, LootTableGenerator> provider() {
    return this.provider;
  }
  
  public ContextType paramSet() {
    return this.paramSet;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\loottable\LootTableProvider$LootTypeGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */