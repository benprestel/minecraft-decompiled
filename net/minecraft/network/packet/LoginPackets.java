/*    */ package net.minecraft.network.packet;
/*    */ 
/*    */ import net.minecraft.network.NetworkSide;
/*    */ import net.minecraft.network.packet.c2s.login.EnterConfigurationC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.login.LoginHelloC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.login.LoginKeyC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.login.LoginQueryResponseC2SPacket;
/*    */ import net.minecraft.network.packet.s2c.login.LoginCompressionS2CPacket;
/*    */ import net.minecraft.network.packet.s2c.login.LoginDisconnectS2CPacket;
/*    */ import net.minecraft.network.packet.s2c.login.LoginHelloS2CPacket;
/*    */ import net.minecraft.network.packet.s2c.login.LoginQueryRequestS2CPacket;
/*    */ import net.minecraft.network.packet.s2c.login.LoginSuccessS2CPacket;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ 
/*    */ public class LoginPackets
/*    */ {
/*    */   public static final PacketType<LoginQueryRequestS2CPacket> CUSTOM_QUERY = s2c("custom_query");
/*    */   public static final PacketType<LoginSuccessS2CPacket> LOGIN_FINISHED = s2c("login_finished");
/*    */   public static final PacketType<LoginHelloS2CPacket> HELLO_S2C = s2c("hello");
/*    */   public static final PacketType<LoginCompressionS2CPacket> LOGIN_COMPRESSION = s2c("login_compression");
/*    */   public static final PacketType<LoginDisconnectS2CPacket> LOGIN_DISCONNECT = s2c("login_disconnect");
/*    */   public static final PacketType<LoginQueryResponseC2SPacket> CUSTOM_QUERY_ANSWER = c2s("custom_query_answer");
/*    */   public static final PacketType<LoginHelloC2SPacket> HELLO_C2S = c2s("hello");
/*    */   public static final PacketType<LoginKeyC2SPacket> KEY = c2s("key");
/*    */   public static final PacketType<EnterConfigurationC2SPacket> LOGIN_ACKNOWLEDGED = c2s("login_acknowledged");
/*    */   
/*    */   private static <T extends Packet<net.minecraft.network.listener.ClientLoginPacketListener>> PacketType<T> s2c(String id) {
/* 29 */     return (PacketType)new PacketType<>(NetworkSide.CLIENTBOUND, Identifier.ofVanilla(id));
/*    */   }
/*    */   
/*    */   private static <T extends Packet<net.minecraft.network.listener.ServerLoginPacketListener>> PacketType<T> c2s(String id) {
/* 33 */     return (PacketType)new PacketType<>(NetworkSide.SERVERBOUND, Identifier.ofVanilla(id));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\LoginPackets.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */