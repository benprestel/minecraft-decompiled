/*    */ package net.minecraft.network.packet.s2c.common;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.dialog.type.Dialog;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.listener.ClientCommonPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.CommonPackets;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ 
/*    */ public final class ShowDialogS2CPacket
/*    */   extends Record
/*    */   implements Packet<ClientCommonPacketListener>
/*    */ {
/*    */   private final RegistryEntry<Dialog> dialog;
/*    */   public static final PacketCodec<RegistryByteBuf, ShowDialogS2CPacket> REGISTRY_CODEC = PacketCodec.tuple(Dialog.ENTRY_PACKET_CODEC, ShowDialogS2CPacket::dialog, ShowDialogS2CPacket::new);
/*    */   
/*    */   public PacketType<ShowDialogS2CPacket> getPacketType() {
/* 23 */     return CommonPackets.SHOW_DIALOG;
/*    */   } public static final PacketCodec<ByteBuf, ShowDialogS2CPacket> CODEC = PacketCodec.tuple(Dialog.PACKET_CODEC.xmap(RegistryEntry::of, RegistryEntry::value), ShowDialogS2CPacket::dialog, ShowDialogS2CPacket::new); public ShowDialogS2CPacket(RegistryEntry<Dialog> registryEntry) {
/*    */     this.dialog = registryEntry;
/*    */   } public void apply(ClientCommonPacketListener clientCommonPacketListener) {
/* 27 */     clientCommonPacketListener.onShowDialog(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/common/ShowDialogS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/common/ShowDialogS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/common/ShowDialogS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/common/ShowDialogS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/common/ShowDialogS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/common/ShowDialogS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryEntry<Dialog> dialog() {
/*    */     return this.dialog;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\common\ShowDialogS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */