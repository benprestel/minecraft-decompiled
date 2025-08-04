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
/*     */ public class RotateAndMoveRelative
/*     */   extends EntityS2CPacket
/*     */ {
/*     */   public static final PacketCodec<PacketByteBuf, RotateAndMoveRelative> CODEC = Packet.createCodec(RotateAndMoveRelative::write, RotateAndMoveRelative::read);
/*     */   
/*     */   public RotateAndMoveRelative(int entityId, short deltaX, short deltaY, short deltaZ, byte yaw, byte pitch, boolean onGround) {
/* 153 */     super(entityId, deltaX, deltaY, deltaZ, yaw, pitch, onGround, true, true);
/*     */   }
/*     */   
/*     */   private static RotateAndMoveRelative read(PacketByteBuf buf) {
/* 157 */     int i = buf.readVarInt();
/* 158 */     short s = buf.readShort();
/* 159 */     short t = buf.readShort();
/* 160 */     short u = buf.readShort();
/* 161 */     byte b = buf.readByte();
/* 162 */     byte c = buf.readByte();
/* 163 */     boolean bl = buf.readBoolean();
/* 164 */     return new RotateAndMoveRelative(i, s, t, u, b, c, bl);
/*     */   }
/*     */   
/*     */   private void write(PacketByteBuf buf) {
/* 168 */     buf.writeVarInt(this.id);
/* 169 */     buf.writeShort(this.deltaX);
/* 170 */     buf.writeShort(this.deltaY);
/* 171 */     buf.writeShort(this.deltaZ);
/* 172 */     buf.writeByte(this.yaw);
/* 173 */     buf.writeByte(this.pitch);
/* 174 */     buf.writeBoolean(this.onGround);
/*     */   }
/*     */ 
/*     */   
/*     */   public PacketType<RotateAndMoveRelative> getPacketType() {
/* 179 */     return PlayPackets.MOVE_ENTITY_POS_ROT;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\EntityS2CPacket$RotateAndMoveRelative.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */