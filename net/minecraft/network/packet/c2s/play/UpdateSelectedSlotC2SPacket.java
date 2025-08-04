/*    */ package net.minecraft.network.packet.c2s.play;
/*    */ 
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ public class UpdateSelectedSlotC2SPacket implements Packet<ServerPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, UpdateSelectedSlotC2SPacket> CODEC = Packet.createCodec(UpdateSelectedSlotC2SPacket::write, UpdateSelectedSlotC2SPacket::new);
/*    */   private final int selectedSlot;
/*    */   
/*    */   public UpdateSelectedSlotC2SPacket(int selectedSlot) {
/* 17 */     this.selectedSlot = selectedSlot;
/*    */   }
/*    */   
/*    */   private UpdateSelectedSlotC2SPacket(PacketByteBuf buf) {
/* 21 */     this.selectedSlot = buf.readShort();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 25 */     buf.writeShort(this.selectedSlot);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<UpdateSelectedSlotC2SPacket> getPacketType() {
/* 30 */     return PlayPackets.SET_CARRIED_ITEM_C2S;
/*    */   }
/*    */   
/*    */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 34 */     serverPlayPacketListener.onUpdateSelectedSlot(this);
/*    */   }
/*    */   
/*    */   public int getSelectedSlot() {
/* 38 */     return this.selectedSlot;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\UpdateSelectedSlotC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */