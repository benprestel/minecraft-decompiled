/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ 
/*    */ public class PlaySoundFromEntityS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<RegistryByteBuf, PlaySoundFromEntityS2CPacket> CODEC = Packet.createCodec(PlaySoundFromEntityS2CPacket::write, PlaySoundFromEntityS2CPacket::new);
/*    */   private final RegistryEntry<SoundEvent> sound;
/*    */   private final SoundCategory category;
/*    */   private final int entityId;
/*    */   private final float volume;
/*    */   private final float pitch;
/*    */   private final long seed;
/*    */   
/*    */   public PlaySoundFromEntityS2CPacket(RegistryEntry<SoundEvent> sound, SoundCategory category, Entity entity, float volume, float pitch, long seed) {
/* 26 */     this.sound = sound;
/* 27 */     this.category = category;
/* 28 */     this.entityId = entity.getId();
/* 29 */     this.volume = volume;
/* 30 */     this.pitch = pitch;
/* 31 */     this.seed = seed;
/*    */   }
/*    */   
/*    */   private PlaySoundFromEntityS2CPacket(RegistryByteBuf buf) {
/* 35 */     this.sound = (RegistryEntry<SoundEvent>)SoundEvent.ENTRY_PACKET_CODEC.decode(buf);
/* 36 */     this.category = (SoundCategory)buf.readEnumConstant(SoundCategory.class);
/* 37 */     this.entityId = buf.readVarInt();
/* 38 */     this.volume = buf.readFloat();
/* 39 */     this.pitch = buf.readFloat();
/* 40 */     this.seed = buf.readLong();
/*    */   }
/*    */   
/*    */   private void write(RegistryByteBuf buf) {
/* 44 */     SoundEvent.ENTRY_PACKET_CODEC.encode(buf, this.sound);
/* 45 */     buf.writeEnumConstant((Enum)this.category);
/* 46 */     buf.writeVarInt(this.entityId);
/* 47 */     buf.writeFloat(this.volume);
/* 48 */     buf.writeFloat(this.pitch);
/* 49 */     buf.writeLong(this.seed);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<PlaySoundFromEntityS2CPacket> getPacketType() {
/* 54 */     return PlayPackets.SOUND_ENTITY;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 58 */     clientPlayPacketListener.onPlaySoundFromEntity(this);
/*    */   }
/*    */   
/*    */   public RegistryEntry<SoundEvent> getSound() {
/* 62 */     return this.sound;
/*    */   }
/*    */   
/*    */   public SoundCategory getCategory() {
/* 66 */     return this.category;
/*    */   }
/*    */   
/*    */   public int getEntityId() {
/* 70 */     return this.entityId;
/*    */   }
/*    */   
/*    */   public float getVolume() {
/* 74 */     return this.volume;
/*    */   }
/*    */   
/*    */   public float getPitch() {
/* 78 */     return this.pitch;
/*    */   }
/*    */   
/*    */   public long getSeed() {
/* 82 */     return this.seed;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\PlaySoundFromEntityS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */