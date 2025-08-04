/*    */ package net.minecraft.network.packet;
/*    */ 
/*    */ import net.minecraft.network.NetworkSide;
/*    */ import net.minecraft.network.packet.c2s.query.QueryPingC2SPacket;
/*    */ import net.minecraft.network.packet.s2c.query.PingResultS2CPacket;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ 
/*    */ public class PingPackets
/*    */ {
/*    */   public static final PacketType<PingResultS2CPacket> PONG_RESPONSE = s2c("pong_response");
/*    */   public static final PacketType<QueryPingC2SPacket> PING_REQUEST = c2s("ping_request");
/*    */   
/*    */   private static <T extends Packet<net.minecraft.network.listener.ClientPingResultPacketListener>> PacketType<T> s2c(String id) {
/* 15 */     return (PacketType)new PacketType<>(NetworkSide.CLIENTBOUND, Identifier.ofVanilla(id));
/*    */   }
/*    */   
/*    */   private static <T extends Packet<net.minecraft.network.listener.ServerQueryPingPacketListener>> PacketType<T> c2s(String id) {
/* 19 */     return (PacketType)new PacketType<>(NetworkSide.SERVERBOUND, Identifier.ofVanilla(id));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\PingPackets.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */