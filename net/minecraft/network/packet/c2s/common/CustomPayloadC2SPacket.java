/*    */ package net.minecraft.network.packet.c2s.common;
/*    */ 
/*    */ import com.google.common.collect.Lists;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerCommonPacketListener;
/*    */ import net.minecraft.network.packet.BrandCustomPayload;
/*    */ import net.minecraft.network.packet.CommonPackets;
/*    */ import net.minecraft.network.packet.CustomPayload;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.UnknownCustomPayload;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public final class CustomPayloadC2SPacket
/*    */   extends Record implements Packet<ServerCommonPacketListener> {
/*    */   private final CustomPayload payload;
/*    */   private static final int MAX_PAYLOAD_SIZE = 32767;
/*    */   public static final PacketCodec<PacketByteBuf, CustomPayloadC2SPacket> CODEC;
/*    */   
/*    */   public PacketType<CustomPayloadC2SPacket> getPacketType() {
/* 27 */     return CommonPackets.CUSTOM_PAYLOAD_C2S;
/*    */   }
/*    */   
/*    */   public void apply(ServerCommonPacketListener serverCommonPacketListener) {
/* 31 */     serverCommonPacketListener.onCustomPayload(this);
/*    */   }
/*    */   
/*    */   public CustomPayloadC2SPacket(CustomPayload customPayload) {
/*    */     this.payload = customPayload;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/c2s/common/CustomPayloadC2SPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/common/CustomPayloadC2SPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/c2s/common/CustomPayloadC2SPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/common/CustomPayloadC2SPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/c2s/common/CustomPayloadC2SPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/c2s/common/CustomPayloadC2SPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public CustomPayload payload() {
/*    */     return this.payload;
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = CustomPayload.createCodec(id -> UnknownCustomPayload.createCodec(id, 32767), (List)Util.make(Lists.newArrayList((Object[])new CustomPayload.Type[] { new CustomPayload.Type(BrandCustomPayload.ID, BrandCustomPayload.CODEC) }), types -> {
/*    */           
/*    */           })).xmap(CustomPayloadC2SPacket::new, CustomPayloadC2SPacket::payload);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\common\CustomPayloadC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */