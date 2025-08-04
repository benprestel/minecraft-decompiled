/*    */ package net.minecraft.network.state;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.network.NetworkPhase;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.listener.ClientQueryPacketListener;
/*    */ import net.minecraft.network.listener.ServerQueryPacketListener;
/*    */ import net.minecraft.network.packet.PingPackets;
/*    */ import net.minecraft.network.packet.StatusPackets;
/*    */ import net.minecraft.network.packet.c2s.query.QueryPingC2SPacket;
/*    */ import net.minecraft.network.packet.c2s.query.QueryRequestC2SPacket;
/*    */ import net.minecraft.network.packet.s2c.query.PingResultS2CPacket;
/*    */ import net.minecraft.network.packet.s2c.query.QueryResponseS2CPacket;
/*    */ 
/*    */ public class QueryStates {
/*    */   public static final NetworkStateFactory<ServerQueryPacketListener, ByteBuf> C2S_FACTORY;
/*    */   
/* 19 */   static { C2S_FACTORY = NetworkStateBuilder.c2s(NetworkPhase.STATUS, builder -> builder.add(StatusPackets.STATUS_REQUEST, QueryRequestC2SPacket.CODEC).add(PingPackets.PING_REQUEST, QueryPingC2SPacket.CODEC));
/* 20 */     C2S = C2S_FACTORY.bind(buf -> buf);
/*    */ 
/*    */ 
/*    */     
/* 24 */     S2C_FACTORY = NetworkStateBuilder.s2c(NetworkPhase.STATUS, builder -> builder.add(StatusPackets.STATUS_RESPONSE, QueryResponseS2CPacket.CODEC).add(PingPackets.PONG_RESPONSE, PingResultS2CPacket.CODEC)); } public static final NetworkState<ServerQueryPacketListener> C2S; public static final NetworkStateFactory<ClientQueryPacketListener, PacketByteBuf> S2C_FACTORY; public static final NetworkState<ClientQueryPacketListener> S2C = S2C_FACTORY.bind(PacketByteBuf::new);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\state\QueryStates.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */