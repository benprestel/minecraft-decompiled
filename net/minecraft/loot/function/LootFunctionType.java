package net.minecraft.loot.function;

import com.mojang.serialization.MapCodec;

public final class LootFunctionType<T extends LootFunction> extends Record {
  private final MapCodec<T> codec;
  
  public LootFunctionType(MapCodec<T> mapCodec) {
    this.codec = mapCodec;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/loot/function/LootFunctionType;)Ljava/lang/String;
    //   6: areturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #0	-> 0
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/loot/function/LootFunctionType;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	7	0	this	Lnet/minecraft/loot/function/LootFunctionType<TT;>;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/function/LootFunctionType;)I
    //   6: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #0	-> 0
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/loot/function/LootFunctionType;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	7	0	this	Lnet/minecraft/loot/function/LootFunctionType<TT;>;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/loot/function/LootFunctionType;Ljava/lang/Object;)Z
    //   7: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #0	-> 0
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/loot/function/LootFunctionType;
    //   0	8	1	object	Ljava/lang/Object;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	8	0	this	Lnet/minecraft/loot/function/LootFunctionType<TT;>;
  }
  
  public MapCodec<T> codec() {
    return this.codec;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\LootFunctionType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */