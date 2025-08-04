/*     */ package net.minecraft.network.packet.c2s.play;
/*     */ 
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.listener.PacketListener;
/*     */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.PacketType;
/*     */ import net.minecraft.network.packet.PlayPackets;
/*     */ import net.minecraft.util.math.Vec3d;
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
/*     */ public class Full
/*     */   extends PlayerMoveC2SPacket
/*     */ {
/*     */   public static final PacketCodec<PacketByteBuf, Full> CODEC = Packet.createCodec(Full::write, Full::read);
/*     */   
/*     */   public Full(Vec3d pos, float yaw, float pitch, boolean onGround, boolean horizontalCollision) {
/* 108 */     super(pos.x, pos.y, pos.z, yaw, pitch, onGround, horizontalCollision, true, true);
/*     */   }
/*     */   
/*     */   public Full(double x, double y, double z, float yaw, float pitch, boolean onGround, boolean horizontalCollision) {
/* 112 */     super(x, y, z, yaw, pitch, onGround, horizontalCollision, true, true);
/*     */   }
/*     */   
/*     */   private static Full read(PacketByteBuf buf) {
/* 116 */     double d = buf.readDouble();
/* 117 */     double e = buf.readDouble();
/* 118 */     double f = buf.readDouble();
/* 119 */     float g = buf.readFloat();
/* 120 */     float h = buf.readFloat();
/* 121 */     short s = buf.readUnsignedByte();
/* 122 */     boolean bl = PlayerMoveC2SPacket.changePosition(s);
/* 123 */     boolean bl2 = PlayerMoveC2SPacket.changeLook(s);
/* 124 */     return new Full(d, e, f, g, h, bl, bl2);
/*     */   }
/*     */   
/*     */   private void write(PacketByteBuf buf) {
/* 128 */     buf.writeDouble(this.x);
/* 129 */     buf.writeDouble(this.y);
/* 130 */     buf.writeDouble(this.z);
/* 131 */     buf.writeFloat(this.yaw);
/* 132 */     buf.writeFloat(this.pitch);
/* 133 */     buf.writeByte(PlayerMoveC2SPacket.toFlag(this.onGround, this.horizontalCollision));
/*     */   }
/*     */ 
/*     */   
/*     */   public PacketType<Full> getPacketType() {
/* 138 */     return PlayPackets.MOVE_PLAYER_POS_ROT;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\PlayerMoveC2SPacket$Full.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */