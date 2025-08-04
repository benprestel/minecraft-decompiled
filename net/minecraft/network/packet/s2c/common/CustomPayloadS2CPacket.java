/*    */ package net.minecraft.network.packet.s2c.common;
/*    */ 
/*    */ import com.google.common.collect.Lists;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.listener.ClientCommonPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.BrandCustomPayload;
/*    */ import net.minecraft.network.packet.CommonPackets;
/*    */ import net.minecraft.network.packet.CustomPayload;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.UnknownCustomPayload;
/*    */ import net.minecraft.network.packet.s2c.custom.DebugBeeCustomPayload;
/*    */ import net.minecraft.network.packet.s2c.custom.DebugBrainCustomPayload;
/*    */ import net.minecraft.network.packet.s2c.custom.DebugBreezeCustomPayload;
/*    */ import net.minecraft.network.packet.s2c.custom.DebugGameEventCustomPayload;
/*    */ import net.minecraft.network.packet.s2c.custom.DebugGameEventListenersCustomPayload;
/*    */ import net.minecraft.network.packet.s2c.custom.DebugGameTestAddMarkerCustomPayload;
/*    */ import net.minecraft.network.packet.s2c.custom.DebugGameTestClearCustomPayload;
/*    */ import net.minecraft.network.packet.s2c.custom.DebugGoalSelectorCustomPayload;
/*    */ import net.minecraft.network.packet.s2c.custom.DebugHiveCustomPayload;
/*    */ import net.minecraft.network.packet.s2c.custom.DebugNeighborsUpdateCustomPayload;
/*    */ import net.minecraft.network.packet.s2c.custom.DebugPathCustomPayload;
/*    */ import net.minecraft.network.packet.s2c.custom.DebugPoiAddedCustomPayload;
/*    */ import net.minecraft.network.packet.s2c.custom.DebugPoiRemovedCustomPayload;
/*    */ import net.minecraft.network.packet.s2c.custom.DebugPoiTicketCountCustomPayload;
/*    */ import net.minecraft.network.packet.s2c.custom.DebugRaidsCustomPayload;
/*    */ import net.minecraft.network.packet.s2c.custom.DebugRedstoneUpdateOrderCustomPayload;
/*    */ import net.minecraft.network.packet.s2c.custom.DebugStructuresCustomPayload;
/*    */ import net.minecraft.network.packet.s2c.custom.DebugVillageSectionsCustomPayload;
/*    */ import net.minecraft.network.packet.s2c.custom.DebugWorldgenAttemptCustomPayload;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class CustomPayloadS2CPacket
/*    */   extends Record
/*    */   implements Packet<ClientCommonPacketListener>
/*    */ {
/*    */   private final CustomPayload payload;
/*    */   private static final int MAX_PAYLOAD_SIZE = 1048576;
/*    */   public static final PacketCodec<RegistryByteBuf, CustomPayloadS2CPacket> PLAY_CODEC;
/*    */   public static final PacketCodec<PacketByteBuf, CustomPayloadS2CPacket> CONFIGURATION_CODEC;
/*    */   
/*    */   public PacketType<CustomPayloadS2CPacket> getPacketType() {
/* 74 */     return CommonPackets.CUSTOM_PAYLOAD_S2C;
/*    */   }
/*    */   
/*    */   public void apply(ClientCommonPacketListener clientCommonPacketListener) {
/* 78 */     clientCommonPacketListener.onCustomPayload(this);
/*    */   }
/*    */   
/*    */   public CustomPayloadS2CPacket(CustomPayload customPayload) {
/*    */     this.payload = customPayload;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/common/CustomPayloadS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/common/CustomPayloadS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/common/CustomPayloadS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/common/CustomPayloadS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/common/CustomPayloadS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/common/CustomPayloadS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public CustomPayload payload() {
/*    */     return this.payload;
/*    */   }
/*    */   
/*    */   static {
/*    */     PLAY_CODEC = CustomPayload.createCodec(id -> UnknownCustomPayload.createCodec(id, 1048576), (List)Util.make(Lists.newArrayList((Object[])new CustomPayload.Type[] { 
/*    */               new CustomPayload.Type(BrandCustomPayload.ID, BrandCustomPayload.CODEC), new CustomPayload.Type(DebugBeeCustomPayload.ID, DebugBeeCustomPayload.CODEC), new CustomPayload.Type(DebugBrainCustomPayload.ID, DebugBrainCustomPayload.CODEC), new CustomPayload.Type(DebugBreezeCustomPayload.ID, DebugBreezeCustomPayload.CODEC), new CustomPayload.Type(DebugGameEventCustomPayload.ID, DebugGameEventCustomPayload.CODEC), new CustomPayload.Type(DebugGameEventListenersCustomPayload.ID, DebugGameEventListenersCustomPayload.PACKET_CODEC), new CustomPayload.Type(DebugGameTestAddMarkerCustomPayload.ID, DebugGameTestAddMarkerCustomPayload.CODEC), new CustomPayload.Type(DebugGameTestClearCustomPayload.ID, DebugGameTestClearCustomPayload.CODEC), new CustomPayload.Type(DebugGoalSelectorCustomPayload.ID, DebugGoalSelectorCustomPayload.CODEC), new CustomPayload.Type(DebugHiveCustomPayload.ID, DebugHiveCustomPayload.CODEC), 
/*    */               new CustomPayload.Type(DebugNeighborsUpdateCustomPayload.ID, DebugNeighborsUpdateCustomPayload.CODEC), new CustomPayload.Type(DebugPathCustomPayload.ID, DebugPathCustomPayload.CODEC), new CustomPayload.Type(DebugPoiAddedCustomPayload.ID, DebugPoiAddedCustomPayload.CODEC), new CustomPayload.Type(DebugPoiRemovedCustomPayload.ID, DebugPoiRemovedCustomPayload.CODEC), new CustomPayload.Type(DebugPoiTicketCountCustomPayload.ID, DebugPoiTicketCountCustomPayload.CODEC), new CustomPayload.Type(DebugRaidsCustomPayload.ID, DebugRaidsCustomPayload.CODEC), new CustomPayload.Type(DebugRedstoneUpdateOrderCustomPayload.ID, DebugRedstoneUpdateOrderCustomPayload.PACKET_CODEC), new CustomPayload.Type(DebugStructuresCustomPayload.ID, DebugStructuresCustomPayload.CODEC), new CustomPayload.Type(DebugVillageSectionsCustomPayload.ID, DebugVillageSectionsCustomPayload.CODEC), new CustomPayload.Type(DebugWorldgenAttemptCustomPayload.ID, DebugWorldgenAttemptCustomPayload.CODEC) }), types -> {
/*    */           
/*    */           })).xmap(CustomPayloadS2CPacket::new, CustomPayloadS2CPacket::payload);
/*    */     CONFIGURATION_CODEC = CustomPayload.createCodec(id -> UnknownCustomPayload.createCodec(id, 1048576), List.of(new CustomPayload.Type(BrandCustomPayload.ID, BrandCustomPayload.CODEC))).xmap(CustomPayloadS2CPacket::new, CustomPayloadS2CPacket::payload);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\common\CustomPayloadS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */