/*    */ package net.minecraft.network.packet.c2s.play;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.entity.effect.StatusEffect;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class UpdateBeaconC2SPacket
/*    */   extends Record
/*    */   implements Packet<ServerPlayPacketListener>
/*    */ {
/*    */   private final Optional<RegistryEntry<StatusEffect>> primary;
/*    */   private final Optional<RegistryEntry<StatusEffect>> secondary;
/*    */   
/*    */   public PacketType<UpdateBeaconC2SPacket> getPacketType() {
/* 26 */     return PlayPackets.SET_BEACON; } public static final PacketCodec<RegistryByteBuf, UpdateBeaconC2SPacket> CODEC = PacketCodec.tuple(StatusEffect.ENTRY_PACKET_CODEC.collect(PacketCodecs::optional), UpdateBeaconC2SPacket::primary, StatusEffect.ENTRY_PACKET_CODEC.collect(PacketCodecs::optional), UpdateBeaconC2SPacket::secondary, UpdateBeaconC2SPacket::new); public UpdateBeaconC2SPacket(Optional<RegistryEntry<StatusEffect>> primaryEffectId, Optional<RegistryEntry<StatusEffect>> secondaryEffectId) {
/*    */     this.primary = primaryEffectId;
/*    */     this.secondary = secondaryEffectId;
/*    */   } public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 30 */     serverPlayPacketListener.onUpdateBeacon(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/c2s/play/UpdateBeaconC2SPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/play/UpdateBeaconC2SPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/c2s/play/UpdateBeaconC2SPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/play/UpdateBeaconC2SPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/c2s/play/UpdateBeaconC2SPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/c2s/play/UpdateBeaconC2SPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Optional<RegistryEntry<StatusEffect>> primary() {
/*    */     return this.primary;
/*    */   }
/*    */   
/*    */   public Optional<RegistryEntry<StatusEffect>> secondary() {
/*    */     return this.secondary;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\UpdateBeaconC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */