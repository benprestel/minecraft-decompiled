/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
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
/*    */ 
/*    */ public class PlaySoundS2CPacket
/*    */   implements Packet<ClientPlayPacketListener>
/*    */ {
/*    */   public static final PacketCodec<RegistryByteBuf, PlaySoundS2CPacket> CODEC = Packet.createCodec(PlaySoundS2CPacket::write, PlaySoundS2CPacket::new);
/*    */   public static final float COORDINATE_SCALE = 8.0F;
/*    */   private final RegistryEntry<SoundEvent> sound;
/*    */   private final SoundCategory category;
/*    */   private final int fixedX;
/*    */   
/*    */   public PlaySoundS2CPacket(RegistryEntry<SoundEvent> sound, SoundCategory category, double x, double y, double z, float volume, float pitch, long seed) {
/* 26 */     this.sound = sound;
/* 27 */     this.category = category;
/* 28 */     this.fixedX = (int)(x * 8.0D);
/* 29 */     this.fixedY = (int)(y * 8.0D);
/* 30 */     this.fixedZ = (int)(z * 8.0D);
/* 31 */     this.volume = volume;
/* 32 */     this.pitch = pitch;
/* 33 */     this.seed = seed;
/*    */   }
/*    */   private final int fixedY; private final int fixedZ; private final float volume; private final float pitch; private final long seed;
/*    */   private PlaySoundS2CPacket(RegistryByteBuf buf) {
/* 37 */     this.sound = (RegistryEntry<SoundEvent>)SoundEvent.ENTRY_PACKET_CODEC.decode(buf);
/* 38 */     this.category = (SoundCategory)buf.readEnumConstant(SoundCategory.class);
/* 39 */     this.fixedX = buf.readInt();
/* 40 */     this.fixedY = buf.readInt();
/* 41 */     this.fixedZ = buf.readInt();
/* 42 */     this.volume = buf.readFloat();
/* 43 */     this.pitch = buf.readFloat();
/* 44 */     this.seed = buf.readLong();
/*    */   }
/*    */   
/*    */   private void write(RegistryByteBuf buf) {
/* 48 */     SoundEvent.ENTRY_PACKET_CODEC.encode(buf, this.sound);
/* 49 */     buf.writeEnumConstant((Enum)this.category);
/* 50 */     buf.writeInt(this.fixedX);
/* 51 */     buf.writeInt(this.fixedY);
/* 52 */     buf.writeInt(this.fixedZ);
/* 53 */     buf.writeFloat(this.volume);
/* 54 */     buf.writeFloat(this.pitch);
/* 55 */     buf.writeLong(this.seed);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<PlaySoundS2CPacket> getPacketType() {
/* 60 */     return PlayPackets.SOUND;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 64 */     clientPlayPacketListener.onPlaySound(this);
/*    */   }
/*    */   
/*    */   public RegistryEntry<SoundEvent> getSound() {
/* 68 */     return this.sound;
/*    */   }
/*    */   
/*    */   public SoundCategory getCategory() {
/* 72 */     return this.category;
/*    */   }
/*    */   
/*    */   public double getX() {
/* 76 */     return (this.fixedX / 8.0F);
/*    */   }
/*    */   
/*    */   public double getY() {
/* 80 */     return (this.fixedY / 8.0F);
/*    */   }
/*    */   
/*    */   public double getZ() {
/* 84 */     return (this.fixedZ / 8.0F);
/*    */   }
/*    */   
/*    */   public float getVolume() {
/* 88 */     return this.volume;
/*    */   }
/*    */   
/*    */   public float getPitch() {
/* 92 */     return this.pitch;
/*    */   }
/*    */   
/*    */   public long getSeed() {
/* 96 */     return this.seed;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\PlaySoundS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */