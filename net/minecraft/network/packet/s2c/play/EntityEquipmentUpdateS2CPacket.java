/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import com.google.common.collect.Lists;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import java.util.List;
/*    */ import net.minecraft.entity.EquipmentSlot;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ public class EntityEquipmentUpdateS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<RegistryByteBuf, EntityEquipmentUpdateS2CPacket> CODEC = Packet.createCodec(EntityEquipmentUpdateS2CPacket::write, EntityEquipmentUpdateS2CPacket::new);
/*    */   private static final byte field_33342 = -128;
/*    */   private final int entityId;
/*    */   private final List<Pair<EquipmentSlot, ItemStack>> equipmentList;
/*    */   
/*    */   public EntityEquipmentUpdateS2CPacket(int entityId, List<Pair<EquipmentSlot, ItemStack>> equipmentList) {
/* 24 */     this.entityId = entityId;
/* 25 */     this.equipmentList = equipmentList;
/*    */   }
/*    */   private EntityEquipmentUpdateS2CPacket(RegistryByteBuf buf) {
/*    */     int i;
/* 29 */     this.entityId = buf.readVarInt();
/* 30 */     this.equipmentList = Lists.newArrayList();
/*    */ 
/*    */     
/*    */     do {
/* 34 */       i = buf.readByte();
/* 35 */       EquipmentSlot equipmentSlot = EquipmentSlot.VALUES.get(i & 0x7F);
/* 36 */       ItemStack itemStack = (ItemStack)ItemStack.OPTIONAL_PACKET_CODEC.decode(buf);
/* 37 */       this.equipmentList.add(Pair.of(equipmentSlot, itemStack));
/* 38 */     } while ((i & 0xFFFFFF80) != 0);
/*    */   }
/*    */   
/*    */   private void write(RegistryByteBuf buf) {
/* 42 */     buf.writeVarInt(this.entityId);
/* 43 */     int i = this.equipmentList.size();
/*    */     
/* 45 */     for (int j = 0; j < i; j++) {
/* 46 */       Pair<EquipmentSlot, ItemStack> pair = this.equipmentList.get(j);
/* 47 */       EquipmentSlot equipmentSlot = (EquipmentSlot)pair.getFirst();
/* 48 */       boolean bl = (j != i - 1);
/* 49 */       int k = equipmentSlot.ordinal();
/* 50 */       buf.writeByte(bl ? (k | 0xFFFFFF80) : k);
/* 51 */       ItemStack.OPTIONAL_PACKET_CODEC.encode(buf, pair.getSecond());
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<EntityEquipmentUpdateS2CPacket> getPacketType() {
/* 57 */     return PlayPackets.SET_EQUIPMENT;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 61 */     clientPlayPacketListener.onEntityEquipmentUpdate(this);
/*    */   }
/*    */   
/*    */   public int getEntityId() {
/* 65 */     return this.entityId;
/*    */   }
/*    */   
/*    */   public List<Pair<EquipmentSlot, ItemStack>> getEquipmentList() {
/* 69 */     return this.equipmentList;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\EntityEquipmentUpdateS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */