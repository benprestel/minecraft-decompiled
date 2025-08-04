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
/*    */ 
/*    */ public class ExperienceBarUpdateS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, ExperienceBarUpdateS2CPacket> CODEC = Packet.createCodec(ExperienceBarUpdateS2CPacket::write, ExperienceBarUpdateS2CPacket::new);
/*    */   private final float barProgress;
/*    */   private final int experienceLevel;
/*    */   private final int experience;
/*    */   
/*    */   public ExperienceBarUpdateS2CPacket(float barProgress, int experienceLevel, int experience) {
/* 19 */     this.barProgress = barProgress;
/* 20 */     this.experienceLevel = experienceLevel;
/* 21 */     this.experience = experience;
/*    */   }
/*    */   
/*    */   private ExperienceBarUpdateS2CPacket(PacketByteBuf buf) {
/* 25 */     this.barProgress = buf.readFloat();
/* 26 */     this.experience = buf.readVarInt();
/* 27 */     this.experienceLevel = buf.readVarInt();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 31 */     buf.writeFloat(this.barProgress);
/* 32 */     buf.writeVarInt(this.experience);
/* 33 */     buf.writeVarInt(this.experienceLevel);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<ExperienceBarUpdateS2CPacket> getPacketType() {
/* 38 */     return PlayPackets.SET_EXPERIENCE;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 42 */     clientPlayPacketListener.onExperienceBarUpdate(this);
/*    */   }
/*    */   
/*    */   public float getBarProgress() {
/* 46 */     return this.barProgress;
/*    */   }
/*    */   
/*    */   public int getExperienceLevel() {
/* 50 */     return this.experienceLevel;
/*    */   }
/*    */   
/*    */   public int getExperience() {
/* 54 */     return this.experience;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\ExperienceBarUpdateS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */