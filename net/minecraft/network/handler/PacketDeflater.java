/*    */ package net.minecraft.network.handler;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import io.netty.channel.ChannelHandlerContext;
/*    */ import io.netty.handler.codec.MessageToByteEncoder;
/*    */ import java.util.zip.Deflater;
/*    */ import net.minecraft.network.encoding.VarInts;
/*    */ 
/*    */ public class PacketDeflater extends MessageToByteEncoder<ByteBuf> {
/*    */   private final byte[] deflateBuffer;
/*    */   private final Deflater deflater;
/*    */   private int compressionThreshold;
/*    */   
/*    */   public PacketDeflater(int compressionThreshold) {
/* 15 */     this.deflateBuffer = new byte[8192]; this.compressionThreshold = compressionThreshold;
/* 16 */     this.deflater = new Deflater();
/*    */   }
/*    */   
/*    */   protected void encode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2) {
/* 20 */     int i = byteBuf.readableBytes();
/* 21 */     if (i > 8388608) {
/* 22 */       throw new IllegalArgumentException("Packet too big (is " + i + ", should be less than 8388608)");
/*    */     }
/* 24 */     if (i < this.compressionThreshold) {
/* 25 */       VarInts.write(byteBuf2, 0);
/* 26 */       byteBuf2.writeBytes(byteBuf);
/*    */     } else {
/* 28 */       byte[] bs = new byte[i];
/* 29 */       byteBuf.readBytes(bs);
/* 30 */       VarInts.write(byteBuf2, bs.length);
/* 31 */       this.deflater.setInput(bs, 0, i);
/* 32 */       this.deflater.finish();
/*    */       
/* 34 */       while (!this.deflater.finished()) {
/* 35 */         int j = this.deflater.deflate(this.deflateBuffer);
/* 36 */         byteBuf2.writeBytes(this.deflateBuffer, 0, j);
/*    */       } 
/*    */       
/* 39 */       this.deflater.reset();
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public int getCompressionThreshold() {
/* 45 */     return this.compressionThreshold;
/*    */   }
/*    */   
/*    */   public void setCompressionThreshold(int compressionThreshold) {
/* 49 */     this.compressionThreshold = compressionThreshold;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\handler\PacketDeflater.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */