/*    */ package net.minecraft.network.packet.c2s.play;
/*    */ 
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ public final class CreativeInventoryActionC2SPacket
/*    */   extends Record
/*    */   implements Packet<ServerPlayPacketListener> {
/*    */   private final short slot;
/*    */   private final ItemStack stack;
/*    */   public static final PacketCodec<RegistryByteBuf, CreativeInventoryActionC2SPacket> CODEC = PacketCodec.tuple(PacketCodecs.SHORT, CreativeInventoryActionC2SPacket::slot, ItemStack.createExtraValidatingPacketCodec(ItemStack.LENGTH_PREPENDED_OPTIONAL_PACKET_CODEC), CreativeInventoryActionC2SPacket::stack, CreativeInventoryActionC2SPacket::new);
/*    */   
/*    */   public CreativeInventoryActionC2SPacket(int slot, ItemStack stack) {
/* 22 */     this((short)slot, stack);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<CreativeInventoryActionC2SPacket> getPacketType() {
/* 27 */     return PlayPackets.SET_CREATIVE_MODE_SLOT; } public CreativeInventoryActionC2SPacket(short s, ItemStack itemStack) {
/*    */     this.slot = s;
/*    */     this.stack = itemStack;
/*    */   } public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 31 */     serverPlayPacketListener.onCreativeInventoryAction(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/c2s/play/CreativeInventoryActionC2SPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/play/CreativeInventoryActionC2SPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/c2s/play/CreativeInventoryActionC2SPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/play/CreativeInventoryActionC2SPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/c2s/play/CreativeInventoryActionC2SPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/c2s/play/CreativeInventoryActionC2SPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public short slot() {
/*    */     return this.slot;
/*    */   }
/*    */   
/*    */   public ItemStack stack() {
/*    */     return this.stack;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\CreativeInventoryActionC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */