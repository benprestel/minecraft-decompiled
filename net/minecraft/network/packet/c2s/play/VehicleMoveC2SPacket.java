/*    */ package net.minecraft.network.packet.c2s.play;
/*    */ 
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class VehicleMoveC2SPacket
/*    */   extends Record
/*    */   implements Packet<ServerPlayPacketListener>
/*    */ {
/*    */   private final Vec3d position;
/*    */   private final float yaw;
/*    */   private final float pitch;
/*    */   
/*    */   public static VehicleMoveC2SPacket fromVehicle(Entity vehicle) {
/* 27 */     if (vehicle.isInterpolating())
/*    */     {
/* 29 */       return new VehicleMoveC2SPacket(vehicle.getInterpolator().getLerpedPos(), vehicle.getInterpolator().getLerpedYaw(), vehicle.getInterpolator().getLerpedPitch(), vehicle.isOnGround());
/*    */     }
/* 31 */     return new VehicleMoveC2SPacket(vehicle.getPos(), vehicle.getYaw(), vehicle.getPitch(), vehicle.isOnGround());
/*    */   } private final boolean onGround; public static final PacketCodec<PacketByteBuf, VehicleMoveC2SPacket> CODEC = PacketCodec.tuple(Vec3d.PACKET_CODEC, VehicleMoveC2SPacket::position, PacketCodecs.FLOAT, VehicleMoveC2SPacket::yaw, PacketCodecs.FLOAT, VehicleMoveC2SPacket::pitch, PacketCodecs.BOOLEAN, VehicleMoveC2SPacket::onGround, VehicleMoveC2SPacket::new); public VehicleMoveC2SPacket(Vec3d vec3d, float f, float g, boolean bl) { this.position = vec3d;
/*    */     this.yaw = f;
/*    */     this.pitch = g;
/*    */     this.onGround = bl; } public PacketType<VehicleMoveC2SPacket> getPacketType() {
/* 36 */     return PlayPackets.MOVE_VEHICLE_C2S;
/*    */   }
/*    */   
/*    */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 40 */     serverPlayPacketListener.onVehicleMove(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/c2s/play/VehicleMoveC2SPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/play/VehicleMoveC2SPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/c2s/play/VehicleMoveC2SPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/play/VehicleMoveC2SPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/c2s/play/VehicleMoveC2SPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/c2s/play/VehicleMoveC2SPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Vec3d position() {
/*    */     return this.position;
/*    */   }
/*    */   
/*    */   public float yaw() {
/*    */     return this.yaw;
/*    */   }
/*    */   
/*    */   public float pitch() {
/*    */     return this.pitch;
/*    */   }
/*    */   
/*    */   public boolean onGround() {
/*    */     return this.onGround;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\VehicleMoveC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */