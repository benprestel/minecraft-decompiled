/*    */ package net.minecraft.server.network;
/*    */ 
/*    */ import net.minecraft.network.ClientConnection;
/*    */ import net.minecraft.network.DisconnectionInfo;
/*    */ import net.minecraft.network.listener.ServerQueryPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.c2s.query.QueryPingC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.query.QueryRequestC2SPacket;
/*    */ import net.minecraft.network.packet.s2c.query.PingResultS2CPacket;
/*    */ import net.minecraft.network.packet.s2c.query.QueryResponseS2CPacket;
/*    */ import net.minecraft.server.ServerMetadata;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class ServerQueryNetworkHandler
/*    */   implements ServerQueryPacketListener {
/*    */   private static final Text REQUEST_HANDLED = (Text)Text.translatable("multiplayer.status.request_handled");
/*    */   private final ServerMetadata metadata;
/*    */   
/*    */   public ServerQueryNetworkHandler(ServerMetadata metadata, ClientConnection connection) {
/* 20 */     this.metadata = metadata;
/* 21 */     this.connection = connection;
/*    */   }
/*    */   
/*    */   private final ClientConnection connection;
/*    */   private boolean responseSent;
/*    */   
/*    */   public void onDisconnected(DisconnectionInfo info) {}
/*    */   
/*    */   public boolean isConnectionOpen() {
/* 30 */     return this.connection.isOpen();
/*    */   }
/*    */ 
/*    */   
/*    */   public void onRequest(QueryRequestC2SPacket packet) {
/* 35 */     if (this.responseSent) {
/* 36 */       this.connection.disconnect(REQUEST_HANDLED); return;
/*    */     } 
/* 38 */     this.responseSent = true;
/* 39 */     this.connection.send((Packet)new QueryResponseS2CPacket(this.metadata));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void onQueryPing(QueryPingC2SPacket packet) {
/* 45 */     this.connection.send((Packet)new PingResultS2CPacket(packet.getStartTime()));
/* 46 */     this.connection.disconnect(REQUEST_HANDLED);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\network\ServerQueryNetworkHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */