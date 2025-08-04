/*    */ package net.minecraft.network.packet.c2s.common;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.nbt.NbtElement;
/*    */ import net.minecraft.nbt.NbtSizeTracker;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerCommonPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public final class CustomClickActionC2SPacket extends Record implements Packet<ServerCommonPacketListener> {
/*    */   private final Identifier id;
/* 16 */   private static final PacketCodec<ByteBuf, Optional<NbtElement>> field_60958 = PacketCodecs.nbtElement(() -> new NbtSizeTracker(32768L, 16)).collect(PacketCodecs.lengthPrepended(65536)); private final Optional<NbtElement> payload; public static final PacketCodec<ByteBuf, CustomClickActionC2SPacket> CODEC = PacketCodec.tuple(Identifier.PACKET_CODEC, CustomClickActionC2SPacket::id, field_60958, CustomClickActionC2SPacket::payload, CustomClickActionC2SPacket::new);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public PacketType<CustomClickActionC2SPacket> getPacketType() {
/* 24 */     return CommonPackets.CUSTOM_CLICK_ACTION;
/*    */   }
/*    */   
/*    */   public void apply(ServerCommonPacketListener serverCommonPacketListener) {
/* 28 */     serverCommonPacketListener.onCustomClickAction(this);
/*    */   }
/*    */   
/*    */   public CustomClickActionC2SPacket(Identifier identifier, Optional<NbtElement> optional) {
/*    */     this.id = identifier;
/*    */     this.payload = optional;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/c2s/common/CustomClickActionC2SPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/common/CustomClickActionC2SPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/c2s/common/CustomClickActionC2SPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/common/CustomClickActionC2SPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/c2s/common/CustomClickActionC2SPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/c2s/common/CustomClickActionC2SPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Identifier id() {
/*    */     return this.id;
/*    */   }
/*    */   
/*    */   public Optional<NbtElement> payload() {
/*    */     return this.payload;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\common\CustomClickActionC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */