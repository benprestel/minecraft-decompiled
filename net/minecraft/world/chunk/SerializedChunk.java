/*     */ package net.minecraft.world.chunk;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.longs.LongSet;
/*     */ import it.unimi.dsi.fastutil.shorts.ShortArrayList;
/*     */ import it.unimi.dsi.fastutil.shorts.ShortList;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.EnumMap;
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtList;
/*     */ import net.minecraft.nbt.NbtLongArray;
/*     */ import net.minecraft.nbt.NbtOps;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerChunkManager;
/*     */ import net.minecraft.server.world.ServerLightingProvider;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.storage.NbtReadView;
/*     */ import net.minecraft.structure.StructureContext;
/*     */ import net.minecraft.structure.StructureStart;
/*     */ import net.minecraft.util.ErrorReporter;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Nullables;
/*     */ import net.minecraft.util.collection.IndexedIterable;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.world.HeightLimitView;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.LightType;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.biome.BiomeKeys;
/*     */ import net.minecraft.world.chunk.light.LightingProvider;
/*     */ import net.minecraft.world.gen.carver.CarvingMask;
/*     */ import net.minecraft.world.gen.chunk.BlendingData;
/*     */ import net.minecraft.world.gen.structure.Structure;
/*     */ import net.minecraft.world.poi.PointOfInterestStorage;
/*     */ import net.minecraft.world.storage.StorageKey;
/*     */ import net.minecraft.world.tick.ChunkTickScheduler;
/*     */ import net.minecraft.world.tick.SimpleTickScheduler;
/*     */ import net.minecraft.world.tick.Tick;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public final class SerializedChunk extends Record {
/*     */   private final Registry<Biome> biomeRegistry;
/*     */   private final ChunkPos chunkPos;
/*     */   private final int minSectionY;
/*     */   private final long lastUpdateTime;
/*     */   private final long inhabitedTime;
/*     */   private final ChunkStatus chunkStatus;
/*     */   @Nullable
/*     */   private final BlendingData.Serialized blendingData;
/*     */   @Nullable
/*     */   private final BelowZeroRetrogen belowZeroRetrogen;
/*     */   private final UpgradeData upgradeData;
/*     */   @Nullable
/*     */   private final long[] carvingMask;
/*     */   private final Map<Heightmap.Type, long[]> heightmaps;
/*     */   private final Chunk.TickSchedulers packedTicks;
/*     */   private final ShortList[] postProcessingSections;
/*     */   private final boolean lightCorrect;
/*     */   private final List<SectionData> sectionData;
/*     */   private final List<NbtCompound> entities;
/*     */   private final List<NbtCompound> blockEntities;
/*     */   private final NbtCompound structureData;
/*     */   private static final Codec<PalettedContainer<BlockState>> CODEC = PalettedContainer.createPalettedContainerCodec((IndexedIterable<BlockState>)Block.STATE_IDS, BlockState.CODEC, PalettedContainer.PaletteProvider.BLOCK_STATE, Blocks.AIR.getDefaultState());
/*     */   private static final Codec<List<Tick<Block>>> BLOCK_TICKS_CODEC = Tick.createCodec(Registries.BLOCK.getCodec()).listOf();
/*     */   private static final Codec<List<Tick<Fluid>>> FLUID_TICKS_CODEC = Tick.createCodec(Registries.FLUID.getCodec()).listOf();
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final String UPGRADE_DATA_KEY = "UpgradeData";
/*     */   private static final String BLOCK_TICKS = "block_ticks";
/*     */   private static final String FLUID_TICKS = "fluid_ticks";
/*     */   public static final String X_POS_KEY = "xPos";
/*     */   public static final String Z_POS_KEY = "zPos";
/*     */   public static final String HEIGHTMAPS_KEY = "Heightmaps";
/*     */   public static final String IS_LIGHT_ON_KEY = "isLightOn";
/*     */   public static final String SECTIONS_KEY = "sections";
/*     */   public static final String BLOCK_LIGHT_KEY = "BlockLight";
/*     */   public static final String SKY_LIGHT_KEY = "SkyLight";
/*     */   
/*     */   @Nullable
/*     */   public static SerializedChunk fromNbt(HeightLimitView world, DynamicRegistryManager registryManager, NbtCompound nbt) {
/* 104 */     if (nbt.getString("Status").isEmpty()) {
/* 105 */       return null;
/*     */     }
/* 107 */     ChunkPos chunkPos = new ChunkPos(nbt.getInt("xPos", 0), nbt.getInt("zPos", 0));
/* 108 */     long l = nbt.getLong("LastUpdate", 0L);
/* 109 */     long m = nbt.getLong("InhabitedTime", 0L);
/* 110 */     ChunkStatus chunkStatus = nbt.get("Status", ChunkStatus.CODEC).orElse(ChunkStatus.EMPTY);
/*     */     
/* 112 */     UpgradeData upgradeData = nbt.getCompound("UpgradeData").map(upgradeData -> new UpgradeData(upgradeData, heightLimitView)).orElse(UpgradeData.NO_UPGRADE_DATA);
/*     */     
/* 114 */     boolean bl = nbt.getBoolean("isLightOn", false);
/* 115 */     BlendingData.Serialized serialized = nbt.get("blending_data", BlendingData.Serialized.CODEC).orElse(null);
/* 116 */     BelowZeroRetrogen belowZeroRetrogen = nbt.get("below_zero_retrogen", BelowZeroRetrogen.CODEC).orElse(null);
/* 117 */     long[] ls = nbt.getLongArray("carving_mask").orElse(null);
/* 118 */     Map<Heightmap.Type, long[]> map = (Map)new EnumMap<>(Heightmap.Type.class);
/* 119 */     nbt.getCompound("Heightmaps").ifPresent(heightmaps -> {
/*     */           for (Heightmap.Type type : chunkStatus.getHeightmapTypes()) {
/*     */             heightmaps.getLongArray(type.getId()).ifPresent(());
/*     */           }
/*     */         });
/* 124 */     List<Tick<Block>> list = Tick.filter(nbt.get("block_ticks", BLOCK_TICKS_CODEC).orElse(List.of()), chunkPos);
/* 125 */     List<Tick<Fluid>> list2 = Tick.filter(nbt.get("fluid_ticks", FLUID_TICKS_CODEC).orElse(List.of()), chunkPos);
/* 126 */     Chunk.TickSchedulers tickSchedulers = new Chunk.TickSchedulers(list, list2);
/* 127 */     NbtList nbtList = nbt.getListOrEmpty("PostProcessing");
/* 128 */     ShortList[] shortLists = new ShortList[nbtList.size()];
/*     */     
/* 130 */     for (int i = 0; i < nbtList.size(); i++) {
/* 131 */       NbtList nbtList2 = nbtList.getListOrEmpty(i);
/* 132 */       ShortArrayList shortArrayList = new ShortArrayList(nbtList2.size());
/*     */       
/* 134 */       for (int j = 0; j < nbtList2.size(); j++) {
/* 135 */         shortArrayList.add(nbtList2.getShort(j, (short)0));
/*     */       }
/*     */       
/* 138 */       shortLists[i] = (ShortList)shortArrayList;
/*     */     } 
/*     */     
/* 141 */     List<NbtCompound> list3 = nbt.getList("entities").stream().flatMap(NbtList::streamCompounds).toList();
/* 142 */     List<NbtCompound> list4 = nbt.getList("block_entities").stream().flatMap(NbtList::streamCompounds).toList();
/* 143 */     NbtCompound nbtCompound = nbt.getCompoundOrEmpty("structures");
/* 144 */     NbtList nbtList3 = nbt.getListOrEmpty("sections");
/* 145 */     List<SectionData> list5 = new ArrayList<>(nbtList3.size());
/* 146 */     Registry<Biome> registry = registryManager.getOrThrow(RegistryKeys.BIOME);
/* 147 */     Codec<ReadableContainer<RegistryEntry<Biome>>> codec = createCodec(registry);
/*     */     
/* 149 */     for (int k = 0; k < nbtList3.size(); k++) {
/* 150 */       Optional<NbtCompound> optional = nbtList3.getCompound(k);
/* 151 */       if (!optional.isEmpty()) {
/* 152 */         ChunkSection chunkSection; NbtCompound nbtCompound2 = optional.get();
/* 153 */         int n = nbtCompound2.getByte("Y", (byte)0);
/*     */         
/* 155 */         if (n >= world.getBottomSectionCoord() && n <= world.getTopSectionCoord()) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 162 */           PalettedContainer<BlockState> palettedContainer = nbtCompound2.getCompound("block_states").map(blockStates -> (PalettedContainer)CODEC.parse((DynamicOps)NbtOps.INSTANCE, blockStates).promotePartial(()).getOrThrow(ChunkLoadingException::new)).orElseGet(() -> new PalettedContainer<>((IndexedIterable<BlockState>)Block.STATE_IDS, Blocks.AIR.getDefaultState(), PalettedContainer.PaletteProvider.BLOCK_STATE));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 169 */           ReadableContainer<RegistryEntry<Biome>> readableContainer = nbtCompound2.getCompound("biomes").map(biomes -> (ReadableContainer)codec.parse((DynamicOps)NbtOps.INSTANCE, biomes).promotePartial(()).getOrThrow(ChunkLoadingException::new)).orElseGet(() -> new PalettedContainer<>(registry.getIndexedEntries(), registry.getOrThrow(BiomeKeys.PLAINS), PalettedContainer.PaletteProvider.BIOME));
/* 170 */           chunkSection = new ChunkSection(palettedContainer, readableContainer);
/*     */         } else {
/* 172 */           chunkSection = null;
/*     */         } 
/*     */         
/* 175 */         ChunkNibbleArray chunkNibbleArray = nbtCompound2.getByteArray("BlockLight").map(ChunkNibbleArray::new).orElse(null);
/* 176 */         ChunkNibbleArray chunkNibbleArray2 = nbtCompound2.getByteArray("SkyLight").map(ChunkNibbleArray::new).orElse(null);
/* 177 */         list5.add(new SectionData(n, chunkSection, chunkNibbleArray, chunkNibbleArray2));
/*     */       } 
/*     */     } 
/*     */     
/* 181 */     return new SerializedChunk(registry, chunkPos, world
/*     */ 
/*     */         
/* 184 */         .getBottomSectionCoord(), l, m, chunkStatus, serialized, belowZeroRetrogen, upgradeData, ls, map, tickSchedulers, shortLists, bl, list5, list3, list4, nbtCompound);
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
/*     */   public ProtoChunk convert(ServerWorld world, PointOfInterestStorage poiStorage, StorageKey key, ChunkPos expectedPos) {
/*     */     Chunk chunk;
/* 205 */     if (!Objects.equals(expectedPos, this.chunkPos)) {
/* 206 */       LOGGER.error("Chunk file at {} is in the wrong location; relocating. (Expected {}, got {})", new Object[] { expectedPos, expectedPos, this.chunkPos });
/* 207 */       world.getServer().onChunkMisplacement(this.chunkPos, expectedPos, key);
/*     */     } 
/*     */     
/* 210 */     int i = world.countVerticalSections();
/* 211 */     ChunkSection[] chunkSections = new ChunkSection[i];
/* 212 */     boolean bl = world.getDimension().hasSkyLight();
/* 213 */     ServerChunkManager serverChunkManager = world.getChunkManager();
/* 214 */     LightingProvider lightingProvider = serverChunkManager.getLightingProvider();
/* 215 */     Registry<Biome> registry = world.getRegistryManager().getOrThrow(RegistryKeys.BIOME);
/* 216 */     boolean bl2 = false;
/*     */     
/* 218 */     for (SectionData sectionData : this.sectionData) {
/* 219 */       ChunkSectionPos chunkSectionPos = ChunkSectionPos.from(expectedPos, sectionData.y);
/* 220 */       if (sectionData.chunkSection != null) {
/* 221 */         chunkSections[world.sectionCoordToIndex(sectionData.y)] = sectionData.chunkSection;
/* 222 */         poiStorage.initForPalette(chunkSectionPos, sectionData.chunkSection);
/*     */       } 
/*     */       
/* 225 */       boolean bl3 = (sectionData.blockLight != null);
/* 226 */       boolean bl4 = (bl && sectionData.skyLight != null);
/* 227 */       if (bl3 || bl4) {
/* 228 */         if (!bl2) {
/* 229 */           lightingProvider.setRetainData(expectedPos, true);
/* 230 */           bl2 = true;
/*     */         } 
/*     */         
/* 233 */         if (bl3) {
/* 234 */           lightingProvider.enqueueSectionData(LightType.BLOCK, chunkSectionPos, sectionData.blockLight);
/*     */         }
/*     */         
/* 237 */         if (bl4) {
/* 238 */           lightingProvider.enqueueSectionData(LightType.SKY, chunkSectionPos, sectionData.skyLight);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 243 */     ChunkType chunkType = this.chunkStatus.getChunkType();
/*     */     
/* 245 */     if (chunkType == ChunkType.LEVELCHUNK) {
/* 246 */       ChunkTickScheduler<Block> chunkTickScheduler = new ChunkTickScheduler(this.packedTicks.blocks());
/* 247 */       ChunkTickScheduler<Fluid> chunkTickScheduler2 = new ChunkTickScheduler(this.packedTicks.fluids());
/*     */       
/* 249 */       chunk = new WorldChunk((World)world.toServerWorld(), expectedPos, this.upgradeData, chunkTickScheduler, chunkTickScheduler2, this.inhabitedTime, chunkSections, getEntityLoadingCallback(world, this.entities, this.blockEntities), BlendingData.fromSerialized(this.blendingData));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 260 */       SimpleTickScheduler<Block> simpleTickScheduler = SimpleTickScheduler.tick(this.packedTicks.blocks());
/* 261 */       SimpleTickScheduler<Fluid> simpleTickScheduler2 = SimpleTickScheduler.tick(this.packedTicks.fluids());
/*     */       
/* 263 */       ProtoChunk protoChunk = new ProtoChunk(expectedPos, this.upgradeData, chunkSections, simpleTickScheduler, simpleTickScheduler2, (HeightLimitView)world, registry, BlendingData.fromSerialized(this.blendingData));
/*     */       
/* 265 */       chunk = protoChunk;
/* 266 */       chunk.setInhabitedTime(this.inhabitedTime);
/* 267 */       if (this.belowZeroRetrogen != null) {
/* 268 */         protoChunk.setBelowZeroRetrogen(this.belowZeroRetrogen);
/*     */       }
/*     */       
/* 271 */       protoChunk.setStatus(this.chunkStatus);
/* 272 */       if (this.chunkStatus.isAtLeast(ChunkStatus.INITIALIZE_LIGHT)) {
/* 273 */         protoChunk.setLightingProvider(lightingProvider);
/*     */       }
/*     */     } 
/*     */     
/* 277 */     chunk.setLightOn(this.lightCorrect);
/* 278 */     EnumSet<Heightmap.Type> enumSet = EnumSet.noneOf(Heightmap.Type.class);
/*     */     
/* 280 */     for (Heightmap.Type type : chunk.getStatus().getHeightmapTypes()) {
/* 281 */       long[] ls = this.heightmaps.get(type);
/* 282 */       if (ls != null) {
/* 283 */         chunk.setHeightmap(type, ls); continue;
/*     */       } 
/* 285 */       enumSet.add(type);
/*     */     } 
/*     */ 
/*     */     
/* 289 */     Heightmap.populateHeightmaps(chunk, enumSet);
/* 290 */     chunk.setStructureStarts(readStructureStarts(StructureContext.from(world), this.structureData, world.getSeed()));
/* 291 */     chunk.setStructureReferences(readStructureReferences(world.getRegistryManager(), expectedPos, this.structureData));
/*     */     
/* 293 */     for (int j = 0; j < this.postProcessingSections.length; j++) {
/* 294 */       chunk.markBlocksForPostProcessing(this.postProcessingSections[j], j);
/*     */     }
/*     */     
/* 297 */     if (chunkType == ChunkType.LEVELCHUNK) {
/* 298 */       return new WrapperProtoChunk((WorldChunk)chunk, false);
/*     */     }
/* 300 */     ProtoChunk protoChunk2 = (ProtoChunk)chunk;
/*     */     
/* 302 */     for (NbtCompound nbtCompound : this.entities) {
/* 303 */       protoChunk2.addEntity(nbtCompound);
/*     */     }
/*     */     
/* 306 */     for (NbtCompound nbtCompound : this.blockEntities) {
/* 307 */       protoChunk2.addPendingBlockEntityNbt(nbtCompound);
/*     */     }
/*     */     
/* 310 */     if (this.carvingMask != null) {
/* 311 */       protoChunk2.setCarvingMask(new CarvingMask(this.carvingMask, chunk.getBottomY()));
/*     */     }
/*     */     
/* 314 */     return protoChunk2;
/*     */   }
/*     */ 
/*     */   
/*     */   private static void logRecoverableError(ChunkPos chunkPos, int y, String message) {
/* 319 */     LOGGER.error("Recoverable errors when loading section [{}, {}, {}]: {}", new Object[] { Integer.valueOf(chunkPos.x), Integer.valueOf(y), Integer.valueOf(chunkPos.z), message });
/*     */   }
/*     */ 
/*     */   
/*     */   private static Codec<ReadableContainer<RegistryEntry<Biome>>> createCodec(Registry<Biome> biomeRegistry) {
/* 324 */     return (Codec)PalettedContainer.createReadableContainerCodec(biomeRegistry.getIndexedEntries(), biomeRegistry.getEntryCodec(), PalettedContainer.PaletteProvider.BIOME, biomeRegistry.getOrThrow(BiomeKeys.PLAINS));
/*     */   }
/*     */ 
/*     */   
/*     */   public static SerializedChunk fromChunk(ServerWorld world, Chunk chunk) {
/* 329 */     if (!chunk.isSerializable()) {
/* 330 */       throw new IllegalArgumentException("Chunk can't be serialized: " + String.valueOf(chunk));
/*     */     }
/* 332 */     ChunkPos chunkPos = chunk.getPos();
/* 333 */     List<SectionData> list = new ArrayList<>();
/* 334 */     ChunkSection[] chunkSections = chunk.getSectionArray();
/* 335 */     ServerLightingProvider serverLightingProvider = world.getChunkManager().getLightingProvider();
/*     */     
/* 337 */     for (int i = serverLightingProvider.getBottomY(); i < serverLightingProvider.getTopY(); i++) {
/* 338 */       int j = chunk.sectionCoordToIndex(i);
/* 339 */       boolean bl = (j >= 0 && j < chunkSections.length);
/* 340 */       ChunkNibbleArray chunkNibbleArray = serverLightingProvider.get(LightType.BLOCK).getLightSection(ChunkSectionPos.from(chunkPos, i));
/* 341 */       ChunkNibbleArray chunkNibbleArray2 = serverLightingProvider.get(LightType.SKY).getLightSection(ChunkSectionPos.from(chunkPos, i));
/* 342 */       ChunkNibbleArray chunkNibbleArray3 = (chunkNibbleArray != null && !chunkNibbleArray.isUninitialized()) ? chunkNibbleArray.copy() : null;
/* 343 */       ChunkNibbleArray chunkNibbleArray4 = (chunkNibbleArray2 != null && !chunkNibbleArray2.isUninitialized()) ? chunkNibbleArray2.copy() : null;
/* 344 */       if (bl || chunkNibbleArray3 != null || chunkNibbleArray4 != null) {
/* 345 */         ChunkSection chunkSection = bl ? chunkSections[j].copy() : null;
/* 346 */         list.add(new SectionData(i, chunkSection, chunkNibbleArray3, chunkNibbleArray4));
/*     */       } 
/*     */     } 
/*     */     
/* 350 */     List<NbtCompound> list2 = new ArrayList<>(chunk.getBlockEntityPositions().size());
/*     */     
/* 352 */     for (BlockPos blockPos : chunk.getBlockEntityPositions()) {
/* 353 */       NbtCompound nbtCompound = chunk.getPackedBlockEntityNbt(blockPos, (RegistryWrapper.WrapperLookup)world.getRegistryManager());
/* 354 */       if (nbtCompound != null) {
/* 355 */         list2.add(nbtCompound);
/*     */       }
/*     */     } 
/*     */     
/* 359 */     List<NbtCompound> list3 = new ArrayList<>();
/* 360 */     long[] ls = null;
/* 361 */     if (chunk.getStatus().getChunkType() == ChunkType.PROTOCHUNK) {
/* 362 */       ProtoChunk protoChunk = (ProtoChunk)chunk;
/* 363 */       list3.addAll(protoChunk.getEntities());
/* 364 */       CarvingMask carvingMask = protoChunk.getCarvingMask();
/* 365 */       if (carvingMask != null) {
/* 366 */         ls = carvingMask.getMask();
/*     */       }
/*     */     } 
/*     */     
/* 370 */     Map<Heightmap.Type, long[]> map = (Map)new EnumMap<>(Heightmap.Type.class);
/*     */     
/* 372 */     for (Map.Entry<Heightmap.Type, Heightmap> entry : chunk.getHeightmaps()) {
/* 373 */       if (chunk.getStatus().getHeightmapTypes().contains(entry.getKey())) {
/* 374 */         long[] ms = ((Heightmap)entry.getValue()).asLongArray();
/* 375 */         map.put(entry.getKey(), (long[])ms.clone());
/*     */       } 
/*     */     } 
/*     */     
/* 379 */     Chunk.TickSchedulers tickSchedulers = chunk.getTickSchedulers(world.getTime());
/*     */ 
/*     */     
/* 382 */     ShortList[] shortLists = (ShortList[])Arrays.<ShortList>stream(chunk.getPostProcessingLists()).map(postProcessings -> (postProcessings != null) ? new ShortArrayList(postProcessings) : null).toArray(i -> new ShortList[i]);
/* 383 */     NbtCompound nbtCompound2 = writeStructures(StructureContext.from(world), chunkPos, chunk.getStructureStarts(), chunk.getStructureReferences());
/* 384 */     return new SerializedChunk(world
/* 385 */         .getRegistryManager().getOrThrow(RegistryKeys.BIOME), chunkPos, chunk
/*     */         
/* 387 */         .getBottomSectionCoord(), world
/* 388 */         .getTime(), chunk
/* 389 */         .getInhabitedTime(), chunk
/* 390 */         .getStatus(), 
/* 391 */         (BlendingData.Serialized)Nullables.map(chunk.getBlendingData(), BlendingData::toSerialized), chunk
/* 392 */         .getBelowZeroRetrogen(), chunk
/* 393 */         .getUpgradeData().copy(), ls, map, tickSchedulers, shortLists, chunk
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 398 */         .isLightOn(), list, list3, list2, nbtCompound2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NbtCompound serialize() {
/* 408 */     NbtCompound nbtCompound = NbtHelper.putDataVersion(new NbtCompound());
/* 409 */     nbtCompound.putInt("xPos", this.chunkPos.x);
/* 410 */     nbtCompound.putInt("yPos", this.minSectionY);
/* 411 */     nbtCompound.putInt("zPos", this.chunkPos.z);
/* 412 */     nbtCompound.putLong("LastUpdate", this.lastUpdateTime);
/* 413 */     nbtCompound.putLong("InhabitedTime", this.inhabitedTime);
/* 414 */     nbtCompound.putString("Status", Registries.CHUNK_STATUS.getId(this.chunkStatus).toString());
/* 415 */     nbtCompound.putNullable("blending_data", BlendingData.Serialized.CODEC, this.blendingData);
/* 416 */     nbtCompound.putNullable("below_zero_retrogen", BelowZeroRetrogen.CODEC, this.belowZeroRetrogen);
/* 417 */     if (!this.upgradeData.isDone()) {
/* 418 */       nbtCompound.put("UpgradeData", (NbtElement)this.upgradeData.toNbt());
/*     */     }
/*     */     
/* 421 */     NbtList nbtList = new NbtList();
/* 422 */     Codec<ReadableContainer<RegistryEntry<Biome>>> codec = createCodec(this.biomeRegistry);
/*     */     
/* 424 */     for (SectionData sectionData : this.sectionData) {
/* 425 */       NbtCompound nbtCompound2 = new NbtCompound();
/* 426 */       ChunkSection chunkSection = sectionData.chunkSection;
/* 427 */       if (chunkSection != null) {
/* 428 */         nbtCompound2.put("block_states", CODEC, chunkSection.getBlockStateContainer());
/* 429 */         nbtCompound2.put("biomes", codec, chunkSection.getBiomeContainer());
/*     */       } 
/*     */       
/* 432 */       if (sectionData.blockLight != null) {
/* 433 */         nbtCompound2.putByteArray("BlockLight", sectionData.blockLight.asByteArray());
/*     */       }
/*     */       
/* 436 */       if (sectionData.skyLight != null) {
/* 437 */         nbtCompound2.putByteArray("SkyLight", sectionData.skyLight.asByteArray());
/*     */       }
/*     */       
/* 440 */       if (!nbtCompound2.isEmpty()) {
/* 441 */         nbtCompound2.putByte("Y", (byte)sectionData.y);
/* 442 */         nbtList.add(nbtCompound2);
/*     */       } 
/*     */     } 
/*     */     
/* 446 */     nbtCompound.put("sections", (NbtElement)nbtList);
/* 447 */     if (this.lightCorrect) {
/* 448 */       nbtCompound.putBoolean("isLightOn", true);
/*     */     }
/*     */     
/* 451 */     NbtList nbtList2 = new NbtList();
/* 452 */     nbtList2.addAll(this.blockEntities);
/* 453 */     nbtCompound.put("block_entities", (NbtElement)nbtList2);
/* 454 */     if (this.chunkStatus.getChunkType() == ChunkType.PROTOCHUNK) {
/* 455 */       NbtList nbtList3 = new NbtList();
/* 456 */       nbtList3.addAll(this.entities);
/* 457 */       nbtCompound.put("entities", (NbtElement)nbtList3);
/* 458 */       if (this.carvingMask != null) {
/* 459 */         nbtCompound.putLongArray("carving_mask", this.carvingMask);
/*     */       }
/*     */     } 
/*     */     
/* 463 */     serializeTicks(nbtCompound, this.packedTicks);
/* 464 */     nbtCompound.put("PostProcessing", (NbtElement)toNbt(this.postProcessingSections));
/* 465 */     NbtCompound nbtCompound3 = new NbtCompound();
/* 466 */     this.heightmaps.forEach((type, values) -> nbtCompound.put(type.getId(), (NbtElement)new NbtLongArray(values)));
/* 467 */     nbtCompound.put("Heightmaps", (NbtElement)nbtCompound3);
/* 468 */     nbtCompound.put("structures", (NbtElement)this.structureData);
/* 469 */     return nbtCompound;
/*     */   }
/*     */   
/*     */   private static void serializeTicks(NbtCompound nbt, Chunk.TickSchedulers schedulers) {
/* 473 */     nbt.put("block_ticks", BLOCK_TICKS_CODEC, schedulers.blocks());
/* 474 */     nbt.put("fluid_ticks", FLUID_TICKS_CODEC, schedulers.fluids());
/*     */   }
/*     */   
/*     */   public static ChunkStatus getChunkStatus(@Nullable NbtCompound nbt) {
/* 478 */     return (nbt != null) ? nbt.get("Status", ChunkStatus.CODEC).orElse(ChunkStatus.EMPTY) : ChunkStatus.EMPTY;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static WorldChunk.EntityLoader getEntityLoadingCallback(ServerWorld world, List<NbtCompound> entities, List<NbtCompound> blockEntities) {
/* 483 */     return (entities.isEmpty() && blockEntities.isEmpty()) ? null : (chunk -> { if (!list.isEmpty()) { ErrorReporter.Logging logging = new ErrorReporter.Logging(chunk.getErrorReporterContext(), LOGGER); 
/*     */           try { serverWorld.loadEntities(EntityType.streamFromData(NbtReadView.createList((ErrorReporter)logging, (RegistryWrapper.WrapperLookup)serverWorld.getRegistryManager(), list), (World)serverWorld, SpawnReason.LOAD)); logging.close(); }
/* 485 */           catch (Throwable throwable) { try { logging.close(); } catch (Throwable throwable1)
/*     */             { throwable.addSuppressed(throwable1); }
/*     */             
/*     */             throw throwable; }
/*     */            }
/*     */         
/*     */         for (NbtCompound nbtCompound : list2) {
/*     */           boolean bl = nbtCompound.getBoolean("keepPacked", false);
/*     */           if (bl) {
/*     */             chunk.addPendingBlockEntityNbt(nbtCompound);
/*     */             continue;
/*     */           } 
/*     */           BlockPos blockPos = BlockEntity.posFromNbt(chunk.getPos(), nbtCompound);
/*     */           BlockEntity blockEntity = BlockEntity.createFromNbt(blockPos, chunk.getBlockState(blockPos), nbtCompound, (RegistryWrapper.WrapperLookup)serverWorld.getRegistryManager());
/*     */           if (blockEntity != null)
/*     */             chunk.setBlockEntity(blockEntity); 
/*     */         } 
/*     */       });
/*     */   }
/*     */   
/*     */   private static NbtCompound writeStructures(StructureContext context, ChunkPos pos, Map<Structure, StructureStart> starts, Map<Structure, LongSet> references) {
/* 506 */     NbtCompound nbtCompound = new NbtCompound();
/* 507 */     NbtCompound nbtCompound2 = new NbtCompound();
/* 508 */     Registry<Structure> registry = context.registryManager().getOrThrow(RegistryKeys.STRUCTURE);
/*     */     
/* 510 */     for (Map.Entry<Structure, StructureStart> entry : starts.entrySet()) {
/* 511 */       Identifier identifier = registry.getId(entry.getKey());
/* 512 */       nbtCompound2.put(identifier.toString(), (NbtElement)((StructureStart)entry.getValue()).toNbt(context, pos));
/*     */     } 
/*     */     
/* 515 */     nbtCompound.put("starts", (NbtElement)nbtCompound2);
/* 516 */     NbtCompound nbtCompound3 = new NbtCompound();
/*     */     
/* 518 */     for (Map.Entry<Structure, LongSet> entry2 : references.entrySet()) {
/* 519 */       if (((LongSet)entry2.getValue()).isEmpty())
/* 520 */         continue;  Identifier identifier2 = registry.getId(entry2.getKey());
/* 521 */       nbtCompound3.putLongArray(identifier2.toString(), ((LongSet)entry2.getValue()).toLongArray());
/*     */     } 
/*     */ 
/*     */     
/* 525 */     nbtCompound.put("References", (NbtElement)nbtCompound3);
/* 526 */     return nbtCompound;
/*     */   }
/*     */   
/*     */   private static Map<Structure, StructureStart> readStructureStarts(StructureContext context, NbtCompound nbt, long worldSeed) {
/* 530 */     Map<Structure, StructureStart> map = Maps.newHashMap();
/* 531 */     Registry<Structure> registry = context.registryManager().getOrThrow(RegistryKeys.STRUCTURE);
/* 532 */     NbtCompound nbtCompound = nbt.getCompoundOrEmpty("starts");
/*     */     
/* 534 */     for (String string : nbtCompound.getKeys()) {
/* 535 */       Identifier identifier = Identifier.tryParse(string);
/* 536 */       Structure structure = (Structure)registry.get(identifier);
/* 537 */       if (structure == null) {
/* 538 */         LOGGER.error("Unknown structure start: {}", identifier); continue;
/*     */       } 
/* 540 */       StructureStart structureStart = StructureStart.fromNbt(context, nbtCompound.getCompoundOrEmpty(string), worldSeed);
/* 541 */       if (structureStart != null) {
/* 542 */         map.put(structure, structureStart);
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 547 */     return map;
/*     */   }
/*     */   
/*     */   private static Map<Structure, LongSet> readStructureReferences(DynamicRegistryManager registryManager, ChunkPos pos, NbtCompound nbt) {
/* 551 */     Map<Structure, LongSet> map = Maps.newHashMap();
/* 552 */     Registry<Structure> registry = registryManager.getOrThrow(RegistryKeys.STRUCTURE);
/* 553 */     NbtCompound nbtCompound = nbt.getCompoundOrEmpty("References");
/* 554 */     nbtCompound.forEach((id, chunkPos) -> {
/*     */           Identifier identifier = Identifier.tryParse(id);
/*     */           
/*     */           Structure structure = (Structure)registry.get(identifier);
/*     */           
/*     */           if (structure == null) {
/*     */             LOGGER.warn("Found reference to unknown structure '{}' in chunk {}, discarding", identifier, chunkPos2);
/*     */             
/*     */             return;
/*     */           } 
/*     */           
/*     */           Optional<long[]> optional = chunkPos.asLongArray();
/*     */           
/*     */           if (optional.isEmpty()) {
/*     */             return;
/*     */           }
/*     */           
/*     */           map.put(structure, new LongOpenHashSet(Arrays.stream(optional.get()).filter(()).toArray()));
/*     */         });
/*     */     
/* 574 */     return map;
/*     */   }
/*     */   public SerializedChunk(Registry<Biome> registry, ChunkPos chunkPos, int i, long l, long m, ChunkStatus chunkStatus, @Nullable BlendingData.Serialized serialized, @Nullable BelowZeroRetrogen belowZeroRetrogen, UpgradeData upgradeData, @Nullable long[] ls, Map<Heightmap.Type, long[]> map, Chunk.TickSchedulers tickSchedulers, ShortList[] shortLists, boolean bl, List<SectionData> list, List<NbtCompound> list2, List<NbtCompound> list3, NbtCompound nbtCompound) { this.biomeRegistry = registry; this.chunkPos = chunkPos; this.minSectionY = i; this.lastUpdateTime = l; this.inhabitedTime = m; this.chunkStatus = chunkStatus; this.blendingData = serialized; this.belowZeroRetrogen = belowZeroRetrogen; this.upgradeData = upgradeData; this.carvingMask = ls; this.heightmaps = map; this.packedTicks = tickSchedulers; this.postProcessingSections = shortLists; this.lightCorrect = bl; this.sectionData = list; this.entities = list2; this.blockEntities = list3; this.structureData = nbtCompound; }
/*     */   public final String toString() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/chunk/SerializedChunk;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/world/chunk/SerializedChunk; }
/*     */   public final int hashCode() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/chunk/SerializedChunk;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/world/chunk/SerializedChunk; } public final boolean equals(Object object) { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/chunk/SerializedChunk;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/world/chunk/SerializedChunk;
/* 578 */     //   0	8	1	object	Ljava/lang/Object; } public Registry<Biome> biomeRegistry() { return this.biomeRegistry; } public ChunkPos chunkPos() { return this.chunkPos; } public int minSectionY() { return this.minSectionY; } public long lastUpdateTime() { return this.lastUpdateTime; } public long inhabitedTime() { return this.inhabitedTime; } public ChunkStatus chunkStatus() { return this.chunkStatus; } @Nullable public BlendingData.Serialized blendingData() { return this.blendingData; } @Nullable public BelowZeroRetrogen belowZeroRetrogen() { return this.belowZeroRetrogen; } private static NbtList toNbt(ShortList[] lists) { NbtList nbtList = new NbtList();
/*     */     
/* 580 */     for (ShortList shortList : lists) {
/* 581 */       NbtList nbtList2 = new NbtList();
/* 582 */       if (shortList != null) {
/* 583 */         for (int i = 0; i < shortList.size(); i++) {
/* 584 */           nbtList2.add(NbtShort.of(shortList.getShort(i)));
/*     */         }
/*     */       }
/*     */       
/* 588 */       nbtList.add(nbtList2);
/*     */     } 
/*     */     
/* 591 */     return nbtList; }
/*     */   public UpgradeData upgradeData() { return this.upgradeData; }
/*     */   @Nullable public long[] carvingMask() { return this.carvingMask; } public Map<Heightmap.Type, long[]> heightmaps() { return this.heightmaps; } public Chunk.TickSchedulers packedTicks() { return this.packedTicks; } public ShortList[] postProcessingSections() { return this.postProcessingSections; } public boolean lightCorrect() { return this.lightCorrect; } public List<SectionData> sectionData() { return this.sectionData; } public List<NbtCompound> entities() { return this.entities; } public List<NbtCompound> blockEntities() { return this.blockEntities; } public NbtCompound structureData() { return this.structureData; } public static final class SectionData extends Record {
/*     */     final int y; @Nullable final ChunkSection chunkSection; @Nullable final ChunkNibbleArray blockLight; @Nullable final ChunkNibbleArray skyLight; public SectionData(int i, @Nullable ChunkSection chunkSection, @Nullable ChunkNibbleArray chunkNibbleArray, @Nullable ChunkNibbleArray chunkNibbleArray2) { this.y = i; this.chunkSection = chunkSection; this.blockLight = chunkNibbleArray; this.skyLight = chunkNibbleArray2; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/chunk/SerializedChunk$SectionData;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/chunk/SerializedChunk$SectionData; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/chunk/SerializedChunk$SectionData;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/chunk/SerializedChunk$SectionData; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/chunk/SerializedChunk$SectionData;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/chunk/SerializedChunk$SectionData;
/*     */       //   0	8	1	object	Ljava/lang/Object; } public int y() { return this.y; } @Nullable public ChunkSection chunkSection() { return this.chunkSection; } @Nullable public ChunkNibbleArray blockLight() { return this.blockLight; } @Nullable public ChunkNibbleArray skyLight() { return this.skyLight; }
/*     */   } public static class ChunkLoadingException extends NbtException {
/* 596 */     public ChunkLoadingException(String string) { super(string); }
/*     */   
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\SerializedChunk.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */