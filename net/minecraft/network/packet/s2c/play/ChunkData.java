/*     */ package net.minecraft.network.packet.s2c.play;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import io.netty.buffer.Unpooled;
/*     */ import java.util.EnumMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.BlockEntityType;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.network.codec.PacketDecoder;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.chunk.ChunkSection;
/*     */ import net.minecraft.world.chunk.WorldChunk;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class ChunkData {
/*     */   private static final PacketCodec<ByteBuf, Map<Heightmap.Type, long[]>> HEIGHTMAPS_PACKET_CODEC = PacketCodecs.map(size -> new EnumMap<>(Heightmap.Type.class), Heightmap.Type.PACKET_CODEC, PacketCodecs.LONG_ARRAY);
/*     */   private static final int MAX_SECTIONS_DATA_SIZE = 2097152;
/*     */   private final Map<Heightmap.Type, long[]> heightmap;
/*     */   private final byte[] sectionsData;
/*     */   private final List<BlockEntityData> blockEntities;
/*     */   
/*     */   public ChunkData(WorldChunk chunk) {
/*  37 */     this
/*     */ 
/*     */       
/*  40 */       .heightmap = (Map<Heightmap.Type, long[]>)chunk.getHeightmaps().stream().filter(entry -> ((Heightmap.Type)entry.getKey()).shouldSendToClient()).collect(Collectors.toMap(Map.Entry::getKey, entry -> (long[])((Heightmap)entry.getValue()).asLongArray().clone()));
/*  41 */     this.sectionsData = new byte[getSectionsPacketSize(chunk)];
/*  42 */     writeSections(new PacketByteBuf(getWritableSectionsDataBuf()), chunk);
/*  43 */     this.blockEntities = Lists.newArrayList();
/*     */     
/*  45 */     for (Map.Entry<BlockPos, BlockEntity> entry : (Iterable<Map.Entry<BlockPos, BlockEntity>>)chunk.getBlockEntities().entrySet()) {
/*  46 */       this.blockEntities.add(BlockEntityData.of(entry.getValue()));
/*     */     }
/*     */   }
/*     */   
/*     */   public ChunkData(RegistryByteBuf buf, int x, int z) {
/*  51 */     this.heightmap = (Map<Heightmap.Type, long[]>)HEIGHTMAPS_PACKET_CODEC.decode(buf);
/*  52 */     int i = buf.readVarInt();
/*  53 */     if (i > 2097152) {
/*  54 */       throw new RuntimeException("Chunk Packet trying to allocate too much memory on read.");
/*     */     }
/*  56 */     this.sectionsData = new byte[i];
/*  57 */     buf.readBytes(this.sectionsData);
/*  58 */     this.blockEntities = (List<BlockEntityData>)BlockEntityData.LIST_PACKET_CODEC.decode(buf);
/*     */   }
/*     */ 
/*     */   
/*     */   public void write(RegistryByteBuf buf) {
/*  63 */     HEIGHTMAPS_PACKET_CODEC.encode(buf, this.heightmap);
/*  64 */     buf.writeVarInt(this.sectionsData.length);
/*  65 */     buf.writeBytes(this.sectionsData);
/*  66 */     BlockEntityData.LIST_PACKET_CODEC.encode(buf, this.blockEntities);
/*     */   }
/*     */   
/*     */   private static int getSectionsPacketSize(WorldChunk chunk) {
/*  70 */     int i = 0;
/*     */     
/*  72 */     for (ChunkSection chunkSection : chunk.getSectionArray()) {
/*  73 */       i += chunkSection.getPacketSize();
/*     */     }
/*     */     
/*  76 */     return i;
/*     */   }
/*     */   
/*     */   private ByteBuf getWritableSectionsDataBuf() {
/*  80 */     ByteBuf byteBuf = Unpooled.wrappedBuffer(this.sectionsData);
/*  81 */     byteBuf.writerIndex(0);
/*  82 */     return byteBuf;
/*     */   }
/*     */   
/*     */   public static void writeSections(PacketByteBuf buf, WorldChunk chunk) {
/*  86 */     for (ChunkSection chunkSection : chunk.getSectionArray()) {
/*  87 */       chunkSection.toPacket(buf);
/*     */     }
/*     */     
/*  90 */     if (buf.writerIndex() != buf.capacity()) {
/*  91 */       throw new IllegalStateException("Didn't fill chunk buffer: expected " + buf.capacity() + " bytes, got " + buf.writerIndex());
/*     */     }
/*     */   }
/*     */   
/*     */   public Consumer<BlockEntityVisitor> getBlockEntities(int x, int z) {
/*  96 */     return visitor -> iterateBlockEntities(visitor, i, j);
/*     */   }
/*     */   
/*     */   private void iterateBlockEntities(BlockEntityVisitor consumer, int x, int z) {
/* 100 */     int i = 16 * x;
/* 101 */     int j = 16 * z;
/* 102 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */     
/* 104 */     for (BlockEntityData blockEntityData : this.blockEntities) {
/* 105 */       int k = i + ChunkSectionPos.getLocalCoord(blockEntityData.localXz >> 4);
/* 106 */       int l = j + ChunkSectionPos.getLocalCoord(blockEntityData.localXz);
/* 107 */       mutable.set(k, blockEntityData.y, l);
/* 108 */       consumer.accept((BlockPos)mutable, blockEntityData.type, blockEntityData.nbt);
/*     */     } 
/*     */   }
/*     */   
/*     */   public PacketByteBuf getSectionsDataBuf() {
/* 113 */     return new PacketByteBuf(Unpooled.wrappedBuffer(this.sectionsData));
/*     */   }
/*     */   
/*     */   public Map<Heightmap.Type, long[]> getHeightmap() {
/* 117 */     return this.heightmap;
/*     */   }
/*     */ 
/*     */   
/*     */   private static class BlockEntityData
/*     */   {
/*     */     public static final PacketCodec<RegistryByteBuf, BlockEntityData> PACKET_CODEC = PacketCodec.of(BlockEntityData::write, BlockEntityData::new);
/*     */     public static final PacketCodec<RegistryByteBuf, List<BlockEntityData>> LIST_PACKET_CODEC = PACKET_CODEC.collect(PacketCodecs.toList());
/*     */     final int localXz;
/*     */     final int y;
/*     */     final BlockEntityType<?> type;
/*     */     @Nullable
/*     */     final NbtCompound nbt;
/*     */     
/*     */     private BlockEntityData(int localXz, int y, BlockEntityType<?> type, @Nullable NbtCompound nbt) {
/* 132 */       this.localXz = localXz;
/* 133 */       this.y = y;
/* 134 */       this.type = type;
/* 135 */       this.nbt = nbt;
/*     */     }
/*     */     
/*     */     private BlockEntityData(RegistryByteBuf buf) {
/* 139 */       this.localXz = buf.readByte();
/* 140 */       this.y = buf.readShort();
/* 141 */       this.type = (BlockEntityType)PacketCodecs.registryValue(RegistryKeys.BLOCK_ENTITY_TYPE).decode(buf);
/* 142 */       this.nbt = buf.readNbt();
/*     */     }
/*     */     
/*     */     private void write(RegistryByteBuf buf) {
/* 146 */       buf.writeByte(this.localXz);
/* 147 */       buf.writeShort(this.y);
/* 148 */       PacketCodecs.registryValue(RegistryKeys.BLOCK_ENTITY_TYPE).encode(buf, this.type);
/* 149 */       buf.writeNbt((NbtElement)this.nbt);
/*     */     }
/*     */     
/*     */     static BlockEntityData of(BlockEntity blockEntity) {
/* 153 */       NbtCompound nbtCompound = blockEntity.toInitialChunkDataNbt((RegistryWrapper.WrapperLookup)blockEntity.getWorld().getRegistryManager());
/* 154 */       BlockPos blockPos = blockEntity.getPos();
/* 155 */       int i = ChunkSectionPos.getLocalCoord(blockPos.getX()) << 4 | ChunkSectionPos.getLocalCoord(blockPos.getZ());
/* 156 */       return new BlockEntityData(i, blockPos.getY(), blockEntity.getType(), nbtCompound.isEmpty() ? null : nbtCompound);
/*     */     }
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface BlockEntityVisitor {
/*     */     void accept(BlockPos param1BlockPos, BlockEntityType<?> param1BlockEntityType, @Nullable NbtCompound param1NbtCompound);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\ChunkData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */