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
/*    */ public class ChunkLoadDistanceS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, ChunkLoadDistanceS2CPacket> CODEC = Packet.createCodec(ChunkLoadDistanceS2CPacket::write, ChunkLoadDistanceS2CPacket::new);
/*    */   private final int distance;
/*    */   
/*    */   public ChunkLoadDistanceS2CPacket(int distance) {
/* 17 */     this.distance = distance;
/*    */   }
/*    */   
/*    */   private ChunkLoadDistanceS2CPacket(PacketByteBuf buf) {
/* 21 */     this.distance = buf.readVarInt();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 25 */     buf.writeVarInt(this.distance);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<ChunkLoadDistanceS2CPacket> getPacketType() {
/* 30 */     return PlayPackets.SET_CHUNK_CACHE_RADIUS;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 34 */     clientPlayPacketListener.onChunkLoadDistance(this);
/*    */   }
/*    */   
/*    */   public int getDistance() {
/* 38 */     return this.distance;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\ChunkLoadDistanceS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */