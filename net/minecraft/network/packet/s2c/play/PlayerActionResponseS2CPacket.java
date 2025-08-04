/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ public final class PlayerActionResponseS2CPacket extends Record implements Packet<ClientPlayPacketListener> {
/*    */   private final int sequence;
/*    */   public static final PacketCodec<PacketByteBuf, PlayerActionResponseS2CPacket> CODEC = Packet.createCodec(PlayerActionResponseS2CPacket::write, PlayerActionResponseS2CPacket::new);
/*    */   
/*    */   private PlayerActionResponseS2CPacket(PacketByteBuf buf) {
/* 16 */     this(buf.readVarInt());
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 20 */     buf.writeVarInt(this.sequence);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<PlayerActionResponseS2CPacket> getPacketType() {
/* 25 */     return PlayPackets.BLOCK_CHANGED_ACK;
/*    */   } public PlayerActionResponseS2CPacket(int i) {
/*    */     this.sequence = i;
/*    */   } public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 29 */     clientPlayPacketListener.onPlayerActionResponse(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/PlayerActionResponseS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/PlayerActionResponseS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/PlayerActionResponseS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/PlayerActionResponseS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/PlayerActionResponseS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/PlayerActionResponseS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int sequence() {
/*    */     return this.sequence;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\PlayerActionResponseS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */