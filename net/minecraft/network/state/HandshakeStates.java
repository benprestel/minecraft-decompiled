/*    */ package net.minecraft.network.state;
/*    */ 
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.network.NetworkPhase;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.listener.ServerHandshakePacketListener;
/*    */ import net.minecraft.network.packet.HandshakePackets;
/*    */ import net.minecraft.network.packet.c2s.handshake.HandshakeC2SPacket;
/*    */ 
/*    */ public class HandshakeStates {
/*    */   public static final NetworkStateFactory<ServerHandshakePacketListener, PacketByteBuf> C2S_FACTORY;
/* 12 */   public static final NetworkState<ServerHandshakePacketListener> C2S = C2S_FACTORY.bind(PacketByteBuf::new); static { C2S_FACTORY = NetworkStateBuilder.c2s(NetworkPhase.HANDSHAKING, builder -> builder.add(HandshakePackets.INTENTION, HandshakeC2SPacket.CODEC)); }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\state\HandshakeStates.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */