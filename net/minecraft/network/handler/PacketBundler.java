/*    */ package net.minecraft.network.handler;
/*    */ 
/*    */ import io.netty.channel.ChannelHandlerContext;
/*    */ import io.netty.handler.codec.DecoderException;
/*    */ import io.netty.handler.codec.MessageToMessageDecoder;
/*    */ import java.util.List;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class PacketBundler extends MessageToMessageDecoder<Packet<?>> {
/*    */   private final PacketBundleHandler handler;
/*    */   @Nullable
/*    */   private PacketBundleHandler.Bundler currentBundler;
/*    */   
/*    */   public PacketBundler(PacketBundleHandler handler) {
/* 16 */     this.handler = handler;
/*    */   }
/*    */   
/*    */   protected void decode(ChannelHandlerContext channelHandlerContext, Packet<?> packet, List<Object> list) throws Exception {
/* 20 */     if (this.currentBundler != null) {
/* 21 */       ensureNotTransitioning(packet);
/* 22 */       Packet<?> packet2 = this.currentBundler.add(packet);
/* 23 */       if (packet2 != null) {
/* 24 */         this.currentBundler = null;
/* 25 */         list.add(packet2);
/*    */       } 
/*    */     } else {
/* 28 */       PacketBundleHandler.Bundler bundler = this.handler.createBundler(packet);
/* 29 */       if (bundler != null) {
/* 30 */         ensureNotTransitioning(packet);
/* 31 */         this.currentBundler = bundler;
/*    */       } else {
/* 33 */         list.add(packet);
/* 34 */         if (packet.transitionsNetworkState()) {
/* 35 */           channelHandlerContext.pipeline().remove(channelHandlerContext.name());
/*    */         }
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   private static void ensureNotTransitioning(Packet<?> packet) {
/* 42 */     if (packet.transitionsNetworkState())
/* 43 */       throw new DecoderException("Terminal message received in bundle"); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\handler\PacketBundler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */