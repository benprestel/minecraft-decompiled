/*    */ package net.minecraft.network.packet.c2s.login;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerLoginPacketListener;
/*    */ import net.minecraft.network.packet.LoginPackets;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ 
/*    */ 
/*    */ public class EnterConfigurationC2SPacket
/*    */   implements Packet<ServerLoginPacketListener>
/*    */ {
/*    */   public static final EnterConfigurationC2SPacket INSTANCE = new EnterConfigurationC2SPacket();
/*    */   public static final PacketCodec<ByteBuf, EnterConfigurationC2SPacket> CODEC = PacketCodec.unit(INSTANCE);
/*    */   
/*    */   public PacketType<EnterConfigurationC2SPacket> getPacketType() {
/* 19 */     return LoginPackets.LOGIN_ACKNOWLEDGED;
/*    */   }
/*    */   
/*    */   public void apply(ServerLoginPacketListener serverLoginPacketListener) {
/* 23 */     serverLoginPacketListener.onEnterConfiguration(this);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean transitionsNetworkState() {
/* 28 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\login\EnterConfigurationC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */