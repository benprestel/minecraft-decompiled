/*     */ package net.minecraft.network.packet.s2c.play;
/*     */ 
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*     */ import net.minecraft.network.listener.PacketListener;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.PacketType;
/*     */ import net.minecraft.network.packet.PlayPackets;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Rotate
/*     */   extends EntityS2CPacket
/*     */ {
/*     */   public static final PacketCodec<PacketByteBuf, Rotate> CODEC = Packet.createCodec(Rotate::write, Rotate::read);
/*     */   
/*     */   public Rotate(int entityId, byte yaw, byte pitch, boolean onGround) {
/* 123 */     super(entityId, (short)0, (short)0, (short)0, yaw, pitch, onGround, true, false);
/*     */   }
/*     */   
/*     */   private static Rotate read(PacketByteBuf buf) {
/* 127 */     int i = buf.readVarInt();
/* 128 */     byte b = buf.readByte();
/* 129 */     byte c = buf.readByte();
/* 130 */     boolean bl = buf.readBoolean();
/* 131 */     return new Rotate(i, b, c, bl);
/*     */   }
/*     */   
/*     */   private void write(PacketByteBuf buf) {
/* 135 */     buf.writeVarInt(this.id);
/* 136 */     buf.writeByte(this.yaw);
/* 137 */     buf.writeByte(this.pitch);
/* 138 */     buf.writeBoolean(this.onGround);
/*     */   }
/*     */ 
/*     */   
/*     */   public PacketType<Rotate> getPacketType() {
/* 143 */     return PlayPackets.MOVE_ENTITY_ROT;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\EntityS2CPacket$Rotate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */