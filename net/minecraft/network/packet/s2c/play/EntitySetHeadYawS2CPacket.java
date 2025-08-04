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
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class EntitySetHeadYawS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, EntitySetHeadYawS2CPacket> CODEC = Packet.createCodec(EntitySetHeadYawS2CPacket::write, EntitySetHeadYawS2CPacket::new);
/*    */   private final int entityId;
/*    */   private final byte headYaw;
/*    */   
/*    */   public EntitySetHeadYawS2CPacket(Entity entity, byte headYaw) {
/* 21 */     this.entityId = entity.getId();
/* 22 */     this.headYaw = headYaw;
/*    */   }
/*    */   
/*    */   private EntitySetHeadYawS2CPacket(PacketByteBuf buf) {
/* 26 */     this.entityId = buf.readVarInt();
/* 27 */     this.headYaw = buf.readByte();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 31 */     buf.writeVarInt(this.entityId);
/* 32 */     buf.writeByte(this.headYaw);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<EntitySetHeadYawS2CPacket> getPacketType() {
/* 37 */     return PlayPackets.ROTATE_HEAD;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 41 */     clientPlayPacketListener.onEntitySetHeadYaw(this);
/*    */   }
/*    */   
/*    */   public Entity getEntity(World world) {
/* 45 */     return world.getEntityById(this.entityId);
/*    */   }
/*    */   
/*    */   public float getHeadYaw() {
/* 49 */     return MathHelper.unpackDegrees(this.headYaw);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\EntitySetHeadYawS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */