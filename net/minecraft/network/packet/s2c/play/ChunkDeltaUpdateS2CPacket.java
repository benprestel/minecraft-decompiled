/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.shorts.ShortIterator;
/*    */ import it.unimi.dsi.fastutil.shorts.ShortSet;
/*    */ import java.util.function.BiConsumer;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.ChunkSectionPos;
/*    */ import net.minecraft.world.chunk.ChunkSection;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ChunkDeltaUpdateS2CPacket
/*    */   implements Packet<ClientPlayPacketListener>
/*    */ {
/*    */   public static final PacketCodec<PacketByteBuf, ChunkDeltaUpdateS2CPacket> CODEC = Packet.createCodec(ChunkDeltaUpdateS2CPacket::write, ChunkDeltaUpdateS2CPacket::new);
/*    */   private static final int field_33341 = 12;
/*    */   private final ChunkSectionPos sectionPos;
/*    */   private final short[] positions;
/*    */   private final BlockState[] blockStates;
/*    */   
/*    */   public ChunkDeltaUpdateS2CPacket(ChunkSectionPos sectionPos, ShortSet positions, ChunkSection section) {
/* 36 */     this.sectionPos = sectionPos;
/* 37 */     int i = positions.size();
/* 38 */     this.positions = new short[i];
/* 39 */     this.blockStates = new BlockState[i];
/* 40 */     int j = 0;
/*    */     
/* 42 */     for (ShortIterator<Short> shortIterator = positions.iterator(); shortIterator.hasNext(); ) { short s = ((Short)shortIterator.next()).shortValue();
/*    */       
/* 44 */       this.positions[j] = s;
/* 45 */       this.blockStates[j] = section.getBlockState(ChunkSectionPos.unpackLocalX(s), ChunkSectionPos.unpackLocalY(s), ChunkSectionPos.unpackLocalZ(s));
/*    */       j++; }
/*    */   
/*    */   }
/*    */   private ChunkDeltaUpdateS2CPacket(PacketByteBuf buf) {
/* 50 */     this.sectionPos = ChunkSectionPos.from(buf.readLong());
/* 51 */     int i = buf.readVarInt();
/* 52 */     this.positions = new short[i];
/* 53 */     this.blockStates = new BlockState[i];
/*    */     
/* 55 */     for (int j = 0; j < i; j++) {
/* 56 */       long l = buf.readVarLong();
/* 57 */       this.positions[j] = (short)(int)(l & 0xFFFL);
/* 58 */       this.blockStates[j] = (BlockState)Block.STATE_IDS.get((int)(l >>> 12L));
/*    */     } 
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 63 */     buf.writeLong(this.sectionPos.asLong());
/* 64 */     buf.writeVarInt(this.positions.length);
/*    */     
/* 66 */     for (int i = 0; i < this.positions.length; i++) {
/* 67 */       buf.writeVarLong(Block.getRawIdFromState(this.blockStates[i]) << 12L | this.positions[i]);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<ChunkDeltaUpdateS2CPacket> getPacketType() {
/* 73 */     return PlayPackets.SECTION_BLOCKS_UPDATE;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 77 */     clientPlayPacketListener.onChunkDeltaUpdate(this);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void visitUpdates(BiConsumer<BlockPos, BlockState> visitor) {
/* 84 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*    */     
/* 86 */     for (int i = 0; i < this.positions.length; i++) {
/* 87 */       short s = this.positions[i];
/* 88 */       mutable.set(this.sectionPos.unpackBlockX(s), this.sectionPos.unpackBlockY(s), this.sectionPos.unpackBlockZ(s));
/* 89 */       visitor.accept(mutable, this.blockStates[i]);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\ChunkDeltaUpdateS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */