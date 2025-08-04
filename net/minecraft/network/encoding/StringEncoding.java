/*    */ package net.minecraft.network.encoding;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import io.netty.buffer.ByteBufUtil;
/*    */ import io.netty.handler.codec.DecoderException;
/*    */ import io.netty.handler.codec.EncoderException;
/*    */ import java.nio.charset.StandardCharsets;
/*    */ 
/*    */ public class StringEncoding {
/*    */   public static String decode(ByteBuf buf, int maxLength) {
/* 11 */     int i = ByteBufUtil.utf8MaxBytes(maxLength);
/* 12 */     int j = VarInts.read(buf);
/* 13 */     if (j > i)
/* 14 */       throw new DecoderException("The received encoded string buffer length is longer than maximum allowed (" + j + " > " + i + ")"); 
/* 15 */     if (j < 0) {
/* 16 */       throw new DecoderException("The received encoded string buffer length is less than zero! Weird string!");
/*    */     }
/* 18 */     int k = buf.readableBytes();
/* 19 */     if (j > k) {
/* 20 */       throw new DecoderException("Not enough bytes in buffer, expected " + j + ", but got " + k);
/*    */     }
/* 22 */     String string = buf.toString(buf.readerIndex(), j, StandardCharsets.UTF_8);
/* 23 */     buf.readerIndex(buf.readerIndex() + j);
/* 24 */     if (string.length() > maxLength) {
/* 25 */       throw new DecoderException("The received string length is longer than maximum allowed (" + string.length() + " > " + maxLength + ")");
/*    */     }
/* 27 */     return string;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void encode(ByteBuf buf, CharSequence string, int maxLength) {
/* 34 */     if (string.length() > maxLength) {
/* 35 */       throw new EncoderException("String too big (was " + string.length() + " characters, max " + maxLength + ")");
/*    */     }
/* 37 */     int i = ByteBufUtil.utf8MaxBytes(string);
/* 38 */     ByteBuf byteBuf = buf.alloc().buffer(i);
/*    */     
/*    */     try {
/* 41 */       int j = ByteBufUtil.writeUtf8(byteBuf, string);
/* 42 */       int k = ByteBufUtil.utf8MaxBytes(maxLength);
/* 43 */       if (j > k) {
/* 44 */         throw new EncoderException("String too big (was " + j + " bytes encoded, max " + k + ")");
/*    */       }
/*    */       
/* 47 */       VarInts.write(buf, j);
/* 48 */       buf.writeBytes(byteBuf);
/*    */     } finally {
/* 50 */       byteBuf.release();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\encoding\StringEncoding.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */