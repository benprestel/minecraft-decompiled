package net.minecraft.network.packet.c2s.login;

import net.minecraft.network.PacketByteBuf;

public final class UnknownLoginQueryResponsePayload extends Record implements LoginQueryResponsePayload {
  public static final UnknownLoginQueryResponsePayload INSTANCE = new UnknownLoginQueryResponsePayload();
  
  public void write(PacketByteBuf buf) {}
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/c2s/login/UnknownLoginQueryResponsePayload;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/network/packet/c2s/login/UnknownLoginQueryResponsePayload;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/c2s/login/UnknownLoginQueryResponsePayload;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/network/packet/c2s/login/UnknownLoginQueryResponsePayload;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/c2s/login/UnknownLoginQueryResponsePayload;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/network/packet/c2s/login/UnknownLoginQueryResponsePayload;
    //   0	8	1	object	Ljava/lang/Object;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\login\UnknownLoginQueryResponsePayload.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */