/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ public class ProjectilePowerS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, ProjectilePowerS2CPacket> CODEC = Packet.createCodec(ProjectilePowerS2CPacket::write, ProjectilePowerS2CPacket::new);
/*    */   private final int entityId;
/*    */   private final double accelerationPower;
/*    */   
/*    */   public ProjectilePowerS2CPacket(int entityId, double accelerationPower) {
/* 18 */     this.entityId = entityId;
/* 19 */     this.accelerationPower = accelerationPower;
/*    */   }
/*    */   
/*    */   private ProjectilePowerS2CPacket(PacketByteBuf buf) {
/* 23 */     this.entityId = buf.readVarInt();
/* 24 */     this.accelerationPower = buf.readDouble();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 28 */     buf.writeVarInt(this.entityId);
/* 29 */     buf.writeDouble(this.accelerationPower);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<ProjectilePowerS2CPacket> getPacketType() {
/* 34 */     return PlayPackets.PROJECTILE_POWER;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 38 */     clientPlayPacketListener.onProjectilePower(this);
/*    */   }
/*    */   
/*    */   public int getEntityId() {
/* 42 */     return this.entityId;
/*    */   }
/*    */   
/*    */   public double getAccelerationPower() {
/* 46 */     return this.accelerationPower;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\ProjectilePowerS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */