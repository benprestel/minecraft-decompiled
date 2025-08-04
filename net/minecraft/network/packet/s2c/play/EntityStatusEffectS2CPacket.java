/*     */ package net.minecraft.network.packet.s2c.play;
/*     */ 
/*     */ import net.minecraft.entity.effect.StatusEffect;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketDecoder;
/*     */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*     */ import net.minecraft.network.listener.PacketListener;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.PacketType;
/*     */ import net.minecraft.network.packet.PlayPackets;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ 
/*     */ public class EntityStatusEffectS2CPacket implements Packet<ClientPlayPacketListener> {
/*     */   public static final PacketCodec<RegistryByteBuf, EntityStatusEffectS2CPacket> CODEC = Packet.createCodec(EntityStatusEffectS2CPacket::write, EntityStatusEffectS2CPacket::new);
/*     */   private static final int AMBIENT_MASK = 1;
/*     */   private static final int SHOW_PARTICLES_MASK = 2;
/*     */   private static final int SHOW_ICON_MASK = 4;
/*     */   private static final int KEEP_FADING_MASK = 8;
/*     */   private final int entityId;
/*     */   private final RegistryEntry<StatusEffect> effectId;
/*     */   private final int amplifier;
/*     */   private final int duration;
/*     */   private final byte flags;
/*     */   
/*     */   public EntityStatusEffectS2CPacket(int entityId, StatusEffectInstance effect, boolean keepFading) {
/*  28 */     this.entityId = entityId;
/*  29 */     this.effectId = effect.getEffectType();
/*  30 */     this.amplifier = effect.getAmplifier();
/*  31 */     this.duration = effect.getDuration();
/*  32 */     byte b = 0;
/*  33 */     if (effect.isAmbient()) {
/*  34 */       b = (byte)(b | 0x1);
/*     */     }
/*     */     
/*  37 */     if (effect.shouldShowParticles()) {
/*  38 */       b = (byte)(b | 0x2);
/*     */     }
/*     */     
/*  41 */     if (effect.shouldShowIcon()) {
/*  42 */       b = (byte)(b | 0x4);
/*     */     }
/*     */     
/*  45 */     if (keepFading) {
/*  46 */       b = (byte)(b | 0x8);
/*     */     }
/*     */     
/*  49 */     this.flags = b;
/*     */   }
/*     */   
/*     */   private EntityStatusEffectS2CPacket(RegistryByteBuf buf) {
/*  53 */     this.entityId = buf.readVarInt();
/*  54 */     this.effectId = (RegistryEntry<StatusEffect>)StatusEffect.ENTRY_PACKET_CODEC.decode(buf);
/*  55 */     this.amplifier = buf.readVarInt();
/*  56 */     this.duration = buf.readVarInt();
/*  57 */     this.flags = buf.readByte();
/*     */   }
/*     */   
/*     */   private void write(RegistryByteBuf buf) {
/*  61 */     buf.writeVarInt(this.entityId);
/*  62 */     StatusEffect.ENTRY_PACKET_CODEC.encode(buf, this.effectId);
/*  63 */     buf.writeVarInt(this.amplifier);
/*  64 */     buf.writeVarInt(this.duration);
/*  65 */     buf.writeByte(this.flags);
/*     */   }
/*     */ 
/*     */   
/*     */   public PacketType<EntityStatusEffectS2CPacket> getPacketType() {
/*  70 */     return PlayPackets.UPDATE_MOB_EFFECT;
/*     */   }
/*     */   
/*     */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/*  74 */     clientPlayPacketListener.onEntityStatusEffect(this);
/*     */   }
/*     */   
/*     */   public int getEntityId() {
/*  78 */     return this.entityId;
/*     */   }
/*     */   
/*     */   public RegistryEntry<StatusEffect> getEffectId() {
/*  82 */     return this.effectId;
/*     */   }
/*     */   
/*     */   public int getAmplifier() {
/*  86 */     return this.amplifier;
/*     */   }
/*     */   
/*     */   public int getDuration() {
/*  90 */     return this.duration;
/*     */   }
/*     */   
/*     */   public boolean shouldShowParticles() {
/*  94 */     return ((this.flags & 0x2) != 0);
/*     */   }
/*     */   
/*     */   public boolean isAmbient() {
/*  98 */     return ((this.flags & 0x1) != 0);
/*     */   }
/*     */   
/*     */   public boolean shouldShowIcon() {
/* 102 */     return ((this.flags & 0x4) != 0);
/*     */   }
/*     */   
/*     */   public boolean keepFading() {
/* 106 */     return ((this.flags & 0x8) != 0);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\EntityStatusEffectS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */