/*     */ package net.minecraft.world.gen.chunk;
/*     */ import com.google.common.base.Suppliers;
/*     */ import com.google.common.collect.Sets;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.text.DecimalFormat;
/*     */ import java.util.List;
/*     */ import java.util.OptionalInt;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.SharedConstants;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.CheckedRandom;
/*     */ import net.minecraft.util.math.random.ChunkRandom;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.math.random.RandomSeed;
/*     */ import net.minecraft.world.ChunkRegion;
/*     */ import net.minecraft.world.HeightLimitView;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.SpawnHelper;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.biome.GenerationSettings;
/*     */ import net.minecraft.world.biome.source.BiomeAccess;
/*     */ import net.minecraft.world.biome.source.BiomeCoords;
/*     */ import net.minecraft.world.biome.source.BiomeSource;
/*     */ import net.minecraft.world.biome.source.BiomeSupplier;
/*     */ import net.minecraft.world.chunk.Chunk;
/*     */ import net.minecraft.world.chunk.ChunkSection;
/*     */ import net.minecraft.world.dimension.DimensionType;
/*     */ import net.minecraft.world.gen.HeightContext;
/*     */ import net.minecraft.world.gen.StructureAccessor;
/*     */ import net.minecraft.world.gen.StructureWeightSampler;
/*     */ import net.minecraft.world.gen.carver.CarverContext;
/*     */ import net.minecraft.world.gen.carver.CarvingMask;
/*     */ import net.minecraft.world.gen.carver.ConfiguredCarver;
/*     */ import net.minecraft.world.gen.densityfunction.DensityFunction;
/*     */ import net.minecraft.world.gen.densityfunction.DensityFunctionTypes;
/*     */ import net.minecraft.world.gen.densityfunction.DensityFunctions;
/*     */ import net.minecraft.world.gen.noise.NoiseConfig;
/*     */ import net.minecraft.world.gen.noise.NoiseRouter;
/*     */ import org.apache.commons.lang3.mutable.MutableObject;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public final class NoiseChunkGenerator extends ChunkGenerator {
/*  60 */   private static final BlockState AIR = Blocks.AIR.getDefaultState(); public static final MapCodec<NoiseChunkGenerator> CODEC; private final RegistryEntry<ChunkGeneratorSettings> settings; private final Supplier<AquiferSampler.FluidLevelSampler> fluidLevelSampler; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)BiomeSource.CODEC.fieldOf("biome_source").forGetter(()), (App)ChunkGeneratorSettings.REGISTRY_CODEC.fieldOf("settings").forGetter(())).apply((Applicative)instance, instance.stable(NoiseChunkGenerator::new))); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NoiseChunkGenerator(BiomeSource biomeSource, RegistryEntry<ChunkGeneratorSettings> settings) {
/*  71 */     super(biomeSource);
/*  72 */     this.settings = settings;
/*  73 */     this.fluidLevelSampler = (Supplier<AquiferSampler.FluidLevelSampler>)Suppliers.memoize(() -> createFluidLevelSampler((ChunkGeneratorSettings)registryEntry.value()));
/*     */   }
/*     */   
/*     */   private static AquiferSampler.FluidLevelSampler createFluidLevelSampler(ChunkGeneratorSettings settings) {
/*  77 */     AquiferSampler.FluidLevel fluidLevel = new AquiferSampler.FluidLevel(-54, Blocks.LAVA.getDefaultState());
/*  78 */     int i = settings.seaLevel();
/*  79 */     AquiferSampler.FluidLevel fluidLevel2 = new AquiferSampler.FluidLevel(i, settings.defaultFluid());
/*  80 */     AquiferSampler.FluidLevel fluidLevel3 = new AquiferSampler.FluidLevel(DimensionType.MIN_HEIGHT * 2, Blocks.AIR.getDefaultState());
/*  81 */     return (x, y, z) -> (y < Math.min(-54, i)) ? fluidLevel2 : fluidLevel3;
/*     */   }
/*     */ 
/*     */   
/*     */   public CompletableFuture<Chunk> populateBiomes(NoiseConfig noiseConfig, Blender blender, StructureAccessor structureAccessor, Chunk chunk) {
/*  86 */     return CompletableFuture.supplyAsync(() -> {
/*     */           populateBiomes(blender, noiseConfig, structureAccessor, chunk);
/*     */           return chunk;
/*  89 */         }Util.getMainWorkerExecutor().named("init_biomes"));
/*     */   }
/*     */ 
/*     */   
/*     */   private void populateBiomes(Blender blender, NoiseConfig noiseConfig, StructureAccessor structureAccessor, Chunk chunk) {
/*  94 */     ChunkNoiseSampler chunkNoiseSampler = chunk.getOrCreateChunkNoiseSampler(chunkx -> createChunkNoiseSampler(chunkx, structureAccessor, blender, noiseConfig));
/*     */     
/*  96 */     BiomeSupplier biomeSupplier = BelowZeroRetrogen.getBiomeSupplier(blender.getBiomeSupplier((BiomeSupplier)this.biomeSource), chunk);
/*  97 */     chunk.populateBiomes(biomeSupplier, chunkNoiseSampler.createMultiNoiseSampler(noiseConfig.getNoiseRouter(), ((ChunkGeneratorSettings)this.settings.value()).spawnTarget()));
/*     */   }
/*     */ 
/*     */   
/*     */   private ChunkNoiseSampler createChunkNoiseSampler(Chunk chunk, StructureAccessor world, Blender blender, NoiseConfig noiseConfig) {
/* 102 */     return ChunkNoiseSampler.create(chunk, noiseConfig, (DensityFunctionTypes.Beardifying)StructureWeightSampler.createStructureWeightSampler(world, chunk.getPos()), (ChunkGeneratorSettings)this.settings.value(), this.fluidLevelSampler.get(), blender);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected MapCodec<? extends ChunkGenerator> getCodec() {
/* 113 */     return (MapCodec)CODEC;
/*     */   }
/*     */   
/*     */   public RegistryEntry<ChunkGeneratorSettings> getSettings() {
/* 117 */     return this.settings;
/*     */   }
/*     */   
/*     */   public boolean matchesSettings(RegistryKey<ChunkGeneratorSettings> settings) {
/* 121 */     return this.settings.matchesKey(settings);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHeight(int x, int z, Heightmap.Type heightmap, HeightLimitView world, NoiseConfig noiseConfig) {
/* 126 */     return sampleHeightmap(world, noiseConfig, x, z, (MutableObject<VerticalBlockSample>)null, heightmap.getBlockPredicate()).orElse(world.getBottomY());
/*     */   }
/*     */ 
/*     */   
/*     */   public VerticalBlockSample getColumnSample(int x, int z, HeightLimitView world, NoiseConfig noiseConfig) {
/* 131 */     MutableObject<VerticalBlockSample> mutableObject = new MutableObject();
/* 132 */     sampleHeightmap(world, noiseConfig, x, z, mutableObject, (Predicate<BlockState>)null);
/* 133 */     return (VerticalBlockSample)mutableObject.getValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public void appendDebugHudText(List<String> text, NoiseConfig noiseConfig, BlockPos pos) {
/* 138 */     DecimalFormat decimalFormat = new DecimalFormat("0.000");
/* 139 */     NoiseRouter noiseRouter = noiseConfig.getNoiseRouter();
/* 140 */     DensityFunction.UnblendedNoisePos unblendedNoisePos = new DensityFunction.UnblendedNoisePos(pos.getX(), pos.getY(), pos.getZ());
/* 141 */     double d = noiseRouter.ridges().sample((DensityFunction.NoisePos)unblendedNoisePos);
/* 142 */     text.add("NoiseRouter T: " + decimalFormat
/*     */         
/* 144 */         .format(noiseRouter.temperature().sample((DensityFunction.NoisePos)unblendedNoisePos)) + " V: " + decimalFormat
/*     */         
/* 146 */         .format(noiseRouter.vegetation().sample((DensityFunction.NoisePos)unblendedNoisePos)) + " C: " + decimalFormat
/*     */         
/* 148 */         .format(noiseRouter.continents().sample((DensityFunction.NoisePos)unblendedNoisePos)) + " E: " + decimalFormat
/*     */         
/* 150 */         .format(noiseRouter.erosion().sample((DensityFunction.NoisePos)unblendedNoisePos)) + " D: " + decimalFormat
/*     */         
/* 152 */         .format(noiseRouter.depth().sample((DensityFunction.NoisePos)unblendedNoisePos)) + " W: " + decimalFormat
/*     */         
/* 154 */         .format(d) + " PV: " + decimalFormat
/*     */         
/* 156 */         .format(DensityFunctions.getPeaksValleysNoise((float)d)) + " AS: " + decimalFormat
/*     */         
/* 158 */         .format(noiseRouter.initialDensityWithoutJaggedness().sample((DensityFunction.NoisePos)unblendedNoisePos)) + " N: " + decimalFormat
/*     */         
/* 160 */         .format(noiseRouter.finalDensity().sample((DensityFunction.NoisePos)unblendedNoisePos)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private OptionalInt sampleHeightmap(HeightLimitView world, NoiseConfig noiseConfig, int x, int z, @Nullable MutableObject<VerticalBlockSample> columnSample, @Nullable Predicate<BlockState> stopPredicate) {
/*     */     BlockState[] blockStates;
/* 172 */     GenerationShapeConfig generationShapeConfig = ((ChunkGeneratorSettings)this.settings.value()).generationShapeConfig().trimHeight(world);
/* 173 */     int i = generationShapeConfig.verticalCellBlockCount();
/* 174 */     int j = generationShapeConfig.minimumY();
/* 175 */     int k = MathHelper.floorDiv(j, i);
/* 176 */     int l = MathHelper.floorDiv(generationShapeConfig.height(), i);
/* 177 */     if (l <= 0) {
/* 178 */       return OptionalInt.empty();
/*     */     }
/*     */     
/* 181 */     if (columnSample == null) {
/* 182 */       blockStates = null;
/*     */     } else {
/* 184 */       blockStates = new BlockState[generationShapeConfig.height()];
/* 185 */       columnSample.setValue(new VerticalBlockSample(j, blockStates));
/*     */     } 
/*     */     
/* 188 */     int m = generationShapeConfig.horizontalCellBlockCount();
/* 189 */     int n = Math.floorDiv(x, m);
/* 190 */     int o = Math.floorDiv(z, m);
/* 191 */     int p = Math.floorMod(x, m);
/* 192 */     int q = Math.floorMod(z, m);
/* 193 */     int r = n * m;
/* 194 */     int s = o * m;
/* 195 */     double d = p / m;
/* 196 */     double e = q / m;
/*     */     
/* 198 */     ChunkNoiseSampler chunkNoiseSampler = new ChunkNoiseSampler(1, noiseConfig, r, s, generationShapeConfig, (DensityFunctionTypes.Beardifying)DensityFunctionTypes.Beardifier.INSTANCE, (ChunkGeneratorSettings)this.settings.value(), this.fluidLevelSampler.get(), Blender.getNoBlending());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 208 */     chunkNoiseSampler.sampleStartDensity();
/* 209 */     chunkNoiseSampler.sampleEndDensity(0);
/*     */     
/* 211 */     for (int t = l - 1; t >= 0; t--) {
/* 212 */       chunkNoiseSampler.onSampledCellCorners(t, 0);
/*     */       
/* 214 */       for (int u = i - 1; u >= 0; u--) {
/* 215 */         int v = (k + t) * i + u;
/* 216 */         double f = u / i;
/* 217 */         chunkNoiseSampler.interpolateY(v, f);
/* 218 */         chunkNoiseSampler.interpolateX(x, d);
/* 219 */         chunkNoiseSampler.interpolateZ(z, e);
/* 220 */         BlockState blockState = chunkNoiseSampler.sampleBlockState();
/* 221 */         BlockState blockState2 = (blockState == null) ? ((ChunkGeneratorSettings)this.settings.value()).defaultBlock() : blockState;
/* 222 */         if (blockStates != null) {
/* 223 */           int w = t * i + u;
/* 224 */           blockStates[w] = blockState2;
/*     */         } 
/*     */         
/* 227 */         if (stopPredicate != null && stopPredicate.test(blockState2)) {
/* 228 */           chunkNoiseSampler.stopInterpolation();
/* 229 */           return OptionalInt.of(v + 1);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 234 */     chunkNoiseSampler.stopInterpolation();
/* 235 */     return OptionalInt.empty();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void buildSurface(ChunkRegion region, StructureAccessor structures, NoiseConfig noiseConfig, Chunk chunk) {
/* 241 */     if (!SharedConstants.isOutsideGenerationArea(chunk.getPos())) {
/* 242 */       HeightContext heightContext = new HeightContext(this, (HeightLimitView)region);
/* 243 */       buildSurface(chunk, heightContext, noiseConfig, structures, region.getBiomeAccess(), region.getRegistryManager().getOrThrow(RegistryKeys.BIOME), Blender.getBlender(region));
/*     */       return;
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @VisibleForTesting
/*     */   public void buildSurface(Chunk chunk, HeightContext heightContext, NoiseConfig noiseConfig, StructureAccessor structureAccessor, BiomeAccess biomeAccess, Registry<Biome> biomeRegistry, Blender blender) {
/* 266 */     ChunkNoiseSampler chunkNoiseSampler = chunk.getOrCreateChunkNoiseSampler(chunkx -> createChunkNoiseSampler(chunkx, structureAccessor, blender, noiseConfig));
/*     */     
/* 268 */     ChunkGeneratorSettings chunkGeneratorSettings = (ChunkGeneratorSettings)this.settings.value();
/* 269 */     noiseConfig.getSurfaceBuilder().buildSurface(noiseConfig, biomeAccess, biomeRegistry, chunkGeneratorSettings.usesLegacyRandom(), heightContext, chunk, chunkNoiseSampler, chunkGeneratorSettings.surfaceRule());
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
/*     */   public void carve(ChunkRegion chunkRegion, long seed, NoiseConfig noiseConfig, BiomeAccess biomeAccess, StructureAccessor structureAccessor, Chunk chunk) {
/* 285 */     BiomeAccess biomeAccess2 = biomeAccess.withSource((biomeX, biomeY, biomeZ) -> this.biomeSource.getBiome(biomeX, biomeY, biomeZ, noiseConfig.getMultiNoiseSampler()));
/*     */     
/* 287 */     ChunkRandom chunkRandom = new ChunkRandom((Random)new CheckedRandom(RandomSeed.getSeed()));
/* 288 */     int i = 8;
/* 289 */     ChunkPos chunkPos = chunk.getPos();
/*     */     
/* 291 */     ChunkNoiseSampler chunkNoiseSampler = chunk.getOrCreateChunkNoiseSampler(chunkx -> createChunkNoiseSampler(chunkx, structureAccessor, Blender.getBlender(chunkRegion), noiseConfig));
/*     */     
/* 293 */     AquiferSampler aquiferSampler = chunkNoiseSampler.getAquiferSampler();
/*     */     
/* 295 */     CarverContext carverContext = new CarverContext(this, chunkRegion.getRegistryManager(), chunk.getHeightLimitView(), chunkNoiseSampler, noiseConfig, ((ChunkGeneratorSettings)this.settings.value()).surfaceRule());
/*     */     
/* 297 */     CarvingMask carvingMask = ((ProtoChunk)chunk).getOrCreateCarvingMask();
/*     */     
/* 299 */     for (int j = -8; j <= 8; j++) {
/* 300 */       for (int k = -8; k <= 8; k++) {
/* 301 */         ChunkPos chunkPos2 = new ChunkPos(chunkPos.x + j, chunkPos.z + k);
/* 302 */         Chunk chunk2 = chunkRegion.getChunk(chunkPos2.x, chunkPos2.z);
/*     */         
/* 304 */         GenerationSettings generationSettings = chunk2.getOrCreateGenerationSettings(() -> getGenerationSettings(this.biomeSource.getBiome(BiomeCoords.fromBlock(chunkPos.getStartX()), 0, BiomeCoords.fromBlock(chunkPos.getStartZ()), noiseConfig.getMultiNoiseSampler())));
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 309 */         Iterable<RegistryEntry<ConfiguredCarver<?>>> iterable = generationSettings.getCarversForStep();
/* 310 */         int l = 0;
/*     */         
/* 312 */         for (RegistryEntry<ConfiguredCarver<?>> registryEntry : iterable) {
/* 313 */           ConfiguredCarver<?> configuredCarver = (ConfiguredCarver)registryEntry.value();
/* 314 */           chunkRandom.setCarverSeed(seed + l, chunkPos2.x, chunkPos2.z);
/* 315 */           if (configuredCarver.shouldCarve((Random)chunkRandom)) {
/* 316 */             Objects.requireNonNull(biomeAccess2); configuredCarver.carve(carverContext, chunk, biomeAccess2::getBiome, (Random)chunkRandom, aquiferSampler, chunkPos2, carvingMask);
/*     */           } 
/*     */           
/* 319 */           l++;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public CompletableFuture<Chunk> populateNoise(Blender blender, NoiseConfig noiseConfig, StructureAccessor structureAccessor, Chunk chunk) {
/* 327 */     GenerationShapeConfig generationShapeConfig = ((ChunkGeneratorSettings)this.settings.value()).generationShapeConfig().trimHeight(chunk.getHeightLimitView());
/* 328 */     int i = generationShapeConfig.minimumY();
/* 329 */     int j = MathHelper.floorDiv(i, generationShapeConfig.verticalCellBlockCount());
/* 330 */     int k = MathHelper.floorDiv(generationShapeConfig.height(), generationShapeConfig.verticalCellBlockCount());
/* 331 */     return (k <= 0) ? CompletableFuture.completedFuture(chunk) : CompletableFuture.supplyAsync(() -> {
/*     */           int l = chunk.getSectionIndex(i * generationShapeConfig.verticalCellBlockCount() - 1 + j);
/*     */           
/*     */           int m = chunk.getSectionIndex(j);
/*     */           
/*     */           Set<ChunkSection> set = Sets.newHashSet();
/*     */           
/*     */           for (int n = l; n >= m; n--) {
/*     */             ChunkSection chunkSection = chunk.getSection(n);
/*     */             
/*     */             chunkSection.lock();
/*     */             
/*     */             set.add(chunkSection);
/*     */           } 
/*     */           try {
/*     */             return populateNoise(blender, structureAccessor, noiseConfig, chunk, k, i);
/*     */           } finally {
/*     */             for (ChunkSection chunkSection3 : set) {
/*     */               chunkSection3.unlock();
/*     */             }
/*     */           } 
/* 352 */         }Util.getMainWorkerExecutor().named("wgen_fill_noise"));
/*     */   }
/*     */ 
/*     */   
/*     */   private Chunk populateNoise(Blender blender, StructureAccessor structureAccessor, NoiseConfig noiseConfig, Chunk chunk, int minimumCellY, int cellHeight) {
/* 357 */     ChunkNoiseSampler chunkNoiseSampler = chunk.getOrCreateChunkNoiseSampler(chunkx -> createChunkNoiseSampler(chunkx, structureAccessor, blender, noiseConfig));
/*     */     
/* 359 */     Heightmap heightmap = chunk.getHeightmap(Heightmap.Type.OCEAN_FLOOR_WG);
/* 360 */     Heightmap heightmap2 = chunk.getHeightmap(Heightmap.Type.WORLD_SURFACE_WG);
/* 361 */     ChunkPos chunkPos = chunk.getPos();
/* 362 */     int i = chunkPos.getStartX();
/* 363 */     int j = chunkPos.getStartZ();
/* 364 */     AquiferSampler aquiferSampler = chunkNoiseSampler.getAquiferSampler();
/* 365 */     chunkNoiseSampler.sampleStartDensity();
/* 366 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/* 367 */     int k = chunkNoiseSampler.getHorizontalCellBlockCount();
/* 368 */     int l = chunkNoiseSampler.getVerticalCellBlockCount();
/* 369 */     int m = 16 / k;
/* 370 */     int n = 16 / k;
/*     */     
/* 372 */     for (int o = 0; o < m; o++) {
/* 373 */       chunkNoiseSampler.sampleEndDensity(o);
/*     */       
/* 375 */       for (int p = 0; p < n; p++) {
/* 376 */         int q = chunk.countVerticalSections() - 1;
/* 377 */         ChunkSection chunkSection = chunk.getSection(q);
/*     */         
/* 379 */         for (int r = cellHeight - 1; r >= 0; r--) {
/* 380 */           chunkNoiseSampler.onSampledCellCorners(r, p);
/*     */           
/* 382 */           for (int s = l - 1; s >= 0; s--) {
/* 383 */             int t = (minimumCellY + r) * l + s;
/* 384 */             int u = t & 0xF;
/* 385 */             int v = chunk.getSectionIndex(t);
/* 386 */             if (q != v) {
/* 387 */               q = v;
/* 388 */               chunkSection = chunk.getSection(v);
/*     */             } 
/*     */             
/* 391 */             double d = s / l;
/* 392 */             chunkNoiseSampler.interpolateY(t, d);
/*     */             
/* 394 */             for (int w = 0; w < k; w++) {
/* 395 */               int x = i + o * k + w;
/* 396 */               int y = x & 0xF;
/* 397 */               double e = w / k;
/* 398 */               chunkNoiseSampler.interpolateX(x, e);
/*     */               
/* 400 */               for (int z = 0; z < k; z++) {
/* 401 */                 int aa = j + p * k + z;
/* 402 */                 int ab = aa & 0xF;
/* 403 */                 double f = z / k;
/* 404 */                 chunkNoiseSampler.interpolateZ(aa, f);
/* 405 */                 BlockState blockState = chunkNoiseSampler.sampleBlockState();
/* 406 */                 if (blockState == null) {
/* 407 */                   blockState = ((ChunkGeneratorSettings)this.settings.value()).defaultBlock();
/*     */                 }
/*     */                 
/* 410 */                 blockState = getBlockState(chunkNoiseSampler, x, t, aa, blockState);
/* 411 */                 if (blockState != AIR && !SharedConstants.isOutsideGenerationArea(chunk.getPos())) {
/* 412 */                   chunkSection.setBlockState(y, u, ab, blockState, false);
/* 413 */                   heightmap.trackUpdate(y, t, ab, blockState);
/* 414 */                   heightmap2.trackUpdate(y, t, ab, blockState);
/* 415 */                   if (aquiferSampler.needsFluidTick() && !blockState.getFluidState().isEmpty()) {
/* 416 */                     mutable.set(x, t, aa);
/* 417 */                     chunk.markBlockForPostProcessing((BlockPos)mutable);
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 426 */       chunkNoiseSampler.swapBuffers();
/*     */     } 
/*     */     
/* 429 */     chunkNoiseSampler.stopInterpolation();
/* 430 */     return chunk;
/*     */   }
/*     */   
/*     */   private BlockState getBlockState(ChunkNoiseSampler chunkNoiseSampler, int x, int y, int z, BlockState state) {
/* 434 */     return state;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWorldHeight() {
/* 439 */     return ((ChunkGeneratorSettings)this.settings.value()).generationShapeConfig().height();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSeaLevel() {
/* 444 */     return ((ChunkGeneratorSettings)this.settings.value()).seaLevel();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMinimumY() {
/* 449 */     return ((ChunkGeneratorSettings)this.settings.value()).generationShapeConfig().minimumY();
/*     */   }
/*     */ 
/*     */   
/*     */   public void populateEntities(ChunkRegion region) {
/* 454 */     if (((ChunkGeneratorSettings)this.settings.value()).mobGenerationDisabled())
/* 455 */       return;  ChunkPos chunkPos = region.getCenterPos();
/* 456 */     RegistryEntry<Biome> registryEntry = region.getBiome(chunkPos.getStartPos().withY(region.getTopYInclusive()));
/* 457 */     ChunkRandom chunkRandom = new ChunkRandom((Random)new CheckedRandom(RandomSeed.getSeed()));
/* 458 */     chunkRandom.setPopulationSeed(region.getSeed(), chunkPos.getStartX(), chunkPos.getStartZ());
/* 459 */     SpawnHelper.populateEntities((ServerWorldAccess)region, registryEntry, chunkPos, (Random)chunkRandom);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\chunk\NoiseChunkGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */