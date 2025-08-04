package net.minecraft.network.packet;

import net.minecraft.network.codec.PacketCodec;

@FunctionalInterface
public interface PacketCodecModifier<B, V, C> {
  PacketCodec<? super B, V> apply(PacketCodec<? super B, V> paramPacketCodec, C paramC);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\PacketCodecModifier.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */