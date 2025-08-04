/*    */ package net.minecraft.network.handler;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.nio.charset.StandardCharsets;
/*    */ 
/*    */ public class LegacyQueries {
/*    */   public static final int HEADER = 250;
/*    */   public static final String PING_HOST = "MC|PingHost";
/*    */   public static final int QUERY_PACKET_ID = 254;
/*    */   public static final int field_44995 = 1;
/*    */   public static final int BUFFER_SIZE = 255;
/*    */   public static final int PROTOCOL_VERSION = 127;
/*    */   
/*    */   public static void write(ByteBuf buf, String string) {
/* 15 */     buf.writeShort(string.length());
/* 16 */     buf.writeCharSequence(string, StandardCharsets.UTF_16BE);
/*    */   }
/*    */   
/*    */   public static String read(ByteBuf buf) {
/* 20 */     int i = buf.readShort();
/* 21 */     int j = i * 2;
/* 22 */     String string = buf.toString(buf.readerIndex(), j, StandardCharsets.UTF_16BE);
/* 23 */     buf.skipBytes(j);
/* 24 */     return string;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\handler\LegacyQueries.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */