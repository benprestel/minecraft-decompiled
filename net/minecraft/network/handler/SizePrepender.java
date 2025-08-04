/*    */ package net.minecraft.network.handler;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import io.netty.channel.ChannelHandler.Sharable;
/*    */ import io.netty.channel.ChannelHandlerContext;
/*    */ import io.netty.handler.codec.EncoderException;
/*    */ import io.netty.handler.codec.MessageToByteEncoder;
/*    */ import net.minecraft.network.encoding.VarInts;
/*    */ 
/*    */ 
/*    */ 
/*    */ @Sharable
/*    */ public class SizePrepender
/*    */   extends MessageToByteEncoder<ByteBuf>
/*    */ {
/*    */   public static final int MAX_PREPEND_LENGTH = 3;
/*    */   
/*    */   protected void encode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2) {
/* 19 */     int i = byteBuf.readableBytes();
/* 20 */     int j = VarInts.getSizeInBytes(i);
/* 21 */     if (j > 3) {
/* 22 */       throw new EncoderException("Packet too large: size " + i + " is over 8");
/*    */     }
/* 24 */     byteBuf2.ensureWritable(j + i);
/* 25 */     VarInts.write(byteBuf2, i);
/* 26 */     byteBuf2.writeBytes(byteBuf, byteBuf.readerIndex(), i);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\handler\SizePrepender.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */