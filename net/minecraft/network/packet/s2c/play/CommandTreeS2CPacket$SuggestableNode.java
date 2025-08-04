package net.minecraft.network.packet.s2c.play;

import com.mojang.brigadier.builder.ArgumentBuilder;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.network.PacketByteBuf;

interface SuggestableNode {
  <S> ArgumentBuilder<S, ?> createArgumentBuilder(CommandRegistryAccess paramCommandRegistryAccess, CommandTreeS2CPacket.NodeFactory<S> paramNodeFactory);
  
  void write(PacketByteBuf paramPacketByteBuf);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\CommandTreeS2CPacket$SuggestableNode.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */