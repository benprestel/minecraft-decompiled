/*    */ package net.minecraft.network.handler;
/*    */ import io.netty.channel.ChannelHandler;
/*    */ import io.netty.channel.ChannelHandlerContext;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ 
/*    */ public interface NetworkStateTransitionHandler {
/*    */   static void onDecoded(ChannelHandlerContext context, Packet<?> packet) {
/*  8 */     if (packet.transitionsNetworkState()) {
/*  9 */       context.channel().config().setAutoRead(false);
/* 10 */       context.pipeline().addBefore(context.name(), "inbound_config", (ChannelHandler)new NetworkStateTransitions.InboundConfigurer());
/* 11 */       context.pipeline().remove(context.name());
/*    */     } 
/*    */   }
/*    */   
/*    */   static void onEncoded(ChannelHandlerContext context, Packet<?> packet) {
/* 16 */     if (packet.transitionsNetworkState()) {
/* 17 */       context.pipeline().addAfter(context.name(), "outbound_config", (ChannelHandler)new NetworkStateTransitions.OutboundConfigurer());
/* 18 */       context.pipeline().remove(context.name());
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\handler\NetworkStateTransitionHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */