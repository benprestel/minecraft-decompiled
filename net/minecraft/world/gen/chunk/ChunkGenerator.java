/*     */ package net.minecraft.world.gen.chunk;
/*     */ 
/*     */ import com.google.common.base.Suppliers;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import it.unimi.dsi.fastutil.ints.IntArraySet;
/*     */ import it.unimi.dsi.fastutil.ints.IntSet;
/*     */ import it.unimi.dsi.fastutil.longs.LongSet;
/*     */ import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArraySet;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.SharedConstants;
/*     */ import net.minecraft.entity.SpawnGroup;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.server.network.DebugInfoSender;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.structure.StructureSet;
/*     */ import net.minecraft.structure.StructureStart;
/*     */ import net.minecraft.structure.StructureTemplateManager;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.collection.Pool;
/*     */ import net.minecraft.util.crash.CrashException;
/*     */ import net.minecraft.util.crash.CrashReport;
/*     */ import net.minecraft.util.crash.CrashReportSection;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.CheckedRandom;
/*     */ import net.minecraft.util.math.random.ChunkRandom;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.math.random.RandomSeed;
/*     */ import net.minecraft.util.math.random.Xoroshiro128PlusPlusRandom;
/*     */ import net.minecraft.world.ChunkRegion;
/*     */ import net.minecraft.world.HeightLimitView;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.StructureHolder;
/*     */ import net.minecraft.world.StructurePresence;
/*     */ import net.minecraft.world.StructureSpawns;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.biome.GenerationSettings;
/*     */ import net.minecraft.world.biome.SpawnSettings;
/*     */ import net.minecraft.world.biome.source.BiomeAccess;
/*     */ import net.minecraft.world.biome.source.BiomeSource;
/*     */ import net.minecraft.world.biome.source.BiomeSupplier;
/*     */ import net.minecraft.world.chunk.Chunk;
/*     */ import net.minecraft.world.chunk.ChunkSection;
/*     */ import net.minecraft.world.chunk.ChunkStatus;
/*     */ import net.minecraft.world.gen.GenerationStep;
/*     */ import net.minecraft.world.gen.StructureAccessor;
/*     */ import net.minecraft.world.gen.chunk.placement.ConcentricRingsStructurePlacement;
/*     */ import net.minecraft.world.gen.chunk.placement.RandomSpreadStructurePlacement;
/*     */ import net.minecraft.world.gen.chunk.placement.StructurePlacement;
/*     */ import net.minecraft.world.gen.chunk.placement.StructurePlacementCalculator;
/*     */ import net.minecraft.world.gen.feature.PlacedFeature;
/*     */ import net.minecraft.world.gen.feature.util.PlacedFeatureIndexer;
/*     */ import net.minecraft.world.gen.noise.NoiseConfig;
/*     */ import net.minecraft.world.gen.structure.Structure;
/*     */ import org.apache.commons.lang3.mutable.MutableBoolean;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ public abstract class ChunkGenerator
/*     */ {
/*     */   public static final Codec<ChunkGenerator> CODEC = Registries.CHUNK_GENERATOR.getCodec().dispatchStable(ChunkGenerator::getCodec, Function.identity());
/*     */   protected final BiomeSource biomeSource;
/*     */   private final Supplier<List<PlacedFeatureIndexer.IndexedFeatures>> indexedFeaturesListSupplier;
/*     */   private final Function<RegistryEntry<Biome>, GenerationSettings> generationSettingsGetter;
/*     */   
/*     */   public ChunkGenerator(BiomeSource biomeSource) {
/*  95 */     this(biomeSource, biomeEntry -> ((Biome)biomeEntry.value()).getGenerationSettings());
/*     */   }
/*     */   
/*     */   public ChunkGenerator(BiomeSource biomeSource, Function<RegistryEntry<Biome>, GenerationSettings> generationSettingsGetter) {
/*  99 */     this.biomeSource = biomeSource;
/* 100 */     this.generationSettingsGetter = generationSettingsGetter;
/*     */ 
/*     */     
/* 103 */     this.indexedFeaturesListSupplier = (Supplier<List<PlacedFeatureIndexer.IndexedFeatures>>)Suppliers.memoize(() -> PlacedFeatureIndexer.collectIndexedFeatures(List.copyOf(biomeSource.getBiomes()), (), true));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void initializeIndexedFeaturesList() {
/* 109 */     this.indexedFeaturesListSupplier.get();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public StructurePlacementCalculator createStructurePlacementCalculator(RegistryWrapper<StructureSet> structureSetRegistry, NoiseConfig noiseConfig, long seed) {
/* 115 */     return StructurePlacementCalculator.create(noiseConfig, seed, this.biomeSource, structureSetRegistry);
/*     */   }
/*     */   
/*     */   public Optional<RegistryKey<MapCodec<? extends ChunkGenerator>>> getCodecKey() {
/* 119 */     return Registries.CHUNK_GENERATOR.getKey(getCodec());
/*     */   }
/*     */   
/*     */   public CompletableFuture<Chunk> populateBiomes(NoiseConfig noiseConfig, Blender blender, StructureAccessor structureAccessor, Chunk chunk) {
/* 123 */     return CompletableFuture.supplyAsync(() -> {
/*     */           chunk.populateBiomes((BiomeSupplier)this.biomeSource, noiseConfig.getMultiNoiseSampler());
/*     */           return chunk;
/* 126 */         }Util.getMainWorkerExecutor().named("init_biomes"));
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Pair<BlockPos, RegistryEntry<Structure>> locateStructure(ServerWorld world, RegistryEntryList<Structure> structures, BlockPos center, int radius, boolean skipReferencedStructures) {
/* 153 */     StructurePlacementCalculator structurePlacementCalculator = world.getChunkManager().getStructurePlacementCalculator();
/* 154 */     Object2ObjectArrayMap<StructurePlacement, Set<RegistryEntry<Structure>>> object2ObjectArrayMap = new Object2ObjectArrayMap();
/*     */     
/* 156 */     for (RegistryEntry<Structure> registryEntry : structures) {
/* 157 */       for (StructurePlacement structurePlacement : structurePlacementCalculator.getPlacements(registryEntry)) {
/* 158 */         ((Set<RegistryEntry<Structure>>)object2ObjectArrayMap.computeIfAbsent(structurePlacement, placement -> new ObjectArraySet())).add(registryEntry);
/*     */       }
/*     */     } 
/*     */     
/* 162 */     if (object2ObjectArrayMap.isEmpty()) {
/* 163 */       return null;
/*     */     }
/* 165 */     Pair<BlockPos, RegistryEntry<Structure>> pair = null;
/* 166 */     double d = Double.MAX_VALUE;
/* 167 */     StructureAccessor structureAccessor = world.getStructureAccessor();
/* 168 */     List<Map.Entry<StructurePlacement, Set<RegistryEntry<Structure>>>> list = new ArrayList<>(object2ObjectArrayMap.size());
/*     */     
/* 170 */     for (Map.Entry<StructurePlacement, Set<RegistryEntry<Structure>>> entry : object2ObjectArrayMap.entrySet()) {
/* 171 */       StructurePlacement structurePlacement2 = entry.getKey();
/* 172 */       if (structurePlacement2 instanceof ConcentricRingsStructurePlacement) { ConcentricRingsStructurePlacement concentricRingsStructurePlacement = (ConcentricRingsStructurePlacement)structurePlacement2;
/* 173 */         Pair<BlockPos, RegistryEntry<Structure>> pair2 = locateConcentricRingsStructure(entry.getValue(), world, structureAccessor, center, skipReferencedStructures, concentricRingsStructurePlacement);
/*     */ 
/*     */         
/* 176 */         if (pair2 != null) {
/* 177 */           BlockPos blockPos = (BlockPos)pair2.getFirst();
/* 178 */           double e = center.getSquaredDistance((Vec3i)blockPos);
/* 179 */           if (e < d) {
/* 180 */             d = e;
/* 181 */             pair = pair2;
/*     */           } 
/*     */         }  continue; }
/* 184 */        if (structurePlacement2 instanceof RandomSpreadStructurePlacement) {
/* 185 */         list.add(entry);
/*     */       }
/*     */     } 
/*     */     
/* 189 */     if (!list.isEmpty()) {
/* 190 */       int i = ChunkSectionPos.getSectionCoord(center.getX());
/* 191 */       int j = ChunkSectionPos.getSectionCoord(center.getZ());
/*     */       
/* 193 */       for (int k = 0; k <= radius; k++) {
/* 194 */         boolean bl = false;
/*     */         
/* 196 */         for (Map.Entry<StructurePlacement, Set<RegistryEntry<Structure>>> entry2 : list) {
/* 197 */           RandomSpreadStructurePlacement randomSpreadStructurePlacement = (RandomSpreadStructurePlacement)entry2.getKey();
/*     */           
/* 199 */           Pair<BlockPos, RegistryEntry<Structure>> pair3 = locateRandomSpreadStructure(entry2.getValue(), (WorldView)world, structureAccessor, i, j, k, skipReferencedStructures, structurePlacementCalculator.getStructureSeed(), randomSpreadStructurePlacement);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 209 */           if (pair3 != null) {
/* 210 */             bl = true;
/* 211 */             double f = center.getSquaredDistance((Vec3i)pair3.getFirst());
/* 212 */             if (f < d) {
/* 213 */               d = f;
/* 214 */               pair = pair3;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */         
/* 219 */         if (bl) {
/* 220 */           return pair;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 225 */     return pair;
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
/*     */   @Nullable
/*     */   private Pair<BlockPos, RegistryEntry<Structure>> locateConcentricRingsStructure(Set<RegistryEntry<Structure>> structures, ServerWorld world, StructureAccessor structureAccessor, BlockPos center, boolean skipReferencedStructures, ConcentricRingsStructurePlacement placement) {
/* 238 */     List<ChunkPos> list = world.getChunkManager().getStructurePlacementCalculator().getPlacementPositions(placement);
/* 239 */     if (list == null) {
/* 240 */       throw new IllegalStateException("Somehow tried to find structures for a placement that doesn't exist");
/*     */     }
/* 242 */     Pair<BlockPos, RegistryEntry<Structure>> pair = null;
/* 243 */     double d = Double.MAX_VALUE;
/* 244 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */     
/* 246 */     for (ChunkPos chunkPos : list) {
/* 247 */       mutable.set(ChunkSectionPos.getOffsetPos(chunkPos.x, 8), 32, ChunkSectionPos.getOffsetPos(chunkPos.z, 8));
/* 248 */       double e = mutable.getSquaredDistance((Vec3i)center);
/* 249 */       boolean bl = (pair == null || e < d);
/* 250 */       if (bl) {
/* 251 */         Pair<BlockPos, RegistryEntry<Structure>> pair2 = locateStructure(structures, (WorldView)world, structureAccessor, skipReferencedStructures, (StructurePlacement)placement, chunkPos);
/* 252 */         if (pair2 != null) {
/* 253 */           pair = pair2;
/* 254 */           d = e;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 259 */     return pair;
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
/*     */   @Nullable
/*     */   private static Pair<BlockPos, RegistryEntry<Structure>> locateRandomSpreadStructure(Set<RegistryEntry<Structure>> structures, WorldView world, StructureAccessor structureAccessor, int centerChunkX, int centerChunkZ, int radius, boolean skipReferencedStructures, long seed, RandomSpreadStructurePlacement placement) {
/* 275 */     int i = placement.getSpacing();
/*     */     
/* 277 */     for (int j = -radius; j <= radius; j++) {
/* 278 */       boolean bl = (j == -radius || j == radius);
/*     */       
/* 280 */       for (int k = -radius; k <= radius; k++) {
/* 281 */         boolean bl2 = (k == -radius || k == radius);
/* 282 */         if (bl || bl2) {
/* 283 */           int l = centerChunkX + i * j;
/* 284 */           int m = centerChunkZ + i * k;
/* 285 */           ChunkPos chunkPos = placement.getStartChunk(seed, l, m);
/* 286 */           Pair<BlockPos, RegistryEntry<Structure>> pair = locateStructure(structures, world, structureAccessor, skipReferencedStructures, (StructurePlacement)placement, chunkPos);
/* 287 */           if (pair != null) {
/* 288 */             return pair;
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 294 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private static Pair<BlockPos, RegistryEntry<Structure>> locateStructure(Set<RegistryEntry<Structure>> structures, WorldView world, StructureAccessor structureAccessor, boolean skipReferencedStructures, StructurePlacement placement, ChunkPos pos) {
/* 306 */     for (RegistryEntry<Structure> registryEntry : structures) {
/* 307 */       StructurePresence structurePresence = structureAccessor.getStructurePresence(pos, (Structure)registryEntry.value(), placement, skipReferencedStructures);
/* 308 */       if (structurePresence == StructurePresence.START_NOT_PRESENT)
/* 309 */         continue;  if (!skipReferencedStructures && structurePresence == StructurePresence.START_PRESENT) {
/* 310 */         return Pair.of(placement.getLocatePos(pos), registryEntry);
/*     */       }
/*     */       
/* 313 */       Chunk chunk = world.getChunk(pos.x, pos.z, ChunkStatus.STRUCTURE_STARTS);
/* 314 */       StructureStart structureStart = structureAccessor.getStructureStart(ChunkSectionPos.from(chunk), (Structure)registryEntry.value(), (StructureHolder)chunk);
/* 315 */       if (structureStart != null && structureStart.hasChildren() && (!skipReferencedStructures || checkNotReferenced(structureAccessor, structureStart))) {
/* 316 */         return Pair.of(placement.getLocatePos(structureStart.getPos()), registryEntry);
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 321 */     return null;
/*     */   }
/*     */   
/*     */   private static boolean checkNotReferenced(StructureAccessor structureAccessor, StructureStart start) {
/* 325 */     if (start.isNeverReferenced()) {
/* 326 */       structureAccessor.incrementReferences(start);
/* 327 */       return true;
/*     */     } 
/* 329 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void generateFeatures(StructureWorldAccess world, Chunk chunk, StructureAccessor structureAccessor) {
/* 334 */     ChunkPos chunkPos = chunk.getPos();
/* 335 */     if (SharedConstants.isOutsideGenerationArea(chunkPos))
/* 336 */       return;  ChunkSectionPos chunkSectionPos = ChunkSectionPos.from(chunkPos, world.getBottomSectionCoord());
/* 337 */     BlockPos blockPos = chunkSectionPos.getMinPos();
/* 338 */     Registry<Structure> registry = world.getRegistryManager().getOrThrow(RegistryKeys.STRUCTURE);
/*     */     
/* 340 */     Map<Integer, List<Structure>> map = (Map<Integer, List<Structure>>)registry.stream().collect(Collectors.groupingBy(structureType -> Integer.valueOf(structureType.getFeatureGenerationStep().ordinal())));
/* 341 */     List<PlacedFeatureIndexer.IndexedFeatures> list = this.indexedFeaturesListSupplier.get();
/* 342 */     ChunkRandom chunkRandom = new ChunkRandom((Random)new Xoroshiro128PlusPlusRandom(RandomSeed.getSeed()));
/* 343 */     long l = chunkRandom.setPopulationSeed(world.getSeed(), blockPos.getX(), blockPos.getZ());
/* 344 */     ObjectArraySet objectArraySet = new ObjectArraySet();
/* 345 */     ChunkPos.stream(chunkSectionPos.toChunkPos(), 1).forEach(pos -> {
/*     */           Chunk chunk = structureWorldAccess.getChunk(pos.x, pos.z);
/*     */           for (ChunkSection chunkSection : chunk.getSectionArray()) {
/*     */             Objects.requireNonNull(set);
/*     */             chunkSection.getBiomeContainer().forEachValue(set::add);
/*     */           } 
/*     */         });
/* 352 */     objectArraySet.retainAll(this.biomeSource.getBiomes());
/* 353 */     int i = list.size();
/*     */     
/*     */     try {
/* 356 */       Registry<PlacedFeature> registry2 = world.getRegistryManager().getOrThrow(RegistryKeys.PLACED_FEATURE);
/* 357 */       int j = Math.max((GenerationStep.Feature.values()).length, i);
/*     */       
/* 359 */       for (int k = 0; k < j; k++) {
/* 360 */         int m = 0;
/* 361 */         if (structureAccessor.shouldGenerateStructures()) {
/* 362 */           List<Structure> list2 = map.getOrDefault(Integer.valueOf(k), Collections.emptyList()); for (Structure structure : list2) {
/* 363 */             chunkRandom.setDecoratorSeed(l, m, k);
/* 364 */             Supplier<String> supplier = () -> {
/*     */                 Objects.requireNonNull(structure); return registry.getKey(structure).map(Object::toString).orElseGet(structure::toString);
/*     */               }; try {
/* 367 */               world.setCurrentlyGeneratingStructureName(supplier);
/* 368 */               structureAccessor.getStructureStarts(chunkSectionPos, structure).forEach(start -> start.place(structureWorldAccess, structureAccessor, this, (Random)chunkRandom, getBlockBoxForChunk(chunk), chunkPos));
/*     */             }
/* 370 */             catch (Exception exception) {
/* 371 */               CrashReport crashReport = CrashReport.create(exception, "Feature placement");
/* 372 */               Objects.requireNonNull(supplier); crashReport.addElement("Feature").add("Description", supplier::get);
/* 373 */               throw new CrashException(crashReport);
/*     */             } 
/*     */             
/* 376 */             m++;
/*     */           } 
/*     */         } 
/*     */         
/* 380 */         if (k < i) {
/* 381 */           IntArraySet intArraySet = new IntArraySet();
/*     */           
/* 383 */           for (RegistryEntry<Biome> registryEntry : (Iterable<RegistryEntry<Biome>>)objectArraySet) {
/* 384 */             List<RegistryEntryList<PlacedFeature>> list3 = ((GenerationSettings)this.generationSettingsGetter.apply(registryEntry)).getFeatures();
/* 385 */             if (k >= list3.size())
/* 386 */               continue;  RegistryEntryList<PlacedFeature> registryEntryList = list3.get(k);
/* 387 */             PlacedFeatureIndexer.IndexedFeatures indexedFeatures = list.get(k);
/* 388 */             registryEntryList.stream().map(RegistryEntry::value).forEach(feature -> intSet.add(indexedFeatures.indexMapping().applyAsInt(feature)));
/*     */           } 
/*     */ 
/*     */           
/* 392 */           int n = intArraySet.size();
/* 393 */           int[] is = intArraySet.toIntArray();
/* 394 */           Arrays.sort(is);
/* 395 */           PlacedFeatureIndexer.IndexedFeatures indexedFeatures2 = list.get(k);
/*     */           
/* 397 */           for (int o = 0; o < n; o++) {
/* 398 */             int p = is[o];
/* 399 */             PlacedFeature placedFeature = indexedFeatures2.features().get(p);
/* 400 */             Supplier<String> supplier2 = () -> { Objects.requireNonNull(placedFeature); return registry.getKey(placedFeature).map(Object::toString).orElseGet(placedFeature::toString);
/* 401 */               }; chunkRandom.setDecoratorSeed(l, p, k);
/*     */             
/*     */             try {
/* 404 */               world.setCurrentlyGeneratingStructureName(supplier2);
/* 405 */               placedFeature.generate(world, this, (Random)chunkRandom, blockPos);
/* 406 */             } catch (Exception exception2) {
/* 407 */               CrashReport crashReport2 = CrashReport.create(exception2, "Feature placement");
/* 408 */               Objects.requireNonNull(supplier2); crashReport2.addElement("Feature").add("Description", supplier2::get);
/* 409 */               throw new CrashException(crashReport2);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 415 */       world.setCurrentlyGeneratingStructureName(null);
/* 416 */     } catch (Exception exception3) {
/* 417 */       CrashReport crashReport3 = CrashReport.create(exception3, "Biome decoration");
/* 418 */       crashReport3.addElement("Generation").add("CenterX", Integer.valueOf(chunkPos.x)).add("CenterZ", Integer.valueOf(chunkPos.z)).add("Decoration Seed", Long.valueOf(l));
/* 419 */       throw new CrashException(crashReport3);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static BlockBox getBlockBoxForChunk(Chunk chunk) {
/* 425 */     ChunkPos chunkPos = chunk.getPos();
/* 426 */     int i = chunkPos.getStartX();
/* 427 */     int j = chunkPos.getStartZ();
/* 428 */     HeightLimitView heightLimitView = chunk.getHeightLimitView();
/* 429 */     int k = heightLimitView.getBottomY() + 1;
/* 430 */     int l = heightLimitView.getTopYInclusive();
/* 431 */     return new BlockBox(i, k, j, i + 15, l, j + 15);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getSpawnHeight(HeightLimitView world) {
/* 442 */     return 64;
/*     */   }
/*     */   
/*     */   public BiomeSource getBiomeSource() {
/* 446 */     return this.biomeSource;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Pool<SpawnSettings.SpawnEntry> getEntitySpawnList(RegistryEntry<Biome> biome, StructureAccessor accessor, SpawnGroup group, BlockPos pos) {
/* 452 */     Map<Structure, LongSet> map = accessor.getStructureReferences(pos);
/*     */     
/* 454 */     for (Map.Entry<Structure, LongSet> entry : map.entrySet()) {
/* 455 */       Structure structure = entry.getKey();
/* 456 */       StructureSpawns structureSpawns = (StructureSpawns)structure.getStructureSpawns().get(group);
/* 457 */       if (structureSpawns == null)
/* 458 */         continue;  MutableBoolean mutableBoolean = new MutableBoolean(false);
/*     */ 
/*     */       
/* 461 */       Predicate<StructureStart> predicate = (structureSpawns.boundingBox() == StructureSpawns.BoundingBox.PIECE) ? (start -> structureAccessor.structureContains(blockPos, start)) : (start -> start.getBoundingBox().contains((Vec3i)blockPos));
/* 462 */       accessor.acceptStructureStarts(structure, entry.getValue(), start -> {
/*     */             if (mutableBoolean.isFalse() && predicate.test(start)) {
/*     */               mutableBoolean.setTrue();
/*     */             }
/*     */           });
/* 467 */       if (mutableBoolean.isTrue()) {
/* 468 */         return structureSpawns.spawns();
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 473 */     return ((Biome)biome.value()).getSpawnSettings().getSpawnEntries(group);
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
/*     */   public void setStructureStarts(DynamicRegistryManager registryManager, StructurePlacementCalculator placementCalculator, StructureAccessor structureAccessor, Chunk chunk, StructureTemplateManager structureTemplateManager, RegistryKey<World> dimension) {
/* 487 */     ChunkPos chunkPos = chunk.getPos();
/* 488 */     ChunkSectionPos chunkSectionPos = ChunkSectionPos.from(chunk);
/* 489 */     NoiseConfig noiseConfig = placementCalculator.getNoiseConfig();
/* 490 */     placementCalculator.getStructureSets().forEach(structureSet -> {
/*     */           StructurePlacement structurePlacement = ((StructureSet)structureSet.value()).placement();
/*     */           List<StructureSet.WeightedEntry> list = ((StructureSet)structureSet.value()).structures();
/*     */           for (StructureSet.WeightedEntry weightedEntry : list) {
/*     */             StructureStart structureStart = structureAccessor.getStructureStart(chunkSectionPos, (Structure)weightedEntry.structure().value(), (StructureHolder)chunk);
/*     */             if (structureStart != null && structureStart.hasChildren()) {
/*     */               return;
/*     */             }
/*     */           } 
/*     */           if (!structurePlacement.shouldGenerate(structurePlacementCalculator, chunkPos.x, chunkPos.z)) {
/*     */             return;
/*     */           }
/*     */           if (list.size() == 1) {
/*     */             trySetStructureStart(list.get(0), structureAccessor, dynamicRegistryManager, noiseConfig, structureTemplateManager, structurePlacementCalculator.getStructureSeed(), chunk, chunkPos, chunkSectionPos, registryKey);
/*     */             return;
/*     */           } 
/*     */           ArrayList<StructureSet.WeightedEntry> arrayList = new ArrayList<>(list.size());
/*     */           arrayList.addAll(list);
/*     */           ChunkRandom chunkRandom = new ChunkRandom((Random)new CheckedRandom(0L));
/*     */           chunkRandom.setCarverSeed(structurePlacementCalculator.getStructureSeed(), chunkPos.x, chunkPos.z);
/*     */           int i = 0;
/*     */           for (StructureSet.WeightedEntry weightedEntry2 : arrayList) {
/*     */             i += weightedEntry2.weight();
/*     */           }
/*     */           while (!arrayList.isEmpty()) {
/*     */             int j = chunkRandom.nextInt(i);
/*     */             int k = 0;
/*     */             for (StructureSet.WeightedEntry weightedEntry3 : arrayList) {
/*     */               j -= weightedEntry3.weight();
/*     */               if (j < 0) {
/*     */                 break;
/*     */               }
/*     */               k++;
/*     */             } 
/*     */             StructureSet.WeightedEntry weightedEntry4 = arrayList.get(k);
/*     */             if (trySetStructureStart(weightedEntry4, structureAccessor, dynamicRegistryManager, noiseConfig, structureTemplateManager, structurePlacementCalculator.getStructureSeed(), chunk, chunkPos, chunkSectionPos, registryKey)) {
/*     */               return;
/*     */             }
/*     */             arrayList.remove(k);
/*     */             i -= weightedEntry4.weight();
/*     */           } 
/*     */         });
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean trySetStructureStart(StructureSet.WeightedEntry weightedEntry, StructureAccessor structureAccessor, DynamicRegistryManager dynamicRegistryManager, NoiseConfig noiseConfig, StructureTemplateManager structureManager, long seed, Chunk chunk, ChunkPos pos, ChunkSectionPos sectionPos, RegistryKey<World> dimension) {
/* 578 */     Structure structure = (Structure)weightedEntry.structure().value();
/* 579 */     int i = getStructureReferences(structureAccessor, chunk, sectionPos, structure);
/* 580 */     RegistryEntryList<Biome> registryEntryList = structure.getValidBiomes();
/* 581 */     Objects.requireNonNull(registryEntryList); Predicate<RegistryEntry<Biome>> predicate = registryEntryList::contains;
/* 582 */     StructureStart structureStart = structure.createStructureStart(weightedEntry.structure(), dimension, dynamicRegistryManager, this, this.biomeSource, noiseConfig, structureManager, seed, pos, i, (HeightLimitView)chunk, predicate);
/*     */ 
/*     */     
/* 585 */     if (structureStart.hasChildren()) {
/* 586 */       structureAccessor.setStructureStart(sectionPos, structure, structureStart, (StructureHolder)chunk);
/* 587 */       return true;
/*     */     } 
/* 589 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int getStructureReferences(StructureAccessor structureAccessor, Chunk chunk, ChunkSectionPos sectionPos, Structure structure) {
/* 594 */     StructureStart structureStart = structureAccessor.getStructureStart(sectionPos, structure, (StructureHolder)chunk);
/* 595 */     return (structureStart != null) ? structureStart.getReferences() : 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addStructureReferences(StructureWorldAccess world, StructureAccessor structureAccessor, Chunk chunk) {
/* 603 */     int i = 8;
/* 604 */     ChunkPos chunkPos = chunk.getPos();
/* 605 */     int j = chunkPos.x;
/* 606 */     int k = chunkPos.z;
/* 607 */     int l = chunkPos.getStartX();
/* 608 */     int m = chunkPos.getStartZ();
/* 609 */     ChunkSectionPos chunkSectionPos = ChunkSectionPos.from(chunk);
/*     */     
/* 611 */     for (int n = j - 8; n <= j + 8; n++) {
/* 612 */       for (int o = k - 8; o <= k + 8; o++) {
/* 613 */         long p = ChunkPos.toLong(n, o);
/*     */         
/* 615 */         for (StructureStart structureStart : world.getChunk(n, o).getStructureStarts().values()) {
/*     */           try {
/* 617 */             if (structureStart.hasChildren() && structureStart.getBoundingBox().intersectsXZ(l, m, l + 15, m + 15)) {
/* 618 */               structureAccessor.addStructureReference(chunkSectionPos, structureStart.getStructure(), p, (StructureHolder)chunk);
/* 619 */               DebugInfoSender.sendStructureStart(world, structureStart);
/*     */             } 
/* 621 */           } catch (Exception exception) {
/* 622 */             CrashReport crashReport = CrashReport.create(exception, "Generating structure reference");
/* 623 */             CrashReportSection crashReportSection = crashReport.addElement("Structure");
/* 624 */             Optional<? extends Registry<Structure>> optional = world.getRegistryManager().getOptional(RegistryKeys.STRUCTURE);
/*     */ 
/*     */             
/* 627 */             crashReportSection.add("Id", () -> (String)optional.map(()).orElse("UNKNOWN"));
/*     */ 
/*     */             
/* 630 */             crashReportSection.add("Name", () -> Registries.STRUCTURE_TYPE.getId(structureStart.getStructure().getType()).toString());
/* 631 */             crashReportSection.add("Class", () -> structureStart.getStructure().getClass().getCanonicalName());
/* 632 */             throw new CrashException(crashReport);
/*     */           } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getHeightOnGround(int x, int z, Heightmap.Type heightmap, HeightLimitView world, NoiseConfig noiseConfig) {
/* 659 */     return getHeight(x, z, heightmap, world, noiseConfig);
/*     */   }
/*     */   
/*     */   public int getHeightInGround(int x, int z, Heightmap.Type heightmap, HeightLimitView world, NoiseConfig noiseConfig) {
/* 663 */     return getHeight(x, z, heightmap, world, noiseConfig) - 1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public GenerationSettings getGenerationSettings(RegistryEntry<Biome> biomeEntry) {
/* 670 */     return this.generationSettingsGetter.apply(biomeEntry);
/*     */   }
/*     */   
/*     */   protected abstract MapCodec<? extends ChunkGenerator> getCodec();
/*     */   
/*     */   public abstract void carve(ChunkRegion paramChunkRegion, long paramLong, NoiseConfig paramNoiseConfig, BiomeAccess paramBiomeAccess, StructureAccessor paramStructureAccessor, Chunk paramChunk);
/*     */   
/*     */   public abstract void buildSurface(ChunkRegion paramChunkRegion, StructureAccessor paramStructureAccessor, NoiseConfig paramNoiseConfig, Chunk paramChunk);
/*     */   
/*     */   public abstract void populateEntities(ChunkRegion paramChunkRegion);
/*     */   
/*     */   public abstract int getWorldHeight();
/*     */   
/*     */   public abstract CompletableFuture<Chunk> populateNoise(Blender paramBlender, NoiseConfig paramNoiseConfig, StructureAccessor paramStructureAccessor, Chunk paramChunk);
/*     */   
/*     */   public abstract int getSeaLevel();
/*     */   
/*     */   public abstract int getMinimumY();
/*     */   
/*     */   public abstract int getHeight(int paramInt1, int paramInt2, Heightmap.Type paramType, HeightLimitView paramHeightLimitView, NoiseConfig paramNoiseConfig);
/*     */   
/*     */   public abstract VerticalBlockSample getColumnSample(int paramInt1, int paramInt2, HeightLimitView paramHeightLimitView, NoiseConfig paramNoiseConfig);
/*     */   
/*     */   public abstract void appendDebugHudText(List<String> paramList, NoiseConfig paramNoiseConfig, BlockPos paramBlockPos);
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\chunk\ChunkGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */