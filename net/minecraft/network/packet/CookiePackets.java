/*    */ package net.minecraft.network.packet;
/*    */ 
/*    */ import net.minecraft.network.NetworkSide;
/*    */ import net.minecraft.network.packet.c2s.common.CookieResponseC2SPacket;
/*    */ import net.minecraft.network.packet.s2c.common.CookieRequestS2CPacket;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ 
/*    */ public class CookiePackets
/*    */ {
/*    */   public static final PacketType<CookieRequestS2CPacket> COOKIE_REQUEST = s2c("cookie_request");
/*    */   public static final PacketType<CookieResponseC2SPacket> COOKIE_RESPONSE = c2s("cookie_response");
/*    */   
/*    */   private static <T extends Packet<net.minecraft.network.listener.ClientCookieRequestPacketListener>> PacketType<T> s2c(String id) {
/* 15 */     return (PacketType)new PacketType<>(NetworkSide.CLIENTBOUND, Identifier.ofVanilla(id));
/*    */   }
/*    */   
/*    */   private static <T extends Packet<net.minecraft.network.listener.ServerCookieResponsePacketListener>> PacketType<T> c2s(String id) {
/* 19 */     return (PacketType)new PacketType<>(NetworkSide.SERVERBOUND, Identifier.ofVanilla(id));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\CookiePackets.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */