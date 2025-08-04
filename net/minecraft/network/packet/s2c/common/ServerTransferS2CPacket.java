/*    */ package net.minecraft.network.packet.s2c.common;
/*    */ 
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientCommonPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.CommonPackets;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ 
/*    */ public final class ServerTransferS2CPacket extends Record implements Packet<ClientCommonPacketListener> {
/*    */   private final String host;
/*    */   private final int port;
/*    */   public static final PacketCodec<PacketByteBuf, ServerTransferS2CPacket> CODEC = Packet.createCodec(ServerTransferS2CPacket::write, ServerTransferS2CPacket::new);
/*    */   
/* 16 */   private ServerTransferS2CPacket(PacketByteBuf buf) { this(buf.readString(), buf.readVarInt()); }
/*    */ 
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 20 */     buf.writeString(this.host);
/* 21 */     buf.writeVarInt(this.port);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<ServerTransferS2CPacket> getPacketType() {
/* 26 */     return CommonPackets.TRANSFER; } public ServerTransferS2CPacket(String string, int i) {
/*    */     this.host = string;
/*    */     this.port = i;
/*    */   } public void apply(ClientCommonPacketListener clientCommonPacketListener) {
/* 30 */     clientCommonPacketListener.onServerTransfer(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/common/ServerTransferS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/common/ServerTransferS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/common/ServerTransferS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/common/ServerTransferS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/common/ServerTransferS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/common/ServerTransferS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public String host() {
/*    */     return this.host;
/*    */   }
/*    */   
/*    */   public int port() {
/*    */     return this.port;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\common\ServerTransferS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */