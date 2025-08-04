package net.minecraft.loot.function;

import com.mojang.serialization.Codec;
import net.minecraft.util.Identifier;

final class Type extends Record {
  private final Identifier id;
  
  private final Codec<? extends ApplyBonusLootFunction.Formula> codec;
  
  Type(Identifier identifier, Codec<? extends ApplyBonusLootFunction.Formula> codec) {
    this.id = identifier;
    this.codec = codec;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/loot/function/ApplyBonusLootFunction$Type;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/loot/function/ApplyBonusLootFunction$Type;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/function/ApplyBonusLootFunction$Type;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/loot/function/ApplyBonusLootFunction$Type;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/loot/function/ApplyBonusLootFunction$Type;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/loot/function/ApplyBonusLootFunction$Type;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public Identifier id() {
    return this.id;
  }
  
  public Codec<? extends ApplyBonusLootFunction.Formula> codec() {
    return this.codec;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\ApplyBonusLootFunction$Type.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */