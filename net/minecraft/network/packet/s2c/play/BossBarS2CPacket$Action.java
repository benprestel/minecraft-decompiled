package net.minecraft.network.packet.s2c.play;

import java.util.UUID;
import net.minecraft.network.RegistryByteBuf;

interface Action {
  BossBarS2CPacket.Type getType();
  
  void accept(UUID paramUUID, BossBarS2CPacket.Consumer paramConsumer);
  
  void toPacket(RegistryByteBuf paramRegistryByteBuf);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\BossBarS2CPacket$Action.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */