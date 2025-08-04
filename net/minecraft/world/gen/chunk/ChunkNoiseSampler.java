/*     */ package net.minecraft.world.gen.chunk;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import it.unimi.dsi.fastutil.longs.Long2IntMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.util.dynamic.CodecHolder;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.math.ColumnPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.HeightLimitView;
/*     */ import net.minecraft.world.biome.source.BiomeCoords;
/*     */ import net.minecraft.world.biome.source.util.MultiNoiseUtil;
/*     */ import net.minecraft.world.chunk.Chunk;
/*     */ import net.minecraft.world.gen.ChainedBlockSource;
/*     */ import net.minecraft.world.gen.OreVeinSampler;
/*     */ import net.minecraft.world.gen.densityfunction.DensityFunction;
/*     */ import net.minecraft.world.gen.densityfunction.DensityFunctionTypes;
/*     */ import net.minecraft.world.gen.noise.NoiseConfig;
/*     */ import net.minecraft.world.gen.noise.NoiseRouter;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ public class ChunkNoiseSampler
/*     */   implements DensityFunction.EachApplier, DensityFunction.NoisePos
/*     */ {
/*     */   private final GenerationShapeConfig generationShapeConfig;
/*     */   final int horizontalCellCount;
/*     */   final int verticalCellCount;
/*     */   final int minimumCellY;
/*     */   private final int startCellX;
/*     */   private final int startCellZ;
/*     */   final int startBiomeX;
/*     */   final int startBiomeZ;
/*     */   final List<DensityInterpolator> interpolators;
/*     */   final List<CellCache> caches;
/*     */   
/*     */   public static ChunkNoiseSampler create(Chunk chunk, NoiseConfig noiseConfig, DensityFunctionTypes.Beardifying beardifying, ChunkGeneratorSettings chunkGeneratorSettings, AquiferSampler.FluidLevelSampler fluidLevelSampler, Blender blender) {
/* 107 */     GenerationShapeConfig generationShapeConfig = chunkGeneratorSettings.generationShapeConfig().trimHeight((HeightLimitView)chunk);
/* 108 */     ChunkPos chunkPos = chunk.getPos();
/* 109 */     int i = 16 / generationShapeConfig.horizontalCellBlockCount();
/*     */     
/* 111 */     return new ChunkNoiseSampler(i, noiseConfig, chunkPos.getStartX(), chunkPos.getStartZ(), generationShapeConfig, beardifying, chunkGeneratorSettings, fluidLevelSampler, blender);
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
/*     */ 
/*     */   
/* 126 */   private final Map<DensityFunction, DensityFunction> actualDensityFunctionCache = new HashMap<>(); private final Long2IntMap surfaceHeightEstimateCache = (Long2IntMap)new Long2IntOpenHashMap(); private final AquiferSampler aquiferSampler; private final DensityFunction initialDensityWithoutJaggedness; private final BlockStateSampler blockStateSampler; private final Blender blender; private final FlatCache cachedBlendAlphaDensityFunction; private final FlatCache cachedBlendOffsetDensityFunction; private final DensityFunctionTypes.Beardifying beardifying; private long lastBlendingColumnPos = ChunkPos.MARKER; private Blender.BlendResult lastBlendingResult = new Blender.BlendResult(1.0D, 0.0D); final int horizontalBiomeEnd; final int horizontalCellBlockCount; final int verticalCellBlockCount; boolean isInInterpolationLoop; boolean isSamplingForCaches; private int startBlockX; int startBlockY; private int startBlockZ; int cellBlockX; int cellBlockY; int cellBlockZ; long sampleUniqueIndex; long cacheOnceUniqueIndex; int index; private final DensityFunction.EachApplier interpolationEachApplier = new DensityFunction.EachApplier(this) { public DensityFunction.NoisePos at(int index) { this.field_36595.startBlockY = (index + this.field_36595.minimumCellY) * this.field_36595.verticalCellBlockCount; this.field_36595.sampleUniqueIndex++; this.field_36595.cellBlockY = 0; this.field_36595.index = index; return this.field_36595; } public void fill(double[] densities, DensityFunction densityFunction) { for (int i = 0; i < this.field_36595.verticalCellCount + 1; i++) { this.field_36595.startBlockY = (i + this.field_36595.minimumCellY) * this.field_36595.verticalCellBlockCount; this.field_36595.sampleUniqueIndex++; this.field_36595.cellBlockY = 0; this.field_36595.index = i; densities[i] = densityFunction.sample(this.field_36595); }  } }; public ChunkNoiseSampler(int horizontalCellCount, NoiseConfig noiseConfig, int startBlockX, int startBlockZ, GenerationShapeConfig generationShapeConfig, DensityFunctionTypes.Beardifying beardifying, ChunkGeneratorSettings chunkGeneratorSettings, AquiferSampler.FluidLevelSampler fluidLevelSampler, Blender blender) { this.generationShapeConfig = generationShapeConfig;
/* 127 */     this.horizontalCellBlockCount = generationShapeConfig.horizontalCellBlockCount();
/* 128 */     this.verticalCellBlockCount = generationShapeConfig.verticalCellBlockCount();
/* 129 */     this.horizontalCellCount = horizontalCellCount;
/* 130 */     this.verticalCellCount = MathHelper.floorDiv(generationShapeConfig.height(), this.verticalCellBlockCount);
/* 131 */     this.minimumCellY = MathHelper.floorDiv(generationShapeConfig.minimumY(), this.verticalCellBlockCount);
/* 132 */     this.startCellX = Math.floorDiv(startBlockX, this.horizontalCellBlockCount);
/* 133 */     this.startCellZ = Math.floorDiv(startBlockZ, this.horizontalCellBlockCount);
/* 134 */     this.interpolators = Lists.newArrayList();
/* 135 */     this.caches = Lists.newArrayList();
/* 136 */     this.startBiomeX = BiomeCoords.fromBlock(startBlockX);
/* 137 */     this.startBiomeZ = BiomeCoords.fromBlock(startBlockZ);
/* 138 */     this.horizontalBiomeEnd = BiomeCoords.fromBlock(horizontalCellCount * this.horizontalCellBlockCount);
/* 139 */     this.blender = blender;
/* 140 */     this.beardifying = beardifying;
/* 141 */     this.cachedBlendAlphaDensityFunction = new FlatCache(this, new BlendAlphaDensityFunction(this), false);
/* 142 */     this.cachedBlendOffsetDensityFunction = new FlatCache(this, new BlendOffsetDensityFunction(this), false);
/*     */     
/* 144 */     for (int i = 0; i <= this.horizontalBiomeEnd; i++) {
/* 145 */       int j = this.startBiomeX + i;
/* 146 */       int k = BiomeCoords.toBlock(j);
/*     */       
/* 148 */       for (int l = 0; l <= this.horizontalBiomeEnd; l++) {
/* 149 */         int m = this.startBiomeZ + l;
/* 150 */         int n = BiomeCoords.toBlock(m);
/* 151 */         Blender.BlendResult blendResult = blender.calculate(k, n);
/* 152 */         this.cachedBlendAlphaDensityFunction.cache[i][l] = blendResult.alpha();
/* 153 */         this.cachedBlendOffsetDensityFunction.cache[i][l] = blendResult.blendingOffset();
/*     */       } 
/*     */     } 
/*     */     
/* 157 */     NoiseRouter noiseRouter = noiseConfig.getNoiseRouter();
/* 158 */     NoiseRouter noiseRouter2 = noiseRouter.apply(this::getActualDensityFunction);
/* 159 */     if (!chunkGeneratorSettings.hasAquifers()) {
/* 160 */       this.aquiferSampler = AquiferSampler.seaLevel(fluidLevelSampler);
/*     */     } else {
/* 162 */       int k = ChunkSectionPos.getSectionCoord(startBlockX);
/* 163 */       int l = ChunkSectionPos.getSectionCoord(startBlockZ);
/* 164 */       this.aquiferSampler = AquiferSampler.aquifer(this, new ChunkPos(k, l), noiseRouter2, noiseConfig
/*     */ 
/*     */ 
/*     */           
/* 168 */           .getAquiferRandomDeriver(), generationShapeConfig
/* 169 */           .minimumY(), generationShapeConfig
/* 170 */           .height(), fluidLevelSampler);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 175 */     List<BlockStateSampler> list = new ArrayList<>();
/*     */     
/* 177 */     DensityFunction densityFunction = DensityFunctionTypes.cacheAllInCell(DensityFunctionTypes.add(noiseRouter2.finalDensity(), (DensityFunction)DensityFunctionTypes.Beardifier.INSTANCE)).apply(this::getActualDensityFunction);
/*     */ 
/*     */     
/* 180 */     list.add(pos -> this.aquiferSampler.apply(pos, densityFunction.sample(pos)));
/* 181 */     if (chunkGeneratorSettings.oreVeins()) {
/* 182 */       list.add(OreVeinSampler.create(noiseRouter2.veinToggle(), noiseRouter2.veinRidged(), noiseRouter2.veinGap(), noiseConfig.getOreRandomDeriver()));
/*     */     }
/*     */     
/* 185 */     this.blockStateSampler = (BlockStateSampler)new ChainedBlockSource(list.<BlockStateSampler>toArray(new BlockStateSampler[0]));
/* 186 */     this.initialDensityWithoutJaggedness = noiseRouter2.initialDensityWithoutJaggedness(); }
/*     */ 
/*     */   
/*     */   protected MultiNoiseUtil.MultiNoiseSampler createMultiNoiseSampler(NoiseRouter noiseRouter, List<MultiNoiseUtil.NoiseHypercube> spawnTarget) {
/* 190 */     return new MultiNoiseUtil.MultiNoiseSampler(noiseRouter
/* 191 */         .temperature().apply(this::getActualDensityFunction), noiseRouter
/* 192 */         .vegetation().apply(this::getActualDensityFunction), noiseRouter
/* 193 */         .continents().apply(this::getActualDensityFunction), noiseRouter
/* 194 */         .erosion().apply(this::getActualDensityFunction), noiseRouter
/* 195 */         .depth().apply(this::getActualDensityFunction), noiseRouter
/* 196 */         .ridges().apply(this::getActualDensityFunction), spawnTarget);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected BlockState sampleBlockState() {
/* 203 */     return this.blockStateSampler.sample(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public int blockX() {
/* 208 */     return this.startBlockX + this.cellBlockX;
/*     */   }
/*     */ 
/*     */   
/*     */   public int blockY() {
/* 213 */     return this.startBlockY + this.cellBlockY;
/*     */   }
/*     */ 
/*     */   
/*     */   public int blockZ() {
/* 218 */     return this.startBlockZ + this.cellBlockZ;
/*     */   }
/*     */   
/*     */   public int estimateSurfaceHeight(int blockX, int blockZ) {
/* 222 */     int i = BiomeCoords.toBlock(BiomeCoords.fromBlock(blockX));
/* 223 */     int j = BiomeCoords.toBlock(BiomeCoords.fromBlock(blockZ));
/* 224 */     return this.surfaceHeightEstimateCache.computeIfAbsent(ColumnPos.pack(i, j), this::calculateSurfaceHeightEstimate);
/*     */   }
/*     */   
/*     */   private int calculateSurfaceHeightEstimate(long columnPos) {
/* 228 */     int i = ColumnPos.getX(columnPos);
/* 229 */     int j = ColumnPos.getZ(columnPos);
/* 230 */     int k = this.generationShapeConfig.minimumY();
/*     */     int l;
/* 232 */     for (l = k + this.generationShapeConfig.height(); l >= k; l -= this.verticalCellBlockCount) {
/* 233 */       if (this.initialDensityWithoutJaggedness.sample((DensityFunction.NoisePos)new DensityFunction.UnblendedNoisePos(i, l, j)) > 0.390625D) {
/* 234 */         return l;
/*     */       }
/*     */     } 
/*     */     
/* 238 */     return Integer.MAX_VALUE;
/*     */   }
/*     */ 
/*     */   
/*     */   public Blender getBlender() {
/* 243 */     return this.blender;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void sampleDensity(boolean start, int cellX) {
/* 254 */     this.startBlockX = cellX * this.horizontalCellBlockCount;
/* 255 */     this.cellBlockX = 0;
/*     */     
/* 257 */     for (int i = 0; i < this.horizontalCellCount + 1; i++) {
/* 258 */       int j = this.startCellZ + i;
/* 259 */       this.startBlockZ = j * this.horizontalCellBlockCount;
/* 260 */       this.cellBlockZ = 0;
/* 261 */       this.cacheOnceUniqueIndex++;
/*     */       
/* 263 */       for (DensityInterpolator densityInterpolator : this.interpolators) {
/* 264 */         double[] ds = (start ? densityInterpolator.startDensityBuffer : densityInterpolator.endDensityBuffer)[i];
/* 265 */         densityInterpolator.fill(ds, this.interpolationEachApplier);
/*     */       } 
/*     */     } 
/*     */     
/* 269 */     this.cacheOnceUniqueIndex++;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void sampleStartDensity() {
/* 278 */     if (this.isInInterpolationLoop) {
/* 279 */       throw new IllegalStateException("Staring interpolation twice");
/*     */     }
/* 281 */     this.isInInterpolationLoop = true;
/* 282 */     this.sampleUniqueIndex = 0L;
/* 283 */     sampleDensity(true, this.startCellX);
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
/*     */   public void sampleEndDensity(int cellX) {
/* 295 */     sampleDensity(false, this.startCellX + cellX + 1);
/* 296 */     this.startBlockX = (this.startCellX + cellX) * this.horizontalCellBlockCount;
/*     */   }
/*     */   
/*     */   public ChunkNoiseSampler at(int i) {
/* 300 */     int j = Math.floorMod(i, this.horizontalCellBlockCount);
/* 301 */     int k = Math.floorDiv(i, this.horizontalCellBlockCount);
/* 302 */     int l = Math.floorMod(k, this.horizontalCellBlockCount);
/* 303 */     int m = this.verticalCellBlockCount - 1 - Math.floorDiv(k, this.horizontalCellBlockCount);
/* 304 */     this.cellBlockX = l;
/* 305 */     this.cellBlockY = m;
/* 306 */     this.cellBlockZ = j;
/* 307 */     this.index = i;
/* 308 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public void fill(double[] densities, DensityFunction densityFunction) {
/* 313 */     this.index = 0;
/*     */     
/* 315 */     for (int i = this.verticalCellBlockCount - 1; i >= 0; i--) {
/* 316 */       this.cellBlockY = i;
/*     */       
/* 318 */       for (int j = 0; j < this.horizontalCellBlockCount; j++) {
/* 319 */         this.cellBlockX = j;
/*     */         
/* 321 */         for (int k = 0; k < this.horizontalCellBlockCount; k++) {
/* 322 */           this.cellBlockZ = k;
/* 323 */           densities[this.index++] = densityFunction.sample(this);
/*     */         } 
/*     */       } 
/*     */     } 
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
/*     */ 
/*     */   
/*     */   public void onSampledCellCorners(int cellY, int cellZ) {
/* 342 */     for (DensityInterpolator densityInterpolator : this.interpolators) {
/* 343 */       densityInterpolator.onSampledCellCorners(cellY, cellZ);
/*     */     }
/*     */     
/* 346 */     this.isSamplingForCaches = true;
/* 347 */     this.startBlockY = (cellY + this.minimumCellY) * this.verticalCellBlockCount;
/* 348 */     this.startBlockZ = (this.startCellZ + cellZ) * this.horizontalCellBlockCount;
/* 349 */     this.cacheOnceUniqueIndex++;
/*     */     
/* 351 */     for (CellCache cellCache : this.caches) {
/* 352 */       cellCache.delegate.fill(cellCache.cache, this);
/*     */     }
/*     */     
/* 355 */     this.cacheOnceUniqueIndex++;
/* 356 */     this.isSamplingForCaches = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void interpolateY(int blockY, double deltaY) {
/* 366 */     this.cellBlockY = blockY - this.startBlockY;
/*     */     
/* 368 */     for (DensityInterpolator densityInterpolator : this.interpolators) {
/* 369 */       densityInterpolator.interpolateY(deltaY);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void interpolateX(int blockX, double deltaX) {
/* 380 */     this.cellBlockX = blockX - this.startBlockX;
/*     */     
/* 382 */     for (DensityInterpolator densityInterpolator : this.interpolators) {
/* 383 */       densityInterpolator.interpolateX(deltaX);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void interpolateZ(int blockZ, double deltaZ) {
/* 394 */     this.cellBlockZ = blockZ - this.startBlockZ;
/* 395 */     this.sampleUniqueIndex++;
/*     */     
/* 397 */     for (DensityInterpolator densityInterpolator : this.interpolators) {
/* 398 */       densityInterpolator.interpolateZ(deltaZ);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stopInterpolation() {
/* 406 */     if (!this.isInInterpolationLoop) {
/* 407 */       throw new IllegalStateException("Staring interpolation twice");
/*     */     }
/* 409 */     this.isInInterpolationLoop = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void swapBuffers() {
/* 417 */     this.interpolators.forEach(DensityInterpolator::swapBuffers);
/*     */   }
/*     */   
/*     */   public AquiferSampler getAquiferSampler() {
/* 421 */     return this.aquiferSampler;
/*     */   }
/*     */   
/*     */   protected int getHorizontalCellBlockCount() {
/* 425 */     return this.horizontalCellBlockCount;
/*     */   }
/*     */   
/*     */   protected int getVerticalCellBlockCount() {
/* 429 */     return this.verticalCellBlockCount;
/*     */   }
/*     */   
/*     */   Blender.BlendResult calculateBlendResult(int blockX, int blockZ) {
/* 433 */     long l = ChunkPos.toLong(blockX, blockZ);
/* 434 */     if (this.lastBlendingColumnPos == l) {
/* 435 */       return this.lastBlendingResult;
/*     */     }
/* 437 */     this.lastBlendingColumnPos = l;
/* 438 */     Blender.BlendResult blendResult = this.blender.calculate(blockX, blockZ);
/* 439 */     this.lastBlendingResult = blendResult;
/* 440 */     return blendResult;
/*     */   } private class BlendAlphaDensityFunction implements ParentedNoiseType {
/*     */     BlendAlphaDensityFunction(ChunkNoiseSampler chunkNoiseSampler) {} public DensityFunction wrapped() { return (DensityFunction)DensityFunctionTypes.BlendAlpha.INSTANCE; } public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) { return wrapped().apply(visitor); } public double sample(DensityFunction.NoisePos pos) { return this.field_36597.calculateBlendResult(pos.blockX(), pos.blockZ()).alpha(); } public void fill(double[] densities, DensityFunction.EachApplier applier) { applier.fill(densities, this); } public double minValue() { return 0.0D; } public double maxValue() { return 1.0D; } public CodecHolder<? extends DensityFunction> getCodecHolder() { return DensityFunctionTypes.BlendAlpha.CODEC; } } private class BlendOffsetDensityFunction implements ParentedNoiseType {
/*     */     BlendOffsetDensityFunction(ChunkNoiseSampler chunkNoiseSampler) {} public DensityFunction wrapped() { return (DensityFunction)DensityFunctionTypes.BlendOffset.INSTANCE; } public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) { return wrapped().apply(visitor); } public double sample(DensityFunction.NoisePos pos) { return this.field_36598.calculateBlendResult(pos.blockX(), pos.blockZ()).blendingOffset(); } public void fill(double[] densities, DensityFunction.EachApplier applier) { applier.fill(densities, this); }
/*     */     public double minValue() { return Double.NEGATIVE_INFINITY; }
/*     */     public double maxValue() { return Double.POSITIVE_INFINITY; }
/*     */     public CodecHolder<? extends DensityFunction> getCodecHolder() { return DensityFunctionTypes.BlendOffset.CODEC; } }
/*     */   private static class Cache2D implements DensityFunctionTypes.Wrapper, ParentedNoiseType {
/*     */     private final DensityFunction delegate; private long lastSamplingColumnPos; private double lastSamplingResult;
/*     */     Cache2D(DensityFunction delegate) { this.lastSamplingColumnPos = ChunkPos.MARKER; this.delegate = delegate; }
/*     */     public double sample(DensityFunction.NoisePos pos) { int i = pos.blockX(); int j = pos.blockZ(); long l = ChunkPos.toLong(i, j); if (this.lastSamplingColumnPos == l) return this.lastSamplingResult;  this.lastSamplingColumnPos = l; double d = this.delegate.sample(pos); this.lastSamplingResult = d; return d; }
/*     */     public void fill(double[] densities, DensityFunction.EachApplier applier) { this.delegate.fill(densities, applier); }
/*     */     public DensityFunction wrapped() { return this.delegate; }
/*     */     public DensityFunctionTypes.Wrapping.Type type() { return DensityFunctionTypes.Wrapping.Type.CACHE2D; } }
/* 454 */   protected DensityFunction getActualDensityFunction(DensityFunction function) { return this.actualDensityFunctionCache.computeIfAbsent(function, this::getActualDensityFunctionImpl); }
/*     */   private class CacheOnce implements DensityFunctionTypes.Wrapper, ParentedNoiseType {
/*     */     private final DensityFunction delegate;
/*     */     private long sampleUniqueIndex;
/*     */     private long cacheOnceUniqueIndex;
/*     */     private double lastSamplingResult;
/*     */     @Nullable private double[] cache; CacheOnce(ChunkNoiseSampler chunkNoiseSampler, DensityFunction delegate) { this.delegate = delegate; } public double sample(DensityFunction.NoisePos pos) { if (pos != this.field_36605) return this.delegate.sample(pos);  if (this.cache != null && this.cacheOnceUniqueIndex == this.field_36605.cacheOnceUniqueIndex) return this.cache[this.field_36605.index];  if (this.sampleUniqueIndex == this.field_36605.sampleUniqueIndex)
/* 461 */         return this.lastSamplingResult;  this.sampleUniqueIndex = this.field_36605.sampleUniqueIndex; double d = this.delegate.sample(pos); this.lastSamplingResult = d; return d; } public void fill(double[] densities, DensityFunction.EachApplier applier) { if (this.cache != null && this.cacheOnceUniqueIndex == this.field_36605.cacheOnceUniqueIndex) { System.arraycopy(this.cache, 0, densities, 0, densities.length); return; }  wrapped().fill(densities, applier); if (this.cache != null && this.cache.length == densities.length) { System.arraycopy(densities, 0, this.cache, 0, densities.length); } else { this.cache = (double[])densities.clone(); }  this.cacheOnceUniqueIndex = this.field_36605.cacheOnceUniqueIndex; } public DensityFunction wrapped() { return this.delegate; } public DensityFunctionTypes.Wrapping.Type type() { return DensityFunctionTypes.Wrapping.Type.CACHE_ONCE; } } private DensityFunction getActualDensityFunctionImpl(DensityFunction function) { if (function instanceof DensityFunctionTypes.Wrapping) { DensityFunctionTypes.Wrapping wrapping = (DensityFunctionTypes.Wrapping)function;
/* 462 */       switch (null.field_36596[wrapping.type().ordinal()]) { default: throw new MatchException(null, null);case 1: case 2: case 3: case 4: case 5: break; }  return 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 467 */         new CellCache(this, wrapping.wrapped()); }
/*     */ 
/*     */     
/* 470 */     if (this.blender != Blender.getNoBlending()) {
/* 471 */       if (function == DensityFunctionTypes.BlendAlpha.INSTANCE) {
/* 472 */         return this.cachedBlendAlphaDensityFunction;
/*     */       }
/*     */       
/* 475 */       if (function == DensityFunctionTypes.BlendOffset.INSTANCE) {
/* 476 */         return this.cachedBlendOffsetDensityFunction;
/*     */       }
/*     */     } 
/*     */     
/* 480 */     if (function == DensityFunctionTypes.Beardifier.INSTANCE) {
/* 481 */       return (DensityFunction)this.beardifying;
/*     */     }
/* 483 */     if (function instanceof DensityFunctionTypes.RegistryEntryHolder) { DensityFunctionTypes.RegistryEntryHolder registryEntryHolder = (DensityFunctionTypes.RegistryEntryHolder)function; return (DensityFunction)registryEntryHolder.function().value(); }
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
/*     */ 
/*     */     
/* 904 */     return function; } private class CellCache implements DensityFunctionTypes.Wrapper, ParentedNoiseType { final DensityFunction delegate; final double[] cache; CellCache(ChunkNoiseSampler chunkNoiseSampler, DensityFunction delegate) { this.delegate = delegate; this.cache = new double[chunkNoiseSampler.horizontalCellBlockCount * chunkNoiseSampler.horizontalCellBlockCount * chunkNoiseSampler.verticalCellBlockCount]; chunkNoiseSampler.caches.add(this); } public double sample(DensityFunction.NoisePos pos) { if (pos != this.field_36602) return this.delegate.sample(pos);  if (!this.field_36602.isInInterpolationLoop) throw new IllegalStateException("Trying to sample interpolator outside the interpolation loop");  int i = this.field_36602.cellBlockX; int j = this.field_36602.cellBlockY; int k = this.field_36602.cellBlockZ; if (i >= 0 && j >= 0 && k >= 0 && i < this.field_36602.horizontalCellBlockCount && j < this.field_36602.verticalCellBlockCount && k < this.field_36602.horizontalCellBlockCount) return this.cache[((this.field_36602.verticalCellBlockCount - 1 - j) * this.field_36602.horizontalCellBlockCount + i) * this.field_36602.horizontalCellBlockCount + k];  return this.delegate.sample(pos); } public void fill(double[] densities, DensityFunction.EachApplier applier) { applier.fill(densities, this); } public DensityFunction wrapped() { return this.delegate; } public DensityFunctionTypes.Wrapping.Type type() { return DensityFunctionTypes.Wrapping.Type.CACHE_ALL_IN_CELL; } } public class DensityInterpolator implements DensityFunctionTypes.Wrapper, ParentedNoiseType { double[][] startDensityBuffer; double[][] endDensityBuffer; private final DensityFunction delegate; private double x0y0z0; private double x0y0z1; private double x1y0z0; private double x1y0z1; private double x0y1z0; private double x0y1z1; private double x1y1z0; private double x1y1z1; private double x0z0; private double x1z0; private double x0z1; private double x1z1; private double z0; private double z1; private double result; DensityInterpolator(ChunkNoiseSampler chunkNoiseSampler, DensityFunction delegate) { this.delegate = delegate; this.startDensityBuffer = createBuffer(chunkNoiseSampler.verticalCellCount, chunkNoiseSampler.horizontalCellCount); this.endDensityBuffer = createBuffer(chunkNoiseSampler.verticalCellCount, chunkNoiseSampler.horizontalCellCount); chunkNoiseSampler.interpolators.add(this); } private double[][] createBuffer(int sizeZ, int sizeX) { int i = sizeX + 1; int j = sizeZ + 1; double[][] ds = new double[i][j]; for (int k = 0; k < i; k++) ds[k] = new double[j];  return ds; } void onSampledCellCorners(int cellY, int cellZ) { this.x0y0z0 = this.startDensityBuffer[cellZ][cellY]; this.x0y0z1 = this.startDensityBuffer[cellZ + 1][cellY]; this.x1y0z0 = this.endDensityBuffer[cellZ][cellY]; this.x1y0z1 = this.endDensityBuffer[cellZ + 1][cellY]; this.x0y1z0 = this.startDensityBuffer[cellZ][cellY + 1]; this.x0y1z1 = this.startDensityBuffer[cellZ + 1][cellY + 1]; this.x1y1z0 = this.endDensityBuffer[cellZ][cellY + 1]; this.x1y1z1 = this.endDensityBuffer[cellZ + 1][cellY + 1]; } void interpolateY(double deltaY) { this.x0z0 = MathHelper.lerp(deltaY, this.x0y0z0, this.x0y1z0); this.x1z0 = MathHelper.lerp(deltaY, this.x1y0z0, this.x1y1z0); this.x0z1 = MathHelper.lerp(deltaY, this.x0y0z1, this.x0y1z1); this.x1z1 = MathHelper.lerp(deltaY, this.x1y0z1, this.x1y1z1); } void interpolateX(double deltaX) { this.z0 = MathHelper.lerp(deltaX, this.x0z0, this.x1z0); this.z1 = MathHelper.lerp(deltaX, this.x0z1, this.x1z1); } void interpolateZ(double deltaZ) { this.result = MathHelper.lerp(deltaZ, this.z0, this.z1); } public double sample(DensityFunction.NoisePos pos) { if (pos != this.field_34622) return this.delegate.sample(pos);  if (!this.field_34622.isInInterpolationLoop) throw new IllegalStateException("Trying to sample interpolator outside the interpolation loop");  if (this.field_34622.isSamplingForCaches) return MathHelper.lerp3(this.field_34622.cellBlockX / this.field_34622.horizontalCellBlockCount, this.field_34622.cellBlockY / this.field_34622.verticalCellBlockCount, this.field_34622.cellBlockZ / this.field_34622.horizontalCellBlockCount, this.x0y0z0, this.x1y0z0, this.x0y1z0, this.x1y1z0, this.x0y0z1, this.x1y0z1, this.x0y1z1, this.x1y1z1);  return this.result; } public void fill(double[] densities, DensityFunction.EachApplier applier) { if (this.field_34622.isSamplingForCaches) { applier.fill(densities, this); return; }  wrapped().fill(densities, applier); } public DensityFunction wrapped() { return this.delegate; } private void swapBuffers() { double[][] ds = this.startDensityBuffer; this.startDensityBuffer = this.endDensityBuffer; this.endDensityBuffer = ds; } public DensityFunctionTypes.Wrapping.Type type() { return DensityFunctionTypes.Wrapping.Type.INTERPOLATED; } } private class FlatCache implements DensityFunctionTypes.Wrapper, ParentedNoiseType { private final DensityFunction delegate; final double[][] cache; FlatCache(ChunkNoiseSampler chunkNoiseSampler, DensityFunction delegate, boolean sample) { this.delegate = delegate; this.cache = new double[chunkNoiseSampler.horizontalBiomeEnd + 1][chunkNoiseSampler.horizontalBiomeEnd + 1]; if (sample) for (int i = 0; i <= chunkNoiseSampler.horizontalBiomeEnd; i++) { int j = chunkNoiseSampler.startBiomeX + i; int k = BiomeCoords.toBlock(j); for (int l = 0; l <= chunkNoiseSampler.horizontalBiomeEnd; l++) { int m = chunkNoiseSampler.startBiomeZ + l; int n = BiomeCoords.toBlock(m); this.cache[i][l] = delegate.sample((DensityFunction.NoisePos)new DensityFunction.UnblendedNoisePos(k, 0, n)); }  }   } public double sample(DensityFunction.NoisePos pos) { int i = BiomeCoords.fromBlock(pos.blockX()); int j = BiomeCoords.fromBlock(pos.blockZ()); int k = i - this.field_36611.startBiomeX; int l = j - this.field_36611.startBiomeZ; int m = this.cache.length; return (k >= 0 && l >= 0 && k < m && l < m) ? this.cache[k][l] : this.delegate.sample(pos); } public void fill(double[] densities, DensityFunction.EachApplier applier) { applier.fill(densities, this); } public DensityFunction wrapped() { return this.delegate; } public DensityFunctionTypes.Wrapping.Type type() { return DensityFunctionTypes.Wrapping.Type.FLAT_CACHE; } } private static interface ParentedNoiseType extends DensityFunction { default double maxValue() { return wrapped().maxValue(); }
/*     */ 
/*     */     
/*     */     DensityFunction wrapped();
/*     */     
/*     */     default double minValue() {
/*     */       return wrapped().minValue();
/*     */     } }
/*     */ 
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface BlockStateSampler {
/*     */     @Nullable
/*     */     BlockState sample(DensityFunction.NoisePos param1NoisePos);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\chunk\ChunkNoiseSampler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */