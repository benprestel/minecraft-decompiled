/*    */ package net.minecraft.server.rcon;
/*    */ 
/*    */ import java.nio.charset.StandardCharsets;
/*    */ 
/*    */ public class BufferHelper
/*    */ {
/*    */   public static final int field_29792 = 1460;
/*    */   
/*    */   public static String getString(byte[] buf, int i, int j) {
/* 10 */     int k = j - 1;
/* 11 */     int l = (i > k) ? k : i;
/*    */     
/* 13 */     while (0 != buf[l] && l < k) {
/* 14 */       l++;
/*    */     }
/*    */     
/* 17 */     return new String(buf, i, l - i, StandardCharsets.UTF_8);
/*    */   } public static final char[] HEX_CHARS_LOOKUP = new char[] { 
/*    */       '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 
/*    */       'a', 'b', 'c', 'd', 'e', 'f' }; public static int getIntLE(byte[] buf, int start) {
/* 21 */     return getIntLE(buf, start, buf.length);
/*    */   }
/*    */   
/*    */   public static int getIntLE(byte[] buf, int start, int limit) {
/* 25 */     return (0 > limit - start - 4) ? 0 : (buf[start + 3] << 24 | (buf[start + 2] & 0xFF) << 16 | (buf[start + 1] & 0xFF) << 8 | buf[start] & 0xFF);
/*    */   }
/*    */   
/*    */   public static int getIntBE(byte[] buf, int start, int limit) {
/* 29 */     return (0 > limit - start - 4) ? 0 : (buf[start] << 24 | (buf[start + 1] & 0xFF) << 16 | (buf[start + 2] & 0xFF) << 8 | buf[start + 3] & 0xFF);
/*    */   }
/*    */   
/*    */   public static String toHex(byte b) {
/* 33 */     return "" + HEX_CHARS_LOOKUP[(b & 0xF0) >>> 4] + HEX_CHARS_LOOKUP[(b & 0xF0) >>> 4];
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\rcon\BufferHelper.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */