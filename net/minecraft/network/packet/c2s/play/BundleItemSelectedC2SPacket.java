/*    */ package net.minecraft.network.packet.c2s.play;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ public final class BundleItemSelectedC2SPacket extends Record implements Packet<ServerPlayPacketListener> {
/*    */   private final int slotId;
/*    */   private final int selectedItemIndex;
/*    */   public static final PacketCodec<PacketByteBuf, BundleItemSelectedC2SPacket> CODEC = Packet.createCodec(BundleItemSelectedC2SPacket::write, BundleItemSelectedC2SPacket::new);
/*    */   
/*    */   private BundleItemSelectedC2SPacket(PacketByteBuf buf) {
/* 16 */     this(buf.readVarInt(), buf.readVarInt());
/* 17 */     if (this.selectedItemIndex < 0 && this.selectedItemIndex != -1) {
/* 18 */       throw new IllegalArgumentException("Invalid selectedItemIndex: " + this.selectedItemIndex);
/*    */     }
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 23 */     buf.writeVarInt(this.slotId);
/* 24 */     buf.writeVarInt(this.selectedItemIndex);
/*    */   } public BundleItemSelectedC2SPacket(int i, int j) {
/*    */     this.slotId = i;
/*    */     this.selectedItemIndex = j;
/*    */   } public PacketType<BundleItemSelectedC2SPacket> getPacketType() {
/* 29 */     return PlayPackets.BUNDLE_ITEM_SELECTED;
/*    */   }
/*    */   
/*    */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 33 */     serverPlayPacketListener.onBundleItemSelected(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/c2s/play/BundleItemSelectedC2SPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/play/BundleItemSelectedC2SPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/c2s/play/BundleItemSelectedC2SPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/play/BundleItemSelectedC2SPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/c2s/play/BundleItemSelectedC2SPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/c2s/play/BundleItemSelectedC2SPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int slotId() {
/*    */     return this.slotId;
/*    */   }
/*    */   
/*    */   public int selectedItemIndex() {
/*    */     return this.selectedItemIndex;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\BundleItemSelectedC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */