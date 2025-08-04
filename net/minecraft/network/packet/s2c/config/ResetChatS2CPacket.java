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
/*    */ public class ResetChatS2CPacket
/*    */   implements Packet<ClientConfigurationPacketListener>
/*    */ {
/*    */   public static final ResetChatS2CPacket INSTANCE = new ResetChatS2CPacket();
/*    */   public static final PacketCodec<ByteBuf, ResetChatS2CPacket> CODEC = PacketCodec.unit(INSTANCE);
/*    */   
/*    */   public PacketType<ResetChatS2CPacket> getPacketType() {
/* 19 */     return ConfigPackets.RESET_CHAT;
/*    */   }
/*    */   
/*    */   public void apply(ClientConfigurationPacketListener clientConfigurationPacketListener) {
/* 23 */     clientConfigurationPacketListener.onResetChat(this);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\config\ResetChatS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */