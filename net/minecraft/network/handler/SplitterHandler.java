/*    */ package net.minecraft.network.handler;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import io.netty.buffer.Unpooled;
/*    */ import io.netty.channel.ChannelHandlerContext;
/*    */ import io.netty.handler.codec.ByteToMessageDecoder;
/*    */ import io.netty.handler.codec.CorruptedFrameException;
/*    */ import java.util.List;
/*    */ import net.minecraft.network.encoding.VarInts;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class SplitterHandler extends ByteToMessageDecoder {
/*    */   private static final int LENGTH_BYTES = 3;
/*    */   private final ByteBuf reusableBuf;
/*    */   @Nullable
/*    */   private final PacketSizeLogger packetSizeLogger;
/*    */   
/*    */   public SplitterHandler(@Nullable PacketSizeLogger packetSizeLogger) {
/* 19 */     this.reusableBuf = Unpooled.directBuffer(3); this.packetSizeLogger = packetSizeLogger;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void handlerRemoved0(ChannelHandlerContext context) {
/* 24 */     this.reusableBuf.release();
/*    */   }
/*    */   
/*    */   private static boolean shouldSplit(ByteBuf source, ByteBuf sizeBuf) {
/* 28 */     for (int i = 0; i < 3; i++) {
/* 29 */       if (!source.isReadable()) {
/* 30 */         return false;
/*    */       }
/*    */       
/* 33 */       byte b = source.readByte();
/* 34 */       sizeBuf.writeByte(b);
/* 35 */       if (!VarInts.shouldContinueRead(b)) {
/* 36 */         return true;
/*    */       }
/*    */     } 
/*    */     
/* 40 */     throw new CorruptedFrameException("length wider than 21-bit");
/*    */   }
/*    */ 
/*    */   
/*    */   protected void decode(ChannelHandlerContext ctx, ByteBuf buf, List<Object> bytes) {
/* 45 */     buf.markReaderIndex();
/* 46 */     this.reusableBuf.clear();
/* 47 */     if (!shouldSplit(buf, this.reusableBuf)) {
/* 48 */       buf.resetReaderIndex(); return;
/*    */     } 
/* 50 */     int i = VarInts.read(this.reusableBuf);
/* 51 */     if (buf.readableBytes() < i) {
/* 52 */       buf.resetReaderIndex(); return;
/*    */     } 
/* 54 */     if (this.packetSizeLogger != null) {
/* 55 */       this.packetSizeLogger.increment(i + VarInts.getSizeInBytes(i));
/*    */     }
/*    */     
/* 58 */     bytes.add(buf.readBytes(i));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\handler\SplitterHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */