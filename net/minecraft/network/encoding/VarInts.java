/*    */ package net.minecraft.network.encoding;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ 
/*    */ public class VarInts {
/*    */   private static final int MAX_BYTES = 5;
/*    */   private static final int DATA_BITS_MASK = 127;
/*    */   private static final int MORE_BITS_MASK = 128;
/*    */   private static final int DATA_BITS_PER_BYTE = 7;
/*    */   
/*    */   public static int getSizeInBytes(int i) {
/* 12 */     for (int j = 1; j < 5; j++) {
/* 13 */       if ((i & -1 << j * 7) == 0) {
/* 14 */         return j;
/*    */       }
/*    */     } 
/*    */     
/* 18 */     return 5;
/*    */   }
/*    */   
/*    */   public static boolean shouldContinueRead(byte b) {
/* 22 */     return ((b & 0x80) == 128);
/*    */   }
/*    */   public static int read(ByteBuf buf) {
/*    */     byte b;
/* 26 */     int i = 0;
/* 27 */     int j = 0;
/*    */ 
/*    */     
/*    */     do {
/* 31 */       b = buf.readByte();
/* 32 */       i |= (b & Byte.MAX_VALUE) << j++ * 7;
/* 33 */       if (j > 5) {
/* 34 */         throw new RuntimeException("VarInt too big");
/*    */       }
/* 36 */     } while (shouldContinueRead(b));
/*    */     
/* 38 */     return i;
/*    */   }
/*    */   public static ByteBuf write(ByteBuf buf, int i) {
/*    */     while (true) {
/* 42 */       if ((i & 0xFFFFFF80) == 0)
/*    */       
/*    */       { 
/*    */ 
/*    */         
/* 47 */         buf.writeByte(i);
/* 48 */         return buf; }  buf.writeByte(i & 0x7F | 0x80); i >>>= 7;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\encoding\VarInts.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */