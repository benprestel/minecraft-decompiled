/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EntityVelocityUpdateS2CPacket
/*    */   implements Packet<ClientPlayPacketListener>
/*    */ {
/*    */   public static final PacketCodec<PacketByteBuf, EntityVelocityUpdateS2CPacket> CODEC = Packet.createCodec(EntityVelocityUpdateS2CPacket::write, EntityVelocityUpdateS2CPacket::new);
/*    */   private final int entityId;
/*    */   private final int velocityX;
/*    */   private final int velocityY;
/*    */   private final int velocityZ;
/*    */   
/*    */   public EntityVelocityUpdateS2CPacket(Entity entity) {
/* 30 */     this(entity.getId(), entity.getVelocity());
/*    */   }
/*    */   
/*    */   public EntityVelocityUpdateS2CPacket(int entityId, Vec3d velocity) {
/* 34 */     this.entityId = entityId;
/* 35 */     double d = 3.9D;
/* 36 */     double e = MathHelper.clamp(velocity.x, -3.9D, 3.9D);
/* 37 */     double f = MathHelper.clamp(velocity.y, -3.9D, 3.9D);
/* 38 */     double g = MathHelper.clamp(velocity.z, -3.9D, 3.9D);
/* 39 */     this.velocityX = (int)(e * 8000.0D);
/* 40 */     this.velocityY = (int)(f * 8000.0D);
/* 41 */     this.velocityZ = (int)(g * 8000.0D);
/*    */   }
/*    */   
/*    */   private EntityVelocityUpdateS2CPacket(PacketByteBuf buf) {
/* 45 */     this.entityId = buf.readVarInt();
/* 46 */     this.velocityX = buf.readShort();
/* 47 */     this.velocityY = buf.readShort();
/* 48 */     this.velocityZ = buf.readShort();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 52 */     buf.writeVarInt(this.entityId);
/* 53 */     buf.writeShort(this.velocityX);
/* 54 */     buf.writeShort(this.velocityY);
/* 55 */     buf.writeShort(this.velocityZ);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<EntityVelocityUpdateS2CPacket> getPacketType() {
/* 60 */     return PlayPackets.SET_ENTITY_MOTION;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 64 */     clientPlayPacketListener.onEntityVelocityUpdate(this);
/*    */   }
/*    */   
/*    */   public int getEntityId() {
/* 68 */     return this.entityId;
/*    */   }
/*    */   
/*    */   public double getVelocityX() {
/* 72 */     return this.velocityX / 8000.0D;
/*    */   }
/*    */   
/*    */   public double getVelocityY() {
/* 76 */     return this.velocityY / 8000.0D;
/*    */   }
/*    */   
/*    */   public double getVelocityZ() {
/* 80 */     return this.velocityZ / 8000.0D;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\EntityVelocityUpdateS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */