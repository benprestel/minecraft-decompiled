/*    */ package net.minecraft.network.packet.s2c.query;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPingResultPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PingPackets;
/*    */ 
/*    */ public final class PingResultS2CPacket extends Record implements Packet<ClientPingResultPacketListener> {
/*    */   private final long startTime;
/*    */   
/*    */   private PingResultS2CPacket(PacketByteBuf buf) {
/* 14 */     this(buf.readLong());
/*    */   }
/*    */   public static final PacketCodec<PacketByteBuf, PingResultS2CPacket> CODEC = Packet.createCodec(PingResultS2CPacket::write, PingResultS2CPacket::new);
/*    */   private void write(PacketByteBuf buf) {
/* 18 */     buf.writeLong(this.startTime);
/*    */   } public PingResultS2CPacket(long startTime) {
/*    */     this.startTime = startTime;
/*    */   }
/*    */   public PacketType<PingResultS2CPacket> getPacketType() {
/* 23 */     return PingPackets.PONG_RESPONSE;
/*    */   }
/*    */   
/*    */   public void apply(ClientPingResultPacketListener clientPingResultPacketListener) {
/* 27 */     clientPingResultPacketListener.onPingResult(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/query/PingResultS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/query/PingResultS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/query/PingResultS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/query/PingResultS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/query/PingResultS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/query/PingResultS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public long startTime() {
/*    */     return this.startTime;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\query\PingResultS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */