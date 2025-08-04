/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import io.netty.buffer.Unpooled;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.world.chunk.ChunkSection;
/*    */ import net.minecraft.world.chunk.WorldChunk;
/*    */ 
/*    */ public final class ChunkBiomeDataS2CPacket extends Record implements Packet<ClientPlayPacketListener> {
/*    */   private final List<Serialized> chunkBiomeData;
/*    */   public static final PacketCodec<PacketByteBuf, ChunkBiomeDataS2CPacket> CODEC = Packet.createCodec(ChunkBiomeDataS2CPacket::write, ChunkBiomeDataS2CPacket::new);
/*    */   private static final int MAX_SIZE = 2097152;
/*    */   
/*    */   private ChunkBiomeDataS2CPacket(PacketByteBuf buf) {
/* 23 */     this(buf.readList(Serialized::new));
/*    */   }
/*    */   
/*    */   public static ChunkBiomeDataS2CPacket create(List<WorldChunk> chunks) {
/* 27 */     return new ChunkBiomeDataS2CPacket(chunks.stream().map(Serialized::new).toList());
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 31 */     buf.writeCollection(this.chunkBiomeData, (bufx, data) -> data.write(bufx));
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<ChunkBiomeDataS2CPacket> getPacketType() {
/* 36 */     return PlayPackets.CHUNKS_BIOMES; }
/*    */   public ChunkBiomeDataS2CPacket(List<Serialized> list) { this.chunkBiomeData = list; }
/*    */   public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/ChunkBiomeDataS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/ChunkBiomeDataS2CPacket; }
/*    */   public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/ChunkBiomeDataS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/ChunkBiomeDataS2CPacket; }
/* 40 */   public void apply(ClientPlayPacketListener clientPlayPacketListener) { clientPlayPacketListener.onChunkBiomeData(this); } public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/ChunkBiomeDataS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/ChunkBiomeDataS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   } public List<Serialized> chunkBiomeData() {
/*    */     return this.chunkBiomeData;
/*    */   } public static final class Serialized extends Record { private final ChunkPos pos; private final byte[] buffer; public Serialized(WorldChunk chunk) {
/* 45 */       this(chunk.getPos(), new byte[getTotalPacketSize(chunk)]);
/* 46 */       write(new PacketByteBuf(toWritingBuf()), chunk);
/*    */     }
/*    */     
/*    */     public Serialized(PacketByteBuf buf) {
/* 50 */       this(buf.readChunkPos(), buf.readByteArray(2097152)); } public Serialized(ChunkPos chunkPos, byte[] bs) {
/*    */       this.pos = chunkPos;
/*    */       this.buffer = bs;
/*    */     } private static int getTotalPacketSize(WorldChunk chunk) {
/* 54 */       int i = 0;
/*    */       
/* 56 */       for (ChunkSection chunkSection : chunk.getSectionArray()) {
/* 57 */         i += chunkSection.getBiomeContainer().getPacketSize();
/*    */       }
/*    */       
/* 60 */       return i;
/*    */     }
/*    */     
/*    */     public PacketByteBuf toReadingBuf() {
/* 64 */       return new PacketByteBuf(Unpooled.wrappedBuffer(this.buffer));
/*    */     }
/*    */     
/*    */     private ByteBuf toWritingBuf() {
/* 68 */       ByteBuf byteBuf = Unpooled.wrappedBuffer(this.buffer);
/* 69 */       byteBuf.writerIndex(0);
/* 70 */       return byteBuf;
/*    */     }
/*    */     
/*    */     public static void write(PacketByteBuf buf, WorldChunk chunk) {
/* 74 */       for (ChunkSection chunkSection : chunk.getSectionArray()) {
/* 75 */         chunkSection.getBiomeContainer().writePacket(buf);
/*    */       }
/*    */       
/* 78 */       if (buf.writerIndex() != buf.capacity()) {
/* 79 */         throw new IllegalStateException("Didn't fill biome buffer: expected " + buf.capacity() + " bytes, got " + buf.writerIndex());
/*    */       }
/*    */     }
/*    */     
/*    */     public void write(PacketByteBuf buf) {
/* 84 */       buf.writeChunkPos(this.pos);
/* 85 */       buf.writeByteArray(this.buffer);
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/ChunkBiomeDataS2CPacket$Serialized;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/ChunkBiomeDataS2CPacket$Serialized;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/ChunkBiomeDataS2CPacket$Serialized;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/ChunkBiomeDataS2CPacket$Serialized;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/ChunkBiomeDataS2CPacket$Serialized;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/ChunkBiomeDataS2CPacket$Serialized;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public ChunkPos pos() {
/*    */       return this.pos;
/*    */     }
/*    */     
/*    */     public byte[] buffer() {
/*    */       return this.buffer;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\ChunkBiomeDataS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */