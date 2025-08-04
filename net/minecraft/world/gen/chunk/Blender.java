/*     */ package net.minecraft.world.gen.chunk;
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.Lists;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.EightWayDirection;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.math.random.Xoroshiro128PlusPlusRandom;
/*     */ import net.minecraft.world.ChunkRegion;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.biome.source.BiomeCoords;
/*     */ import net.minecraft.world.biome.source.BiomeSupplier;
/*     */ import net.minecraft.world.biome.source.util.MultiNoiseUtil;
/*     */ import net.minecraft.world.chunk.Chunk;
/*     */ import net.minecraft.world.chunk.ProtoChunk;
/*     */ import net.minecraft.world.gen.carver.CarvingMask;
/*     */ import net.minecraft.world.gen.densityfunction.DensityFunction;
/*     */ import net.minecraft.world.gen.noise.BuiltinNoiseParameters;
/*     */ import org.apache.commons.lang3.mutable.MutableDouble;
/*     */ import org.apache.commons.lang3.mutable.MutableObject;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class Blender {
/*     */   private static final Blender NO_BLENDING = new Blender(new Long2ObjectOpenHashMap(), new Long2ObjectOpenHashMap()) {
/*     */       public Blender.BlendResult calculate(int blockX, int blockZ) {
/*  39 */         return new Blender.BlendResult(1.0D, 0.0D);
/*     */       }
/*     */ 
/*     */       
/*     */       public double applyBlendDensity(DensityFunction.NoisePos pos, double density) {
/*  44 */         return density;
/*     */       }
/*     */       
/*     */       public BiomeSupplier getBiomeSupplier(BiomeSupplier biomeSupplier)
/*     */       {
/*  49 */         return biomeSupplier;
/*     */       }
/*     */     };
/*     */ 
/*     */   
/*     */   private static final DoublePerlinNoiseSampler OFFSET_NOISE = DoublePerlinNoiseSampler.create((Random)new Xoroshiro128PlusPlusRandom(42L), BuiltinNoiseParameters.OFFSET);
/*     */   
/*     */   private static final int BLENDING_BIOME_DISTANCE_THRESHOLD = BiomeCoords.fromChunk(7) - 1;
/*     */   
/*     */   private static final int BLENDING_CHUNK_DISTANCE_THRESHOLD = BiomeCoords.toChunk(BLENDING_BIOME_DISTANCE_THRESHOLD + 3);
/*     */   
/*     */   private static final int field_35504 = 2;
/*     */   private static final int CLOSE_BLENDING_DISTANCE_THRESHOLD = BiomeCoords.toChunk(5);
/*     */   
/*     */   public static Blender getNoBlending() {
/*  64 */     return NO_BLENDING;
/*     */   } private static final double field_36224 = 8.0D; private final Long2ObjectOpenHashMap<BlendingData> blendingData; private final Long2ObjectOpenHashMap<BlendingData> closeBlendingData; private static interface BlendingSampler {
/*     */     double get(BlendingData param1BlendingData, int param1Int1, int param1Int2, int param1Int3); } public static final class BlendResult extends Record {
/*     */     private final double alpha; private final double blendingOffset; public BlendResult(double d, double e) { this.alpha = d; this.blendingOffset = e; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/chunk/Blender$BlendResult;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/chunk/Blender$BlendResult; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/chunk/Blender$BlendResult;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/chunk/Blender$BlendResult; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/chunk/Blender$BlendResult;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/gen/chunk/Blender$BlendResult;
/*     */       //   0	8	1	object	Ljava/lang/Object; } public double alpha() { return this.alpha; } public double blendingOffset() { return this.blendingOffset; } } public static interface DistanceFunction {
/*  68 */     double getDistance(double param1Double1, double param1Double2, double param1Double3); } public static Blender getBlender(@Nullable ChunkRegion chunkRegion) { if (chunkRegion == null) {
/*  69 */       return NO_BLENDING;
/*     */     }
/*  71 */     ChunkPos chunkPos = chunkRegion.getCenterPos();
/*  72 */     if (!chunkRegion.needsBlending(chunkPos, BLENDING_CHUNK_DISTANCE_THRESHOLD)) {
/*  73 */       return NO_BLENDING;
/*     */     }
/*  75 */     Long2ObjectOpenHashMap<BlendingData> long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
/*  76 */     Long2ObjectOpenHashMap<BlendingData> long2ObjectOpenHashMap2 = new Long2ObjectOpenHashMap();
/*  77 */     int i = MathHelper.square(BLENDING_CHUNK_DISTANCE_THRESHOLD + 1);
/*     */     
/*  79 */     for (int j = -BLENDING_CHUNK_DISTANCE_THRESHOLD; j <= BLENDING_CHUNK_DISTANCE_THRESHOLD; j++) {
/*  80 */       for (int k = -BLENDING_CHUNK_DISTANCE_THRESHOLD; k <= BLENDING_CHUNK_DISTANCE_THRESHOLD; k++) {
/*  81 */         if (j * j + k * k <= i) {
/*  82 */           int l = chunkPos.x + j;
/*  83 */           int m = chunkPos.z + k;
/*  84 */           BlendingData blendingData = BlendingData.getBlendingData(chunkRegion, l, m);
/*  85 */           if (blendingData != null) {
/*  86 */             long2ObjectOpenHashMap.put(ChunkPos.toLong(l, m), blendingData);
/*  87 */             if (j >= -CLOSE_BLENDING_DISTANCE_THRESHOLD && j <= CLOSE_BLENDING_DISTANCE_THRESHOLD && k >= -CLOSE_BLENDING_DISTANCE_THRESHOLD && k <= CLOSE_BLENDING_DISTANCE_THRESHOLD)
/*     */             {
/*     */ 
/*     */               
/*  91 */               long2ObjectOpenHashMap2.put(ChunkPos.toLong(l, m), blendingData);
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  98 */     return (long2ObjectOpenHashMap.isEmpty() && long2ObjectOpenHashMap2.isEmpty()) ? NO_BLENDING : new Blender(long2ObjectOpenHashMap, long2ObjectOpenHashMap2); }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Blender(Long2ObjectOpenHashMap<BlendingData> blendingData, Long2ObjectOpenHashMap<BlendingData> closeBlendingData) {
/* 104 */     this.blendingData = blendingData;
/* 105 */     this.closeBlendingData = closeBlendingData;
/*     */   }
/*     */   
/*     */   public BlendResult calculate(int blockX, int blockZ) {
/* 109 */     int i = BiomeCoords.fromBlock(blockX);
/* 110 */     int j = BiomeCoords.fromBlock(blockZ);
/* 111 */     double d = sampleClosest(i, 0, j, BlendingData::getHeight);
/* 112 */     if (d != Double.MAX_VALUE) {
/* 113 */       return new BlendResult(0.0D, getBlendOffset(d));
/*     */     }
/* 115 */     MutableDouble mutableDouble = new MutableDouble(0.0D);
/* 116 */     MutableDouble mutableDouble2 = new MutableDouble(0.0D);
/* 117 */     MutableDouble mutableDouble3 = new MutableDouble(Double.POSITIVE_INFINITY);
/* 118 */     this.blendingData.forEach((chunkPos, data) -> data.acceptHeights(BiomeCoords.fromChunk(ChunkPos.getPackedX(chunkPos.longValue())), BiomeCoords.fromChunk(ChunkPos.getPackedZ(chunkPos.longValue())), ()));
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
/* 135 */     if (mutableDouble3.doubleValue() == Double.POSITIVE_INFINITY) {
/* 136 */       return new BlendResult(1.0D, 0.0D);
/*     */     }
/* 138 */     double e = mutableDouble2.doubleValue() / mutableDouble.doubleValue();
/* 139 */     double f = MathHelper.clamp(mutableDouble3.doubleValue() / (BLENDING_BIOME_DISTANCE_THRESHOLD + 1), 0.0D, 1.0D);
/* 140 */     f = 3.0D * f * f - 2.0D * f * f * f;
/* 141 */     return new BlendResult(f, getBlendOffset(e));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static double getBlendOffset(double height) {
/* 147 */     double d = 1.0D;
/* 148 */     double e = height + 0.5D;
/* 149 */     double f = MathHelper.floorMod(e, 8.0D);
/* 150 */     return 1.0D * (32.0D * (e - 128.0D) - 3.0D * (e - 120.0D) * f + 3.0D * f * f) / 128.0D * (32.0D - 3.0D * f);
/*     */   }
/*     */   
/*     */   public double applyBlendDensity(DensityFunction.NoisePos pos, double density) {
/* 154 */     int i = BiomeCoords.fromBlock(pos.blockX());
/* 155 */     int j = pos.blockY() / 8;
/* 156 */     int k = BiomeCoords.fromBlock(pos.blockZ());
/* 157 */     double d = sampleClosest(i, j, k, BlendingData::getCollidableBlockDensity);
/* 158 */     if (d != Double.MAX_VALUE) {
/* 159 */       return d;
/*     */     }
/* 161 */     MutableDouble mutableDouble = new MutableDouble(0.0D);
/* 162 */     MutableDouble mutableDouble2 = new MutableDouble(0.0D);
/* 163 */     MutableDouble mutableDouble3 = new MutableDouble(Double.POSITIVE_INFINITY);
/* 164 */     this.closeBlendingData.forEach((chunkPos, data) -> data.acceptCollidableBlockDensities(BiomeCoords.fromChunk(ChunkPos.getPackedX(chunkPos.longValue())), BiomeCoords.fromChunk(ChunkPos.getPackedZ(chunkPos.longValue())), i - 1, i + 1, ()));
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
/* 185 */     if (mutableDouble3.doubleValue() == Double.POSITIVE_INFINITY) {
/* 186 */       return density;
/*     */     }
/* 188 */     double e = mutableDouble2.doubleValue() / mutableDouble.doubleValue();
/* 189 */     double f = MathHelper.clamp(mutableDouble3.doubleValue() / 3.0D, 0.0D, 1.0D);
/* 190 */     return MathHelper.lerp(f, e, density);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private double sampleClosest(int biomeX, int biomeY, int biomeZ, BlendingSampler sampler) {
/* 196 */     int i = BiomeCoords.toChunk(biomeX);
/* 197 */     int j = BiomeCoords.toChunk(biomeZ);
/* 198 */     boolean bl = ((biomeX & 0x3) == 0);
/* 199 */     boolean bl2 = ((biomeZ & 0x3) == 0);
/* 200 */     double d = sample(sampler, i, j, biomeX, biomeY, biomeZ);
/* 201 */     if (d == Double.MAX_VALUE) {
/* 202 */       if (bl && bl2) {
/* 203 */         d = sample(sampler, i - 1, j - 1, biomeX, biomeY, biomeZ);
/*     */       }
/*     */       
/* 206 */       if (d == Double.MAX_VALUE) {
/* 207 */         if (bl) {
/* 208 */           d = sample(sampler, i - 1, j, biomeX, biomeY, biomeZ);
/*     */         }
/*     */         
/* 211 */         if (d == Double.MAX_VALUE && bl2) {
/* 212 */           d = sample(sampler, i, j - 1, biomeX, biomeY, biomeZ);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 217 */     return d;
/*     */   }
/*     */   
/*     */   private double sample(BlendingSampler sampler, int chunkX, int chunkZ, int biomeX, int biomeY, int biomeZ) {
/* 221 */     BlendingData blendingData = (BlendingData)this.blendingData.get(ChunkPos.toLong(chunkX, chunkZ));
/* 222 */     if (blendingData != null)
/* 223 */       return sampler.get(blendingData, biomeX - BiomeCoords.fromChunk(chunkX), biomeY, biomeZ - BiomeCoords.fromChunk(chunkZ)); 
/* 224 */     return Double.MAX_VALUE;
/*     */   }
/*     */   
/*     */   public BiomeSupplier getBiomeSupplier(BiomeSupplier biomeSupplier) {
/* 228 */     return (x, y, z, noise) -> {
/*     */         RegistryEntry<Biome> registryEntry = blendBiome(x, y, z);
/*     */         return (registryEntry == null) ? biomeSupplier.getBiome(x, y, z, noise) : registryEntry;
/*     */       };
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private RegistryEntry<Biome> blendBiome(int x, int y, int z) {
/* 236 */     MutableDouble mutableDouble = new MutableDouble(Double.POSITIVE_INFINITY);
/* 237 */     MutableObject<RegistryEntry<Biome>> mutableObject = new MutableObject();
/* 238 */     this.blendingData.forEach((chunkPos, data) -> data.acceptBiomes(BiomeCoords.fromChunk(ChunkPos.getPackedX(chunkPos.longValue())), i, BiomeCoords.fromChunk(ChunkPos.getPackedZ(chunkPos.longValue())), ()));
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
/* 252 */     if (mutableDouble.doubleValue() == Double.POSITIVE_INFINITY) {
/* 253 */       return null;
/*     */     }
/* 255 */     double d = OFFSET_NOISE.sample(x, 0.0D, z) * 12.0D;
/* 256 */     double e = MathHelper.clamp((mutableDouble.doubleValue() + d) / (BLENDING_BIOME_DISTANCE_THRESHOLD + 1), 0.0D, 1.0D);
/* 257 */     return (e > 0.5D) ? null : (RegistryEntry<Biome>)mutableObject.getValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public static void tickLeavesAndFluids(ChunkRegion chunkRegion, Chunk chunk) {
/* 262 */     ChunkPos chunkPos = chunk.getPos();
/* 263 */     boolean bl = chunk.usesOldNoise();
/* 264 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/* 265 */     BlockPos blockPos = new BlockPos(chunkPos.getStartX(), 0, chunkPos.getStartZ());
/* 266 */     BlendingData blendingData = chunk.getBlendingData();
/* 267 */     if (blendingData == null)
/* 268 */       return;  int i = blendingData.getOldHeightLimit().getBottomY();
/* 269 */     int j = blendingData.getOldHeightLimit().getTopYInclusive();
/* 270 */     if (bl) {
/* 271 */       for (int k = 0; k < 16; k++) {
/* 272 */         for (int l = 0; l < 16; l++) {
/* 273 */           tickLeavesAndFluids(chunk, (BlockPos)mutable.set((Vec3i)blockPos, k, i - 1, l));
/* 274 */           tickLeavesAndFluids(chunk, (BlockPos)mutable.set((Vec3i)blockPos, k, i, l));
/* 275 */           tickLeavesAndFluids(chunk, (BlockPos)mutable.set((Vec3i)blockPos, k, j, l));
/* 276 */           tickLeavesAndFluids(chunk, (BlockPos)mutable.set((Vec3i)blockPos, k, j + 1, l));
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/* 281 */     for (Direction direction : Direction.Type.HORIZONTAL) {
/* 282 */       if (chunkRegion.getChunk(chunkPos.x + direction.getOffsetX(), chunkPos.z + direction.getOffsetZ()).usesOldNoise() == bl)
/* 283 */         continue;  int m = (direction == Direction.EAST) ? 15 : 0;
/* 284 */       int n = (direction == Direction.WEST) ? 0 : 15;
/* 285 */       int o = (direction == Direction.SOUTH) ? 15 : 0;
/* 286 */       int p = (direction == Direction.NORTH) ? 0 : 15;
/*     */       
/* 288 */       for (int q = m; q <= n; q++) {
/* 289 */         for (int r = o; r <= p; r++) {
/* 290 */           int s = Math.min(j, chunk.sampleHeightmap(Heightmap.Type.MOTION_BLOCKING, q, r)) + 1;
/*     */           
/* 292 */           for (int t = i; t < s; t++) {
/* 293 */             tickLeavesAndFluids(chunk, (BlockPos)mutable.set((Vec3i)blockPos, q, t, r));
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void tickLeavesAndFluids(Chunk chunk, BlockPos pos) {
/* 303 */     BlockState blockState = chunk.getBlockState(pos);
/* 304 */     if (blockState.isIn(BlockTags.LEAVES)) {
/* 305 */       chunk.markBlockForPostProcessing(pos);
/*     */     }
/*     */     
/* 308 */     FluidState fluidState = chunk.getFluidState(pos);
/* 309 */     if (!fluidState.isEmpty()) {
/* 310 */       chunk.markBlockForPostProcessing(pos);
/*     */     }
/*     */   }
/*     */   
/*     */   public static void createCarvingMasks(StructureWorldAccess world, ProtoChunk chunk) {
/* 315 */     ChunkPos chunkPos = chunk.getPos();
/* 316 */     ImmutableMap.Builder<EightWayDirection, BlendingData> builder = ImmutableMap.builder();
/*     */     
/* 318 */     for (EightWayDirection eightWayDirection : EightWayDirection.values()) {
/* 319 */       int i = chunkPos.x + eightWayDirection.getOffsetX();
/* 320 */       int j = chunkPos.z + eightWayDirection.getOffsetZ();
/* 321 */       BlendingData blendingData = world.getChunk(i, j).getBlendingData();
/* 322 */       if (blendingData != null) {
/* 323 */         builder.put(eightWayDirection, blendingData);
/*     */       }
/*     */     } 
/*     */     
/* 327 */     ImmutableMap<EightWayDirection, BlendingData> immutableMap = builder.build();
/* 328 */     if (!chunk.usesOldNoise() && immutableMap.isEmpty())
/* 329 */       return;  DistanceFunction distanceFunction = createClosestDistanceFunction(chunk.getBlendingData(), (Map<EightWayDirection, BlendingData>)immutableMap);
/* 330 */     CarvingMask.MaskPredicate maskPredicate = (offsetX, y, offsetZ) -> {
/*     */         double d = offsetX + 0.5D + OFFSET_NOISE.sample(offsetX, y, offsetZ) * 4.0D;
/*     */         double e = y + 0.5D + OFFSET_NOISE.sample(y, offsetZ, offsetX) * 4.0D;
/*     */         double f = offsetZ + 0.5D + OFFSET_NOISE.sample(offsetZ, offsetX, y) * 4.0D;
/*     */         return (distanceFunction.getDistance(d, e, f) < 4.0D);
/*     */       };
/* 336 */     chunk.getOrCreateCarvingMask().setMaskPredicate(maskPredicate);
/*     */   }
/*     */ 
/*     */   
/*     */   public static DistanceFunction createClosestDistanceFunction(@Nullable BlendingData data, Map<EightWayDirection, BlendingData> neighborData) {
/* 341 */     List<DistanceFunction> list = Lists.newArrayList();
/* 342 */     if (data != null) {
/* 343 */       list.add(createDistanceFunction(null, data));
/*     */     }
/*     */     
/* 346 */     neighborData.forEach((direction, datax) -> list.add(createDistanceFunction(direction, datax)));
/* 347 */     return (offsetX, y, offsetZ) -> {
/*     */         double d = Double.POSITIVE_INFINITY;
/*     */         for (DistanceFunction distanceFunction : list) {
/*     */           double e = distanceFunction.getDistance(offsetX, y, offsetZ);
/*     */           if (e < d) {
/*     */             d = e;
/*     */           }
/*     */         } 
/*     */         return d;
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static DistanceFunction createDistanceFunction(@Nullable EightWayDirection direction, BlendingData data) {
/* 362 */     double d = 0.0D;
/* 363 */     double e = 0.0D;
/* 364 */     if (direction != null) {
/* 365 */       for (Direction direction2 : direction.getDirections()) {
/* 366 */         d += (direction2.getOffsetX() * 16);
/* 367 */         e += (direction2.getOffsetZ() * 16);
/*     */       } 
/*     */     }
/*     */     
/* 371 */     double f = d;
/* 372 */     double g = e;
/* 373 */     double h = data.getOldHeightLimit().getHeight() / 2.0D;
/* 374 */     double i = data.getOldHeightLimit().getBottomY() + h;
/* 375 */     return (offsetX, y, offsetZ) -> getDistance(offsetX - 8.0D - d, y - e, offsetZ - 8.0D - f, 8.0D, g, 8.0D);
/*     */   }
/*     */   
/*     */   private static double getDistance(double x1, double y1, double z1, double x2, double y2, double z2) {
/* 379 */     double d = Math.abs(x1) - x2;
/* 380 */     double e = Math.abs(y1) - y2;
/* 381 */     double f = Math.abs(z1) - z2;
/* 382 */     return MathHelper.magnitude(Math.max(0.0D, d), Math.max(0.0D, e), Math.max(0.0D, f));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\chunk\Blender.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */