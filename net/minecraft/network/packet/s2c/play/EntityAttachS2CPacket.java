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
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class EntityAttachS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, EntityAttachS2CPacket> CODEC = Packet.createCodec(EntityAttachS2CPacket::write, EntityAttachS2CPacket::new);
/*    */   
/*    */   public EntityAttachS2CPacket(Entity attachedEntity, @Nullable Entity holdingEntity) {
/* 18 */     this.attachedEntityId = attachedEntity.getId();
/* 19 */     this.holdingEntityId = (holdingEntity != null) ? holdingEntity.getId() : 0;
/*    */   }
/*    */   private final int attachedEntityId; private final int holdingEntityId;
/*    */   private EntityAttachS2CPacket(PacketByteBuf buf) {
/* 23 */     this.attachedEntityId = buf.readInt();
/* 24 */     this.holdingEntityId = buf.readInt();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 28 */     buf.writeInt(this.attachedEntityId);
/* 29 */     buf.writeInt(this.holdingEntityId);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<EntityAttachS2CPacket> getPacketType() {
/* 34 */     return PlayPackets.SET_ENTITY_LINK;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 38 */     clientPlayPacketListener.onEntityAttach(this);
/*    */   }
/*    */   
/*    */   public int getAttachedEntityId() {
/* 42 */     return this.attachedEntityId;
/*    */   }
/*    */   
/*    */   public int getHoldingEntityId() {
/* 46 */     return this.holdingEntityId;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\EntityAttachS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */