/*    */ package net.minecraft.network.packet.s2c.common;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.Map;
/*    */ import java.util.function.Function;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.listener.ClientCommonPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.CommonPackets;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class CustomReportDetailsS2CPacket
/*    */   extends Record
/*    */   implements Packet<ClientCommonPacketListener>
/*    */ {
/*    */   private final Map<String, String> details;
/*    */   private static final int MAX_KEY_LENGTH = 128;
/*    */   private static final int MAX_VALUE_LENGTH = 4096;
/*    */   
/*    */   public PacketType<CustomReportDetailsS2CPacket> getPacketType() {
/* 26 */     return CommonPackets.CUSTOM_REPORT_DETAILS;
/*    */   } private static final int MAX_DETAILS_SIZE = 32; private static final PacketCodec<ByteBuf, Map<String, String>> DETAILS_CODEC = PacketCodecs.map(java.util.HashMap::new, PacketCodecs.string(128), PacketCodecs.string(4096), 32); public static final PacketCodec<ByteBuf, CustomReportDetailsS2CPacket> CODEC = PacketCodec.tuple(DETAILS_CODEC, CustomReportDetailsS2CPacket::details, CustomReportDetailsS2CPacket::new); public CustomReportDetailsS2CPacket(Map<String, String> map) {
/*    */     this.details = map;
/*    */   } public void apply(ClientCommonPacketListener clientCommonPacketListener) {
/* 30 */     clientCommonPacketListener.onCustomReportDetails(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/common/CustomReportDetailsS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/common/CustomReportDetailsS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/common/CustomReportDetailsS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/common/CustomReportDetailsS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/common/CustomReportDetailsS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/common/CustomReportDetailsS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Map<String, String> details() {
/*    */     return this.details;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\common\CustomReportDetailsS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */