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
/*    */ public class ScreenHandlerPropertyUpdateS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, ScreenHandlerPropertyUpdateS2CPacket> CODEC = Packet.createCodec(ScreenHandlerPropertyUpdateS2CPacket::write, ScreenHandlerPropertyUpdateS2CPacket::new);
/*    */   private final int syncId;
/*    */   private final int propertyId;
/*    */   private final int value;
/*    */   
/*    */   public ScreenHandlerPropertyUpdateS2CPacket(int syncId, int propertyId, int value) {
/* 19 */     this.syncId = syncId;
/* 20 */     this.propertyId = propertyId;
/* 21 */     this.value = value;
/*    */   }
/*    */   
/*    */   private ScreenHandlerPropertyUpdateS2CPacket(PacketByteBuf buf) {
/* 25 */     this.syncId = buf.readSyncId();
/* 26 */     this.propertyId = buf.readShort();
/* 27 */     this.value = buf.readShort();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 31 */     buf.writeSyncId(this.syncId);
/* 32 */     buf.writeShort(this.propertyId);
/* 33 */     buf.writeShort(this.value);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<ScreenHandlerPropertyUpdateS2CPacket> getPacketType() {
/* 38 */     return PlayPackets.CONTAINER_SET_DATA;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 42 */     clientPlayPacketListener.onScreenHandlerPropertyUpdate(this);
/*    */   }
/*    */   
/*    */   public int getSyncId() {
/* 46 */     return this.syncId;
/*    */   }
/*    */   
/*    */   public int getPropertyId() {
/* 50 */     return this.propertyId;
/*    */   }
/*    */   
/*    */   public int getValue() {
/* 54 */     return this.value;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\ScreenHandlerPropertyUpdateS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */