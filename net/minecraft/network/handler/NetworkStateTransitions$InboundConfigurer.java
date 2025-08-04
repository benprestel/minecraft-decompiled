/*    */ package net.minecraft.network.handler;
/*    */ 
/*    */ import io.netty.channel.ChannelDuplexHandler;
/*    */ import io.netty.channel.ChannelHandlerContext;
/*    */ import io.netty.channel.ChannelPromise;
/*    */ import io.netty.handler.codec.DecoderException;
/*    */ import io.netty.util.ReferenceCountUtil;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class InboundConfigurer
/*    */   extends ChannelDuplexHandler
/*    */ {
/*    */   public void channelRead(ChannelHandlerContext context, Object received) {
/* 64 */     if (received instanceof io.netty.buffer.ByteBuf || received instanceof net.minecraft.network.packet.Packet) {
/*    */ 
/*    */       
/* 67 */       ReferenceCountUtil.release(received);
/* 68 */       throw new DecoderException("Pipeline has no inbound protocol configured, can't process packet " + String.valueOf(received));
/*    */     } 
/*    */     context.fireChannelRead(received);
/*    */   }
/*    */   
/*    */   public void write(ChannelHandlerContext context, Object received, ChannelPromise promise) throws Exception {
/* 74 */     if (received instanceof NetworkStateTransitions.DecoderTransitioner) { NetworkStateTransitions.DecoderTransitioner decoderTransitioner = (NetworkStateTransitions.DecoderTransitioner)received;
/*    */       try {
/* 76 */         decoderTransitioner.run(context);
/*    */       } finally {
/* 78 */         ReferenceCountUtil.release(received);
/*    */       } 
/*    */       
/* 81 */       promise.setSuccess(); }
/*    */     else
/* 83 */     { context.write(received, promise); }
/*    */   
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\handler\NetworkStateTransitions$InboundConfigurer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */