/*     */ package net.minecraft.util.math;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.longs.LongConsumer;
/*     */ import java.util.Spliterators;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.stream.Stream;
/*     */ import java.util.stream.StreamSupport;
/*     */ import net.minecraft.util.CuboidBlockIterator;
/*     */ import net.minecraft.world.chunk.Chunk;
/*     */ import net.minecraft.world.entity.EntityLike;
/*     */ 
/*     */ public class ChunkSectionPos extends Vec3i {
/*     */   public static final int field_33096 = 4;
/*     */   public static final int field_33097 = 16;
/*     */   public static final int field_33100 = 15;
/*     */   public static final int field_33098 = 8;
/*     */   public static final int field_33099 = 15;
/*     */   private static final int field_33101 = 22;
/*     */   private static final int field_33102 = 20;
/*     */   private static final int field_33103 = 22;
/*     */   private static final long field_33104 = 4194303L;
/*     */   private static final long field_33105 = 1048575L;
/*     */   private static final long field_33106 = 4194303L;
/*     */   private static final int field_33107 = 0;
/*     */   private static final int field_33108 = 20;
/*     */   private static final int field_33109 = 42;
/*     */   private static final int field_33110 = 8;
/*     */   private static final int field_33111 = 0;
/*     */   private static final int field_33112 = 4;
/*     */   
/*     */   ChunkSectionPos(int i, int j, int k) {
/*  32 */     super(i, j, k);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ChunkSectionPos from(int x, int y, int z) {
/*  39 */     return new ChunkSectionPos(x, y, z);
/*     */   }
/*     */   
/*     */   public static ChunkSectionPos from(BlockPos pos) {
/*  43 */     return new ChunkSectionPos(getSectionCoord(pos.getX()), getSectionCoord(pos.getY()), getSectionCoord(pos.getZ()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ChunkSectionPos from(ChunkPos chunkPos, int y) {
/*  50 */     return new ChunkSectionPos(chunkPos.x, y, chunkPos.z);
/*     */   }
/*     */   
/*     */   public static ChunkSectionPos from(EntityLike entity) {
/*  54 */     return from(entity.getBlockPos());
/*     */   }
/*     */   
/*     */   public static ChunkSectionPos from(Position pos) {
/*  58 */     return new ChunkSectionPos(getSectionCoordFloored(pos.getX()), getSectionCoordFloored(pos.getY()), getSectionCoordFloored(pos.getZ()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ChunkSectionPos from(long packed) {
/*  66 */     return new ChunkSectionPos(unpackX(packed), unpackY(packed), unpackZ(packed));
/*     */   }
/*     */   
/*     */   public static ChunkSectionPos from(Chunk chunk) {
/*  70 */     return from(chunk.getPos(), chunk.getBottomSectionCoord());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long offset(long packed, Direction direction) {
/*  78 */     return offset(packed, direction.getOffsetX(), direction.getOffsetY(), direction.getOffsetZ());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long offset(long packed, int x, int y, int z) {
/*  86 */     return asLong(unpackX(packed) + x, unpackY(packed) + y, unpackZ(packed) + z);
/*     */   }
/*     */   
/*     */   public static int getSectionCoord(double coord) {
/*  90 */     return getSectionCoord(MathHelper.floor(coord));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getSectionCoord(int coord) {
/*  99 */     return coord >> 4;
/*     */   }
/*     */   
/*     */   public static int getSectionCoordFloored(double coord) {
/* 103 */     return MathHelper.floor(coord) >> 4;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getLocalCoord(int coord) {
/* 110 */     return coord & 0xF;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static short packLocal(BlockPos pos) {
/* 118 */     int i = getLocalCoord(pos.getX());
/* 119 */     int j = getLocalCoord(pos.getY());
/* 120 */     int k = getLocalCoord(pos.getZ());
/* 121 */     return (short)(i << 8 | k << 4 | j << 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int unpackLocalX(short packedLocalPos) {
/* 129 */     return packedLocalPos >>> 8 & 0xF;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int unpackLocalY(short packedLocalPos) {
/* 137 */     return packedLocalPos >>> 0 & 0xF;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int unpackLocalZ(short packedLocalPos) {
/* 145 */     return packedLocalPos >>> 4 & 0xF;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int unpackBlockX(short packedLocalPos) {
/* 153 */     return getMinX() + unpackLocalX(packedLocalPos);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int unpackBlockY(short packedLocalPos) {
/* 161 */     return getMinY() + unpackLocalY(packedLocalPos);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int unpackBlockZ(short packedLocalPos) {
/* 169 */     return getMinZ() + unpackLocalZ(packedLocalPos);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BlockPos unpackBlockPos(short packedLocalPos) {
/* 177 */     return new BlockPos(unpackBlockX(packedLocalPos), unpackBlockY(packedLocalPos), unpackBlockZ(packedLocalPos));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getBlockCoord(int sectionCoord) {
/* 185 */     return sectionCoord << 4;
/*     */   }
/*     */   
/*     */   public static int getOffsetPos(int chunkCoord, int offset) {
/* 189 */     return getBlockCoord(chunkCoord) + offset;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int unpackX(long packed) {
/* 197 */     return (int)(packed << 0L >> 42L);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int unpackY(long packed) {
/* 205 */     return (int)(packed << 44L >> 44L);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int unpackZ(long packed) {
/* 213 */     return (int)(packed << 22L >> 42L);
/*     */   }
/*     */   
/*     */   public int getSectionX() {
/* 217 */     return getX();
/*     */   }
/*     */   
/*     */   public int getSectionY() {
/* 221 */     return getY();
/*     */   }
/*     */   
/*     */   public int getSectionZ() {
/* 225 */     return getZ();
/*     */   }
/*     */   
/*     */   public int getMinX() {
/* 229 */     return getBlockCoord(getSectionX());
/*     */   }
/*     */   
/*     */   public int getMinY() {
/* 233 */     return getBlockCoord(getSectionY());
/*     */   }
/*     */   
/*     */   public int getMinZ() {
/* 237 */     return getBlockCoord(getSectionZ());
/*     */   }
/*     */   
/*     */   public int getMaxX() {
/* 241 */     return getOffsetPos(getSectionX(), 15);
/*     */   }
/*     */   
/*     */   public int getMaxY() {
/* 245 */     return getOffsetPos(getSectionY(), 15);
/*     */   }
/*     */   
/*     */   public int getMaxZ() {
/* 249 */     return getOffsetPos(getSectionZ(), 15);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long fromBlockPos(long blockPos) {
/* 258 */     return asLong(
/* 259 */         getSectionCoord(BlockPos.unpackLongX(blockPos)), getSectionCoord(BlockPos.unpackLongY(blockPos)), getSectionCoord(BlockPos.unpackLongZ(blockPos)));
/*     */   }
/*     */ 
/*     */   
/*     */   public static long withZeroY(int x, int z) {
/* 264 */     return withZeroY(asLong(x, 0, z));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long withZeroY(long pos) {
/* 273 */     return pos & 0xFFFFFFFFFFF00000L;
/*     */   }
/*     */   
/*     */   public static long toChunkPos(long sectionPos) {
/* 277 */     return ChunkPos.toLong(unpackX(sectionPos), unpackZ(sectionPos));
/*     */   }
/*     */   
/*     */   public BlockPos getMinPos() {
/* 281 */     return new BlockPos(getBlockCoord(getSectionX()), getBlockCoord(getSectionY()), getBlockCoord(getSectionZ()));
/*     */   }
/*     */   
/*     */   public BlockPos getCenterPos() {
/* 285 */     int i = 8;
/* 286 */     return getMinPos().add(8, 8, 8);
/*     */   }
/*     */   
/*     */   public ChunkPos toChunkPos() {
/* 290 */     return new ChunkPos(getSectionX(), getSectionZ());
/*     */   }
/*     */   
/*     */   public static long toLong(BlockPos pos) {
/* 294 */     return asLong(getSectionCoord(pos.getX()), getSectionCoord(pos.getY()), getSectionCoord(pos.getZ()));
/*     */   }
/*     */   
/*     */   public static long asLong(int x, int y, int z) {
/* 298 */     long l = 0L;
/* 299 */     l |= (x & 0x3FFFFFL) << 42L;
/* 300 */     l |= (y & 0xFFFFFL) << 0L;
/* 301 */     l |= (z & 0x3FFFFFL) << 20L; return l;
/*     */   }
/*     */   
/*     */   public long asLong() {
/* 305 */     return asLong(getSectionX(), getSectionY(), getSectionZ());
/*     */   }
/*     */   
/*     */   public ChunkSectionPos add(int i, int j, int k) {
/* 309 */     return (i == 0 && j == 0 && k == 0) ? this : new ChunkSectionPos(getSectionX() + i, getSectionY() + j, getSectionZ() + k);
/*     */   }
/*     */   
/*     */   public Stream<BlockPos> streamBlocks() {
/* 313 */     return BlockPos.stream(getMinX(), getMinY(), getMinZ(), getMaxX(), getMaxY(), getMaxZ());
/*     */   }
/*     */   
/*     */   public static Stream<ChunkSectionPos> stream(ChunkSectionPos center, int radius) {
/* 317 */     int i = center.getSectionX();
/* 318 */     int j = center.getSectionY();
/* 319 */     int k = center.getSectionZ();
/* 320 */     return stream(i - radius, j - radius, k - radius, i + radius, j + radius, k + radius);
/*     */   }
/*     */   
/*     */   public static Stream<ChunkSectionPos> stream(ChunkPos center, int radius, int minY, int maxY) {
/* 324 */     int i = center.x;
/* 325 */     int j = center.z;
/* 326 */     return stream(i - radius, minY, j - radius, i + radius, maxY, j + radius);
/*     */   }
/*     */   
/*     */   public static Stream<ChunkSectionPos> stream(int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
/* 330 */     return StreamSupport.stream(new Spliterators.AbstractSpliterator<ChunkSectionPos>(((maxX - minX + 1) * (maxY - minY + 1) * (maxZ - minZ + 1)), 64, minX, minY, minZ, maxX, maxY, maxZ) { final CuboidBlockIterator iterator = new CuboidBlockIterator(this.field_19264, this.field_19265, this.field_19266, this.field_19267, this.field_19268, this.field_19269);
/*     */ 
/*     */           
/*     */           public boolean tryAdvance(Consumer<? super ChunkSectionPos> consumer) {
/* 334 */             if (this.iterator.step()) {
/* 335 */               consumer.accept(new ChunkSectionPos(this.iterator.getX(), this.iterator.getY(), this.iterator.getZ()));
/* 336 */               return true;
/*     */             } 
/* 338 */             return false;
/*     */           } }
/*     */         false);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void forEachChunkSectionAround(BlockPos pos, LongConsumer consumer) {
/* 345 */     forEachChunkSectionAround(pos.getX(), pos.getY(), pos.getZ(), consumer);
/*     */   }
/*     */   
/*     */   public static void forEachChunkSectionAround(long pos, LongConsumer consumer) {
/* 349 */     forEachChunkSectionAround(BlockPos.unpackLongX(pos), BlockPos.unpackLongY(pos), BlockPos.unpackLongZ(pos), consumer);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void forEachChunkSectionAround(int x, int y, int z, LongConsumer consumer) {
/* 359 */     int i = getSectionCoord(x - 1);
/* 360 */     int j = getSectionCoord(x + 1);
/* 361 */     int k = getSectionCoord(y - 1);
/* 362 */     int l = getSectionCoord(y + 1);
/* 363 */     int m = getSectionCoord(z - 1);
/* 364 */     int n = getSectionCoord(z + 1);
/* 365 */     if (i == j && k == l && m == n) {
/* 366 */       consumer.accept(asLong(i, k, m));
/*     */     } else {
/* 368 */       for (int o = i; o <= j; o++) {
/* 369 */         for (int p = k; p <= l; p++) {
/* 370 */           for (int q = m; q <= n; q++)
/* 371 */             consumer.accept(asLong(o, p, q)); 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\ChunkSectionPos.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */