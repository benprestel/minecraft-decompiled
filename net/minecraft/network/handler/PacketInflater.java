/*    */ package net.minecraft.network.handler;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import io.netty.channel.ChannelHandlerContext;
/*    */ import io.netty.handler.codec.ByteToMessageDecoder;
/*    */ import io.netty.handler.codec.DecoderException;
/*    */ import java.nio.ByteBuffer;
/*    */ import java.util.List;
/*    */ import java.util.zip.DataFormatException;
/*    */ import java.util.zip.Inflater;
/*    */ import net.minecraft.network.encoding.VarInts;
/*    */ 
/*    */ 
/*    */ public class PacketInflater
/*    */   extends ByteToMessageDecoder
/*    */ {
/*    */   public static final int field_34057 = 2097152;
/*    */   public static final int MAXIMUM_PACKET_SIZE = 8388608;
/*    */   private final Inflater inflater;
/*    */   private int compressionThreshold;
/*    */   private boolean rejectsBadPackets;
/*    */   
/*    */   public PacketInflater(int compressionThreshold, boolean rejectsBadPackets) {
/* 24 */     this.compressionThreshold = compressionThreshold;
/* 25 */     this.rejectsBadPackets = rejectsBadPackets;
/* 26 */     this.inflater = new Inflater();
/*    */   }
/*    */ 
/*    */   
/*    */   protected void decode(ChannelHandlerContext ctx, ByteBuf buf, List<Object> objects) throws Exception {
/* 31 */     if (buf.readableBytes() == 0)
/* 32 */       return;  int i = VarInts.read(buf);
/* 33 */     if (i == 0) {
/* 34 */       objects.add(buf.readBytes(buf.readableBytes())); return;
/*    */     } 
/* 36 */     if (this.rejectsBadPackets) {
/* 37 */       if (i < this.compressionThreshold) {
/* 38 */         throw new DecoderException("Badly compressed packet - size of " + i + " is below server threshold of " + this.compressionThreshold);
/*    */       }
/*    */       
/* 41 */       if (i > 8388608) {
/* 42 */         throw new DecoderException("Badly compressed packet - size of " + i + " is larger than protocol maximum of 8388608");
/*    */       }
/*    */     } 
/*    */     
/* 46 */     setInputBuf(buf);
/* 47 */     ByteBuf byteBuf = inflate(ctx, i);
/* 48 */     this.inflater.reset();
/* 49 */     objects.add(byteBuf);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private void setInputBuf(ByteBuf buf) {
/*    */     ByteBuffer byteBuffer;
/* 56 */     if (buf.nioBufferCount() > 0) {
/* 57 */       byteBuffer = buf.nioBuffer();
/* 58 */       buf.skipBytes(buf.readableBytes());
/*    */     } else {
/* 60 */       byteBuffer = ByteBuffer.allocateDirect(buf.readableBytes());
/* 61 */       buf.readBytes(byteBuffer);
/* 62 */       byteBuffer.flip();
/*    */     } 
/*    */     
/* 65 */     this.inflater.setInput(byteBuffer);
/*    */   }
/*    */   
/*    */   private ByteBuf inflate(ChannelHandlerContext context, int expectedSize) throws DataFormatException {
/* 69 */     ByteBuf byteBuf = context.alloc().directBuffer(expectedSize);
/*    */     
/*    */     try {
/* 72 */       ByteBuffer byteBuffer = byteBuf.internalNioBuffer(0, expectedSize);
/* 73 */       int i = byteBuffer.position();
/* 74 */       this.inflater.inflate(byteBuffer);
/* 75 */       int j = byteBuffer.position() - i;
/* 76 */       if (j != expectedSize) {
/* 77 */         throw new DecoderException("Badly compressed packet - actual length of uncompressed payload " + j + " is does not match declared size " + expectedSize);
/*    */       }
/* 79 */       byteBuf.writerIndex(byteBuf.writerIndex() + j);
/* 80 */       return byteBuf;
/*    */     }
/* 82 */     catch (Exception exception) {
/* 83 */       byteBuf.release();
/* 84 */       throw exception;
/*    */     } 
/*    */   }
/*    */   
/*    */   public void setCompressionThreshold(int compressionThreshold, boolean rejectsBadPackets) {
/* 89 */     this.compressionThreshold = compressionThreshold;
/* 90 */     this.rejectsBadPackets = rejectsBadPackets;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\handler\PacketInflater.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */