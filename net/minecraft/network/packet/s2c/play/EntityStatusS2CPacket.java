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
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class EntityStatusS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, EntityStatusS2CPacket> CODEC = Packet.createCodec(EntityStatusS2CPacket::write, EntityStatusS2CPacket::new);
/*    */   
/*    */   public EntityStatusS2CPacket(Entity entity, byte status) {
/* 19 */     this.entityId = entity.getId();
/* 20 */     this.status = status;
/*    */   }
/*    */   private final int entityId; private final byte status;
/*    */   private EntityStatusS2CPacket(PacketByteBuf buf) {
/* 24 */     this.entityId = buf.readInt();
/* 25 */     this.status = buf.readByte();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 29 */     buf.writeInt(this.entityId);
/* 30 */     buf.writeByte(this.status);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<EntityStatusS2CPacket> getPacketType() {
/* 35 */     return PlayPackets.ENTITY_EVENT;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 39 */     clientPlayPacketListener.onEntityStatus(this);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public Entity getEntity(World world) {
/* 44 */     return world.getEntityById(this.entityId);
/*    */   }
/*    */   
/*    */   public byte getStatus() {
/* 48 */     return this.status;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\EntityStatusS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */