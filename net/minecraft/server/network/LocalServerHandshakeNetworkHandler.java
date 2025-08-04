/*    */ package net.minecraft.server.network;
/*    */ 
/*    */ import net.minecraft.network.ClientConnection;
/*    */ import net.minecraft.network.DisconnectionInfo;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerHandshakePacketListener;
/*    */ import net.minecraft.network.packet.c2s.handshake.ConnectionIntent;
/*    */ import net.minecraft.network.packet.c2s.handshake.HandshakeC2SPacket;
/*    */ import net.minecraft.network.state.LoginStates;
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LocalServerHandshakeNetworkHandler
/*    */   implements ServerHandshakePacketListener
/*    */ {
/*    */   private final MinecraftServer server;
/*    */   private final ClientConnection connection;
/*    */   
/*    */   public LocalServerHandshakeNetworkHandler(MinecraftServer server, ClientConnection connection) {
/* 25 */     this.server = server;
/* 26 */     this.connection = connection;
/*    */   }
/*    */ 
/*    */   
/*    */   public void onHandshake(HandshakeC2SPacket packet) {
/* 31 */     if (packet.intendedState() != ConnectionIntent.LOGIN) {
/* 32 */       throw new UnsupportedOperationException("Invalid intention " + String.valueOf(packet.intendedState()));
/*    */     }
/* 34 */     this.connection.transitionInbound(LoginStates.C2S, (PacketListener)new ServerLoginNetworkHandler(this.server, this.connection, false));
/* 35 */     this.connection.transitionOutbound(LoginStates.S2C);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void onDisconnected(DisconnectionInfo info) {}
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean isConnectionOpen() {
/* 45 */     return this.connection.isOpen();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\network\LocalServerHandshakeNetworkHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */