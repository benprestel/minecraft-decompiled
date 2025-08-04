/*    */ package net.minecraft.network;
/*    */ 
/*    */ import com.mojang.logging.LogUtils;
/*    */ import io.netty.channel.ChannelFuture;
/*    */ import io.netty.channel.ChannelFutureListener;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PacketCallbacks
/*    */ {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   
/*    */   public static ChannelFutureListener always(Runnable runnable) {
/* 19 */     return channelFuture -> {
/*    */         runnable.run();
/*    */         if (!channelFuture.isSuccess()) {
/*    */           channelFuture.channel().pipeline().fireExceptionCaught(channelFuture.cause());
/*    */         }
/*    */       };
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static ChannelFutureListener of(Supplier<Packet<?>> failurePacket) {
/* 31 */     return channelFuture -> {
/*    */         if (!channelFuture.isSuccess()) {
/*    */           Packet<?> packet = supplier.get();
/*    */           if (packet != null) {
/*    */             LOGGER.warn("Failed to deliver packet, sending fallback {}", packet.getPacketType(), channelFuture.cause());
/*    */             channelFuture.channel().writeAndFlush(packet, channelFuture.channel().voidPromise());
/*    */           } else {
/*    */             channelFuture.channel().pipeline().fireExceptionCaught(channelFuture.cause());
/*    */           } 
/*    */         } 
/*    */       };
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\PacketCallbacks.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */