/*    */ package net.minecraft.network.packet.s2c.common;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientCommonPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.CommonPackets;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ 
/*    */ public class KeepAliveS2CPacket implements Packet<ClientCommonPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, KeepAliveS2CPacket> CODEC = Packet.createCodec(KeepAliveS2CPacket::write, KeepAliveS2CPacket::new);
/*    */   
/*    */   public KeepAliveS2CPacket(long id) {
/* 15 */     this.id = id;
/*    */   }
/*    */   private final long id;
/*    */   private KeepAliveS2CPacket(PacketByteBuf buf) {
/* 19 */     this.id = buf.readLong();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 23 */     buf.writeLong(this.id);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<KeepAliveS2CPacket> getPacketType() {
/* 28 */     return CommonPackets.KEEP_ALIVE_S2C;
/*    */   }
/*    */   
/*    */   public void apply(ClientCommonPacketListener clientCommonPacketListener) {
/* 32 */     clientCommonPacketListener.onKeepAlive(this);
/*    */   }
/*    */   
/*    */   public long getId() {
/* 36 */     return this.id;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\common\KeepAliveS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */