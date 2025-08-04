/*     */ package net.minecraft.server;
/*     */ 
/*     */ import io.netty.channel.Channel;
/*     */ import io.netty.channel.ChannelException;
/*     */ import io.netty.channel.ChannelHandler;
/*     */ import io.netty.channel.ChannelInitializer;
/*     */ import io.netty.channel.ChannelOption;
/*     */ import io.netty.channel.ChannelPipeline;
/*     */ import io.netty.handler.timeout.ReadTimeoutHandler;
/*     */ import net.minecraft.network.ClientConnection;
/*     */ import net.minecraft.network.NetworkSide;
/*     */ import net.minecraft.network.RateLimitedConnection;
/*     */ import net.minecraft.network.handler.LegacyQueryHandler;
/*     */ import net.minecraft.network.listener.PacketListener;
/*     */ import net.minecraft.server.network.ServerHandshakeNetworkHandler;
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
/*     */     try {
/*  87 */       channel.config().setOption(ChannelOption.TCP_NODELAY, Boolean.valueOf(true));
/*  88 */     } catch (ChannelException channelException) {}
/*     */ 
/*     */     
/*  91 */     ChannelPipeline channelPipeline = channel.pipeline().addLast("timeout", (ChannelHandler)new ReadTimeoutHandler(30));
/*  92 */     if (this.field_14112.server.acceptsStatusQuery()) {
/*  93 */       channelPipeline.addLast("legacy_query", (ChannelHandler)new LegacyQueryHandler(this.field_14112.getServer()));
/*     */     }
/*     */     
/*  96 */     ClientConnection.addHandlers(channelPipeline, NetworkSide.SERVERBOUND, false, null);
/*  97 */     int i = this.field_14112.server.getRateLimit();
/*  98 */     ClientConnection clientConnection = (i > 0) ? (ClientConnection)new RateLimitedConnection(i) : new ClientConnection(NetworkSide.SERVERBOUND);
/*  99 */     this.field_14112.connections.add(clientConnection);
/* 100 */     clientConnection.addFlowControlHandler(channelPipeline);
/* 101 */     clientConnection.setInitialPacketListener((PacketListener)new ServerHandshakeNetworkHandler(this.field_14112.server, clientConnection));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\ServerNetworkIo$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */