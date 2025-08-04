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
/*    */ public class ChunkRenderDistanceCenterS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, ChunkRenderDistanceCenterS2CPacket> CODEC = Packet.createCodec(ChunkRenderDistanceCenterS2CPacket::write, ChunkRenderDistanceCenterS2CPacket::new);
/*    */   private final int chunkX;
/*    */   private final int chunkZ;
/*    */   
/*    */   public ChunkRenderDistanceCenterS2CPacket(int x, int z) {
/* 18 */     this.chunkX = x;
/* 19 */     this.chunkZ = z;
/*    */   }
/*    */   
/*    */   private ChunkRenderDistanceCenterS2CPacket(PacketByteBuf buf) {
/* 23 */     this.chunkX = buf.readVarInt();
/* 24 */     this.chunkZ = buf.readVarInt();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 28 */     buf.writeVarInt(this.chunkX);
/* 29 */     buf.writeVarInt(this.chunkZ);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<ChunkRenderDistanceCenterS2CPacket> getPacketType() {
/* 34 */     return PlayPackets.SET_CHUNK_CACHE_CENTER;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 38 */     clientPlayPacketListener.onChunkRenderDistanceCenter(this);
/*    */   }
/*    */   
/*    */   public int getChunkX() {
/* 42 */     return this.chunkX;
/*    */   }
/*    */   
/*    */   public int getChunkZ() {
/* 46 */     return this.chunkZ;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\ChunkRenderDistanceCenterS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */