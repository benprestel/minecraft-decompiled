/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ import java.util.List;
/*    */ import java.util.UUID;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.codec.PacketEncoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.util.Uuids;
/*    */ 
/*    */ public final class PlayerRemoveS2CPacket extends Record implements Packet<ClientPlayPacketListener> {
/*    */   private final List<UUID> profileIds;
/*    */   
/*    */   private PlayerRemoveS2CPacket(PacketByteBuf buf) {
/* 17 */     this(buf.readList((PacketDecoder)Uuids.PACKET_CODEC));
/*    */   } public static final PacketCodec<PacketByteBuf, PlayerRemoveS2CPacket> CODEC = Packet.createCodec(PlayerRemoveS2CPacket::write, PlayerRemoveS2CPacket::new); public PlayerRemoveS2CPacket(List<UUID> list) {
/*    */     this.profileIds = list;
/*    */   } private void write(PacketByteBuf buf) {
/* 21 */     buf.writeCollection(this.profileIds, (PacketEncoder)Uuids.PACKET_CODEC);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<PlayerRemoveS2CPacket> getPacketType() {
/* 26 */     return PlayPackets.PLAYER_INFO_REMOVE;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 30 */     clientPlayPacketListener.onPlayerRemove(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/PlayerRemoveS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/PlayerRemoveS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/PlayerRemoveS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/PlayerRemoveS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/PlayerRemoveS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/PlayerRemoveS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public List<UUID> profileIds() {
/*    */     return this.profileIds;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\PlayerRemoveS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */