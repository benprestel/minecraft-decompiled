/*     */ package net.minecraft.util.math;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.Spliterators;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.stream.IntStream;
/*     */ import java.util.stream.Stream;
/*     */ import java.util.stream.StreamSupport;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.world.chunk.ChunkGenerationSteps;
/*     */ import net.minecraft.world.chunk.ChunkStatus;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ChunkPos
/*     */ {
/*     */   public static final Codec<ChunkPos> CODEC;
/*     */   
/*     */   public static final PacketCodec<ByteBuf, ChunkPos> PACKET_CODEC = new PacketCodec<ByteBuf, ChunkPos>()
/*     */     {
/*     */       public ChunkPos decode(ByteBuf byteBuf) {
/*  31 */         return PacketByteBuf.readChunkPos(byteBuf);
/*     */       }
/*     */       
/*     */       public void encode(ByteBuf byteBuf, ChunkPos chunkPos) {
/*  35 */         PacketByteBuf.writeChunkPos(byteBuf, chunkPos);
/*     */       }
/*     */     };
/*     */ 
/*     */   
/*     */   private static final int field_36299 = 1056;
/*     */   
/*     */   public static final long MARKER = toLong(1875066, 1875066);
/*     */   
/*     */   private static final int field_54976 = (32 + ChunkGenerationSteps.GENERATION.get(ChunkStatus.FULL).accumulatedDependencies().size() + 1) * 2;
/*     */   
/*     */   public static final int MAX_COORDINATE = ChunkSectionPos.getSectionCoord(BlockPos.MAX_XZ) - field_54976;
/*     */   
/*     */   public static final ChunkPos ORIGIN = new ChunkPos(0, 0);
/*     */   
/*     */   private static final long field_30953 = 32L;
/*     */   private static final long field_30954 = 4294967295L;
/*     */   private static final int field_30955 = 5;
/*     */   public static final int field_38224 = 32;
/*     */   private static final int field_30956 = 31;
/*     */   public static final int field_38225 = 31;
/*     */   public final int x;
/*     */   public final int z;
/*     */   private static final int field_30957 = 1664525;
/*     */   private static final int field_30958 = 1013904223;
/*     */   private static final int field_30959 = -559038737;
/*     */   
/*     */   public ChunkPos(int x, int z) {
/*  63 */     this.x = x;
/*  64 */     this.z = z;
/*     */   }
/*     */   
/*     */   public ChunkPos(BlockPos pos) {
/*  68 */     this.x = ChunkSectionPos.getSectionCoord(pos.getX());
/*  69 */     this.z = ChunkSectionPos.getSectionCoord(pos.getZ());
/*     */   }
/*     */   
/*     */   public ChunkPos(long pos) {
/*  73 */     this.x = (int)pos;
/*  74 */     this.z = (int)(pos >> 32L);
/*     */   }
/*     */   
/*     */   public static ChunkPos fromRegion(int x, int z) {
/*  78 */     return new ChunkPos(x << 5, z << 5);
/*     */   }
/*     */   
/*     */   public static ChunkPos fromRegionCenter(int x, int z) {
/*  82 */     return new ChunkPos((x << 5) + 31, (z << 5) + 31);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long toLong() {
/*  91 */     return toLong(this.x, this.z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long toLong(int chunkX, int chunkZ) {
/* 102 */     return chunkX & 0xFFFFFFFFL | (chunkZ & 0xFFFFFFFFL) << 32L;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long toLong(BlockPos pos) {
/* 111 */     return toLong(ChunkSectionPos.getSectionCoord(pos.getX()), ChunkSectionPos.getSectionCoord(pos.getZ()));
/*     */   }
/*     */   
/*     */   public static int getPackedX(long pos) {
/* 115 */     return (int)(pos & 0xFFFFFFFFL);
/*     */   }
/*     */   
/*     */   public static int getPackedZ(long pos) {
/* 119 */     return (int)(pos >>> 32L & 0xFFFFFFFFL);
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 123 */     return hashCode(this.x, this.z);
/*     */   }
/*     */   
/*     */   public static int hashCode(int x, int z) {
/* 127 */     int i = 1664525 * x + 1013904223;
/* 128 */     int j = 1664525 * (z ^ 0xDEADBEEF) + 1013904223;
/* 129 */     return i ^ j;
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 133 */     if (this == o) {
/* 134 */       return true;
/*     */     }
/* 136 */     if (o instanceof ChunkPos) { ChunkPos chunkPos = (ChunkPos)o; return (this.x == chunkPos.x && this.z == chunkPos.z); }  return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCenterX() {
/* 141 */     return getOffsetX(8);
/*     */   }
/*     */   
/*     */   public int getCenterZ() {
/* 145 */     return getOffsetZ(8);
/*     */   }
/*     */   
/*     */   public int getStartX() {
/* 149 */     return ChunkSectionPos.getBlockCoord(this.x);
/*     */   }
/*     */   
/*     */   public int getStartZ() {
/* 153 */     return ChunkSectionPos.getBlockCoord(this.z);
/*     */   }
/*     */   
/*     */   public int getEndX() {
/* 157 */     return getOffsetX(15);
/*     */   }
/*     */   
/*     */   public int getEndZ() {
/* 161 */     return getOffsetZ(15);
/*     */   }
/*     */   
/*     */   public int getRegionX() {
/* 165 */     return this.x >> 5;
/*     */   }
/*     */   
/*     */   public int getRegionZ() {
/* 169 */     return this.z >> 5;
/*     */   }
/*     */   
/*     */   public int getRegionRelativeX() {
/* 173 */     return this.x & 0x1F;
/*     */   }
/*     */   
/*     */   public int getRegionRelativeZ() {
/* 177 */     return this.z & 0x1F;
/*     */   }
/*     */   
/*     */   public BlockPos getBlockPos(int offsetX, int y, int offsetZ) {
/* 181 */     return new BlockPos(getOffsetX(offsetX), y, getOffsetZ(offsetZ));
/*     */   }
/*     */   
/*     */   public int getOffsetX(int offset) {
/* 185 */     return ChunkSectionPos.getOffsetPos(this.x, offset);
/*     */   }
/*     */   
/*     */   public int getOffsetZ(int offset) {
/* 189 */     return ChunkSectionPos.getOffsetPos(this.z, offset);
/*     */   }
/*     */   
/*     */   public BlockPos getCenterAtY(int y) {
/* 193 */     return new BlockPos(getCenterX(), y, getCenterZ());
/*     */   }
/*     */   
/*     */   public String toString() {
/* 197 */     return "[" + this.x + ", " + this.z + "]";
/*     */   }
/*     */   
/*     */   public BlockPos getStartPos() {
/* 201 */     return new BlockPos(getStartX(), 0, getStartZ());
/*     */   }
/*     */   
/*     */   public int getChebyshevDistance(ChunkPos pos) {
/* 205 */     return getChebyshevDistance(pos.x, pos.z);
/*     */   }
/*     */   
/*     */   public int getChebyshevDistance(int x, int z) {
/* 209 */     return Math.max(Math.abs(this.x - x), Math.abs(this.z - z));
/*     */   }
/*     */   
/*     */   public int getSquaredDistance(ChunkPos pos) {
/* 213 */     return getSquaredDistance(pos.x, pos.z);
/*     */   }
/*     */   
/*     */   public int getSquaredDistance(long pos) {
/* 217 */     return getSquaredDistance(getPackedX(pos), getPackedZ(pos));
/*     */   }
/*     */   
/*     */   private int getSquaredDistance(int x, int z) {
/* 221 */     int i = x - this.x;
/* 222 */     int j = z - this.z;
/* 223 */     return i * i + j * j;
/*     */   }
/*     */   
/*     */   public static Stream<ChunkPos> stream(ChunkPos center, int radius) {
/* 227 */     return stream(new ChunkPos(center.x - radius, center.z - radius), new ChunkPos(center.x + radius, center.z + radius));
/*     */   }
/*     */   
/*     */   public static Stream<ChunkPos> stream(ChunkPos pos1, ChunkPos pos2) {
/* 231 */     int i = Math.abs(pos1.x - pos2.x) + 1;
/* 232 */     int j = Math.abs(pos1.z - pos2.z) + 1;
/* 233 */     int k = (pos1.x < pos2.x) ? 1 : -1;
/* 234 */     int l = (pos1.z < pos2.z) ? 1 : -1;
/* 235 */     return StreamSupport.stream(new Spliterators.AbstractSpliterator<ChunkPos>((i * j), 64, pos1, pos2, l, k) {
/*     */           @Nullable
/*     */           private ChunkPos position;
/*     */           
/*     */           public boolean tryAdvance(Consumer<? super ChunkPos> consumer) {
/* 240 */             if (this.position == null) {
/* 241 */               this.position = this.field_18680;
/*     */             } else {
/* 243 */               int i = this.position.x;
/* 244 */               int j = this.position.z;
/* 245 */               if (i == this.field_18681.x) {
/* 246 */                 if (j == this.field_18681.z) {
/* 247 */                   return false;
/*     */                 }
/*     */                 
/* 250 */                 this.position = new ChunkPos(this.field_18680.x, j + this.field_18682);
/*     */               } else {
/* 252 */                 this.position = new ChunkPos(i + this.field_18683, j);
/*     */               } 
/*     */             } 
/*     */             
/* 256 */             consumer.accept(this.position);
/* 257 */             return true;
/*     */           }
/*     */         }false);
/*     */   }
/*     */   
/*     */   static {
/*     */     CODEC = Codec.INT_STREAM.comapFlatMap(stream -> Util.decodeFixedLengthArray(stream, 2).map(()), chunkPos -> IntStream.of(new int[] { chunkPos.x, chunkPos.z })).stable();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\ChunkPos.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */