/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import java.util.Set;
/*    */ import net.minecraft.entity.player.PlayerPosition;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class PlayerPositionLookS2CPacket
/*    */   extends Record
/*    */   implements Packet<ClientPlayPacketListener>
/*    */ {
/*    */   private final int teleportId;
/*    */   private final PlayerPosition change;
/*    */   
/*    */   public static PlayerPositionLookS2CPacket of(int teleportId, PlayerPosition pos, Set<PositionFlag> flags) {
/* 25 */     return new PlayerPositionLookS2CPacket(teleportId, pos, flags); } private final Set<PositionFlag> relatives; public static final PacketCodec<PacketByteBuf, PlayerPositionLookS2CPacket> CODEC = PacketCodec.tuple(PacketCodecs.VAR_INT, PlayerPositionLookS2CPacket::teleportId, PlayerPosition.PACKET_CODEC, PlayerPositionLookS2CPacket::change, PositionFlag.PACKET_CODEC, PlayerPositionLookS2CPacket::relatives, PlayerPositionLookS2CPacket::new); public PlayerPositionLookS2CPacket(int i, PlayerPosition playerPosition, Set<PositionFlag> set) {
/*    */     this.teleportId = i;
/*    */     this.change = playerPosition;
/*    */     this.relatives = set;
/*    */   } public PacketType<PlayerPositionLookS2CPacket> getPacketType() {
/* 30 */     return PlayPackets.PLAYER_POSITION;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 34 */     clientPlayPacketListener.onPlayerPositionLook(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/PlayerPositionLookS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/PlayerPositionLookS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/PlayerPositionLookS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/PlayerPositionLookS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/PlayerPositionLookS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/PlayerPositionLookS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int teleportId() {
/*    */     return this.teleportId;
/*    */   }
/*    */   
/*    */   public PlayerPosition change() {
/*    */     return this.change;
/*    */   }
/*    */   
/*    */   public Set<PositionFlag> relatives() {
/*    */     return this.relatives;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\PlayerPositionLookS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */