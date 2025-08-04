/*    */ package net.minecraft.network.packet.s2c.common;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.listener.ClientCommonPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.CommonPackets;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ 
/*    */ 
/*    */ public class ClearDialogS2CPacket
/*    */   implements Packet<ClientCommonPacketListener>
/*    */ {
/*    */   public static final ClearDialogS2CPacket INSTANCE = new ClearDialogS2CPacket();
/*    */   public static final PacketCodec<ByteBuf, ClearDialogS2CPacket> CODEC = PacketCodec.unit(INSTANCE);
/*    */   
/*    */   public PacketType<ClearDialogS2CPacket> getPacketType() {
/* 19 */     return CommonPackets.CLEAR_DIALOG;
/*    */   }
/*    */   
/*    */   public void apply(ClientCommonPacketListener clientCommonPacketListener) {
/* 23 */     clientCommonPacketListener.onClearDialog(this);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\common\ClearDialogS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */