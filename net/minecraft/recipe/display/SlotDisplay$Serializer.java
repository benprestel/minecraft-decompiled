package net.minecraft.recipe.display;

import com.mojang.serialization.MapCodec;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;

public final class Serializer<T extends SlotDisplay> extends Record {
  private final MapCodec<T> codec;
  
  private final PacketCodec<RegistryByteBuf, T> streamCodec;
  
  public Serializer(MapCodec<T> mapCodec, PacketCodec<RegistryByteBuf, T> packetCodec) {
    this.codec = mapCodec;
    this.streamCodec = packetCodec;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/display/SlotDisplay$Serializer;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/recipe/display/SlotDisplay$Serializer;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	7	0	this	Lnet/minecraft/recipe/display/SlotDisplay$Serializer<TT;>;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/display/SlotDisplay$Serializer;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/recipe/display/SlotDisplay$Serializer;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	7	0	this	Lnet/minecraft/recipe/display/SlotDisplay$Serializer<TT;>;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/display/SlotDisplay$Serializer;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/recipe/display/SlotDisplay$Serializer;
    //   0	8	1	object	Ljava/lang/Object;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	8	0	this	Lnet/minecraft/recipe/display/SlotDisplay$Serializer<TT;>;
  }
  
  public MapCodec<T> codec() {
    return this.codec;
  }
  
  public PacketCodec<RegistryByteBuf, T> streamCodec() {
    return this.streamCodec;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\display\SlotDisplay$Serializer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */