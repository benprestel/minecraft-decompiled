/*    */ package net.minecraft.network.packet;
/*    */ 
/*    */ import net.minecraft.network.NetworkSide;
/*    */ import net.minecraft.network.packet.c2s.handshake.HandshakeC2SPacket;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public class HandshakePackets
/*    */ {
/*    */   public static final PacketType<HandshakeC2SPacket> INTENTION = c2s("intention");
/*    */   
/*    */   private static <T extends Packet<net.minecraft.network.listener.ServerHandshakePacketListener>> PacketType<T> c2s(String id) {
/* 12 */     return (PacketType)new PacketType<>(NetworkSide.SERVERBOUND, Identifier.ofVanilla(id));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\HandshakePackets.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */