/*    */ package net.minecraft.network.packet.c2s.common;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerCommonPacketListener;
/*    */ import net.minecraft.network.packet.CommonPackets;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ 
/*    */ public class KeepAliveC2SPacket implements Packet<ServerCommonPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, KeepAliveC2SPacket> CODEC = Packet.createCodec(KeepAliveC2SPacket::write, KeepAliveC2SPacket::new);
/*    */   
/*    */   public KeepAliveC2SPacket(long id) {
/* 15 */     this.id = id;
/*    */   }
/*    */   private final long id;
/*    */   private KeepAliveC2SPacket(PacketByteBuf buf) {
/* 19 */     this.id = buf.readLong();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 23 */     buf.writeLong(this.id);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<KeepAliveC2SPacket> getPacketType() {
/* 28 */     return CommonPackets.KEEP_ALIVE_C2S;
/*    */   }
/*    */   
/*    */   public void apply(ServerCommonPacketListener serverCommonPacketListener) {
/* 32 */     serverCommonPacketListener.onKeepAlive(this);
/*    */   }
/*    */   
/*    */   public long getId() {
/* 36 */     return this.id;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\common\KeepAliveC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */