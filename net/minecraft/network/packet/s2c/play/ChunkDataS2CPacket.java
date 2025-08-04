/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import java.util.BitSet;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.world.chunk.WorldChunk;
/*    */ import net.minecraft.world.chunk.light.LightingProvider;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class ChunkDataS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<RegistryByteBuf, ChunkDataS2CPacket> CODEC = Packet.createCodec(ChunkDataS2CPacket::write, ChunkDataS2CPacket::new);
/*    */   private final int chunkX;
/*    */   
/*    */   public ChunkDataS2CPacket(WorldChunk chunk, LightingProvider lightProvider, @Nullable BitSet skyBits, @Nullable BitSet blockBits) {
/* 23 */     ChunkPos chunkPos = chunk.getPos();
/* 24 */     this.chunkX = chunkPos.x;
/* 25 */     this.chunkZ = chunkPos.z;
/* 26 */     this.chunkData = new ChunkData(chunk);
/* 27 */     this.lightData = new LightData(chunkPos, lightProvider, skyBits, blockBits);
/*    */   }
/*    */   private final int chunkZ; private final ChunkData chunkData; private final LightData lightData;
/*    */   private ChunkDataS2CPacket(RegistryByteBuf buf) {
/* 31 */     this.chunkX = buf.readInt();
/* 32 */     this.chunkZ = buf.readInt();
/* 33 */     this.chunkData = new ChunkData(buf, this.chunkX, this.chunkZ);
/* 34 */     this.lightData = new LightData((PacketByteBuf)buf, this.chunkX, this.chunkZ);
/*    */   }
/*    */   
/*    */   private void write(RegistryByteBuf buf) {
/* 38 */     buf.writeInt(this.chunkX);
/* 39 */     buf.writeInt(this.chunkZ);
/* 40 */     this.chunkData.write(buf);
/* 41 */     this.lightData.write((PacketByteBuf)buf);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<ChunkDataS2CPacket> getPacketType() {
/* 46 */     return PlayPackets.LEVEL_CHUNK_WITH_LIGHT;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 50 */     clientPlayPacketListener.onChunkData(this);
/*    */   }
/*    */   
/*    */   public int getChunkX() {
/* 54 */     return this.chunkX;
/*    */   }
/*    */   
/*    */   public int getChunkZ() {
/* 58 */     return this.chunkZ;
/*    */   }
/*    */   
/*    */   public ChunkData getChunkData() {
/* 62 */     return this.chunkData;
/*    */   }
/*    */   
/*    */   public LightData getLightData() {
/* 66 */     return this.lightData;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\ChunkDataS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */