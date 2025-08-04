/*     */ package net.minecraft.world.chunk;
/*     */ 
/*     */ import com.google.common.collect.Maps;
/*     */ import com.google.common.collect.Sets;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.longs.LongSet;
/*     */ import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.shorts.ShortArrayList;
/*     */ import it.unimi.dsi.fastutil.shorts.ShortList;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.function.Supplier;
/*     */ import net.fabricmc.fabric.api.attachment.v1.AttachmentTarget;
/*     */ import net.minecraft.SharedConstants;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.structure.StructureStart;
/*     */ import net.minecraft.util.ErrorReporter;
/*     */ import net.minecraft.util.crash.CrashException;
/*     */ import net.minecraft.util.crash.CrashReport;
/*     */ import net.minecraft.util.crash.CrashReportSection;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.HeightLimitView;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.StructureHolder;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.biome.GenerationSettings;
/*     */ import net.minecraft.world.biome.source.BiomeAccess;
/*     */ import net.minecraft.world.biome.source.BiomeCoords;
/*     */ import net.minecraft.world.biome.source.BiomeSupplier;
/*     */ import net.minecraft.world.biome.source.util.MultiNoiseUtil;
/*     */ import net.minecraft.world.chunk.light.ChunkSkyLight;
/*     */ import net.minecraft.world.chunk.light.LightSourceView;
/*     */ import net.minecraft.world.event.listener.GameEventDispatcher;
/*     */ import net.minecraft.world.gen.chunk.BlendingData;
/*     */ import net.minecraft.world.gen.chunk.ChunkNoiseSampler;
/*     */ import net.minecraft.world.gen.structure.Structure;
/*     */ import net.minecraft.world.tick.BasicTickScheduler;
/*     */ import net.minecraft.world.tick.Tick;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ public abstract class Chunk
/*     */   implements BiomeAccess.Storage, LightSourceView, StructureHolder, AttachmentTarget
/*     */ {
/*     */   public static final int MISSING_SECTION = -1;
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final LongSet EMPTY_STRUCTURE_REFERENCES = (LongSet)new LongOpenHashSet();
/*     */   protected final ShortList[] postProcessingLists;
/*     */   private volatile boolean needsSaving;
/*     */   private volatile boolean lightOn;
/*     */   protected final ChunkPos pos;
/*     */   private long inhabitedTime;
/*     */   @Nullable
/*     */   @Deprecated
/*     */   private GenerationSettings generationSettings;
/*     */   @Nullable
/*     */   protected ChunkNoiseSampler chunkNoiseSampler;
/*     */   protected final UpgradeData upgradeData;
/*     */   @Nullable
/*     */   protected BlendingData blendingData;
/*     */   protected final Map<Heightmap.Type, Heightmap> heightmaps;
/*     */   protected ChunkSkyLight chunkSkyLight;
/*     */   private final Map<Structure, StructureStart> structureStarts;
/*     */   private final Map<Structure, LongSet> structureReferences;
/*     */   protected final Map<BlockPos, NbtCompound> blockEntityNbts;
/*     */   protected final Map<BlockPos, BlockEntity> blockEntities;
/*     */   protected final HeightLimitView heightLimitView;
/*     */   protected final ChunkSection[] sectionArray;
/*     */   
/*     */   public Chunk(ChunkPos pos, UpgradeData upgradeData, HeightLimitView heightLimitView, Registry<Biome> biomeRegistry, long inhabitedTime, @Nullable ChunkSection[] sectionArray, @Nullable BlendingData blendingData) {
/* 101 */     this.heightmaps = Maps.newEnumMap(Heightmap.Type.class); this.structureStarts = Maps.newHashMap(); this.structureReferences = Maps.newHashMap(); this.blockEntityNbts = Maps.newHashMap(); this.blockEntities = (Map<BlockPos, BlockEntity>)new Object2ObjectOpenHashMap(); this.pos = pos;
/* 102 */     this.upgradeData = upgradeData;
/* 103 */     this.heightLimitView = heightLimitView;
/* 104 */     this.sectionArray = new ChunkSection[heightLimitView.countVerticalSections()];
/* 105 */     this.inhabitedTime = inhabitedTime;
/* 106 */     this.postProcessingLists = new ShortList[heightLimitView.countVerticalSections()];
/* 107 */     this.blendingData = blendingData;
/* 108 */     this.chunkSkyLight = new ChunkSkyLight(heightLimitView);
/* 109 */     if (sectionArray != null) {
/* 110 */       if (this.sectionArray.length == sectionArray.length) {
/* 111 */         System.arraycopy(sectionArray, 0, this.sectionArray, 0, this.sectionArray.length);
/*     */       } else {
/* 113 */         LOGGER.warn("Could not set level chunk sections, array length is {} instead of {}", Integer.valueOf(sectionArray.length), Integer.valueOf(this.sectionArray.length));
/*     */       } 
/*     */     }
/*     */     
/* 117 */     fillSectionArray(biomeRegistry, this.sectionArray);
/*     */   }
/*     */   
/*     */   private static void fillSectionArray(Registry<Biome> biomeRegistry, ChunkSection[] sectionArray) {
/* 121 */     for (int i = 0; i < sectionArray.length; i++) {
/* 122 */       if (sectionArray[i] == null) {
/* 123 */         sectionArray[i] = new ChunkSection(biomeRegistry);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public GameEventDispatcher getGameEventDispatcher(int ySectionCoord) {
/* 129 */     return GameEventDispatcher.EMPTY;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public BlockState setBlockState(BlockPos pos, BlockState state) {
/* 134 */     return setBlockState(pos, state, 3);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getHighestNonEmptySection() {
/* 145 */     ChunkSection[] chunkSections = getSectionArray();
/*     */     
/* 147 */     for (int i = chunkSections.length - 1; i >= 0; i--) {
/* 148 */       ChunkSection chunkSection = chunkSections[i];
/* 149 */       if (!chunkSection.isEmpty()) {
/* 150 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 154 */     return -1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated(forRemoval = true)
/*     */   public int getHighestNonEmptySectionYOffset() {
/* 161 */     int i = getHighestNonEmptySection();
/* 162 */     return (i == -1) ? getBottomY() : ChunkSectionPos.getBlockCoord(sectionIndexToCoord(i));
/*     */   }
/*     */   
/*     */   public Set<BlockPos> getBlockEntityPositions() {
/* 166 */     Set<BlockPos> set = Sets.newHashSet(this.blockEntityNbts.keySet());
/* 167 */     set.addAll(this.blockEntities.keySet());
/* 168 */     return set;
/*     */   }
/*     */   
/*     */   public ChunkSection[] getSectionArray() {
/* 172 */     return this.sectionArray;
/*     */   }
/*     */   
/*     */   public ChunkSection getSection(int yIndex) {
/* 176 */     return getSectionArray()[yIndex];
/*     */   }
/*     */   
/*     */   public Collection<Map.Entry<Heightmap.Type, Heightmap>> getHeightmaps() {
/* 180 */     return Collections.unmodifiableSet(this.heightmaps.entrySet());
/*     */   }
/*     */   
/*     */   public void setHeightmap(Heightmap.Type type, long[] heightmap) {
/* 184 */     getHeightmap(type).setTo(this, type, heightmap);
/*     */   }
/*     */   
/*     */   public Heightmap getHeightmap(Heightmap.Type type) {
/* 188 */     return this.heightmaps.computeIfAbsent(type, type2 -> new Heightmap(this, type2));
/*     */   }
/*     */   
/*     */   public boolean hasHeightmap(Heightmap.Type type) {
/* 192 */     return (this.heightmaps.get(type) != null);
/*     */   }
/*     */   
/*     */   public int sampleHeightmap(Heightmap.Type type, int x, int z) {
/* 196 */     Heightmap heightmap = this.heightmaps.get(type);
/* 197 */     if (heightmap == null) {
/* 198 */       if (SharedConstants.isDevelopment && this instanceof WorldChunk) {
/* 199 */         LOGGER.error("Unprimed heightmap: " + String.valueOf(type) + " " + x + " " + z);
/*     */       }
/*     */       
/* 202 */       Heightmap.populateHeightmaps(this, EnumSet.of(type));
/* 203 */       heightmap = this.heightmaps.get(type);
/*     */     } 
/*     */     
/* 206 */     return heightmap.get(x & 0xF, z & 0xF) - 1;
/*     */   }
/*     */   
/*     */   public ChunkPos getPos() {
/* 210 */     return this.pos;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public StructureStart getStructureStart(Structure structure) {
/* 216 */     return this.structureStarts.get(structure);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setStructureStart(Structure structure, StructureStart start) {
/* 221 */     this.structureStarts.put(structure, start);
/* 222 */     markNeedsSaving();
/*     */   }
/*     */   
/*     */   public Map<Structure, StructureStart> getStructureStarts() {
/* 226 */     return Collections.unmodifiableMap(this.structureStarts);
/*     */   }
/*     */   
/*     */   public void setStructureStarts(Map<Structure, StructureStart> structureStarts) {
/* 230 */     this.structureStarts.clear();
/* 231 */     this.structureStarts.putAll(structureStarts);
/* 232 */     markNeedsSaving();
/*     */   }
/*     */ 
/*     */   
/*     */   public LongSet getStructureReferences(Structure structure) {
/* 237 */     return this.structureReferences.getOrDefault(structure, EMPTY_STRUCTURE_REFERENCES);
/*     */   }
/*     */ 
/*     */   
/*     */   public void addStructureReference(Structure structure, long reference) {
/* 242 */     ((LongSet)this.structureReferences.computeIfAbsent(structure, type2 -> new LongOpenHashSet())).add(reference);
/* 243 */     markNeedsSaving();
/*     */   }
/*     */ 
/*     */   
/*     */   public Map<Structure, LongSet> getStructureReferences() {
/* 248 */     return Collections.unmodifiableMap(this.structureReferences);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setStructureReferences(Map<Structure, LongSet> structureReferences) {
/* 253 */     this.structureReferences.clear();
/* 254 */     this.structureReferences.putAll(structureReferences);
/* 255 */     markNeedsSaving();
/*     */   }
/*     */   
/*     */   public boolean areSectionsEmptyBetween(int lowerHeight, int upperHeight) {
/* 259 */     if (lowerHeight < getBottomY()) {
/* 260 */       lowerHeight = getBottomY();
/*     */     }
/*     */     
/* 263 */     if (upperHeight > getTopYInclusive()) {
/* 264 */       upperHeight = getTopYInclusive();
/*     */     }
/*     */     
/* 267 */     for (int i = lowerHeight; i <= upperHeight; i += 16) {
/* 268 */       if (!getSection(getSectionIndex(i)).isEmpty()) {
/* 269 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 273 */     return true;
/*     */   }
/*     */   
/*     */   public void markNeedsSaving() {
/* 277 */     this.needsSaving = true;
/*     */   }
/*     */   
/*     */   public boolean tryMarkSaved() {
/* 281 */     if (this.needsSaving) {
/* 282 */       this.needsSaving = false;
/* 283 */       return true;
/*     */     } 
/* 285 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean needsSaving() {
/* 290 */     return this.needsSaving;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ChunkStatus getMaxStatus() {
/* 299 */     ChunkStatus chunkStatus = getStatus();
/* 300 */     BelowZeroRetrogen belowZeroRetrogen = getBelowZeroRetrogen();
/* 301 */     if (belowZeroRetrogen != null) {
/* 302 */       ChunkStatus chunkStatus2 = belowZeroRetrogen.getTargetStatus();
/* 303 */       return ChunkStatus.max(chunkStatus2, chunkStatus);
/*     */     } 
/* 305 */     return chunkStatus;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void markBlockForPostProcessing(BlockPos pos) {
/* 312 */     LOGGER.warn("Trying to mark a block for PostProcessing @ {}, but this operation is not supported.", pos);
/*     */   }
/*     */   
/*     */   public ShortList[] getPostProcessingLists() {
/* 316 */     return this.postProcessingLists;
/*     */   }
/*     */   
/*     */   public void markBlocksForPostProcessing(ShortList packedPositions, int index) {
/* 320 */     getList(getPostProcessingLists(), index).addAll(packedPositions);
/*     */   }
/*     */   
/*     */   public void addPendingBlockEntityNbt(NbtCompound nbt) {
/* 324 */     BlockPos blockPos = BlockEntity.posFromNbt(this.pos, nbt);
/* 325 */     if (!this.blockEntities.containsKey(blockPos)) {
/* 326 */       this.blockEntityNbts.put(blockPos, nbt);
/*     */     }
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public NbtCompound getBlockEntityNbt(BlockPos pos) {
/* 332 */     return this.blockEntityNbts.get(pos);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void forEachLightSource(BiConsumer<BlockPos, BlockState> callback) {
/* 340 */     forEachBlockMatchingPredicate(blockState -> (blockState.getLuminance() != 0), callback);
/*     */   }
/*     */   
/*     */   public void forEachBlockMatchingPredicate(Predicate<BlockState> predicate, BiConsumer<BlockPos, BlockState> consumer) {
/* 344 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */     
/* 346 */     for (int i = getBottomSectionCoord(); i <= getTopSectionCoord(); i++) {
/* 347 */       ChunkSection chunkSection = getSection(sectionCoordToIndex(i));
/* 348 */       if (chunkSection.hasAny(predicate)) {
/* 349 */         BlockPos blockPos = ChunkSectionPos.from(this.pos, i).getMinPos();
/*     */         
/* 351 */         for (int j = 0; j < 16; j++) {
/* 352 */           for (int k = 0; k < 16; k++) {
/* 353 */             for (int l = 0; l < 16; l++) {
/* 354 */               BlockState blockState = chunkSection.getBlockState(l, j, k);
/* 355 */               if (predicate.test(blockState)) {
/* 356 */                 consumer.accept(mutable.set((Vec3i)blockPos, l, j, k), blockState);
/*     */               }
/*     */             } 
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
/*     */   public boolean isSerializable() {
/* 370 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public UpgradeData getUpgradeData() {
/* 376 */     return this.upgradeData;
/*     */   }
/*     */   
/*     */   public boolean usesOldNoise() {
/* 380 */     return (this.blendingData != null);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public BlendingData getBlendingData() {
/* 385 */     return this.blendingData;
/*     */   }
/*     */   
/*     */   public long getInhabitedTime() {
/* 389 */     return this.inhabitedTime;
/*     */   }
/*     */   
/*     */   public void increaseInhabitedTime(long timeDelta) {
/* 393 */     this.inhabitedTime += timeDelta;
/*     */   }
/*     */   
/*     */   public void setInhabitedTime(long inhabitedTime) {
/* 397 */     this.inhabitedTime = inhabitedTime;
/*     */   }
/*     */   
/*     */   public static ShortList getList(ShortList[] lists, int index) {
/* 401 */     if (lists[index] == null) {
/* 402 */       lists[index] = (ShortList)new ShortArrayList();
/*     */     }
/*     */     
/* 405 */     return lists[index];
/*     */   }
/*     */   
/*     */   public boolean isLightOn() {
/* 409 */     return this.lightOn;
/*     */   }
/*     */   
/*     */   public void setLightOn(boolean lightOn) {
/* 413 */     this.lightOn = lightOn;
/* 414 */     markNeedsSaving();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getBottomY() {
/* 419 */     return this.heightLimitView.getBottomY();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHeight() {
/* 424 */     return this.heightLimitView.getHeight();
/*     */   }
/*     */   
/*     */   public ChunkNoiseSampler getOrCreateChunkNoiseSampler(Function<Chunk, ChunkNoiseSampler> chunkNoiseSamplerCreator) {
/* 428 */     if (this.chunkNoiseSampler == null) {
/* 429 */       this.chunkNoiseSampler = chunkNoiseSamplerCreator.apply(this);
/*     */     }
/*     */     
/* 432 */     return this.chunkNoiseSampler;
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public GenerationSettings getOrCreateGenerationSettings(Supplier<GenerationSettings> generationSettingsCreator) {
/* 437 */     if (this.generationSettings == null) {
/* 438 */       this.generationSettings = generationSettingsCreator.get();
/*     */     }
/*     */     
/* 441 */     return this.generationSettings;
/*     */   }
/*     */ 
/*     */   
/*     */   public RegistryEntry<Biome> getBiomeForNoiseGen(int biomeX, int biomeY, int biomeZ) {
/*     */     try {
/* 447 */       int i = BiomeCoords.fromBlock(getBottomY());
/* 448 */       int j = i + BiomeCoords.fromBlock(getHeight()) - 1;
/* 449 */       int k = MathHelper.clamp(biomeY, i, j);
/* 450 */       int l = getSectionIndex(BiomeCoords.toBlock(k));
/* 451 */       return this.sectionArray[l].getBiome(biomeX & 0x3, k & 0x3, biomeZ & 0x3);
/* 452 */     } catch (Throwable throwable) {
/* 453 */       CrashReport crashReport = CrashReport.create(throwable, "Getting biome");
/* 454 */       CrashReportSection crashReportSection = crashReport.addElement("Biome being got");
/* 455 */       crashReportSection.add("Location", () -> CrashReportSection.createPositionString((HeightLimitView)this, i, j, k));
/* 456 */       throw new CrashException(crashReport);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void populateBiomes(BiomeSupplier biomeSupplier, MultiNoiseUtil.MultiNoiseSampler sampler) {
/* 461 */     ChunkPos chunkPos = getPos();
/* 462 */     int i = BiomeCoords.fromBlock(chunkPos.getStartX());
/* 463 */     int j = BiomeCoords.fromBlock(chunkPos.getStartZ());
/* 464 */     HeightLimitView heightLimitView = getHeightLimitView();
/*     */     
/* 466 */     for (int k = heightLimitView.getBottomSectionCoord(); k <= heightLimitView.getTopSectionCoord(); k++) {
/* 467 */       ChunkSection chunkSection = getSection(sectionCoordToIndex(k));
/* 468 */       int l = BiomeCoords.fromChunk(k);
/* 469 */       chunkSection.populateBiomes(biomeSupplier, sampler, i, l, j);
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean hasStructureReferences() {
/* 474 */     return !getStructureReferences().isEmpty();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public BelowZeroRetrogen getBelowZeroRetrogen() {
/* 479 */     return null;
/*     */   }
/*     */   
/*     */   public boolean hasBelowZeroRetrogen() {
/* 483 */     return (getBelowZeroRetrogen() != null);
/*     */   }
/*     */   
/*     */   public HeightLimitView getHeightLimitView() {
/* 487 */     return (HeightLimitView)this;
/*     */   }
/*     */   
/*     */   public void refreshSurfaceY() {
/* 491 */     this.chunkSkyLight.refreshSurfaceY(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public ChunkSkyLight getChunkSkyLight() {
/* 496 */     return this.chunkSkyLight;
/*     */   }
/*     */   
/*     */   public static ErrorReporter.Context createErrorReporterContext(ChunkPos pos) {
/* 500 */     return new ErrorReporterContext(pos);
/*     */   }
/*     */   @Nullable
/*     */   public abstract BlockState setBlockState(BlockPos paramBlockPos, BlockState paramBlockState, int paramInt); public abstract void setBlockEntity(BlockEntity paramBlockEntity);
/*     */   public abstract void addEntity(Entity paramEntity);
/*     */   public abstract ChunkStatus getStatus();
/*     */   public abstract void removeBlockEntity(BlockPos paramBlockPos);
/*     */   @Nullable
/*     */   public abstract NbtCompound getPackedBlockEntityNbt(BlockPos paramBlockPos, RegistryWrapper.WrapperLookup paramWrapperLookup);
/*     */   public abstract BasicTickScheduler<Block> getBlockTickScheduler();
/* 510 */   public ErrorReporter.Context getErrorReporterContext() { return createErrorReporterContext(getPos()); } public abstract BasicTickScheduler<Fluid> getFluidTickScheduler(); public abstract TickSchedulers getTickSchedulers(long paramLong); private static final class ErrorReporterContext extends Record implements ErrorReporter.Context { public String getName() { return "chunk@" + String.valueOf(this.pos); }
/*     */ 
/*     */     
/*     */     private final ChunkPos pos;
/*     */     
/*     */     ErrorReporterContext(ChunkPos chunkPos) {
/*     */       this.pos = chunkPos;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/chunk/Chunk$ErrorReporterContext;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/chunk/Chunk$ErrorReporterContext;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/chunk/Chunk$ErrorReporterContext;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/chunk/Chunk$ErrorReporterContext;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/chunk/Chunk$ErrorReporterContext;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/chunk/Chunk$ErrorReporterContext;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public ChunkPos pos() {
/*     */       return this.pos;
/*     */     } }
/*     */ 
/*     */   
/*     */   public static final class TickSchedulers extends Record {
/*     */     private final List<Tick<Block>> blocks;
/*     */     private final List<Tick<Fluid>> fluids;
/*     */     
/*     */     public TickSchedulers(List<Tick<Block>> list, List<Tick<Fluid>> list2) {
/*     */       this.blocks = list;
/*     */       this.fluids = list2;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/chunk/Chunk$TickSchedulers;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/chunk/Chunk$TickSchedulers;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/chunk/Chunk$TickSchedulers;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/chunk/Chunk$TickSchedulers;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/chunk/Chunk$TickSchedulers;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/chunk/Chunk$TickSchedulers;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public List<Tick<Block>> blocks() {
/*     */       return this.blocks;
/*     */     }
/*     */     
/*     */     public List<Tick<Fluid>> fluids() {
/*     */       return this.fluids;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\Chunk.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */