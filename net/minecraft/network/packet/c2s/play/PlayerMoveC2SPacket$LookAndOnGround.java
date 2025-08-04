/*     */ package net.minecraft.network.packet.c2s.play;
/*     */ 
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.listener.PacketListener;
/*     */ import net.minecraft.network.listener.ServerPlayPacketListener;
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
/*     */ public class LookAndOnGround
/*     */   extends PlayerMoveC2SPacket
/*     */ {
/*     */   public static final PacketCodec<PacketByteBuf, LookAndOnGround> CODEC = Packet.createCodec(LookAndOnGround::write, LookAndOnGround::read);
/*     */   
/*     */   public LookAndOnGround(float yaw, float pitch, boolean onGround, boolean horizontalCollision) {
/* 148 */     super(0.0D, 0.0D, 0.0D, yaw, pitch, onGround, horizontalCollision, false, true);
/*     */   }
/*     */   
/*     */   private static LookAndOnGround read(PacketByteBuf buf) {
/* 152 */     float f = buf.readFloat();
/* 153 */     float g = buf.readFloat();
/* 154 */     short s = buf.readUnsignedByte();
/* 155 */     boolean bl = PlayerMoveC2SPacket.changePosition(s);
/* 156 */     boolean bl2 = PlayerMoveC2SPacket.changeLook(s);
/* 157 */     return new LookAndOnGround(f, g, bl, bl2);
/*     */   }
/*     */   
/*     */   private void write(PacketByteBuf buf) {
/* 161 */     buf.writeFloat(this.yaw);
/* 162 */     buf.writeFloat(this.pitch);
/* 163 */     buf.writeByte(PlayerMoveC2SPacket.toFlag(this.onGround, this.horizontalCollision));
/*     */   }
/*     */ 
/*     */   
/*     */   public PacketType<LookAndOnGround> getPacketType() {
/* 168 */     return PlayPackets.MOVE_PLAYER_ROT;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\PlayerMoveC2SPacket$LookAndOnGround.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */