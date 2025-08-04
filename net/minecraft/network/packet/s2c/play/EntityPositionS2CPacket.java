/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import com.mojang.datafixers.util.Function4;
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
/*    */ 
/*    */ 
/*    */ public final class EntityPositionS2CPacket
/*    */   extends Record
/*    */   implements Packet<ClientPlayPacketListener>
/*    */ {
/*    */   private final int entityId;
/*    */   private final PlayerPosition change;
/*    */   private final Set<PositionFlag> relatives;
/*    */   
/*    */   public static EntityPositionS2CPacket create(int entityId, PlayerPosition change, Set<PositionFlag> relatives, boolean onGround) {
/* 28 */     return new EntityPositionS2CPacket(entityId, change, relatives, onGround);
/*    */   } private final boolean onGround; public static final PacketCodec<PacketByteBuf, EntityPositionS2CPacket> CODEC = PacketCodec.tuple(PacketCodecs.VAR_INT, EntityPositionS2CPacket::entityId, PlayerPosition.PACKET_CODEC, EntityPositionS2CPacket::change, PositionFlag.PACKET_CODEC, EntityPositionS2CPacket::relatives, PacketCodecs.BOOLEAN, EntityPositionS2CPacket::onGround, EntityPositionS2CPacket::new); public EntityPositionS2CPacket(int i, PlayerPosition playerPosition, Set<PositionFlag> set, boolean bl) { this.entityId = i;
/*    */     this.change = playerPosition;
/*    */     this.relatives = set;
/*    */     this.onGround = bl; } public PacketType<EntityPositionS2CPacket> getPacketType() {
/* 33 */     return PlayPackets.TELEPORT_ENTITY;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 37 */     clientPlayPacketListener.onEntityPosition(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/EntityPositionS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/EntityPositionS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/EntityPositionS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/EntityPositionS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/EntityPositionS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/EntityPositionS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int entityId() {
/*    */     return this.entityId;
/*    */   }
/*    */   
/*    */   public PlayerPosition change() {
/*    */     return this.change;
/*    */   }
/*    */   
/*    */   public Set<PositionFlag> relatives() {
/*    */     return this.relatives;
/*    */   }
/*    */   
/*    */   public boolean onGround() {
/*    */     return this.onGround;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\EntityPositionS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */