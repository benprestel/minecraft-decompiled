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
/*    */ 
/*    */ public class EntityAnimationS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, EntityAnimationS2CPacket> CODEC = Packet.createCodec(EntityAnimationS2CPacket::write, EntityAnimationS2CPacket::new);
/*    */   public static final int SWING_MAIN_HAND = 0;
/*    */   public static final int WAKE_UP = 2;
/*    */   public static final int SWING_OFF_HAND = 3;
/*    */   public static final int CRIT = 4;
/*    */   public static final int ENCHANTED_HIT = 5;
/*    */   private final int entityId;
/*    */   private final int animationId;
/*    */   
/*    */   public EntityAnimationS2CPacket(Entity entity, int animationId) {
/* 24 */     this.entityId = entity.getId();
/* 25 */     this.animationId = animationId;
/*    */   }
/*    */   
/*    */   private EntityAnimationS2CPacket(PacketByteBuf buf) {
/* 29 */     this.entityId = buf.readVarInt();
/* 30 */     this.animationId = buf.readUnsignedByte();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 34 */     buf.writeVarInt(this.entityId);
/* 35 */     buf.writeByte(this.animationId);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<EntityAnimationS2CPacket> getPacketType() {
/* 40 */     return PlayPackets.ANIMATE;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 44 */     clientPlayPacketListener.onEntityAnimation(this);
/*    */   }
/*    */   
/*    */   public int getEntityId() {
/* 48 */     return this.entityId;
/*    */   }
/*    */   
/*    */   public int getAnimationId() {
/* 52 */     return this.animationId;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\EntityAnimationS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */