/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import java.util.function.BiFunction;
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
/*    */ 
/*    */ public final class SetPlayerInventoryS2CPacket
/*    */   extends Record
/*    */   implements Packet<ClientPlayPacketListener>
/*    */ {
/*    */   private final int slot;
/*    */   private final ItemStack contents;
/*    */   
/*    */   public PacketType<SetPlayerInventoryS2CPacket> getPacketType() {
/* 23 */     return PlayPackets.SET_PLAYER_INVENTORY; } public static final PacketCodec<RegistryByteBuf, SetPlayerInventoryS2CPacket> CODEC = PacketCodec.tuple(PacketCodecs.VAR_INT, SetPlayerInventoryS2CPacket::slot, ItemStack.OPTIONAL_PACKET_CODEC, SetPlayerInventoryS2CPacket::contents, SetPlayerInventoryS2CPacket::new); public SetPlayerInventoryS2CPacket(int i, ItemStack itemStack) {
/*    */     this.slot = i;
/*    */     this.contents = itemStack;
/*    */   } public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 27 */     clientPlayPacketListener.onSetPlayerInventory(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/SetPlayerInventoryS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/SetPlayerInventoryS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/SetPlayerInventoryS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/SetPlayerInventoryS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/SetPlayerInventoryS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/SetPlayerInventoryS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int slot() {
/*    */     return this.slot;
/*    */   }
/*    */   
/*    */   public ItemStack contents() {
/*    */     return this.contents;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\SetPlayerInventoryS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */