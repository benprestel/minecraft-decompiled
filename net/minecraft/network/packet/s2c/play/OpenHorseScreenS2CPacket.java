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
/*    */ public class OpenHorseScreenS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, OpenHorseScreenS2CPacket> CODEC = Packet.createCodec(OpenHorseScreenS2CPacket::write, OpenHorseScreenS2CPacket::new);
/*    */   private final int syncId;
/*    */   private final int slotColumnCount;
/*    */   private final int horseId;
/*    */   
/*    */   public OpenHorseScreenS2CPacket(int syncId, int slotColumnCount, int horseId) {
/* 19 */     this.syncId = syncId;
/* 20 */     this.slotColumnCount = slotColumnCount;
/* 21 */     this.horseId = horseId;
/*    */   }
/*    */   
/*    */   private OpenHorseScreenS2CPacket(PacketByteBuf buf) {
/* 25 */     this.syncId = buf.readSyncId();
/* 26 */     this.slotColumnCount = buf.readVarInt();
/* 27 */     this.horseId = buf.readInt();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 31 */     buf.writeSyncId(this.syncId);
/* 32 */     buf.writeVarInt(this.slotColumnCount);
/* 33 */     buf.writeInt(this.horseId);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<OpenHorseScreenS2CPacket> getPacketType() {
/* 38 */     return PlayPackets.HORSE_SCREEN_OPEN;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 42 */     clientPlayPacketListener.onOpenHorseScreen(this);
/*    */   }
/*    */   
/*    */   public int getSyncId() {
/* 46 */     return this.syncId;
/*    */   }
/*    */   
/*    */   public int getSlotColumnCount() {
/* 50 */     return this.slotColumnCount;
/*    */   }
/*    */   
/*    */   public int getHorseId() {
/* 54 */     return this.horseId;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\OpenHorseScreenS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */