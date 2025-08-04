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
/*    */ public class ItemPickupAnimationS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, ItemPickupAnimationS2CPacket> CODEC = Packet.createCodec(ItemPickupAnimationS2CPacket::write, ItemPickupAnimationS2CPacket::new);
/*    */   private final int entityId;
/*    */   private final int collectorEntityId;
/*    */   private final int stackAmount;
/*    */   
/*    */   public ItemPickupAnimationS2CPacket(int entityId, int collectorId, int stackAmount) {
/* 19 */     this.entityId = entityId;
/* 20 */     this.collectorEntityId = collectorId;
/* 21 */     this.stackAmount = stackAmount;
/*    */   }
/*    */   
/*    */   private ItemPickupAnimationS2CPacket(PacketByteBuf buf) {
/* 25 */     this.entityId = buf.readVarInt();
/* 26 */     this.collectorEntityId = buf.readVarInt();
/* 27 */     this.stackAmount = buf.readVarInt();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 31 */     buf.writeVarInt(this.entityId);
/* 32 */     buf.writeVarInt(this.collectorEntityId);
/* 33 */     buf.writeVarInt(this.stackAmount);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<ItemPickupAnimationS2CPacket> getPacketType() {
/* 38 */     return PlayPackets.TAKE_ITEM_ENTITY;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 42 */     clientPlayPacketListener.onItemPickupAnimation(this);
/*    */   }
/*    */   
/*    */   public int getEntityId() {
/* 46 */     return this.entityId;
/*    */   }
/*    */   
/*    */   public int getCollectorEntityId() {
/* 50 */     return this.collectorEntityId;
/*    */   }
/*    */   
/*    */   public int getStackAmount() {
/* 54 */     return this.stackAmount;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\ItemPickupAnimationS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */