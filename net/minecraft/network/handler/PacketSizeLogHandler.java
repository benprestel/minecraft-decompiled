/*    */ package net.minecraft.network.handler;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import io.netty.channel.ChannelHandlerContext;
/*    */ import io.netty.channel.ChannelInboundHandlerAdapter;
/*    */ import net.minecraft.network.OpaqueByteBufHolder;
/*    */ 
/*    */ public class PacketSizeLogHandler extends ChannelInboundHandlerAdapter {
/*    */   private final PacketSizeLogger logger;
/*    */   
/*    */   public PacketSizeLogHandler(PacketSizeLogger logger) {
/* 12 */     this.logger = logger;
/*    */   }
/*    */ 
/*    */   
/*    */   public void channelRead(ChannelHandlerContext context, Object value) {
/* 17 */     value = OpaqueByteBufHolder.unpack(value);
/* 18 */     if (value instanceof ByteBuf) { ByteBuf byteBuf = (ByteBuf)value;
/* 19 */       this.logger.increment(byteBuf.readableBytes()); }
/*    */ 
/*    */     
/* 22 */     context.fireChannelRead(value);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\handler\PacketSizeLogHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */