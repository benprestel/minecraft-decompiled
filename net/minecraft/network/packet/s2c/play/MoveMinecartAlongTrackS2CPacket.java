/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.vehicle.ExperimentalMinecartController;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ public final class MoveMinecartAlongTrackS2CPacket
/*    */   extends Record
/*    */   implements Packet<ClientPlayPacketListener>
/*    */ {
/*    */   private final int entityId;
/*    */   private final List<ExperimentalMinecartController.Step> lerpSteps;
/*    */   
/*    */   public PacketType<MoveMinecartAlongTrackS2CPacket> getPacketType() {
/* 27 */     return PlayPackets.MOVE_MINECART_ALONG_TRACK; } public static final PacketCodec<PacketByteBuf, MoveMinecartAlongTrackS2CPacket> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.VAR_INT, MoveMinecartAlongTrackS2CPacket::entityId, ExperimentalMinecartController.Step.PACKET_CODEC.collect(PacketCodecs.toList()), MoveMinecartAlongTrackS2CPacket::lerpSteps, MoveMinecartAlongTrackS2CPacket::new); public MoveMinecartAlongTrackS2CPacket(int i, List<ExperimentalMinecartController.Step> list) {
/*    */     this.entityId = i;
/*    */     this.lerpSteps = list;
/*    */   } public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 31 */     clientPlayPacketListener.onMoveMinecartAlongTrack(this);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public Entity getEntity(World world) {
/* 36 */     return world.getEntityById(this.entityId);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/MoveMinecartAlongTrackS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/MoveMinecartAlongTrackS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/MoveMinecartAlongTrackS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/MoveMinecartAlongTrackS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/MoveMinecartAlongTrackS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/MoveMinecartAlongTrackS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int entityId() {
/*    */     return this.entityId;
/*    */   }
/*    */   
/*    */   public List<ExperimentalMinecartController.Step> lerpSteps() {
/*    */     return this.lerpSteps;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\MoveMinecartAlongTrackS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */