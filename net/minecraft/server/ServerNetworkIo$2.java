/*     */ package net.minecraft.server;
/*     */ 
/*     */ import io.netty.channel.Channel;
/*     */ import io.netty.channel.ChannelInitializer;
/*     */ import io.netty.channel.ChannelPipeline;
/*     */ import net.minecraft.network.ClientConnection;
/*     */ import net.minecraft.network.NetworkSide;
/*     */ import net.minecraft.network.listener.PacketListener;
/*     */ import net.minecraft.server.network.LocalServerHandshakeNetworkHandler;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class null
/*     */   extends ChannelInitializer<Channel>
/*     */ {
/*     */   null(ServerNetworkIo serverNetworkIo) {}
/*     */   
/*     */   protected void initChannel(Channel channel) {
/* 113 */     ClientConnection clientConnection = new ClientConnection(NetworkSide.SERVERBOUND);
/* 114 */     clientConnection.setInitialPacketListener((PacketListener)new LocalServerHandshakeNetworkHandler(this.field_14113.server, clientConnection));
/* 115 */     this.field_14113.connections.add(clientConnection);
/* 116 */     ChannelPipeline channelPipeline = channel.pipeline();
/* 117 */     ClientConnection.addLocalValidator(channelPipeline, NetworkSide.SERVERBOUND);
/* 118 */     clientConnection.addFlowControlHandler(channelPipeline);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\ServerNetworkIo$2.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */