/*    */ package net.minecraft.network.encryption;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import io.netty.channel.ChannelHandlerContext;
/*    */ import javax.crypto.Cipher;
/*    */ import javax.crypto.ShortBufferException;
/*    */ 
/*    */ public class PacketEncryptionManager {
/*    */   private final Cipher cipher;
/*    */   private byte[] conversionBuffer;
/*    */   private byte[] encryptionBuffer;
/*    */   
/*    */   protected PacketEncryptionManager(Cipher cipher) {
/* 14 */     this.conversionBuffer = new byte[0]; this.encryptionBuffer = new byte[0]; this.cipher = cipher;
/*    */   }
/*    */   
/*    */   private byte[] toByteArray(ByteBuf buf) {
/* 18 */     int i = buf.readableBytes();
/* 19 */     if (this.conversionBuffer.length < i) {
/* 20 */       this.conversionBuffer = new byte[i];
/*    */     }
/*    */     
/* 23 */     buf.readBytes(this.conversionBuffer, 0, i);
/* 24 */     return this.conversionBuffer;
/*    */   }
/*    */   
/*    */   protected ByteBuf decrypt(ChannelHandlerContext context, ByteBuf buf) throws ShortBufferException {
/* 28 */     int i = buf.readableBytes();
/* 29 */     byte[] bs = toByteArray(buf);
/* 30 */     ByteBuf byteBuf = context.alloc().heapBuffer(this.cipher.getOutputSize(i));
/* 31 */     byteBuf.writerIndex(this.cipher.update(bs, 0, i, byteBuf.array(), byteBuf.arrayOffset()));
/* 32 */     return byteBuf;
/*    */   }
/*    */   
/*    */   protected void encrypt(ByteBuf buf, ByteBuf result) throws ShortBufferException {
/* 36 */     int i = buf.readableBytes();
/* 37 */     byte[] bs = toByteArray(buf);
/* 38 */     int j = this.cipher.getOutputSize(i);
/* 39 */     if (this.encryptionBuffer.length < j) {
/* 40 */       this.encryptionBuffer = new byte[j];
/*    */     }
/*    */     
/* 43 */     result.writeBytes(this.encryptionBuffer, 0, this.cipher.update(bs, 0, i, this.encryptionBuffer));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\encryption\PacketEncryptionManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */