/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.util.Identifier;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ public class StopSoundS2CPacket
/*    */   implements Packet<ClientPlayPacketListener>
/*    */ {
/*    */   public static final PacketCodec<PacketByteBuf, StopSoundS2CPacket> CODEC = Packet.createCodec(StopSoundS2CPacket::write, StopSoundS2CPacket::new);
/*    */   private static final int CATEGORY_MASK = 1;
/*    */   
/*    */   public StopSoundS2CPacket(@Nullable Identifier soundId, @Nullable SoundCategory category) {
/* 23 */     this.soundId = soundId;
/* 24 */     this.category = category;
/*    */   } private static final int SOUND_ID_MASK = 2; @Nullable
/*    */   private final Identifier soundId; @Nullable
/*    */   private final SoundCategory category; private StopSoundS2CPacket(PacketByteBuf buf) {
/* 28 */     int i = buf.readByte();
/* 29 */     if ((i & 0x1) > 0) {
/* 30 */       this.category = (SoundCategory)buf.readEnumConstant(SoundCategory.class);
/*    */     } else {
/* 32 */       this.category = null;
/*    */     } 
/*    */     
/* 35 */     if ((i & 0x2) > 0) {
/* 36 */       this.soundId = buf.readIdentifier();
/*    */     } else {
/* 38 */       this.soundId = null;
/*    */     } 
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 43 */     if (this.category != null) {
/* 44 */       if (this.soundId != null) {
/* 45 */         buf.writeByte(3);
/* 46 */         buf.writeEnumConstant((Enum)this.category);
/* 47 */         buf.writeIdentifier(this.soundId);
/*    */       } else {
/* 49 */         buf.writeByte(1);
/* 50 */         buf.writeEnumConstant((Enum)this.category);
/*    */       } 
/* 52 */     } else if (this.soundId != null) {
/* 53 */       buf.writeByte(2);
/* 54 */       buf.writeIdentifier(this.soundId);
/*    */     } else {
/* 56 */       buf.writeByte(0);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<StopSoundS2CPacket> getPacketType() {
/* 62 */     return PlayPackets.STOP_SOUND;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 66 */     clientPlayPacketListener.onStopSound(this);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public Identifier getSoundId() {
/* 71 */     return this.soundId;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public SoundCategory getCategory() {
/* 76 */     return this.category;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\StopSoundS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */