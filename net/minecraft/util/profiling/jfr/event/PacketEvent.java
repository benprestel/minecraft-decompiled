/*    */ package net.minecraft.util.profiling.jfr.event;
/*    */ 
/*    */ import java.net.SocketAddress;
/*    */ import jdk.jfr.Category;
/*    */ import jdk.jfr.DataAmount;
/*    */ import jdk.jfr.Enabled;
/*    */ import jdk.jfr.Event;
/*    */ import jdk.jfr.Label;
/*    */ import jdk.jfr.Name;
/*    */ import jdk.jfr.StackTrace;
/*    */ 
/*    */ @Category({"Minecraft", "Network"})
/*    */ @StackTrace(false)
/*    */ @Enabled(false)
/*    */ public abstract class PacketEvent extends Event {
/*    */   @Name("protocolId")
/*    */   @Label("Protocol Id")
/*    */   public final String protocolId;
/*    */   @Name("packetDirection")
/*    */   @Label("Packet Direction")
/*    */   public final String packetDirection;
/*    */   @Name("packetId")
/*    */   @Label("Packet Id")
/*    */   public final String packetId;
/*    */   @Name("remoteAddress")
/*    */   @Label("Remote Address")
/*    */   public final String remoteAddress;
/*    */   @Name("bytes")
/*    */   @Label("Bytes")
/*    */   @DataAmount
/*    */   public final int bytes;
/*    */   
/*    */   public PacketEvent(String protocolId, String packetDirection, String packetId, SocketAddress remoteAddress, int bytes) {
/* 34 */     this.protocolId = protocolId;
/* 35 */     this.packetDirection = packetDirection;
/* 36 */     this.packetId = packetId;
/* 37 */     this.remoteAddress = remoteAddress.toString();
/* 38 */     this.bytes = bytes;
/*    */   }
/*    */   
/*    */   public static final class Names {
/*    */     public static final String REMOTE_ADDRESS = "remoteAddress";
/*    */     public static final String PROTOCOL_ID = "protocolId";
/*    */     public static final String PACKET_DIRECTION = "packetDirection";
/*    */     public static final String PACKET_ID = "packetId";
/*    */     public static final String BYTES = "bytes";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiling\jfr\event\PacketEvent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */