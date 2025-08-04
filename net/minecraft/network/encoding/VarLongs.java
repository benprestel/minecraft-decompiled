/*    */ package net.minecraft.network.encoding;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ 
/*    */ public class VarLongs {
/*    */   private static final int MAX_BYTES = 10;
/*    */   private static final int DATA_BITS_MASK = 127;
/*    */   private static final int MORE_BITS_MASK = 128;
/*    */   private static final int DATA_BITS_PER_BYTE = 7;
/*    */   
/*    */   public static int getSizeInBytes(long l) {
/* 12 */     for (int i = 1; i < 10; i++) {
/* 13 */       if ((l & -1L << i * 7) == 0L) {
/* 14 */         return i;
/*    */       }
/*    */     } 
/*    */     
/* 18 */     return 10;
/*    */   }
/*    */   
/*    */   public static boolean shouldContinueRead(byte b) {
/* 22 */     return ((b & 0x80) == 128);
/*    */   }
/*    */   public static long read(ByteBuf buf) {
/*    */     byte b;
/* 26 */     long l = 0L;
/* 27 */     int i = 0;
/*    */ 
/*    */     
/*    */     do {
/* 31 */       b = buf.readByte();
/* 32 */       l |= (b & Byte.MAX_VALUE) << i++ * 7;
/* 33 */       if (i > 10) {
/* 34 */         throw new RuntimeException("VarLong too big");
/*    */       }
/* 36 */     } while (shouldContinueRead(b));
/*    */     
/* 38 */     return l;
/*    */   }
/*    */   public static ByteBuf write(ByteBuf buf, long l) {
/*    */     while (true) {
/* 42 */       if ((l & 0xFFFFFFFFFFFFFF80L) == 0L)
/*    */       
/*    */       { 
/*    */ 
/*    */         
/* 47 */         buf.writeByte((int)l);
/* 48 */         return buf; }  buf.writeByte((int)(l & 0x7FL) | 0x80); l >>>= 7L;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\encoding\VarLongs.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */