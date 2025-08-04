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
/*    */ public class CloseHandledScreenC2SPacket implements Packet<ServerPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, CloseHandledScreenC2SPacket> CODEC = Packet.createCodec(CloseHandledScreenC2SPacket::write, CloseHandledScreenC2SPacket::new);
/*    */   private final int syncId;
/*    */   
/*    */   public CloseHandledScreenC2SPacket(int syncId) {
/* 17 */     this.syncId = syncId;
/*    */   }
/*    */   
/*    */   private CloseHandledScreenC2SPacket(PacketByteBuf buf) {
/* 21 */     this.syncId = buf.readSyncId();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 25 */     buf.writeSyncId(this.syncId);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<CloseHandledScreenC2SPacket> getPacketType() {
/* 30 */     return PlayPackets.CONTAINER_CLOSE_C2S;
/*    */   }
/*    */   
/*    */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 34 */     serverPlayPacketListener.onCloseHandledScreen(this);
/*    */   }
/*    */   
/*    */   public int getSyncId() {
/* 38 */     return this.syncId;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\CloseHandledScreenC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */