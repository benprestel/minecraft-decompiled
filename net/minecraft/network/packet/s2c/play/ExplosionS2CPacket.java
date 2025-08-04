/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleTypes;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class ExplosionS2CPacket
/*    */   extends Record
/*    */   implements Packet<ClientPlayPacketListener>
/*    */ {
/*    */   private final Vec3d center;
/*    */   private final Optional<Vec3d> playerKnockback;
/*    */   private final ParticleEffect explosionParticle;
/*    */   private final RegistryEntry<SoundEvent> explosionSound;
/*    */   public static final PacketCodec<RegistryByteBuf, ExplosionS2CPacket> CODEC = PacketCodec.tuple(Vec3d.PACKET_CODEC, ExplosionS2CPacket::center, Vec3d.PACKET_CODEC.collect(PacketCodecs::optional), ExplosionS2CPacket::playerKnockback, ParticleTypes.PACKET_CODEC, ExplosionS2CPacket::explosionParticle, SoundEvent.ENTRY_PACKET_CODEC, ExplosionS2CPacket::explosionSound, ExplosionS2CPacket::new);
/*    */   
/*    */   public ExplosionS2CPacket(Vec3d vec3d, Optional<Vec3d> optional, ParticleEffect particleEffect, RegistryEntry<SoundEvent> registryEntry) {
/*    */     this.center = vec3d;
/*    */     this.playerKnockback = optional;
/*    */     this.explosionParticle = particleEffect;
/*    */     this.explosionSound = registryEntry;
/*    */   }
/*    */   
/*    */   public PacketType<ExplosionS2CPacket> getPacketType() {
/* 42 */     return PlayPackets.EXPLODE;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 46 */     clientPlayPacketListener.onExplosion(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/ExplosionS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/ExplosionS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/ExplosionS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/ExplosionS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/ExplosionS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/ExplosionS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Vec3d center() {
/*    */     return this.center;
/*    */   }
/*    */   
/*    */   public Optional<Vec3d> playerKnockback() {
/*    */     return this.playerKnockback;
/*    */   }
/*    */   
/*    */   public ParticleEffect explosionParticle() {
/*    */     return this.explosionParticle;
/*    */   }
/*    */   
/*    */   public RegistryEntry<SoundEvent> explosionSound() {
/*    */     return this.explosionSound;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\ExplosionS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */