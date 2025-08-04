/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import com.google.common.collect.Lists;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.BitSet;
/*    */ import java.util.List;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.codec.PacketEncoder;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.util.math.ChunkSectionPos;
/*    */ import net.minecraft.world.LightType;
/*    */ import net.minecraft.world.chunk.ChunkNibbleArray;
/*    */ import net.minecraft.world.chunk.light.LightingProvider;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ public class LightData
/*    */ {
/*    */   private static final PacketCodec<ByteBuf, byte[]> CODEC = PacketCodecs.byteArray(2048);
/*    */   private final BitSet initedSky;
/*    */   private final BitSet initedBlock;
/*    */   
/*    */   public LightData(ChunkPos pos, LightingProvider lightProvider, @Nullable BitSet skyBits, @Nullable BitSet blockBits) {
/* 27 */     this.initedSky = new BitSet();
/* 28 */     this.initedBlock = new BitSet();
/* 29 */     this.uninitedSky = new BitSet();
/* 30 */     this.uninitedBlock = new BitSet();
/* 31 */     this.skyNibbles = Lists.newArrayList();
/* 32 */     this.blockNibbles = Lists.newArrayList();
/*    */     
/* 34 */     for (int i = 0; i < lightProvider.getHeight(); i++) {
/* 35 */       if (skyBits == null || skyBits.get(i)) {
/* 36 */         putChunk(pos, lightProvider, LightType.SKY, i, this.initedSky, this.uninitedSky, this.skyNibbles);
/*    */       }
/*    */       
/* 39 */       if (blockBits == null || blockBits.get(i))
/* 40 */         putChunk(pos, lightProvider, LightType.BLOCK, i, this.initedBlock, this.uninitedBlock, this.blockNibbles); 
/*    */     } 
/*    */   }
/*    */   private final BitSet uninitedSky; private final BitSet uninitedBlock; private final List<byte[]> skyNibbles; private final List<byte[]> blockNibbles;
/*    */   
/*    */   public LightData(PacketByteBuf buf, int x, int y) {
/* 46 */     this.initedSky = buf.readBitSet();
/* 47 */     this.initedBlock = buf.readBitSet();
/* 48 */     this.uninitedSky = buf.readBitSet();
/* 49 */     this.uninitedBlock = buf.readBitSet();
/* 50 */     this.skyNibbles = buf.readList((PacketDecoder)CODEC);
/* 51 */     this.blockNibbles = buf.readList((PacketDecoder)CODEC);
/*    */   }
/*    */   
/*    */   public void write(PacketByteBuf buf) {
/* 55 */     buf.writeBitSet(this.initedSky);
/* 56 */     buf.writeBitSet(this.initedBlock);
/* 57 */     buf.writeBitSet(this.uninitedSky);
/* 58 */     buf.writeBitSet(this.uninitedBlock);
/* 59 */     buf.writeCollection(this.skyNibbles, (PacketEncoder)CODEC);
/* 60 */     buf.writeCollection(this.blockNibbles, (PacketEncoder)CODEC);
/*    */   }
/*    */   
/*    */   private void putChunk(ChunkPos pos, LightingProvider lightProvider, LightType type, int y, BitSet initialized, BitSet uninitialized, List<byte[]> nibbles) {
/* 64 */     ChunkNibbleArray chunkNibbleArray = lightProvider.get(type).getLightSection(ChunkSectionPos.from(pos, lightProvider.getBottomY() + y));
/* 65 */     if (chunkNibbleArray != null) {
/* 66 */       if (chunkNibbleArray.isUninitialized()) {
/* 67 */         uninitialized.set(y);
/*    */       } else {
/* 69 */         initialized.set(y);
/* 70 */         nibbles.add(chunkNibbleArray.copy().asByteArray());
/*    */       } 
/*    */     }
/*    */   }
/*    */   
/*    */   public BitSet getInitedSky() {
/* 76 */     return this.initedSky;
/*    */   }
/*    */   
/*    */   public BitSet getUninitedSky() {
/* 80 */     return this.uninitedSky;
/*    */   }
/*    */   
/*    */   public List<byte[]> getSkyNibbles() {
/* 84 */     return this.skyNibbles;
/*    */   }
/*    */   
/*    */   public BitSet getInitedBlock() {
/* 88 */     return this.initedBlock;
/*    */   }
/*    */   
/*    */   public BitSet getUninitedBlock() {
/* 92 */     return this.uninitedBlock;
/*    */   }
/*    */   
/*    */   public List<byte[]> getBlockNibbles() {
/* 96 */     return this.blockNibbles;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\LightData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */