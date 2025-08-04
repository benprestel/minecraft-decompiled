/*    */ package net.minecraft.network.packet.c2s.play;
/*    */ 
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ public class TeleportConfirmC2SPacket implements Packet<ServerPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, TeleportConfirmC2SPacket> CODEC = Packet.createCodec(TeleportConfirmC2SPacket::write, TeleportConfirmC2SPacket::new);
/*    */   private final int teleportId;
/*    */   
/*    */   public TeleportConfirmC2SPacket(int teleportId) {
/* 17 */     this.teleportId = teleportId;
/*    */   }
/*    */   
/*    */   private TeleportConfirmC2SPacket(PacketByteBuf buf) {
/* 21 */     this.teleportId = buf.readVarInt();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 25 */     buf.writeVarInt(this.teleportId);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<TeleportConfirmC2SPacket> getPacketType() {
/* 30 */     return PlayPackets.ACCEPT_TELEPORTATION;
/*    */   }
/*    */   
/*    */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 34 */     serverPlayPacketListener.onTeleportConfirm(this);
/*    */   }
/*    */   
/*    */   public int getTeleportId() {
/* 38 */     return this.teleportId;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\TeleportConfirmC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */