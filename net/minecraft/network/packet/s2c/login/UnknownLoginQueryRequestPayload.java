package net.minecraft.network.packet.s2c.login;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.util.Identifier;

public final class UnknownLoginQueryRequestPayload extends Record implements LoginQueryRequestPayload {
  private final Identifier id;
  
  public UnknownLoginQueryRequestPayload(Identifier identifier) {
    this.id = identifier;
  }
  
  public void write(PacketByteBuf buf) {}
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/login/UnknownLoginQueryRequestPayload;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/network/packet/s2c/login/UnknownLoginQueryRequestPayload;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/login/UnknownLoginQueryRequestPayload;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/network/packet/s2c/login/UnknownLoginQueryRequestPayload;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/login/UnknownLoginQueryRequestPayload;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/network/packet/s2c/login/UnknownLoginQueryRequestPayload;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public Identifier id() {
    return this.id;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\login\UnknownLoginQueryRequestPayload.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */