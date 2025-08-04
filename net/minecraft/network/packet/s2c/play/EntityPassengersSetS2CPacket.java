/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import java.util.List;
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
/*    */ public class EntityPassengersSetS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, EntityPassengersSetS2CPacket> CODEC = Packet.createCodec(EntityPassengersSetS2CPacket::write, EntityPassengersSetS2CPacket::new);
/*    */   private final int entityId;
/*    */   private final int[] passengerIds;
/*    */   
/*    */   public EntityPassengersSetS2CPacket(Entity entity) {
/* 20 */     this.entityId = entity.getId();
/* 21 */     List<Entity> list = entity.getPassengerList();
/* 22 */     this.passengerIds = new int[list.size()];
/*    */     
/* 24 */     for (int i = 0; i < list.size(); i++) {
/* 25 */       this.passengerIds[i] = ((Entity)list.get(i)).getId();
/*    */     }
/*    */   }
/*    */   
/*    */   private EntityPassengersSetS2CPacket(PacketByteBuf buf) {
/* 30 */     this.entityId = buf.readVarInt();
/* 31 */     this.passengerIds = buf.readIntArray();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 35 */     buf.writeVarInt(this.entityId);
/* 36 */     buf.writeIntArray(this.passengerIds);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<EntityPassengersSetS2CPacket> getPacketType() {
/* 41 */     return PlayPackets.SET_PASSENGERS;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 45 */     clientPlayPacketListener.onEntityPassengersSet(this);
/*    */   }
/*    */   
/*    */   public int[] getPassengerIds() {
/* 49 */     return this.passengerIds;
/*    */   }
/*    */   
/*    */   public int getEntityId() {
/* 53 */     return this.entityId;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\EntityPassengersSetS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */