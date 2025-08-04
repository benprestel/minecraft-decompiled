/*     */ package net.minecraft.world.gen.chunk;
/*     */ 
/*     */ import com.google.common.primitives.Doubles;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import it.unimi.dsi.fastutil.doubles.DoubleArrays;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.EightWayDirection;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.ChunkRegion;
/*     */ import net.minecraft.world.HeightLimitView;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.biome.source.BiomeCoords;
/*     */ import net.minecraft.world.chunk.Chunk;
/*     */ import net.minecraft.world.chunk.ChunkStatus;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BlendingData
/*     */ {
/*     */   private static final double field_35514 = 0.1D;
/*     */   protected static final int field_36280 = 4;
/*     */   protected static final int field_35511 = 8;
/*     */   protected static final int field_36281 = 2;
/*     */   private static final double field_37704 = 1.0D;
/*     */   private static final double field_37705 = -1.0D;
/*     */   private static final int field_35516 = 2;
/*     */   private static final int BIOMES_PER_CHUNK = BiomeCoords.fromBlock(16);
/*     */   private static final int LAST_CHUNK_BIOME_INDEX = BIOMES_PER_CHUNK - 1;
/*     */   private static final int CHUNK_BIOME_END_INDEX = BIOMES_PER_CHUNK;
/*     */   private static final int NORTH_WEST_END_INDEX = 2 * LAST_CHUNK_BIOME_INDEX + 1;
/*     */   private static final int SOUTH_EAST_END_INDEX_PART = 2 * CHUNK_BIOME_END_INDEX + 1;
/*     */   static final int HORIZONTAL_BIOME_COUNT = NORTH_WEST_END_INDEX + SOUTH_EAST_END_INDEX_PART;
/*     */   private final HeightLimitView oldHeightLimit;
/*     */   private static final List<Block> SURFACE_BLOCKS = List.of(new Block[] { 
/*     */         Blocks.PODZOL, Blocks.GRAVEL, Blocks.GRASS_BLOCK, Blocks.STONE, Blocks.COARSE_DIRT, Blocks.SAND, Blocks.RED_SAND, Blocks.MYCELIUM, Blocks.SNOW_BLOCK, Blocks.TERRACOTTA, 
/*     */         Blocks.DIRT });
/*     */   protected static final double field_35513 = 1.7976931348623157E308D;
/*     */   private boolean initializedBlendingData;
/*     */   private final double[] surfaceHeights;
/*     */   private final List<List<RegistryEntry<Biome>>> biomes;
/*     */   private final transient double[][] collidableBlockDensities;
/*     */   
/*     */   private BlendingData(int oldBottomSectionY, int oldTopSectionY, Optional<double[]> heights) {
/*  70 */     this.surfaceHeights = heights.orElseGet(() -> (double[])Util.make(new double[HORIZONTAL_BIOME_COUNT], ()));
/*  71 */     this.collidableBlockDensities = new double[HORIZONTAL_BIOME_COUNT][];
/*  72 */     ObjectArrayList<List<RegistryEntry<Biome>>> objectArrayList = new ObjectArrayList(HORIZONTAL_BIOME_COUNT);
/*  73 */     objectArrayList.size(HORIZONTAL_BIOME_COUNT);
/*  74 */     this.biomes = (List<List<RegistryEntry<Biome>>>)objectArrayList;
/*  75 */     int i = ChunkSectionPos.getBlockCoord(oldBottomSectionY);
/*  76 */     int j = ChunkSectionPos.getBlockCoord(oldTopSectionY) - i;
/*  77 */     this.oldHeightLimit = HeightLimitView.create(i, j);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static BlendingData fromSerialized(@Nullable Serialized serialized) {
/*  82 */     return (serialized == null) ? null : new BlendingData(serialized.minSection(), serialized.maxSection(), serialized.heights());
/*     */   }
/*     */   
/*     */   public Serialized toSerialized() {
/*  86 */     boolean bl = false;
/*     */     
/*  88 */     for (double d : this.surfaceHeights) {
/*  89 */       if (d != Double.MAX_VALUE) {
/*  90 */         bl = true;
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/*  95 */     return new Serialized(this.oldHeightLimit
/*  96 */         .getBottomSectionCoord(), this.oldHeightLimit
/*  97 */         .getTopSectionCoord() + 1, 
/*  98 */         bl ? (Optional)Optional.<double[]>of(DoubleArrays.copy(this.surfaceHeights)) : (Optional)Optional.<double[]>empty());
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static BlendingData getBlendingData(ChunkRegion chunkRegion, int chunkX, int chunkZ) {
/* 104 */     Chunk chunk = chunkRegion.getChunk(chunkX, chunkZ);
/* 105 */     BlendingData blendingData = chunk.getBlendingData();
/* 106 */     if (blendingData == null || chunk.getMaxStatus().isEarlierThan(ChunkStatus.BIOMES))
/*     */     {
/*     */ 
/*     */       
/* 110 */       return null; } 
/*     */     blendingData.initChunkBlendingData(chunk, getAdjacentChunksWithNoise((StructureWorldAccess)chunkRegion, chunkX, chunkZ, false));
/*     */     return blendingData;
/*     */   }
/*     */   public static Set<EightWayDirection> getAdjacentChunksWithNoise(StructureWorldAccess access, int chunkX, int chunkZ, boolean oldNoise) {
/* 115 */     Set<EightWayDirection> set = EnumSet.noneOf(EightWayDirection.class);
/*     */     
/* 117 */     for (EightWayDirection eightWayDirection : EightWayDirection.values()) {
/* 118 */       int i = chunkX + eightWayDirection.getOffsetX();
/* 119 */       int j = chunkZ + eightWayDirection.getOffsetZ();
/* 120 */       if (access.getChunk(i, j).usesOldNoise() == oldNoise) {
/* 121 */         set.add(eightWayDirection);
/*     */       }
/*     */     } 
/*     */     
/* 125 */     return set;
/*     */   }
/*     */   
/*     */   private void initChunkBlendingData(Chunk chunk, Set<EightWayDirection> newNoiseChunkDirections) {
/* 129 */     if (this.initializedBlendingData)
/* 130 */       return;  if (newNoiseChunkDirections.contains(EightWayDirection.NORTH) || newNoiseChunkDirections.contains(EightWayDirection.WEST) || newNoiseChunkDirections.contains(EightWayDirection.NORTH_WEST))
/*     */     {
/*     */       
/* 133 */       initBlockColumn(getNorthWestIndex(0, 0), chunk, 0, 0);
/*     */     }
/*     */     
/* 136 */     if (newNoiseChunkDirections.contains(EightWayDirection.NORTH)) {
/* 137 */       for (int i = 1; i < BIOMES_PER_CHUNK; i++) {
/* 138 */         initBlockColumn(getNorthWestIndex(i, 0), chunk, 4 * i, 0);
/*     */       }
/*     */     }
/*     */     
/* 142 */     if (newNoiseChunkDirections.contains(EightWayDirection.WEST)) {
/* 143 */       for (int i = 1; i < BIOMES_PER_CHUNK; i++) {
/* 144 */         initBlockColumn(getNorthWestIndex(0, i), chunk, 0, 4 * i);
/*     */       }
/*     */     }
/*     */     
/* 148 */     if (newNoiseChunkDirections.contains(EightWayDirection.EAST)) {
/* 149 */       for (int i = 1; i < BIOMES_PER_CHUNK; i++) {
/* 150 */         initBlockColumn(getSouthEastIndex(CHUNK_BIOME_END_INDEX, i), chunk, 15, 4 * i);
/*     */       }
/*     */     }
/*     */     
/* 154 */     if (newNoiseChunkDirections.contains(EightWayDirection.SOUTH)) {
/* 155 */       for (int i = 0; i < BIOMES_PER_CHUNK; i++) {
/* 156 */         initBlockColumn(getSouthEastIndex(i, CHUNK_BIOME_END_INDEX), chunk, 4 * i, 15);
/*     */       }
/*     */     }
/*     */     
/* 160 */     if (newNoiseChunkDirections.contains(EightWayDirection.EAST) && newNoiseChunkDirections.contains(EightWayDirection.NORTH_EAST)) {
/* 161 */       initBlockColumn(getSouthEastIndex(CHUNK_BIOME_END_INDEX, 0), chunk, 15, 0);
/*     */     }
/*     */     
/* 164 */     if (newNoiseChunkDirections.contains(EightWayDirection.EAST) && newNoiseChunkDirections.contains(EightWayDirection.SOUTH) && newNoiseChunkDirections.contains(EightWayDirection.SOUTH_EAST))
/*     */     {
/*     */       
/* 167 */       initBlockColumn(getSouthEastIndex(CHUNK_BIOME_END_INDEX, CHUNK_BIOME_END_INDEX), chunk, 15, 15);
/*     */     }
/*     */     
/* 170 */     this.initializedBlendingData = true;
/*     */   }
/*     */ 
/*     */   
/*     */   private void initBlockColumn(int index, Chunk chunk, int chunkBlockX, int chunkBlockZ) {
/* 175 */     if (this.surfaceHeights[index] == Double.MAX_VALUE) {
/* 176 */       this.surfaceHeights[index] = getSurfaceBlockY(chunk, chunkBlockX, chunkBlockZ);
/*     */     }
/*     */     
/* 179 */     this.collidableBlockDensities[index] = calculateCollidableBlockDensityColumn(chunk, chunkBlockX, chunkBlockZ, MathHelper.floor(this.surfaceHeights[index]));
/*     */ 
/*     */     
/* 182 */     this.biomes.set(index, getVerticalBiomeSections(chunk, chunkBlockX, chunkBlockZ));
/*     */   }
/*     */   
/*     */   private int getSurfaceBlockY(Chunk chunk, int blockX, int blockZ) {
/*     */     int i;
/* 187 */     if (chunk.hasHeightmap(Heightmap.Type.WORLD_SURFACE_WG)) {
/* 188 */       i = Math.min(chunk.sampleHeightmap(Heightmap.Type.WORLD_SURFACE_WG, blockX, blockZ), this.oldHeightLimit.getTopYInclusive());
/*     */     } else {
/* 190 */       i = this.oldHeightLimit.getTopYInclusive();
/*     */     } 
/*     */     
/* 193 */     int j = this.oldHeightLimit.getBottomY();
/* 194 */     BlockPos.Mutable mutable = new BlockPos.Mutable(blockX, i, blockZ);
/*     */     
/* 196 */     while (mutable.getY() > j) {
/* 197 */       if (SURFACE_BLOCKS.contains(chunk.getBlockState((BlockPos)mutable).getBlock())) {
/* 198 */         return mutable.getY();
/*     */       }
/*     */       
/* 201 */       mutable.move(Direction.DOWN);
/*     */     } 
/*     */     
/* 204 */     return j;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static double getAboveCollidableBlockValue(Chunk chunk, BlockPos.Mutable mutablePos) {
/* 213 */     return isCollidableAndNotTreeAt(chunk, (BlockPos)mutablePos.move(Direction.DOWN)) ? 1.0D : -1.0D;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static double getCollidableBlockDensityBelow(Chunk chunk, BlockPos.Mutable mutablePos) {
/* 220 */     double d = 0.0D;
/*     */     
/* 222 */     for (int i = 0; i < 7; i++) {
/* 223 */       d += getAboveCollidableBlockValue(chunk, mutablePos);
/*     */     }
/*     */     
/* 226 */     return d;
/*     */   }
/*     */   
/*     */   private double[] calculateCollidableBlockDensityColumn(Chunk chunk, int chunkBlockX, int chunkBlockZ, int surfaceHeight) {
/* 230 */     double[] ds = new double[getVerticalHalfSectionCount()];
/* 231 */     Arrays.fill(ds, -1.0D);
/* 232 */     BlockPos.Mutable mutable = new BlockPos.Mutable(chunkBlockX, this.oldHeightLimit.getTopYInclusive() + 1, chunkBlockZ);
/* 233 */     double d = getCollidableBlockDensityBelow(chunk, mutable);
/*     */     int i;
/* 235 */     for (i = ds.length - 2; i >= 0; i--) {
/* 236 */       double e = getAboveCollidableBlockValue(chunk, mutable);
/* 237 */       double f = getCollidableBlockDensityBelow(chunk, mutable);
/* 238 */       ds[i] = (d + e + f) / 15.0D;
/* 239 */       d = f;
/*     */     } 
/*     */     
/* 242 */     i = getHalfSectionHeight(MathHelper.floorDiv(surfaceHeight, 8));
/* 243 */     if (i >= 0 && i < ds.length - 1) {
/* 244 */       double e = (surfaceHeight + 0.5D) % 8.0D / 8.0D;
/* 245 */       double f = (1.0D - e) / e;
/* 246 */       double g = Math.max(f, 1.0D) * 0.25D;
/* 247 */       ds[i + 1] = -f / g;
/* 248 */       ds[i] = 1.0D / g;
/*     */     } 
/*     */     
/* 251 */     return ds;
/*     */   }
/*     */   
/*     */   private List<RegistryEntry<Biome>> getVerticalBiomeSections(Chunk chunk, int chunkBlockX, int chunkBlockZ) {
/* 255 */     ObjectArrayList<RegistryEntry<Biome>> objectArrayList = new ObjectArrayList(getVerticalBiomeCount());
/* 256 */     objectArrayList.size(getVerticalBiomeCount());
/*     */     
/* 258 */     for (int i = 0; i < objectArrayList.size(); i++) {
/* 259 */       int j = i + BiomeCoords.fromBlock(this.oldHeightLimit.getBottomY());
/* 260 */       objectArrayList.set(i, chunk.getBiomeForNoiseGen(BiomeCoords.fromBlock(chunkBlockX), j, BiomeCoords.fromBlock(chunkBlockZ)));
/*     */     } 
/*     */     
/* 263 */     return (List<RegistryEntry<Biome>>)objectArrayList;
/*     */   }
/*     */   
/*     */   private static boolean isCollidableAndNotTreeAt(Chunk chunk, BlockPos pos) {
/* 267 */     BlockState blockState = chunk.getBlockState(pos);
/* 268 */     if (blockState.isAir())
/* 269 */       return false; 
/* 270 */     if (blockState.isIn(BlockTags.LEAVES))
/* 271 */       return false; 
/* 272 */     if (blockState.isIn(BlockTags.LOGS)) {
/* 273 */       return false;
/*     */     }
/* 275 */     if (blockState.isOf(Blocks.BROWN_MUSHROOM_BLOCK) || blockState.isOf(Blocks.RED_MUSHROOM_BLOCK))
/* 276 */       return false; 
/* 277 */     return !blockState.getCollisionShape((BlockView)chunk, pos).isEmpty();
/*     */   }
/*     */ 
/*     */   
/*     */   protected double getHeight(int biomeX, int biomeY, int biomeZ) {
/* 282 */     if (biomeX == CHUNK_BIOME_END_INDEX || biomeZ == CHUNK_BIOME_END_INDEX) {
/* 283 */       return this.surfaceHeights[getSouthEastIndex(biomeX, biomeZ)];
/*     */     }
/* 285 */     return (biomeX == 0 || biomeZ == 0) ? this.surfaceHeights[getNorthWestIndex(biomeX, biomeZ)] : Double.MAX_VALUE;
/*     */   }
/*     */ 
/*     */   
/*     */   private double getCollidableBlockDensity(@Nullable double[] collidableBlockDensityColumn, int halfSectionY) {
/* 290 */     if (collidableBlockDensityColumn == null) {
/* 291 */       return Double.MAX_VALUE;
/*     */     }
/* 293 */     int i = getHalfSectionHeight(halfSectionY);
/* 294 */     return (i < 0 || i >= collidableBlockDensityColumn.length) ? Double.MAX_VALUE : (collidableBlockDensityColumn[i] * 0.1D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected double getCollidableBlockDensity(int chunkBiomeX, int halfSectionY, int chunkBiomeZ) {
/* 299 */     if (halfSectionY == getBottomHalfSectionY())
/* 300 */       return 0.1D; 
/* 301 */     if (chunkBiomeX == CHUNK_BIOME_END_INDEX || chunkBiomeZ == CHUNK_BIOME_END_INDEX) {
/* 302 */       return getCollidableBlockDensity(this.collidableBlockDensities[getSouthEastIndex(chunkBiomeX, chunkBiomeZ)], halfSectionY);
/*     */     }
/* 304 */     if (chunkBiomeX == 0 || chunkBiomeZ == 0)
/*     */     {
/* 306 */       return getCollidableBlockDensity(this.collidableBlockDensities[getNorthWestIndex(chunkBiomeX, chunkBiomeZ)], halfSectionY); } 
/*     */     return Double.MAX_VALUE;
/*     */   }
/*     */   
/*     */   protected void acceptBiomes(int biomeX, int biomeY, int biomeZ, BiomeConsumer consumer) {
/* 311 */     if (biomeY < BiomeCoords.fromBlock(this.oldHeightLimit.getBottomY()) || biomeY > BiomeCoords.fromBlock(this.oldHeightLimit.getTopYInclusive()))
/* 312 */       return;  int i = biomeY - BiomeCoords.fromBlock(this.oldHeightLimit.getBottomY());
/*     */     
/* 314 */     for (int j = 0; j < this.biomes.size(); j++) {
/* 315 */       if (this.biomes.get(j) != null) {
/* 316 */         RegistryEntry<Biome> registryEntry = ((List<RegistryEntry<Biome>>)this.biomes.get(j)).get(i);
/* 317 */         if (registryEntry != null) {
/* 318 */           consumer.consume(biomeX + getX(j), biomeZ + getZ(j), registryEntry);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void acceptHeights(int biomeX, int biomeZ, HeightConsumer consumer) {
/* 326 */     for (int i = 0; i < this.surfaceHeights.length; i++) {
/* 327 */       double d = this.surfaceHeights[i];
/* 328 */       if (d != Double.MAX_VALUE) {
/* 329 */         consumer.consume(biomeX + getX(i), biomeZ + getZ(i), d);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void acceptCollidableBlockDensities(int biomeX, int biomeZ, int minHalfSectionY, int maxHalfSectionY, CollidableBlockDensityConsumer consumer) {
/* 337 */     int i = getOneAboveBottomHalfSectionY();
/* 338 */     int j = Math.max(0, minHalfSectionY - i);
/* 339 */     int k = Math.min(getVerticalHalfSectionCount(), maxHalfSectionY - i);
/*     */     
/* 341 */     for (int l = 0; l < this.collidableBlockDensities.length; l++) {
/* 342 */       double[] ds = this.collidableBlockDensities[l];
/* 343 */       if (ds != null) {
/* 344 */         int m = biomeX + getX(l);
/* 345 */         int n = biomeZ + getZ(l);
/*     */         
/* 347 */         for (int o = j; o < k; o++) {
/* 348 */           consumer.consume(m, o + i, n, ds[o] * 0.1D);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private int getVerticalHalfSectionCount() {
/* 355 */     return this.oldHeightLimit.countVerticalSections() * 2;
/*     */   }
/*     */   
/*     */   private int getVerticalBiomeCount() {
/* 359 */     return BiomeCoords.fromChunk(this.oldHeightLimit.countVerticalSections());
/*     */   }
/*     */   
/*     */   private int getOneAboveBottomHalfSectionY() {
/* 363 */     return getBottomHalfSectionY() + 1;
/*     */   }
/*     */   
/*     */   private int getBottomHalfSectionY() {
/* 367 */     return this.oldHeightLimit.getBottomSectionCoord() * 2;
/*     */   }
/*     */   
/*     */   private int getHalfSectionHeight(int halfSectionY) {
/* 371 */     return halfSectionY - getOneAboveBottomHalfSectionY();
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
/*     */   private static int getNorthWestIndex(int chunkBiomeX, int chunkBiomeZ) {
/* 384 */     return LAST_CHUNK_BIOME_INDEX - chunkBiomeX + chunkBiomeZ;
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
/*     */   
/*     */   private static int getSouthEastIndex(int chunkBiomeX, int chunkBiomeZ) {
/* 398 */     return NORTH_WEST_END_INDEX + chunkBiomeX + CHUNK_BIOME_END_INDEX - chunkBiomeZ;
/*     */   }
/*     */   
/*     */   private static int getX(int index) {
/* 402 */     if (index < NORTH_WEST_END_INDEX) {
/* 403 */       return method_39355(LAST_CHUNK_BIOME_INDEX - index);
/*     */     }
/* 405 */     int i = index - NORTH_WEST_END_INDEX;
/* 406 */     return CHUNK_BIOME_END_INDEX - method_39355(CHUNK_BIOME_END_INDEX - i);
/*     */   }
/*     */ 
/*     */   
/*     */   private static int getZ(int index) {
/* 411 */     if (index < NORTH_WEST_END_INDEX) {
/* 412 */       return method_39355(index - LAST_CHUNK_BIOME_INDEX);
/*     */     }
/* 414 */     int i = index - NORTH_WEST_END_INDEX;
/* 415 */     return CHUNK_BIOME_END_INDEX - method_39355(i - CHUNK_BIOME_END_INDEX);
/*     */   }
/*     */ 
/*     */   
/*     */   private static int method_39355(int i) {
/* 420 */     return i & (i >> 31 ^ 0xFFFFFFFF);
/*     */   }
/*     */   
/*     */   public HeightLimitView getOldHeightLimit() {
/* 424 */     return this.oldHeightLimit;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final class Serialized
/*     */     extends Record
/*     */   {
/*     */     private final int minSection;
/*     */ 
/*     */     
/*     */     private final int maxSection;
/*     */ 
/*     */     
/*     */     private final Optional<double[]> heights;
/*     */ 
/*     */     
/* 442 */     private static final Codec<double[]> DOUBLE_ARRAY_CODEC = Codec.DOUBLE.listOf().xmap(Doubles::toArray, Doubles::asList);
/*     */     
/*     */     public static final Codec<Serialized> CODEC;
/*     */     
/*     */     static {
/* 447 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.INT.fieldOf("min_section").forGetter(Serialized::minSection), (App)Codec.INT.fieldOf("max_section").forGetter(Serialized::maxSection), (App)DOUBLE_ARRAY_CODEC.lenientOptionalFieldOf("heights").forGetter(Serialized::heights)).apply((Applicative)instance, Serialized::new)).validate(Serialized::validate);
/*     */     }
/*     */ 
/*     */     
/*     */     private static DataResult<Serialized> validate(Serialized serialized) {
/* 452 */       if (serialized.heights.isPresent() && ((double[])serialized.heights.get()).length != BlendingData.HORIZONTAL_BIOME_COUNT)
/* 453 */         return DataResult.error(() -> "heights has to be of length " + BlendingData.HORIZONTAL_BIOME_COUNT); 
/* 454 */       return DataResult.success(serialized);
/*     */     }
/*     */     
/*     */     public Serialized(int i, int j, Optional<double[]> optional) {
/*     */       this.minSection = i;
/*     */       this.maxSection = j;
/*     */       this.heights = optional;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/chunk/BlendingData$Serialized;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/chunk/BlendingData$Serialized;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/chunk/BlendingData$Serialized;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/chunk/BlendingData$Serialized;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/chunk/BlendingData$Serialized;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/gen/chunk/BlendingData$Serialized;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public int minSection() {
/*     */       return this.minSection;
/*     */     }
/*     */     
/*     */     public int maxSection() {
/*     */       return this.maxSection;
/*     */     }
/*     */     
/*     */     public Optional<double[]> heights() {
/*     */       return this.heights;
/*     */     }
/*     */   }
/*     */   
/*     */   protected static interface BiomeConsumer {
/*     */     void consume(int param1Int1, int param1Int2, RegistryEntry<Biome> param1RegistryEntry);
/*     */   }
/*     */   
/*     */   protected static interface HeightConsumer {
/*     */     void consume(int param1Int1, int param1Int2, double param1Double);
/*     */   }
/*     */   
/*     */   protected static interface CollidableBlockDensityConsumer {
/*     */     void consume(int param1Int1, int param1Int2, int param1Int3, double param1Double);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\chunk\BlendingData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */