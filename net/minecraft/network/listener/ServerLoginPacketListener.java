/*    */ package net.minecraft.network.listener;
/*    */ 
/*    */ import net.minecraft.network.NetworkPhase;
/*    */ import net.minecraft.network.packet.c2s.login.EnterConfigurationC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.login.LoginHelloC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.login.LoginKeyC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.login.LoginQueryResponseC2SPacket;
/*    */ 
/*    */ public interface ServerLoginPacketListener
/*    */   extends ServerCookieResponsePacketListener {
/*    */   default NetworkPhase getPhase() {
/* 12 */     return NetworkPhase.LOGIN;
/*    */   }
/*    */   
/*    */   void onHello(LoginHelloC2SPacket paramLoginHelloC2SPacket);
/*    */   
/*    */   void onKey(LoginKeyC2SPacket paramLoginKeyC2SPacket);
/*    */   
/*    */   void onQueryResponse(LoginQueryResponseC2SPacket paramLoginQueryResponseC2SPacket);
/*    */   
/*    */   void onEnterConfiguration(EnterConfigurationC2SPacket paramEnterConfigurationC2SPacket);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\listener\ServerLoginPacketListener.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */