/*    */ package net.minecraft.network.listener;
/*    */ 
/*    */ import net.minecraft.network.NetworkPhase;
/*    */ import net.minecraft.network.packet.s2c.config.DynamicRegistriesS2CPacket;
/*    */ import net.minecraft.network.packet.s2c.config.FeaturesS2CPacket;
/*    */ import net.minecraft.network.packet.s2c.config.ReadyS2CPacket;
/*    */ import net.minecraft.network.packet.s2c.config.ResetChatS2CPacket;
/*    */ import net.minecraft.network.packet.s2c.config.SelectKnownPacksS2CPacket;
/*    */ 
/*    */ public interface ClientConfigurationPacketListener
/*    */   extends ClientCommonPacketListener {
/*    */   default NetworkPhase getPhase() {
/* 13 */     return NetworkPhase.CONFIGURATION;
/*    */   }
/*    */   
/*    */   void onReady(ReadyS2CPacket paramReadyS2CPacket);
/*    */   
/*    */   void onDynamicRegistries(DynamicRegistriesS2CPacket paramDynamicRegistriesS2CPacket);
/*    */   
/*    */   void onFeatures(FeaturesS2CPacket paramFeaturesS2CPacket);
/*    */   
/*    */   void onSelectKnownPacks(SelectKnownPacksS2CPacket paramSelectKnownPacksS2CPacket);
/*    */   
/*    */   void onResetChat(ResetChatS2CPacket paramResetChatS2CPacket);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\listener\ClientConfigurationPacketListener.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */