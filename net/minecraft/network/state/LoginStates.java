/*    */ package net.minecraft.network.state;
/*    */ 
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.network.NetworkPhase;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.listener.ClientLoginPacketListener;
/*    */ import net.minecraft.network.listener.ServerLoginPacketListener;
/*    */ import net.minecraft.network.packet.CookiePackets;
/*    */ import net.minecraft.network.packet.LoginPackets;
/*    */ import net.minecraft.network.packet.c2s.common.CookieResponseC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.login.EnterConfigurationC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.login.LoginHelloC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.login.LoginKeyC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.login.LoginQueryResponseC2SPacket;
/*    */ import net.minecraft.network.packet.s2c.common.CookieRequestS2CPacket;
/*    */ import net.minecraft.network.packet.s2c.login.LoginCompressionS2CPacket;
/*    */ import net.minecraft.network.packet.s2c.login.LoginDisconnectS2CPacket;
/*    */ import net.minecraft.network.packet.s2c.login.LoginHelloS2CPacket;
/*    */ import net.minecraft.network.packet.s2c.login.LoginQueryRequestS2CPacket;
/*    */ import net.minecraft.network.packet.s2c.login.LoginSuccessS2CPacket;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LoginStates
/*    */ {
/*    */   public static final NetworkStateFactory<ServerLoginPacketListener, PacketByteBuf> C2S_FACTORY;
/* 29 */   public static final NetworkState<ServerLoginPacketListener> C2S = C2S_FACTORY.bind(PacketByteBuf::new); static { C2S_FACTORY = NetworkStateBuilder.c2s(NetworkPhase.LOGIN, builder -> builder.add(LoginPackets.HELLO_C2S, LoginHelloC2SPacket.CODEC).add(LoginPackets.KEY, LoginKeyC2SPacket.CODEC).add(LoginPackets.CUSTOM_QUERY_ANSWER, LoginQueryResponseC2SPacket.CODEC).add(LoginPackets.LOGIN_ACKNOWLEDGED, EnterConfigurationC2SPacket.CODEC).add(CookiePackets.COOKIE_RESPONSE, CookieResponseC2SPacket.CODEC)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static final NetworkStateFactory<ClientLoginPacketListener, PacketByteBuf> S2C_FACTORY;
/*    */ 
/*    */ 
/*    */   
/* 39 */   public static final NetworkState<ClientLoginPacketListener> S2C = S2C_FACTORY.bind(PacketByteBuf::new); static { S2C_FACTORY = NetworkStateBuilder.s2c(NetworkPhase.LOGIN, builder -> builder.add(LoginPackets.LOGIN_DISCONNECT, LoginDisconnectS2CPacket.CODEC).add(LoginPackets.HELLO_S2C, LoginHelloS2CPacket.CODEC).add(LoginPackets.LOGIN_FINISHED, LoginSuccessS2CPacket.CODEC).add(LoginPackets.LOGIN_COMPRESSION, LoginCompressionS2CPacket.CODEC).add(LoginPackets.CUSTOM_QUERY, LoginQueryRequestS2CPacket.CODEC).add(CookiePackets.COOKIE_REQUEST, CookieRequestS2CPacket.CODEC)); }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\state\LoginStates.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */