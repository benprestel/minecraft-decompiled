/*    */ package net.minecraft.network.handler;
/*    */ 
/*    */ import com.mojang.logging.LogUtils;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import io.netty.channel.ChannelHandlerContext;
/*    */ import io.netty.handler.codec.ByteToMessageDecoder;
/*    */ import java.io.IOException;
/*    */ import java.util.List;
/*    */ import net.minecraft.network.ClientConnection;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.state.NetworkState;
/*    */ import net.minecraft.util.profiling.jfr.FlightProfiler;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class DecoderHandler<T extends PacketListener> extends ByteToMessageDecoder implements NetworkStateTransitionHandler {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   private final NetworkState<T> state;
/*    */   
/*    */   public DecoderHandler(NetworkState<T> state) {
/* 22 */     this.state = state;
/*    */   }
/*    */   
/*    */   protected void decode(ChannelHandlerContext context, ByteBuf buf, List<Object> objects) throws Exception {
/*    */     Packet<? super T> packet;
/* 27 */     int i = buf.readableBytes();
/* 28 */     if (i == 0)
/*    */       return; 
/*    */     try {
/* 31 */       packet = (Packet<? super T>)this.state.codec().decode(buf);
/* 32 */     } catch (Exception exception) {
/* 33 */       if (exception instanceof PacketException) {
/* 34 */         buf.skipBytes(buf.readableBytes());
/*    */       }
/*    */       
/* 37 */       throw exception;
/*    */     } 
/*    */     
/* 40 */     PacketType<? extends Packet<? super T>> packetType = packet.getPacketType();
/* 41 */     FlightProfiler.INSTANCE.onPacketReceived(this.state.id(), packetType, context.channel().remoteAddress(), i);
/* 42 */     if (buf.readableBytes() > 0)
/*    */     {
/*    */       
/* 45 */       throw new IOException("Packet " + this.state.id().getId() + "/" + String.valueOf(packetType) + " (" + packet.getClass().getSimpleName() + ") was larger than I expected, found " + buf.readableBytes() + " bytes extra whilst reading packet " + String.valueOf(packetType));
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 56 */     objects.add(packet);
/* 57 */     if (LOGGER.isDebugEnabled()) {
/* 58 */       LOGGER.debug(ClientConnection.PACKET_RECEIVED_MARKER, " IN: [{}:{}] {} -> {} bytes", new Object[] { this.state.id().getId(), packetType, packet.getClass().getName(), Integer.valueOf(i) });
/*    */     }
/*    */     
/* 61 */     NetworkStateTransitionHandler.onDecoded(context, packet);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\handler\DecoderHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */