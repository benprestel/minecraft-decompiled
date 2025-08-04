/*    */ package net.minecraft.network.packet.c2s.config;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerConfigurationPacketListener;
/*    */ import net.minecraft.network.packet.ConfigPackets;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.registry.VersionedIdentifier;
/*    */ 
/*    */ public final class SelectKnownPacksC2SPacket
/*    */   extends Record implements Packet<ServerConfigurationPacketListener> {
/*    */   private final List<VersionedIdentifier> knownPacks;
/*    */   
/*    */   public PacketType<SelectKnownPacksC2SPacket> getPacketType() {
/* 20 */     return ConfigPackets.SELECT_KNOWN_PACKS_C2S;
/*    */   } public static final PacketCodec<ByteBuf, SelectKnownPacksC2SPacket> CODEC = PacketCodec.tuple(VersionedIdentifier.PACKET_CODEC.collect(PacketCodecs.toList(64)), SelectKnownPacksC2SPacket::knownPacks, SelectKnownPacksC2SPacket::new); public SelectKnownPacksC2SPacket(List<VersionedIdentifier> list) {
/*    */     this.knownPacks = list;
/*    */   } public void apply(ServerConfigurationPacketListener serverConfigurationPacketListener) {
/* 24 */     serverConfigurationPacketListener.onSelectKnownPacks(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/c2s/config/SelectKnownPacksC2SPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/config/SelectKnownPacksC2SPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/c2s/config/SelectKnownPacksC2SPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/config/SelectKnownPacksC2SPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/c2s/config/SelectKnownPacksC2SPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/c2s/config/SelectKnownPacksC2SPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public List<VersionedIdentifier> knownPacks() {
/*    */     return this.knownPacks;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\config\SelectKnownPacksC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */