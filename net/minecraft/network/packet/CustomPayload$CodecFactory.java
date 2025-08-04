package net.minecraft.network.packet;

import net.minecraft.network.codec.PacketCodec;
import net.minecraft.util.Identifier;

public interface CodecFactory<B extends net.minecraft.network.PacketByteBuf> {
  PacketCodec<B, ? extends CustomPayload> create(Identifier paramIdentifier);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\CustomPayload$CodecFactory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */