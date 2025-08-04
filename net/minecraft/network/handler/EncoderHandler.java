/*    */ package net.minecraft.network.handler;
/*    */ 
/*    */ import com.mojang.logging.LogUtils;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import io.netty.channel.ChannelHandlerContext;
/*    */ import io.netty.handler.codec.MessageToByteEncoder;
/*    */ import net.minecraft.network.ClientConnection;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.state.NetworkState;
/*    */ import net.minecraft.util.profiling.jfr.FlightProfiler;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class EncoderHandler<T extends PacketListener> extends MessageToByteEncoder<Packet<T>> {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   private final NetworkState<T> state;
/*    */   
/*    */   public EncoderHandler(NetworkState<T> state) {
/* 20 */     this.state = state;
/*    */   }
/*    */   
/*    */   protected void encode(ChannelHandlerContext channelHandlerContext, Packet<T> packet, ByteBuf byteBuf) throws Exception {
/* 24 */     PacketType<? extends Packet<? super T>> packetType = packet.getPacketType();
/*    */     
/*    */     try {
/* 27 */       this.state.codec().encode(byteBuf, packet);
/* 28 */       int i = byteBuf.readableBytes();
/* 29 */       if (LOGGER.isDebugEnabled()) {
/* 30 */         LOGGER.debug(ClientConnection.PACKET_SENT_MARKER, "OUT: [{}:{}] {} -> {} bytes", new Object[] { this.state.id().getId(), packetType, packet.getClass().getName(), Integer.valueOf(i) });
/*    */       }
/*    */       
/* 33 */       FlightProfiler.INSTANCE.onPacketSent(this.state.id(), packetType, channelHandlerContext.channel().remoteAddress(), i);
/* 34 */     } catch (Throwable throwable) {
/* 35 */       LOGGER.error("Error sending packet {}", packetType, throwable);
/* 36 */       if (packet.isWritingErrorSkippable()) {
/* 37 */         throw new PacketEncoderException(throwable);
/*    */       }
/*    */       
/* 40 */       throw throwable;
/*    */     } finally {
/* 42 */       NetworkStateTransitionHandler.onEncoded(channelHandlerContext, packet);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\handler\EncoderHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */