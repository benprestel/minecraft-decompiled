/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.message.MessageSignatureData;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ public final class RemoveMessageS2CPacket extends Record implements Packet<ClientPlayPacketListener> {
/*    */   private final MessageSignatureData.Indexed messageSignature;
/*    */   
/*    */   private RemoveMessageS2CPacket(PacketByteBuf buf) {
/* 15 */     this(MessageSignatureData.Indexed.fromBuf(buf));
/*    */   }
/*    */   public static final PacketCodec<PacketByteBuf, RemoveMessageS2CPacket> CODEC = Packet.createCodec(RemoveMessageS2CPacket::write, RemoveMessageS2CPacket::new);
/*    */   private void write(PacketByteBuf buf) {
/* 19 */     MessageSignatureData.Indexed.write(buf, this.messageSignature);
/*    */   } public RemoveMessageS2CPacket(MessageSignatureData.Indexed indexed) {
/*    */     this.messageSignature = indexed;
/*    */   }
/*    */   public PacketType<RemoveMessageS2CPacket> getPacketType() {
/* 24 */     return PlayPackets.DELETE_CHAT;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 28 */     clientPlayPacketListener.onRemoveMessage(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/RemoveMessageS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/RemoveMessageS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/RemoveMessageS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/RemoveMessageS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/RemoveMessageS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/RemoveMessageS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public MessageSignatureData.Indexed messageSignature() {
/*    */     return this.messageSignature;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\RemoveMessageS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */