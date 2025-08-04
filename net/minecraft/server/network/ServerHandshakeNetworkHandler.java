/*    */ package net.minecraft.server.network;
/*    */ import net.minecraft.SharedConstants;
/*    */ import net.minecraft.network.ClientConnection;
/*    */ import net.minecraft.network.DisconnectionInfo;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.c2s.handshake.ConnectionIntent;
/*    */ import net.minecraft.network.packet.c2s.handshake.HandshakeC2SPacket;
/*    */ import net.minecraft.network.packet.s2c.login.LoginDisconnectS2CPacket;
/*    */ import net.minecraft.network.state.LoginStates;
/*    */ import net.minecraft.network.state.QueryStates;
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ import net.minecraft.server.ServerMetadata;
/*    */ import net.minecraft.text.MutableText;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class ServerHandshakeNetworkHandler implements ServerHandshakePacketListener {
/*    */   private static final Text IGNORING_STATUS_REQUEST_MESSAGE = (Text)Text.translatable("disconnect.ignoring_status_request");
/*    */   
/*    */   public ServerHandshakeNetworkHandler(MinecraftServer server, ClientConnection connection) {
/* 21 */     this.server = server;
/* 22 */     this.connection = connection;
/*    */   }
/*    */   private final MinecraftServer server; private final ClientConnection connection;
/*    */   public void onHandshake(HandshakeC2SPacket packet) {
/*    */     ServerMetadata serverMetadata;
/* 27 */     switch (null.field_14155[packet.intendedState().ordinal()]) {
/*    */       case 1:
/* 29 */         login(packet, false);
/*    */         return;
/*    */       case 2:
/* 32 */         serverMetadata = this.server.getServerMetadata();
/* 33 */         this.connection.transitionOutbound(QueryStates.S2C);
/* 34 */         if (this.server.acceptsStatusQuery() && serverMetadata != null) {
/* 35 */           this.connection.transitionInbound(QueryStates.C2S, (PacketListener)new ServerQueryNetworkHandler(serverMetadata, this.connection));
/*    */         } else {
/* 37 */           this.connection.disconnect(IGNORING_STATUS_REQUEST_MESSAGE);
/*    */         } 
/*    */         return;
/*    */       case 3:
/* 41 */         if (!this.server.acceptsTransfers()) {
/* 42 */           this.connection.transitionOutbound(LoginStates.S2C);
/* 43 */           MutableText mutableText = Text.translatable("multiplayer.disconnect.transfers_disabled");
/* 44 */           this.connection.send((Packet)new LoginDisconnectS2CPacket((Text)mutableText));
/* 45 */           this.connection.disconnect((Text)mutableText);
/*    */         } else {
/* 47 */           login(packet, true);
/*    */         } 
/*    */         return;
/*    */     } 
/* 51 */     throw new UnsupportedOperationException("Invalid intention " + String.valueOf(packet.intendedState()));
/*    */   }
/*    */ 
/*    */   
/*    */   private void login(HandshakeC2SPacket packet, boolean transfer) {
/* 56 */     this.connection.transitionOutbound(LoginStates.S2C);
/* 57 */     if (packet.protocolVersion() != SharedConstants.getGameVersion().protocolVersion()) {
/*    */       MutableText mutableText;
/* 59 */       if (packet.protocolVersion() < 754) {
/* 60 */         mutableText = Text.translatable("multiplayer.disconnect.outdated_client", new Object[] { SharedConstants.getGameVersion().name() });
/*    */       } else {
/* 62 */         mutableText = Text.translatable("multiplayer.disconnect.incompatible", new Object[] { SharedConstants.getGameVersion().name() });
/*    */       } 
/*    */       
/* 65 */       this.connection.send((Packet)new LoginDisconnectS2CPacket((Text)mutableText));
/* 66 */       this.connection.disconnect((Text)mutableText);
/*    */     } else {
/* 68 */       this.connection.transitionInbound(LoginStates.C2S, (PacketListener)new ServerLoginNetworkHandler(this.server, this.connection, transfer));
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void onDisconnected(DisconnectionInfo info) {}
/*    */ 
/*    */   
/*    */   public boolean isConnectionOpen() {
/* 78 */     return this.connection.isOpen();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\network\ServerHandshakeNetworkHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */