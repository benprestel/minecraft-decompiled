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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PositionAndOnGround
/*     */   extends PlayerMoveC2SPacket
/*     */ {
/*     */   public static final PacketCodec<PacketByteBuf, PositionAndOnGround> CODEC = Packet.createCodec(PositionAndOnGround::write, PositionAndOnGround::read);
/*     */   
/*     */   public PositionAndOnGround(Vec3d pos, boolean onGround, boolean horizontalCollision) {
/* 204 */     super(pos.x, pos.y, pos.z, 0.0F, 0.0F, onGround, horizontalCollision, true, false);
/*     */   }
/*     */   
/*     */   public PositionAndOnGround(double x, double y, double z, boolean onGround, boolean horizontalCollision) {
/* 208 */     super(x, y, z, 0.0F, 0.0F, onGround, horizontalCollision, true, false);
/*     */   }
/*     */   
/*     */   private static PositionAndOnGround read(PacketByteBuf buf) {
/* 212 */     double d = buf.readDouble();
/* 213 */     double e = buf.readDouble();
/* 214 */     double f = buf.readDouble();
/* 215 */     short s = buf.readUnsignedByte();
/* 216 */     boolean bl = PlayerMoveC2SPacket.changePosition(s);
/* 217 */     boolean bl2 = PlayerMoveC2SPacket.changeLook(s);
/* 218 */     return new PositionAndOnGround(d, e, f, bl, bl2);
/*     */   }
/*     */   
/*     */   private void write(PacketByteBuf buf) {
/* 222 */     buf.writeDouble(this.x);
/* 223 */     buf.writeDouble(this.y);
/* 224 */     buf.writeDouble(this.z);
/* 225 */     buf.writeByte(PlayerMoveC2SPacket.toFlag(this.onGround, this.horizontalCollision));
/*     */   }
/*     */ 
/*     */   
/*     */   public PacketType<PositionAndOnGround> getPacketType() {
/* 230 */     return PlayPackets.MOVE_PLAYER_POS;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\PlayerMoveC2SPacket$PositionAndOnGround.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */