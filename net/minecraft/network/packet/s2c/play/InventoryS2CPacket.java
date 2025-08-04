/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import java.util.List;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ public final class InventoryS2CPacket
/*    */   extends Record
/*    */   implements Packet<ClientPlayPacketListener> {
/*    */   private final int syncId;
/*    */   private final int revision;
/*    */   private final List<ItemStack> contents;
/*    */   private final ItemStack cursorStack;
/*    */   public static final PacketCodec<RegistryByteBuf, InventoryS2CPacket> CODEC = PacketCodec.tuple(PacketCodecs.SYNC_ID, InventoryS2CPacket::syncId, PacketCodecs.VAR_INT, InventoryS2CPacket::revision, ItemStack.OPTIONAL_LIST_PACKET_CODEC, InventoryS2CPacket::contents, ItemStack.OPTIONAL_PACKET_CODEC, InventoryS2CPacket::cursorStack, InventoryS2CPacket::new);
/*    */   
/*    */   public InventoryS2CPacket(int i, int j, List<ItemStack> list, ItemStack itemStack) {
/*    */     this.syncId = i;
/*    */     this.revision = j;
/*    */     this.contents = list;
/*    */     this.cursorStack = itemStack;
/*    */   }
/*    */   
/*    */   public PacketType<InventoryS2CPacket> getPacketType() {
/* 32 */     return PlayPackets.CONTAINER_SET_CONTENT;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 36 */     clientPlayPacketListener.onInventory(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/InventoryS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/InventoryS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/InventoryS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/InventoryS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/InventoryS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/InventoryS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int syncId() {
/*    */     return this.syncId;
/*    */   }
/*    */   
/*    */   public int revision() {
/*    */     return this.revision;
/*    */   }
/*    */   
/*    */   public List<ItemStack> contents() {
/*    */     return this.contents;
/*    */   }
/*    */   
/*    */   public ItemStack cursorStack() {
/*    */     return this.cursorStack;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\InventoryS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */