/*   */ package net.minecraft.network.listener;
/*   */ 
/*   */ import net.minecraft.network.NetworkPhase;
/*   */ import net.minecraft.network.packet.s2c.query.QueryResponseS2CPacket;
/*   */ 
/*   */ public interface ClientQueryPacketListener
/*   */   extends ClientPingResultPacketListener, ClientPacketListener {
/*   */   default NetworkPhase getPhase() {
/* 9 */     return NetworkPhase.STATUS;
/*   */   }
/*   */   
/*   */   void onResponse(QueryResponseS2CPacket paramQueryResponseS2CPacket);
/*   */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\listener\ClientQueryPacketListener.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */