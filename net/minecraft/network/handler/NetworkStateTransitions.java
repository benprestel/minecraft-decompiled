/*     */ package net.minecraft.network.handler;
/*     */ 
/*     */ import io.netty.channel.ChannelDuplexHandler;
/*     */ import io.netty.channel.ChannelHandler;
/*     */ import io.netty.channel.ChannelHandlerContext;
/*     */ import io.netty.channel.ChannelInboundHandler;
/*     */ import io.netty.channel.ChannelOutboundHandler;
/*     */ import io.netty.channel.ChannelOutboundHandlerAdapter;
/*     */ import io.netty.channel.ChannelPromise;
/*     */ import io.netty.handler.codec.DecoderException;
/*     */ import io.netty.handler.codec.EncoderException;
/*     */ import io.netty.util.ReferenceCountUtil;
/*     */ import net.minecraft.network.state.NetworkState;
/*     */ 
/*     */ 
/*     */ public class NetworkStateTransitions
/*     */ {
/*     */   public static <T extends net.minecraft.network.listener.PacketListener> DecoderTransitioner decoderTransitioner(NetworkState<T> newState) {
/*  19 */     return decoderSwapper((ChannelInboundHandler)new DecoderHandler<>(newState));
/*     */   }
/*     */   
/*     */   private static DecoderTransitioner decoderSwapper(ChannelInboundHandler newDecoder) {
/*  23 */     return context -> {
/*     */         context.pipeline().replace(context.name(), "decoder", (ChannelHandler)channelInboundHandler);
/*     */         context.channel().config().setAutoRead(true);
/*     */       };
/*     */   }
/*     */   
/*     */   public static <T extends net.minecraft.network.listener.PacketListener> EncoderTransitioner encoderTransitioner(NetworkState<T> newState) {
/*  30 */     return encoderSwapper((ChannelOutboundHandler)new EncoderHandler<>(newState));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface DecoderTransitioner
/*     */   {
/*     */     void run(ChannelHandlerContext param1ChannelHandlerContext);
/*     */ 
/*     */     
/*     */     default DecoderTransitioner andThen(DecoderTransitioner decoderTransitioner) {
/*  42 */       return context -> {
/*     */           run(context);
/*     */           decoderTransitioner.run(context);
/*     */         };
/*     */     }
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface EncoderTransitioner {
/*     */     void run(ChannelHandlerContext param1ChannelHandlerContext);
/*     */     
/*     */     default EncoderTransitioner andThen(EncoderTransitioner encoderTransitioner) {
/*  54 */       return context -> {
/*     */           run(context);
/*     */           encoderTransitioner.run(context);
/*     */         };
/*     */     }
/*     */   }
/*     */   
/*     */   public static class InboundConfigurer
/*     */     extends ChannelDuplexHandler {
/*     */     public void channelRead(ChannelHandlerContext context, Object received) {
/*  64 */       if (received instanceof io.netty.buffer.ByteBuf || received instanceof net.minecraft.network.packet.Packet) {
/*     */ 
/*     */         
/*  67 */         ReferenceCountUtil.release(received);
/*  68 */         throw new DecoderException("Pipeline has no inbound protocol configured, can't process packet " + String.valueOf(received));
/*     */       } 
/*     */       context.fireChannelRead(received);
/*     */     }
/*     */     
/*     */     public void write(ChannelHandlerContext context, Object received, ChannelPromise promise) throws Exception {
/*  74 */       if (received instanceof NetworkStateTransitions.DecoderTransitioner) { NetworkStateTransitions.DecoderTransitioner decoderTransitioner = (NetworkStateTransitions.DecoderTransitioner)received;
/*     */         try {
/*  76 */           decoderTransitioner.run(context);
/*     */         } finally {
/*  78 */           ReferenceCountUtil.release(received);
/*     */         } 
/*     */         
/*  81 */         promise.setSuccess(); }
/*     */       else
/*  83 */       { context.write(received, promise); }
/*     */     
/*     */     }
/*     */   }
/*     */   
/*     */   public static class OutboundConfigurer
/*     */     extends ChannelOutboundHandlerAdapter {
/*     */     public void write(ChannelHandlerContext context, Object received, ChannelPromise promise) throws Exception {
/*  91 */       if (received instanceof net.minecraft.network.packet.Packet) {
/*  92 */         ReferenceCountUtil.release(received);
/*  93 */         throw new EncoderException("Pipeline has no outbound protocol configured, can't process packet " + String.valueOf(received));
/*     */       } 
/*  95 */       if (received instanceof NetworkStateTransitions.EncoderTransitioner) { NetworkStateTransitions.EncoderTransitioner encoderTransitioner = (NetworkStateTransitions.EncoderTransitioner)received;
/*     */         try {
/*  97 */           encoderTransitioner.run(context);
/*     */         } finally {
/*  99 */           ReferenceCountUtil.release(received);
/*     */         } 
/*     */         
/* 102 */         promise.setSuccess(); }
/*     */       else
/* 104 */       { context.write(received, promise); }
/*     */     
/*     */     } } private static EncoderTransitioner encoderSwapper(ChannelOutboundHandler newEncoder) {
/* 107 */     return context -> context.pipeline().replace(context.name(), "encoder", (ChannelHandler)channelOutboundHandler);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\handler\NetworkStateTransitions.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */