/*    */ package net.minecraft.network.listener;
/*    */ 
/*    */ import net.minecraft.network.NetworkPhase;
/*    */ import net.minecraft.network.packet.c2s.config.ReadyC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.config.SelectKnownPacksC2SPacket;
/*    */ 
/*    */ public interface ServerConfigurationPacketListener
/*    */   extends ServerCommonPacketListener {
/*    */   default NetworkPhase getPhase() {
/* 10 */     return NetworkPhase.CONFIGURATION;
/*    */   }
/*    */   
/*    */   void onReady(ReadyC2SPacket paramReadyC2SPacket);
/*    */   
/*    */   void onSelectKnownPacks(SelectKnownPacksC2SPacket paramSelectKnownPacksC2SPacket);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\listener\ServerConfigurationPacketListener.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */