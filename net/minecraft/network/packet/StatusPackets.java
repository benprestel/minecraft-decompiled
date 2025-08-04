/*    */ package net.minecraft.network.packet;
/*    */ 
/*    */ import net.minecraft.network.NetworkSide;
/*    */ import net.minecraft.network.packet.c2s.query.QueryRequestC2SPacket;
/*    */ import net.minecraft.network.packet.s2c.query.QueryResponseS2CPacket;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ 
/*    */ public class StatusPackets
/*    */ {
/*    */   public static final PacketType<QueryResponseS2CPacket> STATUS_RESPONSE = s2c("status_response");
/*    */   public static final PacketType<QueryRequestC2SPacket> STATUS_REQUEST = c2s("status_request");
/*    */   
/*    */   private static <T extends Packet<net.minecraft.network.listener.ClientQueryPacketListener>> PacketType<T> s2c(String id) {
/* 15 */     return (PacketType)new PacketType<>(NetworkSide.CLIENTBOUND, Identifier.ofVanilla(id));
/*    */   }
/*    */   
/*    */   private static <T extends Packet<net.minecraft.network.listener.ServerQueryPacketListener>> PacketType<T> c2s(String id) {
/* 19 */     return (PacketType)new PacketType<>(NetworkSide.SERVERBOUND, Identifier.ofVanilla(id));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\StatusPackets.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */