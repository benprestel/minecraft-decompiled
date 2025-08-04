/*    */ package net.minecraft.network.packet.s2c.common;
/*    */ 
/*    */ import com.mojang.datafixers.util.Function5;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.Optional;
/*    */ import java.util.UUID;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.listener.ClientCommonPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.CommonPackets;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.text.TextCodecs;
/*    */ import net.minecraft.util.Uuids;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class ResourcePackSendS2CPacket
/*    */   extends Record
/*    */   implements Packet<ClientCommonPacketListener>
/*    */ {
/*    */   private final UUID id;
/*    */   private final String url;
/*    */   private final String hash;
/*    */   private final boolean required;
/*    */   private final Optional<Text> prompt;
/*    */   public static final int MAX_HASH_LENGTH = 40;
/*    */   public static final PacketCodec<ByteBuf, ResourcePackSendS2CPacket> CODEC = PacketCodec.tuple(Uuids.PACKET_CODEC, ResourcePackSendS2CPacket::id, PacketCodecs.STRING, ResourcePackSendS2CPacket::url, PacketCodecs.string(40), ResourcePackSendS2CPacket::hash, PacketCodecs.BOOLEAN, ResourcePackSendS2CPacket::required, TextCodecs.PACKET_CODEC.collect(PacketCodecs::optional), ResourcePackSendS2CPacket::prompt, ResourcePackSendS2CPacket::new);
/*    */   
/*    */   public ResourcePackSendS2CPacket(UUID uUID, String string, String string2, boolean bl, Optional<Text> optional) {
/* 33 */     if (string2.length() > 40) {
/* 34 */       throw new IllegalArgumentException("Hash is too long (max 40, was " + string2.length() + ")");
/*    */     }
/* 36 */     this.id = uUID; this.url = string; this.hash = string2; this.required = bl; this.prompt = optional;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public PacketType<ResourcePackSendS2CPacket> getPacketType() {
/* 46 */     return CommonPackets.RESOURCE_PACK_PUSH;
/*    */   }
/*    */   
/*    */   public void apply(ClientCommonPacketListener clientCommonPacketListener) {
/* 50 */     clientCommonPacketListener.onResourcePackSend(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/common/ResourcePackSendS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/common/ResourcePackSendS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/common/ResourcePackSendS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/common/ResourcePackSendS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/common/ResourcePackSendS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/common/ResourcePackSendS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public UUID id() {
/*    */     return this.id;
/*    */   }
/*    */   
/*    */   public String url() {
/*    */     return this.url;
/*    */   }
/*    */   
/*    */   public String hash() {
/*    */     return this.hash;
/*    */   }
/*    */   
/*    */   public boolean required() {
/*    */     return this.required;
/*    */   }
/*    */   
/*    */   public Optional<Text> prompt() {
/*    */     return this.prompt;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\common\ResourcePackSendS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */