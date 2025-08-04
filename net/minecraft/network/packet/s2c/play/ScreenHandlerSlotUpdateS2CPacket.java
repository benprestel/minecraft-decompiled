/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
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
/*    */ public class ScreenHandlerSlotUpdateS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<RegistryByteBuf, ScreenHandlerSlotUpdateS2CPacket> CODEC = Packet.createCodec(ScreenHandlerSlotUpdateS2CPacket::write, ScreenHandlerSlotUpdateS2CPacket::new);
/*    */   private final int syncId;
/*    */   private final int revision;
/*    */   private final int slot;
/*    */   private final ItemStack stack;
/*    */   
/*    */   public ScreenHandlerSlotUpdateS2CPacket(int syncId, int revision, int slot, ItemStack stack) {
/* 21 */     this.syncId = syncId;
/* 22 */     this.revision = revision;
/* 23 */     this.slot = slot;
/* 24 */     this.stack = stack.copy();
/*    */   }
/*    */   
/*    */   private ScreenHandlerSlotUpdateS2CPacket(RegistryByteBuf buf) {
/* 28 */     this.syncId = buf.readSyncId();
/* 29 */     this.revision = buf.readVarInt();
/* 30 */     this.slot = buf.readShort();
/* 31 */     this.stack = (ItemStack)ItemStack.OPTIONAL_PACKET_CODEC.decode(buf);
/*    */   }
/*    */   
/*    */   private void write(RegistryByteBuf buf) {
/* 35 */     buf.writeSyncId(this.syncId);
/* 36 */     buf.writeVarInt(this.revision);
/* 37 */     buf.writeShort(this.slot);
/* 38 */     ItemStack.OPTIONAL_PACKET_CODEC.encode(buf, this.stack);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<ScreenHandlerSlotUpdateS2CPacket> getPacketType() {
/* 43 */     return PlayPackets.CONTAINER_SET_SLOT;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 47 */     clientPlayPacketListener.onScreenHandlerSlotUpdate(this);
/*    */   }
/*    */   
/*    */   public int getSyncId() {
/* 51 */     return this.syncId;
/*    */   }
/*    */   
/*    */   public int getSlot() {
/* 55 */     return this.slot;
/*    */   }
/*    */   
/*    */   public ItemStack getStack() {
/* 59 */     return this.stack;
/*    */   }
/*    */   
/*    */   public int getRevision() {
/* 63 */     return this.revision;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\ScreenHandlerSlotUpdateS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */