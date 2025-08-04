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
/*     */ public class MoveRelative
/*     */   extends EntityS2CPacket
/*     */ {
/*     */   public static final PacketCodec<PacketByteBuf, MoveRelative> CODEC = Packet.createCodec(MoveRelative::write, MoveRelative::read);
/*     */   
/*     */   public MoveRelative(int entityId, short deltaX, short deltaY, short deltaZ, boolean onGround) {
/*  93 */     super(entityId, deltaX, deltaY, deltaZ, (byte)0, (byte)0, onGround, false, true);
/*     */   }
/*     */   
/*     */   private static MoveRelative read(PacketByteBuf buf) {
/*  97 */     int i = buf.readVarInt();
/*  98 */     short s = buf.readShort();
/*  99 */     short t = buf.readShort();
/* 100 */     short u = buf.readShort();
/* 101 */     boolean bl = buf.readBoolean();
/* 102 */     return new MoveRelative(i, s, t, u, bl);
/*     */   }
/*     */   
/*     */   private void write(PacketByteBuf buf) {
/* 106 */     buf.writeVarInt(this.id);
/* 107 */     buf.writeShort(this.deltaX);
/* 108 */     buf.writeShort(this.deltaY);
/* 109 */     buf.writeShort(this.deltaZ);
/* 110 */     buf.writeBoolean(this.onGround);
/*     */   }
/*     */ 
/*     */   
/*     */   public PacketType<MoveRelative> getPacketType() {
/* 115 */     return PlayPackets.MOVE_ENTITY_POS;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\EntityS2CPacket$MoveRelative.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */