package net.minecraft.network.listener;

import net.minecraft.network.packet.c2s.common.ClientOptionsC2SPacket;
import net.minecraft.network.packet.c2s.common.CommonPongC2SPacket;
import net.minecraft.network.packet.c2s.common.CustomClickActionC2SPacket;
import net.minecraft.network.packet.c2s.common.CustomPayloadC2SPacket;
import net.minecraft.network.packet.c2s.common.KeepAliveC2SPacket;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket;

public interface ServerCommonPacketListener extends ServerCookieResponsePacketListener {
  void onKeepAlive(KeepAliveC2SPacket paramKeepAliveC2SPacket);
  
  void onPong(CommonPongC2SPacket paramCommonPongC2SPacket);
  
  void onCustomPayload(CustomPayloadC2SPacket paramCustomPayloadC2SPacket);
  
  void onResourcePackStatus(ResourcePackStatusC2SPacket paramResourcePackStatusC2SPacket);
  
  void onClientOptions(ClientOptionsC2SPacket paramClientOptionsC2SPacket);
  
  void onCustomClickAction(CustomClickActionC2SPacket paramCustomClickActionC2SPacket);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\listener\ServerCommonPacketListener.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */