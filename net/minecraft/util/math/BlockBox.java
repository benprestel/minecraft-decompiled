/*     */ package net.minecraft.util.math;
/*     */ 
/*     */ import com.google.common.base.MoreObjects;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import java.util.Iterator;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.stream.IntStream;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.util.Util;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BlockBox
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   public static final Codec<BlockBox> CODEC;
/*     */   private int minX;
/*     */   private int minY;
/*     */   private int minZ;
/*     */   private int maxX;
/*     */   private int maxY;
/*     */   private int maxZ;
/*     */   
/*     */   public BlockBox(BlockPos pos) {
/*  49 */     this(pos.getX(), pos.getY(), pos.getZ(), pos.getX(), pos.getY(), pos.getZ());
/*     */   }
/*     */   
/*     */   public BlockBox(int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
/*  53 */     this.minX = minX;
/*  54 */     this.minY = minY;
/*  55 */     this.minZ = minZ;
/*  56 */     this.maxX = maxX;
/*  57 */     this.maxY = maxY;
/*  58 */     this.maxZ = maxZ;
/*  59 */     if (maxX < minX || maxY < minY || maxZ < minZ) {
/*  60 */       Util.logErrorOrPause("Invalid bounding box data, inverted bounds for: " + String.valueOf(this));
/*  61 */       this.minX = Math.min(minX, maxX);
/*  62 */       this.minY = Math.min(minY, maxY);
/*  63 */       this.minZ = Math.min(minZ, maxZ);
/*  64 */       this.maxX = Math.max(minX, maxX);
/*  65 */       this.maxY = Math.max(minY, maxY);
/*  66 */       this.maxZ = Math.max(minZ, maxZ);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static BlockBox create(Vec3i first, Vec3i second) {
/*  75 */     return new BlockBox(Math.min(first.getX(), second.getX()), Math.min(first.getY(), second.getY()), Math.min(first.getZ(), second.getZ()), Math.max(first.getX(), second.getX()), Math.max(first.getY(), second.getY()), Math.max(first.getZ(), second.getZ()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static BlockBox infinite() {
/*  88 */     return new BlockBox(-2147483648, -2147483648, -2147483648, 2147483647, 2147483647, 2147483647);
/*     */   }
/*     */   
/*     */   public static BlockBox rotated(int x, int y, int z, int offsetX, int offsetY, int offsetZ, int sizeX, int sizeY, int sizeZ, Direction facing) {
/*  92 */     switch (null.field_14382[facing.ordinal()])
/*     */     
/*     */     { default:
/*  95 */         return new BlockBox(x + offsetX, y + offsetY, z + offsetZ, x + sizeX - 1 + offsetX, y + sizeY - 1 + offsetY, z + sizeZ - 1 + offsetZ);
/*     */       case 2:
/*  97 */         return new BlockBox(x + offsetX, y + offsetY, z - sizeZ + 1 + offsetZ, x + sizeX - 1 + offsetX, y + sizeY - 1 + offsetY, z + offsetZ);
/*     */       case 3:
/*  99 */         return new BlockBox(x - sizeZ + 1 + offsetZ, y + offsetY, z + offsetX, x + offsetZ, y + sizeY - 1 + offsetY, z + sizeX - 1 + offsetX);
/*     */       case 4:
/* 101 */         break; }  return new BlockBox(x + offsetZ, y + offsetY, z + offsetX, x + sizeZ - 1 + offsetZ, y + sizeY - 1 + offsetY, z + sizeX - 1 + offsetX);
/*     */   }
/*     */ 
/*     */   
/*     */   public Stream<ChunkPos> streamChunkPos() {
/* 106 */     int i = ChunkSectionPos.getSectionCoord(getMinX());
/* 107 */     int j = ChunkSectionPos.getSectionCoord(getMinZ());
/* 108 */     int k = ChunkSectionPos.getSectionCoord(getMaxX());
/* 109 */     int l = ChunkSectionPos.getSectionCoord(getMaxZ());
/* 110 */     return ChunkPos.stream(new ChunkPos(i, j), new ChunkPos(k, l));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean intersects(BlockBox other) {
/* 117 */     return (this.maxX >= other.minX && this.minX <= other.maxX && this.maxZ >= other.minZ && this.minZ <= other.maxZ && this.maxY >= other.minY && this.minY <= other.maxY);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean intersectsXZ(int minX, int minZ, int maxX, int maxZ) {
/* 129 */     return (this.maxX >= minX && this.minX <= maxX && this.maxZ >= minZ && this.minZ <= maxZ);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<BlockBox> encompassPositions(Iterable<BlockPos> positions) {
/* 137 */     Iterator<BlockPos> iterator = positions.iterator();
/* 138 */     if (!iterator.hasNext()) {
/* 139 */       return Optional.empty();
/*     */     }
/* 141 */     BlockBox blockBox = new BlockBox(iterator.next());
/* 142 */     Objects.requireNonNull(blockBox); iterator.forEachRemaining(blockBox::encompass);
/* 143 */     return Optional.of(blockBox);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<BlockBox> encompass(Iterable<BlockBox> boxes) {
/* 152 */     Iterator<BlockBox> iterator = boxes.iterator();
/* 153 */     if (!iterator.hasNext()) {
/* 154 */       return Optional.empty();
/*     */     }
/* 156 */     BlockBox blockBox = iterator.next();
/* 157 */     BlockBox blockBox2 = new BlockBox(blockBox.minX, blockBox.minY, blockBox.minZ, blockBox.maxX, blockBox.maxY, blockBox.maxZ);
/* 158 */     Objects.requireNonNull(blockBox2); iterator.forEachRemaining(blockBox2::encompass);
/* 159 */     return Optional.of(blockBox2);
/*     */   }
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public BlockBox encompass(BlockBox box) {
/* 165 */     this.minX = Math.min(this.minX, box.minX);
/* 166 */     this.minY = Math.min(this.minY, box.minY);
/* 167 */     this.minZ = Math.min(this.minZ, box.minZ);
/* 168 */     this.maxX = Math.max(this.maxX, box.maxX);
/* 169 */     this.maxY = Math.max(this.maxY, box.maxY);
/* 170 */     this.maxZ = Math.max(this.maxZ, box.maxZ);
/* 171 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public BlockBox encompass(BlockPos pos) {
/* 183 */     this.minX = Math.min(this.minX, pos.getX());
/* 184 */     this.minY = Math.min(this.minY, pos.getY());
/* 185 */     this.minZ = Math.min(this.minZ, pos.getZ());
/* 186 */     this.maxX = Math.max(this.maxX, pos.getX());
/* 187 */     this.maxY = Math.max(this.maxY, pos.getY());
/* 188 */     this.maxZ = Math.max(this.maxZ, pos.getZ());
/* 189 */     return this;
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public BlockBox move(int dx, int dy, int dz) {
/* 194 */     this.minX += dx;
/* 195 */     this.minY += dy;
/* 196 */     this.minZ += dz;
/* 197 */     this.maxX += dx;
/* 198 */     this.maxY += dy;
/* 199 */     this.maxZ += dz;
/* 200 */     return this;
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public BlockBox move(Vec3i vec) {
/* 205 */     return move(vec.getX(), vec.getY(), vec.getZ());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BlockBox offset(int x, int y, int z) {
/* 215 */     return new BlockBox(this.minX + x, this.minY + y, this.minZ + z, this.maxX + x, this.maxY + y, this.maxZ + z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BlockBox expand(int offset) {
/* 222 */     return expand(offset, offset, offset);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BlockBox expand(int x, int y, int z) {
/* 232 */     return new BlockBox(getMinX() - x, getMinY() - y, getMinZ() - z, getMaxX() + x, getMaxY() + y, getMaxZ() + z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean contains(Vec3i pos) {
/* 239 */     return contains(pos.getX(), pos.getY(), pos.getZ());
/*     */   }
/*     */   
/*     */   public boolean contains(int x, int y, int z) {
/* 243 */     return (x >= this.minX && x <= this.maxX && z >= this.minZ && z <= this.maxZ && y >= this.minY && y <= this.maxY);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vec3i getDimensions() {
/* 250 */     return new Vec3i(this.maxX - this.minX, this.maxY - this.minY, this.maxZ - this.minZ);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getBlockCountX() {
/* 259 */     return this.maxX - this.minX + 1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getBlockCountY() {
/* 268 */     return this.maxY - this.minY + 1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getBlockCountZ() {
/* 277 */     return this.maxZ - this.minZ + 1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BlockPos getCenter() {
/* 286 */     return new BlockPos(this.minX + (this.maxX - this.minX + 1) / 2, this.minY + (this.maxY - this.minY + 1) / 2, this.minZ + (this.maxZ - this.minZ + 1) / 2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void forEachVertex(Consumer<BlockPos> consumer) {
/* 293 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/* 294 */     consumer.accept(mutable.set(this.maxX, this.maxY, this.maxZ));
/* 295 */     consumer.accept(mutable.set(this.minX, this.maxY, this.maxZ));
/* 296 */     consumer.accept(mutable.set(this.maxX, this.minY, this.maxZ));
/* 297 */     consumer.accept(mutable.set(this.minX, this.minY, this.maxZ));
/* 298 */     consumer.accept(mutable.set(this.maxX, this.maxY, this.minZ));
/* 299 */     consumer.accept(mutable.set(this.minX, this.maxY, this.minZ));
/* 300 */     consumer.accept(mutable.set(this.maxX, this.minY, this.minZ));
/* 301 */     consumer.accept(mutable.set(this.minX, this.minY, this.minZ));
/*     */   }
/*     */   
/*     */   public String toString() {
/* 305 */     return MoreObjects.toStringHelper(this)
/* 306 */       .add("minX", this.minX)
/* 307 */       .add("minY", this.minY)
/* 308 */       .add("minZ", this.minZ)
/* 309 */       .add("maxX", this.maxX)
/* 310 */       .add("maxY", this.maxY)
/* 311 */       .add("maxZ", this.maxZ)
/* 312 */       .toString();
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 316 */     if (this == o) {
/* 317 */       return true;
/*     */     }
/* 319 */     if (o instanceof BlockBox) { BlockBox blockBox = (BlockBox)o;
/*     */       
/* 321 */       return (this.minX == blockBox.minX && this.minY == blockBox.minY && this.minZ == blockBox.minZ && this.maxX == blockBox.maxX && this.maxY == blockBox.maxY && this.maxZ == blockBox.maxZ); }
/*     */     
/*     */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 331 */     return Objects.hash(new Object[] { Integer.valueOf(this.minX), Integer.valueOf(this.minY), Integer.valueOf(this.minZ), Integer.valueOf(this.maxX), Integer.valueOf(this.maxY), Integer.valueOf(this.maxZ) });
/*     */   }
/*     */   
/*     */   public int getMinX() {
/* 335 */     return this.minX;
/*     */   }
/*     */   
/*     */   public int getMinY() {
/* 339 */     return this.minY;
/*     */   }
/*     */   
/*     */   public int getMinZ() {
/* 343 */     return this.minZ;
/*     */   }
/*     */   
/*     */   public int getMaxX() {
/* 347 */     return this.maxX;
/*     */   }
/*     */   
/*     */   public int getMaxY() {
/* 351 */     return this.maxY;
/*     */   }
/*     */   
/*     */   public int getMaxZ() {
/* 355 */     return this.maxZ;
/*     */   }
/*     */   
/*     */   static {
/*     */     CODEC = Codec.INT_STREAM.comapFlatMap(values -> Util.decodeFixedLengthArray(values, 6).map(()), box -> IntStream.of(new int[] { box.minX, box.minY, box.minZ, box.maxX, box.maxY, box.maxZ })).stable();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\BlockBox.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */