package net.minecraft.network.listener;

import net.minecraft.network.packet.s2c.common.ClearDialogS2CPacket;
import net.minecraft.network.packet.s2c.common.CommonPingS2CPacket;
import net.minecraft.network.packet.s2c.common.CustomPayloadS2CPacket;
import net.minecraft.network.packet.s2c.common.CustomReportDetailsS2CPacket;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.network.packet.s2c.common.KeepAliveS2CPacket;
import net.minecraft.network.packet.s2c.common.ResourcePackRemoveS2CPacket;
import net.minecraft.network.packet.s2c.common.ResourcePackSendS2CPacket;
import net.minecraft.network.packet.s2c.common.ServerLinksS2CPacket;
import net.minecraft.network.packet.s2c.common.ServerTransferS2CPacket;
import net.minecraft.network.packet.s2c.common.ShowDialogS2CPacket;
import net.minecraft.network.packet.s2c.common.StoreCookieS2CPacket;
import net.minecraft.network.packet.s2c.common.SynchronizeTagsS2CPacket;

public interface ClientCommonPacketListener extends ClientCookieRequestPacketListener {
  void onKeepAlive(KeepAliveS2CPacket paramKeepAliveS2CPacket);
  
  void onPing(CommonPingS2CPacket paramCommonPingS2CPacket);
  
  void onCustomPayload(CustomPayloadS2CPacket paramCustomPayloadS2CPacket);
  
  void onDisconnect(DisconnectS2CPacket paramDisconnectS2CPacket);
  
  void onResourcePackSend(ResourcePackSendS2CPacket paramResourcePackSendS2CPacket);
  
  void onResourcePackRemove(ResourcePackRemoveS2CPacket paramResourcePackRemoveS2CPacket);
  
  void onSynchronizeTags(SynchronizeTagsS2CPacket paramSynchronizeTagsS2CPacket);
  
  void onStoreCookie(StoreCookieS2CPacket paramStoreCookieS2CPacket);
  
  void onServerTransfer(ServerTransferS2CPacket paramServerTransferS2CPacket);
  
  void onCustomReportDetails(CustomReportDetailsS2CPacket paramCustomReportDetailsS2CPacket);
  
  void onServerLinks(ServerLinksS2CPacket paramServerLinksS2CPacket);
  
  void onClearDialog(ClearDialogS2CPacket paramClearDialogS2CPacket);
  
  void onShowDialog(ShowDialogS2CPacket paramShowDialogS2CPacket);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\listener\ClientCommonPacketListener.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */