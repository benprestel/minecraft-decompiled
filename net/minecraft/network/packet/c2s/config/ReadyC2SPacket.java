/*    */ package net.minecraft.network.packet.c2s.config;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerConfigurationPacketListener;
/*    */ import net.minecraft.network.packet.ConfigPackets;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ 
/*    */ 
/*    */ public class ReadyC2SPacket
/*    */   implements Packet<ServerConfigurationPacketListener>
/*    */ {
/*    */   public static final ReadyC2SPacket INSTANCE = new ReadyC2SPacket();
/*    */   public static final PacketCodec<ByteBuf, ReadyC2SPacket> CODEC = PacketCodec.unit(INSTANCE);
/*    */   
/*    */   public PacketType<ReadyC2SPacket> getPacketType() {
/* 19 */     return ConfigPackets.FINISH_CONFIGURATION_C2S;
/*    */   }
/*    */   
/*    */   public void apply(ServerConfigurationPacketListener serverConfigurationPacketListener) {
/* 23 */     serverConfigurationPacketListener.onReady(this);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean transitionsNetworkState() {
/* 28 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\config\ReadyC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */