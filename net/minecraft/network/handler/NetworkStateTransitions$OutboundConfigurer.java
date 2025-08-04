/*     */ package net.minecraft.network.handler;
/*     */ 
/*     */ import io.netty.channel.ChannelHandlerContext;
/*     */ import io.netty.channel.ChannelOutboundHandlerAdapter;
/*     */ import io.netty.channel.ChannelPromise;
/*     */ import io.netty.handler.codec.EncoderException;
/*     */ import io.netty.util.ReferenceCountUtil;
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
/*     */ public class OutboundConfigurer
/*     */   extends ChannelOutboundHandlerAdapter
/*     */ {
/*     */   public void write(ChannelHandlerContext context, Object received, ChannelPromise promise) throws Exception {
/*  91 */     if (received instanceof net.minecraft.network.packet.Packet) {
/*  92 */       ReferenceCountUtil.release(received);
/*  93 */       throw new EncoderException("Pipeline has no outbound protocol configured, can't process packet " + String.valueOf(received));
/*     */     } 
/*  95 */     if (received instanceof NetworkStateTransitions.EncoderTransitioner) { NetworkStateTransitions.EncoderTransitioner encoderTransitioner = (NetworkStateTransitions.EncoderTransitioner)received;
/*     */       try {
/*  97 */         encoderTransitioner.run(context);
/*     */       } finally {
/*  99 */         ReferenceCountUtil.release(received);
/*     */       } 
/*     */       
/* 102 */       promise.setSuccess(); }
/*     */     else
/* 104 */     { context.write(received, promise); }
/*     */   
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\handler\NetworkStateTransitions$OutboundConfigurer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */