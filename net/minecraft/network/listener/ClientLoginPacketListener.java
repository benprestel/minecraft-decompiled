/*    */ package net.minecraft.network.listener;
/*    */ 
/*    */ import net.minecraft.network.NetworkPhase;
/*    */ import net.minecraft.network.packet.s2c.login.LoginCompressionS2CPacket;
/*    */ import net.minecraft.network.packet.s2c.login.LoginDisconnectS2CPacket;
/*    */ import net.minecraft.network.packet.s2c.login.LoginHelloS2CPacket;
/*    */ import net.minecraft.network.packet.s2c.login.LoginQueryRequestS2CPacket;
/*    */ import net.minecraft.network.packet.s2c.login.LoginSuccessS2CPacket;
/*    */ 
/*    */ public interface ClientLoginPacketListener
/*    */   extends ClientCookieRequestPacketListener {
/*    */   default NetworkPhase getPhase() {
/* 13 */     return NetworkPhase.LOGIN;
/*    */   }
/*    */   
/*    */   void onHello(LoginHelloS2CPacket paramLoginHelloS2CPacket);
/*    */   
/*    */   void onSuccess(LoginSuccessS2CPacket paramLoginSuccessS2CPacket);
/*    */   
/*    */   void onDisconnect(LoginDisconnectS2CPacket paramLoginDisconnectS2CPacket);
/*    */   
/*    */   void onCompression(LoginCompressionS2CPacket paramLoginCompressionS2CPacket);
/*    */   
/*    */   void onQueryRequest(LoginQueryRequestS2CPacket paramLoginQueryRequestS2CPacket);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\listener\ClientLoginPacketListener.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */