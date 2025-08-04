/*    */ package net.minecraft.network.packet.s2c.config;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.listener.ClientConfigurationPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.ConfigPackets;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ 
/*    */ 
/*    */ public class ReadyS2CPacket
/*    */   implements Packet<ClientConfigurationPacketListener>
/*    */ {
/*    */   public static final ReadyS2CPacket INSTANCE = new ReadyS2CPacket();
/*    */   public static final PacketCodec<ByteBuf, ReadyS2CPacket> CODEC = PacketCodec.unit(INSTANCE);
/*    */   
/*    */   public PacketType<ReadyS2CPacket> getPacketType() {
/* 19 */     return ConfigPackets.FINISH_CONFIGURATION_S2C;
/*    */   }
/*    */   
/*    */   public void apply(ClientConfigurationPacketListener clientConfigurationPacketListener) {
/* 23 */     clientConfigurationPacketListener.onReady(this);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean transitionsNetworkState() {
/* 28 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\config\ReadyS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */