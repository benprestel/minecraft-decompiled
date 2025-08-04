/*    */ package net.minecraft.network.packet.c2s.play;
/*    */ 
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ public final class SlotChangedStateC2SPacket extends Record implements Packet<ServerPlayPacketListener> {
/*    */   private final int slotId;
/*    */   private final int screenHandlerId;
/*    */   private final boolean newState;
/*    */   public static final PacketCodec<PacketByteBuf, SlotChangedStateC2SPacket> CODEC = Packet.createCodec(SlotChangedStateC2SPacket::write, SlotChangedStateC2SPacket::new);
/*    */   
/* 16 */   private SlotChangedStateC2SPacket(PacketByteBuf buf) { this(buf.readVarInt(), buf.readSyncId(), buf.readBoolean()); }
/*    */ 
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 20 */     buf.writeVarInt(this.slotId);
/* 21 */     buf.writeSyncId(this.screenHandlerId);
/* 22 */     buf.writeBoolean(this.newState); } public SlotChangedStateC2SPacket(int i, int j, boolean bl) {
/*    */     this.slotId = i;
/*    */     this.screenHandlerId = j;
/*    */     this.newState = bl;
/*    */   } public PacketType<SlotChangedStateC2SPacket> getPacketType() {
/* 27 */     return PlayPackets.CONTAINER_SLOT_STATE_CHANGED;
/*    */   }
/*    */   
/*    */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 31 */     serverPlayPacketListener.onSlotChangedState(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/c2s/play/SlotChangedStateC2SPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/play/SlotChangedStateC2SPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/c2s/play/SlotChangedStateC2SPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/play/SlotChangedStateC2SPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/c2s/play/SlotChangedStateC2SPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/c2s/play/SlotChangedStateC2SPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int slotId() {
/*    */     return this.slotId;
/*    */   }
/*    */   
/*    */   public int screenHandlerId() {
/*    */     return this.screenHandlerId;
/*    */   }
/*    */   
/*    */   public boolean newState() {
/*    */     return this.newState;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\SlotChangedStateC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */