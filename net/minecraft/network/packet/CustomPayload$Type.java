package net.minecraft.network.packet;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;

public final class Type<B extends PacketByteBuf, T extends CustomPayload> extends Record {
  private final CustomPayload.Id<T> id;
  
  private final PacketCodec<B, T> codec;
  
  public Type(CustomPayload.Id<T> id, PacketCodec<B, T> packetCodec) {
    this.id = id;
    this.codec = packetCodec;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/CustomPayload$Type;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/network/packet/CustomPayload$Type;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	7	0	this	Lnet/minecraft/network/packet/CustomPayload$Type<TB;TT;>;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/CustomPayload$Type;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/network/packet/CustomPayload$Type;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	7	0	this	Lnet/minecraft/network/packet/CustomPayload$Type<TB;TT;>;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/CustomPayload$Type;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/network/packet/CustomPayload$Type;
    //   0	8	1	object	Ljava/lang/Object;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	8	0	this	Lnet/minecraft/network/packet/CustomPayload$Type<TB;TT;>;
  }
  
  public CustomPayload.Id<T> id() {
    return this.id;
  }
  
  public PacketCodec<B, T> codec() {
    return this.codec;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\CustomPayload$Type.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */